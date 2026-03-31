Spring Security with Micro-Services
-----------------------------------

Start All Services :

1-> Eureka
2-> Auth Service/Security
3-> Microservices-1
4-> Microservices-2
5-> API-Gateway



----------------------------------------------------------------------
create a user : 

## post request : localhost:5555/auth/api/v1/auth/register

JSON : 

    {
        "name":"tom",
            "userName":"tom123",
            "password":"tom@123",
            "emailId":"tom@cn.com"
    }



----------------------------------------------------------------------
login as a user : 

## post request : localhost:5555/auth/api/v1/auth/login

JSON :

     "userName":"tom", "password":"tom@123"

----------------------------------------------------------------------

## Get request : localhost:5555/micro1/api/v1/ms1/message

provide Authorization: Auth Type: Bearer Token : Token (ADMIN Credential)

----------------------------------------------------------------------

## Get request : localhost:5555/micro2/getmicro2

provide Authorization: Auth Type: Bearer Token : Token (Any valid user)

----------------------------------------------------------------------

## Get request : localhost:5555/micro2/secure-api

provide Authorization: Auth Type: Bearer Token : Token (ADMIN Credential)

----------------------------------------------------------------------

## Get request : localhost:5555/micro2/message



----------------------------------------------------------------------











