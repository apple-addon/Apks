package sk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends sk.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f75817d = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.security.Provider f75818c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            r0 = 0
            java.lang.String r1 = "org.openjsse.net.ssl.OpenJSSE"
            java.lang.Class<sk.g$a> r2 = sk.g.a.class
            java.lang.ClassLoader r2 = r2.getClassLoader()     // Catch: java.lang.ClassNotFoundException -> Ld
            java.lang.Class.forName(r1, r0, r2)     // Catch: java.lang.ClassNotFoundException -> Ld
            r0 = 1
        Ld:
            sk.g.f75817d = r0
            return
    }

    public g() {
            r1 = this;
            r1.<init>()
            org.openjsse.net.ssl.OpenJSSE r0 = new org.openjsse.net.ssl.OpenJSSE
            r0.<init>()
            java.security.Provider r0 = (java.security.Provider) r0
            r1.f75818c = r0
            return
    }

    @Override // sk.h
    public final void d(javax.net.ssl.SSLSocket r1, java.lang.String r2, java.util.List<jk.z> r3) {
            r0 = this;
            java.lang.String r0 = "protocols"
            kotlin.jvm.internal.l.g(r3, r0)
            return
    }

    @Override // sk.h
    public final java.lang.String e(javax.net.ssl.SSLSocket r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // sk.h
    public final javax.net.ssl.SSLContext h() {
            r1 = this;
            java.lang.String r0 = "TLSv1.3"
            java.security.Provider r1 = r1.f75818c
            javax.net.ssl.SSLContext r1 = javax.net.ssl.SSLContext.getInstance(r0, r1)
            java.lang.String r0 = "getInstance(\"TLSv1.3\", provider)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // sk.h
    public final javax.net.ssl.X509TrustManager j() {
            r2 = this;
            java.lang.String r0 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm()
            java.security.Provider r2 = r2.f75818c
            javax.net.ssl.TrustManagerFactory r2 = javax.net.ssl.TrustManagerFactory.getInstance(r0, r2)
            r0 = 0
            r2.init(r0)
            javax.net.ssl.TrustManager[] r2 = r2.getTrustManagers()
            kotlin.jvm.internal.l.d(r2)
            int r0 = r2.length
            r1 = 1
            if (r0 != r1) goto L28
            r0 = 0
            r0 = r2[r0]
            boolean r1 = r0 instanceof javax.net.ssl.X509TrustManager
            if (r1 == 0) goto L28
            java.lang.String r2 = "null cannot be cast to non-null type javax.net.ssl.X509TrustManager"
            kotlin.jvm.internal.l.e(r0, r2)
            javax.net.ssl.X509TrustManager r0 = (javax.net.ssl.X509TrustManager) r0
            return r0
        L28:
            java.lang.String r2 = java.util.Arrays.toString(r2)
            java.lang.String r0 = "toString(this)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.String r0 = "Unexpected default trust managers: "
            java.lang.String r2 = r0.concat(r2)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
    }
}
