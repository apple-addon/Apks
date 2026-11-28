package com.apple.android.music.settings2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/settings2/fragment/CellularDataSettingsFragment;", "LYb/f;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CellularDataSettingsFragment extends Yb.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f49339a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.CellularDataSettingsFragment f49340a;

        public a(com.apple.android.music.settings2.fragment.CellularDataSettingsFragment r1) {
                r0 = this;
                r0.f49340a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.CellularDataSettingsFragment r0 = r0.f49340a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.CellularDataSettingsFragment.a f49341a;

        public b(com.apple.android.music.settings2.fragment.CellularDataSettingsFragment.a r1) {
                r0 = this;
                r0.f49341a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.settings2.fragment.CellularDataSettingsFragment$a r0 = r0.f49341a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49342a;

        public c(p020ai.k r1) {
                r0 = this;
                r0.f49342a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f49342a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49343a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f49343a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f49343a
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
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.fragment.CellularDataSettingsFragment f49344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f49345b;

        public e(com.apple.android.music.settings2.fragment.CellularDataSettingsFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f49344a = r1
                r0.f49345b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f49345b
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
                com.apple.android.music.settings2.fragment.CellularDataSettingsFragment r2 = r2.f49344a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public CellularDataSettingsFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.settings2.fragment.CellularDataSettingsFragment$a r0 = new com.apple.android.music.settings2.fragment.CellularDataSettingsFragment$a
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.settings2.fragment.CellularDataSettingsFragment$b r2 = new com.apple.android.music.settings2.fragment.CellularDataSettingsFragment$b
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.settings2.model.CellularDataSettingsViewModel> r2 = com.apple.android.music.settings2.model.CellularDataSettingsViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.settings2.fragment.CellularDataSettingsFragment$c r2 = new com.apple.android.music.settings2.fragment.CellularDataSettingsFragment$c
            r2.<init>(r0)
            com.apple.android.music.settings2.fragment.CellularDataSettingsFragment$d r3 = new com.apple.android.music.settings2.fragment.CellularDataSettingsFragment$d
            r3.<init>(r0)
            com.apple.android.music.settings2.fragment.CellularDataSettingsFragment$e r4 = new com.apple.android.music.settings2.fragment.CellularDataSettingsFragment$e
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f49339a = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r13, int r14) {
            r12 = this;
            r0 = 2134922704(0x7f4055d0, float:2.5565734E38)
            r13.P(r0)
            androidx.lifecycle.d0 r0 = r12.f49339a
            java.lang.Object r1 = r0.getValue()
            com.apple.android.music.settings2.model.CellularDataSettingsViewModel r1 = (com.apple.android.music.settings2.model.CellularDataSettingsViewModel) r1
            Qj.x0 r1 = r1.getState()
            z0.t0 r1 = p333q3.b.c(r1, r13)
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.settings2.model.CellularDataSettingsViewModel$b r1 = (com.apple.android.music.settings2.model.CellularDataSettingsViewModel.b) r1
            r2 = -411803354(0xffffffffe7746126, float:-1.1540495E24)
            r13.P(r2)
            if (r1 != 0) goto L31
            r0 = 1
            r1 = 0
            r2 = 0
            Sb.E1.b(r1, r13, r2, r0)
            r13.J()
            r13.J()
            return
        L31:
            r13.J()
            r2 = -411793838(0xffffffffe7748652, float:-1.1547352E24)
            r13.P(r2)
            boolean r2 = r13.O(r1)
            java.lang.Object r3 = r13.A()
            if (r2 != 0) goto L48
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r2) goto L55
        L48:
            java.lang.Object r2 = r0.getValue()
            com.apple.android.music.settings2.model.CellularDataSettingsViewModel r2 = (com.apple.android.music.settings2.model.CellularDataSettingsViewModel) r2
            java.util.List r3 = r2.getPreferenceItems(r1)
            r13.t(r3)
        L55:
            java.util.List r3 = (java.util.List) r3
            r13.J()
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.CellularDataSettingsViewModel r0 = (com.apple.android.music.settings2.model.CellularDataSettingsViewModel) r0
            ja.E0 r1 = r0.getSettingsManager()
            r0 = 2132019484(0x7f14091c, float:1.9677304E38)
            java.lang.String r4 = O1.q.s(r13, r0)
            r7 = 0
            r8 = 0
            r2 = 0
            r0 = r3
            r3 = 0
            r5 = 0
            r6 = 0
            r10 = 0
            r11 = 492(0x1ec, float:6.9E-43)
            r9 = r13
            Sb.C2253o2.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r13.J()
            return
    }
}
