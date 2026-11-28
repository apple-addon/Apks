package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2336b;

    public /* synthetic */ h0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2335a = r2
            r0.f2336b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            r0 = 0
            r1 = 0
            java.lang.Object r2 = r5.f2336b
            int r5 = r5.f2335a
            switch(r5) {
                case 0: goto L132;
                case 1: goto L128;
                case 2: goto L11c;
                case 3: goto L115;
                case 4: goto Lf9;
                case 5: goto Le6;
                case 6: goto Ldf;
                case 7: goto Ld1;
                case 8: goto L86;
                case 9: goto L4c;
                case 10: goto L34;
                case 11: goto L22;
                case 12: goto L1a;
                default: goto L9;
            }
        L9:
            q0.M r2 = (p331q0.M) r2
            O1.c r5 = r2.a()
            float r0 = p331q0.L.f68977b
            float r5 = r5.A1(r0)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            return r5
        L1a:
            l0.b1 r2 = (p233l0.b1) r2
            p291o1.C5571k.d(r2)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L22:
            com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment r2 = (com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment) r2
            com.apple.android.music.social.viewmodel.SocialProfileSetupViewModel r5 = r2.h1()
            androidx.lifecycle.MutableLiveData r5 = r5.getPickedImageUri()
            android.net.Uri r0 = android.net.Uri.EMPTY
            r5.setValue(r0)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L34:
            com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment r2 = (com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment) r2
            Sb.s1 r5 = r2.f50044f
            if (r5 == 0) goto L49
            kotlin.jvm.internal.F<h.c<h.k>> r5 = r5.f20448b
            T r5 = r5.f62969a
            h.c r5 = (p152h.c) r5
            if (r5 == 0) goto L49
            h.k r0 = p152h.l.a()
            r5.a(r0, r1)
        L49:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L4c:
            int r5 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r2 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r2
            android.content.Context r5 = r2.getContext()
            if (r5 == 0) goto L83
            java.lang.String r2 = "clipboard"
            java.lang.Object r2 = r5.getSystemService(r2)
            boolean r3 = r2 instanceof android.content.ClipboardManager
            if (r3 == 0) goto L63
            r1 = r2
            android.content.ClipboardManager r1 = (android.content.ClipboardManager) r1
        L63:
            if (r1 == 0) goto L7a
            P8.a r2 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r2 = r2.a()
            java.lang.String r2 = r2.a()
            java.lang.String r3 = "GUID"
            android.content.ClipData r2 = android.content.ClipData.newPlainText(r3, r2)
            r1.setPrimaryClip(r2)
        L7a:
            java.lang.String r1 = "Copied GUID to ClipBoard"
            android.widget.Toast r5 = android.widget.Toast.makeText(r5, r1, r0)
            r5.show()
        L83:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L86:
            int r5 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r2 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r2
            androidx.fragment.app.t r5 = r2.getActivity()
            boolean r3 = r5 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r3 == 0) goto L95
            com.apple.android.music.common.activity.BaseActivity r5 = (com.apple.android.music.common.activity.BaseActivity) r5
            goto L96
        L95:
            r5 = r1
        L96:
            java.lang.String r3 = "goslo"
            if (r5 == 0) goto La1
            boolean r4 = com.apple.android.music.utils.J0.h(r5, r3)
            if (r4 == 0) goto La1
            r0 = 1
        La1:
            if (r5 == 0) goto Lb8
            if (r0 == 0) goto Lb8
            java.lang.String r0 = "sku_to_buy"
            java.lang.String r1 = "family"
            java.util.HashMap r0 = J3.B.b(r0, r1)
            com.apple.android.music.utils.K0 r1 = new com.apple.android.music.utils.K0
            r1.<init>(r3)
            r1.f51144d = r0
            r5.W(r1)
            goto Lce
        Lb8:
            androidx.lifecycle.C r5 = r2.getViewLifecycleOwner()
            java.lang.String r0 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            androidx.lifecycle.x r5 = E.a.g(r5)
            com.apple.android.music.settings2.fragment.AccountSettingsFragment$c r0 = new com.apple.android.music.settings2.fragment.AccountSettingsFragment$c
            r0.<init>(r2, r1)
            r2 = 3
            Nj.C1699g.c(r5, r1, r1, r0, r2)
        Lce:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Ld1:
            com.apple.android.music.search.d r5 = com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.l
            ic.a r5 = new ic.a
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r2 = (com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment) r2
            androidx.fragment.app.t r0 = r2.getActivity()
            r5.<init>(r0)
            return r5
        Ldf:
            com.apple.android.music.mli.MLIViewModel r2 = (com.apple.android.music.mli.MLIViewModel) r2
            kotlin.Unit r5 = com.apple.android.music.mli.MLIViewModel.j(r2)
            return r5
        Le6:
            int r5 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            o7.E r5 = new o7.E
            com.apple.android.music.collection2.fragment.AlbumPageFragment r2 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r2
            androidx.fragment.app.t r0 = r2.requireActivity()
            java.lang.String r1 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r5.<init>(r0)
            return r5
        Lf9:
            java.util.HashMap<java.lang.String, java.lang.String> r5 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r2
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r5 = r2.A1()
            Qj.x0 r5 = r5.getShaderState()
            java.lang.Object r5 = r5.getValue()
            Ta.n0 r5 = (Ta.n0) r5
            r5.getClass()
            boolean r5 = r5 instanceof Ta.n0.b
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        L115:
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            kotlin.jvm.internal.b r5 = D1.c.s(r2)
            return r5
        L11c:
            b7.B r5 = new b7.B
            b7.b r2 = (p031b7.C3064b) r2
            com.apple.android.music.player.MediaPlaybackService r0 = r2.f35245a
            b7.H r1 = r2.f35250f
            r5.<init>(r0, r1)
            return r5
        L128:
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r2.setValue(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L132:
            Ck.r0 r2 = (Ck.r0) r2
            O.D0 r5 = r2.f()
            return r5
    }
}
