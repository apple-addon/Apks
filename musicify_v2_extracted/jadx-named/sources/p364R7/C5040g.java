package p364R7;

import com.apple.android.music.common.C12174w0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.notifications.InappPayload;

/* JADX INFO: renamed from: R7.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5040g extends C12174w0 implements InterfaceC5039f {

    /* JADX INFO: renamed from: c */
    public final InappPayload f17171c;

    public C5040g(InappPayload inappPayload) {
        this.f17171c = inappPayload;
    }

    @Override // p364R7.InterfaceC5039f
    /* JADX INFO: renamed from: b */
    public final String mo7340b() {
        return this.f17171c.getBannerSetId();
    }

    @Override // com.apple.android.music.common.C12174w0, com.apple.android.music.InterfaceC10579L1
    /* JADX INFO: renamed from: f */
    public final int mo7344f(int i10) {
        return 1113;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        return this.f17171c;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final int getItemCount() {
        return 1;
    }

    @Override // p364R7.InterfaceC5039f
    public final int getViewCount() {
        return this.f17171c.getViewCount();
    }

    @Override // p364R7.InterfaceC5039f
    /* JADX INFO: renamed from: j */
    public final String mo7341j() {
        return this.f17171c.getBannerId();
    }
}
