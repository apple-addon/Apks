package p244lc;

import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends C3568x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f64334c = 1;

    @Override // com.apple.android.music.common.C3568x
    public final int a(CollectionItemView collectionItemView) {
        return b(this.f64334c);
    }

    @Override // com.apple.android.music.common.C3568x
    public final int b(int i10) {
        return i10 != 2 ? R.layout.large_list_a_item : R.layout.large_list_d_multiroom;
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int i10, CollectionItemView collectionItemView) {
        return this.f64334c;
    }
}
