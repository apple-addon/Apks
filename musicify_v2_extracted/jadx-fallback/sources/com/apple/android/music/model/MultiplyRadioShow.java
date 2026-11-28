package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class MultiplyRadioShow extends com.apple.android.music.model.RadioShow {

    @com.google.gson.annotations.SerializedName("heroArtwork")
    public com.apple.android.music.model.Artwork heroArtwork;

    public MultiplyRadioShow() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.model.RadioShow
    public java.lang.String getHeroArtworkUrl() {
            r1 = this;
            java.lang.String r0 = r1.heroArtworkUrl
            if (r0 != 0) goto Lb
            com.apple.android.music.model.Artwork r0 = r1.heroArtwork
            if (r0 == 0) goto Lb
            java.lang.String r1 = r0.url
            return r1
        Lb:
            java.lang.String r1 = super.getHeroArtworkUrl()
            return r1
    }
}
