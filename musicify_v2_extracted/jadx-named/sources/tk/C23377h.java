package tk;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.C19981l;
import org.conscrypt.Conscrypt;
import p721jk.EnumC19605z;
import sk.C23238d;
import sk.C23242h;

/* JADX INFO: renamed from: tk.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23377h implements InterfaceC23379j {

    /* JADX INFO: renamed from: a */
    public static final a f78074a = new a();

    /* JADX INFO: renamed from: tk.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements C23378i.a {
        @Override // tk.C23378i.a
        /* JADX INFO: renamed from: b */
        public final boolean mo29677b(SSLSocket sSLSocket) {
            return C23238d.f77542d && Conscrypt.isConscrypt(sSLSocket);
        }

        @Override // tk.C23378i.a
        /* JADX INFO: renamed from: c */
        public final InterfaceC23379j mo29678c(SSLSocket sSLSocket) {
            return new C23377h();
        }
    }

    @Override // tk.InterfaceC23379j
    /* JADX INFO: renamed from: a */
    public final boolean mo29672a() {
        boolean z10 = C23238d.f77542d;
        return C23238d.f77542d;
    }

    @Override // tk.InterfaceC23379j
    /* JADX INFO: renamed from: b */
    public final boolean mo29673b(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // tk.InterfaceC23379j
    /* JADX INFO: renamed from: c */
    public final String mo29674c(SSLSocket sSLSocket) {
        if (mo29673b(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // tk.InterfaceC23379j
    /* JADX INFO: renamed from: d */
    public final void mo29675d(SSLSocket sSLSocket, String str, List<? extends EnumC19605z> protocols) {
        C19981l.m26525g(protocols, "protocols");
        if (mo29673b(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            C23242h c23242h = C23242h.f77556a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) C23242h.a.m29545a(protocols).toArray(new String[0]));
        }
    }
}
