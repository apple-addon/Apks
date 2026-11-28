package p993z9;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.google.android.gms.internal.measurement.C17167h0;
import p368Rb.C5062h;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p679hi.InterfaceC18961a;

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
/* JADX INFO: renamed from: z9.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10096h
public final class EnumC25768f {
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

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final String filterName;
    private final String metricPageId;
    public static final a Companion = new a();
    private static final InterfaceC8534k<InterfaceC10091c<Object>> $cachedSerializer$delegate = C8535l.m11030a(EnumC8536m.PUBLICATION, new C5062h(7));

    /* JADX INFO: renamed from: z9.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final InterfaceC10091c<EnumC25768f> serializer() {
            return (InterfaceC10091c) EnumC25768f.$cachedSerializer$delegate.getValue();
        }
    }

    static {
        $ENTRIES = C17167h0.m21477e(new EnumC25768f[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1});
    }

    public EnumC25768f(String str, String str2) {
        super(str, i);
        this.filterName = str;
        this.metricPageId = str2;
    }

    public static EnumC25768f valueOf(String str) {
        return (EnumC25768f) Enum.valueOf(EnumC25768f.class, str);
    }

    public static EnumC25768f[] values() {
        return (EnumC25768f[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: e */
    public final String m32191e() {
        return this.filterName;
    }

    /* JADX INFO: renamed from: g */
    public final String m32192g() {
        return this.metricPageId;
    }
}
