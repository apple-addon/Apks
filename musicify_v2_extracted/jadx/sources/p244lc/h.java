package p244lc;

import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class h extends C3568x {
    @Override // com.apple.android.music.common.C3568x
    public int a(CollectionItemView collectionItemView) {
        return b(collectionItemView != null ? collectionItemView.getContentType() : 0);
    }

    @Override // com.apple.android.music.common.C3568x
    public int b(int i10) {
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

    @Override // com.apple.android.music.common.C3568x
    public final int d(int i10, CollectionItemView collectionItemView) {
        if (collectionItemView != null) {
            return collectionItemView.getContentType();
        }
        return -1;
    }
}
