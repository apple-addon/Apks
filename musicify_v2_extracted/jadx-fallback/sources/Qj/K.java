package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K implements Qj.InterfaceC1832g<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g f15983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f15984b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1", f = "Limit.kt", l = {120}, m = "collect")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f15985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Qj.K f15987c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Qj.L f15988d;

        public a(Qj.K r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f15987c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f15985a = r2
                int r2 = r1.f15986b
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f15986b = r2
                Qj.K r2 = r1.f15987c
                r0 = 0
                java.lang.Object r1 = r2.collect(r0, r1)
                return r1
        }
    }

    public K(Qj.InterfaceC1832g r1, p308oi.p r2) {
            r0 = this;
            r0.<init>()
            r0.f15983a = r1
            gi.i r2 = (p150gi.i) r2
            r0.f15984b = r2
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Object> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            boolean r0 = r6 instanceof Qj.K.a
            if (r0 == 0) goto L13
            r0 = r6
            Qj.K$a r0 = (Qj.K.a) r0
            int r1 = r0.f15986b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15986b = r1
            goto L18
        L13:
            Qj.K$a r0 = new Qj.K$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f15985a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15986b
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            Qj.L r4 = r0.f15988d
            p020ai.r.b(r6)     // Catch: Rj.C2043a -> L29
            goto L57
        L29:
            r5 = move-exception
            goto L4c
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r6)
            Qj.g r6 = r4.f15983a
            Qj.L r2 = new Qj.L
            gi.i r4 = r4.f15984b
            r2.<init>(r5, r4)
            r0.f15988d = r2     // Catch: Rj.C2043a -> L4a
            r0.f15986b = r3     // Catch: Rj.C2043a -> L4a
            java.lang.Object r4 = r6.collect(r2, r0)     // Catch: Rj.C2043a -> L4a
            if (r4 != r1) goto L57
            return r1
        L4a:
            r5 = move-exception
            r4 = r2
        L4c:
            java.lang.Object r6 = r5.f18461a
            if (r6 != r4) goto L5a
            ei.e r4 = r0.getContext()
            Nj.C1727u0.i(r4)
        L57:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L5a:
            throw r5
    }
}
