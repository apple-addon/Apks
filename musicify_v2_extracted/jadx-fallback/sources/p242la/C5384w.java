package p242la;

/* JADX INFO: renamed from: la.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5384w implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.D1 f64207b;

    public /* synthetic */ C5384w(p506z0.D1 r1, int r2) {
            r0 = this;
            r0.f64206a = r2
            r0.f64207b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            int r0 = r11.f64206a
            switch(r0) {
                case 0: goto L2d;
                default: goto L5;
            }
        L5:
            r1 = r12
            X0.e r1 = (X0.e) r1
            java.lang.String r12 = "$this$drawBehind"
            kotlin.jvm.internal.l.g(r1, r12)
            z0.D1 r11 = r11.f64207b
            java.lang.Object r11 = r11.getValue()
            java.lang.Number r11 = (java.lang.Number) r11
            float r8 = r11.floatValue()
            r11 = 0
            int r11 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r11 <= 0) goto L2a
            long r2 = V0.C2558y.f23304b
            r6 = 0
            r9 = 0
            r4 = 0
            r10 = 118(0x76, float:1.65E-43)
            X0.e.u1(r1, r2, r4, r6, r8, r9, r10)
        L2a:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L2d:
            r0 = r12
            X0.e r0 = (X0.e) r0
            java.lang.String r12 = "$this$drawBehind"
            kotlin.jvm.internal.l.g(r0, r12)
            z0.D1 r11 = r11.f64207b
            java.lang.Object r11 = r11.getValue()
            java.lang.Number r11 = (java.lang.Number) r11
            float r7 = r11.floatValue()
            r11 = 0
            int r11 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r11 <= 0) goto L52
            long r1 = V0.C2558y.f23304b
            r5 = 0
            r8 = 0
            r3 = 0
            r9 = 118(0x76, float:1.65E-43)
            X0.e.u1(r0, r1, r3, r5, r7, r8, r9)
        L52:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
