package T4;

/* JADX INFO: renamed from: T4.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2366p<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1833h f21052a;

    /* JADX INFO: renamed from: T4.p$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.ConflatedEventBus$special$$inlined$mapNotNull$1$2", f = "ConflatedEventBus.kt", l = {225}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f21053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f21054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ T4.C2366p f21055c;

        public a(T4.C2366p r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f21055c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f21053a = r2
                int r2 = r1.f21054b
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f21054b = r2
                T4.p r2 = r1.f21055c
                r0 = 0
                java.lang.Object r1 = r2.emit(r0, r1)
                return r1
        }
    }

    public C2366p(Qj.InterfaceC1833h r1) {
            r0 = this;
            r0.<init>()
            r0.f21052a = r1
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
            r4 = this;
            boolean r0 = r6 instanceof T4.C2366p.a
            if (r0 == 0) goto L13
            r0 = r6
            T4.p$a r0 = (T4.C2366p.a) r0
            int r1 = r0.f21054b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21054b = r1
            goto L18
        L13:
            T4.p$a r0 = new T4.p$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f21053a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f21054b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L45
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            kotlin.Pair r5 = (kotlin.Pair) r5
            java.lang.Object r5 = r5.getSecond()
            if (r5 == 0) goto L45
            r0.f21054b = r3
            Qj.h r4 = r4.f21052a
            java.lang.Object r4 = r4.emit(r5, r0)
            if (r4 != r1) goto L45
            return r1
        L45:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
