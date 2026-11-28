package p950x9;

import bi.C10085x;
import com.apple.android.music.mediaapi.models.Activity;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.AppleCurator;
import com.apple.android.music.mediaapi.models.Artist;
import com.apple.android.music.mediaapi.models.AudioAnalysis;
import com.apple.android.music.mediaapi.models.CanvasShelvesClientMarker;
import com.apple.android.music.mediaapi.models.CanvasShelvesCollection;
import com.apple.android.music.mediaapi.models.CanvasShelvesGroup;
import com.apple.android.music.mediaapi.models.CanvasShelvesHeader;
import com.apple.android.music.mediaapi.models.CanvasShelvesText;
import com.apple.android.music.mediaapi.models.Composer;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.CreditArtist;
import com.apple.android.music.mediaapi.models.Curator;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.EditorialItem;
import com.apple.android.music.mediaapi.models.Genre;
import com.apple.android.music.mediaapi.models.Grouping;
import com.apple.android.music.mediaapi.models.LibraryAlbum;
import com.apple.android.music.mediaapi.models.LibraryArtist;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.LibrarySong;
import com.apple.android.music.mediaapi.models.Lyrics;
import com.apple.android.music.mediaapi.models.MarketingItems;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Movie;
import com.apple.android.music.mediaapi.models.Multiroom;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.MusicVideo;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.PlaylistCollaborations;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.RecordLabel;
import com.apple.android.music.mediaapi.models.RoleCategory;
import com.apple.android.music.mediaapi.models.Room;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.StationEvent;
import com.apple.android.music.mediaapi.models.StoreFront;
import com.apple.android.music.mediaapi.models.SyllableLyrics;
import com.apple.android.music.mediaapi.models.TVShow;
import com.apple.android.music.mediaapi.models.TvEpisode;
import com.apple.android.music.mediaapi.models.TvSeason;
import com.apple.android.music.mediaapi.models.UploadedVideo;
import com.apple.android.music.mediaapi.models.Venue;
import com.apple.android.music.mediaapi.models.Work;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import org.json.JSONArray;
import org.json.JSONObject;
import p477X.C7540c;
import p569bk.C10094f;
import p660gk.C18823r;
import p660gk.C18824s;

/* JADX INFO: renamed from: x9.a2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25000a2 {

    /* JADX INFO: renamed from: a */
    public static final C18823r f85223a = C18824s.m25077a(new C7540c(6));

    /* JADX INFO: renamed from: a */
    public static final MediaEntity m31158a(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            return m31159b(str);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static MediaEntity m31159b(String str) {
        String strOptString = new JSONObject(str).optString("type");
        if (strOptString == null) {
            return null;
        }
        C18823r c18823r = f85223a;
        switch (strOptString) {
            case "syllable-lyrics":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(SyllableLyrics.INSTANCE.serializer(), str);
            case "playlist-collaborations":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(PlaylistCollaborations.INSTANCE.serializer(), str);
            case "playlists":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(Playlist.INSTANCE.serializer(), str);
            case "library-artists":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(LibraryArtist.INSTANCE.serializer(), str);
            case "groupings":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(Grouping.INSTANCE.serializer(), str);
            case "music-summaries":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(MusicSummaries.INSTANCE.serializer(), str);
            case "albums":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(Album.INSTANCE.serializer(), str);
            case "composers":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(Composer.INSTANCE.serializer(), str);
            case "apple-curators":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(AppleCurator.INSTANCE.serializer(), str);
            case "storefronts":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(StoreFront.INSTANCE.serializer(), str);
            case "genres":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(Genre.INSTANCE.serializer(), str);
            case "uploaded-audios":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(UploadedVideo.INSTANCE.serializer(), str);
            case "lyrics":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(Lyrics.INSTANCE.serializer(), str);
            case "tv-seasons":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(TvSeason.INSTANCE.serializer(), str);
            case "marketing-items":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(MarketingItems.INSTANCE.serializer(), str);
            case "tv-shows":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(TVShow.INSTANCE.serializer(), str);
            case "venues":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(Venue.INSTANCE.serializer(), str);
            case "artists":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(Artist.INSTANCE.serializer(), str);
            case "canvas-shelves-client-marker":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(CanvasShelvesClientMarker.INSTANCE.serializer(), str);
            case "concerts":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(Concert.INSTANCE.serializer(), str);
            case "uploaded-videos":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(UploadedVideo.INSTANCE.serializer(), str);
            case "canvas-shelves-collection":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(CanvasShelvesCollection.INSTANCE.serializer(), str);
            case "tv-episodes":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(TvEpisode.INSTANCE.serializer(), str);
            case "social-profiles":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(SocialProfile.INSTANCE.serializer(), str);
            case "library-albums":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(LibraryAlbum.INSTANCE.serializer(), str);
            case "rooms":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(Room.INSTANCE.serializer(), str);
            case "songs":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(Song.INSTANCE.serializer(), str);
            case "works":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(Work.INSTANCE.serializer(), str);
            case "station-events":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(StationEvent.INSTANCE.serializer(), str);
            case "personal-social-profiles":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(PersonalSocialProfile.INSTANCE.serializer(), str);
            case "role-categories":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(RoleCategory.INSTANCE.serializer(), str);
            case "music-movies":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(Movie.INSTANCE.serializer(), str);
            case "personal-recommendation":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(Recommendation.INSTANCE.serializer(), str);
            case "curators":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(Curator.INSTANCE.serializer(), str);
            case "editorial-elements":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(EditorialElement.INSTANCE.serializer(), str);
            case "editorial-items":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(EditorialItem.INSTANCE.serializer(), str);
            case "music-videos":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(MusicVideo.INSTANCE.serializer(), str);
            case "canvas-shelves-group":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(CanvasShelvesGroup.INSTANCE.serializer(), str);
            case "library-playlists":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(LibraryPlaylist.INSTANCE.serializer(), str);
            case "credit-artists":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(CreditArtist.INSTANCE.serializer(), str);
            case "canvas-shelves-header":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(CanvasShelvesHeader.INSTANCE.serializer(), str);
            case "multirooms":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(Multiroom.INSTANCE.serializer(), str);
            case "stations":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(RadioStation.INSTANCE.serializer(), str);
            case "library-songs":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(LibrarySong.INSTANCE.serializer(), str);
            case "record-labels":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(RecordLabel.INSTANCE.serializer(), str);
            case "audio-analysis":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(AudioAnalysis.INSTANCE.serializer(), str);
            case "activities":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(Activity.INSTANCE.serializer(), str);
            case "canvas-shelves-text":
                c18823r.getClass();
                return (MediaEntity) c18823r.m25051b(CanvasShelvesText.INSTANCE.serializer(), str);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final List<MediaEntity> m31160c(String str) {
        if (str == null || str.length() == 0) {
            return C10085x.f36819a;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() > 50) {
                jSONArray.length();
            }
            ArrayList arrayList = new ArrayList(jSONArray.length());
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    String string = jSONArray.getJSONObject(i10).toString();
                    C19981l.m26524f(string, "toString(...)");
                    MediaEntity mediaEntityM31159b = m31159b(string);
                    if (mediaEntityM31159b != null) {
                        arrayList.add(mediaEntityM31159b);
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            return arrayList;
        } catch (Exception e11) {
            e11.getMessage();
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m31161d(MediaEntity mediaEntity) {
        if (mediaEntity == null) {
            return "";
        }
        try {
            return f85223a.m25053d(new C10094f(C19965G.f64588a.mo26494b(MediaEntity.class)), mediaEntity);
        } catch (Exception e10) {
            e10.getMessage();
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public static final String m31162e(List<? extends MediaEntity> list) {
        List<? extends MediaEntity> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            if (list.size() > 50) {
                list.size();
            }
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    String strM31161d = m31161d((MediaEntity) it.next());
                    if (strM31161d.length() > 0) {
                        jSONArray.put(new JSONObject(strM31161d));
                    }
                }
                String string = jSONArray.toString();
                C19981l.m26524f(string, "toString(...)");
                if (string.length() > 50000) {
                    list.size();
                }
                return string;
            } catch (Exception e10) {
                e10.getMessage();
                list.size();
            }
        }
        return "[]";
    }
}
