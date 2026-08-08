package triange.iset.metier;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class Triangle {
    private float base;
    private float hauteur;

    public Triangle(float base, float hauteur) {
        this.base = base;
        this.hauteur = hauteur;
    }

    public float getBase() {
        return base;
    }

    public void setBase(float base) {
        this.base = base;
    }

    public float getHauteur() {
        return hauteur;
    }

    public void setHauteur(float hauteur) {
        this.hauteur = hauteur;
    }
    //
    public float surface() {
        return base * hauteur/2;
    }

    public float perimetre() {
        double hypothenuse = Math.sqrt((base * base) + (hauteur * hauteur));
        return (float) (base + hauteur + hypothenuse);
    }

    public void transformToIsocele() {
        float cote = Math.max(base, hauteur);
        this.base = cote;
        this.hauteur = cote;
    }

    //
    public float surfaceViaAPI() throws Exception {
        String expression = String.format("(%f*%f)/2", base, hauteur);
        String url = "https://api.mathjs.org/v4/?expr=" + expression;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofMillis(500)) // Timeout de 0.5 secondes
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return Float.parseFloat(response.body());
        }
    public void setToRectangle() {
        float nouvelleHauteur = (float) Math.sqrt(base * base + hauteur * hauteur);
        this.hauteur = nouvelleHauteur;
    }
    }

