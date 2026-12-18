
package Agent.Boleto.Service;

import Agent.Boleto.Model.Boleto;
import Agent.Boleto.Repository.BoletoRepository;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.LoadState;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class BoletoService {

    private final BoletoRepository repositor;

    public BoletoService(BoletoRepository repositor) {
        this.repositor = repositor;
    }

    public void verificarBoleto() {

        try (Playwright playwright = Playwright.create()) {

            Browser browser =
                    playwright.chromium().connectOverCDP(
                            "https://SEUIP/9222"
                    );

            if (browser.contexts().isEmpty()) {

                throw new IllegalStateException(
                        "Nenhum contexto do Edge foi encontrado."
                );
            }

            BrowserContext context =
                    browser.contexts().get(0);

            if (context.pages().isEmpty()) {

                throw new IllegalStateException(
                        "Nenhuma página aberta foi encontrada no Edge."
                );
            }

            Page page =
                    context.pages().get(0);

            System.out.println(
                    "Edge conectado via CDP."
            );

            System.out.println(
                    "Página atual: " + page.url()
            );

            page.waitForLoadState(
                    LoadState.DOMCONTENTLOADED
            );

            System.out.println(
                    "Continuando com a automação do boleto..."
            );

            page.locator("a[href='#Financeiro']")
                    .hover();

            page.locator("#segunda_via_boleto")
                    .click();

            Locator boleto =
                    page.locator(
                            "input[name='B1'][value='Boleto']"
                    );

            if (boleto.isVisible()) {

                System.out.println(
                        "Boleto disponível."
                );

                Download download =
                        page.waitForDownload(() -> {

                            boleto.click();

                        });

                Path arquivo =
                        download.path();

                try (PDDocument documento =
                             Loader.loadPDF(arquivo.toFile())) {

                    PDFTextStripper stripper =
                            new PDFTextStripper();

                    String pdf =
                            stripper.getText(documento);

                    System.out.println(
                            "PDF extraído com sucesso."
                    );

                    String valorTexto =
                            extrairValor(pdf);

                    String vencimentoTexto =
                            extrairVencimento(pdf);

                    BigDecimal valor =
                            converterValor(valorTexto);

                    LocalDate vencimento =
                            converterData(vencimentoTexto);

                    Boleto boletoEntity =
                            new Boleto(
                                    valor,
                                    vencimento
                            );

                    salvar(boletoEntity);

                    System.out.println(
                            "Boleto salvo com sucesso."
                    );
                }

            } else {

                System.out.println(
                        "Boleto indisponível."
                );
            }

        } catch (IOException e) {

            System.out.println(
                    "Erro ao processar o PDF: "
                            + e.getMessage()
            );

        } catch (Exception e) {

            System.out.println(
                    "Erro na automação: "
                            + e.getMessage()
            );
        }
    }

    private String extrairValor(String texto) {

        return "";
    }

    private String extrairVencimento(String texto) {

        return "";
    }

    private BigDecimal converterValor(
            String valorTexto) {

        return new BigDecimal(
                valorTexto
                        .replace(".", "")
                        .replace(",", ".")
        );
    }

    private LocalDate converterData(
            String dataTexto) {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern(
                        "dd/MM/yyyy"
                );

        return LocalDate.parse(
                dataTexto,
                formatter
        );
    }

    private void salvar(Boleto boleto) {

        repositor.save(boleto);
    }
}
