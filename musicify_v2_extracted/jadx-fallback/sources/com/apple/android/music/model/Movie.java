package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Movie extends com.apple.android.music.model.BaseShow {
    public static final float IMAGE_ASPECT_RATIO = 0.6666667f;
    private static final float WIDESCREEN_IMAGE_ASPECT_RATIO = 1.7777778f;

    @com.google.gson.annotations.SerializedName("movieClips")
    @com.google.gson.annotations.JsonAdapter(com.apple.android.music.typeadapter.MovieClipsTypeAdapter.class)
    private transient java.util.List<java.util.List<com.apple.android.music.model.Trailer>> movieClips;
    public java.lang.String secondarySubtitle;
    public java.lang.String subTitle;

    public Movie() {
            r1 = this;
            r0 = 30
            r1.<init>(r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.movieClips = r0
            return
    }

    public void addMovieClip(java.util.List<com.apple.android.music.model.Trailer> r1) {
            r0 = this;
            java.util.List<java.util.List<com.apple.android.music.model.Trailer>> r0 = r0.movieClips
            r0.add(r1)
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
            r0 = this;
            r0 = 30
            return r0
    }

    @Override // com.apple.android.music.model.BaseShow, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getDescription() {
            r1 = this;
            com.apple.android.music.model.Notes r0 = r1.storeDescription
            if (r0 == 0) goto L9
            java.lang.String r1 = r0.getStandardNotes()
            return r1
        L9:
            java.lang.String r1 = super.getDescription()
            return r1
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getImageAspectRatio() {
            r2 = this;
            java.lang.String r0 = "subscriptionCover"
            java.lang.String r0 = super.getImageUrlWithExactEditorialType(r0)
            if (r0 == 0) goto Lc
            r2 = 1071877689(0x3fe38e39, float:1.7777778)
            return r2
        Lc:
            java.util.List<java.util.List<com.apple.android.music.model.Trailer>> r0 = r2.movieClips
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L30
            java.util.List<java.util.List<com.apple.android.music.model.Trailer>> r2 = r2.movieClips
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L30
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto L30
            java.lang.Object r2 = r2.get(r0)
            com.apple.android.music.model.Trailer r2 = (com.apple.android.music.model.Trailer) r2
            float r2 = r2.getImageAspectRatio()
            return r2
        L30:
            r2 = 1059760811(0x3f2aaaab, float:0.6666667)
            return r2
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getImageUrl() {
            r3 = this;
            java.lang.String r0 = super.getImageUrl()
            java.lang.String r1 = "subscriptionCover"
            java.lang.String r1 = super.getImageUrlWithExactEditorialType(r1)
            if (r1 == 0) goto Ld
            return r1
        Ld:
            java.util.List<java.util.List<com.apple.android.music.model.Trailer>> r1 = r3.movieClips
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L31
            java.util.List<java.util.List<com.apple.android.music.model.Trailer>> r3 = r3.movieClips
            r1 = 0
            java.lang.Object r3 = r3.get(r1)
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L31
            boolean r2 = r3.isEmpty()
            if (r2 != 0) goto L31
            java.lang.Object r3 = r3.get(r1)
            com.apple.android.music.model.Trailer r3 = (com.apple.android.music.model.Trailer) r3
            java.lang.String r3 = r3.getImageUrl()
            return r3
        L31:
            return r0
    }

    public java.util.List<java.util.List<com.apple.android.music.model.Trailer>> getMovieClips() {
            r0 = this;
            java.util.List<java.util.List<com.apple.android.music.model.Trailer>> r0 = r0.movieClips
            return r0
    }

    @Override // com.apple.android.music.model.BaseShow, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSecondarySubTitle() {
            r1 = this;
            java.lang.String r0 = r1.secondarySubtitle
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r1 = super.getSecondarySubTitle()
            return r1
    }

    @Override // com.apple.android.music.model.BaseShow, com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getSubTitle() {
            r1 = this;
            java.lang.String r0 = r1.subTitle
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = r1.artistName
            if (r0 == 0) goto La
            return r0
        La:
            java.lang.String r1 = r1.getTagline()
            return r1
    }

    public java.lang.String getTagline() {
            r1 = this;
            com.apple.android.music.model.Notes r0 = r1.notes
            if (r0 == 0) goto L9
            java.lang.String r1 = r0.getTagline()
            return r1
        L9:
            java.lang.String r1 = r1.getDescription()
            return r1
    }

    @Override // com.apple.android.music.model.BaseShow, com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public boolean hasVideo() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public void setSecondarySubTitle(java.lang.String r1) {
            r0 = this;
            r0.secondarySubtitle = r1
            return
    }

    @Override // com.apple.android.music.model.BaseShow, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(java.lang.String r1) {
            r0 = this;
            r0.subTitle = r1
            return
    }
}
