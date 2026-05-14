<jsp:include page="/WEB-INF/jsp/common/header.jsp" />
<jsp:include page="/WEB-INF/jsp/common/navbar.jsp" />

<div class="container mt-4 mb-5">
    <div class="row">
        <!-- Sidebar -->
        <div class="col-md-3 mb-4">
            <div class="list-group shadow-sm">
                <a href="${pageContext.request.contextPath}/admin/dashboard" class="list-group-item list-group-item-action active"><i class="fas fa-tachometer-alt me-2"></i> Dashboard</a>
                <a href="${pageContext.request.contextPath}/admin/departments" class="list-group-item list-group-item-action"><i class="fas fa-building me-2"></i> Departments</a>
                <a href="${pageContext.request.contextPath}/admin/doctors" class="list-group-item list-group-item-action"><i class="fas fa-user-md me-2"></i> Doctors</a>
                <a href="${pageContext.request.contextPath}/admin/patients" class="list-group-item list-group-item-action"><i class="fas fa-users me-2"></i> Patients</a>
            </div>
        </div>
        
        <!-- Main Content -->
        <div class="col-md-9">
            <h3 class="mb-4 fw-bold">Admin Dashboard</h3>
            <div class="row g-4">
                <div class="col-md-4">
                    <div class="card text-white bg-primary shadow border-0 h-100 rounded-4">
                        <div class="card-body p-4">
                            <div class="d-flex justify-content-between align-items-center">
                                <div>
                                    <h6 class="text-uppercase fw-semibold mb-1">Total Patients</h6>
                                    <h2 class="display-5 fw-bold mb-0">${totalPatients}</h2>
                                </div>
                                <i class="fas fa-users fa-3x opacity-50"></i>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="col-md-4">
                    <div class="card text-white bg-success shadow border-0 h-100 rounded-4">
                        <div class="card-body p-4">
                            <div class="d-flex justify-content-between align-items-center">
                                <div>
                                    <h6 class="text-uppercase fw-semibold mb-1">Total Doctors</h6>
                                    <h2 class="display-5 fw-bold mb-0">${totalDoctors}</h2>
                                </div>
                                <i class="fas fa-user-md fa-3x opacity-50"></i>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="col-md-4">
                    <div class="card text-white bg-warning shadow border-0 h-100 rounded-4">
                        <div class="card-body p-4">
                            <div class="d-flex justify-content-between align-items-center">
                                <div>
                                    <h6 class="text-uppercase fw-semibold mb-1">Appointments Today</h6>
                                    <h2 class="display-5 fw-bold mb-0">${todayAppointments}</h2>
                                </div>
                                <i class="fas fa-calendar-check fa-3x opacity-50"></i>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />
