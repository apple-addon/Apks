package p939wk;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;

/* JADX INFO: renamed from: wk.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24758v {
    /* JADX INFO: renamed from: a */
    public static final C24727B m30834a(InterfaceC24732G interfaceC24732G) {
        C19981l.m26525g(interfaceC24732G, "<this>");
        return new C24727B(interfaceC24732G);
    }

    /* JADX INFO: renamed from: b */
    public static final C24728C m30835b(InterfaceC24734I interfaceC24734I) {
        C19981l.m26525g(interfaceC24734I, "<this>");
        return new C24728C(interfaceC24734I);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m30836c(AssertionError assertionError) {
        Logger logger = C24759w.f84295a;
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? C1708A.m2849F(message, "getsockname failed", false) : false) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final C24739c m30837d(Socket socket) throws IOException {
        Logger logger = C24759w.f84295a;
        C24733H c24733h = new C24733H(socket);
        OutputStream outputStream = socket.getOutputStream();
        C19981l.m26524f(outputStream, "getOutputStream(...)");
        return new C24739c(c24733h, new C24761y(outputStream, c24733h));
    }

    /* JADX INFO: renamed from: e */
    public static final C24740d m30838e(Socket socket) throws IOException {
        Logger logger = C24759w.f84295a;
        C24733H c24733h = new C24733H(socket);
        InputStream inputStream = socket.getInputStream();
        C19981l.m26524f(inputStream, "getInputStream(...)");
        return new C24740d(c24733h, new C24754r(inputStream, c24733h));
    }

    /* JADX INFO: renamed from: f */
    public static final C24754r m30839f(InputStream inputStream) {
        Logger logger = C24759w.f84295a;
        C19981l.m26525g(inputStream, "<this>");
        return new C24754r(inputStream, new C24735J());
    }
}
