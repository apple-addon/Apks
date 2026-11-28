package p244lc;

import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends C3568x {
    @Override // com.apple.android.music.common.C3568x
    public final int a(CollectionItemView collectionItemView) {
        return b(collectionItemView.getContentType());
    }

    @Override // com.apple.android.music.common.C3568x
    public final int b(int i10) {
        return (i10 == 4 || i10 == 5) ? R.layout.grid_a_c : R.layout.swiping_list_feature;
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int i10, CollectionItemView collectionItemView) {
        int contentType = collectionItemView.getContentType();
        if (contentType == 1) {
            return 3;
        }
        if (contentType == 2) {
            return 5;
        }
        if (contentType == 9) {
            return 3;
        }
        if (contentType != 14) {
            return (contentType == 36 || contentType == 42) ? 3 : 4;
        }
        return 5;
    }
}
