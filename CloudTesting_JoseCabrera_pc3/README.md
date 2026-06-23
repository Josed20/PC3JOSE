# CloudTesting_JoseCabrera_pc3

Proyecto WebDriverIO + BrowserStack para la pregunta 5 de la PC3.

## Requisitos

- Node.js
- Cuenta BrowserStack
- APK subido a BrowserStack

## Instalar dependencias

```bash
npm install
```

## Subir APK a BrowserStack

```bash
curl -u "$BROWSERSTACK_USERNAME:$BROWSERSTACK_ACCESS_KEY" \
  -X POST "https://api-cloud.browserstack.com/app-automate/upload" \
  -F "file=@/ruta/Android.SauceLabs.Mobile.Sample.app.2.7.0.apk"
```

Copiar el valor `app_url` devuelto, por ejemplo `bs://abc123`, y usarlo como `BROWSERSTACK_APP_ID`.

## Ejecutar

```bash
export BROWSERSTACK_USERNAME="usuario"
export BROWSERSTACK_ACCESS_KEY="clave"
export BROWSERSTACK_APP_ID="bs://app-id"
export BROWSERSTACK_DEVICE="Samsung Galaxy S23"
export BROWSERSTACK_ANDROID_VERSION="13.0"
npm test
```

## Configuracion solicitada

- ProjectName: `ESAN Project - Software Testing - Cabrera Jose PC3`
- BuildName: `Sauce Labs 2.7.0`
- SessionName: `PC3 tests`
- Dispositivo: Android real en BrowserStack diferente al visto en clase.

## Casos implementados

- Exito: login, agregar producto y finalizar checkout.
- No exito: usuario bloqueado no puede iniciar sesion.
