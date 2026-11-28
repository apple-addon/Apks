package lc;

import com.apple.android.music.R;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: lc.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20325m extends C12175x {
    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: a */
    public final int mo5656a(CollectionItemView collectionItemView) {
        return mo5657b(collectionItemView.getContentType());
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: b */
    public final int mo5657b(int i10) {
        if (i10 == 2) {
            return R.layout.large_list_d_multiroom;
        }
        if (i10 != 4) {
            return i10 != 14 ? R.layout.grid_b : R.layout.large_list_d_multiroom;
        }
        return R.layout.grid_a_c;
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: d */
    public final int mo5658d(int i10, CollectionItemView collectionItemView) {
        return collectionItemView.getContentType();
    }
}
