package tk;

import java.util.List;
import javax.net.ssl.SSLSocket;
import jk.z;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f76329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f76330b;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        boolean b(SSLSocket sSLSocket);

        j c(SSLSocket sSLSocket);
    }

    public i(a aVar) {
        this.f76329a = aVar;
    }

    @Override // tk.j
    public final boolean a() {
        return true;
    }

    @Override // tk.j
    public final boolean b(SSLSocket sSLSocket) {
        return this.f76329a.b(sSLSocket);
    }

    @Override // tk.j
    public final String c(SSLSocket sSLSocket) {
        j jVarE = e(sSLSocket);
        if (jVarE != null) {
            return jVarE.c(sSLSocket);
        }
        return null;
    }

    @Override // tk.j
    public final void d(SSLSocket sSLSocket, String str, List<? extends z> protocols) {
        l.g(protocols, "protocols");
        j jVarE = e(sSLSocket);
        if (jVarE != null) {
            jVarE.d(sSLSocket, str, protocols);
        }
    }

    public final synchronized j e(SSLSocket sSLSocket) {
        try {
            if (this.f76330b == null && this.f76329a.b(sSLSocket)) {
                this.f76330b = this.f76329a.c(sSLSocket);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f76330b;
    }
}
