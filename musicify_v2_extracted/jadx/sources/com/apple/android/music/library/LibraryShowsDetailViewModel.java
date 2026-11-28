package com.apple.android.music.library;

import A6.i;
import Dh.e;
import F9.o;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.D0;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.viewmodel.c;
import p120f9.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryShowsDetailViewModel extends LibrarySortOptionsViewModel {
    private static final String TAG = "LibraryShowsDetailViewModel";
    private Ah.a compositeDisposable;
    private int contentType;
    private MutableLiveData<p120f9.b> dataSourceMutableLiveData;
    private boolean isDownloadedMusicMode;
    private MutableLiveData<Boolean> isErrorLayoutVisibleLiveData;
    private MutableLiveData<Boolean> isFastScrollerEnabled;
    private MutableLiveData<Boolean> isRefreshLibraryProgressBarVisible;
    private MutableLiveData<Integer> libraryProgressBarProgress;
    private String pageTitle;
    private LibraryQueryHelper queryHelper;
    private MutableLiveData<Boolean> refreshLayoutRefreshing;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements e<l> {
        public a() {
        }

        @Override // Dh.e
        public final void accept(l lVar) throws Throwable {
            l lVar2 = lVar;
            LibraryShowsDetailViewModel libraryShowsDetailViewModel = LibraryShowsDetailViewModel.this;
            libraryShowsDetailViewModel.setupResults(lVar2);
            p120f9.b bVarCreateDataSource = libraryShowsDetailViewModel.createDataSource(lVar2, libraryShowsDetailViewModel.getContentType());
            libraryShowsDetailViewModel.setupIndexListView(false, lVar2.getItemCount());
            libraryShowsDetailViewModel.dataSourceMutableLiveData.postValue(bVarCreateDataSource);
        }
    }

    public LibraryShowsDetailViewModel(com.apple.android.music.viewmodel.a aVar, com.apple.android.music.viewmodel.a aVar2, LibraryViewModel libraryViewModel, c cVar) {
        super(aVar, aVar2, libraryViewModel, cVar);
        this.compositeDisposable = new Ah.a();
        this.isRefreshLibraryProgressBarVisible = new MutableLiveData<>();
        this.libraryProgressBarProgress = new MutableLiveData<>();
        this.refreshLayoutRefreshing = new MutableLiveData<>();
        this.isErrorLayoutVisibleLiveData = new MutableLiveData<>();
        this.isFastScrollerEnabled = new MutableLiveData<>();
        this.dataSourceMutableLiveData = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public p120f9.b createDataSource(l lVar, int i10) {
        if (i10 == 30 || i10 == 33) {
            return new f(getContext(), lVar, false, false, false, this.pageTitle, i10);
        }
        return null;
    }

    private e<l> getQueryResultConsumer() {
        return new a();
    }

    private Sh.a getUpdateLibraryObserver() {
        b bVar = new b();
        this.compositeDisposable.c(bVar);
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadData$1(Boolean bool) throws Throwable {
        if (bool.booleanValue()) {
            this.isErrorLayoutVisibleLiveData.postValue(Boolean.TRUE);
        } else {
            this.isErrorLayoutVisibleLiveData.postValue(Boolean.FALSE);
            setupDetailPage();
        }
    }

    private void setupDetailPage() {
        int contentType = getContentType();
        if (contentType == 30) {
            this.compositeDisposable.c(this.queryHelper.getLibraryMovies().j(getQueryResultConsumer(), new D0().a()));
        } else {
            if (contentType != 33) {
                return;
            }
            this.compositeDisposable.c(this.queryHelper.getLibraryShows().j(getQueryResultConsumer(), new D0().a()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupResults(l lVar) {
        lVar.addObserver(new com.apple.android.music.medialibrary.a());
    }

    public int getContentType() {
        return this.contentType;
    }

    public Context getContext() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.a();
    }

    public MutableLiveData<p120f9.b> getDataSourceMutableLiveData() {
        return this.dataSourceMutableLiveData;
    }

    public MutableLiveData<Boolean> getIsErrorLayoutVisibleLiveData() {
        return this.isErrorLayoutVisibleLiveData;
    }

    public MutableLiveData<Boolean> getIsFastScrollerEnabled() {
        return this.isFastScrollerEnabled;
    }

    public MutableLiveData<Boolean> getIsRefreshLibraryProgressBarVisible() {
        return this.isRefreshLibraryProgressBarVisible;
    }

    public MutableLiveData<Integer> getLibraryProgressBarProgress() {
        return this.libraryProgressBarProgress;
    }

    public String getPageTitle() {
        return this.pageTitle;
    }

    public MutableLiveData<Boolean> getRefreshLayoutRefreshing() {
        return this.refreshLayoutRefreshing;
    }

    public void loadData() {
        if (this.contentType == 0 || com.apple.android.medialibrary.library.a.d0() == null) {
            return;
        }
        this.compositeDisposable.c(LibraryQueryHelper.isEntityEmpty(this.detailTypeSection, this.isDownloadedMusicMode).i(p502yh.a.a()).j(new i(this, 3), new D0().a()));
    }

    @Override // com.apple.android.music.common.BaseViewModel, androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        Ah.a aVar = this.compositeDisposable;
        if (aVar != null) {
            aVar.d();
        }
        if (this.dataSourceMutableLiveData.getValue() != null) {
            this.dataSourceMutableLiveData.getValue().release();
        }
    }

    public void onStart() {
        this.compositeDisposable.c(o.l(getUpdateLibraryObserver(), null).j(new Cg.a(6), new D0().a()));
        loadData();
    }

    public void onUpdateLibraryEvent(UpdateLibraryEvent updateLibraryEvent) {
        int i10 = updateLibraryEvent.f37761a;
        if (i10 == 19) {
            updateRefreshLoader((int) ((p492y6.b) updateLibraryEvent).f84880d);
            return;
        }
        if (i10 != 30) {
            if (i10 == 31 || i10 == 50 || i10 == 51) {
                this.isRefreshLibraryProgressBarVisible.postValue(Boolean.FALSE);
            } else if (i10 != 60 && i10 != 61) {
                return;
            }
        }
        this.refreshLayoutRefreshing.postValue(Boolean.FALSE);
        loadData();
    }

    public void setContentType(int i10) {
        this.contentType = i10;
    }

    public void setDownloadedMusicMode(boolean z10) {
        this.isDownloadedMusicMode = z10;
        this.queryHelper = new LibraryQueryHelper(z10);
    }

    public void setIsErrorLayoutVisibleLiveData(MutableLiveData<Boolean> mutableLiveData) {
        this.isErrorLayoutVisibleLiveData = mutableLiveData;
    }

    public void setPageTitle(String str) {
        this.pageTitle = str;
    }

    public void setupIndexListView(boolean z10, int i10) {
        if (z10 || i10 < 2) {
            this.isFastScrollerEnabled.postValue(Boolean.TRUE);
        } else {
            this.isFastScrollerEnabled.postValue(Boolean.FALSE);
        }
    }

    public void updateRefreshLoader(int i10) {
        this.isRefreshLibraryProgressBarVisible.postValue(Boolean.TRUE);
        this.libraryProgressBarProgress.postValue(Integer.valueOf(i10));
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends Sh.a<UpdateLibraryEvent> {
        public b() {
        }

        @Override // p522zh.k
        public final void c(Object obj) {
            LibraryShowsDetailViewModel.this.onUpdateLibraryEvent((UpdateLibraryEvent) obj);
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            th2.toString();
        }

        @Override // p522zh.k
        public final void b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onStart$0(Boolean bool) throws Throwable {
    }
}
