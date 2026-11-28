package com.apple.android.music.settings2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/settings2/fragment/ListPreferenceFragment;", "LYb/f;", "<init>", "()V", "", "valueSelected", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ListPreferenceFragment extends Yb.f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f49434g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f49435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f49436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f49437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.List<Sa.Q> f49438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f49439e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f49440f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.List<Sa.Q> f49441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.ListPreferenceFragment f49442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6996r0 f49443c;

        public a(com.apple.android.music.settings2.fragment.ListPreferenceFragment r1, java.util.List r2, p506z0.InterfaceC6996r0 r3) {
                r0 = this;
                r0.<init>()
                r0.f49441a = r2
                r0.f49442b = r1
                r0.f49443c = r3
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r6, p506z0.InterfaceC6988n r7, java.lang.Integer r8) {
                r5 = this;
                U.d r6 = (U.InterfaceC2404d) r6
                z0.n r7 = (p506z0.InterfaceC6988n) r7
                java.lang.Number r8 = (java.lang.Number) r8
                int r8 = r8.intValue()
                java.lang.String r0 = "$this$item"
                kotlin.jvm.internal.l.g(r6, r0)
                r6 = r8 & 17
                r8 = 16
                if (r6 != r8) goto L21
                boolean r6 = r7.j()
                if (r6 != 0) goto L1c
                goto L21
            L1c:
                r7.I()
                goto Lc9
            L21:
                O0.i$a r6 = O0.i.a.f14365a
                z0.E1 r8 = Rb.n.f17009d
                java.lang.Object r8 = r7.y(r8)
                bc.a r8 = (p036bc.a) r8
                long r0 = r8.f35659q
                z0.E1 r8 = Rb.n.f17011f
                java.lang.Object r8 = r7.y(r8)
                bc.f r8 = (p036bc.f) r8
                a0.g r8 = r8.f35684i
                O0.i r6 = K.C1565w.b(r6, r0, r8)
                O0.e r8 = O0.c.a.f14339a
                r0 = 0
                m1.a0 r8 = S.C2076l.d(r8, r0)
                long r1 = r7.m()
                int r1 = java.lang.Long.hashCode(r1)
                z0.J0 r2 = r7.q()
                O0.i r6 = O0.h.c(r6, r7)
                o1.g$a r3 = p291o1.InterfaceC5563g.f66765I
                r3.getClass()
                o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r4 = r7.k()
                if (r4 == 0) goto Lcc
                r7.G()
                boolean r4 = r7.g()
                if (r4 == 0) goto L6c
                r7.H(r3)
                goto L6f
            L6c:
                r7.r()
            L6f:
                o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r8, r3, r7)
                o1.g$a$e r8 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r2, r8, r7)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r1)
                o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r7, r8, r1)
                o1.g$a$a r8 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r7, r8)
                o1.g$a$d r8 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r6, r8, r7)
                int r6 = com.apple.android.music.settings2.fragment.ListPreferenceFragment.f49434g
                z0.r0 r6 = r5.f49443c
                int r8 = r6.p()
                java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
                r1 = 2037237075(0x796dc553, float:7.7161035E34)
                r7.P(r1)
                com.apple.android.music.settings2.fragment.ListPreferenceFragment r1 = r5.f49442b
                boolean r2 = r7.C(r1)
                boolean r3 = r7.O(r6)
                r2 = r2 | r3
                java.lang.Object r3 = r7.A()
                if (r2 != 0) goto Lb3
                z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
                if (r3 != r2) goto Lbc
            Lb3:
                Ba.g r3 = new Ba.g
                r2 = 4
                r3.<init>(r1, r2, r6)
                r7.t(r3)
            Lbc:
                oi.l r3 = (p308oi.l) r3
                r7.J()
                java.util.List<Sa.Q> r5 = r5.f49441a
                Sb.C2315x2.a(r5, r8, r3, r7, r0)
                r7.u()
            Lc9:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            Lcc:
                Nj.K.g()
                r5 = 0
                throw r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f49444a;

        public b(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f49444a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r27, p506z0.InterfaceC6988n r28, java.lang.Integer r29) {
                r26 = this;
                r0 = r27
                U.d r0 = (U.InterfaceC2404d) r0
                r1 = r28
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                r2 = r29
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.String r3 = "$this$item"
                kotlin.jvm.internal.l.g(r0, r3)
                r0 = r2 & 17
                r2 = 16
                if (r0 != r2) goto L26
                boolean r0 = r1.j()
                if (r0 != 0) goto L22
                goto L26
            L22:
                r1.I()
                goto L7f
            L26:
                z0.E1 r0 = Rb.n.f17010e
                java.lang.Object r0 = r1.y(r0)
                bc.g r0 = (p036bc.g) r0
                g8.a r0 = r0.f35716t
                z1.X r21 = r0.d(r1)
                z0.E1 r0 = Rb.n.f17009d
                java.lang.Object r0 = r1.y(r0)
                bc.a r0 = (p036bc.a) r0
                long r3 = r0.f35614A
                O0.i$a r5 = O0.i.a.f14365a
                r0 = 2131165414(0x7f0700e6, float:1.7945044E38)
                float r6 = E1.M.f(r1, r0)
                float r8 = E1.M.f(r1, r0)
                r0 = 2131166477(0x7f07050d, float:1.79472E38)
                float r7 = E1.M.f(r1, r0)
                r9 = 0
                r10 = 8
                O0.i r2 = S.O0.j(r5, r6, r7, r8, r9, r10)
                r24 = 0
                r25 = 131064(0x1fff8, float:1.8366E-40)
                r0 = r26
                java.lang.String r0 = r0.f49444a
                r5 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r23 = 0
                r22 = r1
                r1 = r0
                p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            L7f:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.ListPreferenceFragment f49445a;

        public c(com.apple.android.music.settings2.fragment.ListPreferenceFragment r1) {
                r0 = this;
                r0.f49445a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.ListPreferenceFragment r0 = r0.f49445a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.ListPreferenceFragment.c f49446a;

        public d(com.apple.android.music.settings2.fragment.ListPreferenceFragment.c r1) {
                r0 = this;
                r0.f49446a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.ListPreferenceFragment$c r0 = r0.f49446a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49447a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f49447a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f49447a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49448a;

        public f(p020ai.k r1) {
                r0 = this;
                r0.f49448a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f49448a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.ListPreferenceFragment f49449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49450b;

        public g(com.apple.android.music.settings2.fragment.ListPreferenceFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f49449a = r1
                r0.f49450b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f49450b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.settings2.fragment.ListPreferenceFragment r2 = r2.f49449a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public ListPreferenceFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.settings2.fragment.ListPreferenceFragment$c r0 = new com.apple.android.music.settings2.fragment.ListPreferenceFragment$c
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.settings2.fragment.ListPreferenceFragment$d r2 = new com.apple.android.music.settings2.fragment.ListPreferenceFragment$d
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.settings2.model.SettingsViewModel> r2 = com.apple.android.music.settings2.model.SettingsViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.settings2.fragment.ListPreferenceFragment$e r2 = new com.apple.android.music.settings2.fragment.ListPreferenceFragment$e
            r2.<init>(r0)
            com.apple.android.music.settings2.fragment.ListPreferenceFragment$f r3 = new com.apple.android.music.settings2.fragment.ListPreferenceFragment$f
            r3.<init>(r0)
            com.apple.android.music.settings2.fragment.ListPreferenceFragment$g r4 = new com.apple.android.music.settings2.fragment.ListPreferenceFragment$g
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f49435a = r0
            bi.x r0 = p042bi.x.f36258a
            r5.f49438d = r0
            java.lang.String r0 = ""
            r5.f49439e = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r14, int r15) {
            r13 = this;
            r1 = -960531120(0xffffffffc6bf7550, float:-24506.656)
            r14.P(r1)
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r3 = 966715438(0x399ee82e, float:3.0309096E-4)
            r14.P(r3)
            boolean r3 = r14.C(r13)
            java.lang.Object r4 = r14.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto L1d
            if (r4 != r5) goto L26
        L1d:
            com.apple.android.music.library2.q r4 = new com.apple.android.music.library2.q
            r3 = 1
            r4.<init>(r13, r3)
            r14.t(r4)
        L26:
            oi.a r4 = (p308oi.a) r4
            r14.J()
            java.lang.Object r2 = L0.d.d(r2, r4, r14, r1)
            z0.r0 r2 = (p506z0.InterfaceC6996r0) r2
            mh.w r12 = Gj.f.m(r14)
            java.util.List<Sa.Q> r3 = r13.f49438d
            r4 = 966721896(0x399f0168, float:3.032789E-4)
            r14.P(r4)
            if (r3 != 0) goto L40
            goto La5
        L40:
            r4 = 3
            U.L r6 = U.O.a(r1, r14, r4)
            O0.i$a r7 = O0.i.a.f14365a
            r8 = 6
            r10 = 0
            O0.i r7 = Gj.f.k(r7, r12, r10, r8)
            Sb.v r8 = Sb.C2298v.f20504a
            r8.getClass()
            r8 = 384(0x180, float:5.38E-43)
            S.T0 r1 = Sb.C2298v.e(r1, r10, r14, r8, r4)
            z0.E1 r4 = Rb.n.f17008c
            java.lang.Object r4 = r14.y(r4)
            bc.l r4 = (p036bc.l) r4
            float r4 = r4.f35817b
            r8 = 2
            S.T0 r4 = S.O0.a(r4, r8)
            S.T0 r1 = O2.j.j(r1, r4, r14)
            r4 = 1994358823(0x76df8027, float:2.2665653E33)
            r14.P(r4)
            boolean r4 = r14.C(r3)
            boolean r8 = r14.O(r2)
            r4 = r4 | r8
            boolean r8 = r14.C(r13)
            r4 = r4 | r8
            java.lang.Object r8 = r14.A()
            if (r4 != 0) goto L87
            if (r8 != r5) goto L8f
        L87:
            com.apple.android.music.settings2.fragment.B r8 = new com.apple.android.music.settings2.fragment.B
            r8.<init>(r13, r3, r2)
            r14.t(r8)
        L8f:
            oi.l r8 = (p308oi.l) r8
            r14.J()
            r2 = r1
            r1 = r6
            r6 = 0
            r0 = r7
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r10 = 0
            r11 = 504(0x1f8, float:7.06E-43)
            r9 = r14
            U.C2403c.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.Unit r0 = kotlin.Unit.f62964a
        La5:
            r14.J()
            z0.E1 r0 = Rb.n.f17007b
            z0.P0 r0 = r0.b(r12)
            H0.h r1 = com.apple.android.music.settings2.fragment.u.f49577a
            r2 = 56
            p506z0.F.a(r0, r1, r14, r2)
            r14.J()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            android.os.Bundle r4 = r3.requireArguments()
            java.lang.String r0 = "default_value"
            r1 = 0
            int r4 = r4.getInt(r0, r1)
            r3.f49436b = r4
            android.os.Bundle r4 = r3.requireArguments()
            java.lang.String r0 = "selected_value"
            int r1 = r3.f49436b
            int r4 = r4.getInt(r0, r1)
            r3.f49437c = r4
            android.os.Bundle r4 = r3.requireArguments()
            java.lang.String r0 = "preference_key"
            java.lang.String r1 = ""
            java.lang.String r4 = r4.getString(r0, r1)
            r3.f49439e = r4
            int r4 = r4.length()
            if (r4 <= 0) goto L6e
            android.os.Bundle r4 = r3.requireArguments()
            java.lang.String r0 = "requireArguments(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            m1.o r0 = com.apple.android.music.utils.ExtensionsKt.f51081a
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            r2 = 0
            if (r0 < r1) goto L4b
            java.lang.Object[] r4 = com.apple.android.music.utils.X.a(r4)
            android.os.Parcelable[] r4 = (android.os.Parcelable[]) r4
            goto L55
        L4b:
            java.lang.String r0 = "entries"
            android.os.Parcelable[] r4 = r4.getParcelableArray(r0)
            if (r4 == 0) goto L54
            goto L55
        L54:
            r4 = r2
        L55:
            Sa.Q[] r4 = (Sa.Q[]) r4
            if (r4 == 0) goto L5e
            java.util.List r4 = p042bi.n.m0(r4)
            goto L5f
        L5e:
            r4 = r2
        L5f:
            r3.f49438d = r4
            android.os.Bundle r4 = r3.requireArguments()
            java.lang.String r0 = "preference_description"
            java.lang.String r4 = r4.getString(r0, r2)
            r3.f49440f = r4
            return
        L6e:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "ListPreferenceFragment requires ARG_PREFERENCE_KEY in its arguments bundle"
            r3.<init>(r4)
            throw r3
    }
}
