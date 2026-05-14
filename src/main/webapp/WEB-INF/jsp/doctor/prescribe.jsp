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
            <h3 class="mb-4 fw-bold">Prescription for Appointment #${appointmentId}</h3>

            <c:if test="${not empty param.error}">
                <div class="alert alert-danger alert-dismissible fade show">${param.error}<button type="button" class="btn-close" data-bs-dismiss="alert"></button></div>
            </c:if>

            <div class="card glass-card shadow-sm border-0 p-4">
                <c:choose>
                    <c:when test="${not empty prescription}">
                        <div class="alert alert-info">
                            <i class="fas fa-info-circle me-2"></i> A prescription already exists for this appointment.
                        </div>
                        <div class="mb-4">
                            <h5 class="fw-bold text-primary border-bottom pb-2">Medical Notes</h5>
                            <p class="text-muted" style="white-space: pre-wrap;">${prescription.notes}</p>
                        </div>
                        <div>
                            <h5 class="fw-bold text-primary border-bottom pb-2">Medications</h5>
                            <p class="text-muted" style="white-space: pre-wrap;">${prescription.medications}</p>
                        </div>
                        <a href="${pageContext.request.contextPath}/doctor/appointments" class="btn btn-outline-secondary mt-4">Back to Appointments</a>
                    </c:when>
                    <c:otherwise>
                        <form action="${pageContext.request.contextPath}/doctor/prescribe" method="post">
                            <input type="hidden" name="appointment_id" value="${appointmentId}">
                            
                            <div class="mb-4">
                                <label class="form-label fw-bold">Clinical Notes / Symptoms</label>
                                <textarea name="notes" class="form-control" rows="4" placeholder="Enter patient symptoms, diagnosis, and notes here..." required></textarea>
                            </div>
                            
                            <div class="mb-4">
                                <label class="form-label fw-bold">Prescribed Medications</label>
                                <textarea name="medications" class="form-control" rows="4" placeholder="1. Paracetamol 500mg - 1x a day&#10;2. Amoxicillin 250mg - 3x a day" required></textarea>
                            </div>
                            
                            <div class="d-flex justify-content-between">
                                <a href="${pageContext.request.contextPath}/doctor/appointments" class="btn btn-outline-secondary px-4">Cancel</a>
                                <button type="submit" class="btn btn-primary px-5 shadow-sm"><i class="fas fa-save me-2"></i> Save Prescription</button>
                            </div>
                        </form>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />
