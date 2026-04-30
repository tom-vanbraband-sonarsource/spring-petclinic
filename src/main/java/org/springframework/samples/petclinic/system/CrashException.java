package org.springframework.samples.petclinic.system;

/**
 * Custom exception used to showcase what happens when an exception is thrown.
 */
class CrashException extends RuntimeException {

    CrashException(String message) {
        super(message);
    }

}
