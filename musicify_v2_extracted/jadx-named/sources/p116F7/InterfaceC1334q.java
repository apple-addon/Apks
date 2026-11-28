package p116F7;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: F7.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1334q {
    MediaEntity currentContainer();

    Object fetchLibraryAttributesFromSource(Continuation<? super LibraryAttributes> continuation);

    MediaEntity getItemAtPos(int i10);

    MediaEntity getItemById(String str);

    Set<Integer> getItemIndexesById(String str);

    Pair<Integer, Integer> getLibraryItemCounts();

    boolean hasNetworkConnection();

    boolean isCurrentCollection(long j10);

    boolean isCurrentCollection(String str);

    int launchMode();

    void onContainerDownloadsSettled();

    void onContainerOfflineRemoved();

    void onContainerRemovedFromLibrary(RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent);

    Object onTrackAddedToLibrary(MediaEntity mediaEntity, int i10, Continuation<? super Unit> continuation);

    void onTracksOfflineRemoved(RemoveOfflineAvailableSuccessMLEvent removeOfflineAvailableSuccessMLEvent);

    void onTracksRemovedFromLibrary(RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent);

    void reloadData();

    default void onContainerFavoriteUpdated(int i10) {
    }
}
