package com.apple.android.music.model;

import java.util.ArrayList;
import java.util.List;
import p524Z6.C8236c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialArtistOnBoardPageResponse extends C8236c {
    private ArrayList<SocialArtistOnBoard> data;

    public List<SocialArtistOnBoard> getData() {
        return this.data;
    }

    @Override // p524Z6.C8236c, p524Z6.InterfaceC8239f
    public CollectionItemView getItemAtIndex(int i10) {
        ArrayList<SocialArtistOnBoard> arrayList = this.data;
        if (arrayList != null) {
            return arrayList.get(i10);
        }
        return null;
    }

    @Override // p524Z6.C8236c, p524Z6.InterfaceC8239f
    public int getItemCount() {
        ArrayList<SocialArtistOnBoard> arrayList = this.data;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }
}
