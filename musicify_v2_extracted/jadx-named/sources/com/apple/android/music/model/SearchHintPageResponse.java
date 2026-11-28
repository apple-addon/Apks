package com.apple.android.music.model;

import com.apple.android.music.model.search.SearchHintEntity;
import java.util.ArrayList;
import p524Z6.C8236c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SearchHintPageResponse extends C8236c {
    private ArrayList<SearchHint> hints;
    private boolean isAddMusicMode;
    private String title;

    private ArrayList<SearchHint> filteredHintsToEditPlaylist(ArrayList<SearchHint> arrayList) {
        ArrayList<SearchHint> arrayList2 = new ArrayList<>();
        for (SearchHint searchHint : arrayList) {
            String hintsEntity = searchHint.getHintsEntity();
            if (hintsEntity == null || SearchHintEntity.ALBUM.getKey().equals(hintsEntity) || SearchHintEntity.PLAYLIST.getKey().equals(hintsEntity) || SearchHintEntity.SONG.getKey().equals(hintsEntity)) {
                arrayList2.add(searchHint);
            }
        }
        return arrayList2;
    }

    @Override // p524Z6.C8236c, p524Z6.InterfaceC8239f
    public CollectionItemView getItemAtIndex(int i10) {
        ArrayList<SearchHint> arrayList = this.hints;
        if (arrayList != null) {
            return arrayList.get(i10);
        }
        return null;
    }

    @Override // p524Z6.C8236c, p524Z6.InterfaceC8239f
    public int getItemCount() {
        ArrayList<SearchHint> arrayList = this.hints;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public ArrayList<SearchHint> getSearchHints() {
        return this.hints;
    }

    public void setIsAddMusicMode(boolean z10) {
        this.isAddMusicMode = z10;
        if (z10) {
            this.hints = filteredHintsToEditPlaylist(this.hints);
        }
    }

    public void setSearchHints(ArrayList<SearchHint> arrayList) {
        if (this.isAddMusicMode) {
            this.hints = filteredHintsToEditPlaylist(arrayList);
        } else {
            this.hints = arrayList;
        }
    }
}
