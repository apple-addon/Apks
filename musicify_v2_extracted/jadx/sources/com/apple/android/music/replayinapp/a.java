package com.apple.android.music.replayinapp;

import com.apple.android.music.mediaapi.models.Type;
import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v20 com.apple.android.music.replayinapp.a[], still in use, count: 1, list:
  (r0v20 com.apple.android.music.replayinapp.a[]) from 0x0120: INVOKE (r0v20 com.apple.android.music.replayinapp.a[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:289)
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
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    MonthlySummary("monthly-summary"),
    MonthlyTopArtists("monthly-top-artists"),
    MonthlyTopSongs("monthly-top-songs"),
    MonthlyTopAlbums("monthly-top-albums"),
    YearlySummary("yearly-summary"),
    YearlyTopArtists("yearly-top-artists"),
    YearlyTopSongs("yearly-top-songs"),
    YearlyTopAlbums("yearly-top-albums"),
    YearlyTopGenres("yearly-top-genres"),
    TopArtistByMonth("top-artist-by-month"),
    TopSongByMonth("top-song-by-month"),
    TopAlbumByMonth("top-album-by-month"),
    YearSummaryArtistComparison("year-summary-artist-comparison"),
    YearSummaryAlbumComparison("year-summary-album-comparison"),
    YearSummarySongComparison("year-summary-song-comparison"),
    AllTimeSummary("all-time-summary"),
    AllTimeTopArtist("all-time-top-artists"),
    AllTimeTopSong("all-time-top-songs"),
    AllTimeTopAlbum("all-time-top-albums"),
    Milestone("milestone");

    private static final /* synthetic */ p169hi.a $ENTRIES;
    public static final C0564a Companion = new C0564a();
    private final String kind;

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0564a {
        public static a a(String str) {
            if (kotlin.jvm.internal.l.c(str, Type.ARTIST_PERIOD_SUMMARIES.getType())) {
                return a.AllTimeTopArtist;
            }
            if (kotlin.jvm.internal.l.c(str, Type.SONG_PERIOD_SUMMARIES.getType())) {
                return a.AllTimeTopSong;
            }
            return kotlin.jvm.internal.l.c(str, Type.ALBUM_PERIOD_SUMMARIES.getType()) ? a.AllTimeTopAlbum : a.AllTimeSummary;
        }

        public static a b(String str) {
            if (kotlin.jvm.internal.l.c(str, Type.ARTIST_PERIOD_SUMMARIES.getType())) {
                return a.MonthlyTopArtists;
            }
            if (kotlin.jvm.internal.l.c(str, Type.MONTHLY_SONG_PERIOD_SUMMARIES.getType())) {
                return a.MonthlyTopSongs;
            }
            if (kotlin.jvm.internal.l.c(str, Type.ALBUM_PERIOD_SUMMARIES.getType())) {
                return a.MonthlyTopAlbums;
            }
            return kotlin.jvm.internal.l.c(str, Type.MUSIC_SUMMARIES_MILESTONES.getType()) ? a.Milestone : a.MonthlySummary;
        }

        public static a c(String str, boolean z10) {
            if (kotlin.jvm.internal.l.c(str, Type.ARTIST_PERIOD_SUMMARIES.getType())) {
                return z10 ? a.YearSummaryArtistComparison : a.YearlyTopArtists;
            }
            if (kotlin.jvm.internal.l.c(str, Type.SONG_PERIOD_SUMMARIES.getType())) {
                return z10 ? a.YearSummarySongComparison : a.YearlyTopSongs;
            }
            if (kotlin.jvm.internal.l.c(str, Type.ALBUM_PERIOD_SUMMARIES.getType())) {
                return z10 ? a.YearSummaryAlbumComparison : a.YearlyTopAlbums;
            }
            if (kotlin.jvm.internal.l.c(str, Type.MUSIC_SUMMARIES_MILESTONES.getType())) {
                return a.Milestone;
            }
            if (kotlin.jvm.internal.l.c(str, Type.ARTISTS.getType())) {
                return a.TopArtistByMonth;
            }
            if (kotlin.jvm.internal.l.c(str, Type.SONGS.getType())) {
                return a.TopSongByMonth;
            }
            return kotlin.jvm.internal.l.c(str, Type.ALBUMS.getType()) ? a.TopAlbumByMonth : a.YearlySummary;
        }
    }

    static {
        $ENTRIES = C4609h0.e(new a[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0});
    }

    public a(String str) {
        super(str, i);
        this.kind = str;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    public final String a() {
        return this.kind;
    }
}
