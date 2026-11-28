package O;

/* JADX INFO: renamed from: O.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$3", f = "MouseWheelScrollable.kt", l = {297, 310, 334}, m = "invokeSuspend", v = 1)
public final class C1776t0 extends p150gi.i implements p308oi.p<O.B0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.B f14245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.B f14246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f14249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.C f14250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<I.C1253n<java.lang.Float, I.C1255o>> f14251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.F<O.C1767o0.a> f14252h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f14253j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ O.C1767o0 f14254k;
    public final /* synthetic */ float l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ O.m1 f14255x;

    public C1776t0(kotlin.jvm.internal.C r1, kotlin.jvm.internal.F<I.C1253n<java.lang.Float, I.C1255o>> r2, kotlin.jvm.internal.F<O.C1767o0.a> r3, float r4, O.C1767o0 r5, float r6, O.m1 r7, kotlin.coroutines.Continuation<? super O.C1776t0> r8) {
            r0 = this;
            r0.f14250f = r1
            r0.f14251g = r2
            r0.f14252h = r3
            r0.f14253j = r4
            r0.f14254k = r5
            r0.l = r6
            r0.f14255x = r7
            r1 = 2
            r0.<init>(r1, r8)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
            r9 = this;
            O.t0 r0 = new O.t0
            float r6 = r9.l
            O.m1 r7 = r9.f14255x
            kotlin.jvm.internal.C r1 = r9.f14250f
            kotlin.jvm.internal.F<I.n<java.lang.Float, I.o>> r2 = r9.f14251g
            kotlin.jvm.internal.F<O.o0$a> r3 = r9.f14252h
            float r4 = r9.f14253j
            O.o0 r5 = r9.f14254k
            r8 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0.f14249e = r10
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(O.B0 r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            O.B0 r1 = (O.B0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.t0 r0 = (O.C1776t0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            r18 = this;
            r7 = r18
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r7.f14248d
            kotlin.jvm.internal.F<I.n<java.lang.Float, I.o>> r6 = r7.f14251g
            kotlin.jvm.internal.F<O.o0$a> r1 = r7.f14252h
            kotlin.jvm.internal.C r2 = r7.f14250f
            r3 = 3
            r4 = 2
            r5 = 1
            if (r0 == 0) goto L62
            if (r0 == r5) goto L4c
            if (r0 == r4) goto L37
            if (r0 != r3) goto L2f
            kotlin.jvm.internal.B r0 = r7.f14246b
            kotlin.jvm.internal.B r9 = r7.f14245a
            java.lang.Object r10 = r7.f14249e
            O.B0 r10 = (O.B0) r10
            p020ai.r.b(r19)
            r14 = r9
            r9 = r3
            r3 = r14
            r15 = r0
            r14 = r4
            r17 = r5
            r4 = r6
            r5 = r7
            r0 = r19
            goto L177
        L2f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L37:
            int r0 = r7.f14247c
            kotlin.jvm.internal.B r9 = r7.f14245a
            java.lang.Object r10 = r7.f14249e
            O.B0 r10 = (O.B0) r10
            p020ai.r.b(r19)
            r13 = r1
            r11 = r2
            r14 = r4
            r17 = r5
            r5 = r7
            r15 = r9
            r9 = r3
            goto L155
        L4c:
            kotlin.jvm.internal.B r0 = r7.f14246b
            kotlin.jvm.internal.B r9 = r7.f14245a
            java.lang.Object r10 = r7.f14249e
            O.B0 r10 = (O.B0) r10
            p020ai.r.b(r19)
            r11 = r9
            r9 = r3
            r3 = r11
            r15 = r0
            r14 = r4
            r11 = r5
            r4 = r6
            r0 = r19
            goto L1ab
        L62:
            p020ai.r.b(r19)
            java.lang.Object r0 = r7.f14249e
            O.B0 r0 = (O.B0) r0
            kotlin.jvm.internal.B r9 = new kotlin.jvm.internal.B
            r9.<init>()
            r9.f62965a = r5
            r15 = r9
        L71:
            boolean r9 = r15.f62965a
            if (r9 == 0) goto L1bd
            r9 = 0
            r15.f62965a = r9
            float r10 = r2.f62966a
            T r11 = r6.f62969a
            I.n r11 = (I.C1253n) r11
            z0.C0 r11 = r11.f6803b
            java.lang.Object r11 = r11.getValue()
            java.lang.Number r11 = (java.lang.Number) r11
            float r11 = r11.floatValue()
            float r10 = r10 - r11
            T r11 = r1.f62969a
            O.o0$a r11 = (O.C1767o0.a) r11
            boolean r11 = r11.f14155c
            O.o0 r12 = r7.f14254k
            if (r11 != 0) goto L9f
            float r11 = java.lang.Math.abs(r10)
            float r13 = r7.f14253j
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto La7
        L9f:
            r9 = r3
            r14 = r4
            r11 = r5
            r4 = r6
            r5 = r7
            r7 = r0
            goto L18f
        La7:
            float r10 = java.lang.Math.signum(r10)
            float r10 = r10 * r13
            r12.c(r0, r10)
            T r11 = r6.f62969a
            I.n r11 = (I.C1253n) r11
            z0.C0 r12 = r11.f6803b
            java.lang.Object r12 = r12.getValue()
            java.lang.Number r12 = (java.lang.Number) r12
            float r12 = r12.floatValue()
            float r12 = r12 + r10
            r10 = 30
            r13 = 0
            I.n r10 = Gj.p.e(r11, r12, r13, r10)
            r6.f62969a = r10
            float r11 = r2.f62966a
            z0.C0 r10 = r10.f6803b
            java.lang.Object r10 = r10.getValue()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            float r11 = r11 - r10
            float r10 = java.lang.Math.abs(r11)
            float r11 = r7.l
            float r10 = r10 / r11
            int r10 = p347qi.a.b(r10)
            r11 = 100
            if (r10 <= r11) goto Le8
            r10 = r11
        Le8:
            T r11 = r6.f62969a
            I.n r11 = (I.C1253n) r11
            float r12 = r2.f62966a
            r13 = r9
            O.s0 r9 = new O.s0
            O.m1 r14 = r7.f14255x
            r16 = r12
            O.o0 r12 = r7.f14254k
            r17 = r10
            r10 = 0
            r3 = r13
            r13 = r1
            r1 = r3
            r3 = r11
            r5 = r16
            r11 = r2
            r2 = r17
            r9.<init>(r10, r11, r12, r13, r14, r15)
            r7.f14249e = r0
            r7.f14245a = r15
            r10 = 0
            r7.f14246b = r10
            r7.f14247c = r2
            r7.f14248d = r4
            r12.getClass()
            kotlin.jvm.internal.C r10 = new kotlin.jvm.internal.C
            r10.<init>()
            z0.C0 r14 = r3.f6803b
            java.lang.Object r14 = r14.getValue()
            java.lang.Number r14 = (java.lang.Number) r14
            float r14 = r14.floatValue()
            r10.f62966a = r14
            java.lang.Float r14 = new java.lang.Float
            r14.<init>(r5)
            I.C r5 = I.D.f6597d
            I.R0 r1 = I.C1251m.f(r2, r1, r5, r4)
            r5 = r4
            O.n0 r4 = new O.n0
            r4.<init>(r10, r12, r0, r9)
            r9 = r0
            r0 = r3
            r3 = 1
            r10 = r2
            r17 = 1
            r2 = r1
            r1 = r14
            r14 = r5
            r5 = r7
            r7 = r9
            r9 = 3
            java.lang.Object r0 = I.C1269v0.e(r0, r1, r2, r3, r4, r5)
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            if (r0 != r1) goto L14d
            goto L14f
        L14d:
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L14f:
            if (r0 != r8) goto L153
            goto L1a9
        L153:
            r0 = r10
            r10 = r7
        L155:
            boolean r1 = r15.f62965a
            if (r1 != 0) goto L189
            r1 = 50
            long r3 = (long) r0
            long r1 = r1 - r3
            r5.f14249e = r10
            r5.f14245a = r15
            r5.f14246b = r15
            r5.f14248d = r9
            O.m1 r3 = r5.f14255x
            O.o0 r0 = r5.f14254k
            r7 = r5
            r4 = r6
            r5 = r1
            r2 = r11
            r1 = r13
            java.lang.Object r0 = O.C1767o0.b(r0, r1, r2, r3, r4, r5, r7)
            r5 = r7
            if (r0 != r8) goto L176
            goto L1a9
        L176:
            r3 = r15
        L177:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r15.f62965a = r0
            r15 = r3
            r6 = r4
            r7 = r5
            r3 = r9
            r0 = r10
        L184:
            r4 = r14
            r5 = r17
            goto L71
        L189:
            r7 = r5
            r3 = r9
            r0 = r10
            r2 = r11
            r1 = r13
            goto L184
        L18f:
            r12.c(r7, r10)
            r5.f14249e = r7
            r5.f14245a = r15
            r5.f14246b = r15
            r5.f14248d = r11
            r12 = 50
            O.o0 r0 = r5.f14254k
            O.m1 r3 = r5.f14255x
            r10 = r7
            r7 = r5
            r5 = r12
            java.lang.Object r0 = O.C1767o0.b(r0, r1, r2, r3, r4, r5, r7)
            if (r0 != r8) goto L1aa
        L1a9:
            return r8
        L1aa:
            r3 = r15
        L1ab:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r15.f62965a = r0
            r7 = r18
            r15 = r3
            r6 = r4
            r3 = r9
            r0 = r10
            r5 = r11
            r4 = r14
            goto L71
        L1bd:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
