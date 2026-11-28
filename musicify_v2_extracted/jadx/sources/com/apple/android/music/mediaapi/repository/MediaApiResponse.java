package com.apple.android.music.mediaapi.repository;

import F9.d;
import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.Y;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.Error$$serializer;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.TypesKt;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Meta$$serializer;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.RoomAttributes;
import com.apple.android.music.mediaapi.models.internals.RoomAttributes$$serializer;
import com.apple.android.music.mediaapi.models.internals.ShareAssetResults;
import com.apple.android.music.mediaapi.models.internals.ShareAssetResults$$serializer;
import com.apple.android.music.playback.BR;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.google.android.exoplayer2.C;
import fk.C4965h;
import fk.J;
import fk.L;
import fk.N;
import fk.S;
import fk.i0;
import fk.k0;
import fk.o0;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.H;
import p020ai.r;
import p042bi.o;
import p042bi.v;
import p044bk.h;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p455w9.InterfaceC6589a;
import p455w9.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\\\b\u0007\u0018\u0000 ©\u00012\u00020\u0001:\u0004ª\u0001©\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BÇ\u0001\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u001a\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0012\u0018\u00010\u0011\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\f\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u0002\u0010!J\r\u0010\"\u001a\u00020\u0019¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0019¢\u0006\u0004\b$\u0010#J\r\u0010%\u001a\u00020\u0019¢\u0006\u0004\b%\u0010#J<\u0010,\u001a\u00020*2\u0006\u0010'\u001a\u00020&2\"\u0010+\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)\u0012\u0006\u0012\u0004\u0018\u00010\u00010(H\u0086@¢\u0006\u0004\b,\u0010-J@\u0010.\u001a\u00020\u00192\u0006\u0010'\u001a\u00020&2&\b\u0002\u0010+\u001a \b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010(H\u0086@¢\u0006\u0004\b.\u0010-J\u0018\u0010/\u001a\u00020\u00192\u0006\u0010'\u001a\u00020&H\u0086@¢\u0006\u0004\b/\u00100J<\u0010/\u001a\u0002012\u0006\u0010'\u001a\u00020&2\"\u0010+\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)\u0012\u0006\u0012\u0004\u0018\u00010\u00010(H\u0086@¢\u0006\u0004\b/\u0010-J\u001b\u00104\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u0015\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u000106¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020*¢\u0006\u0004\b=\u0010\u0003J\u0018\u0010>\u001a\u00020\u00192\u0006\u0010'\u001a\u00020&H\u0082@¢\u0006\u0004\b>\u00100J\u0019\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010?\u001a\u00020\rH\u0002¢\u0006\u0004\bA\u0010BJ\u001a\u0010C\u001a\u0004\u0018\u00010@2\u0006\u0010?\u001a\u00020\rH\u0082@¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020*2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u00020\u00192\b\u0010I\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\bJ\u0010KJ'\u0010S\u001a\u00020*2\u0006\u0010L\u001a\u00020\u00002\u0006\u0010N\u001a\u00020M2\u0006\u0010P\u001a\u00020OH\u0001¢\u0006\u0004\bQ\u0010RR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010Y\u001a\u0004\b^\u0010[\"\u0004\b_\u0010]R*\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000b\u0010`\u0012\u0004\be\u0010\u0003\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR0\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000e\u0010f\u0012\u0004\bk\u0010\u0003\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR*\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0010\u0010l\u0012\u0004\bq\u0010\u0003\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR<\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0012\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0013\u0010r\u0012\u0004\bw\u0010\u0003\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR0\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0015\u0010x\u0012\u0004\b}\u0010\u0003\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R'\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b\u0017\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R&\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0018\u0010T\u001a\u0005\b\u0083\u0001\u0010V\"\u0005\b\u0084\u0001\u0010XR)\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u001a\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R1\u0010\u008a\u0001\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u0012\u0005\b\u008f\u0001\u0010\u0003\u001a\u0005\b\u008c\u0001\u0010<\"\u0006\b\u008d\u0001\u0010\u008e\u0001R&\u0010\u0090\u0001\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001068\u0002X\u0083\u0004¢\u0006\u000f\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u0012\u0005\b\u0092\u0001\u0010\u0003R2\u0010\u0093\u0001\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u0012\u0005\b\u0099\u0001\u0010\u0003\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R-\u0010\u009a\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b\u009a\u0001\u0010l\u0012\u0005\b\u009d\u0001\u0010\u0003\u001a\u0005\b\u009b\u0001\u0010n\"\u0005\b\u009c\u0001\u0010pR)\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u001c\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R0\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b\u001e\u0010£\u0001\u0012\u0005\b¨\u0001\u0010\u0003\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001¨\u0006«\u0001"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "<init>", "()V", "", "seen0", "queryCmdStatus", "", "sources", "mergeStrategy", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "data", "", "next", "", "", "idsToIndex", "Lcom/apple/android/music/mediaapi/models/Error;", "errors", "", "expiration", "httpStatusCode", "", "fromCache", "Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;", "results", "Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;", "attributes", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/util/Set;Ljava/util/Set;Lcom/apple/android/music/mediaapi/models/internals/Meta;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;[Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;Lfk/k0;)V", "isCommandCompleted", "()Z", "isExpired", "hasAdditionalPages", "LNj/G;", "scope", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "completionCallback", "loadNextPageAsync", "(LNj/G;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadNextPage", "loadAll", "(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LNj/r0;", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", Event.PAGE, "queryResultToMediaEntitiesByPageOffset", "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroidx/lifecycle/MutableLiveData;", "LA9/a;", "getMediaApiResponseEventLiveData", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/medialibrary/results/l;", "getLibraryQueryResult", "()Lcom/apple/android/medialibrary/results/l;", "release", "loadNextPageInternal", "mediaEntity", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "libraryTracksRelationshipPage", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "catalogTracksRelationshipPage", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LA9/b;", "paginationState", "sendPaginationStateEvent", "(LA9/b;)V", "mediaPage", "hasMorePages", "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)Z", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/Integer;", "getQueryCmdStatus", "()Ljava/lang/Integer;", "setQueryCmdStatus", "(Ljava/lang/Integer;)V", "Ljava/util/Set;", "getSources", "()Ljava/util/Set;", "setSources", "(Ljava/util/Set;)V", "getMergeStrategy", "setMergeStrategy", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "getMeta", "()Lcom/apple/android/music/mediaapi/models/internals/Meta;", "setMeta", "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "getMeta$annotations", "[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getData", "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setData", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "getData$annotations", "Ljava/lang/String;", "getNext", "()Ljava/lang/String;", "setNext", "(Ljava/lang/String;)V", "getNext$annotations", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "getIdsToIndex$annotations", "[Lcom/apple/android/music/mediaapi/models/Error;", "getErrors", "()[Lcom/apple/android/music/mediaapi/models/Error;", "setErrors", "([Lcom/apple/android/music/mediaapi/models/Error;)V", "getErrors$annotations", "Ljava/lang/Long;", "getExpiration", "()Ljava/lang/Long;", "setExpiration", "(Ljava/lang/Long;)V", "getHttpStatusCode", "setHttpStatusCode", "Ljava/lang/Boolean;", "getFromCache", "()Ljava/lang/Boolean;", "setFromCache", "(Ljava/lang/Boolean;)V", "svQueryResults", "Lcom/apple/android/medialibrary/results/l;", "getSvQueryResults", "setSvQueryResults", "(Lcom/apple/android/medialibrary/results/l;)V", "getSvQueryResults$annotations", "mediaApiResponseEventLiveData", "Landroidx/lifecycle/MutableLiveData;", "getMediaApiResponseEventLiveData$annotations", "mediaPageNoRelationship", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "getMediaPageNoRelationship", "()Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "setMediaPageNoRelationship", "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)V", "getMediaPageNoRelationship$annotations", "relationshipName", "getRelationshipName", "setRelationshipName", "getRelationshipName$annotations", "Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;", "getResults", "()Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;", "setResults", "(Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;)V", "Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;", "getAttributes", "()Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;", "setAttributes", "(Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;)V", "getAttributes$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class MediaApiResponse {
    private static final p044bk.c<Object>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private RoomAttributes attributes;
    private MediaEntity[] data;
    private Error[] errors;
    private Long expiration;
    private Boolean fromCache;
    private Integer httpStatusCode;
    private Map<String, ? extends Set<Integer>> idsToIndex;
    private final MutableLiveData<A9.a> mediaApiResponseEventLiveData;
    private MediaApiPage mediaPageNoRelationship;
    private Set<Integer> mergeStrategy;
    private Meta meta;
    private String next;
    private Integer queryCmdStatus;
    private String relationshipName;
    private ShareAssetResults results;
    private Set<Integer> sources;
    private l svQueryResults;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final p044bk.c<MediaApiResponse> serializer() {
            return MediaApiResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$catalogTracksRelationshipPage$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiResponse", f = "MediaApiResponse.kt", l = {BR.startMargin}, m = "catalogTracksRelationshipPage")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiResponse.this.catalogTracksRelationshipPage(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiResponse", f = "MediaApiResponse.kt", l = {BR.isFloatingSearchBarHidden, BR.isInitialized}, m = "loadAll")
    public static final class C38091 extends p150gi.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C38091(Continuation<? super C38091> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiResponse.this.loadAll(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$2", f = "MediaApiResponse.kt", l = {BR.isGroup}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements p<Boolean, Continuation<? super Unit>, Object> {
        final /* synthetic */ B $allPagesLoaded;
        final /* synthetic */ Pj.h<Integer> $channel;
        final /* synthetic */ D $loadRequestNumber;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(D d10, Pj.h<Integer> hVar, B b10, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$loadRequestNumber = d10;
            this.$channel = hVar;
            this.$allPagesLoaded = b10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$loadRequestNumber, this.$channel, this.$allPagesLoaded, continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                boolean z11 = this.Z$0;
                D d10 = this.$loadRequestNumber;
                int i11 = d10.f62967a + 1;
                d10.f62967a = i11;
                Pj.h<Integer> hVar = this.$channel;
                Integer num = new Integer(i11);
                this.Z$0 = z11;
                this.label = 1;
                if (hVar.I(num, this) == aVar) {
                    return aVar;
                }
                z10 = z11;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = this.Z$0;
                r.b(obj);
            }
            this.$allPagesLoaded.f62965a = z10;
            return Unit.f62964a;
        }

        public final Object invoke(boolean z10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4", f = "MediaApiResponse.kt", l = {BR.isSelected, BR.isTitleEditable, BR.itemChecked}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ p<Boolean, Continuation<? super Unit>, Object> $completionCallback;
        final /* synthetic */ G $scope;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @e(c = "com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4$1", f = "MediaApiResponse.kt", l = {256}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends i implements p<Boolean, Continuation<? super Unit>, Object> {
            final /* synthetic */ B $allPagesLoaded;
            final /* synthetic */ Pj.h<Integer> $channel;
            final /* synthetic */ D $loadRequestNumber;
            /* synthetic */ boolean Z$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(D d10, Pj.h<Integer> hVar, B b10, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$loadRequestNumber = d10;
                this.$channel = hVar;
                this.$allPagesLoaded = b10;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$loadRequestNumber, this.$channel, this.$allPagesLoaded, continuation);
                anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass1;
            }

            @Override // p308oi.p
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                boolean z10;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.label;
                if (i10 == 0) {
                    r.b(obj);
                    boolean z11 = this.Z$0;
                    D d10 = this.$loadRequestNumber;
                    int i11 = d10.f62967a + 1;
                    d10.f62967a = i11;
                    Pj.h<Integer> hVar = this.$channel;
                    Integer num = new Integer(i11);
                    this.Z$0 = z11;
                    this.label = 1;
                    if (hVar.I(num, this) == aVar) {
                        return aVar;
                    }
                    z10 = z11;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z10 = this.Z$0;
                    r.b(obj);
                }
                this.$allPagesLoaded.f62965a = z10;
                return Unit.f62964a;
            }

            public final Object invoke(boolean z10, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.f62964a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass4(G g10, p<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$scope = g10;
            this.$completionCallback = pVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiResponse.this.new AnonymousClass4(this.$scope, this.$completionCallback, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0054  */
        /* JADX WARN: Code duplicated, block: B:18:0x0072  */
        /* JADX WARN: Code duplicated, block: B:22:0x0087  */
        /* JADX WARN: Code duplicated, block: B:25:0x0096  */
        /* JADX WARN: Code duplicated, block: B:34:0x00b9  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0087 -> B:23:0x008b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 250
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiResponse.AnonymousClass4.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiResponse", f = "MediaApiResponse.kt", l = {207, BR.isButtonEnabled}, m = "loadNextPage")
    public static final class C38101 extends p150gi.c {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C38101(Continuation<? super C38101> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiResponse.this.loadNextPage(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageAsync$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageAsync$2", f = "MediaApiResponse.kt", l = {BR.indicatorColor}, m = "invokeSuspend")
    public static final class C38112 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ p<Boolean, Continuation<? super Unit>, Object> $completionCallback;
        final /* synthetic */ G $scope;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C38112(G g10, p<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super C38112> continuation) {
            super(2, continuation);
            this.$scope = g10;
            this.$completionCallback = pVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiResponse.this.new C38112(this.$scope, this.$completionCallback, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C38112) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                MediaApiResponse mediaApiResponse = MediaApiResponse.this;
                G g10 = this.$scope;
                p<Boolean, Continuation<? super Unit>, Object> pVar = this.$completionCallback;
                this.label = 1;
                if (mediaApiResponse.loadNextPage(g10, pVar, this) == aVar) {
                    return aVar;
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

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaApiResponse", f = "MediaApiResponse.kt", l = {BR.menuIcon, BR.menuItem, BR.offline, 319, 325}, m = "loadNextPageInternal")
    public static final class C38121 extends p150gi.c {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public C38121(Continuation<? super C38121> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiResponse.this.loadNextPageInternal(null, this);
        }
    }

    static {
        J j10 = J.f58272a;
        N n10 = new N(j10);
        N n11 = new N(j10);
        H h3 = kotlin.jvm.internal.G.f62970a;
        $childSerializers = new p044bk.c[]{null, n10, n11, null, new i0(h3.b(MediaEntity.class), MediaEntity.INSTANCE.serializer()), null, new L(o0.f58340a, new N(j10)), new i0(h3.b(Error.class), Error$$serializer.INSTANCE), null, null, null, null, null};
    }

    public MediaApiResponse() {
        this.relationshipName = "tracks";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object catalogTracksRelationshipPage(MediaEntity mediaEntity, Continuation<? super Relationship> continuation) {
        AnonymousClass1 anonymousClass1;
        Set<Integer> set;
        String next;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objT = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(objT);
            Map<String, Relationship> relationships = mediaEntity.getRelationships();
            Relationship relationship = relationships != null ? relationships.get(this.relationshipName) : null;
            if (relationship == null || (set = this.sources) == null || !set.contains(new Integer(1)) || (next = relationship.getNext()) == null) {
                return null;
            }
            InterfaceC6589a interfaceC6589aI = E.a.i();
            Map mapA = d.a(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, v.j0(o.t("extendedAssetUrls", "offers"), ",", null, null, null, 62));
            anonymousClass1.label = 1;
            objT = ((Q) interfaceC6589aI).T(anonymousClass1, next, mapA);
            if (objT == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objT);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objT;
        return new Relationship((String) null, mediaApiResponse != null ? mediaApiResponse.next : null, (String) null, (String) null, (String) null, mediaApiResponse != null ? mediaApiResponse.data : null, C9.G.h(mediaApiResponse != null ? mediaApiResponse.data : null, null), (MediaApiPage) null, (Meta) null, (Attributes) null, 925, (C5263g) null);
    }

    private final boolean hasMorePages(MediaApiPage mediaPage) {
        if (this.svQueryResults == null) {
            return false;
        }
        int offset = mediaPage != null ? mediaPage.getOffset() : 0;
        int limit = mediaPage != null ? mediaPage.getLimit() : 100;
        l lVar = this.svQueryResults;
        return (lVar != null ? lVar.getItemCount() : 0) > offset + limit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Relationship libraryTracksRelationshipPage(MediaEntity mediaEntity) {
        Set<Integer> set;
        MediaEntity[] mediaEntityArr;
        MediaEntity mediaEntity2;
        Map<String, Relationship> relationships;
        Map<String, Relationship> relationships2 = mediaEntity.getRelationships();
        Relationship relationship = relationships2 != null ? relationships2.get(this.relationshipName) : null;
        if (relationship != null && (set = this.sources) != null && set.contains(2)) {
            MediaApiPage page = relationship.getPage();
            if (this.svQueryResults != null && page != null) {
                MediaApiPage mediaApiPage = new MediaApiPage(page.getLimit() + page.getOffset(), page.getLimit());
                l lVar = this.svQueryResults;
                kotlin.jvm.internal.l.d(lVar);
                MediaApiResponse mediaApiResponseO = C9.G.o(lVar, false, mediaApiPage);
                if (mediaApiResponseO != null && (mediaEntityArr = mediaApiResponseO.data) != null && (mediaEntity2 = mediaEntityArr[0]) != null && (relationships = mediaEntity2.getRelationships()) != null) {
                    return relationships.get(this.relationshipName);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object loadNextPage$default(MediaApiResponse mediaApiResponse, G g10, p pVar, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            pVar = null;
        }
        return mediaApiResponse.loadNextPage(g10, pVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x0366  */
    /* JADX WARN: Code duplicated, block: B:103:0x036b  */
    /* JADX WARN: Code duplicated, block: B:105:0x036e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0373  */
    /* JADX WARN: Code duplicated, block: B:108:0x0377  */
    /* JADX WARN: Code duplicated, block: B:109:0x0379  */
    /* JADX WARN: Code duplicated, block: B:111:0x037f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0392  */
    /* JADX WARN: Code duplicated, block: B:117:0x0398  */
    /* JADX WARN: Code duplicated, block: B:118:0x039d  */
    /* JADX WARN: Code duplicated, block: B:120:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:124:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:125:0x03af  */
    /* JADX WARN: Code duplicated, block: B:129:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:132:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:134:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:135:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:138:0x0405  */
    /* JADX WARN: Code duplicated, block: B:140:0x040b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0421  */
    /* JADX WARN: Code duplicated, block: B:148:0x0447  */
    /* JADX WARN: Code duplicated, block: B:149:0x0452  */
    /* JADX WARN: Code duplicated, block: B:151:0x0456  */
    /* JADX WARN: Code duplicated, block: B:152:0x045d  */
    /* JADX WARN: Code duplicated, block: B:155:0x0482  */
    /* JADX WARN: Code duplicated, block: B:156:0x0487  */
    /* JADX WARN: Code duplicated, block: B:158:0x048a  */
    /* JADX WARN: Code duplicated, block: B:163:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:206:0x0435 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0140  */
    /* JADX WARN: Code duplicated, block: B:30:0x0148  */
    /* JADX WARN: Code duplicated, block: B:31:0x0151  */
    /* JADX WARN: Code duplicated, block: B:33:0x0154  */
    /* JADX WARN: Code duplicated, block: B:36:0x0192  */
    /* JADX WARN: Code duplicated, block: B:40:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:68:0x026f  */
    /* JADX WARN: Code duplicated, block: B:71:0x027e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0282  */
    /* JADX WARN: Code duplicated, block: B:75:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:79:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:84:0x0308  */
    /* JADX WARN: Code duplicated, block: B:92:0x034d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x034f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0351  */
    /* JADX WARN: Code duplicated, block: B:98:0x035a  */
    /* JADX WARN: Code duplicated, block: B:99:0x035f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v9, types: [com.apple.android.music.mediaapi.models.internals.Relationship] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [com.apple.android.music.mediaapi.models.MediaEntity[]] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [Nj.I, java.lang.Object, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:161:0x04a0 -> B:160:0x049d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x0331 -> B:89:0x0337). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object loadNextPageInternal(Nj.G r38, kotlin.coroutines.Continuation<? super java.lang.Boolean> r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiResponse.loadNextPageInternal(Nj.G, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void sendPaginationStateEvent(A9.b paginationState) {
        MediaEntity mediaEntity;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] mediaEntityArr = this.data;
        if (mediaEntityArr != null && (mediaEntity = mediaEntityArr[0]) != null && (relationships = mediaEntity.getRelationships()) != null && (relationship = relationships.get("tracks")) != null) {
            relationship.getEntities();
        }
        MutableLiveData<A9.a> mutableLiveData = this.mediaApiResponseEventLiveData;
        if (mutableLiveData != null) {
            mutableLiveData.postValue(new A9.a(paginationState));
        }
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(MediaApiResponse self, ek.b output, p088dk.e serialDesc) {
        p044bk.c<Object>[] cVarArr = $childSerializers;
        if (output.u0(serialDesc) || self.queryCmdStatus != null) {
            output.Z(serialDesc, 0, J.f58272a, self.queryCmdStatus);
        }
        if (output.u0(serialDesc) || self.sources != null) {
            output.Z(serialDesc, 1, cVarArr[1], self.sources);
        }
        if (output.u0(serialDesc) || self.mergeStrategy != null) {
            output.Z(serialDesc, 2, cVarArr[2], self.mergeStrategy);
        }
        if (output.u0(serialDesc) || self.meta != null) {
            output.Z(serialDesc, 3, Meta$$serializer.INSTANCE, self.meta);
        }
        if (output.u0(serialDesc) || self.data != null) {
            output.Z(serialDesc, 4, cVarArr[4], self.data);
        }
        if (output.u0(serialDesc) || self.next != null) {
            output.Z(serialDesc, 5, o0.f58340a, self.next);
        }
        if (output.u0(serialDesc) || self.idsToIndex != null) {
            output.Z(serialDesc, 6, cVarArr[6], self.idsToIndex);
        }
        if (output.u0(serialDesc) || self.errors != null) {
            output.Z(serialDesc, 7, cVarArr[7], self.errors);
        }
        if (output.u0(serialDesc) || self.expiration != null) {
            output.Z(serialDesc, 8, S.f58280a, self.expiration);
        }
        if (output.u0(serialDesc) || self.httpStatusCode != null) {
            output.Z(serialDesc, 9, J.f58272a, self.httpStatusCode);
        }
        if (output.u0(serialDesc) || self.fromCache != null) {
            output.Z(serialDesc, 10, C4965h.f58317a, self.fromCache);
        }
        if (output.u0(serialDesc) || self.results != null) {
            output.Z(serialDesc, 11, ShareAssetResults$$serializer.INSTANCE, self.results);
        }
        if (!output.u0(serialDesc) && self.attributes == null) {
            return;
        }
        output.Z(serialDesc, 12, RoomAttributes$$serializer.INSTANCE, self.attributes);
    }

    public final RoomAttributes getAttributes() {
        return this.attributes;
    }

    public final MediaEntity[] getData() {
        return this.data;
    }

    public final Error[] getErrors() {
        return this.errors;
    }

    public final Long getExpiration() {
        return this.expiration;
    }

    public final Boolean getFromCache() {
        return this.fromCache;
    }

    public final Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public final Map<String, Set<Integer>> getIdsToIndex() {
        return this.idsToIndex;
    }

    /* JADX INFO: renamed from: getLibraryQueryResult, reason: from getter */
    public final l getSvQueryResults() {
        return this.svQueryResults;
    }

    public final MutableLiveData<A9.a> getMediaApiResponseEventLiveData() {
        return this.mediaApiResponseEventLiveData;
    }

    public final MediaApiPage getMediaPageNoRelationship() {
        return this.mediaPageNoRelationship;
    }

    public final Set<Integer> getMergeStrategy() {
        return this.mergeStrategy;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public final String getNext() {
        return this.next;
    }

    public final Integer getQueryCmdStatus() {
        return this.queryCmdStatus;
    }

    public final String getRelationshipName() {
        return this.relationshipName;
    }

    public final ShareAssetResults getResults() {
        return this.results;
    }

    public final Set<Integer> getSources() {
        return this.sources;
    }

    public final l getSvQueryResults() {
        return this.svQueryResults;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean hasAdditionalPages() {
        boolean zHasMorePages;
        String next;
        System.currentTimeMillis();
        if (kotlin.jvm.internal.l.c(this.relationshipName, TypesKt.NO_RELATIONSHIP_TYPE)) {
            zHasMorePages = hasMorePages(this.mediaPageNoRelationship);
        } else {
            MediaEntity[] mediaEntityArr = this.data;
            zHasMorePages = false;
            if (mediaEntityArr != null) {
                boolean zHasMorePages2 = false;
                for (MediaEntity mediaEntity : mediaEntityArr) {
                    Map<String, Relationship> relationships = mediaEntity.getRelationships();
                    C5263g c5263g = null;
                    Relationship relationship = relationships != null ? relationships.get(this.relationshipName) : null;
                    if ((relationship != null ? relationship.getPage() : null) == null && relationship != null) {
                        relationship.setPage(new MediaApiPage((int) (null == true ? 1 : 0), (int) (null == true ? 1 : 0), 3, c5263g));
                    }
                    if (relationship != null) {
                        Set<Integer> set = this.sources;
                        if (((set != null && set.contains(2)) || this.svQueryResults != null) && relationship.getPage() != null) {
                            zHasMorePages2 = hasMorePages(relationship.getPage());
                        }
                        Set<Integer> set2 = this.sources;
                        if (set2 != null && set2.contains(1) && (next = relationship.getNext()) != null && next.length() != 0) {
                            relationship.getNext();
                            zHasMorePages2 = true;
                        }
                    }
                }
                zHasMorePages = zHasMorePages2;
            }
        }
        System.currentTimeMillis();
        return zHasMorePages;
    }

    public final boolean isCommandCompleted() {
        Integer num = this.queryCmdStatus;
        if (num != null && num.intValue() == 0) {
            return true;
        }
        Integer num2 = this.queryCmdStatus;
        return num2 != null && num2.intValue() == -1;
    }

    public final boolean isExpired() {
        Long l = this.expiration;
        return (l != null ? l.longValue() : Long.MAX_VALUE) < C9.G.e();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007d  */
    /* JADX WARN: Code duplicated, block: B:22:0x009b  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00de  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00b5 -> B:27:0x00bc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object loadAll(Nj.G r11, kotlin.coroutines.Continuation<? super java.lang.Boolean> r12) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiResponse.loadAll(Nj.G, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0084  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object loadNextPage(G g10, p<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super Boolean> continuation) throws Throwable {
        C38101 c38101;
        boolean zBooleanValue;
        MediaApiResponse mediaApiResponse;
        boolean z10;
        if (continuation instanceof C38101) {
            c38101 = (C38101) continuation;
            int i10 = c38101.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c38101.label = i10 - Integer.MIN_VALUE;
            } else {
                c38101 = new C38101(continuation);
            }
        } else {
            c38101 = new C38101(continuation);
        }
        Object objLoadNextPageInternal = c38101.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c38101.label;
        if (i11 == 0) {
            r.b(objLoadNextPageInternal);
            sendPaginationStateEvent(A9.b.ON_PAGE_LOADING);
            c38101.L$0 = this;
            c38101.L$1 = pVar;
            c38101.label = 1;
            objLoadNextPageInternal = loadNextPageInternal(g10, c38101);
            if (objLoadNextPageInternal != aVar) {
            }
            return aVar;
        }
        if (i11 == 1) {
            pVar = (p) c38101.L$1;
            this = (MediaApiResponse) c38101.L$0;
            r.b(objLoadNextPageInternal);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = c38101.Z$0;
            mediaApiResponse = (MediaApiResponse) c38101.L$0;
            r.b(objLoadNextPageInternal);
        }
        MediaApiResponse mediaApiResponse2 = mediaApiResponse;
        zBooleanValue = z10;
        this = mediaApiResponse2;
        if (zBooleanValue) {
            this.sendPaginationStateEvent(A9.b.ON_PAGE_LOADED);
        } else {
            this.sendPaginationStateEvent(A9.b.ON_PAGE_LOADING_ERROR);
        }
        return Boolean.valueOf(zBooleanValue);
        zBooleanValue = ((Boolean) objLoadNextPageInternal).booleanValue();
        if (pVar != null) {
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            c38101.L$0 = this;
            c38101.L$1 = null;
            c38101.Z$0 = zBooleanValue;
            c38101.label = 2;
            if (pVar.invoke(boolValueOf, c38101) != aVar) {
                mediaApiResponse = this;
                z10 = zBooleanValue;
                MediaApiResponse mediaApiResponse3 = mediaApiResponse;
                zBooleanValue = z10;
                this = mediaApiResponse3;
            }
            return aVar;
        }
        if (zBooleanValue) {
            this.sendPaginationStateEvent(A9.b.ON_PAGE_LOADED);
        } else {
            this.sendPaginationStateEvent(A9.b.ON_PAGE_LOADING_ERROR);
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public final Object loadNextPageAsync(G g10, p<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super Unit> continuation) {
        Xj.c cVar = Y.f13596a;
        C1699g.c(g10, Xj.b.f26480b, null, new C38112(g10, pVar, null), 2);
        return Unit.f62964a;
    }

    public final MediaEntity[] queryResultToMediaEntitiesByPageOffset(MediaApiPage page) {
        kotlin.jvm.internal.l.g(page, "page");
        l lVar = this.svQueryResults;
        if (lVar == null) {
            return new MediaEntity[0];
        }
        kotlin.jvm.internal.l.d(lVar);
        return C9.G.q(lVar, page);
    }

    public final void release() {
        l lVar = this.svQueryResults;
        if (lVar != null) {
            lVar.release();
        }
        this.svQueryResults = null;
        this.idsToIndex = null;
        MediaEntity[] mediaEntityArr = this.data;
        if (mediaEntityArr != null) {
            for (MediaEntity mediaEntity : mediaEntityArr) {
                Map<String, Relationship> relationships = mediaEntity.getRelationships();
                if (relationships != null) {
                    p042bi.H.B(relationships).clear();
                }
                mediaEntity.setRelationships(null);
            }
        }
        this.data = null;
    }

    public final void setAttributes(RoomAttributes roomAttributes) {
        this.attributes = roomAttributes;
    }

    public final void setData(MediaEntity[] mediaEntityArr) {
        this.data = mediaEntityArr;
    }

    public final void setErrors(Error[] errorArr) {
        this.errors = errorArr;
    }

    public final void setExpiration(Long l) {
        this.expiration = l;
    }

    public final void setFromCache(Boolean bool) {
        this.fromCache = bool;
    }

    public final void setHttpStatusCode(Integer num) {
        this.httpStatusCode = num;
    }

    public final void setIdsToIndex(Map<String, ? extends Set<Integer>> map) {
        this.idsToIndex = map;
    }

    public final void setMediaPageNoRelationship(MediaApiPage mediaApiPage) {
        this.mediaPageNoRelationship = mediaApiPage;
    }

    public final void setMergeStrategy(Set<Integer> set) {
        this.mergeStrategy = set;
    }

    public final void setMeta(Meta meta) {
        this.meta = meta;
    }

    public final void setNext(String str) {
        this.next = str;
    }

    public final void setQueryCmdStatus(Integer num) {
        this.queryCmdStatus = num;
    }

    public final void setRelationshipName(String str) {
        kotlin.jvm.internal.l.g(str, "<set-?>");
        this.relationshipName = str;
    }

    public final void setResults(ShareAssetResults shareAssetResults) {
        this.results = shareAssetResults;
    }

    public final void setSources(Set<Integer> set) {
        this.sources = set;
    }

    public final void setSvQueryResults(l lVar) {
        this.svQueryResults = lVar;
    }

    public /* synthetic */ MediaApiResponse(int i10, Integer num, Set set, Set set2, Meta meta, MediaEntity[] mediaEntityArr, String str, Map map, Error[] errorArr, Long l, Integer num2, Boolean bool, ShareAssetResults shareAssetResults, RoomAttributes roomAttributes, k0 k0Var) {
        if ((i10 & 1) == 0) {
            this.queryCmdStatus = null;
        } else {
            this.queryCmdStatus = num;
        }
        if ((i10 & 2) == 0) {
            this.sources = null;
        } else {
            this.sources = set;
        }
        if ((i10 & 4) == 0) {
            this.mergeStrategy = null;
        } else {
            this.mergeStrategy = set2;
        }
        if ((i10 & 8) == 0) {
            this.meta = null;
        } else {
            this.meta = meta;
        }
        if ((i10 & 16) == 0) {
            this.data = null;
        } else {
            this.data = mediaEntityArr;
        }
        if ((i10 & 32) == 0) {
            this.next = null;
        } else {
            this.next = str;
        }
        if ((i10 & 64) == 0) {
            this.idsToIndex = null;
        } else {
            this.idsToIndex = map;
        }
        if ((i10 & 128) == 0) {
            this.errors = null;
        } else {
            this.errors = errorArr;
        }
        if ((i10 & 256) == 0) {
            this.expiration = null;
        } else {
            this.expiration = l;
        }
        if ((i10 & 512) == 0) {
            this.httpStatusCode = null;
        } else {
            this.httpStatusCode = num2;
        }
        if ((i10 & 1024) == 0) {
            this.fromCache = null;
        } else {
            this.fromCache = bool;
        }
        this.svQueryResults = null;
        this.mediaApiResponseEventLiveData = null;
        this.mediaPageNoRelationship = null;
        this.relationshipName = "tracks";
        if ((i10 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
            this.results = null;
        } else {
            this.results = shareAssetResults;
        }
        if ((i10 & 4096) == 0) {
            this.attributes = null;
        } else {
            this.attributes = roomAttributes;
        }
    }

    public final Object loadAll(G g10, p<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> pVar, Continuation<? super InterfaceC1721r0> continuation) {
        Xj.c cVar = Y.f13596a;
        return C1699g.c(g10, Xj.b.f26480b, null, new AnonymousClass4(g10, pVar, null), 2);
    }

    public static /* synthetic */ void getAttributes$annotations() {
    }

    @gk.v(names = {"data", "topTracks", "suggested"})
    public static /* synthetic */ void getData$annotations() {
    }

    public static /* synthetic */ void getErrors$annotations() {
    }

    public static /* synthetic */ void getIdsToIndex$annotations() {
    }

    private static /* synthetic */ void getMediaApiResponseEventLiveData$annotations() {
    }

    public static /* synthetic */ void getMediaPageNoRelationship$annotations() {
    }

    public static /* synthetic */ void getMeta$annotations() {
    }

    public static /* synthetic */ void getNext$annotations() {
    }

    public static /* synthetic */ void getRelationshipName$annotations() {
    }

    public static /* synthetic */ void getSvQueryResults$annotations() {
    }
}
