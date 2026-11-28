package tk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements tk.i.a {
    @Override // tk.i.a
    public final boolean b(javax.net.ssl.SSLSocket r2) {
            r1 = this;
            java.lang.Class r1 = r2.getClass()
            java.lang.String r1 = r1.getName()
            r2 = 0
            java.lang.String r0 = "com.google.android.gms.org.conscrypt."
            boolean r1 = Gj.w.E(r1, r0, r2)
            return r1
    }

    @Override // tk.i.a
    public final tk.j c(javax.net.ssl.SSLSocket r3) {
            r2 = this;
            java.lang.Class r2 = r3.getClass()
            r3 = r2
        L5:
            java.lang.String r0 = r3.getSimpleName()
            java.lang.String r1 = "OpenSSLSocketImpl"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L24
            java.lang.Class r3 = r3.getSuperclass()
            if (r3 == 0) goto L18
            goto L5
        L18:
            java.lang.AssertionError r3 = new java.lang.AssertionError
            java.lang.String r0 = "No OpenSSLSocketImpl superclass of socket of type "
            java.lang.String r2 = Hd.a.c(r2, r0)
            r3.<init>(r2)
            throw r3
        L24:
            tk.f r2 = new tk.f
            r2.<init>(r3)
            return r2
    }
}
