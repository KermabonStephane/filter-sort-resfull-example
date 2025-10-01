package org.demis27.user;

import lombok.Builder;

@Builder
public record User(String firstname, String lastName) {
}
