package p192j0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends p291o1.AbstractC5575m implements p291o1.D0, T0.InterfaceC2342j, T0.E {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p308oi.a<kotlin.Unit> f59970Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f59971T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final p173i1.O f59972U;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements androidx.compose.ui.input.pointer.PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p192j0.c f59973a;

        /* JADX INFO: renamed from: j0.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1$1", f = "StylusHandwriting.kt", l = {116, 144, 182}, m = "invokeSuspend", v = 1)
        public static final class C0713a extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public p173i1.x f59974a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public p173i1.EnumC5059p f59975b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f59976c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f59977d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ p192j0.c f59978e;

            public C0713a(p192j0.c r1, kotlin.coroutines.Continuation<? super j0.c.a.C0713a> r2) {
                    r0 = this;
                    r0.f59978e = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    j0.c$a$a r0 = new j0.c$a$a
                    j0.c r1 = r1.f59978e
                    r0.<init>(r1, r3)
                    r0.f59977d = r2
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    i1.c r1 = (p173i1.InterfaceC5046c) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    j0.c$a$a r0 = (j0.c.a.C0713a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r19) {
                    r18 = this;
                    r0 = r18
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f59976c
                    r3 = 1
                    j0.c r4 = r0.f59978e
                    r5 = 3
                    r6 = 2
                    r7 = 0
                    if (r2 == 0) goto L43
                    if (r2 == r3) goto L39
                    if (r2 == r6) goto L2a
                    if (r2 != r5) goto L22
                    i1.x r2 = r0.f59974a
                    java.lang.Object r3 = r0.f59977d
                    i1.c r3 = (p173i1.InterfaceC5046c) r3
                    p020ai.r.b(r19)
                    r4 = r19
                    r14 = 0
                    goto L238
                L22:
                    java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                    java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                    r0.<init>(r1)
                    throw r0
                L2a:
                    i1.p r2 = r0.f59975b
                    i1.x r9 = r0.f59974a
                    java.lang.Object r10 = r0.f59977d
                    i1.c r10 = (p173i1.InterfaceC5046c) r10
                    p020ai.r.b(r19)
                    r8 = r19
                    goto Lc7
                L39:
                    java.lang.Object r2 = r0.f59977d
                    i1.c r2 = (p173i1.InterfaceC5046c) r2
                    p020ai.r.b(r19)
                    r9 = r19
                    goto L58
                L43:
                    p020ai.r.b(r19)
                    java.lang.Object r2 = r0.f59977d
                    i1.c r2 = (p173i1.InterfaceC5046c) r2
                    i1.p r9 = p173i1.EnumC5059p.Initial
                    r0.f59977d = r2
                    r0.f59976c = r3
                    java.lang.Object r9 = O.n1.b(r2, r3, r9, r0)
                    if (r9 != r1) goto L58
                    goto L237
                L58:
                    i1.x r9 = (p173i1.x) r9
                    int r10 = r9.f59539i
                    if (r10 != r5) goto L5f
                    goto L62
                L5f:
                    r11 = 4
                    if (r10 != r11) goto L27f
                L62:
                    long r10 = r9.f59533c
                    r12 = 32
                    long r13 = r10 >> r12
                    int r13 = (int) r13
                    float r14 = java.lang.Float.intBitsToFloat(r13)
                    r15 = 0
                    int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
                    if (r14 < 0) goto La4
                    float r13 = java.lang.Float.intBitsToFloat(r13)
                    long r16 = r2.a()
                    r19 = r9
                    long r8 = r16 >> r12
                    int r8 = (int) r8
                    float r8 = (float) r8
                    int r8 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
                    if (r8 >= 0) goto La6
                    r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
                    long r10 = r10 & r8
                    int r10 = (int) r10
                    float r11 = java.lang.Float.intBitsToFloat(r10)
                    int r11 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
                    if (r11 < 0) goto La6
                    float r10 = java.lang.Float.intBitsToFloat(r10)
                    long r11 = r2.a()
                    long r8 = r8 & r11
                    int r8 = (int) r8
                    float r8 = (float) r8
                    int r8 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
                    if (r8 >= 0) goto La6
                    r8 = r3
                    goto La7
                La4:
                    r19 = r9
                La6:
                    r8 = r7
                La7:
                    boolean r9 = r4.f59971T
                    if (r9 != 0) goto Lb1
                    if (r8 == 0) goto Lae
                    goto Lb1
                Lae:
                    i1.p r8 = p173i1.EnumC5059p.Main
                    goto Lb3
                Lb1:
                    i1.p r8 = p173i1.EnumC5059p.Initial
                Lb3:
                    r9 = r19
                    r10 = r2
                    r2 = r8
                Lb7:
                    r0.f59977d = r10
                    r0.f59974a = r9
                    r0.f59975b = r2
                    r0.f59976c = r6
                    java.lang.Object r8 = r10.H1(r2, r0)
                    if (r8 != r1) goto Lc7
                    goto L237
                Lc7:
                    i1.o r8 = (p173i1.C5058o) r8
                    java.lang.Object r11 = r8.f59518a
                    r12 = r11
                    java.util.Collection r12 = (java.util.Collection) r12
                    int r12 = r12.size()
                    r13 = r7
                Ld3:
                    if (r13 >= r12) goto Lfb
                    java.lang.Object r15 = r11.get(r13)
                    r14 = r15
                    i1.x r14 = (p173i1.x) r14
                    boolean r16 = r14.b()
                    r17 = r4
                    if (r16 != 0) goto Lf3
                    long r3 = r9.f59531a
                    long r5 = r14.f59531a
                    boolean r3 = p173i1.w.a(r5, r3)
                    if (r3 == 0) goto Lf3
                    boolean r3 = r14.f59534d
                    if (r3 == 0) goto Lf3
                    goto Lfe
                Lf3:
                    int r13 = r13 + 1
                    r4 = r17
                    r3 = 1
                    r5 = 3
                    r6 = 2
                    goto Ld3
                Lfb:
                    r17 = r4
                    r15 = 0
                Lfe:
                    i1.x r15 = (p173i1.x) r15
                    if (r15 != 0) goto L103
                    goto L11a
                L103:
                    long r3 = r9.f59532b
                    long r5 = r15.f59532b
                    long r5 = r5 - r3
                    p1.p1 r3 = r10.getViewConfiguration()
                    long r3 = r3.b()
                    int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                    if (r3 < 0) goto L115
                    goto L11a
                L115:
                    int r3 = r8.f59520c
                    r4 = 2
                    if (r3 != r4) goto L11c
                L11a:
                    r15 = 0
                    goto L134
                L11c:
                    long r5 = r15.f59533c
                    long r11 = r9.f59533c
                    long r5 = U0.c.e(r5, r11)
                    float r3 = U0.c.c(r5)
                    p1.p1 r5 = r10.getViewConfiguration()
                    float r5 = r5.d()
                    int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                    if (r3 <= 0) goto L278
                L134:
                    if (r15 != 0) goto L139
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
                L139:
                    r3 = r17
                    boolean r2 = r3.f59971T
                    if (r2 != 0) goto L21b
                    O0.i$c r2 = r3.f14367a
                    r4 = 0
                L142:
                    r5 = 7
                    r6 = 16
                    if (r2 == 0) goto L18f
                    boolean r8 = r2 instanceof T0.J
                    if (r8 == 0) goto L152
                    T0.J r2 = (T0.J) r2
                    r2.v(r5)
                    goto L21b
                L152:
                    int r5 = r2.f14369c
                    r5 = r5 & 1024(0x400, float:1.435E-42)
                    if (r5 == 0) goto L18a
                    boolean r5 = r2 instanceof p291o1.AbstractC5575m
                    if (r5 == 0) goto L18a
                    r5 = r2
                    o1.m r5 = (p291o1.AbstractC5575m) r5
                    O0.i$c r5 = r5.f66782M
                    r8 = r7
                L162:
                    if (r5 == 0) goto L186
                    int r11 = r5.f14369c
                    r11 = r11 & 1024(0x400, float:1.435E-42)
                    if (r11 == 0) goto L183
                    int r8 = r8 + 1
                    r11 = 1
                    if (r8 != r11) goto L171
                    r2 = r5
                    goto L183
                L171:
                    if (r4 != 0) goto L17a
                    B0.c r4 = new B0.c
                    O0.i$c[] r11 = new O0.i.c[r6]
                    r4.<init>(r7, r11)
                L17a:
                    if (r2 == 0) goto L180
                    r4.e(r2)
                    r2 = 0
                L180:
                    r4.e(r5)
                L183:
                    O0.i$c r5 = r5.f14372f
                    goto L162
                L186:
                    r11 = 1
                    if (r8 != r11) goto L18a
                    goto L142
                L18a:
                    O0.i$c r2 = p291o1.C5571k.b(r4)
                    goto L142
                L18f:
                    O0.i$c r2 = r3.f14367a
                    boolean r2 = r2.f14366H
                    if (r2 != 0) goto L19a
                    java.lang.String r2 = "visitChildren called on an unattached node"
                    p234l1.a.b(r2)
                L19a:
                    B0.c r2 = new B0.c
                    O0.i$c[] r4 = new O0.i.c[r6]
                    r2.<init>(r7, r4)
                    O0.i$c r4 = r3.f14367a
                    O0.i$c r8 = r4.f14372f
                    if (r8 != 0) goto L1ab
                    p291o1.C5571k.a(r2, r4)
                    goto L1ae
                L1ab:
                    r2.e(r8)
                L1ae:
                    int r4 = r2.f757c
                    if (r4 == 0) goto L21b
                    int r4 = r4 + (-1)
                    java.lang.Object r4 = r2.t(r4)
                    O0.i$c r4 = (O0.i.c) r4
                    int r8 = r4.f14370d
                    r8 = r8 & 1024(0x400, float:1.435E-42)
                    if (r8 != 0) goto L1c4
                    p291o1.C5571k.a(r2, r4)
                    goto L1ae
                L1c4:
                    if (r4 == 0) goto L1ae
                    int r8 = r4.f14369c
                    r8 = r8 & 1024(0x400, float:1.435E-42)
                    if (r8 == 0) goto L217
                    r8 = 0
                L1cd:
                    if (r4 == 0) goto L1ae
                    boolean r11 = r4 instanceof T0.J
                    if (r11 == 0) goto L1d9
                    T0.J r4 = (T0.J) r4
                    r4.v(r5)
                    goto L21b
                L1d9:
                    int r11 = r4.f14369c
                    r11 = r11 & 1024(0x400, float:1.435E-42)
                    if (r11 == 0) goto L211
                    boolean r11 = r4 instanceof p291o1.AbstractC5575m
                    if (r11 == 0) goto L211
                    r11 = r4
                    o1.m r11 = (p291o1.AbstractC5575m) r11
                    O0.i$c r11 = r11.f66782M
                    r12 = r7
                L1e9:
                    if (r11 == 0) goto L20d
                    int r13 = r11.f14369c
                    r13 = r13 & 1024(0x400, float:1.435E-42)
                    if (r13 == 0) goto L20a
                    int r12 = r12 + 1
                    r13 = 1
                    if (r12 != r13) goto L1f8
                    r4 = r11
                    goto L20a
                L1f8:
                    if (r8 != 0) goto L201
                    B0.c r8 = new B0.c
                    O0.i$c[] r13 = new O0.i.c[r6]
                    r8.<init>(r7, r13)
                L201:
                    if (r4 == 0) goto L207
                    r8.e(r4)
                    r4 = 0
                L207:
                    r8.e(r11)
                L20a:
                    O0.i$c r11 = r11.f14372f
                    goto L1e9
                L20d:
                    r11 = 1
                    if (r12 != r11) goto L212
                    goto L1cd
                L211:
                    r11 = 1
                L212:
                    O0.i$c r4 = p291o1.C5571k.b(r8)
                    goto L1cd
                L217:
                    r11 = 1
                    O0.i$c r4 = r4.f14372f
                    goto L1c4
                L21b:
                    oi.a<kotlin.Unit> r2 = r3.f59970Q
                    r2.invoke()
                    r15.a()
                    r2 = r9
                    r3 = r10
                L225:
                    i1.p r4 = p173i1.EnumC5059p.Initial
                    r0.f59977d = r3
                    r0.f59974a = r2
                    r14 = 0
                    r0.f59975b = r14
                    r5 = 3
                    r0.f59976c = r5
                    java.lang.Object r4 = r3.H1(r4, r0)
                    if (r4 != r1) goto L238
                L237:
                    return r1
                L238:
                    i1.o r4 = (p173i1.C5058o) r4
                    java.lang.Object r4 = r4.f59518a
                    r6 = r4
                    java.util.Collection r6 = (java.util.Collection) r6
                    int r6 = r6.size()
                    r8 = r7
                L244:
                    if (r8 >= r6) goto L26c
                    java.lang.Object r9 = r4.get(r8)
                    r10 = r9
                    i1.x r10 = (p173i1.x) r10
                    boolean r11 = r10.b()
                    if (r11 != 0) goto L264
                    long r11 = r2.f59531a
                    r19 = r6
                    long r5 = r10.f59531a
                    boolean r5 = p173i1.w.a(r5, r11)
                    if (r5 == 0) goto L266
                    boolean r5 = r10.f59534d
                    if (r5 == 0) goto L266
                    goto L26d
                L264:
                    r19 = r6
                L266:
                    int r8 = r8 + 1
                    r6 = r19
                    r5 = 3
                    goto L244
                L26c:
                    r9 = r14
                L26d:
                    i1.x r9 = (p173i1.x) r9
                    if (r9 != 0) goto L274
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
                L274:
                    r9.a()
                    goto L225
                L278:
                    r6 = r4
                    r4 = r17
                    r3 = 1
                    r5 = 3
                    goto Lb7
                L27f:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(p192j0.c r1) {
                r0 = this;
                r0.<init>()
                r0.f59973a = r1
                return
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final java.lang.Object invoke(p173i1.E r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r2 = this;
                j0.c$a$a r0 = new j0.c$a$a
                j0.c r2 = r2.f59973a
                r1 = 0
                r0.<init>(r2, r1)
                java.lang.Object r2 = O.C1755i0.b(r3, r0, r4)
                fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
                if (r2 != r3) goto L11
                return r2
            L11:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    public c(p308oi.a<kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.f59970Q = r1
            j0.c$a r1 = new j0.c$a
            r1.<init>(r0)
            i1.T r1 = p173i1.M.a(r1)
            r0.r2(r1)
            r0.f59972U = r1
            return
    }

    @Override // p291o1.D0
    public final long S0() {
            r4 = this;
            o1.q r0 = p192j0.b.f59969a
            o1.E r4 = p291o1.C5571k.g(r4)
            O1.c r4 = r4.f66481b0
            r0.getClass()
            int r1 = p291o1.J0.f66546b
            float r1 = r0.f66792a
            int r1 = r4.x0(r1)
            float r2 = r0.f66793b
            int r2 = r4.x0(r2)
            float r3 = r0.f66794c
            int r3 = r4.x0(r3)
            float r0 = r0.f66795d
            int r4 = r4.x0(r0)
            long r0 = o1.J0.a.b(r1, r2, r3, r4)
            return r0
    }

    @Override // T0.InterfaceC2342j
    public final void d(T0.H r1) {
            r0 = this;
            boolean r1 = r1.a()
            r0.f59971T = r1
            return
    }

    @Override // p291o1.D0
    public final void m1() {
            r0 = this;
            i1.O r0 = r0.f59972U
            r0.m1()
            return
    }

    @Override // p291o1.D0
    public final void p0(p173i1.C5058o r1, p173i1.EnumC5059p r2, long r3) {
            r0 = this;
            i1.O r0 = r0.f59972U
            r0.p0(r1, r2, r3)
            return
    }
}
