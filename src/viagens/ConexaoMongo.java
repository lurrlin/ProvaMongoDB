package viagens;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class ConexaoMongo {
	
	public static MongoCollection<Document> pegaColecao() {
		
		MongoClient cliente = MongoClients.create("mongodb://localhost:27017");
		MongoDatabase banco = cliente.getDatabase("agencia_turismo");
		
		return banco.getCollection("reservas");
		
	}
}
