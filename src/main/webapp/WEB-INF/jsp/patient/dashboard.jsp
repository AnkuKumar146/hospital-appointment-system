<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/jsp/common/header.jsp" />
<jsp:include page="/WEB-INF/jsp/common/navbar.jsp" />

<div class="container mt-4 mb-5">
    <div class="row">
        <!-- Sidebar -->
        <div class="col-md-3 mb-4">
            <div class="list-group shadow-sm">
                <a href="${pageContext.request.contextPath}/patient/dashboard" class="list-group-item list-group-item-action active"><i class="fas fa-tachometer-alt me-2"></i> Dashboard</a>
                <a href="${pageContext.request.contextPath}/patient/search" class="list-group-item list-group-item-action"><i class="fas fa-search me-2"></i> Find Doctors</a>
                <a href="${pageContext.request.contextPath}/patient/appointments" class="list-group-item list-group-item-action"><i class="fas fa-calendar-alt me-2"></i> My Appointments</a>
            </div>
        </div>
        
        <!-- Main Content -->
        <div class="col-md-9">
            <h3 class="mb-4 fw-bold">Patient Dashboard</h3>
            
            <div class="row g-4 mb-4">
                <div class="col-md-6">
                    <div class="card text-white bg-primary shadow border-0 h-100 rounded-4">
                        <div class="card-body p-4">
                            <div class="d-flex justify-content-between align-items-center">
                                <div>
                                    <h6 class="text-uppercase fw-semibold mb-1">Total Appointments</h6>
                                    <h2 class="display-5 fw-bold mb-0">${totalAppointments}</h2>
                                </div>
                                <i class="fas fa-notes-medical fa-3x opacity-50"></i>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="col-md-6">
                    <div class="card text-white bg-info shadow border-0 h-100 rounded-4">
                        <div class="card-body p-4">
                            <div class="d-flex justify-content-between align-items-center">
                                <div>
                                    <h6 class="text-uppercase fw-semibold mb-1">Upcoming Appointments</h6>
                                    <h2 class="display-5 fw-bold mb-0">${upcomingCount}</h2>
                                </div>
                                <i class="fas fa-calendar-check fa-3x opacity-50"></i>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <h5 class="fw-bold mb-3 mt-4">Recent Bookings</h5>
            <div class="card glass-card shadow-sm border-0">
                <div class="card-body p-0">
                    <div class="table-responsive">
                        <table class="table table-hover mb-0 align-middle">
                            <thead class="table-light">
                                <tr>
                                    <th class="ps-4">Doctor</th>
                                    <th>Department</th>
                                    <th>Date</th>
                                    <th>Time</th>
                                    <th>Status</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="app" items="${recentAppointments}">
                                    <tr>
                                        <td class="ps-4 fw-bold">${app.doctorName}</td>
                                        <td><span class="badge bg-secondary">${app.departmentName}</span></td>
                                        <td>${app.appointmentDate}</td>
                                        <td>${app.appointmentTime}</td>
                                        <td>
                                            <c:choose>
                                                <c:when test="${app.status == 'confirmed'}"><span class="badge bg-success">Confirmed</span></c:when>
                                                <c:when test="${app.status == 'pending'}"><span class="badge bg-warning text-dark">Pending</span></c:when>
                                                <c:when test="${app.status == 'completed'}"><span class="badge bg-info text-dark">Completed</span></c:when>
                                                <c:otherwise><span class="badge bg-danger">Cancelled</span></c:otherwise>
                                            </c:choose>
                                        </td>
                                    </tr>
                                </c:forEach>
                                <c:if test="${empty recentAppointments}">
                                    <tr><td colspan="5" class="text-center py-4 text-muted">You have no recent appointments.</td></tr>
                                </c:if>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
            
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />
