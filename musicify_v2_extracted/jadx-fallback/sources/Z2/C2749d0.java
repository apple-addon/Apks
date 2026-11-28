package Z2;

/* JADX INFO: renamed from: Z2.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidget$triggerAction$2", f = "GlanceAppWidget.kt", l = {176}, m = "invokeSuspend", v = 1)
public final class C2749d0 extends p150gi.i implements p308oi.r<p195j3.t, Z2.C2764l, java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Z2.C2764l f27744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f27745c;

    public C2749d0(java.lang.String r1, kotlin.coroutines.Continuation<? super Z2.C2749d0> r2) {
            r0 = this;
            r0.f27745c = r1
            r1 = 4
            r0.<init>(r1, r2)
            return
    }

    @Override // p308oi.r
    public final java.lang.Object invoke(p195j3.t r1, Z2.C2764l r2, java.lang.Boolean r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r0 = this;
            j3.t r1 = (p195j3.t) r1
            Z2.l r2 = (Z2.C2764l) r2
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            r3.getClass()
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            Z2.d0 r1 = new Z2.d0
            java.lang.String r0 = r0.f27745c
            r1.<init>(r0, r4)
            r1.f27744b = r2
            kotlin.Unit r0 = kotlin.Unit.f62964a
            java.lang.Object r0 = r1.invokeSuspend(r0)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f27743a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L32
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            Z2.l r4 = r3.f27744b
            r3.f27743a = r2
            r4.getClass()
            Z2.l$a r1 = new Z2.l$a
            java.lang.String r2 = r3.f27745c
            r1.<init>(r2)
            java.lang.Object r3 = r4.i(r1, r3)
            if (r3 != r0) goto L2d
            goto L2f
        L2d:
            kotlin.Unit r3 = kotlin.Unit.f62964a
        L2f:
            if (r3 != r0) goto L32
            return r0
        L32:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
