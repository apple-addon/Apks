package com.apple.android.music.mediaapi.repository.cmd;

import bi.C10086y;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiPage;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.google.android.exoplayer2.C16311C;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p129G.C1477b;
import p195J3.C2448C;
import p195J3.C2501h;
import p280N6.InterfaceC3919g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u0000\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001:\u0001aB·\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0011\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b'\u0010&J\u001c\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000bHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b.\u0010\u001fJ\u0010\u0010/\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b/\u0010\u001fJ\u0010\u00100\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b0\u0010\u001fJ\u0010\u00101\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b1\u0010\u001fJ\u0010\u00102\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b2\u0010\u001fJ\u0012\u00103\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b7\u0010#J\u0010\u00108\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b8\u0010\u001fJà\u0001\u00109\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u0011HÆ\u0001¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b;\u0010#J\u0010\u0010<\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b<\u0010=J\u001a\u0010@\u001a\u00020\u00112\b\u0010?\u001a\u0004\u0018\u00010>HÖ\u0003¢\u0006\u0004\b@\u0010AR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010B\u001a\u0004\bC\u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010D\u001a\u0004\bE\u0010#R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010D\u001a\u0004\bF\u0010#R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010G\u001a\u0004\bH\u0010&\"\u0004\bI\u0010JR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010G\u001a\u0004\bK\u0010&R#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010L\u001a\u0004\bM\u0010)R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010N\u001a\u0004\bO\u0010+R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010P\u001a\u0004\bQ\u0010-R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010R\u001a\u0004\bS\u0010\u001f\"\u0004\bT\u0010UR\"\u0010\u0013\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010R\u001a\u0004\bV\u0010\u001f\"\u0004\bW\u0010UR\u0017\u0010\u0014\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u0010R\u001a\u0004\bX\u0010\u001fR\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0015\u0010R\u001a\u0004\bY\u0010\u001fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0016\u0010R\u001a\u0004\bZ\u0010\u001fR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0017\u0010[\u001a\u0004\b\\\u00104R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010]\u001a\u0004\b^\u00106R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010D\u001a\u0004\b_\u0010#R\u0017\u0010\u001b\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u001b\u0010R\u001a\u0004\b`\u0010\u001f¨\u0006b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "", "path", "url", "", "", "sources", "mergeStrategy", "", "urlQueryParams", "LN6/g;", "mediaLibraryQueryParams", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", Event.PAGE, "", "forceRefresh", "ignoreCache", "seeAll", "shouldEmitExpired", "queryResults", "offlineMode", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;", "groupType", "groupingId", "queryOnlyEntityMetadata", "<init>", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Map;LN6/g;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;ZZZZZLjava/lang/Boolean;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;Ljava/lang/String;Z)V", "isCustomPath", "()Z", "component1", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Ljava/util/Set;", "component5", "component6", "()Ljava/util/Map;", "component7", "()LN6/g;", "component8", "()Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "component9", "component10", "component11", "component12", "component13", "component14", "()Ljava/lang/Boolean;", "component15", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;", "component16", "component17", "copy", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Map;LN6/g;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;ZZZZZLjava/lang/Boolean;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;Ljava/lang/String;Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getMediaEntity", "Ljava/lang/String;", "getPath", "getUrl", "Ljava/util/Set;", "getSources", "setSources", "(Ljava/util/Set;)V", "getMergeStrategy", "Ljava/util/Map;", "getUrlQueryParams", "LN6/g;", "getMediaLibraryQueryParams", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "getPage", "Z", "getForceRefresh", "setForceRefresh", "(Z)V", "getIgnoreCache", "setIgnoreCache", "getSeeAll", "getShouldEmitExpired", "getQueryResults", "Ljava/lang/Boolean;", "getOfflineMode", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;", "getGroupType", "getGroupingId", "getQueryOnlyEntityMetadata", "Builder", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class MediaApiQueryCmd extends MediaApiCmd {
    private boolean forceRefresh;
    private final MediaApiRepository.GroupType groupType;
    private final String groupingId;
    private boolean ignoreCache;
    private final MediaEntity mediaEntity;
    private final InterfaceC3919g mediaLibraryQueryParams;
    private final Set<Integer> mergeStrategy;
    private final Boolean offlineMode;
    private final MediaApiPage page;
    private final String path;
    private final boolean queryOnlyEntityMetadata;
    private final boolean queryResults;
    private final boolean seeAll;
    private final boolean shouldEmitExpired;
    private Set<Integer> sources;
    private final String url;
    private final Map<String, String> urlQueryParams;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0010J\u001b\u0010\u0016\u001a\u00020\u00002\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\u00020\u00002\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0019\u0010\u0017J\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00002\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001e¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\u00002\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010(\u001a\u00020%¢\u0006\u0004\b(\u0010'J\u0015\u0010*\u001a\u00020\u00002\u0006\u0010)\u001a\u00020%¢\u0006\u0004\b*\u0010'J\u0015\u0010,\u001a\u00020\u00002\u0006\u0010+\u001a\u00020%¢\u0006\u0004\b,\u0010'J\u0015\u0010.\u001a\u00020\u00002\u0006\u0010-\u001a\u00020%¢\u0006\u0004\b.\u0010'J\u0015\u00100\u001a\u00020\u00002\u0006\u0010/\u001a\u00020%¢\u0006\u0004\b0\u0010'J\u0015\u00102\u001a\u00020\u00002\u0006\u00101\u001a\u00020%¢\u0006\u0004\b2\u0010'J\r\u00104\u001a\u000203¢\u0006\u0004\b4\u00105R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u00106R\u0016\u0010\u000e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00107R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00107R\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00108R\u001c\u00109\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00108R\"\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010>\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010@R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010@R\u0016\u0010)\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010@R\u0016\u0010+\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010@R\u0016\u0010-\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010@R\u0016\u00101\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010@R\u0016\u0010/\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010@R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010AR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00107¨\u0006B"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "", "<init>", "()V", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;", "groupType", "", "groupingId", "withGroup", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "forEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "path", "withPath", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "url", "withUrl", "", "", "sources", "withSources", "(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "strategy", "withMergeStrategy", "LN6/g;", "queryParams", "withMediaLibraryQueryParams", "(LN6/g;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "", "withUrlQueryParams", "(Ljava/util/Map;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "range", "withPageRange", "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "", "ignoreCache", "(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "forceRefresh", "seeAll", "withSeeAll", "emitExpired", "shouldEmitExpiredResponse", "queryResults", "withQueryResults", "queryOnlyEntityMetadata", "withQueryOnlyEntityMetadata", "offlineMode", "withOfflineMode", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "build", "()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Ljava/lang/String;", "Ljava/util/Set;", "mergeStrategy", "urlQueryParams", "Ljava/util/Map;", "libraryQueryParams", "LN6/g;", Event.PAGE, "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "Z", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Builder {
        private boolean emitExpired;
        private boolean forceRefresh;
        private MediaApiRepository.GroupType groupType;
        private String groupingId;
        private boolean ignoreCache;
        private InterfaceC3919g libraryQueryParams;
        private MediaEntity mediaEntity;
        private boolean offlineMode;
        private boolean queryOnlyEntityMetadata;
        private boolean queryResults;
        private boolean seeAll;
        private String url;
        private String path = "";
        private Set<Integer> sources = C1477b.m2539m(1);
        private Set<Integer> mergeStrategy = C1477b.m2539m(0);
        private Map<String, String> urlQueryParams = C10086y.f36820a;
        private MediaApiPage page = new MediaApiPage(0, 100);

        public final MediaApiQueryCmd build() {
            return new MediaApiQueryCmd(this.mediaEntity, this.path, this.url, this.sources, this.mergeStrategy, this.urlQueryParams, this.libraryQueryParams, this.page, this.forceRefresh, this.ignoreCache, this.seeAll, this.emitExpired, this.queryResults, Boolean.valueOf(this.offlineMode), this.groupType, this.groupingId, false, C16311C.DEFAULT_BUFFER_SEGMENT_SIZE, null);
        }

        public final Builder forEntity(MediaEntity mediaEntity) {
            C19981l.m26525g(mediaEntity, "mediaEntity");
            this.mediaEntity = mediaEntity;
            this.path = "";
            this.url = mediaEntity.getUrl();
            return this;
        }

        public final Builder forceRefresh(boolean forceRefresh) {
            this.forceRefresh = forceRefresh;
            return this;
        }

        public final Builder ignoreCache(boolean ignoreCache) {
            this.ignoreCache = ignoreCache;
            return this;
        }

        public final Builder shouldEmitExpiredResponse(boolean emitExpired) {
            this.emitExpired = emitExpired;
            return this;
        }

        public final Builder withGroup(MediaApiRepository.GroupType groupType, String groupingId) {
            this.groupType = groupType;
            this.groupingId = groupingId;
            return this;
        }

        public final Builder withMediaLibraryQueryParams(InterfaceC3919g queryParams) {
            C19981l.m26525g(queryParams, "queryParams");
            this.libraryQueryParams = queryParams;
            return this;
        }

        public final Builder withMergeStrategy(Set<Integer> strategy) {
            C19981l.m26525g(strategy, "strategy");
            this.mergeStrategy = strategy;
            return this;
        }

        public final Builder withOfflineMode(boolean offlineMode) {
            this.offlineMode = offlineMode;
            return this;
        }

        public final Builder withPageRange(MediaApiPage range) {
            C19981l.m26525g(range, "range");
            this.page = range;
            return this;
        }

        public final Builder withPath(String path) {
            C19981l.m26525g(path, "path");
            this.path = path;
            this.url = null;
            return this;
        }

        public final Builder withQueryOnlyEntityMetadata(boolean queryOnlyEntityMetadata) {
            this.queryOnlyEntityMetadata = queryOnlyEntityMetadata;
            return this;
        }

        public final Builder withQueryResults(boolean queryResults) {
            this.queryResults = queryResults;
            return this;
        }

        public final Builder withSeeAll(boolean seeAll) {
            this.seeAll = seeAll;
            return this;
        }

        public final Builder withSources(Set<Integer> sources) {
            C19981l.m26525g(sources, "sources");
            if (sources.contains(1) && sources.contains(2) && this.mergeStrategy.contains(0)) {
                this.mergeStrategy = C1477b.m2539m(1);
            }
            this.sources = sources;
            return this;
        }

        public final Builder withUrl(String url) {
            C19981l.m26525g(url, "url");
            this.url = url;
            this.path = "";
            return this;
        }

        public final Builder withUrlQueryParams(Map<String, String> queryParams) {
            C19981l.m26525g(queryParams, "queryParams");
            this.urlQueryParams = queryParams;
            return this;
        }
    }

    public /* synthetic */ MediaApiQueryCmd(MediaEntity mediaEntity, String str, String str2, Set set, Set set2, Map map, InterfaceC3919g interfaceC3919g, MediaApiPage mediaApiPage, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, Boolean bool, MediaApiRepository.GroupType groupType, String str3, boolean z15, int i10, C19976g c19976g) {
        this(mediaEntity, str, str2, set, set2, map, interfaceC3919g, mediaApiPage, z10, z11, z12, z13, z14, bool, groupType, str3, (i10 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? false : z15);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MediaApiQueryCmd copy$default(MediaApiQueryCmd mediaApiQueryCmd, MediaEntity mediaEntity, String str, String str2, Set set, Set set2, Map map, InterfaceC3919g interfaceC3919g, MediaApiPage mediaApiPage, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, Boolean bool, MediaApiRepository.GroupType groupType, String str3, boolean z15, int i10, Object obj) {
        boolean z16;
        String str4;
        MediaEntity mediaEntity2 = (i10 & 1) != 0 ? mediaApiQueryCmd.mediaEntity : mediaEntity;
        String str5 = (i10 & 2) != 0 ? mediaApiQueryCmd.path : str;
        String str6 = (i10 & 4) != 0 ? mediaApiQueryCmd.url : str2;
        Set set3 = (i10 & 8) != 0 ? mediaApiQueryCmd.sources : set;
        Set set4 = (i10 & 16) != 0 ? mediaApiQueryCmd.mergeStrategy : set2;
        Map map2 = (i10 & 32) != 0 ? mediaApiQueryCmd.urlQueryParams : map;
        InterfaceC3919g interfaceC3919g2 = (i10 & 64) != 0 ? mediaApiQueryCmd.mediaLibraryQueryParams : interfaceC3919g;
        MediaApiPage mediaApiPage2 = (i10 & 128) != 0 ? mediaApiQueryCmd.page : mediaApiPage;
        boolean z17 = (i10 & 256) != 0 ? mediaApiQueryCmd.forceRefresh : z10;
        boolean z18 = (i10 & 512) != 0 ? mediaApiQueryCmd.ignoreCache : z11;
        boolean z19 = (i10 & 1024) != 0 ? mediaApiQueryCmd.seeAll : z12;
        boolean z20 = (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? mediaApiQueryCmd.shouldEmitExpired : z13;
        boolean z21 = (i10 & 4096) != 0 ? mediaApiQueryCmd.queryResults : z14;
        Boolean bool2 = (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? mediaApiQueryCmd.offlineMode : bool;
        MediaEntity mediaEntity3 = mediaEntity2;
        MediaApiRepository.GroupType groupType2 = (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? mediaApiQueryCmd.groupType : groupType;
        String str7 = (i10 & 32768) != 0 ? mediaApiQueryCmd.groupingId : str3;
        if ((i10 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            str4 = str7;
            z16 = mediaApiQueryCmd.queryOnlyEntityMetadata;
        } else {
            z16 = z15;
            str4 = str7;
        }
        return mediaApiQueryCmd.copy(mediaEntity3, str5, str6, set3, set4, map2, interfaceC3919g2, mediaApiPage2, z17, z18, z19, z20, z21, bool2, groupType2, str4, z16);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MediaEntity getMediaEntity() {
        return this.mediaEntity;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIgnoreCache() {
        return this.ignoreCache;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getSeeAll() {
        return this.seeAll;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getShouldEmitExpired() {
        return this.shouldEmitExpired;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getQueryResults() {
        return this.queryResults;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Boolean getOfflineMode() {
        return this.offlineMode;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final MediaApiRepository.GroupType getGroupType() {
        return this.groupType;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getGroupingId() {
        return this.groupingId;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getQueryOnlyEntityMetadata() {
        return this.queryOnlyEntityMetadata;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final Set<Integer> component4() {
        return this.sources;
    }

    public final Set<Integer> component5() {
        return this.mergeStrategy;
    }

    public final Map<String, String> component6() {
        return this.urlQueryParams;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final InterfaceC3919g getMediaLibraryQueryParams() {
        return this.mediaLibraryQueryParams;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final MediaApiPage getPage() {
        return this.page;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getForceRefresh() {
        return this.forceRefresh;
    }

    public final MediaApiQueryCmd copy(MediaEntity mediaEntity, String path, String url, Set<Integer> sources, Set<Integer> mergeStrategy, Map<String, String> urlQueryParams, InterfaceC3919g mediaLibraryQueryParams, MediaApiPage page, boolean forceRefresh, boolean ignoreCache, boolean seeAll, boolean shouldEmitExpired, boolean queryResults, Boolean offlineMode, MediaApiRepository.GroupType groupType, String groupingId, boolean queryOnlyEntityMetadata) {
        C19981l.m26525g(path, "path");
        C19981l.m26525g(sources, "sources");
        C19981l.m26525g(mergeStrategy, "mergeStrategy");
        C19981l.m26525g(urlQueryParams, "urlQueryParams");
        return new MediaApiQueryCmd(mediaEntity, path, url, sources, mergeStrategy, urlQueryParams, mediaLibraryQueryParams, page, forceRefresh, ignoreCache, seeAll, shouldEmitExpired, queryResults, offlineMode, groupType, groupingId, queryOnlyEntityMetadata);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaApiQueryCmd)) {
            return false;
        }
        MediaApiQueryCmd mediaApiQueryCmd = (MediaApiQueryCmd) other;
        return C19981l.m26521c(this.mediaEntity, mediaApiQueryCmd.mediaEntity) && C19981l.m26521c(this.path, mediaApiQueryCmd.path) && C19981l.m26521c(this.url, mediaApiQueryCmd.url) && C19981l.m26521c(this.sources, mediaApiQueryCmd.sources) && C19981l.m26521c(this.mergeStrategy, mediaApiQueryCmd.mergeStrategy) && C19981l.m26521c(this.urlQueryParams, mediaApiQueryCmd.urlQueryParams) && C19981l.m26521c(this.mediaLibraryQueryParams, mediaApiQueryCmd.mediaLibraryQueryParams) && C19981l.m26521c(this.page, mediaApiQueryCmd.page) && this.forceRefresh == mediaApiQueryCmd.forceRefresh && this.ignoreCache == mediaApiQueryCmd.ignoreCache && this.seeAll == mediaApiQueryCmd.seeAll && this.shouldEmitExpired == mediaApiQueryCmd.shouldEmitExpired && this.queryResults == mediaApiQueryCmd.queryResults && C19981l.m26521c(this.offlineMode, mediaApiQueryCmd.offlineMode) && this.groupType == mediaApiQueryCmd.groupType && C19981l.m26521c(this.groupingId, mediaApiQueryCmd.groupingId) && this.queryOnlyEntityMetadata == mediaApiQueryCmd.queryOnlyEntityMetadata;
    }

    public final boolean getForceRefresh() {
        return this.forceRefresh;
    }

    public final MediaApiRepository.GroupType getGroupType() {
        return this.groupType;
    }

    public final String getGroupingId() {
        return this.groupingId;
    }

    public final boolean getIgnoreCache() {
        return this.ignoreCache;
    }

    public final MediaEntity getMediaEntity() {
        return this.mediaEntity;
    }

    public final InterfaceC3919g getMediaLibraryQueryParams() {
        return this.mediaLibraryQueryParams;
    }

    public final Set<Integer> getMergeStrategy() {
        return this.mergeStrategy;
    }

    public final Boolean getOfflineMode() {
        return this.offlineMode;
    }

    public final MediaApiPage getPage() {
        return this.page;
    }

    public final String getPath() {
        return this.path;
    }

    public final boolean getQueryOnlyEntityMetadata() {
        return this.queryOnlyEntityMetadata;
    }

    public final boolean getQueryResults() {
        return this.queryResults;
    }

    public final boolean getSeeAll() {
        return this.seeAll;
    }

    public final boolean getShouldEmitExpired() {
        return this.shouldEmitExpired;
    }

    public final Set<Integer> getSources() {
        return this.sources;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Map<String, String> getUrlQueryParams() {
        return this.urlQueryParams;
    }

    public int hashCode() {
        MediaEntity mediaEntity = this.mediaEntity;
        int iM3853a = C2448C.m3853a((mediaEntity == null ? 0 : mediaEntity.hashCode()) * 31, 31, this.path);
        String str = this.url;
        int iHashCode = (this.urlQueryParams.hashCode() + ((this.mergeStrategy.hashCode() + ((this.sources.hashCode() + ((iM3853a + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31;
        InterfaceC3919g interfaceC3919g = this.mediaLibraryQueryParams;
        int iHashCode2 = (iHashCode + (interfaceC3919g == null ? 0 : interfaceC3919g.hashCode())) * 31;
        MediaApiPage mediaApiPage = this.page;
        int iM2296b = C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(C1364j.m2296b((iHashCode2 + (mediaApiPage == null ? 0 : mediaApiPage.hashCode())) * 31, 31, this.forceRefresh), 31, this.ignoreCache), 31, this.seeAll), 31, this.shouldEmitExpired), 31, this.queryResults);
        Boolean bool = this.offlineMode;
        int iHashCode3 = (iM2296b + (bool == null ? 0 : bool.hashCode())) * 31;
        MediaApiRepository.GroupType groupType = this.groupType;
        int iHashCode4 = (iHashCode3 + (groupType == null ? 0 : groupType.hashCode())) * 31;
        String str2 = this.groupingId;
        return Boolean.hashCode(this.queryOnlyEntityMetadata) + ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final boolean isCustomPath() {
        return this.mediaEntity == null && this.path != null;
    }

    public final void setForceRefresh(boolean z10) {
        this.forceRefresh = z10;
    }

    public final void setIgnoreCache(boolean z10) {
        this.ignoreCache = z10;
    }

    public final void setSources(Set<Integer> set) {
        C19981l.m26525g(set, "<set-?>");
        this.sources = set;
    }

    public String toString() {
        MediaEntity mediaEntity = this.mediaEntity;
        String str = this.path;
        String str2 = this.url;
        Set<Integer> set = this.sources;
        Set<Integer> set2 = this.mergeStrategy;
        Map<String, String> map = this.urlQueryParams;
        InterfaceC3919g interfaceC3919g = this.mediaLibraryQueryParams;
        MediaApiPage mediaApiPage = this.page;
        boolean z10 = this.forceRefresh;
        boolean z11 = this.ignoreCache;
        boolean z12 = this.seeAll;
        boolean z13 = this.shouldEmitExpired;
        boolean z14 = this.queryResults;
        Boolean bool = this.offlineMode;
        MediaApiRepository.GroupType groupType = this.groupType;
        String str3 = this.groupingId;
        boolean z15 = this.queryOnlyEntityMetadata;
        StringBuilder sb2 = new StringBuilder("MediaApiQueryCmd(mediaEntity=");
        sb2.append(mediaEntity);
        sb2.append(", path=");
        sb2.append(str);
        sb2.append(", url=");
        sb2.append(str2);
        sb2.append(", sources=");
        sb2.append(set);
        sb2.append(", mergeStrategy=");
        sb2.append(set2);
        sb2.append(", urlQueryParams=");
        sb2.append(map);
        sb2.append(", mediaLibraryQueryParams=");
        sb2.append(interfaceC3919g);
        sb2.append(", page=");
        sb2.append(mediaApiPage);
        sb2.append(", forceRefresh=");
        sb2.append(z10);
        sb2.append(", ignoreCache=");
        sb2.append(z11);
        sb2.append(", seeAll=");
        sb2.append(z12);
        sb2.append(", shouldEmitExpired=");
        sb2.append(z13);
        sb2.append(", queryResults=");
        sb2.append(z14);
        sb2.append(", offlineMode=");
        sb2.append(bool);
        sb2.append(", groupType=");
        sb2.append(groupType);
        sb2.append(", groupingId=");
        sb2.append(str3);
        sb2.append(", queryOnlyEntityMetadata=");
        return C2501h.m3991b(sb2, z15, ")");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaApiQueryCmd(MediaEntity mediaEntity, String path, String str, Set<Integer> sources, Set<Integer> mergeStrategy, Map<String, String> urlQueryParams, InterfaceC3919g interfaceC3919g, MediaApiPage mediaApiPage, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, Boolean bool, MediaApiRepository.GroupType groupType, String str2, boolean z15) {
        super(MediaApiCmd.CmdType.QUERY);
        C19981l.m26525g(path, "path");
        C19981l.m26525g(sources, "sources");
        C19981l.m26525g(mergeStrategy, "mergeStrategy");
        C19981l.m26525g(urlQueryParams, "urlQueryParams");
        this.mediaEntity = mediaEntity;
        this.path = path;
        this.url = str;
        this.sources = sources;
        this.mergeStrategy = mergeStrategy;
        this.urlQueryParams = urlQueryParams;
        this.mediaLibraryQueryParams = interfaceC3919g;
        this.page = mediaApiPage;
        this.forceRefresh = z10;
        this.ignoreCache = z11;
        this.seeAll = z12;
        this.shouldEmitExpired = z13;
        this.queryResults = z14;
        this.offlineMode = bool;
        this.groupType = groupType;
        this.groupingId = str2;
        this.queryOnlyEntityMetadata = z15;
    }
}
