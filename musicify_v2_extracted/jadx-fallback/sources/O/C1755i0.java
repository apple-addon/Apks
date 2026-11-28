package O;

/* JADX INFO: renamed from: O.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1755i0 {

    /* JADX INFO: renamed from: O.i0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.ForEachGestureKt$awaitEachGesture$2", f = "ForEachGesture.kt", l = {102, 105, 110}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f14033b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p108ei.e f14034c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p150gi.h f14035d;

        public a(p108ei.e r1, p308oi.p<? super p173i1.InterfaceC5046c, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super O.C1755i0.a> r3) {
                r0 = this;
                r0.f14034c = r1
                gi.h r2 = (p150gi.h) r2
                r0.f14035d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                O.i0$a r0 = new O.i0$a
                gi.h r1 = r2.f14035d
                ei.e r2 = r2.f14034c
                r0.<init>(r2, r1, r4)
                r0.f14033b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                O.i0$a r0 = (O.C1755i0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f14032a
                ei.e r2 = r8.f14034c
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L34
                if (r1 == r5) goto L2c
                if (r1 == r4) goto L21
                if (r1 != r3) goto L19
                java.lang.Object r1 = r8.f14033b
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                p020ai.r.b(r9)
                goto L28
            L19:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L21:
                java.lang.Object r1 = r8.f14033b
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                p020ai.r.b(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
            L28:
                r9 = r1
                goto L3b
            L2a:
                r9 = move-exception
                goto L60
            L2c:
                java.lang.Object r1 = r8.f14033b
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                p020ai.r.b(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
                goto L4f
            L34:
                p020ai.r.b(r9)
                java.lang.Object r9 = r8.f14033b
                i1.c r9 = (p173i1.InterfaceC5046c) r9
            L3b:
                boolean r1 = Nj.C1727u0.m(r2)
                if (r1 == 0) goto L74
                gi.h r1 = r8.f14035d     // Catch: java.util.concurrent.CancellationException -> L5c
                r8.f14033b = r9     // Catch: java.util.concurrent.CancellationException -> L5c
                r8.f14032a = r5     // Catch: java.util.concurrent.CancellationException -> L5c
                java.lang.Object r1 = r1.invoke(r9, r8)     // Catch: java.util.concurrent.CancellationException -> L5c
                if (r1 != r0) goto L4e
                goto L72
            L4e:
                r1 = r9
            L4f:
                r8.f14033b = r1     // Catch: java.util.concurrent.CancellationException -> L2a
                r8.f14032a = r4     // Catch: java.util.concurrent.CancellationException -> L2a
                i1.p r9 = p173i1.EnumC5059p.Final     // Catch: java.util.concurrent.CancellationException -> L2a
                java.lang.Object r9 = O.C1755i0.a(r1, r9, r8)     // Catch: java.util.concurrent.CancellationException -> L2a
                if (r9 != r0) goto L28
                goto L72
            L5c:
                r1 = move-exception
                r7 = r1
                r1 = r9
                r9 = r7
            L60:
                boolean r6 = Nj.C1727u0.m(r2)
                if (r6 == 0) goto L73
                r8.f14033b = r1
                r8.f14032a = r3
                i1.p r9 = p173i1.EnumC5059p.Final
                java.lang.Object r9 = O.C1755i0.a(r1, r9, r8)
                if (r9 != r0) goto L28
            L72:
                return r0
            L73:
                throw r9
            L74:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    public static final java.lang.Object a(p173i1.InterfaceC5046c r8, p173i1.EnumC5059p r9, p150gi.a r10) {
            boolean r0 = r10 instanceof O.C1753h0
            if (r0 == 0) goto L13
            r0 = r10
            O.h0 r0 = (O.C1753h0) r0
            int r1 = r0.f14011d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14011d = r1
            goto L18
        L13:
            O.h0 r0 = new O.h0
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f14010c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f14011d
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            i1.p r8 = r0.f14009b
            i1.c r9 = r0.f14008a
            p020ai.r.b(r10)
            r7 = r9
            r9 = r8
            r8 = r7
            goto L61
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            p020ai.r.b(r10)
            i1.o r10 = r8.R0()
            java.lang.Object r10 = r10.f59518a
            r2 = r10
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r5 = r4
        L48:
            if (r5 >= r2) goto L80
            java.lang.Object r6 = r10.get(r5)
            i1.x r6 = (p173i1.x) r6
            boolean r6 = r6.f59534d
            if (r6 == 0) goto L7d
        L54:
            r0.f14008a = r8
            r0.f14009b = r9
            r0.f14011d = r3
            java.lang.Object r10 = r8.H1(r9, r0)
            if (r10 != r1) goto L61
            return r1
        L61:
            i1.o r10 = (p173i1.C5058o) r10
            java.lang.Object r10 = r10.f59518a
            r2 = r10
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r5 = r4
        L6d:
            if (r5 >= r2) goto L80
            java.lang.Object r6 = r10.get(r5)
            i1.x r6 = (p173i1.x) r6
            boolean r6 = r6.f59534d
            if (r6 == 0) goto L7a
            goto L54
        L7a:
            int r5 = r5 + 1
            goto L6d
        L7d:
            int r5 = r5 + 1
            goto L48
        L80:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    public static final java.lang.Object b(p173i1.E r3, p308oi.p<? super p173i1.InterfaceC5046c, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            ei.e r0 = r5.getContext()
            O.i0$a r1 = new O.i0$a
            r2 = 0
            r1.<init>(r0, r4, r2)
            java.lang.Object r3 = r3.F0(r1, r5)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L13
            return r3
        L13:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
