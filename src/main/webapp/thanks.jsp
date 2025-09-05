<!doctype html>



<html>
<head>
    <meta charset="utf-8">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="css/main.css" type="text/css"/>
</head>

<body>
    <h1>Thanks for doing our survey</h1>
    <h2>You are using do Post method</h2>

    <p>Here is the information that you entered:</p>

    <label>Email:</label>
    <span>${user.email}</span><br>
    <label>First Name:</label>
    <span>${user.firstName}</span><br>
    <label>Last Name:</label>
    <span>${user.lastName}</span><br>
    <label>Date of birth:</label>
    <span>${user.dob}</span><br>
    <label>You heard us by:</label>
    <span>${user.choice}</span><br>
    <label>You want to announce to you:</label>
    <span>${user.announce}</span><br>
    <label>Contact with you by:</label>
    <span>${user.contact}</span><br>
<p>Thanks for complete the form, please return by pressing this return button.</p>

    <form action="" method="get">
        <input type="hidden" name="action" value="join">
        <input type="submit" value="Return">
    </form>

</body>
</html>
