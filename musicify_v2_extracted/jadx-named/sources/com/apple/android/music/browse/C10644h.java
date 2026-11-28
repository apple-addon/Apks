package com.apple.android.music.browse;

import com.apple.android.music.R;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: com.apple.android.music.browse.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10644h extends C12175x {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f39538c;

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: a */
    public int mo5656a(CollectionItemView collectionItemView) {
        switch (this.f39538c) {
            case 1:
                return R.layout.shows_item;
            default:
                return super.mo5656a(collectionItemView);
        }
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: b */
    public final int mo5657b(int i10) {
        switch (this.f39538c) {
            case 0:
                return (i10 == 1 || i10 == 36 || i10 == 42) ? R.layout.swiping_chart_item_a2 : R.layout.grid_a_c;
            default:
                return R.layout.shows_item;
        }
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: d */
    public final int mo5658d(int i10, CollectionItemView collectionItemView) {
        switch (this.f39538c) {
            case 0:
                break;
        }
        return collectionItemView.getContentType();
    }
}
