package wk;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v {
    public static final B a(G g10) {
        kotlin.jvm.internal.l.g(g10, "<this>");
        return new B(g10);
    }

    public static final C b(I i10) {
        kotlin.jvm.internal.l.g(i10, "<this>");
        return new C(i10);
    }

    public static final boolean c(AssertionError assertionError) {
        Logger logger = w.f82450a;
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? Gj.A.F(message, "getsockname failed", false) : false) {
                return true;
            }
        }
        return false;
    }

    public static final C6713c d(Socket socket) throws IOException {
        Logger logger = w.f82450a;
        H h3 = new H(socket);
        OutputStream outputStream = socket.getOutputStream();
        kotlin.jvm.internal.l.f(outputStream, "getOutputStream(...)");
        return new C6713c(h3, new y(outputStream, h3));
    }

    public static final C6714d e(Socket socket) throws IOException {
        Logger logger = w.f82450a;
        H h3 = new H(socket);
        InputStream inputStream = socket.getInputStream();
        kotlin.jvm.internal.l.f(inputStream, "getInputStream(...)");
        return new C6714d(h3, new r(inputStream, h3));
    }

    public static final r f(InputStream inputStream) {
        Logger logger = w.f82450a;
        kotlin.jvm.internal.l.g(inputStream, "<this>");
        return new r(inputStream, new J());
    }
}
