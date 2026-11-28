package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5", f = "DragGestureDetector.kt", l = {359, 360, 365}, m = "invokeSuspend", v = 1)
public final class O extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f13822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<U0.c, kotlin.Unit> f13823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f13824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f13825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p173i1.x, U0.c, kotlin.Unit> f13826f;

    public O(p308oi.l<? super U0.c, kotlin.Unit> r1, p308oi.a<kotlin.Unit> r2, p308oi.a<kotlin.Unit> r3, p308oi.p<? super p173i1.x, ? super U0.c, kotlin.Unit> r4, kotlin.coroutines.Continuation<? super O.O> r5) {
            r0 = this;
            r0.f13823c = r1
            r0.f13824d = r2
            r0.f13825e = r3
            r0.f13826f = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            O.O r0 = new O.O
            oi.a<kotlin.Unit> r3 = r6.f13825e
            oi.p<i1.x, U0.c, kotlin.Unit> r4 = r6.f13826f
            oi.l<U0.c, kotlin.Unit> r1 = r6.f13823c
            oi.a<kotlin.Unit> r2 = r6.f13824d
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r0.f13822b = r7
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.O r0 = (O.O) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f13821a
            oi.a<kotlin.Unit> r2 = r8.f13825e
            r3 = 1
            r4 = 2
            r5 = 3
            if (r1 == 0) goto L34
            if (r1 == r3) goto L2c
            if (r1 == r4) goto L24
            if (r1 != r5) goto L1c
            java.lang.Object r0 = r8.f13822b
            i1.c r0 = (p173i1.InterfaceC5046c) r0
            p020ai.r.b(r9)     // Catch: java.util.concurrent.CancellationException -> L19
            goto L7d
        L19:
            r8 = move-exception
            goto Lb3
        L1c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L24:
            java.lang.Object r1 = r8.f13822b
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            p020ai.r.b(r9)     // Catch: java.util.concurrent.CancellationException -> L19
            goto L57
        L2c:
            java.lang.Object r1 = r8.f13822b
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            p020ai.r.b(r9)     // Catch: java.util.concurrent.CancellationException -> L19
            goto L48
        L34:
            p020ai.r.b(r9)
            java.lang.Object r9 = r8.f13822b
            r1 = r9
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            r8.f13822b = r1     // Catch: java.util.concurrent.CancellationException -> L19
            r8.f13821a = r3     // Catch: java.util.concurrent.CancellationException -> L19
            r9 = 0
            java.lang.Object r9 = O.n1.c(r1, r9, r8, r4)     // Catch: java.util.concurrent.CancellationException -> L19
            if (r9 != r0) goto L48
            goto L7b
        L48:
            i1.x r9 = (p173i1.x) r9     // Catch: java.util.concurrent.CancellationException -> L19
            long r6 = r9.f59531a     // Catch: java.util.concurrent.CancellationException -> L19
            r8.f13822b = r1     // Catch: java.util.concurrent.CancellationException -> L19
            r8.f13821a = r4     // Catch: java.util.concurrent.CancellationException -> L19
            java.lang.Object r9 = O.S.c(r1, r6, r8)     // Catch: java.util.concurrent.CancellationException -> L19
            if (r9 != r0) goto L57
            goto L7b
        L57:
            i1.x r9 = (p173i1.x) r9     // Catch: java.util.concurrent.CancellationException -> L19
            if (r9 == 0) goto Lb0
            oi.l<U0.c, kotlin.Unit> r3 = r8.f13823c     // Catch: java.util.concurrent.CancellationException -> L19
            long r6 = r9.f59533c     // Catch: java.util.concurrent.CancellationException -> L19
            U0.c r4 = new U0.c     // Catch: java.util.concurrent.CancellationException -> L19
            r4.<init>(r6)     // Catch: java.util.concurrent.CancellationException -> L19
            r3.invoke(r4)     // Catch: java.util.concurrent.CancellationException -> L19
            long r3 = r9.f59531a     // Catch: java.util.concurrent.CancellationException -> L19
            oi.p<i1.x, U0.c, kotlin.Unit> r9 = r8.f13826f     // Catch: java.util.concurrent.CancellationException -> L19
            I.o0 r6 = new I.o0     // Catch: java.util.concurrent.CancellationException -> L19
            r7 = 1
            r6.<init>(r7, r9)     // Catch: java.util.concurrent.CancellationException -> L19
            r8.f13822b = r1     // Catch: java.util.concurrent.CancellationException -> L19
            r8.f13821a = r5     // Catch: java.util.concurrent.CancellationException -> L19
            java.lang.Object r9 = O.S.f(r1, r3, r6, r8)     // Catch: java.util.concurrent.CancellationException -> L19
            if (r9 != r0) goto L7c
        L7b:
            return r0
        L7c:
            r0 = r1
        L7d:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.util.concurrent.CancellationException -> L19
            boolean r9 = r9.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L19
            if (r9 == 0) goto Lad
            i1.o r9 = r0.R0()     // Catch: java.util.concurrent.CancellationException -> L19
            java.lang.Object r9 = r9.f59518a     // Catch: java.util.concurrent.CancellationException -> L19
            r0 = r9
            java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.util.concurrent.CancellationException -> L19
            int r0 = r0.size()     // Catch: java.util.concurrent.CancellationException -> L19
            r1 = 0
        L93:
            if (r1 >= r0) goto La7
            java.lang.Object r3 = r9.get(r1)     // Catch: java.util.concurrent.CancellationException -> L19
            i1.x r3 = (p173i1.x) r3     // Catch: java.util.concurrent.CancellationException -> L19
            boolean r4 = Oc.c.f(r3)     // Catch: java.util.concurrent.CancellationException -> L19
            if (r4 == 0) goto La4
            r3.a()     // Catch: java.util.concurrent.CancellationException -> L19
        La4:
            int r1 = r1 + 1
            goto L93
        La7:
            oi.a<kotlin.Unit> r8 = r8.f13824d     // Catch: java.util.concurrent.CancellationException -> L19
            r8.invoke()     // Catch: java.util.concurrent.CancellationException -> L19
            goto Lb0
        Lad:
            r2.invoke()     // Catch: java.util.concurrent.CancellationException -> L19
        Lb0:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Lb3:
            r2.invoke()
            throw r8
    }
}
