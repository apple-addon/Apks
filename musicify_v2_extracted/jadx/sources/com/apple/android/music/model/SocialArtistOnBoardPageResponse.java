package com.apple.android.music.model;

import Z6.c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialArtistOnBoardPageResponse extends c {
    private ArrayList<SocialArtistOnBoard> data;

    public List<SocialArtistOnBoard> getData() {
        return this.data;
    }

    @Override // Z6.c, Z6.f
    public CollectionItemView getItemAtIndex(int i10) {
        ArrayList<SocialArtistOnBoard> arrayList = this.data;
        if (arrayList != null) {
            return arrayList.get(i10);
        }
        return null;
    }

    @Override // Z6.c, Z6.f
    public int getItemCount() {
        ArrayList<SocialArtistOnBoard> arrayList = this.data;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }
}
