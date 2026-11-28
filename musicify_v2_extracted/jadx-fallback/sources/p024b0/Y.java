package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.text.CommonContextMenuAreaKt$CommonContextMenuArea$modifier$1$1", f = "CommonContextMenuArea.kt", l = {82, 83}, m = "invokeSuspend", v = 1)
public final class Y extends p150gi.i implements p308oi.p<U0.c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long f34437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p251m0.q f34438c;

    public Y(p251m0.q r1, kotlin.coroutines.Continuation<? super p024b0.Y> r2) {
            r0 = this;
            r0.f34438c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            b0.Y r0 = new b0.Y
            m0.q r1 = r1.f34438c
            r0.<init>(r1, r3)
            U0.c r2 = (U0.c) r2
            long r1 = r2.f21743a
            r0.f34437b = r1
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(U0.c r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            U0.c r3 = (U0.c) r3
            long r0 = r3.f21743a
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            b0.Y r3 = new b0.Y
            m0.q r2 = r2.f34438c
            r3.<init>(r2, r4)
            r3.f34437b = r0
            kotlin.Unit r2 = kotlin.Unit.f62964a
            java.lang.Object r2 = r3.invokeSuspend(r2)
            return r2
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r7.f34436a
            r2 = 2
            r3 = 1
            m0.q r4 = r7.f34438c
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            p020ai.r.b(r8)
            goto L49
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1a:
            p020ai.r.b(r8)
            goto L2e
        L1e:
            p020ai.r.b(r8)
            long r5 = r7.f34437b
            r7.f34437b = r5
            r7.f34436a = r3
            kotlin.Unit r8 = r4.y()
            if (r8 != r0) goto L2e
            goto L48
        L2e:
            p0.s r8 = r4.f64747h
            if (r8 == 0) goto L49
            l0.m1 r1 = r4.f64740a
            k0.b r3 = r1.d()
            java.lang.CharSequence r3 = r3.f61738c
            k0.b r1 = r1.d()
            long r4 = r1.f61739d
            r7.f34436a = r2
            java.lang.Object r7 = r8.a(r3, r4, r7)
            if (r7 != r0) goto L49
        L48:
            return r0
        L49:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
