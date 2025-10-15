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
          <h1 class="mt-3">Manage Product</h1>
          <ol class="breadcrumb mb-0">
            <li class="breadcrumb-item"><a href="/admin">Dashboard</a></li>
            <li class="breadcrumb-item active">Product</li>
          </ol>
        </div>

      <div class="container">
        <div class="col-6">
            <div class="card-area">
          <div class="login-card ">
            <h2>Create Product</h2>

            <form:form method="post" class="row " action="/admin/product/create" modelAttribute="newProduct" enctype="multipart/form-data">
            
              <div class="mb-3 col-12 col-md-6">
                <label class="form-label">Name:</label>
                <form:input path="name" type="text" class="form-control"  />
              </div> 

              <div class="mb-3 col-12 col-md-6">
                <label class="form-label">Price:</label>
                <form:input path="price" type="number" class="form-control"  />
              </div> 
              
              <div class="mb-3 col-12 col-md-6">
                <label class="form-label">Description:</label>
                <form:input path="detaildesc" type="text" class="form-control"  />
              </div> 
              
              <div class="mb-3 col-12 col-md-6">
                <label class="form-label">Description:</label>
                <form:input path="quantity" type="number" class="form-control"  />
              </div>
              

              <div class="mb-3 col-12 col-md-6">
                <label class="form-label">Factory:</label>
                <form:select class="form-select" path="factory">
                <form:option value="APPLE" >Apple (MacBook)</form:option>
                <form:option value="ASUS">Asus</form:option>
                <form:option value="LENOVO" > Lenovo</form:option>
                <form:option value="DELL">Dell</form:option>
                <form:option value="LG">LG</form:option>
                <form:option value="ACER">Acer</form:option>
                </form:select>
              </div>

              <div class="mb-3 col-12 col-md-6">
                <label class="form-label">Target:</label>
                <form:select class="form-select" path="target">
                  <form:option value="GAMING">Gaming</form:option>
                  <form:option value="SINHVIEN-VANPHONG">Sinh viên -Văn phòng</form:option>
                  <form:option value="THIET-KE-DO-HOA">Thiết kế đồ họa</form:option>
                  <form:option value="MONG-NHE">Mỏng nhẹ</form:option>
                  <form:option value="DOANH-NHAN">Doanh nhân</form:option>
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
