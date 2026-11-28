package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Link extends com.apple.android.music.model.BaseCollectionItemView implements java.io.Serializable {
    private java.util.List<com.apple.android.music.model.Link> children;
    private boolean external;
    private java.lang.String feature;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private java.lang.String f45532id;
    private java.lang.String imageUrl;
    private boolean isDividerVisible;
    private java.lang.String label;
    private java.lang.String name;
    private java.lang.String path;
    private java.lang.String url;

    public Link() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.isDividerVisible = r0
            return
    }

    public java.util.List<com.apple.android.music.model.Link> getChildren() {
            r0 = this;
            java.util.List<com.apple.android.music.model.Link> r0 = r0.children
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            boolean r0 = r0.external
            if (r0 == 0) goto L7
            r0 = 16
            return r0
        L7:
            r0 = 15
            return r0
    }

    public java.lang.String getFeature() {
            r0 = this;
            java.lang.String r0 = r0.feature
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public android.graphics.drawable.Drawable getIconDrawable() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45532id
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getImageAspectRatio() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrl() {
            r0 = this;
            java.lang.String r0 = r0.imageUrl
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrlWithEditorialType(java.lang.String... r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String[] getImageUrls() {
            r0 = this;
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getLabel() {
            r0 = this;
            java.lang.String r0 = r0.label
            return r0
    }

    public java.lang.String getPath() {
            r0 = this;
            java.lang.String r0 = r0.path
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getShortUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getTitle() {
            r1 = this;
            java.lang.String r0 = r1.label
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r1 = r1.name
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

    public boolean isExternal() {
            r0 = this;
            boolean r0 = r0.external
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isLinkExternal() {
            r0 = this;
            boolean r0 = r0.external
            return r0
    }

    public void setChildren(java.util.List<com.apple.android.music.model.Link> r1) {
            r0 = this;
            r0.children = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDividerVisible(boolean r1) {
            r0 = this;
            r0.isDividerVisible = r1
            return
    }

    public void setExternal(boolean r1) {
            r0 = this;
            r0.external = r1
            return
    }

    public void setFeature(java.lang.String r1) {
            r0 = this;
            r0.feature = r1
            return
    }

    public void setId(java.lang.String r1) {
            r0 = this;
            r0.f45532id = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setImageUrl(java.lang.String r1) {
            r0 = this;
            r0.imageUrl = r1
            return
    }

    public void setLabel(java.lang.String r1) {
            r0 = this;
            r0.label = r1
            return
    }

    public void setPath(java.lang.String r1) {
            r0 = this;
            r0.path = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setTitle(java.lang.String r1) {
            r0 = this;
            r0.name = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setUrl(java.lang.String r1) {
            r0 = this;
            r0.url = r1
            return
    }
}
