# Practica Calificada 3 - Prueba de Software

**Alumno:** Jose Cabrera  
**Proyecto local:** PC3_JoseCabrera  
**Proyecto cloud:** CloudTesting_JoseCabrera_pc3  
**Aplicacion:** Android.SauceLabs.Mobile.Sample.app.2.7.0.apk  
**Frameworks:** Appium, Java, Maven, TestNG, WebDriverIO, BrowserStack  

---

## 1. Preparacion de ambiente de pruebas

Se configuro un dispositivo Android real para ser detectado por el sistema operativo y por Appium.

**Herramientas configuradas**

- Android SDK / ADB.
- Appium Server.
- Driver UiAutomator2.
- Vysor.
- Appium Inspector.
- APK SauceLabs Mobile Sample 2.7.0.

**Evidencias a insertar**

| Evidencia | Archivo sugerido |
|---|---|
| Dispositivo detectado por ADB | `evidencias/01_ambiente/adb_devices.png` |
| Dispositivo conectado en Vysor | `evidencias/01_ambiente/vysor_dispositivo.png` |
| Appium Server ejecutandose | `evidencias/01_ambiente/appium_server.png` |
| Appium Inspector ejecutandose | `evidencias/01_ambiente/appium_inspector.png` |
| Capabilities de la app | `evidencias/01_ambiente/capabilities.png` |

**Capabilities usadas**

```json
{
  "platformName": "Android",
  "appium:automationName": "UiAutomator2",
  "appium:deviceName": "moto g22",
  "appium:platformVersion": "12",
  "appium:appPackage": "com.swaglabsmobileapp",
  "appium:appActivity": "com.swaglabsmobileapp.MainActivity"
}
```

---

## 2. Diseno de framework y casos de prueba automatizados

Se creo el proyecto Maven `PC3_JoseCabrera` en Java con TestNG y Appium.

**Ubicacion del proyecto**

```text
PC3pruevadesoftware/PC3/PC3_JoseCabrera
```

**Casos automatizados basicos**

| ID | Tipo | Caso | Validacion con Assert.assertEquals |
|---|---|---|---|
| PC3-LOCAL-01 | Exito | Ordenar productos por precio menor a mayor | Primer precio visible igual a `$7.99` |
| PC3-LOCAL-02 | Exito | Agregar producto y finalizar checkout | Mensaje final igual a `Su orden ha sido procesada y llegara cuanto antes!` |
| PC3-LOCAL-03 | No exito | Iniciar sesion con `locked_out_user` | Mensaje igual a `Sorry, this user has been locked out.` |
| PC3-LOCAL-04 | No exito | Continuar checkout sin codigo postal | Mensaje igual a `Postal Code is required` |

**Comando de ejecucion de pruebas basicas**

```bash
mvn test -DsuiteXmlFile=testng-basic.xml
```

**Evidencias a insertar**

| Evidencia | Archivo sugerido |
|---|---|
| Proyecto Maven en IntelliJ | `evidencias/02_framework_basico/proyecto_intellij.png` |
| Codigo de pruebas basicas | `evidencias/02_framework_basico/codigo_tests_basicos.png` |
| `pom.xml` con dependencias | `evidencias/02_framework_basico/pom_xml.png` |

---

## 3. Ejecucion de casos de prueba

Los casos fueron ejecutados automaticamente en un dispositivo Android real conectado a Appium.

**Comando**

```bash
mvn test -DsuiteXmlFile=testng-basic.xml
```

**Evidencias a insertar**

| Evidencia | Archivo sugerido |
|---|---|
| Video de ejecucion en dispositivo real | `evidencias/03_ejecucion_local/video_ejecucion_local.mp4` |
| Consola con resultado de pruebas | `evidencias/03_ejecucion_local/resultado_consola.png` |
| Reporte TestNG/Surefire | `evidencias/03_ejecucion_local/reporte_testng.png` |

---

## 4. Mejora del framework usando agente IA

Se utilizo un agente IA para mejorar el proyecto agregando separacion por capas.

**Prompt usado**

```text
Mejora este framework Appium Java Maven para la PC3 agregando capas tests, pages/screens, drivers y utils. Mantener los 4 casos de prueba con TestNG y Assert.assertEquals.
```

**Estructura final**

```text
src/test/java/pc3/
  basic/
    SauceLabsBasicTest.java
  drivers/
    DriverManager.java
  pages/
    BaseScreen.java
    LoginPage.java
    ProductsPage.java
    CartPage.java
    CheckoutPage.java
  tests/
    BaseTest.java
    ProductTests.java
    CheckoutSuccessTests.java
    LoginNegativeTests.java
    CheckoutNegativeTests.java
  utils/
    TestData.java
    WaitUtils.java
```

**Comando de ejecucion del framework por capas**

```bash
mvn test
```

**Evidencias a insertar**

| Evidencia | Archivo sugerido |
|---|---|
| Uso del agente IA en IntelliJ | `evidencias/04_framework_capas_ia/agente_ia.png` |
| Estructura por capas | `evidencias/04_framework_capas_ia/estructura_capas.png` |
| Pages/Screens | `evidencias/04_framework_capas_ia/pages.png` |
| Drivers y Utils | `evidencias/04_framework_capas_ia/drivers_utils.png` |
| Ejecucion por capas exitosa | `evidencias/04_framework_capas_ia/ejecucion_capas.png` |

---

## 5. Cloud Mobile Testing con BrowserStack y WebDriverIO

Se creo el proyecto `CloudTesting_JoseCabrera_pc3` para ejecutar pruebas en un dispositivo Android real en BrowserStack.

**Ubicacion del proyecto**

```text
PC3pruevadesoftware/PC3/CloudTesting_JoseCabrera_pc3
```

**Configuracion BrowserStack solicitada**

| Campo | Valor |
|---|---|
| ProjectName | `ESAN Project - Software Testing - Cabrera Jose PC3` |
| BuildName | `Sauce Labs 2.7.0` |
| SessionName | `PC3 tests` |
| Dispositivo | Android real en la nube diferente al visto en clase |

**Casos automatizados cloud**

| ID | Tipo | Caso | Validacion |
|---|---|---|---|
| PC3-CLOUD-01 | Exito | Checkout completo | Total visible y mensaje final esperado |
| PC3-CLOUD-02 | No exito | Usuario bloqueado | Mensaje de error esperado |

**Comando de ejecucion**

```bash
npm test
```

**Evidencias a insertar**

| Evidencia | Archivo sugerido |
|---|---|
| Proyecto WebDriverIO | `evidencias/05_browserstack/proyecto_wdio.png` |
| Codigo de pruebas cloud | `evidencias/05_browserstack/codigo_cloud.png` |
| Build en BrowserStack | `evidencias/05_browserstack/build_browserstack.png` |
| Sesiones ejecutadas | `evidencias/05_browserstack/sesiones_browserstack.png` |
| Resultado de caso exitoso | `evidencias/05_browserstack/caso_exito.png` |
| Resultado de caso no exitoso | `evidencias/05_browserstack/caso_no_exito.png` |

---

## 6. Laboratorios realizados en el curso

Se adjuntan evidencias de los laboratorios realizados durante el curso, incluyendo el laboratorio de pruebas automatizadas moviles con Appium.

**Referencia local**

```text
PC3pruevadesoftware/Laboratorio_Appium_MotoG22.md
PC3pruevadesoftware/lab_appium/Laboratorio_Appium_MotoG22.md
```

**Evidencias a insertar**

| Evidencia | Archivo sugerido |
|---|---|
| Laboratorio Appium | `evidencias/06_laboratorios/lab_appium.png` |
| Laboratorio DevOps Testing | `evidencias/06_laboratorios/lab_devops.png` |
| Otros laboratorios | `evidencias/06_laboratorios/otros_labs.png` |

---

## Checklist final antes de entregar

- [ ] APK ubicado en el proyecto local o ruta `APP_PATH` configurada.
- [ ] Appium Server ejecutandose.
- [ ] Dispositivo visible con `adb devices`.
- [ ] Pruebas basicas ejecutadas.
- [ ] Video local grabado.
- [ ] Framework por capas ejecutado.
- [ ] APK subido a BrowserStack.
- [ ] Pruebas cloud ejecutadas.
- [ ] Screenshots completos insertados.
- [ ] Informe exportado a Word o PDF.


---

## Anexo de capturas generadas

Estas capturas se generaron desde archivos y salidas reales del repositorio local. Las capturas de Appium/Vysor/ejecucion real estan marcadas como pendientes porque deben tomarse desde la VM con el dispositivo conectado.

### Repositorio GitHub

![Repositorio GitHub](evidencias/02_framework_basico/repositorio_github.png)

### Proyecto Maven en IntelliJ

![Proyecto Maven en IntelliJ](evidencias/02_framework_basico/proyecto_intellij.png)

### Dependencias Maven

![Dependencias Maven](evidencias/02_framework_basico/pom_xml.png)

### Codigo de pruebas basicas - parte 1

![Codigo de pruebas basicas - parte 1](evidencias/02_framework_basico/codigo_tests_basicos_1.png)

### Codigo de pruebas basicas - parte 2

![Codigo de pruebas basicas - parte 2](evidencias/02_framework_basico/codigo_tests_basicos_2.png)

### Estructura por capas

![Estructura por capas](evidencias/04_framework_capas_ia/estructura_capas.png)

### Pages / Screens

![Pages / Screens](evidencias/04_framework_capas_ia/pages.png)

### Drivers y Utils

![Drivers y Utils](evidencias/04_framework_capas_ia/drivers_utils.png)

### Tests por capas

![Tests por capas](evidencias/04_framework_capas_ia/tests_capas.png)

### Proyecto WebDriverIO

![Proyecto WebDriverIO](evidencias/05_browserstack/proyecto_wdio.png)

### Configuracion BrowserStack

![Configuracion BrowserStack](evidencias/05_browserstack/browserstack_config.png)

### Codigo cloud - parte 1

![Codigo cloud - parte 1](evidencias/05_browserstack/codigo_cloud_1.png)

### Codigo cloud - parte 2

![Codigo cloud - parte 2](evidencias/05_browserstack/codigo_cloud_2.png)

### Entregable generado

![Entregable generado](evidencias/06_laboratorios/entregable_generado.png)

### Laboratorio Appium documentado

![Laboratorio Appium documentado](evidencias/06_laboratorios/lab_appium_documentado.png)

### Ambiente Appium pendiente de VM

![Ambiente Appium pendiente de VM](evidencias/01_ambiente/capturas_pendientes_vm.png)

### Ejecucion local pendiente de VM

![Ejecucion local pendiente de VM](evidencias/03_ejecucion_local/capturas_pendientes_ejecucion.png)
