package com.library;

import com.library.service.LibraryService;

/**
 * Application Entry Point
 * Author: Nilesh Sahu
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   Library Management System (Java & MySQL)");
        System.out.println("   Author: Nilesh Sahu");
        System.out.println("==================================================");
        LibraryService service = new LibraryService();
        System.out.println("Modular Java application initialized with OOP Architecture.");
    }
}
