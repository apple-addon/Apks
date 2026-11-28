package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ConnectPost extends com.apple.android.music.model.BaseCollectionItemView {

    @com.google.gson.annotations.SerializedName("artistName")
    private java.lang.String artistName;

    @com.google.gson.annotations.SerializedName("artwork")
    private com.apple.android.music.model.Artwork artwork;
    private java.lang.String artworkUrl;
    private int backgroundColor;

    @com.google.gson.annotations.SerializedName("commentCount")
    public int commentCount;
    public java.util.List<java.lang.String> contentIds;

    @com.google.gson.annotations.SerializedName("dateCreated")
    public long date;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("id")
    public java.lang.String f45524id;
    private float imageAspectRatio;

    @com.google.gson.annotations.SerializedName("isAttributed")
    public boolean isAttributed;
    public F.C1093a<java.lang.String, com.apple.android.music.model.CollectionItemView> items;

    @com.google.gson.annotations.SerializedName("likeCount")
    public int likeCount;
    private int likeState;

    @com.google.gson.annotations.SerializedName("message")
    public java.lang.String message;

    @com.google.gson.annotations.SerializedName("name")
    protected java.lang.String name;
    private com.apple.android.music.model.CollectionItemView postItem;

    @com.google.gson.annotations.SerializedName("shareCount")
    public int shareCount;

    @com.google.gson.annotations.SerializedName("target")
    public com.apple.android.music.model.ConnectPost.PostTarget target;

    @com.google.gson.annotations.SerializedName("targetId")
    public java.lang.String targetId;

    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ContentTypeAdapter.class)
    protected int targetType;

    @com.google.gson.annotations.SerializedName("postUrl")
    public java.lang.String url;

    /* JADX INFO: compiled from: MusicApp */
    public class PostTarget {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        @com.google.gson.annotations.SerializedName("id")
        private java.lang.String f45525id;
        final /* synthetic */ com.apple.android.music.model.ConnectPost this$0;

        @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ContentTypeAdapter.class)
        protected int type;

        public PostTarget(com.apple.android.music.model.ConnectPost r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        public java.lang.String getId() {
                r0 = this;
                java.lang.String r0 = r0.f45525id
                return r0
        }

        public int getType() {
                r0 = this;
                int r0 = r0.type
                return r0
        }
    }

    public ConnectPost() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.likeState = r0
            F.a r1 = new F.a
            r1.<init>()
            r2.items = r1
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r2.contentIds = r1
            r2.backgroundColor = r0
            r0 = 0
            r2.artworkUrl = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            r2.imageAspectRatio = r0
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getBackgroundColor() {
            r1 = this;
            com.apple.android.music.model.Artwork r0 = r1.artwork
            if (r0 == 0) goto L9
            int r1 = r0.getBgColor()
            return r1
        L9:
            int r1 = r1.backgroundColor
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getCaption() {
            r0 = this;
            r0 = 0
            return r0
    }

    public int getCommentCount() {
            r1 = this;
            r0 = 0
            int r1 = r1.commentCount
            int r1 = java.lang.Math.max(r0, r1)
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 24
            return r0
    }

    public long getDate() {
            r2 = this;
            long r0 = r2.date
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getDescription() {
            r1 = this;
            java.lang.String r0 = r1.message
            if (r0 == 0) goto Le
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb
            goto Le
        Lb:
            java.lang.String r1 = r1.message
            return r1
        Le:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45524id
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getImageAspectRatio() {
            r1 = this;
            com.apple.android.music.model.Artwork r0 = r1.artwork
            if (r0 == 0) goto L9
            float r1 = r0.getAspectRatio()
            return r1
        L9:
            float r1 = r1.imageAspectRatio
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrl() {
            r1 = this;
            com.apple.android.music.model.Artwork r0 = r1.artwork
            if (r0 == 0) goto L7
            java.lang.String r1 = r0.url
            return r1
        L7:
            java.lang.String r1 = r1.artworkUrl
            return r1
    }

    public int getLikeCount() {
            r1 = this;
            r0 = 0
            int r1 = r1.likeCount
            int r1 = java.lang.Math.max(r0, r1)
            return r1
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public int getPosition() {
            r0 = this;
            r0 = 0
            return r0
    }

    public com.apple.android.music.model.CollectionItemView getPostItem() {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.postItem
            return r0
    }

    public int getShareCount() {
            r0 = this;
            int r0 = r0.shareCount
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getShortUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r0 = this;
            java.lang.String r0 = r0.artistName
            return r0
    }

    public com.apple.android.music.model.ConnectPost.PostTarget getTarget() {
            r0 = this;
            com.apple.android.music.model.ConnectPost$PostTarget r0 = r0.target
            return r0
    }

    public java.lang.String getTargetAUCType() {
            r1 = this;
            com.apple.android.music.model.CollectionItemView r0 = r1.getTargetCollectionItem()
            boolean r1 = r1.isTargetAUC()
            if (r1 == 0) goto L20
            boolean r1 = r0 instanceof com.apple.android.music.model.UploadedVideo
            if (r1 == 0) goto L15
            com.apple.android.music.model.UploadedVideo r0 = (com.apple.android.music.model.UploadedVideo) r0
            java.lang.String r1 = r0.getAucType()
            return r1
        L15:
            boolean r1 = r0 instanceof com.apple.android.music.model.UploadedSong
            if (r1 == 0) goto L20
            com.apple.android.music.model.UploadedSong r0 = (com.apple.android.music.model.UploadedSong) r0
            java.lang.String r1 = r0.getAucType()
            return r1
        L20:
            r1 = 0
            return r1
    }

    public com.apple.android.music.model.CollectionItemView getTargetCollectionItem() {
            r1 = this;
            com.apple.android.music.model.ConnectPost$PostTarget r0 = r1.target
            if (r0 == 0) goto L19
            java.lang.String r0 = r0.getId()
            if (r0 == 0) goto L19
            F.a<java.lang.String, com.apple.android.music.model.CollectionItemView> r0 = r1.items
            com.apple.android.music.model.ConnectPost$PostTarget r1 = r1.target
            java.lang.String r1 = r1.getId()
            java.lang.Object r1 = r0.get(r1)
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            return r1
        L19:
            r1 = 0
            return r1
    }

    public int getTargetType() {
            r0 = this;
            int r0 = r0.targetType
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public boolean isAttributed() {
            r0 = this;
            boolean r0 = r0.isAttributed
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isExplicit() {
            r2 = this;
            com.apple.android.music.model.ConnectPost$PostTarget r0 = r2.target
            r1 = 0
            if (r0 == 0) goto L18
            F.a<java.lang.String, com.apple.android.music.model.CollectionItemView> r2 = r2.items
            java.lang.String r0 = r0.getId()
            java.lang.Object r2 = r2.get(r0)
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            if (r2 == 0) goto L18
            boolean r2 = r2.isExplicit()
            return r2
        L18:
            return r1
    }

    public boolean isTargetAUC() {
            r1 = this;
            com.apple.android.music.model.CollectionItemView r1 = r1.getTargetCollectionItem()
            if (r1 == 0) goto L10
            boolean r0 = r1 instanceof com.apple.android.music.model.UploadedSong
            if (r0 != 0) goto Le
            boolean r1 = r1 instanceof com.apple.android.music.model.UploadedVideo
            if (r1 == 0) goto L10
        Le:
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    public void setArtwork(com.apple.android.music.model.Artwork r1) {
            r0 = this;
            r0.artwork = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setBackgroundColor(int r1) {
            r0 = this;
            r0.backgroundColor = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDescription(java.lang.String r1) {
            r0 = this;
            r0.message = r1
            return
    }

    public void setImageAspectRatio(float r1) {
            r0 = this;
            r0.imageAspectRatio = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setImageUrl(java.lang.String r1) {
            r0 = this;
            r0.artworkUrl = r1
            return
    }

    public void setPostItem(com.apple.android.music.model.CollectionItemView r1) {
            r0 = this;
            r0.postItem = r1
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = r1.artistName
            if (r0 != 0) goto L6
            r1.artistName = r2
        L6:
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setTitle(java.lang.String r1) {
            r0 = this;
            r0.name = r1
            return
    }
}
