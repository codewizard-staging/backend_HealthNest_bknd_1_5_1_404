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

@Entity(name = "Payment")
@Table(name = "\"Payment\"", schema =  "\"healthnest_bknd_1_5_1_309\"")
@Data
                        
public class Payment {
	public Payment () {   
  }
	  
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "\"PaymentId\"", nullable = true )
  private Long paymentId;
	  
  @Column(name = "\"TransactionId\"", nullable = true )
  private Long transactionId;
  
	  
  @Column(name = "\"Method\"", nullable = true)
  @Enumerated(value = EnumType.ORDINAL)
  @Convert(converter = PaymentMethodConverter.class)
  private PaymentMethod method;
  
	  
  @Column(name = "\"Date\"", nullable = true )
  @Temporal(value = TemporalType.DATE)
  private Date date;  
  
	  
  @Column(name = "\"Time\"", nullable = true )
  private Time time;
  
	  
  @Column(name = "\"Amount\"", nullable = true )
  private Double amount;
  
	  
  @Column(name = "\"Status\"", nullable = true)
  @Enumerated(value = EnumType.ORDINAL)
  @Convert(converter = PaymentStatusConverter.class)
  private PaymentStatus status;
  
  
  
  
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "\"PaymentPaidBy\"", referencedColumnName = "\"PatientId\"", insertable = false, updatable = false)
	private Patient paidBy;
	
	@Column(name = "\"PaymentPaidBy\"")
	private Long paymentPaidBy;

	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "\"PaymentPaidTo\"", referencedColumnName = "\"DoctorId\"", insertable = false, updatable = false)
	private Doctor paidTo;
	
	@Column(name = "\"PaymentPaidTo\"")
	private Long paymentPaidTo;
   
  
  
  
  
  
  
  
  
  
  @Override
  public String toString() {
	return "Payment [" 
  + "PaymentId= " + paymentId  + ", " 
  + "TransactionId= " + transactionId  + ", " 
  + "Method= " + method  + ", " 
  + "Date= " + date  + ", " 
  + "Time= " + time  + ", " 
  + "Amount= " + amount  + ", " 
  + "Status= " + status 
 + "]";
	}
	
}
