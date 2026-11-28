package tk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements tk.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final tk.h.a f76328a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements tk.i.a {
        @Override // tk.i.a
        public final boolean b(javax.net.ssl.SSLSocket r1) {
                r0 = this;
                boolean r0 = sk.d.f75805d
                if (r0 == 0) goto Lc
                boolean r0 = org.conscrypt.Conscrypt.isConscrypt(r1)
                if (r0 == 0) goto Lc
                r0 = 1
                return r0
            Lc:
                r0 = 0
                return r0
        }

        @Override // tk.i.a
        public final tk.j c(javax.net.ssl.SSLSocket r1) {
                r0 = this;
                tk.h r0 = new tk.h
                r0.<init>()
                return r0
        }
    }

    static {
            tk.h$a r0 = new tk.h$a
            r0.<init>()
            tk.h.f76328a = r0
            return
    }

    @Override // tk.j
    public final boolean a() {
            r0 = this;
            boolean r0 = sk.d.f75805d
            boolean r0 = sk.d.f75805d
            return r0
    }

    @Override // tk.j
    public final boolean b(javax.net.ssl.SSLSocket r1) {
            r0 = this;
            boolean r0 = org.conscrypt.Conscrypt.isConscrypt(r1)
            return r0
    }

    @Override // tk.j
    public final java.lang.String c(javax.net.ssl.SSLSocket r1) {
            r0 = this;
            boolean r0 = r0.b(r1)
            if (r0 == 0) goto Lb
            java.lang.String r0 = org.conscrypt.Conscrypt.getApplicationProtocol(r1)
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // tk.j
    public final void d(javax.net.ssl.SSLSocket r1, java.lang.String r2, java.util.List<? extends jk.z> r3) {
            r0 = this;
            java.lang.String r2 = "protocols"
            kotlin.jvm.internal.l.g(r3, r2)
            boolean r0 = r0.b(r1)
            if (r0 == 0) goto L21
            r0 = 1
            org.conscrypt.Conscrypt.setUseSessionTickets(r1, r0)
            sk.h r0 = sk.h.f75819a
            java.util.ArrayList r0 = sk.h.a.a(r3)
            r2 = 0
            java.lang.String[] r2 = new java.lang.String[r2]
            java.lang.Object[] r0 = r0.toArray(r2)
            java.lang.String[] r0 = (java.lang.String[]) r0
            org.conscrypt.Conscrypt.setApplicationProtocols(r1, r0)
        L21:
            return
    }
}
