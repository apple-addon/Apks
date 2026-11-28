package com.apple.android.music.library;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.BaseActivityFragmentViewModel;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.medialibrary.C13324a;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.viewmodel.InterfaceC15615b;
import com.google.android.exoplayer2.util.Log;
import java.util.Objects;
import p006A6.C0081g;
import p017Ah.C0135a;
import p017Ah.InterfaceC0136b;
import p083Dh.InterfaceC0873e;
import p1000zh.AbstractC25926l;
import p1000zh.InterfaceC25924j;
import p118F9.C1369o;
import p167Hh.C1976i;
import p174I3.C2187G;
import p198J6.InterfaceC2836f;
import p230Kh.C3328i;
import p475Wh.C7482a;
import p638f9.C18423b;
import p926w6.C24320c;
import p979yh.C25431a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryRecentlyAddedViewModel extends BaseActivityFragmentViewModel {
    private static final String TAG = "LibraryRecentlyAddedViewModel";
    private InterfaceC15615b activityLevelAttributesReaderWriterInterface;
    private InterfaceC0136b cloudEventDisposable;
    private LibraryViewModel libraryViewModel;
    private int playlistSessionId;
    private int playlistTrackCount;
    private LibraryState priorLibraryState;
    private boolean priorShowDownloaded;
    private C18423b recentlyAddedDS;
    private InterfaceC0136b recentlyAddedDisposable;
    private AbstractC10525l recentsQueryResultToRelease;
    private boolean hasLoadedOnce = false;
    private boolean isLoadInProgress = false;
    private boolean fullReload = false;
    private int svQueryResultVersionNumber = 0;
    private int downloadsSvQueryResultVersionNumber = -1;
    private C0135a compositeDisposable = new C0135a();
    private MutableLiveData<Boolean> errorLayoutVisibleLiveData = new MutableLiveData<>();
    private MutableLiveData<Boolean> refreshLayoutRefreshingLiveData = new MutableLiveData<>();
    private MutableLiveData<C12609b<C18423b>> payloadLiveData = new MutableLiveData<>();
    private MutableLiveData<String> errorTitleLiveData = new MutableLiveData<>();
    private MutableLiveData<String> errorDescriptionLiveData = new MutableLiveData<>();
    private AbstractC25926l backgroundWorkerThread = C7482a.f25397a;

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryRecentlyAddedViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C12608a implements InterfaceC0873e<AbstractC10525l> {
        public C12608a() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(AbstractC10525l abstractC10525l) throws Throwable {
            AbstractC10525l abstractC10525l2 = abstractC10525l;
            Objects.toString(abstractC10525l2);
            if (abstractC10525l2 != null) {
                abstractC10525l2.getItemCount();
            }
            LibraryRecentlyAddedViewModel libraryRecentlyAddedViewModel = LibraryRecentlyAddedViewModel.this;
            MutableLiveData mutableLiveData = libraryRecentlyAddedViewModel.refreshLayoutRefreshingLiveData;
            Boolean bool = Boolean.FALSE;
            mutableLiveData.postValue(bool);
            if (abstractC10525l2 == null) {
                libraryRecentlyAddedViewModel.isLoadInProgress = false;
                return;
            }
            abstractC10525l2.addObserver(new C13324a());
            libraryRecentlyAddedViewModel.loadData(abstractC10525l2);
            if (abstractC10525l2.getItemCount() > 0) {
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
            abstractC10525l2.release();
            libraryRecentlyAddedViewModel.isLoadInProgress = false;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryRecentlyAddedViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C12609b<T> {

        /* JADX INFO: renamed from: a */
        public boolean f44964a;

        /* JADX INFO: renamed from: b */
        public C18423b f44965b;

        public C12609b() {
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context getContext() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15193a();
    }

    private LibraryState getCurrentLibraryState() {
        return this.libraryViewModel.getCurrentLibraryState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDownloadedMusicMode() {
        return LibraryStateInterpretor.generateState(getCurrentLibraryState()).isDownloadMode();
    }

    private boolean isTablet() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return C15557f1.m19406j(AppleMusicApplication.C10541a.m15193a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC25924j lambda$onStart$0(Boolean bool) throws Throwable {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (!bool.booleanValue() || mediaLibraryM15114d0 == null) {
            return C3328i.f11205a;
        }
        return ((C10503a) mediaLibraryM15114d0).f38382r.m32278i(this.backgroundWorkerThread);
    }

    private boolean shouldReload(boolean z10) {
        int i10;
        if (z10 != this.priorShowDownloaded || !this.hasLoadedOnce) {
            return true;
        }
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return false;
        }
        C10503a c10503a = (C10503a) mediaLibraryM15114d0;
        if (this.svQueryResultVersionNumber != ((int) c10503a.m15135q0())) {
            return true;
        }
        return (!z10 || (i10 = this.downloadsSvQueryResultVersionNumber) == -1 || i10 == ((int) c10503a.m15120a0())) ? false : true;
    }

    private void swipeRefreshLibraryUpdateCallback() {
        int i10;
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            loadData();
            return;
        }
        C10503a c10503a = (C10503a) mediaLibraryM15114d0;
        int iM15135q0 = (int) c10503a.m15135q0();
        int i11 = this.svQueryResultVersionNumber;
        if (i11 == 0 || i11 != iM15135q0) {
            loadData();
        } else if (!isDownloadedMusicMode() || (i10 = this.downloadsSvQueryResultVersionNumber) == -1 || i10 == ((int) c10503a.m15120a0())) {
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

    public MutableLiveData<C12609b<C18423b>> getPayloadLiveData() {
        return this.payloadLiveData;
    }

    public InterfaceC2836f getPlaylistSession() {
        return (InterfaceC2836f) this.activityLevelAttributesReaderWriterInterface.getAttributeValue(32, InterfaceC2836f.class);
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

    public void init(InterfaceC15615b interfaceC15615b, LibraryViewModel libraryViewModel) {
        this.activityLevelAttributesReaderWriterInterface = interfaceC15615b;
        this.libraryViewModel = libraryViewModel;
    }

    public boolean isAddMusicToPlaylistMode() {
        return LibraryStateInterpretor.generateState(getCurrentLibraryState()).isAddMusicMode();
    }

    public void loadData() {
        if (isTablet() && getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            return;
        }
        InterfaceC0136b interfaceC0136b = this.recentlyAddedDisposable;
        if (interfaceC0136b != null && !interfaceC0136b.mo318e()) {
            this.recentlyAddedDisposable.dispose();
        }
        this.recentlyAddedDisposable = new LibraryQueryHelper(isDownloadedMusicMode()).getLibraryRecentlyAdded(getCurrentLibraryState()).m32294i(C25431a.m31570a()).m32295j(new C12608a(), C1369o.m2308e());
    }

    @Override // com.apple.android.music.viewmodel.BasePropertiesChangeViewModel, androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        InterfaceC0136b interfaceC0136b = this.recentlyAddedDisposable;
        if (interfaceC0136b != null && !interfaceC0136b.mo318e()) {
            this.recentlyAddedDisposable.dispose();
        }
        AbstractC10525l abstractC10525l = this.recentsQueryResultToRelease;
        if (abstractC10525l != null) {
            abstractC10525l.release();
        }
        C0135a c0135a = this.compositeDisposable;
        if (c0135a != null) {
            c0135a.m317d();
        }
        C18423b c18423b = this.recentlyAddedDS;
        if (c18423b != null) {
            c18423b.release();
            this.recentlyAddedDS = null;
        }
    }

    /* JADX INFO: renamed from: onCloudServiceUpdate, reason: merged with bridge method [inline-methods] */
    public void lambda$onStart$1(C24320c c24320c) {
        if (c24320c == null) {
            return;
        }
        Objects.toString(c24320c.f82168a);
        if (c24320c.f82168a.equals(C24320c.a.REVISION_NUMBER_UPDATE)) {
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
        InterfaceC0136b interfaceC0136b = this.cloudEventDisposable;
        if (interfaceC0136b == null || interfaceC0136b.mo318e()) {
            C1976i c1976iM32279j = C10503a.f38360F.m32277g(new C0081g(this, 6), Log.LOG_LEVEL_OFF).m32279j(new C2187G(this, 5), new C11497D0().m15767a());
            this.cloudEventDisposable = c1976iM32279j;
            this.compositeDisposable.mo316c(c1976iM32279j);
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
    public void loadData(AbstractC10525l abstractC10525l) {
        this.svQueryResultVersionNumber = abstractC10525l.m15166l();
        this.downloadsSvQueryResultVersionNumber = abstractC10525l.m15165k();
        boolean z10 = this.recentlyAddedDS == null ? false : !this.fullReload;
        C18423b c18423b = new C18423b(getContext(), abstractC10525l, (String) null, 0);
        this.recentlyAddedDS = c18423b;
        MutableLiveData<C12609b<C18423b>> mutableLiveData = this.payloadLiveData;
        C12609b<C18423b> c12609b = new C12609b<>();
        c12609b.f44964a = z10;
        c12609b.f44965b = c18423b;
        mutableLiveData.postValue(c12609b);
        this.fullReload = false;
        this.isLoadInProgress = false;
    }
}
