<jsp:include page="/WEB-INF/jsp/common/header.jsp" />
<jsp:include page="/WEB-INF/jsp/common/navbar.jsp" />

<!-- Hero Section -->
<div class="container py-5">
    <div class="row align-items-center">
        <div class="col-lg-6 mb-5 mb-lg-0">
            <h1 class="display-4 fw-bold mb-3">Your Health, <br><span class="text-primary">Our Priority.</span></h1>
            <p class="lead text-muted mb-4">Book appointments with top doctors effortlessly. Manage your medical records and stay on top of your health.</p>
            <div class="d-flex gap-3">
                <c:choose>
                    <c:when test="${not empty sessionScope.user}">
                        <a href="${pageContext.request.contextPath}/${sessionScope.user.role}/dashboard" class="btn btn-primary btn-lg rounded-pill px-4 shadow-sm">Go to Dashboard</a>
                    </c:when>
                    <c:otherwise>
                        <a href="${pageContext.request.contextPath}/register" class="btn btn-primary btn-lg rounded-pill px-4 shadow-sm">Book Appointment</a>
                        <a href="${pageContext.request.contextPath}/login" class="btn btn-outline-secondary btn-lg rounded-pill px-4 shadow-sm">Login</a>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
        <div class="col-lg-6 text-center">
            <!-- Dynamic Placeholder using Bootstrap Icons instead of image to ensure it works -->
            <div class="p-5 rounded-circle bg-light d-inline-block shadow" style="width: 350px; height: 350px;">
                <i class="fas fa-user-md text-primary" style="font-size: 150px; line-height: 250px;"></i>
            </div>
        </div>
    </div>
</div>

<!-- Features Section -->
<div class="bg-white py-5">
    <div class="container">
        <div class="row text-center mb-5">
            <div class="col-12">
                <h2 class="fw-bold">Why Choose CarePlus?</h2>
                <p class="text-muted">Experience healthcare management redefined.</p>
            </div>
        </div>
        <div class="row text-center g-4">
            <div class="col-md-4">
                <div class="card h-100 border-0 shadow-sm glass-card p-4">
                    <div class="text-primary mb-3"><i class="fas fa-search fa-3x"></i></div>
                    <h5 class="fw-bold">Find Top Doctors</h5>
                    <p class="text-muted">Search and filter specialized doctors based on your needs.</p>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card h-100 border-0 shadow-sm glass-card p-4">
                    <div class="text-primary mb-3"><i class="fas fa-calendar-check fa-3x"></i></div>
                    <h5 class="fw-bold">Easy Scheduling</h5>
                    <p class="text-muted">Book, reschedule or cancel appointments in just a few clicks.</p>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card h-100 border-0 shadow-sm glass-card p-4">
                    <div class="text-primary mb-3"><i class="fas fa-notes-medical fa-3x"></i></div>
                    <h5 class="fw-bold">Digital Records</h5>
                    <p class="text-muted">Access your prescriptions and medical history securely online.</p>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />
