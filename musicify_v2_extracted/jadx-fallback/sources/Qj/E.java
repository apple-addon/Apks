package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.D f15950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1833h<T> f15952c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$drop$2$1", f = "Limit.kt", l = {22}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f15953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Qj.E<T> f15954b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15955c;

        public a(Qj.E<? super T> r1, kotlin.coroutines.Continuation<? super Qj.E.a> r2) {
                r0 = this;
                r0.f15954b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f15953a = r2
                int r2 = r1.f15955c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f15955c = r2
                Qj.E<T> r2 = r1.f15954b
                r0 = 0
                java.lang.Object r1 = r2.emit(r0, r1)
                return r1
        }
    }

    public E(kotlin.jvm.internal.D r1, int r2, Qj.InterfaceC1833h<? super T> r3) {
            r0 = this;
            r0.<init>()
            r0.f15950a = r1
            r0.f15951b = r2
            r0.f15952c = r3
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(T r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r5 = this;
            boolean r0 = r7 instanceof Qj.E.a
            if (r0 == 0) goto L13
            r0 = r7
            Qj.E$a r0 = (Qj.E.a) r0
            int r1 = r0.f15955c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15955c = r1
            goto L18
        L13:
            Qj.E$a r0 = new Qj.E$a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f15953a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15955c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r7)
            goto L45
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            p020ai.r.b(r7)
            kotlin.jvm.internal.D r7 = r5.f15950a
            int r2 = r7.f62967a
            int r4 = r5.f15951b
            if (r2 < r4) goto L48
            r0.f15955c = r3
            Qj.h<T> r5 = r5.f15952c
            java.lang.Object r5 = r5.emit(r6, r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L48:
            int r2 = r2 + r3
            r7.f62967a = r2
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
