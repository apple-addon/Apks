package com.apple.android.music.library;

import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.C10521h;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C10596U0;
import com.apple.android.music.C10598V0;
import com.apple.android.music.C10600W0;
import com.apple.android.music.C10602X0;
import com.apple.android.music.R;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.download.C12349b;
import com.apple.android.music.events.ConnectedToNetworkEvent;
import com.apple.android.music.library.fragments.LibraryFragment;
import com.apple.android.music.viewmodel.InterfaceC15615b;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.util.Objects;
import p000A.C0001b;
import p000A.C0002c;
import p017Ah.C0135a;
import p017Ah.InterfaceC0136b;
import p098Ea.C1054m;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25925k;
import p1000zh.InterfaceC25931q;
import p118F9.C1369o;
import p138G8.C1591l;
import p138G8.C1595p;
import p138G8.C1597r;
import p157H6.C1902c;
import p195J3.C2531w;
import p196J4.C2605N0;
import p196J4.C2615P0;
import p196J4.C2658Y;
import p196J4.C2663Z;
import p230Kh.C3324e;
import p230Kh.C3334o;
import p270Mh.C3756j;
import p270Mh.C3759m;
import p347Qb.C4777a;
import p394Sh.AbstractC6205a;
import p475Wh.C7482a;
import p494Xh.C7847c;
import p603dc.C18088c;
import p712ja.C19383J;
import p712ja.C19412Y;
import p712ja.C19422c;
import p766mb.C20602b;
import p766mb.InterfaceC20601a;
import p969y6.C25288b;
import p979yh.C25431a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class LibraryBaseViewModel extends AbstractC9159b0 {
    private static final String TAG = "LibraryBaseViewModel";
    protected InterfaceC15615b activityLevelAttributesReaderWriterInterface;
    private String determinateLoaderText;
    private String finishingUpLoaderText;
    private String initialLoaderText;
    private UpdateLibraryEvent latestUpdateEvent;
    protected InterfaceC15616c notifyActivityOfChanges;
    protected InterfaceC15615b parentFragmentAttributesReaderWriterInterface;
    private MutableLiveData<Boolean> showErrorLiveData;
    private SingleLiveEventObservable updateToolBarView;
    protected boolean isRefreshingLibrary = false;
    private boolean defaultOfflineBannerVisibility = false;
    private C0135a compositeDisposable = new C0135a();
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

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryBaseViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C12575c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f44891a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f44892b;

        static {
            int[] iArr = new int[MediaLibrary.MediaLibraryState.values().length];
            f44892b = iArr;
            try {
                iArr[MediaLibrary.MediaLibraryState.VALIDATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44892b[MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44892b[MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44892b[MediaLibrary.MediaLibraryState.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[SVMediaError.EnumC10513a.values().length];
            f44891a = iArr2;
            try {
                iArr2[SVMediaError.EnumC10513a.CloudServiceServerError.ordinal()] = 1;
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
            C18088c.m24077d("LF_LoadingErr", "Error: " + this.latestUpdateEvent.f38354a, true);
            int i10 = this.latestUpdateEvent.f38354a;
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
        if (C10503a.m15114d0() == null || ((C10503a) C10503a.m15114d0()).f38375k == null) {
            return getString(R.string.library_error_dialog_confirmation);
        }
        SVMediaError sVMediaError = ((C10503a) C10503a.m15114d0()).f38375k;
        Objects.toString(sVMediaError.code());
        if (C12575c.f44891a[sVMediaError.code().ordinal()] != 1) {
            return isInitialImport() ? getString(R.string.library_error_description_check_internet_connectivy) : getString(R.string.library_error_dialog_confirmation);
        }
        return getString(R.string.library_error_fresh_cloud_sync_title);
    }

    private String getErrorTitleDueToInitialLoad(C10521h c10521h) {
        if (c10521h == null) {
            return "";
        }
        C10521h.a aVar = c10521h.f38417a;
        Objects.toString(aVar);
        isInitialImport();
        if (isInitialImport()) {
            return getString(R.string.library_error_title_error_loading_library);
        }
        if (aVar == C10521h.a.InitialLoadItemsFailed) {
            return getString(R.string.generic_error_message);
        }
        return aVar == C10521h.a.ValidationFailed ? getString(R.string.generic_error_message) : "";
    }

    private InterfaceC25925k<MediaLibrary.MediaLibraryState> getLibraryStateObserver() {
        return new C12573a();
    }

    private AbstractC25927m<SVMediaError> getRefreshInstanceSingle() {
        Objects.toString(C10503a.m15114d0());
        if (C10503a.m15114d0() == null) {
            return new C3756j(new CallableC12614a(this, 0)).m32296l(C7482a.f25399c).m32292f(new C1902c());
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return C10503a.m15112Y(AppleMusicApplication.C10541a.m15193a()).m32294i(C7482a.f25399c).m32292f(new C2605N0(this, 8));
    }

    private AbstractC25927m<SVMediaError> getReinitializeInstanceSingle() {
        String str = TAG;
        Objects.toString(C10503a.m15114d0());
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return AbstractC25927m.m32286e(new Throwable(C0002c.m10d(str, " : getReinitializeInstanceSingle: MediaLibrary is null")));
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return ((C10503a) mediaLibraryM15114d0).m15122c0(AppleMusicApplication.C10541a.m15193a());
    }

    private AbstractC6205a getUpdateLibraryObserver() {
        C12574b c12574b = new C12574b();
        this.compositeDisposable.mo316c(c12574b);
        return c12574b;
    }

    private void hideLibraryUpdateBanner() {
        refreshLoadingStatusBanner(new UpdateLibraryEvent(31));
    }

    private boolean isInitialImport() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        return (mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).m15135q0() : -1L) <= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$getRefreshInstanceSingle$4() throws Exception {
        createInstance();
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static InterfaceC25931q lambda$getRefreshInstanceSingle$5(Boolean bool) throws Throwable {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return AbstractC25927m.m32286e(new IllegalStateException("Failed to create MediaLibrary instance"));
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return ((C10503a) mediaLibraryM15114d0).m15122c0(AppleMusicApplication.C10541a.m15193a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC25931q lambda$getRefreshInstanceSingle$6(SVMediaError sVMediaError) throws Throwable {
        createInstance();
        Objects.toString(sVMediaError.code());
        C19383J.m25692h();
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return AbstractC25927m.m32286e(new IllegalStateException("Failed to create MediaLibrary instance"));
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return ((C10503a) mediaLibraryM15114d0).m15122c0(AppleMusicApplication.C10541a.m15193a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Boolean lambda$observeForLibraryUpdateEvents$0(Boolean bool) throws Throwable {
        if (!bool.booleanValue()) {
            return Boolean.FALSE;
        }
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        new C3324e(((C10503a) mediaLibraryM15114d0).f38381q.m32278i(C25431a.m31570a()), new C11497D0().m15767a()).mo32274d(getUpdateLibraryObserver());
        new C3324e(((C10503a) mediaLibraryM15114d0).f38380p.m32278i(C25431a.m31570a()), new C11497D0().m15767a()).mo32274d(getLibraryStateObserver());
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reinitializeLibrary$7(SVMediaError sVMediaError) throws Throwable {
        hideProgressBars();
        if (sVMediaError.code() != SVMediaError.EnumC10513a.NoError) {
            C18088c.m24077d("LVM_ReInit", sVMediaError.code().name(), false);
            Objects.toString(sVMediaError.code());
            if (C10503a.m15114d0() == null || ((C10503a) C10503a.m15114d0()).mo2670E()) {
                return;
            }
            showErrorView(sVMediaError.code());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reinitializeLibrary$8(Throwable th2) throws Throwable {
        hideProgressBars();
        C18088c.m24077d("LVM_ReInit", "Error: ", false);
        if (canLoadContent()) {
            displayLibraryUpdateErrorInBanner();
        } else {
            displayNoInternetMessageInBanner();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetAndInitializeLibrary$2(SVMediaError sVMediaError) throws Throwable {
        if (sVMediaError.code() != SVMediaError.EnumC10513a.NoError) {
            Objects.toString(sVMediaError.code());
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(sVMediaError.code().name());
            sb2.append("/ ");
            sb2.append(mediaLibraryM15114d0 != null && ((C10503a) mediaLibraryM15114d0).mo2670E());
            C18088c.m24077d("LVM_Reset", sb2.toString(), true);
            if (mediaLibraryM15114d0 == null || ((C10503a) mediaLibraryM15114d0).mo2670E()) {
                return;
            }
            initErrorLayout();
            showErrorView(sVMediaError.code());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetAndInitializeLibrary$3(Throwable th2) throws Throwable {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        boolean z10 = mediaLibraryM15114d0 != null && ((C10503a) mediaLibraryM15114d0).mo2670E();
        C18088c.m24077d("LVM_Reset", "Error.." + z10, true);
        if (z10) {
            displayLibraryUpdateErrorInBanner();
        } else {
            showErrorView(SVMediaError.EnumC10513a.Unknown);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateLibrary$10(Throwable th2) throws Throwable {
        this.isRefreshingLibrary = false;
        hideRefreshAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateLibrary$9(SVMediaError sVMediaError) throws Throwable {
        C18088c.m24077d("BaseVM", "updateLibrary :" + sVMediaError.code().name(), true);
        this.isRefreshingLibrary = false;
        hideRefreshAnimation();
    }

    private void setDisplayOfflineBanner(boolean z10) {
        this.offlineBannerVisible.postValue(Boolean.valueOf(z10));
    }

    private void showLibraryLoadingError() {
        String loadingErrorTitle;
        if (C0001b.m7g()) {
            C4777a.f15977a.getClass();
            if (!C4777a.m7056j() || C10503a.m15114d0() == null || ((C10503a) C10503a.m15114d0()).f38372h != MediaLibrary.MediaLibraryState.ERROR || (loadingErrorTitle = getLoadingErrorTitle()) == null || loadingErrorTitle.isEmpty()) {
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
        InterfaceC20601a interfaceC20601aM27159f = InterfaceC20601a.m27159f();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return ((C20602b) interfaceC20601aM27159f).mo27165h(AppleMusicApplication.C10541a.m15193a());
    }

    public void createInstance() {
        try {
            if (C19422c.m25781g()) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                C10503a.m15113Z(AppleMusicApplication.C10541a.m15193a(), new C12349b(), C19383J.m25692h(), AppleMusicApplication.C10541a.m15194b(), C19412Y.m25745o(), AppleMusicApplication.C10541a.m15195c().f38474L, new C10602X0(), new C10598V0(), new C10596U0(), new C10600W0(), AppleMusicApplication.C10541a.m15196d());
            } else {
                AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                C12349b c12349b = new C12349b();
                boolean zM25692h = C19383J.m25692h();
                boolean zM25745o = C19412Y.m25745o();
                AppleMusicApplication.C10544d c10544d = AppleMusicApplication.C10541a.m15195c().f38474L;
                C10602X0 c10602x0 = new C10602X0();
                C10598V0 c10598v0 = new C10598V0();
                C10596U0 c10596u0 = new C10596U0();
                C10600W0 c10600w0 = new C10600W0();
                PlaylistDialogJNIConnectorKotlin playlistDialogJNIConnectorKotlinM15196d = AppleMusicApplication.C10541a.m15196d();
                C10503a c10503a = C10503a.f38359E;
                synchronized (C10503a.class) {
                    C10503a.m15113Z(contextM15193a, c12349b, zM25692h, null, zM25745o, c10544d, c10602x0, c10598v0, c10596u0, c10600w0, playlistDialogJNIConnectorKotlinM15196d);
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
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15193a();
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
        Objects.toString(C10503a.m15114d0());
        isInitialImport();
        if (C10503a.m15114d0() != null) {
            return isInitialImport() ? getErrorTitleDueToInitialLoad(((C10503a) C10503a.m15114d0()).f38386v) : getErrorMessageDueToUpdateLibrary();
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
        int i10 = C12575c.f44892b[mediaLibraryState.ordinal()];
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

    public void init(InterfaceC15615b interfaceC15615b, InterfaceC15616c interfaceC15616c, InterfaceC15615b interfaceC15615b2) {
        this.activityLevelAttributesReaderWriterInterface = interfaceC15615b;
        this.notifyActivityOfChanges = interfaceC15616c;
        this.parentFragmentAttributesReaderWriterInterface = interfaceC15615b2;
    }

    public void initErrorLayout() {
        hideProgressBars();
        this.showErrorLiveData.postValue(Boolean.TRUE);
    }

    public abstract void initializePage();

    public void observeForLibraryUpdateEvents() {
        C7847c c7847c = C10503a.f38360F;
        C1054m c1054m = new C1054m(this, 5);
        c7847c.getClass();
        this.compositeDisposable.mo316c(new C3334o(c7847c, c1054m).m32279j(new C2531w(4), new C11497D0().m15767a()));
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        this.parentFragmentAttributesReaderWriterInterface = null;
        this.activityLevelAttributesReaderWriterInterface = null;
        this.notifyActivityOfChanges = null;
    }

    public void onEventMainThread(LibraryFragment.ReinitializeLibraryUpdateEvent reinitializeLibraryUpdateEvent) {
        C18088c.m24077d("LF_ReInitEvent", "RecoverFromError: ", false);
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
        this.compositeDisposable.m317d();
    }

    public void onUpdateLibraryEvent(UpdateLibraryEvent updateLibraryEvent) {
        int i10 = updateLibraryEvent.f38354a;
        if (i10 == 0) {
            return;
        }
        if (i10 != 50) {
            this.latestUpdateEvent = updateLibraryEvent;
        }
        MediaLibrary.MediaLibraryState mediaLibraryState = ((C10503a) C10503a.m15114d0()).f38372h;
        Objects.toString(mediaLibraryState);
        isInitialImport(mediaLibraryState);
        boolean zIsInitialImport = isInitialImport(mediaLibraryState);
        int i11 = updateLibraryEvent.f38354a;
        if (zIsInitialImport) {
            if (i11 != 50) {
                switch (i11) {
                    case 61:
                        showContent();
                        break;
                }
            } else if (((C10503a) C10503a.m15114d0()).mo2670E()) {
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

    public void populateErrorView(SVMediaError.EnumC10513a enumC10513a, boolean z10, boolean z11, boolean z12) {
        Objects.toString(enumC10513a);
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
        if (enumC10513a == SVMediaError.EnumC10513a.DeviceOutOfMemory || enumC10513a == SVMediaError.EnumC10513a.ImportFileError) {
            this.errorTitleVisibleLiveData.postValue(Boolean.FALSE);
            this.errorDescriptionTextLiveData.postValue(getString(R.string.library_out_of_storage_message).concat(" ").concat(getString(R.string.download_out_of_storage_message_device)));
            this.buttonTextLiveData.postValue(getString(R.string.library_not_initialized_button));
            this.buttonVisibleLiveData.postValue(Boolean.TRUE);
            this.mediaLibraryInitializeTypeLiveData.postValue(0);
            return;
        }
        if ((C10503a.m15114d0() == null || enumC10513a == SVMediaError.EnumC10513a.CloudServiceSessionNotInitialized || enumC10513a == SVMediaError.EnumC10513a.Unknown) && !z10) {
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
        if (enumC10513a == SVMediaError.EnumC10513a.CloudServiceSagaAddComputerError) {
            this.errorTitleVisibleLiveData.postValue(Boolean.TRUE);
            Objects.toString(((C10503a) C10503a.m15114d0()).f38372h);
            this.errorTitleTextLiveData.postValue(getString(R.string.device_locked_title));
            this.errorDescriptionTextLiveData.postValue(getString(R.string.device_locked_desc));
            this.buttonVisibleLiveData.postValue(Boolean.FALSE);
            return;
        }
        this.errorTitleVisibleLiveData.postValue(Boolean.FALSE);
        this.errorDescriptionTextLiveData.postValue(getString(R.string.library_not_initialized_desc) + " " + getString(R.string.subscription_drm_error_body, Integer.valueOf(enumC10513a.m15147a())));
        this.buttonTextLiveData.postValue(getString(R.string.library_not_loaded_button));
        this.buttonVisibleLiveData.postValue(Boolean.TRUE);
        this.mediaLibraryInitializeTypeLiveData.postValue(Integer.valueOf(z12 ? 1 : 0));
    }

    public void recoverLibraryFromStateError() {
        if (C10503a.m15114d0() != null) {
            C18088c.m24077d("LVM", "recoverLibraryFromStateError/ " + ((C10503a) C10503a.m15114d0()).mo2670E(), true);
        } else {
            C18088c.m24077d("LVM", "recoverLibraryFromStateError/ MediaLibrary instance is still NULL", true);
        }
        if (!canLoadContent()) {
            this.isReinitializeLibraryPending = true;
            if (!C1369o.m2323t()) {
                showErrorView(true);
            }
            displayNoInternetMessageInBanner();
            return;
        }
        if (C10503a.m15114d0() == null) {
            updateLibrary();
            return;
        }
        if (C10503a.m15114d0() != null && ((C10503a) C10503a.m15114d0()).m15135q0() > 0) {
            updateLibrary();
            return;
        }
        MediaLibrary.MediaLibraryState mediaLibraryState = ((C10503a) C10503a.m15114d0()).f38372h;
        C10521h c10521h = ((C10503a) C10503a.m15114d0()).f38386v;
        if (mediaLibraryState != MediaLibrary.MediaLibraryState.ERROR || c10521h == null) {
            updateLibrary();
            return;
        }
        if (((C10503a) C10503a.m15114d0()).mo2670E()) {
            reinitializeLibrary();
            return;
        }
        if (c10521h.f38417a == C10521h.a.InitialLoadItemsFailed) {
            resetAndInitializeLibrary();
        } else {
            updateLibrary();
        }
    }

    public void reinitializeLibrary() {
        removeEmptyState();
        this.libraryProgressLoaderVisibileLiveData.postValue(Boolean.TRUE);
        C3759m c3759mM32294i = getReinitializeInstanceSingle().m32294i(C25431a.m31570a());
        C2663Z c2663z = new C2663Z(this, 5);
        C11497D0 c11497d0 = new C11497D0();
        c11497d0.f41620a = new C1595p(this, 6);
        c3759mM32294i.m32295j(c2663z, c11497d0.m15767a());
    }

    public void removeEmptyState() {
        this.showErrorLiveData.postValue(Boolean.FALSE);
    }

    public void resetAndInitializeLibrary() {
        C3759m c3759mM32294i = getRefreshInstanceSingle().m32294i(C25431a.m31570a());
        C1591l c1591l = new C1591l(this, 4);
        C11497D0 c11497d0 = new C11497D0();
        c11497d0.f41620a = new C2658Y(this, 8);
        c3759mM32294i.m32295j(c1591l, c11497d0.m15767a());
    }

    public void restoreDisplayOfflineBanner() {
        setDisplayOfflineBanner(this.defaultOfflineBannerVisibility);
    }

    public void setDefaultOfflineBannerVisibility(boolean z10) {
        this.defaultOfflineBannerVisibility = z10;
    }

    public void showContent() {
        String string;
        C10503a c10503a;
        MediaLibrary.MediaLibraryState mediaLibraryState;
        SVMediaError sVMediaError;
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || (mediaLibraryState = (c10503a = (C10503a) mediaLibraryM15114d0).f38372h) == MediaLibrary.MediaLibraryState.IDLE) {
            showErrorView(SVMediaError.EnumC10513a.CloudServiceSessionNotInitialized);
            string = "CloudServiceSessionNotInitialized";
        } else {
            string = "InitPage ";
            if (mediaLibraryState != MediaLibrary.MediaLibraryState.ERROR || c10503a.mo2670E() || (sVMediaError = c10503a.f38375k) == null) {
                Objects.toString(c10503a.f38372h);
                initializePage();
            } else {
                SVMediaError.EnumC10513a enumC10513aCode = sVMediaError.code();
                SVMediaError.EnumC10513a enumC10513a = SVMediaError.EnumC10513a.CloudServiceSagaAddComputerError;
                if (enumC10513aCode == enumC10513a) {
                    showErrorView(enumC10513a);
                } else {
                    SVMediaError.EnumC10513a enumC10513aCode2 = sVMediaError.code();
                    SVMediaError.EnumC10513a enumC10513a2 = SVMediaError.EnumC10513a.DeviceOutOfMemory;
                    if (enumC10513aCode2 == enumC10513a2) {
                        showErrorView(enumC10513a2);
                    } else {
                        showErrorView(false);
                    }
                }
                string = sVMediaError.code().toString();
            }
        }
        C18088c.m24077d("LF_SC", string, false);
    }

    public void showEmptyState(boolean z10) {
        showErrorView(z10, null, true, false);
    }

    public void showErrorView(SVMediaError.EnumC10513a enumC10513a) {
        Objects.toString(enumC10513a);
        showErrorView(false, enumC10513a, false, false);
    }

    public void showExpiredTokenErrorView() {
        showErrorView(false, SVMediaError.EnumC10513a.NoError, false, true);
    }

    public void updateLibrary() {
        hideLibraryUpdateBanner();
        this.isRefreshingLibrary = true;
        showRefreshAnimation();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15195c().m15192l(MediaLibrary.EnumC10502g.UserInitiatedPoll, new C2615P0(this, 2), new C1597r(this, 6));
    }

    public void updateMainLoader(boolean z10, String str, int i10) {
        this.libraryProgressLoaderisIndeterminateLiveData.postValue(Boolean.valueOf(z10));
        this.libraryProgressLoaderVisibileLiveData.postValue(Boolean.TRUE);
        this.libraryProgressLiveData.postValue(Integer.valueOf(i10));
        this.libraryProgressTextLiveData.postValue(str);
    }

    public void updateMainLoaderWithEvent(UpdateLibraryEvent updateLibraryEvent) {
        if (updateLibraryEvent != null) {
            int i10 = updateLibraryEvent.f38354a;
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
                            Objects.toString(updateLibraryEvent.f38355b);
                            break;
                    }
                    return;
                }
                if (this.latestUpdateEvent.f38354a == 22) {
                    return;
                }
                int i11 = (int) ((C25288b) updateLibraryEvent).f86766d;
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
            C18088c.m24077d("LF_NetworkEvent", "recoverLibraryFromStateError: ", true);
            recoverLibraryFromStateError();
        } else {
            if (C0001b.m7g()) {
                C4777a.f15977a.getClass();
                if (C4777a.m7056j()) {
                    return;
                }
            }
            C18088c.m24077d("LF_NetworkEvent", "onStart: ", true);
            onStart();
        }
    }

    public void showErrorView(boolean z10) {
        showErrorView(z10, SVMediaError.EnumC10513a.NoError, false, false);
    }

    public void showErrorView(boolean z10, SVMediaError.EnumC10513a enumC10513a, boolean z11, boolean z12) {
        initErrorLayout();
        populateErrorView(enumC10513a, z10, z11, z12);
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryBaseViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C12573a implements InterfaceC25925k<MediaLibrary.MediaLibraryState> {
        public C12573a() {
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) {
            LibraryBaseViewModel.this.compositeDisposable.mo316c(interfaceC0136b);
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(MediaLibrary.MediaLibraryState mediaLibraryState) {
            MediaLibrary.MediaLibraryState mediaLibraryState2 = mediaLibraryState;
            Objects.toString(mediaLibraryState2);
            LibraryBaseViewModel.this.onMediaLibraryStateUpdate(mediaLibraryState2);
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
            th2.toString();
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryBaseViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C12574b extends AbstractC6205a<UpdateLibraryEvent> {
        public C12574b() {
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(Object obj) {
            LibraryBaseViewModel.this.onUpdateLibraryEvent((UpdateLibraryEvent) obj);
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
            th2.toString();
            LibraryBaseViewModel.this.latestUpdateEvent = null;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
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
