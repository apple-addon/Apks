package com.apple.android.music.search2;

import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Qj.InterfaceC1833h;
import Qj.n0;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSearchSession;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.search.Search2ViewModel;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001$B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001d\u0010\u000eR\"\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/apple/android/music/search2/RecentlySearchedViewModel;", "Lcom/apple/android/music/search/Search2ViewModel;", "Lcom/apple/android/music/search/Search2PageResultsViewModel$d;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "", "registerRecentlySearchedSearchResultsListener", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/search2/RecentlySearchedViewModel$a;", "getRecentlySearchedPageResponse", "()Landroidx/lifecycle/H;", "getRecentlySearchedItems", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "addToRecentlySearched", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "clearAllRecentlySearched", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "onCleared", "Landroidx/lifecycle/MutableLiveData;", "recentlySearchedLiveData", "Landroidx/lifecycle/MutableLiveData;", "LNj/r0;", "recentlySearchedJob", "LNj/r0;", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecentlySearchedViewModel extends Search2ViewModel<Search2PageResultsViewModel.d> {
    public static final int $stable = 8;
    private InterfaceC1721r0 recentlySearchedJob;
    private MutableLiveData<T0<a>> recentlySearchedLiveData;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<? extends MediaEntity> f49066a;

        public a() {
            this(null);
        }

        public a(List<? extends MediaEntity> list) {
            this.f49066a = list;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.search2.RecentlySearchedViewModel$registerRecentlySearchedSearchResultsListener$1", f = "RecentlySearchedViewModel.kt", l = {42}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49067a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ RecentlySearchedViewModel f49069a;

            public a(RecentlySearchedViewModel recentlySearchedViewModel) {
                this.f49069a = recentlySearchedViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                List<MediaEntity> recentlySearchedList;
                MediaApiSearchResultsResponse mediaApiSearchResultsResponse = (MediaApiSearchResultsResponse) obj;
                Search2ViewModel.INSTANCE.getClass();
                String unused = Search2ViewModel.TAG;
                if (mediaApiSearchResultsResponse != null && (recentlySearchedList = mediaApiSearchResultsResponse.getRecentlySearchedList()) != null) {
                    new Integer(recentlySearchedList.size());
                }
                this.f49069a.recentlySearchedLiveData.setValue(new T0(U0.SUCCESS, new a(mediaApiSearchResultsResponse != null ? mediaApiSearchResultsResponse.getRecentlySearchedList() : null), null));
                return Unit.f62964a;
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecentlySearchedViewModel.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            n0<MediaApiSearchResultsResponse> n0VarSearchRecentlySearchedSharedFlow;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49067a;
            if (i10 == 0) {
                r.b(obj);
                RecentlySearchedViewModel recentlySearchedViewModel = RecentlySearchedViewModel.this;
                MediaApiSearchSession searchSession = recentlySearchedViewModel.getSearchSession();
                if (searchSession == null || (n0VarSearchRecentlySearchedSharedFlow = searchSession.searchRecentlySearchedSharedFlow()) == null) {
                    return Unit.f62964a;
                }
                a aVar2 = new a(recentlySearchedViewModel);
                this.f49067a = 1;
                if (n0VarSearchRecentlySearchedSharedFlow.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            throw new p020ai.h();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentlySearchedViewModel(com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface, com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        l.g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        l.g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        l.g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.recentlySearchedLiveData = new MutableLiveData<>();
        registerRecentlySearchedSearchResultsListener();
    }

    private final void registerRecentlySearchedSearchResultsListener() {
        InterfaceC1721r0 interfaceC1721r0;
        InterfaceC1721r0 interfaceC1721r1 = this.recentlySearchedJob;
        if (interfaceC1721r1 != null && interfaceC1721r1.isActive() && (interfaceC1721r0 = this.recentlySearchedJob) != null) {
            interfaceC1721r0.a(null);
        }
        this.recentlySearchedJob = C1699g.c(c0.a(this), null, null, new b(null), 3);
    }

    public final void addToRecentlySearched(MediaEntity mediaEntity) {
        MediaApiSearchSession searchSession;
        if (mediaEntity == null || (searchSession = getSearchSession()) == null) {
            return;
        }
        searchSession.addRecentlySearched(mediaEntity);
    }

    public final void clearAllRecentlySearched() {
        MediaApiSearchSession searchSession = getSearchSession();
        if (searchSession != null) {
            searchSession.clearRecentlySearched();
        }
    }

    public final void getRecentlySearchedItems() {
        MediaApiSearchSession searchSession = getSearchSession();
        if (searchSession != null) {
            searchSession.getRecentlySearched();
        }
    }

    public final H<T0<a>> getRecentlySearchedPageResponse() {
        return this.recentlySearchedLiveData;
    }

    @Override // com.apple.android.music.common.StoreResponseViewModel, com.apple.android.music.common.BaseViewModel, androidx.lifecycle.b0
    public void onCleared() {
        InterfaceC1721r0 interfaceC1721r0;
        super.onCleared();
        InterfaceC1721r0 interfaceC1721r1 = this.recentlySearchedJob;
        if (interfaceC1721r1 == null || !interfaceC1721r1.isActive() || (interfaceC1721r0 = this.recentlySearchedJob) == null) {
            return;
        }
        interfaceC1721r0.a(null);
    }

    @Override // com.apple.android.music.search.Search2ViewModel
    public MediaApiRepository.SearchSessionType sessionType() {
        return MediaApiRepository.SearchSessionType.RECENTLY;
    }
}
