package com.apple.android.music.collection.mediaapi.viewmodel;

import ai.C8531h;
import ai.C8535l;
import ai.C8541r;
import ai.InterfaceC8534k;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.InterfaceC9141K;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSearchSession;
import com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.utils.C15515P0;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p006A6.C0076b;
import p006A6.C0082h;
import p025B3.C0236h;
import p035Bd.C0354c;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p116F7.C1326i;
import p118F9.C1355a;
import p118F9.C1369o;
import p149Gj.C1731v;
import p259M6.C3651d;
import p270Mh.C3748b;
import p270Mh.C3755i;
import p280N6.AbstractC3920h;
import p280N6.C3913a;
import p280N6.C3918f;
import p280N6.C3921i;
import p280N6.C3924l;
import p280N6.InterfaceC3919g;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p324P9.C4592d;
import p324P9.C4594f;
import p334Pj.EnumC4675a;
import p355Qj.C4881o0;
import p355Qj.C4885q0;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4869i0;
import p355Qj.InterfaceC4879n0;
import p388Sa.C5769F;
import p388Sa.C5770G;
import p465W7.C7422d;
import p487Xa.C7754c;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p517Z.C8037k;
import p712ja.C19412Y;
import p753lh.C20390b;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 z2\u00020\u0001:\u0001{B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u0015J\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\u000f2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'H\u0002¢\u0006\u0004\b*\u0010+J \u00100\u001a\u00020/2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u001dH\u0082@¢\u0006\u0004\b0\u00101R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000203028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001d\u00107\u001a\b\u0012\u0004\u0012\u000203068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R'\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0;0'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010+R!\u0010C\u001a\b\u0012\u0004\u0012\u00020#0'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bA\u0010>\u001a\u0004\bB\u0010+R'\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010>\u001a\u0004\bE\u0010+R1\u0010I\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020) H*\n\u0012\u0004\u0012\u00020)\u0018\u00010(0(0G8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\"\u0010M\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR$\u0010U\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010[\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010T\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010_\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010T\u001a\u0004\b_\u0010\\\"\u0004\b`\u0010^R\u001e\u0010a\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\ba\u0010b\u0012\u0004\bc\u0010\u001bR$\u0010e\u001a\u0004\u0018\u00010d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010T\u001a\u0004\b\u000e\u0010\\\"\u0004\bk\u0010^R\u0016\u0010l\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010TR\u0018\u0010n\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR.\u0010q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160p0'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010+\"\u0004\bt\u0010uR\u001c\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010w0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010y¨\u0006|"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;", "Lcom/apple/android/music/common/BaseViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Landroid/os/Bundle;", "extra", "", "isLibraryContext", "", "setArgs", "(Landroid/os/Bundle;Z)V", "", "searchTerm", "getRecentAndUserPlaylistFromLibrary", "(Ljava/lang/String;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", Relationship.PLAYLIST_RELATIONSHIP_KEY, "addSelectedItemToPlaylist", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createSearchSession", "()V", "getUserPlaylistFromLibraryBySearchTerm", "LN6/g;", "libraryQueryParams", "LN6/g$a;", "getSearchDownloadState", "(LN6/g;)LN6/g$a;", "Lzh/m;", "Lcom/apple/android/medialibrary/results/l;", "queryResult", "subscribeAndHandleQueryResult", "(Lzh/m;)V", "Landroidx/lifecycle/MutableLiveData;", "", "", "getPlaylistContainersWithItemToAdd", "()Landroidx/lifecycle/MutableLiveData;", "LM6/d;", "playlistItemInfo", "params", "", "queryItemCount", "(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQj/i0;", "Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;", "_duplicatesDialogEvents", "LQj/i0;", "LQj/n0;", "duplicatesDialogEvents", "LQj/n0;", "getDuplicatesDialogEvents", "()LQj/n0;", "", "Lcom/apple/android/music/model/CollectionItemView;", "suggestedPlaylistResultLiveData$delegate", "Lai/k;", "getSuggestedPlaylistResultLiveData", "suggestedPlaylistResultLiveData", "libraryUserPlaylistResultLiveData$delegate", "getLibraryUserPlaylistResultLiveData", "libraryUserPlaylistResultLiveData", "libraryUserPlaylistWithAddToPlaylistItemResultLiveData$delegate", "getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData", "libraryUserPlaylistWithAddToPlaylistItemResultLiveData", "Landroidx/lifecycle/H;", "kotlin.jvm.PlatformType", "libraryUserPlaylistWithAddToPlaylistItem", "Landroidx/lifecycle/H;", "getLibraryUserPlaylistWithAddToPlaylistItem", "()Landroidx/lifecycle/H;", "parentPidForNewPlaylists", "J", "getParentPidForNewPlaylists", "()J", "setParentPidForNewPlaylists", "(J)V", "isAddItemToPlaylist", "Z", "itemToAddToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "getItemToAddToPlaylist", "()Lcom/apple/android/music/model/CollectionItemView;", "setItemToAddToPlaylist", "(Lcom/apple/android/music/model/CollectionItemView;)V", "isAddingMultipleItems", "()Z", "setAddingMultipleItems", "(Z)V", "isShowOfflineContentOnly", "setShowOfflineContentOnly", "launchMode", "Ljava/lang/Integer;", "getLaunchMode$annotations", "LF9/a;", "filterByEntity", "LF9/a;", "getFilterByEntity", "()LF9/a;", "setFilterByEntity", "(LF9/a;)V", "setLibraryContext", "isFolderPlaylist", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "searchSession", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "", "searchResultsLiveData", "Landroidx/lifecycle/MutableLiveData;", "getSearchResultsLiveData", "setSearchResultsLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "Landroidx/lifecycle/K;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "liveDataObserver", "Landroidx/lifecycle/K;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SelectPlaylistViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private static final int MOST_RECENT_PLAYLIST_COUNT_TO_DISPLAY = 3;
    private static final int MOST_RECENT_PLAYLIST_COUNT_TO_QUERY = 4;
    private static final String TAG;
    private final InterfaceC4869i0<OnDuplicatesDialogEvent> _duplicatesDialogEvents;
    private final InterfaceC4879n0<OnDuplicatesDialogEvent> duplicatesDialogEvents;
    private C1355a filterByEntity;
    private boolean isAddItemToPlaylist;
    private boolean isAddingMultipleItems;
    private boolean isFolderPlaylist;
    private boolean isLibraryContext;
    private boolean isShowOfflineContentOnly;
    private CollectionItemView itemToAddToPlaylist;
    private Integer launchMode;

    /* JADX INFO: renamed from: libraryUserPlaylistResultLiveData$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k libraryUserPlaylistResultLiveData;
    private final AbstractC9138H<Set<Long>> libraryUserPlaylistWithAddToPlaylistItem;

    /* JADX INFO: renamed from: libraryUserPlaylistWithAddToPlaylistItemResultLiveData$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k libraryUserPlaylistWithAddToPlaylistItemResultLiveData;
    private final InterfaceC9141K<MediaApiSearchResultsResponse> liveDataObserver;
    private long parentPidForNewPlaylists;
    private MutableLiveData<List<MediaEntity>> searchResultsLiveData;
    private MediaApiSearchSession searchSession;

    /* JADX INFO: renamed from: suggestedPlaylistResultLiveData$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k suggestedPlaylistResultLiveData;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel", m24904f = "SelectPlaylistViewModel.kt", m24905l = {C13449BR.queueItem, 389, C13449BR.softKeyboardHeight, 410}, m24906m = "addSelectedItemToPlaylist")
    public static final class C11141b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public Object f40763a;

        /* JADX INFO: renamed from: b */
        public MediaEntity f40764b;

        /* JADX INFO: renamed from: c */
        public Serializable f40765c;

        /* JADX INFO: renamed from: d */
        public Object f40766d;

        /* JADX INFO: renamed from: e */
        public Object f40767e;

        /* JADX INFO: renamed from: f */
        public int f40768f;

        /* JADX INFO: renamed from: g */
        public /* synthetic */ Object f40769g;

        /* JADX INFO: renamed from: j */
        public int f40771j;

        public C11141b(Continuation<? super C11141b> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f40769g = obj;
            this.f40771j |= Integer.MIN_VALUE;
            return SelectPlaylistViewModel.this.addSelectedItemToPlaylist(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$createSearchSession$1", m24904f = "SelectPlaylistViewModel.kt", m24905l = {C13449BR.heroOverlayTitle}, m24906m = "invokeSuspend")
    public static final class C11142c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40772a;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ SelectPlaylistViewModel f40774a;

            public a(SelectPlaylistViewModel selectPlaylistViewModel) {
                this.f40774a = selectPlaylistViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                this.f40774a.liveDataObserver.onChanged((MediaApiSearchResultsResponse) obj);
                return Unit.f64582a;
            }
        }

        public C11142c(Continuation<? super C11142c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelectPlaylistViewModel.this.new C11142c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11142c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4879n0<MediaApiSearchResultsResponse> interfaceC4879n0SearchResultsResponseSharedFlow;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40772a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                SelectPlaylistViewModel selectPlaylistViewModel = SelectPlaylistViewModel.this;
                MediaApiSearchSession mediaApiSearchSession = selectPlaylistViewModel.searchSession;
                if (mediaApiSearchSession == null || (interfaceC4879n0SearchResultsResponseSharedFlow = mediaApiSearchSession.searchResultsResponseSharedFlow()) == null) {
                    return Unit.f64582a;
                }
                a aVar = new a(selectPlaylistViewModel);
                this.f40772a = 1;
                if (interfaceC4879n0SearchResultsResponseSharedFlow.collect(aVar, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$getPlaylistContainersWithItemToAdd$1", m24904f = "SelectPlaylistViewModel.kt", m24905l = {C13449BR.moduleFcKind}, m24906m = "invokeSuspend")
    public static final class C11143d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40775a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f40776b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C3921i f40777c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ SelectPlaylistViewModel f40778d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11143d(C3921i c3921i, SelectPlaylistViewModel selectPlaylistViewModel, Continuation continuation) {
            super(2, continuation);
            this.f40777c = c3921i;
            this.f40778d = selectPlaylistViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C11143d c11143d = new C11143d(this.f40777c, this.f40778d, continuation);
            c11143d.f40776b = obj;
            return c11143d;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11143d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40775a;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                    if (mediaLibraryM15114d0 == null) {
                        String unused = SelectPlaylistViewModel.TAG;
                        return Unit.f64582a;
                    }
                    AbstractC25927m<AbstractC10525l> abstractC25927mMo15076R = ((C10503a) mediaLibraryM15114d0).mo15076R(this.f40777c);
                    this.f40775a = 1;
                    obj = C15515P0.m19376a(abstractC25927mMo15076R, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                C19981l.m26524f(obj, "toSuspendable(...)");
                AbstractC10525l abstractC10525l = (AbstractC10525l) obj;
                try {
                    if (abstractC10525l.getItemCount() > 0) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        int itemCount = abstractC10525l.getItemCount();
                        String unused2 = SelectPlaylistViewModel.TAG;
                        for (int i11 = 0; i11 < itemCount; i11++) {
                            linkedHashSet.add(new Long(abstractC10525l.getItemAtIndex(i11).getPersistentId()));
                        }
                        ExtensionsKt.m19318x(this.f40778d.getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData(), linkedHashSet);
                    }
                } finally {
                    abstractC10525l.release();
                }
            } catch (Exception unused3) {
                String unused4 = SelectPlaylistViewModel.TAG;
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11144e<T, R> implements InterfaceC0875g {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ LibraryQueryHelper f40780b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f40781c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ MediaLibrary f40782d;

        public C11144e(LibraryQueryHelper libraryQueryHelper, long j10, MediaLibrary mediaLibrary) {
            this.f40780b = libraryQueryHelper;
            this.f40781c = j10;
            this.f40782d = mediaLibrary;
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final Object mo32311apply(Object obj) {
            AbstractC10525l recentQueryResults = (AbstractC10525l) obj;
            C19981l.m26525g(recentQueryResults, "recentQueryResults");
            String unused = SelectPlaylistViewModel.TAG;
            recentQueryResults.getItemCount();
            ArrayList arrayList = new ArrayList();
            int itemCount = recentQueryResults.getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                CollectionItemView itemAtIndex = recentQueryResults.getItemAtIndex(i10);
                Playlist playlist = itemAtIndex instanceof Playlist ? (Playlist) itemAtIndex : null;
                if (playlist != null && playlist.isEditable()) {
                    arrayList.add(playlist);
                    if (arrayList.size() == 3) {
                        break;
                    }
                }
            }
            SelectPlaylistViewModel selectPlaylistViewModel = SelectPlaylistViewModel.this;
            if (selectPlaylistViewModel.isFolderPlaylist || arrayList.size() < 3) {
                selectPlaylistViewModel.getSuggestedPlaylistResultLiveData().postValue(new ArrayList());
            } else {
                selectPlaylistViewModel.getSuggestedPlaylistResultLiveData().postValue(arrayList);
            }
            InterfaceC3919g libraryPlaylistsParams = this.f40780b.getLibraryPlaylistsParams(this.f40781c, C10076o.m14390t(C3921i.b.USER_CREATED_PLAYLISTS, C3921i.b.COLLABORATIVE_PLAYLISTS));
            libraryPlaylistsParams.mo6001d(C3924l.m6016a(C3924l.a.BY_FOLDERS_FIRST));
            return this.f40782d.mo15076R(libraryPlaylistsParams);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel", m24904f = "SelectPlaylistViewModel.kt", m24905l = {C13449BR.titleResId}, m24906m = "queryItemCount")
    public static final class C11145f extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f40783a;

        /* JADX INFO: renamed from: c */
        public int f40785c;

        public C11145f(Continuation<? super C11145f> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f40783a = obj;
            this.f40785c |= Integer.MIN_VALUE;
            return SelectPlaylistViewModel.this.queryItemCount(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$subscribeAndHandleQueryResult$1", m24904f = "SelectPlaylistViewModel.kt", m24905l = {C13449BR.isSeeAllVisible}, m24906m = "invokeSuspend")
    public static final class C11146g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f40786a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC25927m<AbstractC10525l> f40787b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ SelectPlaylistViewModel f40788c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11146g(AbstractC25927m<AbstractC10525l> abstractC25927m, SelectPlaylistViewModel selectPlaylistViewModel, Continuation<? super C11146g> continuation) {
            super(2, continuation);
            this.f40787b = abstractC25927m;
            this.f40788c = selectPlaylistViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11146g(this.f40787b, this.f40788c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C11146g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f40786a;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    AbstractC25927m<AbstractC10525l> abstractC25927m = this.f40787b;
                    this.f40786a = 1;
                    obj = C15515P0.m19376a(abstractC25927m, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                ExtensionsKt.m19318x(this.f40788c.getLibraryUserPlaylistResultLiveData(), (AbstractC10525l) obj);
            } catch (Exception unused) {
                String unused2 = SelectPlaylistViewModel.TAG;
            }
            return Unit.f64582a;
        }
    }

    static {
        String strMo26515i = C19965G.f64588a.mo26494b(SelectPlaylistViewModel.class).mo26515i();
        if (strMo26515i == null) {
            strMo26515i = "";
        }
        TAG = strMo26515i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectPlaylistViewModel(InterfaceC15614a activityLevelAttributesReaderInterface, InterfaceC15614a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, InterfaceC15616c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        C19981l.m26525g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        C19981l.m26525g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        C19981l.m26525g(notifyActivityOfChanges, "notifyActivityOfChanges");
        C4881o0 c4881o0M7125b = C4885q0.m7125b(1, 0, EnumC4675a.DROP_OLDEST, 2);
        this._duplicatesDialogEvents = c4881o0M7125b;
        this.duplicatesDialogEvents = C12947Q0.m16675e(c4881o0M7125b);
        this.suggestedPlaylistResultLiveData = C8535l.m11031b(new C5769F(1));
        this.libraryUserPlaylistResultLiveData = C8535l.m11031b(new C5770G(3));
        this.libraryUserPlaylistWithAddToPlaylistItemResultLiveData = C8535l.m11031b(new C1326i(2));
        this.libraryUserPlaylistWithAddToPlaylistItem = Transformations.m12795b(getLibraryUserPlaylistResultLiveData(), new C8037k(this, 5));
        this.launchMode = 0;
        this.searchResultsLiveData = new MutableLiveData<>();
        this.liveDataObserver = new C11167u(this, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSelectedItemToPlaylist$lambda$9(SelectPlaylistViewModel selectPlaylistViewModel, OnDuplicatesDialogEvent onDuplicatesDialogEvent) {
        selectPlaylistViewModel._duplicatesDialogEvents.mo7104a(new OnDuplicatesDialogEvent(onDuplicatesDialogEvent.f38400b, onDuplicatesDialogEvent.f38401c, new C11169w(onDuplicatesDialogEvent, selectPlaylistViewModel)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSelectedItemToPlaylist$lambda$9$lambda$8(OnDuplicatesDialogEvent onDuplicatesDialogEvent, SelectPlaylistViewModel selectPlaylistViewModel, boolean z10) {
        onDuplicatesDialogEvent.f38402d.mo3650a(z10);
        selectPlaylistViewModel._duplicatesDialogEvents.mo7106h();
    }

    private final void createSearchSession() {
        if (this.searchSession == null) {
            this.searchSession = MediaApiRepository.DefaultImpls.createMediaApiSearchSession$default(MediaApiRepositoryHolder.INSTANCE.getInstance(), MediaApiRepository.SearchSessionType.LIBRARY, C9161c0.m12808a(this), null, 4, null);
            C4101g.m6221c(C9161c0.m12808a(this), null, null, new C11142c(null), 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Set<Long>> getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData() {
        return (MutableLiveData) this.libraryUserPlaylistWithAddToPlaylistItemResultLiveData.getValue();
    }

    private final MutableLiveData<Set<Long>> getPlaylistContainersWithItemToAdd() {
        String id2;
        C3921i.a aVar = new C3921i.a();
        aVar.m6013b(C3921i.b.USER_CREATED_PLAYLISTS);
        aVar.f13363o = C3921i.b.COLLABORATIVE_PLAYLISTS.m6014a() | aVar.f13363o;
        aVar.f13342a = C3924l.m6016a(C3924l.a.BY_TITLE);
        InterfaceC3919g interfaceC3919gMo5990a = aVar.mo5990a();
        CollectionItemView collectionItemView = this.itemToAddToPlaylist;
        if (collectionItemView == null || collectionItemView.getPersistentId() != 0) {
            CollectionItemView collectionItemView2 = this.itemToAddToPlaylist;
            long persistentId = collectionItemView2 != null ? collectionItemView2.getPersistentId() : 0L;
            CollectionItemView collectionItemView3 = this.itemToAddToPlaylist;
            if (collectionItemView3 != null) {
                collectionItemView3.getPersistentId();
            }
            ((AbstractC3920h) interfaceC3919gMo5990a).f13337k = new C3651d(MediaLibrary.EnumC10500e.EntityTypeTrack, C3651d.b.ID_TYPE_PID, persistentId);
        } else {
            CollectionItemView collectionItemView4 = this.itemToAddToPlaylist;
            Long lM2968r = (collectionItemView4 == null || (id2 = collectionItemView4.getId()) == null) ? null : C1731v.m2968r(id2);
            if (lM2968r == null) {
                CollectionItemView collectionItemView5 = this.itemToAddToPlaylist;
                if (collectionItemView5 != null) {
                    collectionItemView5.getTitle();
                }
                return getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData();
            }
            ((AbstractC3920h) interfaceC3919gMo5990a).f13337k = new C3651d(MediaLibrary.EnumC10500e.EntityTypeTrack, C3651d.b.ID_TYPE_SUBSCRIPTION_STORE_ID, lM2968r.longValue());
        }
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C11143d((C3921i) interfaceC3919gMo5990a, this, null), 2);
        return getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData();
    }

    public static /* synthetic */ void getRecentAndUserPlaylistFromLibrary$default(SelectPlaylistViewModel selectPlaylistViewModel, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        selectPlaylistViewModel.getRecentAndUserPlaylistFromLibrary(str);
    }

    private final InterfaceC3919g.a getSearchDownloadState(InterfaceC3919g libraryQueryParams) {
        InterfaceC3919g.a downloadState;
        if (!(libraryQueryParams instanceof C3913a)) {
            return (libraryQueryParams == null || (downloadState = libraryQueryParams.getDownloadState()) == null) ? InterfaceC3919g.a.None : downloadState;
        }
        InterfaceC3919g.a aVar = ((C3913a) libraryQueryParams).f13298r;
        C19981l.m26522d(aVar);
        return aVar;
    }

    private final void getUserPlaylistFromLibraryBySearchTerm(String searchTerm) {
        MediaApiSearchSession mediaApiSearchSession;
        InterfaceC3919g libraryPlaylistsParams = new LibraryQueryHelper(false).getLibraryPlaylistsParams(this.parentPidForNewPlaylists, C10076o.m14390t(C3921i.b.USER_CREATED_PLAYLISTS, C3921i.b.COLLABORATIVE_PLAYLISTS));
        libraryPlaylistsParams.mo5999b(getSearchDownloadState(libraryPlaylistsParams));
        if (searchTerm == null || (mediaApiSearchSession = this.searchSession) == null) {
            return;
        }
        mediaApiSearchSession.searchLibrary(searchTerm, libraryPlaylistsParams, MediaLibrary.EnumC10500e.EntityTypeContainer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData libraryUserPlaylistResultLiveData_delegate$lambda$1() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC9138H libraryUserPlaylistWithAddToPlaylistItem$lambda$3(SelectPlaylistViewModel selectPlaylistViewModel, AbstractC10525l abstractC10525l) {
        return selectPlaylistViewModel.getPlaylistContainersWithItemToAdd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: libraryUserPlaylistWithAddToPlaylistItemResultLiveData_delegate$lambda$2 */
    public static final MutableLiveData m15591xc234346b() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void liveDataObserver$lambda$4(SelectPlaylistViewModel selectPlaylistViewModel, MediaApiSearchResultsResponse mediaApiSearchResultsResponse) {
        SearchResultsResponse results;
        SearchResultsResponse.SearchSectionResultResponse playlist;
        SearchResultsResponse results2;
        SearchResultsResponse.SearchSectionResultResponse playlist2;
        List<MediaEntity> data;
        List<MediaEntity> data2 = null;
        if ((mediaApiSearchResultsResponse != null ? mediaApiSearchResultsResponse.getError() : null) != null) {
            return;
        }
        if (mediaApiSearchResultsResponse != null && (results2 = mediaApiSearchResultsResponse.getResults()) != null && (playlist2 = results2.getPlaylist()) != null && (data = playlist2.getData()) != null) {
            data.size();
        }
        MutableLiveData<List<MediaEntity>> mutableLiveData = selectPlaylistViewModel.searchResultsLiveData;
        if (mediaApiSearchResultsResponse != null && (results = mediaApiSearchResultsResponse.getResults()) != null && (playlist = results.getPlaylist()) != null) {
            data2 = playlist.getData();
        }
        mutableLiveData.postValue(data2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object queryItemCount(C3651d c3651d, InterfaceC3919g interfaceC3919g, Continuation<? super Integer> continuation) {
        C11145f c11145f;
        if (continuation instanceof C11145f) {
            c11145f = (C11145f) continuation;
            int i10 = c11145f.f40785c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11145f.f40785c = i10 - Integer.MIN_VALUE;
            } else {
                c11145f = new C11145f(continuation);
            }
        } else {
            c11145f = new C11145f(continuation);
        }
        Object objM486g = c11145f.f40783a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c11145f.f40785c;
        if (i11 == 0) {
            C8541r.m11034b(objM486g);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 == null) {
                return new Integer(0);
            }
            AbstractC25927m<AbstractC10525l> abstractC25927mMo15082e = ((C10503a) mediaLibraryM15114d0).mo15082e(c3651d, interfaceC3919g);
            c11145f.f40785c = 1;
            objM486g = C0236h.m486g(abstractC25927mMo15082e, c11145f);
            if (objM486g == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM486g);
        }
        C19981l.m26524f(objM486g, "await(...)");
        AbstractC10525l abstractC10525l = (AbstractC10525l) objM486g;
        try {
            return new Integer(abstractC10525l.getItemCount());
        } finally {
            abstractC10525l.release();
        }
    }

    private final void subscribeAndHandleQueryResult(AbstractC25927m<AbstractC10525l> queryResult) {
        if (queryResult == null) {
            return;
        }
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C11146g(queryResult, this, null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData suggestedPlaylistResultLiveData_delegate$lambda$0() {
        return new MutableLiveData();
    }

    /* JADX WARN: Code duplicated, block: B:72:0x019e  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a8 A[Catch: Exception -> 0x0217, TRY_ENTER, TryCatch #1 {Exception -> 0x0217, blocks: (B:15:0x0035, B:84:0x01f0, B:86:0x01f4, B:88:0x0205, B:90:0x020a, B:91:0x020d, B:20:0x004e, B:78:0x01c1, B:80:0x01de, B:74:0x01a8), top: B:97:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x01de A[Catch: Exception -> 0x0217, TryCatch #1 {Exception -> 0x0217, blocks: (B:15:0x0035, B:84:0x01f0, B:86:0x01f4, B:88:0x0205, B:90:0x020a, B:91:0x020d, B:20:0x004e, B:78:0x01c1, B:80:0x01de, B:74:0x01a8), top: B:97:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f4 A[Catch: Exception -> 0x0217, TryCatch #1 {Exception -> 0x0217, blocks: (B:15:0x0035, B:84:0x01f0, B:86:0x01f4, B:88:0x0205, B:90:0x020a, B:91:0x020d, B:20:0x004e, B:78:0x01c1, B:80:0x01de, B:74:0x01a8), top: B:97:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0205 A[Catch: Exception -> 0x0217, TryCatch #1 {Exception -> 0x0217, blocks: (B:15:0x0035, B:84:0x01f0, B:86:0x01f4, B:88:0x0205, B:90:0x020a, B:91:0x020d, B:20:0x004e, B:78:0x01c1, B:80:0x01de, B:74:0x01a8), top: B:97:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x020a A[Catch: Exception -> 0x0217, TryCatch #1 {Exception -> 0x0217, blocks: (B:15:0x0035, B:84:0x01f0, B:86:0x01f4, B:88:0x0205, B:90:0x020a, B:91:0x020d, B:20:0x004e, B:78:0x01c1, B:80:0x01de, B:74:0x01a8), top: B:97:0x0027 }] */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.apple.android.music.collection.mediaapi.viewmodel.v] */
    public final Object addSelectedItemToPlaylist(MediaEntity mediaEntity, Continuation<? super Boolean> continuation) {
        C11141b c11141b;
        String socialProfileId;
        String str;
        InterfaceC3919g c3918f;
        MediaEntity mediaEntity2;
        Object objQueryItemCount;
        C3651d c3651d;
        AbstractC25927m c3748b;
        SelectPlaylistViewModel selectPlaylistViewModel;
        int i10;
        CollectionItemView collectionItemView;
        MediaEntity mediaEntity3;
        InterfaceC3919g interfaceC3919g;
        SVMediaError sVMediaError;
        MediaEntity mediaEntity4;
        CollectionItemView collectionItemView2;
        BaseContentItem baseContentItem;
        final SelectPlaylistViewModel selectPlaylistViewModel2 = this;
        if (continuation instanceof C11141b) {
            c11141b = (C11141b) continuation;
            int i11 = c11141b.f40771j;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c11141b.f40771j = i11 - Integer.MIN_VALUE;
            } else {
                c11141b = selectPlaylistViewModel2.new C11141b(continuation);
            }
        } else {
            c11141b = selectPlaylistViewModel2.new C11141b(continuation);
        }
        Object objQueryItemCount2 = c11141b.f40769g;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c11141b.f40771j;
        try {
            try {
                if (i12 == 0) {
                    C8541r.m11034b(objQueryItemCount2);
                    MediaLibrary.EnumC10500e enumC10500e = MediaLibrary.EnumC10500e.EntityTypeContainer;
                    C3651d.b bVar = C3651d.b.ID_TYPE_PID;
                    Long persistentId = mediaEntity.getPersistentId();
                    C3651d c3651d2 = new C3651d(enumC10500e, bVar, persistentId != null ? persistentId.longValue() : 0L);
                    c3651d2.f12459a.get().setFromCollectionLibrary(true);
                    C1355a c1355a = selectPlaylistViewModel2.filterByEntity;
                    if (c1355a != null) {
                        String str2 = TAG;
                        C19981l.m26522d(c1355a);
                        C3651d c3651dM2306c = C1369o.m2306c(selectPlaylistViewModel2.filterByEntity);
                        if (c3651dM2306c != null) {
                            c3651d2.m5650e(C0354c.m568l(c3651dM2306c));
                        } else {
                            C4060K.m6151c(Log.e(str2, "addItemToPlaylist filterByEntity is not supported "));
                        }
                    }
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    AppleMusicApplication.C10541a.m15193a();
                    UserProfile userProfileM10235c = C7754c.m10235c();
                    if (userProfileM10235c == null || (socialProfileId = userProfileM10235c.getSocialProfileId()) == null) {
                        socialProfileId = "";
                    }
                    str = socialProfileId;
                    C3918f.a aVar = new C3918f.a();
                    aVar.f13347f = false;
                    c3918f = new C3918f(aVar);
                    c11141b.f40763a = selectPlaylistViewModel2;
                    mediaEntity2 = mediaEntity;
                    c11141b.f40764b = mediaEntity2;
                    c11141b.f40765c = c3651d2;
                    c11141b.f40766d = str;
                    c11141b.f40767e = c3918f;
                    c11141b.f40771j = 1;
                    objQueryItemCount = selectPlaylistViewModel2.queryItemCount(c3651d2, c3918f, c11141b);
                    if (objQueryItemCount != enumC18475a) {
                        c3651d = c3651d2;
                    }
                    return enumC18475a;
                }
                if (i12 == 1) {
                    InterfaceC3919g interfaceC3919g2 = (InterfaceC3919g) c11141b.f40767e;
                    str = (String) c11141b.f40766d;
                    C3651d c3651d3 = (C3651d) c11141b.f40765c;
                    MediaEntity mediaEntity5 = c11141b.f40764b;
                    SelectPlaylistViewModel selectPlaylistViewModel3 = (SelectPlaylistViewModel) c11141b.f40763a;
                    C8541r.m11034b(objQueryItemCount2);
                    objQueryItemCount = objQueryItemCount2;
                    mediaEntity2 = mediaEntity5;
                    c3651d = c3651d3;
                    c3918f = interfaceC3919g2;
                    selectPlaylistViewModel2 = selectPlaylistViewModel3;
                } else {
                    if (i12 == 2) {
                        i10 = c11141b.f40768f;
                        collectionItemView = (CollectionItemView) c11141b.f40767e;
                        interfaceC3919g = (InterfaceC3919g) c11141b.f40766d;
                        C3651d c3651d4 = (C3651d) c11141b.f40765c;
                        mediaEntity3 = c11141b.f40764b;
                        SelectPlaylistViewModel selectPlaylistViewModel4 = (SelectPlaylistViewModel) c11141b.f40763a;
                        C8541r.m11034b(objQueryItemCount2);
                        c3651d = c3651d4;
                        selectPlaylistViewModel = selectPlaylistViewModel4;
                        sVMediaError = (SVMediaError) objQueryItemCount2;
                        C19981l.m26522d(sVMediaError);
                        if (sVMediaError.code() != SVMediaError.EnumC10513a.NoError) {
                            Objects.toString(sVMediaError.code());
                            return Boolean.FALSE;
                        }
                        C19981l.m26522d(c3651d);
                        c11141b.f40763a = selectPlaylistViewModel;
                        c11141b.f40764b = mediaEntity3;
                        c11141b.f40765c = collectionItemView;
                        c11141b.f40766d = null;
                        c11141b.f40767e = null;
                        c11141b.f40768f = i10;
                        c11141b.f40771j = 3;
                        objQueryItemCount2 = selectPlaylistViewModel.queryItemCount(c3651d, interfaceC3919g, c11141b);
                        if (objQueryItemCount2 == enumC18475a) {
                            mediaEntity4 = mediaEntity3;
                            C20390b.m26863b().m26867f(new SnackBarEvent(C7422d.c.ADD_TO_PLAYLIST_SONGS, mediaEntity4.getTitle(), ((Number) objQueryItemCount2).intValue() - i10));
                            if (!selectPlaylistViewModel.isAddingMultipleItems) {
                                C19412Y c19412y = C19412Y.f62180a;
                                c11141b.f40763a = collectionItemView;
                                c11141b.f40764b = null;
                                c11141b.f40765c = null;
                                c11141b.f40771j = 4;
                                objQueryItemCount2 = c19412y.m25757d(c11141b);
                                if (objQueryItemCount2 != enumC18475a) {
                                    collectionItemView2 = collectionItemView;
                                }
                            }
                            return Boolean.TRUE;
                        }
                        return enumC18475a;
                    }
                    if (i12 == 3) {
                        i10 = c11141b.f40768f;
                        collectionItemView = (CollectionItemView) c11141b.f40765c;
                        mediaEntity4 = c11141b.f40764b;
                        selectPlaylistViewModel = (SelectPlaylistViewModel) c11141b.f40763a;
                        C8541r.m11034b(objQueryItemCount2);
                        C20390b.m26863b().m26867f(new SnackBarEvent(C7422d.c.ADD_TO_PLAYLIST_SONGS, mediaEntity4.getTitle(), ((Number) objQueryItemCount2).intValue() - i10));
                        if (!selectPlaylistViewModel.isAddingMultipleItems) {
                            C19412Y c19412y2 = C19412Y.f62180a;
                            c11141b.f40763a = collectionItemView;
                            c11141b.f40764b = null;
                            c11141b.f40765c = null;
                            c11141b.f40771j = 4;
                            objQueryItemCount2 = c19412y2.m25757d(c11141b);
                            if (objQueryItemCount2 != enumC18475a) {
                                collectionItemView2 = collectionItemView;
                            }
                            return enumC18475a;
                        }
                        return Boolean.TRUE;
                    }
                    if (i12 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    collectionItemView2 = (CollectionItemView) c11141b.f40763a;
                    C8541r.m11034b(objQueryItemCount2);
                }
                if (objQueryItemCount2 == MediaLibrary.EnumC10497b.AddToPlaylistBehaviorAddToLibrary) {
                    collectionItemView2.setInLibrary(true);
                    AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent = new AddToLibrarySuccessMLEvent(collectionItemView2.getId(), 3);
                    baseContentItem = collectionItemView2 instanceof BaseContentItem ? (BaseContentItem) collectionItemView2 : null;
                    if (baseContentItem != null) {
                        baseContentItem.getArtistId();
                    }
                    C4594f.m6896a(new C4592d(27, addToLibrarySuccessMLEvent));
                }
                return Boolean.TRUE;
                String str3 = str;
                int iIntValue = ((Number) objQueryItemCount).intValue();
                CollectionItemView collectionItemView3 = selectPlaylistViewModel2.itemToAddToPlaylist;
                if (collectionItemView3 == null) {
                    return Boolean.FALSE;
                }
                List listM14426M0 = selectPlaylistViewModel2.isAddingMultipleItems ? C10083v.m14426M0(((PlaylistCollectionItem) collectionItemView3).getChildren().values()) : C0354c.m568l(collectionItemView3);
                ?? r14 = new PlaylistDialogJNIConnectorKotlin.InterfaceC10491a() { // from class: com.apple.android.music.collection.mediaapi.viewmodel.v
                    @Override // com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin.InterfaceC10491a
                    public final void onEvent(OnDuplicatesDialogEvent onDuplicatesDialogEvent) {
                        SelectPlaylistViewModel.addSelectedItemToPlaylist$lambda$9(this.f40826a, onDuplicatesDialogEvent);
                    }
                };
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 == null) {
                    return Boolean.FALSE;
                }
                C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                if (c10503a.isReady()) {
                    c3748b = new C3748b(new C0082h(c10503a, r14, c3651d, listM14426M0, str3));
                } else {
                    c3748b = AbstractC25927m.m32286e(new C0076b("addItemsToPlaylist error, state = " + c10503a.f38372h));
                }
                c11141b.f40763a = selectPlaylistViewModel2;
                c11141b.f40764b = mediaEntity2;
                c11141b.f40765c = c3651d;
                c11141b.f40766d = c3918f;
                c11141b.f40767e = collectionItemView3;
                c11141b.f40768f = iIntValue;
                c11141b.f40771j = 2;
                Object objM486g = C0236h.m486g(c3748b, c11141b);
                if (objM486g != enumC18475a) {
                    InterfaceC3919g interfaceC3919g3 = c3918f;
                    selectPlaylistViewModel = selectPlaylistViewModel2;
                    i10 = iIntValue;
                    collectionItemView = collectionItemView3;
                    mediaEntity3 = mediaEntity2;
                    objQueryItemCount2 = objM486g;
                    interfaceC3919g = interfaceC3919g3;
                    sVMediaError = (SVMediaError) objQueryItemCount2;
                    C19981l.m26522d(sVMediaError);
                    if (sVMediaError.code() != SVMediaError.EnumC10513a.NoError) {
                        Objects.toString(sVMediaError.code());
                        return Boolean.FALSE;
                    }
                    C19981l.m26522d(c3651d);
                    c11141b.f40763a = selectPlaylistViewModel;
                    c11141b.f40764b = mediaEntity3;
                    c11141b.f40765c = collectionItemView;
                    c11141b.f40766d = null;
                    c11141b.f40767e = null;
                    c11141b.f40768f = i10;
                    c11141b.f40771j = 3;
                    objQueryItemCount2 = selectPlaylistViewModel.queryItemCount(c3651d, interfaceC3919g, c11141b);
                    if (objQueryItemCount2 == enumC18475a) {
                        mediaEntity4 = mediaEntity3;
                        C20390b.m26863b().m26867f(new SnackBarEvent(C7422d.c.ADD_TO_PLAYLIST_SONGS, mediaEntity4.getTitle(), ((Number) objQueryItemCount2).intValue() - i10));
                        if (!selectPlaylistViewModel.isAddingMultipleItems) {
                            C19412Y c19412y3 = C19412Y.f62180a;
                            c11141b.f40763a = collectionItemView;
                            c11141b.f40764b = null;
                            c11141b.f40765c = null;
                            c11141b.f40771j = 4;
                            objQueryItemCount2 = c19412y3.m25757d(c11141b);
                            if (objQueryItemCount2 != enumC18475a) {
                                collectionItemView2 = collectionItemView;
                                if (objQueryItemCount2 == MediaLibrary.EnumC10497b.AddToPlaylistBehaviorAddToLibrary) {
                                    collectionItemView2.setInLibrary(true);
                                    AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent2 = new AddToLibrarySuccessMLEvent(collectionItemView2.getId(), 3);
                                    if (collectionItemView2 instanceof BaseContentItem) {
                                    }
                                    if (baseContentItem != null) {
                                        baseContentItem.getArtistId();
                                    }
                                    C4594f.m6896a(new C4592d(27, addToLibrarySuccessMLEvent2));
                                }
                            }
                        }
                        return Boolean.TRUE;
                    }
                }
                return enumC18475a;
            } catch (Exception unused) {
                return Boolean.FALSE;
            }
        } catch (Exception unused2) {
        }
    }

    public final InterfaceC4879n0<OnDuplicatesDialogEvent> getDuplicatesDialogEvents() {
        return this.duplicatesDialogEvents;
    }

    public final C1355a getFilterByEntity() {
        return this.filterByEntity;
    }

    public final CollectionItemView getItemToAddToPlaylist() {
        return this.itemToAddToPlaylist;
    }

    public final MutableLiveData<AbstractC10525l> getLibraryUserPlaylistResultLiveData() {
        return (MutableLiveData) this.libraryUserPlaylistResultLiveData.getValue();
    }

    public final AbstractC9138H<Set<Long>> getLibraryUserPlaylistWithAddToPlaylistItem() {
        return this.libraryUserPlaylistWithAddToPlaylistItem;
    }

    public final long getParentPidForNewPlaylists() {
        return this.parentPidForNewPlaylists;
    }

    public final void getRecentAndUserPlaylistFromLibrary(String searchTerm) {
        SelectPlaylistViewModel selectPlaylistViewModel;
        C3755i c3755iM32292f;
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).mo15094r() : false) {
            if (!(searchTerm == null || searchTerm.length() == 0)) {
                getUserPlaylistFromLibraryBySearchTerm(searchTerm);
                return;
            }
            long j10 = this.parentPidForNewPlaylists;
            LibraryQueryHelper libraryQueryHelper = new LibraryQueryHelper(false);
            MediaLibrary mediaLibraryM15114d1 = C10503a.m15114d0();
            if (mediaLibraryM15114d1 == null) {
                return;
            }
            AbstractC25927m<AbstractC10525l> libraryRecentPlaylists = libraryQueryHelper.getLibraryRecentPlaylists(this.parentPidForNewPlaylists, 4);
            if (libraryRecentPlaylists != null) {
                selectPlaylistViewModel = this;
                c3755iM32292f = libraryRecentPlaylists.m32292f(selectPlaylistViewModel.new C11144e(libraryQueryHelper, j10, mediaLibraryM15114d1));
            } else {
                selectPlaylistViewModel = this;
                c3755iM32292f = null;
            }
            selectPlaylistViewModel.subscribeAndHandleQueryResult(c3755iM32292f);
        }
    }

    public final MutableLiveData<List<MediaEntity>> getSearchResultsLiveData() {
        return this.searchResultsLiveData;
    }

    public final MutableLiveData<List<CollectionItemView>> getSuggestedPlaylistResultLiveData() {
        return (MutableLiveData) this.suggestedPlaylistResultLiveData.getValue();
    }

    /* JADX INFO: renamed from: isAddingMultipleItems, reason: from getter */
    public final boolean getIsAddingMultipleItems() {
        return this.isAddingMultipleItems;
    }

    /* JADX INFO: renamed from: isLibraryContext, reason: from getter */
    public final boolean getIsLibraryContext() {
        return this.isLibraryContext;
    }

    /* JADX INFO: renamed from: isShowOfflineContentOnly, reason: from getter */
    public final boolean getIsShowOfflineContentOnly() {
        return this.isShowOfflineContentOnly;
    }

    public final void setAddingMultipleItems(boolean z10) {
        this.isAddingMultipleItems = z10;
    }

    public final void setArgs(Bundle extra, boolean isLibraryContext) {
        if (extra != null) {
            this.isAddItemToPlaylist = extra.getBoolean("intent_key_add_item_to_playlist_in_mode", false);
            Serializable serializable = extra.getSerializable("intent_key_add_item_to_playlist");
            CollectionItemView collectionItemView = serializable instanceof CollectionItemView ? (CollectionItemView) serializable : null;
            if (collectionItemView == null) {
                collectionItemView = this.itemToAddToPlaylist;
            }
            this.itemToAddToPlaylist = collectionItemView;
            this.isAddingMultipleItems = extra.getBoolean("intent_key_is_adding_multiple_items_to_playlist", false);
            this.isShowOfflineContentOnly = extra.getBoolean("intent_key_library_downloaded_music");
            this.launchMode = Integer.valueOf(extra.getInt("launchMode", 0));
            this.filterByEntity = (C1355a) extra.getParcelable("intent_key_filter_by_entity");
            boolean z10 = extra.getBoolean("intent_key_is_playlist_folder", false);
            this.isFolderPlaylist = z10;
            if (z10) {
                this.parentPidForNewPlaylists = extra.getLong("medialibrary_pid", 0L);
            }
            this.isLibraryContext = isLibraryContext;
            createSearchSession();
        }
    }

    public final void setFilterByEntity(C1355a c1355a) {
        this.filterByEntity = c1355a;
    }

    public final void setItemToAddToPlaylist(CollectionItemView collectionItemView) {
        this.itemToAddToPlaylist = collectionItemView;
    }

    public final void setLibraryContext(boolean z10) {
        this.isLibraryContext = z10;
    }

    public final void setParentPidForNewPlaylists(long j10) {
        this.parentPidForNewPlaylists = j10;
    }

    public final void setSearchResultsLiveData(MutableLiveData<List<MediaEntity>> mutableLiveData) {
        C19981l.m26525g(mutableLiveData, "<set-?>");
        this.searchResultsLiveData = mutableLiveData;
    }

    public final void setShowOfflineContentOnly(boolean z10) {
        this.isShowOfflineContentOnly = z10;
    }

    private static /* synthetic */ void getLaunchMode$annotations() {
    }
}
