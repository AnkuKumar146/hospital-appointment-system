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
            <div class="d-flex justify-content-between align-items-center mb-4">
                <h3 class="fw-bold mb-0">Book Appointment</h3>
                <a href="${pageContext.request.contextPath}/patient/search" class="btn btn-outline-secondary btn-sm"><i class="fas fa-arrow-left me-1"></i> Back to Search</a>
            </div>

            <c:if test="${not empty param.error}">
                <div class="alert alert-danger alert-dismissible fade show">${param.error}<button type="button" class="btn-close" data-bs-dismiss="alert"></button></div>
            </c:if>

            <div class="card glass-card shadow-sm border-0 mb-4 p-4">
                <form action="${pageContext.request.contextPath}/patient/book" method="get" class="row align-items-end">
                    <input type="hidden" name="doctor_id" value="${doctorId}">
                    <div class="col-md-8">
                        <label class="form-label fw-semibold">Select Date</label>
                        <input type="date" name="date" class="form-control" value="${selectedDate}" required min="<%= new java.sql.Date(System.currentTimeMillis()) %>">
                    </div>
                    <div class="col-md-4">
                        <button type="submit" class="btn btn-primary w-100 fw-bold">Check Availability</button>
                    </div>
                </form>
            </div>

            <c:if test="${not empty selectedDate}">
                <h5 class="fw-bold mb-3">Available Slots for ${selectedDate}</h5>
                <div class="row g-3">
                    <c:forEach var="slot" items="${slots}">
                        <div class="col-md-4">
                            <div class="card border-0 shadow-sm text-center">
                                <div class="card-body">
                                    <h5 class="card-title fw-bold text-primary mb-3">${slot.startTime} - ${slot.endTime}</h5>
                                    <form action="${pageContext.request.contextPath}/patient/book" method="post">
                                        <input type="hidden" name="doctor_id" value="${doctorId}">
                                        <input type="hidden" name="slot_id" value="${slot.id}">
                                        <button type="submit" class="btn btn-success w-100 rounded-pill shadow-sm" onclick="return confirm('Book this slot?')">Book Now</button>
                                    </form>
                                </div>
                            </div>
                        </div>
                    </c:forEach>
                    <c:if test="${empty slots}">
                        <div class="col-12">
                            <div class="alert alert-warning text-center">No available slots found for this date. Please try another date.</div>
                        </div>
                    </c:if>
                </div>
            </c:if>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/jsp/common/footer.jsp" />
