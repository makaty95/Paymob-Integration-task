# **Paymob integration task**

This is a demo showing the integration with [Paymob](https://developers.paymob.com/egypt/api-reference-guide) which is a platform facilitates online payments.

## **How it works**
- A backend using a Spring boot application is being online
- Then you can talk to the backend using http methods
- The following endpoint takes the request which has the amount and billing info

    `POST /api/payment/create`
- Then the backend will send a request to pyamob using the given data and the secret key
- then you will revieve a link which have the public key and the client secret, this link will guide you to the payment form
- after payment completes, a response from paymob is sent to the spring boot application indicationg the transaction status (Failure/Scuccess).
**this last step will happen only if you setup something like [Ngrok](https://ngrok.com/) which allows your machine to recieve requests from the internet. otherwise it won't work**


## **How to run this**
- First run the Spring boot application
- Then open something like [Postman](https://www.postman.com/), or you can also use [Curl](https://curl.se/) to handle the Http requests
- send a Post request to the api at `localhost:8080/api/payment/create`
which have the body with the following singnature:

```json
{

    "amount": 1900,
    "billingData": {
        "apartment": "6",
        "first_name": "Ammar",
        "last_name": "Sadek",
        "street": "938, Al-Jadeed Bldg",
        "building": "939",
        "phone_number": "+96824480228",
        "country": "EGY",
        "email": "AmmarSadek@gmail.com",
        "floor": "1",
        "state": "Alkhuwair"
    }
    
}
```
- Then the api will return a link for you which you can open to complete the payment.
- once the payment is finished, paymob will send an http response to your spring application with status code `200` which carries all the payment info.

## **Example**
- I will open postman and send a **POST** request for `localhost:8080/api/payment/create` with this body:

```json
{

    "amount": 12900,
    "billingData": {
        "apartment": "3",
        "first_name": "Mohamed",
        "last_name": "Makaty",
        "street": "19, Ahmed bn Ali",
        "building": "31",
        "phone_number": "+1092882878",
        "country": "EGY",
        "email": "makaty@gmail.com",
        "floor": "4",
        "state": "Cairo"
    }
    
}
```

- Then after sending the request the application will pass me the checkout URL which i will use to complete the payment:

```json
{"checkoutUrl":"https://accept.paymob.com/unifiedcheckout/?publicKey=egy_pk_test_3rI9yTNuhLIYK6QbWroTjb6Jr5XVgeWk&clientSecret=egy_csk_test_ae76dc73f53815760daf6178549feb0c"}
```
- After redirecting to the link:
![checkout page](ScreenShots/checkout_empty.png)

- Then i will complete the payment:
![checkout page](ScreenShots/checkout_filled.png)

- Then after a successful payment:
![checout success](ScreenShots/checkout_success.png)

- Paymob sends a response with the payment info
![Ngrok page](ScreenShots/ngrok.png)


- My Spring application captured the response
![spring page](ScreenShots/spring1.png)
![spring page](ScreenShots/spring2.png)



