package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SearchHint extends com.apple.android.music.model.BaseCollectionItemView implements com.apple.android.music.model.CollectionItemView {
    private java.lang.String displayTerm;

    @com.google.gson.annotations.SerializedName(alternate = {"hintsEntity"}, value = "entity")
    private java.lang.String entity;
    private boolean isDividerVisible;
    private boolean isPersonalized;
    private java.lang.String priority;
    private java.lang.String searchTerm;
    private java.lang.String term;
    private java.lang.String url;

    public SearchHint() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.searchTerm = r0
            r1.displayTerm = r0
            r0 = 1
            r1.isDividerVisible = r0
            return
    }

    public SearchHint(java.lang.String r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = ""
            r1.searchTerm = r0
            r0 = 1
            r1.isDividerVisible = r0
            r1.term = r2
            r1.displayTerm = r2
            return
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.model.SearchHint
            if (r1 != 0) goto L9
            return r0
        L9:
            com.apple.android.music.model.SearchHint r4 = (com.apple.android.music.model.SearchHint) r4
            java.lang.String r1 = r3.getSearchTerm()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L1a
            java.lang.String r1 = r3.getDisplayTerm()
            goto L1e
        L1a:
            java.lang.String r1 = r3.getSearchTerm()
        L1e:
            java.lang.String r2 = r4.getSearchTerm()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L2d
            java.lang.String r2 = r4.getDisplayTerm()
            goto L31
        L2d:
            java.lang.String r2 = r4.getSearchTerm()
        L31:
            boolean r1 = android.text.TextUtils.equals(r1, r2)
            if (r1 == 0) goto L45
            java.lang.String r3 = r3.entity
            java.lang.String r4 = r4.getHintsEntity()
            boolean r3 = android.text.TextUtils.equals(r3, r4)
            if (r3 == 0) goto L45
            r3 = 1
            return r3
        L45:
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public long getCollectionPersistentId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 22
            return r0
    }

    public java.lang.String getDisplayTerm() {
            r0 = this;
            java.lang.String r0 = r0.displayTerm
            return r0
    }

    public java.lang.String getHintsEntity() {
            r0 = this;
            java.lang.String r0 = r0.entity
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getLabel() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getLikeState() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.PlaybackItem
    public long getPersistentId() {
            r2 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getPriority() {
            r0 = this;
            java.lang.String r0 = r0.priority
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getProgress() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getSearchTerm() {
            r0 = this;
            java.lang.String r0 = r0.searchTerm
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getShortDescription() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r0 = this;
            java.lang.String r0 = r0.entity
            return r0
    }

    public java.lang.String getTerm() {
            r0 = this;
            java.lang.String r0 = r0.term
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getTitle() {
            r1 = this;
            java.lang.String r0 = r1.getDisplayTerm()
            if (r0 == 0) goto Lb
            java.lang.String r1 = r1.getDisplayTerm()
            return r1
        Lb:
            java.lang.String r0 = r1.getSearchTerm()
            if (r0 == 0) goto L14
            java.lang.String r1 = r1.searchTerm
            return r1
        L14:
            java.lang.String r1 = ""
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isDividerVisible() {
            r0 = this;
            boolean r0 = r0.isDividerVisible
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isDownloaded() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isExplicit() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isInLibrary() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean isPersonalized() {
            r0 = this;
            boolean r0 = r0.isPersonalized
            return r0
    }

    public void setDisplayTerm(java.lang.String r1) {
            r0 = this;
            r0.displayTerm = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDividerVisible(boolean r1) {
            r0 = this;
            r0.isDividerVisible = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDownloaded(boolean r1) {
            r0 = this;
            return
    }

    public void setHintsEntity(java.lang.String r1) {
            r0 = this;
            r0.entity = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setImageUrl(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setInLibrary(boolean r1) {
            r0 = this;
            return
    }

    public void setPriority(java.lang.String r1) {
            r0 = this;
            r0.priority = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setProgress(float r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(java.lang.String r1) {
            r0 = this;
            return
    }

    public void setTerm(java.lang.String r1) {
            r0 = this;
            r0.term = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setUrl(java.lang.String r1) {
            r0 = this;
            r0.url = r1
            return
    }
}
