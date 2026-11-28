package Q7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15709a;

    public /* synthetic */ f(int r1) {
            r0 = this;
            r0.f15709a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            int r7 = r7.f15709a
            switch(r7) {
                case 0: goto L39;
                case 1: goto L34;
                case 2: goto L31;
                case 3: goto L2c;
                case 4: goto Ld;
                case 5: goto L8;
                default: goto L5;
            }
        L5:
            sc.q r7 = p383sc.q.f75641f
            return r7
        L8:
            Xj.c r7 = Nj.Y.f13596a
            Xj.b r7 = Xj.b.f26480b
            return r7
        Ld:
            int r7 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            j8.B r0 = new j8.B
            j8.K r6 = p200j8.K.LOCALITY
            r3 = -4629600977457097547(0xbfc05a708ede54b5, double:-0.12776)
            r5 = 1
            r1 = 4632445811269714942(0x4049c0ebedfa43fe, double:51.5072)
            r0.<init>(r1, r3, r5, r6)
            java.lang.String r7 = "London"
            p202ja.r.h(r0, r7)
            p202ja.r.j(r0, r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L2c:
            androidx.lifecycle.MediatorLiveData r7 = com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel.f()
            return r7
        L31:
            java.lang.String r7 = "updateSharedPlaylists(): PUT rejected"
            return r7
        L34:
            kotlin.Unit r7 = com.apple.android.music.settings2.model.SettingsViewModel.c()
            return r7
        L39:
            androidx.lifecycle.MutableLiveData r7 = com.apple.android.music.common.banner.ActionBannerViewModel.a()
            return r7
    }
}
