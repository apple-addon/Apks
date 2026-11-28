package com.apple.android.music.library;

import D1.v;
import F9.o;
import Hh.i;
import I3.C1300v;
import I3.C1301w;
import I3.C1302x;
import I3.F;
import J3.A;
import J3.B;
import J4.C1415j0;
import J4.C1420k0;
import J4.P2;
import Mh.n;
import Nj.C1699g;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Pair;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.D0;
import com.apple.android.music.common.w0;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import com.apple.android.music.library.model.LibraryViewModel;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.model.subscription.MusicReason;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.utils.f1;
import com.apple.android.music.viewmodel.DisposableEventObservable;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import p120f9.g;
import p202ja.C5106b0;
import p202ja.C5112e0;
import p202ja.Y;
import p202ja.a1;
import p522zh.j;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class LibraryPrimaryViewModel extends LibraryBaseViewModel {
    private static final int LIBRARY_PROGRESS_BANNER_ITEM_POSITION = 1;
    private static final String TAG = "LibraryPrimaryViewModel";
    private Ah.b cloudEventDisposable;
    private g dataSource;
    private boolean enabledStateOfShows;
    private p120f9.a headersListDataSource;
    private volatile List<CommonHeaderCollectionItem> headersListViewModel;
    private boolean ignoreAllLibraryImportUpdates;
    private boolean isDownloadsEmpty;
    private boolean isLibraryEmpty;
    private boolean isUserEnabled;
    private Pair<Integer, CollectionItemView> libraryLoadingEventToItemPair;
    private Map<LibrarySections, CommonHeaderCollectionItem> librarySectionItemsMap;
    private LibraryViewModel libraryViewModel;
    private volatile CopyOnWriteArrayList<LibrarySections> originaLibrarySections;
    protected l recentsQueryResult;
    protected l recentsQueryResultToRelease;
    private Ah.b refreshHeadersDisposable;
    private List<Pair<Integer, Boolean>> userSelectedPositionToEnabledList;
    private boolean userStatusUpdatedDirtyFlag;
    private Ah.a compositeDisposable = new Ah.a();
    private int playlistTrackCount = 0;
    private boolean upsellMode = false;
    private boolean shouldRefreshLibraryOnRevisionUpdate = false;
    private int svQueryResultVersionNumber = 0;
    private boolean forceRequeryRecentlyDownloads = false;
    private MutableLiveData<Boolean> recyclerViewVisibleLiveData = new MutableLiveData<>();
    private MutableLiveData<Boolean> progressLoaderLiveData = new MutableLiveData<>();
    private MutableLiveData<Boolean> offlineFeedbackVisibleLiveData = new MutableLiveData<>();
    private MutableLiveData<Boolean> refreshLayoutIsRefreshingMutableLiveData = new MutableLiveData<>();
    private MutableLiveData<Boolean> refreshLayoutEnabledLiveData = new MutableLiveData<>();
    private MutableLiveData<Integer> indexForLeftRightSpacingLiveData = new MutableLiveData<>();
    private MutableLiveData<Integer> viewPagerTabsColorLiveData = new MutableLiveData<>();
    private MutableLiveData<f<g>> mainDataSourceMutableLiveData = new MutableLiveData<>();
    private MutableLiveData<f<p120f9.a>> headerSourceMutableLiveData = new MutableLiveData<>();
    private MutableLiveData<String> headerLinkTextLiveData = new MutableLiveData<>();
    private MutableLiveData<Boolean> canViewLibraryLiveData = new MutableLiveData<>();
    private MutableLiveData<Boolean> isEditButtonEnabledLiveData = new MutableLiveData<>();
    private p522zh.l backgroundWorkerThread = Wh.a.f25060a;
    private DisposableEventObservable<Boolean> shouldFinishAppLiveData = new DisposableEventObservable<>();

    /* JADX INFO: compiled from: MusicApp */
    public class a extends CommonHeaderCollectionItem {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LibrarySections f43726a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Drawable drawable, LibrarySections librarySections) {
            super(str, drawable);
            this.f43726a = librarySections;
            setInLibrary(librarySections.isEnabled());
        }

        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final int getPosition() {
            return this.f43726a.getPosition();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f43727e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f43728f;

        public b(String str, String str2) {
            this.f43727e = str;
            this.f43728f = str2;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getDescription() {
            return this.f43728f;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getTitle() {
            return this.f43727e;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Dh.f<Boolean, Boolean, Boolean, Boolean, Boolean> {
        public c() {
        }

        @Override // Dh.f
        public final Boolean a(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) throws Throwable {
            Boolean bool5 = bool;
            Boolean bool6 = bool2;
            LibraryPrimaryViewModel libraryPrimaryViewModel = LibraryPrimaryViewModel.this;
            libraryPrimaryViewModel.isLibraryEmpty = bool5 != null && bool5.booleanValue();
            libraryPrimaryViewModel.isDownloadsEmpty = bool6 != null && bool6.booleanValue();
            if (!libraryPrimaryViewModel.isTablet() && libraryPrimaryViewModel.isDownloadedMusicMode() && libraryPrimaryViewModel.isDownloadsEmpty) {
                libraryPrimaryViewModel.shouldFinishAppLiveData.postValue(Boolean.TRUE);
            }
            return Boolean.valueOf(bool5 == null || bool5.booleanValue());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements Dh.e<List<LibrarySections>> {
        public d() {
        }

        @Override // Dh.e
        public final void accept(List<LibrarySections> list) throws Throwable {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(list);
            LibraryPrimaryViewModel libraryPrimaryViewModel = LibraryPrimaryViewModel.this;
            libraryPrimaryViewModel.originaLibrarySections = copyOnWriteArrayList;
            libraryPrimaryViewModel.updatePage(libraryPrimaryViewModel.recentsQueryResult, libraryPrimaryViewModel.originaLibrarySections, false);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends BaseCollectionItemView {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f43731a = -1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f43732b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f43733c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f43734d = true;

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
        public final int getContentType() {
            return 40;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final float getProgress() {
            return this.f43731a;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final boolean isAvailable() {
            return this.f43732b;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final boolean isDownloaded() {
            return this.f43734d;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final boolean isInLibrary() {
            return this.f43733c;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final void setInLibrary(boolean z10) {
            this.f43733c = z10;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final void setProgress(float f10) {
            this.f43731a = f10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f43735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final w0 f43736b;

        public f(w0 w0Var, boolean z10) {
            this.f43735a = z10;
            this.f43736b = w0Var;
        }
    }

    private void addLoadingBanner(CollectionItemView collectionItemView) {
        g gVar = this.dataSource;
        gVar.f58058y.f42691b = true;
        gVar.k(1, collectionItemView);
    }

    private m<Boolean> checkForEmptyLibraryObs() {
        Mh.m mVarI = LibraryQueryHelper.isLibraryEmpty(isDownloadedMusicMode(), getCurrentLibraryState()).i(this.backgroundWorkerThread);
        LibrarySections librarySections = LibrarySections.MUSICVIDEOS;
        LibraryState currentLibraryState = getCurrentLibraryState();
        LibraryState libraryState = LibraryState.DOWNLOADED_MUSIC;
        return m.n(mVarI, LibraryQueryHelper.isEntityEmpty(LibrarySections.DOWNLOADED, getCurrentLibraryState() == libraryState).i(this.backgroundWorkerThread), LibraryQueryHelper.isEntityEmpty(LibrarySections.SHOWS, getCurrentLibraryState() == libraryState).i(this.backgroundWorkerThread), LibraryQueryHelper.isEntityEmpty(librarySections, currentLibraryState == libraryState).i(this.backgroundWorkerThread), new c());
    }

    private CollectionItemView createBaseCollectionItemView(String str, String str2, float f10) {
        return new b(str, str2);
    }

    private void createDataSourceForPage(l lVar, List<LibrarySections> list, boolean z10) {
        l lVar2;
        g gVar;
        enableRefreshLayout(getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES);
        this.progressLoaderLiveData.postValue(Boolean.FALSE);
        getCurrentLibraryState();
        this.headersListViewModel = getMostRecentSectionItems(list);
        if (isTablet()) {
            generateHeadersListDataSource(this.headersListViewModel);
            notifyHeaderChanged(this.headersListDataSource);
        } else {
            String string = getString(LibrarySections.SHOWS.getTitleResourceId());
            Iterator<CommonHeaderCollectionItem> it = this.headersListViewModel.iterator();
            while (it.hasNext()) {
                if (string.equals(it.next().getTitle())) {
                    this.enabledStateOfShows = true;
                }
            }
            generateHeadersListDataSource(this.headersListViewModel);
            if (lVar != null || (gVar = this.dataSource) == null) {
                if (isDownloadedMusicMode()) {
                    Context context = getContext();
                    p120f9.a aVar = this.headersListDataSource;
                    g gVar2 = this.dataSource;
                    lVar2 = lVar;
                    this.dataSource = new g(context, lVar2, aVar, gVar2 != null ? gVar2.f58058y : null, R.string.recently_downloaded);
                } else {
                    lVar2 = lVar;
                    Context context2 = getContext();
                    p120f9.a aVar2 = this.headersListDataSource;
                    g gVar3 = this.dataSource;
                    this.dataSource = new g(context2, lVar2, aVar2, gVar3 != null ? gVar3.f58058y : null);
                }
            } else {
                gVar.t(this.headersListDataSource);
                lVar2 = lVar;
            }
            g gVar4 = this.dataSource;
            gVar4.f58052f.f42691b = false;
            gVar4.f58051e.f42691b = !isDownloadedMusicMode();
            this.headersListDataSource.getClass();
            this.dataSource.f58051e.f42691b = !isDownloadedMusicMode();
            this.dataSource.v(getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES);
            this.dataSource.f58057x = isAddMusicToPlaylistMode();
            this.indexForLeftRightSpacingLiveData.postValue(Integer.valueOf(this.dataSource.r()));
            notifyAllDataChanged(this.dataSource, z10);
            if (isDownloadedMusicMode() && (lVar2 == null || this.dataSource.getItemCount() == 0)) {
                this.shouldFinishAppLiveData.postValue(Boolean.TRUE);
                return;
            }
        }
        this.isEditButtonEnabledLiveData.postValue(Boolean.TRUE);
    }

    private void enableRefreshLayout(boolean z10) {
        Objects.toString(getCurrentLibraryState());
        isAddMusicToPlaylistMode();
        if (!z10) {
            this.refreshLayoutEnabledLiveData.postValue(Boolean.valueOf(z10));
        } else {
            if (getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES || !Y.g() || isAddMusicToPlaylistMode()) {
                return;
            }
            this.refreshLayoutEnabledLiveData.postValue(Boolean.valueOf(z10));
        }
    }

    private p120f9.a generateHeadersListDataSource(List<CommonHeaderCollectionItem> list) {
        if (isTablet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new CommonHeaderCollectionItem(getContext().getString(R.string.recently_added).toUpperCase()));
            arrayList.addAll(list);
            this.headersListDataSource = new p120f9.a(arrayList);
        } else {
            this.headersListDataSource = new p120f9.a(list);
        }
        return this.headersListDataSource;
    }

    private ArrayList<CommonHeaderCollectionItem> generateHeadersListViewModel(List<LibrarySections> list) {
        ArrayList<CommonHeaderCollectionItem> arrayList = new ArrayList<>(list.size());
        Iterator<LibrarySections> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(getLibrarySectionItem(it.next()));
        }
        return arrayList;
    }

    private int getEditPlaylistSessionId() {
        return 0;
    }

    private String getLibrarySectionId(LibrarySections librarySections) {
        return librarySections == LibrarySections.MADEFORYOU ? LibrarySections.MADE_FOR_YOU_TARGET_ID : librarySections.getPlayActivityFeatureName();
    }

    private CommonHeaderCollectionItem getLibrarySectionItem(LibrarySections librarySections) {
        if (this.librarySectionItemsMap == null) {
            this.librarySectionItemsMap = new HashMap();
        }
        if (this.librarySectionItemsMap.containsKey(librarySections)) {
            CommonHeaderCollectionItem commonHeaderCollectionItem = this.librarySectionItemsMap.get(librarySections);
            commonHeaderCollectionItem.setInLibrary(librarySections.isEnabled());
            return commonHeaderCollectionItem;
        }
        String string = getContext().getResources().getString(librarySections.getTitleResourceId());
        if (isTablet()) {
            string = string.toUpperCase();
        }
        a aVar = new a(string, getContext().getResources().getDrawable(librarySections.getIconResource()), librarySections);
        aVar.setId(getLibrarySectionId(librarySections));
        this.librarySectionItemsMap.put(librarySections, aVar);
        return aVar;
    }

    private CollectionItemView getLoadingStatusItem(UpdateLibraryEvent updateLibraryEvent) {
        Pair<Integer, CollectionItemView> pair = this.libraryLoadingEventToItemPair;
        if (pair != null) {
            int iIntValue = ((Integer) pair.first).intValue();
            int i10 = updateLibraryEvent.f37761a;
            if (iIntValue == i10) {
                CollectionItemView collectionItemView = (CollectionItemView) this.libraryLoadingEventToItemPair.second;
                if (21 != i10 && 22 != i10) {
                    return collectionItemView;
                }
                p492y6.c cVar = (p492y6.c) updateLibraryEvent;
                float f10 = cVar.f84881d;
                float f11 = cVar.f84882e;
                collectionItemView.setProgress(f11 > 0.0f ? (f10 * 100.0f) / f11 : 0.0f);
                return collectionItemView;
            }
        }
        CollectionItemView newLibraryLoadingStatusItem = getNewLibraryLoadingStatusItem(updateLibraryEvent);
        this.libraryLoadingEventToItemPair = new Pair<>(Integer.valueOf(updateLibraryEvent.f37761a), newLibraryLoadingStatusItem);
        return newLibraryLoadingStatusItem;
    }

    private List<CommonHeaderCollectionItem> getMostRecentSectionItems(List<LibrarySections> list) {
        if (getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES) {
            LibraryState state = getCurrentLibraryState();
            Y y10 = Y.f60604a;
            kotlin.jvm.internal.l.g(state, "state");
            Xj.c cVar = Nj.Y.f13596a;
            List<LibrarySections> list2 = (List) C1699g.d(Xj.b.f26480b, new C5112e0(state, null));
            if (list2 != null) {
                list = list2;
            }
        }
        if (isTablet()) {
            list.remove(LibrarySections.DOWNLOADED);
        }
        if (!MediaPlaybackPreferences.getInstance().areMusicVideosAllowed()) {
            list.remove(LibrarySections.MUSICVIDEOS);
        }
        this.originaLibrarySections = new CopyOnWriteArrayList<>(list);
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<LibrarySections> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(getLibrarySectionItem(it.next()));
        }
        return arrayList;
    }

    private CollectionItemView getNewLibraryLoadingStatusItem(UpdateLibraryEvent updateLibraryEvent) {
        int i10 = updateLibraryEvent.f37761a;
        if (i10 == -1) {
            CollectionItemView collectionItemViewCreateBaseCollectionItemView = createBaseCollectionItemView(getString(R.string.library_banner_update_not_connection), getString(R.string.library_error_common_desc), -1.0f);
            if (collectionItemViewCreateBaseCollectionItemView != null) {
                e eVar = (e) collectionItemViewCreateBaseCollectionItemView;
                eVar.f43732b = false;
                eVar.f43734d = false;
            }
            return collectionItemViewCreateBaseCollectionItemView;
        }
        if (i10 == 4) {
            return createBaseCollectionItemView(getString(R.string.library_loading_validation_message), getString(R.string.library_error_common_desc), -1.0f);
        }
        if (i10 == 50) {
            return createBaseCollectionItemView(getString(R.string.library_banner_update_sync_error), getString(R.string.library_error_common_desc), -1.0f);
        }
        if (i10 == 30 || i10 == 31) {
            return null;
        }
        switch (i10) {
            case 61:
            case 62:
            case 63:
                return createBaseCollectionItemView(getString(R.string.library_banner_update_almost_done), getString(R.string.library_error_common_desc), -1.0f);
            default:
                return createBaseCollectionItemView(getString(R.string.library_banner_update_downloading_playlist), getString(R.string.library_error_common_desc), -1.0f);
        }
    }

    private m<l> getRecentsQuerySingle() {
        l lVar;
        l lVar2;
        if (getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES && (lVar2 = this.recentsQueryResult) != null && !lVar2.h()) {
            return m.g(this.recentsQueryResult).i(this.backgroundWorkerThread);
        }
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return m.e(new Throwable(B.a(new StringBuilder(), TAG, " : getRecentsQuerySingle: MediaLibrary is null")));
        }
        com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
        int iQ0 = (int) aVar.q0();
        if (getCurrentLibraryState() == LibraryState.DOWNLOADED_MUSIC) {
            long jA0 = aVar.a0();
            l lVar3 = this.recentsQueryResult;
            if (jA0 > (lVar3 != null ? lVar3.k() : Long.MAX_VALUE)) {
                this.forceRequeryRecentlyDownloads = true;
            }
        }
        Objects.toString(getCurrentLibraryState());
        Objects.toString(getPreviousLibraryStateObserved());
        if (!this.forceRequeryRecentlyDownloads && iQ0 != 0 && this.svQueryResultVersionNumber == iQ0 && (lVar = this.recentsQueryResult) != null && !lVar.h() && getPreviousLibraryStateObserved() == getCurrentLibraryState()) {
            isDownloadedMusicMode();
            return m.g(this.recentsQueryResult).i(this.backgroundWorkerThread);
        }
        isDownloadedMusicMode();
        this.forceRequeryRecentlyDownloads = false;
        if (isDownloadedMusicMode()) {
            setPreviousLibraryStateObserved(getCurrentLibraryState());
            return new LibraryQueryHelper(isDownloadedMusicMode()).getLibraryRecentlyDownloaded(getCurrentLibraryState()).i(this.backgroundWorkerThread);
        }
        setPreviousLibraryStateObserved(getCurrentLibraryState());
        return new LibraryQueryHelper(isDownloadedMusicMode()).getLibraryRecentlyAdded(getCurrentLibraryState()).i(this.backgroundWorkerThread);
    }

    private m<List<LibrarySections>> getSectionHeaderListSingle(List<LibrarySections> list) {
        return (isTablet() && getCurrentLibraryState() == LibraryState.DOWNLOADED_MUSIC && list != null) ? m.g(list) : new LibraryQueryHelper(false).getSectionsToShow(list, getCurrentLibraryState()).i(this.backgroundWorkerThread);
    }

    private boolean ignoreUpdateEvent(UpdateLibraryEvent updateLibraryEvent) {
        int i10;
        return getCurrentLibraryState() == LibraryState.DOWNLOADED_MUSIC || (i10 = updateLibraryEvent.f37761a) == 0 || i10 == 1 || i10 == 2 || i10 == 3 || i10 == 10 || i10 == 60 || i10 == 101 || i10 == 19 || i10 == 20;
    }

    private void initBanner(CollectionItemView collectionItemView, UpdateLibraryEvent updateLibraryEvent) {
        int i10 = updateLibraryEvent.f37761a;
        if (i10 == 50 && collectionItemView != null) {
            e eVar = (e) collectionItemView;
            eVar.f43732b = true;
            eVar.f43734d = false;
        }
        if (i10 != 4 || collectionItemView == null) {
            return;
        }
        e eVar2 = (e) collectionItemView;
        eVar2.f43732b = false;
        eVar2.f43734d = true;
    }

    private void initializeEmptyLibraryPage() {
        enableRefreshLayout(false);
        l lVar = this.recentsQueryResult;
        if (lVar != null && lVar.getItemCount() > 0) {
            l lVar2 = this.recentsQueryResultToRelease;
            if (lVar2 != null) {
                lVar2.release();
            }
            this.recentsQueryResultToRelease = this.recentsQueryResult;
            this.recentsQueryResult = null;
        }
        if (getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES && this.originaLibrarySections != null) {
            Y.r(this.originaLibrarySections, getCurrentLibraryState());
        }
        this.headersListViewModel = getMostRecentSectionItems(getUserSelectedSectionHeaders());
        if (isTablet()) {
            this.recyclerViewVisibleLiveData.postValue(Boolean.FALSE);
            updatePage(null, isTablet());
        } else if (this.userStatusUpdatedDirtyFlag) {
            l lVar3 = this.recentsQueryResultToRelease;
            if (lVar3 != null) {
                lVar3.release();
            }
            updatePage(null, isTablet());
        }
        updatePage(null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isTablet() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return f1.j(AppleMusicApplication.a.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initializePage$5(Boolean bool) throws Throwable {
        if (bool.booleanValue()) {
            initializeEmptyLibraryPage();
        } else {
            removeEmptyState();
            loadEntirePageContent();
        }
        hideProgressBars();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    public /* synthetic */ Boolean lambda$loadEntirePageContent$6(l lVar, List list) throws Throwable {
        boolean z10 = true;
        if (lVar == null || lVar.h()) {
            l lVar2 = this.recentsQueryResult;
            if (lVar2 == null || lVar2.l() == lVar.l()) {
                z10 = false;
            }
        } else {
            l lVar3 = this.recentsQueryResult;
            if (lVar != lVar3) {
                this.recentsQueryResultToRelease = lVar3;
                this.recentsQueryResult = lVar;
                int iL = lVar.l();
                this.svQueryResultVersionNumber = iL;
                enableRefreshLayout(iL > 0);
            } else {
                z10 = false;
            }
        }
        this.originaLibrarySections = new CopyOnWriteArrayList<>(list);
        if (getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES) {
            Y.r(this.originaLibrarySections, getCurrentLibraryState());
        }
        Objects.toString(this.dataSource);
        if (!isTablet() && (this.dataSource == null || this.userStatusUpdatedDirtyFlag)) {
            l lVar4 = this.recentsQueryResultToRelease;
            if (lVar4 != null) {
                lVar4.release();
            }
            this.userStatusUpdatedDirtyFlag = false;
        }
        this.progressLoaderLiveData.postValue(Boolean.FALSE);
        updatePage(lVar, this.originaLibrarySections, z10);
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$loadEntirePageContent$7(Throwable th2) throws Throwable {
        th2.toString();
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j lambda$onStart$9(Boolean bool) throws Throwable {
        return ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).f37788r.i(this.backgroundWorkerThread);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refresh$0(SVMediaError sVMediaError) throws Throwable {
        this.isRefreshingLibrary = false;
        this.refreshLayoutIsRefreshingMutableLiveData.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refresh$1(Throwable th2) throws Throwable {
        this.isRefreshingLibrary = false;
        this.refreshLayoutIsRefreshingMutableLiveData.postValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$refreshHeaders$2() throws Exception {
        return getMostRecentSectionItems(getUserSelectedSectionHeaders());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshHeaders$3(List list) throws Throwable {
        this.headersListViewModel = list;
        generateHeadersListDataSource(this.headersListViewModel);
        notifyHeaderChanged(this.headersListDataSource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$refreshRecentlyAddedOnly$11(l lVar) throws Throwable {
        if (lVar == null || lVar.h()) {
            return;
        }
        Context context = getContext();
        p120f9.a aVar = this.headersListDataSource;
        g gVar = this.dataSource;
        g gVar2 = new g(context, lVar, aVar, gVar == null ? null : gVar.f58058y);
        this.dataSource = gVar2;
        gVar2.f58051e.f42691b = !isDownloadedMusicMode();
        this.dataSource.v(getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES);
        this.indexForLeftRightSpacingLiveData.postValue(Integer.valueOf(this.dataSource.r()));
    }

    private void loadEntirePageContent() {
        Objects.toString(getCurrentLibraryState());
        if (this.mainDataSourceMutableLiveData.getValue() == null) {
            this.progressLoaderLiveData.postValue(Boolean.TRUE);
        }
        m<l> recentsQuerySingle = getRecentsQuerySingle();
        Mh.m mVarI = getSectionHeaderListSingle(getUserSelectedSectionHeaders()).i(this.backgroundWorkerThread);
        P2 p8 = new P2(this);
        recentsQuerySingle.getClass();
        this.compositeDisposable.c(new n(m.m(recentsQuerySingle, mVarI, p8), new Hd.a(6)).j(new Hd.b(7), new D0().a()));
    }

    private void notifyAllDataChanged(g gVar) {
        notifyAllDataChanged(gVar, false);
    }

    private void notifyHeaderChanged(p120f9.a aVar) {
        notifyHeaderChanged(aVar, false);
    }

    private void removeLoadingBanner() {
        this.dataSource.removeItemAt(1);
    }

    private void repairLibrarySections() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.userSelectedPositionToEnabledList.size(); i10++) {
            arrayList.add((Integer) this.userSelectedPositionToEnabledList.get(i10).first);
        }
        for (LibrarySections librarySections : LibrarySections.values()) {
            if (!arrayList.contains(Integer.valueOf(librarySections.getPosition()))) {
                librarySections.toString();
                librarySections.getPosition();
                librarySections.setEnabled(true);
                this.userSelectedPositionToEnabledList.add(new Pair<>(Integer.valueOf(librarySections.getPosition()), Boolean.TRUE));
            }
        }
        Y.y(this.userSelectedPositionToEnabledList);
    }

    private boolean shouldRegisterCloudServiceUpdateListener() {
        if (isTablet()) {
            return false;
        }
        Ah.b bVar = this.cloudEventDisposable;
        return bVar == null || bVar.e();
    }

    private boolean shouldShowDownloadedLibrarySection(LibrarySections librarySections) {
        if ((getCurrentLibraryState() != LibraryState.NORMAL && getCurrentLibraryState() != LibraryState.DOWNLOADED_MUSIC) || librarySections != LibrarySections.DOWNLOADED) {
            return false;
        }
        Y.f60604a.getClass();
        return (((Boolean) Y.j().d(Y.f60606c, Boolean.FALSE)).booleanValue() || this.isDownloadsEmpty || this.isLibraryEmpty) ? false : true;
    }

    private void updatePage(l lVar, boolean z10) {
        createDataSourceForPage(lVar, getUserSelectedSectionHeaders(getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES), z10);
    }

    private void updatePageForEditMode() {
        getSectionHeaderListSingle(getUserSelectedSectionHeaders()).i(this.backgroundWorkerThread).j(new d(), Fh.a.f4432e);
    }

    private void updatePersistedSections() {
        w0 w0Var = this.dataSource.f58053g;
        if ((!(w0Var instanceof p120f9.a) ? null : (p120f9.a) w0Var) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        w0 w0Var2 = this.dataSource.f58053g;
        Iterator it = ((ArrayList) (w0Var2 instanceof p120f9.a ? (p120f9.a) w0Var2 : null).o()).iterator();
        while (it.hasNext()) {
            arrayList.add(LibrarySections.getItemAtPosition(((Integer) it.next()).intValue()));
        }
        Y.r(arrayList, LibraryState.NORMAL);
    }

    public void commitChangesToLibraryHeader() {
        w0 w0Var = this.dataSource.f58053g;
        ArrayList arrayListN = (!(w0Var instanceof p120f9.a) ? null : (p120f9.a) w0Var).n();
        this.userSelectedPositionToEnabledList = arrayListN;
        Y.y(arrayListN);
        updatePersistedSections();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0048  */
    public void configurePageTopUI() {
        if (A.b.g()) {
            Qb.a.f15781a.getClass();
            if (!Qb.a.j()) {
                enableRefreshLayout(false);
            } else if (Y.g() && (isDownloadedMusicMode() || isAddMusicToPlaylistMode())) {
                refreshActionBarTitle();
                this.viewPagerTabsColorLiveData.postValue(Integer.valueOf(R.color.secondary_background_color));
            } else {
                refreshActionBarTitle();
                enableRefreshLayout(true);
                this.viewPagerTabsColorLiveData.postValue(Integer.valueOf(R.color.background_color));
            }
        } else {
            enableRefreshLayout(false);
        }
        updateViewLibraryStatus();
        if (v.e().a().isLoggedIn()) {
            return;
        }
        Qb.a.f15781a.getClass();
        if (Qb.a.j()) {
            return;
        }
        enableRefreshLayout(false);
    }

    public MutableLiveData<Boolean> getCanViewLibraryLiveData() {
        return this.canViewLibraryLiveData;
    }

    public LibraryState getCurrentLibraryState() {
        return this.libraryViewModel.getLibraryStateLiveData().getValue();
    }

    public int getEditPlaylistSessionTrackCount() {
        J6.f playlistSession = getPlaylistSession();
        if (playlistSession == null) {
            return 0;
        }
        return playlistSession.numOfItems();
    }

    public MutableLiveData<String> getHeaderLinkTextLiveData() {
        return this.headerLinkTextLiveData;
    }

    public MutableLiveData<f<p120f9.a>> getHeaderSourceMutableLiveData() {
        return this.headerSourceMutableLiveData;
    }

    public MutableLiveData<Integer> getIndexForLeftRightSpacingLiveData() {
        return this.indexForLeftRightSpacingLiveData;
    }

    public MutableLiveData<Boolean> getIsEditButtonEnabledLiveData() {
        return this.isEditButtonEnabledLiveData;
    }

    public MutableLiveData<f<g>> getMainDataSourceMutableLiveData() {
        return this.mainDataSourceMutableLiveData;
    }

    public List<LibrarySections> getOriginaLibrarySections() {
        return this.originaLibrarySections;
    }

    public J6.f getPlaylistSession() {
        return (J6.f) this.activityLevelAttributesReaderWriterInterface.getAttributeValue(32, J6.f.class);
    }

    public int getPlaylistTrackCount() {
        return this.playlistTrackCount;
    }

    public LibraryState getPreviousLibraryStateObserved() {
        return this.libraryViewModel.getPreviousLibraryStateObserved();
    }

    public MutableLiveData<Boolean> getProgressLoaderLiveData() {
        return this.progressLoaderLiveData;
    }

    public MutableLiveData<Boolean> getRecyclerViewVisibleLiveData() {
        return this.recyclerViewVisibleLiveData;
    }

    public MutableLiveData<Boolean> getRefreshLayoutEnabledLiveData() {
        return this.refreshLayoutEnabledLiveData;
    }

    public MutableLiveData<Boolean> getRefreshLayoutIsRefreshingMutableLiveData() {
        return this.refreshLayoutIsRefreshingMutableLiveData;
    }

    public DisposableEventObservable<Boolean> getShouldFinishAppLiveData() {
        return this.shouldFinishAppLiveData;
    }

    public List<LibrarySections> getUserSelectedSectionHeaders() {
        return getUserSelectedSectionHeaders(false);
    }

    public MutableLiveData<Integer> getViewPagerTabsColorLiveData() {
        return this.viewPagerTabsColorLiveData;
    }

    public void hideEditModeState() {
        this.headerLinkTextLiveData.postValue(getString(R.string.headers_edit));
        enableRefreshLayout(true);
        g gVar = this.dataSource;
        if (gVar == null) {
            return;
        }
        w0 w0Var = gVar.f58053g;
        if ((!(w0Var instanceof p120f9.a) ? null : (p120f9.a) w0Var) == null) {
            return;
        }
        updateDataSourceForEditMode();
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void hideRefreshAnimation() {
        this.refreshLayoutIsRefreshingMutableLiveData.postValue(Boolean.FALSE);
    }

    public void ignoreAllLibraryImportUpdates(boolean z10) {
        this.ignoreAllLibraryImportUpdates = z10;
        refreshLoadingStatusBanner(new UpdateLibraryEvent(0));
    }

    public void initUI() {
        configurePageTopUI();
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        Qb.a.f15781a.getClass();
        this.isUserEnabled = Qb.a.h();
        boolean zG = A.b.g();
        boolean z10 = this.isUserEnabled;
        if (!zG || !z10) {
            if (a1.h() == MusicReason.INVALID_TOKEN) {
                showExpiredTokenErrorView();
                showErrorView(false);
                return;
            }
            Y.x(false);
            hideProgressBars();
            if (!this.upsellMode) {
                showUpsellContent();
                return;
            } else {
                Objects.toString(this.dataSource);
                updateSubscriptionUpsellButton();
                return;
            }
        }
        if (mediaLibraryD0 == null) {
            showErrorView((SVMediaError.a) null);
            return;
        }
        com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
        if (aVar.f37782k != null && !aVar.E()) {
            aVar.f37782k.code().name();
            SVMediaError.a aVarCode = aVar.f37782k.code();
            SVMediaError.a aVar2 = SVMediaError.a.DeviceOutOfMemory;
            if (aVarCode == aVar2) {
                showErrorView(aVar2);
                return;
            } else if (aVar.f37782k.code() == SVMediaError.a.Unknown) {
                showErrorView(aVar.f37782k.code());
                return;
            } else {
                showErrorView(false);
                return;
            }
        }
        if (o.t()) {
            Objects.toString(aVar.f37779h);
            hideProgressBars();
            showContent();
            Y.x(true);
            return;
        }
        Objects.toString(getLatestUpdateEvent());
        if (!canLoadContent()) {
            showContent();
            return;
        }
        MutableLiveData<Boolean> mutableLiveData = this.libraryProgressLoaderVisibileLiveData;
        Boolean bool = Boolean.TRUE;
        mutableLiveData.postValue(bool);
        this.libraryProgressLoaderisIndeterminateLiveData.postValue(bool);
        if (getLatestUpdateEvent() == null) {
            updateMainLoader(true, getStatusTextToDisplay(aVar.f37779h), 0);
        } else {
            updateMainLoaderWithEvent(getLatestUpdateEvent());
        }
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void initializePage() {
        this.compositeDisposable.c(checkForEmptyLibraryObs().j(new F(this, 6), new D0().a()));
    }

    public boolean isAddMusicToPlaylistMode() {
        if (this.activityLevelAttributesReaderWriterInterface == null) {
            return false;
        }
        return LibraryStateInterpretor.generateState(getCurrentLibraryState()).isAddMusicMode();
    }

    public boolean isDownloadedMusicMode() {
        if (this.activityLevelAttributesReaderWriterInterface == null) {
            return false;
        }
        return LibraryStateInterpretor.generateState(getCurrentLibraryState()).isDownloadMode();
    }

    public boolean needsUpdate() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (this.shouldRefreshLibraryOnRevisionUpdate) {
            return true;
        }
        int i10 = this.svQueryResultVersionNumber;
        return (i10 == 0 || mediaLibraryD0 == null || ((long) i10) == ((com.apple.android.medialibrary.library.a) mediaLibraryD0).q0()) ? false : true;
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel, androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        Ah.a aVar = this.compositeDisposable;
        if (aVar != null) {
            aVar.d();
        }
        g gVar = this.dataSource;
        if (gVar != null) {
            gVar.release();
        }
        l lVar = this.recentsQueryResult;
        if (lVar != null) {
            lVar.release();
        }
        l lVar2 = this.recentsQueryResultToRelease;
        if (lVar2 != null) {
            lVar2.release();
            this.recentsQueryResultToRelease = null;
        }
        this.compositeDisposable.d();
    }

    /* JADX INFO: renamed from: onCloudServiceUpdate, reason: merged with bridge method [inline-methods] */
    public void lambda$onStart$10(p452w6.c cVar) {
        boolean zNeedsUpdate = needsUpdate();
        if (cVar.f80338a.equals(w6.c.a.REVISION_NUMBER_UPDATE) && zNeedsUpdate) {
            this.shouldRefreshLibraryOnRevisionUpdate = false;
            initializePage();
        }
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void onMediaLibraryStateUpdate(MediaLibrary.MediaLibraryState mediaLibraryState) {
        if (this.upsellMode) {
            this.upsellMode = false;
            this.userStatusUpdatedDirtyFlag = true;
            initUI();
        }
    }

    public void onRemoveFromLibrarySuccessMLEvent(RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent) {
        this.shouldRefreshLibraryOnRevisionUpdate = true;
        if (canLoadContent()) {
            return;
        }
        initializePage();
    }

    public void onSetOfflineAvailableSuccessMLEvent(SetOfflineAvailableSuccessMLEvent setOfflineAvailableSuccessMLEvent) {
        boolean z10 = true;
        if (getCurrentLibraryState() != LibraryState.DOWNLOADED_MUSIC && (getCurrentLibraryState() != LibraryState.NORMAL || ((this.userSelectedPositionToEnabledList != null && !getUserSelectedSectionHeaders().contains(LibrarySections.DOWNLOADED)) || this.originaLibrarySections == null || this.originaLibrarySections.contains(LibrarySections.DOWNLOADED)))) {
            z10 = false;
        }
        if (z10) {
            initializePage();
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void onStart() {
        int i10;
        super.onStart();
        boolean z10 = false;
        this.upsellMode = false;
        Objects.toString(getCurrentLibraryState());
        Objects.toString(this.originaLibrarySections);
        if (this.originaLibrarySections == null || !(getCurrentLibraryState() == LibraryState.ADD_MUSIC_TO_PLAYLIST || getCurrentLibraryState() == LibraryState.ADD_MUSIC_TO_PLAYLIST_DOWNLOADED_MUSIC)) {
            if (shouldRegisterCloudServiceUpdateListener()) {
                i iVarJ = com.apple.android.medialibrary.library.a.f37767F.g(new C1301w(this, 2), Log.LOG_LEVEL_OFF).j(new C1302x(this, 4), new D0().a());
                this.cloudEventDisposable = iVarJ;
                this.compositeDisposable.c(iVarJ);
            }
            enableRefreshLayout(this.svQueryResultVersionNumber > 0);
            if (com.apple.android.medialibrary.library.a.d0() != null && ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady() && ((i10 = this.svQueryResultVersionNumber) == 0 || i10 != ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).q0())) {
                z10 = true;
            }
            g gVar = this.dataSource;
            if (gVar != null && gVar.f58052f.isEnabled()) {
                Qb.a.f15781a.getClass();
                if (Qb.a.h()) {
                    this.userStatusUpdatedDirtyFlag = true;
                } else if (z10) {
                    ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).q0();
                    initUI();
                    return;
                }
            } else if (z10 && !isTablet()) {
                ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).q0();
                initUI();
                return;
            }
            if (isTablet()) {
                if (this.headersListViewModel == null) {
                    initUI();
                    return;
                } else {
                    showContent();
                    return;
                }
            }
            if (this.recentsQueryResult == null) {
                initUI();
            } else {
                showContent();
            }
        }
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void onStop() {
        super.onStop();
        l lVar = this.recentsQueryResultToRelease;
        if (lVar != null) {
            lVar.release();
            this.recentsQueryResultToRelease = null;
        }
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void onUpdateLibraryEvent(UpdateLibraryEvent updateLibraryEvent) {
        super.onUpdateLibraryEvent(updateLibraryEvent);
        int i10 = updateLibraryEvent.f37761a;
        if (this.upsellMode) {
            this.upsellMode = false;
            this.userStatusUpdatedDirtyFlag = true;
            initUI();
        } else {
            if (this.dataSource == null || ignoreUpdateEvent(updateLibraryEvent)) {
                return;
            }
            refreshLoadingStatusBanner(updateLibraryEvent);
        }
    }

    public void parseArguments(Bundle bundle) {
        this.playlistTrackCount = bundle.getInt("intent_key_playlist_track_count", 0);
        setDefaultOfflineBannerVisibility(bundle.getBoolean("intent_key_show_offline_banner", false));
        if (isDownloadedMusicMode()) {
            this.offlineFeedbackVisibleLiveData.postValue(Boolean.TRUE);
        } else {
            this.offlineFeedbackVisibleLiveData.postValue(Boolean.FALSE);
        }
    }

    public void refresh() {
        int i10 = 3;
        if (com.apple.android.medialibrary.library.a.d0() == null || !((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady()) {
            this.refreshLayoutIsRefreshingMutableLiveData.postValue(Boolean.FALSE);
        } else {
            if (!canLoadContent()) {
                this.refreshLayoutIsRefreshingMutableLiveData.postValue(Boolean.FALSE);
                return;
            }
            this.isRefreshingLibrary = true;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            AppleMusicApplication.a.c().l(MediaLibrary.g.UserInitiatedPoll, new C1420k0(this, i10), new A6.e(this, i10));
        }
    }

    public void refreshHeaders() {
        Ah.b bVar = this.refreshHeadersDisposable;
        if (bVar != null) {
            bVar.dispose();
            this.compositeDisposable.a(this.refreshHeadersDisposable);
        }
        Hh.f fVarJ = new Mh.j(new Callable() { // from class: com.apple.android.music.library.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f43745a.lambda$refreshHeaders$2();
            }
        }).l(this.backgroundWorkerThread).i(p502yh.a.a()).j(new C1415j0(this, 2), new A(4));
        this.refreshHeadersDisposable = fVarJ;
        this.compositeDisposable.c(fVarJ);
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void refreshLoadingStatusBanner(UpdateLibraryEvent updateLibraryEvent) {
        g gVar;
        g gVar2 = this.dataSource;
        if (gVar2 == null) {
            return;
        }
        if (this.isRefreshingLibrary || this.ignoreAllLibraryImportUpdates) {
            if (gVar2 == null || !gVar2.f58058y.isEnabled()) {
                return;
            }
            removeLoadingBanner();
            notifyAllDataChanged(this.dataSource, true);
            return;
        }
        CollectionItemView loadingStatusItem = getLoadingStatusItem(updateLibraryEvent);
        initBanner(loadingStatusItem, updateLibraryEvent);
        StringBuilder sb2 = new StringBuilder("refreshStatusBanner at pos: 1, null? ");
        sb2.append(loadingStatusItem == null);
        p080dc.c.d("LPVM", sb2.toString(), true);
        if (loadingStatusItem == null && ((gVar = this.dataSource) == null || gVar.f58058y.isEnabled())) {
            removeLoadingBanner();
        } else {
            addLoadingBanner(loadingStatusItem);
        }
        notifyAllDataChanged(this.dataSource, true);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0016  */
    public void refreshRecentlyAddedOnly() {
        boolean z10;
        g gVar = this.dataSource;
        if (gVar == null) {
            return;
        }
        if (!this.shouldRefreshLibraryOnRevisionUpdate) {
            p120f9.b bVar = gVar.f58055j;
            z10 = (bVar != null ? bVar.getItemCount() : 0) == 0;
        }
        this.shouldRefreshLibraryOnRevisionUpdate = z10;
        getRecentsQuerySingle().j(new C1300v(this, 7), o.e());
    }

    public void setForceRequeryRecentlyDownloads(boolean z10) {
        this.forceRequeryRecentlyDownloads = z10;
    }

    public void setLibraryViewModel(LibraryViewModel libraryViewModel) {
        this.libraryViewModel = libraryViewModel;
    }

    public void setPreviousLibraryStateObserved(LibraryState libraryState) {
        this.libraryViewModel.setPreviousLibraryStateObserved(libraryState);
    }

    public void showLibraryEdit() {
        this.headerLinkTextLiveData.postValue(getString(R.string.library_edit_done));
        enableRefreshLayout(false);
        getUserSelectedSectionHeaders();
        updateDataSourceForEditMode();
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void showRefreshAnimation() {
        this.refreshLayoutIsRefreshingMutableLiveData.postValue(Boolean.TRUE);
    }

    public void showUpsellContent() {
        Qb.a.f15781a.getClass();
        boolean zK = Qb.a.k();
        if (isTablet()) {
            this.recyclerViewVisibleLiveData.postValue(Boolean.TRUE);
        }
        this.offlineFeedbackVisibleLiveData.postValue(Boolean.FALSE);
        enableRefreshLayout(false);
        this.upsellMode = true;
        hideProgressBars();
        g gVar = new g(getContext(), null, null, null);
        this.dataSource = gVar;
        gVar.f58052f.f42691b = true;
        gVar.l = zK;
        p080dc.c.d("LPVM", "upsellContent:carrier?" + zK, true);
        notifyAllDataChanged(this.dataSource);
        updateSubscriptionUpsellButton();
    }

    public void updateDataSourceForEditMode() {
        getUserSelectedSectionHeaders();
        g gVar = this.dataSource;
        if (gVar != null) {
            gVar.v(getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES);
        }
        if (isTablet()) {
            return;
        }
        updatePageForEditMode();
    }

    public void updateViewLibraryStatus() {
        if (A.b.g()) {
            Qb.a.f15781a.getClass();
            if (Qb.a.j()) {
                this.canViewLibraryLiveData.setValue(Boolean.TRUE);
                return;
            }
        }
        this.canViewLibraryLiveData.setValue(Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private List<LibrarySections> getUserSelectedSectionHeaders(boolean z10) {
        List list;
        List list2;
        List<Pair<Integer, Boolean>> list3;
        if (Y.f60602N) {
            list2 = Y.f60601M;
        } else {
            synchronized (Y.f60604a) {
                if (Y.f60602N) {
                    list = Y.f60601M;
                } else {
                    Xj.c cVar = Nj.Y.f13596a;
                    list = (List) C1699g.d(Xj.b.f26480b, new C5106b0(2, null));
                    Y.f60601M = list;
                    Y.f60602N = true;
                }
            }
            list2 = list;
        }
        this.userSelectedPositionToEnabledList = list2;
        if (!isTablet() && (list3 = this.userSelectedPositionToEnabledList) != null && list3.size() != LibrarySections.values().length) {
            repairLibrarySections();
        }
        Objects.toString(this.userSelectedPositionToEnabledList);
        if (this.userSelectedPositionToEnabledList == null) {
            ArrayList arrayList = new ArrayList(LibrarySections.values().length);
            Set<LibrarySections> defaultEnabledSections = LibrarySections.getDefaultEnabledSections(isTablet());
            for (LibrarySections librarySections : LibrarySections.values()) {
                if (!defaultEnabledSections.contains(librarySections)) {
                    librarySections.setEnabled(false);
                } else if (librarySections == LibrarySections.DOWNLOADED) {
                    if (z10 || this.isDownloadsEmpty || isDownloadedMusicMode()) {
                        librarySections.setEnabled(false);
                    } else if (!this.isDownloadsEmpty) {
                        librarySections.setEnabled(true);
                    }
                }
                if (getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
                    if (librarySections == LibrarySections.MADEFORYOU) {
                        librarySections.setEnabled(false);
                    }
                    arrayList.add(librarySections);
                } else if (librarySections.isEnabled()) {
                    arrayList.add(librarySections);
                }
            }
            return arrayList;
        }
        if (getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES) {
            ArrayList arrayList2 = new ArrayList(LibrarySections.values().length);
            for (Pair<Integer, Boolean> pair : this.userSelectedPositionToEnabledList) {
                LibrarySections itemAtPosition = LibrarySections.getItemAtPosition(((Integer) pair.first).intValue());
                itemAtPosition.setEnabled(((Boolean) pair.second).booleanValue());
                arrayList2.add(itemAtPosition);
            }
            return arrayList2;
        }
        ArrayList arrayList3 = new ArrayList(this.userSelectedPositionToEnabledList.size());
        for (Pair<Integer, Boolean> pair2 : this.userSelectedPositionToEnabledList) {
            LibrarySections itemAtPosition2 = LibrarySections.getItemAtPosition(((Integer) pair2.first).intValue());
            boolean z11 = getCurrentLibraryState() == LibraryState.NORMAL || getCurrentLibraryState() == LibraryState.DOWNLOADED_MUSIC;
            if ((z11 && ((Boolean) pair2.second).booleanValue()) || !z11) {
                itemAtPosition2.setEnabled(((Boolean) pair2.second).booleanValue());
                arrayList3.add(itemAtPosition2);
            } else if (itemAtPosition2 == LibrarySections.DOWNLOADED && shouldShowDownloadedLibrarySection(itemAtPosition2)) {
                itemAtPosition2.setEnabled(true);
                arrayList3.add(itemAtPosition2);
            }
        }
        return arrayList3;
    }

    private void notifyAllDataChanged(g gVar, boolean z10) {
        f<g> fVar = new f<>((g) gVar.mo18clone(), z10);
        getShowErrorLiveData().postValue(Boolean.FALSE);
        restoreDisplayOfflineBanner();
        this.mainDataSourceMutableLiveData.postValue(fVar);
        if (isTablet()) {
            notifyHeaderChanged(this.headersListDataSource, z10);
        }
    }

    private void notifyHeaderChanged(p120f9.a aVar, boolean z10) {
        if (aVar != null) {
            this.headerSourceMutableLiveData.postValue(new f<>((p120f9.a) aVar.mo18clone(), z10));
        }
        this.isEditButtonEnabledLiveData.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePage(l lVar, List<LibrarySections> list, boolean z10) {
        createDataSourceForPage(lVar, list, z10);
    }

    private void refreshActionBarTitle() {
    }

    private void updateSubscriptionUpsellButton() {
    }

    private void updateUpsellButton() {
    }

    public void updateHeaders() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$loadEntirePageContent$8(Boolean bool) throws Throwable {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$refreshHeaders$4(Throwable th2) throws Throwable {
    }
}
