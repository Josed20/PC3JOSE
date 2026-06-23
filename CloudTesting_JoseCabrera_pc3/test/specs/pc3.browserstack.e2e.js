import assert from "node:assert/strict";

const data = {
  standardUser: "standard_user",
  lockedOutUser: "locked_out_user",
  password: "secret_sauce",
  firstName: "Jose",
  lastName: "Cabrera",
  postalCode: "15023",
  productName: "Sauce Labs Bike Light",
  lockedOutError: "Sorry, this user has been locked out.",
  orderCompleteMessage: "Su orden ha sido procesada y llegara cuanto antes!"
};

describe("PC3 BrowserStack SauceLabs app", () => {
  it("exito: realiza checkout completo en Android real cloud", async () => {
    await login(data.standardUser, data.password);

    await addProductFromDetail(data.productName);
    assert.equal(await textOf(cartBadge()), "1");

    await clickAny(cartButton());
    assert.equal(await isDisplayedByText(data.productName), true);

    await clickAny(checkoutButton());
    await setValueAny(firstNameInput(), data.firstName);
    await setValueAny(lastNameInput(), data.lastName);
    await setValueAny(postalCodeInput(), data.postalCode);
    await clickAny(continueButton());

    const total = await textOf(totalLabel());
    assert.equal(total.includes("$"), true);

    await tryScrollToText("FINISH");
    await tryScrollToText("Finalizar");
    await clickAny(finishButton());

    assert.equal(await textOf(orderCompleteMessage()), data.orderCompleteMessage);
  });

  it("no exito: muestra error cuando el usuario esta bloqueado", async () => {
    await login(data.lockedOutUser, data.password);

    assert.equal(await textOf(errorMessage()), data.lockedOutError);
  });
});

async function login(username, password) {
  await setValueAny(usernameInput(), username);
  await setValueAny(passwordInput(), password);
  await clickAny(loginButton());
}

async function addProductFromDetail(productName) {
  await scrollToText(productName);
  await clickAny([`android=new UiSelector().text("${productName}")`, `//android.widget.TextView[@text="${productName}"]`]);
  await clickAny(addToCartButton());
}

function usernameInput() {
  return ["~test-Usuario", "~test-Username"];
}

function passwordInput() {
  return ["~test-Contraseña", "~test-Password"];
}

function loginButton() {
  return ["~test-LOGIN"];
}

function addToCartButton() {
  return [
    "//*[contains(@content-desc,'ADD TO CART')]",
    "//*[contains(@content-desc,'AÑADIR')]",
    "//*[contains(@content-desc,'AGREGAR')]"
  ];
}

function cartButton() {
  return ["//*[contains(@content-desc,'Cart') or contains(@content-desc,'Carrito')]"];
}

function cartBadge() {
  return ["//*[contains(@content-desc,'Cart') or contains(@content-desc,'Carrito')]//android.widget.TextView"];
}

function checkoutButton() {
  return ["//*[contains(@content-desc,'CHECKOUT') or contains(@content-desc,'Checkout') or contains(@content-desc,'FINALIZAR')]"];
}

function firstNameInput() {
  return ["~test-Nombre", "~test-First Name"];
}

function lastNameInput() {
  return ["~test-Apellido", "~test-Last Name"];
}

function postalCodeInput() {
  return ["~test-Código Postal", "~test-Zip/Postal Code"];
}

function continueButton() {
  return ["//*[contains(@content-desc,'CONTINUE') or contains(@content-desc,'Continuar')]"];
}

function finishButton() {
  return ["//*[contains(@content-desc,'FINISH') or contains(@content-desc,'Finalizar')]"];
}

function totalLabel() {
  return ["//android.widget.TextView[starts-with(@text,'Total') or contains(@text,'Total:')]"];
}

function errorMessage() {
  return ["//android.view.ViewGroup[@content-desc='test-Error message']/android.widget.TextView"];
}

function orderCompleteMessage() {
  return [
    `//android.widget.TextView[@text="${data.orderCompleteMessage}"]`,
    "//android.widget.TextView[contains(@text,'Your order has been dispatched')]"
  ];
}

async function clickAny(selectors) {
  const element = await findAny(selectors);
  await element.click();
}

async function setValueAny(selectors, value) {
  const element = await findAny(selectors);
  await element.clearValue();
  if (value) {
    await element.setValue(value);
  }
}

async function textOf(selectors) {
  const element = await findAny(selectors);
  return element.getText();
}

async function isDisplayedByText(value) {
  const element = await $(`android=new UiSelector().text("${value}")`);
  return element.isDisplayed();
}

async function scrollToText(value) {
  await $(
    `android=new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text("${value}"))`
  );
}

async function tryScrollToText(value) {
  try {
    await scrollToText(value);
  } catch {
    // The app can render final buttons in English or Spanish depending on device language.
  }
}

async function findAny(selectors) {
  let lastError;
  for (const selector of selectors) {
    try {
      const element = await $(selector);
      await element.waitForDisplayed({ timeout: 5000 });
      return element;
    } catch (error) {
      lastError = error;
    }
  }
  throw lastError;
}
