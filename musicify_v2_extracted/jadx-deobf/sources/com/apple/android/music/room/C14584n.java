package com.apple.android.music.room;

import com.apple.android.music.R;
import com.apple.android.music.common.C12175x;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: com.apple.android.music.room.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class C14584n extends C12175x {

    /* JADX INFO: renamed from: c */
    public boolean f50003c = false;

    /* JADX INFO: renamed from: d */
    public int f50004d = 0;

    /* JADX INFO: renamed from: e */
    public boolean f50005e = true;

    /* JADX WARN: Code duplicated, block: B:20:0x002b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x002e  */
    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: b */
    public int mo5657b(int i10) {
        if (this.f50004d == 0) {
            boolean z10 = this.f50005e;
            boolean z11 = this.f50003c;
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
            this.f50004d = i11;
        }
        return this.f50004d;
    }

    @Override // com.apple.android.music.common.C12175x
    /* JADX INFO: renamed from: d */
    public final int mo5658d(int i10, CollectionItemView collectionItemView) {
        return collectionItemView.getContentType();
    }
}
