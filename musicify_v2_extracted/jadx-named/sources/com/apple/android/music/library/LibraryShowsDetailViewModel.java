package com.apple.android.music.library;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.medialibrary.C13324a;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import p006A6.C0083i;
import p017Ah.C0135a;
import p060Cg.C0638a;
import p083Dh.InterfaceC0873e;
import p118F9.C1369o;
import p394Sh.AbstractC6205a;
import p638f9.C18423b;
import p638f9.C18427f;
import p969y6.C25288b;
import p979yh.C25431a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class LibraryShowsDetailViewModel extends LibrarySortOptionsViewModel {
    private static final String TAG = "LibraryShowsDetailViewModel";
    private C0135a compositeDisposable;
    private int contentType;
    private MutableLiveData<C18423b> dataSourceMutableLiveData;
    private boolean isDownloadedMusicMode;
    private MutableLiveData<Boolean> isErrorLayoutVisibleLiveData;
    private MutableLiveData<Boolean> isFastScrollerEnabled;
    private MutableLiveData<Boolean> isRefreshLibraryProgressBarVisible;
    private MutableLiveData<Integer> libraryProgressBarProgress;
    private String pageTitle;
    private LibraryQueryHelper queryHelper;
    private MutableLiveData<Boolean> refreshLayoutRefreshing;

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryShowsDetailViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C12610a implements InterfaceC0873e<AbstractC10525l> {
        public C12610a() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(AbstractC10525l abstractC10525l) throws Throwable {
            AbstractC10525l abstractC10525l2 = abstractC10525l;
            LibraryShowsDetailViewModel libraryShowsDetailViewModel = LibraryShowsDetailViewModel.this;
            libraryShowsDetailViewModel.setupResults(abstractC10525l2);
            C18423b c18423bCreateDataSource = libraryShowsDetailViewModel.createDataSource(abstractC10525l2, libraryShowsDetailViewModel.getContentType());
            libraryShowsDetailViewModel.setupIndexListView(false, abstractC10525l2.getItemCount());
            libraryShowsDetailViewModel.dataSourceMutableLiveData.postValue(c18423bCreateDataSource);
        }
    }

    public LibraryShowsDetailViewModel(InterfaceC15614a interfaceC15614a, InterfaceC15614a interfaceC15614a2, LibraryViewModel libraryViewModel, InterfaceC15616c interfaceC15616c) {
        super(interfaceC15614a, interfaceC15614a2, libraryViewModel, interfaceC15616c);
        this.compositeDisposable = new C0135a();
        this.isRefreshLibraryProgressBarVisible = new MutableLiveData<>();
        this.libraryProgressBarProgress = new MutableLiveData<>();
        this.refreshLayoutRefreshing = new MutableLiveData<>();
        this.isErrorLayoutVisibleLiveData = new MutableLiveData<>();
        this.isFastScrollerEnabled = new MutableLiveData<>();
        this.dataSourceMutableLiveData = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C18423b createDataSource(AbstractC10525l abstractC10525l, int i10) {
        if (i10 == 30 || i10 == 33) {
            return new C18427f(getContext(), abstractC10525l, false, false, false, this.pageTitle, i10);
        }
        return null;
    }

    private InterfaceC0873e<AbstractC10525l> getQueryResultConsumer() {
        return new C12610a();
    }

    private AbstractC6205a getUpdateLibraryObserver() {
        C12611b c12611b = new C12611b();
        this.compositeDisposable.mo316c(c12611b);
        return c12611b;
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
            this.compositeDisposable.mo316c(this.queryHelper.getLibraryMovies().m32295j(getQueryResultConsumer(), new C11497D0().m15767a()));
        } else {
            if (contentType != 33) {
                return;
            }
            this.compositeDisposable.mo316c(this.queryHelper.getLibraryShows().m32295j(getQueryResultConsumer(), new C11497D0().m15767a()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupResults(AbstractC10525l abstractC10525l) {
        abstractC10525l.addObserver(new C13324a());
    }

    public int getContentType() {
        return this.contentType;
    }

    public Context getContext() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15193a();
    }

    public MutableLiveData<C18423b> getDataSourceMutableLiveData() {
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
        if (this.contentType == 0 || C10503a.m15114d0() == null) {
            return;
        }
        this.compositeDisposable.mo316c(LibraryQueryHelper.isEntityEmpty(this.detailTypeSection, this.isDownloadedMusicMode).m32294i(C25431a.m31570a()).m32295j(new C0083i(this, 3), new C11497D0().m15767a()));
    }

    @Override // com.apple.android.music.common.BaseViewModel, androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        C0135a c0135a = this.compositeDisposable;
        if (c0135a != null) {
            c0135a.m317d();
        }
        if (this.dataSourceMutableLiveData.getValue() != null) {
            this.dataSourceMutableLiveData.getValue().release();
        }
    }

    public void onStart() {
        this.compositeDisposable.mo316c(C1369o.m2315l(getUpdateLibraryObserver(), null).m32279j(new C0638a(6), new C11497D0().m15767a()));
        loadData();
    }

    public void onUpdateLibraryEvent(UpdateLibraryEvent updateLibraryEvent) {
        int i10 = updateLibraryEvent.f38354a;
        if (i10 == 19) {
            updateRefreshLoader((int) ((C25288b) updateLibraryEvent).f86766d);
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

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryShowsDetailViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C12611b extends AbstractC6205a<UpdateLibraryEvent> {
        public C12611b() {
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(Object obj) {
            LibraryShowsDetailViewModel.this.onUpdateLibraryEvent((UpdateLibraryEvent) obj);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onStart$0(Boolean bool) throws Throwable {
    }
}
