package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ba.j0 f1143a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f1144b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f1145c = 0.0f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.scaffold.FloatingElement$connectActionToListScroll$1$1", f = "FloatingElement.kt", l = {399}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f1147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ U.L f1148c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Qj.j0<java.lang.Boolean> f1149d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f1150e;

        /* JADX INFO: renamed from: Ba.j0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0015a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.j0<java.lang.Boolean> f1151a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f1152b;

            public C0015a(Qj.j0<java.lang.Boolean> r1, int r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f1151a = r1
                    r0.f1152b = r2
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    java.lang.Integer r2 = (java.lang.Integer) r2
                    if (r2 != 0) goto L5
                    goto Lf
                L5:
                    int r2 = r2.intValue()
                    int r0 = r1.f1152b
                    if (r2 != r0) goto Lf
                    r2 = 1
                    goto L10
                Lf:
                    r2 = 0
                L10:
                    java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                    Qj.j0<java.lang.Boolean> r1 = r1.f1151a
                    java.lang.Object r1 = r1.emit(r2, r3)
                    fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                    if (r1 != r2) goto L1f
                    return r1
                L1f:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public a(boolean r1, U.L r2, Qj.j0<java.lang.Boolean> r3, int r4, kotlin.coroutines.Continuation<? super Ba.j0.a> r5) {
                r0 = this;
                r0.f1147b = r1
                r0.f1148c = r2
                r0.f1149d = r3
                r0.f1150e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                Ba.j0$a r0 = new Ba.j0$a
                boolean r1 = r6.f1147b
                U.L r2 = r6.f1148c
                Qj.j0<java.lang.Boolean> r3 = r6.f1149d
                int r4 = r6.f1150e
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
                Ba.j0$a r0 = (Ba.j0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f1146a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L37
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                Ba.i0 r6 = new Ba.i0
                boolean r1 = r5.f1147b
                U.L r3 = r5.f1148c
                r6.<init>(r3, r1)
                Qj.m0 r6 = C4.f.l(r6)
                Ba.j0$a$a r1 = new Ba.j0$a$a
                Qj.j0<java.lang.Boolean> r3 = r5.f1149d
                int r4 = r5.f1150e
                r1.<init>(r3, r4)
                r5.f1146a = r2
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L37
                return r0
            L37:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
                r0 = this;
                return
        }
    }

    static {
            Ba.j0 r0 = new Ba.j0
            r0.<init>()
            Ba.j0.f1143a = r0
            r0 = 1057803469(0x3f0ccccd, float:0.55)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            ui.a r1 = new ui.a
            r2 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            r1.<init>(r2, r3)
            java.lang.Comparable r0 = p425ui.j.k(r0, r1)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            Ba.j0.f1144b = r0
            r0 = 1058642330(0x3f19999a, float:0.6)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            ui.a r1 = new ui.a
            r1.<init>(r2, r3)
            java.lang.Comparable r0 = p425ui.j.k(r0, r1)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            Ba.j0.f1145c = r0
            return
    }

    public static final void c(android.graphics.drawable.LayerDrawable r6, Ba.l0 r7) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "scheme"
            kotlin.jvm.internal.l.g(r7, r0)
            r0 = 2131362071(0x7f0a0117, float:1.8343912E38)
            android.graphics.drawable.Drawable r0 = r6.findDrawableByLayerId(r0)
            r1 = 0
            if (r0 == 0) goto L19
            android.graphics.drawable.Drawable r0 = r0.mutate()
            goto L1a
        L19:
            r0 = r1
        L1a:
            boolean r2 = r0 instanceof android.graphics.drawable.GradientDrawable
            if (r2 == 0) goto L21
            android.graphics.drawable.GradientDrawable r0 = (android.graphics.drawable.GradientDrawable) r0
            goto L22
        L21:
            r0 = r1
        L22:
            boolean r2 = r7.f1161a
            if (r2 == 0) goto L29
            float r3 = Ba.j0.f1145c
            goto L2b
        L29:
            float r3 = Ba.j0.f1144b
        L2b:
            r4 = 255(0xff, float:3.57E-43)
            float r4 = (float) r4
            float r3 = r3 * r4
            int r3 = p347qi.a.b(r3)
            Ba.l0 r4 = Ba.l0.f1160c
            boolean r4 = r7.equals(r4)
            r5 = 2131363677(0x7f0a075d, float:1.834717E38)
            if (r4 == 0) goto L63
            android.content.Context r2 = com.apple.android.music.U.a()
            r4 = 2131232366(0x7f08066e, float:1.808084E38)
            android.graphics.drawable.Drawable r2 = r2.getDrawable(r4)
            boolean r4 = r2 instanceof android.graphics.drawable.GradientDrawable
            if (r4 == 0) goto L50
            android.graphics.drawable.GradientDrawable r2 = (android.graphics.drawable.GradientDrawable) r2
            goto L51
        L50:
            r2 = r1
        L51:
            if (r2 == 0) goto L59
            h(r2, r3)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            goto L5a
        L59:
            r2 = r1
        L5a:
            r6.setDrawableByLayerId(r5, r2)
            if (r0 == 0) goto L9c
            r0.setColorFilter(r1)
            goto L9c
        L63:
            if (r2 == 0) goto L69
            r2 = 2131232367(0x7f08066f, float:1.8080841E38)
            goto L6c
        L69:
            r2 = 2131232368(0x7f080670, float:1.8080843E38)
        L6c:
            android.content.Context r4 = com.apple.android.music.U.a()
            android.graphics.drawable.Drawable r2 = r4.getDrawable(r2)
            boolean r4 = r2 instanceof android.graphics.drawable.GradientDrawable
            if (r4 == 0) goto L7b
            android.graphics.drawable.GradientDrawable r2 = (android.graphics.drawable.GradientDrawable) r2
            goto L7c
        L7b:
            r2 = r1
        L7c:
            if (r2 == 0) goto L84
            h(r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            r1 = r2
        L84:
            r6.setDrawableByLayerId(r5, r1)
            android.graphics.ColorMatrix r6 = new android.graphics.ColorMatrix
            r6.<init>()
            r1 = 1074580685(0x400ccccd, float:2.2)
            r6.setSaturation(r1)
            if (r0 == 0) goto L9c
            android.graphics.ColorMatrixColorFilter r1 = new android.graphics.ColorMatrixColorFilter
            r1.<init>(r6)
            r0.setColorFilter(r1)
        L9c:
            if (r0 == 0) goto Lad
            oi.a<java.lang.Integer> r6 = r7.f1162b
            java.lang.Object r6 = r6.invoke()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r0.setColor(r6)
        Lad:
            if (r0 == 0) goto Lb2
            h(r0, r3)
        Lb2:
            return
    }

    public static O0.i d(O0.i r2, Ba.l0 r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 == 0) goto L19
            Ba.l0 r0 = Ba.l0.f1160c
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L19
            Ba.c0 r0 = new Ba.c0
            r1 = 0
            r0.<init>(r3, r1)
            O0.i r2 = S0.l.a(r2, r0)
        L19:
            return r2
    }

    public static void h(android.graphics.drawable.GradientDrawable r1, int r2) {
            r1.mutate()
            android.content.res.ColorStateList r0 = r1.getColor()
            if (r0 == 0) goto Le
            android.content.res.ColorStateList r2 = r0.withAlpha(r2)
            goto Lf
        Le:
            r2 = 0
        Lf:
            r1.setColor(r2)
            return
    }

    public final void a(p506z0.InterfaceC6988n r14, int r15) {
            r13 = this;
            r0 = 0
            r1 = -232015918(0xfffffffff22bb7d2, float:-3.4012264E30)
            z0.q r5 = r14.i(r1)
            r14 = r15 & 1
            if (r14 != 0) goto L18
            boolean r14 = r5.j()
            if (r14 != 0) goto L13
            goto L18
        L13:
            r5.I()
            goto L195
        L18:
            r14 = -351148074(0xffffffffeb11e7d6, float:-1.7638906E26)
            r5.P(r14)
            z0.J r14 = p110f.g.f57458a
            java.lang.Object r14 = r5.y(r14)
            android.app.Activity r14 = (android.app.Activity) r14
            boolean r1 = r14 instanceof p089e.i
            r8 = 0
            if (r1 == 0) goto L1a3
            androidx.lifecycle.g0 r14 = (androidx.lifecycle.g0) r14
            boolean r1 = r14 instanceof androidx.lifecycle.InterfaceC2919q
            if (r1 == 0) goto L39
            r1 = r14
            androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
            s3.a r1 = r1.getDefaultViewModelCreationExtras()
            goto L3b
        L39:
            s3.a$a r1 = p374s3.a.C0822a.f75177b
        L3b:
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.MainActivityViewModel> r3 = com.apple.android.music.common.MainActivityViewModel.class
            vi.d r2 = r2.b(r3)
            androidx.lifecycle.b0 r14 = p393t3.b.a(r2, r14, r1, r5)
            r5.Y(r0)
            com.apple.android.music.common.MainActivityViewModel r14 = (com.apple.android.music.common.MainActivityViewModel) r14
            androidx.lifecycle.MutableLiveData r1 = r14.isBottomGradientVisible()
            z0.t0 r1 = com.apple.android.music.library3.librarypin.j.g(r1, r5)
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            r9 = 1065353216(0x3f800000, float:1.0)
            r10 = 0
            if (r1 == 0) goto L67
            r2 = r9
            goto L68
        L67:
            r2 = r10
        L68:
            r1 = 1128792064(0x43480000, float:200.0)
            r3 = 5
            I.l0 r3 = I.C1251m.e(r10, r1, r8, r3)
            android.util.Property r1 = android.view.View.ALPHA
            java.lang.String r4 = r1.getName()
            java.lang.String r1 = "getName(...)"
            kotlin.jvm.internal.l.f(r4, r1)
            r6 = 48
            r7 = 20
            z0.D1 r1 = I.C1239g.b(r2, r3, r4, r5, r6, r7)
            androidx.lifecycle.MutableLiveData r2 = r14.getLiveNavTabsHeight()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r4 = 48
            z0.t0 r2 = com.apple.android.music.library3.librarypin.j.f(r2, r3, r5, r4)
            java.util.WeakHashMap<android.view.View, S.w1> r3 = S.w1.f18866x
            S.w1 r3 = S.w1.a.c(r5)
            S.b r3 = r3.f18871e
            S.m0 r3 = S.x1.b(r3, r5)
            float r3 = r3.a()
            java.lang.Object r6 = r2.getValue()
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            if (r6 <= 0) goto Lc9
            r6 = 1680271632(0x6426e910, float:1.2315814E22)
            r5.P(r6)
            java.lang.Object r2 = r2.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.String r6 = "BottomGradient$lambda$18(...)"
            kotlin.jvm.internal.l.f(r2, r6)
            int r2 = r2.intValue()
            float r2 = com.apple.android.music.utils.ExtensionsKt.v(r5, r2)
            r5.Y(r0)
            goto Ld9
        Lc9:
            r2 = 1680326409(0x6427bf09, float:1.2377487E22)
            r5.P(r2)
            r2 = 2131166688(0x7f0705e0, float:1.7947628E38)
            float r2 = E1.M.f(r5, r2)
            r5.Y(r0)
        Ld9:
            float r6 = (float) r0
            int r7 = O1.f.a(r3, r6)
            if (r7 <= 0) goto Le2
            float r6 = r3 + r2
        Le2:
            androidx.lifecycle.MutableLiveData r2 = r14.getMusicContentContainerGradientsBaseColor()
            r3 = 2131099697(0x7f060031, float:1.7811755E38)
            long r11 = p411u1.a.a(r5, r3)
            int r3 = F3.m.L(r11)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            z0.t0 r2 = com.apple.android.music.library3.librarypin.j.f(r2, r3, r5, r0)
            androidx.lifecycle.MutableLiveData r14 = r14.getMusicContentContainerBottomGradientOverlayColor()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            z0.t0 r14 = com.apple.android.music.library3.librarypin.j.f(r14, r3, r5, r4)
            java.lang.Object r2 = r2.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.String r3 = "BottomGradient$lambda$19(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            int r2 = r2.intValue()
            long r2 = F3.m.c(r2)
            java.lang.Object r14 = r14.getValue()
            java.lang.Integer r14 = (java.lang.Integer) r14
            java.lang.String r4 = "BottomGradient$lambda$20(...)"
            kotlin.jvm.internal.l.f(r14, r4)
            int r14 = r14.intValue()
            long r11 = F3.m.c(r14)
            long r2 = F3.m.A(r11, r2)
            java.lang.Float r14 = java.lang.Float.valueOf(r10)
            long r11 = V0.C2558y.f23310h
            V0.y r4 = new V0.y
            r4.<init>(r11)
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r14, r4)
            java.lang.Float r14 = java.lang.Float.valueOf(r9)
            V0.y r4 = new V0.y
            r4.<init>(r2)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r14, r4)
            kotlin.Pair[] r14 = new kotlin.Pair[]{r7, r2}
            O0.i$a r2 = O0.i.a.f14365a
            O0.i r2 = S.C2062f1.e(r2, r9)
            O0.i r2 = S.C2062f1.i(r2, r6)
            r3 = -638486337(0xffffffffd9f178bf, float:-8.496029E15)
            r5.P(r3)
            boolean r3 = r5.O(r1)
            java.lang.Object r4 = r5.A()
            if (r3 != 0) goto L16f
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r3) goto L177
        L16f:
            Ba.a0 r4 = new Ba.a0
            r4.<init>(r1, r0)
            r5.t(r4)
        L177:
            oi.l r4 = (p308oi.l) r4
            r5.Y(r0)
            O0.i r1 = V0.L.a(r2, r4)
            r2 = 2
            java.lang.Object[] r14 = java.util.Arrays.copyOf(r14, r2)
            kotlin.Pair[] r14 = (kotlin.Pair[]) r14
            r2 = 14
            V0.S r14 = V0.AbstractC2555v.a.h(r14, r10, r10, r2)
            r2 = 6
            O0.i r14 = K.C1565w.a(r1, r14, r8, r2)
            S.C2076l.a(r14, r5, r0)
        L195:
            z0.S0 r14 = r5.a0()
            if (r14 == 0) goto L1a2
            Ba.b0 r0 = new Ba.b0
            r0.<init>(r13, r15)
            r14.f85921d = r0
        L1a2:
            return
        L1a3:
            android.content.ActivityNotFoundException r13 = new android.content.ActivityNotFoundException
            if (r14 == 0) goto L1ab
            java.lang.String r8 = C3.C0984b.f(r14)
        L1ab:
            java.lang.String r14 = "Activity ("
            java.lang.String r15 = ") is not a ViewModelStoreOwner"
            java.lang.String r14 = F9.j.c(r14, r8, r15)
            r13.<init>(r14)
            throw r13
    }

    public final void b(p506z0.InterfaceC6988n r13, int r14) {
            r12 = this;
            r0 = 1224811524(0x49012404, float:528960.25)
            z0.q r4 = r13.i(r0)
            r13 = r14 & 1
            if (r13 != 0) goto L17
            boolean r13 = r4.j()
            if (r13 != 0) goto L12
            goto L17
        L12:
            r4.I()
            goto L157
        L17:
            r13 = -351148074(0xffffffffeb11e7d6, float:-1.7638906E26)
            r4.P(r13)
            z0.J r13 = p110f.g.f57458a
            java.lang.Object r13 = r4.y(r13)
            android.app.Activity r13 = (android.app.Activity) r13
            boolean r0 = r13 instanceof p089e.i
            r7 = 0
            if (r0 == 0) goto L166
            androidx.lifecycle.g0 r13 = (androidx.lifecycle.g0) r13
            boolean r0 = r13 instanceof androidx.lifecycle.InterfaceC2919q
            if (r0 == 0) goto L38
            r0 = r13
            androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
            s3.a r0 = r0.getDefaultViewModelCreationExtras()
            goto L3a
        L38:
            s3.a$a r0 = p374s3.a.C0822a.f75177b
        L3a:
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.MainActivityViewModel> r2 = com.apple.android.music.common.MainActivityViewModel.class
            vi.d r1 = r1.b(r2)
            androidx.lifecycle.b0 r13 = p393t3.b.a(r1, r13, r0, r4)
            r0 = 0
            r4.Y(r0)
            com.apple.android.music.common.MainActivityViewModel r13 = (com.apple.android.music.common.MainActivityViewModel) r13
            androidx.lifecycle.MutableLiveData r1 = r13.isTopGradientVisible()
            z0.t0 r1 = com.apple.android.music.library3.librarypin.j.g(r1, r4)
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            r8 = 1065353216(0x3f800000, float:1.0)
            r9 = 0
            if (r1 == 0) goto L67
            r1 = r8
            goto L68
        L67:
            r1 = r9
        L68:
            r2 = 1128792064(0x43480000, float:200.0)
            r3 = 5
            I.l0 r2 = I.C1251m.e(r9, r2, r7, r3)
            android.util.Property r3 = android.view.View.ALPHA
            java.lang.String r3 = r3.getName()
            java.lang.String r5 = "getName(...)"
            kotlin.jvm.internal.l.f(r3, r5)
            r5 = 48
            r6 = 20
            z0.D1 r1 = I.C1239g.b(r1, r2, r3, r4, r5, r6)
            androidx.lifecycle.MutableLiveData r2 = r13.getLiveStatusBarHeight()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            z0.t0 r2 = com.apple.android.music.library3.librarypin.j.f(r2, r3, r4, r5)
            java.lang.Object r2 = r2.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.String r3 = "TopGradient$lambda$10(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            int r2 = r2.intValue()
            float r2 = com.apple.android.music.utils.ExtensionsKt.v(r4, r2)
            r3 = 2
            float r6 = (float) r3
            float r2 = r2 * r6
            androidx.lifecycle.MutableLiveData r6 = r13.getMusicContentContainerGradientsBaseColor()
            r10 = 2131099697(0x7f060031, float:1.7811755E38)
            long r10 = p411u1.a.a(r4, r10)
            int r10 = F3.m.L(r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            z0.t0 r6 = com.apple.android.music.library3.librarypin.j.f(r6, r10, r4, r0)
            androidx.lifecycle.MutableLiveData r13 = r13.getMusicContentContainerTopGradientOverlayColor()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            z0.t0 r13 = com.apple.android.music.library3.librarypin.j.f(r13, r10, r4, r5)
            java.lang.Object r5 = r6.getValue()
            java.lang.Integer r5 = (java.lang.Integer) r5
            java.lang.String r6 = "TopGradient$lambda$11(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            int r5 = r5.intValue()
            long r5 = F3.m.c(r5)
            java.lang.Object r13 = r13.getValue()
            java.lang.Integer r13 = (java.lang.Integer) r13
            java.lang.String r10 = "TopGradient$lambda$12(...)"
            kotlin.jvm.internal.l.f(r13, r10)
            int r13 = r13.intValue()
            long r10 = F3.m.c(r13)
            long r5 = F3.m.A(r10, r5)
            java.lang.Float r13 = java.lang.Float.valueOf(r9)
            V0.y r10 = new V0.y
            r10.<init>(r5)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r13, r10)
            java.lang.Float r13 = java.lang.Float.valueOf(r8)
            long r10 = V0.C2558y.f23310h
            V0.y r6 = new V0.y
            r6.<init>(r10)
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r13, r6)
            kotlin.Pair[] r13 = new kotlin.Pair[]{r5, r10}
            O0.i$a r5 = O0.i.a.f14365a
            O0.i r5 = S.C2062f1.e(r5, r8)
            O0.i r2 = S.C2062f1.i(r5, r2)
            r5 = -668957605(0xffffffffd820845b, float:-7.059613E14)
            r4.P(r5)
            boolean r5 = r4.O(r1)
            java.lang.Object r6 = r4.A()
            if (r5 != 0) goto L131
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r5) goto L13a
        L131:
            Ba.W r6 = new Ba.W
            r5 = 0
            r6.<init>(r1, r5)
            r4.t(r6)
        L13a:
            oi.l r6 = (p308oi.l) r6
            r4.Y(r0)
            O0.i r1 = V0.L.a(r2, r6)
            java.lang.Object[] r13 = java.util.Arrays.copyOf(r13, r3)
            kotlin.Pair[] r13 = (kotlin.Pair[]) r13
            r2 = 14
            V0.S r13 = V0.AbstractC2555v.a.h(r13, r9, r9, r2)
            r2 = 6
            O0.i r13 = K.C1565w.a(r1, r13, r7, r2)
            S.C2076l.a(r13, r4, r0)
        L157:
            z0.S0 r13 = r4.a0()
            if (r13 == 0) goto L165
            Ba.Z r0 = new Ba.Z
            r1 = 0
            r0.<init>(r14, r1, r12)
            r13.f85921d = r0
        L165:
            return
        L166:
            android.content.ActivityNotFoundException r12 = new android.content.ActivityNotFoundException
            if (r13 == 0) goto L16e
            java.lang.String r7 = C3.C0984b.f(r13)
        L16e:
            java.lang.String r13 = "Activity ("
            java.lang.String r14 = ") is not a ViewModelStoreOwner"
            java.lang.String r13 = F9.j.c(r13, r7, r14)
            r12.<init>(r13)
            throw r12
    }

    @android.annotation.SuppressLint({"ComposableNaming"})
    public final void e(U.L r18, int r19, boolean r20, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r21, p506z0.InterfaceC6988n r22, int r23) {
            r17 = this;
            r2 = r18
            r6 = r21
            r7 = r23
            java.lang.String r0 = "lazyListState"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "action"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = -58026386(0xfffffffffc8a966e, float:-5.7567043E36)
            r1 = r22
            z0.q r8 = r1.i(r0)
            r0 = r7 & 6
            r1 = 4
            if (r0 != 0) goto L29
            boolean r0 = r8.O(r2)
            if (r0 == 0) goto L26
            r0 = r1
            goto L27
        L26:
            r0 = 2
        L27:
            r0 = r0 | r7
            goto L2a
        L29:
            r0 = r7
        L2a:
            r3 = r7 & 48
            r4 = 32
            if (r3 != 0) goto L3e
            r3 = r19
            boolean r5 = r8.e(r3)
            if (r5 == 0) goto L3a
            r5 = r4
            goto L3c
        L3a:
            r5 = 16
        L3c:
            r0 = r0 | r5
            goto L40
        L3e:
            r3 = r19
        L40:
            r5 = r7 & 384(0x180, float:5.38E-43)
            r9 = 256(0x100, float:3.59E-43)
            if (r5 != 0) goto L54
            r5 = r20
            boolean r10 = r8.c(r5)
            if (r10 == 0) goto L50
            r10 = r9
            goto L52
        L50:
            r10 = 128(0x80, float:1.8E-43)
        L52:
            r0 = r0 | r10
            goto L56
        L54:
            r5 = r20
        L56:
            r10 = r7 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L66
            boolean r10 = r8.C(r6)
            if (r10 == 0) goto L63
            r10 = 2048(0x800, float:2.87E-42)
            goto L65
        L63:
            r10 = 1024(0x400, float:1.435E-42)
        L65:
            r0 = r0 | r10
        L66:
            r10 = r0 & 1171(0x493, float:1.641E-42)
            r11 = 1170(0x492, float:1.64E-42)
            if (r10 != r11) goto L78
            boolean r10 = r8.j()
            if (r10 != 0) goto L73
            goto L78
        L73:
            r8.I()
            goto L11e
        L78:
            r10 = 2034768983(0x79481c57, float:6.4939636E34)
            r8.P(r10)
            java.lang.Object r10 = r8.A()
            z0.n$a$a r11 = p506z0.InterfaceC6988n.a.f86081a
            if (r10 != r11) goto L8f
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            Qj.y0 r10 = Qj.z0.a(r10)
            r8.t(r10)
        L8f:
            Qj.j0 r10 = (Qj.j0) r10
            r12 = 0
            r8.Y(r12)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r3)
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r5)
            r15 = 2034773771(0x79482f0b, float:6.4963345E34)
            r8.P(r15)
            r15 = r0 & 896(0x380, float:1.256E-42)
            r16 = 1
            if (r15 != r9) goto Lac
            r9 = r16
            goto Lad
        Lac:
            r9 = r12
        Lad:
            r15 = r0 & 14
            if (r15 != r1) goto Lb4
            r1 = r16
            goto Lb5
        Lb4:
            r1 = r12
        Lb5:
            r1 = r1 | r9
            boolean r9 = r8.C(r10)
            r1 = r1 | r9
            r0 = r0 & 112(0x70, float:1.57E-43)
            if (r0 != r4) goto Lc0
            goto Lc2
        Lc0:
            r16 = r12
        Lc2:
            r0 = r1 | r16
            java.lang.Object r1 = r8.A()
            if (r0 != 0) goto Lcf
            if (r1 != r11) goto Lcd
            goto Lcf
        Lcd:
            r3 = r10
            goto Ldd
        Lcf:
            Ba.j0$a r0 = new Ba.j0$a
            r5 = 0
            r1 = r20
            r4 = r3
            r3 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            r8.t(r0)
            r1 = r0
        Ldd:
            oi.p r1 = (p308oi.p) r1
            r8.Y(r12)
            p506z0.V.e(r2, r13, r14, r1, r8)
            z0.t0 r0 = C4.f.c(r3, r8)
            z0.t0 r1 = C4.f.j(r6, r8)
            java.lang.Object r3 = r0.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            r3.getClass()
            r4 = 2034795022(0x7948820e, float:6.5068575E34)
            r8.P(r4)
            boolean r4 = r8.O(r1)
            boolean r5 = r8.O(r0)
            r4 = r4 | r5
            java.lang.Object r5 = r8.A()
            if (r4 != 0) goto L10d
            if (r5 != r11) goto L116
        L10d:
            Ba.d0 r5 = new Ba.d0
            r4 = 0
            r5.<init>(r1, r4, r0)
            r8.t(r5)
        L116:
            oi.l r5 = (p308oi.l) r5
            r8.Y(r12)
            p506z0.V.c(r3, r5, r8)
        L11e:
            z0.S0 r8 = r8.a0()
            if (r8 == 0) goto L133
            Ba.e0 r0 = new Ba.e0
            r1 = r17
            r3 = r19
            r4 = r20
            r5 = r6
            r6 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.f85921d = r0
        L133:
            return
    }

    @android.annotation.SuppressLint({"ComposableNaming"})
    public final void f(int r9, int r10, U.L r11, p506z0.InterfaceC6988n r12) {
            r8 = this;
            r0 = -917644468(0xffffffffc94ddb4c, float:-843188.75)
            z0.q r6 = r12.i(r0)
            boolean r12 = r6.O(r11)
            if (r12 == 0) goto Lf
            r12 = 4
            goto L10
        Lf:
            r12 = 2
        L10:
            r12 = r12 | r10
            boolean r0 = r6.e(r9)
            if (r0 == 0) goto L1a
            r0 = 32
            goto L1c
        L1a:
            r0 = 16
        L1c:
            r12 = r12 | r0
            r0 = r12 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L31
            boolean r0 = r6.j()
            if (r0 != 0) goto L2a
            goto L31
        L2a:
            r6.I()
            r1 = r8
            r3 = r9
            r2 = r11
            goto L87
        L31:
            androidx.lifecycle.g0 r0 = p393t3.a.a(r6)
            if (r0 == 0) goto L95
            boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
            if (r1 == 0) goto L43
            r1 = r0
            androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
            s3.a r1 = r1.getDefaultViewModelCreationExtras()
            goto L45
        L43:
            s3.a$a r1 = p374s3.a.C0822a.f75177b
        L45:
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.viewmodel.FloatingElementsViewModel> r3 = com.apple.android.music.viewmodel.FloatingElementsViewModel.class
            vi.d r2 = r2.b(r3)
            androidx.lifecycle.b0 r0 = p393t3.b.a(r2, r0, r1, r6)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = (com.apple.android.music.viewmodel.FloatingElementsViewModel) r0
            r1 = 622394631(0x2518fd07, float:1.3269627E-16)
            r6.P(r1)
            boolean r1 = r6.C(r0)
            java.lang.Object r2 = r6.A()
            if (r1 != 0) goto L67
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L70
        L67:
            Ba.X r2 = new Ba.X
            r1 = 0
            r2.<init>(r0, r1)
            r6.t(r2)
        L70:
            r5 = r2
            oi.l r5 = (p308oi.l) r5
            r0 = 0
            r6.Y(r0)
            r0 = r12 & 14
            r0 = r0 | 384(0x180, float:5.38E-43)
            r12 = r12 & 112(0x70, float:1.57E-43)
            r12 = r12 | r0
            r7 = r12 | 24576(0x6000, float:3.4438E-41)
            r4 = 0
            r1 = r8
            r3 = r9
            r2 = r11
            r1.e(r2, r3, r4, r5, r6, r7)
        L87:
            z0.S0 r8 = r6.a0()
            if (r8 == 0) goto L94
            Ba.Y r9 = new Ba.Y
            r9.<init>(r1, r2, r3, r10)
            r8.f85921d = r9
        L94:
            return
        L95:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r8.<init>(r9)
            throw r8
    }

    @android.annotation.SuppressLint({"ComposableNaming"})
    public final void g(U.L r9, p506z0.InterfaceC6988n r10, int r11) {
            r8 = this;
            java.lang.String r0 = "lazyListState"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = -338780326(0xffffffffebce9f5a, float:-4.9958247E26)
            z0.q r6 = r10.i(r0)
            r10 = r11 & 6
            if (r10 != 0) goto L1b
            boolean r10 = r6.O(r9)
            if (r10 == 0) goto L18
            r10 = 4
            goto L19
        L18:
            r10 = 2
        L19:
            r10 = r10 | r11
            goto L1c
        L1b:
            r10 = r11
        L1c:
            r0 = r11 & 48
            r3 = 0
            if (r0 != 0) goto L2d
            boolean r0 = r6.e(r3)
            if (r0 == 0) goto L2a
            r0 = 32
            goto L2c
        L2a:
            r0 = 16
        L2c:
            r10 = r10 | r0
        L2d:
            r0 = r11 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L3d
            boolean r0 = r6.O(r8)
            if (r0 == 0) goto L3a
            r0 = 256(0x100, float:3.59E-43)
            goto L3c
        L3a:
            r0 = 128(0x80, float:1.8E-43)
        L3c:
            r10 = r10 | r0
        L3d:
            r0 = r10 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L50
            boolean r0 = r6.j()
            if (r0 != 0) goto L4a
            goto L50
        L4a:
            r6.I()
            r1 = r8
            r2 = r9
            goto Lab
        L50:
            androidx.lifecycle.g0 r0 = p393t3.a.a(r6)
            if (r0 == 0) goto Lb9
            boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
            if (r1 == 0) goto L62
            r1 = r0
            androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
            s3.a r1 = r1.getDefaultViewModelCreationExtras()
            goto L64
        L62:
            s3.a$a r1 = p374s3.a.C0822a.f75177b
        L64:
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.viewmodel.FloatingElementsViewModel> r4 = com.apple.android.music.viewmodel.FloatingElementsViewModel.class
            vi.d r2 = r2.b(r4)
            androidx.lifecycle.b0 r0 = p393t3.b.a(r2, r0, r1, r6)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r0 = (com.apple.android.music.viewmodel.FloatingElementsViewModel) r0
            r1 = -1415070144(0xffffffffaba7be40, float:-1.1918869E-12)
            r6.P(r1)
            boolean r1 = r6.C(r0)
            java.lang.Object r2 = r6.A()
            if (r1 != 0) goto L86
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L8f
        L86:
            Ba.f0 r2 = new Ba.f0
            r1 = 0
            r2.<init>(r0, r1)
            r6.t(r2)
        L8f:
            r5 = r2
            oi.l r5 = (p308oi.l) r5
            r0 = 0
            r6.Y(r0)
            r0 = r10 & 14
            r0 = r0 | 384(0x180, float:5.38E-43)
            r1 = r10 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            r1 = 57344(0xe000, float:8.0356E-41)
            int r10 = r10 << 6
            r10 = r10 & r1
            r7 = r0 | r10
            r4 = 1
            r1 = r8
            r2 = r9
            r1.e(r2, r3, r4, r5, r6, r7)
        Lab:
            z0.S0 r8 = r6.a0()
            if (r8 == 0) goto Lb8
            Ba.g0 r9 = new Ba.g0
            r9.<init>(r1, r2, r11)
            r8.f85921d = r9
        Lb8:
            return
        Lb9:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r8.<init>(r9)
            throw r8
    }
}
