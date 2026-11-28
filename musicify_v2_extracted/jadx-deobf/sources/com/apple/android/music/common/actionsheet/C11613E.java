package com.apple.android.music.common.actionsheet;

import com.apple.android.music.R;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11613E extends C12175x {

    /* JADX INFO: renamed from: c */
    public final int f41964c;

    public C11613E(int i10) {
        this.f41964c = i10;
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: a */
    public final int mo5656a(CollectionItemView collectionItemView) {
        return R.layout.small_list_h_item;
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: d */
    public final int mo5658d(int i10, CollectionItemView collectionItemView) {
        int i11 = this.f41964c;
        return (i11 == 55 || i11 == 56 || i11 == 57 || i11 == 58 || i10 != 0) ? R.layout.small_list_h_item : R.layout.action_sheet_header;
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: b */
    public final int mo5657b(int i10) {
        return i10;
    }
}
