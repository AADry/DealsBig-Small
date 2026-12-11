package com.example.deals_service.exception;

public class DealNotFoundException extends RuntimeException{
        public DealNotFoundException(Long id) {
            super("No deal with id = " + id);
        }
}
