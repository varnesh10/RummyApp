
package com.rummy.app.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "wallets")
public class Wallet {

    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;

	@Column(name = "user_id", nullable = false, unique = true)
    private Long userId;

    @Column(nullable = false)
    private BigDecimal balance;

    @Column(name = "bonus_balance", nullable = false)
    private BigDecimal bonusBalance;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    @PreUpdate
    public void preSave() {
        if (id == null) {
            id = UUID.randomUUID();
        }
        updatedAt = LocalDateTime.now();
    }

    public UUID getId() {
  		return id;
  	}

  	public void setId(UUID id) {
  		this.id = id;
  	}

  	public Long getUserId() {
  		return userId;
  	}

  	public void setUserId(Long userId) {
  		this.userId = userId;
  	}

  	public BigDecimal getBalance() {
  		return balance;
  	}

  	public void setBalance(BigDecimal balance) {
  		this.balance = balance;
  	}

  	public BigDecimal getBonusBalance() {
  		return bonusBalance;
  	}

  	public void setBonusBalance(BigDecimal bonusBalance) {
  		this.bonusBalance = bonusBalance;
  	}

  	public LocalDateTime getUpdatedAt() {
  		return updatedAt;
  	}

  	public void setUpdatedAt(LocalDateTime updatedAt) {
  		this.updatedAt = updatedAt;
  	}


}
