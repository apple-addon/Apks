package L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11343a;

    public /* synthetic */ m(int r1) {
            r0 = this;
            r0.f11343a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r1 = r1.f11343a
            switch(r1) {
                case 0: goto L37;
                case 1: goto L32;
                case 2: goto L2d;
                case 3: goto L2a;
                case 4: goto L22;
                case 5: goto L1d;
                case 6: goto L15;
                case 7: goto La;
                default: goto L5;
            }
        L5:
            m1.o r1 = p446w0.W1.f78708a
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            return r1
        La:
            mc.O r1 = p263mc.O.f65263a
            r1.getClass()
            p263mc.O.j()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L15:
            mh.W r1 = new mh.W
            r0 = 10
            r1.<init>(r0)
            return r1
        L1d:
            androidx.lifecycle.MutableLiveData r1 = com.apple.android.music.profiles2.GenericProfileViewModel.c()
            return r1
        L22:
            int r1 = com.apple.android.music.profiles2.ArtistFragment.f47871f
            k7.e r1 = new k7.e
            r1.<init>()
            return r1
        L2a:
            fk.g0 r1 = gk.u.f58939b
            return r1
        L2d:
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitTypography r1 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt.b()
            return r1
        L32:
            kotlin.Unit r1 = com.apple.android.music.settings2.model.SettingsViewModel.e()
            return r1
        L37:
            L0.l r1 = new L0.l
            r0 = 0
            r1.<init>(r0)
            return r1
    }
}
