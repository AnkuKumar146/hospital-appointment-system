<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/jsp/common/header.jsp" />
<jsp:include page="/WEB-INF/jsp/common/navbar.jsp" />

<div class="container mt-4 mb-5">
    <div class="row">
        <!-- Sidebar -->
        <div class="col-md-3 mb-4">
            <div class="list-group shadow-sm">
                <a href="${pageContext.request.contextPath}/patient/dashboard" class="list-group-item list-group-item-action"><i class="fas fa-tachometer-alt me-2"></i> Dashboard</a>
                <a href="${pageContext.request.contextPath}/patient/search" class="list-group-item list-group-item-action active"><i class="fas fa-search me-2"></i> Find Doctors</a>
                <a href="${pageContext.request.contextPath}/patient/appointments" class="list-group-item list-group-item-action"><i class="fas fa-calendar-alt me-2"></i> My Appointments</a>
            </div>
        </div>
        
        <!-- Main Content -->
        <div class="col-md-9">
            <h3 class="fw-bold mb-4">Find & Book a Doctor</h3>

            <!-- Search Form -->
            <div class="card glass-card shadow-sm border-0 mb-4 p-4">
                <form action="${pageContext.request.contextPath}/patient/search" method="get" class="row g-3">
                    <div class="col-md-5">
                        <label class="form-label fw-semibold">Doctor Name</label>
                        <input type="text" name="name" class="form-control" placeholder="Search by name" value="${param.name}">
                    </div>
                    <div class="col-md-5">
                        <label class="form-label fw-semibold">Specialization (Department)</label>
                        <select name="department_id" class="form-select">
                            <option value="">All Departments</option>
                            <c:forEach var="dept" items="${departments}">
                                <option value="${dept.id}" ${param.department_id == dept.id ? 'selected' : ''}>${dept.name}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="col-md-2 d-flex align-items-end">
                        <button type="submit" class="btn btn-primary w-100"><i class="fas fa-search"></i> Search</button>
                    </div>
                </form>
            </div>

            <!-- Doctor List -->
            <div class="row g-4">
                <c:forEach var="doc" items="${doctors}">
                    <div class="col-md-6">
                        <div class="card glass-card shadow-sm border-0 h-100">
                            <div class="card-body">
                                <div class="d-flex align-items-center mb-3">
                                    <div class="bg-primary text-white rounded-circle d-flex justify-content-center align-items-center me-3" style="width: 50px; height: 50px; font-size: 1.2rem;">
                                        <i class="fas fa-user-md"></i>
                                    </div>
                                    <div>
                                        <h5 class="card-title fw-bold mb-0">Dr. ${doc.firstName} ${doc.lastName}</h5>
                                        <span class="badge bg-info text-dark">${doc.departmentName}</span>
                                    </div>
                                </div>
                                <p class="text-muted mb-2"><i class="fas fa-graduation-cap me-2 w-15px"></i> ${doc.qualification} (${doc.experienceYears} Years Exp)</p>
                                <p class="text-muted mb-3"><i class="fas fa-money-bill-wave me-2 w-15px"></i> Consulting Fee: $${doc.consultationFee}</p>
                                <a href="${pageContext.request.contextPath}/patient/book?doctor_id=${doc.id}" class="btn btn-outline-primary w-100 fw-bold rounded-pill">Book Appointment</a>
                            </div>
                        </div>
                    </div>
                </c:forEach>
                <c:if test="${empty doctors}">
                    <div class="col-12">
                        <div class="alert alert-warning text-center">No doctors found matching your criteria.</div>
                    </div>
                </c:if>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />
