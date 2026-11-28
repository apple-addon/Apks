package sk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends sk.h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f75800d = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f75801c;

    static {
            boolean r0 = sk.h.a.c()
            sk.a.f75800d = r0
            return
    }

    public a() {
            r6 = this;
            r6.<init>()
            boolean r0 = sk.h.a.c()
            if (r0 == 0) goto Lf
            tk.a r0 = new tk.a
            r0.<init>()
            goto L10
        Lf:
            r0 = 0
        L10:
            tk.i r1 = new tk.i
            tk.e r2 = tk.f.f76321f
            r1.<init>(r2)
            tk.i r2 = new tk.i
            tk.h$a r3 = tk.h.f76328a
            r2.<init>(r3)
            tk.i r3 = new tk.i
            tk.g$a r4 = tk.g.f76327a
            r3.<init>(r4)
            r4 = 4
            tk.j[] r4 = new tk.j[r4]
            r5 = 0
            r4[r5] = r0
            r0 = 1
            r4[r0] = r1
            r0 = 2
            r4[r0] = r2
            r0 = 3
            r4[r0] = r3
            java.util.List r0 = p042bi.n.P(r4)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L41:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L58
            java.lang.Object r2 = r0.next()
            r3 = r2
            tk.j r3 = (tk.j) r3
            boolean r3 = r3.a()
            if (r3 == 0) goto L41
            r1.add(r2)
            goto L41
        L58:
            r6.f75801c = r1
            return
    }

    @Override // sk.h
    public final vk.c b(javax.net.ssl.X509TrustManager r3) {
            r2 = this;
            r0 = 0
            android.net.http.X509TrustManagerExtensions r1 = new android.net.http.X509TrustManagerExtensions     // Catch: java.lang.IllegalArgumentException -> L7
            r1.<init>(r3)     // Catch: java.lang.IllegalArgumentException -> L7
            goto L8
        L7:
            r1 = r0
        L8:
            if (r1 == 0) goto Lf
            tk.b r0 = new tk.b
            r0.<init>(r3, r1)
        Lf:
            if (r0 == 0) goto L12
            return r0
        L12:
            vk.a r0 = new vk.a
            vk.b r2 = r2.c(r3)
            r0.<init>(r2)
            return r0
    }

    @Override // sk.h
    public final void d(javax.net.ssl.SSLSocket r3, java.lang.String r4, java.util.List<? extends jk.z> r5) {
            r2 = this;
            java.lang.String r0 = "protocols"
            kotlin.jvm.internal.l.g(r5, r0)
            java.util.ArrayList r2 = r2.f75801c
            java.util.Iterator r2 = r2.iterator()
        Lb:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r2.next()
            r1 = r0
            tk.j r1 = (tk.j) r1
            boolean r1 = r1.b(r3)
            if (r1 == 0) goto Lb
            goto L20
        L1f:
            r0 = 0
        L20:
            tk.j r0 = (tk.j) r0
            if (r0 == 0) goto L27
            r0.d(r3, r4, r5)
        L27:
            return
    }

    @Override // sk.h
    public final java.lang.String e(javax.net.ssl.SSLSocket r4) {
            r3 = this;
            java.util.ArrayList r3 = r3.f75801c
            java.util.Iterator r3 = r3.iterator()
        L6:
            boolean r0 = r3.hasNext()
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r3.next()
            r2 = r0
            tk.j r2 = (tk.j) r2
            boolean r2 = r2.b(r4)
            if (r2 == 0) goto L6
            goto L1c
        L1b:
            r0 = r1
        L1c:
            tk.j r0 = (tk.j) r0
            if (r0 == 0) goto L25
            java.lang.String r3 = r0.c(r4)
            return r3
        L25:
            return r1
    }

    @Override // sk.h
    @android.annotation.SuppressLint({"NewApi"})
    public final boolean f(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = "hostname"
            kotlin.jvm.internal.l.g(r1, r0)
            android.security.NetworkSecurityPolicy r0 = android.security.NetworkSecurityPolicy.getInstance()
            boolean r0 = r0.isCleartextTrafficPermitted(r1)
            return r0
    }
}
