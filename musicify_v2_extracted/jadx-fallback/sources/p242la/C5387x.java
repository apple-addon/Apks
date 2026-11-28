package p242la;

/* JADX INFO: renamed from: la.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5387x implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.C1231c f64223b;

    public /* synthetic */ C5387x(I.C1231c r1, int r2) {
            r0 = this;
            r0.f64222a = r2
            r0.f64223b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f64222a
            V0.M r2 = (V0.M) r2
            switch(r0) {
                case 0: goto L1e;
                default: goto L7;
            }
        L7:
            java.lang.String r0 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r2, r0)
            I.c r1 = r1.f64223b
            java.lang.Object r1 = r1.d()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r2.F(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1e:
            java.lang.String r0 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r2, r0)
            I.c r1 = r1.f64223b
            java.lang.Object r1 = r1.d()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r2.F(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
