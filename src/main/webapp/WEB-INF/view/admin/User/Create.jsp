<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Create User</title>
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
      <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet"
        crossorigin="anonymous">
      <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"
        crossorigin="anonymous"></script>
        <link href="https://cdn.jsdelivr.net/npm/simple-datatables@7.1.2/dist/style.min.css" rel="stylesheet" />
        <link href="/css/styles.css" rel="stylesheet" />
        <script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js" crossorigin="anonymous"></script>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
        <script>
      $(document).ready(() => {
      const avatarFile = $("#avatarFile");
      avatarFile.change(function (e) {
      const imgURL = URL.createObjectURL(e.target.files[0]);
      $("#avatarPreview").attr("src", imgURL).css("display", "block");
    });
  });
</script>
</head>

<body>
  <jsp:include page="../layout/header.jsp"/>

  <div id="layoutSidenav">
    <jsp:include page="../layout/sidebar.jsp"/>

    <div id="layoutSidenav_content">
      <main class="container-fluid px-0">
        <!-- header + breadcrumb (giữ ở trên) -->
        <div class="page-header px-3">
          <h1 class="mt-3">Manage User</h1>
          <ol class="breadcrumb mb-0">
            <li class="breadcrumb-item"><a href="/admin">Dashboard</a></li>
            <li class="breadcrumb-item active">User</li>
          </ol>
        </div>

      <div class="container">
        <div class="col-6">
            <div class="card-area">
          <div class="login-card ">
            <h2>Create User</h2>

            <form:form method="post" action="/admin/user/create" modelAttribute="newUser" enctype="multipart/form-data">
              <div class="mb-3">
                <c:set var="errorEmail">
                    <form:errors path="email" cssClass="invalid-feedback"></form:errors>
                </c:set>
                <label class="form-label">Email address</label>
                <form:input path="email" type="email" class="form-control ${not empty errorEmail ? 'is-invalid' :''} " placeholder="Enter your email" />
                <form:errors path="email" cssClass="invalid-feedback"></form:errors>
              </div>

              <div class="mb-3">
                <c:set var="errorPassword">
                    <form:errors path="password" cssClass="invalid-feedback"></form:errors>
                </c:set>
                <label class="form-label">Password</label>
                <form:password path="password" class="form-control ${not empty errorPassword ? 'is-invalid' :''} " placeholder="Enter your password" />
                ${errorPassword}
              </div>

              <div class="mb-3">
                <label class="form-label">Phone number</label>
                <form:input path="phone" type="text" class="form-control" placeholder="123456789" />
              </div>

              <div class="mb-3">
                  <c:set var="errorFullName">
                    <form:errors path="fullName" cssClass="invalid-feedback"></form:errors>
                </c:set>
                <label class="form-label">Full name</label>
                <form:input path="fullName" type="text" class="form-control ${not empty errorFullName ? 'is-invalid' :''} " placeholder="Name" />${errorPassword}
              </div>

              <div class="mb-3">
                <label class="form-label">Address</label>
                <form:input path="address" type="text" class="form-control" placeholder="Address" />
              </div>

              <div class="mb-3">
                <label class="form-label">Role:</label>
                <form:select name="" id="" class="form-select" path="role.id">
                  <form:option value="1">ADMIN</form:option>
                  <form:option value="2">USER</form:option>
                </form:select>
              </div>


              <div class="mb-3">
                  <label class="form-label" for="avatarFile">Avatar:</label>
                  <form:input path="" type="file" class="form-control" id="avatarFile" 
                              accept=".png,.jpg,.jpeg"
                              name="fileimage"
                              />
                </div>

                <div class="mb-3">
                  <img style="max-height: 250px; display: none;" src="" alt="Avatar preview" id="avatarPreview">
                </div>

              <button type="submit" class="btn btn-primary">Register</button>
            </form:form>

          </div><!-- /.login-card -->
        </div><!-- /.card-area -->
        </div>
      </div>

      </main>

      <jsp:include page="../layout/footer.jsp"/>
    </div><!-- /#layoutSidenav_content -->
  </div><!-- /#layoutSidenav -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js" crossorigin="anonymous"></script>
        <script src="js/scripts.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/2.8.0/Chart.min.js" crossorigin="anonymous"></script>
</body>
</html>
