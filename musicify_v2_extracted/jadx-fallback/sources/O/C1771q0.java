package O;

/* JADX INFO: renamed from: O.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$busyReceive$2", f = "MouseWheelScrollable.kt", l = {198}, m = "invokeSuspend", v = 1)
public final class C1771q0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super O.C1767o0.a>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f14179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Pj.c f14180c;

    /* JADX INFO: renamed from: O.q0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$busyReceive$2$job$1", f = "MouseWheelScrollable.kt", l = {194}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f14182b;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                O.q0$a r1 = new O.q0$a
                r0 = 2
                r1.<init>(r0, r3)
                r1.f14182b = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                O.q0$a r0 = (O.C1771q0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f14181a
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                java.lang.Object r1 = r4.f14182b
                Nj.G r1 = (Nj.G) r1
                p020ai.r.b(r5)
                goto L21
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L19:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.f14182b
                Nj.G r5 = (Nj.G) r5
                r1 = r5
            L21:
                ei.e r5 = r1.getCoroutineContext()
                boolean r5 = Nj.C1727u0.m(r5)
                if (r5 == 0) goto L44
                O.p0 r5 = new O.p0
                r3 = 0
                r5.<init>(r3)
                r4.f14182b = r1
                r4.f14181a = r2
                ei.e r3 = r4.getContext()
                z0.k0 r3 = p506z0.C6987m0.a(r3)
                java.lang.Object r5 = r3.o(r5, r4)
                if (r5 != r0) goto L21
                return r0
            L44:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public C1771q0(Pj.c r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f14180c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            O.q0 r0 = new O.q0
            Pj.c r1 = r1.f14180c
            r0.<init>(r1, r3)
            r0.f14179b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super O.C1767o0.a> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.q0 r0 = (O.C1771q0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f14178a
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 != r3) goto L14
            java.lang.Object r6 = r6.f14179b
            Nj.r0 r6 = (Nj.InterfaceC1721r0) r6
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L12
            goto L3e
        L12:
            r7 = move-exception
            goto L48
        L14:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1c:
            p020ai.r.b(r7)
            java.lang.Object r7 = r6.f14179b
            Nj.G r7 = (Nj.G) r7
            O.q0$a r1 = new O.q0$a
            r4 = 2
            r1.<init>(r4, r2)
            r4 = 3
            Nj.J0 r7 = Nj.C1699g.c(r7, r2, r2, r1, r4)
            Pj.c r1 = r6.f14180c     // Catch: java.lang.Throwable -> L44
            r6.f14179b = r7     // Catch: java.lang.Throwable -> L44
            r6.f14178a = r3     // Catch: java.lang.Throwable -> L44
            java.lang.Object r6 = r1.F(r6)     // Catch: java.lang.Throwable -> L44
            if (r6 != r0) goto L3b
            return r0
        L3b:
            r5 = r7
            r7 = r6
            r6 = r5
        L3e:
            O.o0$a r7 = (O.C1767o0.a) r7     // Catch: java.lang.Throwable -> L12
            r6.a(r2)
            return r7
        L44:
            r6 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L48:
            r6.a(r2)
            throw r7
    }
}
