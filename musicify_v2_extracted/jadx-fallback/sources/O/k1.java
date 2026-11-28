package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollingLogic$onScrollStopped$performFling$1", f = "Scrollable.kt", l = {833, 836, 839}, m = "invokeSuspend", v = 1)
public final class k1 extends p150gi.i implements p308oi.p<O1.s, kotlin.coroutines.Continuation<? super O1.s>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f14072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f14074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O.m1 f14075d;

    public k1(O.m1 r1, kotlin.coroutines.Continuation<? super O.k1> r2) {
            r0 = this;
            r0.f14075d = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            O.k1 r0 = new O.k1
            O.m1 r1 = r1.f14075d
            r0.<init>(r1, r3)
            O1.s r2 = (O1.s) r2
            long r1 = r2.f14413a
            r0.f14074c = r1
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O1.s r3, kotlin.coroutines.Continuation<? super O1.s> r4) {
            r2 = this;
            O1.s r3 = (O1.s) r3
            long r0 = r3.f14413a
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            O.k1 r3 = new O.k1
            O.m1 r2 = r2.f14075d
            r3.<init>(r2, r4)
            r3.f14074c = r0
            kotlin.Unit r2 = kotlin.Unit.f62964a
            java.lang.Object r2 = r3.invokeSuspend(r2)
            return r2
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            r14 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r14.f14073b
            r2 = 3
            r3 = 2
            r4 = 1
            O.m1 r5 = r14.f14075d
            if (r1 == 0) goto L2f
            if (r1 == r4) goto L29
            if (r1 == r3) goto L21
            if (r1 != r2) goto L19
            long r0 = r14.f14072a
            long r2 = r14.f14074c
            p020ai.r.b(r15)
            goto L71
        L19:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L21:
            long r3 = r14.f14072a
            long r6 = r14.f14074c
            p020ai.r.b(r15)
            goto L57
        L29:
            long r6 = r14.f14074c
            p020ai.r.b(r15)
            goto L41
        L2f:
            p020ai.r.b(r15)
            long r6 = r14.f14074c
            h1.b r15 = r5.f14095f
            r14.f14074c = r6
            r14.f14073b = r4
            java.lang.Object r15 = r15.b(r6, r14)
            if (r15 != r0) goto L41
            goto L6e
        L41:
            O1.s r15 = (O1.s) r15
            long r8 = r15.f14413a
            long r8 = O1.s.d(r6, r8)
            r14.f14074c = r6
            r14.f14072a = r8
            r14.f14073b = r3
            java.lang.Object r15 = r5.a(r8, r14)
            if (r15 != r0) goto L56
            goto L6e
        L56:
            r3 = r8
        L57:
            O1.s r15 = (O1.s) r15
            long r11 = r15.f14413a
            h1.b r8 = r5.f14095f
            long r9 = O1.s.d(r3, r11)
            r14.f14074c = r6
            r14.f14072a = r11
            r14.f14073b = r2
            r13 = r14
            java.lang.Object r15 = r8.a(r9, r11, r13)
            if (r15 != r0) goto L6f
        L6e:
            return r0
        L6f:
            r2 = r6
            r0 = r11
        L71:
            O1.s r15 = (O1.s) r15
            long r14 = r15.f14413a
            long r14 = O1.s.d(r0, r14)
            long r14 = O1.s.d(r2, r14)
            O1.s r0 = new O1.s
            r0.<init>(r14)
            return r0
    }
}
