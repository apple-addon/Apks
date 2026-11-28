package F7;

/* JADX INFO: renamed from: F7.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1124c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3993b;

    public /* synthetic */ C1124c(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f3992a = r2
            r0.f3993b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r3.f3993b
            int r3 = r3.f3992a
            switch(r3) {
                case 0: goto Lb6;
                case 1: goto La8;
                case 2: goto L97;
                case 3: goto L8c;
                case 4: goto L77;
                case 5: goto L66;
                case 6: goto L55;
                case 7: goto L43;
                case 8: goto L36;
                case 9: goto L25;
                case 10: goto L1b;
                case 11: goto L10;
                default: goto L9;
            }
        L9:
            o0.i r2 = (p290o0.i) r2
            o0.m r3 = r2.f66373d
            m1.A r3 = r3.f66386a
            return r3
        L10:
            lb.b r2 = (p243lb.b) r2
            ai.t r3 = r2.f64297d
            java.lang.Object r3 = r3.getValue()
            com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface r3 = (com.apple.android.music.storeapi.stores.interfaces.UserProfileStoreInterface) r3
            return r3
        L1b:
            oi.a r2 = (p308oi.a) r2
            if (r2 == 0) goto L22
            r2.invoke()
        L22:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L25:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Error approving follow request "
            r3.<init>(r0)
            java.lang.String r2 = (java.lang.String) r2
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            return r3
        L36:
            int r3 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            com.apple.android.music.social.fragments.SocialProfileFragment r2 = (com.apple.android.music.social.fragments.SocialProfileFragment) r2
            Yb.f.dismissModalBottomSheet$default(r2, r0, r1, r0)
            r2.v1(r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L43:
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r2 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r2
            boolean r3 = r2.isAdded()
            if (r3 == 0) goto L52
            O4.w r3 = E1.M.g(r2)
            r3.f()
        L52:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L55:
            int r3 = com.apple.android.music.search.fragments.viewpager.C4063b.f48984n0
            ic.a r3 = new ic.a
            com.apple.android.music.search.fragments.viewpager.b r2 = (com.apple.android.music.search.fragments.viewpager.C4063b) r2
            androidx.fragment.app.t r0 = r2.getActivity()
            r2.getParentFragment()
            r3.<init>(r0)
            return r3
        L66:
            com.apple.android.music.player2.m r3 = com.apple.android.music.player2.EnumC3996m.LANGUAGES
            int r3 = r3.getId()
            com.apple.android.music.player2.FullScreenVideoViewModel r2 = (com.apple.android.music.player2.FullScreenVideoViewModel) r2
            r2.setBottomSheetMenuId(r3)
            r2.setShowBottomSheet(r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L77:
            int r3 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            com.apple.android.music.library3.LibraryComposeContentFragment r2 = (com.apple.android.music.library3.LibraryComposeContentFragment) r2
            com.apple.android.music.library2.LibraryViewModel r3 = r2.getLibraryViewModel()
            r3.setIgnoreAllLibraryImportUpdates(r1)
            com.apple.android.music.library2.LibraryViewModel r3 = r2.getLibraryViewModel()
            r3.notifyProgressBannerChanged(r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L8c:
            X.d r2 = (X.C2677d) r2
            int r3 = r2.o()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            return r3
        L97:
            I.c r2 = (I.C1231c) r2
            java.lang.Object r3 = r2.d()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            return r3
        La8:
            U.k r3 = new U.k
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Object r0 = r2.getValue()
            oi.l r0 = (p308oi.l) r0
            r3.<init>(r0)
            return r3
        Lb6:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r2 = (com.apple.android.music.collection2.viewmodel.AlbumViewModel) r2
            Qj.x0 r3 = com.apple.android.music.collection2.viewmodel.AlbumViewModel.o(r2)
            return r3
    }
}
