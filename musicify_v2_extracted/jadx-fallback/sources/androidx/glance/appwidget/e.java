package androidx.glance.appwidget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceRemoteViewsService$GlanceRemoteViewsFactory$startSessionIfNeededAndWaitUntilReady$job$1", f = "GlanceRemoteViewsService.kt", l = {128}, m = "invokeSuspend", v = 1)
public final class e extends p150gi.i implements p308oi.r<p195j3.t, Z2.C2764l, java.lang.Boolean, kotlin.coroutines.Continuation<? super Nj.InterfaceC1721r0>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Z2.C2764l f31220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f31221c;

    @Override // p308oi.r
    public final java.lang.Object invoke(p195j3.t r1, Z2.C2764l r2, java.lang.Boolean r3, kotlin.coroutines.Continuation<? super Nj.InterfaceC1721r0> r4) {
            r0 = this;
            j3.t r1 = (p195j3.t) r1
            Z2.l r2 = (Z2.C2764l) r2
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r0 = r3.booleanValue()
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            androidx.glance.appwidget.e r1 = new androidx.glance.appwidget.e
            r3 = 4
            r1.<init>(r3, r4)
            r1.f31220b = r2
            r1.f31221c = r0
            kotlin.Unit r0 = kotlin.Unit.f62964a
            java.lang.Object r0 = r1.invokeSuspend(r0)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f31219a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            return r4
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            Z2.l r4 = r3.f31220b
            boolean r1 = r3.f31221c
            if (r1 == 0) goto L20
            r3 = 0
            return r3
        L20:
            r3.f31219a = r2
            java.lang.Object r3 = r4.m(r3)
            if (r3 != r0) goto L29
            return r0
        L29:
            return r3
    }
}
