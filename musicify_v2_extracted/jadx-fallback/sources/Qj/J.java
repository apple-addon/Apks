package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.D f15976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1833h<T> f15978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15979d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1", f = "Limit.kt", l = {59, 61}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f15980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Qj.J<T> f15981b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15982c;

        public a(Qj.J<? super T> r1, kotlin.coroutines.Continuation<? super Qj.J.a> r2) {
                r0 = this;
                r0.f15981b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f15980a = r2
                int r2 = r1.f15982c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f15982c = r2
                Qj.J<T> r2 = r1.f15981b
                r0 = 0
                java.lang.Object r1 = r2.emit(r0, r1)
                return r1
        }
    }

    public J(kotlin.jvm.internal.D r1, int r2, Qj.InterfaceC1833h<? super T> r3, java.lang.Object r4) {
            r0 = this;
            r0.<init>()
            r0.f15976a = r1
            r0.f15977b = r2
            r0.f15978c = r3
            r0.f15979d = r4
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(T r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r6 = this;
            boolean r0 = r8 instanceof Qj.J.a
            if (r0 == 0) goto L13
            r0 = r8
            Qj.J$a r0 = (Qj.J.a) r0
            int r1 = r0.f15982c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15982c = r1
            goto L18
        L13:
            Qj.J$a r0 = new Qj.J$a
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f15980a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15982c
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r8)
            goto L5d
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            p020ai.r.b(r8)
            goto L4f
        L36:
            p020ai.r.b(r8)
            kotlin.jvm.internal.D r8 = r6.f15976a
            int r2 = r8.f62967a
            int r2 = r2 + r4
            r8.f62967a = r2
            int r8 = r6.f15977b
            Qj.h<T> r5 = r6.f15978c
            if (r2 >= r8) goto L52
            r0.f15982c = r4
            java.lang.Object r6 = r5.emit(r7, r0)
            if (r6 != r1) goto L4f
            goto L5c
        L4f:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L52:
            r0.f15982c = r3
            java.lang.Object r6 = r6.f15979d
            fi.a r6 = p133g1.c.c(r5, r7, r6, r0)
            if (r6 != r1) goto L5d
        L5c:
            return r1
        L5d:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
