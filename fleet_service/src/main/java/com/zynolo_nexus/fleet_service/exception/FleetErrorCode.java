package com.zynolo_nexus.fleet_service.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum FleetErrorCode {

    VALIDATION_FAILED("ZFS-001", HttpStatus.BAD_REQUEST, "Validation failed"),
    INVALID_REQUEST_BODY("ZFS-002", HttpStatus.BAD_REQUEST, "Invalid or missing request body"),
    DUPLICATE_VEHICLE_REGISTRATION("ZFS-003", HttpStatus.BAD_REQUEST, "Vehicle registration already exists"),
    INVALID_PASSENGER_CAPACITY("ZFS-004", HttpStatus.BAD_REQUEST, "passengerCapacity must be a positive whole number"),
    INVALID_STATUS("ZFS-005", HttpStatus.BAD_REQUEST, "Invalid status value"),
    MISSING_COMPANY_CONTEXT("ZFS-006", HttpStatus.BAD_REQUEST, "Company context is required"),
    VEHICLE_NOT_FOUND("ZFS-007", HttpStatus.NOT_FOUND, "Vehicle not found"),
    DUPLICATE_DRIVER_MOBILE("ZFS-008", HttpStatus.BAD_REQUEST, "Driver mobile already exists"),
    INVALID_USUAL_VEHICLE("ZFS-009", HttpStatus.BAD_REQUEST, "Usual vehicle not found"),
    INVALID_DRIVER_AVAILABILITY("ZFS-010", HttpStatus.BAD_REQUEST, "Invalid availability value"),
    DRIVER_NOT_FOUND("ZFS-011", HttpStatus.NOT_FOUND, "Driver not found"),
    TRANSPORT_REQUEST_NOT_FOUND("ZFS-012", HttpStatus.NOT_FOUND, "Transport request not found"),
    FORBIDDEN_TRANSPORT_REQUEST("ZFS-013", HttpStatus.FORBIDDEN, "You can only access your own transport requests on this page"),
    INVALID_TRANSPORT_REQUEST_STATE("ZFS-014", HttpStatus.BAD_REQUEST, "Invalid transport request state for this operation"),
    REQUEST_NUMBER_GENERATION_FAILED("ZFS-015", HttpStatus.INTERNAL_SERVER_ERROR, "Unable to generate request number, please retry"),
    TRIP_NOT_FOUND("ZFS-016", HttpStatus.NOT_FOUND, "Trip not found"),
    INVALID_TRIP_STATE("ZFS-017", HttpStatus.BAD_REQUEST, "Invalid trip state for this operation"),
    DUPLICATE_TRIP_ASSIGNMENT("ZFS-018", HttpStatus.BAD_REQUEST, "Transport request already has an assigned trip"),
    INACTIVE_VEHICLE("ZFS-019", HttpStatus.BAD_REQUEST, "Vehicle must be ACTIVE"),
    INSUFFICIENT_VEHICLE_CAPACITY("ZFS-020", HttpStatus.BAD_REQUEST, "Vehicle passenger capacity is less than requested passenger count"),
    INACTIVE_DRIVER("ZFS-021", HttpStatus.BAD_REQUEST, "Driver must be ACTIVE"),
    TRIP_NUMBER_GENERATION_FAILED("ZFS-022", HttpStatus.INTERNAL_SERVER_ERROR, "Unable to generate trip number, please retry"),
    LINKED_DRIVER_NOT_FOUND("ZFS-023", HttpStatus.BAD_REQUEST, "No driver profile linked to username"),
    FORBIDDEN_TRIP_ASSIGNMENT("ZFS-024", HttpStatus.FORBIDDEN, "You can only access or update your own assigned trips"),
    INVALID_TRIP_STATUS_TRANSITION("ZFS-025", HttpStatus.BAD_REQUEST, "Invalid trip status transition"),
    INCIDENT_NOT_FOUND("ZFS-026", HttpStatus.NOT_FOUND, "Incident not found"),
    FORBIDDEN_INCIDENT_ACCESS("ZFS-027", HttpStatus.FORBIDDEN, "You can only view your own incidents"),
    INVALID_INCIDENT_TYPE("ZFS-028", HttpStatus.BAD_REQUEST, "Invalid incidentType value"),
    INVALID_INCIDENT_SEVERITY("ZFS-029", HttpStatus.BAD_REQUEST, "Invalid severity value"),
    INVALID_COORDINATES("ZFS-030", HttpStatus.BAD_REQUEST, "Valid latitude (-90..90) and longitude (-180..180) are required"),
    FORBIDDEN_TRIP_ACCESS("ZFS-031", HttpStatus.FORBIDDEN, "You can only view your own trips"),
    TRIP_FARE_NOT_FOUND("ZFS-032", HttpStatus.NOT_FOUND, "Trip fare not found"),
    DUPLICATE_TRIP_FARE("ZFS-033", HttpStatus.BAD_REQUEST, "A fare is already recorded for this trip"),
    INVALID_TRIP_FARE_STATE("ZFS-034", HttpStatus.BAD_REQUEST, "Only RECORDED fares can be updated"),
    INVALID_FARE_AMOUNT("ZFS-035", HttpStatus.BAD_REQUEST, "amount must be greater than zero"),
    INVALID_CURRENCY("ZFS-036", HttpStatus.BAD_REQUEST, "Unsupported currency. Use LKR or USD"),
    INVALID_PAYMENT_METHOD("ZFS-037", HttpStatus.BAD_REQUEST, "Invalid paymentMethod value"),
    FARE_NUMBER_GENERATION_FAILED("ZFS-038", HttpStatus.INTERNAL_SERVER_ERROR, "Unable to generate fare number, please retry"),
    RECEIPT_NOT_FOUND("ZFS-039", HttpStatus.NOT_FOUND, "Receipt not found"),
    FORBIDDEN_RECEIPT_ACCESS("ZFS-040", HttpStatus.FORBIDDEN, "You can only view your own receipts"),
    INVALID_ITEM_TYPE("ZFS-041", HttpStatus.BAD_REQUEST, "Invalid itemType value"),
    INVALID_OUTSTANDING_STATE("ZFS-042", HttpStatus.BAD_REQUEST, "Item is not in a valid outstanding state"),
    UNEXPECTED_ERROR("ZFS-043", HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected server error");

    private final String code;
    private final HttpStatus httpStatus;
    private final String defaultMessage;

    FleetErrorCode(String code, HttpStatus httpStatus, String defaultMessage) {
        this.code = code;
        this.httpStatus = httpStatus;
        this.defaultMessage = defaultMessage;
    }
}