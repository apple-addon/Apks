package p110f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p110f.d.C0679d f57446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f57447b;

        public a(p110f.d.C0679d r1, boolean r2) {
                r0 = this;
                r0.f57446a = r1
                r0.f57447b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r1 = this;
                f.d$d r0 = r1.f57446a
                boolean r1 = r1.f57447b
                r0.f(r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<p506z0.S, p506z0.Q> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p089e.y f57448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.C f57449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p110f.d.C0679d f57450c;

        public b(p089e.y r1, androidx.lifecycle.C r2, p110f.d.C0679d r3) {
                r0 = this;
                r0.f57448a = r1
                r0.f57449b = r2
                r0.f57450c = r3
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final p506z0.Q invoke(p506z0.S r2) {
                r1 = this;
                z0.S r2 = (p506z0.S) r2
                e.y r2 = r1.f57448a
                androidx.lifecycle.C r0 = r1.f57449b
                f.d$d r1 = r1.f57450c
                r2.a(r0, r1)
                f.e r2 = new f.e
                r2.<init>(r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f57451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f57452b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f57453c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f57454d;

        public c(boolean r1, p308oi.a<kotlin.Unit> r2, int r3, int r4) {
                r0 = this;
                r0.f57451a = r1
                r0.f57452b = r2
                r0.f57453c = r3
                r0.f57454d = r4
                r1 = 2
                r0.<init>(r1)
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                r4.intValue()
                int r4 = r2.f57453c
                r4 = r4 | 1
                int r4 = com.apple.android.music.library3.librarypin.o.m(r4)
                oi.a<kotlin.Unit> r0 = r2.f57452b
                int r1 = r2.f57454d
                boolean r2 = r2.f57451a
                p110f.d.a(r2, r0, r3, r4, r1)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: renamed from: f.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0679d extends p089e.t {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f57455d;

        public C0679d(p506z0.InterfaceC7000t0 r1, boolean r2) {
                r0 = this;
                r0.f57455d = r1
                r0.<init>(r2)
                return
        }

        @Override // p089e.t
        public final void b() {
                r0 = this;
                z0.t0 r0 = r0.f57455d
                java.lang.Object r0 = r0.getValue()
                oi.a r0 = (p308oi.a) r0
                r0.invoke()
                return
        }
    }

    public static final void a(boolean r7, p308oi.a<kotlin.Unit> r8, p506z0.InterfaceC6988n r9, int r10, int r11) {
            r0 = -361453782(0xffffffffea74a72a, float:-7.3941827E25)
            z0.q r9 = r9.i(r0)
            r0 = 1
            r1 = r11 & 1
            r2 = 4
            if (r1 == 0) goto L10
            r3 = r10 | 6
            goto L20
        L10:
            r3 = r10 & 6
            if (r3 != 0) goto L1f
            boolean r3 = r9.c(r7)
            if (r3 == 0) goto L1c
            r3 = r2
            goto L1d
        L1c:
            r3 = 2
        L1d:
            r3 = r3 | r10
            goto L20
        L1f:
            r3 = r10
        L20:
            boolean r4 = r9.C(r8)
            if (r4 == 0) goto L29
            r4 = 32
            goto L2b
        L29:
            r4 = 16
        L2b:
            r3 = r3 | r4
            r4 = r3 & 19
            r5 = 18
            if (r4 != r5) goto L3e
            boolean r4 = r9.j()
            if (r4 != 0) goto L39
            goto L3e
        L39:
            r9.I()
            goto L122
        L3e:
            if (r1 == 0) goto L41
            r7 = r0
        L41:
            z0.t0 r1 = C4.f.j(r8, r9)
            java.lang.Object r4 = r9.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r5) goto L55
            f.d$d r4 = new f.d$d
            r4.<init>(r1, r7)
            r9.t(r4)
        L55:
            f.d$d r4 = (p110f.d.C0679d) r4
            r1 = r3 & 14
            r3 = 0
            if (r1 != r2) goto L5d
            goto L5e
        L5d:
            r0 = r3
        L5e:
            java.lang.Object r1 = r9.A()
            if (r0 != 0) goto L66
            if (r1 != r5) goto L6e
        L66:
            f.d$a r1 = new f.d$a
            r1.<init>(r4, r7)
            r9.t(r1)
        L6e:
            oi.a r1 = (p308oi.a) r1
            z0.S r0 = p506z0.V.f85954a
            r9.D(r1)
            z0.T r0 = p110f.i.f57462a
            java.lang.Object r0 = r9.y(r0)
            e.C r0 = (p089e.C) r0
            r1 = 0
            if (r0 != 0) goto Lba
            r0 = 544166745(0x206f5359, float:2.0271665E-19)
            r9.P(r0)
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29976f
            java.lang.Object r0 = r9.y(r0)
            android.view.View r0 = (android.view.View) r0
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r0, r2)
        L93:
            if (r0 == 0) goto Lb5
            r2 = 2131364704(0x7f0a0b60, float:1.8349253E38)
            java.lang.Object r2 = r0.getTag(r2)
            boolean r6 = r2 instanceof p089e.C
            if (r6 == 0) goto La3
            e.C r2 = (p089e.C) r2
            goto La4
        La3:
            r2 = r1
        La4:
            if (r2 == 0) goto La8
            r0 = r2
            goto Lb6
        La8:
            android.view.ViewParent r0 = N5.b0.f(r0)
            boolean r2 = r0 instanceof android.view.View
            if (r2 == 0) goto Lb3
            android.view.View r0 = (android.view.View) r0
            goto L93
        Lb3:
            r0 = r1
            goto L93
        Lb5:
            r0 = r1
        Lb6:
            r9.Y(r3)
            goto Lc3
        Lba:
            r2 = 544164296(0x206f49c8, float:2.02685E-19)
            r9.P(r2)
            r9.Y(r3)
        Lc3:
            if (r0 != 0) goto Leb
            r0 = 544168748(0x206f5b2c, float:2.0274254E-19)
            r9.P(r0)
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r0 = r9.y(r0)
            android.content.Context r0 = (android.content.Context) r0
        Ld3:
            boolean r2 = r0 instanceof android.content.ContextWrapper
            if (r2 == 0) goto Le4
            boolean r2 = r0 instanceof p089e.C
            if (r2 == 0) goto Ldd
            r1 = r0
            goto Le4
        Ldd:
            android.content.ContextWrapper r0 = (android.content.ContextWrapper) r0
            android.content.Context r0 = r0.getBaseContext()
            goto Ld3
        Le4:
            r0 = r1
            e.C r0 = (p089e.C) r0
            r9.Y(r3)
            goto Lf4
        Leb:
            r1 = 544164377(0x206f4a19, float:2.0268604E-19)
            r9.P(r1)
            r9.Y(r3)
        Lf4:
            if (r0 == 0) goto L130
            e.y r0 = r0.m0()
            z0.O0 r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner()
            java.lang.Object r1 = r9.y(r1)
            androidx.lifecycle.C r1 = (androidx.lifecycle.C) r1
            boolean r2 = r9.C(r0)
            boolean r3 = r9.C(r1)
            r2 = r2 | r3
            java.lang.Object r3 = r9.A()
            if (r2 != 0) goto L115
            if (r3 != r5) goto L11d
        L115:
            f.d$b r3 = new f.d$b
            r3.<init>(r0, r1, r4)
            r9.t(r3)
        L11d:
            oi.l r3 = (p308oi.l) r3
            p506z0.V.a(r1, r0, r3, r9)
        L122:
            z0.S0 r9 = r9.a0()
            if (r9 == 0) goto L12f
            f.d$c r0 = new f.d$c
            r0.<init>(r7, r8, r10, r11)
            r9.f85921d = r0
        L12f:
            return
        L130:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner"
            r7.<init>(r8)
            throw r7
    }
}
