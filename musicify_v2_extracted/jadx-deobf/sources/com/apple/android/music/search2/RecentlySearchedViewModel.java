package com.apple.android.music.search2;

import ai.C8531h;
import ai.C8541r;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSearchSession;
import com.apple.android.music.search.Search2PageResultsViewModel;
import com.apple.android.music.search.Search2ViewModel;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4879n0;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001$B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u000eJ\u0017\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u000eJ\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001d\u0010\u000eR\"\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, m26487d2 = {"Lcom/apple/android/music/search2/RecentlySearchedViewModel;", "Lcom/apple/android/music/search/Search2ViewModel;", "Lcom/apple/android/music/search/Search2PageResultsViewModel$d;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "", "registerRecentlySearchedSearchResultsListener", "()V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/search2/RecentlySearchedViewModel$a;", "getRecentlySearchedPageResponse", "()Landroidx/lifecycle/H;", "getRecentlySearchedItems", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "addToRecentlySearched", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "clearAllRecentlySearched", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "onCleared", "Landroidx/lifecycle/MutableLiveData;", "recentlySearchedLiveData", "Landroidx/lifecycle/MutableLiveData;", "LNj/r0;", "recentlySearchedJob", "LNj/r0;", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RecentlySearchedViewModel extends Search2ViewModel<Search2PageResultsViewModel.C14648d> {
    public static final int $stable = 8;
    private InterfaceC4124r0 recentlySearchedJob;
    private MutableLiveData<C11590T0<C14752a>> recentlySearchedLiveData;

    /* JADX INFO: renamed from: com.apple.android.music.search2.RecentlySearchedViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14752a {

        /* JADX INFO: renamed from: a */
        public final List<? extends MediaEntity> f50433a;

        public C14752a() {
            this(null);
        }

        public C14752a(List<? extends MediaEntity> list) {
            this.f50433a = list;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search2.RecentlySearchedViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.search2.RecentlySearchedViewModel$registerRecentlySearchedSearchResultsListener$1", m24904f = "RecentlySearchedViewModel.kt", m24905l = {42}, m24906m = "invokeSuspend")
    public static final class C14753b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50434a;

        /* JADX INFO: renamed from: com.apple.android.music.search2.RecentlySearchedViewModel$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecentlySearchedViewModel f50436a;

            public a(RecentlySearchedViewModel recentlySearchedViewModel) {
                this.f50436a = recentlySearchedViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                List<MediaEntity> recentlySearchedList;
                MediaApiSearchResultsResponse mediaApiSearchResultsResponse = (MediaApiSearchResultsResponse) obj;
                Search2ViewModel.INSTANCE.getClass();
                String unused = Search2ViewModel.TAG;
                if (mediaApiSearchResultsResponse != null && (recentlySearchedList = mediaApiSearchResultsResponse.getRecentlySearchedList()) != null) {
                    new Integer(recentlySearchedList.size());
                }
                this.f50436a.recentlySearchedLiveData.setValue(new C11590T0(EnumC11592U0.SUCCESS, new C14752a(mediaApiSearchResultsResponse != null ? mediaApiSearchResultsResponse.getRecentlySearchedList() : null), null));
                return Unit.f64582a;
            }
        }

        public C14753b(Continuation<? super C14753b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecentlySearchedViewModel.this.new C14753b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14753b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4879n0<MediaApiSearchResultsResponse> interfaceC4879n0SearchRecentlySearchedSharedFlow;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50434a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                RecentlySearchedViewModel recentlySearchedViewModel = RecentlySearchedViewModel.this;
                MediaApiSearchSession searchSession = recentlySearchedViewModel.getSearchSession();
                if (searchSession == null || (interfaceC4879n0SearchRecentlySearchedSharedFlow = searchSession.searchRecentlySearchedSharedFlow()) == null) {
                    return Unit.f64582a;
                }
                a aVar = new a(recentlySearchedViewModel);
                this.f50434a = 1;
                if (interfaceC4879n0SearchRecentlySearchedSharedFlow.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            throw new C8531h();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentlySearchedViewModel(InterfaceC15614a activityLevelAttributesReaderInterface, InterfaceC15614a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, InterfaceC15616c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        C19981l.m26525g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        C19981l.m26525g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        C19981l.m26525g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.recentlySearchedLiveData = new MutableLiveData<>();
        registerRecentlySearchedSearchResultsListener();
    }

    private final void registerRecentlySearchedSearchResultsListener() {
        InterfaceC4124r0 interfaceC4124r0;
        InterfaceC4124r0 interfaceC4124r1 = this.recentlySearchedJob;
        if (interfaceC4124r1 != null && interfaceC4124r1.isActive() && (interfaceC4124r0 = this.recentlySearchedJob) != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.recentlySearchedJob = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14753b(null), 3);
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

    public final AbstractC9138H<C11590T0<C14752a>> getRecentlySearchedPageResponse() {
        return this.recentlySearchedLiveData;
    }

    @Override // com.apple.android.music.common.StoreResponseViewModel, com.apple.android.music.common.BaseViewModel, androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        InterfaceC4124r0 interfaceC4124r0;
        super.onCleared();
        InterfaceC4124r0 interfaceC4124r1 = this.recentlySearchedJob;
        if (interfaceC4124r1 == null || !interfaceC4124r1.isActive() || (interfaceC4124r0 = this.recentlySearchedJob) == null) {
            return;
        }
        interfaceC4124r0.mo6132a(null);
    }

    @Override // com.apple.android.music.search.Search2ViewModel
    public MediaApiRepository.SearchSessionType sessionType() {
        return MediaApiRepository.SearchSessionType.RECENTLY;
    }
}
