package Z2;

/* JADX INFO: renamed from: Z2.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidget$update$4", f = "GlanceAppWidget.kt", l = {160}, m = "invokeSuspend", v = 1)
public final class C2751e0 extends p150gi.i implements p308oi.r<p195j3.t, Z2.C2764l, java.lang.Boolean, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Z2.C2764l f27748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f27749c;

    @Override // p308oi.r
    public final java.lang.Object invoke(p195j3.t r1, Z2.C2764l r2, java.lang.Boolean r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r0 = this;
            j3.t r1 = (p195j3.t) r1
            Z2.l r2 = (Z2.C2764l) r2
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            Z2.e0 r1 = new Z2.e0
            r3 = 4
            r1.<init>(r3, r4)
            r1.f27748b = r2
            r1.f27749c = r0
            kotlin.Unit r0 = kotlin.Unit.f62964a
            java.lang.Object r0 = r1.invokeSuspend(r0)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f27747a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L2e
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            Z2.l r4 = r3.f27748b
            boolean r1 = r3.f27749c
            if (r1 == 0) goto L2e
            r3.f27747a = r2
            Z2.l$c r1 = Z2.C2764l.c.f27807a
            java.lang.Object r3 = r4.i(r1, r3)
            if (r3 != r0) goto L29
            goto L2b
        L29:
            kotlin.Unit r3 = kotlin.Unit.f62964a
        L2b:
            if (r3 != r0) goto L2e
            return r0
        L2e:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
