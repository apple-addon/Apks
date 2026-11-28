package I0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6950d;

    public /* synthetic */ a(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f6947a = r4
            r0.f6948b = r1
            r0.f6949c = r2
            r0.f6950d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f6947a
            switch(r0) {
                case 0: goto L50;
                default: goto L5;
            }
        L5:
            V0.M r4 = (V0.M) r4
            java.lang.String r0 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Object r0 = r3.f6948b
            V0.b0 r0 = (V0.b0) r0
            r4.L(r0)
            java.lang.Object r0 = r3.f6949c
            I.c r0 = (I.C1231c) r0
            java.lang.Object r1 = r0.d()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            java.lang.Object r3 = r3.f6950d
            java.util.List r3 = (java.util.List) r3
            r2 = 1065353216(0x3f800000, float:1.0)
            float r1 = L0.a.m(r1, r3, r2)
            r4.r0(r1)
            java.lang.Object r0 = r0.d()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r3 = L0.a.m(r0, r3, r2)
            r4.f1(r3)
            r3 = 1056964608(0x3f000000, float:0.5)
            r0 = 0
            long r0 = V0.C2551q.a(r3, r0)
            r4.y0(r0)
            r3 = 1
            r4.P(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L50:
            z0.S r4 = (p506z0.S) r4
            I0.b r4 = new I0.b
            java.lang.Object r0 = r3.f6950d
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r4.<init>(r0)
            java.lang.Object r0 = r3.f6949c
            androidx.lifecycle.C r0 = (androidx.lifecycle.C) r0
            java.lang.Object r3 = r3.f6948b
            androidx.lifecycle.H r3 = (androidx.lifecycle.H) r3
            r3.observe(r0, r4)
            I0.c r0 = new I0.c
            r1 = 0
            r0.<init>(r3, r1, r4)
            return r0
    }
}
