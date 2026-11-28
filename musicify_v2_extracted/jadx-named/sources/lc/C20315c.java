package lc;

import com.apple.android.music.R;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;

/* JADX INFO: renamed from: lc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C20315c extends C12175x {
    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: b */
    public final int mo5657b(int i10) {
        if (i10 == 316) {
            return R.layout.showcase_swiping_grid;
        }
        if (i10 == 322) {
            return R.layout.large_list_a;
        }
        if (i10 != 332) {
            if (i10 == 345 || i10 == 385) {
                return R.layout.swiping_feature_d;
            }
            if (i10 == 387) {
                return R.layout.swiping_feature_b_j;
            }
            if (i10 == 391) {
                return R.layout.large_list_a;
            }
            if (i10 == 402) {
                return R.layout.header_a_stacked_grid_a;
            }
            if (i10 == 407) {
                return R.layout.paragraph_b_layout;
            }
            switch (i10) {
                case 326:
                    return R.layout.swiping_feature_a_c;
                case 327:
                    return R.layout.swiping_chart_a2_b;
                case 328:
                    break;
                default:
                    switch (i10) {
                        case 9000:
                            return R.layout.swiping_chart_expanded;
                        case 9001:
                            return R.layout.swiping_chart_a2_b;
                        case 9002:
                            return R.layout.header_a_swiping_grid_b;
                        default:
                            return R.layout.empty_layout;
                    }
            }
        }
        return R.layout.header_a_swiping_grid_b;
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: d */
    public final int mo5658d(int i10, CollectionItemView collectionItemView) {
        if (!(collectionItemView instanceof PageModule)) {
            return 0;
        }
        PageModule pageModule = (PageModule) collectionItemView;
        int kind = pageModule.getKind();
        if (kind != 326 && kind != 327) {
            if (kind == 388) {
                if (pageModule.getContentItems().size() != 0 && pageModule.getContentItems().get(0).getContentType() == 9 && pageModule.getDisplayType() == PageModule.DisplayType.COMPACT) {
                    return kind;
                }
                return 9001;
            }
            if (kind != 401) {
                return kind;
            }
        }
        if (pageModule.getContentItems().size() == 0 || pageModule.getContentItems().get(0) == null) {
            return kind;
        }
        int contentType = pageModule.getContentItems().get(0).getContentType();
        PageModule.DisplayType displayType = pageModule.getDisplayType();
        PageModule.DisplayType displayType2 = PageModule.DisplayType.EXPANDED;
        if (displayType == displayType2 && (contentType == 3 || contentType == 4)) {
            return 9000;
        }
        if (contentType == 9 && pageModule.getDisplayType() == displayType2) {
            return 9001;
        }
        if (contentType == 6 || contentType == 11 || contentType == 12 || contentType == 10) {
            return 9002;
        }
        return kind;
    }
}
