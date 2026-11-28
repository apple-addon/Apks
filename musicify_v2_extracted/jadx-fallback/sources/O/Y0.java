package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollableNode$drag$2$1", f = "Scrollable.kt", l = {371}, m = "invokeSuspend", v = 1)
public final class Y0 extends p150gi.i implements p308oi.p<O.B0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f13917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O.T.b.a f13918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O.m1 f13919d;

    public Y0(O.T.b.a r1, O.m1 r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f13918c = r1
            r0.f13919d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            O.Y0 r0 = new O.Y0
            O.T$b$a r1 = r2.f13918c
            O.m1 r2 = r2.f13919d
            r0.<init>(r1, r2, r4)
            r0.f13917b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O.B0 r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O.B0 r1 = (O.B0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.Y0 r0 = (O.Y0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f13916a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            goto L2f
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f13917b
            O.B0 r6 = (O.B0) r6
            O.X0 r1 = new O.X0
            O.m1 r3 = r5.f13919d
            r4 = 0
            r1.<init>(r6, r4, r3)
            r5.f13916a = r2
            O.T$b$a r6 = r5.f13918c
            java.lang.Object r5 = r6.invoke(r1, r5)
            if (r5 != r0) goto L2f
            return r0
        L2f:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
