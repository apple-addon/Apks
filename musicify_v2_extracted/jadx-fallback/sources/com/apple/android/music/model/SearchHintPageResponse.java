package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SearchHintPageResponse extends Z6.c {
    private java.util.ArrayList<com.apple.android.music.model.SearchHint> hints;
    private boolean isAddMusicMode;
    private java.lang.String title;

    public SearchHintPageResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    private java.util.ArrayList<com.apple.android.music.model.SearchHint> filteredHintsToEditPlaylist(java.util.ArrayList<com.apple.android.music.model.SearchHint> r4) {
            r3 = this;
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r4 = r4.iterator()
        L9:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L43
            java.lang.Object r0 = r4.next()
            com.apple.android.music.model.SearchHint r0 = (com.apple.android.music.model.SearchHint) r0
            java.lang.String r1 = r0.getHintsEntity()
            if (r1 == 0) goto L3f
            com.apple.android.music.model.search.SearchHintEntity r2 = com.apple.android.music.model.search.SearchHintEntity.ALBUM
            java.lang.String r2 = r2.getKey()
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L3f
            com.apple.android.music.model.search.SearchHintEntity r2 = com.apple.android.music.model.search.SearchHintEntity.PLAYLIST
            java.lang.String r2 = r2.getKey()
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L3f
            com.apple.android.music.model.search.SearchHintEntity r2 = com.apple.android.music.model.search.SearchHintEntity.SONG
            java.lang.String r2 = r2.getKey()
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L9
        L3f:
            r3.add(r0)
            goto L9
        L43:
            return r3
    }

    @Override // Z6.c, Z6.f
    public com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            java.util.ArrayList<com.apple.android.music.model.SearchHint> r0 = r0.hints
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
            java.util.ArrayList<com.apple.android.music.model.SearchHint> r0 = r0.hints
            if (r0 == 0) goto L9
            int r0 = r0.size()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public java.util.ArrayList<com.apple.android.music.model.SearchHint> getSearchHints() {
            r0 = this;
            java.util.ArrayList<com.apple.android.music.model.SearchHint> r0 = r0.hints
            return r0
    }

    public void setIsAddMusicMode(boolean r1) {
            r0 = this;
            r0.isAddMusicMode = r1
            if (r1 == 0) goto Lc
            java.util.ArrayList<com.apple.android.music.model.SearchHint> r1 = r0.hints
            java.util.ArrayList r1 = r0.filteredHintsToEditPlaylist(r1)
            r0.hints = r1
        Lc:
            return
    }

    public void setSearchHints(java.util.ArrayList<com.apple.android.music.model.SearchHint> r2) {
            r1 = this;
            boolean r0 = r1.isAddMusicMode
            if (r0 == 0) goto Lb
            java.util.ArrayList r2 = r1.filteredHintsToEditPlaylist(r2)
            r1.hints = r2
            return
        Lb:
            r1.hints = r2
            return
    }
}
