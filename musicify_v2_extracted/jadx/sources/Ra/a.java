package Ra;

import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class a extends C3568x {
    @Override // com.apple.android.music.common.C3568x
    public final int b(int i10) {
        if (i10 == 17) {
            return R.layout.search_list_a_item;
        }
        return i10 == 10001 ? R.layout.small_list_item_no_artwork : R.layout.small_list_e_item;
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int i10, CollectionItemView collectionItemView) {
        if (collectionItemView.getContentType() == 0) {
            return 10001;
        }
        return collectionItemView.getContentType();
    }
}
