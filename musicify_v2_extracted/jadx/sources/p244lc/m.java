package p244lc;

import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends C3568x {
    @Override // com.apple.android.music.common.C3568x
    public final int a(CollectionItemView collectionItemView) {
        return b(collectionItemView.getContentType());
    }

    @Override // com.apple.android.music.common.C3568x
    public final int b(int i10) {
        if (i10 == 2) {
            return R.layout.large_list_d_multiroom;
        }
        if (i10 != 4) {
            return i10 != 14 ? R.layout.grid_b : R.layout.large_list_d_multiroom;
        }
        return R.layout.grid_a_c;
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int i10, CollectionItemView collectionItemView) {
        return collectionItemView.getContentType();
    }
}
