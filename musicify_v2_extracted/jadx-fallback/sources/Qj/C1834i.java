package Qj;

/* JADX INFO: renamed from: Qj.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1834i implements Qj.InterfaceC1832g<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object[] f16117a;

    /* JADX INFO: renamed from: Qj.i$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1", f = "Builders.kt", l = {110}, m = "collect")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f16118a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f16119b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Qj.C1834i f16120c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Qj.C1834i f16121d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Qj.InterfaceC1833h f16122e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f16123f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f16124g;

        public a(Qj.C1834i r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                r0.f16120c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f16118a = r2
                int r2 = r1.f16119b
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f16119b = r2
                Qj.i r2 = r1.f16120c
                r0 = 0
                java.lang.Object r1 = r2.collect(r0, r1)
                return r1
        }
    }

    public C1834i(java.lang.Object[] r1) {
            r0 = this;
            r0.<init>()
            r0.f16117a = r1
            return
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.Object> r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r6 = this;
            boolean r0 = r8 instanceof Qj.C1834i.a
            if (r0 == 0) goto L13
            r0 = r8
            Qj.i$a r0 = (Qj.C1834i.a) r0
            int r1 = r0.f16119b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16119b = r1
            goto L18
        L13:
            Qj.i$a r0 = new Qj.i$a
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f16118a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16119b
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            int r6 = r0.f16124g
            int r7 = r0.f16123f
            Qj.h r2 = r0.f16122e
            Qj.i r4 = r0.f16121d
            p020ai.r.b(r8)
            r8 = r2
            goto L5c
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            p020ai.r.b(r8)
            java.lang.Object[] r8 = r6.f16117a
            int r8 = r8.length
            r2 = 0
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
        L43:
            if (r2 >= r6) goto L60
            java.lang.Object[] r4 = r7.f16117a
            r4 = r4[r2]
            r0.f16121d = r7
            r0.f16122e = r8
            r0.f16123f = r2
            r0.f16124g = r6
            r0.f16119b = r3
            java.lang.Object r4 = r8.emit(r4, r0)
            if (r4 != r1) goto L5a
            return r1
        L5a:
            r4 = r7
            r7 = r2
        L5c:
            int r2 = r7 + 1
            r7 = r4
            goto L43
        L60:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
