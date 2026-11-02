package br.com.estudos.arquitetura.modelagem;

import br.com.estudos.arquitetura.enums.EnumValidationErrorMessages;
import br.com.estudos.arquitetura.modelagem.exceptions.CustomerArchivedException;
import br.com.estudos.arquitetura.modelagem.valueobject.CustomerId;
import br.com.estudos.arquitetura.modelagem.valueobject.FullName;
import br.com.estudos.arquitetura.modelagem.valueobject.LoyaltyPoints;
import br.com.estudos.arquitetura.validators.FieldValidations;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Objects;
import java.util.UUID;

@Getter
@ToString
public class Customer {
    private CustomerId id;
    private FullName fullName;
    private LocalDate birthDate;
    private String email;
    private String phone;
    private String document;
    private Boolean promotionNotificationsAllowed;
    private Boolean archived;
    private OffsetDateTime registeredAt;
    private OffsetDateTime archivedAt;
    private LoyaltyPoints loyaltyPoints;

    // Construtor de Customer com informações mínimas para o negócio
    public Customer(CustomerId id,
                    FullName fullName,
                    LocalDate birthDate,
                    String email,
                    String phone,
                    String document,
                    Boolean promotionNotificationsAllowed,
                    OffsetDateTime registeredAt) {
        this.setId(id);
        this.setArchived(false);
        this.setFullName(fullName);
        this.setBirthDate(birthDate);
        this.setEmail(email);
        this.setPhone(phone);
        this.setDocument(document);
        this.setPromotionNotificationsAllowed(promotionNotificationsAllowed);
        this.setRegisteredAt(registeredAt);
        this.setLoyaltyPoints(LoyaltyPoints.ZERO);
    }

    // Criado utilizando todas as propriedades para poder ser customizado posteriormente
    public Customer(CustomerId id,
                    FullName fullName,
                    LocalDate birthDate,
                    String email,
                    String phone,
                    String document,
                    Boolean promotionNotificationsAllowed,
                    Boolean archived,
                    OffsetDateTime registeredAt,
                    OffsetDateTime archivedAt,
                    LoyaltyPoints loyaltyPoints) {
        this.setId(id);
        this.setArchived(archived);
        this.setFullName(fullName);
        this.setBirthDate(birthDate);
        this.setEmail(email);
        this.setPhone(phone);
        this.setDocument(document);
        this.setPromotionNotificationsAllowed(promotionNotificationsAllowed);
        this.setRegisteredAt(registeredAt);
        this.setArchivedAt(archivedAt);
        this.setLoyaltyPoints(loyaltyPoints);
    }

    public void addLoyaltyPoints(LoyaltyPoints loyaltyPointsAdded){
        verifyIfChangeable();
        this.setLoyaltyPoints(this.loyaltyPoints.add(loyaltyPointsAdded));
    }
    public void archive(){
        verifyIfChangeable();
        this.setArchivedAt(OffsetDateTime.now());
        this.setFullName(new FullName("Anonymous","Anonymous"));
        this.setPhone("000-000-0000");
        this.setDocument("000-00-0000");
        this.setEmail(UUID.randomUUID()+"@anonymous.com");
        this.setBirthDate(null);
        this.setArchived(true);
    }

    public void enablePromotionNotifications(){
        verifyIfChangeable();
        this.setPromotionNotificationsAllowed(true);
    }
    public void disablePromotionNotifications(){
        verifyIfChangeable();
        this.setPromotionNotificationsAllowed(false);
    }
    public void changeName(FullName newFullName){
        verifyIfChangeable();
        this.setFullName(newFullName);
    }
    public void changeEmail(String newEmail){
        verifyIfChangeable();
        this.setEmail(newEmail);
    }
    public void changePhone(String newPhone){
        verifyIfChangeable();
        this.setPhone(newPhone);
    }

    private void setId(CustomerId id) {
        Objects.requireNonNull(id);
        this.id = id;
    }

    private void setFullName(FullName fullName) {
        verifyIfChangeable();
        Objects.requireNonNull(fullName);
        this.fullName = fullName;
    }

    private void setBirthDate(LocalDate birthDate) {
        verifyIfChangeable();
        if (birthDate == null){
            this.birthDate = null;
            return;
        }

        if (birthDate.isAfter(LocalDate.now())){
            throw new IllegalArgumentException();
        }
        this.birthDate = birthDate;
    }

    private void setEmail(String email) {
        FieldValidations.validateEmail(email, EnumValidationErrorMessages.INVALID_EMAIL.getErrorMessage());
        this.email = email;
    }

    private void setPhone(String phone) {
        verifyIfChangeable();
        Objects.requireNonNull(phone);
        this.phone = phone;
    }

    private void setDocument(String document) {
        verifyIfChangeable();
        Objects.requireNonNull(document);
        this.document = document;
    }

    private void setPromotionNotificationsAllowed(Boolean promotionNotificationsAllowed) {
        Objects.requireNonNull(promotionNotificationsAllowed);
        this.promotionNotificationsAllowed = promotionNotificationsAllowed;
    }

    private void setArchived(Boolean archived) {
        Objects.requireNonNull(archived);
        this.archived = archived;
    }

    private void setRegisteredAt(OffsetDateTime registeredAt) {
        Objects.requireNonNull(registeredAt);
        this.registeredAt = registeredAt;
    }

    private void setArchivedAt(OffsetDateTime archivedAt) {
        this.archivedAt = archivedAt;
    }

    private void setLoyaltyPoints(LoyaltyPoints loyaltyPoints) {
        Objects.requireNonNull(loyaltyPoints);
        this.loyaltyPoints = loyaltyPoints;
    }
    private void verifyIfChangeable() {
        if(this.archived){
            throw new CustomerArchivedException();
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer customer)) return false;
        return Objects.equals(id, customer.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
