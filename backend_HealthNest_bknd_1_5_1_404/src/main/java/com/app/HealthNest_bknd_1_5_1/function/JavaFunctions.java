package com.app.HealthNest_bknd_1_5_1.function;

import com.app.HealthNest_bknd_1_5_1.model.Notification;
import com.app.HealthNest_bknd_1_5_1.model.Qualification;
import com.app.HealthNest_bknd_1_5_1.model.Slot;
import com.app.HealthNest_bknd_1_5_1.model.Doctor;
import com.app.HealthNest_bknd_1_5_1.model.Weekday;
import com.app.HealthNest_bknd_1_5_1.model.Specialty;
import com.app.HealthNest_bknd_1_5_1.model.Prescription;
import com.app.HealthNest_bknd_1_5_1.model.Medication;
import com.app.HealthNest_bknd_1_5_1.model.Reminder;
import com.app.HealthNest_bknd_1_5_1.model.SpecialtyCategory;
import com.app.HealthNest_bknd_1_5_1.model.Document;
import com.app.HealthNest_bknd_1_5_1.model.Availability;
import com.app.HealthNest_bknd_1_5_1.model.Chatroom;
import com.app.HealthNest_bknd_1_5_1.model.Patient;
import com.app.HealthNest_bknd_1_5_1.model.Review;
import com.app.HealthNest_bknd_1_5_1.model.ChatMessage;
import com.app.HealthNest_bknd_1_5_1.model.Clinic;
import com.app.HealthNest_bknd_1_5_1.model.Appointment;
import com.app.HealthNest_bknd_1_5_1.model.Payment;
import com.app.HealthNest_bknd_1_5_1.model.complex.Vitals;
import com.app.HealthNest_bknd_1_5_1.model.complex.MedicalInformation;
import com.app.HealthNest_bknd_1_5_1.model.complex.Address;
import com.app.HealthNest_bknd_1_5_1.enums.Gender;
import com.app.HealthNest_bknd_1_5_1.enums.DoctorType;
import com.app.HealthNest_bknd_1_5_1.enums.AppointmentStatus;
import com.app.HealthNest_bknd_1_5_1.enums.PaymentStatus;
import com.app.HealthNest_bknd_1_5_1.enums.NotificationType;
import com.app.HealthNest_bknd_1_5_1.enums.PrescribedItemType;
import com.app.HealthNest_bknd_1_5_1.enums.BookingStatus;
import com.app.HealthNest_bknd_1_5_1.enums.BeforeOrAfter;
import com.app.HealthNest_bknd_1_5_1.enums.ReminderType;
import com.app.HealthNest_bknd_1_5_1.enums.Day;
import com.app.HealthNest_bknd_1_5_1.enums.BookingType;
import com.app.HealthNest_bknd_1_5_1.enums.PaymentMethod;
import com.app.HealthNest_bknd_1_5_1.converter.BookingStatusConverter;
import com.app.HealthNest_bknd_1_5_1.converter.PrescribedItemTypeConverter;
import com.app.HealthNest_bknd_1_5_1.converter.PaymentMethodConverter;
import com.app.HealthNest_bknd_1_5_1.converter.AppointmentStatusConverter;
import com.app.HealthNest_bknd_1_5_1.converter.DayConverter;
import com.app.HealthNest_bknd_1_5_1.converter.BookingTypeConverter;
import com.app.HealthNest_bknd_1_5_1.converter.BeforeOrAfterConverter;
import com.app.HealthNest_bknd_1_5_1.converter.ReminderTypeConverter;
import com.app.HealthNest_bknd_1_5_1.converter.PaymentStatusConverter;
import com.app.HealthNest_bknd_1_5_1.converter.GenderConverter;
import com.app.HealthNest_bknd_1_5_1.converter.NotificationTypeConverter;
import com.app.HealthNest_bknd_1_5_1.converter.DoctorTypeConverter;
import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmFunction;
import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmParameter;
import com.sap.olingo.jpa.metadata.core.edm.mapper.extension.ODataFunction;
import com.app.HealthNest_bknd_1_5_1.repository.PrescriptionRepository;
import com.app.HealthNest_bknd_1_5_1.repository.AvailabilityRepository;
import com.app.HealthNest_bknd_1_5_1.repository.AppointmentRepository;
import com.app.HealthNest_bknd_1_5_1.repository.ReminderRepository;
import com.app.HealthNest_bknd_1_5_1.repository.SpecialtyCategoryRepository;
import com.app.HealthNest_bknd_1_5_1.repository.ChatMessageRepository;
import com.app.HealthNest_bknd_1_5_1.repository.ChatroomRepository;
import com.app.HealthNest_bknd_1_5_1.repository.PatientRepository;
import com.app.HealthNest_bknd_1_5_1.repository.DoctorRepository;
import com.app.HealthNest_bknd_1_5_1.repository.ReviewRepository;
import com.app.HealthNest_bknd_1_5_1.repository.DocumentRepository;
import com.app.HealthNest_bknd_1_5_1.repository.NotificationRepository;
import com.app.HealthNest_bknd_1_5_1.repository.SpecialtyRepository;
import com.app.HealthNest_bknd_1_5_1.repository.ClinicRepository;
import com.app.HealthNest_bknd_1_5_1.repository.WeekdayRepository;
import com.app.HealthNest_bknd_1_5_1.repository.QualificationRepository;
import com.app.HealthNest_bknd_1_5_1.repository.PaymentRepository;
import com.app.HealthNest_bknd_1_5_1.repository.MedicationRepository;
import com.app.HealthNest_bknd_1_5_1.repository.SlotRepository;
import org.springframework.stereotype.Component;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;

@Component
public class JavaFunctions implements ODataFunction {


    
    
}
   
