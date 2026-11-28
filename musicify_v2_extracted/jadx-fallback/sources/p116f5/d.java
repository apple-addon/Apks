package p116f5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements p116f5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p116f5.h f57907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p116f5.h f57908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.ThreadLocal<p116f5.i> f57909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f57910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f57911e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.room.coroutines.ConnectionPoolImpl", f = "ConnectionPoolImpl.kt", l = {114, 118, 541, 147}, m = "useConnection")
    public static final class a<R> extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Object f57912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Object f57913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p116f5.h f57914c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public kotlin.jvm.internal.F f57915d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public p108ei.e f57916e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public kotlin.jvm.internal.F f57917f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f57918g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f57919h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ p116f5.d f57920j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f57921k;

        public a(p116f5.d r1, kotlin.coroutines.Continuation<? super f5.d.a> r2) {
                r0 = this;
                r0.f57920j = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.f57919h = r3
                int r3 = r2.f57921k
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.f57921k = r3
                r3 = 0
                r0 = 0
                f5.d r1 = r2.f57920j
                java.lang.Object r2 = r1.F0(r3, r0, r2)
                return r2
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$2", f = "ConnectionPoolImpl.kt", l = {115}, m = "invokeSuspend")
    public static final class b<R> extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super R>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f57922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.p<androidx.room.G, kotlin.coroutines.Continuation<? super R>, java.lang.Object> f57923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p116f5.i f57924c;

        public b(p308oi.p<? super androidx.room.G, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r1, p116f5.i r2, kotlin.coroutines.Continuation<? super f5.d.b> r3) {
                r0 = this;
                r0.f57923b = r1
                r0.f57924c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                f5.d$b r2 = new f5.d$b
                oi.p<androidx.room.G, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r0 = r1.f57923b
                f5.i r1 = r1.f57924c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, java.lang.Object r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                f5.d$b r0 = (f5.d.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f57922a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f57922a = r2
                f5.i r4 = r3.f57924c
                oi.p<androidx.room.G, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r1 = r3.f57923b
                java.lang.Object r3 = r1.invoke(r4, r3)
                if (r3 != r0) goto L25
                return r0
            L25:
                return r3
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$4", f = "ConnectionPoolImpl.kt", l = {147}, m = "invokeSuspend")
    public static final class c<R> extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super R>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f57925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.p<androidx.room.G, kotlin.coroutines.Continuation<? super R>, java.lang.Object> f57926b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<p116f5.i> f57927c;

        public c(p308oi.p<? super androidx.room.G, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r1, kotlin.jvm.internal.F<p116f5.i> r2, kotlin.coroutines.Continuation<? super f5.d.c> r3) {
                r0 = this;
                r0.f57926b = r1
                r0.f57927c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                f5.d$c r2 = new f5.d$c
                oi.p<androidx.room.G, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r0 = r1.f57926b
                kotlin.jvm.internal.F<f5.i> r1 = r1.f57927c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, java.lang.Object r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                f5.d$c r0 = (f5.d.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f57925a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                return r4
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                kotlin.jvm.internal.F<f5.i> r4 = r3.f57927c
                T r4 = r4.f62969a
                r3.f57925a = r2
                oi.p<androidx.room.G, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r1 = r3.f57926b
                java.lang.Object r3 = r1.invoke(r4, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                return r3
        }
    }

    public d(androidx.room.AbstractC2967a.C0400a r4) {
            r3 = this;
            r3.<init>()
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r3.f57909c = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            r3.f57910d = r0
            int r0 = Hj.a.f6551d
            r0 = 30
            Hj.c r1 = Hj.c.SECONDS
            long r0 = Gj.C1149a.u(r0, r1)
            r3.f57911e = r0
            f5.h r0 = new f5.h
            F7.o r1 = new F7.o
            r2 = 4
            r1.<init>(r4, r2)
            r4 = 1
            r0.<init>(r4, r1)
            r3.f57907a = r0
            r3.f57908b = r0
            return
    }

    public d(androidx.room.AbstractC2967a.C0400a r4, java.lang.String r5, int r6) {
            r3 = this;
            r0 = 1
            java.lang.String r1 = "fileName"
            kotlin.jvm.internal.l.g(r5, r1)
            r3.<init>()
            java.lang.ThreadLocal r1 = new java.lang.ThreadLocal
            r1.<init>()
            r3.f57909c = r1
            java.util.concurrent.atomic.AtomicBoolean r1 = new java.util.concurrent.atomic.AtomicBoolean
            r2 = 0
            r1.<init>(r2)
            r3.f57910d = r1
            int r1 = Hj.a.f6551d
            r1 = 30
            Hj.c r2 = Hj.c.SECONDS
            long r1 = Gj.C1149a.u(r1, r2)
            r3.f57911e = r1
            if (r6 <= 0) goto L3f
            f5.h r1 = new f5.h
            X.v r2 = new X.v
            r2.<init>(r4, r0, r5)
            r1.<init>(r6, r2)
            r3.f57907a = r1
            f5.h r6 = new f5.h
            X.w r1 = new X.w
            r1.<init>(r4, r0, r5)
            r6.<init>(r0, r1)
            r3.f57908b = r6
            return
        L3f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Maximum number of readers must be greater than 0"
            r3.<init>(r4)
            throw r3
    }

    @Override // p116f5.b
    public final <R> java.lang.Object F0(boolean r17, p308oi.p<? super androidx.room.G, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r18, kotlin.coroutines.Continuation<? super R> r19) {
            r16 = this;
            r1 = r16
            r2 = r17
            r3 = r18
            r0 = r19
            boolean r4 = r0 instanceof f5.d.a
            if (r4 == 0) goto L1b
            r4 = r0
            f5.d$a r4 = (f5.d.a) r4
            int r5 = r4.f57921k
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1b
            int r5 = r5 - r6
            r4.f57921k = r5
            goto L20
        L1b:
            f5.d$a r4 = new f5.d$a
            r4.<init>(r1, r0)
        L20:
            java.lang.Object r0 = r4.f57919h
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r4.f57921k
            java.lang.String r7 = "ROLLBACK TRANSACTION"
            java.lang.String r8 = "<this>"
            r10 = 1
            r11 = 0
            r12 = 4
            r13 = 3
            r14 = 2
            if (r6 == 0) goto L7a
            if (r6 == r10) goto L76
            if (r6 == r14) goto L72
            if (r6 == r13) goto L53
            if (r6 != r12) goto L4b
            java.lang.Object r1 = r4.f57913b
            kotlin.jvm.internal.F r1 = (kotlin.jvm.internal.F) r1
            java.lang.Object r2 = r4.f57912a
            f5.h r2 = (p116f5.h) r2
            p020ai.r.b(r0)     // Catch: java.lang.Throwable -> L46
            goto L1a6
        L46:
            r0 = move-exception
            r14 = r1
        L48:
            r1 = r0
            goto L1d3
        L4b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L53:
            boolean r1 = r4.f57918g
            kotlin.jvm.internal.F r2 = r4.f57917f
            ei.e r3 = r4.f57916e
            kotlin.jvm.internal.F r6 = r4.f57915d
            f5.h r13 = r4.f57914c
            java.lang.Object r14 = r4.f57913b
            oi.p r14 = (p308oi.p) r14
            java.lang.Object r15 = r4.f57912a
            f5.d r15 = (p116f5.d) r15
            p020ai.r.b(r0)     // Catch: java.lang.Throwable -> L6a
            goto L124
        L6a:
            r0 = move-exception
            r9 = r2
            r2 = r1
            r1 = r15
            r15 = r3
            r3 = r14
            goto L12c
        L72:
            p020ai.r.b(r0)
            return r0
        L76:
            p020ai.r.b(r0)
            return r0
        L7a:
            p020ai.r.b(r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.f57910d
            boolean r0 = r0.get()
            if (r0 != 0) goto L1f8
            java.lang.ThreadLocal<f5.i> r0 = r1.f57909c
            java.lang.Object r6 = r0.get()
            f5.i r6 = (p116f5.i) r6
            f5.a$a r15 = p116f5.a.f57901b
            if (r6 != 0) goto La1
            ei.e r6 = r4.getContext()
            ei.e$a r6 = r6.get(r15)
            f5.a r6 = (p116f5.a) r6
            if (r6 == 0) goto La0
            f5.i r6 = r6.f57902a
            goto La1
        La0:
            r6 = r11
        La1:
            if (r6 == 0) goto Le6
            if (r2 != 0) goto Lb0
            boolean r1 = r6.f57955b
            if (r1 != 0) goto Laa
            goto Lb0
        Laa:
            java.lang.String r0 = "Cannot upgrade connection from reader to writer"
            H1.a.o(r10, r0)
            throw r11
        Lb0:
            ei.e r1 = r4.getContext()
            ei.e$a r1 = r1.get(r15)
            if (r1 != 0) goto Ldb
            f5.a r1 = new f5.a
            r1.<init>(r6)
            kotlin.jvm.internal.l.g(r0, r8)
            Uj.D r2 = new Uj.D
            r2.<init>(r6, r0)
            ei.e r0 = ei.e.a.C0675a.c(r1, r2)
            f5.d$b r1 = new f5.d$b
            r1.<init>(r3, r6, r11)
            r4.f57921k = r10
            java.lang.Object r0 = Nj.C1699g.f(r0, r1, r4)
            if (r0 != r5) goto Lda
            goto L1a4
        Lda:
            return r0
        Ldb:
            r4.f57921k = r14
            java.lang.Object r0 = r3.invoke(r6, r4)
            if (r0 != r5) goto Le5
            goto L1a4
        Le5:
            return r0
        Le6:
            if (r2 == 0) goto Lec
            f5.h r0 = r1.f57907a
        Lea:
            r6 = r0
            goto Lef
        Lec:
            f5.h r0 = r1.f57908b
            goto Lea
        Lef:
            kotlin.jvm.internal.F r14 = new kotlin.jvm.internal.F
            r14.<init>()
            ei.e r15 = r4.getContext()     // Catch: java.lang.Throwable -> L1d0
            kotlin.jvm.internal.F r9 = new kotlin.jvm.internal.F     // Catch: java.lang.Throwable -> L1d0
            r9.<init>()     // Catch: java.lang.Throwable -> L1d0
            long r12 = r1.f57911e     // Catch: java.lang.Throwable -> L129
            f5.c r0 = new f5.c     // Catch: java.lang.Throwable -> L129
            r0.<init>(r9, r6, r11)     // Catch: java.lang.Throwable -> L129
            r4.f57912a = r1     // Catch: java.lang.Throwable -> L129
            r4.f57913b = r3     // Catch: java.lang.Throwable -> L129
            r4.f57914c = r6     // Catch: java.lang.Throwable -> L129
            r4.f57915d = r14     // Catch: java.lang.Throwable -> L129
            r4.f57916e = r15     // Catch: java.lang.Throwable -> L129
            r4.f57917f = r9     // Catch: java.lang.Throwable -> L129
            r4.f57918g = r2     // Catch: java.lang.Throwable -> L129
            r10 = 3
            r4.f57921k = r10     // Catch: java.lang.Throwable -> L129
            java.lang.Object r0 = Nj.S0.c(r12, r0, r4)     // Catch: java.lang.Throwable -> L129
            if (r0 != r5) goto L11d
            goto L1a4
        L11d:
            r13 = r6
            r6 = r14
            r14 = r3
            r3 = r15
            r15 = r1
            r1 = r2
            r2 = r9
        L124:
            r9 = r2
            r0 = r11
            r2 = r1
        L127:
            r1 = r6
            goto L130
        L129:
            r0 = move-exception
            r13 = r6
            r6 = r14
        L12c:
            r14 = r3
            r3 = r15
            r15 = r1
            goto L127
        L130:
            T r6 = r9.f62969a     // Catch: java.lang.Throwable -> L164
            kotlin.Pair r9 = new kotlin.Pair     // Catch: java.lang.Throwable -> L164
            r9.<init>(r6, r0)     // Catch: java.lang.Throwable -> L164
            java.lang.Object r0 = r9.component1()     // Catch: java.lang.Throwable -> L164
            f5.e r0 = (p116f5.e) r0     // Catch: java.lang.Throwable -> L164
            java.lang.Object r6 = r9.component2()     // Catch: java.lang.Throwable -> L164
            java.lang.Throwable r6 = (java.lang.Throwable) r6     // Catch: java.lang.Throwable -> L164
            if (r0 == 0) goto L169
            f5.i r9 = new f5.i     // Catch: java.lang.Throwable -> L164
            java.lang.String r10 = "context"
            kotlin.jvm.internal.l.g(r3, r10)     // Catch: java.lang.Throwable -> L164
            r0.f57930c = r3     // Catch: java.lang.Throwable -> L164
            java.lang.Throwable r3 = new java.lang.Throwable     // Catch: java.lang.Throwable -> L164
            r3.<init>()     // Catch: java.lang.Throwable -> L164
            r0.f57931d = r3     // Catch: java.lang.Throwable -> L164
            f5.h r3 = r15.f57907a     // Catch: java.lang.Throwable -> L164
            f5.h r10 = r15.f57908b     // Catch: java.lang.Throwable -> L164
            if (r3 == r10) goto L15f
            if (r2 == 0) goto L15f
            r3 = 1
            goto L160
        L15f:
            r3 = 0
        L160:
            r9.<init>(r0, r3)     // Catch: java.lang.Throwable -> L164
            goto L16a
        L164:
            r0 = move-exception
            r14 = r1
            r2 = r13
            goto L48
        L169:
            r9 = r11
        L16a:
            r1.f62969a = r9     // Catch: java.lang.Throwable -> L164
            boolean r0 = r6 instanceof Nj.Q0     // Catch: java.lang.Throwable -> L164
            if (r0 != 0) goto L1cc
            if (r6 != 0) goto L1cb
            if (r9 == 0) goto L1c3
            r15.getClass()     // Catch: java.lang.Throwable -> L164
            f5.a r0 = new f5.a     // Catch: java.lang.Throwable -> L164
            r0.<init>(r9)     // Catch: java.lang.Throwable -> L164
            java.lang.ThreadLocal<f5.i> r2 = r15.f57909c     // Catch: java.lang.Throwable -> L164
            kotlin.jvm.internal.l.g(r2, r8)     // Catch: java.lang.Throwable -> L164
            Uj.D r3 = new Uj.D     // Catch: java.lang.Throwable -> L164
            r3.<init>(r9, r2)     // Catch: java.lang.Throwable -> L164
            ei.e r0 = ei.e.a.C0675a.c(r0, r3)     // Catch: java.lang.Throwable -> L164
            f5.d$c r2 = new f5.d$c     // Catch: java.lang.Throwable -> L164
            r2.<init>(r14, r1, r11)     // Catch: java.lang.Throwable -> L164
            r4.f57912a = r13     // Catch: java.lang.Throwable -> L164
            r4.f57913b = r1     // Catch: java.lang.Throwable -> L164
            r4.f57914c = r11     // Catch: java.lang.Throwable -> L164
            r4.f57915d = r11     // Catch: java.lang.Throwable -> L164
            r4.f57916e = r11     // Catch: java.lang.Throwable -> L164
            r4.f57917f = r11     // Catch: java.lang.Throwable -> L164
            r3 = 4
            r4.f57921k = r3     // Catch: java.lang.Throwable -> L164
            java.lang.Object r0 = Nj.C1699g.f(r0, r2, r4)     // Catch: java.lang.Throwable -> L164
            if (r0 != r5) goto L1a5
        L1a4:
            return r5
        L1a5:
            r2 = r13
        L1a6:
            T r1 = r1.f62969a     // Catch: java.lang.Throwable -> L1c2
            f5.i r1 = (p116f5.i) r1     // Catch: java.lang.Throwable -> L1c2
            if (r1 == 0) goto L1c2
            java.util.concurrent.atomic.AtomicBoolean r3 = r1.f57957d     // Catch: java.lang.Throwable -> L1c2
            r4 = 0
            r5 = 1
            boolean r3 = r3.compareAndSet(r4, r5)     // Catch: java.lang.Throwable -> L1c2
            f5.e r1 = r1.f57954a
            if (r3 == 0) goto L1bb
            H1.a.j(r7, r1)     // Catch: android.database.SQLException -> L1bb java.lang.Throwable -> L1c2
        L1bb:
            r1.f57930c = r11     // Catch: java.lang.Throwable -> L1c2
            r1.f57931d = r11     // Catch: java.lang.Throwable -> L1c2
            r2.d(r1)     // Catch: java.lang.Throwable -> L1c2
        L1c2:
            return r0
        L1c3:
            java.lang.String r0 = "Required value was null."
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L164
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L164
            throw r2     // Catch: java.lang.Throwable -> L164
        L1cb:
            throw r6     // Catch: java.lang.Throwable -> L164
        L1cc:
            r15.a(r2)     // Catch: java.lang.Throwable -> L164
            throw r11     // Catch: java.lang.Throwable -> L164
        L1d0:
            r0 = move-exception
            r1 = r0
            r2 = r6
        L1d3:
            throw r1     // Catch: java.lang.Throwable -> L1d4
        L1d4:
            r0 = move-exception
            r3 = r0
            T r0 = r14.f62969a     // Catch: java.lang.Throwable -> L1f3
            f5.i r0 = (p116f5.i) r0     // Catch: java.lang.Throwable -> L1f3
            if (r0 == 0) goto L1f7
            java.util.concurrent.atomic.AtomicBoolean r4 = r0.f57957d     // Catch: java.lang.Throwable -> L1f3
            r5 = 0
            r6 = 1
            boolean r4 = r4.compareAndSet(r5, r6)     // Catch: java.lang.Throwable -> L1f3
            f5.e r0 = r0.f57954a
            if (r4 == 0) goto L1eb
            H1.a.j(r7, r0)     // Catch: android.database.SQLException -> L1eb java.lang.Throwable -> L1f3
        L1eb:
            r0.f57930c = r11     // Catch: java.lang.Throwable -> L1f3
            r0.f57931d = r11     // Catch: java.lang.Throwable -> L1f3
            r2.d(r0)     // Catch: java.lang.Throwable -> L1f3
            goto L1f7
        L1f3:
            r0 = move-exception
            L0.a.g(r1, r0)
        L1f7:
            throw r3
        L1f8:
            r0 = 21
            java.lang.String r1 = "Connection pool is closed"
            H1.a.o(r0, r1)
            throw r11
    }

    public final void a(boolean r4) {
            r3 = this;
            if (r4 == 0) goto L5
            java.lang.String r4 = "reader"
            goto L7
        L5:
            java.lang.String r4 = "writer"
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Timed out attempting to acquire a "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = " connection."
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.append(r4)
            java.lang.String r4 = "\n\nWriter pool:\n"
            r0.append(r4)
            f5.h r4 = r3.f57908b
            r4.c(r0)
            java.lang.String r4 = "Reader pool:"
            r0.append(r4)
            r4 = 10
            r0.append(r4)
            f5.h r3 = r3.f57907a
            r3.c(r0)
            java.lang.String r3 = r0.toString()
            r4 = 5
            H1.a.o(r4, r3)
            r3 = 0
            throw r3
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
            r3 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.f57910d
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L14
            f5.h r0 = r3.f57907a
            r0.b()
            f5.h r3 = r3.f57908b
            r3.b()
        L14:
            return
    }
}
