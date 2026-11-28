package p304Oa;

import com.apple.android.music.R;

/* JADX INFO: renamed from: Oa.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC4427d {
    BY_ARTIST(R.string.sort_by_artist),
    BY_TITLE(R.string.sort_by_title),
    BY_PLAYLIST_TYPE(R.string.sort_by_playlist_type),
    BY_RECENTLY_ADDED(R.string.sort_by_recently_added),
    BY_OLDEST_FIRST(R.string.sort_by_oldest_first),
    BY_NEWEST_FIRST(R.string.sort_by_newest_first),
    BY_RECENTLY_PLAYED(R.string.sort_by_recently_played),
    BY_RECENTLY_DOWNLOADED(R.string.sort_by_recently_downloaded),
    BY_RECENTLY_UPDATED(R.string.sort_by_recently_updated);

    private final int displayStringId;

    EnumC4427d(int i10) {
        this.displayStringId = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m6747a() {
        return this.displayStringId;
    }

    public final int getPosition() {
        return ordinal() + 1;
    }
}
