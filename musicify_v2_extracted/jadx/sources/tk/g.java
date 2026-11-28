package tk;

import java.util.List;
import javax.net.ssl.SSLSocket;
import jk.z;
import kotlin.jvm.internal.l;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f76327a = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements i.a {
        @Override // tk.i.a
        public final boolean b(SSLSocket sSLSocket) {
            boolean z10 = sk.c.f75803d;
            return false;
        }

        @Override // tk.i.a
        public final j c(SSLSocket sSLSocket) {
            return new g();
        }
    }

    @Override // tk.j
    public final boolean a() {
        boolean z10 = sk.c.f75803d;
        return sk.c.f75803d;
    }

    @Override // tk.j
    public final boolean b(SSLSocket sSLSocket) {
        return false;
    }

    @Override // tk.j
    public final String c(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : applicationProtocol.equals("")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // tk.j
    public final void d(SSLSocket sSLSocket, String str, List<? extends z> protocols) {
        l.g(protocols, "protocols");
        if (b(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            sk.h hVar = sk.h.f75819a;
            parameters.setApplicationProtocols((String[]) sk.h.a.a(protocols).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
