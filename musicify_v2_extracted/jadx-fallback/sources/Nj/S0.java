package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S0 {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.TimeoutKt", f = "Timeout.kt", l = {102}, m = "withTimeoutOrNull")
    public static final class a<T> extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p308oi.p f13583a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public kotlin.jvm.internal.F f13584b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f13585c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f13586d;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                r2.f13585c = r3
                int r3 = r2.f13586d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r3 | r0
                r2.f13586d = r3
                r0 = 0
                r3 = 0
                java.lang.Object r2 = Nj.S0.d(r0, r3, r2)
                return r2
        }
    }

    public static final <U, T extends U> java.lang.Object a(Nj.R0<U, ? super T> r4, p308oi.p<? super Nj.G, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r5) {
            kotlin.coroutines.Continuation<T> r0 = r4.f22960d
            ei.e r0 = r0.getContext()
            Nj.P r0 = Nj.S.d(r0)
            long r1 = r4.f13582e
            ei.e r3 = r4.f13599c
            Nj.a0 r0 = r0.h(r1, r4, r3)
            Nj.c0 r1 = new Nj.c0
            r1.<init>(r0)
            Nj.C1727u0.l(r4, r1)
            r0 = 0
            java.lang.Object r4 = H1.a.l(r4, r0, r4, r5)
            return r4
    }

    public static final <T> java.lang.Object b(long r2, p308oi.p<? super Nj.G, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r4, kotlin.coroutines.Continuation<? super T> r5) {
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L12
            Nj.R0 r0 = new Nj.R0
            r0.<init>(r2, r5)
            java.lang.Object r2 = a(r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            return r2
        L12:
            Nj.Q0 r2 = new Nj.Q0
            r3 = 0
            java.lang.String r4 = "Timed out immediately"
            r2.<init>(r4, r3)
            throw r2
    }

    public static final <T> java.lang.Object c(long r0, p308oi.p<? super Nj.G, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super T> r3) {
            long r0 = Nj.S.e(r0)
            java.lang.Object r0 = b(r0, r2, r3)
            return r0
    }

    public static final <T> java.lang.Object d(long r6, p308oi.p<? super Nj.G, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<? super T> r9) {
            boolean r0 = r9 instanceof Nj.S0.a
            if (r0 == 0) goto L13
            r0 = r9
            Nj.S0$a r0 = (Nj.S0.a) r0
            int r1 = r0.f13586d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f13586d = r1
            goto L18
        L13:
            Nj.S0$a r0 = new Nj.S0$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f13585c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13586d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.jvm.internal.F r6 = r0.f13584b
            p020ai.r.b(r9)     // Catch: Nj.Q0 -> L29
            return r9
        L29:
            r7 = move-exception
            goto L59
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            p020ai.r.b(r9)
            r4 = 0
            int r9 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r9 > 0) goto L3d
            goto L5f
        L3d:
            kotlin.jvm.internal.F r9 = new kotlin.jvm.internal.F
            r9.<init>()
            r0.f13583a = r8     // Catch: Nj.Q0 -> L57
            r0.f13584b = r9     // Catch: Nj.Q0 -> L57
            r0.f13586d = r3     // Catch: Nj.Q0 -> L57
            Nj.R0 r2 = new Nj.R0     // Catch: Nj.Q0 -> L57
            r2.<init>(r6, r0)     // Catch: Nj.Q0 -> L57
            r9.f62969a = r2     // Catch: Nj.Q0 -> L57
            java.lang.Object r6 = a(r2, r8)     // Catch: Nj.Q0 -> L57
            if (r6 != r1) goto L56
            return r1
        L56:
            return r6
        L57:
            r7 = move-exception
            r6 = r9
        L59:
            Nj.R0 r8 = r7.f13581a
            T r6 = r6.f62969a
            if (r8 != r6) goto L61
        L5f:
            r6 = 0
            return r6
        L61:
            throw r7
    }
}
