package com.apple.android.music.mediaapi.repository;

import G6.h;
import G6.j;
import Gj.A;
import M6.d;
import N6.f;
import N6.g;
import Nj.C1699g;
import Nj.C1727u0;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.K;
import Nj.Y;
import Oh.o;
import Qj.C1824b0;
import Qj.InterfaceC1832g;
import Rj.t;
import android.content.Context;
import android.util.Log;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.H;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.l;
import com.apple.android.mediaservices.javanative.utils.SVSearchMatcher;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.ErrorMeta;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amskit.AMSException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p020ai.n;
import p020ai.r;
import p042bi.v;
import p150gi.e;
import p150gi.i;
import p242la.C5335f0;
import p308oi.p;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0016j\b\u0012\u0004\u0012\u00020\u0014`\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0006\u0010)\u001a\u00020\u000fH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b,\u0010\u0012J\u0017\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u0010\fJ-\u00101\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001a2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b1\u00102R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u00108R\u001c\u0010:\u001a\n 9*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020%0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010F\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010BR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010K\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010;¨\u0006L"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "LNj/G;", "scope", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "mediaApiResponse", "", "onlyDownloads", "<init>", "(LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/lang/Boolean;)V", "", "initPlaylistInCatalogueSearch", "()V", "loadAllSearchInPlaylistCatalogue", "(LNj/G;)V", "", "searchTerm", "searchPlaylistItemsCatalogue", "(Ljava/lang/String;)V", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "searchEntities", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "searchICUSearch", "(Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/LinkedHashSet;", "", "searchResultsList", "prepareAndSendSearchPlaylistItemsCatalogueResults", "(Ljava/lang/String;Ljava/util/List;)V", "searchPlaylistItemsInLibrary", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/medialibrary/results/n;", "searchQueryResults", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "transformPlaylistItemsInLibrarySearchResultsToMediaApi", "(Lcom/apple/android/medialibrary/results/n;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "mediaApiSearchResultsResponse", "sendResults", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V", AMSException.ErrorDescription, "reportError", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Ljava/lang/String;)V", "searchPlaylistItems", "Landroidx/lifecycle/H;", "searchResultsResponseObservable", "()Landroidx/lifecycle/H;", "cancel", "searchPlaylistItemsCatalogueBruteForce", "(Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getMediaApiResponse", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "lastSearchedTerm", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "LNj/r0;", "searchPlaylistItemsJob", "LNj/r0;", "Landroidx/lifecycle/MutableLiveData;", "searchResultsResponseLiveData", "Landroidx/lifecycle/MutableLiveData;", "loadAllPaginationJob", "mediaApiResponseCallbacksFlowJob", "LN6/f;", "itemsQueryParams", "LN6/f;", "localLanguage", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaApiPlaylistSearchSessionImpl implements MediaApiPlaylistSearchSession {
    private final String TAG;
    private f itemsQueryParams;
    private String lastSearchedTerm;
    private InterfaceC1721r0 loadAllPaginationJob;
    private String localLanguage;
    private final MediaApiResponse mediaApiResponse;
    private InterfaceC1721r0 mediaApiResponseCallbacksFlowJob;
    private final G scope;
    private InterfaceC1721r0 searchPlaylistItemsJob;
    private final MutableLiveData<MediaApiSearchResultsResponse> searchResultsResponseLiveData;
    private MediaApiRepository.SearchSessionType sessionType;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[l.a.values().length];
            try {
                iArr[l.a.ITEMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1", f = "MediaApiPlaylistSearchSessionImpl.kt", l = {BR.hideSeparator}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"LA9/a;", "kotlin.jvm.PlatformType", "it", "", "<anonymous>", "(LA9/a;)V"}, k = 3, mv = {2, 1, 0})
        @e(c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1", f = "MediaApiPlaylistSearchSessionImpl.kt", l = {}, m = "invokeSuspend")
        public static final class C05411 extends i implements p<A9.a, Continuation<? super Unit>, Object> {
            final /* synthetic */ G $$this$launch;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ MediaApiPlaylistSearchSessionImpl this$0;

            /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1$WhenMappings */
            /* JADX INFO: compiled from: MusicApp */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[A9.b.values().length];
                    try {
                        iArr[A9.b.OFF.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[A9.b.ON_PAGE_LOADED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[A9.b.ON_PAGE_LOADING.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[A9.b.ON_PAGE_LOADING_ERROR.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05411(MediaApiPlaylistSearchSessionImpl mediaApiPlaylistSearchSessionImpl, G g10, Continuation<? super C05411> continuation) {
                super(2, continuation);
                this.this$0 = mediaApiPlaylistSearchSessionImpl;
                this.$$this$launch = g10;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C05411 c05411 = new C05411(this.this$0, this.$$this$launch, continuation);
                c05411.L$0 = obj;
                return c05411;
            }

            @Override // p308oi.p
            public final Object invoke(A9.a aVar, Continuation<? super Unit> continuation) {
                return ((C05411) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                InterfaceC1721r0 interfaceC1721r0;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                A9.a aVar2 = (A9.a) this.L$0;
                String unused = this.this$0.TAG;
                Objects.toString(aVar2.f367a);
                int[] iArr = WhenMappings.$EnumSwitchMapping$0;
                A9.b bVar = aVar2.f367a;
                int i10 = iArr[bVar.ordinal()];
                if (i10 == 1 || i10 == 2) {
                    String str = this.this$0.lastSearchedTerm;
                    if (str == null || A.Q(str)) {
                        K.c(Log.e(this.this$0.TAG, "SearchTerm is null or Pagination OFF "));
                    } else if (bVar == A9.b.ON_PAGE_LOADED) {
                        this.this$0.searchPlaylistItems(str);
                    }
                    String unused2 = this.this$0.TAG;
                    InterfaceC1721r0 interfaceC1721r1 = this.this$0.loadAllPaginationJob;
                    if (interfaceC1721r1 != null) {
                        interfaceC1721r1.isActive();
                    }
                    if (this.this$0.loadAllPaginationJob == null || ((interfaceC1721r0 = this.this$0.loadAllPaginationJob) != null && !interfaceC1721r0.isActive())) {
                        this.this$0.loadAllSearchInPlaylistCatalogue(this.$$this$launch);
                    }
                } else if (i10 != 3) {
                    if (i10 != 4) {
                        throw new n();
                    }
                    K.c(Log.e(this.this$0.TAG, " There has been an error while paginating "));
                }
                return Unit.f62964a;
            }
        }

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = MediaApiPlaylistSearchSessionImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            InterfaceC1832g interfaceC1832gA;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                G g10 = (G) this.L$0;
                MutableLiveData<A9.a> mediaApiResponseEventLiveData = MediaApiPlaylistSearchSessionImpl.this.getMediaApiResponse().getMediaApiResponseEventLiveData();
                if (mediaApiResponseEventLiveData != null && (interfaceC1832gA = C2916n.a(mediaApiResponseEventLiveData)) != null) {
                    C05411 c05411 = new C05411(MediaApiPlaylistSearchSessionImpl.this, g10, null);
                    this.label = 1;
                    Object objCollect = interfaceC1832gA.collect(new C1824b0.a(t.f18531a, c05411), this);
                    if (objCollect != p129fi.a.COROUTINE_SUSPENDED) {
                        objCollect = Unit.f62964a;
                    }
                    if (objCollect != p129fi.a.COROUTINE_SUSPENDED) {
                        objCollect = Unit.f62964a;
                    }
                    if (objCollect == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1", f = "MediaApiPlaylistSearchSessionImpl.kt", l = {BR.horizontalPaddingOverride}, m = "invokeSuspend")
    public static final class C37761 extends i implements p<G, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @e(c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1$1", f = "MediaApiPlaylistSearchSessionImpl.kt", l = {}, m = "invokeSuspend")
        public static final class C05421 extends i implements p<Boolean, Continuation<? super Unit>, Object> {
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ MediaApiPlaylistSearchSessionImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05421(MediaApiPlaylistSearchSessionImpl mediaApiPlaylistSearchSessionImpl, Continuation<? super C05421> continuation) {
                super(2, continuation);
                this.this$0 = mediaApiPlaylistSearchSessionImpl;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C05421 c05421 = new C05421(this.this$0, continuation);
                c05421.Z$0 = ((Boolean) obj).booleanValue();
                return c05421;
            }

            @Override // p308oi.p
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                String unused = this.this$0.TAG;
                return Unit.f62964a;
            }

            public final Object invoke(boolean z10, Continuation<? super Unit> continuation) {
                return ((C05421) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.f62964a);
            }
        }

        public C37761(Continuation<? super C37761> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C37761 c37761 = MediaApiPlaylistSearchSessionImpl.this.new C37761(continuation);
            c37761.L$0 = obj;
            return c37761;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C37761) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            MediaApiPlaylistSearchSessionImpl mediaApiPlaylistSearchSessionImpl;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                G g10 = (G) this.L$0;
                String unused = MediaApiPlaylistSearchSessionImpl.this.TAG;
                MediaApiPlaylistSearchSessionImpl mediaApiPlaylistSearchSessionImpl2 = MediaApiPlaylistSearchSessionImpl.this;
                MediaApiResponse mediaApiResponse = mediaApiPlaylistSearchSessionImpl2.getMediaApiResponse();
                C05421 c05421 = new C05421(MediaApiPlaylistSearchSessionImpl.this, null);
                this.L$0 = mediaApiPlaylistSearchSessionImpl2;
                this.label = 1;
                obj = mediaApiResponse.loadAll(g10, c05421, this);
                if (obj == aVar) {
                    return aVar;
                }
                mediaApiPlaylistSearchSessionImpl = mediaApiPlaylistSearchSessionImpl2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaApiPlaylistSearchSessionImpl = (MediaApiPlaylistSearchSessionImpl) this.L$0;
                r.b(obj);
            }
            mediaApiPlaylistSearchSessionImpl.loadAllPaginationJob = (InterfaceC1721r0) obj;
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItems$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItems$1", f = "MediaApiPlaylistSearchSessionImpl.kt", l = {BR.duration}, m = "invokeSuspend")
    public static final class C37771 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $searchTerm;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C37771(String str, Continuation<? super C37771> continuation) {
            super(2, continuation);
            this.$searchTerm = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiPlaylistSearchSessionImpl.this.new C37771(this.$searchTerm, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C37771) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                if (MediaApiPlaylistSearchSessionImpl.this.sessionType == MediaApiRepository.SearchSessionType.CATALOGUE) {
                    MediaApiPlaylistSearchSessionImpl.this.searchPlaylistItemsCatalogue(this.$searchTerm);
                } else {
                    MediaApiPlaylistSearchSessionImpl mediaApiPlaylistSearchSessionImpl = MediaApiPlaylistSearchSessionImpl.this;
                    String str = this.$searchTerm;
                    this.label = 1;
                    if (mediaApiPlaylistSearchSessionImpl.searchPlaylistItemsInLibrary(str, this) == aVar) {
                        return aVar;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1", f = "MediaApiPlaylistSearchSessionImpl.kt", l = {}, m = "invokeSuspend")
    public static final class C37781 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaEntity[] $searchEntities;
        final /* synthetic */ String $searchTerm;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C37781(String str, MediaEntity[] mediaEntityArr, Continuation<? super C37781> continuation) {
            super(2, continuation);
            this.$searchTerm = str;
            this.$searchEntities = mediaEntityArr;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiPlaylistSearchSessionImpl.this.new C37781(this.$searchTerm, this.$searchEntities, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C37781) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            System.currentTimeMillis();
            String unused = MediaApiPlaylistSearchSessionImpl.this.TAG;
            try {
                LinkedHashSet linkedHashSetSearchICUSearch = MediaApiPlaylistSearchSessionImpl.this.searchICUSearch(this.$searchTerm, this.$searchEntities);
                System.currentTimeMillis();
                String unused2 = MediaApiPlaylistSearchSessionImpl.this.TAG;
                linkedHashSetSearchICUSearch.size();
                MediaEntity[] mediaEntityArr = this.$searchEntities;
                if (mediaEntityArr != null) {
                    new Integer(mediaEntityArr.length);
                }
                MediaApiPlaylistSearchSessionImpl.this.prepareAndSendSearchPlaylistItemsCatalogueResults(this.$searchTerm, v.M0(linkedHashSetSearchICUSearch));
            } catch (Exception e10) {
                MediaApiPlaylistSearchSessionImpl mediaApiPlaylistSearchSessionImpl = MediaApiPlaylistSearchSessionImpl.this;
                MediaApiSearchResultsResponse mediaApiSearchResultsResponse = new MediaApiSearchResultsResponse();
                mediaApiSearchResultsResponse.setSearchSessionType(MediaApiRepository.SearchSessionType.CATALOGUE);
                mediaApiPlaylistSearchSessionImpl.reportError(mediaApiSearchResultsResponse, " Error in Search Playlist in Catalogue " + e10.getMessage());
            }
            String unused3 = MediaApiPlaylistSearchSessionImpl.this.TAG;
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl", f = "MediaApiPlaylistSearchSessionImpl.kt", l = {BR.navBarHeight}, m = "searchPlaylistItemsInLibrary")
    public static final class C37791 extends p150gi.c {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C37791(Continuation<? super C37791> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiPlaylistSearchSessionImpl.this.searchPlaylistItemsInLibrary(null, this);
        }
    }

    public MediaApiPlaylistSearchSessionImpl(G scope, MediaApiResponse mediaApiResponse, Boolean bool) {
        MediaEntity mediaEntity;
        MediaEntity mediaEntity2;
        Long persistentId;
        kotlin.jvm.internal.l.g(scope, "scope");
        kotlin.jvm.internal.l.g(mediaApiResponse, "mediaApiResponse");
        this.scope = scope;
        this.mediaApiResponse = mediaApiResponse;
        this.TAG = "MediaApiPlaylistSearchSessionImpl";
        this.searchResultsResponseLiveData = new MutableLiveData<>();
        MediaEntity[] data = mediaApiResponse.getData();
        long jLongValue = (data == null || (mediaEntity2 = data[0]) == null || (persistentId = mediaEntity2.getPersistentId()) == null) ? 0L : persistentId.longValue();
        MediaEntity[] data2 = mediaApiResponse.getData();
        LibraryAttributes libraryAttributes = (data2 == null || (mediaEntity = data2[0]) == null) ? null : mediaEntity.getLibraryAttributes();
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        boolean isSmart = playlistLibraryAttributes != null ? playlistLibraryAttributes.getIsSmart() : false;
        boolean isFavoritePlaylist = playlistLibraryAttributes != null ? playlistLibraryAttributes.getIsFavoritePlaylist() : false;
        if (jLongValue <= 0) {
            this.sessionType = MediaApiRepository.SearchSessionType.CATALOGUE;
            initPlaylistInCatalogueSearch();
            return;
        }
        this.sessionType = MediaApiRepository.SearchSessionType.LIBRARY;
        f.a aVar = new f.a();
        aVar.b(g.c.MediaTypeSong);
        aVar.b(g.c.MediaTypeMusicVideo);
        aVar.f13181f = false;
        if (isFavoritePlaylist) {
            aVar.f13185j = true;
        }
        if (isSmart && !isFavoritePlaylist) {
            f.b collectionType = f.b.CollectionTypeSmartPlaylist;
            kotlin.jvm.internal.l.g(collectionType, "collectionType");
            aVar.f13157o = collectionType;
        }
        if (kotlin.jvm.internal.l.c(bool, Boolean.TRUE)) {
            aVar.f13178c = g.a.Downloaded;
        }
        this.itemsQueryParams = new f(aVar);
        d dVar = new d(MediaLibrary.e.EntityTypeContainer, d.b.ID_TYPE_PID, jLongValue);
        f fVar = this.itemsQueryParams;
        if (fVar != null) {
            fVar.f13172k = dVar;
        }
        this.localLanguage = (String) p042bi.n.S(Q6.a.b((Context) Oc.c.h().a().f2301a));
    }

    private final void initPlaylistInCatalogueSearch() {
        MutableLiveData<A9.a> mediaApiResponseEventLiveData = this.mediaApiResponse.getMediaApiResponseEventLiveData();
        A9.a value = mediaApiResponseEventLiveData != null ? mediaApiResponseEventLiveData.getValue() : null;
        Objects.toString(value != null ? value.f367a : null);
        G g10 = this.scope;
        Xj.c cVar = Y.f13596a;
        this.mediaApiResponseCallbacksFlowJob = C1699g.c(g10, Xj.b.f26480b, null, new AnonymousClass1(null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadAllSearchInPlaylistCatalogue(G scope) {
        InterfaceC1721r0 interfaceC1721r0 = this.loadAllPaginationJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.isActive();
        }
        InterfaceC1721r0 interfaceC1721r1 = this.loadAllPaginationJob;
        if (interfaceC1721r1 != null) {
            interfaceC1721r1.e0();
        }
        InterfaceC1721r0 interfaceC1721r2 = this.loadAllPaginationJob;
        if (interfaceC1721r2 != null) {
            if (interfaceC1721r2.isActive()) {
                return;
            }
            InterfaceC1721r0 interfaceC1721r3 = this.loadAllPaginationJob;
            if (interfaceC1721r3 != null && interfaceC1721r3.e0()) {
                return;
            }
        }
        C1699g.c(scope, null, null, new C37761(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareAndSendSearchPlaylistItemsCatalogueResults(String searchTerm, List<? extends MediaEntity> searchResultsList) {
        MediaApiSearchResultsResponse mediaApiSearchResultsResponse = new MediaApiSearchResultsResponse();
        mediaApiSearchResultsResponse.setSearchTerm(searchTerm);
        mediaApiSearchResultsResponse.setSearchSessionType(MediaApiRepository.SearchSessionType.CATALOGUE);
        SearchResultsResponse searchResultsResponse = new SearchResultsResponse();
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = new SearchResultsResponse.SearchSectionResultResponse((String) null, (String) null, (String) null, (String) null, (List) null, (Map) null, 63, (C5263g) null);
        searchSectionResultResponse.setData(searchResultsList);
        searchResultsResponse.setSong(searchSectionResultResponse);
        mediaApiSearchResultsResponse.setResults(searchResultsResponse);
        C9.G.m(searchSectionResultResponse);
        sendResults(mediaApiSearchResultsResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportError(MediaApiSearchResultsResponse mediaApiSearchResultsResponse, String description) {
        Error error = new Error((String) null, (Integer) null, (String) null, (String) null, (String) null, (ErrorMeta) null, 63, (C5263g) null);
        error.setTitle(description);
        mediaApiSearchResultsResponse.setError(error);
        this.searchResultsResponseLiveData.postValue(mediaApiSearchResultsResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinkedHashSet<MediaEntity> searchICUSearch(String searchTerm, MediaEntity[] searchEntities) {
        System.currentTimeMillis();
        LinkedHashSet<MediaEntity> linkedHashSet = new LinkedHashSet<>();
        SVSearchMatcher.SearchMatcherNative searchMatcherNative = new SVSearchMatcher.SearchMatcherNative(searchTerm, this.localLanguage, 3, false);
        if (searchEntities != null) {
            for (MediaEntity mediaEntity : searchEntities) {
                String title = mediaEntity.getTitle();
                if (searchMatcherNative.matches(title, 2)) {
                    linkedHashSet.add(mediaEntity);
                } else if (!searchMatcherNative.matches(title, 5)) {
                    InterfaceC1721r0 interfaceC1721r0 = this.searchPlaylistItemsJob;
                    if (interfaceC1721r0 != null && interfaceC1721r0.e0()) {
                        break;
                    }
                    Attributes attributes = mediaEntity.getAttributes();
                    String artistName = attributes != null ? attributes.getArtistName() : null;
                    if (artistName != null && !A.Q(artistName)) {
                        if (searchMatcherNative.matches(artistName, 2)) {
                            linkedHashSet.add(mediaEntity);
                        } else if (searchMatcherNative.matches(artistName, 5)) {
                            linkedHashSet.add(mediaEntity);
                        }
                    }
                } else {
                    linkedHashSet.add(mediaEntity);
                }
            }
        }
        System.currentTimeMillis();
        linkedHashSet.size();
        return linkedHashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void searchPlaylistItemsCatalogue(String searchTerm) {
        MediaEntity mediaEntity;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] data = this.mediaApiResponse.getData();
        MediaEntity[] entities = (data == null || (mediaEntity = data[0]) == null || (relationships = mediaEntity.getRelationships()) == null || (relationship = relationships.get("tracks")) == null) ? null : relationship.getEntities();
        G g10 = this.scope;
        Xj.c cVar = Y.f13596a;
        this.searchPlaylistItemsJob = C1699g.c(g10, Xj.b.f26480b, null, new C37781(searchTerm, entities, null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object searchPlaylistItemsInLibrary(String searchPattern, Continuation<? super Unit> continuation) {
        C37791 c37791;
        MediaApiSearchResultsResponse mediaApiSearchResultsResponse;
        String str;
        m mVarE;
        Object obj;
        String str2;
        if (continuation instanceof C37791) {
            c37791 = (C37791) continuation;
            int i10 = c37791.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c37791.label = i10 - Integer.MIN_VALUE;
            } else {
                c37791 = new C37791(continuation);
            }
        } else {
            c37791 = new C37791(continuation);
        }
        Object obj2 = c37791.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c37791.label;
        if (i11 == 0) {
            r.b(obj2);
            mediaApiSearchResultsResponse = new MediaApiSearchResultsResponse();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Objects.toString(this.itemsQueryParams);
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 != null) {
                f params = this.itemsQueryParams;
                com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                if (aVar2.r()) {
                    SVMediaLibrary.SVMediaLibraryPtr library = aVar2.f37778g;
                    int i12 = F6.p.f3947i;
                    kotlin.jvm.internal.l.g(library, "library");
                    kotlin.jvm.internal.l.g(searchPattern, "searchPattern");
                    kotlin.jvm.internal.l.g(params, "params");
                    E5.b idGenerator = aVar2.f37776e;
                    kotlin.jvm.internal.l.g(idGenerator, "idGenerator");
                    str = searchPattern;
                    F6.p pVar = new F6.p(library, str, params, aVar2, ((AtomicInteger) idGenerator.f3194a).getAndIncrement());
                    ExecutorService executorService = F6.n.f3939e;
                    o oVar = Wh.a.f25060a;
                    Mh.o oVarL = pVar.l(new Oh.d(executorService));
                    E6.a aVar3 = aVar2.f37775d;
                    mVarE = new Mh.g(new Mh.d(new Mh.f(oVarL, new G6.i(pVar, aVar3)), new h(pVar, aVar3)), new j(pVar, aVar3));
                } else {
                    str = searchPattern;
                    mVarE = m.e(new A6.b("searchForPlaylistItemsWithPattern error, state = " + aVar2.f37779h));
                }
                L0.g gVar = new L0.g(this, 5);
                c37791.L$0 = this;
                c37791.L$1 = str;
                c37791.L$2 = mediaApiSearchResultsResponse;
                c37791.J$0 = jCurrentTimeMillis;
                c37791.label = 1;
                Object objC = p515z9.j.c(mVarE, gVar, c37791);
                if (objC == aVar) {
                    return aVar;
                }
                obj = objC;
                str2 = str;
            } else {
                reportError(mediaApiSearchResultsResponse, " Library Search failed, ML is not ready ");
            }
            return Unit.f62964a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        MediaApiSearchResultsResponse mediaApiSearchResultsResponse2 = (MediaApiSearchResultsResponse) c37791.L$2;
        str2 = (String) c37791.L$1;
        MediaApiPlaylistSearchSessionImpl mediaApiPlaylistSearchSessionImpl = (MediaApiPlaylistSearchSessionImpl) c37791.L$0;
        r.b(obj2);
        mediaApiSearchResultsResponse = mediaApiSearchResultsResponse2;
        this = mediaApiPlaylistSearchSessionImpl;
        obj = obj2;
        com.apple.android.medialibrary.results.n nVar = (com.apple.android.medialibrary.results.n) obj;
        if (nVar == null) {
            this.reportError(mediaApiSearchResultsResponse, " Library Search failed, Query Results Error ");
            return Unit.f62964a;
        }
        SVQueryResultsNativeVector sVQueryResultsNativeVector = nVar.f37832b;
        if (sVQueryResultsNativeVector != null) {
            sVQueryResultsNativeVector.size();
        }
        System.currentTimeMillis();
        String str3 = this.TAG;
        String str4 = this.lastSearchedTerm;
        String str5 = nVar.f37831a;
        if (kotlin.jvm.internal.l.c(str5, str4)) {
            SearchResultsResponse searchResultsResponseTransformPlaylistItemsInLibrarySearchResultsToMediaApi = this.transformPlaylistItemsInLibrarySearchResultsToMediaApi(nVar);
            mediaApiSearchResultsResponse.setSearchTerm(str2);
            mediaApiSearchResultsResponse.setSearchSessionType(MediaApiRepository.SearchSessionType.LIBRARY);
            mediaApiSearchResultsResponse.setResults(searchResultsResponseTransformPlaylistItemsInLibrarySearchResultsToMediaApi);
            System.currentTimeMillis();
            this.sendResults(mediaApiSearchResultsResponse);
        } else {
            K.c(Log.e(this.TAG, "Not processing old search results " + str5));
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.apple.android.medialibrary.results.n searchPlaylistItemsInLibrary$lambda$2(MediaApiPlaylistSearchSessionImpl mediaApiPlaylistSearchSessionImpl, Throwable it) {
        kotlin.jvm.internal.l.g(it, "it");
        String str = mediaApiPlaylistSearchSessionImpl.TAG;
        return null;
    }

    private final void sendResults(MediaApiSearchResultsResponse mediaApiSearchResultsResponse) {
        InterfaceC1721r0 interfaceC1721r0 = this.searchPlaylistItemsJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.isActive();
        }
        InterfaceC1721r0 interfaceC1721r1 = this.searchPlaylistItemsJob;
        if (interfaceC1721r1 != null) {
            Boolean boolValueOf = interfaceC1721r1 != null ? Boolean.valueOf(interfaceC1721r1.isActive()) : null;
            kotlin.jvm.internal.l.d(boolValueOf);
            if (boolValueOf.booleanValue()) {
                this.searchResultsResponseLiveData.postValue(mediaApiSearchResultsResponse);
            }
        }
    }

    private final SearchResultsResponse transformPlaylistItemsInLibrarySearchResultsToMediaApi(com.apple.android.medialibrary.results.n searchQueryResults) {
        List<MediaEntity> data;
        MediaEntity[] data2;
        MediaEntity[] data3;
        SearchResultsResponse searchResultsResponse = new SearchResultsResponse();
        SVQueryResultsNativeVector sVQueryResultsNativeVector = searchQueryResults.f37832b;
        int size = sVQueryResultsNativeVector != null ? (int) sVQueryResultsNativeVector.size() : 0;
        for (int i10 = 0; i10 < size; i10++) {
            l lVarA = searchQueryResults.a(i10);
            if (lVarA != null) {
                SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = null;
                MediaApiResponse mediaApiResponseP = C9.G.p(lVarA, false, null, 6);
                new SearchResultsResponse.SearchSectionResultResponse((String) null, (String) null, (String) null, (String) null, (List) null, (Map) null, 63, (C5263g) null).setData((mediaApiResponseP == null || (data3 = mediaApiResponseP.getData()) == null) ? null : C5335f0.d(data3));
                lVarA.getItemCount();
                if (mediaApiResponseP != null) {
                    mediaApiResponseP.getData();
                }
                l.a aVar = lVarA.f37825a;
                Objects.toString(aVar);
                Objects.toString(aVar);
                if ((aVar == null ? -1 : WhenMappings.$EnumSwitchMapping$0[aVar.ordinal()]) == 1) {
                    if (mediaApiResponseP != null && (data2 = mediaApiResponseP.getData()) != null) {
                        ArrayList arrayList = null;
                        for (MediaEntity mediaEntity : data2) {
                            int contentType = mediaEntity.getContentType();
                            if (contentType == 1 || contentType == 2) {
                                if (searchSectionResultResponse == null) {
                                    searchSectionResultResponse = new SearchResultsResponse.SearchSectionResultResponse((String) null, (String) null, (String) null, (String) null, (List) null, (Map) null, 63, (C5263g) null);
                                }
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                searchSectionResultResponse.setData(arrayList);
                                arrayList.add(mediaEntity);
                            } else {
                                mediaEntity.getContentType();
                            }
                        }
                    }
                    if (searchSectionResultResponse != null && (data = searchSectionResultResponse.getData()) != null && (!data.isEmpty())) {
                        searchResultsResponse.setSong(searchSectionResultResponse);
                    }
                } else {
                    Objects.toString(aVar);
                }
                lVarA.release();
            }
        }
        return searchResultsResponse;
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession
    public void cancel() {
        InterfaceC1721r0 interfaceC1721r0 = this.loadAllPaginationJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.isActive();
        }
        InterfaceC1721r0 interfaceC1721r1 = this.searchPlaylistItemsJob;
        if (interfaceC1721r1 != null) {
            interfaceC1721r1.isActive();
        }
        InterfaceC1721r0 interfaceC1721r2 = this.loadAllPaginationJob;
        if (interfaceC1721r2 != null) {
            C1727u0.f(interfaceC1721r2, "Cancelling pagination ");
        }
        InterfaceC1721r0 interfaceC1721r3 = this.searchPlaylistItemsJob;
        if (interfaceC1721r3 != null) {
            C1727u0.f(interfaceC1721r3, "Cancelling Search");
        }
        InterfaceC1721r0 interfaceC1721r4 = this.mediaApiResponseCallbacksFlowJob;
        if (interfaceC1721r4 != null) {
            C1727u0.f(interfaceC1721r4, "Cancelling MAR callbacks");
        }
    }

    public final MediaApiResponse getMediaApiResponse() {
        return this.mediaApiResponse;
    }

    public final G getScope() {
        return this.scope;
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession
    public void searchPlaylistItems(String searchTerm) {
        kotlin.jvm.internal.l.g(searchTerm, "searchTerm");
        InterfaceC1721r0 interfaceC1721r0 = this.searchPlaylistItemsJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.lastSearchedTerm = searchTerm;
        G g10 = this.scope;
        Xj.c cVar = Y.f13596a;
        this.searchPlaylistItemsJob = C1699g.c(g10, Xj.b.f26480b, null, new C37771(searchTerm, null), 2);
    }

    public final List<MediaEntity> searchPlaylistItemsCatalogueBruteForce(String searchTerm, MediaEntity[] searchEntities) {
        String artistName;
        kotlin.jvm.internal.l.g(searchTerm, "searchTerm");
        if (searchEntities == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (MediaEntity mediaEntity : searchEntities) {
            String title = mediaEntity.getTitle();
            boolean z10 = true;
            if (!(title != null ? A.F(title, searchTerm, true) : false)) {
                Attributes attributes = mediaEntity.getAttributes();
                if (!((attributes == null || (artistName = attributes.getArtistName()) == null) ? false : A.F(artistName, searchTerm, true))) {
                    z10 = false;
                }
            }
            if (z10) {
                arrayList.add(mediaEntity);
            }
        }
        return arrayList;
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession
    public H<MediaApiSearchResultsResponse> searchResultsResponseObservable() {
        return this.searchResultsResponseLiveData;
    }
}
