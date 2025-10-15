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
        <h1 class="mt-4">Update User</h1>
        <ol class="breadcrumb mb-4">
          <li class="breadcrumb-item "><a href="/admin">Dashboard</a></li>
          <li class="breadcrumb-item active">Update</li>
        </ol>
      </div>
      <div class="container">
        <div class="row">
          <div class="col-12 ">
            <h2>Update user</h2>
            <form:form method="post" action="/admin/user/update" modelAttribute="newUser">
              <form:hidden path="id" />
  
              <div class="mb-3">
                <label for="exampleInputEmail1" class="form-label">Email address </label>
                <form:input type="email" class="form-control" id="exampleInputEmail1" path="email"
                  placeholder="Enter your email" disabled="true" />
              </div>
  
              <div class="mb-3">
                <label for="exampleInputPhoneNumber" class="form-label">Phone number</label>
                <form:input type="text" class="form-control" id="exampleInputPhoneNumber" placeholder="123456789"
                  path="phone" />
              </div>
  
              <div class="mb-3">
                <label for="exampleInputFullName" class="form-label">FullName</label>
                <form:input type="text" class="form-control" id="exampleInputFullName" placeholder="Name"
                  path="fullName" />
              </div>
  
              <div class="mb-3">
                <label for="exampleInputAddress" class="form-label">Address</label>
                <form:input type="text" class="form-control" id="exampleInputAddress" placeholder="abc" path="address" />
              </div>





                  <div class="mb-3">
                    <label for="role" class="form-label">Role</label>
                    <form:select path="role.id" class="form-select" id="role">
                      <form:options items="${roles}" itemValue="id" itemLabel="name"/>
                    </form:select>
                  </div>




  
              <button type="submit" class="btn btn-success">Update</button>
            </form:form>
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




  