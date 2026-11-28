package p163hc;

import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends C3568x {
    @Override // com.apple.android.music.common.C3568x
    public final int a(CollectionItemView collectionItemView) {
        return 0;
    }

    @Override // com.apple.android.music.common.C3568x
    public final int b(int i10) {
        if (i10 != 980) {
            return i10 != R.layout.header_page_d ? R.layout.swiping_feature_a_c : i10;
        }
        return R.layout.header_b2_swiping_grid_c;
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int i10, CollectionItemView collectionItemView) {
        if (i10 == 0) {
            return R.layout.header_page_d;
        }
        return i10 == 1 ? 980 : 981;
    }
}
