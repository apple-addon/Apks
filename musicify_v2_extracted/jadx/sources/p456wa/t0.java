package p456wa;

import J4.C1480w1;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import p042bi.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f82179a = H.s(new Pair("fields[music-summaries]", "year,period,name"), new Pair("period", "year,all-time"), new Pair("omit[resource]", "autos"), new Pair("with", "emptyCurrentYear"), new Pair("timezone", a()));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f82180b = H.s(new Pair("views", "top-albums,top-artists,top-songs"), new Pair("limit[top-albums]", "10"), new Pair("limit[top-artists]", "10"), new Pair("limit[top-songs]", "12"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f82181c = H.s(new Pair("art[url]", "c,f"), new Pair("include[song-period-summaries]", Relationship.SONG_RELATIONSHIP_KEY), new Pair("include[playlist-period-summaries]", Relationship.PLAYLIST_RELATIONSHIP_KEY), new Pair("include[station-period-summaries]", Relationship.STATION_RELATIONSHIP_KEY), new Pair("include[monthly-song-period-summaries]", Relationship.SONG_RELATIONSHIP_KEY), new Pair("include[album-period-summaries]", Relationship.ALBUM_RELATIONSHIP_KEY), new Pair("include[artist-period-summaries]", "artist"), new Pair("include[music-summaries]", Relationship.PLAYLIST_RELATIONSHIP_KEY), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "editorialArtwork,editorialVideo,hero"), new Pair("extend[playlists]", "artistNames"), new Pair("omit[resource]", "autos"));

    public static String a() {
        long rawOffset = Calendar.getInstance().getTimeZone().getRawOffset();
        long jAbs = Math.abs(TimeUnit.MINUTES.convert(rawOffset, TimeUnit.MILLISECONDS));
        long j10 = 60;
        return C1480w1.d(rawOffset >= 0 ? "+" : "-", String.format(Locale.getDefault(), "%02d", Arrays.copyOf(new Object[]{Integer.valueOf((int) Math.floor(jAbs / j10))}, 1)), ":", String.format(Locale.getDefault(), "%02d", Arrays.copyOf(new Object[]{Integer.valueOf((int) (jAbs % j10))}, 1)));
    }
}
