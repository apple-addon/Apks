package lc;

import com.apple.android.music.R;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: lc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20313a extends C12175x {
    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: a */
    public final int mo5656a(CollectionItemView collectionItemView) {
        return mo5657b(collectionItemView.getContentType());
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: b */
    public final int mo5657b(int i10) {
        return (i10 == 4 || i10 == 5) ? R.layout.grid_a_c : R.layout.swiping_list_feature;
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: d */
    public final int mo5658d(int i10, CollectionItemView collectionItemView) {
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
