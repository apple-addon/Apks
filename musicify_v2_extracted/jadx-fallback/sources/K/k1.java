package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k1 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9724b;

    public /* synthetic */ k1(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f9723a = r2
            r0.f9724b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r8 = this;
            r0 = 0
            java.lang.Object r1 = r8.f9724b
            int r8 = r8.f9723a
            switch(r8) {
                case 0: goto Le2;
                case 1: goto Lc5;
                case 2: goto Lbe;
                case 3: goto Lae;
                case 4: goto L97;
                case 5: goto L86;
                case 6: goto L76;
                case 7: goto L67;
                default: goto L8;
            }
        L8:
            q0.j r1 = (p331q0.C5765j) r1
            q0.J r8 = r1.b()
            z0.C0 r0 = r1.f69205e
            java.lang.Object r0 = r0.getValue()
            float r8 = r8.c(r0)
            q0.J r0 = r1.b()
            z0.M r2 = r1.f69206f
            java.lang.Object r2 = r2.getValue()
            float r0 = r0.c(r2)
            float r0 = r0 - r8
            float r2 = java.lang.Math.abs(r0)
            boolean r3 = java.lang.Float.isNaN(r2)
            if (r3 != 0) goto L60
            r3 = 897988541(0x358637bd, float:1.0E-6)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L60
            z0.z0 r1 = r1.f69207g
            float r2 = r1.a()
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L58
            float r1 = r1.a()
            float r1 = r1 - r8
            float r1 = r1 / r0
            int r8 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r8 >= 0) goto L50
            r1 = 0
            goto L62
        L50:
            r8 = 1065353199(0x3f7fffef, float:0.999999)
            int r8 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r8 <= 0) goto L62
            goto L60
        L58:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?"
            r8.<init>(r0)
            throw r8
        L60:
            r1 = 1065353216(0x3f800000, float:1.0)
        L62:
            java.lang.Float r8 = java.lang.Float.valueOf(r1)
            return r8
        L67:
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r1 = (com.apple.android.music.social.viewmodel.SocialProfileViewModel) r1
            java.lang.String r8 = com.apple.android.music.social.viewmodel.SocialProfileViewModel.access$getHandle$p(r1)
            java.lang.String r0 = "reload(): could not resolve handle="
            java.lang.String r1 = " to a profileId"
            java.lang.String r8 = F9.j.c(r0, r8, r1)
            return r8
        L76:
            K.p1 r1 = (K.p1) r1
            z0.A0 r8 = r1.f9759a
            int r8 = r8.p()
            if (r8 != 0) goto L81
            r0 = 1
        L81:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r0)
            return r8
        L86:
            int r8 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            com.apple.android.music.social.fragments.SocialProfileFragment r1 = (com.apple.android.music.social.fragments.SocialProfileFragment) r1
            r1.v1(r0)
            com.apple.android.music.social.viewmodel.SocialProfileViewModel r8 = r1.t1()
            r8.blockProfile()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L97:
            int r8 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            com.apple.android.music.settings2.fragment.SettingsFragment r1 = (com.apple.android.music.settings2.fragment.SettingsFragment) r1
            O4.w r2 = E1.M.g(r1)
            O4.L r5 = r1.f49502d
            r6 = 0
            r3 = 2131364287(0x7f0a09bf, float:1.8348407E38)
            r4 = 0
            r7 = 10
            M9.p.p(r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Lae:
            com.apple.android.music.common.views.b0 r8 = new com.apple.android.music.common.views.b0
            r0 = 2131362777(0x7f0a03d9, float:1.8345344E38)
            r8.<init>(r0)
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r1
            r1.onOptionsItemSelected(r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Lbe:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r1
            ic.a r8 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.t1(r1)
            return r8
        Lc5:
            b0.T1 r1 = (p024b0.T1) r1
            z1.c r8 = r1.f34377b
            z0.C0 r0 = r1.f34376a
            java.lang.Object r0 = r0.getValue()
            z1.Q r0 = (p507z1.Q) r0
            if (r0 == 0) goto Ld8
            z1.P r0 = r0.f86313a
            z1.c r0 = r0.f86303a
            goto Ld9
        Ld8:
            r0 = 0
        Ld9:
            boolean r8 = kotlin.jvm.internal.l.c(r8, r0)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            return r8
        Le2:
            K.m1 r1 = (K.m1) r1
            K.p1 r8 = r1.f9745L
            z0.A0 r8 = r8.f9759a
            int r8 = r8.p()
            float r8 = (float) r8
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            return r8
    }
}
