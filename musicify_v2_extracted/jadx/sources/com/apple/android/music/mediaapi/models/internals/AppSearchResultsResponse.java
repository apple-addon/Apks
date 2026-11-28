package com.apple.android.music.mediaapi.models.internals;

import J3.r;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p169hi.a;
import p515z9.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000fB\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010\f\u001a\u0004\u0018\u00010\tJ\b\u0010\r\u001a\u0004\u0018\u00010\tJ\b\u0010\u000e\u001a\u0004\u0018\u00010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;", "", "searchResultsResponse", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "<init>", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)V", "getSearchResultsResponse", "()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "getResponseOfType", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "type", "", "getSharedPlaylist", "getSharedTop", "getTop", "ResultDisplayDetails", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppSearchResultsResponse {
    public static final int $stable = 8;
    private final SearchResultsResponse searchResultsResponse;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'TOP' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0086\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%¨\u0006&"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;", "", "", "tag", "Lz9/f;", "searchSectionType", "title", "", "hideInAddMusicMode", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lz9/f;Ljava/lang/String;Z)V", "Ljava/lang/String;", "getTag", "()Ljava/lang/String;", "Lz9/f;", "getSearchSectionType", "()Lz9/f;", "getTitle", "Z", "getHideInAddMusicMode", "()Z", "Companion", "TOP", "ARTIST", "ALBUM", "SONG", "PLAYLIST", "RADIO_SHOW", "RADIO_EPISODE", "STATIONS", "MUSIC_VIDEOS", "CATEGORIES", "CURATOR", "VIDEO_EXTRAS", "RECORD_LABEL", "PROFILES", "TV_MOVIES", "COMPOSER", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ResultDisplayDetails {
        private static final /* synthetic */ a $ENTRIES;
        private static final /* synthetic */ ResultDisplayDetails[] $VALUES;
        public static final ResultDisplayDetails ALBUM;
        public static final ResultDisplayDetails ARTIST;
        public static final ResultDisplayDetails CATEGORIES;
        public static final ResultDisplayDetails COMPOSER;
        public static final ResultDisplayDetails CURATOR;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE;
        public static final ResultDisplayDetails MUSIC_VIDEOS;
        public static final ResultDisplayDetails PLAYLIST;
        public static final ResultDisplayDetails PROFILES;
        public static final ResultDisplayDetails RADIO_EPISODE;
        public static final ResultDisplayDetails RADIO_SHOW;
        public static final ResultDisplayDetails RECORD_LABEL;
        public static final ResultDisplayDetails SONG;
        public static final ResultDisplayDetails STATIONS;
        public static final ResultDisplayDetails TOP;
        public static final ResultDisplayDetails TV_MOVIES;
        public static final ResultDisplayDetails VIDEO_EXTRAS;
        private final boolean hideInAddMusicMode;
        private final f searchSectionType;
        private final String tag;
        private final String title;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0011\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails$Companion;", "", "<init>", "()V", "getResultDetailsByName", "Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;", PersonalSocialProfile.ACCEPTED_TERMS_DISPLAY_NAME, "", "getDefaultOrder", "", "()[Ljava/lang/String;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }

            public final String[] getDefaultOrder() {
                ArrayList arrayList = new ArrayList();
                for (ResultDisplayDetails resultDisplayDetails : ResultDisplayDetails.values()) {
                    arrayList.add(resultDisplayDetails.getTag());
                }
                return (String[]) arrayList.toArray(new String[0]);
            }

            public final ResultDisplayDetails getResultDetailsByName(String displayName) {
                l.g(displayName, "displayName");
                for (ResultDisplayDetails resultDisplayDetails : ResultDisplayDetails.values()) {
                    if (displayName.equals(resultDisplayDetails.getTag())) {
                        return resultDisplayDetails;
                    }
                }
                return null;
            }

            private Companion() {
            }
        }

        private static final /* synthetic */ ResultDisplayDetails[] $values() {
            return new ResultDisplayDetails[]{TOP, ARTIST, ALBUM, SONG, PLAYLIST, RADIO_SHOW, RADIO_EPISODE, STATIONS, MUSIC_VIDEOS, CATEGORIES, CURATOR, VIDEO_EXTRAS, RECORD_LABEL, PROFILES, TV_MOVIES, COMPOSER};
        }

        static {
            f fVar = f.TOP_RESULTS;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            TOP = new ResultDisplayDetails("TOP", 0, "top", fVar, r.e(R.string.subsection_topresult, "getString(...)"), false);
            ARTIST = new ResultDisplayDetails("ARTIST", 1, "artist", f.ARTISTS, r.e(R.string.subsection_artist, "getString(...)"), false);
            ALBUM = new ResultDisplayDetails("ALBUM", 2, Relationship.ALBUM_RELATIONSHIP_KEY, f.ALBUMS, r.e(R.string.subsection_album, "getString(...)"), false);
            SONG = new ResultDisplayDetails("SONG", 3, Relationship.SONG_RELATIONSHIP_KEY, f.SONGS, r.e(R.string.subsection_song, "getString(...)"), false);
            PLAYLIST = new ResultDisplayDetails("PLAYLIST", 4, Relationship.PLAYLIST_RELATIONSHIP_KEY, f.PLAYLISTS, r.e(R.string.subsection_playlist, "getString(...)"), false);
            RADIO_SHOW = new ResultDisplayDetails("RADIO_SHOW", 5, "radio_show", f.RADIO_SHOWS, r.e(R.string.radio_shows, "getString(...)"), true);
            RADIO_EPISODE = new ResultDisplayDetails("RADIO_EPISODE", 6, "radio_episode", f.RADIO_EPISODES, r.e(R.string.radio_episodes, "getString(...)"), true);
            STATIONS = new ResultDisplayDetails("STATIONS", 7, Relationship.STATION_RELATIONSHIP_KEY, f.STATIONS, r.e(R.string.subsection_stations, "getString(...)"), true);
            MUSIC_VIDEOS = new ResultDisplayDetails("MUSIC_VIDEOS", 8, "music_video", f.MUSIC_VIDEOS, r.e(R.string.subsection_musicvideos, "getString(...)"), false);
            CATEGORIES = new ResultDisplayDetails("CATEGORIES", 9, "category", f.CATEGORIES, r.e(R.string.subsection_categories, "getString(...)"), true);
            CURATOR = new ResultDisplayDetails("CURATOR", 10, "curator", f.CURATORS, r.e(R.string.subsection_brand, "getString(...)"), true);
            VIDEO_EXTRAS = new ResultDisplayDetails("VIDEO_EXTRAS", 11, "video_extra", f.VIDEO_EXTRAS, r.e(R.string.video_extras_album, "getString(...)"), true);
            RECORD_LABEL = new ResultDisplayDetails("RECORD_LABEL", 12, "record_label", f.RECORD_LABELS, r.e(R.string.subsection_labels, "getString(...)"), true);
            PROFILES = new ResultDisplayDetails("PROFILES", 13, "profile", f.PROFILES, r.e(R.string.settings_profiles, "getString(...)"), true);
            TV_MOVIES = new ResultDisplayDetails("TV_MOVIES", 14, "tv_movies", f.TV_MOVIES, r.e(R.string.show_tv_and_movies_title, "getString(...)"), true);
            COMPOSER = new ResultDisplayDetails("COMPOSER", 15, "composer", f.COMPOSERS, r.e(R.string.composers, "getString(...)"), true);
            ResultDisplayDetails[] resultDisplayDetailsArr$values = $values();
            $VALUES = resultDisplayDetailsArr$values;
            $ENTRIES = C4609h0.e(resultDisplayDetailsArr$values);
            INSTANCE = new Companion(null);
        }

        private ResultDisplayDetails(String str, int i10, String str2, f fVar, String str3, boolean z10) {
            super(str, i10);
            this.tag = str2;
            this.searchSectionType = fVar;
            this.title = str3;
            this.hideInAddMusicMode = z10;
        }

        public static a<ResultDisplayDetails> getEntries() {
            return $ENTRIES;
        }

        public static ResultDisplayDetails valueOf(String str) {
            return (ResultDisplayDetails) Enum.valueOf(ResultDisplayDetails.class, str);
        }

        public static ResultDisplayDetails[] values() {
            return (ResultDisplayDetails[]) $VALUES.clone();
        }

        public final boolean getHideInAddMusicMode() {
            return this.hideInAddMusicMode;
        }

        public final f getSearchSectionType() {
            return this.searchSectionType;
        }

        public final String getTag() {
            return this.tag;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    public AppSearchResultsResponse(SearchResultsResponse searchResultsResponse) {
        this.searchResultsResponse = searchResultsResponse;
    }

    public final SearchResultsResponse.SearchSectionResultResponse getResponseOfType(String type) {
        SearchResultsResponse searchResultsResponse;
        l.g(type, "type");
        if (type.equals(ResultDisplayDetails.TOP.getTag())) {
            SearchResultsResponse searchResultsResponse2 = this.searchResultsResponse;
            if (searchResultsResponse2 != null) {
                return searchResultsResponse2.getTop();
            }
            return null;
        }
        if (type.equals(ResultDisplayDetails.ARTIST.getTag())) {
            SearchResultsResponse searchResultsResponse3 = this.searchResultsResponse;
            if (searchResultsResponse3 != null) {
                return searchResultsResponse3.getArtist();
            }
            return null;
        }
        if (type.equals(ResultDisplayDetails.ALBUM.getTag())) {
            SearchResultsResponse searchResultsResponse4 = this.searchResultsResponse;
            if (searchResultsResponse4 != null) {
                return searchResultsResponse4.getAlbum();
            }
            return null;
        }
        if (type.equals(ResultDisplayDetails.SONG.getTag())) {
            SearchResultsResponse searchResultsResponse5 = this.searchResultsResponse;
            if (searchResultsResponse5 != null) {
                return searchResultsResponse5.getSong();
            }
            return null;
        }
        if (type.equals(ResultDisplayDetails.PLAYLIST.getTag())) {
            SearchResultsResponse searchResultsResponse6 = this.searchResultsResponse;
            if (searchResultsResponse6 != null) {
                return searchResultsResponse6.getPlaylist();
            }
            return null;
        }
        if (type.equals(ResultDisplayDetails.RADIO_EPISODE.getTag())) {
            SearchResultsResponse searchResultsResponse7 = this.searchResultsResponse;
            if (searchResultsResponse7 != null) {
                return searchResultsResponse7.getRadio_episode();
            }
            return null;
        }
        if (type.equals(ResultDisplayDetails.RADIO_SHOW.getTag())) {
            SearchResultsResponse searchResultsResponse8 = this.searchResultsResponse;
            if (searchResultsResponse8 != null) {
                return searchResultsResponse8.getRadio_show();
            }
            return null;
        }
        if (type.equals(ResultDisplayDetails.STATIONS.getTag())) {
            SearchResultsResponse searchResultsResponse9 = this.searchResultsResponse;
            if (searchResultsResponse9 != null) {
                return searchResultsResponse9.getStation();
            }
            return null;
        }
        if (type.equals(ResultDisplayDetails.MUSIC_VIDEOS.getTag())) {
            SearchResultsResponse searchResultsResponse10 = this.searchResultsResponse;
            if (searchResultsResponse10 != null) {
                return searchResultsResponse10.getMusic_video();
            }
            return null;
        }
        if (type.equals(ResultDisplayDetails.CATEGORIES.getTag())) {
            SearchResultsResponse searchResultsResponse11 = this.searchResultsResponse;
            if (searchResultsResponse11 != null) {
                return searchResultsResponse11.getCategory();
            }
            return null;
        }
        if (type.equals(ResultDisplayDetails.CURATOR.getTag())) {
            SearchResultsResponse searchResultsResponse12 = this.searchResultsResponse;
            if (searchResultsResponse12 != null) {
                return searchResultsResponse12.getCurator();
            }
            return null;
        }
        if (type.equals(ResultDisplayDetails.VIDEO_EXTRAS.getTag())) {
            SearchResultsResponse searchResultsResponse13 = this.searchResultsResponse;
            if (searchResultsResponse13 != null) {
                return searchResultsResponse13.getVideo_extra();
            }
            return null;
        }
        if (type.equals(ResultDisplayDetails.RECORD_LABEL.getTag())) {
            SearchResultsResponse searchResultsResponse14 = this.searchResultsResponse;
            if (searchResultsResponse14 != null) {
                return searchResultsResponse14.getRecord_label();
            }
            return null;
        }
        if (type.equals(ResultDisplayDetails.PROFILES.getTag())) {
            SearchResultsResponse searchResultsResponse15 = this.searchResultsResponse;
            if (searchResultsResponse15 != null) {
                return searchResultsResponse15.getProfile();
            }
            return null;
        }
        if (type.equals(ResultDisplayDetails.TV_MOVIES.getTag())) {
            SearchResultsResponse searchResultsResponse16 = this.searchResultsResponse;
            if (searchResultsResponse16 != null) {
                return searchResultsResponse16.getTv_movies();
            }
            return null;
        }
        if (!type.equals(ResultDisplayDetails.COMPOSER.getTag()) || (searchResultsResponse = this.searchResultsResponse) == null) {
            return null;
        }
        return searchResultsResponse.getComposer();
    }

    public final SearchResultsResponse getSearchResultsResponse() {
        return this.searchResultsResponse;
    }

    public final SearchResultsResponse.SearchSectionResultResponse getSharedPlaylist() {
        SearchResultsResponse searchResultsResponse = this.searchResultsResponse;
        if (searchResultsResponse != null) {
            return searchResultsResponse.getShared_playlist();
        }
        return null;
    }

    public final SearchResultsResponse.SearchSectionResultResponse getSharedTop() {
        SearchResultsResponse searchResultsResponse = this.searchResultsResponse;
        if (searchResultsResponse != null) {
            return searchResultsResponse.getShared_top();
        }
        return null;
    }

    public final SearchResultsResponse.SearchSectionResultResponse getTop() {
        SearchResultsResponse searchResultsResponse = this.searchResultsResponse;
        if (searchResultsResponse != null) {
            return searchResultsResponse.getTop();
        }
        return null;
    }
}
