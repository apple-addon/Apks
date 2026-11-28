package vk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements javax.net.ssl.HostnameVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final vk.d f77934a = null;

    static {
            vk.d r0 = new vk.d
            r0.<init>()
            vk.d.f77934a = r0
            return
    }

    public static java.util.List a(java.security.cert.X509Certificate r5, int r6) {
            bi.x r0 = p042bi.x.f36258a
            java.util.Collection r5 = r5.getSubjectAlternativeNames()     // Catch: java.security.cert.CertificateParsingException -> L46
            if (r5 != 0) goto L9
            goto L46
        L9:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.security.cert.CertificateParsingException -> L46
            r1.<init>()     // Catch: java.security.cert.CertificateParsingException -> L46
            java.util.Iterator r5 = r5.iterator()     // Catch: java.security.cert.CertificateParsingException -> L46
        L12:
            boolean r2 = r5.hasNext()     // Catch: java.security.cert.CertificateParsingException -> L46
            if (r2 == 0) goto L45
            java.lang.Object r2 = r5.next()     // Catch: java.security.cert.CertificateParsingException -> L46
            java.util.List r2 = (java.util.List) r2     // Catch: java.security.cert.CertificateParsingException -> L46
            if (r2 == 0) goto L12
            int r3 = r2.size()     // Catch: java.security.cert.CertificateParsingException -> L46
            r4 = 2
            if (r3 >= r4) goto L28
            goto L12
        L28:
            r3 = 0
            java.lang.Object r3 = r2.get(r3)     // Catch: java.security.cert.CertificateParsingException -> L46
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)     // Catch: java.security.cert.CertificateParsingException -> L46
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)     // Catch: java.security.cert.CertificateParsingException -> L46
            if (r3 == 0) goto L12
            r3 = 1
            java.lang.Object r2 = r2.get(r3)     // Catch: java.security.cert.CertificateParsingException -> L46
            if (r2 != 0) goto L3f
            goto L12
        L3f:
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.security.cert.CertificateParsingException -> L46
            r1.add(r2)     // Catch: java.security.cert.CertificateParsingException -> L46
            goto L12
        L45:
            return r1
        L46:
            return r0
    }

    public static boolean b(java.lang.String r13) {
            int r0 = r13.length()
            int r1 = r13.length()
            if (r1 < 0) goto L7c
            int r2 = r13.length()
            if (r1 > r2) goto L5f
            r2 = 0
            r3 = 0
            r5 = r2
        L14:
            if (r5 >= r1) goto L59
            char r6 = r13.charAt(r5)
            r7 = 128(0x80, float:1.8E-43)
            r8 = 1
            if (r6 >= r7) goto L24
            long r3 = r3 + r8
        L21:
            int r5 = r5 + 1
            goto L14
        L24:
            r7 = 2048(0x800, float:2.87E-42)
            if (r6 >= r7) goto L2c
            r6 = 2
        L29:
            long r6 = (long) r6
            long r3 = r3 + r6
            goto L21
        L2c:
            r7 = 55296(0xd800, float:7.7486E-41)
            if (r6 < r7) goto L57
            r7 = 57343(0xdfff, float:8.0355E-41)
            if (r6 <= r7) goto L37
            goto L57
        L37:
            int r10 = r5 + 1
            if (r10 >= r1) goto L40
            char r11 = r13.charAt(r10)
            goto L41
        L40:
            r11 = r2
        L41:
            r12 = 56319(0xdbff, float:7.892E-41)
            if (r6 > r12) goto L54
            r6 = 56320(0xdc00, float:7.8921E-41)
            if (r11 < r6) goto L54
            if (r11 <= r7) goto L4e
            goto L54
        L4e:
            r6 = 4
            long r6 = (long) r6
            long r3 = r3 + r6
            int r5 = r5 + 2
            goto L14
        L54:
            long r3 = r3 + r8
            r5 = r10
            goto L14
        L57:
            r6 = 3
            goto L29
        L59:
            int r13 = (int) r3
            if (r0 != r13) goto L5e
            r13 = 1
            return r13
        L5e:
            return r2
        L5f:
            java.lang.String r0 = "endIndex > string.length: "
            java.lang.String r2 = " > "
            java.lang.StringBuilder r0 = J3.C1334e.c(r1, r0, r2)
            int r13 = r13.length()
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r13 = r13.toString()
            r0.<init>(r13)
            throw r0
        L7c:
            java.lang.String r13 = "endIndex < beginIndex: "
            java.lang.String r0 = " < 0"
            java.lang.String r13 = J3.C1358q.d(r1, r13, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r13 = r13.toString()
            r0.<init>(r13)
            throw r0
    }

    public static boolean c(java.lang.String r11, java.security.cert.X509Certificate r12) {
            r0 = 1
            java.lang.String r1 = "host"
            kotlin.jvm.internal.l.g(r11, r1)
            byte[] r1 = kk.b.f62957a
            Gj.n r1 = kk.b.f62962f
            boolean r1 = r1.e(r11)
            r2 = 0
            if (r1 == 0) goto L47
            java.lang.String r11 = Bh.b.k(r11)
            r1 = 7
            java.util.List r12 = a(r12, r1)
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            boolean r1 = r12 instanceof java.util.Collection
            if (r1 == 0) goto L2b
            r1 = r12
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L2b
            goto L137
        L2b:
            java.util.Iterator r12 = r12.iterator()
        L2f:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L137
            java.lang.Object r1 = r12.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = Bh.b.k(r1)
            boolean r1 = kotlin.jvm.internal.l.c(r11, r1)
            if (r1 == 0) goto L2f
            goto L136
        L47:
            boolean r1 = b(r11)
            java.lang.String r3 = "this as java.lang.String).toLowerCase(locale)"
            java.lang.String r4 = "US"
            if (r1 == 0) goto L5d
            java.util.Locale r1 = java.util.Locale.US
            kotlin.jvm.internal.l.f(r1, r4)
            java.lang.String r11 = r11.toLowerCase(r1)
            kotlin.jvm.internal.l.f(r11, r3)
        L5d:
            r1 = 2
            java.util.List r12 = a(r12, r1)
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            boolean r1 = r12 instanceof java.util.Collection
            if (r1 == 0) goto L73
            r1 = r12
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L73
            goto L137
        L73:
            java.util.Iterator r12 = r12.iterator()
        L77:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L137
            java.lang.Object r1 = r12.next()
            java.lang.String r1 = (java.lang.String) r1
            int r5 = r11.length()
            if (r5 != 0) goto L8b
            goto L105
        L8b:
            java.lang.String r5 = "."
            boolean r6 = Gj.w.E(r11, r5, r2)
            if (r6 != 0) goto L105
            java.lang.String r6 = ".."
            boolean r7 = Gj.w.x(r11, r6, r2)
            if (r7 == 0) goto L9d
            goto L105
        L9d:
            if (r1 == 0) goto L105
            int r7 = r1.length()
            if (r7 != 0) goto La6
            goto L105
        La6:
            boolean r7 = Gj.w.E(r1, r5, r2)
            if (r7 != 0) goto L105
            boolean r6 = Gj.w.x(r1, r6, r2)
            if (r6 == 0) goto Lb3
            goto L105
        Lb3:
            boolean r6 = Gj.w.x(r11, r5, r2)
            if (r6 != 0) goto Lbe
            java.lang.String r6 = r11.concat(r5)
            goto Lbf
        Lbe:
            r6 = r11
        Lbf:
            boolean r7 = Gj.w.x(r1, r5, r2)
            if (r7 != 0) goto Lc9
            java.lang.String r1 = r1.concat(r5)
        Lc9:
            boolean r5 = b(r1)
            if (r5 == 0) goto Ldb
            java.util.Locale r5 = java.util.Locale.US
            kotlin.jvm.internal.l.f(r5, r4)
            java.lang.String r1 = r1.toLowerCase(r5)
            kotlin.jvm.internal.l.f(r1, r3)
        Ldb:
            java.lang.String r5 = "*"
            boolean r5 = Gj.A.F(r1, r5, r2)
            if (r5 != 0) goto Le8
            boolean r1 = kotlin.jvm.internal.l.c(r6, r1)
            goto L134
        Le8:
            java.lang.String r5 = "*."
            boolean r7 = Gj.w.E(r1, r5, r2)
            if (r7 == 0) goto L105
            r7 = 42
            r8 = 4
            int r7 = Gj.A.N(r1, r7, r0, r8)
            r9 = -1
            if (r7 == r9) goto Lfb
            goto L105
        Lfb:
            int r7 = r6.length()
            int r10 = r1.length()
            if (r7 >= r10) goto L107
        L105:
            r1 = r2
            goto L134
        L107:
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L10e
            goto L105
        L10e:
            java.lang.String r1 = r1.substring(r0)
            java.lang.String r5 = "this as java.lang.String).substring(startIndex)"
            kotlin.jvm.internal.l.f(r1, r5)
            boolean r5 = Gj.w.x(r6, r1, r2)
            if (r5 != 0) goto L11e
            goto L105
        L11e:
            int r5 = r6.length()
            int r1 = r1.length()
            int r5 = r5 - r1
            if (r5 <= 0) goto L133
            int r5 = r5 - r0
            r1 = 46
            int r1 = Gj.A.R(r6, r1, r5, r8)
            if (r1 == r9) goto L133
            goto L105
        L133:
            r1 = r0
        L134:
            if (r1 == 0) goto L77
        L136:
            return r0
        L137:
            return r2
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(java.lang.String r2, javax.net.ssl.SSLSession r3) {
            r1 = this;
            java.lang.String r1 = "host"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "session"
            kotlin.jvm.internal.l.g(r3, r1)
            boolean r1 = b(r2)
            r0 = 0
            if (r1 != 0) goto L12
            goto L24
        L12:
            java.security.cert.Certificate[] r1 = r3.getPeerCertificates()     // Catch: javax.net.ssl.SSLException -> L24
            r1 = r1[r0]     // Catch: javax.net.ssl.SSLException -> L24
            java.lang.String r3 = "null cannot be cast to non-null type java.security.cert.X509Certificate"
            kotlin.jvm.internal.l.e(r1, r3)     // Catch: javax.net.ssl.SSLException -> L24
            java.security.cert.X509Certificate r1 = (java.security.cert.X509Certificate) r1     // Catch: javax.net.ssl.SSLException -> L24
            boolean r1 = c(r2, r1)     // Catch: javax.net.ssl.SSLException -> L24
            return r1
        L24:
            return r0
    }
}
