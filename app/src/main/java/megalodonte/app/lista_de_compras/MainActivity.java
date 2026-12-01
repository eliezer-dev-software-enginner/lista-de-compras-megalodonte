package megalodonte.app.lista_de_compras;

import megalodonte.android.bridge.MegalodonteActivity;
import megalodonte.application.MegalodonteApp;
import megalodonte.base.theme.ThemeManager;
import megalodonte.theme.DefaultTheme;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class MainActivity extends MegalodonteActivity {
    private JSONArray items;
    private boolean invalidSavedItems;

    @Override protected void main() {
        ThemeManager.setTheme(new DefaultTheme());
        try {
            items = new JSONArray(getPreferences(0).getString("items", "[]"));
            for (int i = 0; i < items.length(); i++) {
                JSONObject item = items.getJSONObject(i);
                if (!(item.opt("name") instanceof String) || !(item.opt("done") instanceof Boolean)) {
                    throw new JSONException("Invalid shopping item");
                }
            }
        } catch (JSONException error) {
            invalidSavedItems = true;
            items = new JSONArray();
        }
        MegalodonteApp.run(context -> context.useView(new HomeScreen(this)));
    }

    JSONArray items() { return items; }

    boolean invalidSavedItems() { return invalidSavedItems; }

    void recover() {
        getPreferences(0).edit().putString("items", "[]").apply();
        invalidSavedItems = false;
    }

    void persist() { getPreferences(0).edit().putString("items", items.toString()).apply(); }
}
