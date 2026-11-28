package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Playlist extends com.apple.android.music.model.PlaylistCollectionItem implements com.apple.android.music.model.CollectionChildrenSource {
    private java.lang.String cloudId;
    private java.lang.String cloudLibraryUniversalId;
    private java.util.Map<java.lang.String, java.lang.Object> editorialVideos;
    private java.lang.String globalId;
    private int libraryTrackCount;

    @com.google.gson.annotations.SerializedName("playlistId")
    public java.lang.String playlistId;

    public Playlist() {
            r1 = this;
            r1.<init>()
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r1.editorialVideos = r0
            return
    }

    @Override // com.apple.android.music.model.PlaylistCollectionItem, com.apple.android.music.model.CollectionChildrenSource
    public java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> getChildren() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r0 = r0.children
            return r0
    }

    public java.lang.String getCloudId() {
            r0 = this;
            java.lang.String r0 = r0.cloudId
            return r0
    }

    public java.lang.String getCloudLibraryUniversalId() {
            r0 = this;
            java.lang.String r0 = r0.cloudLibraryUniversalId
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getDescription() {
            r1 = this;
            com.apple.android.music.model.Notes r0 = r1.notes
            if (r0 == 0) goto L9
            java.lang.String r1 = r0.getStandardNotes()
            return r1
        L9:
            java.lang.String r1 = super.getDescription()
            return r1
    }

    public java.util.Map<java.lang.String, java.lang.Object> getEditorialVideos() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.editorialVideos
            return r0
    }

    public java.lang.String getGlobalId() {
            r0 = this;
            java.lang.String r0 = r0.globalId
            return r0
    }

    public int getLibraryTrackCount() {
            r0 = this;
            int r0 = r0.libraryTrackCount
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getShortDescription() {
            r1 = this;
            com.apple.android.music.model.Notes r0 = r1.notes
            if (r0 == 0) goto L9
            java.lang.String r1 = r0.getShortNotes()
            return r1
        L9:
            java.lang.String r1 = super.getDescription()
            return r1
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getTitle() {
            r2 = this;
            java.lang.String r0 = super.getTitle()
            if (r0 == 0) goto L16
            java.lang.String r2 = super.getTitle()
            r0 = 63
            r1 = 0
            android.text.Spanned r2 = android.text.Html.fromHtml(r2, r0, r1, r1)
            java.lang.String r2 = r2.toString()
            return r2
        L16:
            java.lang.String r2 = super.getTitle()
            return r2
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public int getTrackCount() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.childrenIds
            if (r0 == 0) goto L9
            int r0 = r0.size()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.CollectionChildrenSource
    public void setChildren(java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r1) {
            r0 = this;
            r0.children = r1
            return
    }

    public void setCloudId(java.lang.String r1) {
            r0 = this;
            r0.cloudId = r1
            return
    }

    public void setCloudLibraryUniversalId(java.lang.String r1) {
            r0 = this;
            r0.cloudLibraryUniversalId = r1
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDescription(java.lang.String r2) {
            r1 = this;
            com.apple.android.music.model.Notes r0 = r1.notes
            if (r0 != 0) goto Lb
            com.apple.android.music.model.Notes r0 = new com.apple.android.music.model.Notes
            r0.<init>()
            r1.notes = r0
        Lb:
            com.apple.android.music.model.Notes r1 = r1.notes
            r1.setStandardNotes(r2)
            return
    }

    public void setEditorialVideos(java.util.Map<java.lang.String, java.lang.Object> r1) {
            r0 = this;
            r0.editorialVideos = r1
            return
    }

    public void setGlobalId(java.lang.String r1) {
            r0 = this;
            r0.globalId = r1
            return
    }

    public void setLibraryTrackCount(int r1) {
            r0 = this;
            r0.libraryTrackCount = r1
            return
    }

    @Override // com.apple.android.music.model.PlaylistCollectionItem, com.apple.android.music.model.BaseContentItem
    public void uniteDataFrom(com.apple.android.music.model.BaseContentItem r2) {
            r1 = this;
            super.uniteDataFrom(r2)
            boolean r0 = r2 instanceof com.apple.android.music.model.Playlist
            if (r0 == 0) goto L15
            com.apple.android.music.model.Playlist r2 = (com.apple.android.music.model.Playlist) r2
            java.lang.String r0 = r2.playlistId
            if (r0 == 0) goto Lf
            r1.playlistId = r0
        Lf:
            java.lang.String r2 = r2.cloudId
            if (r2 == 0) goto L15
            r1.cloudId = r2
        L15:
            return
    }
}
