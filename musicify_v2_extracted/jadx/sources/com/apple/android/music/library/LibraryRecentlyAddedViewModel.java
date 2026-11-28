package com.apple.android.music.library;

import A6.g;
import Dh.e;
import F9.o;
import I3.G;
import J6.f;
import Kh.i;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragmentViewModel;
import com.apple.android.music.common.D0;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.utils.f1;
import com.google.android.exoplayer2.util.Log;
import java.util.Objects;
import p452w6.c;
import p522zh.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryRecentlyAddedViewModel extends BaseActivityFragmentViewModel {
    private static final String TAG = "LibraryRecentlyAddedViewModel";
    private com.apple.android.music.viewmodel.b activityLevelAttributesReaderWriterInterface;
    private Ah.b cloudEventDisposable;
    private LibraryViewModel libraryViewModel;
    private int playlistSessionId;
    private int playlistTrackCount;
    private LibraryState priorLibraryState;
    private boolean priorShowDownloaded;
    private p120f9.b recentlyAddedDS;
    private Ah.b recentlyAddedDisposable;
    private l recentsQueryResultToRelease;
    private boolean hasLoadedOnce = false;
    private boolean isLoadInProgress = false;
    private boolean fullReload = false;
    private int svQueryResultVersionNumber = 0;
    private int downloadsSvQueryResultVersionNumber = -1;
    private Ah.a compositeDisposable = new Ah.a();
    private MutableLiveData<Boolean> errorLayoutVisibleLiveData = new MutableLiveData<>();
    private MutableLiveData<Boolean> refreshLayoutRefreshingLiveData = new MutableLiveData<>();
    private MutableLiveData<b<p120f9.b>> payloadLiveData = new MutableLiveData<>();
    private MutableLiveData<String> errorTitleLiveData = new MutableLiveData<>();
    private MutableLiveData<String> errorDescriptionLiveData = new MutableLiveData<>();
    private p522zh.l backgroundWorkerThread = Wh.a.f25060a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements e<l> {
        public a() {
        }

        @Override // Dh.e
        public final void accept(l lVar) throws Throwable {
            l lVar2 = lVar;
            Objects.toString(lVar2);
            if (lVar2 != null) {
                lVar2.getItemCount();
            }
            LibraryRecentlyAddedViewModel libraryRecentlyAddedViewModel = LibraryRecentlyAddedViewModel.this;
            MutableLiveData mutableLiveData = libraryRecentlyAddedViewModel.refreshLayoutRefreshingLiveData;
            Boolean bool = Boolean.FALSE;
            mutableLiveData.postValue(bool);
            if (lVar2 == null) {
                libraryRecentlyAddedViewModel.isLoadInProgress = false;
                return;
            }
            lVar2.addObserver(new com.apple.android.music.medialibrary.a());
            libraryRecentlyAddedViewModel.loadData(lVar2);
            if (lVar2.getItemCount() > 0) {
                libraryRecentlyAddedViewModel.errorLayoutVisibleLiveData.postValue(bool);
                libraryRecentlyAddedViewModel.hasLoadedOnce = true;
                return;
            }
            libraryRecentlyAddedViewModel.errorLayoutVisibleLiveData.postValue(Boolean.TRUE);
            if (libraryRecentlyAddedViewModel.isDownloadedMusicMode()) {
                libraryRecentlyAddedViewModel.errorTitleLiveData.postValue(libraryRecentlyAddedViewModel.getString(R.string.empty_downloads_error_title));
                libraryRecentlyAddedViewModel.errorDescriptionLiveData.postValue(libraryRecentlyAddedViewModel.getString(R.string.empty_downloads_error_desc));
            } else {
                libraryRecentlyAddedViewModel.errorTitleLiveData.postValue(libraryRecentlyAddedViewModel.getContext().getString(R.string.empty_library_empty_title));
                libraryRecentlyAddedViewModel.errorDescriptionLiveData.postValue(libraryRecentlyAddedViewModel.getContext().getString(R.string.empty_library_empty_desc));
            }
            lVar2.release();
            libraryRecentlyAddedViewModel.isLoadInProgress = false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f43738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p120f9.b f43739b;

        public b() {
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context getContext() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.a();
    }

    private LibraryState getCurrentLibraryState() {
        return this.libraryViewModel.getCurrentLibraryState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDownloadedMusicMode() {
        return LibraryStateInterpretor.generateState(getCurrentLibraryState()).isDownloadMode();
    }

    private boolean isTablet() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return f1.j(AppleMusicApplication.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j lambda$onStart$0(Boolean bool) throws Throwable {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (!bool.booleanValue() || mediaLibraryD0 == null) {
            return i.f11080a;
        }
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37788r.i(this.backgroundWorkerThread);
    }

    private boolean shouldReload(boolean z10) {
        int i10;
        if (z10 != this.priorShowDownloaded || !this.hasLoadedOnce) {
            return true;
        }
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return false;
        }
        com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
        if (this.svQueryResultVersionNumber != ((int) aVar.q0())) {
            return true;
        }
        return (!z10 || (i10 = this.downloadsSvQueryResultVersionNumber) == -1 || i10 == ((int) aVar.a0())) ? false : true;
    }

    private void swipeRefreshLibraryUpdateCallback() {
        int i10;
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            loadData();
            return;
        }
        com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
        int iQ0 = (int) aVar.q0();
        int i11 = this.svQueryResultVersionNumber;
        if (i11 == 0 || i11 != iQ0) {
            loadData();
        } else if (!isDownloadedMusicMode() || (i10 = this.downloadsSvQueryResultVersionNumber) == -1 || i10 == ((int) aVar.a0())) {
            this.refreshLayoutRefreshingLiveData.postValue(Boolean.FALSE);
        } else {
            loadData();
        }
    }

    public void createView() {
        boolean zIsDownloadedMusicMode = isDownloadedMusicMode();
        if (shouldReload(zIsDownloadedMusicMode)) {
            loadData();
        }
        this.priorShowDownloaded = zIsDownloadedMusicMode;
    }

    public MutableLiveData<String> getErrorDescriptionLiveData() {
        return this.errorDescriptionLiveData;
    }

    public MutableLiveData<Boolean> getErrorLayoutVisibleLiveData() {
        return this.errorLayoutVisibleLiveData;
    }

    public MutableLiveData<String> getErrorTitleLiveData() {
        return this.errorTitleLiveData;
    }

    public MutableLiveData<b<p120f9.b>> getPayloadLiveData() {
        return this.payloadLiveData;
    }

    public f getPlaylistSession() {
        return (f) this.activityLevelAttributesReaderWriterInterface.getAttributeValue(32, f.class);
    }

    public int getPlaylistSessionId() {
        return this.playlistSessionId;
    }

    public int getPlaylistTrackCount() {
        return this.playlistTrackCount;
    }

    public LibraryState getPriorLibraryState() {
        return this.priorLibraryState;
    }

    public MutableLiveData<Boolean> getRefreshLayoutRefreshingLiveData() {
        return this.refreshLayoutRefreshingLiveData;
    }

    public Resources getResources() {
        return getContext().getResources();
    }

    public String getString(int i10, Object... objArr) {
        return getContext().getString(i10, objArr);
    }

    public void init(com.apple.android.music.viewmodel.b bVar, LibraryViewModel libraryViewModel) {
        this.activityLevelAttributesReaderWriterInterface = bVar;
        this.libraryViewModel = libraryViewModel;
    }

    public boolean isAddMusicToPlaylistMode() {
        return LibraryStateInterpretor.generateState(getCurrentLibraryState()).isAddMusicMode();
    }

    public void loadData() {
        if (isTablet() && getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            return;
        }
        Ah.b bVar = this.recentlyAddedDisposable;
        if (bVar != null && !bVar.e()) {
            this.recentlyAddedDisposable.dispose();
        }
        this.recentlyAddedDisposable = new LibraryQueryHelper(isDownloadedMusicMode()).getLibraryRecentlyAdded(getCurrentLibraryState()).i(p502yh.a.a()).j(new a(), o.e());
    }

    @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModel, androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        Ah.b bVar = this.recentlyAddedDisposable;
        if (bVar != null && !bVar.e()) {
            this.recentlyAddedDisposable.dispose();
        }
        l lVar = this.recentsQueryResultToRelease;
        if (lVar != null) {
            lVar.release();
        }
        Ah.a aVar = this.compositeDisposable;
        if (aVar != null) {
            aVar.d();
        }
        p120f9.b bVar2 = this.recentlyAddedDS;
        if (bVar2 != null) {
            bVar2.release();
            this.recentlyAddedDS = null;
        }
    }

    /* JADX INFO: renamed from: onCloudServiceUpdate, reason: merged with bridge method [inline-methods] */
    public void lambda$onStart$1(c cVar) {
        if (cVar == null) {
            return;
        }
        Objects.toString(cVar.f80338a);
        if (cVar.f80338a.equals(c.a.REVISION_NUMBER_UPDATE)) {
            loadData();
        }
    }

    public void onDownloadedLibraryStateChanged() {
        this.fullReload = true;
    }

    public void onRefresh() {
        this.refreshLayoutRefreshingLiveData.postValue(Boolean.TRUE);
        swipeRefreshLibraryUpdateCallback();
    }

    public void onStart() {
        Ah.b bVar = this.cloudEventDisposable;
        if (bVar == null || bVar.e()) {
            Hh.i iVarJ = com.apple.android.medialibrary.library.a.f37767F.g(new g(this, 6), Log.LOG_LEVEL_OFF).j(new G(this, 5), new D0().a());
            this.cloudEventDisposable = iVarJ;
            this.compositeDisposable.c(iVarJ);
        }
    }

    public void parseArguments(Bundle bundle) {
        this.playlistSessionId = bundle.getInt("intent_key_playlist_edit_ongoing", -1);
        this.playlistTrackCount = bundle.getInt("intent_key_playlist_track_count", 0);
    }

    public void setPriorLibraryState(LibraryState libraryState) {
        this.priorLibraryState = libraryState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getString(int i10) {
        return getContext().getString(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadData(l lVar) {
        this.svQueryResultVersionNumber = lVar.l();
        this.downloadsSvQueryResultVersionNumber = lVar.k();
        boolean z10 = this.recentlyAddedDS == null ? false : !this.fullReload;
        p120f9.b bVar = new p120f9.b(getContext(), lVar, (String) null, 0);
        this.recentlyAddedDS = bVar;
        MutableLiveData<b<p120f9.b>> mutableLiveData = this.payloadLiveData;
        b<p120f9.b> bVar2 = new b<>();
        bVar2.f43738a = z10;
        bVar2.f43739b = bVar;
        mutableLiveData.postValue(bVar2);
        this.fullReload = false;
        this.isLoadInProgress = false;
    }
}
