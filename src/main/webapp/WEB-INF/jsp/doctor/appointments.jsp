<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/jsp/common/header.jsp" />
<jsp:include page="/WEB-INF/jsp/common/navbar.jsp" />

<div class="container mt-4 mb-5">
    <div class="row">
        <!-- Sidebar -->
        <div class="col-md-3 mb-4">
            <div class="list-group shadow-sm">
                <a href="${pageContext.request.contextPath}/doctor/dashboard" class="list-group-item list-group-item-action"><i class="fas fa-tachometer-alt me-2"></i> Dashboard</a>
                <a href="${pageContext.request.contextPath}/doctor/slots" class="list-group-item list-group-item-action"><i class="fas fa-clock me-2"></i> Manage Slots</a>
                <a href="${pageContext.request.contextPath}/doctor/appointments" class="list-group-item list-group-item-action active"><i class="fas fa-calendar-check me-2"></i> Appointments</a>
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
                                    <th class="ps-4">Patient Name</th>
                                    <th>Date</th>
                                    <th>Time</th>
                                    <th>Status</th>
                                    <th class="text-end pe-4">Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="app" items="${appointments}">
                                    <tr>
                                        <td class="ps-4 fw-bold">${app.patientName}</td>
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
                                            <div class="dropdown">
                                                <button class="btn btn-sm btn-outline-secondary dropdown-toggle" type="button" data-bs-toggle="dropdown">
                                                    Manage
                                                </button>
                                                <ul class="dropdown-menu dropdown-menu-end shadow-sm border-0">
                                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/doctor/prescribe?id=${app.id}"><i class="fas fa-prescription me-2 text-primary"></i> Prescription</a></li>
                                                    <c:if test="${app.status != 'completed' && app.status != 'cancelled'}">
                                                        <li><hr class="dropdown-divider"></li>
                                                        <li><a class="dropdown-item text-success" href="${pageContext.request.contextPath}/doctor/appointments?action=update&status=completed&id=${app.id}"><i class="fas fa-check me-2"></i> Mark Completed</a></li>
                                                        <li><a class="dropdown-item text-danger" href="${pageContext.request.contextPath}/doctor/appointments?action=update&status=cancelled&id=${app.id}"><i class="fas fa-times me-2"></i> Cancel</a></li>
                                                    </c:if>
                                                </ul>
                                            </div>
                                        </td>
                                    </tr>
                                </c:forEach>
                                <c:if test="${empty appointments}">
                                    <tr><td colspan="5" class="text-center py-4 text-muted">No appointments found.</td></tr>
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
