package R1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends O0.i.c implements T0.z, android.view.ViewTreeObserver.OnGlobalFocusChangeListener {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public android.view.View f16410L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public android.view.ViewTreeObserver f16411M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final R1.l.a f16412Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final R1.l.b f16413T;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<T0.InterfaceC2340h, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ R1.l f16414a;

        public a(R1.l r1) {
                r0 = this;
                r0.f16414a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(T0.InterfaceC2340h r11) {
                r10 = this;
                T0.h r11 = (T0.InterfaceC2340h) r11
                R1.l r10 = r10.f16414a
                android.view.View r0 = R1.j.a(r10)
                boolean r1 = r0.isFocused()
                if (r1 != 0) goto L68
                boolean r1 = r0.hasFocus()
                if (r1 != 0) goto L68
                o1.q0 r1 = p291o1.C5571k.h(r10)
                T0.r r1 = r1.getFocusOwner()
                android.view.View r10 = p291o1.C5573l.a(r10)
                int r2 = r11.b()
                java.lang.Integer r2 = T0.C2343k.c(r2)
                r3 = 2
                int[] r4 = new int[r3]
                r10.getLocationOnScreen(r4)
                int[] r10 = new int[r3]
                r0.getLocationOnScreen(r10)
                U0.d r1 = r1.q()
                if (r1 != 0) goto L3b
                r10 = 0
                goto L5f
            L3b:
                android.graphics.Rect r3 = new android.graphics.Rect
                float r5 = r1.f21745a
                int r5 = (int) r5
                r6 = 0
                r7 = r4[r6]
                int r5 = r5 + r7
                r6 = r10[r6]
                int r5 = r5 - r6
                float r8 = r1.f21746b
                int r8 = (int) r8
                r9 = 1
                r4 = r4[r9]
                int r8 = r8 + r4
                r10 = r10[r9]
                int r8 = r8 - r10
                float r9 = r1.f21747c
                int r9 = (int) r9
                int r9 = r9 + r7
                int r9 = r9 - r6
                float r1 = r1.f21748d
                int r1 = (int) r1
                int r1 = r1 + r4
                int r1 = r1 - r10
                r3.<init>(r5, r8, r9, r1)
                r10 = r3
            L5f:
                boolean r10 = T0.C2343k.b(r0, r2, r10)
                if (r10 != 0) goto L68
                r11.a()
            L68:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<T0.InterfaceC2340h, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ R1.l f16415a;

        public b(R1.l r1) {
                r0 = this;
                r0.f16415a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(T0.InterfaceC2340h r1) {
                r0 = this;
                T0.h r1 = (T0.InterfaceC2340h) r1
                R1.l r0 = r0.f16415a
                R1.j.a(r0)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public l() {
            r1 = this;
            r1.<init>()
            R1.l$a r0 = new R1.l$a
            r0.<init>(r1)
            r1.f16412Q = r0
            R1.l$b r0 = new R1.l$b
            r0.<init>(r1)
            r1.f16413T = r0
            return
    }

    @Override // O0.i.c
    public final void j2() {
            r1 = this;
            android.view.View r0 = p291o1.C5573l.a(r1)
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            r1.f16411M = r0
            r0.addOnGlobalFocusChangeListener(r1)
            return
    }

    @Override // O0.i.c
    public final void k2() {
            r2 = this;
            android.view.ViewTreeObserver r0 = r2.f16411M
            if (r0 == 0) goto Ld
            boolean r1 = r0.isAlive()
            if (r1 == 0) goto Ld
            r0.removeOnGlobalFocusChangeListener(r2)
        Ld:
            r0 = 0
            r2.f16411M = r0
            android.view.View r1 = p291o1.C5573l.a(r2)
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            r1.removeOnGlobalFocusChangeListener(r2)
            r2.f16410L = r0
            return
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(android.view.View r7, android.view.View r8) {
            r6 = this;
            o1.E r0 = p291o1.C5571k.g(r6)
            androidx.compose.ui.platform.a r0 = r0.f66468L
            if (r0 != 0) goto La
            goto L88
        La:
            android.view.View r0 = R1.j.a(r6)
            o1.q0 r1 = p291o1.C5571k.h(r6)
            T0.r r1 = r1.getFocusOwner()
            o1.q0 r2 = p291o1.C5571k.h(r6)
            r3 = 1
            r4 = 0
            if (r7 == 0) goto L37
            boolean r5 = r7.equals(r2)
            if (r5 != 0) goto L37
            android.view.ViewParent r7 = r7.getParent()
        L28:
            if (r7 == 0) goto L37
            android.view.ViewParent r5 = r0.getParent()
            if (r7 != r5) goto L32
            r7 = r3
            goto L38
        L32:
            android.view.ViewParent r7 = r7.getParent()
            goto L28
        L37:
            r7 = r4
        L38:
            if (r8 == 0) goto L52
            boolean r2 = r8.equals(r2)
            if (r2 != 0) goto L52
            android.view.ViewParent r2 = r8.getParent()
        L44:
            if (r2 == 0) goto L52
            android.view.ViewParent r5 = r0.getParent()
            if (r2 != r5) goto L4d
            goto L53
        L4d:
            android.view.ViewParent r2 = r2.getParent()
            goto L44
        L52:
            r3 = r4
        L53:
            if (r7 == 0) goto L5a
            if (r3 == 0) goto L5a
            r6.f16410L = r8
            return
        L5a:
            if (r3 == 0) goto L70
            r6.f16410L = r8
            T0.J r6 = r6.r2()
            T0.H r7 = r6.w2()
            boolean r7 = r7.e()
            if (r7 != 0) goto L88
            T0.K.e(r6)
            return
        L70:
            r8 = 0
            if (r7 == 0) goto L89
            r6.f16410L = r8
            T0.J r6 = r6.r2()
            T0.H r6 = r6.w2()
            boolean r6 = r6.a()
            if (r6 == 0) goto L88
            r6 = 8
            r1.r(r6, r4, r4)
        L88:
            return
        L89:
            r6.f16410L = r8
            return
    }

    public final T0.J r2() {
            r9 = this;
            O0.i$c r0 = r9.f14367a
            boolean r0 = r0.f14366H
            if (r0 != 0) goto Lb
            java.lang.String r0 = "visitLocalDescendants called on an unattached node"
            p234l1.a.b(r0)
        Lb:
            O0.i$c r9 = r9.f14367a
            int r0 = r9.f14370d
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L70
            O0.i$c r9 = r9.f14372f
            r0 = 0
            r1 = r0
        L17:
            if (r9 == 0) goto L70
            int r2 = r9.f14369c
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L6d
            r2 = 0
            r3 = r9
            r4 = r2
        L22:
            if (r3 == 0) goto L6d
            boolean r5 = r3 instanceof T0.J
            r6 = 1
            if (r5 == 0) goto L30
            T0.J r3 = (T0.J) r3
            if (r1 == 0) goto L2e
            return r3
        L2e:
            r1 = r6
            goto L68
        L30:
            int r5 = r3.f14369c
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L68
            boolean r5 = r3 instanceof p291o1.AbstractC5575m
            if (r5 == 0) goto L68
            r5 = r3
            o1.m r5 = (p291o1.AbstractC5575m) r5
            O0.i$c r5 = r5.f66782M
            r7 = r0
        L40:
            if (r5 == 0) goto L65
            int r8 = r5.f14369c
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L62
            int r7 = r7 + 1
            if (r7 != r6) goto L4e
            r3 = r5
            goto L62
        L4e:
            if (r4 != 0) goto L59
            B0.c r4 = new B0.c
            r8 = 16
            O0.i$c[] r8 = new O0.i.c[r8]
            r4.<init>(r0, r8)
        L59:
            if (r3 == 0) goto L5f
            r4.e(r3)
            r3 = r2
        L5f:
            r4.e(r5)
        L62:
            O0.i$c r5 = r5.f14372f
            goto L40
        L65:
            if (r7 != r6) goto L68
            goto L22
        L68:
            O0.i$c r3 = p291o1.C5571k.b(r4)
            goto L22
        L6d:
            O0.i$c r9 = r9.f14372f
            goto L17
        L70:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "Could not find focus target of embedded view wrapper"
            r9.<init>(r0)
            throw r9
    }

    @Override // T0.z
    public final void x1(T0.v r2) {
            r1 = this;
            r0 = 0
            r2.b(r0)
            R1.l$a r0 = r1.f16412Q
            r2.a(r0)
            R1.l$b r1 = r1.f16413T
            r2.c(r1)
            return
    }
}
