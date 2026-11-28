package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class B implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19205a;

    public /* synthetic */ B(int r1) {
            r0 = this;
            r0.f19205a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r3 = r3.f19205a
            switch(r3) {
                case 0: goto L4f;
                case 1: goto L46;
                case 2: goto L41;
                case 3: goto L10;
                case 4: goto La;
                default: goto L5;
            }
        L5:
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstants r3 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitConstantsKt.a()
            return r3
        La:
            com.apple.android.music.storeapi.stores.EncryptedKeyStore r3 = new com.apple.android.music.storeapi.stores.EncryptedKeyStore
            r3.<init>()
            return r3
        L10:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r3 = r3.getResources()
            r0 = 2130903093(0x7f030035, float:1.7412994E38)
            int[] r3 = r3.getIntArray(r0)
            java.lang.String r0 = "getIntArray(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2130903092(0x7f030034, float:1.7412992E38)
            int[] r1 = r1.getIntArray(r2)
            kotlin.jvm.internal.l.f(r1, r0)
            Sb.d3 r0 = com.apple.android.music.utils.i1.f51304e
            java.lang.Object r3 = r0.invoke(r3, r1)
            java.util.NavigableMap r3 = (java.util.NavigableMap) r3
            return r3
        L41:
            java.util.List r3 = com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.t1()
            return r3
        L46:
            int r3 = com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment.f43313f
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            z0.C0 r3 = C4.f.h(r3)
            return r3
        L4f:
            kotlin.Unit r3 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.s()
            return r3
    }
}
