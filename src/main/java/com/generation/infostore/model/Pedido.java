package com.generation.infostore.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;


@Entity
@Table(name = "tb_pedidos")
public class Pedido {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	@NotBlank(message = "O atributo produto é obrigatório!")
	@Size (min = 2, max = 100, message = "O atributo produto deve ter de 2 a 100 caracteres.")
	private String produto;
	
	@NotBlank(message = "O atributo descrição é obrigatório!")
	@Size (min = 5, max = 500, message = "O atributo descricao deve ter de 5 a 500 caracteres.")
	@Column(length = 500)
	private String descricao;
	
	@NotNull(message = "Atributo valor é obrigatório!")
    @Positive(message = "O valor deve ser positivo")
    @Digits(integer = 10, fraction = 2)
	private BigDecimal valor;

	@UpdateTimestamp 
	private LocalDateTime data;
	
	@NotNull(message = "O atributo cliente é obrigatório!")
	@ManyToOne(optional = false)
	@JoinColumn(name = "cliente_id", nullable = false)
	@JsonIgnoreProperties("pedido")
	private Cliente cliente;
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getProduto() {
		return produto;
	}

	public void setProduto(String produto) {
		this.produto = produto;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public BigDecimal getValor() {
		return valor;
	}

	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}

	public LocalDateTime getData() {
		return data;
	}

	public void setData(LocalDateTime data) {
		this.data = data;
	}
	
	
}
