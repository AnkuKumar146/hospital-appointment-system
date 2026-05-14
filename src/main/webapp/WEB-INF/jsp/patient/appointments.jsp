<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/jsp/common/header.jsp" />
<jsp:include page="/WEB-INF/jsp/common/navbar.jsp" />

<div class="container mt-4 mb-5">
    <div class="row">
        <!-- Sidebar -->
        <div class="col-md-3 mb-4">
            <div class="list-group shadow-sm">
                <a href="${pageContext.request.contextPath}/patient/dashboard" class="list-group-item list-group-item-action"><i class="fas fa-tachometer-alt me-2"></i> Dashboard</a>
                <a href="${pageContext.request.contextPath}/patient/search" class="list-group-item list-group-item-action"><i class="fas fa-search me-2"></i> Find Doctors</a>
                <a href="${pageContext.request.contextPath}/patient/appointments" class="list-group-item list-group-item-action active"><i class="fas fa-calendar-alt me-2"></i> My Appointments</a>
            </div>
        </div>
        
        <!-- Main Content -->
        <div class="col-md-9">
            <div class="d-flex justify-content-between align-items-center mb-4">
                <h3 class="fw-bold mb-0">My Appointments</h3>
            </div>

            <c:if test="${not empty param.success}">
                <div class="alert alert-success alert-dismissible fade show">${param.success}<button type="button" class="btn-close" data-bs-dismiss="alert"></button></div>
            </c:if>

            <div class="card glass-card shadow-sm border-0">
                <div class="card-body p-0">
                    <div class="table-responsive">
                        <table class="table table-hover mb-0 align-middle">
                            <thead class="table-light">
                                <tr>
                                    <th class="ps-4">Doctor Name</th>
                                    <th>Department</th>
                                    <th>Date</th>
                                    <th>Time</th>
                                    <th>Status</th>
                                    <th class="text-end pe-4">Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="app" items="${appointments}">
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
                                        <td class="text-end pe-4">
                                            <c:if test="${app.status == 'pending' || app.status == 'confirmed'}">
                                                <a href="${pageContext.request.contextPath}/patient/appointments?action=cancel&id=${app.id}&slot_id=${app.slotId}" class="btn btn-sm btn-outline-danger" onclick="return confirm('Are you sure you want to cancel this appointment?')"><i class="fas fa-times"></i> Cancel</a>
                                            </c:if>
                                            <c:if test="${app.status == 'completed'}">
                                                <a href="${pageContext.request.contextPath}/doctor/prescribe?id=${app.id}" class="btn btn-sm btn-outline-primary"><i class="fas fa-file-medical"></i> View Notes</a>
                                            </c:if>
                                        </td>
                                    </tr>
                                </c:forEach>
                                <c:if test="${empty appointments}">
                                    <tr><td colspan="6" class="text-center py-4 text-muted">You have no appointments.</td></tr>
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
