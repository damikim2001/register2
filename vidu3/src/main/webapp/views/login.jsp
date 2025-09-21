<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<form action="login" method="post">
	<h2>Tạo tài khoản mới</h2>
	<c:if test="${alert != null}">
		<h3 class="alert alert-danger">${alert}</h3>
	</c:if>
	<section>
		<label class="input login-input">
			<div class="input-group">
				<span class="input-group-addon"><i class="fa fa-user"></i></span> <input
					type="text" placeholder="Tài khoản" name="username">
			</div>
		</label> <label class="input login-input">
			<div class="input-group">
				<span class="input-group-addon"><i class="fa fa-key"></i></span> <input
					type="password" placeholder="Mật khẩu" name="password">
			</div>
		</label> <label class="input login-input">
			<div class="input-group">
				<span class="input-group-addon"><i class="fa fa-sign-in"></i></span>
				<input type="submit" value="login">
			</div>
			<p>
				Bạn chưa có tài khoản? <a href="register">Đăng ký ngay</a>
			</p>

		</label>
	</section>
</form>