package com.apple.android.music.library;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Pair;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.common.C12174w0;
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
import com.apple.android.music.utils.C15557f1;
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
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p006A6.C0079e;
import p017Ah.C0135a;
import p017Ah.InterfaceC0136b;
import p067D1.C0767v;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0874f;
import p1000zh.AbstractC25926l;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25924j;
import p118F9.C1369o;
import p126Fh.C1434a;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p167Hh.C1973f;
import p167Hh.C1976i;
import p174I3.C2186F;
import p174I3.C2248v;
import p174I3.C2250w;
import p174I3.C2252x;
import p195J3.C2444A;
import p195J3.C2446B;
import p196J4.C2617P2;
import p196J4.C2723j0;
import p196J4.C2729k0;
import p198J6.InterfaceC2836f;
import p270Mh.C3756j;
import p270Mh.C3759m;
import p270Mh.C3760n;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p347Qb.C4777a;
import p475Wh.C7482a;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p603dc.C18088c;
import p638f9.C18422a;
import p638f9.C18423b;
import p638f9.C18428g;
import p712ja.C19412Y;
import p712ja.C19418a1;
import p712ja.C19420b0;
import p712ja.C19429e0;
import p926w6.C24320c;
import p969y6.C25289c;
import p979yh.C25431a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class LibraryPrimaryViewModel extends LibraryBaseViewModel {
    private static final int LIBRARY_PROGRESS_BANNER_ITEM_POSITION = 1;
    private static final String TAG = "LibraryPrimaryViewModel";
    private InterfaceC0136b cloudEventDisposable;
    private C18428g dataSource;
    private boolean enabledStateOfShows;
    private C18422a headersListDataSource;
    private volatile List<CommonHeaderCollectionItem> headersListViewModel;
    private boolean ignoreAllLibraryImportUpdates;
    private boolean isDownloadsEmpty;
    private boolean isLibraryEmpty;
    private boolean isUserEnabled;
    private Pair<Integer, CollectionItemView> libraryLoadingEventToItemPair;
    private Map<LibrarySections, CommonHeaderCollectionItem> librarySectionItemsMap;
    private LibraryViewModel libraryViewModel;
    private volatile CopyOnWriteArrayList<LibrarySections> originaLibrarySections;
    protected AbstractC10525l recentsQueryResult;
    protected AbstractC10525l recentsQueryResultToRelease;
    private InterfaceC0136b refreshHeadersDisposable;
    private List<Pair<Integer, Boolean>> userSelectedPositionToEnabledList;
    private boolean userStatusUpdatedDirtyFlag;
    private C0135a compositeDisposable = new C0135a();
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
    private MutableLiveData<C12607f<C18428g>> mainDataSourceMutableLiveData = new MutableLiveData<>();
    private MutableLiveData<C12607f<C18422a>> headerSourceMutableLiveData = new MutableLiveData<>();
    private MutableLiveData<String> headerLinkTextLiveData = new MutableLiveData<>();
    private MutableLiveData<Boolean> canViewLibraryLiveData = new MutableLiveData<>();
    private MutableLiveData<Boolean> isEditButtonEnabledLiveData = new MutableLiveData<>();
    private AbstractC25926l backgroundWorkerThread = C7482a.f25397a;
    private DisposableEventObservable<Boolean> shouldFinishAppLiveData = new DisposableEventObservable<>();

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryPrimaryViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C12602a extends CommonHeaderCollectionItem {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ LibrarySections f44952a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12602a(String str, Drawable drawable, LibrarySections librarySections) {
            super(str, drawable);
            this.f44952a = librarySections;
            setInLibrary(librarySections.isEnabled());
        }

        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final int getPosition() {
            return this.f44952a.getPosition();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryPrimaryViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C12603b extends C12606e {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f44953e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f44954f;

        public C12603b(String str, String str2) {
            this.f44953e = str;
            this.f44954f = str2;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getDescription() {
            return this.f44954f;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getTitle() {
            return this.f44953e;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryPrimaryViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C12604c implements InterfaceC0874f<Boolean, Boolean, Boolean, Boolean, Boolean> {
        public C12604c() {
        }

        @Override // p083Dh.InterfaceC0874f
        /* JADX INFO: renamed from: a */
        public final Boolean mo1535a(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) throws Throwable {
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

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryPrimaryViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public class C12605d implements InterfaceC0873e<List<LibrarySections>> {
        public C12605d() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(List<LibrarySections> list) throws Throwable {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(list);
            LibraryPrimaryViewModel libraryPrimaryViewModel = LibraryPrimaryViewModel.this;
            libraryPrimaryViewModel.originaLibrarySections = copyOnWriteArrayList;
            libraryPrimaryViewModel.updatePage(libraryPrimaryViewModel.recentsQueryResult, libraryPrimaryViewModel.originaLibrarySections, false);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryPrimaryViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class C12606e extends BaseCollectionItemView {

        /* JADX INFO: renamed from: a */
        public float f44957a = -1.0f;

        /* JADX INFO: renamed from: b */
        public boolean f44958b = false;

        /* JADX INFO: renamed from: c */
        public boolean f44959c = true;

        /* JADX INFO: renamed from: d */
        public boolean f44960d = true;

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
        public final int getContentType() {
            return 40;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final float getProgress() {
            return this.f44957a;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final boolean isAvailable() {
            return this.f44958b;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final boolean isDownloaded() {
            return this.f44960d;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final boolean isInLibrary() {
            return this.f44959c;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final void setInLibrary(boolean z10) {
            this.f44959c = z10;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final void setProgress(float f10) {
            this.f44957a = f10;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library.LibraryPrimaryViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    public class C12607f<T> {

        /* JADX INFO: renamed from: a */
        public final boolean f44961a;

        /* JADX INFO: renamed from: b */
        public final C12174w0 f44962b;

        public C12607f(C12174w0 c12174w0, boolean z10) {
            this.f44961a = z10;
            this.f44962b = c12174w0;
        }
    }

    private void addLoadingBanner(CollectionItemView collectionItemView) {
        C18428g c18428g = this.dataSource;
        c18428g.f59603y.f43897b = true;
        c18428g.mo16047k(1, collectionItemView);
    }

    private AbstractC25927m<Boolean> checkForEmptyLibraryObs() {
        C3759m c3759mM32294i = LibraryQueryHelper.isLibraryEmpty(isDownloadedMusicMode(), getCurrentLibraryState()).m32294i(this.backgroundWorkerThread);
        LibrarySections librarySections = LibrarySections.MUSICVIDEOS;
        LibraryState currentLibraryState = getCurrentLibraryState();
        LibraryState libraryState = LibraryState.DOWNLOADED_MUSIC;
        return AbstractC25927m.m32289n(c3759mM32294i, LibraryQueryHelper.isEntityEmpty(LibrarySections.DOWNLOADED, getCurrentLibraryState() == libraryState).m32294i(this.backgroundWorkerThread), LibraryQueryHelper.isEntityEmpty(LibrarySections.SHOWS, getCurrentLibraryState() == libraryState).m32294i(this.backgroundWorkerThread), LibraryQueryHelper.isEntityEmpty(librarySections, currentLibraryState == libraryState).m32294i(this.backgroundWorkerThread), new C12604c());
    }

    private CollectionItemView createBaseCollectionItemView(String str, String str2, float f10) {
        return new C12603b(str, str2);
    }

    private void createDataSourceForPage(AbstractC10525l abstractC10525l, List<LibrarySections> list, boolean z10) {
        AbstractC10525l abstractC10525l2;
        C18428g c18428g;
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
            if (abstractC10525l != null || (c18428g = this.dataSource) == null) {
                if (isDownloadedMusicMode()) {
                    Context context = getContext();
                    C18422a c18422a = this.headersListDataSource;
                    C18428g c18428g2 = this.dataSource;
                    abstractC10525l2 = abstractC10525l;
                    this.dataSource = new C18428g(context, abstractC10525l2, c18422a, c18428g2 != null ? c18428g2.f59603y : null, R.string.recently_downloaded);
                } else {
                    abstractC10525l2 = abstractC10525l;
                    Context context2 = getContext();
                    C18422a c18422a2 = this.headersListDataSource;
                    C18428g c18428g3 = this.dataSource;
                    this.dataSource = new C18428g(context2, abstractC10525l2, c18422a2, c18428g3 != null ? c18428g3.f59603y : null);
                }
            } else {
                c18428g.m24587t(this.headersListDataSource);
                abstractC10525l2 = abstractC10525l;
            }
            C18428g c18428g4 = this.dataSource;
            c18428g4.f59596f.f43897b = false;
            c18428g4.f59595e.f43897b = !isDownloadedMusicMode();
            this.headersListDataSource.getClass();
            this.dataSource.f59595e.f43897b = !isDownloadedMusicMode();
            this.dataSource.m24588v(getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES);
            this.dataSource.f59602x = isAddMusicToPlaylistMode();
            this.indexForLeftRightSpacingLiveData.postValue(Integer.valueOf(this.dataSource.m24586r()));
            notifyAllDataChanged(this.dataSource, z10);
            if (isDownloadedMusicMode() && (abstractC10525l2 == null || this.dataSource.getItemCount() == 0)) {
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
            if (getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES || !C19412Y.m25739g() || isAddMusicToPlaylistMode()) {
                return;
            }
            this.refreshLayoutEnabledLiveData.postValue(Boolean.valueOf(z10));
        }
    }

    private C18422a generateHeadersListDataSource(List<CommonHeaderCollectionItem> list) {
        if (isTablet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new CommonHeaderCollectionItem(getContext().getString(R.string.recently_added).toUpperCase()));
            arrayList.addAll(list);
            this.headersListDataSource = new C18422a(arrayList);
        } else {
            this.headersListDataSource = new C18422a(list);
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
        C12602a c12602a = new C12602a(string, getContext().getResources().getDrawable(librarySections.getIconResource()), librarySections);
        c12602a.setId(getLibrarySectionId(librarySections));
        this.librarySectionItemsMap.put(librarySections, c12602a);
        return c12602a;
    }

    private CollectionItemView getLoadingStatusItem(UpdateLibraryEvent updateLibraryEvent) {
        Pair<Integer, CollectionItemView> pair = this.libraryLoadingEventToItemPair;
        if (pair != null) {
            int iIntValue = ((Integer) pair.first).intValue();
            int i10 = updateLibraryEvent.f38354a;
            if (iIntValue == i10) {
                CollectionItemView collectionItemView = (CollectionItemView) this.libraryLoadingEventToItemPair.second;
                if (21 != i10 && 22 != i10) {
                    return collectionItemView;
                }
                C25289c c25289c = (C25289c) updateLibraryEvent;
                float f10 = c25289c.f86767d;
                float f11 = c25289c.f86768e;
                collectionItemView.setProgress(f11 > 0.0f ? (f10 * 100.0f) / f11 : 0.0f);
                return collectionItemView;
            }
        }
        CollectionItemView newLibraryLoadingStatusItem = getNewLibraryLoadingStatusItem(updateLibraryEvent);
        this.libraryLoadingEventToItemPair = new Pair<>(Integer.valueOf(updateLibraryEvent.f38354a), newLibraryLoadingStatusItem);
        return newLibraryLoadingStatusItem;
    }

    private List<CommonHeaderCollectionItem> getMostRecentSectionItems(List<LibrarySections> list) {
        if (getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES) {
            LibraryState state = getCurrentLibraryState();
            C19412Y c19412y = C19412Y.f62180a;
            C19981l.m26525g(state, "state");
            C7858c c7858c = C4087Y.f13770a;
            List<LibrarySections> list2 = (List) C4101g.m6222d(ExecutorC7857b.f26834b, new C19429e0(state, null));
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
        int i10 = updateLibraryEvent.f38354a;
        if (i10 == -1) {
            CollectionItemView collectionItemViewCreateBaseCollectionItemView = createBaseCollectionItemView(getString(R.string.library_banner_update_not_connection), getString(R.string.library_error_common_desc), -1.0f);
            if (collectionItemViewCreateBaseCollectionItemView != null) {
                C12606e c12606e = (C12606e) collectionItemViewCreateBaseCollectionItemView;
                c12606e.f44958b = false;
                c12606e.f44960d = false;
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

    private AbstractC25927m<AbstractC10525l> getRecentsQuerySingle() {
        AbstractC10525l abstractC10525l;
        AbstractC10525l abstractC10525l2;
        if (getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES && (abstractC10525l2 = this.recentsQueryResult) != null && !abstractC10525l2.m15162h()) {
            return AbstractC25927m.m32287g(this.recentsQueryResult).m32294i(this.backgroundWorkerThread);
        }
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return AbstractC25927m.m32286e(new Throwable(C2446B.m3847a(new StringBuilder(), TAG, " : getRecentsQuerySingle: MediaLibrary is null")));
        }
        C10503a c10503a = (C10503a) mediaLibraryM15114d0;
        int iM15135q0 = (int) c10503a.m15135q0();
        if (getCurrentLibraryState() == LibraryState.DOWNLOADED_MUSIC) {
            long jM15120a0 = c10503a.m15120a0();
            AbstractC10525l abstractC10525l3 = this.recentsQueryResult;
            if (jM15120a0 > (abstractC10525l3 != null ? abstractC10525l3.m15165k() : Long.MAX_VALUE)) {
                this.forceRequeryRecentlyDownloads = true;
            }
        }
        Objects.toString(getCurrentLibraryState());
        Objects.toString(getPreviousLibraryStateObserved());
        if (!this.forceRequeryRecentlyDownloads && iM15135q0 != 0 && this.svQueryResultVersionNumber == iM15135q0 && (abstractC10525l = this.recentsQueryResult) != null && !abstractC10525l.m15162h() && getPreviousLibraryStateObserved() == getCurrentLibraryState()) {
            isDownloadedMusicMode();
            return AbstractC25927m.m32287g(this.recentsQueryResult).m32294i(this.backgroundWorkerThread);
        }
        isDownloadedMusicMode();
        this.forceRequeryRecentlyDownloads = false;
        if (isDownloadedMusicMode()) {
            setPreviousLibraryStateObserved(getCurrentLibraryState());
            return new LibraryQueryHelper(isDownloadedMusicMode()).getLibraryRecentlyDownloaded(getCurrentLibraryState()).m32294i(this.backgroundWorkerThread);
        }
        setPreviousLibraryStateObserved(getCurrentLibraryState());
        return new LibraryQueryHelper(isDownloadedMusicMode()).getLibraryRecentlyAdded(getCurrentLibraryState()).m32294i(this.backgroundWorkerThread);
    }

    private AbstractC25927m<List<LibrarySections>> getSectionHeaderListSingle(List<LibrarySections> list) {
        return (isTablet() && getCurrentLibraryState() == LibraryState.DOWNLOADED_MUSIC && list != null) ? AbstractC25927m.m32287g(list) : new LibraryQueryHelper(false).getSectionsToShow(list, getCurrentLibraryState()).m32294i(this.backgroundWorkerThread);
    }

    private boolean ignoreUpdateEvent(UpdateLibraryEvent updateLibraryEvent) {
        int i10;
        return getCurrentLibraryState() == LibraryState.DOWNLOADED_MUSIC || (i10 = updateLibraryEvent.f38354a) == 0 || i10 == 1 || i10 == 2 || i10 == 3 || i10 == 10 || i10 == 60 || i10 == 101 || i10 == 19 || i10 == 20;
    }

    private void initBanner(CollectionItemView collectionItemView, UpdateLibraryEvent updateLibraryEvent) {
        int i10 = updateLibraryEvent.f38354a;
        if (i10 == 50 && collectionItemView != null) {
            C12606e c12606e = (C12606e) collectionItemView;
            c12606e.f44958b = true;
            c12606e.f44960d = false;
        }
        if (i10 != 4 || collectionItemView == null) {
            return;
        }
        C12606e c12606e2 = (C12606e) collectionItemView;
        c12606e2.f44958b = false;
        c12606e2.f44960d = true;
    }

    private void initializeEmptyLibraryPage() {
        enableRefreshLayout(false);
        AbstractC10525l abstractC10525l = this.recentsQueryResult;
        if (abstractC10525l != null && abstractC10525l.getItemCount() > 0) {
            AbstractC10525l abstractC10525l2 = this.recentsQueryResultToRelease;
            if (abstractC10525l2 != null) {
                abstractC10525l2.release();
            }
            this.recentsQueryResultToRelease = this.recentsQueryResult;
            this.recentsQueryResult = null;
        }
        if (getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES && this.originaLibrarySections != null) {
            C19412Y.m25748r(this.originaLibrarySections, getCurrentLibraryState());
        }
        this.headersListViewModel = getMostRecentSectionItems(getUserSelectedSectionHeaders());
        if (isTablet()) {
            this.recyclerViewVisibleLiveData.postValue(Boolean.FALSE);
            updatePage(null, isTablet());
        } else if (this.userStatusUpdatedDirtyFlag) {
            AbstractC10525l abstractC10525l3 = this.recentsQueryResultToRelease;
            if (abstractC10525l3 != null) {
                abstractC10525l3.release();
            }
            updatePage(null, isTablet());
        }
        updatePage(null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isTablet() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return C15557f1.m19406j(AppleMusicApplication.C10541a.m15193a());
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
    public /* synthetic */ Boolean lambda$loadEntirePageContent$6(AbstractC10525l abstractC10525l, List list) throws Throwable {
        boolean z10 = true;
        if (abstractC10525l == null || abstractC10525l.m15162h()) {
            AbstractC10525l abstractC10525l2 = this.recentsQueryResult;
            if (abstractC10525l2 == null || abstractC10525l2.m15166l() == abstractC10525l.m15166l()) {
                z10 = false;
            }
        } else {
            AbstractC10525l abstractC10525l3 = this.recentsQueryResult;
            if (abstractC10525l != abstractC10525l3) {
                this.recentsQueryResultToRelease = abstractC10525l3;
                this.recentsQueryResult = abstractC10525l;
                int iM15166l = abstractC10525l.m15166l();
                this.svQueryResultVersionNumber = iM15166l;
                enableRefreshLayout(iM15166l > 0);
            } else {
                z10 = false;
            }
        }
        this.originaLibrarySections = new CopyOnWriteArrayList<>(list);
        if (getCurrentLibraryState() != LibraryState.LIBRARY_EDIT_CATEGORIES) {
            C19412Y.m25748r(this.originaLibrarySections, getCurrentLibraryState());
        }
        Objects.toString(this.dataSource);
        if (!isTablet() && (this.dataSource == null || this.userStatusUpdatedDirtyFlag)) {
            AbstractC10525l abstractC10525l4 = this.recentsQueryResultToRelease;
            if (abstractC10525l4 != null) {
                abstractC10525l4.release();
            }
            this.userStatusUpdatedDirtyFlag = false;
        }
        this.progressLoaderLiveData.postValue(Boolean.FALSE);
        updatePage(abstractC10525l, this.originaLibrarySections, z10);
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$loadEntirePageContent$7(Throwable th2) throws Throwable {
        th2.toString();
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC25924j lambda$onStart$9(Boolean bool) throws Throwable {
        return ((C10503a) C10503a.m15114d0()).f38382r.m32278i(this.backgroundWorkerThread);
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
    public void lambda$refreshRecentlyAddedOnly$11(AbstractC10525l abstractC10525l) throws Throwable {
        if (abstractC10525l == null || abstractC10525l.m15162h()) {
            return;
        }
        Context context = getContext();
        C18422a c18422a = this.headersListDataSource;
        C18428g c18428g = this.dataSource;
        C18428g c18428g2 = new C18428g(context, abstractC10525l, c18422a, c18428g == null ? null : c18428g.f59603y);
        this.dataSource = c18428g2;
        c18428g2.f59595e.f43897b = !isDownloadedMusicMode();
        this.dataSource.m24588v(getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES);
        this.indexForLeftRightSpacingLiveData.postValue(Integer.valueOf(this.dataSource.m24586r()));
    }

    private void loadEntirePageContent() {
        Objects.toString(getCurrentLibraryState());
        if (this.mainDataSourceMutableLiveData.getValue() == null) {
            this.progressLoaderLiveData.postValue(Boolean.TRUE);
        }
        AbstractC25927m<AbstractC10525l> recentsQuerySingle = getRecentsQuerySingle();
        C3759m c3759mM32294i = getSectionHeaderListSingle(getUserSelectedSectionHeaders()).m32294i(this.backgroundWorkerThread);
        C2617P2 c2617p2 = new C2617P2(this);
        recentsQuerySingle.getClass();
        this.compositeDisposable.mo316c(new C3760n(AbstractC25927m.m32288m(recentsQuerySingle, c3759mM32294i, c2617p2), new C1938a(6)).m32295j(new C1939b(7), new C11497D0().m15767a()));
    }

    private void notifyAllDataChanged(C18428g c18428g) {
        notifyAllDataChanged(c18428g, false);
    }

    private void notifyHeaderChanged(C18422a c18422a) {
        notifyHeaderChanged(c18422a, false);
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
        C19412Y.m25755y(this.userSelectedPositionToEnabledList);
    }

    private boolean shouldRegisterCloudServiceUpdateListener() {
        if (isTablet()) {
            return false;
        }
        InterfaceC0136b interfaceC0136b = this.cloudEventDisposable;
        return interfaceC0136b == null || interfaceC0136b.mo318e();
    }

    private boolean shouldShowDownloadedLibrarySection(LibrarySections librarySections) {
        if ((getCurrentLibraryState() != LibraryState.NORMAL && getCurrentLibraryState() != LibraryState.DOWNLOADED_MUSIC) || librarySections != LibrarySections.DOWNLOADED) {
            return false;
        }
        C19412Y.f62180a.getClass();
        return (((Boolean) C19412Y.m25741j().m25679d(C19412Y.f62182c, Boolean.FALSE)).booleanValue() || this.isDownloadsEmpty || this.isLibraryEmpty) ? false : true;
    }

    private void updatePage(AbstractC10525l abstractC10525l, boolean z10) {
        createDataSourceForPage(abstractC10525l, getUserSelectedSectionHeaders(getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES), z10);
    }

    private void updatePageForEditMode() {
        getSectionHeaderListSingle(getUserSelectedSectionHeaders()).m32294i(this.backgroundWorkerThread).m32295j(new C12605d(), C1434a.f4452e);
    }

    private void updatePersistedSections() {
        C12174w0 c12174w0 = this.dataSource.f59597g;
        if ((!(c12174w0 instanceof C18422a) ? null : (C18422a) c12174w0) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        C12174w0 c12174w1 = this.dataSource.f59597g;
        Iterator it = ((ArrayList) (c12174w1 instanceof C18422a ? (C18422a) c12174w1 : null).m24576o()).iterator();
        while (it.hasNext()) {
            arrayList.add(LibrarySections.getItemAtPosition(((Integer) it.next()).intValue()));
        }
        C19412Y.m25748r(arrayList, LibraryState.NORMAL);
    }

    public void commitChangesToLibraryHeader() {
        C12174w0 c12174w0 = this.dataSource.f59597g;
        ArrayList arrayListM24575n = (!(c12174w0 instanceof C18422a) ? null : (C18422a) c12174w0).m24575n();
        this.userSelectedPositionToEnabledList = arrayListM24575n;
        C19412Y.m25755y(arrayListM24575n);
        updatePersistedSections();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0048  */
    public void configurePageTopUI() {
        if (C0001b.m7g()) {
            C4777a.f15977a.getClass();
            if (!C4777a.m7056j()) {
                enableRefreshLayout(false);
            } else if (C19412Y.m25739g() && (isDownloadedMusicMode() || isAddMusicToPlaylistMode())) {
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
        if (C0767v.m1394e().m26791a().isLoggedIn()) {
            return;
        }
        C4777a.f15977a.getClass();
        if (C4777a.m7056j()) {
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
        InterfaceC2836f playlistSession = getPlaylistSession();
        if (playlistSession == null) {
            return 0;
        }
        return playlistSession.numOfItems();
    }

    public MutableLiveData<String> getHeaderLinkTextLiveData() {
        return this.headerLinkTextLiveData;
    }

    public MutableLiveData<C12607f<C18422a>> getHeaderSourceMutableLiveData() {
        return this.headerSourceMutableLiveData;
    }

    public MutableLiveData<Integer> getIndexForLeftRightSpacingLiveData() {
        return this.indexForLeftRightSpacingLiveData;
    }

    public MutableLiveData<Boolean> getIsEditButtonEnabledLiveData() {
        return this.isEditButtonEnabledLiveData;
    }

    public MutableLiveData<C12607f<C18428g>> getMainDataSourceMutableLiveData() {
        return this.mainDataSourceMutableLiveData;
    }

    public List<LibrarySections> getOriginaLibrarySections() {
        return this.originaLibrarySections;
    }

    public InterfaceC2836f getPlaylistSession() {
        return (InterfaceC2836f) this.activityLevelAttributesReaderWriterInterface.getAttributeValue(32, InterfaceC2836f.class);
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
        C18428g c18428g = this.dataSource;
        if (c18428g == null) {
            return;
        }
        C12174w0 c12174w0 = c18428g.f59597g;
        if ((!(c12174w0 instanceof C18422a) ? null : (C18422a) c12174w0) == null) {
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
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        C4777a.f15977a.getClass();
        this.isUserEnabled = C4777a.m7054h();
        boolean zM7g = C0001b.m7g();
        boolean z10 = this.isUserEnabled;
        if (!zM7g || !z10) {
            if (C19418a1.m25767h() == MusicReason.INVALID_TOKEN) {
                showExpiredTokenErrorView();
                showErrorView(false);
                return;
            }
            C19412Y.m25754x(false);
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
        if (mediaLibraryM15114d0 == null) {
            showErrorView((SVMediaError.EnumC10513a) null);
            return;
        }
        C10503a c10503a = (C10503a) mediaLibraryM15114d0;
        if (c10503a.f38375k != null && !c10503a.mo2670E()) {
            c10503a.f38375k.code().name();
            SVMediaError.EnumC10513a enumC10513aCode = c10503a.f38375k.code();
            SVMediaError.EnumC10513a enumC10513a = SVMediaError.EnumC10513a.DeviceOutOfMemory;
            if (enumC10513aCode == enumC10513a) {
                showErrorView(enumC10513a);
                return;
            } else if (c10503a.f38375k.code() == SVMediaError.EnumC10513a.Unknown) {
                showErrorView(c10503a.f38375k.code());
                return;
            } else {
                showErrorView(false);
                return;
            }
        }
        if (C1369o.m2323t()) {
            Objects.toString(c10503a.f38372h);
            hideProgressBars();
            showContent();
            C19412Y.m25754x(true);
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
            updateMainLoader(true, getStatusTextToDisplay(c10503a.f38372h), 0);
        } else {
            updateMainLoaderWithEvent(getLatestUpdateEvent());
        }
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void initializePage() {
        this.compositeDisposable.mo316c(checkForEmptyLibraryObs().m32295j(new C2186F(this, 6), new C11497D0().m15767a()));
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
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (this.shouldRefreshLibraryOnRevisionUpdate) {
            return true;
        }
        int i10 = this.svQueryResultVersionNumber;
        return (i10 == 0 || mediaLibraryM15114d0 == null || ((long) i10) == ((C10503a) mediaLibraryM15114d0).m15135q0()) ? false : true;
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel, androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        C0135a c0135a = this.compositeDisposable;
        if (c0135a != null) {
            c0135a.m317d();
        }
        C18428g c18428g = this.dataSource;
        if (c18428g != null) {
            c18428g.release();
        }
        AbstractC10525l abstractC10525l = this.recentsQueryResult;
        if (abstractC10525l != null) {
            abstractC10525l.release();
        }
        AbstractC10525l abstractC10525l2 = this.recentsQueryResultToRelease;
        if (abstractC10525l2 != null) {
            abstractC10525l2.release();
            this.recentsQueryResultToRelease = null;
        }
        this.compositeDisposable.m317d();
    }

    /* JADX INFO: renamed from: onCloudServiceUpdate, reason: merged with bridge method [inline-methods] */
    public void lambda$onStart$10(C24320c c24320c) {
        boolean zNeedsUpdate = needsUpdate();
        if (c24320c.f82168a.equals(C24320c.a.REVISION_NUMBER_UPDATE) && zNeedsUpdate) {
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
                C1976i c1976iM32279j = C10503a.f38360F.m32277g(new C2250w(this, 2), Log.LOG_LEVEL_OFF).m32279j(new C2252x(this, 4), new C11497D0().m15767a());
                this.cloudEventDisposable = c1976iM32279j;
                this.compositeDisposable.mo316c(c1976iM32279j);
            }
            enableRefreshLayout(this.svQueryResultVersionNumber > 0);
            if (C10503a.m15114d0() != null && ((C10503a) C10503a.m15114d0()).isReady() && ((i10 = this.svQueryResultVersionNumber) == 0 || i10 != ((C10503a) C10503a.m15114d0()).m15135q0())) {
                z10 = true;
            }
            C18428g c18428g = this.dataSource;
            if (c18428g != null && c18428g.f59596f.isEnabled()) {
                C4777a.f15977a.getClass();
                if (C4777a.m7054h()) {
                    this.userStatusUpdatedDirtyFlag = true;
                } else if (z10) {
                    ((C10503a) C10503a.m15114d0()).m15135q0();
                    initUI();
                    return;
                }
            } else if (z10 && !isTablet()) {
                ((C10503a) C10503a.m15114d0()).m15135q0();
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
        AbstractC10525l abstractC10525l = this.recentsQueryResultToRelease;
        if (abstractC10525l != null) {
            abstractC10525l.release();
            this.recentsQueryResultToRelease = null;
        }
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void onUpdateLibraryEvent(UpdateLibraryEvent updateLibraryEvent) {
        super.onUpdateLibraryEvent(updateLibraryEvent);
        int i10 = updateLibraryEvent.f38354a;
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
        if (C10503a.m15114d0() == null || !((C10503a) C10503a.m15114d0()).isReady()) {
            this.refreshLayoutIsRefreshingMutableLiveData.postValue(Boolean.FALSE);
        } else {
            if (!canLoadContent()) {
                this.refreshLayoutIsRefreshingMutableLiveData.postValue(Boolean.FALSE);
                return;
            }
            this.isRefreshingLibrary = true;
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            AppleMusicApplication.C10541a.m15195c().m15192l(MediaLibrary.EnumC10502g.UserInitiatedPoll, new C2729k0(this, i10), new C0079e(this, i10));
        }
    }

    public void refreshHeaders() {
        InterfaceC0136b interfaceC0136b = this.refreshHeadersDisposable;
        if (interfaceC0136b != null) {
            interfaceC0136b.dispose();
            this.compositeDisposable.mo314a(this.refreshHeadersDisposable);
        }
        C1973f c1973fM32295j = new C3756j(new Callable() { // from class: com.apple.android.music.library.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f44971a.lambda$refreshHeaders$2();
            }
        }).m32296l(this.backgroundWorkerThread).m32294i(C25431a.m31570a()).m32295j(new C2723j0(this, 2), new C2444A(4));
        this.refreshHeadersDisposable = c1973fM32295j;
        this.compositeDisposable.mo316c(c1973fM32295j);
    }

    @Override // com.apple.android.music.library.LibraryBaseViewModel
    public void refreshLoadingStatusBanner(UpdateLibraryEvent updateLibraryEvent) {
        C18428g c18428g;
        C18428g c18428g2 = this.dataSource;
        if (c18428g2 == null) {
            return;
        }
        if (this.isRefreshingLibrary || this.ignoreAllLibraryImportUpdates) {
            if (c18428g2 == null || !c18428g2.f59603y.isEnabled()) {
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
        C18088c.m24077d("LPVM", sb2.toString(), true);
        if (loadingStatusItem == null && ((c18428g = this.dataSource) == null || c18428g.f59603y.isEnabled())) {
            removeLoadingBanner();
        } else {
            addLoadingBanner(loadingStatusItem);
        }
        notifyAllDataChanged(this.dataSource, true);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0016  */
    public void refreshRecentlyAddedOnly() {
        boolean z10;
        C18428g c18428g = this.dataSource;
        if (c18428g == null) {
            return;
        }
        if (!this.shouldRefreshLibraryOnRevisionUpdate) {
            C18423b c18423b = c18428g.f59599j;
            z10 = (c18423b != null ? c18423b.getItemCount() : 0) == 0;
        }
        this.shouldRefreshLibraryOnRevisionUpdate = z10;
        getRecentsQuerySingle().m32295j(new C2248v(this, 7), C1369o.m2308e());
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
        C4777a.f15977a.getClass();
        boolean zM7057k = C4777a.m7057k();
        if (isTablet()) {
            this.recyclerViewVisibleLiveData.postValue(Boolean.TRUE);
        }
        this.offlineFeedbackVisibleLiveData.postValue(Boolean.FALSE);
        enableRefreshLayout(false);
        this.upsellMode = true;
        hideProgressBars();
        C18428g c18428g = new C18428g(getContext(), null, null, null);
        this.dataSource = c18428g;
        c18428g.f59596f.f43897b = true;
        c18428g.f59601l = zM7057k;
        C18088c.m24077d("LPVM", "upsellContent:carrier?" + zM7057k, true);
        notifyAllDataChanged(this.dataSource);
        updateSubscriptionUpsellButton();
    }

    public void updateDataSourceForEditMode() {
        getUserSelectedSectionHeaders();
        C18428g c18428g = this.dataSource;
        if (c18428g != null) {
            c18428g.m24588v(getCurrentLibraryState() == LibraryState.LIBRARY_EDIT_CATEGORIES);
        }
        if (isTablet()) {
            return;
        }
        updatePageForEditMode();
    }

    public void updateViewLibraryStatus() {
        if (C0001b.m7g()) {
            C4777a.f15977a.getClass();
            if (C4777a.m7056j()) {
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
        if (C19412Y.f62178N) {
            list2 = C19412Y.f62177M;
        } else {
            synchronized (C19412Y.f62180a) {
                if (C19412Y.f62178N) {
                    list = C19412Y.f62177M;
                } else {
                    C7858c c7858c = C4087Y.f13770a;
                    list = (List) C4101g.m6222d(ExecutorC7857b.f26834b, new C19420b0(2, null));
                    C19412Y.f62177M = list;
                    C19412Y.f62178N = true;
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

    private void notifyAllDataChanged(C18428g c18428g, boolean z10) {
        C12607f<C18428g> c12607f = new C12607f<>((C18428g) c18428g.mo32323clone(), z10);
        getShowErrorLiveData().postValue(Boolean.FALSE);
        restoreDisplayOfflineBanner();
        this.mainDataSourceMutableLiveData.postValue(c12607f);
        if (isTablet()) {
            notifyHeaderChanged(this.headersListDataSource, z10);
        }
    }

    private void notifyHeaderChanged(C18422a c18422a, boolean z10) {
        if (c18422a != null) {
            this.headerSourceMutableLiveData.postValue(new C12607f<>((C18422a) c18422a.mo32323clone(), z10));
        }
        this.isEditButtonEnabledLiveData.postValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePage(AbstractC10525l abstractC10525l, List<LibrarySections> list, boolean z10) {
        createDataSourceForPage(abstractC10525l, list, z10);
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
