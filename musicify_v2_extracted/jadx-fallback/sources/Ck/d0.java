package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2311b;

    public /* synthetic */ d0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2310a = r2
            r0.f2311b = r1
            r0.<init>()
            return
    }

    public /* synthetic */ d0(java.lang.String r1, p308oi.a r2) {
            r0 = this;
            r1 = 5
            r0.f2310a = r1
            r0.<init>()
            r0.f2311b = r2
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r5.f2311b
            int r5 = r5.f2310a
            switch(r5) {
                case 0: goto L104;
                case 1: goto Lba;
                case 2: goto L75;
                case 3: goto L6e;
                case 4: goto L42;
                case 5: goto L3a;
                case 6: goto L23;
                case 7: goto L11;
                default: goto L9;
            }
        L9:
            o9.c r5 = new o9.c
            com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache_Impl r2 = (com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache_Impl) r2
            r5.<init>(r2)
            return r5
        L11:
            com.apple.android.music.profiles2.ArtistInfoFragment r2 = (com.apple.android.music.profiles2.ArtistInfoFragment) r2
            boolean r5 = r2.isAdded()
            if (r5 == 0) goto L20
            O4.w r5 = E1.M.g(r2)
            r5.f()
        L20:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L23:
            int r5 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r2 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r2
            android.content.Context r5 = r2.getContext()
            if (r5 == 0) goto L37
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.apple.android.music.common.activity.ConsumptionOnlyActivity> r1 = com.apple.android.music.common.activity.ConsumptionOnlyActivity.class
            r0.<init>(r5, r1)
            r2.startActivity(r0)
        L37:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L3a:
            oi.a r2 = (p308oi.a) r2
            r2.invoke()
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L42:
            int r5 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            com.apple.android.music.collection2.fragment.AlbumPageFragment r2 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r2
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r5 = r2.y1()
            k7.d r5 = r5.getClassicalHelper()
            boolean r5 = r5.d()
            if (r5 == 0) goto L69
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r5 = r2.y1()
            Qj.x0 r5 = r5.isAddMusicMode()
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L69
            r0 = r1
        L69:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
            return r5
        L6e:
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r2 = (com.apple.android.music.settings2.model.DownloadedMusicViewModel) r2
            zh.m r5 = com.apple.android.music.settings2.model.DownloadedMusicViewModel.e(r2)
            return r5
        L75:
            com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment r2 = (com.apple.android.music.onboarding.fragments.WhatsNewAndGDPRFragment) r2
            android.os.Bundle r5 = r2.getArguments()
            if (r5 == 0) goto L87
            java.lang.String r3 = "debug_ui_mode"
            boolean r5 = r5.getBoolean(r3, r0)
            if (r5 != r1) goto L87
            r5 = r1
            goto L88
        L87:
            r5 = r0
        L88:
            if (r5 != 0) goto L8d
            p202ja.C5107c.j(r1)
        L8d:
            android.os.Bundle r3 = r2.getArguments()
            if (r3 == 0) goto L99
            java.lang.String r4 = "needs_privacy_acceptance"
            boolean r0 = r3.getBoolean(r4, r0)
        L99:
            if (r0 == 0) goto Lb4
            if (r5 == 0) goto L9e
            goto Lb4
        L9e:
            boolean r5 = r2.f45683a
            if (r5 == 0) goto La3
            goto Lb7
        La3:
            r2.f45683a = r1
            androidx.lifecycle.x r5 = E.a.g(r2)
            R9.a r0 = new R9.a
            r1 = 0
            r0.<init>(r2, r1)
            r2 = 3
            Nj.C1699g.c(r5, r1, r1, r0, r2)
            goto Lb7
        Lb4:
            r2.dismissAllowingStateLoss()
        Lb7:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Lba:
            O.p r2 = (O.C1768p) r2
            O.Y r5 = r2.c()
            z0.C0 r0 = r2.f14167h
            java.lang.Object r0 = r0.getValue()
            float r5 = r5.c(r0)
            O.Y r0 = r2.c()
            z0.M r1 = r2.f14168i
            java.lang.Object r1 = r1.getValue()
            float r0 = r0.c(r1)
            float r0 = r0 - r5
            float r1 = java.lang.Math.abs(r0)
            boolean r3 = java.lang.Float.isNaN(r1)
            if (r3 != 0) goto Lfd
            r3 = 897988541(0x358637bd, float:1.0E-6)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto Lfd
            float r1 = r2.e()
            float r1 = r1 - r5
            float r1 = r1 / r0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 >= 0) goto Lf6
            r1 = 0
            goto Lff
        Lf6:
            r5 = 1065353199(0x3f7fffef, float:0.999999)
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 <= 0) goto Lff
        Lfd:
            r1 = 1065353216(0x3f800000, float:1.0)
        Lff:
            java.lang.Float r5 = java.lang.Float.valueOf(r1)
            return r5
        L104:
            U.L r2 = (U.L) r2
            U.w r5 = r2.j()
            O.D0 r0 = r5.a()
            int[] r2 = Ck.n0.a.f2384a
            int r0 = r0.ordinal()
            r0 = r2[r0]
            if (r0 == r1) goto L12a
            r1 = 2
            if (r0 != r1) goto L124
            long r0 = r5.c()
            r5 = 32
            long r0 = r0 >> r5
        L122:
            int r5 = (int) r0
            goto L135
        L124:
            ai.n r5 = new ai.n
            r5.<init>()
            throw r5
        L12a:
            long r0 = r5.c()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            goto L122
        L135:
            float r5 = (float) r5
            r0 = 1028443341(0x3d4ccccd, float:0.05)
            float r5 = r5 * r0
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            return r5
    }
}
