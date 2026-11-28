package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollingLogic$scroll$2", f = "Scrollable.kt", l = {914}, m = "invokeSuspend", v = 1)
public final class l1 extends p150gi.i implements p308oi.p<O.O0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f14082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O.m1 f14083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f14084d;

    public l1(O.m1 r1, p308oi.p<? super O.B0, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super O.l1> r3) {
            r0 = this;
            r0.f14083c = r1
            gi.i r2 = (p150gi.i) r2
            r0.f14084d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            O.l1 r0 = new O.l1
            gi.i r1 = r2.f14084d
            O.m1 r2 = r2.f14083c
            r0.<init>(r2, r1, r4)
            r0.f14082b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O.O0 r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O.O0 r1 = (O.O0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.l1 r0 = (O.l1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f14081a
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
            java.lang.Object r4 = r3.f14082b
            O.O0 r4 = (O.O0) r4
            O.m1 r1 = r3.f14083c
            r1.f14100k = r4
            r3.f14081a = r2
            gi.i r4 = r3.f14084d
            O.j1 r1 = r1.l
            java.lang.Object r3 = r4.invoke(r1, r3)
            if (r3 != r0) goto L2d
            return r0
        L2d:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
