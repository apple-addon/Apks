package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class K implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1031b;

    public /* synthetic */ K(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1030a = r2
            r0.f1031b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            java.lang.Object r0 = r3.f1031b
            int r3 = r3.f1030a
            switch(r3) {
                case 0: goto L6f;
                case 1: goto L64;
                case 2: goto L56;
                case 3: goto L4e;
                case 4: goto L47;
                case 5: goto L26;
                case 6: goto L18;
                case 7: goto Le;
                default: goto L7;
            }
        L7:
            java.lang.Exception r0 = (java.lang.Exception) r0
            java.lang.String r3 = com.apple.android.music.profiles2.GenericProfileViewModel.e(r0)
            return r3
        Le:
            l0.t r0 = (p233l0.C5305t) r0
            p0.p0 r3 = r0.f63374Y
            r3.f()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            return r3
        L18:
            int r3 = com.apple.android.music.social.fragments.SocialProfileRoomFragment.f50080c
            com.apple.android.music.social.fragments.SocialProfileRoomFragment r0 = (com.apple.android.music.social.fragments.SocialProfileRoomFragment) r0
            com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel r3 = r0.t1()
            r3.loadMore()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L26:
            int r3 = com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment.f49300c
            android.content.Intent r3 = new android.content.Intent
            r1 = 2132018756(0x7f140644, float:1.9675828E38)
            com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment r0 = (com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment) r0
            java.lang.String r1 = r0.getString(r1)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            android.net.Uri r1 = android.net.Uri.parse(r1)
            java.lang.String r2 = "android.intent.action.VIEW"
            r3.<init>(r2, r1)
            r0.startActivity(r3)     // Catch: android.content.ActivityNotFoundException -> L44
        L44:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L47:
            com.apple.android.music.radio2.RadioViewModel r0 = (com.apple.android.music.radio2.RadioViewModel) r0
            androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.radio2.RadioViewModel.k(r0)
            return r3
        L4e:
            com.apple.android.music.player2.FullScreenVideoActivity r0 = (com.apple.android.music.player2.FullScreenVideoActivity) r0
            r0.finish()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L56:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment) r0
            Sb.s1 r3 = r0.f38845d
            if (r3 == 0) goto L61
            r0 = 3
            r1 = 0
            Sb.InterfaceC2238m1.a(r3, r1, r0)
        L61:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L64:
            X.U r0 = (X.U) r0
            int r3 = r0.o()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            return r3
        L6f:
            V.Z r0 = (V.Z) r0
            int r3 = r0.g()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            return r3
    }
}
