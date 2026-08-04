package com.support_system.config;

import com.support_system.common.enums.Role;
import com.support_system.partner.entity.Partner;
import com.support_system.partner.repository.PartnerRepository;
import com.support_system.user.entity.User;
import com.support_system.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PartnerRepository partnerRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (partnerRepository.count() == 0) {
            Partner partner = new Partner();
            partner.setName("Support Partner One");
            partner.setPartnerCode("PARTNER-001");
            partner.setActive(true);
            partnerRepository.save(partner);
        }

        if (userRepository.findByEmail("admin@example.com").isEmpty()) {
            User admin = new User();
            admin.setName("Admin User");
            admin.setEmail("admin@example.com");
            admin.setPassword(passwordEncoder.encode("admin1234"));
            admin.setRole(Role.ADMIN);
            admin.setEnabled(true);
            userRepository.save(admin);
        }

        if (userRepository.findByEmail("partner@example.com").isEmpty()) {
            User partnerUser = new User();
            partnerUser.setName("Partner User");
            partnerUser.setEmail("partner@example.com");
            partnerUser.setPassword(passwordEncoder.encode("partner1234"));
            partnerUser.setRole(Role.PARTNER);
            partnerUser.setEnabled(true);
            partnerUser.setPartner(partnerRepository.findByPartnerCode("PARTNER-001").orElse(null));
            userRepository.save(partnerUser);
        }

        if (userRepository.findByEmail("customer@example.com").isEmpty()) {
            User customer = new User();
            customer.setName("Customer User");
            customer.setEmail("customer@example.com");
            customer.setPassword(passwordEncoder.encode("customer1234"));
            customer.setRole(Role.CUSTOMER);
            customer.setEnabled(true);
            userRepository.save(customer);
        }
    }
}
