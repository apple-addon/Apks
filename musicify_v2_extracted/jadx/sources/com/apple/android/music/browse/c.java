package com.apple.android.music.browse;

import com.apple.android.music.L1;
import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends C3568x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p244lc.c f38365c;

    @Override // com.apple.android.music.common.C3568x
    public final int b(int i10) {
        if (1112 == i10) {
            return R.layout.subscription_upsell_button;
        }
        if (1113 == i10) {
            return R.layout.inapp_banner;
        }
        if (1111 == i10) {
            return R.layout.header_page_c_a;
        }
        if (12 == i10) {
            return R.layout.grid_a_c;
        }
        return (30 == i10 || 33 == i10 || 2 == i10) ? R.layout.shows_item : this.f38365c.b(i10);
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int i10, CollectionItemView collectionItemView) {
        if (collectionItemView instanceof PageModule) {
            return this.f38365c.d(i10, collectionItemView);
        }
        L1 l10 = this.f42693b;
        if (l10 != null) {
            return l10.f(i10);
        }
        return 0;
    }
}
