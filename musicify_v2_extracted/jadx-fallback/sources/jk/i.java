package jk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final jk.i.b f61383b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final jk.i.a f61384c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.LinkedHashMap f61385d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final jk.i f61386e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final jk.i f61387f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final jk.i f61388g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final jk.i f61389h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final jk.i f61390i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final jk.i f61391j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final jk.i f61392k = null;
    public static final jk.i l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final jk.i f61393m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final jk.i f61394n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final jk.i f61395o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final jk.i f61396p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final jk.i f61397q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final jk.i f61398r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final jk.i f61399s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final jk.i f61400t = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f61401a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Comparator<java.lang.String> {
        @Override // java.util.Comparator
        public final int compare(java.lang.String r4, java.lang.String r5) {
                r3 = this;
                java.lang.String r4 = (java.lang.String) r4
                java.lang.String r5 = (java.lang.String) r5
                java.lang.String r3 = "a"
                kotlin.jvm.internal.l.g(r4, r3)
                java.lang.String r3 = "b"
                kotlin.jvm.internal.l.g(r5, r3)
                int r3 = r4.length()
                int r0 = r5.length()
                int r3 = java.lang.Math.min(r3, r0)
                r0 = 4
            L1b:
                if (r0 >= r3) goto L31
                char r1 = r4.charAt(r0)
                char r2 = r5.charAt(r0)
                if (r1 == r2) goto L2e
                int r3 = kotlin.jvm.internal.l.h(r1, r2)
                if (r3 >= 0) goto L3f
                goto L3d
            L2e:
                int r0 = r0 + 1
                goto L1b
            L31:
                int r3 = r4.length()
                int r4 = r5.length()
                if (r3 == r4) goto L41
                if (r3 >= r4) goto L3f
            L3d:
                r3 = -1
                return r3
            L3f:
                r3 = 1
                return r3
            L41:
                r3 = 0
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static final jk.i a(jk.i.b r1, java.lang.String r2) {
                jk.i r1 = new jk.i
                r1.<init>(r2)
                java.util.LinkedHashMap r0 = jk.i.f61385d
                r0.put(r2, r1)
                return r1
        }

        public final synchronized jk.i b(java.lang.String r8) {
                r7 = this;
                monitor-enter(r7)
                java.lang.String r0 = "javaName"
                kotlin.jvm.internal.l.g(r8, r0)     // Catch: java.lang.Throwable -> L4b
                java.util.LinkedHashMap r0 = jk.i.f61385d     // Catch: java.lang.Throwable -> L4b
                java.lang.Object r1 = r0.get(r8)     // Catch: java.lang.Throwable -> L4b
                jk.i r1 = (jk.i) r1     // Catch: java.lang.Throwable -> L4b
                if (r1 != 0) goto L50
                java.lang.String r1 = "TLS_"
                r2 = 0
                boolean r3 = Gj.w.E(r8, r1, r2)     // Catch: java.lang.Throwable -> L4b
                java.lang.String r4 = "SSL_"
                java.lang.String r5 = "this as java.lang.String).substring(startIndex)"
                r6 = 4
                if (r3 == 0) goto L2a
                java.lang.String r1 = r8.substring(r6)     // Catch: java.lang.Throwable -> L4b
                kotlin.jvm.internal.l.f(r1, r5)     // Catch: java.lang.Throwable -> L4b
                java.lang.String r1 = r4.concat(r1)     // Catch: java.lang.Throwable -> L4b
                goto L3d
            L2a:
                boolean r2 = Gj.w.E(r8, r4, r2)     // Catch: java.lang.Throwable -> L4b
                if (r2 == 0) goto L3c
                java.lang.String r2 = r8.substring(r6)     // Catch: java.lang.Throwable -> L4b
                kotlin.jvm.internal.l.f(r2, r5)     // Catch: java.lang.Throwable -> L4b
                java.lang.String r1 = r1.concat(r2)     // Catch: java.lang.Throwable -> L4b
                goto L3d
            L3c:
                r1 = r8
            L3d:
                java.lang.Object r1 = r0.get(r1)     // Catch: java.lang.Throwable -> L4b
                jk.i r1 = (jk.i) r1     // Catch: java.lang.Throwable -> L4b
                if (r1 != 0) goto L4d
                jk.i r1 = new jk.i     // Catch: java.lang.Throwable -> L4b
                r1.<init>(r8)     // Catch: java.lang.Throwable -> L4b
                goto L4d
            L4b:
                r8 = move-exception
                goto L52
            L4d:
                r0.put(r8, r1)     // Catch: java.lang.Throwable -> L4b
            L50:
                monitor-exit(r7)
                return r1
            L52:
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L4b
                throw r8
        }
    }

    static {
            jk.i$b r0 = new jk.i$b
            r0.<init>()
            jk.i.f61383b = r0
            jk.i$a r1 = new jk.i$a
            r1.<init>()
            jk.i.f61384c = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            jk.i.f61385d = r1
            java.lang.String r1 = "SSL_RSA_WITH_NULL_MD5"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "SSL_RSA_WITH_NULL_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "SSL_RSA_EXPORT_WITH_RC4_40_MD5"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "SSL_RSA_WITH_RC4_128_MD5"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "SSL_RSA_WITH_RC4_128_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "SSL_RSA_EXPORT_WITH_DES40_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "SSL_RSA_WITH_DES_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "SSL_RSA_WITH_3DES_EDE_CBC_SHA"
            jk.i r1 = jk.i.b.a(r0, r1)
            jk.i.f61386e = r1
            java.lang.String r1 = "SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "SSL_DHE_DSS_WITH_DES_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "SSL_DHE_RSA_WITH_DES_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "SSL_DH_anon_EXPORT_WITH_RC4_40_MD5"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "SSL_DH_anon_WITH_RC4_128_MD5"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "SSL_DH_anon_WITH_DES_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "SSL_DH_anon_WITH_3DES_EDE_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_KRB5_WITH_DES_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_KRB5_WITH_3DES_EDE_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_KRB5_WITH_RC4_128_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_KRB5_WITH_DES_CBC_MD5"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_KRB5_WITH_3DES_EDE_CBC_MD5"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_KRB5_WITH_RC4_128_MD5"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_KRB5_EXPORT_WITH_RC4_40_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_KRB5_EXPORT_WITH_RC4_40_MD5"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_RSA_WITH_AES_128_CBC_SHA"
            jk.i r1 = jk.i.b.a(r0, r1)
            jk.i.f61387f = r1
            java.lang.String r1 = "TLS_DHE_DSS_WITH_AES_128_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_DHE_RSA_WITH_AES_128_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_DH_anon_WITH_AES_128_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_RSA_WITH_AES_256_CBC_SHA"
            jk.i r1 = jk.i.b.a(r0, r1)
            jk.i.f61388g = r1
            java.lang.String r1 = "TLS_DHE_DSS_WITH_AES_256_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_DHE_RSA_WITH_AES_256_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_DH_anon_WITH_AES_256_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_RSA_WITH_NULL_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_RSA_WITH_AES_128_CBC_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_RSA_WITH_AES_256_CBC_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_DHE_DSS_WITH_AES_128_CBC_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_RSA_WITH_CAMELLIA_128_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_DHE_RSA_WITH_AES_128_CBC_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_DHE_DSS_WITH_AES_256_CBC_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_DHE_RSA_WITH_AES_256_CBC_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_DH_anon_WITH_AES_128_CBC_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_DH_anon_WITH_AES_256_CBC_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_RSA_WITH_CAMELLIA_256_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_PSK_WITH_RC4_128_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_PSK_WITH_3DES_EDE_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_PSK_WITH_AES_128_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_PSK_WITH_AES_256_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_RSA_WITH_SEED_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_RSA_WITH_AES_128_GCM_SHA256"
            jk.i r1 = jk.i.b.a(r0, r1)
            jk.i.f61389h = r1
            java.lang.String r1 = "TLS_RSA_WITH_AES_256_GCM_SHA384"
            jk.i r1 = jk.i.b.a(r0, r1)
            jk.i.f61390i = r1
            java.lang.String r1 = "TLS_DHE_RSA_WITH_AES_128_GCM_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_DHE_RSA_WITH_AES_256_GCM_SHA384"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_DHE_DSS_WITH_AES_128_GCM_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_DHE_DSS_WITH_AES_256_GCM_SHA384"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_DH_anon_WITH_AES_128_GCM_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_DH_anon_WITH_AES_256_GCM_SHA384"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_EMPTY_RENEGOTIATION_INFO_SCSV"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_FALLBACK_SCSV"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_ECDSA_WITH_NULL_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_ECDSA_WITH_RC4_128_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDHE_ECDSA_WITH_NULL_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDHE_ECDSA_WITH_RC4_128_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_RSA_WITH_NULL_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_RSA_WITH_RC4_128_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDHE_RSA_WITH_NULL_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDHE_RSA_WITH_RC4_128_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA"
            jk.i r1 = jk.i.b.a(r0, r1)
            jk.i.f61391j = r1
            java.lang.String r1 = "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA"
            jk.i r1 = jk.i.b.a(r0, r1)
            jk.i.f61392k = r1
            java.lang.String r1 = "TLS_ECDH_anon_WITH_NULL_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_anon_WITH_RC4_128_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_anon_WITH_AES_128_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_anon_WITH_AES_256_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256"
            jk.i r1 = jk.i.b.a(r0, r1)
            jk.i.l = r1
            java.lang.String r1 = "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384"
            jk.i r1 = jk.i.b.a(r0, r1)
            jk.i.f61393m = r1
            java.lang.String r1 = "TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256"
            jk.i r1 = jk.i.b.a(r0, r1)
            jk.i.f61394n = r1
            java.lang.String r1 = "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384"
            jk.i r1 = jk.i.b.a(r0, r1)
            jk.i.f61395o = r1
            java.lang.String r1 = "TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256"
            jk.i r1 = jk.i.b.a(r0, r1)
            jk.i.f61396p = r1
            java.lang.String r1 = "TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256"
            jk.i r1 = jk.i.b.a(r0, r1)
            jk.i.f61397q = r1
            java.lang.String r1 = "TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_AES_128_GCM_SHA256"
            jk.i r1 = jk.i.b.a(r0, r1)
            jk.i.f61398r = r1
            java.lang.String r1 = "TLS_AES_256_GCM_SHA384"
            jk.i r1 = jk.i.b.a(r0, r1)
            jk.i.f61399s = r1
            java.lang.String r1 = "TLS_CHACHA20_POLY1305_SHA256"
            jk.i r1 = jk.i.b.a(r0, r1)
            jk.i.f61400t = r1
            java.lang.String r1 = "TLS_AES_128_CCM_SHA256"
            jk.i.b.a(r0, r1)
            java.lang.String r1 = "TLS_AES_128_CCM_8_SHA256"
            jk.i.b.a(r0, r1)
            return
    }

    public i(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f61401a = r1
            return
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f61401a
            return r0
    }
}
