<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/WEB-INF/jsp/common/header.jsp" />
<jsp:include page="/WEB-INF/jsp/common/navbar.jsp" />

<div class="container mt-4 mb-5">
    <div class="row">
        <!-- Sidebar -->
        <div class="col-md-3 mb-4">
            <div class="list-group shadow-sm">
                <a href="${pageContext.request.contextPath}/admin/dashboard" class="list-group-item list-group-item-action"><i class="fas fa-tachometer-alt me-2"></i> Dashboard</a>
                <a href="${pageContext.request.contextPath}/admin/departments" class="list-group-item list-group-item-action"><i class="fas fa-building me-2"></i> Departments</a>
                <a href="${pageContext.request.contextPath}/admin/doctors" class="list-group-item list-group-item-action"><i class="fas fa-user-md me-2"></i> Doctors</a>
                <a href="${pageContext.request.contextPath}/admin/patients" class="list-group-item list-group-item-action active"><i class="fas fa-users me-2"></i> Patients</a>
            </div>
        </div>
        
        <!-- Main Content -->
        <div class="col-md-9">
            <div class="d-flex justify-content-between align-items-center mb-4">
                <h3 class="fw-bold mb-0">Manage Patients</h3>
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
                                    <th class="ps-4">ID</th>
                                    <th>Name</th>
                                    <th>Email</th>
                                    <th>Phone</th>
                                    <th>Gender</th>
                                    <th class="text-end pe-4">Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="pt" items="${patients}">
                                    <tr>
                                        <td class="ps-4 fw-semibold text-muted">#${pt.id}</td>
                                        <td class="fw-bold">${pt.firstName} ${pt.lastName}</td>
                                        <td>${pt.email}</td>
                                        <td>${pt.phone}</td>
                                        <td class="text-capitalize">${pt.gender}</td>
                                        <td class="text-end pe-4">
                                            <a href="${pageContext.request.contextPath}/admin/patients?action=delete&id=${pt.id}" class="btn btn-sm btn-outline-danger" onclick="return confirm('Delete this patient and their user account?')"><i class="fas fa-trash-alt"></i></a>
                                        </td>
                                    </tr>
                                </c:forEach>
                                <c:if test="${empty patients}">
                                    <tr><td colspan="6" class="text-center py-4 text-muted">No patients found.</td></tr>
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
