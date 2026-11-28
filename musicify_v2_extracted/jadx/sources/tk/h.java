package tk;

import java.util.List;
import javax.net.ssl.SSLSocket;
import jk.z;
import kotlin.jvm.internal.l;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f76328a = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements i.a {
        @Override // tk.i.a
        public final boolean b(SSLSocket sSLSocket) {
            return sk.d.f75805d && Conscrypt.isConscrypt(sSLSocket);
        }

        @Override // tk.i.a
        public final j c(SSLSocket sSLSocket) {
            return new h();
        }
    }

    @Override // tk.j
    public final boolean a() {
        boolean z10 = sk.d.f75805d;
        return sk.d.f75805d;
    }

    @Override // tk.j
    public final boolean b(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // tk.j
    public final String c(SSLSocket sSLSocket) {
        if (b(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // tk.j
    public final void d(SSLSocket sSLSocket, String str, List<? extends z> protocols) {
        l.g(protocols, "protocols");
        if (b(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            sk.h hVar = sk.h.f75819a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) sk.h.a.a(protocols).toArray(new String[0]));
        }
    }
}
