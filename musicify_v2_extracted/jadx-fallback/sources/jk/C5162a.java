package jk;

/* JADX INFO: renamed from: jk.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5162a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jk.o f61323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final javax.net.SocketFactory f61324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final javax.net.ssl.SSLSocketFactory f61325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final javax.net.ssl.HostnameVerifier f61326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final jk.C5168g f61327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final jk.C5163b f61328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.net.Proxy f61329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.net.ProxySelector f61330h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final jk.u f61331i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.List<jk.z> f61332j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.List<jk.k> f61333k;

    public C5162a(java.lang.String r2, int r3, jk.o r4, javax.net.SocketFactory r5, javax.net.ssl.SSLSocketFactory r6, javax.net.ssl.HostnameVerifier r7, jk.C5168g r8, jk.C5163b r9, java.net.Proxy r10, java.util.List r11, java.util.List r12, java.net.ProxySelector r13) {
            r1 = this;
            java.lang.String r0 = "uriHost"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "dns"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "socketFactory"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "proxyAuthenticator"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "protocols"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "connectionSpecs"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "proxySelector"
            kotlin.jvm.internal.l.g(r13, r0)
            r1.<init>()
            r1.f61323a = r4
            r1.f61324b = r5
            r1.f61325c = r6
            r1.f61326d = r7
            r1.f61327e = r8
            r1.f61328f = r9
            r1.f61329g = r10
            r1.f61330h = r13
            jk.u$a r4 = new jk.u$a
            r4.<init>()
            java.lang.String r5 = "http"
            java.lang.String r7 = "https"
            if (r6 == 0) goto L43
            r6 = r7
            goto L44
        L43:
            r6 = r5
        L44:
            boolean r8 = r6.equalsIgnoreCase(r5)
            if (r8 == 0) goto L4d
            r4.f61462a = r5
            goto L55
        L4d:
            boolean r5 = r6.equalsIgnoreCase(r7)
            if (r5 == 0) goto L9b
            r4.f61462a = r7
        L55:
            r5 = 7
            r6 = 0
            java.lang.String r5 = jk.u.b.c(r6, r6, r2, r5)
            java.lang.String r5 = Bh.b.k(r5)
            if (r5 == 0) goto L8f
            r4.f61465d = r5
            r2 = 1
            if (r2 > r3) goto L7f
            r2 = 65536(0x10000, float:9.1835E-41)
            if (r3 >= r2) goto L7f
            r4.f61466e = r3
            jk.u r2 = r4.b()
            r1.f61331i = r2
            java.util.List r2 = kk.b.x(r11)
            r1.f61332j = r2
            java.util.List r2 = kk.b.x(r12)
            r1.f61333k = r2
            return
        L7f:
            java.lang.String r1 = "unexpected port: "
            java.lang.String r1 = F9.c.a(r3, r1)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L8f:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "unexpected host: "
            java.lang.String r2 = r3.concat(r2)
            r1.<init>(r2)
            throw r1
        L9b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "unexpected scheme: "
            java.lang.String r2 = r2.concat(r6)
            r1.<init>(r2)
            throw r1
    }

    public final boolean a(jk.C5162a r3) {
            r2 = this;
            java.lang.String r0 = "that"
            kotlin.jvm.internal.l.g(r3, r0)
            jk.o r0 = r2.f61323a
            jk.o r1 = r3.f61323a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L6b
            jk.b r0 = r2.f61328f
            jk.b r1 = r3.f61328f
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L6b
            java.util.List<jk.z> r0 = r2.f61332j
            java.util.List<jk.z> r1 = r3.f61332j
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L6b
            java.util.List<jk.k> r0 = r2.f61333k
            java.util.List<jk.k> r1 = r3.f61333k
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L6b
            java.net.ProxySelector r0 = r2.f61330h
            java.net.ProxySelector r1 = r3.f61330h
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L6b
            java.net.Proxy r0 = r2.f61329g
            java.net.Proxy r1 = r3.f61329g
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L6b
            javax.net.ssl.SSLSocketFactory r0 = r2.f61325c
            javax.net.ssl.SSLSocketFactory r1 = r3.f61325c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L6b
            javax.net.ssl.HostnameVerifier r0 = r2.f61326d
            javax.net.ssl.HostnameVerifier r1 = r3.f61326d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L6b
            jk.g r0 = r2.f61327e
            jk.g r1 = r3.f61327e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L6b
            jk.u r2 = r2.f61331i
            int r2 = r2.f61456e
            jk.u r3 = r3.f61331i
            int r3 = r3.f61456e
            if (r2 != r3) goto L6b
            r2 = 1
            return r2
        L6b:
            r2 = 0
            return r2
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof jk.C5162a
            if (r0 == 0) goto L18
            jk.a r3 = (jk.C5162a) r3
            jk.u r0 = r3.f61331i
            jk.u r1 = r2.f61331i
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto L18
            boolean r2 = r2.a(r3)
            if (r2 == 0) goto L18
            r2 = 1
            return r2
        L18:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            jk.u r0 = r3.f61331i
            java.lang.String r0 = r0.f61460i
            r1 = 527(0x20f, float:7.38E-43)
            r2 = 31
            int r0 = J3.C.a(r1, r2, r0)
            jk.o r1 = r3.f61323a
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * r2
            jk.b r0 = r3.f61328f
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * r2
            java.util.List<jk.z> r1 = r3.f61332j
            int r0 = F9.i.d(r0, r2, r1)
            java.util.List<jk.k> r1 = r3.f61333k
            int r0 = F9.i.d(r0, r2, r1)
            java.net.ProxySelector r1 = r3.f61330h
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * r2
            java.net.Proxy r0 = r3.f61329g
            int r0 = java.util.Objects.hashCode(r0)
            int r0 = r0 + r1
            int r0 = r0 * r2
            javax.net.ssl.SSLSocketFactory r1 = r3.f61325c
            int r1 = java.util.Objects.hashCode(r1)
            int r1 = r1 + r0
            int r1 = r1 * r2
            javax.net.ssl.HostnameVerifier r0 = r3.f61326d
            int r0 = java.util.Objects.hashCode(r0)
            int r0 = r0 + r1
            int r0 = r0 * r2
            jk.g r3 = r3.f61327e
            int r3 = java.util.Objects.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Address{"
            r0.<init>(r1)
            jk.u r1 = r3.f61331i
            java.lang.String r2 = r1.f61455d
            r0.append(r2)
            r2 = 58
            r0.append(r2)
            int r1 = r1.f61456e
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            java.net.Proxy r1 = r3.f61329g
            if (r1 == 0) goto L30
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r2 = "proxy="
            r3.<init>(r2)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            goto L40
        L30:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "proxySelector="
            r1.<init>(r2)
            java.net.ProxySelector r3 = r3.f61330h
            r1.append(r3)
            java.lang.String r3 = r1.toString()
        L40:
            r1 = 125(0x7d, float:1.75E-43)
            java.lang.String r3 = H.C1151a.f(r0, r3, r1)
            return r3
    }
}
