package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E0 implements p506z0.InterfaceC6983k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.InterfaceC6983k0 f85864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.C6972g0 f85865b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.runtime.PausableMonotonicFrameClock", f = "PausableMonotonicFrameClock.kt", l = {61, 62}, m = "withFrameNanos", v = 1)
    public static final class a<R> extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p308oi.l f85866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f85867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.E0 f85868c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f85869d;

        public a(p506z0.E0 r1, kotlin.coroutines.Continuation<? super z0.E0.a> r2) {
                r0 = this;
                r0.f85868c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f85867b = r2
                int r2 = r1.f85869d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f85869d = r2
                z0.E0 r2 = r1.f85868c
                r0 = 0
                java.lang.Object r1 = r2.o(r0, r1)
                return r1
        }
    }

    public E0(p506z0.InterfaceC6983k0 r1) {
            r0 = this;
            r0.<init>()
            r0.f85864a = r1
            z0.g0 r1 = new z0.g0
            r1.<init>()
            r0.f85865b = r1
            return
    }

    @Override // p108ei.e
    public final <R> R fold(R r1, p308oi.p<? super R, ? super ei.e.a, ? extends R> r2) {
            r0 = this;
            java.lang.Object r0 = r2.invoke(r1, r0)
            return r0
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> r1) {
            r0 = this;
            ei.e$a r0 = ei.e.a.C0675a.a(r0, r1)
            return r0
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.b(r0, r1)
            return r0
    }

    @Override // p506z0.InterfaceC6983k0
    public final <R> java.lang.Object o(p308oi.l<? super java.lang.Long, ? extends R> r7, kotlin.coroutines.Continuation<? super R> r8) {
            r6 = this;
            boolean r0 = r8 instanceof z0.E0.a
            if (r0 == 0) goto L13
            r0 = r8
            z0.E0$a r0 = (z0.E0.a) r0
            int r1 = r0.f85869d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f85869d = r1
            goto L18
        L13:
            z0.E0$a r0 = new z0.E0$a
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f85867b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f85869d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r8)
            return r8
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            oi.l r7 = r0.f85866a
            p020ai.r.b(r8)
            goto L75
        L38:
            p020ai.r.b(r8)
            z0.g0 r8 = r6.f85865b
            r0.f85866a = r7
            r0.f85869d = r4
            java.lang.Object r2 = r8.f86028a
            monitor-enter(r2)
            boolean r5 = r8.f86031d     // Catch: java.lang.Throwable -> L87
            monitor-exit(r2)
            if (r5 == 0) goto L4c
            kotlin.Unit r8 = kotlin.Unit.f62964a
            goto L72
        L4c:
            Nj.l r2 = new Nj.l
            kotlin.coroutines.Continuation r5 = com.apple.android.music.library3.W.c(r0)
            r2.<init>(r4, r5)
            r2.s()
            java.lang.Object r4 = r8.f86028a
            monitor-enter(r4)
            java.util.ArrayList r5 = r8.f86029b     // Catch: java.lang.Throwable -> L84
            r5.add(r2)     // Catch: java.lang.Throwable -> L84
            monitor-exit(r4)
            z0.f0 r4 = new z0.f0
            r4.<init>(r8, r2)
            r2.u(r4)
            java.lang.Object r8 = r2.r()
            if (r8 != r1) goto L70
            goto L72
        L70:
            kotlin.Unit r8 = kotlin.Unit.f62964a
        L72:
            if (r8 != r1) goto L75
            goto L82
        L75:
            z0.k0 r6 = r6.f85864a
            r8 = 0
            r0.f85866a = r8
            r0.f85869d = r3
            java.lang.Object r6 = r6.o(r7, r0)
            if (r6 != r1) goto L83
        L82:
            return r1
        L83:
            return r6
        L84:
            r6 = move-exception
            monitor-exit(r4)
            throw r6
        L87:
            r6 = move-exception
            monitor-exit(r2)
            throw r6
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            return r0
    }
}
