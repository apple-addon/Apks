package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class K4 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19602c;

    public /* synthetic */ K4(p308oi.l r2, boolean r3) {
            r1 = this;
            r0 = 0
            r1.f19600a = r0
            r1.<init>()
            r1.f19602c = r2
            r1.f19601b = r3
            return
    }

    public /* synthetic */ K4(boolean r2, p397t7.e r3) {
            r1 = this;
            r0 = 1
            r1.f19600a = r0
            r1.<init>()
            r1.f19601b = r2
            r1.f19602c = r3
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f19600a
            switch(r0) {
                case 0: goto L3a;
                default: goto L5;
            }
        L5:
            boolean r0 = r2.f19601b
            if (r0 == 0) goto L34
            java.lang.Object r2 = r2.f19602c
            t7.e r2 = (p397t7.e) r2
            float r0 = r2.a()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L32
            z0.M r0 = r2.f76120e
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r1 = r2.a()
            t7.a r2 = r2.f76121f
            float r2 = r2.a()
            float r2 = r2 * r1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L32
            goto L34
        L32:
            r2 = 0
            goto L35
        L34:
            r2 = 1
        L35:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L3a:
            boolean r0 = r2.f19601b
            r0 = r0 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Object r2 = r2.f19602c
            oi.l r2 = (p308oi.l) r2
            r2.invoke(r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
