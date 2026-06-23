export const config = {
  user: process.env.BROWSERSTACK_USERNAME,
  key: process.env.BROWSERSTACK_ACCESS_KEY,

  specs: ["./test/specs/**/*.js"],
  maxInstances: 1,

  capabilities: [
    {
      platformName: "Android",
      "appium:deviceName": process.env.BROWSERSTACK_DEVICE || "Samsung Galaxy S23",
      "appium:platformVersion": process.env.BROWSERSTACK_ANDROID_VERSION || "13.0",
      "appium:automationName": "UiAutomator2",
      "appium:app": process.env.BROWSERSTACK_APP_ID || "bs://REEMPLAZAR_APP_ID",
      "bstack:options": {
        projectName: "ESAN Project - Software Testing - Cabrera Jose PC3",
        buildName: "Sauce Labs 2.7.0",
        sessionName: "PC3 tests",
        debug: true,
        networkLogs: true
      }
    }
  ],

  logLevel: "info",
  bail: 0,
  waitforTimeout: 15000,
  connectionRetryTimeout: 120000,
  connectionRetryCount: 3,
  services: ["browserstack"],
  framework: "mocha",
  reporters: ["spec"],

  mochaOpts: {
    ui: "bdd",
    timeout: 180000
  }
};
