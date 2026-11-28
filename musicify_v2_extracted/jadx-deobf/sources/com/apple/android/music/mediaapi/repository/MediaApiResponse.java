package com.apple.android.music.mediaapi.repository;

import ai.C8541r;
import androidx.lifecycle.MutableLiveData;
import bi.C10056H;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.medialibrary.results.AbstractC10525l;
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
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fi.EnumC18475a;
import fk.C18521J;
import fk.C18523L;
import fk.C18525N;
import fk.C18529S;
import fk.C18551h;
import fk.C18554i0;
import fk.C18558k0;
import fk.C18566o0;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19962D;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p009A9.C0093a;
import p009A9.EnumC0094b;
import p053C9.C0584G;
import p087E.C0911a;
import p118F9.C1358d;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p334Pj.InterfaceC4682h;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p660gk.InterfaceC18827v;
import p803oi.InterfaceC21237p;
import p929w9.C24445Q;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\\\b\u0007\u0018\u0000 ©\u00012\u00020\u0001:\u0004ª\u0001©\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BÇ\u0001\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u001a\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0012\u0018\u00010\u0011\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\f\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u0002\u0010!J\r\u0010\"\u001a\u00020\u0019¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0019¢\u0006\u0004\b$\u0010#J\r\u0010%\u001a\u00020\u0019¢\u0006\u0004\b%\u0010#J<\u0010,\u001a\u00020*2\u0006\u0010'\u001a\u00020&2\"\u0010+\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)\u0012\u0006\u0012\u0004\u0018\u00010\u00010(H\u0086@¢\u0006\u0004\b,\u0010-J@\u0010.\u001a\u00020\u00192\u0006\u0010'\u001a\u00020&2&\b\u0002\u0010+\u001a \b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010(H\u0086@¢\u0006\u0004\b.\u0010-J\u0018\u0010/\u001a\u00020\u00192\u0006\u0010'\u001a\u00020&H\u0086@¢\u0006\u0004\b/\u00100J<\u0010/\u001a\u0002012\u0006\u0010'\u001a\u00020&2\"\u0010+\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)\u0012\u0006\u0012\u0004\u0018\u00010\u00010(H\u0086@¢\u0006\u0004\b/\u0010-J\u001b\u00104\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u0015\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u000106¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020*¢\u0006\u0004\b=\u0010\u0003J\u0018\u0010>\u001a\u00020\u00192\u0006\u0010'\u001a\u00020&H\u0082@¢\u0006\u0004\b>\u00100J\u0019\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010?\u001a\u00020\rH\u0002¢\u0006\u0004\bA\u0010BJ\u001a\u0010C\u001a\u0004\u0018\u00010@2\u0006\u0010?\u001a\u00020\rH\u0082@¢\u0006\u0004\bC\u0010DJ\u0017\u0010G\u001a\u00020*2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u00020\u00192\b\u0010I\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\bJ\u0010KJ'\u0010S\u001a\u00020*2\u0006\u0010L\u001a\u00020\u00002\u0006\u0010N\u001a\u00020M2\u0006\u0010P\u001a\u00020OH\u0001¢\u0006\u0004\bQ\u0010RR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010Y\u001a\u0004\b^\u0010[\"\u0004\b_\u0010]R*\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000b\u0010`\u0012\u0004\be\u0010\u0003\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR0\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u000e\u0010f\u0012\u0004\bk\u0010\u0003\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR*\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0010\u0010l\u0012\u0004\bq\u0010\u0003\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR<\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0012\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0013\u0010r\u0012\u0004\bw\u0010\u0003\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR0\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0015\u0010x\u0012\u0004\b}\u0010\u0003\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R'\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b\u0017\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R&\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u0018\u0010T\u001a\u0005\b\u0083\u0001\u0010V\"\u0005\b\u0084\u0001\u0010XR)\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u001a\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R1\u0010\u008a\u0001\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u0012\u0005\b\u008f\u0001\u0010\u0003\u001a\u0005\b\u008c\u0001\u0010<\"\u0006\b\u008d\u0001\u0010\u008e\u0001R&\u0010\u0090\u0001\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001068\u0002X\u0083\u0004¢\u0006\u000f\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u0012\u0005\b\u0092\u0001\u0010\u0003R2\u0010\u0093\u0001\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u0012\u0005\b\u0099\u0001\u0010\u0003\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R-\u0010\u009a\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b\u009a\u0001\u0010l\u0012\u0005\b\u009d\u0001\u0010\u0003\u001a\u0005\b\u009b\u0001\u0010n\"\u0005\b\u009c\u0001\u0010pR)\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u001c\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R0\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b\u001e\u0010£\u0001\u0012\u0005\b¨\u0001\u0010\u0003\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001¨\u0006«\u0001"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "", "<init>", "()V", "", "seen0", "queryCmdStatus", "", "sources", "mergeStrategy", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "data", "", "next", "", "", "idsToIndex", "Lcom/apple/android/music/mediaapi/models/Error;", "errors", "", "expiration", "httpStatusCode", "", "fromCache", "Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;", "results", "Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;", "attributes", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/util/Set;Ljava/util/Set;Lcom/apple/android/music/mediaapi/models/internals/Meta;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;[Lcom/apple/android/music/mediaapi/models/Error;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;Lfk/k0;)V", "isCommandCompleted", "()Z", "isExpired", "hasAdditionalPages", "LNj/G;", "scope", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "completionCallback", "loadNextPageAsync", "(LNj/G;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadNextPage", "loadAll", "(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LNj/r0;", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", Event.PAGE, "queryResultToMediaEntitiesByPageOffset", "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Landroidx/lifecycle/MutableLiveData;", "LA9/a;", "getMediaApiResponseEventLiveData", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/medialibrary/results/l;", "getLibraryQueryResult", "()Lcom/apple/android/medialibrary/results/l;", "release", "loadNextPageInternal", "mediaEntity", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "libraryTracksRelationshipPage", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "catalogTracksRelationshipPage", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LA9/b;", "paginationState", "sendPaginationStateEvent", "(LA9/b;)V", "mediaPage", "hasMorePages", "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)Z", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/Integer;", "getQueryCmdStatus", "()Ljava/lang/Integer;", "setQueryCmdStatus", "(Ljava/lang/Integer;)V", "Ljava/util/Set;", "getSources", "()Ljava/util/Set;", "setSources", "(Ljava/util/Set;)V", "getMergeStrategy", "setMergeStrategy", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "getMeta", "()Lcom/apple/android/music/mediaapi/models/internals/Meta;", "setMeta", "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "getMeta$annotations", "[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getData", "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setData", "([Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "getData$annotations", "Ljava/lang/String;", "getNext", "()Ljava/lang/String;", "setNext", "(Ljava/lang/String;)V", "getNext$annotations", "Ljava/util/Map;", "getIdsToIndex", "()Ljava/util/Map;", "setIdsToIndex", "(Ljava/util/Map;)V", "getIdsToIndex$annotations", "[Lcom/apple/android/music/mediaapi/models/Error;", "getErrors", "()[Lcom/apple/android/music/mediaapi/models/Error;", "setErrors", "([Lcom/apple/android/music/mediaapi/models/Error;)V", "getErrors$annotations", "Ljava/lang/Long;", "getExpiration", "()Ljava/lang/Long;", "setExpiration", "(Ljava/lang/Long;)V", "getHttpStatusCode", "setHttpStatusCode", "Ljava/lang/Boolean;", "getFromCache", "()Ljava/lang/Boolean;", "setFromCache", "(Ljava/lang/Boolean;)V", "svQueryResults", "Lcom/apple/android/medialibrary/results/l;", "getSvQueryResults", "setSvQueryResults", "(Lcom/apple/android/medialibrary/results/l;)V", "getSvQueryResults$annotations", "mediaApiResponseEventLiveData", "Landroidx/lifecycle/MutableLiveData;", "getMediaApiResponseEventLiveData$annotations", "mediaPageNoRelationship", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "getMediaPageNoRelationship", "()Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "setMediaPageNoRelationship", "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)V", "getMediaPageNoRelationship$annotations", "relationshipName", "getRelationshipName", "setRelationshipName", "getRelationshipName$annotations", "Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;", "getResults", "()Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;", "setResults", "(Lcom/apple/android/music/mediaapi/models/internals/ShareAssetResults;)V", "Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;", "getAttributes", "()Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;", "setAttributes", "(Lcom/apple/android/music/mediaapi/models/internals/RoomAttributes;)V", "getAttributes$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class MediaApiResponse {
    private static final InterfaceC10091c<Object>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private RoomAttributes attributes;
    private MediaEntity[] data;
    private Error[] errors;
    private Long expiration;
    private Boolean fromCache;
    private Integer httpStatusCode;
    private Map<String, ? extends Set<Integer>> idsToIndex;
    private final MutableLiveData<C0093a> mediaApiResponseEventLiveData;
    private MediaApiPage mediaPageNoRelationship;
    private Set<Integer> mergeStrategy;
    private Meta meta;
    private String next;
    private Integer queryCmdStatus;
    private String relationshipName;
    private ShareAssetResults results;
    private Set<Integer> sources;
    private AbstractC10525l svQueryResults;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<MediaApiResponse> serializer() {
            return MediaApiResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$catalogTracksRelationshipPage$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiResponse", m24904f = "MediaApiResponse.kt", m24905l = {C13449BR.startMargin}, m24906m = "catalogTracksRelationshipPage")
    public static final class C132611 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C132611(Continuation<? super C132611> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiResponse.this.catalogTracksRelationshipPage(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiResponse", m24904f = "MediaApiResponse.kt", m24905l = {C13449BR.isFloatingSearchBarHidden, C13449BR.isInitialized}, m24906m = "loadAll")
    public static final class C132621 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C132621(Continuation<? super C132621> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiResponse.this.loadAll(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m26487d2 = {"<anonymous>", "", "it", ""}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$2", m24904f = "MediaApiResponse.kt", m24905l = {C13449BR.isGroup}, m24906m = "invokeSuspend")
    public static final class C132632 extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Unit>, Object> {
        final /* synthetic */ C19960B $allPagesLoaded;
        final /* synthetic */ InterfaceC4682h<Integer> $channel;
        final /* synthetic */ C19962D $loadRequestNumber;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C132632(C19962D c19962d, InterfaceC4682h<Integer> interfaceC4682h, C19960B c19960b, Continuation<? super C132632> continuation) {
            super(2, continuation);
            this.$loadRequestNumber = c19962d;
            this.$channel = interfaceC4682h;
            this.$allPagesLoaded = c19960b;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C132632 c132632 = new C132632(this.$loadRequestNumber, this.$channel, this.$allPagesLoaded, continuation);
            c132632.Z$0 = ((Boolean) obj).booleanValue();
            return c132632;
        }

        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                boolean z11 = this.Z$0;
                C19962D c19962d = this.$loadRequestNumber;
                int i11 = c19962d.f64585a + 1;
                c19962d.f64585a = i11;
                InterfaceC4682h<Integer> interfaceC4682h = this.$channel;
                Integer num = new Integer(i11);
                this.Z$0 = z11;
                this.label = 1;
                if (interfaceC4682h.mo6942I(num, this) == enumC18475a) {
                    return enumC18475a;
                }
                z10 = z11;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = this.Z$0;
                C8541r.m11034b(obj);
            }
            this.$allPagesLoaded.f64583a = z10;
            return Unit.f64582a;
        }

        public final Object invoke(boolean z10, Continuation<? super Unit> continuation) {
            return ((C132632) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4", m24904f = "MediaApiResponse.kt", m24905l = {C13449BR.isSelected, C13449BR.isTitleEditable, C13449BR.itemChecked}, m24906m = "invokeSuspend")
    public static final class C132644 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC21237p<Boolean, Continuation<? super Unit>, Object> $completionCallback;
        final /* synthetic */ InterfaceC4052G $scope;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m26487d2 = {"<anonymous>", "", "it", ""}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
        @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiResponse$loadAll$4$1", m24904f = "MediaApiResponse.kt", m24905l = {256}, m24906m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Unit>, Object> {
            final /* synthetic */ C19960B $allPagesLoaded;
            final /* synthetic */ InterfaceC4682h<Integer> $channel;
            final /* synthetic */ C19962D $loadRequestNumber;
            /* synthetic */ boolean Z$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(C19962D c19962d, InterfaceC4682h<Integer> interfaceC4682h, C19960B c19960b, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$loadRequestNumber = c19962d;
                this.$channel = interfaceC4682h;
                this.$allPagesLoaded = c19960b;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$loadRequestNumber, this.$channel, this.$allPagesLoaded, continuation);
                anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass1;
            }

            @Override // p803oi.InterfaceC21237p
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                boolean z10;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.label;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    boolean z11 = this.Z$0;
                    C19962D c19962d = this.$loadRequestNumber;
                    int i11 = c19962d.f64585a + 1;
                    c19962d.f64585a = i11;
                    InterfaceC4682h<Integer> interfaceC4682h = this.$channel;
                    Integer num = new Integer(i11);
                    this.Z$0 = z11;
                    this.label = 1;
                    if (interfaceC4682h.mo6942I(num, this) == enumC18475a) {
                        return enumC18475a;
                    }
                    z10 = z11;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z10 = this.Z$0;
                    C8541r.m11034b(obj);
                }
                this.$allPagesLoaded.f64583a = z10;
                return Unit.f64582a;
            }

            public final Object invoke(boolean z10, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.f64582a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C132644(InterfaceC4052G interfaceC4052G, InterfaceC21237p<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super C132644> continuation) {
            super(2, continuation);
            this.$scope = interfaceC4052G;
            this.$completionCallback = interfaceC21237p;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiResponse.this.new C132644(this.$scope, this.$completionCallback, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C132644) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 250
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiResponse.C132644.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPage$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiResponse", m24904f = "MediaApiResponse.kt", m24905l = {207, C13449BR.isButtonEnabled}, m24906m = "loadNextPage")
    public static final class C132651 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C132651(Continuation<? super C132651> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiResponse.this.loadNextPage(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageAsync$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageAsync$2", m24904f = "MediaApiResponse.kt", m24905l = {C13449BR.indicatorColor}, m24906m = "invokeSuspend")
    public static final class C132662 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ InterfaceC21237p<Boolean, Continuation<? super Unit>, Object> $completionCallback;
        final /* synthetic */ InterfaceC4052G $scope;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C132662(InterfaceC4052G interfaceC4052G, InterfaceC21237p<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super C132662> continuation) {
            super(2, continuation);
            this.$scope = interfaceC4052G;
            this.$completionCallback = interfaceC21237p;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaApiResponse.this.new C132662(this.$scope, this.$completionCallback, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C132662) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                MediaApiResponse mediaApiResponse = MediaApiResponse.this;
                InterfaceC4052G interfaceC4052G = this.$scope;
                InterfaceC21237p<Boolean, Continuation<? super Unit>, Object> interfaceC21237p = this.$completionCallback;
                this.label = 1;
                if (mediaApiResponse.loadNextPage(interfaceC4052G, interfaceC21237p, this) == enumC18475a) {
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

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaApiResponse$loadNextPageInternal$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaApiResponse", m24904f = "MediaApiResponse.kt", m24905l = {C13449BR.menuIcon, C13449BR.menuItem, C13449BR.offline, 319, 325}, m24906m = "loadNextPageInternal")
    public static final class C132671 extends AbstractC18775c {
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

        public C132671(Continuation<? super C132671> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaApiResponse.this.loadNextPageInternal(null, this);
        }
    }

    static {
        C18521J c18521j = C18521J.f59822a;
        C18525N c18525n = new C18525N(c18521j);
        C18525N c18525n2 = new C18525N(c18521j);
        C19966H c19966h = C19965G.f64588a;
        $childSerializers = new InterfaceC10091c[]{null, c18525n, c18525n2, null, new C18554i0(c19966h.mo26494b(MediaEntity.class), MediaEntity.INSTANCE.serializer()), null, new C18523L(C18566o0.f59891a, new C18525N(c18521j)), new C18554i0(c19966h.mo26494b(Error.class), Error$$serializer.INSTANCE), null, null, null, null, null};
    }

    public MediaApiResponse() {
        this.relationshipName = "tracks";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object catalogTracksRelationshipPage(MediaEntity mediaEntity, Continuation<? super Relationship> continuation) {
        C132611 c132611;
        Set<Integer> set;
        String next;
        if (continuation instanceof C132611) {
            c132611 = (C132611) continuation;
            int i10 = c132611.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132611.label = i10 - Integer.MIN_VALUE;
            } else {
                c132611 = new C132611(continuation);
            }
        } else {
            c132611 = new C132611(continuation);
        }
        Object objMo30591T = c132611.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132611.label;
        if (i11 == 0) {
            C8541r.m11034b(objMo30591T);
            Map<String, Relationship> relationships = mediaEntity.getRelationships();
            Relationship relationship = relationships != null ? relationships.get(this.relationshipName) : null;
            if (relationship == null || (set = this.sources) == null || !set.contains(new Integer(1)) || (next = relationship.getNext()) == null) {
                return null;
            }
            InterfaceC24474a interfaceC24474aM1577i = C0911a.m1577i();
            Map mapM2285a = C1358d.m2285a(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, C10083v.m14454j0(C10076o.m14390t("extendedAssetUrls", "offers"), ",", null, null, null, 62));
            c132611.label = 1;
            objMo30591T = ((C24445Q) interfaceC24474aM1577i).mo30591T(c132611, next, mapM2285a);
            if (objMo30591T == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objMo30591T);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objMo30591T;
        return new Relationship((String) null, mediaApiResponse != null ? mediaApiResponse.next : null, (String) null, (String) null, (String) null, mediaApiResponse != null ? mediaApiResponse.data : null, C0584G.m1150h(mediaApiResponse != null ? mediaApiResponse.data : null, null), (MediaApiPage) null, (Meta) null, (Attributes) null, 925, (C19976g) null);
    }

    private final boolean hasMorePages(MediaApiPage mediaPage) {
        if (this.svQueryResults == null) {
            return false;
        }
        int offset = mediaPage != null ? mediaPage.getOffset() : 0;
        int limit = mediaPage != null ? mediaPage.getLimit() : 100;
        AbstractC10525l abstractC10525l = this.svQueryResults;
        return (abstractC10525l != null ? abstractC10525l.getItemCount() : 0) > offset + limit;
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
                AbstractC10525l abstractC10525l = this.svQueryResults;
                C19981l.m26522d(abstractC10525l);
                MediaApiResponse mediaApiResponseM1157o = C0584G.m1157o(abstractC10525l, false, mediaApiPage);
                if (mediaApiResponseM1157o != null && (mediaEntityArr = mediaApiResponseM1157o.data) != null && (mediaEntity2 = mediaEntityArr[0]) != null && (relationships = mediaEntity2.getRelationships()) != null) {
                    return relationships.get(this.relationshipName);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object loadNextPage$default(MediaApiResponse mediaApiResponse, InterfaceC4052G interfaceC4052G, InterfaceC21237p interfaceC21237p, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC21237p = null;
        }
        return mediaApiResponse.loadNextPage(interfaceC4052G, interfaceC21237p, continuation);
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
    public final java.lang.Object loadNextPageInternal(p292Nj.InterfaceC4052G r38, kotlin.coroutines.Continuation<? super java.lang.Boolean> r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiResponse.loadNextPageInternal(Nj.G, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void sendPaginationStateEvent(EnumC0094b paginationState) {
        MediaEntity mediaEntity;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] mediaEntityArr = this.data;
        if (mediaEntityArr != null && (mediaEntity = mediaEntityArr[0]) != null && (relationships = mediaEntity.getRelationships()) != null && (relationship = relationships.get("tracks")) != null) {
            relationship.getEntities();
        }
        MutableLiveData<C0093a> mutableLiveData = this.mediaApiResponseEventLiveData;
        if (mutableLiveData != null) {
            mutableLiveData.postValue(new C0093a(paginationState));
        }
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(MediaApiResponse self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.queryCmdStatus != null) {
            output.mo3434Z(serialDesc, 0, C18521J.f59822a, self.queryCmdStatus);
        }
        if (output.mo24452u0(serialDesc) || self.sources != null) {
            output.mo3434Z(serialDesc, 1, interfaceC10091cArr[1], self.sources);
        }
        if (output.mo24452u0(serialDesc) || self.mergeStrategy != null) {
            output.mo3434Z(serialDesc, 2, interfaceC10091cArr[2], self.mergeStrategy);
        }
        if (output.mo24452u0(serialDesc) || self.meta != null) {
            output.mo3434Z(serialDesc, 3, Meta$$serializer.INSTANCE, self.meta);
        }
        if (output.mo24452u0(serialDesc) || self.data != null) {
            output.mo3434Z(serialDesc, 4, interfaceC10091cArr[4], self.data);
        }
        if (output.mo24452u0(serialDesc) || self.next != null) {
            output.mo3434Z(serialDesc, 5, C18566o0.f59891a, self.next);
        }
        if (output.mo24452u0(serialDesc) || self.idsToIndex != null) {
            output.mo3434Z(serialDesc, 6, interfaceC10091cArr[6], self.idsToIndex);
        }
        if (output.mo24452u0(serialDesc) || self.errors != null) {
            output.mo3434Z(serialDesc, 7, interfaceC10091cArr[7], self.errors);
        }
        if (output.mo24452u0(serialDesc) || self.expiration != null) {
            output.mo3434Z(serialDesc, 8, C18529S.f59830a, self.expiration);
        }
        if (output.mo24452u0(serialDesc) || self.httpStatusCode != null) {
            output.mo3434Z(serialDesc, 9, C18521J.f59822a, self.httpStatusCode);
        }
        if (output.mo24452u0(serialDesc) || self.fromCache != null) {
            output.mo3434Z(serialDesc, 10, C18551h.f59868a, self.fromCache);
        }
        if (output.mo24452u0(serialDesc) || self.results != null) {
            output.mo3434Z(serialDesc, 11, ShareAssetResults$$serializer.INSTANCE, self.results);
        }
        if (!output.mo24452u0(serialDesc) && self.attributes == null) {
            return;
        }
        output.mo3434Z(serialDesc, 12, RoomAttributes$$serializer.INSTANCE, self.attributes);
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
    public final AbstractC10525l getSvQueryResults() {
        return this.svQueryResults;
    }

    public final MutableLiveData<C0093a> getMediaApiResponseEventLiveData() {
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

    public final AbstractC10525l getSvQueryResults() {
        return this.svQueryResults;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean hasAdditionalPages() {
        boolean zHasMorePages;
        String next;
        System.currentTimeMillis();
        if (C19981l.m26521c(this.relationshipName, TypesKt.NO_RELATIONSHIP_TYPE)) {
            zHasMorePages = hasMorePages(this.mediaPageNoRelationship);
        } else {
            MediaEntity[] mediaEntityArr = this.data;
            zHasMorePages = false;
            if (mediaEntityArr != null) {
                boolean zHasMorePages2 = false;
                for (MediaEntity mediaEntity : mediaEntityArr) {
                    Map<String, Relationship> relationships = mediaEntity.getRelationships();
                    C19976g c19976g = null;
                    Relationship relationship = relationships != null ? relationships.get(this.relationshipName) : null;
                    if ((relationship != null ? relationship.getPage() : null) == null && relationship != null) {
                        relationship.setPage(new MediaApiPage((int) (null == true ? 1 : 0), (int) (null == true ? 1 : 0), 3, c19976g));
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
        return (l != null ? l.longValue() : Long.MAX_VALUE) < C0584G.m1147e();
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
    public final java.lang.Object loadAll(p292Nj.InterfaceC4052G r11, kotlin.coroutines.Continuation<? super java.lang.Boolean> r12) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaApiResponse.loadAll(Nj.G, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0084  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object loadNextPage(InterfaceC4052G interfaceC4052G, InterfaceC21237p<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super Boolean> continuation) throws Throwable {
        C132651 c132651;
        boolean zBooleanValue;
        MediaApiResponse mediaApiResponse;
        boolean z10;
        if (continuation instanceof C132651) {
            c132651 = (C132651) continuation;
            int i10 = c132651.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132651.label = i10 - Integer.MIN_VALUE;
            } else {
                c132651 = new C132651(continuation);
            }
        } else {
            c132651 = new C132651(continuation);
        }
        Object objLoadNextPageInternal = c132651.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132651.label;
        if (i11 == 0) {
            C8541r.m11034b(objLoadNextPageInternal);
            sendPaginationStateEvent(EnumC0094b.ON_PAGE_LOADING);
            c132651.L$0 = this;
            c132651.L$1 = interfaceC21237p;
            c132651.label = 1;
            objLoadNextPageInternal = loadNextPageInternal(interfaceC4052G, c132651);
            if (objLoadNextPageInternal != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            interfaceC21237p = (InterfaceC21237p) c132651.L$1;
            this = (MediaApiResponse) c132651.L$0;
            C8541r.m11034b(objLoadNextPageInternal);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = c132651.Z$0;
            mediaApiResponse = (MediaApiResponse) c132651.L$0;
            C8541r.m11034b(objLoadNextPageInternal);
        }
        MediaApiResponse mediaApiResponse2 = mediaApiResponse;
        zBooleanValue = z10;
        this = mediaApiResponse2;
        if (zBooleanValue) {
            this.sendPaginationStateEvent(EnumC0094b.ON_PAGE_LOADED);
        } else {
            this.sendPaginationStateEvent(EnumC0094b.ON_PAGE_LOADING_ERROR);
        }
        return Boolean.valueOf(zBooleanValue);
        zBooleanValue = ((Boolean) objLoadNextPageInternal).booleanValue();
        if (interfaceC21237p != null) {
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            c132651.L$0 = this;
            c132651.L$1 = null;
            c132651.Z$0 = zBooleanValue;
            c132651.label = 2;
            if (interfaceC21237p.invoke(boolValueOf, c132651) != enumC18475a) {
                mediaApiResponse = this;
                z10 = zBooleanValue;
                MediaApiResponse mediaApiResponse3 = mediaApiResponse;
                zBooleanValue = z10;
                this = mediaApiResponse3;
            }
            return enumC18475a;
        }
        if (zBooleanValue) {
            this.sendPaginationStateEvent(EnumC0094b.ON_PAGE_LOADED);
        } else {
            this.sendPaginationStateEvent(EnumC0094b.ON_PAGE_LOADING_ERROR);
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public final Object loadNextPageAsync(InterfaceC4052G interfaceC4052G, InterfaceC21237p<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super Unit> continuation) {
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(interfaceC4052G, ExecutorC7857b.f26834b, null, new C132662(interfaceC4052G, interfaceC21237p, null), 2);
        return Unit.f64582a;
    }

    public final MediaEntity[] queryResultToMediaEntitiesByPageOffset(MediaApiPage page) {
        C19981l.m26525g(page, "page");
        AbstractC10525l abstractC10525l = this.svQueryResults;
        if (abstractC10525l == null) {
            return new MediaEntity[0];
        }
        C19981l.m26522d(abstractC10525l);
        return C0584G.m1159q(abstractC10525l, page);
    }

    public final void release() {
        AbstractC10525l abstractC10525l = this.svQueryResults;
        if (abstractC10525l != null) {
            abstractC10525l.release();
        }
        this.svQueryResults = null;
        this.idsToIndex = null;
        MediaEntity[] mediaEntityArr = this.data;
        if (mediaEntityArr != null) {
            for (MediaEntity mediaEntity : mediaEntityArr) {
                Map<String, Relationship> relationships = mediaEntity.getRelationships();
                if (relationships != null) {
                    C10056H.m14321B(relationships).clear();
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
        C19981l.m26525g(str, "<set-?>");
        this.relationshipName = str;
    }

    public final void setResults(ShareAssetResults shareAssetResults) {
        this.results = shareAssetResults;
    }

    public final void setSources(Set<Integer> set) {
        this.sources = set;
    }

    public final void setSvQueryResults(AbstractC10525l abstractC10525l) {
        this.svQueryResults = abstractC10525l;
    }

    public /* synthetic */ MediaApiResponse(int i10, Integer num, Set set, Set set2, Meta meta, MediaEntity[] mediaEntityArr, String str, Map map, Error[] errorArr, Long l, Integer num2, Boolean bool, ShareAssetResults shareAssetResults, RoomAttributes roomAttributes, C18558k0 c18558k0) {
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
        if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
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

    public final Object loadAll(InterfaceC4052G interfaceC4052G, InterfaceC21237p<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super InterfaceC4124r0> continuation) {
        C7858c c7858c = C4087Y.f13770a;
        return C4101g.m6221c(interfaceC4052G, ExecutorC7857b.f26834b, null, new C132644(interfaceC4052G, interfaceC21237p, null), 2);
    }

    public static /* synthetic */ void getAttributes$annotations() {
    }

    @InterfaceC18827v(names = {"data", "topTracks", "suggested"})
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
