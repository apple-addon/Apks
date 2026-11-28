package sk;

import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.C19981l;
import org.openjsse.net.ssl.OpenJSSE;
import p721jk.EnumC19605z;

/* JADX INFO: renamed from: sk.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23241g extends C23242h {

    /* JADX INFO: renamed from: d */
    public static final boolean f77554d;

    /* JADX INFO: renamed from: c */
    public final Provider f77555c = new OpenJSSE();

    /* JADX INFO: renamed from: sk.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        boolean z10 = false;
        try {
            Class.forName("org.openjsse.net.ssl.OpenJSSE", false, a.class.getClassLoader());
            z10 = true;
        } catch (ClassNotFoundException unused) {
        }
        f77554d = z10;
    }

    @Override // sk.C23242h
    /* JADX INFO: renamed from: d */
    public final void mo29535d(SSLSocket sSLSocket, String str, List<EnumC19605z> protocols) {
        C19981l.m26525g(protocols, "protocols");
    }

    @Override // sk.C23242h
    /* JADX INFO: renamed from: e */
    public final String mo29536e(SSLSocket sSLSocket) {
        return null;
    }

    @Override // sk.C23242h
    /* JADX INFO: renamed from: h */
    public final SSLContext mo29538h() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLSv1.3", this.f77555c);
        C19981l.m26524f(sSLContext, "getInstance(\"TLSv1.3\", provider)");
        return sSLContext;
    }

    @Override // sk.C23242h
    /* JADX INFO: renamed from: j */
    public final X509TrustManager mo29539j() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm(), this.f77555c);
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        C19981l.m26522d(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                C19981l.m26523e(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (X509TrustManager) trustManager;
            }
        }
        String string = Arrays.toString(trustManagers);
        C19981l.m26524f(string, "toString(this)");
        throw new IllegalStateException("Unexpected default trust managers: ".concat(string).toString());
    }
}
