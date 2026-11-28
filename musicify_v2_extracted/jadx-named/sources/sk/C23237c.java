package sk;

import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.C19981l;
import org.bouncycastle.jsse.provider.BouncyCastleJsseProvider;
import p721jk.EnumC19605z;

/* JADX INFO: renamed from: sk.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23237c extends C23242h {

    /* JADX INFO: renamed from: d */
    public static final boolean f77540d;

    /* JADX INFO: renamed from: c */
    public final Provider f77541c = new BouncyCastleJsseProvider();

    /* JADX INFO: renamed from: sk.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        boolean z10 = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, a.class.getClassLoader());
            z10 = true;
        } catch (ClassNotFoundException unused) {
        }
        f77540d = z10;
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
        SSLContext sSLContext = SSLContext.getInstance("TLS", this.f77541c);
        C19981l.m26524f(sSLContext, "getInstance(\"TLS\", provider)");
        return sSLContext;
    }

    @Override // sk.C23242h
    /* JADX INFO: renamed from: j */
    public final X509TrustManager mo29539j() throws NoSuchAlgorithmException, KeyStoreException, NoSuchProviderException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("PKIX", "BCJSSE");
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
