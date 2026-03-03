package com.springapp.springapp;

import java.time.LocalDate;
public record Job (
    Long id,
    LocalDate publishedDate,
    JobStatus status
) {
}
