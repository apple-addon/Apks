package Sa;

/* JADX INFO: renamed from: Sa.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2133g implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19290a;

    public /* synthetic */ C2133g(int r1) {
            r0 = this;
            r0.f19290a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r0 = this;
            int r0 = r0.f19290a
            switch(r0) {
                case 0: goto L1d;
                case 1: goto L17;
                case 2: goto L12;
                case 3: goto Ld;
                default: goto L5;
            }
        L5:
            r0 = 1058642330(0x3f19999a, float:0.6)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
        Ld:
            androidx.lifecycle.H r0 = com.apple.android.music.radio2.RadioViewModel.f()
            return r0
        L12:
            bk.c r0 = com.apple.android.music.mediaapi.models.Editorial.b()
            return r0
        L17:
            Ah.a r0 = new Ah.a
            r0.<init>()
            return r0
        L1d:
            kotlin.Unit r0 = com.apple.android.music.settings2.model.AccountSettingsViewModel.p()
            return r0
    }
}
