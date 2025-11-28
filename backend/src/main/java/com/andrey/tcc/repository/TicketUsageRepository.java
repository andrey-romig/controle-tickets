package com.andrey.tcc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.andrey.tcc.entity.TicketUsage;

public interface TicketUsageRepository extends JpaRepository<TicketUsage, Long> {

}
