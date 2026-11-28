package com.apple.android.music.search;

import ai.C8531h;
import ai.C8541r;
import android.net.Uri;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import bi.C10056H;
import bi.C10060L;
import bi.C10065d;
import bi.C10075n;
import bi.C10083v;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.SearchResultsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSearchResultsResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSearchSession;
import com.apple.android.music.mediaapi.repository.Search2Utils;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p076Da.AbstractC0841a;
import p118F9.C1364j;
import p150H.C1787a;
import p181Ia.C2350g;
import p280N6.C3918f;
import p280N6.InterfaceC3919g;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4879n0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p929w9.InterfaceC24474a;
import p993z9.EnumC25768f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 p2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0003qrsB)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00170\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00170\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u001f\u0010 \u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0011¢\u0006\u0004\b'\u0010(J\u0015\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u0004\u0018\u00010.2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b2\u00103J\u001d\u00107\u001a\u00020\u00112\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020)¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b9\u0010:J\u0019\u0010<\u001a\u00020\u00112\b\u0010;\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010@\u001a\u00020\u00112\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0011H\u0002¢\u0006\u0004\bB\u0010(J\u000f\u0010C\u001a\u00020\u0011H\u0002¢\u0006\u0004\bC\u0010(J\u000f\u0010D\u001a\u00020\u0011H\u0002¢\u0006\u0004\bD\u0010(J\u0019\u0010E\u001a\u00020\u00112\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\bE\u0010AJ9\u0010J\u001a\u00020\u00112\u0016\u0010F\u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0017\u0018\u00010\u00162\u0006\u0010H\u001a\u00020G2\b\u0010I\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\bJ\u0010KJ\u0019\u0010L\u001a\u00020\u00112\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\bL\u0010AJ\u000f\u0010M\u001a\u00020\u001cH\u0002¢\u0006\u0004\bM\u0010&J\u000f\u0010N\u001a\u00020>H\u0002¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020+H\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\u00112\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bR\u0010SJ!\u0010T\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bT\u00101J\u0017\u0010W\u001a\n\u0012\u0004\u0012\u00020V\u0018\u00010UH\u0002¢\u0006\u0004\bW\u0010XJ'\u0010Z\u001a\u00020\u00112\u000e\u0010Y\u001a\n\u0012\u0004\u0012\u00020V\u0018\u00010U2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\bZ\u0010[R$\u0010\\\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00170\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R$\u0010^\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00170\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010]R\u0018\u0010_\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010aR\u0018\u0010b\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0018\u0010e\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010fR\u001c\u0010i\u001a\b\u0012\u0004\u0012\u00020)0h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0017\u0010l\u001a\u00020k8\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o¨\u0006t"}, m26487d2 = {"Lcom/apple/android/music/search/Search2PageResultsViewModel;", "Lcom/apple/android/music/search/Search2ViewModel;", "Lcom/apple/android/music/search/Search2PageResultsViewModel$d;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "getSearchResultsMeta", "()Lcom/apple/android/music/mediaapi/models/internals/Meta;", "", "selectedFilterIndex", "", "setSelectedFilterIndex", "(I)V", "getSelectedFilterIndex", "()I", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "getSearchResultsPageLiveData", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/search/Search2PageResultsViewModel$c;", "getParsedEntitiesLiveData", "", "searchTerm", "LDa/a$a;", "searchType", "performSearch", "(Ljava/lang/String;LDa/a$a;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "sessionType", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;", "getPageUrl", "()Ljava/lang/String;", "refreshSearchResultsData", "()V", "Lz9/f;", "searchSectionType", "", "isSearchSectionFetched", "(Lz9/f;)Z", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "searchResponse", "fetchEntities", "(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;Lz9/f;)V", "getCacheEntities", "(Lz9/f;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "e", "searchSection", "removeItemForSearchSection", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;Lz9/f;)V", "registerSearchResultsListener", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "meta", "setSearchResultsMeta", "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "response", "maybeUpdateLocalCache", "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V", "notifySearchCachedResponse", "notifyLoading", "notifyError", "notifyResults", "liveData", "Lcom/apple/android/music/common/U0;", "state", "payload", "postToLiveData", "(Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/common/U0;Lcom/apple/android/music/search/Search2PageResultsViewModel$d;)V", "mergeLibraryTvEpisodesToTvMoviesFilter", "getStoreConfigLanguage", "getCachedSearchResultsResponse", "()Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;", "isSearchResultsCacheResponseExist", "()Z", "addFetchedSection", "(Lz9/f;)V", "notifyFetchedEntitiesResults", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getSharedPlaylists", "()Ljava/util/List;", "parsedEntities", "cacheEntities", "(Ljava/util/List;Lz9/f;)V", "pageResultsLiveData", "Landroidx/lifecycle/MutableLiveData;", "parsedEntitiesLiveData", "searchResultsMeta", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "I", "storeFrontID", "Ljava/lang/String;", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "appSearchResultsResponse", "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;", "appSearchSocialProfilesResultsResponse", "", "fetchedSearchSectionsSet", "Ljava/util/Set;", "LNj/D;", "searchErrorHandler", "LNj/D;", "getSearchErrorHandler", "()LNj/D;", "Companion", "d", "c", "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class Search2PageResultsViewModel extends Search2ViewModel<C14648d> {
    public static final int $stable = 8;
    private static final String TAG = "Search2PageResultsViewModel";
    private SearchResultsResponse appSearchResultsResponse;
    private SearchResultsResponse appSearchSocialProfilesResultsResponse;
    private Set<? extends EnumC25768f> fetchedSearchSectionsSet;
    private MutableLiveData<C11590T0<C14648d>> pageResultsLiveData;
    private MutableLiveData<C11590T0<C14647c>> parsedEntitiesLiveData;
    private final InterfaceC4046D searchErrorHandler;
    private Meta searchResultsMeta;
    private int selectedFilterIndex;
    private String storeFrontID;

    /* JADX INFO: renamed from: com.apple.android.music.search.Search2PageResultsViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.search.Search2PageResultsViewModel$1", m24904f = "Search2PageResultsViewModel.kt", m24905l = {69}, m24906m = "invokeSuspend")
    public static final class C14645a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50171a;

        public C14645a(Continuation<? super C14645a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Search2PageResultsViewModel.this.new C14645a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14645a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50171a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f50171a = 1;
                if (Search2PageResultsViewModel.this.registerSearchResultsListener(this) == enumC18475a) {
                    return enumC18475a;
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

    /* JADX INFO: renamed from: com.apple.android.music.search.Search2PageResultsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14647c {

        /* JADX INFO: renamed from: a */
        public SearchResultsResponse.SearchSectionResultResponse f50173a;

        /* JADX INFO: renamed from: b */
        public EnumC25768f f50174b;
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.Search2PageResultsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14648d {

        /* JADX INFO: renamed from: a */
        public final AppSearchResultsResponse f50175a;

        public C14648d() {
            this(null);
        }

        public C14648d(AppSearchResultsResponse appSearchResultsResponse) {
            this.f50175a = appSearchResultsResponse;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.Search2PageResultsViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14649e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f50176a;

        static {
            int[] iArr = new int[EnumC25768f.values().length];
            try {
                iArr[EnumC25768f.PROFILES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC25768f.TOP_RESULTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC25768f.ARTISTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC25768f.ALBUMS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC25768f.SONGS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC25768f.PLAYLISTS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC25768f.RADIO_EPISODES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC25768f.STATIONS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC25768f.MUSIC_VIDEOS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC25768f.VIDEO_EXTRAS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC25768f.RADIO_SHOWS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC25768f.RECORD_LABELS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC25768f.CURATORS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumC25768f.CATEGORIES.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            f50176a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.Search2PageResultsViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.search.Search2PageResultsViewModel$fetchEntities$1", m24904f = "Search2PageResultsViewModel.kt", m24905l = {C13449BR.repeatActionAllowed}, m24906m = "invokeSuspend")
    public static final class C14650f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50177a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ EnumC25768f f50178b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ SearchResultsResponse.SearchSectionResultResponse f50179c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Search2PageResultsViewModel f50180d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14650f(EnumC25768f enumC25768f, SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse, Search2PageResultsViewModel search2PageResultsViewModel, Continuation<? super C14650f> continuation) {
            super(2, continuation);
            this.f50178b = enumC25768f;
            this.f50179c = searchSectionResultResponse;
            this.f50180d = search2PageResultsViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14650f(this.f50178b, this.f50179c, this.f50180d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14650f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.Map] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            List sharedPlaylists;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50177a;
            Search2PageResultsViewModel search2PageResultsViewModel = this.f50180d;
            EnumC25768f enumC25768f = this.f50178b;
            SearchResultsResponse.SearchSectionResultResponse searchSectionResultResponse = this.f50179c;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String unused = Search2PageResultsViewModel.TAG;
                Objects.toString(enumC25768f);
                List<MediaEntity> data = searchSectionResultResponse != null ? searchSectionResultResponse.getData() : null;
                List<MediaEntity> list = data;
                if (list == null || list.isEmpty()) {
                    String unused2 = Search2PageResultsViewModel.TAG;
                    return Unit.f64582a;
                }
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = data.iterator();
                while (it.hasNext()) {
                    String id2 = ((MediaEntity) it.next()).getId();
                    if (id2 != null) {
                        arrayList.add(id2);
                    }
                }
                MediaEntity mediaEntity = (MediaEntity) C10083v.m14448d0(data);
                String type = mediaEntity != null ? mediaEntity.getType() : null;
                String unused3 = Search2PageResultsViewModel.TAG;
                if (type == null || type.length() == 0) {
                    String unused4 = Search2PageResultsViewModel.TAG;
                    search2PageResultsViewModel.cacheEntities(searchSectionResultResponse.getData(), enumC25768f);
                    search2PageResultsViewModel.notifyFetchedEntitiesResults(searchSectionResultResponse, enumC25768f);
                    return Unit.f64582a;
                }
                MediaApiRepository companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
                ?? r10 = C2350g.f7656d;
                this.f50177a = 1;
                obj = companion.getEntitiesWithIds(type, arrayList, r10, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
            String unused5 = Search2PageResultsViewModel.TAG;
            Objects.toString(enumC25768f);
            Objects.toString(mediaApiResponse);
            MediaEntity[] data2 = mediaApiResponse != null ? mediaApiResponse.getData() : null;
            if (data2 != null && data2.length != 0) {
                MediaEntity[] data3 = mediaApiResponse.getData();
                searchSectionResultResponse.setData(data3 != null ? C10075n.m14379m0(data3) : null);
            }
            if (enumC25768f == EnumC25768f.PLAYLISTS && (sharedPlaylists = search2PageResultsViewModel.getSharedPlaylists()) != null) {
                List<MediaEntity> data4 = searchSectionResultResponse.getData();
                ArrayList arrayListM14428O0 = data4 != null ? C10083v.m14428O0(data4) : null;
                if (arrayListM14428O0 != null) {
                    arrayListM14428O0.addAll(sharedPlaylists);
                }
                searchSectionResultResponse.setData(arrayListM14428O0);
            }
            search2PageResultsViewModel.cacheEntities(searchSectionResultResponse.getData(), enumC25768f);
            search2PageResultsViewModel.notifyFetchedEntitiesResults(searchSectionResultResponse, enumC25768f);
            search2PageResultsViewModel.addFetchedSection(enumC25768f);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.Search2PageResultsViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.search.Search2PageResultsViewModel$performSearch$2", m24904f = "Search2PageResultsViewModel.kt", m24905l = {192}, m24906m = "invokeSuspend")
    public static final class C14651g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public Search2PageResultsViewModel f50181a;

        /* JADX INFO: renamed from: b */
        public int f50182b;

        public C14651g(Continuation<? super C14651g> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Search2PageResultsViewModel.this.new C14651g(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14651g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Search2PageResultsViewModel search2PageResultsViewModel;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50182b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a mediaApi = MediaApiRepositoryHolder.INSTANCE.getMediaApi();
                Search2PageResultsViewModel search2PageResultsViewModel2 = Search2PageResultsViewModel.this;
                this.f50181a = search2PageResultsViewModel2;
                this.f50182b = 1;
                obj = mediaApi.mo30609f0(this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
                search2PageResultsViewModel = search2PageResultsViewModel2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                search2PageResultsViewModel = this.f50181a;
                C8541r.m11034b(obj);
            }
            search2PageResultsViewModel.storeFrontID = (String) obj;
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.Search2PageResultsViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.search.Search2PageResultsViewModel$refreshSearchResultsData$1", m24904f = "Search2PageResultsViewModel.kt", m24905l = {C13449BR.nonProfileFollowButtonText}, m24906m = "invokeSuspend")
    public static final class C14652h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public MutableLiveData f50184a;

        /* JADX INFO: renamed from: b */
        public int f50185b;

        public C14652h(Continuation<? super C14652h> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Search2PageResultsViewModel.this.new C14652h(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14652h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            MutableLiveData mutableLiveData;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50185b;
            Search2PageResultsViewModel search2PageResultsViewModel = Search2PageResultsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                if (search2PageResultsViewModel.isSearchResultsCacheResponseExist()) {
                    String unused = Search2PageResultsViewModel.TAG;
                    search2PageResultsViewModel.getLastSearchedTerm();
                    search2PageResultsViewModel.getLastSearchedTerm();
                    MutableLiveData mutableLiveData2 = search2PageResultsViewModel.pageResultsLiveData;
                    MediaApiSearchResultsResponse cachedSearchResultsResponse = search2PageResultsViewModel.getCachedSearchResultsResponse();
                    Search2Utils.Companion companion = Search2Utils.INSTANCE;
                    C23408a c23408aM12808a = C9161c0.m12808a(search2PageResultsViewModel);
                    this.f50184a = mutableLiveData2;
                    this.f50185b = 1;
                    Object objMergeStoreResultsWithLibrary = companion.mergeStoreResultsWithLibrary(cachedSearchResultsResponse, c23408aM12808a, this);
                    if (objMergeStoreResultsWithLibrary == enumC18475a) {
                        return enumC18475a;
                    }
                    obj = objMergeStoreResultsWithLibrary;
                    mutableLiveData = mutableLiveData2;
                }
                return Unit.f64582a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableLiveData = this.f50184a;
            C8541r.m11034b(obj);
            MediaApiSearchResultsResponse mediaApiSearchResultsResponse = (MediaApiSearchResultsResponse) obj;
            search2PageResultsViewModel.postToLiveData(mutableLiveData, EnumC11592U0.CACHED, new C14648d(new AppSearchResultsResponse(mediaApiSearchResultsResponse != null ? mediaApiSearchResultsResponse.getResults() : null)));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.Search2PageResultsViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.search.Search2PageResultsViewModel", m24904f = "Search2PageResultsViewModel.kt", m24905l = {74}, m24906m = "registerSearchResultsListener")
    public static final class C14653i extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f50187a;

        /* JADX INFO: renamed from: c */
        public int f50189c;

        public C14653i(Continuation<? super C14653i> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f50187a = obj;
            this.f50189c |= Integer.MIN_VALUE;
            return Search2PageResultsViewModel.this.registerSearchResultsListener(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.Search2PageResultsViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14654j<T> implements InterfaceC4866h {
        public C14654j() {
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(Object obj, Continuation continuation) {
            MediaApiSearchResultsResponse mediaApiSearchResultsResponse = (MediaApiSearchResultsResponse) obj;
            String unused = Search2PageResultsViewModel.TAG;
            MediaApiRepository.SearchSessionType searchSessionType = mediaApiSearchResultsResponse.getSearchSessionType();
            EnumC25768f searchSectionType = mediaApiSearchResultsResponse.getSearchSectionType();
            Objects.toString(searchSessionType);
            Objects.toString(searchSectionType);
            Search2PageResultsViewModel search2PageResultsViewModel = Search2PageResultsViewModel.this;
            search2PageResultsViewModel.setForceRequery(false);
            if (mediaApiSearchResultsResponse.getError() != null) {
                search2PageResultsViewModel.notifyError();
            } else {
                search2PageResultsViewModel.maybeUpdateLocalCache(mediaApiSearchResultsResponse);
                search2PageResultsViewModel.notifyResults(mediaApiSearchResultsResponse);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.search.Search2PageResultsViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14655k extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = Search2PageResultsViewModel.TAG;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Search2PageResultsViewModel(InterfaceC15614a activityLevelAttributesReaderInterface, InterfaceC15614a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, InterfaceC15616c notifyActivityOfChanges) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        C19981l.m26525g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        C19981l.m26525g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        C19981l.m26525g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.pageResultsLiveData = new MutableLiveData<>();
        this.parsedEntitiesLiveData = new MutableLiveData<>();
        this.selectedFilterIndex = -1;
        this.fetchedSearchSectionsSet = C10060L.m14337t(EnumC25768f.TOP_RESULTS, EnumC25768f.PROFILES);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C14645a(null), 2);
        this.searchErrorHandler = new C14655k(InterfaceC4046D.a.f13735a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addFetchedSection(EnumC25768f searchSectionType) {
        LinkedHashSet linkedHashSetM14339v = C10060L.m14339v(this.fetchedSearchSectionsSet, searchSectionType);
        this.fetchedSearchSectionsSet = linkedHashSetM14339v;
        Objects.toString(searchSectionType);
        Objects.toString(linkedHashSetM14339v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cacheEntities(List<? extends MediaEntity> parsedEntities, EnumC25768f searchSectionType) {
        SearchResultsResponse.SearchSectionResultResponse profile;
        SearchResultsResponse.SearchSectionResultResponse top;
        SearchResultsResponse.SearchSectionResultResponse artist;
        SearchResultsResponse.SearchSectionResultResponse album;
        SearchResultsResponse.SearchSectionResultResponse song;
        SearchResultsResponse.SearchSectionResultResponse playlist;
        SearchResultsResponse.SearchSectionResultResponse radio_episode;
        SearchResultsResponse.SearchSectionResultResponse station;
        SearchResultsResponse.SearchSectionResultResponse music_video;
        SearchResultsResponse.SearchSectionResultResponse video_extra;
        SearchResultsResponse.SearchSectionResultResponse radio_show;
        SearchResultsResponse.SearchSectionResultResponse record_label;
        SearchResultsResponse.SearchSectionResultResponse curator;
        SearchResultsResponse.SearchSectionResultResponse category;
        switch (C14649e.f50176a[searchSectionType.ordinal()]) {
            case 1:
                SearchResultsResponse searchResultsResponse = this.appSearchResultsResponse;
                if (searchResultsResponse != null && (profile = searchResultsResponse.getProfile()) != null) {
                    profile.setData(parsedEntities);
                    break;
                }
                break;
            case 2:
                SearchResultsResponse searchResultsResponse2 = this.appSearchResultsResponse;
                if (searchResultsResponse2 != null && (top = searchResultsResponse2.getTop()) != null) {
                    top.setData(parsedEntities);
                    break;
                }
                break;
            case 3:
                SearchResultsResponse searchResultsResponse3 = this.appSearchResultsResponse;
                if (searchResultsResponse3 != null && (artist = searchResultsResponse3.getArtist()) != null) {
                    artist.setData(parsedEntities);
                    break;
                }
                break;
            case 4:
                SearchResultsResponse searchResultsResponse4 = this.appSearchResultsResponse;
                if (searchResultsResponse4 != null && (album = searchResultsResponse4.getAlbum()) != null) {
                    album.setData(parsedEntities);
                    break;
                }
                break;
            case 5:
                SearchResultsResponse searchResultsResponse5 = this.appSearchResultsResponse;
                if (searchResultsResponse5 != null && (song = searchResultsResponse5.getSong()) != null) {
                    song.setData(parsedEntities);
                    break;
                }
                break;
            case 6:
                SearchResultsResponse searchResultsResponse6 = this.appSearchResultsResponse;
                if (searchResultsResponse6 != null && (playlist = searchResultsResponse6.getPlaylist()) != null) {
                    playlist.setData(parsedEntities);
                    break;
                }
                break;
            case 7:
                SearchResultsResponse searchResultsResponse7 = this.appSearchResultsResponse;
                if (searchResultsResponse7 != null && (radio_episode = searchResultsResponse7.getRadio_episode()) != null) {
                    radio_episode.setData(parsedEntities);
                    break;
                }
                break;
            case 8:
                SearchResultsResponse searchResultsResponse8 = this.appSearchResultsResponse;
                if (searchResultsResponse8 != null && (station = searchResultsResponse8.getStation()) != null) {
                    station.setData(parsedEntities);
                    break;
                }
                break;
            case 9:
                SearchResultsResponse searchResultsResponse9 = this.appSearchResultsResponse;
                if (searchResultsResponse9 != null && (music_video = searchResultsResponse9.getMusic_video()) != null) {
                    music_video.setData(parsedEntities);
                    break;
                }
                break;
            case 10:
                SearchResultsResponse searchResultsResponse10 = this.appSearchResultsResponse;
                if (searchResultsResponse10 != null && (video_extra = searchResultsResponse10.getVideo_extra()) != null) {
                    video_extra.setData(parsedEntities);
                    break;
                }
                break;
            case 11:
                SearchResultsResponse searchResultsResponse11 = this.appSearchResultsResponse;
                if (searchResultsResponse11 != null && (radio_show = searchResultsResponse11.getRadio_show()) != null) {
                    radio_show.setData(parsedEntities);
                    break;
                }
                break;
            case 12:
                SearchResultsResponse searchResultsResponse12 = this.appSearchResultsResponse;
                if (searchResultsResponse12 != null && (record_label = searchResultsResponse12.getRecord_label()) != null) {
                    record_label.setData(parsedEntities);
                    break;
                }
                break;
            case 13:
                SearchResultsResponse searchResultsResponse13 = this.appSearchResultsResponse;
                if (searchResultsResponse13 != null && (curator = searchResultsResponse13.getCurator()) != null) {
                    curator.setData(parsedEntities);
                    break;
                }
                break;
            case 14:
                SearchResultsResponse searchResultsResponse14 = this.appSearchResultsResponse;
                if (searchResultsResponse14 != null && (category = searchResultsResponse14.getCategory()) != null) {
                    category.setData(parsedEntities);
                    break;
                }
                break;
            default:
                searchSectionType.toString();
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaApiSearchResultsResponse getCachedSearchResultsResponse() {
        MediaApiSearchResultsResponse mediaApiSearchResultsResponse = new MediaApiSearchResultsResponse();
        mediaApiSearchResultsResponse.setSearchTerm(getLastSearchedTerm());
        mediaApiSearchResultsResponse.setSearchSessionType(MediaApiRepository.SearchSessionType.CATALOGUE);
        mediaApiSearchResultsResponse.setResults(this.appSearchResultsResponse);
        return mediaApiSearchResultsResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<MediaEntity> getSharedPlaylists() {
        SearchResultsResponse.SearchSectionResultResponse shared_playlist;
        SearchResultsResponse searchResultsResponse = this.appSearchResultsResponse;
        if (searchResultsResponse == null || (shared_playlist = searchResultsResponse.getShared_playlist()) == null) {
            return null;
        }
        return shared_playlist.getData();
    }

    private final String getStoreConfigLanguage() {
        return C0767v.m1394e().m26792d().storeFrontLanguageOrDefault();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSearchResultsCacheResponseExist() {
        String lastSearchedTerm = getLastSearchedTerm();
        return (lastSearchedTerm == null || lastSearchedTerm.length() == 0 || this.appSearchResultsResponse == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void maybeUpdateLocalCache(MediaApiSearchResultsResponse response) {
        EnumC25768f searchSectionType = response != null ? response.getSearchSectionType() : null;
        if ((searchSectionType == null ? -1 : C14649e.f50176a[searchSectionType.ordinal()]) == 1) {
            setLastSocialProfiletSearchTerm(response.getSearchTerm());
            this.appSearchSocialProfilesResultsResponse = response.getResults();
        } else {
            if ((response != null ? response.getSearchSessionCatalogueType() : null) != MediaApiRepository.CATALOGUE_TYPE.LOADMOREWITH) {
                this.appSearchResultsResponse = response != null ? response.getResults() : null;
                setLastHintSearchTerm(response != null ? response.getSearchTerm() : null);
            }
        }
    }

    private final void mergeLibraryTvEpisodesToTvMoviesFilter(MediaApiSearchResultsResponse response) {
        SearchResultsResponse.SearchSectionResultResponse tv_movies;
        SearchResultsResponse.SearchSectionResultResponse tv_movies2;
        List<MediaEntity> data;
        SearchResultsResponse.SearchSectionResultResponse tv_movies3;
        SearchResultsResponse results;
        SearchResultsResponse.SearchSectionResultResponse episode;
        List<MediaEntity> data2 = (response == null || (results = response.getResults()) == null || (episode = results.getEpisode()) == null) ? null : episode.getData();
        if (data2 != null) {
            SearchResultsResponse results2 = response.getResults();
            if (((results2 == null || (tv_movies3 = results2.getTv_movies()) == null) ? null : tv_movies3.getData()) == null) {
                SearchResultsResponse results3 = response.getResults();
                if (results3 != null) {
                    SearchResultsResponse results4 = response.getResults();
                    results3.setTv_movies(results4 != null ? results4.getEpisode() : null);
                    return;
                }
                return;
            }
            SearchResultsResponse results5 = response.getResults();
            Set setM14431Q0 = (results5 == null || (tv_movies2 = results5.getTv_movies()) == null || (data = tv_movies2.getData()) == null) ? null : C10083v.m14431Q0(data);
            if (setM14431Q0 != null) {
                setM14431Q0.addAll(data2);
            }
            SearchResultsResponse results6 = response.getResults();
            if (results6 == null || (tv_movies = results6.getTv_movies()) == null) {
                return;
            }
            tv_movies.setData(setM14431Q0 != null ? C10083v.m14428O0(setM14431Q0) : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyError() {
        postToLiveData(this.pageResultsLiveData, EnumC11592U0.FAIL, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyFetchedEntitiesResults(SearchResultsResponse.SearchSectionResultResponse searchResponse, EnumC25768f searchSectionType) {
        C19981l.m26525g(searchSectionType, "searchSectionType");
        C14647c c14647c = new C14647c();
        c14647c.f50173a = searchResponse;
        c14647c.f50174b = searchSectionType;
        this.parsedEntitiesLiveData.postValue(new C11590T0<>(EnumC11592U0.SUCCESS, c14647c, null));
    }

    private final void notifyLoading() {
        postToLiveData(this.pageResultsLiveData, EnumC11592U0.LOADING, new C14648d(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyResults(MediaApiSearchResultsResponse response) {
        SearchResultsResponse.SearchSectionResultResponse episode;
        SearchResultsResponse results;
        SearchResultsResponse.SearchSectionResultResponse shared_top;
        List<MediaEntity> data;
        SearchResultsResponse.SearchSectionResultResponse top;
        SearchResultsResponse.SearchSectionResultResponse top2;
        List<MediaEntity> data2;
        Objects.toString(response != null ? response.getSearchSectionType() : null);
        if (response != null && (results = response.getResults()) != null && (shared_top = results.getShared_top()) != null && (data = shared_top.getData()) != null) {
            SearchResultsResponse results2 = response.getResults();
            ArrayList arrayListM14428O0 = (results2 == null || (top2 = results2.getTop()) == null || (data2 = top2.getData()) == null) ? null : C10083v.m14428O0(data2);
            if (arrayListM14428O0 != null) {
                arrayListM14428O0.addAll(data);
            }
            SearchResultsResponse results3 = response.getResults();
            if (results3 != null && (top = results3.getTop()) != null) {
                top.setData(arrayListM14428O0);
            }
        }
        setSearchResultsMeta(response != null ? response.getMeta() : null);
        MutableLiveData<C11590T0<C14648d>> mutableLiveData = this.pageResultsLiveData;
        if ((response != null ? response.getSearchSessionType() : null) == MediaApiRepository.SearchSessionType.LIBRARY) {
            SearchResultsResponse results4 = response.getResults();
            List<MediaEntity> data3 = (results4 == null || (episode = results4.getEpisode()) == null) ? null : episode.getData();
            if (data3 != null && !data3.isEmpty()) {
                mergeLibraryTvEpisodesToTvMoviesFilter(response);
            }
        }
        postToLiveData(mutableLiveData, EnumC11592U0.SUCCESS, new C14648d(new AppSearchResultsResponse(response != null ? response.getResults() : null)));
    }

    private final void notifySearchCachedResponse() {
        postToLiveData(this.pageResultsLiveData, EnumC11592U0.CACHED, new C14648d(new AppSearchResultsResponse(this.appSearchResultsResponse)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void postToLiveData(MutableLiveData<C11590T0<C14648d>> liveData, EnumC11592U0 state, C14648d payload) {
        if (liveData != null) {
            liveData.postValue(new C11590T0<>(state, payload, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object registerSearchResultsListener(Continuation<? super Unit> continuation) {
        C14653i c14653i;
        InterfaceC4879n0<MediaApiSearchResultsResponse> interfaceC4879n0SearchResultsResponseSharedFlow;
        if (continuation instanceof C14653i) {
            c14653i = (C14653i) continuation;
            int i10 = c14653i.f50189c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14653i.f50189c = i10 - Integer.MIN_VALUE;
            } else {
                c14653i = new C14653i(continuation);
            }
        } else {
            c14653i = new C14653i(continuation);
        }
        Object obj = c14653i.f50187a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14653i.f50189c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            MediaApiSearchSession searchSession = getSearchSession();
            if (searchSession == null || (interfaceC4879n0SearchResultsResponseSharedFlow = searchSession.searchResultsResponseSharedFlow()) == null) {
                return Unit.f64582a;
            }
            C14654j c14654j = new C14654j();
            c14653i.f50189c = 1;
            if (interfaceC4879n0SearchResultsResponseSharedFlow.collect(c14654j, c14653i) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeItemForSearchSection$lambda$5$lambda$3(RemoveFromLibrarySuccessMLEvent removeFromLibrarySuccessMLEvent, MediaEntity it) {
        C19981l.m26525g(it, "it");
        return C19981l.m26521c(it.getId(), removeFromLibrarySuccessMLEvent.f3293a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeItemForSearchSection$lambda$5$lambda$4(InterfaceC21233l interfaceC21233l, Object obj) {
        return ((Boolean) interfaceC21233l.invoke(obj)).booleanValue();
    }

    private final void setSearchResultsMeta(Meta meta) {
        this.searchResultsMeta = meta;
    }

    public final void fetchEntities(SearchResultsResponse.SearchSectionResultResponse searchResponse, EnumC25768f searchSectionType) {
        C19981l.m26525g(searchSectionType, "searchSectionType");
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.searchErrorHandler), null, new C14650f(searchSectionType, searchResponse, this, null), 2);
    }

    public final SearchResultsResponse.SearchSectionResultResponse getCacheEntities(EnumC25768f searchSectionType) {
        C19981l.m26525g(searchSectionType, "searchSectionType");
        switch (C14649e.f50176a[searchSectionType.ordinal()]) {
            case 1:
                SearchResultsResponse searchResultsResponse = this.appSearchResultsResponse;
                if (searchResultsResponse != null) {
                    return searchResultsResponse.getProfile();
                }
                return null;
            case 2:
                SearchResultsResponse searchResultsResponse2 = this.appSearchResultsResponse;
                if (searchResultsResponse2 != null) {
                    return searchResultsResponse2.getTop();
                }
                return null;
            case 3:
                SearchResultsResponse searchResultsResponse3 = this.appSearchResultsResponse;
                if (searchResultsResponse3 != null) {
                    return searchResultsResponse3.getArtist();
                }
                return null;
            case 4:
                SearchResultsResponse searchResultsResponse4 = this.appSearchResultsResponse;
                if (searchResultsResponse4 != null) {
                    return searchResultsResponse4.getAlbum();
                }
                return null;
            case 5:
                SearchResultsResponse searchResultsResponse5 = this.appSearchResultsResponse;
                if (searchResultsResponse5 != null) {
                    return searchResultsResponse5.getSong();
                }
                return null;
            case 6:
                SearchResultsResponse searchResultsResponse6 = this.appSearchResultsResponse;
                if (searchResultsResponse6 != null) {
                    return searchResultsResponse6.getPlaylist();
                }
                return null;
            case 7:
                SearchResultsResponse searchResultsResponse7 = this.appSearchResultsResponse;
                if (searchResultsResponse7 != null) {
                    return searchResultsResponse7.getRadio_episode();
                }
                return null;
            case 8:
                SearchResultsResponse searchResultsResponse8 = this.appSearchResultsResponse;
                if (searchResultsResponse8 != null) {
                    return searchResultsResponse8.getStation();
                }
                return null;
            case 9:
                SearchResultsResponse searchResultsResponse9 = this.appSearchResultsResponse;
                if (searchResultsResponse9 != null) {
                    return searchResultsResponse9.getMusic_video();
                }
                return null;
            case 10:
                SearchResultsResponse searchResultsResponse10 = this.appSearchResultsResponse;
                if (searchResultsResponse10 != null) {
                    return searchResultsResponse10.getVideo_extra();
                }
                return null;
            case 11:
                SearchResultsResponse searchResultsResponse11 = this.appSearchResultsResponse;
                if (searchResultsResponse11 != null) {
                    return searchResultsResponse11.getRadio_show();
                }
                return null;
            case 12:
                SearchResultsResponse searchResultsResponse12 = this.appSearchResultsResponse;
                if (searchResultsResponse12 != null) {
                    return searchResultsResponse12.getRecord_label();
                }
                return null;
            case 13:
                SearchResultsResponse searchResultsResponse13 = this.appSearchResultsResponse;
                if (searchResultsResponse13 != null) {
                    return searchResultsResponse13.getCurator();
                }
                return null;
            case 14:
                SearchResultsResponse searchResultsResponse14 = this.appSearchResultsResponse;
                if (searchResultsResponse14 != null) {
                    return searchResultsResponse14.getCategory();
                }
                return null;
            default:
                searchSectionType.toString();
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.Map] */
    public final String getPageUrl() {
        String mediaApiDefaultDomain;
        if (getLastSearchedTerm() == null) {
            return null;
        }
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b == null || (mediaApiDefaultDomain = bagConfigM3016b.getMediaApiDefaultDomain()) == null) {
            mediaApiDefaultDomain = "amp-api.music.apple.com";
        }
        String strM2297c = C1364j.m2297c("/v1/catalog/", this.storeFrontID, "/search");
        LinkedHashMap linkedHashMapM14321B = C10056H.m14321B(C2350g.f7654b);
        linkedHashMapM14321B.put("l", getStoreConfigLanguage());
        Uri.Builder builderAppendQueryParameter = Uri.parse(mediaApiDefaultDomain + strM2297c).buildUpon().appendQueryParameter("term", getLastSearchedTerm());
        for (Map.Entry entry : linkedHashMapM14321B.entrySet()) {
            builderAppendQueryParameter.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        return builderAppendQueryParameter.build().toString();
    }

    public final MutableLiveData<C11590T0<C14647c>> getParsedEntitiesLiveData() {
        return this.parsedEntitiesLiveData;
    }

    public final InterfaceC4046D getSearchErrorHandler() {
        return this.searchErrorHandler;
    }

    public final Meta getSearchResultsMeta() {
        return this.searchResultsMeta;
    }

    public final MutableLiveData<C11590T0<C14648d>> getSearchResultsPageLiveData() {
        return this.pageResultsLiveData;
    }

    public final int getSelectedFilterIndex() {
        return this.selectedFilterIndex;
    }

    public final boolean isSearchSectionFetched(EnumC25768f searchSectionType) {
        C19981l.m26525g(searchSectionType, "searchSectionType");
        return this.fetchedSearchSectionsSet.contains(searchSectionType);
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, java.util.Map] */
    public final void performSearch(String searchTerm, AbstractC0841a.a searchType) {
        C19981l.m26525g(searchType, "searchType");
        if (searchTerm == null) {
            return;
        }
        getLastSearchedTerm();
        getForceRequery();
        if (searchTerm.equals(getLastSearchedTerm()) && this.appSearchResultsResponse != null && !getForceRequery()) {
            getLastSearchedTerm();
            notifySearchCachedResponse();
            return;
        }
        if (searchType != AbstractC0841a.a.STORE || canLoadContent() || C1787a.m3016b() == null) {
            notifyLoading();
            setLastSearchedTerm(searchTerm);
            if (searchType == AbstractC0841a.a.LIBRARY) {
                C3918f.a aVar = new C3918f.a();
                aVar.m5995b(InterfaceC3919g.c.MediaTypeMovie);
                aVar.m5995b(InterfaceC3919g.c.MediaTypeTVShow);
                MediaApiSearchSession searchSession = getSearchSession();
                if (searchSession != null) {
                    MediaApiSearchSession.DefaultImpls.searchLibrary$default(searchSession, searchTerm, new C3918f(aVar), null, 4, null);
                    return;
                }
                return;
            }
            LinkedHashMap linkedHashMapM14321B = C10056H.m14321B(C2350g.f7654b);
            linkedHashMapM14321B.put("l", getStoreConfigLanguage());
            if (getIsAddMusicMode()) {
                linkedHashMapM14321B.put("types", "artists,albums,songs,playlists,activities,apple-curators,curators,music-movies,music-videos,stations,tv-episodes,tv-shows,editorial-items,record-labels");
            }
            LinkedHashMap linkedHashMapM14321B2 = C10056H.m14321B(C2350g.f7653a);
            linkedHashMapM14321B2.put("l", getStoreConfigLanguage());
            BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
            if (bagConfigLastBagConfig != null) {
                if (bagConfigLastBagConfig.getSearchResultsLimit() > 0) {
                    linkedHashMapM14321B.put("limit", String.valueOf(bagConfigLastBagConfig.getSearchResultsLimit()));
                }
                if (bagConfigLastBagConfig.getSearchResultsParseCount() > 0) {
                    linkedHashMapM14321B.put("sparseCount", String.valueOf(bagConfigLastBagConfig.getSearchResultsParseCount()));
                }
                if (bagConfigLastBagConfig.getSearchSocialResultLimit() > 0) {
                    linkedHashMapM14321B2.put("limit", String.valueOf(bagConfigLastBagConfig.getSearchSocialResultLimit()));
                }
            }
            MediaApiSearchSession searchSession2 = getSearchSession();
            if (searchSession2 != null) {
                searchSession2.searchStoreWithSocial(searchTerm, linkedHashMapM14321B, linkedHashMapM14321B2);
            }
            if (this.storeFrontID == null) {
                C23408a c23408aM12808a = C9161c0.m12808a(this);
                C7858c c7858c = C4087Y.f13770a;
                C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C14651g(null), 2);
            }
        }
    }

    public final void refreshSearchResultsData() {
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b, null, new C14652h(null), 2);
    }

    public final void removeItemForSearchSection(RemoveFromLibrarySuccessMLEvent e10, EnumC25768f searchSection) {
        List<MediaEntity> data;
        C19981l.m26525g(e10, "e");
        C19981l.m26525g(searchSection, "searchSection");
        searchSection.toString();
        SearchResultsResponse.SearchSectionResultResponse cacheEntities = getCacheEntities(searchSection);
        ArrayList arrayListM14428O0 = (cacheEntities == null || (data = cacheEntities.getData()) == null) ? null : C10083v.m14428O0(data);
        if (arrayListM14428O0 != null) {
            final C10065d c10065d = new C10065d(e10, 4);
            arrayListM14428O0.removeIf(new Predicate() { // from class: com.apple.android.music.search.b
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return Search2PageResultsViewModel.removeItemForSearchSection$lambda$5$lambda$4(c10065d, obj);
                }
            });
        }
        cacheEntities(arrayListM14428O0, searchSection);
        refreshSearchResultsData();
    }

    @Override // com.apple.android.music.search.Search2ViewModel
    public MediaApiRepository.SearchSessionType sessionType() {
        return MediaApiRepository.SearchSessionType.CATALOGUE;
    }

    public final void setSelectedFilterIndex(int selectedFilterIndex) {
        this.selectedFilterIndex = selectedFilterIndex;
    }
}
