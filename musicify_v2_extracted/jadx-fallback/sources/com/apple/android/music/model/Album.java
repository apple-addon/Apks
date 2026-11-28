package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Album extends com.apple.android.music.model.AlbumCollectionItem implements com.apple.android.music.model.CollectionChildrenSource {

    @com.google.gson.annotations.SerializedName("artistUrl")
    private java.lang.String artistUrl;

    @com.google.gson.annotations.SerializedName("children")
    private java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> children;

    @com.google.gson.annotations.SerializedName("childrenIds")
    private java.util.List<java.lang.String> childrenIds;
    private java.util.Map<java.lang.String, java.lang.Object> editorialVideos;
    private boolean hasPrimaryArtist;
    private boolean setImageOnChildren;

    public Album() {
            r1 = this;
            r1.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.childrenIds = r0
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            r1.children = r0
            r1.editorialVideos = r0
            return
    }

    public static boolean isRepresentingMediaType(com.apple.android.music.model.CollectionItemView r2, int r3) {
            boolean r0 = r2 instanceof com.apple.android.music.model.extensions.Delegator
            if (r0 == 0) goto L15
            com.apple.android.music.model.extensions.Delegator r2 = (com.apple.android.music.model.extensions.Delegator) r2
            java.lang.Object r2 = r2.getDelegate()
            boolean r0 = r2 instanceof com.apple.android.music.model.CollectionItemView
            if (r0 == 0) goto L30
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            boolean r2 = isRepresentingMediaType(r2, r3)
            return r2
        L15:
            int r0 = r2.getContentType()
            r1 = 3
            if (r0 != r1) goto L30
            boolean r0 = r2 instanceof com.apple.android.music.model.AlbumCollectionItem
            if (r0 == 0) goto L30
            com.apple.android.music.model.AlbumCollectionItem r2 = (com.apple.android.music.model.AlbumCollectionItem) r2
            int r0 = r2.getItemCount()
            r1 = 1
            if (r0 != r1) goto L30
            int r2 = r2.getAlbumMediaType()
            if (r2 != r3) goto L30
            return r1
        L30:
            r2 = 0
            return r2
    }

    public java.lang.String getArtistUrl() {
            r0 = this;
            java.lang.String r0 = r0.artistUrl
            return r0
    }

    @Override // com.apple.android.music.model.CollectionChildrenSource
    public java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> getChildren() {
            r3 = this;
            boolean r0 = r3.setImageOnChildren
            if (r0 != 0) goto L36
            java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r0 = r3.children
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        Le:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L33
            java.lang.Object r1 = r0.next()
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            java.lang.String r2 = r1.getImageUrl()
            if (r2 != 0) goto Le
            com.apple.android.music.model.Artwork r2 = r3.artwork
            if (r2 == 0) goto L27
            java.lang.String r2 = r2.url
            goto L28
        L27:
            r2 = 0
        L28:
            r1.setImageUrl(r2)
            com.apple.android.music.model.Artwork r2 = r3.artwork
            java.lang.String r2 = r2.bgColor
            r1.setArtworkBGColor(r2)
            goto Le
        L33:
            r0 = 1
            r3.setImageOnChildren = r0
        L36:
            java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r3 = r3.children
            return r3
    }

    @Override // com.apple.android.music.model.CollectionChildrenSource
    public java.util.List<java.lang.String> getChildrenIds() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.childrenIds
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getDescription() {
            r1 = this;
            com.apple.android.music.model.Notes r0 = r1.notes
            if (r0 == 0) goto L20
            java.lang.String r0 = r0.getStandardNotes()
            if (r0 == 0) goto L11
            com.apple.android.music.model.Notes r1 = r1.notes
            java.lang.String r1 = r1.getStandardNotes()
            return r1
        L11:
            com.apple.android.music.model.Notes r0 = r1.notes
            java.lang.String r0 = r0.getShortNotes()
            if (r0 == 0) goto L20
            com.apple.android.music.model.Notes r1 = r1.notes
            java.lang.String r1 = r1.getShortNotes()
            return r1
        L20:
            java.lang.String r1 = super.getDescription()
            return r1
    }

    public java.util.Map<java.lang.String, java.lang.Object> getEditorialVideos() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.editorialVideos
            return r0
    }

    @Override // com.apple.android.music.model.AlbumCollectionItem, com.apple.android.music.model.BaseContentItem
    public int getTrackCount() {
            r1 = this;
            java.util.List<java.lang.String> r0 = r1.childrenIds
            if (r0 == 0) goto L11
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L11
            java.util.List<java.lang.String> r1 = r1.childrenIds
            int r1 = r1.size()
            return r1
        L11:
            int r1 = super.getTrackCount()
            return r1
    }

    public boolean isHasPrimaryArtist() {
            r0 = this;
            boolean r0 = r0.hasPrimaryArtist
            return r0
    }

    public void setArtistUrl(java.lang.String r1) {
            r0 = this;
            r0.artistUrl = r1
            return
    }

    @Override // com.apple.android.music.model.CollectionChildrenSource
    public void setChildren(java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r1) {
            r0 = this;
            r0.children = r1
            return
    }

    @Override // com.apple.android.music.model.CollectionChildrenSource
    public void setChildrenIds(java.util.List<java.lang.String> r1) {
            r0 = this;
            r0.childrenIds = r1
            return
    }

    public void setEditorialVideos(java.util.Map<java.lang.String, java.lang.Object> r1) {
            r0 = this;
            r0.editorialVideos = r1
            return
    }

    public void setHasPrimaryArtist(boolean r1) {
            r0 = this;
            r0.hasPrimaryArtist = r1
            return
    }
}
