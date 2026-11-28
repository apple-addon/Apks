package com.apple.android.music.mediaapi.repository;

import ai.C8537n;
import ai.C8541r;
import android.content.Context;
import android.util.Log;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.MutableLiveData;
import bi.C10075n;
import bi.C10083v;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10527n;
import com.apple.android.mediaservices.javanative.utils.SVSearchMatcher;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.ErrorMeta;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amskit.AMSException;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p006A6.C0076b;
import p009A9.C0093a;
import p009A9.EnumC0094b;
import p053C9.C0584G;
import p093E5.C1000b;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p115F6.AbstractC1304n;
import p115F6.C1306p;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p149Gj.C1708A;
import p234L0.C3414g;
import p259M6.C3651d;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p270Mh.C3761o;
import p280N6.C3918f;
import p280N6.InterfaceC3919g;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p306Oc.C4446c;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p342Q6.C4739a;
import p355Qj.C4855b0;
import p355Qj.InterfaceC4864g;
import p376Rj.C5505t;
import p475Wh.C7482a;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;
import p993z9.C25772j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0016j\b\u0012\u0004\u0012\u00020\u0014`\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010*\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0006\u0010)\u001a\u00020\u000fH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b,\u0010\u0012J\u0017\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0-H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u0010\fJ-\u00101\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001a2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b1\u00102R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u00108R\u001c\u0010:\u001a\n 9*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020%0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010F\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010BR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010K\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010;¨\u0006L"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;", "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;", "LNj/G;", "scope", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "mediaApiResponse", "", "onlyDownloads", "<init>", "(LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/lang/Boolean;)V", "", "initPlaylistInCatalogueSearch", "()V", "loadAllSearchInPlaylistCatalogue", "(LNj/G;)V", "", "searchTerm", "searchPlaylistItemsCatalogue", "(Ljava/lang/String;)V", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "searchEntities", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "searchICUSearch", "(Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/LinkedHashSet;", "", "searchResultsList", "prepareAndSendSearchPlaylistItemsCatalogueResults", "(Ljava/lang/String;Ljava/util/List;)V", "searchPlaylistItemsInLibrary", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/medialibrary/results/n;", "searchQueryResults", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "transformPlaylistItemsInLibrarySearchResultsToMediaApi", "(Lcom/apple/android/medialibrary/results/n;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "mediaApiSearchResultsResponse", "sendResults", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V", AMSException.ErrorDescription, "reportError", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Ljava/lang/String;)V", "searchPlaylistItems", "Landroidx/lifecycle/H;", "searchResultsResponseObservable", "()Landroidx/lifecycle/H;", "cancel", "searchPlaylistItemsCatalogueBruteForce", "(Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;", "LNj/G;", "getScope", "()LNj/G;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "getMediaApiResponse", "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "lastSearchedTerm", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "LNj/r0;", "searchPlaylistItemsJob", "LNj/r0;", "Landroidx/lifecycle/MutableLiveData;", "searchResultsResponseLiveData", "Landroidx/lifecycle/MutableLiveData;", "loadAllPaginationJob", "mediaApiResponseCallbacksFlowJob", "LN6/f;", "itemsQueryParams", "LN6/f;", "localLanguage", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaApiPlaylistSearchSessionImpl implements MediaApiPlaylistSearchSession {
    private final String TAG;
    private C3918f itemsQueryParams;
    private String lastSearchedTerm;
    private InterfaceC4124r0 loadAllPaginationJob;
    private String localLanguage;
    private final MediaApiResponse mediaApiResponse;
    private InterfaceC4124r0 mediaApiResponseCallbacksFlowJob;
    private final InterfaceC4052G scope;
    private InterfaceC4124r0 searchPlaylistItemsJob;
    private final MutableLiveData<MediaApiSearchResultsResponse> searchResultsResponseLiveData;
    private MediaApiRepository.SearchSessionType sessionType;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AbstractC10525l.a.values().length];
            try {
                iArr[AbstractC10525l.a.ITEMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1", m24904f = "MediaApiPlaylistSearchSessionImpl.kt", m24905l = {C13449BR.hideSeparator}, m24906m = "invokeSuspend")
    public static final class C132231 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m26487d2 = {"LA9/a;", "kotlin.jvm.PlatformType", "it", "", "<anonymous>", "(LA9/a;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
        @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1", m24904f = "MediaApiPlaylistSearchSessionImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC18781i implements InterfaceC21237p<C0093a, Continuation<? super Unit>, Object> {
            final /* synthetic */ InterfaceC4052G $$this$launch;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ MediaApiPlaylistSearchSessionImpl this$0;

            /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1$1$WhenMappings */
            /* JADX INFO: compiled from: MusicApp */
            @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[EnumC0094b.values().length];
                    try {
                        iArr[EnumC0094b.OFF.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC0094b.ON_PAGE_LOADED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnumC0094b.ON_PAGE_LOADING.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[EnumC0094b.ON_PAGE_LOADING_ERROR.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(MediaApiPlaylistSearchSessionImpl mediaApiPlaylistSearchSessionImpl, InterfaceC4052G interfaceC4052G, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = mediaApiPlaylistSearchSessionImpl;
                this.$$this$launch = interfaceC4052G;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$$this$launch, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(C0093a c0093a, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(c0093a, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                InterfaceC4124r0 interfaceC4124r0;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                C0093a c0093a = (C0093a) this.L$0;
                String unused = this.this$0.TAG;
                Objects.toString(c0093a.f331a);
                int[] iArr = WhenMappings.$EnumSwitchMapping$0;
                EnumC0094b enumC0094b = c0093a.f331a;
                int i10 = iArr[enumC0094b.ordinal()];
                if (i10 == 1 || i10 == 2) {
                    String str = this.this$0.lastSearchedTerm;
                    if (str == null || C1708A.m2860Q(str)) {
                        C4060K.m6151c(Log.e(this.this$0.TAG, "SearchTerm is null or Pagination OFF "));
                    } else if (enumC0094b == EnumC0094b.ON_PAGE_LOADED) {
                        this.this$0.searchPlaylistItems(str);
                    }
                    String unused2 = this.this$0.TAG;
                    InterfaceC4124r0 interfaceC4124r1 = this.this$0.loadAllPaginationJob;
                    if (interfaceC4124r1 != null) {
                        interfaceC4124r1.isActive();
                    }
                    if (this.this$0.loadAllPaginationJob == null || ((interfaceC4124r0 = this.this$0.loadAllPaginationJob) != null && !interfaceC4124r0.isActive())) {
                        this.this$0.loadAllSearchInPlaylistCatalogue(this.$$this$launch);
                    }
                } else if (i10 != 3) {
                    if (i10 != 4) {
                        throw new C8537n();
                    }
                    C4060K.m6151c(Log.e(this.this$0.TAG, " There has been an error while paginating "));
                }
                return Unit.f64582a;
            }
        }

        public C132231(Continuation<? super C132231> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C132231 c132231 = MediaApiPlaylistSearchSessionImpl.this.new C132231(continuation);
            c132231.L$0 = obj;
            return c132231;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C132231) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4864g interfaceC4864gM12818a;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.L$0;
                MutableLiveData<C0093a> mediaApiResponseEventLiveData = MediaApiPlaylistSearchSessionImpl.this.getMediaApiResponse().getMediaApiResponseEventLiveData();
                if (mediaApiResponseEventLiveData != null && (interfaceC4864gM12818a = C9180n.m12818a(mediaApiResponseEventLiveData)) != null) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(MediaApiPlaylistSearchSessionImpl.this, interfaceC4052G, null);
                    this.label = 1;
                    Object objCollect = interfaceC4864gM12818a.collect(new C4855b0.a(C5505t.f18772a, anonymousClass1), this);
                    if (objCollect != EnumC18475a.COROUTINE_SUSPENDED) {
                        objCollect = Unit.f64582a;
                    }
                    if (objCollect != EnumC18475a.COROUTINE_SUSPENDED) {
                        objCollect = Unit.f64582a;
                    }
                    if (objCollect == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1", m24904f = "MediaApiPlaylistSearchSessionImpl.kt", m24905l = {C13449BR.horizontalPaddingOverride}, m24906m = "invokeSuspend")
    public static final class C132241 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m26487d2 = {"<anonymous>", "", "it", ""}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
        @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1$1", m24904f = "MediaApiPlaylistSearchSessionImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Unit>, Object> {
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ MediaApiPlaylistSearchSessionImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(MediaApiPlaylistSearchSessionImpl mediaApiPlaylistSearchSessionImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = mediaApiPlaylistSearchSessionImpl;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass1;
            }

            @Override // p803oi.InterfaceC21237p
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                String unused = this.this$0.TAG;
                return Unit.f64582a;
            }

            public final Object invoke(boolean z10, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.f64582a);
            }
        }

        public C132241(Continuation<? super C132241> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C132241 c132241 = MediaApiPlaylistSearchSessionImpl.this.new C132241(continuation);
            c132241.L$0 = obj;
            return c132241;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C132241) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MediaApiPlaylistSearchSessionImpl mediaApiPlaylistSearchSessionImpl;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.L$0;
                String unused = MediaApiPlaylistSearchSessionImpl.this.TAG;
                MediaApiPlaylistSearchSessionImpl mediaApiPlaylistSearchSessionImpl2 = MediaApiPlaylistSearchSessionImpl.this;
                MediaApiResponse mediaApiResponse = mediaApiPlaylistSearchSessionImpl2.getMediaApiResponse();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(MediaApiPlaylistSearchSessionImpl.this, null);
                this.L$0 = mediaApiPlaylistSearchSessionImpl2;
                this.label = 1;
                obj = mediaApiResponse.loadAll(interfaceC4052G, anonymousClass1, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
                mediaApiPlaylistSearchSessionImpl = mediaApiPlaylistSearchSessionImpl2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaApiPlaylistSearchSessionImpl = (MediaApiPlaylistSearchSessionImpl) this.L$0;
                C8541r.m11034b(obj);
            }
            mediaApiPlaylistSearchSessionImpl.loadAllPaginationJob = (InterfaceC4124r0) obj;
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItems$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItems$1", m24904f = "MediaApiPlaylistSearchSessionImpl.kt", m24905l = {C13449BR.duration}, m24906m = "invokeSuspend")
    public static final class C132251 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $searchTerm;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C132251(String str, Continuation<? super C132251> continuation) {
            super(2, continuation);
            this.$searchTerm = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiPlaylistSearchSessionImpl.this.new C132251(this.$searchTerm, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C132251) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                if (MediaApiPlaylistSearchSessionImpl.this.sessionType == MediaApiRepository.SearchSessionType.CATALOGUE) {
                    MediaApiPlaylistSearchSessionImpl.this.searchPlaylistItemsCatalogue(this.$searchTerm);
                } else {
                    MediaApiPlaylistSearchSessionImpl mediaApiPlaylistSearchSessionImpl = MediaApiPlaylistSearchSessionImpl.this;
                    String str = this.$searchTerm;
                    this.label = 1;
                    if (mediaApiPlaylistSearchSessionImpl.searchPlaylistItemsInLibrary(str, this) == enumC18475a) {
                        return enumC18475a;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1", m24904f = "MediaApiPlaylistSearchSessionImpl.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C132261 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ MediaEntity[] $searchEntities;
        final /* synthetic */ String $searchTerm;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C132261(String str, MediaEntity[] mediaEntityArr, Continuation<? super C132261> continuation) {
            super(2, continuation);
            this.$searchTerm = str;
            this.$searchEntities = mediaEntityArr;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiPlaylistSearchSessionImpl.this.new C132261(this.$searchTerm, this.$searchEntities, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C132261) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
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
                MediaApiPlaylistSearchSessionImpl.this.prepareAndSendSearchPlaylistItemsCatalogueResults(this.$searchTerm, C10083v.m14426M0(linkedHashSetSearchICUSearch));
            } catch (Exception e10) {
                MediaApiPlaylistSearchSessionImpl mediaApiPlaylistSearchSessionImpl = MediaApiPlaylistSearchSessionImpl.this;
                MediaApiSearchResultsResponse mediaApiSearchResultsResponse = new MediaApiSearchResultsResponse();
                mediaApiSearchResultsResponse.setSearchSessionType(MediaApiRepository.SearchSessionType.CATALOGUE);
                mediaApiPlaylistSearchSessionImpl.reportError(mediaApiSearchResultsResponse, " Error in Search Playlist in Catalogue " + e10.getMessage());
            }
            String unused3 = MediaApiPlaylistSearchSessionImpl.this.TAG;
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSessionImpl", m24904f = "MediaApiPlaylistSearchSessionImpl.kt", m24905l = {C13449BR.navBarHeight}, m24906m = "searchPlaylistItemsInLibrary")
    public static final class C132271 extends AbstractC18775c {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C132271(Continuation<? super C132271> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiPlaylistSearchSessionImpl.this.searchPlaylistItemsInLibrary(null, this);
        }
    }

    public MediaApiPlaylistSearchSessionImpl(InterfaceC4052G scope, MediaApiResponse mediaApiResponse, Boolean bool) {
        MediaEntity mediaEntity;
        MediaEntity mediaEntity2;
        Long persistentId;
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(mediaApiResponse, "mediaApiResponse");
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
        C3918f.a aVar = new C3918f.a();
        aVar.m5995b(InterfaceC3919g.c.MediaTypeSong);
        aVar.m5995b(InterfaceC3919g.c.MediaTypeMusicVideo);
        aVar.f13347f = false;
        if (isFavoritePlaylist) {
            aVar.f13351j = true;
        }
        if (isSmart && !isFavoritePlaylist) {
            C3918f.b collectionType = C3918f.b.CollectionTypeSmartPlaylist;
            C19981l.m26525g(collectionType, "collectionType");
            aVar.f13322o = collectionType;
        }
        if (C19981l.m26521c(bool, Boolean.TRUE)) {
            aVar.f13344c = InterfaceC3919g.a.Downloaded;
        }
        this.itemsQueryParams = new C3918f(aVar);
        C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, jLongValue);
        C3918f c3918f = this.itemsQueryParams;
        if (c3918f != null) {
            c3918f.f13337k = c3651d;
        }
        this.localLanguage = (String) C10075n.m14359S(C4739a.m7029b((Context) C4446c.m6770h().m26776a().f2300a));
    }

    private final void initPlaylistInCatalogueSearch() {
        MutableLiveData<C0093a> mediaApiResponseEventLiveData = this.mediaApiResponse.getMediaApiResponseEventLiveData();
        C0093a value = mediaApiResponseEventLiveData != null ? mediaApiResponseEventLiveData.getValue() : null;
        Objects.toString(value != null ? value.f331a : null);
        InterfaceC4052G interfaceC4052G = this.scope;
        C7858c c7858c = C4087Y.f13770a;
        this.mediaApiResponseCallbacksFlowJob = C4101g.m6221c(interfaceC4052G, ExecutorC7857b.f26834b, null, new C132231(null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadAllSearchInPlaylistCatalogue(InterfaceC4052G scope) {
        InterfaceC4124r0 interfaceC4124r0 = this.loadAllPaginationJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.isActive();
        }
        InterfaceC4124r0 interfaceC4124r1 = this.loadAllPaginationJob;
        if (interfaceC4124r1 != null) {
            interfaceC4124r1.mo6133e0();
        }
        InterfaceC4124r0 interfaceC4124r2 = this.loadAllPaginationJob;
        if (interfaceC4124r2 != null) {
            if (interfaceC4124r2.isActive()) {
                return;
            }
            InterfaceC4124r0 interfaceC4124r3 = this.loadAllPaginationJob;
            if (interfaceC4124r3 != null && interfaceC4124r3.mo6133e0()) {
                return;
            }
        }
        C4101g.m6221c(scope, null, null, new C132241(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareAndSendSearchPlaylistItemsCatalogueResults(String searchTerm, List<? extends MediaEntity> searchResultsList) {
        MediaApiSearchResultsResponse mediaApiSearchResultsResponse = new MediaApiSearchResultsResponse();
        mediaApiSearchResultsResponse.setSearchTerm(searchTerm);
        mediaApiSearchResultsResponse.setSearchSessionType(MediaApiRepository.SearchSessionType.CATALOGUE);
        SearchResultsResponse searchResultsResponse = new SearchResultsResponse();
        SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = new SearchResultsResponse.SearchSectionResultResponse((String) null, (String) null, (String) null, (String) null, (List) null, (Map) null, 63, (C19976g) null);
        searchSectionResultResponse.setData(searchResultsList);
        searchResultsResponse.setSong(searchSectionResultResponse);
        mediaApiSearchResultsResponse.setResults(searchResultsResponse);
        C0584G.m1155m(searchSectionResultResponse);
        sendResults(mediaApiSearchResultsResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportError(MediaApiSearchResultsResponse mediaApiSearchResultsResponse, String description) {
        Error error = new Error((String) null, (Integer) null, (String) null, (String) null, (String) null, (ErrorMeta) null, 63, (C19976g) null);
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
                    InterfaceC4124r0 interfaceC4124r0 = this.searchPlaylistItemsJob;
                    if (interfaceC4124r0 != null && interfaceC4124r0.mo6133e0()) {
                        break;
                    }
                    Attributes attributes = mediaEntity.getAttributes();
                    String artistName = attributes != null ? attributes.getArtistName() : null;
                    if (artistName != null && !C1708A.m2860Q(artistName)) {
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
        InterfaceC4052G interfaceC4052G = this.scope;
        C7858c c7858c = C4087Y.f13770a;
        this.searchPlaylistItemsJob = C4101g.m6221c(interfaceC4052G, ExecutorC7857b.f26834b, null, new C132261(searchTerm, entities, null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object searchPlaylistItemsInLibrary(String searchPattern, Continuation<? super Unit> continuation) {
        C132271 c132271;
        MediaApiSearchResultsResponse mediaApiSearchResultsResponse;
        String str;
        AbstractC25927m abstractC25927mM32286e;
        Object obj;
        String str2;
        if (continuation instanceof C132271) {
            c132271 = (C132271) continuation;
            int i10 = c132271.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132271.label = i10 - Integer.MIN_VALUE;
            } else {
                c132271 = new C132271(continuation);
            }
        } else {
            c132271 = new C132271(continuation);
        }
        Object obj2 = c132271.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132271.label;
        if (i11 == 0) {
            C8541r.m11034b(obj2);
            mediaApiSearchResultsResponse = new MediaApiSearchResultsResponse();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Objects.toString(this.itemsQueryParams);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null) {
                C3918f params = this.itemsQueryParams;
                C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                if (c10503a.mo15094r()) {
                    SVMediaLibrary.SVMediaLibraryPtr library = c10503a.f38371g;
                    int i12 = C1306p.f3960i;
                    C19981l.m26525g(library, "library");
                    C19981l.m26525g(searchPattern, "searchPattern");
                    C19981l.m26525g(params, "params");
                    C1000b idGenerator = c10503a.f38369e;
                    C19981l.m26525g(idGenerator, "idGenerator");
                    str = searchPattern;
                    C1306p c1306p = new C1306p(library, str, params, c10503a, ((AtomicInteger) idGenerator.f3199a).getAndIncrement());
                    ExecutorService executorService = AbstractC1304n.f3952e;
                    C4518o c4518o = C7482a.f25397a;
                    C3761o c3761oM32296l = c1306p.m32296l(new C4507d(executorService));
                    C1002a c1002a = c10503a.f38368d;
                    abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c1306p, c1002a)), new C1569h(c1306p, c1002a)), new C1571j(c1306p, c1002a));
                } else {
                    str = searchPattern;
                    abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("searchForPlaylistItemsWithPattern error, state = " + c10503a.f38372h));
                }
                C3414g c3414g = new C3414g(this, 5);
                c132271.L$0 = this;
                c132271.L$1 = str;
                c132271.L$2 = mediaApiSearchResultsResponse;
                c132271.J$0 = jCurrentTimeMillis;
                c132271.label = 1;
                Object objM32195c = C25772j.m32195c(abstractC25927mM32286e, c3414g, c132271);
                if (objM32195c == enumC18475a) {
                    return enumC18475a;
                }
                obj = objM32195c;
                str2 = str;
            } else {
                reportError(mediaApiSearchResultsResponse, " Library Search failed, ML is not ready ");
            }
            return Unit.f64582a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        MediaApiSearchResultsResponse mediaApiSearchResultsResponse2 = (MediaApiSearchResultsResponse) c132271.L$2;
        str2 = (String) c132271.L$1;
        MediaApiPlaylistSearchSessionImpl mediaApiPlaylistSearchSessionImpl = (MediaApiPlaylistSearchSessionImpl) c132271.L$0;
        C8541r.m11034b(obj2);
        mediaApiSearchResultsResponse = mediaApiSearchResultsResponse2;
        this = mediaApiPlaylistSearchSessionImpl;
        obj = obj2;
        C10527n c10527n = (C10527n) obj;
        if (c10527n == null) {
            this.reportError(mediaApiSearchResultsResponse, " Library Search failed, Query Results Error ");
            return Unit.f64582a;
        }
        SVQueryResultsNativeVector sVQueryResultsNativeVector = c10527n.f38427b;
        if (sVQueryResultsNativeVector != null) {
            sVQueryResultsNativeVector.size();
        }
        System.currentTimeMillis();
        String str3 = this.TAG;
        String str4 = this.lastSearchedTerm;
        String str5 = c10527n.f38426a;
        if (C19981l.m26521c(str5, str4)) {
            SearchResultsResponse searchResultsResponseTransformPlaylistItemsInLibrarySearchResultsToMediaApi = this.transformPlaylistItemsInLibrarySearchResultsToMediaApi(c10527n);
            mediaApiSearchResultsResponse.setSearchTerm(str2);
            mediaApiSearchResultsResponse.setSearchSessionType(MediaApiRepository.SearchSessionType.LIBRARY);
            mediaApiSearchResultsResponse.setResults(searchResultsResponseTransformPlaylistItemsInLibrarySearchResultsToMediaApi);
            System.currentTimeMillis();
            this.sendResults(mediaApiSearchResultsResponse);
        } else {
            C4060K.m6151c(Log.e(this.TAG, "Not processing old search results " + str5));
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C10527n searchPlaylistItemsInLibrary$lambda$2(MediaApiPlaylistSearchSessionImpl mediaApiPlaylistSearchSessionImpl, Throwable it) {
        C19981l.m26525g(it, "it");
        String str = mediaApiPlaylistSearchSessionImpl.TAG;
        return null;
    }

    private final void sendResults(MediaApiSearchResultsResponse mediaApiSearchResultsResponse) {
        InterfaceC4124r0 interfaceC4124r0 = this.searchPlaylistItemsJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.isActive();
        }
        InterfaceC4124r0 interfaceC4124r1 = this.searchPlaylistItemsJob;
        if (interfaceC4124r1 != null) {
            Boolean boolValueOf = interfaceC4124r1 != null ? Boolean.valueOf(interfaceC4124r1.isActive()) : null;
            C19981l.m26522d(boolValueOf);
            if (boolValueOf.booleanValue()) {
                this.searchResultsResponseLiveData.postValue(mediaApiSearchResultsResponse);
            }
        }
    }

    private final SearchResultsResponse transformPlaylistItemsInLibrarySearchResultsToMediaApi(C10527n searchQueryResults) {
        List<MediaEntity> data;
        MediaEntity[] data2;
        MediaEntity[] data3;
        SearchResultsResponse searchResultsResponse = new SearchResultsResponse();
        SVQueryResultsNativeVector sVQueryResultsNativeVector = searchQueryResults.f38427b;
        int size = sVQueryResultsNativeVector != null ? (int) sVQueryResultsNativeVector.size() : 0;
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC10525l abstractC10525lM15171a = searchQueryResults.m15171a(i10);
            if (abstractC10525lM15171a != null) {
                SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = null;
                MediaApiResponse mediaApiResponseM1158p = C0584G.m1158p(abstractC10525lM15171a, false, null, 6);
                new SearchResultsResponse.SearchSectionResultResponse((String) null, (String) null, (String) null, (String) null, (List) null, (Map) null, 63, (C19976g) null).setData((mediaApiResponseM1158p == null || (data3 = mediaApiResponseM1158p.getData()) == null) ? null : C20236f0.m26722d(data3));
                abstractC10525lM15171a.getItemCount();
                if (mediaApiResponseM1158p != null) {
                    mediaApiResponseM1158p.getData();
                }
                AbstractC10525l.a aVar = abstractC10525lM15171a.f38420a;
                Objects.toString(aVar);
                Objects.toString(aVar);
                if ((aVar == null ? -1 : WhenMappings.$EnumSwitchMapping$0[aVar.ordinal()]) == 1) {
                    if (mediaApiResponseM1158p != null && (data2 = mediaApiResponseM1158p.getData()) != null) {
                        ArrayList arrayList = null;
                        for (MediaEntity mediaEntity : data2) {
                            int contentType = mediaEntity.getContentType();
                            if (contentType == 1 || contentType == 2) {
                                if (searchSectionResultResponse == null) {
                                    searchSectionResultResponse = new SearchResultsResponse.SearchSectionResultResponse((String) null, (String) null, (String) null, (String) null, (List) null, (Map) null, 63, (C19976g) null);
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
                abstractC10525lM15171a.release();
            }
        }
        return searchResultsResponse;
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession
    public void cancel() {
        InterfaceC4124r0 interfaceC4124r0 = this.loadAllPaginationJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.isActive();
        }
        InterfaceC4124r0 interfaceC4124r1 = this.searchPlaylistItemsJob;
        if (interfaceC4124r1 != null) {
            interfaceC4124r1.isActive();
        }
        InterfaceC4124r0 interfaceC4124r2 = this.loadAllPaginationJob;
        if (interfaceC4124r2 != null) {
            C4130u0.m6262f(interfaceC4124r2, "Cancelling pagination ");
        }
        InterfaceC4124r0 interfaceC4124r3 = this.searchPlaylistItemsJob;
        if (interfaceC4124r3 != null) {
            C4130u0.m6262f(interfaceC4124r3, "Cancelling Search");
        }
        InterfaceC4124r0 interfaceC4124r4 = this.mediaApiResponseCallbacksFlowJob;
        if (interfaceC4124r4 != null) {
            C4130u0.m6262f(interfaceC4124r4, "Cancelling MAR callbacks");
        }
    }

    public final MediaApiResponse getMediaApiResponse() {
        return this.mediaApiResponse;
    }

    public final InterfaceC4052G getScope() {
        return this.scope;
    }

    @Override // com.apple.android.music.mediaapi.repository.MediaApiPlaylistSearchSession
    public void searchPlaylistItems(String searchTerm) {
        C19981l.m26525g(searchTerm, "searchTerm");
        InterfaceC4124r0 interfaceC4124r0 = this.searchPlaylistItemsJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.lastSearchedTerm = searchTerm;
        InterfaceC4052G interfaceC4052G = this.scope;
        C7858c c7858c = C4087Y.f13770a;
        this.searchPlaylistItemsJob = C4101g.m6221c(interfaceC4052G, ExecutorC7857b.f26834b, null, new C132251(searchTerm, null), 2);
    }

    public final List<MediaEntity> searchPlaylistItemsCatalogueBruteForce(String searchTerm, MediaEntity[] searchEntities) {
        String artistName;
        C19981l.m26525g(searchTerm, "searchTerm");
        if (searchEntities == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (MediaEntity mediaEntity : searchEntities) {
            String title = mediaEntity.getTitle();
            boolean z10 = true;
            if (!(title != null ? C1708A.m2849F(title, searchTerm, true) : false)) {
                Attributes attributes = mediaEntity.getAttributes();
                if (!((attributes == null || (artistName = attributes.getArtistName()) == null) ? false : C1708A.m2849F(artistName, searchTerm, true))) {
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
    public AbstractC9138H<MediaApiSearchResultsResponse> searchResultsResponseObservable() {
        return this.searchResultsResponseLiveData;
    }
}
