package p221k8;

/* JADX INFO: renamed from: k8.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5175b1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f62317b;

    public /* synthetic */ C5175b1(p308oi.l r1, int r2) {
            r0 = this;
            r0.f62316a = r2
            r0.f62317b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f62316a
            m1.A r3 = (p252m1.A) r3
            switch(r0) {
                case 0: goto L1c;
                default: goto L7;
            }
        L7:
            if (r3 == 0) goto L13
            m1.A r0 = Gj.C1149a.m(r3)
            r1 = 1
            U0.d r3 = r0.N(r3, r1)
            goto L14
        L13:
            r3 = 0
        L14:
            oi.l r2 = r2.f62317b
            r2.invoke(r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1c:
            java.lang.String r0 = "coordinates"
            kotlin.jvm.internal.l.g(r3, r0)
            m1.A r0 = Gj.C1149a.m(r3)
            r1 = 1
            U0.d r3 = r0.N(r3, r1)
            boolean r0 = r3.h()
            if (r0 != 0) goto L35
            oi.l r2 = r2.f62317b
            r2.invoke(r3)
        L35:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
