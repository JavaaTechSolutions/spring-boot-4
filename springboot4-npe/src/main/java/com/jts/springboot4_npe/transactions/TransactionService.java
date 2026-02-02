package com.jts.springboot4_npe.transactions;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {
	
	public TransactionRequest createTransaction(String id, @Nullable String type) {
		if (type != null && type.endsWith("dr")) {
			System.out.println();
		}

		return new TransactionRequest(id, type);
	}

}
