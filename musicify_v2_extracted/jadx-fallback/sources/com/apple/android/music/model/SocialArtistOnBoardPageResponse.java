package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialArtistOnBoardPageResponse extends Z6.c {
    private java.util.ArrayList<com.apple.android.music.model.SocialArtistOnBoard> data;

    public SocialArtistOnBoardPageResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.util.List<com.apple.android.music.model.SocialArtistOnBoard> getData() {
            r0 = this;
            java.util.ArrayList<com.apple.android.music.model.SocialArtistOnBoard> r0 = r0.data
            return r0
    }

    @Override // Z6.c, Z6.f
    public com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            java.util.ArrayList<com.apple.android.music.model.SocialArtistOnBoard> r0 = r0.data
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            return r0
        Lb:
            r0 = 0
            return r0
    }

    @Override // Z6.c, Z6.f
    public int getItemCount() {
            r0 = this;
            java.util.ArrayList<com.apple.android.music.model.SocialArtistOnBoard> r0 = r0.data
            if (r0 == 0) goto L9
            int r0 = r0.size()
            return r0
        L9:
            r0 = 0
            return r0
    }
}
