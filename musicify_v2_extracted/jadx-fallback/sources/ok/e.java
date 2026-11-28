package ok;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    static {
            wk.i r0 = wk.C6719i.f82416d
            java.lang.String r0 = "\"\\"
            wk.C6719i.a.c(r0)
            java.lang.String r0 = "\t ,="
            wk.C6719i.a.c(r0)
            return
    }

    public static final boolean a(jk.D r4) {
            jk.A r0 = r4.f61293a
            java.lang.String r0 = r0.f61279b
            java.lang.String r1 = "HEAD"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto Ld
            goto L39
        Ld:
            r0 = 100
            int r1 = r4.f61296d
            if (r1 < r0) goto L17
            r0 = 200(0xc8, float:2.8E-43)
            if (r1 < r0) goto L20
        L17:
            r0 = 204(0xcc, float:2.86E-43)
            if (r1 == r0) goto L20
            r0 = 304(0x130, float:4.26E-43)
            if (r1 == r0) goto L20
            goto L3b
        L20:
            long r0 = kk.b.k(r4)
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L3b
            java.lang.String r0 = "Transfer-Encoding"
            java.lang.String r4 = jk.D.b(r0, r4)
            java.lang.String r0 = "chunked"
            boolean r4 = r0.equalsIgnoreCase(r4)
            if (r4 == 0) goto L39
            goto L3b
        L39:
            r4 = 0
            return r4
        L3b:
            r4 = 1
            return r4
    }

    public static final void b(jk.m r1, jk.u r2, jk.t r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "headers"
            kotlin.jvm.internal.l.g(r3, r0)
            Mf.e r0 = jk.m.f61431F
            if (r1 != r0) goto L14
            goto L20
        L14:
            java.util.regex.Pattern r0 = jk.l.f61412j
            java.util.List r3 = jk.l.b.c(r2, r3)
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L21
        L20:
            return
        L21:
            r1.c(r2, r3)
            return
    }
}
