package com.apple.android.music.common.actionsheet;

import android.os.Bundle;
import androidx.lifecycle.AbstractC9159b0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0013\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R$\u0010\"\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0013\u001a\u0004\b#\u0010\u0015\"\u0004\b$\u0010\u0017¨\u0006'"}, m26487d2 = {"Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "", "parseArguments", "(Landroid/os/Bundle;)V", "", "event", "postEvent", "(I)V", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "eventsLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getEventsLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "sortSelection", "Ljava/lang/Integer;", "getSortSelection", "()Ljava/lang/Integer;", "setSortSelection", "(Ljava/lang/Integer;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "container", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getContainer", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setContainer", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "sortOrdering", "getSortOrdering", "setSortOrdering", "sortDescriptor", "getSortDescriptor", "setSortDescriptor", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlaylistSortViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    public static final int CLOSE_DIALOG = 0;
    private static final String TAG = "PlaylistSortViewModel";
    private MediaEntity container;
    private Integer sortSelection;
    private final SingleLiveEventObservable<Integer> eventsLiveData = new SingleLiveEventObservable<>();
    private Integer sortOrdering = 0;
    private Integer sortDescriptor = 0;

    public final MediaEntity getContainer() {
        return this.container;
    }

    public final SingleLiveEventObservable<Integer> getEventsLiveData() {
        return this.eventsLiveData;
    }

    public final Integer getSortDescriptor() {
        return this.sortDescriptor;
    }

    public final Integer getSortOrdering() {
        return this.sortOrdering;
    }

    public final Integer getSortSelection() {
        return this.sortSelection;
    }

    public final void parseArguments(Bundle bundle) {
        Playlist playlist = bundle != null ? (Playlist) ExtensionsKt.m19306l(bundle, "mediaentity_container", Playlist.class) : null;
        this.container = playlist;
        LibraryAttributes libraryAttributes = playlist != null ? playlist.getLibraryAttributes() : null;
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        if (playlistLibraryAttributes != null) {
            this.sortDescriptor = Integer.valueOf(playlistLibraryAttributes.getSortDescriptor());
            this.sortOrdering = Integer.valueOf(playlistLibraryAttributes.getSortOrder());
            int[] availableSortDescriptors = playlistLibraryAttributes.getAvailableSortDescriptors();
            if (availableSortDescriptors != null) {
                for (int i10 : availableSortDescriptors) {
                    playlistLibraryAttributes.getCloudId();
                }
            }
        }
    }

    public final void postEvent(int event) {
        this.eventsLiveData.postEvent(Integer.valueOf(event));
    }

    public final void setContainer(MediaEntity mediaEntity) {
        this.container = mediaEntity;
    }

    public final void setSortDescriptor(Integer num) {
        this.sortDescriptor = num;
    }

    public final void setSortOrdering(Integer num) {
        this.sortOrdering = num;
    }

    public final void setSortSelection(Integer num) {
        this.sortSelection = num;
    }
}
