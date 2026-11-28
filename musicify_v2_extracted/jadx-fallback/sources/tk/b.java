package tk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends vk.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final javax.net.ssl.X509TrustManager f76316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.net.http.X509TrustManagerExtensions f76317b;

    public b(javax.net.ssl.X509TrustManager r1, android.net.http.X509TrustManagerExtensions r2) {
            r0 = this;
            r0.<init>()
            r0.f76316a = r1
            r0.f76317b = r2
            return
    }

    @Override // vk.c
    public final java.util.List a(java.lang.String r2, java.util.List r3) throws javax.net.ssl.SSLPeerUnverifiedException {
            r1 = this;
            java.lang.String r0 = "chain"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "hostname"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Collection r3 = (java.util.Collection) r3
            r0 = 0
            java.security.cert.X509Certificate[] r0 = new java.security.cert.X509Certificate[r0]
            java.lang.Object[] r3 = r3.toArray(r0)
            java.security.cert.X509Certificate[] r3 = (java.security.cert.X509Certificate[]) r3
            android.net.http.X509TrustManagerExtensions r1 = r1.f76317b     // Catch: java.security.cert.CertificateException -> L23
            java.lang.String r0 = "RSA"
            java.util.List r1 = r1.checkServerTrusted(r3, r0, r2)     // Catch: java.security.cert.CertificateException -> L23
            java.lang.String r2 = "x509TrustManagerExtensio…ficates, \"RSA\", hostname)"
            kotlin.jvm.internal.l.f(r1, r2)     // Catch: java.security.cert.CertificateException -> L23
            return r1
        L23:
            r1 = move-exception
            javax.net.ssl.SSLPeerUnverifiedException r2 = new javax.net.ssl.SSLPeerUnverifiedException
            java.lang.String r3 = r1.getMessage()
            r2.<init>(r3)
            r2.initCause(r1)
            throw r2
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof tk.b
            if (r0 == 0) goto Le
            tk.b r2 = (tk.b) r2
            javax.net.ssl.X509TrustManager r2 = r2.f76316a
            javax.net.ssl.X509TrustManager r1 = r1.f76316a
            if (r2 != r1) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            javax.net.ssl.X509TrustManager r0 = r0.f76316a
            int r0 = java.lang.System.identityHashCode(r0)
            return r0
    }
}
