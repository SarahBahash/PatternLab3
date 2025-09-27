/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab3.pattenrs;

/**
 *
 * @author sarah
 */
// Prototype interface
interface DocumentTemplate extends Cloneable {
    DocumentTemplate clone();
    void modify();
}

// Concrete implementation: Article
class ArticleTemplate implements DocumentTemplate {
    @Override
    public DocumentTemplate clone() {
        return new ArticleTemplate();
    }
    @Override
    public void modify() {
        System.out.println("Modifying Article Template...");
    }
}

// Concrete implementation: Report
class ReportTemplate implements DocumentTemplate {
    @Override
    public DocumentTemplate clone() {
        return new ReportTemplate();
    }
    @Override
    public void modify() {
        System.out.println("Modifying Report Template...");
    }
}

// Concrete implementation: Brochure
class BrochureTemplate implements DocumentTemplate {
    @Override
    public DocumentTemplate clone() {
        return new BrochureTemplate();
    }
    @Override
    public void modify() {
        System.out.println("Modifying Brochure Template...");
    }
}

// Client
public class DocumentGenerationSystem {
    public static void main(String[] args) {
        DocumentTemplate article = new ArticleTemplate();
        DocumentTemplate report = new ReportTemplate();
        DocumentTemplate brochure = new BrochureTemplate();

        DocumentTemplate a1 = article.clone();
        a1.modify();

        DocumentTemplate r1 = report.clone();
        r1.modify();

        DocumentTemplate b1 = brochure.clone();
        b1.modify();
    }
}
