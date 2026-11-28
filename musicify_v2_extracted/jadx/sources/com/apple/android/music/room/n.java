package com.apple.android.music.room;

import com.apple.android.music.R;
import com.apple.android.music.common.C3568x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class n extends C3568x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f48642c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f48643d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f48644e = true;

    /* JADX WARN: Code duplicated, block: B:20:0x002b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x002e  */
    @Override // com.apple.android.music.common.C3568x
    public int b(int i10) {
        if (this.f48643d == 0) {
            boolean z10 = this.f48644e;
            boolean z11 = this.f48642c;
            int i11 = R.layout.grid_b;
            if (z10 || z11) {
                if (i10 == 1) {
                    if (z11) {
                        i11 = R.layout.small_list_d_item;
                    }
                } else if (i10 == 9) {
                    i11 = R.layout.large_list_d_room;
                } else if (i10 == 42 || i10 == 36) {
                    if (z11) {
                        i11 = R.layout.small_list_d_item;
                    }
                } else if (i10 == 37) {
                    i11 = R.layout.profile_list_item;
                }
            }
            this.f48643d = i11;
        }
        return this.f48643d;
    }

    @Override // com.apple.android.music.common.C3568x
    public final int d(int i10, CollectionItemView collectionItemView) {
        return collectionItemView.getContentType();
    }
}
