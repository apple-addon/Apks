package lc;

import com.apple.android.music.R;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: lc.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class C20320h extends C12175x {
    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: a */
    public int mo5656a(CollectionItemView collectionItemView) {
        return mo5657b(collectionItemView != null ? collectionItemView.getContentType() : 0);
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: b */
    public int mo5657b(int i10) {
        if (i10 == 6) {
            return R.layout.grid_b;
        }
        if (i10 == 27) {
            return R.layout.stacked_grid_f;
        }
        if (i10 == 31) {
            return R.layout.swiping_grid_e;
        }
        if (i10 == 37) {
            return R.layout.grid_b;
        }
        if (i10 == 38) {
            return R.layout.social_profile_cta;
        }
        switch (i10) {
            case 10:
            case 11:
            case 12:
                return R.layout.grid_b;
            default:
                return R.layout.grid_a_c;
        }
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: d */
    public final int mo5658d(int i10, CollectionItemView collectionItemView) {
        if (collectionItemView != null) {
            return collectionItemView.getContentType();
        }
        return -1;
    }
}
