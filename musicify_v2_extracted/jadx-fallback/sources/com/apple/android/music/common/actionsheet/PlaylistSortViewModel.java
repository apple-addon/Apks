package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u001f\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0013\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R$\u0010\"\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0013\u001a\u0004\b#\u0010\u0015\"\u0004\b$\u0010\u0017¨\u0006'"}, d2 = {"Lcom/apple/android/music/common/actionsheet/PlaylistSortViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "", "parseArguments", "(Landroid/os/Bundle;)V", "", "event", "postEvent", "(I)V", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "eventsLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getEventsLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "sortSelection", "Ljava/lang/Integer;", "getSortSelection", "()Ljava/lang/Integer;", "setSortSelection", "(Ljava/lang/Integer;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "container", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getContainer", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setContainer", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "sortOrdering", "getSortOrdering", "setSortOrdering", "sortDescriptor", "getSortDescriptor", "setSortDescriptor", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistSortViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    public static final int CLOSE_DIALOG = 0;
    public static final com.apple.android.music.common.actionsheet.PlaylistSortViewModel.a Companion = null;
    private static final java.lang.String TAG = "PlaylistSortViewModel";
    private com.apple.android.music.mediaapi.models.MediaEntity container;
    private final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Integer> eventsLiveData;
    private java.lang.Integer sortDescriptor;
    private java.lang.Integer sortOrdering;
    private java.lang.Integer sortSelection;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.common.actionsheet.PlaylistSortViewModel$a r0 = new com.apple.android.music.common.actionsheet.PlaylistSortViewModel$a
            r0.<init>()
            com.apple.android.music.common.actionsheet.PlaylistSortViewModel.Companion = r0
            return
    }

    public PlaylistSortViewModel() {
            r1 = this;
            r1.<init>()
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            r1.eventsLiveData = r0
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.sortOrdering = r0
            r1.sortDescriptor = r0
            return
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getContainer() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.container
            return r0
    }

    public final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Integer> getEventsLiveData() {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Integer> r0 = r0.eventsLiveData
            return r0
    }

    public final java.lang.Integer getSortDescriptor() {
            r0 = this;
            java.lang.Integer r0 = r0.sortDescriptor
            return r0
    }

    public final java.lang.Integer getSortOrdering() {
            r0 = this;
            java.lang.Integer r0 = r0.sortOrdering
            return r0
    }

    public final java.lang.Integer getSortSelection() {
            r0 = this;
            java.lang.Integer r0 = r0.sortSelection
            return r0
    }

    public final void parseArguments(android.os.Bundle r4) {
            r3 = this;
            r0 = 0
            if (r4 == 0) goto Le
            java.lang.String r1 = "mediaentity_container"
            java.lang.Class<com.apple.android.music.mediaapi.models.Playlist> r2 = com.apple.android.music.mediaapi.models.Playlist.class
            java.io.Serializable r4 = com.apple.android.music.utils.ExtensionsKt.l(r4, r1, r2)
            com.apple.android.music.mediaapi.models.Playlist r4 = (com.apple.android.music.mediaapi.models.Playlist) r4
            goto Lf
        Le:
            r4 = r0
        Lf:
            r3.container = r4
            if (r4 == 0) goto L18
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r4.getLibraryAttributes()
            goto L19
        L18:
            r4 = r0
        L19:
            boolean r1 = r4 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r1 == 0) goto L20
            r0 = r4
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r0
        L20:
            if (r0 == 0) goto L48
            int r4 = r0.getSortDescriptor()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.sortDescriptor = r4
            int r4 = r0.getSortOrder()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.sortOrdering = r4
            int[] r3 = r0.getAvailableSortDescriptors()
            if (r3 == 0) goto L48
            int r4 = r3.length
            r1 = 0
        L3e:
            if (r1 >= r4) goto L48
            r2 = r3[r1]
            r0.getCloudId()
            int r1 = r1 + 1
            goto L3e
        L48:
            return
    }

    public final void postEvent(int r1) {
            r0 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Integer> r0 = r0.eventsLiveData
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.postEvent(r1)
            return
    }

    public final void setContainer(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.container = r1
            return
    }

    public final void setSortDescriptor(java.lang.Integer r1) {
            r0 = this;
            r0.sortDescriptor = r1
            return
    }

    public final void setSortOrdering(java.lang.Integer r1) {
            r0 = this;
            r0.sortOrdering = r1
            return
    }

    public final void setSortSelection(java.lang.Integer r1) {
            r0 = this;
            r0.sortSelection = r1
            return
    }
}
