package co.com.bancolombia.r2dbc.appointment.mapper;

import co.com.bancolombia.model.appointment.AppointmentModel;
import co.com.bancolombia.r2dbc.appointment.Appointment;


public final class AppointmentMapper {
    private AppointmentMapper() {
        throw new IllegalStateException("Utility class");
    }
    public static AppointmentModel mapToModel(Appointment appointment) {

        return AppointmentModel.builder()
                .id(appointment.getId())
                .branchId(appointment.getBranchId())
                .doctorId(appointment.getDoctorId())
                .medicalServiceId(appointment.getMedicalServiceId())
                .medicalServiceName(appointment.getMedicalServiceName())
                .patientId(appointment.getPatientId())
                .doctorName(appointment.getDoctorName())
                .patientName(appointment.getPatientName())
                .documentType(appointment.getDocumentType())
                .documentNumber(appointment.getDocumentNumber())
                .startAt(appointment.getStartAt())
                .endAt(appointment.getEndAt())
                .status(appointment.getStatus())
                .notes(appointment.getNotes())
                .searchKey(appointment.getSearchKey())
                .createdAt(appointment.getCreatedAt())
                .updatedAt(appointment.getUpdatedAt())
                .build();

    }
}
