package O;

/* JADX INFO: renamed from: O.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollableNode$onWheelScrollStopped$1", f = "Scrollable.kt", l = {404}, m = "invokeSuspend", v = 1)
public final class C1741b1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O.C1738a1 f13955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f13956c;

    public C1741b1(O.C1738a1 r1, long r2, kotlin.coroutines.Continuation<? super O.C1741b1> r4) {
            r0 = this;
            r0.f13955b = r1
            r0.f13956c = r2
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            O.b1 r4 = new O.b1
            O.a1 r0 = r3.f13955b
            long r1 = r3.f13956c
            r4.<init>(r0, r1, r5)
            return r4
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.b1 r0 = (O.C1741b1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f13954a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L27
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            O.a1 r6 = r5.f13955b
            O.m1 r6 = r6.f13936p0
            r5.f13954a = r2
            long r3 = r5.f13956c
            java.lang.Object r5 = r6.b(r3, r2, r5)
            if (r5 != r0) goto L27
            return r0
        L27:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
