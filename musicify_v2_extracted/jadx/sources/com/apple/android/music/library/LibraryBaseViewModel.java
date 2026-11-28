package com.apple.android.music.library;

import G8.l;
import G8.p;
import G8.r;
import J3.C1365w;
import J4.N0;
import J4.P0;
import J4.Z;
import Kh.e;
import Kh.o;
import Mh.j;
import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.b0;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.medialibrary.results.h;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.U0;
import com.apple.android.music.V0;
import com.apple.android.music.W0;
import com.apple.android.music.X0;
import com.apple.android.music.common.D0;
import com.apple.android.music.events.ConnectedToNetworkEvent;
import com.apple.android.music.library.fragments.LibraryFragment;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.util.Objects;
import p202ja.C5107c;
import p202ja.J;
import p202ja.Y;
import p522zh.k;
import p522zh.m;
import p522zh.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class LibraryBaseViewModel extends b0 {
    private static final String TAG = "LibraryBaseViewModel";
    protected com.apple.android.music.viewmodel.b activityLevelAttributesReaderWriterInterface;
    private String determinateLoaderText;
    private String finishingUpLoaderText;
    private String initialLoaderText;
    private UpdateLibraryEvent latestUpdateEvent;
    protected com.apple.android.music.viewmodel.c notifyActivityOfChanges;
    protected com.apple.android.music.viewmodel.b parentFragmentAttributesReaderWriterInterface;
    private MutableLiveData<Boolean> showErrorLiveData;
    private SingleLiveEventObservable updateToolBarView;
    protected boolean isRefreshingLibrary = false;
    private boolean defaultOfflineBannerVisibility = false;
    private Ah.a compositeDisposable = new Ah.a();
    private boolean isReinitializeLibraryPending = false;
    protected MutableLiveData<Boolean> libraryProgressLoaderVisibileLiveData = new MutableLiveData<>();
    protected MutableLiveData<Boolean> libraryProgressLoaderisIndeterminateLiveData = new MutableLiveData<>();
    protected MutableLiveData<Integer> libraryProgressLiveData = new MutableLiveData<>();
    protected MutableLiveData<String> libraryProgressTextLiveData = new MutableLiveData<>();
    private MutableLiveData<Boolean> buttonVisibleLiveData = new MutableLiveData<>();
    private MutableLiveData<String> errorTitleTextLiveData = new MutableLiveData<>();
    private MutableLiveData<Boolean> errorTitleVisibleLiveData = new MutableLiveData<>();
    private MutableLiveData<String> errorDescriptionTextLiveData = new MutableLiveData<>();
    private MutableLiveData<Integer> mediaLibraryInitializeTypeLiveData = new MutableLiveData<>();
    private MutableLiveData<String> buttonTextLiveData = new MutableLiveData<>();
    protected MutableLiveData<Boolean> offlineBannerVisible = new MutableLiveData<>();

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f43666b;

        static {
            int[] iArr = new int[MediaLibrary.MediaLibraryState.values().length];
            f43666b = iArr;
            try {
                iArr[MediaLibrary.MediaLibraryState.VALIDATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43666b[MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43666b[MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f43666b[MediaLibrary.MediaLibraryState.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[SVMediaError.a.values().length];
            f43665a = iArr2;
            try {
                iArr2[SVMediaError.a.CloudServiceServerError.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public LibraryBaseViewModel() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.showErrorLiveData = mutableLiveData;
        mutableLiveData.setValue(Boolean.FALSE);
        this.updateToolBarView = new SingleLiveEventObservable();
    }

    private void displayLibraryUpdateErrorInBanner() {
        refreshLoadingStatusBanner(new UpdateLibraryEvent(50));
    }

    private void displayNoInternetMessageInBanner() {
        refreshLoadingStatusBanner(new UpdateLibraryEvent(-1));
    }

    private String getErrorMessageDueToUpdateLibrary() {
        if (this.latestUpdateEvent != null) {
            p080dc.c.d("LF_LoadingErr", "Error: " + this.latestUpdateEvent.f37761a, true);
            int i10 = this.latestUpdateEvent.f37761a;
            if (i10 == 2) {
                return getString(R.string.library_error_fresh_cloud_sync_title);
            }
            if (i10 == 3) {
                return getString(R.string.library_error_cloud_sync_title);
            }
            if (i10 == 50) {
                return getErrorTitleByCloudErrorCode();
            }
            if (i10 == 51) {
                return getString(R.string.library_error_dialog_confirmation);
            }
            switch (i10) {
                case 10:
                    return getString(R.string.library_error_download_tracks_title);
                case 11:
                    return getString(R.string.library_error_download_playlists_title);
                case 12:
                    return getString(R.string.library_error_download_subscribed_playlists_title);
                default:
                    switch (i10) {
                        case 20:
                            return getString(R.string.library_error_import_tracks_title);
                        case 21:
                            return getString(R.string.library_error_import_playlists_title);
                        case 22:
                            return getString(R.string.library_error_import_subscribed_playlist_tracks_title);
                        case 23:
                            return getString(R.string.library_error_import_subscribed_playlist_title);
                    }
            }
        }
        return getErrorTitleByCloudErrorCode();
    }

    private String getErrorTitleByCloudErrorCode() {
        if (com.apple.android.medialibrary.library.a.d0() == null || ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).f37782k == null) {
            return getString(R.string.library_error_dialog_confirmation);
        }
        SVMediaError sVMediaError = ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).f37782k;
        Objects.toString(sVMediaError.code());
        if (c.f43665a[sVMediaError.code().ordinal()] != 1) {
            return isInitialImport() ? getString(R.string.library_error_description_check_internet_connectivy) : getString(R.string.library_error_dialog_confirmation);
        }
        return getString(R.string.library_error_fresh_cloud_sync_title);
    }

    private String getErrorTitleDueToInitialLoad(h hVar) {
        if (hVar == null) {
            return "";
        }
        h.a aVar = hVar.f37822a;
        Objects.toString(aVar);
        isInitialImport();
        if (isInitialImport()) {
            return getString(R.string.library_error_title_error_loading_library);
        }
        if (aVar == h.a.InitialLoadItemsFailed) {
            return getString(R.string.generic_error_message);
        }
        return aVar == h.a.ValidationFailed ? getString(R.string.generic_error_message) : "";
    }

    private k<MediaLibrary.MediaLibraryState> getLibraryStateObserver() {
        return new a();
    }

    private m<SVMediaError> getRefreshInstanceSingle() {
        Objects.toString(com.apple.android.medialibrary.library.a.d0());
        if (com.apple.android.medialibrary.library.a.d0() == null) {
            return new j(new com.apple.android.music.library.a(this, 0)).l(Wh.a.f25062c).f(new H6.c());
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return com.apple.android.medialibrary.library.a.Y(AppleMusicApplication.a.a()).i(Wh.a.f25062c).f(new N0(this, 8));
    }

    private m<SVMediaError> getReinitializeInstanceSingle() {
        String str = TAG;
        Objects.toString(com.apple.android.medialibrary.library.a.d0());
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return m.e(new Throwable(A.c.d(str, " : getReinitializeInstanceSingle: MediaLibrary is null")));
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).c0(AppleMusicApplication.a.a());
    }

    private Sh.a getUpdateLibraryObserver() {
        b bVar = new b();
        this.compositeDisposable.c(bVar);
        return bVar;
    }

    private void hideLibraryUpdateBanner() {
        refreshLoadingStatusBanner(new UpdateLibraryEvent(31));
    }

    private boolean isInitialImport() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        return (mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).q0() : -1L) <= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$getRefreshInstanceSingle$4() throws Exception {
        createInstance();
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q lambda$getRefreshInstanceSingle$5(Boolean bool) throws Throwable {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return m.e(new IllegalStateException("Failed to create MediaLibrary instance"));
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).c0(AppleMusicApplication.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public q lambda$getRefreshInstanceSingle$6(SVMediaError sVMediaError) throws Throwable {
        createInstance();
        Objects.toString(sVMediaError.code());
        J.h();
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return m.e(new IllegalStateException("Failed to create MediaLibrary instance"));
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return ((com.apple.android.medialibrary.library.a) mediaLibraryD0).c0(AppleMusicApplication.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Boolean lambda$observeForLibraryUpdateEvents$0(Boolean bool) throws Throwable {
        if (!bool.booleanValue()) {
            return Boolean.FALSE;
        }
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        new e(((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37787q.i(p502yh.a.a()), new D0().a()).d(getUpdateLibraryObserver());
        new e(((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37786p.i(p502yh.a.a()), new D0().a()).d(getLibraryStateObserver());
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reinitializeLibrary$7(SVMediaError sVMediaError) throws Throwable {
        hideProgressBars();
        if (sVMediaError.code() != SVMediaError.a.NoError) {
            p080dc.c.d("LVM_ReInit", sVMediaError.code().name(), false);
            Objects.toString(sVMediaError.code());
            if (com.apple.android.medialibrary.library.a.d0() == null || ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).E()) {
                return;
            }
            showErrorView(sVMediaError.code());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reinitializeLibrary$8(Throwable th2) throws Throwable {
        hideProgressBars();
        p080dc.c.d("LVM_ReInit", "Error: ", false);
        if (canLoadContent()) {
            displayLibraryUpdateErrorInBanner();
        } else {
            displayNoInternetMessageInBanner();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetAndInitializeLibrary$2(SVMediaError sVMediaError) throws Throwable {
        if (sVMediaError.code() != SVMediaError.a.NoError) {
            Objects.toString(sVMediaError.code());
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(sVMediaError.code().name());
            sb2.append("/ ");
            sb2.append(mediaLibraryD0 != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).E());
            p080dc.c.d("LVM_Reset", sb2.toString(), true);
            if (mediaLibraryD0 == null || ((com.apple.android.medialibrary.library.a) mediaLibraryD0).E()) {
                return;
            }
            initErrorLayout();
            showErrorView(sVMediaError.code());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetAndInitializeLibrary$3(Throwable th2) throws Throwable {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        boolean z10 = mediaLibraryD0 != null && ((com.apple.android.medialibrary.library.a) mediaLibraryD0).E();
        p080dc.c.d("LVM_Reset", "Error.." + z10, true);
        if (z10) {
            displayLibraryUpdateErrorInBanner();
        } else {
            showErrorView(SVMediaError.a.Unknown);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateLibrary$10(Throwable th2) throws Throwable {
        this.isRefreshingLibrary = false;
        hideRefreshAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateLibrary$9(SVMediaError sVMediaError) throws Throwable {
        p080dc.c.d("BaseVM", "updateLibrary :" + sVMediaError.code().name(), true);
        this.isRefreshingLibrary = false;
        hideRefreshAnimation();
    }

    private void setDisplayOfflineBanner(boolean z10) {
        this.offlineBannerVisible.postValue(Boolean.valueOf(z10));
    }

    private void showLibraryLoadingError() {
        String loadingErrorTitle;
        if (A.b.g()) {
            Qb.a.f15781a.getClass();
            if (!Qb.a.j() || com.apple.android.medialibrary.library.a.d0() == null || ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).f37779h != MediaLibrary.MediaLibraryState.ERROR || (loadingErrorTitle = getLoadingErrorTitle()) == null || loadingErrorTitle.isEmpty()) {
                return;
            }
            initErrorLayout();
            setDisplayOfflineBanner(false);
            this.errorTitleTextLiveData.postValue(loadingErrorTitle);
            this.buttonTextLiveData.postValue(getString(R.string.library_not_initialized_button));
            this.buttonVisibleLiveData.postValue(Boolean.TRUE);
            this.mediaLibraryInitializeTypeLiveData.postValue(0);
        }
    }

    private void updateToolBarView() {
        this.updateToolBarView.postValue(Boolean.TRUE);
    }

    public boolean canLoadContent() {
        p262mb.a aVarF = p262mb.a.f();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return ((p262mb.b) aVarF).h(AppleMusicApplication.a.a());
    }

    public void createInstance() {
        try {
            if (C5107c.g()) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                com.apple.android.medialibrary.library.a.Z(AppleMusicApplication.a.a(), new com.apple.android.music.download.b(), J.h(), AppleMusicApplication.a.b(), Y.o(), AppleMusicApplication.a.c().f37877L, new X0(), new V0(), new U0(), new W0(), AppleMusicApplication.a.d());
            } else {
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                Context contextA = AppleMusicApplication.a.a();
                com.apple.android.music.download.b bVar = new com.apple.android.music.download.b();
                boolean zH = J.h();
                boolean zO = Y.o();
                AppleMusicApplication.d dVar = AppleMusicApplication.a.c().f37877L;
                X0 x10 = new X0();
                V0 v9 = new V0();
                U0 u9 = new U0();
                W0 w10 = new W0();
                PlaylistDialogJNIConnectorKotlin playlistDialogJNIConnectorKotlinD = AppleMusicApplication.a.d();
                com.apple.android.medialibrary.library.a aVar = com.apple.android.medialibrary.library.a.f37766E;
                synchronized (com.apple.android.medialibrary.library.a.class) {
                    com.apple.android.medialibrary.library.a.Z(contextA, bVar, zH, null, zO, dVar, x10, v9, u9, w10, playlistDialogJNIConnectorKotlinD);
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        removeEmptyState();
        this.libraryProgressLoaderVisibileLiveData.postValue(Boolean.TRUE);
    }

    public MutableLiveData<String> getButtonTextLiveData() {
        return this.buttonTextLiveData;
    }

    public MutableLiveData<Boolean> getButtonVisibleLiveData() {
        return this.buttonVisibleLiveData;
    }

    public Context getContext() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.a();
    }

    public String getDeterminateLoaderText() {
        return this.determinateLoaderText;
    }

    public MutableLiveData<String> getErrorDescriptionTextLiveData() {
        return this.errorDescriptionTextLiveData;
    }

    public MutableLiveData<String> getErrorTitleTextLiveData() {
        return this.errorTitleTextLiveData;
    }

    public MutableLiveData<Boolean> getErrorTitleVisibleLiveData() {
        return this.errorTitleVisibleLiveData;
    }

    public String getFinishingUpLoaderText() {
        return this.finishingUpLoaderText;
    }

    public String getInitialLoaderText() {
        return this.initialLoaderText;
    }

    public UpdateLibraryEvent getLatestUpdateEvent() {
        return this.latestUpdateEvent;
    }

    public int getLayoutId() {
        return R.layout.library_main;
    }

    public MutableLiveData<Integer> getLibraryProgressLiveData() {
        return this.libraryProgressLiveData;
    }

    public MutableLiveData<Boolean> getLibraryProgressLoaderVisibileLiveData() {
        return this.libraryProgressLoaderVisibileLiveData;
    }

    public MutableLiveData<Boolean> getLibraryProgressLoaderisIndeterminateLiveData() {
        return this.libraryProgressLoaderisIndeterminateLiveData;
    }

    public MutableLiveData<String> getLibraryProgressTextLiveData() {
        return this.libraryProgressTextLiveData;
    }

    public String getLoadingErrorTitle() {
        Objects.toString(com.apple.android.medialibrary.library.a.d0());
        isInitialImport();
        if (com.apple.android.medialibrary.library.a.d0() != null) {
            return isInitialImport() ? getErrorTitleDueToInitialLoad(((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).f37792v) : getErrorMessageDueToUpdateLibrary();
        }
        return getString(R.string.library_error_cloud_sync_title);
    }

    public MutableLiveData<Integer> getMediaLibraryInitializeTypeLiveData() {
        return this.mediaLibraryInitializeTypeLiveData;
    }

    public MutableLiveData<Boolean> getOfflineBannerVisible() {
        return this.offlineBannerVisible;
    }

    public Resources getResources() {
        return getContext().getResources();
    }

    public MutableLiveData<Boolean> getShowErrorLiveData() {
        return this.showErrorLiveData;
    }

    public String getStatusTextToDisplay(MediaLibrary.MediaLibraryState mediaLibraryState) {
        int i10 = c.f43666b[mediaLibraryState.ordinal()];
        if (i10 == 1) {
            return getString(R.string.library_loading_validation_message);
        }
        if (i10 == 2 || i10 == 3) {
            return getString(R.string.library_loading_songs);
        }
        if (i10 == 4) {
            showLibraryLoadingError();
        }
        return getString(R.string.library_loading_validation_message);
    }

    public String getString(int i10, Object... objArr) {
        return getContext().getString(i10, objArr);
    }

    public SingleLiveEventObservable getUpdateToolBarView() {
        return this.updateToolBarView;
    }

    public void hideProgressBars() {
        this.libraryProgressLoaderVisibileLiveData.postValue(Boolean.FALSE);
    }

    public void init(com.apple.android.music.viewmodel.b bVar, com.apple.android.music.viewmodel.c cVar, com.apple.android.music.viewmodel.b bVar2) {
        this.activityLevelAttributesReaderWriterInterface = bVar;
        this.notifyActivityOfChanges = cVar;
        this.parentFragmentAttributesReaderWriterInterface = bVar2;
    }

    public void initErrorLayout() {
        hideProgressBars();
        this.showErrorLiveData.postValue(Boolean.TRUE);
    }

    public abstract void initializePage();

    public void observeForLibraryUpdateEvents() {
        Xh.c cVar = com.apple.android.medialibrary.library.a.f37767F;
        Ea.m mVar = new Ea.m(this, 5);
        cVar.getClass();
        this.compositeDisposable.c(new o(cVar, mVar).j(new C1365w(4), new D0().a()));
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        this.parentFragmentAttributesReaderWriterInterface = null;
        this.activityLevelAttributesReaderWriterInterface = null;
        this.notifyActivityOfChanges = null;
    }

    public void onEventMainThread(LibraryFragment.ReinitializeLibraryUpdateEvent reinitializeLibraryUpdateEvent) {
        p080dc.c.d("LF_ReInitEvent", "RecoverFromError: ", false);
        recoverLibraryFromStateError();
    }

    public void onMediaLibraryStateUpdate(MediaLibrary.MediaLibraryState mediaLibraryState) {
        Objects.toString(mediaLibraryState);
        if (!isInitialImport(mediaLibraryState) || mediaLibraryState == MediaLibrary.MediaLibraryState.ERROR) {
            hideProgressBars();
        } else {
            updateMainLoader(true, getStatusTextToDisplay(mediaLibraryState), 0);
        }
    }

    public void onStart() {
        observeForLibraryUpdateEvents();
    }

    public void onStop() {
        this.latestUpdateEvent = null;
        this.determinateLoaderText = null;
        this.finishingUpLoaderText = null;
        this.initialLoaderText = null;
        this.compositeDisposable.d();
    }

    public void onUpdateLibraryEvent(UpdateLibraryEvent updateLibraryEvent) {
        int i10 = updateLibraryEvent.f37761a;
        if (i10 == 0) {
            return;
        }
        if (i10 != 50) {
            this.latestUpdateEvent = updateLibraryEvent;
        }
        MediaLibrary.MediaLibraryState mediaLibraryState = ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).f37779h;
        Objects.toString(mediaLibraryState);
        isInitialImport(mediaLibraryState);
        boolean zIsInitialImport = isInitialImport(mediaLibraryState);
        int i11 = updateLibraryEvent.f37761a;
        if (zIsInitialImport) {
            if (i11 != 50) {
                switch (i11) {
                    case 61:
                        showContent();
                        break;
                }
            } else if (((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).E()) {
                removeEmptyState();
                return;
            }
            if (mediaLibraryState == MediaLibrary.MediaLibraryState.ERROR) {
                showLibraryLoadingError();
                return;
            } else {
                updateMainLoaderWithEvent(updateLibraryEvent);
                return;
            }
        }
        if (i11 == 30) {
            showContent();
            updateToolBarView();
            return;
        }
        if (i11 == 31) {
            showContent();
        } else if (i11 != 50 && i11 != 51) {
            if (i11 == 60) {
                showContent();
                updateToolBarView();
                return;
            } else {
                if (i11 != 61) {
                    return;
                }
                updateToolBarView();
                return;
            }
        }
        hideProgressBars();
    }

    public void populateErrorView(SVMediaError.a aVar, boolean z10, boolean z11, boolean z12) {
        Objects.toString(aVar);
        setDisplayOfflineBanner(false);
        if (z11) {
            if (z10) {
                setDisplayOfflineBanner(true);
                this.errorTitleTextLiveData.postValue(getString(R.string.empty_downloads_error_title));
                this.errorDescriptionTextLiveData.postValue(getString(R.string.empty_downloads_error_desc));
            } else {
                this.errorTitleTextLiveData.postValue(getString(R.string.empty_library_empty_title));
                this.errorDescriptionTextLiveData.postValue(getString(R.string.empty_downloads_error_desc));
            }
            this.buttonVisibleLiveData.postValue(Boolean.FALSE);
            return;
        }
        if (aVar == SVMediaError.a.DeviceOutOfMemory || aVar == SVMediaError.a.ImportFileError) {
            this.errorTitleVisibleLiveData.postValue(Boolean.FALSE);
            this.errorDescriptionTextLiveData.postValue(getString(R.string.library_out_of_storage_message).concat(" ").concat(getString(R.string.download_out_of_storage_message_device)));
            this.buttonTextLiveData.postValue(getString(R.string.library_not_initialized_button));
            this.buttonVisibleLiveData.postValue(Boolean.TRUE);
            this.mediaLibraryInitializeTypeLiveData.postValue(0);
            return;
        }
        if ((com.apple.android.medialibrary.library.a.d0() == null || aVar == SVMediaError.a.CloudServiceSessionNotInitialized || aVar == SVMediaError.a.Unknown) && !z10) {
            this.errorTitleVisibleLiveData.postValue(Boolean.FALSE);
            if (isInitialImport()) {
                this.errorDescriptionTextLiveData.postValue(getString(R.string.library_error_description_check_internet_connectivy));
            } else {
                this.errorDescriptionTextLiveData.postValue(getString(R.string.library_not_initialized_desc));
            }
            this.buttonTextLiveData.postValue(getString(R.string.library_not_loaded_button));
            this.buttonVisibleLiveData.postValue(Boolean.TRUE);
            this.mediaLibraryInitializeTypeLiveData.postValue(0);
            return;
        }
        if (z10) {
            if (canLoadContent()) {
                this.errorTitleTextLiveData.postValue(getString(R.string.empty_downloads_error_title));
                this.errorDescriptionTextLiveData.postValue(getString(R.string.empty_downloads_error_desc));
            } else {
                this.errorTitleTextLiveData.postValue(getString(R.string.library_error_title_no_connection));
                this.errorDescriptionTextLiveData.postValue(getString(R.string.library_error_description_no_connection));
            }
            this.buttonVisibleLiveData.postValue(Boolean.FALSE);
            return;
        }
        if (aVar == SVMediaError.a.CloudServiceSagaAddComputerError) {
            this.errorTitleVisibleLiveData.postValue(Boolean.TRUE);
            Objects.toString(((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).f37779h);
            this.errorTitleTextLiveData.postValue(getString(R.string.device_locked_title));
            this.errorDescriptionTextLiveData.postValue(getString(R.string.device_locked_desc));
            this.buttonVisibleLiveData.postValue(Boolean.FALSE);
            return;
        }
        this.errorTitleVisibleLiveData.postValue(Boolean.FALSE);
        this.errorDescriptionTextLiveData.postValue(getString(R.string.library_not_initialized_desc) + " " + getString(R.string.subscription_drm_error_body, Integer.valueOf(aVar.a())));
        this.buttonTextLiveData.postValue(getString(R.string.library_not_loaded_button));
        this.buttonVisibleLiveData.postValue(Boolean.TRUE);
        this.mediaLibraryInitializeTypeLiveData.postValue(Integer.valueOf(z12 ? 1 : 0));
    }

    public void recoverLibraryFromStateError() {
        if (com.apple.android.medialibrary.library.a.d0() != null) {
            p080dc.c.d("LVM", "recoverLibraryFromStateError/ " + ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).E(), true);
        } else {
            p080dc.c.d("LVM", "recoverLibraryFromStateError/ MediaLibrary instance is still NULL", true);
        }
        if (!canLoadContent()) {
            this.isReinitializeLibraryPending = true;
            if (!F9.o.t()) {
                showErrorView(true);
            }
            displayNoInternetMessageInBanner();
            return;
        }
        if (com.apple.android.medialibrary.library.a.d0() == null) {
            updateLibrary();
            return;
        }
        if (com.apple.android.medialibrary.library.a.d0() != null && ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).q0() > 0) {
            updateLibrary();
            return;
        }
        MediaLibrary.MediaLibraryState mediaLibraryState = ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).f37779h;
        h hVar = ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).f37792v;
        if (mediaLibraryState != MediaLibrary.MediaLibraryState.ERROR || hVar == null) {
            updateLibrary();
            return;
        }
        if (((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).E()) {
            reinitializeLibrary();
            return;
        }
        if (hVar.f37822a == h.a.InitialLoadItemsFailed) {
            resetAndInitializeLibrary();
        } else {
            updateLibrary();
        }
    }

    public void reinitializeLibrary() {
        removeEmptyState();
        this.libraryProgressLoaderVisibileLiveData.postValue(Boolean.TRUE);
        Mh.m mVarI = getReinitializeInstanceSingle().i(p502yh.a.a());
        Z z10 = new Z(this, 5);
        D0 d10 = new D0();
        d10.f40435a = new p(this, 6);
        mVarI.j(z10, d10.a());
    }

    public void removeEmptyState() {
        this.showErrorLiveData.postValue(Boolean.FALSE);
    }

    public void resetAndInitializeLibrary() {
        Mh.m mVarI = getRefreshInstanceSingle().i(p502yh.a.a());
        l lVar = new l(this, 4);
        D0 d10 = new D0();
        d10.f40435a = new J4.Y(this, 8);
        mVarI.j(lVar, d10.a());
    }

    public void restoreDisplayOfflineBanner() {
        setDisplayOfflineBanner(this.defaultOfflineBannerVisibility);
    }

    public void setDefaultOfflineBannerVisibility(boolean z10) {
        this.defaultOfflineBannerVisibility = z10;
    }

    public void showContent() {
        String string;
        com.apple.android.medialibrary.library.a aVar;
        MediaLibrary.MediaLibraryState mediaLibraryState;
        SVMediaError sVMediaError;
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || (mediaLibraryState = (aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0).f37779h) == MediaLibrary.MediaLibraryState.IDLE) {
            showErrorView(SVMediaError.a.CloudServiceSessionNotInitialized);
            string = "CloudServiceSessionNotInitialized";
        } else {
            string = "InitPage ";
            if (mediaLibraryState != MediaLibrary.MediaLibraryState.ERROR || aVar.E() || (sVMediaError = aVar.f37782k) == null) {
                Objects.toString(aVar.f37779h);
                initializePage();
            } else {
                SVMediaError.a aVarCode = sVMediaError.code();
                SVMediaError.a aVar2 = SVMediaError.a.CloudServiceSagaAddComputerError;
                if (aVarCode == aVar2) {
                    showErrorView(aVar2);
                } else {
                    SVMediaError.a aVarCode2 = sVMediaError.code();
                    SVMediaError.a aVar3 = SVMediaError.a.DeviceOutOfMemory;
                    if (aVarCode2 == aVar3) {
                        showErrorView(aVar3);
                    } else {
                        showErrorView(false);
                    }
                }
                string = sVMediaError.code().toString();
            }
        }
        p080dc.c.d("LF_SC", string, false);
    }

    public void showEmptyState(boolean z10) {
        showErrorView(z10, null, true, false);
    }

    public void showErrorView(SVMediaError.a aVar) {
        Objects.toString(aVar);
        showErrorView(false, aVar, false, false);
    }

    public void showExpiredTokenErrorView() {
        showErrorView(false, SVMediaError.a.NoError, false, true);
    }

    public void updateLibrary() {
        hideLibraryUpdateBanner();
        this.isRefreshingLibrary = true;
        showRefreshAnimation();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.c().l(MediaLibrary.g.UserInitiatedPoll, new P0(this, 2), new r(this, 6));
    }

    public void updateMainLoader(boolean z10, String str, int i10) {
        this.libraryProgressLoaderisIndeterminateLiveData.postValue(Boolean.valueOf(z10));
        this.libraryProgressLoaderVisibileLiveData.postValue(Boolean.TRUE);
        this.libraryProgressLiveData.postValue(Integer.valueOf(i10));
        this.libraryProgressTextLiveData.postValue(str);
    }

    public void updateMainLoaderWithEvent(UpdateLibraryEvent updateLibraryEvent) {
        if (updateLibraryEvent != null) {
            int i10 = updateLibraryEvent.f37761a;
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                if (this.initialLoaderText == null) {
                    this.initialLoaderText = getString(R.string.library_loading_validation_message);
                }
                updateMainLoader(true, this.initialLoaderText, 0);
                return;
            }
            if (i10 != 12) {
                if (i10 != 19) {
                    if (i10 == 50 || i10 == 51) {
                        showLibraryLoadingError();
                        return;
                    }
                    switch (i10) {
                        case 22:
                        case 23:
                        case 24:
                            break;
                        default:
                            Objects.toString(updateLibraryEvent.f37762b);
                            break;
                    }
                    return;
                }
                if (this.latestUpdateEvent.f37761a == 22) {
                    return;
                }
                int i11 = (int) ((p492y6.b) updateLibraryEvent).f84880d;
                if (this.determinateLoaderText != null) {
                    this.libraryProgressLiveData.postValue(Integer.valueOf(i11));
                    return;
                }
                String string = getString(R.string.library_organizing);
                this.determinateLoaderText = string;
                updateMainLoader(false, string, i11);
                return;
            }
            if (this.finishingUpLoaderText == null) {
                String string2 = getString(R.string.library_loading_import_message);
                this.finishingUpLoaderText = string2;
                updateMainLoader(true, string2, 0);
            }
        }
    }

    public String getString(int i10) {
        return getContext().getString(i10);
    }

    public boolean isInitialImport(MediaLibrary.MediaLibraryState mediaLibraryState) {
        return (mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED || mediaLibraryState == MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS || mediaLibraryState == MediaLibrary.MediaLibraryState.ITEMS_INITIALIZED) ? false : true;
    }

    public void onEventMainThread(ConnectedToNetworkEvent connectedToNetworkEvent) {
        if (this.isReinitializeLibraryPending) {
            this.isReinitializeLibraryPending = false;
            p080dc.c.d("LF_NetworkEvent", "recoverLibraryFromStateError: ", true);
            recoverLibraryFromStateError();
        } else {
            if (A.b.g()) {
                Qb.a.f15781a.getClass();
                if (Qb.a.j()) {
                    return;
                }
            }
            p080dc.c.d("LF_NetworkEvent", "onStart: ", true);
            onStart();
        }
    }

    public void showErrorView(boolean z10) {
        showErrorView(z10, SVMediaError.a.NoError, false, false);
    }

    public void showErrorView(boolean z10, SVMediaError.a aVar, boolean z11, boolean z12) {
        initErrorLayout();
        populateErrorView(aVar, z10, z11, z12);
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements k<MediaLibrary.MediaLibraryState> {
        public a() {
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) {
            LibraryBaseViewModel.this.compositeDisposable.c(bVar);
        }

        @Override // p522zh.k
        public final void c(MediaLibrary.MediaLibraryState mediaLibraryState) {
            MediaLibrary.MediaLibraryState mediaLibraryState2 = mediaLibraryState;
            Objects.toString(mediaLibraryState2);
            LibraryBaseViewModel.this.onMediaLibraryStateUpdate(mediaLibraryState2);
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            th2.toString();
        }

        @Override // p522zh.k
        public final void b() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends Sh.a<UpdateLibraryEvent> {
        public b() {
        }

        @Override // p522zh.k
        public final void c(Object obj) {
            LibraryBaseViewModel.this.onUpdateLibraryEvent((UpdateLibraryEvent) obj);
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            th2.toString();
            LibraryBaseViewModel.this.latestUpdateEvent = null;
        }

        @Override // p522zh.k
        public final void b() {
        }
    }

    public void hideRefreshAnimation() {
    }

    public void showRefreshAnimation() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$observeForLibraryUpdateEvents$1(Boolean bool) throws Throwable {
    }

    public void refreshLoadingStatusBanner(UpdateLibraryEvent updateLibraryEvent) {
    }
}
