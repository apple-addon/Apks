package p691i9;

import com.apple.android.music.R;
import lc.C20320h;

/* JADX INFO: renamed from: i9.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19129a extends C20320h {

    /* JADX INFO: renamed from: c */
    public int f61301c;

    /* JADX INFO: renamed from: d */
    public int f61302d;

    /* JADX INFO: renamed from: e */
    public boolean f61303e;

    @Override // lc.C20320h, com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: b */
    public final int mo5657b(int i10) {
        if (i10 == 0) {
            return R.layout.library_details_header;
        }
        if (i10 == 2) {
            return this.f61303e ? R.layout.medium_list_item : super.mo5657b(i10);
        }
        if (i10 == 17) {
            int i11 = this.f61301c;
            return i11 != 0 ? i11 : R.layout.header_section_e2;
        }
        if (i10 == 39) {
            int i12 = this.f61302d;
            return i12 != 0 ? i12 : R.layout.header_section_e2;
        }
        if (i10 != 43) {
            return i10 != 47 ? super.mo5657b(i10) : R.layout.library_search_layout;
        }
        return R.layout.grid_a_c;
    }
}
