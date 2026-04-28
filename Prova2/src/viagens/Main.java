package viagens;

import javax.swing.JOptionPane;

public class Main { 

	public static void main(String[] args) {
		
		while (true) {
			
			String opcao = JOptionPane.showInputDialog(null, "--- SISTEMA DE VIAGENS E RESERVAS ---\n\n" +
					"Escolha uma operação:\n" +
					"1. Registrar nova reserva (Insert)\n" +
					"2. Buscar reservas por cliente (Find)\n" +
					"3. Alterar data de uma reserva (Update)\n" +
					"4. Substituir reserva completa (Replace)\n" +
					"5. Cancelar uma reserva (Delete)\n" +
					"6. Relatório: Vendas por destino (Aggregate)\n\n" +
					"0. Sair do Sistema");
			
			if (opcao == null) {
		        System.exit(0); 
		    }
			
			switch (opcao) {
			
			case "1": 
				
				String cliente = JOptionPane.showInputDialog(null, "Nome do cliente:");
			    String pacote = JOptionPane.showInputDialog(null, "Pacote (Ex: Roma 7 dias):");
			    String vString = JOptionPane.showInputDialog(null, "Valor do pacote (Ex: 6500.00):");
			    String saida = JOptionPane.showInputDialog(null, "Data de saída (Ex: 2025-10-20):");
			    String status = JOptionPane.showInputDialog(null, "Status (confirmado ou pendente):");
			    
			    double vConvertido = Double.parseDouble(vString);
			    
			    Reserva novaRes = new Reserva(cliente, pacote, vConvertido, saida, status);
			
			    org.bson.Document doc = new org.bson.Document()
			            .append("cliente", novaRes.getCliente())
			            .append("pacote", novaRes.getPacote())
			            .append("valor", novaRes.getValor())
			            .append("data_saida", novaRes.getSaida())
			            .append("status", novaRes.getStatus());
			    
			    ConexaoMongo.pegaColecao().insertOne(doc);
			    
			    JOptionPane.showMessageDialog(null, "Sucesso! Reserva salva no MongoDB.");
			    
			    break;
			
			case "2": 
				
				String nomeBusca = JOptionPane.showInputDialog(null, "Digite o nome do cliente para buscar suas reservas:");

			    if (nomeBusca != null && !nomeBusca.trim().isEmpty()) {
			        
			        org.bson.Document filtro = new org.bson.Document("cliente", nomeBusca);

			        com.mongodb.client.FindIterable<org.bson.Document> resultados = ConexaoMongo.pegaColecao().find(filtro);

			        String textoResultado = "--- Reservas de " + nomeBusca + " ---\n\n";
			        boolean encontrouAlguem = false;

		        	for (org.bson.Document docEncontrado : resultados) {
			            encontrouAlguem = true;
			            textoResultado += "Pacote: " + docEncontrado.getString("pacote") + "\n";
			            textoResultado += "Saída: " + docEncontrado.getString("data_saida") + "\n";
			            textoResultado += "Status: " + docEncontrado.getString("status") + "\n";
			            textoResultado += "------------------------\n";
			        }

			        if (encontrouAlguem) {
			            JOptionPane.showMessageDialog(null, textoResultado);
			        } else {
			            JOptionPane.showMessageDialog(null, "Nenhuma reserva encontrada.");
			        }
			    }
			    
			    break;
				
				
			case "3": 
				
			    String clienteUpdate = JOptionPane.showInputDialog(null, "Digite o nome do cliente que deseja alterar a data:");
			    
			    if (clienteUpdate != null && !clienteUpdate.trim().isEmpty()) {
			        
			        String novaData = JOptionPane.showInputDialog(null, "Digite a nova data de saída:");

			        if (novaData != null && !novaData.trim().isEmpty()) {
			            
			            org.bson.Document filtroUpdate = new org.bson.Document("cliente", clienteUpdate);

			            org.bson.Document alteracao = new org.bson.Document("$set", new org.bson.Document("data_saida", novaData));

			            com.mongodb.client.result.UpdateResult resultado = ConexaoMongo.pegaColecao().updateOne(filtroUpdate, alteracao);

			            if (resultado.getModifiedCount() > 0) {
			                JOptionPane.showMessageDialog(null, "Sucesso! Data alterada para " + novaData);
			            } else {
			                JOptionPane.showMessageDialog(null, "Cliente não encontrado ou a data já era essa.");
			            }
			        }
			    }
			    
			    break;
			
			case "4": 

			    String clienteReplace = JOptionPane.showInputDialog(null, "Digite o nome do cliente que terá a reserva substituída:");

			    if (clienteReplace != null && !clienteReplace.trim().isEmpty()) {

			        String novoPacote = JOptionPane.showInputDialog(null, "Novo Pacote:");
			        String novoValorStr = JOptionPane.showInputDialog(null, "Novo Valor:");
			        String novaSaida = JOptionPane.showInputDialog(null, "Nova Data de saída:");
			        String novoStatus = JOptionPane.showInputDialog(null, "Novo Status:");

			        if (novoPacote != null && novoValorStr != null && novaSaida != null && novoStatus != null) {
			            
			            double novoValor = Double.parseDouble(novoValorStr);

			            org.bson.Document filtroReplace = new org.bson.Document("cliente", clienteReplace);

			            org.bson.Document documentoSubstituto = new org.bson.Document()
			                    .append("cliente", clienteReplace) // Mantemos o mesmo cliente
			                    .append("pacote", novoPacote)
			                    .append("valor", novoValor)
			                    .append("data_saida", novaSaida)
			                    .append("status", novoStatus);

			            com.mongodb.client.result.UpdateResult resReplace = ConexaoMongo.pegaColecao().replaceOne(filtroReplace, documentoSubstituto);

			            if (resReplace.getModifiedCount() > 0) {
			                JOptionPane.showMessageDialog(null, "Sucesso! Reserva substituída.");
			            } else {
			                JOptionPane.showMessageDialog(null, "Nenhuma reserva encontrada.");
			            }
			        }
			    }
			    
			    break;
				
			case "5": 
				
			    String clienteDelete = JOptionPane.showInputDialog(null, "Digite o nome do cliente para cancelar a reserva:");

			    if (clienteDelete != null && !clienteDelete.trim().isEmpty()) {

			        org.bson.Document filtroDelete = new org.bson.Document("cliente", clienteDelete);

			        com.mongodb.client.result.DeleteResult resDelete = ConexaoMongo.pegaColecao().deleteOne(filtroDelete);

			        if (resDelete.getDeletedCount() > 0) {
			            JOptionPane.showMessageDialog(null, "Sucesso! Reserva cancelada.");
			        } else {
			            JOptionPane.showMessageDialog(null, "Nenhuma reserva encontrada.");
			        }
			    }
			    
			    break;
			
			case "6": 
				
			    org.bson.Document grupo = new org.bson.Document("$group",
			            new org.bson.Document("_id", "$pacote")
			            .append("quantidade", new org.bson.Document("$sum", 1))
			            .append("total_vendas", new org.bson.Document("$sum", "$valor"))
			    );

			    java.util.List<org.bson.Document> pipeline = java.util.Arrays.asList(grupo);

			    com.mongodb.client.AggregateIterable<org.bson.Document> relatorioAgg = ConexaoMongo.pegaColecao().aggregate(pipeline);

			    String textoRelatorio = "--- RELATÓRIO DE VENDAS POR DESTINO ---\n\n";

			    for (org.bson.Document linha : relatorioAgg) {
			    	
			        textoRelatorio += "Destino: " + linha.getString("_id") + "\n";
			        textoRelatorio += "Reservas: " + linha.getInteger("quantidade") + "\n";
			        textoRelatorio += "Total Arrecadado: R$ " + linha.get("total_vendas") + "\n"; 
			        textoRelatorio += "---------------------------------\n";
			    }

			    JOptionPane.showMessageDialog(null, textoRelatorio);
			    
			    break;
				
			case "0": 
				
				System.exit(0); 
				
				break;
			
			default: 
				
				JOptionPane.showMessageDialog(null, "Opção Invalida!"); 
				
				break;
			
			}
			
		}

	}
	
}
