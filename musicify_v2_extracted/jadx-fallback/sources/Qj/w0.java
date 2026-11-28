package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w0 implements Qj.u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f16243a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", l = {174, 176, 178, 179, 181}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super Qj.s0>, java.lang.Integer, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16244a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f16245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ int f16246c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Qj.w0 f16247d;

        public a(Qj.w0 r1, kotlin.coroutines.Continuation<? super Qj.w0.a> r2) {
                r0 = this;
                r0.f16247d = r1
                r1 = 3
                r0.<init>(r1, r2)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super Qj.s0> r2, java.lang.Integer r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                Qj.w0$a r0 = new Qj.w0$a
                Qj.w0 r1 = r1.f16247d
                r0.<init>(r1, r4)
                r0.f16245b = r2
                r0.f16246c = r3
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r1 = r0.invokeSuspend(r1)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f16244a
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                Qj.w0 r7 = r10.f16247d
                if (r1 == 0) goto L36
                if (r1 == r6) goto L32
                if (r1 == r5) goto L2c
                if (r1 == r4) goto L26
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                goto L32
            L18:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L20:
                Qj.h r1 = r10.f16245b
                p020ai.r.b(r11)
                goto L7a
            L26:
                Qj.h r1 = r10.f16245b
                p020ai.r.b(r11)
                goto L67
            L2c:
                Qj.h r1 = r10.f16245b
                p020ai.r.b(r11)
                goto L57
            L32:
                p020ai.r.b(r11)
                goto L88
            L36:
                p020ai.r.b(r11)
                Qj.h r1 = r10.f16245b
                int r11 = r10.f16246c
                if (r11 <= 0) goto L4a
                Qj.s0 r11 = Qj.s0.START
                r10.f16244a = r6
                java.lang.Object r10 = r1.emit(r11, r10)
                if (r10 != r0) goto L88
                goto L87
            L4a:
                long r8 = r7.f16243a
                r10.f16245b = r1
                r10.f16244a = r5
                java.lang.Object r11 = Nj.S.b(r8, r10)
                if (r11 != r0) goto L57
                goto L87
            L57:
                r7.getClass()
                Qj.s0 r11 = Qj.s0.STOP
                r10.f16245b = r1
                r10.f16244a = r4
                java.lang.Object r11 = r1.emit(r11, r10)
                if (r11 != r0) goto L67
                goto L87
            L67:
                r7.getClass()
                r10.f16245b = r1
                r10.f16244a = r3
                r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                java.lang.Object r11 = Nj.S.b(r3, r10)
                if (r11 != r0) goto L7a
                goto L87
            L7a:
                Qj.s0 r11 = Qj.s0.STOP_AND_RESET_REPLAY_CACHE
                r3 = 0
                r10.f16245b = r3
                r10.f16244a = r2
                java.lang.Object r10 = r1.emit(r11, r10)
                if (r10 != r0) goto L88
            L87:
                return r0
            L88:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$2", f = "SharingStarted.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Qj.s0, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f16248a;

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Qj.w0$b r1 = new Qj.w0$b
                r0 = 2
                r1.<init>(r0, r3)
                r1.f16248a = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.s0 r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                Qj.s0 r1 = (Qj.s0) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Qj.w0$b r0 = (Qj.w0.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r1 = r1.f16248a
                Qj.s0 r1 = (Qj.s0) r1
                Qj.s0 r2 = Qj.s0.START
                if (r1 == r2) goto Lf
                r1 = 1
                goto L10
            Lf:
                r1 = 0
            L10:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }
    }

    public w0(long r3) {
            r2 = this;
            r2.<init>()
            r2.f16243a = r3
            r0 = 0
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 < 0) goto Lc
            return
        Lc:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "stopTimeout("
            r2.<init>(r0)
            r2.append(r3)
            java.lang.String r3 = " ms) cannot be negative"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    @Override // Qj.u0
    public final Qj.InterfaceC1832g<Qj.s0> b(Qj.x0<java.lang.Integer> r3) {
            r2 = this;
            Qj.w0$a r0 = new Qj.w0$a
            r1 = 0
            r0.<init>(r2, r1)
            Rj.k r2 = com.apple.android.music.library3.Q0.H(r3, r0)
            Qj.w0$b r3 = new Qj.w0$b
            r0 = 2
            r3.<init>(r0, r1)
            Qj.F r0 = new Qj.F
            r0.<init>(r2, r3)
            Qj.g r2 = com.apple.android.music.library3.Q0.o(r0)
            return r2
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof Qj.w0
            if (r0 == 0) goto L10
            Qj.w0 r3 = (Qj.w0) r3
            long r0 = r3.f16243a
            long r2 = r2.f16243a
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L10
            r2 = 1
            return r2
        L10:
            r2 = 0
            return r2
    }

    @org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement
    public final int hashCode() {
            r2 = this;
            long r0 = r2.f16243a
            int r2 = java.lang.Long.hashCode(r0)
            int r2 = r2 * 31
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r7 = this;
            ci.b r0 = new ci.b
            r1 = 2
            r0.<init>(r1)
            long r1 = r7.f16243a
            r3 = 0
            int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r7 <= 0) goto L24
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r3 = "stopTimeout="
            r7.<init>(r3)
            r7.append(r1)
            java.lang.String r1 = "ms"
            r7.append(r1)
            java.lang.String r7 = r7.toString()
            r0.add(r7)
        L24:
            ci.b r1 = Bd.c.d(r0)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "SharingStarted.WhileSubscribed("
            r7.<init>(r0)
            r4 = 0
            r5 = 0
            r2 = 0
            r3 = 0
            r6 = 63
            java.lang.String r0 = p042bi.v.j0(r1, r2, r3, r4, r5, r6)
            r1 = 41
            java.lang.String r7 = H.C1151a.f(r7, r0, r1)
            return r7
    }
}
