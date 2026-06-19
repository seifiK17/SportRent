package com.example.sportrentpro2.services;

import com.example.sportrentpro2.entities.*;
import com.example.sportrentpro2.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired private EquipmentRepository equipmentRepo;
    @Autowired private CategoryRepository categoryRepo;
    @Autowired private BranchRepository branchRepo;
    @Autowired private EquipmentItemRepository equipmentItemRepo;
    @Autowired private ReviewRepository reviewRepo;
    @Autowired private CustomerRepository customerRepo;
    @Autowired private RentalRepository rentalRepo;
    @Autowired private RentalItemRepository rentalItemRepo;
    @Autowired private AppUserRepository appUserRepo;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Uzivatele
        AppUser admin = new AppUser();
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("heslo123"));
        admin.setRole("ADMIN");
        appUserRepo.save(admin);

        AppUser user = new AppUser();
        user.setUsername("obsluha");
        user.setPassword(passwordEncoder.encode("obsluha123"));
        user.setRole("USER");
        appUserRepo.save(user);

        // Kategorie
        Category cyklo = new Category(); cyklo.setName("Cyklistika");
        categoryRepo.save(cyklo);
        Category lyze = new Category(); lyze.setName("Zimní sporty");
        categoryRepo.save(lyze);
        Category voda = new Category(); voda.setName("Vodní sporty");
        categoryRepo.save(voda);
        Category kemping = new Category(); kemping.setName("Kemping");
        categoryRepo.save(kemping);

        // Pobočky
        Branch praha = new Branch(); praha.setName("Pobočka Praha"); praha.setCity("Praha"); praha.setAddress("Václavské náměstí 1"); praha.setPhone("222 111 000");
        branchRepo.save(praha);
        Branch brno = new Branch(); brno.setName("Pobočka Brno"); brno.setCity("Brno"); brno.setAddress("Náměstí Svobody 5"); brno.setPhone("544 222 111");
        branchRepo.save(brno);
        Branch ostrava = new Branch(); ostrava.setName("Pobočka Ostrava"); ostrava.setCity("Ostrava"); ostrava.setAddress("Masarykovo náměstí 3"); ostrava.setPhone("596 333 222");
        branchRepo.save(ostrava);

        // Vybavení
        Equipment e1 = new Equipment();
        e1.setModelName("Horské kolo Trek Marlin"); e1.setPricePerDay(450.0); e1.setCategory(cyklo); e1.setDescription("Odolné horské kolo, vhodné pro náročný terén.");
        equipmentRepo.save(e1);

        Equipment e2 = new Equipment();
        e2.setModelName("Sjezdové lyže Head Shape"); e2.setPricePerDay(500.0); e2.setCategory(lyze); e2.setDescription("Profesionální sjezdové lyže délky 170 cm.");
        equipmentRepo.save(e2);

        Equipment e3 = new Equipment();
        e3.setModelName("Kajak Aqua Marina"); e3.setPricePerDay(350.0); e3.setCategory(voda); e3.setDescription("Jednomístný kajak pro klidné vody.");
        equipmentRepo.save(e3);

        Equipment e4 = new Equipment();
        e4.setModelName("Silniční kolo Specialized Allez"); e4.setPricePerDay(600.0); e4.setCategory(cyklo); e4.setDescription("Lehké silniční kolo pro sportovní jezdce.");
        equipmentRepo.save(e4);

        Equipment e5 = new Equipment();
        e5.setModelName("Stan Coleman 4 osoby"); e5.setPricePerDay(200.0); e5.setCategory(kemping); e5.setDescription("Prostorný rodinný stan s předsíní.");
        equipmentRepo.save(e5);

        Equipment e6 = new Equipment();
        e6.setModelName("Snowboard Burton Custom"); e6.setPricePerDay(400.0); e6.setCategory(lyze); e6.setDescription("Allround snowboard pro pokročilé jezdce.");
        equipmentRepo.save(e6);

        // Konkrétní kusy vybavení (EquipmentItems)
        EquipmentItem item1 = new EquipmentItem(); item1.setSerialNumber("SN-001-TREK"); item1.setEquipment(e1); item1.setBranch(praha);
        equipmentItemRepo.save(item1);
        EquipmentItem item2 = new EquipmentItem(); item2.setSerialNumber("SN-002-TREK"); item2.setEquipment(e1); item2.setBranch(brno);
        equipmentItemRepo.save(item2);
        EquipmentItem item3 = new EquipmentItem(); item3.setSerialNumber("SN-003-HEAD"); item3.setEquipment(e2); item3.setBranch(praha);
        equipmentItemRepo.save(item3);
        EquipmentItem item4 = new EquipmentItem(); item4.setSerialNumber("SN-004-AQUA"); item4.setEquipment(e3); item4.setBranch(ostrava);
        equipmentItemRepo.save(item4);
        EquipmentItem item5 = new EquipmentItem(); item5.setSerialNumber("SN-005-SPEC"); item5.setEquipment(e4); item5.setBranch(praha);
        equipmentItemRepo.save(item5);
        EquipmentItem item6 = new EquipmentItem(); item6.setSerialNumber("SN-006-BURTON"); item6.setEquipment(e6); item6.setBranch(brno);
        equipmentItemRepo.save(item6);

        // Zákazníci
        Customer c1 = new Customer(); c1.setFirstName("Jan"); c1.setLastName("Novák"); c1.setEmail("jan.novak@email.cz"); c1.setPhone("602 111 222");
        customerRepo.save(c1);
        Customer c2 = new Customer(); c2.setFirstName("Eva"); c2.setLastName("Svobodová"); c2.setEmail("eva.svobodova@email.cz"); c2.setPhone("603 333 444");
        customerRepo.save(c2);
        Customer c3 = new Customer(); c3.setFirstName("Petr"); c3.setLastName("Dvořák"); c3.setEmail("petr.dvorak@email.cz"); c3.setPhone("604 555 666");
        customerRepo.save(c3);
        Customer c4 = new Customer(); c4.setFirstName("Lucie"); c4.setLastName("Marková"); c4.setEmail("lucie.markova@email.cz"); c4.setPhone("605 777 888");
        customerRepo.save(c4);

        // Půjčovní záznamy
        Rental rental1 = new Rental();
        rental1.setDateFrom(LocalDate.now().minusDays(3));
        rental1.setDateTo(LocalDate.now().plusDays(4));
        rental1.setTotalPrice(3150.0);
        rental1.setCustomer(c1);
        rentalRepo.save(rental1);

        RentalItem ri1 = new RentalItem(); ri1.setRental(rental1); ri1.setEquipmentItem(item1);
        rentalItemRepo.save(ri1);
        item1.setFunctional(false);
        equipmentItemRepo.save(item1);

        Rental rental2 = new Rental();
        rental2.setDateFrom(LocalDate.now().minusDays(1));
        rental2.setDateTo(LocalDate.now().plusDays(6));
        rental2.setTotalPrice(3500.0);
        rental2.setCustomer(c2);
        rentalRepo.save(rental2);

        RentalItem ri2 = new RentalItem(); ri2.setRental(rental2); ri2.setEquipmentItem(item3);
        rentalItemRepo.save(ri2);
        item3.setFunctional(false);
        equipmentItemRepo.save(item3);

        // Recenze
        Review r1 = new Review(); r1.setStars(5); r1.setComment("Skvělé kolo, jelo to skoro samo!"); r1.setEquipment(e1); r1.setCustomer(c1);
        reviewRepo.save(r1);
        Review r2 = new Review(); r2.setStars(4); r2.setComment("Lyže v pořádku, trochu starší model."); r2.setEquipment(e2); r2.setCustomer(c2);
        reviewRepo.save(r2);
        Review r3 = new Review(); r3.setStars(5); r3.setComment("Kajak byl v perfektním stavu, super výlet!"); r3.setEquipment(e3); r3.setCustomer(c3);
        reviewRepo.save(r3);
        Review r4 = new Review(); r4.setStars(3); r4.setComment("Silniční kolo fajn, ale sedlo bylo trochu tvrdé."); r4.setEquipment(e4); r4.setCustomer(c4);
        reviewRepo.save(r4);
    }
}
