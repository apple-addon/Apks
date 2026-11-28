package com.apple.android.music.shows;

import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends C3568x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f50022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p244lc.c f50023d = new p244lc.c();

    public e(boolean z10) {
        this.f50022c = z10;
    }

    @Override // com.apple.android.music.common.C3568x
    public final int a(CollectionItemView collectionItemView) {
        return b(collectionItemView.getContentType());
    }

    @Override // com.apple.android.music.common.C3568x
    public final int b(int i10) {
        if (i10 == 6) {
            return R.layout.small_list_d_item;
        }
        if (i10 == 30) {
            return R.layout.header_page_f;
        }
        if (i10 == 27) {
            return this.f50022c ? R.layout.header_page_f : R.layout.stacked_grid_f4;
        }
        if (i10 == 28) {
            return R.layout.text_block_e;
        }
        if (i10 == 33) {
            return R.layout.header_page_e;
        }
        if (i10 == 34) {
            return R.layout.text_block_d_item;
        }
        switch (i10) {
            case BR.showcaseTimeCaption /* 397 */:
                return R.layout.text_block_d;
            case BR.shuffleActionAllowed /* 398 */:
                return R.layout.header_section_a_shows;
            case BR.sideImage /* 399 */:
                return R.layout.episodes_swiping_grid;
            default:
                return this.f50023d.b(i10);
        }
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int i10, CollectionItemView collectionItemView) {
        if (collectionItemView instanceof PageModule) {
            return this.f50023d.d(i10, collectionItemView);
        }
        if (collectionItemView != null) {
            return collectionItemView.getContentType();
        }
        return 0;
    }
}
