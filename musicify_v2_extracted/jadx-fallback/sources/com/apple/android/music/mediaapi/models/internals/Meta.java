package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\bg\b\u0007\u0018\u0000 \u009d\u00012\u00020\u0001:\u0006\u009e\u0001\u009f\u0001\u009d\u0001Bá\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0012\b\u0002\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0011\u0012\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u0011\u0012\u0012\b\u0002\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0011\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010!¢\u0006\u0004\b.\u0010/BÃ\u0002\b\u0010\u0012\u0006\u00100\u001a\u00020!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\u0010#\u001a\u0004\u0018\u00010\u001f\u0012\b\u0010%\u001a\u0004\u0018\u00010$\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0011\u0012\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u0011\u0012\u0010\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0011\u0012\b\u0010,\u001a\u0004\u0018\u00010+\u0012\b\u0010-\u001a\u0004\u0018\u00010!\u0012\b\u00102\u001a\u0004\u0018\u000101¢\u0006\u0004\b.\u00103J'\u0010<\u001a\u0002092\u0006\u00104\u001a\u00020\u00002\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207H\u0001¢\u0006\u0004\b:\u0010;R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010=\u001a\u0004\b>\u0010?R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010@\u001a\u0004\bA\u0010BR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010C\u001a\u0004\bD\u0010ER\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010F\u001a\u0004\bG\u0010HR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010N\u001a\u0004\bO\u0010PR*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR,\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010=\u001a\u0004\b[\u0010?\"\u0004\b\\\u0010]R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010=\u001a\u0004\b^\u0010?\"\u0004\b_\u0010]R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010=\u001a\u0004\bo\u0010?\"\u0004\bp\u0010]R6\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001e\u0010q\u0012\u0004\bv\u0010w\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR$\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R&\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\"\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R%\u0010#\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b#\u0010x\u001a\u0004\b#\u0010z\"\u0005\b\u0082\u0001\u0010|R)\u0010%\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b%\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R&\u0010&\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b&\u0010=\u001a\u0005\b\u0088\u0001\u0010?\"\u0005\b\u0089\u0001\u0010]R/\u0010'\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b'\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R/\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b)\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R.\u0010*\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b*\u0010V\u001a\u0005\b\u0094\u0001\u0010X\"\u0005\b\u0095\u0001\u0010ZR)\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b,\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R'\u0010-\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\b-\u0010}\u001a\u0005\b\u009b\u0001\u0010\u007f\"\u0006\b\u009c\u0001\u0010\u0081\u0001¨\u0006 \u0001"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Meta;", "Ljava/io/Serializable;", "", "editorialCard", "Lcom/apple/android/music/mediaapi/models/internals/Reason;", "reason", "Lcom/apple/android/music/mediaapi/models/internals/Subtitle;", "subtitle", "Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "metrics", "Lcom/apple/android/music/mediaapi/models/internals/Views;", "views", "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;", "inflectionPoints", "", "Lcom/apple/android/music/mediaapi/models/internals/Snippet;", "snippets", "", "formerIds", "redeliveryId", "account", "Lcom/apple/android/music/mediaapi/models/internals/Contributors;", "contributors", "Lcom/apple/android/music/mediaapi/models/internals/Results;", "results", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "container", "role", "", "Lcom/apple/android/music/mediaapi/models/internals/Association;", "associations", "", "hasPendingCollaborators", "", "latestYear", "isEndOfYear", "Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;", "highlightReel", "title", "months", "Lcom/apple/android/music/mediaapi/models/internals/Comparison;", "comparisonOrder", "catalogIds", "Lcom/apple/android/music/mediaapi/models/internals/Containers;", "containers", "count", "<init>", "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lcom/apple/android/music/mediaapi/models/internals/Views;Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lcom/apple/android/music/mediaapi/models/internals/Results;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Ljava/lang/String;[Ljava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/internals/Comparison;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Containers;Ljava/lang/Integer;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lcom/apple/android/music/mediaapi/models/internals/Views;Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lcom/apple/android/music/mediaapi/models/internals/Results;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Ljava/lang/String;[Ljava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/internals/Comparison;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Containers;Ljava/lang/Integer;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Meta;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getEditorialCard", "()Ljava/lang/String;", "Lcom/apple/android/music/mediaapi/models/internals/Reason;", "getReason", "()Lcom/apple/android/music/mediaapi/models/internals/Reason;", "Lcom/apple/android/music/mediaapi/models/internals/Subtitle;", "getSubtitle", "()Lcom/apple/android/music/mediaapi/models/internals/Subtitle;", "Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "getMetrics", "()Lcom/apple/android/music/mediaapi/models/internals/Metrics;", "Lcom/apple/android/music/mediaapi/models/internals/Views;", "getViews", "()Lcom/apple/android/music/mediaapi/models/internals/Views;", "setViews", "(Lcom/apple/android/music/mediaapi/models/internals/Views;)V", "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;", "getInflectionPoints", "()Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;", "Ljava/util/List;", "getSnippets", "()Ljava/util/List;", "setSnippets", "(Ljava/util/List;)V", "[Ljava/lang/String;", "getFormerIds", "()[Ljava/lang/String;", "setFormerIds", "([Ljava/lang/String;)V", "getRedeliveryId", "setRedeliveryId", "(Ljava/lang/String;)V", "getAccount", "setAccount", "Lcom/apple/android/music/mediaapi/models/internals/Contributors;", "getContributors", "()Lcom/apple/android/music/mediaapi/models/internals/Contributors;", "setContributors", "(Lcom/apple/android/music/mediaapi/models/internals/Contributors;)V", "Lcom/apple/android/music/mediaapi/models/internals/Results;", "getResults", "()Lcom/apple/android/music/mediaapi/models/internals/Results;", "setResults", "(Lcom/apple/android/music/mediaapi/models/internals/Results;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getContainer", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setContainer", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "getRole", "setRole", "Ljava/util/Map;", "getAssociations", "()Ljava/util/Map;", "setAssociations", "(Ljava/util/Map;)V", "getAssociations$annotations", "()V", "Ljava/lang/Boolean;", "getHasPendingCollaborators", "()Ljava/lang/Boolean;", "setHasPendingCollaborators", "(Ljava/lang/Boolean;)V", "Ljava/lang/Integer;", "getLatestYear", "()Ljava/lang/Integer;", "setLatestYear", "(Ljava/lang/Integer;)V", "setEndOfYear", "Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;", "getHighlightReel", "()Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;", "setHighlightReel", "(Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;)V", "getTitle", "setTitle", "[Ljava/lang/Integer;", "getMonths", "()[Ljava/lang/Integer;", "setMonths", "([Ljava/lang/Integer;)V", "[Lcom/apple/android/music/mediaapi/models/internals/Comparison;", "getComparisonOrder", "()[Lcom/apple/android/music/mediaapi/models/internals/Comparison;", "setComparisonOrder", "([Lcom/apple/android/music/mediaapi/models/internals/Comparison;)V", "getCatalogIds", "setCatalogIds", "Lcom/apple/android/music/mediaapi/models/internals/Containers;", "getContainers", "()Lcom/apple/android/music/mediaapi/models/internals/Containers;", "setContainers", "(Lcom/apple/android/music/mediaapi/models/internals/Containers;)V", "getCount", "setCount", "Companion", "Account", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Meta implements java.io.Serializable {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.internals.Meta.Companion Companion = null;
    private java.lang.String account;
    private java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Association> associations;
    private java.lang.String[] catalogIds;
    private com.apple.android.music.mediaapi.models.internals.Comparison[] comparisonOrder;
    private com.apple.android.music.mediaapi.models.MediaEntity container;
    private com.apple.android.music.mediaapi.models.internals.Containers containers;
    private com.apple.android.music.mediaapi.models.internals.Contributors contributors;
    private java.lang.Integer count;
    private final java.lang.String editorialCard;
    private java.lang.String[] formerIds;
    private java.lang.Boolean hasPendingCollaborators;
    private com.apple.android.music.mediaapi.models.internals.HighlightReel highlightReel;
    private final com.apple.android.music.mediaapi.models.internals.InflectionPoints inflectionPoints;
    private java.lang.Boolean isEndOfYear;
    private java.lang.Integer latestYear;
    private final com.apple.android.music.mediaapi.models.internals.Metrics metrics;
    private java.lang.Integer[] months;
    private final com.apple.android.music.mediaapi.models.internals.Reason reason;
    private java.lang.String redeliveryId;
    private com.apple.android.music.mediaapi.models.internals.Results results;
    private java.lang.String role;
    private java.util.List<com.apple.android.music.mediaapi.models.internals.Snippet> snippets;
    private final com.apple.android.music.mediaapi.models.internals.Subtitle subtitle;
    private java.lang.String title;
    private com.apple.android.music.mediaapi.models.internals.Views views;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Meta$Account;", "", "<init>", "()V", "ONBOARDING_REQUIRED", "", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Account {
        public static final com.apple.android.music.mediaapi.models.internals.Meta.Account INSTANCE = null;
        public static final java.lang.String ONBOARDING_REQUIRED = "OnboardingRequired";

        static {
                com.apple.android.music.mediaapi.models.internals.Meta$Account r0 = new com.apple.android.music.mediaapi.models.internals.Meta$Account
                r0.<init>()
                com.apple.android.music.mediaapi.models.internals.Meta.Account.INSTANCE = r0
                return
        }

        private Account() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Meta$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.Meta> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.Meta$$serializer r0 = com.apple.android.music.mediaapi.models.internals.Meta$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.Meta$Companion r0 = new com.apple.android.music.mediaapi.models.internals.Meta$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.Meta.Companion = r0
            fk.e r0 = new fk.e
            com.apple.android.music.mediaapi.models.internals.Snippet$$serializer r2 = com.apple.android.music.mediaapi.models.internals.Snippet$$serializer.INSTANCE
            r0.<init>(r2)
            fk.i0 r2 = new fk.i0
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            vi.d r5 = r3.b(r4)
            fk.o0 r6 = fk.o0.f58340a
            bk.c r7 = p066ck.a.b(r6)
            r2.<init>(r5, r7)
            com.apple.android.music.mediaapi.models.MediaEntity$Companion r5 = com.apple.android.music.mediaapi.models.MediaEntity.Companion
            bk.c r5 = r5.serializer()
            fk.L r7 = new fk.L
            com.apple.android.music.mediaapi.models.internals.Association$$serializer r8 = com.apple.android.music.mediaapi.models.internals.Association$$serializer.INSTANCE
            r7.<init>(r6, r8)
            fk.i0 r8 = new fk.i0
            java.lang.Class<java.lang.Integer> r9 = java.lang.Integer.class
            vi.d r9 = r3.b(r9)
            fk.J r10 = fk.J.f58272a
            r8.<init>(r9, r10)
            fk.i0 r9 = new fk.i0
            java.lang.Class<com.apple.android.music.mediaapi.models.internals.Comparison> r10 = com.apple.android.music.mediaapi.models.internals.Comparison.class
            vi.d r10 = r3.b(r10)
            com.apple.android.music.mediaapi.models.internals.Comparison$$serializer r11 = com.apple.android.music.mediaapi.models.internals.Comparison$$serializer.INSTANCE
            r9.<init>(r10, r11)
            fk.i0 r10 = new fk.i0
            vi.d r3 = r3.b(r4)
            bk.c r4 = p066ck.a.b(r6)
            r10.<init>(r3, r4)
            r3 = 25
            bk.c[] r3 = new p044bk.c[r3]
            r4 = 0
            r3[r4] = r1
            r4 = 1
            r3[r4] = r1
            r4 = 2
            r3[r4] = r1
            r4 = 3
            r3[r4] = r1
            r4 = 4
            r3[r4] = r1
            r4 = 5
            r3[r4] = r1
            r4 = 6
            r3[r4] = r0
            r0 = 7
            r3[r0] = r2
            r0 = 8
            r3[r0] = r1
            r0 = 9
            r3[r0] = r1
            r0 = 10
            r3[r0] = r1
            r0 = 11
            r3[r0] = r1
            r0 = 12
            r3[r0] = r5
            r0 = 13
            r3[r0] = r1
            r0 = 14
            r3[r0] = r7
            r0 = 15
            r3[r0] = r1
            r0 = 16
            r3[r0] = r1
            r0 = 17
            r3[r0] = r1
            r0 = 18
            r3[r0] = r1
            r0 = 19
            r3[r0] = r1
            r0 = 20
            r3[r0] = r8
            r0 = 21
            r3[r0] = r9
            r0 = 22
            r3[r0] = r10
            r0 = 23
            r3[r0] = r1
            r0 = 24
            r3[r0] = r1
            com.apple.android.music.mediaapi.models.internals.Meta.$childSerializers = r3
            return
    }

    public Meta() {
            r28 = this;
            r26 = 33554431(0x1ffffff, float:9.403954E-38)
            r27 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r0 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            return
    }

    public /* synthetic */ Meta(int r3, java.lang.String r4, com.apple.android.music.mediaapi.models.internals.Reason r5, com.apple.android.music.mediaapi.models.internals.Subtitle r6, com.apple.android.music.mediaapi.models.internals.Metrics r7, com.apple.android.music.mediaapi.models.internals.Views r8, com.apple.android.music.mediaapi.models.internals.InflectionPoints r9, java.util.List r10, java.lang.String[] r11, java.lang.String r12, java.lang.String r13, com.apple.android.music.mediaapi.models.internals.Contributors r14, com.apple.android.music.mediaapi.models.internals.Results r15, com.apple.android.music.mediaapi.models.MediaEntity r16, java.lang.String r17, java.util.Map r18, java.lang.Boolean r19, java.lang.Integer r20, java.lang.Boolean r21, com.apple.android.music.mediaapi.models.internals.HighlightReel r22, java.lang.String r23, java.lang.Integer[] r24, com.apple.android.music.mediaapi.models.internals.Comparison[] r25, java.lang.String[] r26, com.apple.android.music.mediaapi.models.internals.Containers r27, java.lang.Integer r28, fk.k0 r29) {
            r2 = this;
            r2.<init>()
            r0 = r3 & 1
            r1 = 0
            if (r0 != 0) goto Lb
            r2.editorialCard = r1
            goto Ld
        Lb:
            r2.editorialCard = r4
        Ld:
            r4 = r3 & 2
            if (r4 != 0) goto L14
            r2.reason = r1
            goto L16
        L14:
            r2.reason = r5
        L16:
            r4 = r3 & 4
            if (r4 != 0) goto L1d
            r2.subtitle = r1
            goto L1f
        L1d:
            r2.subtitle = r6
        L1f:
            r4 = r3 & 8
            if (r4 != 0) goto L26
            r2.metrics = r1
            goto L28
        L26:
            r2.metrics = r7
        L28:
            r4 = r3 & 16
            if (r4 != 0) goto L2f
            r2.views = r1
            goto L31
        L2f:
            r2.views = r8
        L31:
            r4 = r3 & 32
            if (r4 != 0) goto L38
            r2.inflectionPoints = r1
            goto L3a
        L38:
            r2.inflectionPoints = r9
        L3a:
            r4 = r3 & 64
            if (r4 != 0) goto L41
            r2.snippets = r1
            goto L43
        L41:
            r2.snippets = r10
        L43:
            r4 = r3 & 128(0x80, float:1.8E-43)
            if (r4 != 0) goto L4a
            r2.formerIds = r1
            goto L4c
        L4a:
            r2.formerIds = r11
        L4c:
            r4 = r3 & 256(0x100, float:3.59E-43)
            if (r4 != 0) goto L53
            r2.redeliveryId = r1
            goto L55
        L53:
            r2.redeliveryId = r12
        L55:
            r4 = r3 & 512(0x200, float:7.17E-43)
            if (r4 != 0) goto L5c
            r2.account = r1
            goto L5e
        L5c:
            r2.account = r13
        L5e:
            r4 = r3 & 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L65
            r2.contributors = r1
            goto L67
        L65:
            r2.contributors = r14
        L67:
            r4 = r3 & 2048(0x800, float:2.87E-42)
            if (r4 != 0) goto L6e
            r2.results = r1
            goto L70
        L6e:
            r2.results = r15
        L70:
            r4 = r3 & 4096(0x1000, float:5.74E-42)
            if (r4 != 0) goto L77
            r2.container = r1
            goto L7b
        L77:
            r4 = r16
            r2.container = r4
        L7b:
            r4 = r3 & 8192(0x2000, float:1.148E-41)
            if (r4 != 0) goto L82
            r2.role = r1
            goto L86
        L82:
            r4 = r17
            r2.role = r4
        L86:
            r4 = r3 & 16384(0x4000, float:2.2959E-41)
            if (r4 != 0) goto L8d
            r2.associations = r1
            goto L91
        L8d:
            r4 = r18
            r2.associations = r4
        L91:
            r4 = 32768(0x8000, float:4.5918E-41)
            r4 = r4 & r3
            if (r4 != 0) goto L9a
            r2.hasPendingCollaborators = r1
            goto L9e
        L9a:
            r4 = r19
            r2.hasPendingCollaborators = r4
        L9e:
            r4 = 65536(0x10000, float:9.1835E-41)
            r4 = r4 & r3
            if (r4 != 0) goto La6
            r2.latestYear = r1
            goto Laa
        La6:
            r4 = r20
            r2.latestYear = r4
        Laa:
            r4 = 131072(0x20000, float:1.83671E-40)
            r4 = r4 & r3
            if (r4 != 0) goto Lb2
            r2.isEndOfYear = r1
            goto Lb6
        Lb2:
            r4 = r21
            r2.isEndOfYear = r4
        Lb6:
            r4 = 262144(0x40000, float:3.67342E-40)
            r4 = r4 & r3
            if (r4 != 0) goto Lbe
            r2.highlightReel = r1
            goto Lc2
        Lbe:
            r4 = r22
            r2.highlightReel = r4
        Lc2:
            r4 = 524288(0x80000, float:7.34684E-40)
            r4 = r4 & r3
            if (r4 != 0) goto Lca
            r2.title = r1
            goto Lce
        Lca:
            r4 = r23
            r2.title = r4
        Lce:
            r4 = 1048576(0x100000, float:1.469368E-39)
            r4 = r4 & r3
            if (r4 != 0) goto Ld6
            r2.months = r1
            goto Lda
        Ld6:
            r4 = r24
            r2.months = r4
        Lda:
            r4 = 2097152(0x200000, float:2.938736E-39)
            r4 = r4 & r3
            if (r4 != 0) goto Le2
            r2.comparisonOrder = r1
            goto Le6
        Le2:
            r4 = r25
            r2.comparisonOrder = r4
        Le6:
            r4 = 4194304(0x400000, float:5.877472E-39)
            r4 = r4 & r3
            if (r4 != 0) goto Lee
            r2.catalogIds = r1
            goto Lf2
        Lee:
            r4 = r26
            r2.catalogIds = r4
        Lf2:
            r4 = 8388608(0x800000, float:1.1754944E-38)
            r4 = r4 & r3
            if (r4 != 0) goto Lfa
            r2.containers = r1
            goto Lfe
        Lfa:
            r4 = r27
            r2.containers = r4
        Lfe:
            r4 = 16777216(0x1000000, float:2.3509887E-38)
            r3 = r3 & r4
            if (r3 != 0) goto L106
            r2.count = r1
            return
        L106:
            r3 = r28
            r2.count = r3
            return
    }

    public Meta(java.lang.String r1, com.apple.android.music.mediaapi.models.internals.Reason r2, com.apple.android.music.mediaapi.models.internals.Subtitle r3, com.apple.android.music.mediaapi.models.internals.Metrics r4, com.apple.android.music.mediaapi.models.internals.Views r5, com.apple.android.music.mediaapi.models.internals.InflectionPoints r6, java.util.List<com.apple.android.music.mediaapi.models.internals.Snippet> r7, java.lang.String[] r8, java.lang.String r9, java.lang.String r10, com.apple.android.music.mediaapi.models.internals.Contributors r11, com.apple.android.music.mediaapi.models.internals.Results r12, com.apple.android.music.mediaapi.models.MediaEntity r13, java.lang.String r14, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Association> r15, java.lang.Boolean r16, java.lang.Integer r17, java.lang.Boolean r18, com.apple.android.music.mediaapi.models.internals.HighlightReel r19, java.lang.String r20, java.lang.Integer[] r21, com.apple.android.music.mediaapi.models.internals.Comparison[] r22, java.lang.String[] r23, com.apple.android.music.mediaapi.models.internals.Containers r24, java.lang.Integer r25) {
            r0 = this;
            r0.<init>()
            r0.editorialCard = r1
            r0.reason = r2
            r0.subtitle = r3
            r0.metrics = r4
            r0.views = r5
            r0.inflectionPoints = r6
            r0.snippets = r7
            r0.formerIds = r8
            r0.redeliveryId = r9
            r0.account = r10
            r0.contributors = r11
            r0.results = r12
            r0.container = r13
            r0.role = r14
            r0.associations = r15
            r1 = r16
            r0.hasPendingCollaborators = r1
            r1 = r17
            r0.latestYear = r1
            r1 = r18
            r0.isEndOfYear = r1
            r1 = r19
            r0.highlightReel = r1
            r1 = r20
            r0.title = r1
            r1 = r21
            r0.months = r1
            r1 = r22
            r0.comparisonOrder = r1
            r1 = r23
            r0.catalogIds = r1
            r1 = r24
            r0.containers = r1
            r1 = r25
            r0.count = r1
            return
    }

    public /* synthetic */ Meta(java.lang.String r27, com.apple.android.music.mediaapi.models.internals.Reason r28, com.apple.android.music.mediaapi.models.internals.Subtitle r29, com.apple.android.music.mediaapi.models.internals.Metrics r30, com.apple.android.music.mediaapi.models.internals.Views r31, com.apple.android.music.mediaapi.models.internals.InflectionPoints r32, java.util.List r33, java.lang.String[] r34, java.lang.String r35, java.lang.String r36, com.apple.android.music.mediaapi.models.internals.Contributors r37, com.apple.android.music.mediaapi.models.internals.Results r38, com.apple.android.music.mediaapi.models.MediaEntity r39, java.lang.String r40, java.util.Map r41, java.lang.Boolean r42, java.lang.Integer r43, java.lang.Boolean r44, com.apple.android.music.mediaapi.models.internals.HighlightReel r45, java.lang.String r46, java.lang.Integer[] r47, com.apple.android.music.mediaapi.models.internals.Comparison[] r48, java.lang.String[] r49, com.apple.android.music.mediaapi.models.internals.Containers r50, java.lang.Integer r51, int r52, kotlin.jvm.internal.C5263g r53) {
            r26 = this;
            r0 = r52
            r1 = r0 & 1
            if (r1 == 0) goto L8
            r1 = 0
            goto La
        L8:
            r1 = r27
        La:
            r3 = r0 & 2
            if (r3 == 0) goto L10
            r3 = 0
            goto L12
        L10:
            r3 = r28
        L12:
            r4 = r0 & 4
            if (r4 == 0) goto L18
            r4 = 0
            goto L1a
        L18:
            r4 = r29
        L1a:
            r5 = r0 & 8
            if (r5 == 0) goto L20
            r5 = 0
            goto L22
        L20:
            r5 = r30
        L22:
            r6 = r0 & 16
            if (r6 == 0) goto L28
            r6 = 0
            goto L2a
        L28:
            r6 = r31
        L2a:
            r7 = r0 & 32
            if (r7 == 0) goto L30
            r7 = 0
            goto L32
        L30:
            r7 = r32
        L32:
            r8 = r0 & 64
            if (r8 == 0) goto L38
            r8 = 0
            goto L3a
        L38:
            r8 = r33
        L3a:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L40
            r9 = 0
            goto L42
        L40:
            r9 = r34
        L42:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L48
            r10 = 0
            goto L4a
        L48:
            r10 = r35
        L4a:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L50
            r11 = 0
            goto L52
        L50:
            r11 = r36
        L52:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L58
            r12 = 0
            goto L5a
        L58:
            r12 = r37
        L5a:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L60
            r13 = 0
            goto L62
        L60:
            r13 = r38
        L62:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L68
            r14 = 0
            goto L6a
        L68:
            r14 = r39
        L6a:
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L70
            r15 = 0
            goto L72
        L70:
            r15 = r40
        L72:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L78
            r2 = 0
            goto L7a
        L78:
            r2 = r41
        L7a:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r0 & r16
            if (r16 == 0) goto L84
            r16 = 0
            goto L86
        L84:
            r16 = r42
        L86:
            r17 = 65536(0x10000, float:9.1835E-41)
            r17 = r0 & r17
            if (r17 == 0) goto L8f
            r17 = 0
            goto L91
        L8f:
            r17 = r43
        L91:
            r18 = 131072(0x20000, float:1.83671E-40)
            r18 = r0 & r18
            if (r18 == 0) goto L9a
            r18 = 0
            goto L9c
        L9a:
            r18 = r44
        L9c:
            r19 = 262144(0x40000, float:3.67342E-40)
            r19 = r0 & r19
            if (r19 == 0) goto La5
            r19 = 0
            goto La7
        La5:
            r19 = r45
        La7:
            r20 = 524288(0x80000, float:7.34684E-40)
            r20 = r0 & r20
            if (r20 == 0) goto Lb0
            r20 = 0
            goto Lb2
        Lb0:
            r20 = r46
        Lb2:
            r21 = 1048576(0x100000, float:1.469368E-39)
            r21 = r0 & r21
            if (r21 == 0) goto Lbb
            r21 = 0
            goto Lbd
        Lbb:
            r21 = r47
        Lbd:
            r22 = 2097152(0x200000, float:2.938736E-39)
            r22 = r0 & r22
            if (r22 == 0) goto Lc6
            r22 = 0
            goto Lc8
        Lc6:
            r22 = r48
        Lc8:
            r23 = 4194304(0x400000, float:5.877472E-39)
            r23 = r0 & r23
            if (r23 == 0) goto Ld1
            r23 = 0
            goto Ld3
        Ld1:
            r23 = r49
        Ld3:
            r24 = 8388608(0x800000, float:1.1754944E-38)
            r24 = r0 & r24
            if (r24 == 0) goto Ldc
            r24 = 0
            goto Lde
        Ldc:
            r24 = r50
        Lde:
            r25 = 16777216(0x1000000, float:2.3509887E-38)
            r0 = r0 & r25
            if (r0 == 0) goto L119
            r52 = 0
        Le6:
            r27 = r26
            r28 = r1
            r42 = r2
            r29 = r3
            r30 = r4
            r31 = r5
            r32 = r6
            r33 = r7
            r34 = r8
            r35 = r9
            r36 = r10
            r37 = r11
            r38 = r12
            r39 = r13
            r40 = r14
            r41 = r15
            r43 = r16
            r44 = r17
            r45 = r18
            r46 = r19
            r47 = r20
            r48 = r21
            r49 = r22
            r50 = r23
            r51 = r24
            goto L11c
        L119:
            r52 = r51
            goto Le6
        L11c:
            r27.<init>(r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.Meta.$childSerializers
            return r0
    }

    public static /* synthetic */ void getAssociations$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.Meta r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.Meta.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.String r1 = r4.editorialCard
            if (r1 == 0) goto L15
        Ld:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.editorialCard
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            com.apple.android.music.mediaapi.models.internals.Reason r1 = r4.reason
            if (r1 == 0) goto L28
        L20:
            com.apple.android.music.mediaapi.models.internals.Reason$$serializer r1 = com.apple.android.music.mediaapi.models.internals.Reason$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Reason r2 = r4.reason
            r3 = 1
            r5.Z(r6, r3, r1, r2)
        L28:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L2f
            goto L33
        L2f:
            com.apple.android.music.mediaapi.models.internals.Subtitle r1 = r4.subtitle
            if (r1 == 0) goto L3b
        L33:
            com.apple.android.music.mediaapi.models.internals.Subtitle$$serializer r1 = com.apple.android.music.mediaapi.models.internals.Subtitle$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Subtitle r2 = r4.subtitle
            r3 = 2
            r5.Z(r6, r3, r1, r2)
        L3b:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L42
            goto L46
        L42:
            com.apple.android.music.mediaapi.models.internals.Metrics r1 = r4.metrics
            if (r1 == 0) goto L4e
        L46:
            com.apple.android.music.mediaapi.models.internals.Metrics$$serializer r1 = com.apple.android.music.mediaapi.models.internals.Metrics$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Metrics r2 = r4.metrics
            r3 = 3
            r5.Z(r6, r3, r1, r2)
        L4e:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L55
            goto L59
        L55:
            com.apple.android.music.mediaapi.models.internals.Views r1 = r4.views
            if (r1 == 0) goto L61
        L59:
            com.apple.android.music.mediaapi.models.internals.Views$$serializer r1 = com.apple.android.music.mediaapi.models.internals.Views$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Views r2 = r4.views
            r3 = 4
            r5.Z(r6, r3, r1, r2)
        L61:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L68
            goto L6c
        L68:
            com.apple.android.music.mediaapi.models.internals.InflectionPoints r1 = r4.inflectionPoints
            if (r1 == 0) goto L74
        L6c:
            com.apple.android.music.mediaapi.models.internals.InflectionPoints$$serializer r1 = com.apple.android.music.mediaapi.models.internals.InflectionPoints$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.InflectionPoints r2 = r4.inflectionPoints
            r3 = 5
            r5.Z(r6, r3, r1, r2)
        L74:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L7b
            goto L7f
        L7b:
            java.util.List<com.apple.android.music.mediaapi.models.internals.Snippet> r1 = r4.snippets
            if (r1 == 0) goto L87
        L7f:
            r1 = 6
            r2 = r0[r1]
            java.util.List<com.apple.android.music.mediaapi.models.internals.Snippet> r3 = r4.snippets
            r5.Z(r6, r1, r2, r3)
        L87:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L8e
            goto L92
        L8e:
            java.lang.String[] r1 = r4.formerIds
            if (r1 == 0) goto L9a
        L92:
            r1 = 7
            r2 = r0[r1]
            java.lang.String[] r3 = r4.formerIds
            r5.Z(r6, r1, r2, r3)
        L9a:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto La1
            goto La5
        La1:
            java.lang.String r1 = r4.redeliveryId
            if (r1 == 0) goto Lae
        La5:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.redeliveryId
            r3 = 8
            r5.Z(r6, r3, r1, r2)
        Lae:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto Lb5
            goto Lb9
        Lb5:
            java.lang.String r1 = r4.account
            if (r1 == 0) goto Lc2
        Lb9:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.account
            r3 = 9
            r5.Z(r6, r3, r1, r2)
        Lc2:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto Lc9
            goto Lcd
        Lc9:
            com.apple.android.music.mediaapi.models.internals.Contributors r1 = r4.contributors
            if (r1 == 0) goto Ld6
        Lcd:
            com.apple.android.music.mediaapi.models.internals.Contributors$$serializer r1 = com.apple.android.music.mediaapi.models.internals.Contributors$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Contributors r2 = r4.contributors
            r3 = 10
            r5.Z(r6, r3, r1, r2)
        Ld6:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto Ldd
            goto Le1
        Ldd:
            com.apple.android.music.mediaapi.models.internals.Results r1 = r4.results
            if (r1 == 0) goto Lea
        Le1:
            com.apple.android.music.mediaapi.models.internals.Results$$serializer r1 = com.apple.android.music.mediaapi.models.internals.Results$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Results r2 = r4.results
            r3 = 11
            r5.Z(r6, r3, r1, r2)
        Lea:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto Lf1
            goto Lf5
        Lf1:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r4.container
            if (r1 == 0) goto Lfe
        Lf5:
            r1 = 12
            r2 = r0[r1]
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r4.container
            r5.Z(r6, r1, r2, r3)
        Lfe:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L105
            goto L109
        L105:
            java.lang.String r1 = r4.role
            if (r1 == 0) goto L112
        L109:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.role
            r3 = 13
            r5.Z(r6, r3, r1, r2)
        L112:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L119
            goto L11d
        L119:
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Association> r1 = r4.associations
            if (r1 == 0) goto L126
        L11d:
            r1 = 14
            r2 = r0[r1]
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Association> r3 = r4.associations
            r5.Z(r6, r1, r2, r3)
        L126:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L12d
            goto L131
        L12d:
            java.lang.Boolean r1 = r4.hasPendingCollaborators
            if (r1 == 0) goto L13a
        L131:
            fk.h r1 = fk.C4965h.f58317a
            java.lang.Boolean r2 = r4.hasPendingCollaborators
            r3 = 15
            r5.Z(r6, r3, r1, r2)
        L13a:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L141
            goto L145
        L141:
            java.lang.Integer r1 = r4.latestYear
            if (r1 == 0) goto L14e
        L145:
            fk.J r1 = fk.J.f58272a
            java.lang.Integer r2 = r4.latestYear
            r3 = 16
            r5.Z(r6, r3, r1, r2)
        L14e:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L155
            goto L159
        L155:
            java.lang.Boolean r1 = r4.isEndOfYear
            if (r1 == 0) goto L162
        L159:
            fk.h r1 = fk.C4965h.f58317a
            java.lang.Boolean r2 = r4.isEndOfYear
            r3 = 17
            r5.Z(r6, r3, r1, r2)
        L162:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L169
            goto L16d
        L169:
            com.apple.android.music.mediaapi.models.internals.HighlightReel r1 = r4.highlightReel
            if (r1 == 0) goto L176
        L16d:
            com.apple.android.music.mediaapi.models.internals.HighlightReel$$serializer r1 = com.apple.android.music.mediaapi.models.internals.HighlightReel$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.HighlightReel r2 = r4.highlightReel
            r3 = 18
            r5.Z(r6, r3, r1, r2)
        L176:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L17d
            goto L181
        L17d:
            java.lang.String r1 = r4.title
            if (r1 == 0) goto L18a
        L181:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.title
            r3 = 19
            r5.Z(r6, r3, r1, r2)
        L18a:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L191
            goto L195
        L191:
            java.lang.Integer[] r1 = r4.months
            if (r1 == 0) goto L19e
        L195:
            r1 = 20
            r2 = r0[r1]
            java.lang.Integer[] r3 = r4.months
            r5.Z(r6, r1, r2, r3)
        L19e:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1a5
            goto L1a9
        L1a5:
            com.apple.android.music.mediaapi.models.internals.Comparison[] r1 = r4.comparisonOrder
            if (r1 == 0) goto L1b2
        L1a9:
            r1 = 21
            r2 = r0[r1]
            com.apple.android.music.mediaapi.models.internals.Comparison[] r3 = r4.comparisonOrder
            r5.Z(r6, r1, r2, r3)
        L1b2:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1b9
            goto L1bd
        L1b9:
            java.lang.String[] r1 = r4.catalogIds
            if (r1 == 0) goto L1c6
        L1bd:
            r1 = 22
            r0 = r0[r1]
            java.lang.String[] r2 = r4.catalogIds
            r5.Z(r6, r1, r0, r2)
        L1c6:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L1cd
            goto L1d1
        L1cd:
            com.apple.android.music.mediaapi.models.internals.Containers r0 = r4.containers
            if (r0 == 0) goto L1da
        L1d1:
            com.apple.android.music.mediaapi.models.internals.Containers$$serializer r0 = com.apple.android.music.mediaapi.models.internals.Containers$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Containers r1 = r4.containers
            r2 = 23
            r5.Z(r6, r2, r0, r1)
        L1da:
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L1e1
            goto L1e5
        L1e1:
            java.lang.Integer r0 = r4.count
            if (r0 == 0) goto L1ee
        L1e5:
            fk.J r0 = fk.J.f58272a
            java.lang.Integer r4 = r4.count
            r1 = 24
            r5.Z(r6, r1, r0, r4)
        L1ee:
            return
    }

    public final java.lang.String getAccount() {
            r0 = this;
            java.lang.String r0 = r0.account
            return r0
    }

    public final java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Association> getAssociations() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Association> r0 = r0.associations
            return r0
    }

    public final java.lang.String[] getCatalogIds() {
            r0 = this;
            java.lang.String[] r0 = r0.catalogIds
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Comparison[] getComparisonOrder() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Comparison[] r0 = r0.comparisonOrder
            return r0
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getContainer() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.container
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Containers getContainers() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Containers r0 = r0.containers
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Contributors getContributors() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Contributors r0 = r0.contributors
            return r0
    }

    public final java.lang.Integer getCount() {
            r0 = this;
            java.lang.Integer r0 = r0.count
            return r0
    }

    public final java.lang.String getEditorialCard() {
            r0 = this;
            java.lang.String r0 = r0.editorialCard
            return r0
    }

    public final java.lang.String[] getFormerIds() {
            r0 = this;
            java.lang.String[] r0 = r0.formerIds
            return r0
    }

    public final java.lang.Boolean getHasPendingCollaborators() {
            r0 = this;
            java.lang.Boolean r0 = r0.hasPendingCollaborators
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.HighlightReel getHighlightReel() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.HighlightReel r0 = r0.highlightReel
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.InflectionPoints getInflectionPoints() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.InflectionPoints r0 = r0.inflectionPoints
            return r0
    }

    public final java.lang.Integer getLatestYear() {
            r0 = this;
            java.lang.Integer r0 = r0.latestYear
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Metrics getMetrics() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Metrics r0 = r0.metrics
            return r0
    }

    public final java.lang.Integer[] getMonths() {
            r0 = this;
            java.lang.Integer[] r0 = r0.months
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Reason getReason() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Reason r0 = r0.reason
            return r0
    }

    public final java.lang.String getRedeliveryId() {
            r0 = this;
            java.lang.String r0 = r0.redeliveryId
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Results getResults() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Results r0 = r0.results
            return r0
    }

    public final java.lang.String getRole() {
            r0 = this;
            java.lang.String r0 = r0.role
            return r0
    }

    public final java.util.List<com.apple.android.music.mediaapi.models.internals.Snippet> getSnippets() {
            r0 = this;
            java.util.List<com.apple.android.music.mediaapi.models.internals.Snippet> r0 = r0.snippets
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Subtitle getSubtitle() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Subtitle r0 = r0.subtitle
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Views getViews() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Views r0 = r0.views
            return r0
    }

    public final java.lang.Boolean isEndOfYear() {
            r0 = this;
            java.lang.Boolean r0 = r0.isEndOfYear
            return r0
    }

    public final void setAccount(java.lang.String r1) {
            r0 = this;
            r0.account = r1
            return
    }

    public final void setAssociations(java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Association> r1) {
            r0 = this;
            r0.associations = r1
            return
    }

    public final void setCatalogIds(java.lang.String[] r1) {
            r0 = this;
            r0.catalogIds = r1
            return
    }

    public final void setComparisonOrder(com.apple.android.music.mediaapi.models.internals.Comparison[] r1) {
            r0 = this;
            r0.comparisonOrder = r1
            return
    }

    public final void setContainer(com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0 = this;
            r0.container = r1
            return
    }

    public final void setContainers(com.apple.android.music.mediaapi.models.internals.Containers r1) {
            r0 = this;
            r0.containers = r1
            return
    }

    public final void setContributors(com.apple.android.music.mediaapi.models.internals.Contributors r1) {
            r0 = this;
            r0.contributors = r1
            return
    }

    public final void setCount(java.lang.Integer r1) {
            r0 = this;
            r0.count = r1
            return
    }

    public final void setEndOfYear(java.lang.Boolean r1) {
            r0 = this;
            r0.isEndOfYear = r1
            return
    }

    public final void setFormerIds(java.lang.String[] r1) {
            r0 = this;
            r0.formerIds = r1
            return
    }

    public final void setHasPendingCollaborators(java.lang.Boolean r1) {
            r0 = this;
            r0.hasPendingCollaborators = r1
            return
    }

    public final void setHighlightReel(com.apple.android.music.mediaapi.models.internals.HighlightReel r1) {
            r0 = this;
            r0.highlightReel = r1
            return
    }

    public final void setLatestYear(java.lang.Integer r1) {
            r0 = this;
            r0.latestYear = r1
            return
    }

    public final void setMonths(java.lang.Integer[] r1) {
            r0 = this;
            r0.months = r1
            return
    }

    public final void setRedeliveryId(java.lang.String r1) {
            r0 = this;
            r0.redeliveryId = r1
            return
    }

    public final void setResults(com.apple.android.music.mediaapi.models.internals.Results r1) {
            r0 = this;
            r0.results = r1
            return
    }

    public final void setRole(java.lang.String r1) {
            r0 = this;
            r0.role = r1
            return
    }

    public final void setSnippets(java.util.List<com.apple.android.music.mediaapi.models.internals.Snippet> r1) {
            r0 = this;
            r0.snippets = r1
            return
    }

    public final void setTitle(java.lang.String r1) {
            r0 = this;
            r0.title = r1
            return
    }

    public final void setViews(com.apple.android.music.mediaapi.models.internals.Views r1) {
            r0 = this;
            r0.views = r1
            return
    }
}
