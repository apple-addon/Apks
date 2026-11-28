package com.apple.android.music.mediaapi.models.gson;

import bi.C10076o;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"MEDIA_API_RECOMMENDATIONS_SUPPORTED_TYPES", "", "", "getMEDIA_API_RECOMMENDATIONS_SUPPORTED_TYPES", "()Ljava/util/List;", "SV_MediaApi_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaApiGsonKt {
    private static final List<String> MEDIA_API_RECOMMENDATIONS_SUPPORTED_TYPES = C10076o.m14390t("activities", Relationship.ALBUMS_RELATIONSHIP_KEY, "apple-curators", Relationship.ARTISTS_RELATIONSHIP_KEY, "curators", "editorial-items", "library-albums", "library-playlists", "music-movies", BaseProfileEpoxyController.MUSIC_VIDEOS, "playlists", "social-profiles", "social-upsells", "stations", "tv-episodes", "tv-shows", "uploaded-audios", "uploaded-videos", "concerts");

    public static final List<String> getMEDIA_API_RECOMMENDATIONS_SUPPORTED_TYPES() {
        return MEDIA_API_RECOMMENDATIONS_SUPPORTED_TYPES;
    }
}
