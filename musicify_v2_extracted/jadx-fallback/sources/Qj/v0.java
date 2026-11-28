package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v0 implements Qj.u0 {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.StartedLazily$command$1", f = "SharingStarted.kt", l = {151}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super Qj.s0>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f16228b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Qj.x0<java.lang.Integer> f16229c;

        /* JADX INFO: renamed from: Qj.v0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0179a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ kotlin.jvm.internal.B f16230a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1833h<Qj.s0> f16231b;

            /* JADX INFO: renamed from: Qj.v0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "kotlinx.coroutines.flow.StartedLazily$command$1$1", f = "SharingStarted.kt", l = {154}, m = "emit")
            public static final class C0180a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f16232a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ Qj.v0.a.C0179a<T> f16233b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public int f16234c;

                public C0180a(Qj.v0.a.C0179a<? super T> r1, kotlin.coroutines.Continuation<? super Qj.v0.a.C0179a.C0180a> r2) {
                        r0 = this;
                        r0.f16233b = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f16232a = r2
                        int r2 = r1.f16234c
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f16234c = r2
                        Qj.v0$a$a<T> r2 = r1.f16233b
                        r0 = 0
                        java.lang.Object r1 = r2.c(r0, r1)
                        return r1
                }
            }

            public C0179a(kotlin.jvm.internal.B r1, Qj.InterfaceC1833h<? super Qj.s0> r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f16230a = r1
                    r0.f16231b = r2
                    return
            }

            public final java.lang.Object c(int r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
                    r4 = this;
                    boolean r0 = r6 instanceof Qj.v0.a.C0179a.C0180a
                    if (r0 == 0) goto L13
                    r0 = r6
                    Qj.v0$a$a$a r0 = (Qj.v0.a.C0179a.C0180a) r0
                    int r1 = r0.f16234c
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f16234c = r1
                    goto L18
                L13:
                    Qj.v0$a$a$a r0 = new Qj.v0$a$a$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f16232a
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f16234c
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    p020ai.r.b(r6)
                    goto L49
                L27:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L2f:
                    p020ai.r.b(r6)
                    if (r5 <= 0) goto L4c
                    kotlin.jvm.internal.B r5 = r4.f16230a
                    boolean r6 = r5.f62965a
                    if (r6 != 0) goto L4c
                    r5.f62965a = r3
                    Qj.s0 r5 = Qj.s0.START
                    r0.f16234c = r3
                    Qj.h<Qj.s0> r4 = r4.f16231b
                    java.lang.Object r4 = r4.emit(r5, r0)
                    if (r4 != r1) goto L49
                    return r1
                L49:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
                L4c:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }

            @Override // Qj.InterfaceC1833h
            public final /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r1 = r1.intValue()
                    java.lang.Object r0 = r0.c(r1, r2)
                    return r0
            }
        }

        public a(Qj.x0<java.lang.Integer> r1, kotlin.coroutines.Continuation<? super Qj.v0.a> r2) {
                r0 = this;
                r0.f16229c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Qj.v0$a r0 = new Qj.v0$a
                Qj.x0<java.lang.Integer> r1 = r1.f16229c
                r0.<init>(r1, r3)
                r0.f16228b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super Qj.s0> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Qj.v0$a r0 = (Qj.v0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f16227a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L11:
                p020ai.r.b(r5)
                goto L31
            L15:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.f16228b
                Qj.h r5 = (Qj.InterfaceC1833h) r5
                kotlin.jvm.internal.B r1 = new kotlin.jvm.internal.B
                r1.<init>()
                Qj.v0$a$a r3 = new Qj.v0$a$a
                r3.<init>(r1, r5)
                r4.f16227a = r2
                Qj.x0<java.lang.Integer> r5 = r4.f16229c
                java.lang.Object r4 = r5.collect(r3, r4)
                if (r4 != r0) goto L31
                return r0
            L31:
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
        }
    }

    @Override // Qj.u0
    public final Qj.InterfaceC1832g<Qj.s0> b(Qj.x0<java.lang.Integer> r2) {
            r1 = this;
            Qj.v0$a r1 = new Qj.v0$a
            r0 = 0
            r1.<init>(r2, r0)
            Qj.m0 r2 = new Qj.m0
            r2.<init>(r1)
            return r2
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "SharingStarted.Lazily"
            return r0
    }
}
