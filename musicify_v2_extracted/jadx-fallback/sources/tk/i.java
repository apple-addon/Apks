package tk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements tk.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final tk.i.a f76329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public tk.j f76330b;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        boolean b(javax.net.ssl.SSLSocket r1);

        tk.j c(javax.net.ssl.SSLSocket r1);
    }

    public i(tk.i.a r1) {
            r0 = this;
            r0.<init>()
            r0.f76329a = r1
            return
    }

    @Override // tk.j
    public final boolean a() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // tk.j
    public final boolean b(javax.net.ssl.SSLSocket r1) {
            r0 = this;
            tk.i$a r0 = r0.f76329a
            boolean r0 = r0.b(r1)
            return r0
    }

    @Override // tk.j
    public final java.lang.String c(javax.net.ssl.SSLSocket r1) {
            r0 = this;
            tk.j r0 = r0.e(r1)
            if (r0 == 0) goto Lb
            java.lang.String r0 = r0.c(r1)
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // tk.j
    public final void d(javax.net.ssl.SSLSocket r2, java.lang.String r3, java.util.List<? extends jk.z> r4) {
            r1 = this;
            java.lang.String r0 = "protocols"
            kotlin.jvm.internal.l.g(r4, r0)
            tk.j r1 = r1.e(r2)
            if (r1 == 0) goto Le
            r1.d(r2, r3, r4)
        Le:
            return
    }

    public final synchronized tk.j e(javax.net.ssl.SSLSocket r2) {
            r1 = this;
            monitor-enter(r1)
            tk.j r0 = r1.f76330b     // Catch: java.lang.Throwable -> L16
            if (r0 != 0) goto L18
            tk.i$a r0 = r1.f76329a     // Catch: java.lang.Throwable -> L16
            boolean r0 = r0.b(r2)     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L18
            tk.i$a r0 = r1.f76329a     // Catch: java.lang.Throwable -> L16
            tk.j r2 = r0.c(r2)     // Catch: java.lang.Throwable -> L16
            r1.f76330b = r2     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r2 = move-exception
            goto L1c
        L18:
            tk.j r2 = r1.f76330b     // Catch: java.lang.Throwable -> L16
            monitor-exit(r1)
            return r2
        L1c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L16
            throw r2
    }
}
