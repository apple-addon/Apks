package p181i9;

import com.apple.android.music.R;
import p244lc.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f59735e;

    @Override // p244lc.h, com.apple.android.music.common.C3568x
    public final int b(int i10) {
        if (i10 == 0) {
            return R.layout.library_details_header;
        }
        if (i10 == 2) {
            return this.f59735e ? R.layout.medium_list_item : super.b(i10);
        }
        if (i10 == 17) {
            int i11 = this.f59733c;
            return i11 != 0 ? i11 : R.layout.header_section_e2;
        }
        if (i10 == 39) {
            int i12 = this.f59734d;
            return i12 != 0 ? i12 : R.layout.header_section_e2;
        }
        if (i10 != 43) {
            return i10 != 47 ? super.b(i10) : R.layout.library_search_layout;
        }
        return R.layout.grid_a_c;
    }
}
