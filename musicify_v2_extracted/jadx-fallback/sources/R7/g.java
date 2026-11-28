package R7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends com.apple.android.music.common.w0 implements R7.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.model.notifications.InappPayload f16955c;

    public g(com.apple.android.music.model.notifications.InappPayload r1) {
            r0 = this;
            r0.<init>()
            r0.f16955c = r1
            return
    }

    @Override // R7.f
    public final java.lang.String b() {
            r0 = this;
            com.apple.android.music.model.notifications.InappPayload r0 = r0.f16955c
            java.lang.String r0 = r0.getBannerSetId()
            return r0
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int r1) {
            r0 = this;
            r0 = 1113(0x459, float:1.56E-42)
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            com.apple.android.music.model.notifications.InappPayload r0 = r0.f16955c
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // R7.f
    public final int getViewCount() {
            r0 = this;
            com.apple.android.music.model.notifications.InappPayload r0 = r0.f16955c
            int r0 = r0.getViewCount()
            return r0
    }

    @Override // R7.f
    public final java.lang.String j() {
            r0 = this;
            com.apple.android.music.model.notifications.InappPayload r0 = r0.f16955c
            java.lang.String r0 = r0.getBannerId()
            return r0
    }
}
