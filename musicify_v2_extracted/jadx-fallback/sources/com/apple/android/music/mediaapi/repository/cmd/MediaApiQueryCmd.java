package com.apple.android.music.mediaapi.repository.cmd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u0000\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001:\u0001aB·\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0011\u0012\u0006\u0010\u0016\u001a\u00020\u0011\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b'\u0010&J\u001c\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000bHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b.\u0010\u001fJ\u0010\u0010/\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b/\u0010\u001fJ\u0010\u00100\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b0\u0010\u001fJ\u0010\u00101\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b1\u0010\u001fJ\u0010\u00102\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b2\u0010\u001fJ\u0012\u00103\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b7\u0010#J\u0010\u00108\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b8\u0010\u001fJà\u0001\u00109\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00112\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u0011HÆ\u0001¢\u0006\u0004\b9\u0010:J\u0010\u0010;\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b;\u0010#J\u0010\u0010<\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b<\u0010=J\u001a\u0010@\u001a\u00020\u00112\b\u0010?\u001a\u0004\u0018\u00010>HÖ\u0003¢\u0006\u0004\b@\u0010AR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010B\u001a\u0004\bC\u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010D\u001a\u0004\bE\u0010#R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010D\u001a\u0004\bF\u0010#R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010G\u001a\u0004\bH\u0010&\"\u0004\bI\u0010JR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010G\u001a\u0004\bK\u0010&R#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010L\u001a\u0004\bM\u0010)R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010N\u001a\u0004\bO\u0010+R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010P\u001a\u0004\bQ\u0010-R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010R\u001a\u0004\bS\u0010\u001f\"\u0004\bT\u0010UR\"\u0010\u0013\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010R\u001a\u0004\bV\u0010\u001f\"\u0004\bW\u0010UR\u0017\u0010\u0014\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0014\u0010R\u001a\u0004\bX\u0010\u001fR\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0015\u0010R\u001a\u0004\bY\u0010\u001fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0016\u0010R\u001a\u0004\bZ\u0010\u001fR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0017\u0010[\u001a\u0004\b\\\u00104R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010]\u001a\u0004\b^\u00106R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010D\u001a\u0004\b_\u0010#R\u0017\u0010\u001b\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u001b\u0010R\u001a\u0004\b`\u0010\u001f¨\u0006b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "", "path", "url", "", "", "sources", "mergeStrategy", "", "urlQueryParams", "LN6/g;", "mediaLibraryQueryParams", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "page", "", "forceRefresh", "ignoreCache", "seeAll", "shouldEmitExpired", "queryResults", "offlineMode", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;", "groupType", "groupingId", "queryOnlyEntityMetadata", "<init>", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Map;LN6/g;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;ZZZZZLjava/lang/Boolean;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;Ljava/lang/String;Z)V", "isCustomPath", "()Z", "component1", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Ljava/util/Set;", "component5", "component6", "()Ljava/util/Map;", "component7", "()LN6/g;", "component8", "()Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "component9", "component10", "component11", "component12", "component13", "component14", "()Ljava/lang/Boolean;", "component15", "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;", "component16", "component17", "copy", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Map;LN6/g;Lcom/apple/android/music/mediaapi/repository/MediaApiPage;ZZZZZLjava/lang/Boolean;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;Ljava/lang/String;Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getMediaEntity", "Ljava/lang/String;", "getPath", "getUrl", "Ljava/util/Set;", "getSources", "setSources", "(Ljava/util/Set;)V", "getMergeStrategy", "Ljava/util/Map;", "getUrlQueryParams", "LN6/g;", "getMediaLibraryQueryParams", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "getPage", "Z", "getForceRefresh", "setForceRefresh", "(Z)V", "getIgnoreCache", "setIgnoreCache", "getSeeAll", "getShouldEmitExpired", "getQueryResults", "Ljava/lang/Boolean;", "getOfflineMode", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;", "getGroupType", "getGroupingId", "getQueryOnlyEntityMetadata", "Builder", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaApiQueryCmd extends com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd {
    private boolean forceRefresh;
    private final com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType groupType;
    private final java.lang.String groupingId;
    private boolean ignoreCache;
    private final com.apple.android.music.mediaapi.models.MediaEntity mediaEntity;
    private final N6.g mediaLibraryQueryParams;
    private final java.util.Set<java.lang.Integer> mergeStrategy;
    private final java.lang.Boolean offlineMode;
    private final com.apple.android.music.mediaapi.repository.MediaApiPage page;
    private final java.lang.String path;
    private final boolean queryOnlyEntityMetadata;
    private final boolean queryResults;
    private final boolean seeAll;
    private final boolean shouldEmitExpired;
    private java.util.Set<java.lang.Integer> sources;
    private final java.lang.String url;
    private final java.util.Map<java.lang.String, java.lang.String> urlQueryParams;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0010J\u001b\u0010\u0016\u001a\u00020\u00002\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\u00020\u00002\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0019\u0010\u0017J\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00002\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001e¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\u00002\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010(\u001a\u00020%¢\u0006\u0004\b(\u0010'J\u0015\u0010*\u001a\u00020\u00002\u0006\u0010)\u001a\u00020%¢\u0006\u0004\b*\u0010'J\u0015\u0010,\u001a\u00020\u00002\u0006\u0010+\u001a\u00020%¢\u0006\u0004\b,\u0010'J\u0015\u0010.\u001a\u00020\u00002\u0006\u0010-\u001a\u00020%¢\u0006\u0004\b.\u0010'J\u0015\u00100\u001a\u00020\u00002\u0006\u0010/\u001a\u00020%¢\u0006\u0004\b0\u0010'J\u0015\u00102\u001a\u00020\u00002\u0006\u00101\u001a\u00020%¢\u0006\u0004\b2\u0010'J\r\u00104\u001a\u000203¢\u0006\u0004\b4\u00105R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u00106R\u0016\u0010\u000e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00107R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00107R\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00108R\u001c\u00109\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00108R\"\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010>\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010@R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010@R\u0016\u0010)\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010@R\u0016\u0010+\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010@R\u0016\u0010-\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010@R\u0016\u00101\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010@R\u0016\u0010/\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010@R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010AR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u00107¨\u0006B"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "", "<init>", "()V", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;", "groupType", "", "groupingId", "withGroup", "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "forEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "path", "withPath", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "url", "withUrl", "", "", "sources", "withSources", "(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "strategy", "withMergeStrategy", "LN6/g;", "queryParams", "withMediaLibraryQueryParams", "(LN6/g;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "", "withUrlQueryParams", "(Ljava/util/Map;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "range", "withPageRange", "(Lcom/apple/android/music/mediaapi/repository/MediaApiPage;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "", "ignoreCache", "(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "forceRefresh", "seeAll", "withSeeAll", "emitExpired", "shouldEmitExpiredResponse", "queryResults", "withQueryResults", "queryOnlyEntityMetadata", "withQueryOnlyEntityMetadata", "offlineMode", "withOfflineMode", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "build", "()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Ljava/lang/String;", "Ljava/util/Set;", "mergeStrategy", "urlQueryParams", "Ljava/util/Map;", "libraryQueryParams", "LN6/g;", "page", "Lcom/apple/android/music/mediaapi/repository/MediaApiPage;", "Z", "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$GroupType;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {
        private boolean emitExpired;
        private boolean forceRefresh;
        private com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType groupType;
        private java.lang.String groupingId;
        private boolean ignoreCache;
        private N6.g libraryQueryParams;
        private com.apple.android.music.mediaapi.models.MediaEntity mediaEntity;
        private java.util.Set<java.lang.Integer> mergeStrategy;
        private boolean offlineMode;
        private com.apple.android.music.mediaapi.repository.MediaApiPage page;
        private java.lang.String path;
        private boolean queryOnlyEntityMetadata;
        private boolean queryResults;
        private boolean seeAll;
        private java.util.Set<java.lang.Integer> sources;
        private java.lang.String url;
        private java.util.Map<java.lang.String, java.lang.String> urlQueryParams;

        public Builder() {
                r3 = this;
                r3.<init>()
                java.lang.String r0 = ""
                r3.path = r0
                r0 = 1
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                java.util.Set r0 = G.b.m(r0)
                r3.sources = r0
                r0 = 0
                java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                java.util.Set r1 = G.b.m(r1)
                r3.mergeStrategy = r1
                bi.y r1 = p042bi.y.f36259a
                r3.urlQueryParams = r1
                com.apple.android.music.mediaapi.repository.MediaApiPage r1 = new com.apple.android.music.mediaapi.repository.MediaApiPage
                r2 = 100
                r1.<init>(r0, r2)
                r3.page = r1
                return
        }

        public final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd build() {
                r21 = this;
                r0 = r21
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd
                r2 = r1
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r0.mediaEntity
                r3 = r2
                java.lang.String r2 = r0.path
                r4 = r3
                java.lang.String r3 = r0.url
                r5 = r4
                java.util.Set<java.lang.Integer> r4 = r0.sources
                r6 = r5
                java.util.Set<java.lang.Integer> r5 = r0.mergeStrategy
                r7 = r6
                java.util.Map<java.lang.String, java.lang.String> r6 = r0.urlQueryParams
                r8 = r7
                N6.g r7 = r0.libraryQueryParams
                r9 = r8
                com.apple.android.music.mediaapi.repository.MediaApiPage r8 = r0.page
                r10 = r9
                boolean r9 = r0.forceRefresh
                r11 = r10
                boolean r10 = r0.ignoreCache
                r12 = r11
                boolean r11 = r0.seeAll
                r13 = r12
                boolean r12 = r0.emitExpired
                r14 = r13
                boolean r13 = r0.queryResults
                boolean r15 = r0.offlineMode
                java.lang.Boolean r15 = java.lang.Boolean.valueOf(r15)
                r16 = r14
                r14 = r15
                com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r15 = r0.groupType
                java.lang.String r0 = r0.groupingId
                r18 = 65536(0x10000, float:9.1835E-41)
                r19 = 0
                r17 = 0
                r20 = r16
                r16 = r0
                r0 = r20
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
                return r0
        }

        public final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder forEntity(com.apple.android.music.mediaapi.models.MediaEntity r2) {
                r1 = this;
                java.lang.String r0 = "mediaEntity"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.mediaEntity = r2
                java.lang.String r0 = ""
                r1.path = r0
                java.lang.String r2 = r2.getUrl()
                r1.url = r2
                return r1
        }

        public final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder forceRefresh(boolean r1) {
                r0 = this;
                r0.forceRefresh = r1
                return r0
        }

        public final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder ignoreCache(boolean r1) {
                r0 = this;
                r0.ignoreCache = r1
                return r0
        }

        public final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder shouldEmitExpiredResponse(boolean r1) {
                r0 = this;
                r0.emitExpired = r1
                return r0
        }

        public final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder withGroup(com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType r1, java.lang.String r2) {
                r0 = this;
                r0.groupType = r1
                r0.groupingId = r2
                return r0
        }

        public final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder withMediaLibraryQueryParams(N6.g r2) {
                r1 = this;
                java.lang.String r0 = "queryParams"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.libraryQueryParams = r2
                return r1
        }

        public final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder withMergeStrategy(java.util.Set<java.lang.Integer> r2) {
                r1 = this;
                java.lang.String r0 = "strategy"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.mergeStrategy = r2
                return r1
        }

        public final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder withOfflineMode(boolean r1) {
                r0 = this;
                r0.offlineMode = r1
                return r0
        }

        public final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder withPageRange(com.apple.android.music.mediaapi.repository.MediaApiPage r2) {
                r1 = this;
                java.lang.String r0 = "range"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.page = r2
                return r1
        }

        public final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder withPath(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "path"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.path = r2
                r2 = 0
                r1.url = r2
                return r1
        }

        public final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder withQueryOnlyEntityMetadata(boolean r1) {
                r0 = this;
                r0.queryOnlyEntityMetadata = r1
                return r0
        }

        public final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder withQueryResults(boolean r1) {
                r0 = this;
                r0.queryResults = r1
                return r0
        }

        public final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder withSeeAll(boolean r1) {
                r0 = this;
                r0.seeAll = r1
                return r0
        }

        public final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder withSources(java.util.Set<java.lang.Integer> r4) {
                r3 = this;
                java.lang.String r0 = "sources"
                kotlin.jvm.internal.l.g(r4, r0)
                r0 = 1
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                boolean r1 = r4.contains(r0)
                if (r1 == 0) goto L2e
                r1 = 2
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                boolean r1 = r4.contains(r1)
                if (r1 == 0) goto L2e
                java.util.Set<java.lang.Integer> r1 = r3.mergeStrategy
                r2 = 0
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                boolean r1 = r1.contains(r2)
                if (r1 == 0) goto L2e
                java.util.Set r0 = G.b.m(r0)
                r3.mergeStrategy = r0
            L2e:
                r3.sources = r4
                return r3
        }

        public final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder withUrl(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.url = r2
                java.lang.String r2 = ""
                r1.path = r2
                return r1
        }

        public final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder withUrlQueryParams(java.util.Map<java.lang.String, java.lang.String> r2) {
                r1 = this;
                java.lang.String r0 = "queryParams"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.urlQueryParams = r2
                return r1
        }
    }

    public MediaApiQueryCmd(com.apple.android.music.mediaapi.models.MediaEntity r2, java.lang.String r3, java.lang.String r4, java.util.Set<java.lang.Integer> r5, java.util.Set<java.lang.Integer> r6, java.util.Map<java.lang.String, java.lang.String> r7, N6.g r8, com.apple.android.music.mediaapi.repository.MediaApiPage r9, boolean r10, boolean r11, boolean r12, boolean r13, boolean r14, java.lang.Boolean r15, com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType r16, java.lang.String r17, boolean r18) {
            r1 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "sources"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "mergeStrategy"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "urlQueryParams"
            kotlin.jvm.internal.l.g(r7, r0)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd$CmdType r0 = com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType.QUERY
            r1.<init>(r0)
            r1.mediaEntity = r2
            r1.path = r3
            r1.url = r4
            r1.sources = r5
            r1.mergeStrategy = r6
            r1.urlQueryParams = r7
            r1.mediaLibraryQueryParams = r8
            r1.page = r9
            r1.forceRefresh = r10
            r1.ignoreCache = r11
            r1.seeAll = r12
            r1.shouldEmitExpired = r13
            r1.queryResults = r14
            r1.offlineMode = r15
            r2 = r16
            r1.groupType = r2
            r2 = r17
            r1.groupingId = r2
            r2 = r18
            r1.queryOnlyEntityMetadata = r2
            return
    }

    public /* synthetic */ MediaApiQueryCmd(com.apple.android.music.mediaapi.models.MediaEntity r20, java.lang.String r21, java.lang.String r22, java.util.Set r23, java.util.Set r24, java.util.Map r25, N6.g r26, com.apple.android.music.mediaapi.repository.MediaApiPage r27, boolean r28, boolean r29, boolean r30, boolean r31, boolean r32, java.lang.Boolean r33, com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType r34, java.lang.String r35, boolean r36, int r37, kotlin.jvm.internal.C5263g r38) {
            r19 = this;
            r0 = 65536(0x10000, float:9.1835E-41)
            r0 = r37 & r0
            if (r0 == 0) goto L2c
            r0 = 0
            r18 = r0
        L9:
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r26
            r9 = r27
            r10 = r28
            r11 = r29
            r12 = r30
            r13 = r31
            r14 = r32
            r15 = r33
            r16 = r34
            r17 = r35
            goto L2f
        L2c:
            r18 = r36
            goto L9
        L2f:
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return
    }

    public static /* synthetic */ com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd copy$default(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r17, com.apple.android.music.mediaapi.models.MediaEntity r18, java.lang.String r19, java.lang.String r20, java.util.Set r21, java.util.Set r22, java.util.Map r23, N6.g r24, com.apple.android.music.mediaapi.repository.MediaApiPage r25, boolean r26, boolean r27, boolean r28, boolean r29, boolean r30, java.lang.Boolean r31, com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType r32, java.lang.String r33, boolean r34, int r35, java.lang.Object r36) {
            r0 = r17
            r1 = r35
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r0.mediaEntity
            goto Ld
        Lb:
            r2 = r18
        Ld:
            r3 = r1 & 2
            if (r3 == 0) goto L14
            java.lang.String r3 = r0.path
            goto L16
        L14:
            r3 = r19
        L16:
            r4 = r1 & 4
            if (r4 == 0) goto L1d
            java.lang.String r4 = r0.url
            goto L1f
        L1d:
            r4 = r20
        L1f:
            r5 = r1 & 8
            if (r5 == 0) goto L26
            java.util.Set<java.lang.Integer> r5 = r0.sources
            goto L28
        L26:
            r5 = r21
        L28:
            r6 = r1 & 16
            if (r6 == 0) goto L2f
            java.util.Set<java.lang.Integer> r6 = r0.mergeStrategy
            goto L31
        L2f:
            r6 = r22
        L31:
            r7 = r1 & 32
            if (r7 == 0) goto L38
            java.util.Map<java.lang.String, java.lang.String> r7 = r0.urlQueryParams
            goto L3a
        L38:
            r7 = r23
        L3a:
            r8 = r1 & 64
            if (r8 == 0) goto L41
            N6.g r8 = r0.mediaLibraryQueryParams
            goto L43
        L41:
            r8 = r24
        L43:
            r9 = r1 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L4a
            com.apple.android.music.mediaapi.repository.MediaApiPage r9 = r0.page
            goto L4c
        L4a:
            r9 = r25
        L4c:
            r10 = r1 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L53
            boolean r10 = r0.forceRefresh
            goto L55
        L53:
            r10 = r26
        L55:
            r11 = r1 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L5c
            boolean r11 = r0.ignoreCache
            goto L5e
        L5c:
            r11 = r27
        L5e:
            r12 = r1 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L65
            boolean r12 = r0.seeAll
            goto L67
        L65:
            r12 = r28
        L67:
            r13 = r1 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L6e
            boolean r13 = r0.shouldEmitExpired
            goto L70
        L6e:
            r13 = r29
        L70:
            r14 = r1 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L77
            boolean r14 = r0.queryResults
            goto L79
        L77:
            r14 = r30
        L79:
            r15 = r1 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L80
            java.lang.Boolean r15 = r0.offlineMode
            goto L82
        L80:
            r15 = r31
        L82:
            r18 = r2
            r2 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L8b
            com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r2 = r0.groupType
            goto L8d
        L8b:
            r2 = r32
        L8d:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r1 & r16
            if (r16 == 0) goto L97
            java.lang.String r1 = r0.groupingId
            goto L99
        L97:
            r1 = r33
        L99:
            r16 = 65536(0x10000, float:9.1835E-41)
            r16 = r35 & r16
            if (r16 == 0) goto Lc8
            r19 = r1
            boolean r1 = r0.queryOnlyEntityMetadata
            r34 = r19
            r35 = r1
            r33 = r2
            r20 = r3
            r21 = r4
            r22 = r5
            r23 = r6
            r24 = r7
            r25 = r8
            r26 = r9
            r27 = r10
            r28 = r11
            r29 = r12
            r30 = r13
            r31 = r14
            r32 = r15
            r19 = r18
            r18 = r0
            goto Lec
        Lc8:
            r35 = r34
            r34 = r1
            r19 = r18
            r18 = r0
            r33 = r2
            r20 = r3
            r21 = r4
            r22 = r5
            r23 = r6
            r24 = r7
            r25 = r8
            r26 = r9
            r27 = r10
            r28 = r11
            r29 = r12
            r30 = r13
            r31 = r14
            r32 = r15
        Lec:
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r0 = r18.copy(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity component1() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.mediaEntity
            return r0
    }

    public final boolean component10() {
            r0 = this;
            boolean r0 = r0.ignoreCache
            return r0
    }

    public final boolean component11() {
            r0 = this;
            boolean r0 = r0.seeAll
            return r0
    }

    public final boolean component12() {
            r0 = this;
            boolean r0 = r0.shouldEmitExpired
            return r0
    }

    public final boolean component13() {
            r0 = this;
            boolean r0 = r0.queryResults
            return r0
    }

    public final java.lang.Boolean component14() {
            r0 = this;
            java.lang.Boolean r0 = r0.offlineMode
            return r0
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType component15() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r0 = r0.groupType
            return r0
    }

    public final java.lang.String component16() {
            r0 = this;
            java.lang.String r0 = r0.groupingId
            return r0
    }

    public final boolean component17() {
            r0 = this;
            boolean r0 = r0.queryOnlyEntityMetadata
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.path
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final java.util.Set<java.lang.Integer> component4() {
            r0 = this;
            java.util.Set<java.lang.Integer> r0 = r0.sources
            return r0
    }

    public final java.util.Set<java.lang.Integer> component5() {
            r0 = this;
            java.util.Set<java.lang.Integer> r0 = r0.mergeStrategy
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.String> component6() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.urlQueryParams
            return r0
    }

    public final N6.g component7() {
            r0 = this;
            N6.g r0 = r0.mediaLibraryQueryParams
            return r0
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiPage component8() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiPage r0 = r0.page
            return r0
    }

    public final boolean component9() {
            r0 = this;
            boolean r0 = r0.forceRefresh
            return r0
    }

    public final com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd copy(com.apple.android.music.mediaapi.models.MediaEntity r20, java.lang.String r21, java.lang.String r22, java.util.Set<java.lang.Integer> r23, java.util.Set<java.lang.Integer> r24, java.util.Map<java.lang.String, java.lang.String> r25, N6.g r26, com.apple.android.music.mediaapi.repository.MediaApiPage r27, boolean r28, boolean r29, boolean r30, boolean r31, boolean r32, java.lang.Boolean r33, com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType r34, java.lang.String r35, boolean r36) {
            r19 = this;
            java.lang.String r0 = "path"
            r3 = r21
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "sources"
            r5 = r23
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "mergeStrategy"
            r6 = r24
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "urlQueryParams"
            r7 = r25
            kotlin.jvm.internal.l.g(r7, r0)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd
            r2 = r20
            r4 = r22
            r8 = r26
            r9 = r27
            r10 = r28
            r11 = r29
            r12 = r30
            r13 = r31
            r14 = r32
            r15 = r33
            r16 = r34
            r17 = r35
            r18 = r36
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return r1
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r5 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd) r5
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r4.mediaEntity
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r5.mediaEntity
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.path
            java.lang.String r3 = r5.path
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.url
            java.lang.String r3 = r5.url
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.util.Set<java.lang.Integer> r1 = r4.sources
            java.util.Set<java.lang.Integer> r3 = r5.sources
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.util.Set<java.lang.Integer> r1 = r4.mergeStrategy
            java.util.Set<java.lang.Integer> r3 = r5.mergeStrategy
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.util.Map<java.lang.String, java.lang.String> r1 = r4.urlQueryParams
            java.util.Map<java.lang.String, java.lang.String> r3 = r5.urlQueryParams
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            N6.g r1 = r4.mediaLibraryQueryParams
            N6.g r3 = r5.mediaLibraryQueryParams
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            com.apple.android.music.mediaapi.repository.MediaApiPage r1 = r4.page
            com.apple.android.music.mediaapi.repository.MediaApiPage r3 = r5.page
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            boolean r1 = r4.forceRefresh
            boolean r3 = r5.forceRefresh
            if (r1 == r3) goto L6b
            return r2
        L6b:
            boolean r1 = r4.ignoreCache
            boolean r3 = r5.ignoreCache
            if (r1 == r3) goto L72
            return r2
        L72:
            boolean r1 = r4.seeAll
            boolean r3 = r5.seeAll
            if (r1 == r3) goto L79
            return r2
        L79:
            boolean r1 = r4.shouldEmitExpired
            boolean r3 = r5.shouldEmitExpired
            if (r1 == r3) goto L80
            return r2
        L80:
            boolean r1 = r4.queryResults
            boolean r3 = r5.queryResults
            if (r1 == r3) goto L87
            return r2
        L87:
            java.lang.Boolean r1 = r4.offlineMode
            java.lang.Boolean r3 = r5.offlineMode
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L92
            return r2
        L92:
            com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r1 = r4.groupType
            com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r3 = r5.groupType
            if (r1 == r3) goto L99
            return r2
        L99:
            java.lang.String r1 = r4.groupingId
            java.lang.String r3 = r5.groupingId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto La4
            return r2
        La4:
            boolean r4 = r4.queryOnlyEntityMetadata
            boolean r5 = r5.queryOnlyEntityMetadata
            if (r4 == r5) goto Lab
            return r2
        Lab:
            return r0
    }

    public final boolean getForceRefresh() {
            r0 = this;
            boolean r0 = r0.forceRefresh
            return r0
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiRepository.GroupType getGroupType() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r0 = r0.groupType
            return r0
    }

    public final java.lang.String getGroupingId() {
            r0 = this;
            java.lang.String r0 = r0.groupingId
            return r0
    }

    public final boolean getIgnoreCache() {
            r0 = this;
            boolean r0 = r0.ignoreCache
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getMediaEntity() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.mediaEntity
            return r0
    }

    public final N6.g getMediaLibraryQueryParams() {
            r0 = this;
            N6.g r0 = r0.mediaLibraryQueryParams
            return r0
    }

    public final java.util.Set<java.lang.Integer> getMergeStrategy() {
            r0 = this;
            java.util.Set<java.lang.Integer> r0 = r0.mergeStrategy
            return r0
    }

    public final java.lang.Boolean getOfflineMode() {
            r0 = this;
            java.lang.Boolean r0 = r0.offlineMode
            return r0
    }

    public final com.apple.android.music.mediaapi.repository.MediaApiPage getPage() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiPage r0 = r0.page
            return r0
    }

    public final java.lang.String getPath() {
            r0 = this;
            java.lang.String r0 = r0.path
            return r0
    }

    public final boolean getQueryOnlyEntityMetadata() {
            r0 = this;
            boolean r0 = r0.queryOnlyEntityMetadata
            return r0
    }

    public final boolean getQueryResults() {
            r0 = this;
            boolean r0 = r0.queryResults
            return r0
    }

    public final boolean getSeeAll() {
            r0 = this;
            boolean r0 = r0.seeAll
            return r0
    }

    public final boolean getShouldEmitExpired() {
            r0 = this;
            boolean r0 = r0.shouldEmitExpired
            return r0
    }

    public final java.util.Set<java.lang.Integer> getSources() {
            r0 = this;
            java.util.Set<java.lang.Integer> r0 = r0.sources
            return r0
    }

    public final java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final java.util.Map<java.lang.String, java.lang.String> getUrlQueryParams() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.urlQueryParams
            return r0
    }

    public int hashCode() {
            r4 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r4.mediaEntity
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            r2 = 31
            int r0 = r0 * r2
            java.lang.String r3 = r4.path
            int r0 = J3.C.a(r0, r2, r3)
            java.lang.String r3 = r4.url
            if (r3 != 0) goto L1a
            r3 = r1
            goto L1e
        L1a:
            int r3 = r3.hashCode()
        L1e:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.util.Set<java.lang.Integer> r3 = r4.sources
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            int r3 = r3 * r2
            java.util.Set<java.lang.Integer> r0 = r4.mergeStrategy
            int r0 = r0.hashCode()
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.util.Map<java.lang.String, java.lang.String> r3 = r4.urlQueryParams
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            int r3 = r3 * r2
            N6.g r0 = r4.mediaLibraryQueryParams
            if (r0 != 0) goto L3e
            r0 = r1
            goto L42
        L3e:
            int r0 = r0.hashCode()
        L42:
            int r3 = r3 + r0
            int r3 = r3 * r2
            com.apple.android.music.mediaapi.repository.MediaApiPage r0 = r4.page
            if (r0 != 0) goto L4a
            r0 = r1
            goto L4e
        L4a:
            int r0 = r0.hashCode()
        L4e:
            int r3 = r3 + r0
            int r3 = r3 * r2
            boolean r0 = r4.forceRefresh
            int r0 = F9.j.b(r3, r2, r0)
            boolean r3 = r4.ignoreCache
            int r0 = F9.j.b(r0, r2, r3)
            boolean r3 = r4.seeAll
            int r0 = F9.j.b(r0, r2, r3)
            boolean r3 = r4.shouldEmitExpired
            int r0 = F9.j.b(r0, r2, r3)
            boolean r3 = r4.queryResults
            int r0 = F9.j.b(r0, r2, r3)
            java.lang.Boolean r3 = r4.offlineMode
            if (r3 != 0) goto L74
            r3 = r1
            goto L78
        L74:
            int r3 = r3.hashCode()
        L78:
            int r0 = r0 + r3
            int r0 = r0 * r2
            com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r3 = r4.groupType
            if (r3 != 0) goto L80
            r3 = r1
            goto L84
        L80:
            int r3 = r3.hashCode()
        L84:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r4.groupingId
            if (r3 != 0) goto L8b
            goto L8f
        L8b:
            int r1 = r3.hashCode()
        L8f:
            int r0 = r0 + r1
            int r0 = r0 * r2
            boolean r4 = r4.queryOnlyEntityMetadata
            int r4 = java.lang.Boolean.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }

    public final boolean isCustomPath() {
            r1 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.mediaEntity
            if (r0 != 0) goto La
            java.lang.String r1 = r1.path
            if (r1 == 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    public final void setForceRefresh(boolean r1) {
            r0 = this;
            r0.forceRefresh = r1
            return
    }

    public final void setIgnoreCache(boolean r1) {
            r0 = this;
            r0.ignoreCache = r1
            return
    }

    public final void setSources(java.util.Set<java.lang.Integer> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.sources = r2
            return
    }

    public java.lang.String toString() {
            r18 = this;
            r0 = r18
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r0.mediaEntity
            java.lang.String r2 = r0.path
            java.lang.String r3 = r0.url
            java.util.Set<java.lang.Integer> r4 = r0.sources
            java.util.Set<java.lang.Integer> r5 = r0.mergeStrategy
            java.util.Map<java.lang.String, java.lang.String> r6 = r0.urlQueryParams
            N6.g r7 = r0.mediaLibraryQueryParams
            com.apple.android.music.mediaapi.repository.MediaApiPage r8 = r0.page
            boolean r9 = r0.forceRefresh
            boolean r10 = r0.ignoreCache
            boolean r11 = r0.seeAll
            boolean r12 = r0.shouldEmitExpired
            boolean r13 = r0.queryResults
            java.lang.Boolean r14 = r0.offlineMode
            com.apple.android.music.mediaapi.repository.MediaApiRepository$GroupType r15 = r0.groupType
            r16 = r15
            java.lang.String r15 = r0.groupingId
            boolean r0 = r0.queryOnlyEntityMetadata
            r18 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r17 = r15
            java.lang.String r15 = "MediaApiQueryCmd(mediaEntity="
            r0.<init>(r15)
            r0.append(r1)
            java.lang.String r1 = ", path="
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = ", url="
            r0.append(r1)
            r0.append(r3)
            java.lang.String r1 = ", sources="
            r0.append(r1)
            r0.append(r4)
            java.lang.String r1 = ", mergeStrategy="
            r0.append(r1)
            r0.append(r5)
            java.lang.String r1 = ", urlQueryParams="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r1 = ", mediaLibraryQueryParams="
            r0.append(r1)
            r0.append(r7)
            java.lang.String r1 = ", page="
            r0.append(r1)
            r0.append(r8)
            java.lang.String r1 = ", forceRefresh="
            r0.append(r1)
            r0.append(r9)
            java.lang.String r1 = ", ignoreCache="
            r0.append(r1)
            r0.append(r10)
            java.lang.String r1 = ", seeAll="
            r0.append(r1)
            r0.append(r11)
            java.lang.String r1 = ", shouldEmitExpired="
            r0.append(r1)
            r0.append(r12)
            java.lang.String r1 = ", queryResults="
            r0.append(r1)
            r0.append(r13)
            java.lang.String r1 = ", offlineMode="
            r0.append(r1)
            r0.append(r14)
            java.lang.String r1 = ", groupType="
            r0.append(r1)
            r1 = r16
            r0.append(r1)
            java.lang.String r1 = ", groupingId="
            r0.append(r1)
            r1 = r17
            r0.append(r1)
            java.lang.String r1 = ", queryOnlyEntityMetadata="
            r0.append(r1)
            java.lang.String r1 = ")"
            r2 = r18
            java.lang.String r0 = J3.C1340h.b(r0, r2, r1)
            return r0
    }
}
