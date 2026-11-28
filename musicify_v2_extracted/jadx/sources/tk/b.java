package tk;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends vk.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X509TrustManager f76316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X509TrustManagerExtensions f76317b;

    public b(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        this.f76316a = x509TrustManager;
        this.f76317b = x509TrustManagerExtensions;
    }

    @Override // vk.c
    public final List a(String hostname, List chain) throws SSLPeerUnverifiedException {
        l.g(chain, "chain");
        l.g(hostname, "hostname");
        try {
            List<X509Certificate> listCheckServerTrusted = this.f76317b.checkServerTrusted((X509Certificate[]) chain.toArray(new X509Certificate[0]), "RSA", hostname);
            l.f(listCheckServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return listCheckServerTrusted;
        } catch (CertificateException e10) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e10.getMessage());
            sSLPeerUnverifiedException.initCause(e10);
            throw sSLPeerUnverifiedException;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b) && ((b) obj).f76316a == this.f76316a;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f76316a);
    }
}
