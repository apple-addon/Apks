package p181i9;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends C3568x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59737d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59736c = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f59738e = false;

    @Override // com.apple.android.music.common.C3568x
    public final int a(CollectionItemView collectionItemView) {
        if (collectionItemView == null) {
            return this.f42692a;
        }
        if (collectionItemView.getContentType() == 17) {
            String title = collectionItemView.getTitle();
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            if (title.equals(AppleMusicApplication.a.a().getString(R.string.menu_new_playlist))) {
                return R.layout.large_list_item;
            }
        }
        return b(collectionItemView.getContentType());
    }

    @Override // com.apple.android.music.common.C3568x
    public final int b(int i10) {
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
            return this.f59738e ? R.layout.large_list_b_item : R.layout.large_list_item;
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
            int i11 = this.f59736c;
            return i11 != -1 ? i11 : R.layout.header_section_e;
        }
        if (i10 == 30) {
            return R.layout.large_list_e_item;
        }
        if (i10 == 36) {
            return R.layout.small_list_d_item;
        }
        if (i10 == 39) {
            int i12 = this.f59737d;
            return i12 != -1 ? i12 : R.layout.header_section_e;
        }
        if (i10 == 43) {
            return R.layout.large_list_item;
        }
        if (i10 == 47) {
            return R.layout.library_search_layout;
        }
        if (i10 != 26) {
            return i10 != 27 ? this.f42692a : R.layout.medium_list_c3_item;
        }
        return R.layout.small_list_d_item;
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int i10, CollectionItemView collectionItemView) {
        if (collectionItemView != null) {
            return collectionItemView.getContentType();
        }
        return 0;
    }
}
