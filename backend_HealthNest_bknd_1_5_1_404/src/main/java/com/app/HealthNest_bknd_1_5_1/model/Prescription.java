package com.app.HealthNest_bknd_1_5_1.model;


import lombok.Data;
import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.Table;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;


 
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
import com.app.HealthNest_bknd_1_5_1.converter.DurationConverter;
import com.app.HealthNest_bknd_1_5_1.converter.UUIDToByteConverter;
import com.app.HealthNest_bknd_1_5_1.converter.UUIDToStringConverter;

import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmFunction;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.time.Duration;
import java.util.Date;
import java.sql.Timestamp;
import java.sql.Time;
import java.util.List;
import java.util.Objects;

import javax.persistence.AttributeOverride;
import javax.persistence.AttributeOverrides;
import javax.persistence.CascadeType;
import javax.persistence.CollectionTable;
import javax.persistence.Column;
import javax.persistence.Convert;
import javax.persistence.DiscriminatorValue;
import javax.persistence.ElementCollection;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Lob;
import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmMediaStream;

@Entity(name = "Prescription")
@Table(name = "\"Prescription\"", schema =  "\"healthnest_bknd_1_5_1_309\"")
@Data
                        
public class Prescription {
	public Prescription () {   
  }
	  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "\"PrescriptionId\"", nullable = true )
  private Long prescriptionId;
	  
  @Column(name = "\"ChiefComplaints\"", nullable = true )
  private String chiefComplaints;
  
	  
  @Column(name = "\"Diagnosis\"", nullable = true )
  private String diagnosis;
  
	  
  @Column(name = "\"Advice\"", nullable = true )
  private String advice;
  
	  
  @Column(name = "\"Investigations\"", nullable = true )
  private String investigations;
  
	  
  @Column(name = "\"NextSteps\"", nullable = true )
  private String nextSteps;
  
	  
  @Column(name = "\"PersonalNotes\"", nullable = true )
  private String personalNotes;
  
	  
  @Embedded
  @Column(name = "\"Vitals\"")
  @AttributeOverrides({
            	@AttributeOverride(name = "bodyTemperature", column = @Column(name = "\"Vitals_BodyTemperature\"")) ,
            	@AttributeOverride(name = "bloodPressure", column = @Column(name = "\"Vitals_BloodPressure\"")) ,
            	@AttributeOverride(name = "oxygenSaturation", column = @Column(name = "\"Vitals_OxygenSaturation\"")) ,
            	@AttributeOverride(name = "height", column = @Column(name = "\"Vitals_Height\"")) ,
            	@AttributeOverride(name = "bloodGlucose", column = @Column(name = "\"Vitals_BloodGlucose\"")) ,
            	@AttributeOverride(name = "heartRate", column = @Column(name = "\"Vitals_HeartRate\"")) ,
            	@AttributeOverride(name = "respiratoryRate", column = @Column(name = "\"Vitals_RespiratoryRate\"")) ,
            	@AttributeOverride(name = "weight", column = @Column(name = "\"Vitals_Weight\"")) ,
            	@AttributeOverride(name = "bodyMassIndex", column = @Column(name = "\"Vitals_BodyMassIndex\""))  }) 
  private Vitals vitals;
  
  
  
  
   
	
@OneToMany(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE})
@JoinTable(
            name="\"PrescriptionMeds\"",
            joinColumns = @JoinColumn( name="\"PrescriptionId\""),
            inverseJoinColumns = @JoinColumn( name="\"MedicationId\""), schema = "\"healthnest_bknd_1_5_1_309\"")
private List<Medication> meds = new ArrayList<>();
  
  
  
  
  
  
  
  
  
  @Override
  public String toString() {
	return "Prescription [" 
  + "PrescriptionId= " + prescriptionId  + ", " 
  + "ChiefComplaints= " + chiefComplaints  + ", " 
  + "Diagnosis= " + diagnosis  + ", " 
  + "Advice= " + advice  + ", " 
  + "Investigations= " + investigations  + ", " 
  + "NextSteps= " + nextSteps  + ", " 
  + "PersonalNotes= " + personalNotes  + ", " 
  + "Vitals= " + vitals 
 + "]";
	}
	
}
