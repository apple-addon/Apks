package com.apple.android.music.download;

import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.common.w0;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends C3568x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public w0 f43049c;

    @Override // com.apple.android.music.common.C3568x
    public final int b(int i10) {
        if (i10 == 1) {
            return R.layout.small_list_d_item_download;
        }
        if (i10 != 2) {
            return 0;
        }
        return R.layout.cancel_all;
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int i10, CollectionItemView collectionItemView) {
        return this.f43049c.f(i10);
    }
}
