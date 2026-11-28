package p331q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$2$1", f = "FloatingActionButton.kt", l = {282}, m = "invokeSuspend", v = 1)
public final class E extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f68942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q.k f68943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p331q0.X f68944d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.ArrayList f68945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Nj.G f68946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p331q0.X f68947c;

        public a(java.util.ArrayList r1, Nj.G r2, p331q0.X r3) {
                r0 = this;
                r0.<init>()
                r0.f68945a = r1
                r0.f68946b = r2
                r0.f68947c = r3
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r3, kotlin.coroutines.Continuation r4) {
                r2 = this;
                Q.j r3 = (Q.j) r3
                boolean r4 = r3 instanceof Q.g
                java.util.ArrayList r0 = r2.f68945a
                if (r4 == 0) goto Lc
                r0.add(r3)
                goto L4b
            Lc:
                boolean r4 = r3 instanceof Q.h
                if (r4 == 0) goto L18
                Q.h r3 = (Q.h) r3
                Q.g r3 = r3.f15569a
                r0.remove(r3)
                goto L4b
            L18:
                boolean r4 = r3 instanceof Q.d
                if (r4 == 0) goto L20
                r0.add(r3)
                goto L4b
            L20:
                boolean r4 = r3 instanceof Q.e
                if (r4 == 0) goto L2c
                Q.e r3 = (Q.e) r3
                Q.d r3 = r3.f15563a
                r0.remove(r3)
                goto L4b
            L2c:
                boolean r4 = r3 instanceof Q.m.b
                if (r4 == 0) goto L34
                r0.add(r3)
                goto L4b
            L34:
                boolean r4 = r3 instanceof Q.m.c
                if (r4 == 0) goto L40
                Q.m$c r3 = (Q.m.c) r3
                Q.m$b r3 = r3.f15578a
                r0.remove(r3)
                goto L4b
            L40:
                boolean r4 = r3 instanceof Q.m.a
                if (r4 == 0) goto L4b
                Q.m$a r3 = (Q.m.a) r3
                Q.m$b r3 = r3.f15576a
                r0.remove(r3)
            L4b:
                java.lang.Object r3 = p042bi.v.m0(r0)
                Q.j r3 = (Q.j) r3
                q0.D r4 = new q0.D
                q0.X r0 = r2.f68947c
                r1 = 0
                r4.<init>(r0, r3, r1)
                Nj.G r2 = r2.f68946b
                r3 = 3
                Nj.C1699g.c(r2, r1, r1, r4, r3)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    public E(Q.k r1, p331q0.X r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f68943c = r1
            r0.f68944d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            q0.E r0 = new q0.E
            Q.k r1 = r2.f68943c
            q0.X r2 = r2.f68944d
            r0.<init>(r1, r2, r4)
            r0.f68942b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            q0.E r0 = (p331q0.E) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f68941a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)
            goto L3a
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            java.lang.Object r7 = r6.f68942b
            Nj.G r7 = (Nj.G) r7
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            Q.k r3 = r6.f68943c
            Qj.o0 r3 = r3.c()
            q0.E$a r4 = new q0.E$a
            q0.X r5 = r6.f68944d
            r4.<init>(r1, r7, r5)
            r6.f68941a = r2
            r3.getClass()
            fi.a r6 = Qj.o0.l(r3, r4, r6)
            if (r6 != r0) goto L3a
            return r0
        L3a:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
