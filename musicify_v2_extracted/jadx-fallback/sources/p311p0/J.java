package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitSelectionGestures$2", f = "SelectionGestures.kt", l = {111, 119, 122, 124}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.h implements p308oi.p<p173i1.InterfaceC5046c, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f67521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f67522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p311p0.C5630m f67523c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p311p0.InterfaceC5634q f67524d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p024b0.InterfaceC3024m1 f67525e;

        public a(p311p0.C5630m r1, p311p0.InterfaceC5634q r2, p024b0.InterfaceC3024m1 r3, kotlin.coroutines.Continuation<? super p0.J.a> r4) {
                r0 = this;
                r0.f67523c = r1
                r0.f67524d = r2
                r0.f67525e = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                p0.J$a r0 = new p0.J$a
                p0.q r1 = r3.f67524d
                b0.m1 r2 = r3.f67525e
                p0.m r3 = r3.f67523c
                r0.<init>(r3, r1, r2, r5)
                r0.f67522b = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(p173i1.InterfaceC5046c r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                i1.c r1 = (p173i1.InterfaceC5046c) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                p0.J$a r0 = (p0.J.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
                r17 = this;
                r0 = r17
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f67521a
                r3 = 1
                r4 = 4
                r5 = 3
                r6 = 2
                if (r2 == 0) goto L2c
                if (r2 == r3) goto L22
                if (r2 == r6) goto L1d
                if (r2 == r5) goto L1d
                if (r2 != r4) goto L15
                goto L1d
            L15:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1d:
                p020ai.r.b(r18)
                goto Ld4
            L22:
                java.lang.Object r2 = r0.f67522b
                i1.c r2 = (p173i1.InterfaceC5046c) r2
                p020ai.r.b(r18)
                r7 = r18
                goto L3f
            L2c:
                p020ai.r.b(r18)
                java.lang.Object r2 = r0.f67522b
                i1.c r2 = (p173i1.InterfaceC5046c) r2
                r0.f67522b = r2
                r0.f67521a = r3
                java.lang.Object r7 = p311p0.J.a(r2, r0)
                if (r7 != r1) goto L3f
                goto Ld3
            L3f:
                i1.o r7 = (p173i1.C5058o) r7
                p0.m r8 = r0.f67523c
                i1.x r9 = r8.f67640c
                java.lang.Object r10 = r7.f59518a
                r11 = 0
                java.lang.Object r10 = r10.get(r11)
                i1.x r10 = (p173i1.x) r10
                if (r9 == 0) goto L7c
                long r12 = r10.f59532b
                long r14 = r9.f59532b
                long r12 = r12 - r14
                p1.p1 r14 = r8.f67638a
                long r15 = r14.a()
                int r12 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
                if (r12 >= 0) goto L7c
                int r12 = r9.f59539i
                float r12 = O.S.i(r14, r12)
                long r13 = r9.f59533c
                r9 = r12
                long r11 = r10.f59533c
                long r11 = U0.c.e(r13, r11)
                float r11 = U0.c.c(r11)
                int r9 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                if (r9 >= 0) goto L7c
                int r9 = r8.f67639b
                int r9 = r9 + r3
                r8.f67639b = r9
                goto L7e
            L7c:
                r8.f67639b = r3
            L7e:
                r8.f67640c = r10
                boolean r9 = com.apple.android.music.library3.librarypin.o.j(r7)
                r10 = 0
                if (r9 == 0) goto Lb6
                int r11 = r7.f59521d
                r11 = r11 & 33
                if (r11 == 0) goto Lb6
                java.lang.Object r11 = r7.f59518a
                r12 = r11
                java.util.Collection r12 = (java.util.Collection) r12
                int r12 = r12.size()
                r13 = 0
            L97:
                if (r13 >= r12) goto La9
                java.lang.Object r14 = r11.get(r13)
                i1.x r14 = (p173i1.x) r14
                boolean r14 = r14.b()
                if (r14 == 0) goto La6
                goto Lb6
            La6:
                int r13 = r13 + 1
                goto L97
            La9:
                r0.f67522b = r10
                r0.f67521a = r6
                p0.q r3 = r0.f67524d
                java.lang.Object r0 = p311p0.J.d(r2, r3, r8, r7, r0)
                if (r0 != r1) goto Ld4
                goto Ld3
            Lb6:
                if (r9 != 0) goto Ld4
                int r6 = r8.f67639b
                b0.m1 r8 = r0.f67525e
                if (r6 != r3) goto Lc9
                r0.f67522b = r10
                r0.f67521a = r5
                java.lang.Object r0 = p311p0.J.e(r2, r8, r7, r0)
                if (r0 != r1) goto Ld4
                goto Ld3
            Lc9:
                r0.f67522b = r10
                r0.f67521a = r4
                java.lang.Object r0 = p311p0.J.b(r2, r8, r7, r6, r0)
                if (r0 != r1) goto Ld4
            Ld3:
                return r1
            Ld4:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public static final java.lang.Object a(p173i1.InterfaceC5046c r7, p150gi.a r8) {
            boolean r0 = r8 instanceof p311p0.I
            if (r0 == 0) goto L13
            r0 = r8
            p0.I r0 = (p311p0.I) r0
            int r1 = r0.f67520c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67520c = r1
            goto L18
        L13:
            p0.I r0 = new p0.I
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f67519b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f67520c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            i1.c r7 = r0.f67518a
            p020ai.r.b(r8)
            goto L41
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p020ai.r.b(r8)
        L34:
            i1.p r8 = p173i1.EnumC5059p.Main
            r0.f67518a = r7
            r0.f67520c = r3
            java.lang.Object r8 = r7.H1(r8, r0)
            if (r8 != r1) goto L41
            return r1
        L41:
            i1.o r8 = (p173i1.C5058o) r8
            java.lang.Object r2 = r8.f59518a
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
        L4d:
            if (r5 >= r4) goto L5f
            java.lang.Object r6 = r2.get(r5)
            i1.x r6 = (p173i1.x) r6
            boolean r6 = Oc.c.d(r6)
            if (r6 != 0) goto L5c
            goto L34
        L5c:
            int r5 = r5 + 1
            goto L4d
        L5f:
            return r8
    }

    public static final java.lang.Object b(p173i1.InterfaceC5046c r10, p024b0.InterfaceC3024m1 r11, p173i1.C5058o r12, int r13, p150gi.a r14) {
            boolean r0 = r14 instanceof p311p0.M
            if (r0 == 0) goto L13
            r0 = r14
            p0.M r0 = (p311p0.M) r0
            int r1 = r0.f67541f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67541f = r1
            goto L18
        L13:
            p0.M r0 = new p0.M
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f67540e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f67541f
            r3 = 1
            r4 = 0
            r5 = 2
            if (r2 == 0) goto L4e
            if (r2 == r3) goto L3b
            if (r2 != r5) goto L33
            b0.m1 r11 = r0.f67537b
            i1.c r10 = r0.f67536a
            p020ai.r.b(r14)     // Catch: java.util.concurrent.CancellationException -> L30
            goto Lc9
        L30:
            r10 = move-exception
            goto Lfd
        L33:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3b:
            long r10 = r0.f67539d
            kotlin.jvm.internal.E r12 = r0.f67538c
            b0.m1 r13 = r0.f67537b
            i1.c r2 = r0.f67536a
            p020ai.r.b(r14)     // Catch: java.util.concurrent.CancellationException -> L4a
            r6 = r10
            r11 = r13
            r10 = r2
            goto L91
        L4a:
            r10 = move-exception
            r11 = r13
            goto Lfd
        L4e:
            p020ai.r.b(r14)
            java.lang.Object r12 = r12.f59518a     // Catch: java.util.concurrent.CancellationException -> L30
            java.lang.Object r12 = p042bi.v.b0(r12)     // Catch: java.util.concurrent.CancellationException -> L30
            i1.x r12 = (p173i1.x) r12     // Catch: java.util.concurrent.CancellationException -> L30
            long r6 = r12.f59531a     // Catch: java.util.concurrent.CancellationException -> L30
            long r8 = r12.f59533c     // Catch: java.util.concurrent.CancellationException -> L30
            if (r13 <= r5) goto L62
            J4.w1 r12 = p0.E.a.f67506d     // Catch: java.util.concurrent.CancellationException -> L30
            goto L64
        L62:
            J3.m r12 = p0.E.a.f67505c     // Catch: java.util.concurrent.CancellationException -> L30
        L64:
            r11.c(r8, r12)     // Catch: java.util.concurrent.CancellationException -> L30
            kotlin.jvm.internal.E r12 = new kotlin.jvm.internal.E     // Catch: java.util.concurrent.CancellationException -> L30
            r12.<init>()     // Catch: java.util.concurrent.CancellationException -> L30
            r13 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r12.f62968a = r13     // Catch: java.util.concurrent.CancellationException -> L30
            p1.p1 r13 = r10.getViewConfiguration()     // Catch: java.util.concurrent.CancellationException -> L30
            long r13 = r13.b()     // Catch: java.util.concurrent.CancellationException -> L30
            p0.N r2 = new p0.N     // Catch: java.util.concurrent.CancellationException -> L30
            r2.<init>(r6, r12, r4)     // Catch: java.util.concurrent.CancellationException -> L30
            r0.f67536a = r10     // Catch: java.util.concurrent.CancellationException -> L30
            r0.f67537b = r11     // Catch: java.util.concurrent.CancellationException -> L30
            r0.f67538c = r12     // Catch: java.util.concurrent.CancellationException -> L30
            r0.f67539d = r6     // Catch: java.util.concurrent.CancellationException -> L30
            r0.f67541f = r3     // Catch: java.util.concurrent.CancellationException -> L30
            java.lang.Object r14 = r10.J(r13, r2, r0)     // Catch: java.util.concurrent.CancellationException -> L30
            if (r14 != r1) goto L91
            goto Lc8
        L91:
            p0.o r14 = (p311p0.EnumC5632o) r14     // Catch: java.util.concurrent.CancellationException -> L30
            if (r14 != 0) goto L97
            p0.o r14 = p311p0.EnumC5632o.Timeout     // Catch: java.util.concurrent.CancellationException -> L30
        L97:
            p0.o r13 = p311p0.EnumC5632o.Cancel     // Catch: java.util.concurrent.CancellationException -> L30
            if (r14 != r13) goto La1
            r11.onCancel()     // Catch: java.util.concurrent.CancellationException -> L30
            kotlin.Unit r10 = kotlin.Unit.f62964a     // Catch: java.util.concurrent.CancellationException -> L30
            return r10
        La1:
            p0.o r13 = p311p0.EnumC5632o.Up     // Catch: java.util.concurrent.CancellationException -> L30
            if (r14 != r13) goto Lab
            r11.a()     // Catch: java.util.concurrent.CancellationException -> L30
            kotlin.Unit r10 = kotlin.Unit.f62964a     // Catch: java.util.concurrent.CancellationException -> L30
            return r10
        Lab:
            p0.o r13 = p311p0.EnumC5632o.Drag     // Catch: java.util.concurrent.CancellationException -> L30
            if (r14 != r13) goto Lb4
            long r12 = r12.f62968a     // Catch: java.util.concurrent.CancellationException -> L30
            r11.e(r12)     // Catch: java.util.concurrent.CancellationException -> L30
        Lb4:
            Ck.k0 r12 = new Ck.k0     // Catch: java.util.concurrent.CancellationException -> L30
            r13 = 7
            r12.<init>(r11, r13)     // Catch: java.util.concurrent.CancellationException -> L30
            r0.f67536a = r10     // Catch: java.util.concurrent.CancellationException -> L30
            r0.f67537b = r11     // Catch: java.util.concurrent.CancellationException -> L30
            r0.f67538c = r4     // Catch: java.util.concurrent.CancellationException -> L30
            r0.f67541f = r5     // Catch: java.util.concurrent.CancellationException -> L30
            java.lang.Object r14 = O.S.f(r10, r6, r12, r0)     // Catch: java.util.concurrent.CancellationException -> L30
            if (r14 != r1) goto Lc9
        Lc8:
            return r1
        Lc9:
            java.lang.Boolean r14 = (java.lang.Boolean) r14     // Catch: java.util.concurrent.CancellationException -> L30
            boolean r12 = r14.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L30
            if (r12 == 0) goto Lf7
            i1.o r10 = r10.R0()     // Catch: java.util.concurrent.CancellationException -> L30
            java.lang.Object r10 = r10.f59518a     // Catch: java.util.concurrent.CancellationException -> L30
            r12 = r10
            java.util.Collection r12 = (java.util.Collection) r12     // Catch: java.util.concurrent.CancellationException -> L30
            int r12 = r12.size()     // Catch: java.util.concurrent.CancellationException -> L30
            r13 = 0
        Ldf:
            if (r13 >= r12) goto Lf3
            java.lang.Object r14 = r10.get(r13)     // Catch: java.util.concurrent.CancellationException -> L30
            i1.x r14 = (p173i1.x) r14     // Catch: java.util.concurrent.CancellationException -> L30
            boolean r0 = Oc.c.f(r14)     // Catch: java.util.concurrent.CancellationException -> L30
            if (r0 == 0) goto Lf0
            r14.a()     // Catch: java.util.concurrent.CancellationException -> L30
        Lf0:
            int r13 = r13 + 1
            goto Ldf
        Lf3:
            r11.a()     // Catch: java.util.concurrent.CancellationException -> L30
            goto Lfa
        Lf7:
            r11.onCancel()     // Catch: java.util.concurrent.CancellationException -> L30
        Lfa:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Lfd:
            r11.onCancel()
            throw r10
    }

    public static final java.lang.Object c(p173i1.E r3, p311p0.InterfaceC5634q r4, p024b0.InterfaceC3024m1 r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            p0.m r0 = new p0.m
            p1.p1 r1 = r3.getViewConfiguration()
            r0.<init>(r1)
            p0.J$a r1 = new p0.J$a
            r2 = 0
            r1.<init>(r0, r4, r5, r2)
            java.lang.Object r3 = O.C1755i0.b(r3, r1, r6)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L18
            return r3
        L18:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    public static final java.lang.Object d(p173i1.InterfaceC5046c r9, p311p0.InterfaceC5634q r10, p311p0.C5630m r11, p173i1.C5058o r12, p150gi.a r13) {
            boolean r0 = r13 instanceof p311p0.K
            if (r0 == 0) goto L13
            r0 = r13
            p0.K r0 = (p311p0.K) r0
            int r1 = r0.f67530e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67530e = r1
            goto L18
        L13:
            p0.K r0 = new p0.K
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f67529d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f67530e
            r3 = 1
            r4 = 2
            r5 = 0
            if (r2 == 0) goto L47
            if (r2 == r3) goto L3d
            if (r2 != r4) goto L35
            kotlin.jvm.internal.B r9 = r0.f67528c
            p0.q r10 = r0.f67527b
            i1.c r11 = r0.f67526a
            p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L32
            goto Le6
        L32:
            r9 = move-exception
            goto L117
        L35:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3d:
            p0.q r10 = r0.f67527b
            i1.c r9 = r0.f67526a
            p020ai.r.b(r13)     // Catch: java.lang.Throwable -> L45
            goto L78
        L45:
            r9 = move-exception
            goto La6
        L47:
            p020ai.r.b(r13)
            java.lang.Object r13 = r12.f59518a
            java.lang.Object r13 = r13.get(r5)
            i1.x r13 = (p173i1.x) r13
            int r12 = r12.f59522e
            r12 = r12 & r3
            if (r12 == 0) goto Laa
            long r11 = r13.f59533c
            boolean r11 = r10.e(r11)
            if (r11 == 0) goto L11b
            r13.a()     // Catch: java.lang.Throwable -> L45
            long r11 = r13.f59531a     // Catch: java.lang.Throwable -> L45
            W.n r13 = new W.n     // Catch: java.lang.Throwable -> L45
            r2 = 12
            r13.<init>(r10, r2)     // Catch: java.lang.Throwable -> L45
            r0.f67526a = r9     // Catch: java.lang.Throwable -> L45
            r0.f67527b = r10     // Catch: java.lang.Throwable -> L45
            r0.f67530e = r3     // Catch: java.lang.Throwable -> L45
            java.lang.Object r13 = O.S.f(r9, r11, r13, r0)     // Catch: java.lang.Throwable -> L45
            if (r13 != r1) goto L78
            goto Le2
        L78:
            java.lang.Boolean r13 = (java.lang.Boolean) r13     // Catch: java.lang.Throwable -> L45
            boolean r11 = r13.booleanValue()     // Catch: java.lang.Throwable -> L45
            if (r11 == 0) goto La1
            i1.o r9 = r9.R0()     // Catch: java.lang.Throwable -> L45
            java.lang.Object r9 = r9.f59518a     // Catch: java.lang.Throwable -> L45
            r11 = r9
            java.util.Collection r11 = (java.util.Collection) r11     // Catch: java.lang.Throwable -> L45
            int r11 = r11.size()     // Catch: java.lang.Throwable -> L45
        L8d:
            if (r5 >= r11) goto La1
            java.lang.Object r12 = r9.get(r5)     // Catch: java.lang.Throwable -> L45
            i1.x r12 = (p173i1.x) r12     // Catch: java.lang.Throwable -> L45
            boolean r13 = Oc.c.f(r12)     // Catch: java.lang.Throwable -> L45
            if (r13 == 0) goto L9e
            r12.a()     // Catch: java.lang.Throwable -> L45
        L9e:
            int r5 = r5 + 1
            goto L8d
        La1:
            r10.a()
            goto L11b
        La6:
            r10.a()
            throw r9
        Laa:
            int r11 = r11.f67639b
            J3.k r12 = p0.E.a.f67503a
            if (r11 == r3) goto Lb8
            if (r11 == r4) goto Lb5
            J4.w1 r2 = p0.E.a.f67506d
            goto Lb9
        Lb5:
            J3.m r2 = p0.E.a.f67505c
            goto Lb9
        Lb8:
            r2 = r12
        Lb9:
            long r6 = r13.f59533c
            boolean r11 = r10.c(r6, r2, r11)
            if (r11 == 0) goto L11b
            kotlin.jvm.internal.B r11 = new kotlin.jvm.internal.B     // Catch: java.lang.Throwable -> L32
            r11.<init>()     // Catch: java.lang.Throwable -> L32
            boolean r12 = r2.equals(r12)     // Catch: java.lang.Throwable -> L32
            r12 = r12 ^ r3
            r11.f62965a = r12     // Catch: java.lang.Throwable -> L32
            long r12 = r13.f59531a     // Catch: java.lang.Throwable -> L32
            O.x r3 = new O.x     // Catch: java.lang.Throwable -> L32
            r3.<init>(r10, r2, r11)     // Catch: java.lang.Throwable -> L32
            r0.f67526a = r9     // Catch: java.lang.Throwable -> L32
            r0.f67527b = r10     // Catch: java.lang.Throwable -> L32
            r0.f67528c = r11     // Catch: java.lang.Throwable -> L32
            r0.f67530e = r4     // Catch: java.lang.Throwable -> L32
            java.lang.Object r13 = O.S.f(r9, r12, r3, r0)     // Catch: java.lang.Throwable -> L32
            if (r13 != r1) goto Le3
        Le2:
            return r1
        Le3:
            r8 = r11
            r11 = r9
            r9 = r8
        Le6:
            java.lang.Boolean r13 = (java.lang.Boolean) r13     // Catch: java.lang.Throwable -> L32
            boolean r12 = r13.booleanValue()     // Catch: java.lang.Throwable -> L32
            if (r12 == 0) goto L113
            boolean r9 = r9.f62965a     // Catch: java.lang.Throwable -> L32
            if (r9 == 0) goto L113
            i1.o r9 = r11.R0()     // Catch: java.lang.Throwable -> L32
            java.lang.Object r9 = r9.f59518a     // Catch: java.lang.Throwable -> L32
            r11 = r9
            java.util.Collection r11 = (java.util.Collection) r11     // Catch: java.lang.Throwable -> L32
            int r11 = r11.size()     // Catch: java.lang.Throwable -> L32
        Lff:
            if (r5 >= r11) goto L113
            java.lang.Object r12 = r9.get(r5)     // Catch: java.lang.Throwable -> L32
            i1.x r12 = (p173i1.x) r12     // Catch: java.lang.Throwable -> L32
            boolean r13 = Oc.c.f(r12)     // Catch: java.lang.Throwable -> L32
            if (r13 == 0) goto L110
            r12.a()     // Catch: java.lang.Throwable -> L32
        L110:
            int r5 = r5 + 1
            goto Lff
        L113:
            r10.a()
            goto L11b
        L117:
            r10.a()
            throw r9
        L11b:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }

    public static final java.lang.Object e(p173i1.InterfaceC5046c r11, p024b0.InterfaceC3024m1 r12, p173i1.C5058o r13, p150gi.a r14) {
            boolean r0 = r14 instanceof p311p0.L
            if (r0 == 0) goto L13
            r0 = r14
            p0.L r0 = (p311p0.L) r0
            int r1 = r0.f67535e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f67535e = r1
            goto L18
        L13:
            p0.L r0 = new p0.L
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f67534d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f67535e
            r3 = 0
            r4 = 1
            r5 = 2
            if (r2 == 0) goto L48
            if (r2 == r4) goto L3b
            if (r2 != r5) goto L33
            b0.m1 r12 = r0.f67532b
            i1.c r11 = r0.f67531a
            p020ai.r.b(r14)     // Catch: java.util.concurrent.CancellationException -> L30
            goto La3
        L30:
            r11 = move-exception
            goto Ld6
        L33:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3b:
            i1.x r11 = r0.f67533c
            b0.m1 r12 = r0.f67532b
            i1.c r13 = r0.f67531a
            p020ai.r.b(r14)     // Catch: java.util.concurrent.CancellationException -> L30
            r10 = r13
            r13 = r11
            r11 = r10
            goto L64
        L48:
            p020ai.r.b(r14)
            java.lang.Object r13 = r13.f59518a     // Catch: java.util.concurrent.CancellationException -> L30
            java.lang.Object r13 = p042bi.v.b0(r13)     // Catch: java.util.concurrent.CancellationException -> L30
            i1.x r13 = (p173i1.x) r13     // Catch: java.util.concurrent.CancellationException -> L30
            long r6 = r13.f59531a     // Catch: java.util.concurrent.CancellationException -> L30
            r0.f67531a = r11     // Catch: java.util.concurrent.CancellationException -> L30
            r0.f67532b = r12     // Catch: java.util.concurrent.CancellationException -> L30
            r0.f67533c = r13     // Catch: java.util.concurrent.CancellationException -> L30
            r0.f67535e = r4     // Catch: java.util.concurrent.CancellationException -> L30
            java.lang.Object r14 = O.S.c(r11, r6, r0)     // Catch: java.util.concurrent.CancellationException -> L30
            if (r14 != r1) goto L64
            goto La2
        L64:
            i1.x r14 = (p173i1.x) r14     // Catch: java.util.concurrent.CancellationException -> L30
            if (r14 == 0) goto Ld3
            long r6 = r14.f59533c     // Catch: java.util.concurrent.CancellationException -> L30
            p1.p1 r2 = r11.getViewConfiguration()     // Catch: java.util.concurrent.CancellationException -> L30
            int r8 = r13.f59539i     // Catch: java.util.concurrent.CancellationException -> L30
            float r2 = O.S.i(r2, r8)     // Catch: java.util.concurrent.CancellationException -> L30
            long r8 = r13.f59533c     // Catch: java.util.concurrent.CancellationException -> L30
            long r8 = U0.c.e(r8, r6)     // Catch: java.util.concurrent.CancellationException -> L30
            float r13 = U0.c.c(r8)     // Catch: java.util.concurrent.CancellationException -> L30
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 >= 0) goto L83
            goto L84
        L83:
            r4 = r3
        L84:
            if (r4 == 0) goto Ld3
            J3.m r13 = p0.E.a.f67505c     // Catch: java.util.concurrent.CancellationException -> L30
            r12.c(r6, r13)     // Catch: java.util.concurrent.CancellationException -> L30
            long r13 = r14.f59531a     // Catch: java.util.concurrent.CancellationException -> L30
            Ck.j0 r2 = new Ck.j0     // Catch: java.util.concurrent.CancellationException -> L30
            r4 = 4
            r2.<init>(r12, r4)     // Catch: java.util.concurrent.CancellationException -> L30
            r0.f67531a = r11     // Catch: java.util.concurrent.CancellationException -> L30
            r0.f67532b = r12     // Catch: java.util.concurrent.CancellationException -> L30
            r4 = 0
            r0.f67533c = r4     // Catch: java.util.concurrent.CancellationException -> L30
            r0.f67535e = r5     // Catch: java.util.concurrent.CancellationException -> L30
            java.lang.Object r14 = O.S.f(r11, r13, r2, r0)     // Catch: java.util.concurrent.CancellationException -> L30
            if (r14 != r1) goto La3
        La2:
            return r1
        La3:
            java.lang.Boolean r14 = (java.lang.Boolean) r14     // Catch: java.util.concurrent.CancellationException -> L30
            boolean r13 = r14.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L30
            if (r13 == 0) goto Ld0
            i1.o r11 = r11.R0()     // Catch: java.util.concurrent.CancellationException -> L30
            java.lang.Object r11 = r11.f59518a     // Catch: java.util.concurrent.CancellationException -> L30
            r13 = r11
            java.util.Collection r13 = (java.util.Collection) r13     // Catch: java.util.concurrent.CancellationException -> L30
            int r13 = r13.size()     // Catch: java.util.concurrent.CancellationException -> L30
        Lb8:
            if (r3 >= r13) goto Lcc
            java.lang.Object r14 = r11.get(r3)     // Catch: java.util.concurrent.CancellationException -> L30
            i1.x r14 = (p173i1.x) r14     // Catch: java.util.concurrent.CancellationException -> L30
            boolean r0 = Oc.c.f(r14)     // Catch: java.util.concurrent.CancellationException -> L30
            if (r0 == 0) goto Lc9
            r14.a()     // Catch: java.util.concurrent.CancellationException -> L30
        Lc9:
            int r3 = r3 + 1
            goto Lb8
        Lcc:
            r12.a()     // Catch: java.util.concurrent.CancellationException -> L30
            goto Ld3
        Ld0:
            r12.onCancel()     // Catch: java.util.concurrent.CancellationException -> L30
        Ld3:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Ld6:
            r12.onCancel()
            throw r11
    }
}
