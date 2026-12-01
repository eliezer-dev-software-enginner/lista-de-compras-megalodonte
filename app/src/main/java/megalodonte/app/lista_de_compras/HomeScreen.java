package megalodonte.app.lista_de_compras;

import megalodonte.base.components.Component;
import megalodonte.base.components.ScreenComponent;
import megalodonte.base.state.State;
import megalodonte.components.Button;
import megalodonte.components.Scroll;
import megalodonte.components.Text;
import megalodonte.components.inputs.Input;
import megalodonte.components.layout_components.Column;
import megalodonte.props.ButtonProps;
import megalodonte.props.ColumnProps;
import megalodonte.props.InputProps;
import megalodonte.props.TextProps;
import org.json.JSONException;
import org.json.JSONObject;

public final class HomeScreen implements ScreenComponent {
    private final MainActivity app;
    private final State<String> item = State.of("");
    private final State<String> number = State.of("");
    private final State<String> items;
    private final State<String> status;

    public HomeScreen(MainActivity app) {
        this.app = app;
        this.items = State.of(summary());
        this.status = State.of(app.invalidSavedItems()
                ? "Não foi possível ler a lista salva. Toque em Reiniciar lista para começar novamente." : "");
    }

    @Override public Component render() {
        return new Scroll(new Column(new ColumnProps().paddingAll(20).spacingOf(12).fillWidth()).children(
                new Text("Lista de Compras", new TextProps().fontSize(28)),
                new Text("Organize o mercado sem perder nenhum item."),
                new Input(item, new InputProps().placeHolder("Novo item")),
                new Button("Adicionar item", new ButtonProps().fillWidth()).onClick(() -> act("add")),
                new Input(number, new InputProps().placeHolder("Número do item")),
                new Button("Marcar / desmarcar", new ButtonProps().fillWidth()).onClick(() -> act("toggle")),
                new Button("Remover item", new ButtonProps().fillWidth()).onClick(() -> act("remove")),
                new Text(status),
                new Button("Reiniciar lista", new ButtonProps().fillWidth()).onClick(() -> act("recover")),
                new Text(items)));
    }

    private void act(String action) {
        try {
            if (action.equals("recover")) {
                if (!app.invalidSavedItems()) { refresh("A lista já está disponível."); return; }
                app.recover();
                refresh("Lista reiniciada.");
                return;
            }
            if (app.invalidSavedItems()) {
                refresh("Não foi possível ler a lista salva. Toque em Reiniciar lista para começar novamente.");
                return;
            }
            String message;
            switch (action) {
                case "add" -> {
                    String name = item.get().trim();
                    if (name.isEmpty()) { refresh("Digite um item antes de adicionar."); return; }
                    app.items().put(new JSONObject().put("name", name).put("done", false));
                    item.set("");
                    message = "Item adicionado.";
                }
                case "toggle", "remove" -> {
                    int index;
                    try { index = Integer.parseInt(number.get().trim()) - 1; }
                    catch (NumberFormatException error) { refresh("Informe o número do item."); return; }
                    if (index < 0 || index >= app.items().length()) { refresh("Item não encontrado."); return; }
                    if (action.equals("remove")) { app.items().remove(index); message = "Item removido."; }
                    else {
                        JSONObject entry = app.items().getJSONObject(index);
                        entry.put("done", !entry.optBoolean("done"));
                        message = "Item atualizado.";
                    }
                }
                default -> throw new IllegalArgumentException(action);
            }
            app.persist();
            refresh(message);
        } catch (JSONException error) { throw new IllegalStateException(error); }
    }

    private String summary() {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < app.items().length(); i++) {
            JSONObject entry = app.items().optJSONObject(i);
            text.append(i + 1).append(". ").append(entry.optBoolean("done") ? "☑ " : "☐ ")
                    .append(entry.optString("name")).append('\n');
        }
        return text.isEmpty() ? "Nenhum item ainda." : text.toString();
    }

    private void refresh(String message) {
        items.set(summary());
        status.set(message);
    }
}
