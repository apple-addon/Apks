package P;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1", f = "SnapFlingBehavior.kt", l = {134, 150}, m = "invokeSuspend", v = 1)
public final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super P.a<java.lang.Float, I.C1255o>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.C f15208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ P.i f15210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f15211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Float, kotlin.Unit> f15212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ O.i1.a f15213f;

    public f(P.i r1, float r2, p308oi.l r3, O.i1.a r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f15210c = r1
            r0.f15211d = r2
            r0.f15212e = r3
            r0.f15213f = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            P.f r0 = new P.f
            P.i r1 = r6.f15210c
            float r2 = r6.f15211d
            oi.l<java.lang.Float, kotlin.Unit> r3 = r6.f15212e
            O.i1$a r4 = r6.f15213f
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super P.a<java.lang.Float, I.C1255o>> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            P.f r0 = (P.f) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            r23 = this;
            r5 = r23
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r5.f15209b
            r6 = 0
            r1 = 1
            r8 = 0
            r9 = 2
            oi.l<java.lang.Float, kotlin.Unit> r10 = r5.f15212e
            P.i r11 = r5.f15210c
            if (r0 == 0) goto L2c
            if (r0 == r1) goto L20
            if (r0 != r9) goto L18
            p020ai.r.b(r24)
            return r24
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            kotlin.jvm.internal.C r0 = r5.f15208a
            p020ai.r.b(r24)
            r16 = r8
            r8 = r0
            r0 = r24
            goto Lfe
        L2c:
            p020ai.r.b(r24)
            I.y<java.lang.Float> r0 = r11.f15221b
            float r2 = r5.f15211d
            float r0 = R6.b.e(r0, r8, r2)
            P.c r3 = r11.f15220a
            java.lang.Object r4 = r3.f15198a
            X.d r4 = (X.C2677d) r4
            int r12 = r4.p()
            z0.C0 r13 = r4.f25246p
            java.lang.Object r13 = r13.getValue()
            X.J r13 = (X.J) r13
            int r13 = r13.f25181c
            int r13 = r13 + r12
            if (r13 != 0) goto L55
            r19 = r2
            r0 = r8
            r16 = r0
            goto Lc0
        L55:
            int r12 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r12 >= 0) goto L5d
            int r12 = r4.f25236e
            int r12 = r12 + r1
            goto L5f
        L5d:
            int r12 = r4.f25236e
        L5f:
            float r14 = (float) r13
            float r0 = r0 / r14
            int r0 = (int) r0
            int r0 = r0 + r12
            int r14 = r4.o()
            int r0 = p425ui.j.h(r0, r6, r14)
            r4.p()
            z0.C0 r14 = r4.f25246p
            java.lang.Object r14 = r14.getValue()
            X.J r14 = (X.J) r14
            int r14 = r14.f25181c
            java.lang.Object r3 = r3.f15200c
            X.O r3 = (X.O) r3
            long r14 = (long) r12
            int r3 = r3.f25208a
            r16 = r8
            long r8 = (long) r3
            long r17 = r14 - r8
            r19 = 0
            int r3 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r3 >= 0) goto L91
            r21 = r19
            r19 = r2
            r1 = r21
            goto L95
        L91:
            r19 = r2
            r1 = r17
        L95:
            int r1 = (int) r1
            long r14 = r14 + r8
            r8 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r2 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r2 <= 0) goto L9f
            r14 = r8
        L9f:
            int r2 = (int) r14
            int r0 = p425ui.j.h(r0, r1, r2)
            int r1 = r4.o()
            int r0 = p425ui.j.h(r0, r6, r1)
            int r0 = r0 - r12
            int r0 = r0 * r13
            int r0 = java.lang.Math.abs(r0)
            int r0 = r0 - r13
            if (r0 >= 0) goto Lb6
            r0 = r6
        Lb6:
            if (r0 != 0) goto Lba
            float r0 = (float) r0
            goto Lc0
        Lba:
            float r0 = (float) r0
            float r1 = java.lang.Math.signum(r19)
            float r0 = r0 * r1
        Lc0:
            boolean r1 = java.lang.Float.isNaN(r0)
            if (r1 == 0) goto Lcb
            java.lang.String r1 = "calculateApproachOffset returned NaN. Please use a valid value."
            R.d.c(r1)
        Lcb:
            kotlin.jvm.internal.C r8 = new kotlin.jvm.internal.C
            r8.<init>()
            float r0 = java.lang.Math.abs(r0)
            float r1 = java.lang.Math.signum(r19)
            float r1 = r1 * r0
            r8.f62966a = r1
            java.lang.Float r0 = new java.lang.Float
            r0.<init>(r1)
            r10.invoke(r0)
            float r2 = r8.f62966a
            K.a r4 = new K.a
            r0 = 1
            r4.<init>(r8, r0, r10)
            r5.f15208a = r8
            r3 = 1
            r5.f15209b = r3
            O.i1$a r1 = r5.f15213f
            float r3 = r5.f15211d
            P.i r0 = r5.f15210c
            java.lang.Object r0 = P.i.c(r0, r1, r2, r3, r4, r5)
            if (r0 != r7) goto Lfe
            goto L24e
        Lfe:
            I.n r0 = (I.C1253n) r0
            P.c r1 = r11.f15220a
            java.lang.Object r2 = r0.d()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            java.lang.Object r3 = r1.f15198a
            X.d r3 = (X.C2677d) r3
            X.B r4 = r3.n()
            P.o r4 = r4.l()
            X.B r9 = r3.n()
            java.util.List r9 = r9.i()
            r12 = r9
            java.util.Collection r12 = (java.util.Collection) r12
            int r12 = r12.size()
            r15 = r6
            r17 = -8388608(0xffffffffff800000, float:-Infinity)
            r18 = 2139095040(0x7f800000, float:Infinity)
        L12c:
            if (r15 >= r12) goto L178
            java.lang.Object r19 = r9.get(r15)
            X.m r19 = (X.InterfaceC2686m) r19
            X.B r20 = r3.n()
            com.apple.android.music.library3.N0.g(r20)
            X.B r20 = r3.n()
            r20.d()
            X.B r20 = r3.n()
            r20.f()
            X.B r20 = r3.n()
            r20.h()
            r24 = 2139095040(0x7f800000, float:Infinity)
            int r13 = r19.a()
            r3.o()
            r4.getClass()
            r19 = -8388608(0xffffffffff800000, float:-Infinity)
            float r14 = (float) r6
            float r13 = (float) r13
            float r13 = r13 - r14
            int r14 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r14 > 0) goto L16b
            int r14 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            if (r14 <= 0) goto L16b
            r17 = r13
        L16b:
            int r14 = (r13 > r16 ? 1 : (r13 == r16 ? 0 : -1))
            if (r14 < 0) goto L175
            int r14 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            if (r14 >= 0) goto L175
            r18 = r13
        L175:
            int r15 = r15 + 1
            goto L12c
        L178:
            r24 = 2139095040(0x7f800000, float:Infinity)
            r19 = -8388608(0xffffffffff800000, float:-Infinity)
            int r4 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r4 != 0) goto L182
            r17 = r18
        L182:
            int r4 = (r18 > r24 ? 1 : (r18 == r24 ? 0 : -1))
            if (r4 != 0) goto L188
            r18 = r17
        L188:
            boolean r4 = r3.d()
            if (r4 != 0) goto L19b
            boolean r4 = Gj.f.l(r3, r2)
            if (r4 == 0) goto L199
            r17 = r16
            r18 = r17
            goto L19b
        L199:
            r18 = r16
        L19b:
            boolean r4 = r3.c()
            if (r4 != 0) goto L1ab
            boolean r3 = Gj.f.l(r3, r2)
            r17 = r16
            if (r3 != 0) goto L1ab
            r18 = r17
        L1ab:
            java.lang.Float r3 = java.lang.Float.valueOf(r17)
            java.lang.Float r4 = java.lang.Float.valueOf(r18)
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r3, r4)
            java.lang.Object r3 = r6.component1()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            java.lang.Object r4 = r6.component2()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.Float r6 = java.lang.Float.valueOf(r3)
            java.lang.Float r9 = java.lang.Float.valueOf(r4)
            java.lang.Object r1 = r1.f15199b
            X.r r1 = (X.r) r1
            java.lang.Object r1 = r1.invoke(r2, r6, r9)
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            int r2 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r2 != 0) goto L1eb
            goto L213
        L1eb:
            int r2 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r2 != 0) goto L1f0
            goto L213
        L1f0:
            int r2 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r2 != 0) goto L1f5
            goto L213
        L1f5:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "Final Snapping Offset Should Be one of "
            r2.<init>(r6)
            r2.append(r3)
            java.lang.String r3 = ", "
            r2.append(r3)
            r2.append(r4)
            java.lang.String r3 = " or 0.0"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            R.d.c(r2)
        L213:
            int r2 = (r1 > r24 ? 1 : (r1 == r24 ? 0 : -1))
            if (r2 != 0) goto L218
            goto L21c
        L218:
            int r2 = (r1 > r19 ? 1 : (r1 == r19 ? 0 : -1))
            if (r2 != 0) goto L21e
        L21c:
            r1 = r16
        L21e:
            boolean r2 = java.lang.Float.isNaN(r1)
            if (r2 == 0) goto L229
            java.lang.String r2 = "calculateSnapOffset returned NaN. Please use a valid value."
            R.d.c(r2)
        L229:
            r8.f62966a = r1
            r2 = 30
            r3 = r16
            I.n r3 = Gj.p.e(r0, r3, r3, r2)
            I.l0 r4 = r11.f15222c
            P.e r0 = new P.e
            r2 = 0
            r0.<init>(r8, r2, r10)
            r2 = 0
            r5.f15208a = r2
            r2 = 2
            r5.f15209b = r2
            r2 = r0
            O.i1$a r0 = r5.f15213f
            r5 = r2
            r2 = r1
            r6 = r23
            java.lang.Object r0 = P.n.b(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r7) goto L24f
        L24e:
            return r7
        L24f:
            return r0
    }
}
