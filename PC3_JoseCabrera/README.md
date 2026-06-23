# PC3_JoseCabrera

Proyecto Java/Maven para la Practica Calificada 3 de Prueba de Software.

## Requisitos locales

- Java 17
- Maven
- Appium Server ejecutandose en `http://127.0.0.1:4723`
- Driver Appium `uiautomator2`
- Dispositivo Android real visible con `adb devices`
- APK `Android.SauceLabs.Mobile.Sample.app.2.7.0.apk`

Colocar el APK en:

```text
src/test/resources/apps/Android.SauceLabs.Mobile.Sample.app.2.7.0.apk
```

Tambien se puede indicar otra ruta con:

```bash
APP_PATH="/ruta/Android.SauceLabs.Mobile.Sample.app.2.7.0.apk" mvn test
```

## Ejecucion

Pruebas basicas solicitadas en la pregunta 2:

```bash
mvn test -DsuiteXmlFile=testng-basic.xml
```

Framework por capas solicitado en la pregunta 4:

```bash
mvn test
```

## Variables utiles

```bash
APPIUM_URL="http://127.0.0.1:4723"
DEVICE_NAME="moto g22"
PLATFORM_VERSION="12"
APP_PATH="src/test/resources/apps/Android.SauceLabs.Mobile.Sample.app.2.7.0.apk"
```

## Casos implementados

- Exito: ordenamiento por precio menor a mayor.
- Exito: agregar producto y finalizar checkout.
- No exito: login con usuario bloqueado.
- No exito: checkout sin codigo postal.

Los textos esperados estan centralizados en `src/test/java/pc3/utils/TestData.java`.
