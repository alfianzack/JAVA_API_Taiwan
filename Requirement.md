Make an Backend API using Java 17 and Springboot framework, stored in  memory (in-memory storage)
 - /login 
   => using email and password 
   => password must same with stored data in memory (in-memory storage)
   => error handling if password not match, email not exist
 - /register 
   => format "application/x-www-form-urlencoded"
   => input just email and password   
   => email is unique
   => password must be combination 10 character number, character, uppercase, lowercase, punctuation marks
   => add error handling  if email not registered, email is duplicate


request register 
```json
{
  "email": "test@example.com",
  "password": "mypassword"
}
```

and response 
```json
User registered successfully.
```


request login
```json
{
  "email": "test@example.com",
  "password": "mypassword"
}
```

and response 
```json
Login successful
```

