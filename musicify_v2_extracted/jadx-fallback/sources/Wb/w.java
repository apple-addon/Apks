package Wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsGestureKt$swipeActionsGesture$2", f = "SwipeActionsGesture.kt", l = {50, 71, 87}, m = "invokeSuspend")
public final class w extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.B f24959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kotlin.jvm.internal.C f24960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f24962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Wb.s f24963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f24964f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Wb.A f24965g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Wi.v f24966h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Nj.G f24967j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Wb.C2668b f24968k;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.swipeactions.SwipeActionsGestureKt$swipeActionsGesture$2$3", f = "SwipeActionsGesture.kt", l = {94}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Wb.A f24970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f24971c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Wb.s f24972d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f24973e;

        public a(Wb.A r1, float r2, Wb.s r3, int r4, kotlin.coroutines.Continuation<? super Wb.w.a> r5) {
                r0 = this;
                r0.f24970b = r1
                r0.f24971c = r2
                r0.f24972d = r3
                r0.f24973e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                Wb.w$a r0 = new Wb.w$a
                Wb.s r3 = r6.f24972d
                int r4 = r6.f24973e
                Wb.A r1 = r6.f24970b
                float r2 = r6.f24971c
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Wb.w$a r0 = (Wb.w.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f24969a
                Wb.A r2 = r4.f24970b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L25
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                r4.f24969a = r3
                float r5 = r4.f24971c
                java.lang.Object r5 = r2.g(r5, r4)
                if (r5 != r0) goto L25
                return r0
            L25:
                z0.z0 r5 = r2.f24848e
                float r5 = r5.a()
                r0 = 0
                int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                int r0 = r4.f24973e
                Wb.s r4 = r4.f24972d
                if (r5 != 0) goto L38
                r4.a(r0)
                goto L3f
            L38:
                java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
                r4.b(r5)
            L3f:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public w(Wb.s r1, int r2, Wb.A r3, Wi.v r4, Nj.G r5, Wb.C2668b r6, kotlin.coroutines.Continuation<? super Wb.w> r7) {
            r0 = this;
            r0.f24963e = r1
            r0.f24964f = r2
            r0.f24965g = r3
            r0.f24966h = r4
            r0.f24967j = r5
            r0.f24968k = r6
            r1 = 2
            r0.<init>(r1, r7)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
            r8 = this;
            Wb.w r0 = new Wb.w
            Nj.G r5 = r8.f24967j
            Wb.b r6 = r8.f24968k
            Wb.s r1 = r8.f24963e
            int r2 = r8.f24964f
            Wb.A r3 = r8.f24965g
            Wi.v r4 = r8.f24966h
            r7 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r0.f24962d = r9
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            i1.c r1 = (p173i1.InterfaceC5046c) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            Wb.w r0 = (Wb.w) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            r17 = this;
            r0 = r17
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f24961c
            Wi.v r3 = r0.f24966h
            Wb.A r5 = r0.f24965g
            r4 = 2
            r10 = 3
            r11 = 0
            Wb.s r6 = r0.f24963e
            r7 = 1
            if (r2 == 0) goto L40
            if (r2 == r7) goto L36
            if (r2 == r4) goto L25
            if (r2 != r10) goto L1d
            p020ai.r.b(r18)
            goto L126
        L1d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L25:
            kotlin.jvm.internal.C r2 = r0.f24960b
            kotlin.jvm.internal.B r4 = r0.f24959a
            java.lang.Object r7 = r0.f24962d
            i1.c r7 = (p173i1.InterfaceC5046c) r7
            p020ai.r.b(r18)
            r8 = r7
            r7 = r4
            r4 = r18
            goto L102
        L36:
            java.lang.Object r2 = r0.f24962d
            i1.c r2 = (p173i1.InterfaceC5046c) r2
            p020ai.r.b(r18)
            r8 = r18
            goto L53
        L40:
            p020ai.r.b(r18)
            java.lang.Object r2 = r0.f24962d
            i1.c r2 = (p173i1.InterfaceC5046c) r2
            r0.f24962d = r2
            r0.f24961c = r7
            java.lang.Object r8 = O.n1.c(r2, r11, r0, r4)
            if (r8 != r1) goto L53
            goto L125
        L53:
            i1.x r8 = (p173i1.x) r8
            z0.C0 r9 = r6.f24947a
            java.lang.Object r9 = r9.getValue()
            java.lang.Integer r9 = (java.lang.Integer) r9
            if (r9 == 0) goto L75
            z0.C0 r9 = r6.f24947a
            java.lang.Object r9 = r9.getValue()
            java.lang.Integer r9 = (java.lang.Integer) r9
            if (r9 != 0) goto L6a
            goto L72
        L6a:
            int r9 = r9.intValue()
            int r12 = r0.f24964f
            if (r9 == r12) goto L75
        L72:
            r6.b(r11)
        L75:
            long r12 = r2.a()
            long r14 = r8.f59533c
            r9 = 32
            long r14 = r14 >> r9
            int r14 = (int) r14
            float r14 = java.lang.Float.intBitsToFloat(r14)
            z0.M r15 = r5.f24852i
            java.lang.Object r15 = r15.getValue()
            Wb.C r15 = (Wb.C) r15
            r18 = r9
            r9 = 0
            if (r15 != 0) goto L91
            goto Lc4
        L91:
            long r12 = r12 >> r18
            int r12 = (int) r12
            float r13 = r5.d()
            int r13 = p347qi.a.b(r13)
            int r13 = p425ui.j.h(r13, r9, r12)
            if (r13 > 0) goto La3
            goto Lc4
        La3:
            int[] r16 = Wb.t.f24948a
            int r15 = r15.ordinal()
            r15 = r16[r15]
            if (r15 == r7) goto Lbc
            if (r15 != r4) goto Lb6
            int r12 = r12 - r13
            float r7 = (float) r12
            int r7 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            if (r7 <= 0) goto Lc4
            goto Lc1
        Lb6:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        Lbc:
            float r7 = (float) r13
            int r7 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            if (r7 >= 0) goto Lc4
        Lc1:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Lc4:
            java.lang.Object r7 = r3.f25150c
            j1.b r7 = (p193j1.b) r7
            j1.d r12 = r7.f59982a
            j1.a[] r13 = r12.f59990d
            p242la.C5335f0.y(r13, r11)
            r12.f59991e = r9
            j1.d r12 = r7.f59983b
            j1.a[] r13 = r12.f59990d
            p242la.C5335f0.y(r13, r11)
            r12.f59991e = r9
            r12 = 0
            r7.f59984c = r12
            kotlin.jvm.internal.B r7 = new kotlin.jvm.internal.B
            r7.<init>()
            kotlin.jvm.internal.C r9 = new kotlin.jvm.internal.C
            r9.<init>()
            Wb.v r12 = new Wb.v
            Wb.b r13 = r0.f24968k
            r12.<init>(r5, r13, r7, r9)
            r0.f24962d = r2
            r0.f24959a = r7
            r0.f24960b = r9
            r0.f24961c = r4
            long r13 = r8.f59531a
            java.lang.Object r4 = O.S.b(r2, r13, r12, r0)
            if (r4 != r1) goto L100
            goto L125
        L100:
            r8 = r2
            r2 = r9
        L102:
            i1.x r4 = (p173i1.x) r4
            if (r4 == 0) goto L145
            boolean r7 = r7.f62965a
            if (r7 == 0) goto L145
            float r2 = r2.f62966a
            r5.b(r2)
            P.e r2 = new P.e
            r6 = 2
            r2.<init>(r3, r6, r5)
            r0.f24962d = r11
            r0.f24959a = r11
            r0.f24960b = r11
            r0.f24961c = r10
            long r6 = r4.f59531a
            java.lang.Object r2 = O.S.g(r8, r6, r2, r0)
            if (r2 != r1) goto L126
        L125:
            return r1
        L126:
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            long r1 = Ji.e.b(r1, r1)
            long r1 = r3.c(r1)
            float r6 = O1.s.b(r1)
            Wb.w$a r4 = new Wb.w$a
            Wb.s r7 = r0.f24963e
            int r8 = r0.f24964f
            r9 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            Nj.G r0 = r0.f24967j
            Nj.C1699g.c(r0, r11, r11, r4, r10)
            goto L148
        L145:
            r6.b(r11)
        L148:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
