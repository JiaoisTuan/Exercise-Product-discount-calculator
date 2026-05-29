<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Product Discount </title>
    <link rel="stylesheet" href="Style.css">

</head>
<body>
<h2>Product Discount Calculator</h2>
<form action="/display-discount" method="post">
    <div id="from-calc">
    <label>Product Description :</label>
    <input type="text" name="description" placeholder="Description your Product">
        <label>List Price :</label>
        <input type="number" name="Listprice">
        <label>Discount Percent : </label>
        <input type="number" name="Discountpercent">
        <input type="submit" id="submit" value="submit">
    </div>
</form>
</body>
</html>