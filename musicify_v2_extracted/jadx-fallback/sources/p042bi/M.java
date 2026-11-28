package p042bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlin.collections.SlidingWindowKt$windowedIterator$1", f = "SlidingWindow.kt", l = {34, 40, 49, 55, 58}, m = "invokeSuspend")
public final class M extends p150gi.h implements p308oi.p<Fj.k<? super java.util.List<java.lang.Object>>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f36227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.Iterator f36228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f36231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f36232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f36233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ java.util.Iterator<java.lang.Object> f36234h;

    public M(int r1, int r2, java.util.Iterator r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f36232f = r1
            r0.f36233g = r2
            r0.f36234h = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            bi.M r0 = new bi.M
            java.util.Iterator<java.lang.Object> r1 = r3.f36234h
            int r2 = r3.f36232f
            int r3 = r3.f36233g
            r0.<init>(r2, r3, r1, r5)
            r0.f36231e = r4
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Fj.k<? super java.util.List<java.lang.Object>> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Fj.k r1 = (Fj.k) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            bi.M r0 = (p042bi.M) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            r17 = this;
            r0 = r17
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f36230d
            r3 = 1
            r4 = 5
            r5 = 4
            r6 = 3
            r7 = 2
            int r8 = r0.f36233g
            int r9 = r0.f36232f
            r10 = 0
            if (r2 == 0) goto L5a
            if (r2 == r3) goto L48
            if (r2 == r7) goto L43
            if (r2 == r6) goto L32
            if (r2 == r5) goto L25
            if (r2 != r4) goto L1d
            goto L43
        L1d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L25:
            java.lang.Object r2 = r0.f36227a
            bi.K r2 = (p042bi.K) r2
            java.lang.Object r3 = r0.f36231e
            Fj.k r3 = (Fj.k) r3
            p020ai.r.b(r18)
            goto L154
        L32:
            java.util.Iterator r2 = r0.f36228b
            java.lang.Object r7 = r0.f36227a
            bi.K r7 = (p042bi.K) r7
            java.lang.Object r11 = r0.f36231e
            Fj.k r11 = (Fj.k) r11
            p020ai.r.b(r18)
            r16 = r3
            goto L12e
        L43:
            p020ai.r.b(r18)
            goto L16d
        L48:
            int r2 = r0.f36229c
            java.util.Iterator r4 = r0.f36228b
            java.lang.Object r5 = r0.f36227a
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            java.lang.Object r5 = r0.f36231e
            Fj.k r5 = (Fj.k) r5
            p020ai.r.b(r18)
            r6 = r5
        L58:
            r14 = r2
            goto La1
        L5a:
            p020ai.r.b(r18)
            java.lang.Object r2 = r0.f36231e
            Fj.k r2 = (Fj.k) r2
            r11 = 1024(0x400, float:1.435E-42)
            if (r9 <= r11) goto L66
            goto L67
        L66:
            r11 = r9
        L67:
            int r12 = r8 - r9
            java.util.Iterator<java.lang.Object> r13 = r0.f36234h
            r14 = 0
            if (r12 < 0) goto Lbe
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r11)
            r6 = r2
            r5 = r4
            r2 = r12
            r4 = r13
        L77:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto La8
            java.lang.Object r8 = r4.next()
            if (r14 <= 0) goto L86
            int r14 = r14 + (-1)
            goto L77
        L86:
            r5.add(r8)
            int r8 = r5.size()
            if (r8 != r9) goto L77
            r0.f36231e = r6
            r0.f36227a = r5
            r0.f36228b = r4
            r0.f36229c = r2
            r0.f36230d = r3
            fi.a r5 = r6.a(r5, r0)
            if (r5 != r1) goto L58
            goto L16c
        La1:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r9)
            r2 = r14
            goto L77
        La8:
            boolean r2 = r5.isEmpty()
            if (r2 != 0) goto L16d
            r0.f36231e = r10
            r0.f36227a = r10
            r0.f36228b = r10
            r0.f36230d = r7
            fi.a r0 = r6.a(r5, r0)
            if (r0 != r1) goto L16d
            goto L16c
        Lbe:
            bi.K r7 = new bi.K
            java.lang.Object[] r11 = new java.lang.Object[r11]
            r7.<init>(r14, r11)
            r11 = r2
            r2 = r13
        Lc7:
            boolean r12 = r2.hasNext()
            if (r12 == 0) goto L13a
            java.lang.Object r12 = r2.next()
            int r13 = r7.d()
            int r14 = r7.f36221b
            if (r13 == r14) goto L132
            int r13 = r7.f36222c
            int r15 = r7.f36223d
            int r13 = r13 + r15
            int r13 = r13 % r14
            r16 = r3
            java.lang.Object[] r3 = r7.f36220a
            r3[r13] = r12
            int r15 = r15 + 1
            r7.f36223d = r15
            int r12 = r7.d()
            if (r12 != r14) goto L117
            int r12 = r7.f36223d
            if (r12 >= r9) goto L11a
            int r12 = r14 >> 1
            int r14 = r14 + r12
            int r14 = r14 + 1
            if (r14 <= r9) goto Lfb
            r14 = r9
        Lfb:
            int r12 = r7.f36222c
            if (r12 != 0) goto L109
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r14)
            java.lang.String r12 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r3, r12)
            goto L10f
        L109:
            java.lang.Object[] r3 = new java.lang.Object[r14]
            java.lang.Object[] r3 = r7.toArray(r3)
        L10f:
            bi.K r12 = new bi.K
            int r7 = r7.f36223d
            r12.<init>(r7, r3)
            r7 = r12
        L117:
            r3 = r16
            goto Lc7
        L11a:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r7)
            r0.f36231e = r11
            r0.f36227a = r7
            r0.f36228b = r2
            r0.f36230d = r6
            fi.a r3 = r11.a(r3, r0)
            if (r3 != r1) goto L12e
            goto L16c
        L12e:
            r7.e(r8)
            goto L117
        L132:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "ring buffer is full"
            r0.<init>(r1)
            throw r0
        L13a:
            r2 = r7
            r3 = r11
        L13c:
            int r6 = r2.f36223d
            if (r6 <= r8) goto L158
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r2)
            r0.f36231e = r3
            r0.f36227a = r2
            r0.f36228b = r10
            r0.f36230d = r5
            fi.a r6 = r3.a(r6, r0)
            if (r6 != r1) goto L154
            goto L16c
        L154:
            r2.e(r8)
            goto L13c
        L158:
            boolean r5 = r2.isEmpty()
            if (r5 != 0) goto L16d
            r0.f36231e = r10
            r0.f36227a = r10
            r0.f36228b = r10
            r0.f36230d = r4
            fi.a r0 = r3.a(r2, r0)
            if (r0 != r1) goto L16d
        L16c:
            return r1
        L16d:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
