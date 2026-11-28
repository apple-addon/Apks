package com.apple.android.music.browse;

import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends C3568x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f38371c;

    @Override // com.apple.android.music.common.C3568x
    public int a(CollectionItemView collectionItemView) {
        switch (this.f38371c) {
            case 1:
                return R.layout.shows_item;
            default:
                return super.a(collectionItemView);
        }
    }

    @Override // com.apple.android.music.common.C3568x
    public final int b(int i10) {
        switch (this.f38371c) {
            case 0:
                return (i10 == 1 || i10 == 36 || i10 == 42) ? R.layout.swiping_chart_item_a2 : R.layout.grid_a_c;
            default:
                return R.layout.shows_item;
        }
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int i10, CollectionItemView collectionItemView) {
        switch (this.f38371c) {
            case 0:
                break;
        }
        return collectionItemView.getContentType();
    }
}
