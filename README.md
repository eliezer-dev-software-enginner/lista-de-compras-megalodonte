# Lista de Compras

Megalodonte Android shopping list sample built with native Megalodonte
components. It targets Android 15 (API 35).

## Behavior

- Add items, mark or unmark them by displayed number, and remove them.
- The list is stored on the device with Android `SharedPreferences`.
- If saved data cannot be read, the app offers a reset action.

The screen is implemented in Java with Megalodonte components rendered by the
Android bridge.

## Build and run

This project requires JDK 17, Android SDK Platform 35, and local checkouts of the
Megalodonte Android framework and its required libraries as configured in
[`settings.gradle.kts`](settings.gradle.kts).

From the project root:

```sh
./gradlew :app:assembleDebug :app:lintDebug :app:check
```

The debug APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.

## Aviso de Propriedade Intelectual e Restrições de Uso

Este software é protegido por direitos de propriedade intelectual. Sua utilização
não implica a transferência de quaisquer direitos sobre seu código-fonte,
arquitetura, identidade visual, funcionalidades ou demais materiais que o compõem.

Salvo mediante autorização expressa do autor ou nas hipóteses permitidas pela
legislação aplicável, é estritamente proibido:

- Realizar engenharia reversa, descompilação ou desmontagem do software;
- Extrair, modificar ou reproduzir seu código-fonte indevidamente;
- Replicar, copiar, clonar ou distribuir, total ou parcialmente, seus materiais proprietários;
- Remover, alterar ou ocultar os créditos de autoria e avisos de propriedade intelectual;
- Apropriar-se de seus materiais ou reivindicar indevidamente a autoria sobre eles.

Qualquer reprodução ou utilização autorizada deverá preservar os devidos créditos
ao autor original. A simples atribuição de autoria não substitui a necessidade
de autorização prévia.

O descumprimento destas disposições poderá resultar nas medidas legais cabíveis.

### Autoria e Créditos

**Autor e desenvolvedor:** Eliezer Assunção de Paulo

**GitHub:** [eliezer-dev-software-enginner](https://github.com/eliezer-dev-software-enginner)

---

© 2026 Eliezer Assunção de Paulo. Todos os direitos reservados.
