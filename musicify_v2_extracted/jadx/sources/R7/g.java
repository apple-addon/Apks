package R7;

import com.apple.android.music.common.w0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.notifications.InappPayload;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends w0 implements f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InappPayload f16955c;

    public g(InappPayload inappPayload) {
        this.f16955c = inappPayload;
    }

    @Override // R7.f
    public final String b() {
        return this.f16955c.getBannerSetId();
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int i10) {
        return 1113;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        return this.f16955c;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
        return 1;
    }

    @Override // R7.f
    public final int getViewCount() {
        return this.f16955c.getViewCount();
    }

    @Override // R7.f
    public final String j() {
        return this.f16955c.getBannerId();
    }
}
