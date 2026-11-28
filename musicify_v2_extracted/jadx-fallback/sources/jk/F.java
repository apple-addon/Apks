package jk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class F implements java.io.Closeable {
    public F() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.io.InputStream a() {
            r0 = this;
            wk.h r0 = r0.h()
            java.io.InputStream r0 = r0.K0()
            return r0
    }

    public abstract long b();

    public abstract jk.w c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
            r0 = this;
            wk.h r0 = r0.h()
            kk.b.d(r0)
            return
    }

    public abstract wk.InterfaceC6718h h();

    public final java.lang.String i() throws java.io.IOException {
            r2 = this;
            wk.h r0 = r2.h()
            jk.w r2 = r2.c()     // Catch: java.lang.Throwable -> L20
            if (r2 == 0) goto L12
            java.nio.charset.Charset r1 = Gj.C1150b.f5517b     // Catch: java.lang.Throwable -> L20
            java.nio.charset.Charset r2 = r2.a(r1)     // Catch: java.lang.Throwable -> L20
            if (r2 != 0) goto L14
        L12:
            java.nio.charset.Charset r2 = Gj.C1150b.f5517b     // Catch: java.lang.Throwable -> L20
        L14:
            java.nio.charset.Charset r2 = kk.b.s(r0, r2)     // Catch: java.lang.Throwable -> L20
            java.lang.String r2 = r0.w0(r2)     // Catch: java.lang.Throwable -> L20
            r0.close()
            return r2
        L20:
            r2 = move-exception
            throw r2     // Catch: java.lang.Throwable -> L22
        L22:
            r1 = move-exception
            Bd.c.g(r0, r2)
            throw r1
    }
}
