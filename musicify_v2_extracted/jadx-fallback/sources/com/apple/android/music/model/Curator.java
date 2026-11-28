package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Curator extends com.apple.android.music.model.CuratorCollectionItem {
    private java.util.List<java.lang.String> playlistIds;

    public Curator() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.model.CuratorCollectionItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getCaption() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.util.List<java.lang.String> getPlaylistIds() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.playlistIds
            return r0
    }

    @Override // com.apple.android.music.model.CuratorCollectionItem, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getShortDescription() {
            r0 = this;
            r0 = 0
            return r0
    }
}
