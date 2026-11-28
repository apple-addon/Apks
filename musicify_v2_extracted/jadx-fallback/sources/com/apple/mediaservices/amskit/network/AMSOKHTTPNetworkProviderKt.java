package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"CHECK_INTERMEDIATE_MARKER_OID", "", "CHECK_LEAF_MARKER_OID", "checkCertificateHasOid", "", "certificate", "Ljava/security/cert/Certificate;", "oid", "customHostnameVerifier", "Ljavax/net/ssl/HostnameVerifier;", "getCustomHostnameVerifier", "()Ljavax/net/ssl/HostnameVerifier;", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AMSOKHTTPNetworkProviderKt {
    private static final java.lang.String CHECK_INTERMEDIATE_MARKER_OID = "1.2.840.113635.100.6.2.12";
    private static final java.lang.String CHECK_LEAF_MARKER_OID = "1.2.840.113635.100.6.27.2";
    private static final javax.net.ssl.HostnameVerifier customHostnameVerifier = null;

    static {
            com.apple.mediaservices.amskit.network.c r0 = new com.apple.mediaservices.amskit.network.c
            r0.<init>()
            com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProviderKt.customHostnameVerifier = r0
            return
    }

    public static /* synthetic */ boolean a(java.lang.String r0, javax.net.ssl.SSLSession r1) {
            boolean r0 = customHostnameVerifier$lambda$0(r0, r1)
            return r0
    }

    private static final boolean checkCertificateHasOid(java.security.cert.Certificate r1, java.lang.String r2) {
            boolean r0 = r1 instanceof java.security.cert.X509Certificate
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            java.security.cert.X509Certificate r1 = (java.security.cert.X509Certificate) r1
            java.util.Set r1 = r1.getNonCriticalExtensionOIDs()
            boolean r1 = r1.contains(r2)
            return r1
    }

    private static final boolean customHostnameVerifier$lambda$0(java.lang.String r4, javax.net.ssl.SSLSession r5) {
            java.lang.String r0 = "get(...)"
            javax.net.ssl.HostnameVerifier r1 = javax.net.ssl.HttpsURLConnection.getDefaultHostnameVerifier()
            boolean r1 = r1.verify(r4, r5)
            r2 = 0
            if (r1 != 0) goto Le
            return r2
        Le:
            java.lang.String r1 = "gsd.apple.com"
            boolean r4 = kotlin.jvm.internal.l.c(r4, r1)
            r1 = 1
            if (r4 != 0) goto L18
            return r1
        L18:
            java.security.cert.Certificate[] r4 = r5.getPeerCertificates()     // Catch: java.lang.Exception -> L3e
            int r5 = r4.length     // Catch: java.lang.Exception -> L3e
            r3 = 3
            if (r5 == r3) goto L21
            return r2
        L21:
            r5 = r4[r2]     // Catch: java.lang.Exception -> L3e
            kotlin.jvm.internal.l.f(r5, r0)     // Catch: java.lang.Exception -> L3e
            java.lang.String r3 = "1.2.840.113635.100.6.27.2"
            boolean r5 = checkCertificateHasOid(r5, r3)     // Catch: java.lang.Exception -> L3e
            if (r5 != 0) goto L2f
            return r2
        L2f:
            r4 = r4[r1]     // Catch: java.lang.Exception -> L3e
            kotlin.jvm.internal.l.f(r4, r0)     // Catch: java.lang.Exception -> L3e
            java.lang.String r5 = "1.2.840.113635.100.6.2.12"
            boolean r4 = checkCertificateHasOid(r4, r5)     // Catch: java.lang.Exception -> L3e
            if (r4 != 0) goto L3d
            return r2
        L3d:
            return r1
        L3e:
            return r2
    }

    public static final javax.net.ssl.HostnameVerifier getCustomHostnameVerifier() {
            javax.net.ssl.HostnameVerifier r0 = com.apple.mediaservices.amskit.network.AMSOKHTTPNetworkProviderKt.customHostnameVerifier
            return r0
    }
}
