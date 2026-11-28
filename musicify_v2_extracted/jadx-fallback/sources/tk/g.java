package tk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements tk.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final tk.g.a f76327a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements tk.i.a {
        @Override // tk.i.a
        public final boolean b(javax.net.ssl.SSLSocket r1) {
                r0 = this;
                boolean r0 = sk.c.f75803d
                r0 = 0
                return r0
        }

        @Override // tk.i.a
        public final tk.j c(javax.net.ssl.SSLSocket r1) {
                r0 = this;
                tk.g r0 = new tk.g
                r0.<init>()
                return r0
        }
    }

    static {
            tk.g$a r0 = new tk.g$a
            r0.<init>()
            tk.g.f76327a = r0
            return
    }

    @Override // tk.j
    public final boolean a() {
            r0 = this;
            boolean r0 = sk.c.f75803d
            boolean r0 = sk.c.f75803d
            return r0
    }

    @Override // tk.j
    public final boolean b(javax.net.ssl.SSLSocket r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // tk.j
    public final java.lang.String c(javax.net.ssl.SSLSocket r1) {
            r0 = this;
            org.bouncycastle.jsse.BCSSLSocket r1 = (org.bouncycastle.jsse.BCSSLSocket) r1
            java.lang.String r0 = r1.getApplicationProtocol()
            if (r0 != 0) goto La
            r1 = 1
            goto L10
        La:
            java.lang.String r1 = ""
            boolean r1 = r0.equals(r1)
        L10:
            if (r1 == 0) goto L13
            r0 = 0
        L13:
            return r0
    }

    @Override // tk.j
    public final void d(javax.net.ssl.SSLSocket r1, java.lang.String r2, java.util.List<? extends jk.z> r3) {
            r0 = this;
            java.lang.String r2 = "protocols"
            kotlin.jvm.internal.l.g(r3, r2)
            boolean r0 = r0.b(r1)
            if (r0 == 0) goto L26
            org.bouncycastle.jsse.BCSSLSocket r1 = (org.bouncycastle.jsse.BCSSLSocket) r1
            org.bouncycastle.jsse.BCSSLParameters r0 = r1.getParameters()
            sk.h r2 = sk.h.f75819a
            java.util.ArrayList r2 = sk.h.a.a(r3)
            r3 = 0
            java.lang.String[] r3 = new java.lang.String[r3]
            java.lang.Object[] r2 = r2.toArray(r3)
            java.lang.String[] r2 = (java.lang.String[]) r2
            r0.setApplicationProtocols(r2)
            r1.setParameters(r0)
        L26:
            return
    }
}
