package com.apple.android.music.library.model;

import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.b0;
import com.apple.android.medialibrary.playlist.events.f;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class LibraryViewModel extends b0 {
    private static final String TAG = "LibraryViewModel";
    private MutableLiveData<MediaApiResponse> editSessionPlaylistResponse;
    private MutableLiveData<LibraryState> libraryStateLiveData;
    private MutableLiveData<f> playlistSessionEventMutableLiveData;
    private LibraryState previousLibraryStateObserved;

    public LibraryViewModel() {
        MutableLiveData<LibraryState> mutableLiveData = new MutableLiveData<>();
        this.libraryStateLiveData = mutableLiveData;
        LibraryState libraryState = LibraryState.NORMAL;
        this.previousLibraryStateObserved = libraryState;
        mutableLiveData.setValue(libraryState);
        this.playlistSessionEventMutableLiveData = new MutableLiveData<>();
        this.editSessionPlaylistResponse = new MutableLiveData<>();
    }

    public MutableLiveData<LibraryState> getLibraryStateLiveData() {
        return this.libraryStateLiveData;
    }

    public H<MediaApiResponse> getPlaylistEditSessionItem() {
        return this.editSessionPlaylistResponse;
    }

    public MutableLiveData<f> getPlaylistSessionEventMutableLiveData() {
        return this.playlistSessionEventMutableLiveData;
    }

    public LibraryState getPreviousLibraryStateObserved() {
        return this.previousLibraryStateObserved;
    }

    public void setLibraryStateLiveData(LibraryState libraryState) {
        if (this.libraryStateLiveData.getValue() != libraryState) {
            setPreviousLibraryStateObserved(this.libraryStateLiveData.getValue());
            this.libraryStateLiveData.setValue(libraryState);
            Objects.toString(getPreviousLibraryStateObserved());
            Objects.toString(libraryState);
        }
    }

    public void setPlaylistSessionEvent(f fVar) {
        if (fVar == null) {
            this.playlistSessionEventMutableLiveData.setValue(new f(f.a.PROCESSING_COMPLETE));
        } else {
            this.playlistSessionEventMutableLiveData.setValue(fVar);
        }
    }

    public void setPreviousLibraryStateObserved(LibraryState libraryState) {
        this.previousLibraryStateObserved = libraryState;
    }

    public void updatePlaylistEditSessionItem(MediaApiResponse mediaApiResponse) {
        this.editSessionPlaylistResponse.setValue(mediaApiResponse);
    }
}
