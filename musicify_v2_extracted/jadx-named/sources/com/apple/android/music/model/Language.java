package com.apple.android.music.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Language extends BaseContentItem {

    @SerializedName("hasAudioDescription")
    private boolean hasAudioDescription;

    @SerializedName("hasClosedCaptioning")
    private boolean hasClosedCaptioning;

    @SerializedName("hasDolby")
    private boolean hasDolby;

    @SerializedName("hasDolby71")
    private boolean hasDolby71;

    @SerializedName("hasSDH")
    private boolean hasSDH;

    @SerializedName("hasStereo")
    private boolean hasStereo;

    @SerializedName("hasSubtitles")
    private boolean hasSubtitles;
    private boolean isPrimary;

    @SerializedName("tag")
    private String tag;

    public Language() {
        super(32);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getCaption() {
        return this.name;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getShortUrl() {
        return null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getSubTitle() {
        return null;
    }

    public String getTag() {
        return this.tag;
    }

    public boolean hasAudioDescription() {
        return this.hasAudioDescription;
    }

    public boolean hasClosedCaptioning() {
        return this.hasClosedCaptioning;
    }

    public boolean hasDolby() {
        return this.hasDolby;
    }

    public boolean hasDolby71() {
        return this.hasDolby71;
    }

    public boolean hasSDH() {
        return this.hasSDH;
    }

    public boolean hasStereo() {
        return this.hasStereo;
    }

    public boolean hasSubtitles() {
        return this.hasSubtitles;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isExplicit() {
        return false;
    }

    public boolean isPrimary() {
        return this.isPrimary;
    }
}
