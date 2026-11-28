package com.apple.android.music.shows;

import com.apple.android.music.R;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.playback.C13449BR;
import lc.C20315c;

/* JADX INFO: renamed from: com.apple.android.music.shows.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15115e extends C12175x {

    /* JADX INFO: renamed from: c */
    public final boolean f51393c;

    /* JADX INFO: renamed from: d */
    public final C20315c f51394d = new C20315c();

    public C15115e(boolean z10) {
        this.f51393c = z10;
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: a */
    public final int mo5656a(CollectionItemView collectionItemView) {
        return mo5657b(collectionItemView.getContentType());
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: b */
    public final int mo5657b(int i10) {
        if (i10 == 6) {
            return R.layout.small_list_d_item;
        }
        if (i10 == 30) {
            return R.layout.header_page_f;
        }
        if (i10 == 27) {
            return this.f51393c ? R.layout.header_page_f : R.layout.stacked_grid_f4;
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
            case C13449BR.showcaseTimeCaption /* 397 */:
                return R.layout.text_block_d;
            case C13449BR.shuffleActionAllowed /* 398 */:
                return R.layout.header_section_a_shows;
            case C13449BR.sideImage /* 399 */:
                return R.layout.episodes_swiping_grid;
            default:
                return this.f51394d.mo5657b(i10);
        }
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: d */
    public final int mo5658d(int i10, CollectionItemView collectionItemView) {
        if (collectionItemView instanceof PageModule) {
            return this.f51394d.mo5658d(i10, collectionItemView);
        }
        if (collectionItemView != null) {
            return collectionItemView.getContentType();
        }
        return 0;
    }
}
