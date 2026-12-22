package id.wartegstory.pos;

import android.content.Context;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

/**
 * Jembatan cetak: WebView Android tidak menjalankan window.print().
 * Plugin ini memuat HTML struk ke WebView tersembunyi lalu mengirimnya ke layanan cetak Android,
 * sehingga bisa dicetak ke printer yang terpasang di perangkat (Wi-Fi, USB, Bluetooth lewat print service).
 */
@CapacitorPlugin(name = "PrintBridge")
public class PrintBridgePlugin extends Plugin {

    private WebView holder;

    @PluginMethod
    public void printHtml(final PluginCall call) {
        final String html = call.getString("html");
        final String jobName = call.getString("jobName", "Warteg Story POS");
        if (html == null || html.isEmpty()) {
            call.reject("HTML kosong");
            return;
        }
        getActivity().runOnUiThread(new Runnable() {
            @Override
            public void run() {
                try {
                    final WebView webView = new WebView(getActivity());
                    holder = webView;
                    webView.setWebViewClient(new WebViewClient() {
                        private boolean started = false;

                        @Override
                        public void onPageFinished(WebView view, String url) {
                            if (started) return;
                            started = true;
                            try {
                                PrintManager pm = (PrintManager) getActivity().getSystemService(Context.PRINT_SERVICE);
                                PrintDocumentAdapter adapter = view.createPrintDocumentAdapter(jobName);
                                pm.print(jobName, adapter, new PrintAttributes.Builder().build());
                                call.resolve();
                            } catch (Exception e) {
                                call.reject("Gagal membuka layanan cetak: " + e.getMessage());
                            }
                        }
                    });
                    webView.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null);
                } catch (Exception e) {
                    call.reject("Gagal menyiapkan cetak: " + e.getMessage());
                }
            }
        });
    }
}
