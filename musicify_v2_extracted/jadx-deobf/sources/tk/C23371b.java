package tk;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.C19981l;
import p919vk.AbstractC23862c;

/* JADX INFO: renamed from: tk.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23371b extends AbstractC23862c {

    /* JADX INFO: renamed from: a */
    public final X509TrustManager f78062a;

    /* JADX INFO: renamed from: b */
    public final X509TrustManagerExtensions f78063b;

    public C23371b(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        this.f78062a = x509TrustManager;
        this.f78063b = x509TrustManagerExtensions;
    }

    @Override // p919vk.AbstractC23862c
    /* JADX INFO: renamed from: a */
    public final List mo29676a(String hostname, List chain) throws SSLPeerUnverifiedException {
        C19981l.m26525g(chain, "chain");
        C19981l.m26525g(hostname, "hostname");
        try {
            List<X509Certificate> listCheckServerTrusted = this.f78063b.checkServerTrusted((X509Certificate[]) chain.toArray(new X509Certificate[0]), "RSA", hostname);
            C19981l.m26524f(listCheckServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return listCheckServerTrusted;
        } catch (CertificateException e10) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e10.getMessage());
            sSLPeerUnverifiedException.initCause(e10);
            throw sSLPeerUnverifiedException;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C23371b) && ((C23371b) obj).f78062a == this.f78062a;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f78062a);
    }
}
