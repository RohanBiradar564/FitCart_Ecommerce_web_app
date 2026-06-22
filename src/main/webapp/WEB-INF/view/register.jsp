<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>

<title>Register - FitCart</title>

<link rel='stylesheet' href='assets/css/home.css'>

<style>

body{
font-family:Arial;
background:#f5f5f5;
display:flex;
justify-content:center;
align-items:center;
height:100vh;
margin:0;
}

.register-box{
background:white;
padding:40px;
width:400px;
border-radius:12px;
box-shadow:0 0 10px rgba(0,0,0,0.1);
}

h2{
text-align:center;
margin-bottom:25px;
}

input{
width:100%;
padding:12px;
margin-bottom:15px;
border:1px solid #ccc;
border-radius:8px;
}

button{
width:100%;
padding:12px;
background:#6c5ce7;
color:white;
border:none;
border-radius:8px;
font-size:16px;
cursor:pointer;
}

.error{
color:red;
text-align:center;
margin-bottom:15px;
}

.success{
color:green;
text-align:center;
margin-bottom:15px;
}

.link{
text-align:center;
margin-top:15px;
}

a{
text-decoration:none;
color:#6c5ce7;
}

</style>

</head>

<body>

<div class='register-container'>

<div class='register-box'>

<h1 class='register-title'>
Create Account
</h1>

<div class='message'>
${message}
</div>

<form method='post' action='register'>

<div class='input-box'>
<input type='text'
name='name'
placeholder='Enter Full Name'
required>
</div>

<div class='input-box'>
<input type='email'
name='email'
placeholder='Enter Email'
required>
</div>

<div class='input-box'>
<input type='password'
name='password'
placeholder='Create Password'
required>
</div>

<button class='register-btn'>
Create Account
</button>

</form>

<div class='login-link'>

Already have an account?

<a href='login'>
Login
</a>

</div>

</div>

</div>

</body>
</html>
