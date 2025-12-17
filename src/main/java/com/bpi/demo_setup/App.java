package com.bpi.demo_setup;

import com.bpi.demo_setup.util.EntityManagerUtil;
import jakarta.persistence.EntityManager;

public class App {
	
	public static void main(String[] args) {
		testConnection();
	}

	static void testConnection() {
		EntityManager em = EntityManagerUtil.createEntityManager();

		try {

			if (EntityManagerUtil.isOpen(em)) {
				System.out.println("entity manager is open");
			}

		} finally {
			EntityManagerUtil.close(em);
			EntityManagerUtil.shutdown();
		}
	}
}
