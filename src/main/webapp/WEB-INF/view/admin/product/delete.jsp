<%@page contentType="text/html" pageEncoding="UTF-8" %>
  <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    <%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>User</title>
  <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
      <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet"
        crossorigin="anonymous">
      <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"
        crossorigin="anonymous"></script>
        <link href="https://cdn.jsdelivr.net/npm/simple-datatables@7.1.2/dist/style.min.css" rel="stylesheet" />
        <link href="/css/styles.css" rel="stylesheet" />
        <script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js" crossorigin="anonymous"></script>
</head>

<body>
  <jsp:include page="../layout/header.jsp"/>

<div id="layoutSidenav">
  <jsp:include page="../layout/sidebar.jsp"/>

  <div id="layoutSidenav_content">
    <main>
      <div class="container-fluid px-4">
        <h1 class="mt-4">Product delete</h1>
        <ol class="breadcrumb mb-4">
          <li class="breadcrumb-item "><a href="/admin">Dashboard</a></li>
          <li class="breadcrumb-item active">Delete</li>
        </ol>
      </div>
  
  
      <div class="container">
        <div class="row">
          <div class="col-12 mx-auto">
            <div class="d-flex justify-content-left mt-5">
              <h3> Delete User</h3>
            </div>
            <div class="card mt-5" style="width: 60%;">
              <div class="card-header">
                Information Product
              </div>
              <ul class="list-group list-group-flush">
                  <li class="list-group-item">Id: ${id}</li>
                  <li class="list-group-item">Name: ${product.name}</li>
                  <li class="list-group-item">price: ${product.price}</li>
                  <li class="list-group-item">detaildesc: ${product.detaildesc}</li>
                  <li class="list-group-item">shortDesc: ${product.shortDesc}</li>
                  <li class="list-group-item">quantity: ${product.quantity}</li>
                  <li class="list-group-item">factory: ${product.factory}</li>
                  <li class="list-group-item">target: ${product.target}</li>
                  <li class="list-group-item">image: ${product.image}</li>
              </ul>
            </div>
            <form:form action="/admin/product/delete" modelAttribute="product">
              <form:hidden path="id" />
              <button class="btn btn-danger mt-2">Delete</button>
            </form:form>
          </div>
  
        </div>
      </div>
  
  
  </div>
  
  </main>

    <jsp:include page="../layout/footer.jsp"/>
  </div>
</div>
  
  </div>
  
      <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js" crossorigin="anonymous"></script>
        <script src="js/scripts.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/2.8.0/Chart.min.js" crossorigin="anonymous"></script>
</body>
</html>



