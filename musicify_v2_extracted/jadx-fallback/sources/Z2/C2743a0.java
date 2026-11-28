package Z2;

/* JADX INFO: renamed from: Z2.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidget$deleted$2", f = "GlanceAppWidget.kt", l = {140}, m = "invokeSuspend", v = 1)
public final class C2743a0 extends p150gi.i implements p308oi.p<p195j3.t, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f27719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Z2.C2758i f27720c;

    public C2743a0(Z2.C2758i r1, kotlin.coroutines.Continuation<? super Z2.C2743a0> r2) {
            r0 = this;
            r0.f27720c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            Z2.a0 r0 = new Z2.a0
            Z2.i r1 = r1.f27720c
            r0.<init>(r1, r3)
            r0.f27719b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p195j3.t r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            j3.t r1 = (p195j3.t) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Z2.a0 r0 = (Z2.C2743a0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f27718a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L2d
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            java.lang.Object r4 = r3.f27719b
            j3.t r4 = (p195j3.t) r4
            Z2.i r1 = r3.f27720c
            int r1 = r1.f27770a
            java.lang.String r1 = Z2.C2781u.a(r1)
            r3.f27718a = r2
            kotlin.Unit r3 = r4.a(r1)
            if (r3 != r0) goto L2d
            return r0
        L2d:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
