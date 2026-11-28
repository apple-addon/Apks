package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v {
    public static final wk.B a(wk.G r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            wk.B r0 = new wk.B
            r0.<init>(r1)
            return r0
    }

    public static final wk.C b(wk.I r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            wk.C r0 = new wk.C
            r0.<init>(r1)
            return r0
    }

    public static final boolean c(java.lang.AssertionError r2) {
            java.util.logging.Logger r0 = wk.w.f82450a
            java.lang.Throwable r0 = r2.getCause()
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.String r2 = r2.getMessage()
            if (r2 == 0) goto L16
            java.lang.String r0 = "getsockname failed"
            boolean r2 = Gj.A.F(r2, r0, r1)
            goto L17
        L16:
            r2 = r1
        L17:
            if (r2 == 0) goto L1b
            r2 = 1
            return r2
        L1b:
            return r1
    }

    public static final wk.C6713c d(java.net.Socket r3) throws java.io.IOException {
            java.util.logging.Logger r0 = wk.w.f82450a
            wk.H r0 = new wk.H
            r0.<init>(r3)
            wk.y r1 = new wk.y
            java.io.OutputStream r3 = r3.getOutputStream()
            java.lang.String r2 = "getOutputStream(...)"
            kotlin.jvm.internal.l.f(r3, r2)
            r1.<init>(r3, r0)
            wk.c r3 = new wk.c
            r3.<init>(r0, r1)
            return r3
    }

    public static final wk.C6714d e(java.net.Socket r3) throws java.io.IOException {
            java.util.logging.Logger r0 = wk.w.f82450a
            wk.H r0 = new wk.H
            r0.<init>(r3)
            wk.r r1 = new wk.r
            java.io.InputStream r3 = r3.getInputStream()
            java.lang.String r2 = "getInputStream(...)"
            kotlin.jvm.internal.l.f(r3, r2)
            r1.<init>(r3, r0)
            wk.d r3 = new wk.d
            r3.<init>(r0, r1)
            return r3
    }

    public static final wk.r f(java.io.InputStream r2) {
            java.util.logging.Logger r0 = wk.w.f82450a
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            wk.r r0 = new wk.r
            wk.J r1 = new wk.J
            r1.<init>()
            r0.<init>(r2, r1)
            return r0
    }
}
