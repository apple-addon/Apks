package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class O implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1041b;

    public /* synthetic */ O(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1040a = r2
            r0.f1041b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            java.lang.Object r0 = r7.f1041b
            int r7 = r7.f1040a
            switch(r7) {
                case 0: goto L62;
                case 1: goto L57;
                case 2: goto L4d;
                case 3: goto L3e;
                case 4: goto L32;
                case 5: goto L11;
                default: goto L7;
            }
        L7:
            l0.t r0 = (p233l0.C5305t) r0
            p0.p0 r7 = r0.f63374Y
            r7.p()
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            return r7
        L11:
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment r0 = (com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment) r0
            boolean r7 = r0.i1()
            if (r7 == 0) goto L1d
            r0.dismiss()
            goto L2f
        L1d:
            O4.w r1 = E1.M.g(r0)
            android.os.Bundle r3 = Yb.e.f1(r0)
            r4 = 0
            r5 = 0
            r2 = 2131364365(0x7f0a0a0d, float:1.8348565E38)
            r6 = 12
            M9.p.p(r1, r2, r3, r4, r5, r6)
        L2f:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L32:
            int r7 = com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment.f49321f
            com.apple.android.music.settings2.model.a r7 = com.apple.android.music.settings2.model.a.WIFI
            com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment r0 = (com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment) r0
            r0.s1(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L3e:
            com.apple.android.music.library3.LibraryComposeContentFragment r0 = (com.apple.android.music.library3.LibraryComposeContentFragment) r0
            com.apple.android.music.library2.LibraryViewModel r7 = r0.getLibraryViewModel()
            boolean r7 = r7.isServiceDownloading()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
        L4d:
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            oi.l r0 = (p308oi.l) r0
            r0.invoke(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L57:
            Wb.s r0 = (Wb.s) r0
            z0.C0 r7 = r0.f24947a
            java.lang.Object r7 = r7.getValue()
            java.lang.Integer r7 = (java.lang.Integer) r7
            return r7
        L62:
            r7 = 2131361878(0x7f0a0056, float:1.834352E38)
            r1 = 0
            android.content.Context r0 = (android.content.Context) r0
            r2 = 6
            M9.p.d(r0, r7, r1, r2)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
