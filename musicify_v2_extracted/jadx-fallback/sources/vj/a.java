package vj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static p426uj.X a(boolean r6, vj.e r7, vj.g.a r8, int r9) {
            vj.r r3 = vj.r.f77928a
            r0 = r9 & 8
            if (r0 == 0) goto L8
            vj.e$a r7 = vj.e.a.f77904b
        L8:
            r4 = r7
            r7 = r9 & 16
            if (r7 == 0) goto Lf
            vj.g$a r8 = vj.g.a.f77905a
        Lf:
            r5 = r8
            java.lang.String r7 = "kotlinTypePreparator"
            kotlin.jvm.internal.l.g(r4, r7)
            java.lang.String r7 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r5, r7)
            uj.X r0 = new uj.X
            r2 = 1
            r1 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }
}
