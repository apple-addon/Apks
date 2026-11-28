package tk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.SuppressLint({"NewApi"})
public final class a implements tk.j {
    @Override // tk.j
    public final boolean a() {
            r0 = this;
            sk.h r0 = sk.h.f75819a
            boolean r0 = sk.h.a.c()
            return r0
    }

    @Override // tk.j
    public final boolean b(javax.net.ssl.SSLSocket r1) {
            r0 = this;
            boolean r0 = android.net.ssl.SSLSockets.isSupportedSocket(r1)
            return r0
    }

    @Override // tk.j
    @android.annotation.SuppressLint({"NewApi"})
    public final java.lang.String c(javax.net.ssl.SSLSocket r1) {
            r0 = this;
            java.lang.String r0 = r1.getApplicationProtocol()
            if (r0 != 0) goto L8
            r1 = 1
            goto Le
        L8:
            java.lang.String r1 = ""
            boolean r1 = r0.equals(r1)
        Le:
            if (r1 == 0) goto L11
            r0 = 0
        L11:
            return r0
    }

    @Override // tk.j
    @android.annotation.SuppressLint({"NewApi"})
    public final void d(javax.net.ssl.SSLSocket r1, java.lang.String r2, java.util.List<? extends jk.z> r3) {
            r0 = this;
            java.lang.String r0 = "protocols"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 1
            android.net.ssl.SSLSockets.setUseSessionTickets(r1, r0)     // Catch: java.lang.IllegalArgumentException -> L23
            javax.net.ssl.SSLParameters r0 = r1.getSSLParameters()     // Catch: java.lang.IllegalArgumentException -> L23
            sk.h r2 = sk.h.f75819a     // Catch: java.lang.IllegalArgumentException -> L23
            java.util.ArrayList r2 = sk.h.a.a(r3)     // Catch: java.lang.IllegalArgumentException -> L23
            r3 = 0
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.IllegalArgumentException -> L23
            java.lang.Object[] r2 = r2.toArray(r3)     // Catch: java.lang.IllegalArgumentException -> L23
            java.lang.String[] r2 = (java.lang.String[]) r2     // Catch: java.lang.IllegalArgumentException -> L23
            r0.setApplicationProtocols(r2)     // Catch: java.lang.IllegalArgumentException -> L23
            r1.setSSLParameters(r0)     // Catch: java.lang.IllegalArgumentException -> L23
            return
        L23:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r2 = "Android internal error"
            r1.<init>(r2, r0)
            throw r1
    }
}
