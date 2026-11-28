package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2", f = "Scrollable.kt", l = {579}, m = "invokeSuspend", v = 1)
public final class d1 extends p150gi.i implements p308oi.p<U0.c, kotlin.coroutines.Continuation<? super U0.c>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long f13983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O.C1738a1 f13984c;

    public d1(O.C1738a1 r1, kotlin.coroutines.Continuation<? super O.d1> r2) {
            r0 = this;
            r0.f13984c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            O.d1 r0 = new O.d1
            O.a1 r1 = r1.f13984c
            r0.<init>(r1, r3)
            U0.c r2 = (U0.c) r2
            long r1 = r2.f21743a
            r0.f13983b = r1
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(U0.c r3, kotlin.coroutines.Continuation<? super U0.c> r4) {
            r2 = this;
            U0.c r3 = (U0.c) r3
            long r0 = r3.f21743a
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            O.d1 r3 = new O.d1
            O.a1 r2 = r2.f13984c
            r3.<init>(r2, r4)
            r3.f13983b = r0
            kotlin.Unit r2 = kotlin.Unit.f62964a
            java.lang.Object r2 = r3.invokeSuspend(r2)
            return r2
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f13982a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r6)
            return r6
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            long r3 = r5.f13983b
            O.a1 r6 = r5.f13984c
            O.m1 r6 = r6.f13936p0
            r5.f13982a = r2
            java.lang.Object r5 = O.R0.a(r6, r3, r5)
            if (r5 != r0) goto L27
            return r0
        L27:
            return r5
    }
}
