package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class N implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1039b;

    public /* synthetic */ N(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1038a = r2
            r0.f1039b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            java.lang.Object r0 = r3.f1039b
            int r3 = r3.f1038a
            switch(r3) {
                case 0: goto L76;
                case 1: goto L73;
                case 2: goto L59;
                case 3: goto L51;
                case 4: goto L3e;
                case 5: goto L32;
                case 6: goto L2a;
                case 7: goto L1d;
                default: goto L7;
            }
        L7:
            l0.t0 r0 = (p233l0.C5306t0) r0
            android.view.View r3 = r0.f63377a
            android.content.Context r3 = r3.getContext()
            java.lang.String r0 = "input_method"
            java.lang.Object r3 = r3.getSystemService(r0)
            java.lang.String r0 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"
            kotlin.jvm.internal.l.e(r3, r0)
            android.view.inputmethod.InputMethodManager r3 = (android.view.inputmethod.InputMethodManager) r3
            return r3
        L1d:
            U.L r0 = (U.L) r0
            O.D r3 = r0.f21611i
            boolean r3 = r3.b()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
        L2a:
            com.apple.android.music.social.fragments.SocialUpsellFragment r0 = (com.apple.android.music.social.fragments.SocialUpsellFragment) r0
            r0.finish()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L32:
            int r3 = com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment.f49321f
            com.apple.android.music.settings2.model.a r3 = com.apple.android.music.settings2.model.a.CELLULAR
            com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment r0 = (com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment) r0
            r0.s1(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L3e:
            X.d r0 = (X.C2677d) r0
            z0.M r3 = r0.f25251u
            java.lang.Object r3 = r3.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            return r3
        L51:
            r3 = 0
            m0.q r0 = (p251m0.q) r0
            m0.e r3 = r0.p(r3, r3)
            return r3
        L59:
            ja.c r3 = p202ja.C5107c.f60731a
            r3.getClass()
            ja.E0 r3 = p202ja.C5107c.f()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5107c.f60707C
            r3.h(r2, r1)
            Sb.T4 r3 = Sb.T4.NONE
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r0.setValue(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L73:
            K1.k r0 = (K1.k) r0
            return r0
        L76:
            r3 = 2131361932(0x7f0a008c, float:1.834363E38)
            r1 = 0
            android.content.Context r0 = (android.content.Context) r0
            r2 = 6
            M9.p.d(r0, r3, r1, r2)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
