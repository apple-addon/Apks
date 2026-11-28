package tk;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.C19981l;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import p721jk.EnumC19605z;
import sk.C23237c;
import sk.C23242h;

/* JADX INFO: renamed from: tk.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23376g implements InterfaceC23379j {

    /* JADX INFO: renamed from: a */
    public static final a f78073a = new a();

    /* JADX INFO: renamed from: tk.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements C23378i.a {
        @Override // tk.C23378i.a
        /* JADX INFO: renamed from: b */
        public final boolean mo29677b(SSLSocket sSLSocket) {
            boolean z10 = C23237c.f77540d;
            return false;
        }

        @Override // tk.C23378i.a
        /* JADX INFO: renamed from: c */
        public final InterfaceC23379j mo29678c(SSLSocket sSLSocket) {
            return new C23376g();
        }
    }

    @Override // tk.InterfaceC23379j
    /* JADX INFO: renamed from: a */
    public final boolean mo29672a() {
        boolean z10 = C23237c.f77540d;
        return C23237c.f77540d;
    }

    @Override // tk.InterfaceC23379j
    /* JADX INFO: renamed from: b */
    public final boolean mo29673b(SSLSocket sSLSocket) {
        return false;
    }

    @Override // tk.InterfaceC23379j
    /* JADX INFO: renamed from: c */
    public final String mo29674c(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : applicationProtocol.equals("")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // tk.InterfaceC23379j
    /* JADX INFO: renamed from: d */
    public final void mo29675d(SSLSocket sSLSocket, String str, List<? extends EnumC19605z> protocols) {
        C19981l.m26525g(protocols, "protocols");
        if (mo29673b(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            C23242h c23242h = C23242h.f77556a;
            parameters.setApplicationProtocols((String[]) C23242h.a.m29545a(protocols).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
