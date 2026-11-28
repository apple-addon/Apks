package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I implements Qj.InterfaceC1832g<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g f15970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15971b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$take$$inlined$unsafeFlow$1", f = "Limit.kt", l = {112}, m = "collect")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f15972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Qj.I f15974c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.Object f15975d;

        public a(Qj.I r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f15974c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f15972a = r2
                int r2 = r1.f15973b
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f15973b = r2
                Qj.I r2 = r1.f15974c
                r0 = 0
                java.lang.Object r1 = r2.collect(r0, r1)
                return r1
        }
    }

    public I(Qj.InterfaceC1832g r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f15970a = r1
            r0.f15971b = r2
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Object> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r6 = this;
            boolean r0 = r8 instanceof Qj.I.a
            if (r0 == 0) goto L13
            r0 = r8
            Qj.I$a r0 = (Qj.I.a) r0
            int r1 = r0.f15973b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15973b = r1
            goto L18
        L13:
            Qj.I$a r0 = new Qj.I$a
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f15972a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15973b
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r6 = r0.f15975d
            p020ai.r.b(r8)     // Catch: Rj.C2043a -> L29
            goto L5a
        L29:
            r7 = move-exception
            goto L56
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            p020ai.r.b(r8)
            java.lang.Object r8 = new java.lang.Object
            r8.<init>()
            kotlin.jvm.internal.D r2 = new kotlin.jvm.internal.D
            r2.<init>()
            Qj.g r4 = r6.f15970a     // Catch: Rj.C2043a -> L54
            Qj.J r5 = new Qj.J     // Catch: Rj.C2043a -> L54
            int r6 = r6.f15971b     // Catch: Rj.C2043a -> L54
            r5.<init>(r2, r6, r7, r8)     // Catch: Rj.C2043a -> L54
            r0.f15975d = r8     // Catch: Rj.C2043a -> L54
            r0.f15973b = r3     // Catch: Rj.C2043a -> L54
            java.lang.Object r6 = r4.collect(r5, r0)     // Catch: Rj.C2043a -> L54
            if (r6 != r1) goto L5a
            return r1
        L54:
            r7 = move-exception
            r6 = r8
        L56:
            java.lang.Object r8 = r7.f18461a
            if (r8 != r6) goto L5d
        L5a:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L5d:
            throw r7
    }
}
