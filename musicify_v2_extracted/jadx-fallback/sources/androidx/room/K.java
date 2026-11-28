package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1", f = "InvalidationTracker.kt", l = {233, 233, 237}, m = "invokeSuspend")
public final class K extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super java.util.Set<? extends java.lang.String>>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f33638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.room.I f33639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int[] f33640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String[] f33641e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1", f = "InvalidationTracker.kt", l = {233}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.room.I f33643b;

        public a(androidx.room.I r1, kotlin.coroutines.Continuation<? super androidx.room.K.a> r2) {
                r0 = this;
                r0.f33643b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                androidx.room.K$a r1 = new androidx.room.K$a
                androidx.room.I r0 = r0.f33643b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.room.K$a r0 = (androidx.room.K.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f33642a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f33642a = r2
                androidx.room.I r4 = r3.f33643b
                java.lang.Object r3 = r4.f(r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<int[]> f33644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h<java.util.Set<java.lang.String>> f33645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String[] f33646c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int[] f33647d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2", f = "InvalidationTracker.kt", l = {241, 250}, m = "emit")
        public static final class a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public androidx.room.K.b f33648a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int[] f33649b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f33650c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ androidx.room.K.b<T> f33651d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f33652e;

            public a(androidx.room.K.b<? super T> r1, kotlin.coroutines.Continuation<? super androidx.room.K.b.a> r2) {
                    r0 = this;
                    r0.f33651d = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f33650c = r2
                    int r2 = r1.f33652e
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f33652e = r2
                    androidx.room.K$b<T> r2 = r1.f33651d
                    r0 = 0
                    java.lang.Object r1 = r2.c(r0, r1)
                    return r1
            }
        }

        public b(kotlin.jvm.internal.F r1, Qj.InterfaceC1833h r2, java.lang.String[] r3, int[] r4) {
                r0 = this;
                r0.<init>()
                r0.f33644a = r1
                r0.f33645b = r2
                r0.f33646c = r3
                r0.f33647d = r4
                return
        }

        public final java.lang.Object c(int[] r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
                r13 = this;
                boolean r0 = r15 instanceof androidx.room.K.b.a
                if (r0 == 0) goto L13
                r0 = r15
                androidx.room.K$b$a r0 = (androidx.room.K.b.a) r0
                int r1 = r0.f33652e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f33652e = r1
                goto L18
            L13:
                androidx.room.K$b$a r0 = new androidx.room.K$b$a
                r0.<init>(r13, r15)
            L18:
                java.lang.Object r15 = r0.f33650c
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f33652e
                r3 = 1
                r4 = 2
                if (r2 == 0) goto L37
                if (r2 == r3) goto L2f
                if (r2 != r4) goto L27
                goto L2f
            L27:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L2f:
                int[] r14 = r0.f33649b
                androidx.room.K$b r13 = r0.f33648a
                p020ai.r.b(r15)
                goto L99
            L37:
                p020ai.r.b(r15)
                kotlin.jvm.internal.F<int[]> r15 = r13.f33644a
                T r2 = r15.f62969a
                java.lang.String[] r5 = r13.f33646c
                Qj.h<java.util.Set<java.lang.String>> r6 = r13.f33645b
                if (r2 != 0) goto L55
                java.util.Set r15 = p042bi.n.q0(r5)
                r0.f33648a = r13
                r0.f33649b = r14
                r0.f33652e = r3
                java.lang.Object r15 = r6.emit(r15, r0)
                if (r15 != r1) goto L99
                goto L98
            L55:
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                int r3 = r5.length
                r7 = 0
                r8 = r7
            L5d:
                if (r7 >= r3) goto L82
                r9 = r5[r7]
                int r10 = r8 + 1
                T r11 = r15.f62969a
                if (r11 == 0) goto L7a
                int[] r11 = (int[]) r11
                int[] r12 = r13.f33647d
                r8 = r12[r8]
                r11 = r11[r8]
                r8 = r14[r8]
                if (r11 == r8) goto L76
                r2.add(r9)
            L76:
                int r7 = r7 + 1
                r8 = r10
                goto L5d
            L7a:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "Required value was null."
                r13.<init>(r14)
                throw r13
            L82:
                boolean r15 = r2.isEmpty()
                if (r15 != 0) goto L99
                java.util.Set r15 = p042bi.v.R0(r2)
                r0.f33648a = r13
                r0.f33649b = r14
                r0.f33652e = r4
                java.lang.Object r15 = r6.emit(r15, r0)
                if (r15 != r1) goto L99
            L98:
                return r1
            L99:
                kotlin.jvm.internal.F<int[]> r13 = r13.f33644a
                r13.f62969a = r14
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }

        @Override // Qj.InterfaceC1833h
        public final /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                int[] r1 = (int[]) r1
                java.lang.Object r0 = r0.c(r1, r2)
                return r0
        }
    }

    public K(androidx.room.I r1, int[] r2, java.lang.String[] r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f33639c = r1
            r0.f33640d = r2
            r0.f33641e = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            androidx.room.K r0 = new androidx.room.K
            java.lang.String[] r1 = r3.f33641e
            int[] r2 = r3.f33640d
            androidx.room.I r3 = r3.f33639c
            r0.<init>(r3, r2, r1, r5)
            r0.f33638b = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Qj.InterfaceC1833h<? super java.util.Set<? extends java.lang.String>> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.room.K r0 = (androidx.room.K) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f33637a
            int[] r2 = r10.f33640d
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            androidx.room.I r7 = r10.f33639c
            if (r1 == 0) goto L32
            if (r1 == r6) goto L2a
            if (r1 == r5) goto L22
            if (r1 == r4) goto L1c
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L1c:
            p020ai.r.b(r11)     // Catch: java.lang.Throwable -> L20
            goto L7e
        L20:
            r10 = move-exception
            goto L84
        L22:
            java.lang.Object r1 = r10.f33638b
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            p020ai.r.b(r11)
            goto L64
        L2a:
            java.lang.Object r1 = r10.f33638b
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            p020ai.r.b(r11)
            goto L52
        L32:
            p020ai.r.b(r11)
            java.lang.Object r11 = r10.f33638b
            Qj.h r11 = (Qj.InterfaceC1833h) r11
            androidx.room.p r1 = r7.f33629h
            boolean r1 = r1.a(r2)
            if (r1 == 0) goto L65
            androidx.room.w r1 = r7.f33622a
            r10.f33638b = r11
            r10.f33637a = r6
            r6 = 0
            ei.e r1 = p423ue.a.h(r1, r6, r10)
            if (r1 != r0) goto L4f
            goto L7d
        L4f:
            r9 = r1
            r1 = r11
            r11 = r9
        L52:
            ei.e r11 = (p108ei.e) r11
            androidx.room.K$a r6 = new androidx.room.K$a
            r6.<init>(r7, r3)
            r10.f33638b = r1
            r10.f33637a = r5
            java.lang.Object r11 = Nj.C1699g.f(r11, r6, r10)
            if (r11 != r0) goto L64
            goto L7d
        L64:
            r11 = r1
        L65:
            kotlin.jvm.internal.F r1 = new kotlin.jvm.internal.F     // Catch: java.lang.Throwable -> L20
            r1.<init>()     // Catch: java.lang.Throwable -> L20
            Dg.i r5 = r7.f33630i     // Catch: java.lang.Throwable -> L20
            androidx.room.K$b r6 = new androidx.room.K$b     // Catch: java.lang.Throwable -> L20
            java.lang.String[] r8 = r10.f33641e     // Catch: java.lang.Throwable -> L20
            r6.<init>(r1, r11, r8, r2)     // Catch: java.lang.Throwable -> L20
            r10.f33638b = r3     // Catch: java.lang.Throwable -> L20
            r10.f33637a = r4     // Catch: java.lang.Throwable -> L20
            fi.a r10 = r5.f(r6, r10)     // Catch: java.lang.Throwable -> L20
            if (r10 != r0) goto L7e
        L7d:
            return r0
        L7e:
            ai.h r10 = new ai.h     // Catch: java.lang.Throwable -> L20
            r10.<init>()     // Catch: java.lang.Throwable -> L20
            throw r10     // Catch: java.lang.Throwable -> L20
        L84:
            androidx.room.p r11 = r7.f33629h
            r11.b(r2)
            throw r10
    }
}
