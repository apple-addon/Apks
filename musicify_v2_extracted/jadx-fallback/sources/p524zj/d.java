package p524zj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends p426uj.a0 {
    @Override // p426uj.a0
    public final p426uj.d0 g(p426uj.Y r2) {
            r1 = this;
            java.lang.String r1 = "key"
            kotlin.jvm.internal.l.g(r2, r1)
            boolean r1 = r2 instanceof p170hj.b
            r0 = 0
            if (r1 == 0) goto Ld
            hj.b r2 = (p170hj.b) r2
            goto Le
        Ld:
            r2 = r0
        Le:
            if (r2 != 0) goto L11
            return r0
        L11:
            uj.d0 r1 = r2.c()
            boolean r1 = r1.b()
            if (r1 == 0) goto L2b
            uj.f0 r1 = new uj.f0
            uj.p0 r0 = p426uj.p0.OUT_VARIANCE
            uj.d0 r2 = r2.c()
            uj.z r2 = r2.getType()
            r1.<init>(r2, r0)
            return r1
        L2b:
            uj.d0 r1 = r2.c()
            return r1
    }
}
