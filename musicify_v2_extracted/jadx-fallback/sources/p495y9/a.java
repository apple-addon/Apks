package p495y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements jk.v {
    @Override // jk.v
    public final jk.D a(ok.f r6) {
            r5 = this;
            jk.A r5 = r6.f67438e
            jk.D r5 = r6.b(r5)
            jk.t r6 = r5.f61298f
            java.util.TreeMap r6 = r6.g()
            r0 = 0
            jk.F r1 = r5.f61299g
            if (r1 == 0) goto L1a
            jk.w r2 = r1.c()
            if (r2 == 0) goto L1a
            java.lang.String r2 = r2.f61474c
            goto L1b
        L1a:
            r2 = r0
        L1b:
            java.lang.String r3 = "xml"
            r4 = 1
            boolean r2 = Gj.w.y(r2, r3, r4)
            java.lang.String r3 = ""
            if (r2 == 0) goto L30
            if (r1 == 0) goto L30
            java.lang.String r1 = r1.toString()
            if (r1 != 0) goto L2f
            goto L30
        L2f:
            r3 = r1
        L30:
            lb.b r1 = D1.v.e()
            p476xb.c.b(r1, r6, r3, r0)
            return r5
    }
}
