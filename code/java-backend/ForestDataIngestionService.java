public class ForestDataIngestionService {

    public static void main(String[] args) {
        ForestDataIngestionService service =
                new ForestDataIngestionService();

        String rawData = "Satellite forest data";
        service.ingestData(rawData);
    }

    public void ingestData(String rawData) {

        // Step 1: Validation
        if (rawData == null || rawData.isEmpty()) {
            System.out.println("Data is invalid");
            return;
        }

        // Step 2: Filtering
        if (!rawData.contains("forest")) {
            System.out.println("Data filtered out (not forest related)");
            return;
        }

        // Step 3: Accept data
        System.out.println("Data accepted: " + rawData);
    }
}
