package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$launchAwaitingReset$1", f = "TapGestureDetector.kt", l = {498, 500}, m = "invokeSuspend", v = 1)
public final class r1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f14228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nj.InterfaceC1721r0 f14229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f14230d;

    public r1(Nj.InterfaceC1721r0 r1, p308oi.p<? super Nj.G, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super O.r1> r3) {
            r0 = this;
            r0.f14229c = r1
            gi.i r2 = (p150gi.i) r2
            r0.f14230d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            O.r1 r0 = new O.r1
            gi.i r1 = r2.f14230d
            Nj.r0 r2 = r2.f14229c
            r0.<init>(r2, r1, r4)
            r0.f14228b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.r1 r0 = (O.r1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f14227a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p020ai.r.b(r5)
            goto L43
        L10:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L18:
            java.lang.Object r1 = r4.f14228b
            Nj.G r1 = (Nj.G) r1
            p020ai.r.b(r5)
            goto L35
        L20:
            p020ai.r.b(r5)
            java.lang.Object r5 = r4.f14228b
            r1 = r5
            Nj.G r1 = (Nj.G) r1
            r4.f14228b = r1
            r4.f14227a = r3
            Nj.r0 r5 = r4.f14229c
            java.lang.Object r5 = r5.L(r4)
            if (r5 != r0) goto L35
            goto L42
        L35:
            r5 = 0
            r4.f14228b = r5
            r4.f14227a = r2
            gi.i r5 = r4.f14230d
            java.lang.Object r4 = r5.invoke(r1, r4)
            if (r4 != r0) goto L43
        L42:
            return r0
        L43:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
