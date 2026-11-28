package p024b0;

/* JADX INFO: renamed from: b0.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3041s1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34679b;

    public /* synthetic */ C3041s1(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f34678a = r2
            r0.f34679b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f34678a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.Object r1 = r1.f34679b
            z9.i r1 = (p515z9.i) r1
            r1.dispose()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L11:
            V0.T r2 = (V0.T) r2
            float[] r2 = r2.f23204a
            java.lang.Object r1 = r1.f34679b
            m1.A r1 = (p252m1.A) r1
            boolean r0 = r1.b()
            if (r0 == 0) goto L26
            m1.A r0 = Gj.C1149a.m(r1)
            r0.G(r1, r2)
        L26:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
