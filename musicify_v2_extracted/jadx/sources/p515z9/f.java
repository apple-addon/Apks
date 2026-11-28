package p515z9;

import Rb.C1879h;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.google.android.gms.internal.measurement.C4609h0;
import p020ai.k;
import p020ai.l;
import p020ai.m;
import p044bk.c;
import p044bk.h;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v17 z9.f[], still in use, count: 1, list:
  (r0v17 z9.f[]) from 0x0113: INVOKE (r0v17 z9.f[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:276)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@h
public final class f {
    NONE("None", "none"),
    TOP_RESULTS("TopResults", "top"),
    ARTISTS("Artists", "artist"),
    ALBUMS("Albums", Relationship.ALBUM_RELATIONSHIP_KEY),
    SONGS("Songs", Relationship.SONG_RELATIONSHIP_KEY),
    PLAYLISTS("Playlists", Relationship.PLAYLIST_RELATIONSHIP_KEY),
    RADIO_SHOWS("RadioShows", "radio_show"),
    RADIO_EPISODES("RadioEpisodes", "radio_episode"),
    STATIONS("Stations", Relationship.STATION_RELATIONSHIP_KEY),
    MUSIC_VIDEOS("MusicVideos", "music_video"),
    VIDEO_EXTRAS("VideoExtras", "video_extra"),
    CATEGORIES("Categories", "category"),
    CURATORS("Curators", "curator"),
    PROFILES("Profiles", "profile"),
    COMPOSERS("Composers", "composer"),
    TV_MOVIES("TVMovies", "tv_movies"),
    RECORD_LABELS("RecordLabels", "record_label");

    private static final /* synthetic */ p169hi.a $ENTRIES;
    private final String filterName;
    private final String metricPageId;
    public static final a Companion = new a();
    private static final k<c<Object>> $cachedSerializer$delegate = l.a(m.PUBLICATION, new C1879h(7));

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final c<f> serializer() {
            return (c) f.$cachedSerializer$delegate.getValue();
        }
    }

    static {
        $ENTRIES = C4609h0.e(new f[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1});
    }

    public f(String str, String str2) {
        super(str, i);
        this.filterName = str;
        this.metricPageId = str2;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }

    public final String e() {
        return this.filterName;
    }

    public final String g() {
        return this.metricPageId;
    }
}
