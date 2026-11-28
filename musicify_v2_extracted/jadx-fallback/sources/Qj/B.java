package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1833h<T> f15921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<java.lang.Throwable> f15922b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", f = "Errors.kt", l = {154}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.B f15923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f15924b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Qj.B<T> f15925c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15926d;

        public a(Qj.B<? super T> r1, kotlin.coroutines.Continuation<? super Qj.B.a> r2) {
                r0 = this;
                r0.f15925c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f15924b = r2
                int r2 = r1.f15926d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f15926d = r2
                Qj.B<T> r2 = r1.f15925c
                r0 = 0
                java.lang.Object r1 = r2.emit(r0, r1)
                return r1
        }
    }

    public B(Qj.InterfaceC1833h<? super T> r1, kotlin.jvm.internal.F<java.lang.Throwable> r2) {
            r0 = this;
            r0.<init>()
            r0.f15921a = r1
            r0.f15922b = r2
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(T r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            boolean r0 = r6 instanceof Qj.B.a
            if (r0 == 0) goto L13
            r0 = r6
            Qj.B$a r0 = (Qj.B.a) r0
            int r1 = r0.f15926d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15926d = r1
            goto L18
        L13:
            Qj.B$a r0 = new Qj.B$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f15924b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15926d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            Qj.B r4 = r0.f15923a
            p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L29
            goto L43
        L29:
            r5 = move-exception
            goto L46
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r6)
            Qj.h<T> r6 = r4.f15921a     // Catch: java.lang.Throwable -> L29
            r0.f15923a = r4     // Catch: java.lang.Throwable -> L29
            r0.f15926d = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r6.emit(r5, r0)     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L43
            return r1
        L43:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L46:
            kotlin.jvm.internal.F<java.lang.Throwable> r4 = r4.f15922b
            r4.f62969a = r5
            throw r5
    }
}
