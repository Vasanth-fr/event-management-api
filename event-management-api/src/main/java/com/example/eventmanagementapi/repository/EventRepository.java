package com.example.eventmanagementapi.repository;

import com.example.eventmanagementapi.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}