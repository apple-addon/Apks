package p343Q7;

import com.apple.android.music.R;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.model.CollectionItemView;
import p691i9.C19131c;

/* JADX INFO: renamed from: Q7.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4749h extends C12175x {

    /* JADX INFO: renamed from: c */
    public C19131c f15906c;

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: b */
    public final int mo5657b(int i10) {
        if (1112 == i10) {
            return R.layout.subscription_upsell_button;
        }
        return 1113 == i10 ? R.layout.inapp_banner : this.f15906c.mo5657b(i10);
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: c */
    public final void mo7032c(C12174w0 c12174w0) {
        this.f43899b = c12174w0;
        this.f15906c.f43899b = c12174w0;
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: d */
    public final int mo5658d(int i10, CollectionItemView collectionItemView) {
        int iMo5658d = super.mo5658d(i10, collectionItemView);
        return (iMo5658d == 1112 || iMo5658d == 1113) ? iMo5658d : this.f15906c.mo5658d(i10, collectionItemView);
    }
}
