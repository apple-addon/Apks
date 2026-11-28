package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24618a;

    public /* synthetic */ t0(int r1) {
            r0 = this;
            r0.f24618a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            int r0 = r0.f24618a
            switch(r0) {
                case 0: goto L27;
                case 1: goto L1e;
                default: goto L5;
            }
        L5:
            L0.w r1 = (L0.w) r1
            K1.l r2 = (K1.l) r2
            float r0 = r2.f9882a
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            float r1 = r2.f9883b
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.Float[] r0 = new java.lang.Float[]{r0, r1}
            java.util.ArrayList r0 = p042bi.o.p(r0)
            return r0
        L1e:
            l3.a r1 = (p236l3.a) r1
            l3.f r2 = (p236l3.f) r2
            r1.f25533b = r2
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L27:
            L0.w r1 = (L0.w) r1
            W.v0 r2 = (W.v0) r2
            java.util.Map r0 = r2.c()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L36
            r0 = 0
        L36:
            return r0
    }
}
