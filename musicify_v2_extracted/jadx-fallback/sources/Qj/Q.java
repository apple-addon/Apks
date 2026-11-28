package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q implements Qj.InterfaceC1833h<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F f16013b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2", f = "Reduce.kt", l = {132}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Qj.Q f16014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f16015b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f16016c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Qj.Q f16017d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.lang.Object f16018e;

        public a(Qj.Q r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f16017d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f16015b = r2
                int r2 = r1.f16016c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f16016c = r2
                Qj.Q r2 = r1.f16017d
                r0 = 0
                java.lang.Object r1 = r2.emit(r0, r1)
                return r1
        }
    }

    public Q(p308oi.p r1, kotlin.jvm.internal.F r2) {
            r0 = this;
            r0.<init>()
            gi.i r1 = (p150gi.i) r1
            r0.f16012a = r1
            r0.f16013b = r2
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            boolean r0 = r6 instanceof Qj.Q.a
            if (r0 == 0) goto L13
            r0 = r6
            Qj.Q$a r0 = (Qj.Q.a) r0
            int r1 = r0.f16016c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16016c = r1
            goto L18
        L13:
            Qj.Q$a r0 = new Qj.Q$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f16015b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16016c
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r5 = r0.f16018e
            Qj.Q r4 = r0.f16014a
            p020ai.r.b(r6)
            goto L45
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r6)
            r0.f16014a = r4
            r0.f16018e = r5
            r0.f16016c = r3
            gi.i r6 = r4.f16012a
            java.lang.Object r6 = r6.invoke(r5, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L50
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L50:
            kotlin.jvm.internal.F r6 = r4.f16013b
            r6.f62969a = r5
            Rj.a r5 = new Rj.a
            r5.<init>(r4)
            throw r5
    }
}
