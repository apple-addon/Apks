package com.apple.android.music.download;

import com.apple.android.music.R;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: com.apple.android.music.download.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12360f extends C12175x {

    /* JADX INFO: renamed from: c */
    public C12174w0 f44260c;

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: b */
    public final int mo5657b(int i10) {
        if (i10 == 1) {
            return R.layout.small_list_d_item_download;
        }
        if (i10 != 2) {
            return 0;
        }
        return R.layout.cancel_all;
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: d */
    public final int mo5658d(int i10, CollectionItemView collectionItemView) {
        return this.f44260c.mo7344f(i10);
    }
}
