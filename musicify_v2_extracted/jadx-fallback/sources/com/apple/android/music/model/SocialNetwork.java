package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialNetwork extends com.apple.android.music.model.BaseCollectionItemView {
    private java.lang.String description;

    @com.google.gson.annotations.SerializedName("artwork")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter.class)
    protected java.lang.String imageUrl;
    private java.lang.String[] imageUrls;
    private boolean isAuthenticated;
    private java.lang.String name;
    private java.lang.String nameForDisplay;
    private java.lang.String oauthProtocol;

    @com.google.gson.annotations.SerializedName("oauth_url")
    private java.lang.String oauthUrl;
    private java.lang.String redirectUrl;

    public SocialNetwork() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getDescription() {
            r0 = this;
            java.lang.String r0 = r0.description
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrl() {
            r0 = this;
            java.lang.String r0 = r0.imageUrl
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String[] getImageUrls() {
            r1 = this;
            java.lang.String r0 = r1.imageUrl
            if (r0 == 0) goto L11
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L11
            java.lang.String r1 = r1.imageUrl
            java.lang.String[] r1 = new java.lang.String[]{r1}
            return r1
        L11:
            r1 = 0
            java.lang.String[] r1 = new java.lang.String[r1]
            return r1
    }

    public java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public java.lang.String getOauthProtocol() {
            r0 = this;
            java.lang.String r0 = r0.oauthProtocol
            return r0
    }

    public java.lang.String getOauthUrl() {
            r0 = this;
            java.lang.String r0 = r0.oauthUrl
            return r0
    }

    public java.lang.String getRedirectUrl() {
            r0 = this;
            java.lang.String r0 = r0.redirectUrl
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.nameForDisplay
            return r0
    }

    public boolean isAuthenticated() {
            r0 = this;
            boolean r0 = r0.isAuthenticated
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDescription(java.lang.String r1) {
            r0 = this;
            r0.description = r1
            r1 = 108(0x6c, float:1.51E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    public void setIsAuthenticated(boolean r1) {
            r0 = this;
            r0.isAuthenticated = r1
            r1 = 34
            r0.notifyPropertyChanged(r1)
            return
    }
}
