<%@ page language="java" contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Result</title>

<style>

body{
font-family:Arial;
background:#f4f4f4;
}

.container{
width:60%;
margin:50px auto;
background:white;
padding:30px;
border-radius:10px;
box-shadow:0px 0px 10px gray;
}

h1{
color:red;
}

.result{
font-size:24px;
font-weight:bold;
margin-top:20px;
}

a{
text-decoration:none;
background:red;
color:white;
padding:10px 15px;
border-radius:5px;
}

</style>

</head>

<body>

<div class="container">

<h1>Analysis Result</h1>

<h3>Entered Message:</h3>

<p>
<%= request.getAttribute("message") %>
</p>

<div class="result-card">
    <%= request.getAttribute("result") %>
</div>
<h2>
Risk Score :
<%= request.getAttribute("score") %>/100
</h2>
<br><br>
<h3>Safety Recommendation</h3>

<p>
<%= request.getAttribute("recommendation") %>
</p>

<a href="index.html">Analyze Another Message</a>

</div>

</body>
</html>