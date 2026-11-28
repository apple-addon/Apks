package com.apple.android.music.library.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public class LibraryViewModel extends androidx.lifecycle.b0 {
    private static final java.lang.String TAG = "LibraryViewModel";
    private androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> editSessionPlaylistResponse;
    private androidx.lifecycle.MutableLiveData<com.apple.android.music.library.model.LibraryState> libraryStateLiveData;
    private androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> playlistSessionEventMutableLiveData;
    private com.apple.android.music.library.model.LibraryState previousLibraryStateObserved;

    public LibraryViewModel() {
            r2 = this;
            r2.<init>()
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r2.libraryStateLiveData = r0
            com.apple.android.music.library.model.LibraryState r1 = com.apple.android.music.library.model.LibraryState.NORMAL
            r2.previousLibraryStateObserved = r1
            r0.setValue(r1)
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r2.playlistSessionEventMutableLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            r2.editSessionPlaylistResponse = r0
            return
    }

    public androidx.lifecycle.MutableLiveData<com.apple.android.music.library.model.LibraryState> getLibraryStateLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.library.model.LibraryState> r0 = r0.libraryStateLiveData
            return r0
    }

    public androidx.lifecycle.H<com.apple.android.music.mediaapi.repository.MediaApiResponse> getPlaylistEditSessionItem() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> r0 = r0.editSessionPlaylistResponse
            return r0
    }

    public androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> getPlaylistSessionEventMutableLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> r0 = r0.playlistSessionEventMutableLiveData
            return r0
    }

    public com.apple.android.music.library.model.LibraryState getPreviousLibraryStateObserved() {
            r0 = this;
            com.apple.android.music.library.model.LibraryState r0 = r0.previousLibraryStateObserved
            return r0
    }

    public void setLibraryStateLiveData(com.apple.android.music.library.model.LibraryState r2) {
            r1 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.library.model.LibraryState> r0 = r1.libraryStateLiveData
            java.lang.Object r0 = r0.getValue()
            if (r0 == r2) goto L22
            androidx.lifecycle.MutableLiveData<com.apple.android.music.library.model.LibraryState> r0 = r1.libraryStateLiveData
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.library.model.LibraryState r0 = (com.apple.android.music.library.model.LibraryState) r0
            r1.setPreviousLibraryStateObserved(r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.library.model.LibraryState> r0 = r1.libraryStateLiveData
            r0.setValue(r2)
            com.apple.android.music.library.model.LibraryState r1 = r1.getPreviousLibraryStateObserved()
            java.util.Objects.toString(r1)
            java.util.Objects.toString(r2)
        L22:
            return
    }

    public void setPlaylistSessionEvent(com.apple.android.medialibrary.playlist.events.f r2) {
            r1 = this;
            if (r2 != 0) goto Lf
            androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> r1 = r1.playlistSessionEventMutableLiveData
            com.apple.android.medialibrary.playlist.events.f r2 = new com.apple.android.medialibrary.playlist.events.f
            com.apple.android.medialibrary.playlist.events.f$a r0 = com.apple.android.medialibrary.playlist.events.f.a.PROCESSING_COMPLETE
            r2.<init>(r0)
            r1.setValue(r2)
            return
        Lf:
            androidx.lifecycle.MutableLiveData<com.apple.android.medialibrary.playlist.events.f> r1 = r1.playlistSessionEventMutableLiveData
            r1.setValue(r2)
            return
    }

    public void setPreviousLibraryStateObserved(com.apple.android.music.library.model.LibraryState r1) {
            r0 = this;
            r0.previousLibraryStateObserved = r1
            return
    }

    public void updatePlaylistEditSessionItem(com.apple.android.music.mediaapi.repository.MediaApiResponse r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.mediaapi.repository.MediaApiResponse> r0 = r0.editSessionPlaylistResponse
            r0.setValue(r1)
            return
    }
}
