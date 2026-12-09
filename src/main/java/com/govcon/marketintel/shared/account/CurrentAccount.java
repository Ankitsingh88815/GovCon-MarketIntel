package com.govcon.marketintel.shared.account;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Single place that decides which account's rows are returned.
 * For now it is a plain setting (marketintel.account / ACCOUNT_CODE); empty means "no restriction".
 * Later, replace the body of get() with the value resolved from the gateway/identity.
 */
@Component
public class CurrentAccount {

    private final String account;

    public CurrentAccount(@Value("${marketintel.account:}") String account) {
        this.account = account;
    }

    public Optional<String> get() {
        return account == null || account.isBlank() ? Optional.empty() : Optional.of(account.trim());
    }
}
