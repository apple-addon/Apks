package p474x9;

import X.C2676c;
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
import gk.r;
import gk.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import org.json.JSONArray;
import org.json.JSONObject;
import p042bi.x;
import p044bk.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f83369a = s.a(new C2676c(6));

    public static final MediaEntity a(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            return b(str);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static MediaEntity b(String str) {
        String strOptString = new JSONObject(str).optString("type");
        if (strOptString == null) {
            return null;
        }
        r rVar = f83369a;
        switch (strOptString) {
            case "syllable-lyrics":
                rVar.getClass();
                return (MediaEntity) rVar.b(SyllableLyrics.INSTANCE.serializer(), str);
            case "playlist-collaborations":
                rVar.getClass();
                return (MediaEntity) rVar.b(PlaylistCollaborations.INSTANCE.serializer(), str);
            case "playlists":
                rVar.getClass();
                return (MediaEntity) rVar.b(Playlist.INSTANCE.serializer(), str);
            case "library-artists":
                rVar.getClass();
                return (MediaEntity) rVar.b(LibraryArtist.INSTANCE.serializer(), str);
            case "groupings":
                rVar.getClass();
                return (MediaEntity) rVar.b(Grouping.INSTANCE.serializer(), str);
            case "music-summaries":
                rVar.getClass();
                return (MediaEntity) rVar.b(MusicSummaries.INSTANCE.serializer(), str);
            case "albums":
                rVar.getClass();
                return (MediaEntity) rVar.b(Album.INSTANCE.serializer(), str);
            case "composers":
                rVar.getClass();
                return (MediaEntity) rVar.b(Composer.INSTANCE.serializer(), str);
            case "apple-curators":
                rVar.getClass();
                return (MediaEntity) rVar.b(AppleCurator.INSTANCE.serializer(), str);
            case "storefronts":
                rVar.getClass();
                return (MediaEntity) rVar.b(StoreFront.INSTANCE.serializer(), str);
            case "genres":
                rVar.getClass();
                return (MediaEntity) rVar.b(Genre.INSTANCE.serializer(), str);
            case "uploaded-audios":
                rVar.getClass();
                return (MediaEntity) rVar.b(UploadedVideo.INSTANCE.serializer(), str);
            case "lyrics":
                rVar.getClass();
                return (MediaEntity) rVar.b(Lyrics.INSTANCE.serializer(), str);
            case "tv-seasons":
                rVar.getClass();
                return (MediaEntity) rVar.b(TvSeason.INSTANCE.serializer(), str);
            case "marketing-items":
                rVar.getClass();
                return (MediaEntity) rVar.b(MarketingItems.INSTANCE.serializer(), str);
            case "tv-shows":
                rVar.getClass();
                return (MediaEntity) rVar.b(TVShow.INSTANCE.serializer(), str);
            case "venues":
                rVar.getClass();
                return (MediaEntity) rVar.b(Venue.INSTANCE.serializer(), str);
            case "artists":
                rVar.getClass();
                return (MediaEntity) rVar.b(Artist.INSTANCE.serializer(), str);
            case "canvas-shelves-client-marker":
                rVar.getClass();
                return (MediaEntity) rVar.b(CanvasShelvesClientMarker.INSTANCE.serializer(), str);
            case "concerts":
                rVar.getClass();
                return (MediaEntity) rVar.b(Concert.INSTANCE.serializer(), str);
            case "uploaded-videos":
                rVar.getClass();
                return (MediaEntity) rVar.b(UploadedVideo.INSTANCE.serializer(), str);
            case "canvas-shelves-collection":
                rVar.getClass();
                return (MediaEntity) rVar.b(CanvasShelvesCollection.INSTANCE.serializer(), str);
            case "tv-episodes":
                rVar.getClass();
                return (MediaEntity) rVar.b(TvEpisode.INSTANCE.serializer(), str);
            case "social-profiles":
                rVar.getClass();
                return (MediaEntity) rVar.b(SocialProfile.INSTANCE.serializer(), str);
            case "library-albums":
                rVar.getClass();
                return (MediaEntity) rVar.b(LibraryAlbum.INSTANCE.serializer(), str);
            case "rooms":
                rVar.getClass();
                return (MediaEntity) rVar.b(Room.INSTANCE.serializer(), str);
            case "songs":
                rVar.getClass();
                return (MediaEntity) rVar.b(Song.INSTANCE.serializer(), str);
            case "works":
                rVar.getClass();
                return (MediaEntity) rVar.b(Work.INSTANCE.serializer(), str);
            case "station-events":
                rVar.getClass();
                return (MediaEntity) rVar.b(StationEvent.INSTANCE.serializer(), str);
            case "personal-social-profiles":
                rVar.getClass();
                return (MediaEntity) rVar.b(PersonalSocialProfile.INSTANCE.serializer(), str);
            case "role-categories":
                rVar.getClass();
                return (MediaEntity) rVar.b(RoleCategory.INSTANCE.serializer(), str);
            case "music-movies":
                rVar.getClass();
                return (MediaEntity) rVar.b(Movie.INSTANCE.serializer(), str);
            case "personal-recommendation":
                rVar.getClass();
                return (MediaEntity) rVar.b(Recommendation.INSTANCE.serializer(), str);
            case "curators":
                rVar.getClass();
                return (MediaEntity) rVar.b(Curator.INSTANCE.serializer(), str);
            case "editorial-elements":
                rVar.getClass();
                return (MediaEntity) rVar.b(EditorialElement.INSTANCE.serializer(), str);
            case "editorial-items":
                rVar.getClass();
                return (MediaEntity) rVar.b(EditorialItem.INSTANCE.serializer(), str);
            case "music-videos":
                rVar.getClass();
                return (MediaEntity) rVar.b(MusicVideo.INSTANCE.serializer(), str);
            case "canvas-shelves-group":
                rVar.getClass();
                return (MediaEntity) rVar.b(CanvasShelvesGroup.INSTANCE.serializer(), str);
            case "library-playlists":
                rVar.getClass();
                return (MediaEntity) rVar.b(LibraryPlaylist.INSTANCE.serializer(), str);
            case "credit-artists":
                rVar.getClass();
                return (MediaEntity) rVar.b(CreditArtist.INSTANCE.serializer(), str);
            case "canvas-shelves-header":
                rVar.getClass();
                return (MediaEntity) rVar.b(CanvasShelvesHeader.INSTANCE.serializer(), str);
            case "multirooms":
                rVar.getClass();
                return (MediaEntity) rVar.b(Multiroom.INSTANCE.serializer(), str);
            case "stations":
                rVar.getClass();
                return (MediaEntity) rVar.b(RadioStation.INSTANCE.serializer(), str);
            case "library-songs":
                rVar.getClass();
                return (MediaEntity) rVar.b(LibrarySong.INSTANCE.serializer(), str);
            case "record-labels":
                rVar.getClass();
                return (MediaEntity) rVar.b(RecordLabel.INSTANCE.serializer(), str);
            case "audio-analysis":
                rVar.getClass();
                return (MediaEntity) rVar.b(AudioAnalysis.INSTANCE.serializer(), str);
            case "activities":
                rVar.getClass();
                return (MediaEntity) rVar.b(Activity.INSTANCE.serializer(), str);
            case "canvas-shelves-text":
                rVar.getClass();
                return (MediaEntity) rVar.b(CanvasShelvesText.INSTANCE.serializer(), str);
            default:
                return null;
        }
    }

    public static final List<MediaEntity> c(String str) {
        if (str == null || str.length() == 0) {
            return x.f36258a;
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
                    l.f(string, "toString(...)");
                    MediaEntity mediaEntityB = b(string);
                    if (mediaEntityB != null) {
                        arrayList.add(mediaEntityB);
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

    public static final String d(MediaEntity mediaEntity) {
        if (mediaEntity == null) {
            return "";
        }
        try {
            return f83369a.d(new f(G.f62970a.b(MediaEntity.class)), mediaEntity);
        } catch (Exception e10) {
            e10.getMessage();
            return "";
        }
    }

    public static final String e(List<? extends MediaEntity> list) {
        List<? extends MediaEntity> list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            if (list.size() > 50) {
                list.size();
            }
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    String strD = d((MediaEntity) it.next());
                    if (strD.length() > 0) {
                        jSONArray.put(new JSONObject(strD));
                    }
                }
                String string = jSONArray.toString();
                l.f(string, "toString(...)");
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
