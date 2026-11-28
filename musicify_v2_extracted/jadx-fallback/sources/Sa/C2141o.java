package Sa;

/* JADX INFO: renamed from: Sa.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2141o implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19302b;

    public /* synthetic */ C2141o(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f19301a = r2
            r0.f19302b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r7.f19302b
            int r7 = r7.f19301a
            switch(r7) {
                case 0: goto Lff;
                case 1: goto Lf6;
                case 2: goto Le4;
                case 3: goto Lda;
                case 4: goto Lc5;
                case 5: goto Lb9;
                case 6: goto Lae;
                case 7: goto La6;
                case 8: goto L86;
                case 9: goto L74;
                case 10: goto L69;
                default: goto L9;
            }
        L9:
            t7.e r2 = (p397t7.e) r2
            z0.M r7 = r2.f76120e
            java.lang.Object r7 = r7.getValue()
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            float r3 = r2.a()
            t7.a r2 = r2.f76121f
            java.lang.String r4 = "band"
            kotlin.jvm.internal.l.g(r2, r4)
            r4 = 0
            int r5 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r5 >= 0) goto L28
            goto L29
        L28:
            r0 = r1
        L29:
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L2f
        L2d:
            r2 = r4
            goto L46
        L2f:
            float r5 = r2.e()
            float r2 = r2.a()
            int r6 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r6 != 0) goto L3c
            goto L2d
        L3c:
            float r5 = r5 * r3
            float r2 = r2 * r3
            float r6 = r7 - r5
            float r2 = r2 - r5
            float r6 = r6 / r2
            float r2 = p425ui.j.g(r6, r4, r1)
        L46:
            if (r0 == 0) goto L53
            float r5 = -r7
            int r6 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r6 >= 0) goto L4e
            r3 = r1
        L4e:
            float r5 = r5 / r3
            float r4 = p425ui.j.g(r5, r4, r1)
        L53:
            t7.b r3 = new t7.b
            if (r0 == 0) goto L5c
            r0 = 1064514355(0x3f733333, float:0.95)
        L5a:
            float r7 = r7 * r0
            goto L5f
        L5c:
            r0 = 1048576000(0x3e800000, float:0.25)
            goto L5a
        L5f:
            r0 = 1028443344(0x3d4cccd0, float:0.050000012)
            float r4 = r4 * r0
            float r4 = r4 + r1
            float r1 = r1 - r2
            r3.<init>(r7, r4, r1, r2)
            return r3
        L69:
            com.apple.mediaservices.amskit.network.HTTPResponse r2 = (com.apple.mediaservices.amskit.network.HTTPResponse) r2
            boolean r7 = com.apple.mediaservices.amskit.network.HTTPResponse.l(r2)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
        L74:
            com.apple.android.music.social.fragments.SocialEditProfileFragment r2 = (com.apple.android.music.social.fragments.SocialEditProfileFragment) r2
            com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r7 = r2.g1()
            androidx.lifecycle.MutableLiveData r7 = r7.getPickedImageUri()
            android.net.Uri r0 = android.net.Uri.EMPTY
            r7.setValue(r0)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L86:
            int r7 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment r2 = (com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment) r2
            com.apple.android.music.settings2.model.InternalDebugSettingsViewModel r7 = r2.v1()
            Sa.w r0 = Sa.EnumC2148w.APNS_ENVIRONMENT
            ja.B r1 = p202ja.B.f60375a
            ja.E0 r1 = p202ja.B.b()
            O2.e$a<java.lang.String> r2 = p202ja.B.f60380f
            java.lang.String r3 = p202ja.B.f60381g
            java.lang.Object r1 = r1.d(r2, r3)
            java.lang.String r1 = (java.lang.String) r1
            r7.showSelectionDialog(r0, r1)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        La6:
            com.apple.android.music.player2.FullScreenVideoViewModel r2 = (com.apple.android.music.player2.FullScreenVideoViewModel) r2
            r2.setShowBottomSheet(r1)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        Lae:
            com.apple.android.music.library3.LibraryComposeContentFragment r2 = (com.apple.android.music.library3.LibraryComposeContentFragment) r2
            boolean r7 = com.apple.android.music.library3.LibraryComposeContentFragment.u1(r2)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
        Lb9:
            int r7 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            r2.setValue(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        Lc5:
            U.L r2 = (U.L) r2
            int r7 = r2.h()
            if (r7 > 0) goto Ld5
            int r7 = r2.i()
            if (r7 <= 0) goto Ld4
            goto Ld5
        Ld4:
            r0 = r1
        Ld5:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
            return r7
        Lda:
            int r7 = com.apple.android.music.icloud2.fragment.FamilySetupFragment.f43395e
            com.apple.android.music.icloud2.fragment.FamilySetupFragment r2 = (com.apple.android.music.icloud2.fragment.FamilySetupFragment) r2
            r2.y1()
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        Le4:
            Wb.C$a r7 = Wb.C.Companion
            Wb.A r2 = (Wb.A) r2
            z0.z0 r0 = r2.f24848e
            float r0 = r0.a()
            r7.getClass()
            Wb.C r7 = Wb.C.a.a(r0)
            return r7
        Lf6:
            I.c r2 = (I.C1231c) r2
            java.lang.Object r7 = r2.d()
            O1.f r7 = (O1.f) r7
            return r7
        Lff:
            com.apple.android.music.settings2.model.CrossfadeSettingsViewModel r2 = (com.apple.android.music.settings2.model.CrossfadeSettingsViewModel) r2
            kotlin.Unit r7 = com.apple.android.music.settings2.model.CrossfadeSettingsViewModel.b(r2)
            return r7
    }
}
