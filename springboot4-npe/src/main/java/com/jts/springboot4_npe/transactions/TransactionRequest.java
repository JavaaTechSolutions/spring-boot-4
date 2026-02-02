package com.jts.springboot4_npe.transactions;

import org.jspecify.annotations.Nullable;

public record TransactionRequest(String id, @Nullable String type) {
}
