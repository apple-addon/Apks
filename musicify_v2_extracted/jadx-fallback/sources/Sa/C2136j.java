package Sa;

/* JADX INFO: renamed from: Sa.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2136j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19296a;

    public /* synthetic */ C2136j(int r1) {
            r0 = this;
            r0.f19296a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r0 = this;
            int r0 = r0.f19296a
            switch(r0) {
                case 0: goto L23;
                case 1: goto L1e;
                case 2: goto L1b;
                case 3: goto L16;
                case 4: goto L10;
                case 5: goto L8;
                default: goto L5;
            }
        L5:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L8:
            r0 = 2131232645(0x7f080785, float:1.8081405E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L10:
            mh.g r0 = new mh.g
            r0.<init>()
            return r0
        L16:
            androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.songcredits.SongCreditsViewModel.a()
            return r0
        L1b:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L1e:
            w9.a r0 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.a()
            return r0
        L23:
            w9.a r0 = com.apple.android.music.settings2.model.AccountSettingsViewModel.f()
            return r0
    }
}
