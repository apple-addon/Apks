package com.apple.android.music.common.actionsheet;

import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E extends C3568x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f40774c;

    public E(int i10) {
        this.f40774c = i10;
    }

    @Override // com.apple.android.music.common.C3568x
    public final int a(CollectionItemView collectionItemView) {
        return R.layout.small_list_h_item;
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int i10, CollectionItemView collectionItemView) {
        int i11 = this.f40774c;
        return (i11 == 55 || i11 == 56 || i11 == 57 || i11 == 58 || i10 != 0) ? R.layout.small_list_h_item : R.layout.action_sheet_header;
    }

    @Override // com.apple.android.music.common.C3568x
    public final int b(int i10) {
        return i10;
    }
}
