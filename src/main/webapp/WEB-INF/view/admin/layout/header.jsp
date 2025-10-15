<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<nav class="sb-topnav navbar navbar-expand navbar-dark bg-dark">
            <!-- Navbar Brand-->
            <a class="navbar-brand ps-3" href="/admin">Laptop Shop</a>
            <!-- Sidebar Toggle-->
            <button class="btn btn-link btn-sm order-1 order-lg-0 me-4 me-lg-0" id="sidebarToggle" href="#!"><i class="fas fa-bars"></i></button>
            <!-- Navbar Search-->
            <form class="d-none d-md-inline-block form-inline ms-auto me-0 me-md-3 my-2 my-md-0">
                <div class="input-group">
                  <h2 class="form-control mt-2">IT Shop</h2>
                </div>
            </form>
            <!-- Navbar-->
            <div class="d-flex m-3 me-0">
                            <c:if test="${not empty pageContext.request.userPrincipal}">
                            <div class="dropdown my-auto">
                                <a href="#" class="dropdown" role="button" id="dropdownMenuLink" data-bs-toggle="dropdown" aria-expanded="false"
                                    data-bs-toggle="dropdown" aria-expanded="false">
                                    <i class="fas fa-user fa-2x"></i>
                                </a>
                            
                                <ul class="dropdown-menu dropdown-menu-end p-4" aria- labelledby="dropdownMenuLink">
                            
                                    <li class="d-flex align-items-center flex-column" style="min-width: 300px;">
                                        <img style="width: 150px; height: 150px; border-radius: 50%; overflow: hidden;"
                                            src="/images/product/1711078092373-asus-01.png" />
                                        <div class="text-center my-3">
                                            <c:out value="${pageContext.request.userPrincipal.name}"></c:out>
                                        </div>
                                    </li>
                                    <li><a class="dropdown-item" href="#">Quản lý tài khoản</a></li>
                                    <li><a class="dropdown-item" href="#">Lịch sử mua hàng</a></li>
                                    <li>
                                        <hr class="dropdown-divider">
                                    </li>
                                    <li>
                                        <form action="/logout" method="post">
                                            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
                                            <button class="dropdown-item" >Đăng xuất</button>
                                        </form>
                                    </li>
                                </ul>
                            </div>
                            </c:if>
                            <c:if test="${ empty pageContext.request.userPrincipal}">
                                <a href="/login" class="position-relative me-4 my-auto">
                                <h3 class="border-radius 1px">Đăng nhập</h3>
                            </a>
                            </c:if>
                        </div>
        </nav>