package com.apple.android.music.settings2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/settings2/fragment/SDKLinkedAppsSettingsFragment;", "LYb/f;", "<init>", "()V", "Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;", "state", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SDKLinkedAppsSettingsFragment extends Yb.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f49481b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f49482a;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.p<java.lang.String, java.lang.Boolean, kotlin.Unit> {
        @Override // p308oi.p
        public final kotlin.Unit invoke(java.lang.String r2, java.lang.Boolean r3) {
                r1 = this;
                java.lang.String r2 = (java.lang.String) r2
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r3 = r3.booleanValue()
                java.lang.String r0 = "p0"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.Object r1 = r1.receiver
                com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r1 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel) r1
                r1.setSelection(r2, r3)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment f49483a;

        public b(com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment r1) {
                r0 = this;
                r0.f49483a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment r0 = r0.f49483a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment.b f49484a;

        public c(com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment.b r1) {
                r0 = this;
                r0.f49484a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment$b r0 = r0.f49484a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49485a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f49485a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f49485a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49486a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f49486a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f49486a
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
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment f49487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49488b;

        public f(com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f49487a = r1
                r0.f49488b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f49488b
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
                com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment r2 = r2.f49487a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public SDKLinkedAppsSettingsFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment$b r0 = new com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment$b
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment$c r2 = new com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment$c
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel> r2 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment$d r2 = new com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment$d
            r2.<init>(r0)
            com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment$e r3 = new com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment$e
            r3.<init>(r0)
            com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment$f r4 = new com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment$f
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f49482a = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r22, int r23) {
            r21 = this;
            r2 = r21
            r9 = r22
            r0 = 385580052(0x16fb7c14, float:4.0629541E-25)
            r9.P(r0)
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r0 = r2.s1()
            Qj.x0 r0 = r0.getState()
            z0.t0 r0 = p333q3.b.c(r0, r9)
            java.lang.Object r1 = r0.getValue()
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r1 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b) r1
            java.util.List<S9.e> r1 = r1.f49853a
            java.lang.Object r3 = r0.getValue()
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r3 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b) r3
            java.util.List<S9.e> r3 = r3.f49853a
            if (r3 != 0) goto L39
            r0 = -1454971156(0xffffffffa946e6ec, float:-4.4165125E-14)
            r9.P(r0)
            r0 = 1
            r1 = 0
            r2 = 0
            Sb.E1.b(r1, r9, r2, r0)
            r9.J()
            goto L1e4
        L39:
            r3 = r1
            java.util.Collection r3 = (java.util.Collection) r3
            if (r3 == 0) goto L1cb
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L46
            goto L1cb
        L46:
            r3 = 2140732977(0x7f98fe31, float:NaN)
            r9.P(r3)
            java.lang.Object r3 = r0.getValue()
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r3 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b) r3
            boolean r3 = r3.f49854b
            java.lang.Object r4 = r0.getValue()
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r4 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b) r4
            java.util.Set<java.lang.String> r4 = r4.f49855c
            r5 = -1454959212(0xffffffffa9471594, float:-4.4205592E-14)
            r9.P(r5)
            boolean r5 = r9.O(r1)
            boolean r3 = r9.c(r3)
            r3 = r3 | r5
            boolean r4 = r9.O(r4)
            r3 = r3 | r4
            java.lang.Object r4 = r9.A()
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto L7a
            if (r4 != r7) goto La7
        L7a:
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r3 = r2.s1()
            java.lang.Object r4 = r0.getValue()
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r4 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b) r4
            boolean r4 = r4.f49854b
            java.lang.Object r5 = r0.getValue()
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r5 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b) r5
            java.util.Set<java.lang.String> r5 = r5.f49855c
            com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment$a r10 = new com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment$a
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r12 = r2.s1()
            java.lang.String r15 = "setSelection(Ljava/lang/String;Z)V"
            r16 = 0
            r11 = 2
            java.lang.Class<com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel> r13 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.class
            java.lang.String r14 = "setSelection"
            r10.<init>(r11, r12, r13, r14, r15, r16)
            java.util.List r4 = r3.getPreferenceItems(r1, r4, r5, r10)
            r9.t(r4)
        La7:
            r8 = r4
            java.util.List r8 = (java.util.List) r8
            r9.J()
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r1 = r2.s1()
            ja.E0 r10 = r1.getSettingsManager()
            r1 = 2132017474(0x7f140142, float:1.9673227E38)
            java.lang.String r11 = O1.q.s(r9, r1)
            java.lang.Object r0 = r0.getValue()
            r12 = r0
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b r12 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.b) r12
            r0 = -1585397531(0xffffffffa180c0e5, float:-8.724676E-19)
            r9.P(r0)
            r0 = 1678682918(0x640eab26, float:1.0527081E22)
            r9.P(r0)
            boolean r0 = r12.f49854b
            if (r0 != 0) goto L117
            r0 = 2132019198(0x7f1407fe, float:1.9676724E38)
            java.lang.String r13 = O1.q.s(r9, r0)
            r0 = 1678691678(0x640ecd5e, float:1.0536944E22)
            r9.P(r0)
            boolean r0 = r9.C(r2)
            java.lang.Object r1 = r9.A()
            if (r0 != 0) goto Lec
            if (r1 != r7) goto Lf6
        Lec:
            F7.l r1 = new F7.l
            r0 = 9
            r1.<init>(r2, r0)
            r9.t(r1)
        Lf6:
            r17 = r1
            oi.a r17 = (p308oi.a) r17
            r9.J()
            Ba.C$d r12 = new Ba.C$d
            r15 = 0
            r16 = 0
            r14 = 2131232656(0x7f080790, float:1.8081427E38)
            r18 = 12
            r12.<init>(r13, r14, r15, r16, r17, r18)
            java.util.List r0 = Bd.c.l(r12)
            r9.J()
            r9.J()
        L114:
            r6 = r0
            goto L1b9
        L117:
            r9.J()
            r0 = 2132019197(0x7f1407fd, float:1.9676722E38)
            java.lang.String r14 = O1.q.s(r9, r0)
            r0 = 1678700979(0x640ef1b3, float:1.0547416E22)
            r9.P(r0)
            boolean r0 = r9.C(r2)
            java.lang.Object r1 = r9.A()
            if (r0 != 0) goto L133
            if (r1 != r7) goto L144
        L133:
            com.apple.android.music.settings2.fragment.D r0 = new com.apple.android.music.settings2.fragment.D
            java.lang.String r5 = "revokeSelectedApps()V"
            r6 = 0
            r1 = 0
            java.lang.Class<com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment> r3 = com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment.class
            java.lang.String r4 = "revokeSelectedApps"
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r9.t(r0)
            r1 = r0
        L144:
            vi.g r1 = (p445vi.g) r1
            r9.J()
            r18 = r1
            oi.a r18 = (p308oi.a) r18
            Ba.C$d r13 = new Ba.C$d
            r16 = 0
            r17 = 0
            r15 = 2131232319(0x7f08063f, float:1.8080744E38)
            r19 = 12
            r13.<init>(r14, r15, r16, r17, r18, r19)
            r0 = 2132018284(0x7f14046c, float:1.967487E38)
            java.lang.String r15 = O1.q.s(r9, r0)
            long r0 = V0.C2558y.f23311i
            V0.y r3 = new V0.y
            r3.<init>(r0)
            r0 = 1678710047(0x640f151f, float:1.0557625E22)
            r9.P(r0)
            boolean r0 = r9.C(r2)
            java.lang.Object r1 = r9.A()
            if (r0 != 0) goto L17b
            if (r1 != r7) goto L185
        L17b:
            F7.m r1 = new F7.m
            r0 = 8
            r1.<init>(r2, r0)
            r9.t(r1)
        L185:
            r19 = r1
            oi.a r19 = (p308oi.a) r19
            r9.J()
            Ba.C$d r14 = new Ba.C$d
            r16 = 2131231984(0x7f0804f0, float:1.8080064E38)
            r18 = 0
            r20 = 8
            r17 = r3
            r14.<init>(r15, r16, r17, r18, r19, r20)
            java.util.Set<java.lang.String> r0 = r12.f49855c
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L1b0
            boolean r0 = r12.f49856d
            if (r0 == 0) goto L1a7
            goto L1b0
        L1a7:
            Ba.C$d[] r0 = new Ba.C.d[]{r13, r14}
            java.util.List r0 = p042bi.o.t(r0)
            goto L1b4
        L1b0:
            java.util.List r0 = Bd.c.l(r14)
        L1b4:
            r9.J()
            goto L114
        L1b9:
            r7 = 0
            r0 = r8
            r8 = 0
            r2 = 0
            r3 = 0
            r5 = 0
            r1 = r10
            r10 = 0
            r4 = r11
            r11 = 428(0x1ac, float:6.0E-43)
            Sb.C2253o2.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r9.J()
            goto L1e4
        L1cb:
            r0 = -1454969407(0xffffffffa946edc1, float:-4.417105E-14)
            r9.P(r0)
            r0 = 2132019394(0x7f1408c2, float:1.9677122E38)
            java.lang.String r3 = O1.q.s(r9, r0)
            r2 = 0
            r4 = 0
            r0 = 0
            r1 = 14
            r5 = r9
            Sb.Z0.b(r0, r1, r2, r3, r4, r5)
            r22.J()
        L1e4:
            r22.J()
            return
    }

    public final com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel s1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f49482a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r0 = (com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel) r0
            return r0
    }
}
