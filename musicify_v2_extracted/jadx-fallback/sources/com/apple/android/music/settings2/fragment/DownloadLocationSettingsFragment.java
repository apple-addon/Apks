package com.apple.android.music.settings2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment;", "LYb/f;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadLocationSettingsFragment extends Yb.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f49353b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f49354a;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r0 = this;
                java.lang.Object r0 = r0.receiver
                com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel r0 = (com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel) r0
                r0.onDownloadInProgressDialogDismissed()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment f49355a;

        public b(com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f49355a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r15, java.lang.Integer r16) {
                r14 = this;
                r6 = r15
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                r15 = r16
                java.lang.Number r15 = (java.lang.Number) r15
                int r15 = r15.intValue()
                r15 = r15 & 3
                r0 = 2
                if (r15 != r0) goto L1b
                boolean r15 = r6.j()
                if (r15 != 0) goto L17
                goto L1b
            L17:
                r6.I()
                goto L66
            L1b:
                r15 = 2132019111(0x7f1407a7, float:1.9676548E38)
                java.lang.String r0 = O1.q.s(r6, r15)
                int r15 = com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment.f49353b
                com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment r14 = r14.f49355a
                androidx.lifecycle.d0 r14 = r14.f49354a
                java.lang.Object r14 = r14.getValue()
                r9 = r14
                com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel r9 = (com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel) r9
                r14 = -834037617(0xffffffffce49988f, float:-8.455546E8)
                r6.P(r14)
                boolean r14 = r6.C(r9)
                java.lang.Object r15 = r6.A()
                if (r14 != 0) goto L43
                z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
                if (r15 != r14) goto L54
            L43:
                com.apple.android.music.settings2.fragment.w r7 = new com.apple.android.music.settings2.fragment.w
                java.lang.String r12 = "onDownloadInProgressDialogDismissed()V"
                r13 = 0
                r8 = 0
                java.lang.Class<com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel> r10 = com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.class
                java.lang.String r11 = "onDownloadInProgressDialogDismissed"
                r7.<init>(r8, r9, r10, r11, r12, r13)
                r6.t(r7)
                r15 = r7
            L54:
                vi.g r15 = (p445vi.g) r15
                r6.J()
                r1 = r15
                oi.a r1 = (p308oi.a) r1
                r7 = 0
                r8 = 28
                r2 = 0
                r3 = 0
                r5 = 0
                p014ac.b.a(r0, r1, r2, r3, r5, r6, r7, r8)
            L66:
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment f49356a;

        public c(com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment r1) {
                r0 = this;
                r0.f49356a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment r0 = r0.f49356a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment.c f49357a;

        public d(com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment.c r1) {
                r0 = this;
                r0.f49357a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$c r0 = r0.f49357a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49358a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f49358a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f49358a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49359a;

        public f(p020ai.k r1) {
                r0 = this;
                r0.f49359a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f49359a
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
        public final /* synthetic */ com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment f49360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49361b;

        public g(com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f49360a = r1
                r0.f49361b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f49361b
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
                com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment r2 = r2.f49360a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public DownloadLocationSettingsFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$c r0 = new com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$c
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$d r2 = new com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$d
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel> r2 = com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$e r2 = new com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$e
            r2.<init>(r0)
            com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$f r3 = new com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$f
            r3.<init>(r0)
            com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$g r4 = new com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$g
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f49354a = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r17, int r18) {
            r16 = this;
            r0 = r16
            r6 = r17
            r1 = -947827536(0xffffffffc7814cb0, float:-66201.375)
            r6.P(r1)
            androidx.lifecycle.d0 r13 = r0.f49354a
            java.lang.Object r1 = r13.getValue()
            com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel r1 = (com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel) r1
            Qj.x0 r1 = r1.getState()
            z0.t0 r1 = p333q3.b.c(r1, r6)
            java.lang.Object r1 = r1.getValue()
            r14 = r1
            com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$b r14 = (com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.b) r14
            r1 = -2061595665(0xffffffff851e8bef, float:-7.454826E-36)
            r6.P(r1)
            r15 = 1
            if (r14 != 0) goto L36
            r0 = 0
            r1 = 0
            Sb.E1.b(r0, r6, r1, r15)
            r6.J()
            r6.J()
            return
        L36:
            r6.J()
            r1 = -2061586149(0xffffffff851eb11b, float:-7.4616534E-36)
            r6.P(r1)
            boolean r1 = r6.O(r14)
            java.lang.Object r2 = r6.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != 0) goto L4d
            if (r2 != r3) goto L5a
        L4d:
            java.lang.Object r1 = r13.getValue()
            com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel r1 = (com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel) r1
            java.util.List r2 = r1.getPreferenceItems(r14)
            r6.t(r2)
        L5a:
            r1 = r2
            java.util.List r1 = (java.util.List) r1
            r6.J()
            java.lang.Object r2 = r13.getValue()
            com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel r2 = (com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel) r2
            ja.E0 r2 = r2.getSettingsManager()
            r4 = 2132018314(0x7f14048a, float:1.9674931E38)
            java.lang.String r5 = O1.q.s(r6, r4)
            r8 = 0
            r9 = 0
            r4 = r3
            r3 = 0
            r7 = r4
            r4 = 0
            r6 = 0
            r10 = r7
            r7 = 0
            r11 = 0
            r12 = 492(0x1ec, float:6.9E-43)
            r15 = r10
            r10 = r17
            Sb.C2253o2.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r6 = r10
            boolean r1 = r14.f49708d
            if (r1 == 0) goto Ld5
            java.lang.Object r1 = r13.getValue()
            r9 = r1
            com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel r9 = (com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel) r9
            r1 = -2061571504(0xffffffff851eea50, float:-7.472161E-36)
            r6.P(r1)
            boolean r1 = r6.C(r9)
            java.lang.Object r2 = r6.A()
            if (r1 != 0) goto La1
            if (r2 != r15) goto Lb2
        La1:
            com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$a r7 = new com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$a
            java.lang.String r12 = "onDownloadInProgressDialogDismissed()V"
            r13 = 0
            r8 = 0
            java.lang.Class<com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel> r10 = com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel.class
            java.lang.String r11 = "onDownloadInProgressDialogDismissed"
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r6.t(r7)
            r2 = r7
        Lb2:
            vi.g r2 = (p445vi.g) r2
            r6.J()
            oi.a r2 = (p308oi.a) r2
            com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$b r1 = new com.apple.android.music.settings2.fragment.DownloadLocationSettingsFragment$b
            r1.<init>(r0)
            r0 = 291655878(0x116250c6, float:1.7853147E-28)
            r3 = 1
            H0.h r1 = H0.i.c(r0, r3, r1, r6)
            H0.h r4 = com.apple.android.music.settings2.fragment.r.f49567a
            H0.h r5 = com.apple.android.music.settings2.fragment.r.f49568b
            r0 = r2
            r2 = 0
            r3 = 0
            r7 = 221232(0x36030, float:3.10012E-40)
            r8 = 12
            com.apple.android.music.ui.modal.C4116p.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        Ld5:
            r17.J()
            return
    }
}
