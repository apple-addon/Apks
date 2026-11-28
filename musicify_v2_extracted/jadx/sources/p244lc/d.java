package p244lc;

import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends C3568x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f64333c;

    @Override // com.apple.android.music.common.C3568x
    public final int a(CollectionItemView collectionItemView) {
        if (collectionItemView.getContentType() == 2) {
            return R.layout.feature_j;
        }
        this.f64333c.getClass();
        return R.layout.feature_b;
    }

    @Override // com.apple.android.music.common.C3568x
    public final int b(int i10) {
        if (i10 == 2) {
            return R.layout.feature_j;
        }
        this.f64333c.getClass();
        return R.layout.feature_b;
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int i10, CollectionItemView collectionItemView) {
        if (collectionItemView.getContentType() == 2) {
            return 2;
        }
        return collectionItemView.getContentType();
    }
}
