package O;

/* JADX INFO: renamed from: O.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$startReceivingMouseWheelEvents$1", f = "MouseWheelScrollable.kt", l = {135, 138}, m = "invokeSuspend", v = 1)
public final class C1782w0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f14302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O.C1767o0 f14303c;

    public C1782w0(O.C1767o0 r1, kotlin.coroutines.Continuation<? super O.C1782w0> r2) {
            r0 = this;
            r0.f14303c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            O.w0 r0 = new O.w0
            O.o0 r1 = r1.f14303c
            r0.<init>(r1, r3)
            r0.f14302b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.w0 r0 = (O.C1782w0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f14301a
            O.o0 r2 = r12.f14303c
            r8 = 0
            r9 = 2
            r10 = 1
            if (r1 == 0) goto L2c
            if (r1 == r10) goto L24
            if (r1 != r9) goto L1c
            java.lang.Object r1 = r12.f14302b
            Nj.G r1 = (Nj.G) r1
            p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L19
            r7 = r12
        L17:
            r13 = r1
            goto L6e
        L19:
            r0 = move-exception
            r12 = r0
            goto L75
        L1c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L24:
            java.lang.Object r1 = r12.f14302b
            Nj.G r1 = (Nj.G) r1
            p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L19
            goto L4d
        L2c:
            p020ai.r.b(r13)
            java.lang.Object r13 = r12.f14302b
            Nj.G r13 = (Nj.G) r13
        L33:
            ei.e r1 = r13.getCoroutineContext()     // Catch: java.lang.Throwable -> L19
            boolean r1 = Nj.C1727u0.m(r1)     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L70
            Pj.c r1 = r2.f14149e     // Catch: java.lang.Throwable -> L19
            r12.f14302b = r13     // Catch: java.lang.Throwable -> L19
            r12.f14301a = r10     // Catch: java.lang.Throwable -> L19
            java.lang.Object r1 = r1.F(r12)     // Catch: java.lang.Throwable -> L19
            if (r1 != r0) goto L4a
            goto L6d
        L4a:
            r11 = r1
            r1 = r13
            r13 = r11
        L4d:
            r4 = r13
            O.o0$a r4 = (O.C1767o0.a) r4     // Catch: java.lang.Throwable -> L19
            O1.c r13 = r2.f14148d     // Catch: java.lang.Throwable -> L19
            float r3 = O.C1763m0.f14088a     // Catch: java.lang.Throwable -> L19
            float r5 = r13.A1(r3)     // Catch: java.lang.Throwable -> L19
            O1.c r13 = r2.f14148d     // Catch: java.lang.Throwable -> L19
            float r3 = O.C1763m0.f14089b     // Catch: java.lang.Throwable -> L19
            float r6 = r13.A1(r3)     // Catch: java.lang.Throwable -> L19
            O.m1 r3 = r2.f14145a     // Catch: java.lang.Throwable -> L19
            r12.f14302b = r1     // Catch: java.lang.Throwable -> L19
            r12.f14301a = r9     // Catch: java.lang.Throwable -> L19
            r7 = r12
            java.lang.Object r12 = O.C1767o0.a(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L19
            if (r12 != r0) goto L17
        L6d:
            return r0
        L6e:
            r12 = r7
            goto L33
        L70:
            r2.f14151g = r8
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L75:
            r2.f14151g = r8
            throw r12
    }
}
