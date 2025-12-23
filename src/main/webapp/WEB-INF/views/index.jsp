<!DOCTYPE html>
<html>
<head>
<title>add Student</title>
</head>
<body>

<h1> Book Details</h1>


<form action="/submit" method="POST">

<label>Book name :</label><br>
<input type="text" placeholder="Enter Book Name :" name="name" required><br>

<label>Author :</label><br>
<input type="text" placeholder="Author name" name="author" required><br>

<label>genre :</label><br>
<input type="text" placeholder="Enter book genre :" name="genre" required><br>

<label>Price :</label><br>
<input type="number" placeholder="Enter price:" name="price" required><br>

<button type="submit"  value="sarthak">Submit</button>


</form>

<form action="FindData.html">
  <button type="submit">Find By Id</button>
</form>



<!-- ✅ Separate button for viewing all students -->
<form action="/v" method="POST">
<button type="submit" value="vAll">View All Students</button>
</form>
</body>

</html>