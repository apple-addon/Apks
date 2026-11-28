package com.apple.android.music.replayinapp;

import com.apple.android.music.mediaapi.models.Type;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;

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
/* JADX INFO: renamed from: com.apple.android.music.replayinapp.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC14507a {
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

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    public static final a Companion = new a();
    private final String kind;

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static EnumC14507a m18812a(String str) {
            if (C19981l.m26521c(str, Type.ARTIST_PERIOD_SUMMARIES.getType())) {
                return EnumC14507a.AllTimeTopArtist;
            }
            if (C19981l.m26521c(str, Type.SONG_PERIOD_SUMMARIES.getType())) {
                return EnumC14507a.AllTimeTopSong;
            }
            return C19981l.m26521c(str, Type.ALBUM_PERIOD_SUMMARIES.getType()) ? EnumC14507a.AllTimeTopAlbum : EnumC14507a.AllTimeSummary;
        }

        /* JADX INFO: renamed from: b */
        public static EnumC14507a m18813b(String str) {
            if (C19981l.m26521c(str, Type.ARTIST_PERIOD_SUMMARIES.getType())) {
                return EnumC14507a.MonthlyTopArtists;
            }
            if (C19981l.m26521c(str, Type.MONTHLY_SONG_PERIOD_SUMMARIES.getType())) {
                return EnumC14507a.MonthlyTopSongs;
            }
            if (C19981l.m26521c(str, Type.ALBUM_PERIOD_SUMMARIES.getType())) {
                return EnumC14507a.MonthlyTopAlbums;
            }
            return C19981l.m26521c(str, Type.MUSIC_SUMMARIES_MILESTONES.getType()) ? EnumC14507a.Milestone : EnumC14507a.MonthlySummary;
        }

        /* JADX INFO: renamed from: c */
        public static EnumC14507a m18814c(String str, boolean z10) {
            if (C19981l.m26521c(str, Type.ARTIST_PERIOD_SUMMARIES.getType())) {
                return z10 ? EnumC14507a.YearSummaryArtistComparison : EnumC14507a.YearlyTopArtists;
            }
            if (C19981l.m26521c(str, Type.SONG_PERIOD_SUMMARIES.getType())) {
                return z10 ? EnumC14507a.YearSummarySongComparison : EnumC14507a.YearlyTopSongs;
            }
            if (C19981l.m26521c(str, Type.ALBUM_PERIOD_SUMMARIES.getType())) {
                return z10 ? EnumC14507a.YearSummaryAlbumComparison : EnumC14507a.YearlyTopAlbums;
            }
            if (C19981l.m26521c(str, Type.MUSIC_SUMMARIES_MILESTONES.getType())) {
                return EnumC14507a.Milestone;
            }
            if (C19981l.m26521c(str, Type.ARTISTS.getType())) {
                return EnumC14507a.TopArtistByMonth;
            }
            if (C19981l.m26521c(str, Type.SONGS.getType())) {
                return EnumC14507a.TopSongByMonth;
            }
            return C19981l.m26521c(str, Type.ALBUMS.getType()) ? EnumC14507a.TopAlbumByMonth : EnumC14507a.YearlySummary;
        }
    }

    static {
        $ENTRIES = C17167h0.m21477e(new EnumC14507a[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r0, r1, r0, r1, r0});
    }

    public EnumC14507a(String str) {
        super(str, i);
        this.kind = str;
    }

    public static EnumC14507a valueOf(String str) {
        return (EnumC14507a) Enum.valueOf(EnumC14507a.class, str);
    }

    public static EnumC14507a[] values() {
        return (EnumC14507a[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final String m18811a() {
        return this.kind;
    }
}
