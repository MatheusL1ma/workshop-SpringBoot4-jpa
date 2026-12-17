package com.educandoweb.course.entidades;

import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import com.educandoweb.course.entidades.enums.OrderStatus;
import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_order")
public class Order implements Serializable {
	

	private static final long serialVersionUID = 1L;
	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss'Z'", timezone = "GMT")
	private Instant moment;
	
	private Integer orderStatus;//INTEGER PARA USO INTERNO DA CLASSE, POIS AINDA É TIPO ENUM
	
	//AANOTACOES PARA CHAVE ESTRANGEIRA, MUITOS PARA UM. 1 CLIENTE TEM VARIOS PEDIDOS.
	@ManyToOne
	@JoinColumn(name = "client_id")//NOME DA CHAVE ESTRANGEIRA DO BANCO DE DADOS
	private User client;
	
	
	@OneToMany(mappedBy = "id.order")//id.order POIS NO ID QUE CONTEM O PEDIDO E PRODUTO, POR ISSO TEM QUE ESPECIFICAR
	private Set<OrderItem> items = new HashSet<>();//PARA TER ACESSO AOS ITENS DO PEDIDO
	
	@OneToOne(mappedBy = "order", cascade = CascadeType.ALL)//RELACIONAMENTO 1 P 1. CASCATE USADO PARA O PAGAMENTO TER O MESMO ID DO PEDIDO
	
	
	private Payment payment;
	
	
	
	public Order() {
		
	}

	public Order(Long id, Instant moment, OrderStatus orderStatus, User client) {
		super();
		this.id = id;
		this.moment = moment;
		setOrderStatus(orderStatus);//CHMANDO O METODO SET PARA IMPLEMENTAR
		this.client = client;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Instant getMoment() {
		return moment;
	}

	public void setMoment(Instant moment) {
		this.moment = moment;
	}
	
	public OrderStatus getOrderStatus() {
		return OrderStatus.valueOf(orderStatus);//CONVERTENDO OS PARA INT
	}

	public void setOrderStatus(OrderStatus orderStatus) {
		if(orderStatus != null) {
		this.orderStatus = orderStatus.getCode();
		}
	}
	public User getClient() {
		return client;
	}

	public void setClient(User client) {
		this.client = client;
	}
	
	public Payment getPayment() {
		return payment;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}

	public Set<OrderItem> getItems() {
		return items;
	}
	public Double getTotal() {//PARA RETORNAR O TOTAL DO PEDIDO
		double soma = 0.0;
		for(OrderItem x : items) {
			soma += x.getSubTotal();
		}
		return soma;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Order other = (Order) obj;
		return Objects.equals(id, other.id);
	}
	
}
