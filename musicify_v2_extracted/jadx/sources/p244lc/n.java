package p244lc;

import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n extends C3568x {
    @Override // com.apple.android.music.common.C3568x
    public final int a(CollectionItemView collectionItemView) {
        return R.layout.showcase;
    }

    @Override // com.apple.android.music.common.C3568x
    public final int b(int i10) {
        return R.layout.showcase;
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int i10, CollectionItemView collectionItemView) {
        return collectionItemView.getContentType();
    }
}
