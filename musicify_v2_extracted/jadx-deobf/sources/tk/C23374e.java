package tk;

import javax.net.ssl.SSLSocket;
import p149Gj.C1732w;
import p163Hd.C1938a;

/* JADX INFO: renamed from: tk.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23374e implements C23378i.a {
    @Override // tk.C23378i.a
    /* JADX INFO: renamed from: b */
    public final boolean mo29677b(SSLSocket sSLSocket) {
        return C1732w.m2973E(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // tk.C23378i.a
    /* JADX INFO: renamed from: c */
    public final InterfaceC23379j mo29678c(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError(C1938a.m3233c(cls, "No OpenSSLSocketImpl superclass of socket of type "));
            }
        }
        return new C23375f(superclass);
    }
}
