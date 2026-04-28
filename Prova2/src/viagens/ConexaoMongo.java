package viagens;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class ConexaoMongo {
	
	public static MongoCollection<Document> pegaColecao() {
		
		String uri = "mongodb+srv://lucasb29:dunaparte2@clusterprova.yklanxo.mongodb.net/?appName=ClusterProva";
        
        MongoClient cliente = MongoClients.create(uri);
        MongoDatabase banco = cliente.getDatabase("agencia_turismo");
		
		return banco.getCollection("reservas");
		
	}
}
