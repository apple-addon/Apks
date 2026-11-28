package com.apple.android.music.collection.mediaapi.viewmodel;

import F7.C1130i;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import Qj.InterfaceC1833h;
import Qj.i0;
import Qj.n0;
import Qj.o0;
import Qj.q0;
import Sa.F;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.H;
import androidx.lifecycle.K;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.c0;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.playlist.events.OnDuplicatesDialogEvent;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.library.model.LibraryQueryHelper;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.Q0;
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
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.P0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 z2\u00020\u0001:\u0001{B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u0015J\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\u000f2\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'H\u0002¢\u0006\u0004\b*\u0010+J \u00100\u001a\u00020/2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u001dH\u0082@¢\u0006\u0004\b0\u00101R\u001a\u00104\u001a\b\u0012\u0004\u0012\u000203028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001d\u00107\u001a\b\u0012\u0004\u0012\u000203068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R'\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0;0'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010+R!\u0010C\u001a\b\u0012\u0004\u0012\u00020#0'8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bA\u0010>\u001a\u0004\bB\u0010+R'\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0(0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010>\u001a\u0004\bE\u0010+R1\u0010I\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020) H*\n\u0012\u0004\u0012\u00020)\u0018\u00010(0(0G8\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\"\u0010M\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR$\u0010U\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010[\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010T\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010_\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010T\u001a\u0004\b_\u0010\\\"\u0004\b`\u0010^R\u001e\u0010a\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\ba\u0010b\u0012\u0004\bc\u0010\u001bR$\u0010e\u001a\u0004\u0018\u00010d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010T\u001a\u0004\b\u000e\u0010\\\"\u0004\bk\u0010^R\u0016\u0010l\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010TR\u0018\u0010n\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR.\u0010q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160p0'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010+\"\u0004\bt\u0010uR\u001c\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010w0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010y¨\u0006|"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;", "Lcom/apple/android/music/common/BaseViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Landroid/os/Bundle;", "extra", "", "isLibraryContext", "", "setArgs", "(Landroid/os/Bundle;Z)V", "", "searchTerm", "getRecentAndUserPlaylistFromLibrary", "(Ljava/lang/String;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", Relationship.PLAYLIST_RELATIONSHIP_KEY, "addSelectedItemToPlaylist", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createSearchSession", "()V", "getUserPlaylistFromLibraryBySearchTerm", "LN6/g;", "libraryQueryParams", "LN6/g$a;", "getSearchDownloadState", "(LN6/g;)LN6/g$a;", "Lzh/m;", "Lcom/apple/android/medialibrary/results/l;", "queryResult", "subscribeAndHandleQueryResult", "(Lzh/m;)V", "Landroidx/lifecycle/MutableLiveData;", "", "", "getPlaylistContainersWithItemToAdd", "()Landroidx/lifecycle/MutableLiveData;", "LM6/d;", "playlistItemInfo", "params", "", "queryItemCount", "(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LQj/i0;", "Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;", "_duplicatesDialogEvents", "LQj/i0;", "LQj/n0;", "duplicatesDialogEvents", "LQj/n0;", "getDuplicatesDialogEvents", "()LQj/n0;", "", "Lcom/apple/android/music/model/CollectionItemView;", "suggestedPlaylistResultLiveData$delegate", "Lai/k;", "getSuggestedPlaylistResultLiveData", "suggestedPlaylistResultLiveData", "libraryUserPlaylistResultLiveData$delegate", "getLibraryUserPlaylistResultLiveData", "libraryUserPlaylistResultLiveData", "libraryUserPlaylistWithAddToPlaylistItemResultLiveData$delegate", "getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData", "libraryUserPlaylistWithAddToPlaylistItemResultLiveData", "Landroidx/lifecycle/H;", "kotlin.jvm.PlatformType", "libraryUserPlaylistWithAddToPlaylistItem", "Landroidx/lifecycle/H;", "getLibraryUserPlaylistWithAddToPlaylistItem", "()Landroidx/lifecycle/H;", "parentPidForNewPlaylists", "J", "getParentPidForNewPlaylists", "()J", "setParentPidForNewPlaylists", "(J)V", "isAddItemToPlaylist", "Z", "itemToAddToPlaylist", "Lcom/apple/android/music/model/CollectionItemView;", "getItemToAddToPlaylist", "()Lcom/apple/android/music/model/CollectionItemView;", "setItemToAddToPlaylist", "(Lcom/apple/android/music/model/CollectionItemView;)V", "isAddingMultipleItems", "()Z", "setAddingMultipleItems", "(Z)V", "isShowOfflineContentOnly", "setShowOfflineContentOnly", "launchMode", "Ljava/lang/Integer;", "getLaunchMode$annotations", "LF9/a;", "filterByEntity", "LF9/a;", "getFilterByEntity", "()LF9/a;", "setFilterByEntity", "(LF9/a;)V", "setLibraryContext", "isFolderPlaylist", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "searchSession", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;", "", "searchResultsLiveData", "Landroidx/lifecycle/MutableLiveData;", "getSearchResultsLiveData", "setSearchResultsLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "Landroidx/lifecycle/K;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "liveDataObserver", "Landroidx/lifecycle/K;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SelectPlaylistViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private static final int MOST_RECENT_PLAYLIST_COUNT_TO_DISPLAY = 3;
    private static final int MOST_RECENT_PLAYLIST_COUNT_TO_QUERY = 4;
    private static final String TAG;
    private final i0<OnDuplicatesDialogEvent> _duplicatesDialogEvents;
    private final n0<OnDuplicatesDialogEvent> duplicatesDialogEvents;
    private F9.a filterByEntity;
    private boolean isAddItemToPlaylist;
    private boolean isAddingMultipleItems;
    private boolean isFolderPlaylist;
    private boolean isLibraryContext;
    private boolean isShowOfflineContentOnly;
    private CollectionItemView itemToAddToPlaylist;
    private Integer launchMode;

    /* JADX INFO: renamed from: libraryUserPlaylistResultLiveData$delegate, reason: from kotlin metadata */
    private final p020ai.k libraryUserPlaylistResultLiveData;
    private final H<Set<Long>> libraryUserPlaylistWithAddToPlaylistItem;

    /* JADX INFO: renamed from: libraryUserPlaylistWithAddToPlaylistItemResultLiveData$delegate, reason: from kotlin metadata */
    private final p020ai.k libraryUserPlaylistWithAddToPlaylistItemResultLiveData;
    private final K<MediaApiSearchResultsResponse> liveDataObserver;
    private long parentPidForNewPlaylists;
    private MutableLiveData<List<MediaEntity>> searchResultsLiveData;
    private MediaApiSearchSession searchSession;

    /* JADX INFO: renamed from: suggestedPlaylistResultLiveData$delegate, reason: from kotlin metadata */
    private final p020ai.k suggestedPlaylistResultLiveData;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel", f = "SelectPlaylistViewModel.kt", l = {BR.queueItem, 389, BR.softKeyboardHeight, 410}, m = "addSelectedItemToPlaylist")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f39585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public MediaEntity f39586b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Serializable f39587c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f39588d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f39589e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f39590f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public /* synthetic */ Object f39591g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f39593j;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f39591g = obj;
            this.f39593j |= Integer.MIN_VALUE;
            return SelectPlaylistViewModel.this.addSelectedItemToPlaylist(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$createSearchSession$1", f = "SelectPlaylistViewModel.kt", l = {BR.heroOverlayTitle}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39594a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ SelectPlaylistViewModel f39596a;

            public a(SelectPlaylistViewModel selectPlaylistViewModel) {
                this.f39596a = selectPlaylistViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                this.f39596a.liveDataObserver.onChanged((MediaApiSearchResultsResponse) obj);
                return Unit.f62964a;
            }
        }

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelectPlaylistViewModel.this.new c(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            n0<MediaApiSearchResultsResponse> n0VarSearchResultsResponseSharedFlow;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39594a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                SelectPlaylistViewModel selectPlaylistViewModel = SelectPlaylistViewModel.this;
                MediaApiSearchSession mediaApiSearchSession = selectPlaylistViewModel.searchSession;
                if (mediaApiSearchSession == null || (n0VarSearchResultsResponseSharedFlow = mediaApiSearchSession.searchResultsResponseSharedFlow()) == null) {
                    return Unit.f62964a;
                }
                a aVar2 = new a(selectPlaylistViewModel);
                this.f39594a = 1;
                if (n0VarSearchResultsResponseSharedFlow.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            throw new p020ai.h();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$getPlaylistContainersWithItemToAdd$1", f = "SelectPlaylistViewModel.kt", l = {BR.moduleFcKind}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f39598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ N6.i f39599c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ SelectPlaylistViewModel f39600d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(N6.i iVar, SelectPlaylistViewModel selectPlaylistViewModel, Continuation continuation) {
            super(2, continuation);
            this.f39599c = iVar;
            this.f39600d = selectPlaylistViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f39599c, this.f39600d, continuation);
            dVar.f39598b = obj;
            return dVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39597a;
            try {
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                    if (mediaLibraryD0 == null) {
                        String unused = SelectPlaylistViewModel.TAG;
                        return Unit.f62964a;
                    }
                    p522zh.m<com.apple.android.medialibrary.results.l> mVarR = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).R(this.f39599c);
                    this.f39597a = 1;
                    obj = P0.a(mVarR, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                kotlin.jvm.internal.l.f(obj, "toSuspendable(...)");
                com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) obj;
                try {
                    if (lVar.getItemCount() > 0) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        int itemCount = lVar.getItemCount();
                        String unused2 = SelectPlaylistViewModel.TAG;
                        for (int i11 = 0; i11 < itemCount; i11++) {
                            linkedHashSet.add(new Long(lVar.getItemAtIndex(i11).getPersistentId()));
                        }
                        ExtensionsKt.x(this.f39600d.getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData(), linkedHashSet);
                    }
                } finally {
                    lVar.release();
                }
            } catch (Exception unused3) {
                String unused4 = SelectPlaylistViewModel.TAG;
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T, R> implements Dh.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ LibraryQueryHelper f39602b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f39603c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ MediaLibrary f39604d;

        public e(LibraryQueryHelper libraryQueryHelper, long j10, MediaLibrary mediaLibrary) {
            this.f39602b = libraryQueryHelper;
            this.f39603c = j10;
            this.f39604d = mediaLibrary;
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final Object mo3apply(Object obj) {
            com.apple.android.medialibrary.results.l recentQueryResults = (com.apple.android.medialibrary.results.l) obj;
            kotlin.jvm.internal.l.g(recentQueryResults, "recentQueryResults");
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
            N6.g libraryPlaylistsParams = this.f39602b.getLibraryPlaylistsParams(this.f39603c, p042bi.o.t(N6.i.b.USER_CREATED_PLAYLISTS, N6.i.b.COLLABORATIVE_PLAYLISTS));
            libraryPlaylistsParams.d(N6.l.a(N6.l.a.BY_FOLDERS_FIRST));
            return this.f39604d.R(libraryPlaylistsParams);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel", f = "SelectPlaylistViewModel.kt", l = {BR.titleResId}, m = "queryItemCount")
    public static final class f extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f39605a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39607c;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f39605a = obj;
            this.f39607c |= Integer.MIN_VALUE;
            return SelectPlaylistViewModel.this.queryItemCount(null, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel$subscribeAndHandleQueryResult$1", f = "SelectPlaylistViewModel.kt", l = {BR.isSeeAllVisible}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p522zh.m<com.apple.android.medialibrary.results.l> f39609b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ SelectPlaylistViewModel f39610c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p522zh.m<com.apple.android.medialibrary.results.l> mVar, SelectPlaylistViewModel selectPlaylistViewModel, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f39609b = mVar;
            this.f39610c = selectPlaylistViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f39609b, this.f39610c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39608a;
            try {
                if (i10 == 0) {
                    p020ai.r.b(obj);
                    p522zh.m<com.apple.android.medialibrary.results.l> mVar = this.f39609b;
                    this.f39608a = 1;
                    obj = P0.a(mVar, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p020ai.r.b(obj);
                }
                ExtensionsKt.x(this.f39610c.getLibraryUserPlaylistResultLiveData(), (com.apple.android.medialibrary.results.l) obj);
            } catch (Exception unused) {
                String unused2 = SelectPlaylistViewModel.TAG;
            }
            return Unit.f62964a;
        }
    }

    static {
        String strI = kotlin.jvm.internal.G.f62970a.b(SelectPlaylistViewModel.class).i();
        if (strI == null) {
            strI = "";
        }
        TAG = strI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectPlaylistViewModel(com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface, com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        kotlin.jvm.internal.l.g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(notifyActivityOfChanges, "notifyActivityOfChanges");
        o0 o0VarB = q0.b(1, 0, Pj.a.DROP_OLDEST, 2);
        this._duplicatesDialogEvents = o0VarB;
        this.duplicatesDialogEvents = Q0.e(o0VarB);
        this.suggestedPlaylistResultLiveData = p020ai.l.b(new F(1));
        this.libraryUserPlaylistResultLiveData = p020ai.l.b(new Sa.G(3));
        this.libraryUserPlaylistWithAddToPlaylistItemResultLiveData = p020ai.l.b(new C1130i(2));
        this.libraryUserPlaylistWithAddToPlaylistItem = Transformations.b(getLibraryUserPlaylistResultLiveData(), new Z.k(this, 5));
        this.launchMode = 0;
        this.searchResultsLiveData = new MutableLiveData<>();
        this.liveDataObserver = new u(this, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSelectedItemToPlaylist$lambda$9(SelectPlaylistViewModel selectPlaylistViewModel, OnDuplicatesDialogEvent onDuplicatesDialogEvent) {
        selectPlaylistViewModel._duplicatesDialogEvents.a(new OnDuplicatesDialogEvent(onDuplicatesDialogEvent.f37805b, onDuplicatesDialogEvent.f37806c, new w(onDuplicatesDialogEvent, selectPlaylistViewModel)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSelectedItemToPlaylist$lambda$9$lambda$8(OnDuplicatesDialogEvent onDuplicatesDialogEvent, SelectPlaylistViewModel selectPlaylistViewModel, boolean z10) {
        onDuplicatesDialogEvent.f37807d.a(z10);
        selectPlaylistViewModel._duplicatesDialogEvents.h();
    }

    private final void createSearchSession() {
        if (this.searchSession == null) {
            this.searchSession = MediaApiRepository.DefaultImpls.createMediaApiSearchSession$default(MediaApiRepositoryHolder.INSTANCE.getInstance(), MediaApiRepository.SearchSessionType.LIBRARY, c0.a(this), null, 4, null);
            C1699g.c(c0.a(this), null, null, new c(null), 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MutableLiveData<Set<Long>> getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData() {
        return (MutableLiveData) this.libraryUserPlaylistWithAddToPlaylistItemResultLiveData.getValue();
    }

    private final MutableLiveData<Set<Long>> getPlaylistContainersWithItemToAdd() {
        String id2;
        N6.i.a aVar = new N6.i.a();
        aVar.b(N6.i.b.USER_CREATED_PLAYLISTS);
        aVar.f13196o = N6.i.b.COLLABORATIVE_PLAYLISTS.a() | aVar.f13196o;
        aVar.f13176a = N6.l.a(N6.l.a.BY_TITLE);
        N6.g gVarA = aVar.a();
        CollectionItemView collectionItemView = this.itemToAddToPlaylist;
        if (collectionItemView == null || collectionItemView.getPersistentId() != 0) {
            CollectionItemView collectionItemView2 = this.itemToAddToPlaylist;
            long persistentId = collectionItemView2 != null ? collectionItemView2.getPersistentId() : 0L;
            CollectionItemView collectionItemView3 = this.itemToAddToPlaylist;
            if (collectionItemView3 != null) {
                collectionItemView3.getPersistentId();
            }
            ((N6.h) gVarA).f13172k = new M6.d(MediaLibrary.e.EntityTypeTrack, M6.d.b.ID_TYPE_PID, persistentId);
        } else {
            CollectionItemView collectionItemView4 = this.itemToAddToPlaylist;
            Long lR = (collectionItemView4 == null || (id2 = collectionItemView4.getId()) == null) ? null : Gj.v.r(id2);
            if (lR == null) {
                CollectionItemView collectionItemView5 = this.itemToAddToPlaylist;
                if (collectionItemView5 != null) {
                    collectionItemView5.getTitle();
                }
                return getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData();
            }
            ((N6.h) gVarA).f13172k = new M6.d(MediaLibrary.e.EntityTypeTrack, M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID, lR.longValue());
        }
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new d((N6.i) gVarA, this, null), 2);
        return getLibraryUserPlaylistWithAddToPlaylistItemResultLiveData();
    }

    public static /* synthetic */ void getRecentAndUserPlaylistFromLibrary$default(SelectPlaylistViewModel selectPlaylistViewModel, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        selectPlaylistViewModel.getRecentAndUserPlaylistFromLibrary(str);
    }

    private final N6.g.a getSearchDownloadState(N6.g libraryQueryParams) {
        N6.g.a downloadState;
        if (!(libraryQueryParams instanceof N6.a)) {
            return (libraryQueryParams == null || (downloadState = libraryQueryParams.getDownloadState()) == null) ? N6.g.a.None : downloadState;
        }
        N6.g.a aVar = ((N6.a) libraryQueryParams).f13133r;
        kotlin.jvm.internal.l.d(aVar);
        return aVar;
    }

    private final void getUserPlaylistFromLibraryBySearchTerm(String searchTerm) {
        MediaApiSearchSession mediaApiSearchSession;
        N6.g libraryPlaylistsParams = new LibraryQueryHelper(false).getLibraryPlaylistsParams(this.parentPidForNewPlaylists, p042bi.o.t(N6.i.b.USER_CREATED_PLAYLISTS, N6.i.b.COLLABORATIVE_PLAYLISTS));
        libraryPlaylistsParams.b(getSearchDownloadState(libraryPlaylistsParams));
        if (searchTerm == null || (mediaApiSearchSession = this.searchSession) == null) {
            return;
        }
        mediaApiSearchSession.searchLibrary(searchTerm, libraryPlaylistsParams, MediaLibrary.e.EntityTypeContainer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData libraryUserPlaylistResultLiveData_delegate$lambda$1() {
        return new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H libraryUserPlaylistWithAddToPlaylistItem$lambda$3(SelectPlaylistViewModel selectPlaylistViewModel, com.apple.android.medialibrary.results.l lVar) {
        return selectPlaylistViewModel.getPlaylistContainersWithItemToAdd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableLiveData libraryUserPlaylistWithAddToPlaylistItemResultLiveData_delegate$lambda$2() {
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
    public final Object queryItemCount(M6.d dVar, N6.g gVar, Continuation<? super Integer> continuation) {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i10 = fVar.f39607c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f39607c = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objG = fVar.f39605a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = fVar.f39607c;
        if (i11 == 0) {
            p020ai.r.b(objG);
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 == null) {
                return new Integer(0);
            }
            p522zh.m<com.apple.android.medialibrary.results.l> mVarE = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).e(dVar, gVar);
            fVar.f39607c = 1;
            objG = B3.h.g(mVarE, fVar);
            if (objG == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objG);
        }
        kotlin.jvm.internal.l.f(objG, "await(...)");
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) objG;
        try {
            return new Integer(lVar.getItemCount());
        } finally {
            lVar.release();
        }
    }

    private final void subscribeAndHandleQueryResult(p522zh.m<com.apple.android.medialibrary.results.l> queryResult) {
        if (queryResult == null) {
            return;
        }
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b, null, new g(queryResult, this, null), 2);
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
        b bVar;
        String socialProfileId;
        String str;
        N6.g fVar;
        MediaEntity mediaEntity2;
        Object objQueryItemCount;
        M6.d dVar;
        p522zh.m bVar2;
        SelectPlaylistViewModel selectPlaylistViewModel;
        int i10;
        CollectionItemView collectionItemView;
        MediaEntity mediaEntity3;
        N6.g gVar;
        SVMediaError sVMediaError;
        MediaEntity mediaEntity4;
        CollectionItemView collectionItemView2;
        BaseContentItem baseContentItem;
        final SelectPlaylistViewModel selectPlaylistViewModel2 = this;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i11 = bVar.f39593j;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                bVar.f39593j = i11 - Integer.MIN_VALUE;
            } else {
                bVar = selectPlaylistViewModel2.new b(continuation);
            }
        } else {
            bVar = selectPlaylistViewModel2.new b(continuation);
        }
        Object objQueryItemCount2 = bVar.f39591g;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = bVar.f39593j;
        try {
            try {
                if (i12 == 0) {
                    p020ai.r.b(objQueryItemCount2);
                    MediaLibrary.e eVar = MediaLibrary.e.EntityTypeContainer;
                    M6.d.b bVar3 = M6.d.b.ID_TYPE_PID;
                    Long persistentId = mediaEntity.getPersistentId();
                    M6.d dVar2 = new M6.d(eVar, bVar3, persistentId != null ? persistentId.longValue() : 0L);
                    dVar2.f12307a.get().setFromCollectionLibrary(true);
                    F9.a aVar2 = selectPlaylistViewModel2.filterByEntity;
                    if (aVar2 != null) {
                        String str2 = TAG;
                        kotlin.jvm.internal.l.d(aVar2);
                        M6.d dVarC = F9.o.c(selectPlaylistViewModel2.filterByEntity);
                        if (dVarC != null) {
                            dVar2.e(Bd.c.l(dVarC));
                        } else {
                            Nj.K.c(Log.e(str2, "addItemToPlaylist filterByEntity is not supported "));
                        }
                    }
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                    AppleMusicApplication.a.a();
                    UserProfile userProfileC = Xa.c.c();
                    if (userProfileC == null || (socialProfileId = userProfileC.getSocialProfileId()) == null) {
                        socialProfileId = "";
                    }
                    str = socialProfileId;
                    N6.f.a aVar3 = new N6.f.a();
                    aVar3.f13181f = false;
                    fVar = new N6.f(aVar3);
                    bVar.f39585a = selectPlaylistViewModel2;
                    mediaEntity2 = mediaEntity;
                    bVar.f39586b = mediaEntity2;
                    bVar.f39587c = dVar2;
                    bVar.f39588d = str;
                    bVar.f39589e = fVar;
                    bVar.f39593j = 1;
                    objQueryItemCount = selectPlaylistViewModel2.queryItemCount(dVar2, fVar, bVar);
                    if (objQueryItemCount != aVar) {
                        dVar = dVar2;
                    }
                    return aVar;
                }
                if (i12 == 1) {
                    N6.g gVar2 = (N6.g) bVar.f39589e;
                    str = (String) bVar.f39588d;
                    M6.d dVar3 = (M6.d) bVar.f39587c;
                    MediaEntity mediaEntity5 = bVar.f39586b;
                    SelectPlaylistViewModel selectPlaylistViewModel3 = (SelectPlaylistViewModel) bVar.f39585a;
                    p020ai.r.b(objQueryItemCount2);
                    objQueryItemCount = objQueryItemCount2;
                    mediaEntity2 = mediaEntity5;
                    dVar = dVar3;
                    fVar = gVar2;
                    selectPlaylistViewModel2 = selectPlaylistViewModel3;
                } else {
                    if (i12 == 2) {
                        i10 = bVar.f39590f;
                        collectionItemView = (CollectionItemView) bVar.f39589e;
                        gVar = (N6.g) bVar.f39588d;
                        M6.d dVar4 = (M6.d) bVar.f39587c;
                        mediaEntity3 = bVar.f39586b;
                        SelectPlaylistViewModel selectPlaylistViewModel4 = (SelectPlaylistViewModel) bVar.f39585a;
                        p020ai.r.b(objQueryItemCount2);
                        dVar = dVar4;
                        selectPlaylistViewModel = selectPlaylistViewModel4;
                        sVMediaError = (SVMediaError) objQueryItemCount2;
                        kotlin.jvm.internal.l.d(sVMediaError);
                        if (sVMediaError.code() != SVMediaError.a.NoError) {
                            Objects.toString(sVMediaError.code());
                            return Boolean.FALSE;
                        }
                        kotlin.jvm.internal.l.d(dVar);
                        bVar.f39585a = selectPlaylistViewModel;
                        bVar.f39586b = mediaEntity3;
                        bVar.f39587c = collectionItemView;
                        bVar.f39588d = null;
                        bVar.f39589e = null;
                        bVar.f39590f = i10;
                        bVar.f39593j = 3;
                        objQueryItemCount2 = selectPlaylistViewModel.queryItemCount(dVar, gVar, bVar);
                        if (objQueryItemCount2 == aVar) {
                            mediaEntity4 = mediaEntity3;
                            p248lh.b.b().f(new SnackBarEvent(W7.d.c.ADD_TO_PLAYLIST_SONGS, mediaEntity4.getTitle(), ((Number) objQueryItemCount2).intValue() - i10));
                            if (!selectPlaylistViewModel.isAddingMultipleItems) {
                                p202ja.Y y10 = p202ja.Y.f60604a;
                                bVar.f39585a = collectionItemView;
                                bVar.f39586b = null;
                                bVar.f39587c = null;
                                bVar.f39593j = 4;
                                objQueryItemCount2 = y10.d(bVar);
                                if (objQueryItemCount2 != aVar) {
                                    collectionItemView2 = collectionItemView;
                                }
                            }
                            return Boolean.TRUE;
                        }
                        return aVar;
                    }
                    if (i12 == 3) {
                        i10 = bVar.f39590f;
                        collectionItemView = (CollectionItemView) bVar.f39587c;
                        mediaEntity4 = bVar.f39586b;
                        selectPlaylistViewModel = (SelectPlaylistViewModel) bVar.f39585a;
                        p020ai.r.b(objQueryItemCount2);
                        p248lh.b.b().f(new SnackBarEvent(W7.d.c.ADD_TO_PLAYLIST_SONGS, mediaEntity4.getTitle(), ((Number) objQueryItemCount2).intValue() - i10));
                        if (!selectPlaylistViewModel.isAddingMultipleItems) {
                            p202ja.Y y11 = p202ja.Y.f60604a;
                            bVar.f39585a = collectionItemView;
                            bVar.f39586b = null;
                            bVar.f39587c = null;
                            bVar.f39593j = 4;
                            objQueryItemCount2 = y11.d(bVar);
                            if (objQueryItemCount2 != aVar) {
                                collectionItemView2 = collectionItemView;
                            }
                            return aVar;
                        }
                        return Boolean.TRUE;
                    }
                    if (i12 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    collectionItemView2 = (CollectionItemView) bVar.f39585a;
                    p020ai.r.b(objQueryItemCount2);
                }
                if (objQueryItemCount2 == MediaLibrary.b.AddToPlaylistBehaviorAddToLibrary) {
                    collectionItemView2.setInLibrary(true);
                    AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent = new AddToLibrarySuccessMLEvent(collectionItemView2.getId(), 3);
                    baseContentItem = collectionItemView2 instanceof BaseContentItem ? (BaseContentItem) collectionItemView2 : null;
                    if (baseContentItem != null) {
                        baseContentItem.getArtistId();
                    }
                    P9.f.a(new P9.d(27, addToLibrarySuccessMLEvent));
                }
                return Boolean.TRUE;
                String str3 = str;
                int iIntValue = ((Number) objQueryItemCount).intValue();
                CollectionItemView collectionItemView3 = selectPlaylistViewModel2.itemToAddToPlaylist;
                if (collectionItemView3 == null) {
                    return Boolean.FALSE;
                }
                List listM0 = selectPlaylistViewModel2.isAddingMultipleItems ? p042bi.v.M0(((PlaylistCollectionItem) collectionItemView3).getChildren().values()) : Bd.c.l(collectionItemView3);
                ?? r14 = new PlaylistDialogJNIConnectorKotlin.a() { // from class: com.apple.android.music.collection.mediaapi.viewmodel.v
                    @Override // com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin.a
                    public final void onEvent(OnDuplicatesDialogEvent onDuplicatesDialogEvent) {
                        SelectPlaylistViewModel.addSelectedItemToPlaylist$lambda$9(this.f39648a, onDuplicatesDialogEvent);
                    }
                };
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 == null) {
                    return Boolean.FALSE;
                }
                com.apple.android.medialibrary.library.a aVar4 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                if (aVar4.isReady()) {
                    bVar2 = new Mh.b(new A6.h(aVar4, r14, dVar, listM0, str3));
                } else {
                    bVar2 = p522zh.m.e(new A6.b("addItemsToPlaylist error, state = " + aVar4.f37779h));
                }
                bVar.f39585a = selectPlaylistViewModel2;
                bVar.f39586b = mediaEntity2;
                bVar.f39587c = dVar;
                bVar.f39588d = fVar;
                bVar.f39589e = collectionItemView3;
                bVar.f39590f = iIntValue;
                bVar.f39593j = 2;
                Object objG = B3.h.g(bVar2, bVar);
                if (objG != aVar) {
                    N6.g gVar3 = fVar;
                    selectPlaylistViewModel = selectPlaylistViewModel2;
                    i10 = iIntValue;
                    collectionItemView = collectionItemView3;
                    mediaEntity3 = mediaEntity2;
                    objQueryItemCount2 = objG;
                    gVar = gVar3;
                    sVMediaError = (SVMediaError) objQueryItemCount2;
                    kotlin.jvm.internal.l.d(sVMediaError);
                    if (sVMediaError.code() != SVMediaError.a.NoError) {
                        Objects.toString(sVMediaError.code());
                        return Boolean.FALSE;
                    }
                    kotlin.jvm.internal.l.d(dVar);
                    bVar.f39585a = selectPlaylistViewModel;
                    bVar.f39586b = mediaEntity3;
                    bVar.f39587c = collectionItemView;
                    bVar.f39588d = null;
                    bVar.f39589e = null;
                    bVar.f39590f = i10;
                    bVar.f39593j = 3;
                    objQueryItemCount2 = selectPlaylistViewModel.queryItemCount(dVar, gVar, bVar);
                    if (objQueryItemCount2 == aVar) {
                        mediaEntity4 = mediaEntity3;
                        p248lh.b.b().f(new SnackBarEvent(W7.d.c.ADD_TO_PLAYLIST_SONGS, mediaEntity4.getTitle(), ((Number) objQueryItemCount2).intValue() - i10));
                        if (!selectPlaylistViewModel.isAddingMultipleItems) {
                            p202ja.Y y12 = p202ja.Y.f60604a;
                            bVar.f39585a = collectionItemView;
                            bVar.f39586b = null;
                            bVar.f39587c = null;
                            bVar.f39593j = 4;
                            objQueryItemCount2 = y12.d(bVar);
                            if (objQueryItemCount2 != aVar) {
                                collectionItemView2 = collectionItemView;
                                if (objQueryItemCount2 == MediaLibrary.b.AddToPlaylistBehaviorAddToLibrary) {
                                    collectionItemView2.setInLibrary(true);
                                    AddToLibrarySuccessMLEvent addToLibrarySuccessMLEvent2 = new AddToLibrarySuccessMLEvent(collectionItemView2.getId(), 3);
                                    if (collectionItemView2 instanceof BaseContentItem) {
                                    }
                                    if (baseContentItem != null) {
                                        baseContentItem.getArtistId();
                                    }
                                    P9.f.a(new P9.d(27, addToLibrarySuccessMLEvent2));
                                }
                            }
                        }
                        return Boolean.TRUE;
                    }
                }
                return aVar;
            } catch (Exception unused) {
                return Boolean.FALSE;
            }
        } catch (Exception unused2) {
        }
    }

    public final n0<OnDuplicatesDialogEvent> getDuplicatesDialogEvents() {
        return this.duplicatesDialogEvents;
    }

    public final F9.a getFilterByEntity() {
        return this.filterByEntity;
    }

    public final CollectionItemView getItemToAddToPlaylist() {
        return this.itemToAddToPlaylist;
    }

    public final MutableLiveData<com.apple.android.medialibrary.results.l> getLibraryUserPlaylistResultLiveData() {
        return (MutableLiveData) this.libraryUserPlaylistResultLiveData.getValue();
    }

    public final H<Set<Long>> getLibraryUserPlaylistWithAddToPlaylistItem() {
        return this.libraryUserPlaylistWithAddToPlaylistItem;
    }

    public final long getParentPidForNewPlaylists() {
        return this.parentPidForNewPlaylists;
    }

    public final void getRecentAndUserPlaylistFromLibrary(String searchTerm) {
        SelectPlaylistViewModel selectPlaylistViewModel;
        Mh.i iVarF;
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r() : false) {
            if (!(searchTerm == null || searchTerm.length() == 0)) {
                getUserPlaylistFromLibraryBySearchTerm(searchTerm);
                return;
            }
            long j10 = this.parentPidForNewPlaylists;
            LibraryQueryHelper libraryQueryHelper = new LibraryQueryHelper(false);
            MediaLibrary mediaLibraryD1 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD1 == null) {
                return;
            }
            p522zh.m<com.apple.android.medialibrary.results.l> libraryRecentPlaylists = libraryQueryHelper.getLibraryRecentPlaylists(this.parentPidForNewPlaylists, 4);
            if (libraryRecentPlaylists != null) {
                selectPlaylistViewModel = this;
                iVarF = libraryRecentPlaylists.f(selectPlaylistViewModel.new e(libraryQueryHelper, j10, mediaLibraryD1));
            } else {
                selectPlaylistViewModel = this;
                iVarF = null;
            }
            selectPlaylistViewModel.subscribeAndHandleQueryResult(iVarF);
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
            this.filterByEntity = (F9.a) extra.getParcelable("intent_key_filter_by_entity");
            boolean z10 = extra.getBoolean("intent_key_is_playlist_folder", false);
            this.isFolderPlaylist = z10;
            if (z10) {
                this.parentPidForNewPlaylists = extra.getLong("medialibrary_pid", 0L);
            }
            this.isLibraryContext = isLibraryContext;
            createSearchSession();
        }
    }

    public final void setFilterByEntity(F9.a aVar) {
        this.filterByEntity = aVar;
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
        kotlin.jvm.internal.l.g(mutableLiveData, "<set-?>");
        this.searchResultsLiveData = mutableLiveData;
    }

    public final void setShowOfflineContentOnly(boolean z10) {
        this.isShowOfflineContentOnly = z10;
    }

    private static /* synthetic */ void getLaunchMode$annotations() {
    }
}
