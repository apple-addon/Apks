package R0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends android.view.View.DragShadowBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O1.d f16288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f16289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.l<X0.e, kotlin.Unit> f16290c;

    public c(O1.d r1, long r2, p308oi.l r4) {
            r0 = this;
            r0.<init>()
            r0.f16288a = r1
            r0.f16289b = r2
            r0.f16290c = r4
            return
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(android.graphics.Canvas r11) {
            r10 = this;
            X0.a r0 = new X0.a
            r0.<init>()
            O1.n r1 = O1.n.Ltr
            V0.b r11 = V0.C2537c.a(r11)
            X0.a$a r2 = r0.f25366a
            O1.c r3 = r2.f25370a
            O1.n r4 = r2.f25371b
            V0.x r5 = r2.f25372c
            long r6 = r2.f25373d
            O1.d r8 = r10.f16288a
            r2.f25370a = r8
            r2.f25371b = r1
            r2.f25372c = r11
            long r8 = r10.f16289b
            r2.f25373d = r8
            r11.save()
            oi.l<X0.e, kotlin.Unit> r10 = r10.f16290c
            r10.invoke(r0)
            r11.g()
            r2.f25370a = r3
            r2.f25371b = r4
            r2.f25372c = r5
            r2.f25373d = r6
            return
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(android.graphics.Point r6, android.graphics.Point r7) {
            r5 = this;
            long r0 = r5.f16289b
            r2 = 32
            long r2 = r0 >> r2
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            O1.d r5 = r5.f16288a
            float r3 = r5.getDensity()
            float r2 = r2 / r3
            int r2 = r5.x0(r2)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r3
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            float r1 = r5.getDensity()
            float r0 = r0 / r1
            int r5 = r5.x0(r0)
            r6.set(r2, r5)
            int r5 = r6.x
            int r5 = r5 / 2
            int r6 = r6.y
            int r6 = r6 / 2
            r7.set(r5, r6)
            return
    }
}
