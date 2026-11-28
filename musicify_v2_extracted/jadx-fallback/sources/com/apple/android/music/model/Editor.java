package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Editor extends com.apple.android.music.model.BaseContentItem {

    @com.google.gson.annotations.SerializedName("iTunesBrandType")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.BrandTypeAdapter.class)
    private com.apple.android.music.model.Editor.BrandType brandType;

    @com.google.gson.annotations.SerializedName("broadcastLocation")
    private java.lang.String broadcastLocation;
    private java.util.Date endTime;
    private boolean following;

    @com.google.gson.annotations.SerializedName("hasSocialPosts")
    private boolean hasSocialPosts;

    @com.google.gson.annotations.SerializedName("playlistIds")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.ContentIdAdapter.class)
    private java.util.List<java.lang.String> playlistIds;

    @com.google.gson.annotations.SerializedName("shortName")
    private java.lang.String shortName;

    @com.google.gson.annotations.SerializedName("showHostName")
    private java.lang.String showHostName;
    private java.util.Date startTime;
    private java.lang.String subTitle;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum BrandType extends java.lang.Enum<com.apple.android.music.model.Editor.BrandType> {
        private static final /* synthetic */ com.apple.android.music.model.Editor.BrandType[] $VALUES = null;
        public static final com.apple.android.music.model.Editor.BrandType CURATOR = null;
        public static final com.apple.android.music.model.Editor.BrandType GENRE = null;
        public static final com.apple.android.music.model.Editor.BrandType NONE = null;
        public static final com.apple.android.music.model.Editor.BrandType SHOW = null;
        private final java.lang.String displayType;

        private static /* synthetic */ com.apple.android.music.model.Editor.BrandType[] $values() {
                com.apple.android.music.model.Editor$BrandType r0 = com.apple.android.music.model.Editor.BrandType.GENRE
                com.apple.android.music.model.Editor$BrandType r1 = com.apple.android.music.model.Editor.BrandType.SHOW
                com.apple.android.music.model.Editor$BrandType r2 = com.apple.android.music.model.Editor.BrandType.CURATOR
                com.apple.android.music.model.Editor$BrandType r3 = com.apple.android.music.model.Editor.BrandType.NONE
                com.apple.android.music.model.Editor$BrandType[] r0 = new com.apple.android.music.model.Editor.BrandType[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.android.music.model.Editor$BrandType r0 = new com.apple.android.music.model.Editor$BrandType
                r1 = 0
                java.lang.String r2 = "Genre"
                java.lang.String r3 = "GENRE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.Editor.BrandType.GENRE = r0
                com.apple.android.music.model.Editor$BrandType r0 = new com.apple.android.music.model.Editor$BrandType
                r1 = 1
                java.lang.String r2 = "Show"
                java.lang.String r3 = "SHOW"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.Editor.BrandType.SHOW = r0
                com.apple.android.music.model.Editor$BrandType r0 = new com.apple.android.music.model.Editor$BrandType
                r1 = 2
                java.lang.String r2 = "Curator"
                java.lang.String r3 = "CURATOR"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.Editor.BrandType.CURATOR = r0
                com.apple.android.music.model.Editor$BrandType r0 = new com.apple.android.music.model.Editor$BrandType
                r1 = 3
                java.lang.String r2 = "None"
                java.lang.String r3 = "NONE"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.model.Editor.BrandType.NONE = r0
                com.apple.android.music.model.Editor$BrandType[] r0 = $values()
                com.apple.android.music.model.Editor.BrandType.$VALUES = r0
                return
        }

        private BrandType(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.displayType = r3
                return
        }

        public static com.apple.android.music.model.Editor.BrandType getBrandTypeByDisplayType(java.lang.String r5) {
                com.apple.android.music.model.Editor$BrandType[] r0 = values()
                int r1 = r0.length
                r2 = 0
            L6:
                if (r2 >= r1) goto L16
                r3 = r0[r2]
                java.lang.String r4 = r3.displayType
                boolean r4 = r5.equals(r4)
                if (r4 == 0) goto L13
                return r3
            L13:
                int r2 = r2 + 1
                goto L6
            L16:
                com.apple.android.music.model.Editor$BrandType r5 = com.apple.android.music.model.Editor.BrandType.NONE
                return r5
        }

        public static com.apple.android.music.model.Editor.BrandType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.model.Editor$BrandType> r0 = com.apple.android.music.model.Editor.BrandType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.model.Editor$BrandType r1 = (com.apple.android.music.model.Editor.BrandType) r1
                return r1
        }

        public static com.apple.android.music.model.Editor.BrandType[] values() {
                com.apple.android.music.model.Editor$BrandType[] r0 = com.apple.android.music.model.Editor.BrandType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.model.Editor$BrandType[] r0 = (com.apple.android.music.model.Editor.BrandType[]) r0
                return r0
        }

        @Override // java.lang.Enum
        public java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = r0.displayType
                return r0
        }
    }

    public Editor() {
            r1 = this;
            r0 = 12
            r1.<init>(r0)
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.playlistIds = r0
            return
    }

    public com.apple.android.music.model.Editor.BrandType getBrandType() {
            r0 = this;
            com.apple.android.music.model.Editor$BrandType r0 = r0.brandType
            return r0
    }

    public java.lang.String getBroadcastLocation() {
            r0 = this;
            java.lang.String r0 = r0.broadcastLocation
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getCaption() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getDescription() {
            r0 = this;
            com.apple.android.music.model.Notes r0 = r0.notes
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.getStandardNotes()
            return r0
        L9:
            java.lang.String r0 = ""
            return r0
    }

    public java.util.Date getEndTime() {
            r0 = this;
            java.util.Date r0 = r0.endTime
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public com.apple.android.music.model.Notes getNotes() {
            r0 = this;
            com.apple.android.music.model.Notes r0 = r0.notes
            return r0
    }

    public java.util.List<java.lang.String> getPlaylistIds() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.playlistIds
            return r0
    }

    public java.lang.String getShortName() {
            r0 = this;
            java.lang.String r0 = r0.shortName
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getShortUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public java.util.Date getStartTime() {
            r0 = this;
            java.util.Date r0 = r0.startTime
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r3 = this;
            java.lang.String r0 = r3.subTitle
            if (r0 == 0) goto L5
            return r0
        L5:
            com.apple.android.music.model.Editor$BrandType r0 = r3.brandType
            com.apple.android.music.model.Editor$BrandType r1 = com.apple.android.music.model.Editor.BrandType.SHOW
            r2 = 0
            if (r0 != r1) goto L27
            java.lang.String r0 = r3.getBroadcastLocation()
            if (r0 == 0) goto L17
            java.lang.String r3 = r3.getBroadcastLocation()
            return r3
        L17:
            java.lang.String r0 = r3.showHostName
            if (r0 == 0) goto L1c
            return r0
        L1c:
            java.lang.String r0 = super.getTitle()
            if (r0 == 0) goto L2c
            java.lang.String r3 = super.getTitle()
            return r3
        L27:
            com.apple.android.music.model.Editor$BrandType r1 = com.apple.android.music.model.Editor.BrandType.CURATOR
            if (r0 != r1) goto L2c
            return r2
        L2c:
            com.apple.android.music.model.Notes r3 = r3.notes
            if (r3 == 0) goto L35
            java.lang.String r3 = r3.getShortNotes()
            return r3
        L35:
            return r2
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getTitle() {
            r2 = this;
            com.apple.android.music.model.Editor$BrandType r0 = r2.brandType
            com.apple.android.music.model.Editor$BrandType r1 = com.apple.android.music.model.Editor.BrandType.SHOW
            if (r0 == r1) goto La
            com.apple.android.music.model.Editor$BrandType r1 = com.apple.android.music.model.Editor.BrandType.GENRE
            if (r0 != r1) goto L15
        La:
            java.lang.String r0 = r2.getShortName()
            if (r0 == 0) goto L15
            java.lang.String r2 = r2.getShortName()
            return r2
        L15:
            java.lang.String r2 = super.getTitle()
            return r2
    }

    public boolean hasSocialPosts() {
            r0 = this;
            boolean r0 = r0.hasSocialPosts
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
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

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isFollowing() {
            r0 = this;
            boolean r0 = r0.following
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isInLibrary() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setFollowing(boolean r1) {
            r0 = this;
            r0.following = r1
            r1 = 144(0x90, float:2.02E-43)
            r0.notifyPropertyChanged(r1)
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(java.lang.String r1) {
            r0 = this;
            r0.subTitle = r1
            return
    }
}
