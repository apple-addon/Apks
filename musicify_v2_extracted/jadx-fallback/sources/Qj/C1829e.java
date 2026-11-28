package Qj;

/* JADX INFO: renamed from: Qj.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1829e<T> implements Qj.InterfaceC1832g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qj.InterfaceC1832g<T> f16093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<T, java.lang.Object> f16094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.p<java.lang.Object, java.lang.Object, java.lang.Boolean> f16095c;

    /* JADX INFO: renamed from: Qj.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Qj.C1829e<T> f16096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.F<java.lang.Object> f16097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1833h<T> f16098c;

        /* JADX INFO: renamed from: Qj.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "kotlinx.coroutines.flow.DistinctFlowImpl$collect$2", f = "Distinct.kt", l = {73}, m = "emit")
        public static final class C0176a extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f16099a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Qj.C1829e.a<T> f16100b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f16101c;

            public C0176a(Qj.C1829e.a<? super T> r1, kotlin.coroutines.Continuation<? super Qj.C1829e.a.C0176a> r2) {
                    r0 = this;
                    r0.f16100b = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f16099a = r2
                    int r2 = r1.f16101c
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f16101c = r2
                    Qj.e$a<T> r2 = r1.f16100b
                    r0 = 0
                    java.lang.Object r1 = r2.emit(r0, r1)
                    return r1
            }
        }

        public a(Qj.C1829e<T> r1, kotlin.jvm.internal.F<java.lang.Object> r2, Qj.InterfaceC1833h<? super T> r3) {
                r0 = this;
                r0.<init>()
                r0.f16096a = r1
                r0.f16097b = r2
                r0.f16098c = r3
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(T r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
                r7 = this;
                boolean r0 = r9 instanceof Qj.C1829e.a.C0176a
                if (r0 == 0) goto L13
                r0 = r9
                Qj.e$a$a r0 = (Qj.C1829e.a.C0176a) r0
                int r1 = r0.f16101c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f16101c = r1
                goto L18
            L13:
                Qj.e$a$a r0 = new Qj.e$a$a
                r0.<init>(r7, r9)
            L18:
                java.lang.Object r9 = r0.f16099a
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f16101c
                r3 = 1
                if (r2 == 0) goto L2f
                if (r2 != r3) goto L27
                p020ai.r.b(r9)
                goto L61
            L27:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L2f:
                p020ai.r.b(r9)
                Qj.e<T> r9 = r7.f16096a
                oi.l<T, java.lang.Object> r2 = r9.f16094b
                java.lang.Object r2 = r2.invoke(r8)
                kotlin.jvm.internal.F<java.lang.Object> r4 = r7.f16097b
                T r5 = r4.f62969a
                Uj.y r6 = Rj.u.f18532a
                if (r5 == r6) goto L54
                oi.p<java.lang.Object, java.lang.Object, java.lang.Boolean> r9 = r9.f16095c
                java.lang.Object r9 = r9.invoke(r5, r2)
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 != 0) goto L51
                goto L54
            L51:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            L54:
                r4.f62969a = r2
                r0.f16101c = r3
                Qj.h<T> r7 = r7.f16098c
                java.lang.Object r7 = r7.emit(r8, r0)
                if (r7 != r1) goto L61
                return r1
            L61:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public C1829e(Qj.InterfaceC1832g<? extends T> r1, p308oi.l<? super T, ? extends java.lang.Object> r2, p308oi.p<java.lang.Object, java.lang.Object, java.lang.Boolean> r3) {
            r0 = this;
            r0.<init>()
            r0.f16093a = r1
            r0.f16094b = r2
            r0.f16095c = r3
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super T> r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            kotlin.jvm.internal.F r0 = new kotlin.jvm.internal.F
            r0.<init>()
            Uj.y r1 = Rj.u.f18532a
            r0.f62969a = r1
            Qj.e$a r1 = new Qj.e$a
            r1.<init>(r2, r0, r3)
            Qj.g<T> r2 = r2.f16093a
            java.lang.Object r2 = r2.collect(r1, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L19
            return r2
        L19:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
