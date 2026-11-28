package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface q {
    com.apple.android.music.mediaapi.models.MediaEntity currentContainer();

    java.lang.Object fetchLibraryAttributesFromSource(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.internals.LibraryAttributes> r1);

    com.apple.android.music.mediaapi.models.MediaEntity getItemAtPos(int r1);

    com.apple.android.music.mediaapi.models.MediaEntity getItemById(java.lang.String r1);

    java.util.Set<java.lang.Integer> getItemIndexesById(java.lang.String r1);

    kotlin.Pair<java.lang.Integer, java.lang.Integer> getLibraryItemCounts();

    boolean hasNetworkConnection();

    boolean isCurrentCollection(long r1);

    boolean isCurrentCollection(java.lang.String r1);

    int launchMode();

    void onContainerDownloadsSettled();

    default void onContainerFavoriteUpdated(int r1) {
            r0 = this;
            return
    }

    void onContainerOfflineRemoved();

    void onContainerRemovedFromLibrary(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r1);

    java.lang.Object onTrackAddedToLibrary(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3);

    void onTracksOfflineRemoved(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r1);

    void onTracksRemovedFromLibrary(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r1);

    void reloadData();
}
