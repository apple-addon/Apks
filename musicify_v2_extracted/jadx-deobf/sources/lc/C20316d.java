package lc;

import com.apple.android.music.R;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: lc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20316d extends C12175x {

    /* JADX INFO: renamed from: c */
    public C20317e f65975c;

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: a */
    public final int mo5656a(CollectionItemView collectionItemView) {
        if (collectionItemView.getContentType() == 2) {
            return R.layout.feature_j;
        }
        this.f65975c.getClass();
        return R.layout.feature_b;
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: b */
    public final int mo5657b(int i10) {
        if (i10 == 2) {
            return R.layout.feature_j;
        }
        this.f65975c.getClass();
        return R.layout.feature_b;
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: d */
    public final int mo5658d(int i10, CollectionItemView collectionItemView) {
        if (collectionItemView.getContentType() == 2) {
            return 2;
        }
        return collectionItemView.getContentType();
    }
}
