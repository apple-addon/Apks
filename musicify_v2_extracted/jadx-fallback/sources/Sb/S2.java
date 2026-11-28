package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class S2 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f19793b;

    public /* synthetic */ S2(int r1, p308oi.a r2) {
            r0 = this;
            r0.f19792a = r1
            r0.f19793b = r2
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f19792a
            switch(r0) {
                case 0: goto L14;
                default: goto L5;
            }
        L5:
            b0.R0 r2 = (p024b0.R0) r2
            java.lang.String r0 = "$this$KeyboardActions"
            kotlin.jvm.internal.l.g(r2, r0)
            oi.a r1 = r1.f19793b
            r1.invoke()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L14:
            V0.M r2 = (V0.M) r2
            java.lang.String r0 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r2, r0)
            oi.a r1 = r1.f19793b
            java.lang.Object r1 = r1.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r2.r(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
