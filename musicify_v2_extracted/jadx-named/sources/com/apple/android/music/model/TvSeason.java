package com.apple.android.music.model;

import com.apple.android.music.playback.C13449BR;
import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import p195J3.C2533x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TvSeason extends BaseShow {
    private static final float IMAGE_ASPECT_RATIO = 1.0f;

    @SerializedName("childrenIds")
    private List<String> childrenIds;

    @SerializedName("children")
    private Map<String, TvEpisode> episodeMap;
    private List<TvEpisode> episodes;

    @SerializedName("seasonNumber")
    private int seasonNumber;

    @SerializedName("showBrandId")
    private String showBrandId;

    public TvSeason() {
        super(26);
        this.childrenIds = Collections.EMPTY_LIST;
        this.episodeMap = Collections.EMPTY_MAP;
    }

    public List<TvEpisode> getAllEpisodes() {
        return this.episodes;
    }

    public List<String> getChildrenIds() {
        return this.childrenIds;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public int getContentType() {
        return 26;
    }

    public Map<String, TvEpisode> getEpisodeMap() {
        return this.episodeMap;
    }

    public CollectionItemView getFirstEpisode() {
        List<TvEpisode> list = this.episodes;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.episodes.get(0);
    }

    public int getFirstEpisodeNumber() {
        List<TvEpisode> list = this.episodes;
        if (list == null || list.size() <= 0) {
            return 0;
        }
        return this.episodes.get(0).getEpisodeNumber();
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public float getImageAspectRatio() {
        return IMAGE_ASPECT_RATIO;
    }

    public CollectionItemView getLatestEpisode() {
        List<TvEpisode> list = this.episodes;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return (CollectionItemView) C2533x.m4042b(1, this.episodes);
    }

    public int getLatestEpisodeNumber() {
        List<TvEpisode> list = this.episodes;
        if (list == null || list.size() <= 0) {
            return 0;
        }
        return ((TvEpisode) C2533x.m4042b(1, this.episodes)).getEpisodeNumber();
    }

    public int getSeasonNumber() {
        return this.seasonNumber;
    }

    @Override // com.apple.android.music.model.BaseShow, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public String getSecondarySubTitle() {
        return null;
    }

    public String getShowBrandId() {
        return this.showBrandId;
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public boolean isPlayableContent() {
        return false;
    }

    public void setEpisodes(List<TvEpisode> list) {
        this.episodes = list;
    }

    public void setReleaseDate(Date date) {
        this.releaseDate = date;
        notifyPropertyChanged(C13449BR.secondarySubTitle);
    }
}
