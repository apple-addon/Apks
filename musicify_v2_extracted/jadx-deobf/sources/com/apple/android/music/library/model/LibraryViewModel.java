package com.apple.android.music.library.model;

import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.playlist.events.C10512f;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class LibraryViewModel extends AbstractC9159b0 {
    private static final String TAG = "LibraryViewModel";
    private MutableLiveData<MediaApiResponse> editSessionPlaylistResponse;
    private MutableLiveData<LibraryState> libraryStateLiveData;
    private MutableLiveData<C10512f> playlistSessionEventMutableLiveData;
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

    public AbstractC9138H<MediaApiResponse> getPlaylistEditSessionItem() {
        return this.editSessionPlaylistResponse;
    }

    public MutableLiveData<C10512f> getPlaylistSessionEventMutableLiveData() {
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

    public void setPlaylistSessionEvent(C10512f c10512f) {
        if (c10512f == null) {
            this.playlistSessionEventMutableLiveData.setValue(new C10512f(C10512f.a.PROCESSING_COMPLETE));
        } else {
            this.playlistSessionEventMutableLiveData.setValue(c10512f);
        }
    }

    public void setPreviousLibraryStateObserved(LibraryState libraryState) {
        this.previousLibraryStateObserved = libraryState;
    }

    public void updatePlaylistEditSessionItem(MediaApiResponse mediaApiResponse) {
        this.editSessionPlaylistResponse.setValue(mediaApiResponse);
    }
}
