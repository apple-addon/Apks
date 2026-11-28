package Z2;

/* JADX INFO: renamed from: Z2.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidgetReceiver$doUpdate$2$1", f = "GlanceAppWidgetReceiver.kt", l = {124}, m = "invokeSuspend", v = 1)
public final class C2778s0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.glance.appwidget.a f27897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f27898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f27899d;

    public C2778s0(androidx.glance.appwidget.a r1, android.content.Context r2, int r3, kotlin.coroutines.Continuation<? super Z2.C2778s0> r4) {
            r0 = this;
            r0.f27897b = r1
            r0.f27898c = r2
            r0.f27899d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            Z2.s0 r3 = new Z2.s0
            android.content.Context r0 = r2.f27898c
            int r1 = r2.f27899d
            androidx.glance.appwidget.a r2 = r2.f27897b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Z2.s0 r0 = (Z2.C2778s0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f27896a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L2b
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            androidx.glance.appwidget.a r4 = r3.f27897b
            Z2.f0 r4 = r4.e()
            r3.f27896a = r2
            android.content.Context r1 = r3.f27898c
            int r2 = r3.f27899d
            java.lang.Object r3 = Z2.AbstractC2753f0.g(r4, r1, r2, r3)
            if (r3 != r0) goto L2b
            return r0
        L2b:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
