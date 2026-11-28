package lc;

import com.apple.android.music.R;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: lc.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20322j extends C12175x {
    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: a */
    public final int mo5656a(CollectionItemView collectionItemView) {
        return mo5657b(collectionItemView.getContentType());
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: b */
    public final int mo5657b(int i10) {
        return i10 != 6 ? R.layout.grid_a_c : R.layout.large_list_d_artist_multiroom;
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: d */
    public final int mo5658d(int i10, CollectionItemView collectionItemView) {
        return collectionItemView.getContentType();
    }
}
