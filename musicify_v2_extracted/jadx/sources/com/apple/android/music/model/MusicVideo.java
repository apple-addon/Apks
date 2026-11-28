package com.apple.android.music.model;

import android.text.TextUtils;
import com.apple.android.music.typeadapter.ArtworkUrlTypeAdapter;
import com.apple.android.music.typeadapter.GenreNamesTypeAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class MusicVideo extends BasePlaybackItem {
    public static final float IMAGE_ASPECT_RATIO = 1.7777778f;
    private static final Format RELEASE_YEAR_FORMAT = new SimpleDateFormat("yyyy");

    @SerializedName("artistUrl")
    private String artistUrl;

    @SerializedName("genreNames")
    @JsonAdapter(GenreNamesTypeAdapter.class)
    private String genreName;

    @JsonAdapter(ArtworkUrlTypeAdapter.class)
    protected String screenshots;
    protected String subTitle;

    public MusicVideo() {
        this(2);
    }

    public String getArtistUrl() {
        return this.artistUrl;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getImageAspectRatio() {
        return 1.7777778f;
    }

    public Date getReleaseDate() {
        return this.releaseDate;
    }

    public String getReleaseYear() {
        Date date = this.releaseDate;
        return date != null ? RELEASE_YEAR_FORMAT.format(date) : "";
    }

    public String getScreenshots() {
        return this.screenshots;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getSecondarySubTitle() {
        if (super.getSecondarySubTitle() != null) {
            return super.getSecondarySubTitle();
        }
        StringBuilder sb2 = new StringBuilder();
        String str = this.genreName;
        if (str == null || str.isEmpty()) {
            String str2 = this.collectionName;
            if (str2 != null && !str2.isEmpty()) {
                sb2.append(this.collectionName);
            }
        } else {
            sb2.append(this.genreName);
        }
        if (this.releaseDate != null) {
            if (sb2.length() > 0) {
                sb2.append(" • ");
            }
            sb2.append(RELEASE_YEAR_FORMAT.format(this.releaseDate));
        }
        return sb2.toString();
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getSubTitle() {
        String str = this.subTitle;
        return str == null ? this.artistName : str;
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public boolean hasLyrics() {
        return false;
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public boolean hasVideo() {
        return true;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setDownloaded(boolean z10) {
        if (isDownloaded() != z10) {
            super.setDownloaded(z10);
            notifyPropertyChanged(0);
        }
    }

    public void setReleaseYear(String str) {
        if (str == null || !TextUtils.isDigitsOnly(str)) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(1, Integer.valueOf(str).intValue());
        this.releaseDate = calendar.getTime();
    }

    public void setScreenshots(String str) {
        this.screenshots = str;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    public MusicVideo(int i10) {
        super(i10);
    }
}
