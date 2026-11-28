package p930wa;

import bi.C10056H;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import p196J4.C2802w1;

/* JADX INFO: renamed from: wa.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24634t0 {

    /* JADX INFO: renamed from: a */
    public static final Object f84023a = C10056H.m14324s(new Pair("fields[music-summaries]", "year,period,name"), new Pair("period", "year,all-time"), new Pair("omit[resource]", "autos"), new Pair("with", "emptyCurrentYear"), new Pair("timezone", m30671a()));

    /* JADX INFO: renamed from: b */
    public static final Object f84024b = C10056H.m14324s(new Pair("views", "top-albums,top-artists,top-songs"), new Pair("limit[top-albums]", "10"), new Pair("limit[top-artists]", "10"), new Pair("limit[top-songs]", "12"));

    /* JADX INFO: renamed from: c */
    public static final Object f84025c = C10056H.m14324s(new Pair("art[url]", "c,f"), new Pair("include[song-period-summaries]", Relationship.SONG_RELATIONSHIP_KEY), new Pair("include[playlist-period-summaries]", Relationship.PLAYLIST_RELATIONSHIP_KEY), new Pair("include[station-period-summaries]", Relationship.STATION_RELATIONSHIP_KEY), new Pair("include[monthly-song-period-summaries]", Relationship.SONG_RELATIONSHIP_KEY), new Pair("include[album-period-summaries]", Relationship.ALBUM_RELATIONSHIP_KEY), new Pair("include[artist-period-summaries]", "artist"), new Pair("include[music-summaries]", Relationship.PLAYLIST_RELATIONSHIP_KEY), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "editorialArtwork,editorialVideo,hero"), new Pair("extend[playlists]", "artistNames"), new Pair("omit[resource]", "autos"));

    /* JADX INFO: renamed from: a */
    public static String m30671a() {
        long rawOffset = Calendar.getInstance().getTimeZone().getRawOffset();
        long jAbs = Math.abs(TimeUnit.MINUTES.convert(rawOffset, TimeUnit.MILLISECONDS));
        long j10 = 60;
        return C2802w1.m4655d(rawOffset >= 0 ? "+" : "-", String.format(Locale.getDefault(), "%02d", Arrays.copyOf(new Object[]{Integer.valueOf((int) Math.floor(jAbs / j10))}, 1)), ":", String.format(Locale.getDefault(), "%02d", Arrays.copyOf(new Object[]{Integer.valueOf((int) (jAbs % j10))}, 1)));
    }
}
