package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Language extends com.apple.android.music.model.BaseContentItem {

    @com.google.gson.annotations.SerializedName("hasAudioDescription")
    private boolean hasAudioDescription;

    @com.google.gson.annotations.SerializedName("hasClosedCaptioning")
    private boolean hasClosedCaptioning;

    @com.google.gson.annotations.SerializedName("hasDolby")
    private boolean hasDolby;

    @com.google.gson.annotations.SerializedName("hasDolby71")
    private boolean hasDolby71;

    @com.google.gson.annotations.SerializedName("hasSDH")
    private boolean hasSDH;

    @com.google.gson.annotations.SerializedName("hasStereo")
    private boolean hasStereo;

    @com.google.gson.annotations.SerializedName("hasSubtitles")
    private boolean hasSubtitles;
    private boolean isPrimary;

    @com.google.gson.annotations.SerializedName("tag")
    private java.lang.String tag;

    public Language() {
            r1 = this;
            r0 = 32
            r1.<init>(r0)
            return
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public java.lang.String getCaption() {
            r0 = this;
            java.lang.String r0 = r0.name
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
            r0 = 0
            return r0
    }

    public java.lang.String getTag() {
            r0 = this;
            java.lang.String r0 = r0.tag
            return r0
    }

    public boolean hasAudioDescription() {
            r0 = this;
            boolean r0 = r0.hasAudioDescription
            return r0
    }

    public boolean hasClosedCaptioning() {
            r0 = this;
            boolean r0 = r0.hasClosedCaptioning
            return r0
    }

    public boolean hasDolby() {
            r0 = this;
            boolean r0 = r0.hasDolby
            return r0
    }

    public boolean hasDolby71() {
            r0 = this;
            boolean r0 = r0.hasDolby71
            return r0
    }

    public boolean hasSDH() {
            r0 = this;
            boolean r0 = r0.hasSDH
            return r0
    }

    public boolean hasStereo() {
            r0 = this;
            boolean r0 = r0.hasStereo
            return r0
    }

    public boolean hasSubtitles() {
            r0 = this;
            boolean r0 = r0.hasSubtitles
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isExplicit() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean isPrimary() {
            r0 = this;
            boolean r0 = r0.isPrimary
            return r0
    }
}
