package p367Ra;

import com.apple.android.music.R;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: Ra.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class C5045a extends C12175x {
    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: b */
    public final int mo5657b(int i10) {
        if (i10 == 17) {
            return R.layout.search_list_a_item;
        }
        return i10 == 10001 ? R.layout.small_list_item_no_artwork : R.layout.small_list_e_item;
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: d */
    public final int mo5658d(int i10, CollectionItemView collectionItemView) {
        if (collectionItemView.getContentType() == 0) {
            return 10001;
        }
        return collectionItemView.getContentType();
    }
}
