package com.hotelbooking.userservice.constants;

public class EnumConstants {

    public enum Designations {
        SUPER_ADMIN("Super Admin");

        private final String value;

        Designations(final String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }


    public enum Gender {
        MALE("MALE"), FEMALE("FEMALE"), OTHER("OTHER");

        private final String value;

        Gender(final String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }
}
