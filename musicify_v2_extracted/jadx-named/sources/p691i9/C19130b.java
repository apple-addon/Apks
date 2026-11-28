package p691i9;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: i9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19130b extends C12175x {

    /* JADX INFO: renamed from: d */
    public int f61305d;

    /* JADX INFO: renamed from: c */
    public int f61304c = -1;

    /* JADX INFO: renamed from: e */
    public boolean f61306e = false;

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: a */
    public final int mo5656a(CollectionItemView collectionItemView) {
        if (collectionItemView == null) {
            return this.f43898a;
        }
        if (collectionItemView.getContentType() == 17) {
            String title = collectionItemView.getTitle();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            if (title.equals(AppleMusicApplication.C10541a.m15193a().getString(R.string.menu_new_playlist))) {
                return R.layout.large_list_item;
            }
        }
        return mo5657b(collectionItemView.getContentType());
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: b */
    public final int mo5657b(int i10) {
        if (i10 == 0) {
            return R.layout.library_details_header;
        }
        if (i10 == 1) {
            return R.layout.small_list_d_item;
        }
        if (i10 == 2) {
            return R.layout.medium_list_item;
        }
        if (i10 == 3) {
            return R.layout.small_list_d_item;
        }
        if (i10 == 4) {
            return this.f61306e ? R.layout.large_list_b_item : R.layout.large_list_item;
        }
        if (i10 == 6) {
            return R.layout.large_list_c2_item;
        }
        if (i10 == 7) {
            return R.layout.small_list_f_item;
        }
        if (i10 == 8) {
            return R.layout.large_list_a_item;
        }
        if (i10 == 17) {
            int i11 = this.f61304c;
            return i11 != -1 ? i11 : R.layout.header_section_e;
        }
        if (i10 == 30) {
            return R.layout.large_list_e_item;
        }
        if (i10 == 36) {
            return R.layout.small_list_d_item;
        }
        if (i10 == 39) {
            int i12 = this.f61305d;
            return i12 != -1 ? i12 : R.layout.header_section_e;
        }
        if (i10 == 43) {
            return R.layout.large_list_item;
        }
        if (i10 == 47) {
            return R.layout.library_search_layout;
        }
        if (i10 != 26) {
            return i10 != 27 ? this.f43898a : R.layout.medium_list_c3_item;
        }
        return R.layout.small_list_d_item;
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: d */
    public final int mo5658d(int i10, CollectionItemView collectionItemView) {
        if (collectionItemView != null) {
            return collectionItemView.getContentType();
        }
        return 0;
    }
}
