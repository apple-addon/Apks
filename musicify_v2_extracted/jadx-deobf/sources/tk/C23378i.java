package tk;

import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.C19981l;
import p721jk.EnumC19605z;

/* JADX INFO: renamed from: tk.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23378i implements InterfaceC23379j {

    /* JADX INFO: renamed from: a */
    public final a f78075a;

    /* JADX INFO: renamed from: b */
    public InterfaceC23379j f78076b;

    /* JADX INFO: renamed from: tk.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: b */
        boolean mo29677b(SSLSocket sSLSocket);

        /* JADX INFO: renamed from: c */
        InterfaceC23379j mo29678c(SSLSocket sSLSocket);
    }

    public C23378i(a aVar) {
        this.f78075a = aVar;
    }

    @Override // tk.InterfaceC23379j
    /* JADX INFO: renamed from: a */
    public final boolean mo29672a() {
        return true;
    }

    @Override // tk.InterfaceC23379j
    /* JADX INFO: renamed from: b */
    public final boolean mo29673b(SSLSocket sSLSocket) {
        return this.f78075a.mo29677b(sSLSocket);
    }

    @Override // tk.InterfaceC23379j
    /* JADX INFO: renamed from: c */
    public final String mo29674c(SSLSocket sSLSocket) {
        InterfaceC23379j interfaceC23379jM29679e = m29679e(sSLSocket);
        if (interfaceC23379jM29679e != null) {
            return interfaceC23379jM29679e.mo29674c(sSLSocket);
        }
        return null;
    }

    @Override // tk.InterfaceC23379j
    /* JADX INFO: renamed from: d */
    public final void mo29675d(SSLSocket sSLSocket, String str, List<? extends EnumC19605z> protocols) {
        C19981l.m26525g(protocols, "protocols");
        InterfaceC23379j interfaceC23379jM29679e = m29679e(sSLSocket);
        if (interfaceC23379jM29679e != null) {
            interfaceC23379jM29679e.mo29675d(sSLSocket, str, protocols);
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized InterfaceC23379j m29679e(SSLSocket sSLSocket) {
        try {
            if (this.f78076b == null && this.f78075a.mo29677b(sSLSocket)) {
                this.f78076b = this.f78075a.mo29678c(sSLSocket);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f78076b;
    }
}
