package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$13", f = "DragGestureDetector.kt", l = {248, 254, 1116, 1158, 279, 1197, 1240, 1252}, m = "invokeSuspend", v = 1)
public final class N extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ p308oi.q<p173i1.x, p173i1.x, U0.c, kotlin.Unit> f13805H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<p173i1.x, U0.c, kotlin.Unit> f13806L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f13807M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p173i1.x, kotlin.Unit> f13808Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f13809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f13810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlin.jvm.internal.E f13811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlin.jvm.internal.E f13812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public O.x1 f13813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p173i1.x f13814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f13816h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13817j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f13818k;
    public final /* synthetic */ p308oi.a<java.lang.Boolean> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.E f13819x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ O.D0 f13820y;

    public N(p308oi.a<java.lang.Boolean> r1, kotlin.jvm.internal.E r2, O.D0 r3, p308oi.q<? super p173i1.x, ? super p173i1.x, ? super U0.c, kotlin.Unit> r4, p308oi.p<? super p173i1.x, ? super U0.c, kotlin.Unit> r5, p308oi.a<kotlin.Unit> r6, p308oi.l<? super p173i1.x, kotlin.Unit> r7, kotlin.coroutines.Continuation<? super O.N> r8) {
            r0 = this;
            r0.l = r1
            r0.f13819x = r2
            r0.f13820y = r3
            r0.f13805H = r4
            r0.f13806L = r5
            r0.f13807M = r6
            r0.f13808Q = r7
            r1 = 2
            r0.<init>(r1, r8)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
            r9 = this;
            O.N r0 = new O.N
            oi.a<kotlin.Unit> r6 = r9.f13807M
            oi.l<i1.x, kotlin.Unit> r7 = r9.f13808Q
            oi.a<java.lang.Boolean> r1 = r9.l
            kotlin.jvm.internal.E r2 = r9.f13819x
            O.D0 r3 = r9.f13820y
            oi.q<i1.x, i1.x, U0.c, kotlin.Unit> r4 = r9.f13805H
            oi.p<i1.x, U0.c, kotlin.Unit> r5 = r9.f13806L
            r8 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0.f13818k = r10
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            O.N r0 = (O.N) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
            r26 = this;
            r0 = r26
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f13817j
            kotlin.jvm.internal.E r3 = r0.f13819x
            r4 = 0
            r7 = 1
            O.D0 r12 = r0.f13820y
            r13 = 0
            switch(r2) {
                case 0: goto L130;
                case 1: goto L11b;
                case 2: goto L101;
                case 3: goto Ld3;
                case 4: goto La8;
                case 5: goto L8a;
                case 6: goto L5b;
                case 7: goto L2d;
                case 8: goto L18;
                default: goto L10;
            }
        L10:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L18:
            kotlin.jvm.internal.E r2 = r0.f13811c
            java.lang.Object r3 = r0.f13810b
            i1.c r3 = (p173i1.InterfaceC5046c) r3
            java.lang.Object r5 = r0.f13809a
            oi.p r5 = (p308oi.p) r5
            java.lang.Object r6 = r0.f13818k
            i1.c r6 = (p173i1.InterfaceC5046c) r6
            p020ai.r.b(r27)
            r7 = r27
            goto L4d0
        L2d:
            float r2 = r0.f13816h
            i1.x r14 = r0.f13814f
            O.x1 r15 = r0.f13813e
            r16 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            kotlin.jvm.internal.E r8 = r0.f13812d
            kotlin.jvm.internal.E r9 = r0.f13811c
            r18 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            java.lang.Object r10 = r0.f13810b
            i1.c r10 = (p173i1.InterfaceC5046c) r10
            java.lang.Object r11 = r0.f13809a
            i1.x r11 = (p173i1.x) r11
            java.lang.Object r5 = r0.f13818k
            i1.c r5 = (p173i1.InterfaceC5046c) r5
            p020ai.r.b(r27)
            r7 = r3
            r4 = r8
            r6 = r10
            r10 = r15
            r8 = r5
            r5 = r11
            r15 = r12
            r12 = 0
            goto L461
        L5b:
            r16 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r18 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            float r2 = r0.f13816h
            O.x1 r5 = r0.f13813e
            kotlin.jvm.internal.E r6 = r0.f13812d
            kotlin.jvm.internal.E r8 = r0.f13811c
            java.lang.Object r9 = r0.f13810b
            i1.c r9 = (p173i1.InterfaceC5046c) r9
            java.lang.Object r10 = r0.f13809a
            i1.x r10 = (p173i1.x) r10
            java.lang.Object r11 = r0.f13818k
            i1.c r11 = (p173i1.InterfaceC5046c) r11
            p020ai.r.b(r27)
            r7 = r3
            r20 = r5
            r4 = r6
            r6 = r9
            r5 = r10
            r9 = r8
            r8 = r11
            r11 = r27
        L86:
            r25 = r2
            goto L397
        L8a:
            r16 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r18 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            java.lang.Object r2 = r0.f13810b
            i1.x r2 = (p173i1.x) r2
            java.lang.Object r5 = r0.f13809a
            i1.x r5 = (p173i1.x) r5
            java.lang.Object r6 = r0.f13818k
            i1.c r6 = (p173i1.InterfaceC5046c) r6
            p020ai.r.b(r27)
            r4 = r27
            r7 = r3
            goto L2ec
        La8:
            r16 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r18 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            float r2 = r0.f13816h
            i1.x r5 = r0.f13814f
            O.x1 r6 = r0.f13813e
            kotlin.jvm.internal.E r8 = r0.f13812d
            kotlin.jvm.internal.E r9 = r0.f13811c
            java.lang.Object r10 = r0.f13810b
            i1.c r10 = (p173i1.InterfaceC5046c) r10
            java.lang.Object r11 = r0.f13809a
            i1.x r11 = (p173i1.x) r11
            java.lang.Object r14 = r0.f13818k
            i1.c r14 = (p173i1.InterfaceC5046c) r14
            p020ai.r.b(r27)
            r7 = r9
            r9 = r6
            r6 = r10
            r10 = r11
            r11 = r7
            r7 = r3
            goto L295
        Ld3:
            r16 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r18 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            float r2 = r0.f13816h
            O.x1 r5 = r0.f13813e
            kotlin.jvm.internal.E r6 = r0.f13812d
            kotlin.jvm.internal.E r8 = r0.f13811c
            java.lang.Object r9 = r0.f13810b
            i1.c r9 = (p173i1.InterfaceC5046c) r9
            java.lang.Object r10 = r0.f13809a
            i1.x r10 = (p173i1.x) r10
            java.lang.Object r11 = r0.f13818k
            i1.c r11 = (p173i1.InterfaceC5046c) r11
            p020ai.r.b(r27)
            r14 = r11
            r11 = r8
            r8 = r14
            r14 = r27
            r20 = r5
            r5 = r6
            r6 = r9
        Lfd:
            r25 = r2
            goto L1c7
        L101:
            r16 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r18 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            boolean r2 = r0.f13815g
            java.lang.Object r5 = r0.f13809a
            i1.x r5 = (p173i1.x) r5
            java.lang.Object r6 = r0.f13818k
            i1.c r6 = (p173i1.InterfaceC5046c) r6
            p020ai.r.b(r27)
            r8 = r27
            goto L173
        L11b:
            r16 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r18 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            java.lang.Object r2 = r0.f13818k
            i1.c r2 = (p173i1.InterfaceC5046c) r2
            p020ai.r.b(r27)
            r5 = r27
        L12e:
            r6 = r2
            goto L14f
        L130:
            r16 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r18 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            p020ai.r.b(r27)
            java.lang.Object r2 = r0.f13818k
            i1.c r2 = (p173i1.InterfaceC5046c) r2
            i1.p r5 = p173i1.EnumC5059p.Initial
            r0.f13818k = r2
            r0.f13817j = r7
            java.lang.Object r5 = O.n1.b(r2, r13, r5, r0)
            if (r5 != r1) goto L12e
            goto L4cf
        L14f:
            i1.x r5 = (p173i1.x) r5
            oi.a<java.lang.Boolean> r2 = r0.l
            java.lang.Object r2 = r2.invoke()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L162
            r5.a()
        L162:
            r0.f13818k = r6
            r0.f13809a = r5
            r0.f13815g = r2
            r8 = 2
            r0.f13817j = r8
            java.lang.Object r8 = O.n1.c(r6, r4, r0, r8)
            if (r8 != r1) goto L173
            goto L4cf
        L173:
            i1.x r8 = (p173i1.x) r8
            r9 = 0
            r3.f62968a = r9
            if (r2 == 0) goto L2b1
        L17b:
            long r9 = r8.f59531a
            i1.o r2 = r6.R0()
            boolean r2 = O.S.h(r2, r9)
            if (r2 == 0) goto L18b
            r7 = r3
            r5 = r4
            goto L29e
        L18b:
            p1.p1 r2 = r6.getViewConfiguration()
            int r5 = r8.f59539i
            float r2 = O.S.i(r2, r5)
            kotlin.jvm.internal.E r5 = new kotlin.jvm.internal.E
            r5.<init>()
            r5.f62968a = r9
            O.x1 r9 = new O.x1
            r10 = 0
            r9.<init>(r10, r12)
            r11 = r3
            r10 = r8
            r8 = r6
        L1a6:
            r0.f13818k = r8
            r0.f13809a = r10
            r0.f13810b = r6
            r0.f13811c = r11
            r0.f13812d = r5
            r0.f13813e = r9
            r0.f13814f = r4
            r0.f13816h = r2
            r14 = 3
            r0.f13817j = r14
            i1.p r14 = p173i1.EnumC5059p.Main
            java.lang.Object r14 = r6.H1(r14, r0)
            if (r14 != r1) goto L1c3
            goto L4cf
        L1c3:
            r20 = r9
            goto Lfd
        L1c7:
            i1.o r14 = (p173i1.C5058o) r14
            java.lang.Object r2 = r14.f59518a
            r9 = r2
            java.util.Collection r9 = (java.util.Collection) r9
            int r9 = r9.size()
            r15 = r13
        L1d3:
            if (r15 >= r9) goto L1f7
            java.lang.Object r21 = r2.get(r15)
            r7 = r21
            i1.x r7 = (p173i1.x) r7
            r27 = r14
            long r13 = r7.f59531a
            r22 = r2
            r7 = r3
            long r2 = r5.f62968a
            boolean r2 = p173i1.w.a(r13, r2)
            if (r2 == 0) goto L1ed
            goto L1fc
        L1ed:
            int r15 = r15 + 1
            r14 = r27
            r3 = r7
            r2 = r22
            r7 = 1
            r13 = 0
            goto L1d3
        L1f7:
            r7 = r3
            r27 = r14
            r21 = r4
        L1fc:
            r2 = r21
            i1.x r2 = (p173i1.x) r2
            if (r2 != 0) goto L207
        L202:
            r5 = r4
        L203:
            r6 = r8
            r8 = r10
            goto L29e
        L207:
            boolean r3 = r2.b()
            if (r3 == 0) goto L20e
            goto L202
        L20e:
            boolean r3 = Oc.c.g(r2)
            if (r3 == 0) goto L241
            r14 = r27
            java.lang.Object r2 = r14.f59518a
            r3 = r2
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            r9 = 0
        L220:
            if (r9 >= r3) goto L231
            java.lang.Object r13 = r2.get(r9)
            r14 = r13
            i1.x r14 = (p173i1.x) r14
            boolean r14 = r14.f59534d
            if (r14 == 0) goto L22e
            goto L232
        L22e:
            int r9 = r9 + 1
            goto L220
        L231:
            r13 = r4
        L232:
            i1.x r13 = (p173i1.x) r13
            if (r13 != 0) goto L237
            goto L202
        L237:
            long r2 = r13.f59531a
            r5.f62968a = r2
            r9 = r5
            r14 = r20
            r13 = r25
            goto L269
        L241:
            long r13 = r2.f59533c
            r9 = r5
            long r4 = r2.f59537g
            r23 = r4
            r21 = r13
            long r4 = r20.a(r21, r23, r25)
            r14 = r20
            r13 = r25
            long r20 = r4 & r18
            int r15 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r15 == 0) goto L272
            r2.a()
            r11.f62968a = r4
            boolean r4 = r2.b()
            if (r4 == 0) goto L265
            r5 = r2
            goto L203
        L265:
            r4 = 0
            r14.f14314b = r4
        L269:
            r3 = r7
            r5 = r9
            r2 = r13
            r9 = r14
        L26d:
            r4 = 0
            r7 = 1
            r13 = 0
            goto L1a6
        L272:
            i1.p r4 = p173i1.EnumC5059p.Final
            r0.f13818k = r8
            r0.f13809a = r10
            r0.f13810b = r6
            r0.f13811c = r11
            r0.f13812d = r9
            r0.f13813e = r14
            r0.f13814f = r2
            r0.f13816h = r13
            r5 = 4
            r0.f13817j = r5
            java.lang.Object r4 = r6.H1(r4, r0)
            if (r4 != r1) goto L28f
            goto L4cf
        L28f:
            r5 = r14
            r14 = r8
            r8 = r9
            r9 = r5
            r5 = r2
            r2 = r13
        L295:
            boolean r4 = r5.b()
            if (r4 == 0) goto L2ad
            r8 = r10
            r6 = r14
            r5 = 0
        L29e:
            if (r5 == 0) goto L2b2
            boolean r2 = r5.b()
            if (r2 == 0) goto L2a7
            goto L2b2
        L2a7:
            r3 = r7
            r4 = 0
            r7 = 1
            r13 = 0
            goto L17b
        L2ad:
            r3 = r7
            r5 = r8
            r8 = r14
            goto L26d
        L2b1:
            r7 = r3
        L2b2:
            if (r5 != 0) goto L481
            i1.o r2 = r6.R0()
            java.lang.Object r2 = r2.f59518a
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r9 = 0
        L2c2:
            if (r9 >= r4) goto L481
            java.lang.Object r10 = r2.get(r9)
            i1.x r10 = (p173i1.x) r10
            boolean r10 = r10.f59534d
            if (r10 == 0) goto L479
            r2 = r5
            r5 = r8
        L2d0:
            i1.p r4 = p173i1.EnumC5059p.Final
            r0.f13818k = r6
            r0.f13809a = r5
            r0.f13810b = r2
            r3 = 0
            r0.f13811c = r3
            r0.f13812d = r3
            r0.f13813e = r3
            r0.f13814f = r3
            r8 = 5
            r0.f13817j = r8
            java.lang.Object r4 = r6.H1(r4, r0)
            if (r4 != r1) goto L2ec
            goto L4cf
        L2ec:
            i1.o r4 = (p173i1.C5058o) r4
            java.lang.Object r8 = r4.f59518a
            r9 = r8
            java.util.Collection r9 = (java.util.Collection) r9
            int r9 = r9.size()
            r10 = 0
        L2f8:
            java.lang.Object r11 = r4.f59518a
            if (r10 >= r9) goto L323
            java.lang.Object r13 = r8.get(r10)
            i1.x r13 = (p173i1.x) r13
            boolean r13 = r13.b()
            if (r13 == 0) goto L320
            r4 = r11
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r8 = 0
        L310:
            if (r8 >= r4) goto L323
            java.lang.Object r9 = r11.get(r8)
            i1.x r9 = (p173i1.x) r9
            boolean r9 = r9.f59534d
            if (r9 == 0) goto L31d
            goto L2d0
        L31d:
            int r8 = r8 + 1
            goto L310
        L320:
            int r10 = r10 + 1
            goto L2f8
        L323:
            r4 = r11
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r8 = 0
        L32b:
            if (r8 >= r4) goto L475
            java.lang.Object r9 = r11.get(r8)
            i1.x r9 = (p173i1.x) r9
            boolean r9 = r9.f59534d
            if (r9 == 0) goto L46d
            java.lang.Object r2 = p042bi.v.d0(r11)
            i1.x r2 = (p173i1.x) r2
            if (r2 == 0) goto L342
            long r9 = r2.f59533c
            goto L344
        L342:
            r9 = 0
        L344:
            long r13 = r5.f59533c
            long r8 = U0.c.e(r9, r13)
            i1.o r2 = r6.R0()
            long r10 = r5.f59531a
            boolean r2 = O.S.h(r2, r10)
            if (r2 == 0) goto L35d
            r8 = r5
            r15 = r12
            r5 = 0
            r12 = 0
            goto L46a
        L35d:
            p1.p1 r2 = r6.getViewConfiguration()
            int r4 = r5.f59539i
            float r2 = O.S.i(r2, r4)
            kotlin.jvm.internal.E r4 = new kotlin.jvm.internal.E
            r4.<init>()
            r4.f62968a = r10
            O.x1 r10 = new O.x1
            r10.<init>(r8, r12)
            r8 = r6
            r9 = r7
        L375:
            r0.f13818k = r8
            r0.f13809a = r5
            r0.f13810b = r6
            r0.f13811c = r9
            r0.f13812d = r4
            r0.f13813e = r10
            r3 = 0
            r0.f13814f = r3
            r0.f13816h = r2
            r11 = 6
            r0.f13817j = r11
            i1.p r11 = p173i1.EnumC5059p.Main
            java.lang.Object r11 = r6.H1(r11, r0)
            if (r11 != r1) goto L393
            goto L4cf
        L393:
            r20 = r10
            goto L86
        L397:
            i1.o r11 = (p173i1.C5058o) r11
            java.lang.Object r2 = r11.f59518a
            r10 = r2
            java.util.Collection r10 = (java.util.Collection) r10
            int r10 = r10.size()
            r13 = 0
        L3a3:
            if (r13 >= r10) goto L3c3
            java.lang.Object r14 = r2.get(r13)
            r15 = r14
            i1.x r15 = (p173i1.x) r15
            r21 = r2
            long r2 = r15.f59531a
            r15 = r12
            r22 = r13
            long r12 = r4.f62968a
            boolean r2 = p173i1.w.a(r2, r12)
            if (r2 == 0) goto L3bd
            r3 = r14
            goto L3c5
        L3bd:
            int r13 = r22 + 1
            r12 = r15
            r2 = r21
            goto L3a3
        L3c3:
            r15 = r12
            r3 = 0
        L3c5:
            r14 = r3
            i1.x r14 = (p173i1.x) r14
            if (r14 != 0) goto L3d1
        L3ca:
            r6 = r8
            r12 = 0
        L3cd:
            r8 = r5
            r5 = 0
            goto L46a
        L3d1:
            boolean r2 = r14.b()
            if (r2 == 0) goto L3d8
            goto L3ca
        L3d8:
            boolean r2 = Oc.c.g(r14)
            if (r2 == 0) goto L40b
            java.lang.Object r2 = r11.f59518a
            r3 = r2
            java.util.Collection r3 = (java.util.Collection) r3
            int r3 = r3.size()
            r10 = 0
        L3e8:
            if (r10 >= r3) goto L3fa
            java.lang.Object r11 = r2.get(r10)
            r12 = r11
            i1.x r12 = (p173i1.x) r12
            boolean r12 = r12.f59534d
            if (r12 == 0) goto L3f7
            r3 = r11
            goto L3fb
        L3f7:
            int r10 = r10 + 1
            goto L3e8
        L3fa:
            r3 = 0
        L3fb:
            i1.x r3 = (p173i1.x) r3
            if (r3 != 0) goto L400
            goto L3ca
        L400:
            long r2 = r3.f59531a
            r4.f62968a = r2
            r11 = r20
            r10 = r25
            r12 = 0
            goto L43b
        L40b:
            long r2 = r14.f59533c
            long r10 = r14.f59537g
            r21 = r2
            r23 = r10
            long r2 = r20.a(r21, r23, r25)
            r11 = r20
            r10 = r25
            long r2 = r2 & r18
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L440
            r14.a()
            r2 = 0
            long r12 = Oc.c.m(r14, r2)
            r9.f62968a = r12
            boolean r2 = r14.b()
            if (r2 == 0) goto L437
            r6 = r8
            r12 = 0
            r8 = r5
            r5 = r14
            goto L46a
        L437:
            r12 = 0
            r11.f14314b = r12
        L43b:
            r2 = r10
            r10 = r11
        L43d:
            r12 = r15
            goto L375
        L440:
            r12 = 0
            i1.p r2 = p173i1.EnumC5059p.Final
            r0.f13818k = r8
            r0.f13809a = r5
            r0.f13810b = r6
            r0.f13811c = r9
            r0.f13812d = r4
            r0.f13813e = r11
            r0.f13814f = r14
            r0.f13816h = r10
            r3 = 7
            r0.f13817j = r3
            java.lang.Object r2 = r6.H1(r2, r0)
            if (r2 != r1) goto L45f
            goto L4cf
        L45f:
            r2 = r10
            r10 = r11
        L461:
            boolean r3 = r14.b()
            if (r3 == 0) goto L43d
            r6 = r8
            goto L3cd
        L46a:
            r12 = r15
            goto L2b2
        L46d:
            r15 = r12
            r12 = 0
            int r8 = r8 + 1
            r12 = r15
            goto L32b
        L475:
            r8 = r5
            r5 = r2
            goto L2b2
        L479:
            r15 = r12
            r12 = 0
            int r9 = r9 + 1
            r12 = r15
            goto L2c2
        L481:
            if (r5 == 0) goto L570
            long r2 = r7.f62968a
            U0.c r4 = new U0.c
            r4.<init>(r2)
            oi.q<i1.x, i1.x, U0.c, kotlin.Unit> r2 = r0.f13805H
            r2.invoke(r8, r5, r4)
            long r2 = r7.f62968a
            U0.c r4 = new U0.c
            r4.<init>(r2)
            oi.p<i1.x, U0.c, kotlin.Unit> r2 = r0.f13806L
            r2.invoke(r5, r4)
            i1.o r3 = r6.R0()
            long r4 = r5.f59531a
            boolean r3 = O.S.h(r3, r4)
            if (r3 == 0) goto L4aa
            r4 = 0
            goto L54c
        L4aa:
            kotlin.jvm.internal.E r3 = new kotlin.jvm.internal.E
            r3.<init>()
            r3.f62968a = r4
            r5 = r2
            r2 = r3
            r3 = r6
        L4b4:
            r0.f13818k = r6
            r0.f13809a = r5
            r0.f13810b = r3
            r0.f13811c = r2
            r4 = 0
            r0.f13812d = r4
            r0.f13813e = r4
            r0.f13814f = r4
            r7 = 8
            r0.f13817j = r7
            i1.p r7 = p173i1.EnumC5059p.Main
            java.lang.Object r7 = r3.H1(r7, r0)
            if (r7 != r1) goto L4d0
        L4cf:
            return r1
        L4d0:
            i1.o r7 = (p173i1.C5058o) r7
            java.lang.Object r8 = r7.f59518a
            r9 = r8
            java.util.Collection r9 = (java.util.Collection) r9
            int r9 = r9.size()
            r10 = 0
        L4dc:
            if (r10 >= r9) goto L4f3
            java.lang.Object r11 = r8.get(r10)
            r12 = r11
            i1.x r12 = (p173i1.x) r12
            long r12 = r12.f59531a
            long r14 = r2.f62968a
            boolean r12 = p173i1.w.a(r12, r14)
            if (r12 == 0) goto L4f0
            goto L4f4
        L4f0:
            int r10 = r10 + 1
            goto L4dc
        L4f3:
            r11 = r4
        L4f4:
            r8 = r11
            i1.x r8 = (p173i1.x) r8
            if (r8 != 0) goto L4fc
            r3 = r4
            r7 = 1
            goto L53b
        L4fc:
            boolean r9 = Oc.c.g(r8)
            if (r9 == 0) goto L52a
            java.lang.Object r7 = r7.f59518a
            r9 = r7
            java.util.Collection r9 = (java.util.Collection) r9
            int r9 = r9.size()
            r10 = 0
        L50c:
            if (r10 >= r9) goto L51d
            java.lang.Object r11 = r7.get(r10)
            r12 = r11
            i1.x r12 = (p173i1.x) r12
            boolean r12 = r12.f59534d
            if (r12 == 0) goto L51a
            goto L51e
        L51a:
            int r10 = r10 + 1
            goto L50c
        L51d:
            r11 = r4
        L51e:
            i1.x r11 = (p173i1.x) r11
            if (r11 != 0) goto L524
            r7 = 1
            goto L53a
        L524:
            long r7 = r11.f59531a
            r2.f62968a = r7
            r7 = 1
            goto L4b4
        L52a:
            r7 = 1
            long r9 = Oc.c.m(r8, r7)
            float r9 = U0.c.c(r9)
            r10 = 0
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 != 0) goto L53a
            goto L4b4
        L53a:
            r3 = r8
        L53b:
            if (r3 != 0) goto L53e
            goto L54c
        L53e:
            boolean r2 = r3.b()
            if (r2 == 0) goto L545
            goto L54c
        L545:
            boolean r2 = Oc.c.g(r3)
            if (r2 == 0) goto L55a
            r4 = r3
        L54c:
            if (r4 != 0) goto L554
            oi.a<kotlin.Unit> r0 = r0.f13807M
            r0.invoke()
            goto L570
        L554:
            oi.l<i1.x, kotlin.Unit> r0 = r0.f13808Q
            r0.invoke(r4)
            goto L570
        L55a:
            r2 = 0
            long r8 = Oc.c.m(r3, r2)
            U0.c r10 = new U0.c
            r10.<init>(r8)
            r5.invoke(r3, r10)
            r3.a()
            long r8 = r3.f59531a
            r2 = r5
            r4 = r8
            goto L4aa
        L570:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
