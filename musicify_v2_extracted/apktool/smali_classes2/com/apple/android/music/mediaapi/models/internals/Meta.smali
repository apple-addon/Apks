.class public final Lcom/apple/android/music/mediaapi/models/internals/Meta;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;,
        Lcom/apple/android/music/mediaapi/models/internals/Meta$Account;,
        Lcom/apple/android/music/mediaapi/models/internals/Meta$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008g\u0008\u0007\u0018\u0000 \u009d\u00012\u00020\u0001:\u0006\u009e\u0001\u009f\u0001\u009d\u0001B\u00e1\u0002\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u000c\u0012\u0010\u0008\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0012\u0008\u0002\u0010\u0012\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0011\u0012\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\u0008\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\u0008\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\u0008\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\u0016\u0008\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c\u0012\n\u0008\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\u0008\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\u0008\u0002\u0010#\u001a\u0004\u0018\u00010\u001f\u0012\n\u0008\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\n\u0008\u0002\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\u0010\u0008\u0002\u0010\'\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0011\u0012\u0010\u0008\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u0011\u0012\u0012\u0008\u0002\u0010*\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0011\u0012\n\u0008\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\n\u0008\u0002\u0010-\u001a\u0004\u0018\u00010!\u00a2\u0006\u0004\u0008.\u0010/B\u00c3\u0002\u0008\u0010\u0012\u0006\u00100\u001a\u00020!\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0010\u0010\u0012\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0011\u0012\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c\u0012\u0008\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0008\u0010\"\u001a\u0004\u0018\u00010!\u0012\u0008\u0010#\u001a\u0004\u0018\u00010\u001f\u0012\u0008\u0010%\u001a\u0004\u0018\u00010$\u0012\u0008\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\'\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0011\u0012\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u0011\u0012\u0010\u0010*\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0011\u0012\u0008\u0010,\u001a\u0004\u0018\u00010+\u0012\u0008\u0010-\u001a\u0004\u0018\u00010!\u0012\u0008\u00102\u001a\u0004\u0018\u000101\u00a2\u0006\u0004\u0008.\u00103J\'\u0010<\u001a\u0002092\u0006\u00104\u001a\u00020\u00002\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207H\u0001\u00a2\u0006\u0004\u0008:\u0010;R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010=\u001a\u0004\u0008>\u0010?R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010@\u001a\u0004\u0008A\u0010BR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010C\u001a\u0004\u0008D\u0010ER\u0019\u0010\t\u001a\u0004\u0018\u00010\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010F\u001a\u0004\u0008G\u0010HR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000b\u0010I\u001a\u0004\u0008J\u0010K\"\u0004\u0008L\u0010MR\u0019\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010N\u001a\u0004\u0008O\u0010PR*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010Q\u001a\u0004\u0008R\u0010S\"\u0004\u0008T\u0010UR,\u0010\u0012\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010V\u001a\u0004\u0008W\u0010X\"\u0004\u0008Y\u0010ZR$\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010=\u001a\u0004\u0008[\u0010?\"\u0004\u0008\\\u0010]R$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010=\u001a\u0004\u0008^\u0010?\"\u0004\u0008_\u0010]R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010`\u001a\u0004\u0008a\u0010b\"\u0004\u0008c\u0010dR$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010e\u001a\u0004\u0008f\u0010g\"\u0004\u0008h\u0010iR$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001a\u0010j\u001a\u0004\u0008k\u0010l\"\u0004\u0008m\u0010nR$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001b\u0010=\u001a\u0004\u0008o\u0010?\"\u0004\u0008p\u0010]R6\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u001e\u0010q\u0012\u0004\u0008v\u0010w\u001a\u0004\u0008r\u0010s\"\u0004\u0008t\u0010uR$\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008 \u0010x\u001a\u0004\u0008y\u0010z\"\u0004\u0008{\u0010|R&\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0014\n\u0004\u0008\"\u0010}\u001a\u0004\u0008~\u0010\u007f\"\u0006\u0008\u0080\u0001\u0010\u0081\u0001R%\u0010#\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0013\n\u0004\u0008#\u0010x\u001a\u0004\u0008#\u0010z\"\u0005\u0008\u0082\u0001\u0010|R)\u0010%\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\u0008%\u0010\u0083\u0001\u001a\u0006\u0008\u0084\u0001\u0010\u0085\u0001\"\u0006\u0008\u0086\u0001\u0010\u0087\u0001R&\u0010&\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0014\n\u0004\u0008&\u0010=\u001a\u0005\u0008\u0088\u0001\u0010?\"\u0005\u0008\u0089\u0001\u0010]R/\u0010\'\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\u0008\'\u0010\u008a\u0001\u001a\u0006\u0008\u008b\u0001\u0010\u008c\u0001\"\u0006\u0008\u008d\u0001\u0010\u008e\u0001R/\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\u0008)\u0010\u008f\u0001\u001a\u0006\u0008\u0090\u0001\u0010\u0091\u0001\"\u0006\u0008\u0092\u0001\u0010\u0093\u0001R.\u0010*\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0014\n\u0004\u0008*\u0010V\u001a\u0005\u0008\u0094\u0001\u0010X\"\u0005\u0008\u0095\u0001\u0010ZR)\u0010,\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\u0008,\u0010\u0096\u0001\u001a\u0006\u0008\u0097\u0001\u0010\u0098\u0001\"\u0006\u0008\u0099\u0001\u0010\u009a\u0001R\'\u0010-\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0015\n\u0004\u0008-\u0010}\u001a\u0005\u0008\u009b\u0001\u0010\u007f\"\u0006\u0008\u009c\u0001\u0010\u0081\u0001\u00a8\u0006\u00a0\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "Ljava/io/Serializable;",
        "",
        "editorialCard",
        "Lcom/apple/android/music/mediaapi/models/internals/Reason;",
        "reason",
        "Lcom/apple/android/music/mediaapi/models/internals/Subtitle;",
        "subtitle",
        "Lcom/apple/android/music/mediaapi/models/internals/Metrics;",
        "metrics",
        "Lcom/apple/android/music/mediaapi/models/internals/Views;",
        "views",
        "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;",
        "inflectionPoints",
        "",
        "Lcom/apple/android/music/mediaapi/models/internals/Snippet;",
        "snippets",
        "",
        "formerIds",
        "redeliveryId",
        "account",
        "Lcom/apple/android/music/mediaapi/models/internals/Contributors;",
        "contributors",
        "Lcom/apple/android/music/mediaapi/models/internals/Results;",
        "results",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "container",
        "role",
        "",
        "Lcom/apple/android/music/mediaapi/models/internals/Association;",
        "associations",
        "",
        "hasPendingCollaborators",
        "",
        "latestYear",
        "isEndOfYear",
        "Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;",
        "highlightReel",
        "title",
        "months",
        "Lcom/apple/android/music/mediaapi/models/internals/Comparison;",
        "comparisonOrder",
        "catalogIds",
        "Lcom/apple/android/music/mediaapi/models/internals/Containers;",
        "containers",
        "count",
        "<init>",
        "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lcom/apple/android/music/mediaapi/models/internals/Views;Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lcom/apple/android/music/mediaapi/models/internals/Results;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Ljava/lang/String;[Ljava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/internals/Comparison;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Containers;Ljava/lang/Integer;)V",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lcom/apple/android/music/mediaapi/models/internals/Views;Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lcom/apple/android/music/mediaapi/models/internals/Results;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Ljava/lang/String;[Ljava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/internals/Comparison;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Containers;Ljava/lang/Integer;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/internals/Meta;Lek/b;Ldk/e;)V",
        "write$Self",
        "Ljava/lang/String;",
        "getEditorialCard",
        "()Ljava/lang/String;",
        "Lcom/apple/android/music/mediaapi/models/internals/Reason;",
        "getReason",
        "()Lcom/apple/android/music/mediaapi/models/internals/Reason;",
        "Lcom/apple/android/music/mediaapi/models/internals/Subtitle;",
        "getSubtitle",
        "()Lcom/apple/android/music/mediaapi/models/internals/Subtitle;",
        "Lcom/apple/android/music/mediaapi/models/internals/Metrics;",
        "getMetrics",
        "()Lcom/apple/android/music/mediaapi/models/internals/Metrics;",
        "Lcom/apple/android/music/mediaapi/models/internals/Views;",
        "getViews",
        "()Lcom/apple/android/music/mediaapi/models/internals/Views;",
        "setViews",
        "(Lcom/apple/android/music/mediaapi/models/internals/Views;)V",
        "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;",
        "getInflectionPoints",
        "()Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;",
        "Ljava/util/List;",
        "getSnippets",
        "()Ljava/util/List;",
        "setSnippets",
        "(Ljava/util/List;)V",
        "[Ljava/lang/String;",
        "getFormerIds",
        "()[Ljava/lang/String;",
        "setFormerIds",
        "([Ljava/lang/String;)V",
        "getRedeliveryId",
        "setRedeliveryId",
        "(Ljava/lang/String;)V",
        "getAccount",
        "setAccount",
        "Lcom/apple/android/music/mediaapi/models/internals/Contributors;",
        "getContributors",
        "()Lcom/apple/android/music/mediaapi/models/internals/Contributors;",
        "setContributors",
        "(Lcom/apple/android/music/mediaapi/models/internals/Contributors;)V",
        "Lcom/apple/android/music/mediaapi/models/internals/Results;",
        "getResults",
        "()Lcom/apple/android/music/mediaapi/models/internals/Results;",
        "setResults",
        "(Lcom/apple/android/music/mediaapi/models/internals/Results;)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getContainer",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "setContainer",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "getRole",
        "setRole",
        "Ljava/util/Map;",
        "getAssociations",
        "()Ljava/util/Map;",
        "setAssociations",
        "(Ljava/util/Map;)V",
        "getAssociations$annotations",
        "()V",
        "Ljava/lang/Boolean;",
        "getHasPendingCollaborators",
        "()Ljava/lang/Boolean;",
        "setHasPendingCollaborators",
        "(Ljava/lang/Boolean;)V",
        "Ljava/lang/Integer;",
        "getLatestYear",
        "()Ljava/lang/Integer;",
        "setLatestYear",
        "(Ljava/lang/Integer;)V",
        "setEndOfYear",
        "Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;",
        "getHighlightReel",
        "()Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;",
        "setHighlightReel",
        "(Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;)V",
        "getTitle",
        "setTitle",
        "[Ljava/lang/Integer;",
        "getMonths",
        "()[Ljava/lang/Integer;",
        "setMonths",
        "([Ljava/lang/Integer;)V",
        "[Lcom/apple/android/music/mediaapi/models/internals/Comparison;",
        "getComparisonOrder",
        "()[Lcom/apple/android/music/mediaapi/models/internals/Comparison;",
        "setComparisonOrder",
        "([Lcom/apple/android/music/mediaapi/models/internals/Comparison;)V",
        "getCatalogIds",
        "setCatalogIds",
        "Lcom/apple/android/music/mediaapi/models/internals/Containers;",
        "getContainers",
        "()Lcom/apple/android/music/mediaapi/models/internals/Containers;",
        "setContainers",
        "(Lcom/apple/android/music/mediaapi/models/internals/Containers;)V",
        "getCount",
        "setCount",
        "Companion",
        "Account",
        "$serializer",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final $childSerializers:[Lbk/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lbk/c<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/internals/Meta$Companion;


# instance fields
.field private account:Ljava/lang/String;

.field private associations:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Association;",
            ">;"
        }
    .end annotation
.end field

.field private catalogIds:[Ljava/lang/String;

.field private comparisonOrder:[Lcom/apple/android/music/mediaapi/models/internals/Comparison;

.field private container:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private containers:Lcom/apple/android/music/mediaapi/models/internals/Containers;

.field private contributors:Lcom/apple/android/music/mediaapi/models/internals/Contributors;

.field private count:Ljava/lang/Integer;

.field private final editorialCard:Ljava/lang/String;

.field private formerIds:[Ljava/lang/String;

.field private hasPendingCollaborators:Ljava/lang/Boolean;

.field private highlightReel:Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;

.field private final inflectionPoints:Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;

.field private isEndOfYear:Ljava/lang/Boolean;

.field private latestYear:Ljava/lang/Integer;

.field private final metrics:Lcom/apple/android/music/mediaapi/models/internals/Metrics;

.field private months:[Ljava/lang/Integer;

.field private final reason:Lcom/apple/android/music/mediaapi/models/internals/Reason;

.field private redeliveryId:Ljava/lang/String;

.field private results:Lcom/apple/android/music/mediaapi/models/internals/Results;

.field private role:Ljava/lang/String;

.field private snippets:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/internals/Snippet;",
            ">;"
        }
    .end annotation
.end field

.field private final subtitle:Lcom/apple/android/music/mediaapi/models/internals/Subtitle;

.field private title:Ljava/lang/String;

.field private views:Lcom/apple/android/music/mediaapi/models/internals/Views;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/Meta$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Meta$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Meta$Companion;

    .line 8
    .line 9
    new-instance v0, Lfk/e;

    .line 10
    .line 11
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/Snippet$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Snippet$$serializer;

    .line 12
    .line 13
    invoke-direct {v0, v2}, Lfk/e;-><init>(Lbk/c;)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Lfk/i0;

    .line 17
    .line 18
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 19
    .line 20
    const-class v4, Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v3, v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    sget-object v6, Lfk/o0;->a:Lfk/o0;

    .line 27
    .line 28
    invoke-static {v6}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 29
    .line 30
    .line 31
    move-result-object v7

    .line 32
    invoke-direct {v2, v5, v7}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 33
    .line 34
    .line 35
    sget-object v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;->Companion:Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;

    .line 36
    .line 37
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;->serializer()Lbk/c;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    new-instance v7, Lfk/L;

    .line 42
    .line 43
    sget-object v8, Lcom/apple/android/music/mediaapi/models/internals/Association$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Association$$serializer;

    .line 44
    .line 45
    invoke-direct {v7, v6, v8}, Lfk/L;-><init>(Lbk/c;Lbk/c;)V

    .line 46
    .line 47
    .line 48
    new-instance v8, Lfk/i0;

    .line 49
    .line 50
    const-class v9, Ljava/lang/Integer;

    .line 51
    .line 52
    invoke-virtual {v3, v9}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 53
    .line 54
    .line 55
    move-result-object v9

    .line 56
    sget-object v10, Lfk/J;->a:Lfk/J;

    .line 57
    .line 58
    invoke-direct {v8, v9, v10}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 59
    .line 60
    .line 61
    new-instance v9, Lfk/i0;

    .line 62
    .line 63
    const-class v10, Lcom/apple/android/music/mediaapi/models/internals/Comparison;

    .line 64
    .line 65
    invoke-virtual {v3, v10}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 66
    .line 67
    .line 68
    move-result-object v10

    .line 69
    sget-object v11, Lcom/apple/android/music/mediaapi/models/internals/Comparison$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Comparison$$serializer;

    .line 70
    .line 71
    invoke-direct {v9, v10, v11}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 72
    .line 73
    .line 74
    new-instance v10, Lfk/i0;

    .line 75
    .line 76
    invoke-virtual {v3, v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-static {v6}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    invoke-direct {v10, v3, v4}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 85
    .line 86
    .line 87
    const/16 v3, 0x19

    .line 88
    .line 89
    new-array v3, v3, [Lbk/c;

    .line 90
    .line 91
    const/4 v4, 0x0

    .line 92
    aput-object v1, v3, v4

    .line 93
    .line 94
    const/4 v4, 0x1

    .line 95
    aput-object v1, v3, v4

    .line 96
    .line 97
    const/4 v4, 0x2

    .line 98
    aput-object v1, v3, v4

    .line 99
    .line 100
    const/4 v4, 0x3

    .line 101
    aput-object v1, v3, v4

    .line 102
    .line 103
    const/4 v4, 0x4

    .line 104
    aput-object v1, v3, v4

    .line 105
    .line 106
    const/4 v4, 0x5

    .line 107
    aput-object v1, v3, v4

    .line 108
    .line 109
    const/4 v4, 0x6

    .line 110
    aput-object v0, v3, v4

    .line 111
    .line 112
    const/4 v0, 0x7

    .line 113
    aput-object v2, v3, v0

    .line 114
    .line 115
    const/16 v0, 0x8

    .line 116
    .line 117
    aput-object v1, v3, v0

    .line 118
    .line 119
    const/16 v0, 0x9

    .line 120
    .line 121
    aput-object v1, v3, v0

    .line 122
    .line 123
    const/16 v0, 0xa

    .line 124
    .line 125
    aput-object v1, v3, v0

    .line 126
    .line 127
    const/16 v0, 0xb

    .line 128
    .line 129
    aput-object v1, v3, v0

    .line 130
    .line 131
    const/16 v0, 0xc

    .line 132
    .line 133
    aput-object v5, v3, v0

    .line 134
    .line 135
    const/16 v0, 0xd

    .line 136
    .line 137
    aput-object v1, v3, v0

    .line 138
    .line 139
    const/16 v0, 0xe

    .line 140
    .line 141
    aput-object v7, v3, v0

    .line 142
    .line 143
    const/16 v0, 0xf

    .line 144
    .line 145
    aput-object v1, v3, v0

    .line 146
    .line 147
    const/16 v0, 0x10

    .line 148
    .line 149
    aput-object v1, v3, v0

    .line 150
    .line 151
    const/16 v0, 0x11

    .line 152
    .line 153
    aput-object v1, v3, v0

    .line 154
    .line 155
    const/16 v0, 0x12

    .line 156
    .line 157
    aput-object v1, v3, v0

    .line 158
    .line 159
    const/16 v0, 0x13

    .line 160
    .line 161
    aput-object v1, v3, v0

    .line 162
    .line 163
    const/16 v0, 0x14

    .line 164
    .line 165
    aput-object v8, v3, v0

    .line 166
    .line 167
    const/16 v0, 0x15

    .line 168
    .line 169
    aput-object v9, v3, v0

    .line 170
    .line 171
    const/16 v0, 0x16

    .line 172
    .line 173
    aput-object v10, v3, v0

    .line 174
    .line 175
    const/16 v0, 0x17

    .line 176
    .line 177
    aput-object v1, v3, v0

    .line 178
    .line 179
    const/16 v0, 0x18

    .line 180
    .line 181
    aput-object v1, v3, v0

    .line 182
    .line 183
    sput-object v3, Lcom/apple/android/music/mediaapi/models/internals/Meta;->$childSerializers:[Lbk/c;

    .line 184
    .line 185
    return-void
.end method

.method public constructor <init>()V
    .locals 28

    .line 1
    const v26, 0x1ffffff

    const/16 v27, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-object/from16 v0, p0

    invoke-direct/range {v0 .. v27}, Lcom/apple/android/music/mediaapi/models/internals/Meta;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lcom/apple/android/music/mediaapi/models/internals/Views;Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lcom/apple/android/music/mediaapi/models/internals/Results;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Ljava/lang/String;[Ljava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/internals/Comparison;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Containers;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lcom/apple/android/music/mediaapi/models/internals/Views;Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lcom/apple/android/music/mediaapi/models/internals/Results;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Ljava/lang/String;[Ljava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/internals/Comparison;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Containers;Ljava/lang/Integer;Lfk/k0;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x0

    if-nez v0, :cond_0

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->editorialCard:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->editorialCard:Ljava/lang/String;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->reason:Lcom/apple/android/music/mediaapi/models/internals/Reason;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->reason:Lcom/apple/android/music/mediaapi/models/internals/Reason;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->subtitle:Lcom/apple/android/music/mediaapi/models/internals/Subtitle;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->subtitle:Lcom/apple/android/music/mediaapi/models/internals/Subtitle;

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->metrics:Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    goto :goto_3

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->metrics:Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    :goto_3
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->views:Lcom/apple/android/music/mediaapi/models/internals/Views;

    goto :goto_4

    :cond_4
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->views:Lcom/apple/android/music/mediaapi/models/internals/Views;

    :goto_4
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->inflectionPoints:Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;

    goto :goto_5

    :cond_5
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->inflectionPoints:Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;

    :goto_5
    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_6

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->snippets:Ljava/util/List;

    goto :goto_6

    :cond_6
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->snippets:Ljava/util/List;

    :goto_6
    and-int/lit16 p2, p1, 0x80

    if-nez p2, :cond_7

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->formerIds:[Ljava/lang/String;

    goto :goto_7

    :cond_7
    iput-object p9, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->formerIds:[Ljava/lang/String;

    :goto_7
    and-int/lit16 p2, p1, 0x100

    if-nez p2, :cond_8

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->redeliveryId:Ljava/lang/String;

    goto :goto_8

    :cond_8
    iput-object p10, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->redeliveryId:Ljava/lang/String;

    :goto_8
    and-int/lit16 p2, p1, 0x200

    if-nez p2, :cond_9

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->account:Ljava/lang/String;

    goto :goto_9

    :cond_9
    iput-object p11, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->account:Ljava/lang/String;

    :goto_9
    and-int/lit16 p2, p1, 0x400

    if-nez p2, :cond_a

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->contributors:Lcom/apple/android/music/mediaapi/models/internals/Contributors;

    goto :goto_a

    :cond_a
    iput-object p12, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->contributors:Lcom/apple/android/music/mediaapi/models/internals/Contributors;

    :goto_a
    and-int/lit16 p2, p1, 0x800

    if-nez p2, :cond_b

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->results:Lcom/apple/android/music/mediaapi/models/internals/Results;

    goto :goto_b

    :cond_b
    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->results:Lcom/apple/android/music/mediaapi/models/internals/Results;

    :goto_b
    and-int/lit16 p2, p1, 0x1000

    if-nez p2, :cond_c

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->container:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    goto :goto_c

    :cond_c
    move-object/from16 p2, p14

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->container:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    :goto_c
    and-int/lit16 p2, p1, 0x2000

    if-nez p2, :cond_d

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->role:Ljava/lang/String;

    goto :goto_d

    :cond_d
    move-object/from16 p2, p15

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->role:Ljava/lang/String;

    :goto_d
    and-int/lit16 p2, p1, 0x4000

    if-nez p2, :cond_e

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->associations:Ljava/util/Map;

    goto :goto_e

    :cond_e
    move-object/from16 p2, p16

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->associations:Ljava/util/Map;

    :goto_e
    const p2, 0x8000

    and-int/2addr p2, p1

    if-nez p2, :cond_f

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->hasPendingCollaborators:Ljava/lang/Boolean;

    goto :goto_f

    :cond_f
    move-object/from16 p2, p17

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->hasPendingCollaborators:Ljava/lang/Boolean;

    :goto_f
    const/high16 p2, 0x10000

    and-int/2addr p2, p1

    if-nez p2, :cond_10

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->latestYear:Ljava/lang/Integer;

    goto :goto_10

    :cond_10
    move-object/from16 p2, p18

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->latestYear:Ljava/lang/Integer;

    :goto_10
    const/high16 p2, 0x20000

    and-int/2addr p2, p1

    if-nez p2, :cond_11

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->isEndOfYear:Ljava/lang/Boolean;

    goto :goto_11

    :cond_11
    move-object/from16 p2, p19

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->isEndOfYear:Ljava/lang/Boolean;

    :goto_11
    const/high16 p2, 0x40000

    and-int/2addr p2, p1

    if-nez p2, :cond_12

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->highlightReel:Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;

    goto :goto_12

    :cond_12
    move-object/from16 p2, p20

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->highlightReel:Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;

    :goto_12
    const/high16 p2, 0x80000

    and-int/2addr p2, p1

    if-nez p2, :cond_13

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->title:Ljava/lang/String;

    goto :goto_13

    :cond_13
    move-object/from16 p2, p21

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->title:Ljava/lang/String;

    :goto_13
    const/high16 p2, 0x100000

    and-int/2addr p2, p1

    if-nez p2, :cond_14

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->months:[Ljava/lang/Integer;

    goto :goto_14

    :cond_14
    move-object/from16 p2, p22

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->months:[Ljava/lang/Integer;

    :goto_14
    const/high16 p2, 0x200000

    and-int/2addr p2, p1

    if-nez p2, :cond_15

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->comparisonOrder:[Lcom/apple/android/music/mediaapi/models/internals/Comparison;

    goto :goto_15

    :cond_15
    move-object/from16 p2, p23

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->comparisonOrder:[Lcom/apple/android/music/mediaapi/models/internals/Comparison;

    :goto_15
    const/high16 p2, 0x400000

    and-int/2addr p2, p1

    if-nez p2, :cond_16

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->catalogIds:[Ljava/lang/String;

    goto :goto_16

    :cond_16
    move-object/from16 p2, p24

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->catalogIds:[Ljava/lang/String;

    :goto_16
    const/high16 p2, 0x800000

    and-int/2addr p2, p1

    if-nez p2, :cond_17

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->containers:Lcom/apple/android/music/mediaapi/models/internals/Containers;

    goto :goto_17

    :cond_17
    move-object/from16 p2, p25

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->containers:Lcom/apple/android/music/mediaapi/models/internals/Containers;

    :goto_17
    const/high16 p2, 0x1000000

    and-int/2addr p1, p2

    if-nez p1, :cond_18

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->count:Ljava/lang/Integer;

    return-void

    :cond_18
    move-object/from16 p1, p26

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->count:Ljava/lang/Integer;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lcom/apple/android/music/mediaapi/models/internals/Views;Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lcom/apple/android/music/mediaapi/models/internals/Results;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Ljava/lang/String;[Ljava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/internals/Comparison;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Containers;Ljava/lang/Integer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Reason;",
            "Lcom/apple/android/music/mediaapi/models/internals/Subtitle;",
            "Lcom/apple/android/music/mediaapi/models/internals/Metrics;",
            "Lcom/apple/android/music/mediaapi/models/internals/Views;",
            "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/internals/Snippet;",
            ">;[",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Contributors;",
            "Lcom/apple/android/music/mediaapi/models/internals/Results;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Association;",
            ">;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            "Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Integer;",
            "[",
            "Lcom/apple/android/music/mediaapi/models/internals/Comparison;",
            "[",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Containers;",
            "Ljava/lang/Integer;",
            ")V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->editorialCard:Ljava/lang/String;

    .line 5
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->reason:Lcom/apple/android/music/mediaapi/models/internals/Reason;

    .line 6
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->subtitle:Lcom/apple/android/music/mediaapi/models/internals/Subtitle;

    .line 7
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->metrics:Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 8
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->views:Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 9
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->inflectionPoints:Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;

    .line 10
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->snippets:Ljava/util/List;

    .line 11
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->formerIds:[Ljava/lang/String;

    .line 12
    iput-object p9, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->redeliveryId:Ljava/lang/String;

    .line 13
    iput-object p10, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->account:Ljava/lang/String;

    .line 14
    iput-object p11, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->contributors:Lcom/apple/android/music/mediaapi/models/internals/Contributors;

    .line 15
    iput-object p12, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->results:Lcom/apple/android/music/mediaapi/models/internals/Results;

    .line 16
    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->container:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 17
    iput-object p14, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->role:Ljava/lang/String;

    .line 18
    iput-object p15, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->associations:Ljava/util/Map;

    move-object/from16 p1, p16

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->hasPendingCollaborators:Ljava/lang/Boolean;

    move-object/from16 p1, p17

    .line 20
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->latestYear:Ljava/lang/Integer;

    move-object/from16 p1, p18

    .line 21
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->isEndOfYear:Ljava/lang/Boolean;

    move-object/from16 p1, p19

    .line 22
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->highlightReel:Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;

    move-object/from16 p1, p20

    .line 23
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->title:Ljava/lang/String;

    move-object/from16 p1, p21

    .line 24
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->months:[Ljava/lang/Integer;

    move-object/from16 p1, p22

    .line 25
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->comparisonOrder:[Lcom/apple/android/music/mediaapi/models/internals/Comparison;

    move-object/from16 p1, p23

    .line 26
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->catalogIds:[Ljava/lang/String;

    move-object/from16 p1, p24

    .line 27
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->containers:Lcom/apple/android/music/mediaapi/models/internals/Containers;

    move-object/from16 p1, p25

    .line 28
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->count:Ljava/lang/Integer;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lcom/apple/android/music/mediaapi/models/internals/Views;Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lcom/apple/android/music/mediaapi/models/internals/Results;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Ljava/lang/String;[Ljava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/internals/Comparison;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Containers;Ljava/lang/Integer;ILkotlin/jvm/internal/g;)V
    .locals 26

    move/from16 v0, p26

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    move-object/from16 v1, p1

    :goto_0
    and-int/lit8 v3, v0, 0x2

    if-eqz v3, :cond_1

    const/4 v3, 0x0

    goto :goto_1

    :cond_1
    move-object/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v0, 0x4

    if-eqz v4, :cond_2

    const/4 v4, 0x0

    goto :goto_2

    :cond_2
    move-object/from16 v4, p3

    :goto_2
    and-int/lit8 v5, v0, 0x8

    if-eqz v5, :cond_3

    const/4 v5, 0x0

    goto :goto_3

    :cond_3
    move-object/from16 v5, p4

    :goto_3
    and-int/lit8 v6, v0, 0x10

    if-eqz v6, :cond_4

    const/4 v6, 0x0

    goto :goto_4

    :cond_4
    move-object/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v0, 0x20

    if-eqz v7, :cond_5

    const/4 v7, 0x0

    goto :goto_5

    :cond_5
    move-object/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v0, 0x40

    if-eqz v8, :cond_6

    const/4 v8, 0x0

    goto :goto_6

    :cond_6
    move-object/from16 v8, p7

    :goto_6
    and-int/lit16 v9, v0, 0x80

    if-eqz v9, :cond_7

    const/4 v9, 0x0

    goto :goto_7

    :cond_7
    move-object/from16 v9, p8

    :goto_7
    and-int/lit16 v10, v0, 0x100

    if-eqz v10, :cond_8

    const/4 v10, 0x0

    goto :goto_8

    :cond_8
    move-object/from16 v10, p9

    :goto_8
    and-int/lit16 v11, v0, 0x200

    if-eqz v11, :cond_9

    const/4 v11, 0x0

    goto :goto_9

    :cond_9
    move-object/from16 v11, p10

    :goto_9
    and-int/lit16 v12, v0, 0x400

    if-eqz v12, :cond_a

    const/4 v12, 0x0

    goto :goto_a

    :cond_a
    move-object/from16 v12, p11

    :goto_a
    and-int/lit16 v13, v0, 0x800

    if-eqz v13, :cond_b

    const/4 v13, 0x0

    goto :goto_b

    :cond_b
    move-object/from16 v13, p12

    :goto_b
    and-int/lit16 v14, v0, 0x1000

    if-eqz v14, :cond_c

    const/4 v14, 0x0

    goto :goto_c

    :cond_c
    move-object/from16 v14, p13

    :goto_c
    and-int/lit16 v15, v0, 0x2000

    if-eqz v15, :cond_d

    const/4 v15, 0x0

    goto :goto_d

    :cond_d
    move-object/from16 v15, p14

    :goto_d
    and-int/lit16 v2, v0, 0x4000

    if-eqz v2, :cond_e

    const/4 v2, 0x0

    goto :goto_e

    :cond_e
    move-object/from16 v2, p15

    :goto_e
    const v16, 0x8000

    and-int v16, v0, v16

    if-eqz v16, :cond_f

    const/16 v16, 0x0

    goto :goto_f

    :cond_f
    move-object/from16 v16, p16

    :goto_f
    const/high16 v17, 0x10000

    and-int v17, v0, v17

    if-eqz v17, :cond_10

    const/16 v17, 0x0

    goto :goto_10

    :cond_10
    move-object/from16 v17, p17

    :goto_10
    const/high16 v18, 0x20000

    and-int v18, v0, v18

    if-eqz v18, :cond_11

    const/16 v18, 0x0

    goto :goto_11

    :cond_11
    move-object/from16 v18, p18

    :goto_11
    const/high16 v19, 0x40000

    and-int v19, v0, v19

    if-eqz v19, :cond_12

    const/16 v19, 0x0

    goto :goto_12

    :cond_12
    move-object/from16 v19, p19

    :goto_12
    const/high16 v20, 0x80000

    and-int v20, v0, v20

    if-eqz v20, :cond_13

    const/16 v20, 0x0

    goto :goto_13

    :cond_13
    move-object/from16 v20, p20

    :goto_13
    const/high16 v21, 0x100000

    and-int v21, v0, v21

    if-eqz v21, :cond_14

    const/16 v21, 0x0

    goto :goto_14

    :cond_14
    move-object/from16 v21, p21

    :goto_14
    const/high16 v22, 0x200000

    and-int v22, v0, v22

    if-eqz v22, :cond_15

    const/16 v22, 0x0

    goto :goto_15

    :cond_15
    move-object/from16 v22, p22

    :goto_15
    const/high16 v23, 0x400000

    and-int v23, v0, v23

    if-eqz v23, :cond_16

    const/16 v23, 0x0

    goto :goto_16

    :cond_16
    move-object/from16 v23, p23

    :goto_16
    const/high16 v24, 0x800000

    and-int v24, v0, v24

    if-eqz v24, :cond_17

    const/16 v24, 0x0

    goto :goto_17

    :cond_17
    move-object/from16 v24, p24

    :goto_17
    const/high16 v25, 0x1000000

    and-int v0, v0, v25

    if-eqz v0, :cond_18

    const/16 p26, 0x0

    :goto_18
    move-object/from16 p1, p0

    move-object/from16 p2, v1

    move-object/from16 p16, v2

    move-object/from16 p3, v3

    move-object/from16 p4, v4

    move-object/from16 p5, v5

    move-object/from16 p6, v6

    move-object/from16 p7, v7

    move-object/from16 p8, v8

    move-object/from16 p9, v9

    move-object/from16 p10, v10

    move-object/from16 p11, v11

    move-object/from16 p12, v12

    move-object/from16 p13, v13

    move-object/from16 p14, v14

    move-object/from16 p15, v15

    move-object/from16 p17, v16

    move-object/from16 p18, v17

    move-object/from16 p19, v18

    move-object/from16 p20, v19

    move-object/from16 p21, v20

    move-object/from16 p22, v21

    move-object/from16 p23, v22

    move-object/from16 p24, v23

    move-object/from16 p25, v24

    goto :goto_19

    :cond_18
    move-object/from16 p26, p25

    goto :goto_18

    .line 29
    :goto_19
    invoke-direct/range {p1 .. p26}, Lcom/apple/android/music/mediaapi/models/internals/Meta;-><init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Reason;Lcom/apple/android/music/mediaapi/models/internals/Subtitle;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lcom/apple/android/music/mediaapi/models/internals/Views;Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Ljava/util/List;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Contributors;Lcom/apple/android/music/mediaapi/models/internals/Results;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;Ljava/lang/String;[Ljava/lang/Integer;[Lcom/apple/android/music/mediaapi/models/internals/Comparison;[Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Containers;Ljava/lang/Integer;)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic getAssociations$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/internals/Meta;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->editorialCard:Ljava/lang/String;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    :goto_0
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->editorialCard:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->reason:Lcom/apple/android/music/mediaapi/models/internals/Reason;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    :goto_1
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Reason$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Reason$$serializer;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->reason:Lcom/apple/android/music/mediaapi/models/internals/Reason;

    .line 36
    .line 37
    const/4 v3, 0x1

    .line 38
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_4

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->subtitle:Lcom/apple/android/music/mediaapi/models/internals/Subtitle;

    .line 49
    .line 50
    if-eqz v1, :cond_5

    .line 51
    .line 52
    :goto_2
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Subtitle$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Subtitle$$serializer;

    .line 53
    .line 54
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->subtitle:Lcom/apple/android/music/mediaapi/models/internals/Subtitle;

    .line 55
    .line 56
    const/4 v3, 0x2

    .line 57
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_6

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->metrics:Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 68
    .line 69
    if-eqz v1, :cond_7

    .line 70
    .line 71
    :goto_3
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Metrics$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Metrics$$serializer;

    .line 72
    .line 73
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->metrics:Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 74
    .line 75
    const/4 v3, 0x3

    .line 76
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_8

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->views:Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 87
    .line 88
    if-eqz v1, :cond_9

    .line 89
    .line 90
    :goto_4
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Views$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Views$$serializer;

    .line 91
    .line 92
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->views:Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 93
    .line 94
    const/4 v3, 0x4

    .line 95
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-eqz v1, :cond_a

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_a
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->inflectionPoints:Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;

    .line 106
    .line 107
    if-eqz v1, :cond_b

    .line 108
    .line 109
    :goto_5
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints$$serializer;

    .line 110
    .line 111
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->inflectionPoints:Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;

    .line 112
    .line 113
    const/4 v3, 0x5

    .line 114
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-eqz v1, :cond_c

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_c
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->snippets:Ljava/util/List;

    .line 125
    .line 126
    if-eqz v1, :cond_d

    .line 127
    .line 128
    :goto_6
    const/4 v1, 0x6

    .line 129
    aget-object v2, v0, v1

    .line 130
    .line 131
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->snippets:Ljava/util/List;

    .line 132
    .line 133
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    :cond_d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-eqz v1, :cond_e

    .line 141
    .line 142
    goto :goto_7

    .line 143
    :cond_e
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->formerIds:[Ljava/lang/String;

    .line 144
    .line 145
    if-eqz v1, :cond_f

    .line 146
    .line 147
    :goto_7
    const/4 v1, 0x7

    .line 148
    aget-object v2, v0, v1

    .line 149
    .line 150
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->formerIds:[Ljava/lang/String;

    .line 151
    .line 152
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    :cond_f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    if-eqz v1, :cond_10

    .line 160
    .line 161
    goto :goto_8

    .line 162
    :cond_10
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->redeliveryId:Ljava/lang/String;

    .line 163
    .line 164
    if-eqz v1, :cond_11

    .line 165
    .line 166
    :goto_8
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 167
    .line 168
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->redeliveryId:Ljava/lang/String;

    .line 169
    .line 170
    const/16 v3, 0x8

    .line 171
    .line 172
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    :cond_11
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    if-eqz v1, :cond_12

    .line 180
    .line 181
    goto :goto_9

    .line 182
    :cond_12
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->account:Ljava/lang/String;

    .line 183
    .line 184
    if-eqz v1, :cond_13

    .line 185
    .line 186
    :goto_9
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 187
    .line 188
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->account:Ljava/lang/String;

    .line 189
    .line 190
    const/16 v3, 0x9

    .line 191
    .line 192
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    :cond_13
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    if-eqz v1, :cond_14

    .line 200
    .line 201
    goto :goto_a

    .line 202
    :cond_14
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->contributors:Lcom/apple/android/music/mediaapi/models/internals/Contributors;

    .line 203
    .line 204
    if-eqz v1, :cond_15

    .line 205
    .line 206
    :goto_a
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Contributors$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Contributors$$serializer;

    .line 207
    .line 208
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->contributors:Lcom/apple/android/music/mediaapi/models/internals/Contributors;

    .line 209
    .line 210
    const/16 v3, 0xa

    .line 211
    .line 212
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    :cond_15
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    if-eqz v1, :cond_16

    .line 220
    .line 221
    goto :goto_b

    .line 222
    :cond_16
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->results:Lcom/apple/android/music/mediaapi/models/internals/Results;

    .line 223
    .line 224
    if-eqz v1, :cond_17

    .line 225
    .line 226
    :goto_b
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Results$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Results$$serializer;

    .line 227
    .line 228
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->results:Lcom/apple/android/music/mediaapi/models/internals/Results;

    .line 229
    .line 230
    const/16 v3, 0xb

    .line 231
    .line 232
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    :cond_17
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    if-eqz v1, :cond_18

    .line 240
    .line 241
    goto :goto_c

    .line 242
    :cond_18
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->container:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 243
    .line 244
    if-eqz v1, :cond_19

    .line 245
    .line 246
    :goto_c
    const/16 v1, 0xc

    .line 247
    .line 248
    aget-object v2, v0, v1

    .line 249
    .line 250
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->container:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 251
    .line 252
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    :cond_19
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 256
    .line 257
    .line 258
    move-result v1

    .line 259
    if-eqz v1, :cond_1a

    .line 260
    .line 261
    goto :goto_d

    .line 262
    :cond_1a
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->role:Ljava/lang/String;

    .line 263
    .line 264
    if-eqz v1, :cond_1b

    .line 265
    .line 266
    :goto_d
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 267
    .line 268
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->role:Ljava/lang/String;

    .line 269
    .line 270
    const/16 v3, 0xd

    .line 271
    .line 272
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 273
    .line 274
    .line 275
    :cond_1b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 276
    .line 277
    .line 278
    move-result v1

    .line 279
    if-eqz v1, :cond_1c

    .line 280
    .line 281
    goto :goto_e

    .line 282
    :cond_1c
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->associations:Ljava/util/Map;

    .line 283
    .line 284
    if-eqz v1, :cond_1d

    .line 285
    .line 286
    :goto_e
    const/16 v1, 0xe

    .line 287
    .line 288
    aget-object v2, v0, v1

    .line 289
    .line 290
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->associations:Ljava/util/Map;

    .line 291
    .line 292
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 293
    .line 294
    .line 295
    :cond_1d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 296
    .line 297
    .line 298
    move-result v1

    .line 299
    if-eqz v1, :cond_1e

    .line 300
    .line 301
    goto :goto_f

    .line 302
    :cond_1e
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->hasPendingCollaborators:Ljava/lang/Boolean;

    .line 303
    .line 304
    if-eqz v1, :cond_1f

    .line 305
    .line 306
    :goto_f
    sget-object v1, Lfk/h;->a:Lfk/h;

    .line 307
    .line 308
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->hasPendingCollaborators:Ljava/lang/Boolean;

    .line 309
    .line 310
    const/16 v3, 0xf

    .line 311
    .line 312
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 313
    .line 314
    .line 315
    :cond_1f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 316
    .line 317
    .line 318
    move-result v1

    .line 319
    if-eqz v1, :cond_20

    .line 320
    .line 321
    goto :goto_10

    .line 322
    :cond_20
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->latestYear:Ljava/lang/Integer;

    .line 323
    .line 324
    if-eqz v1, :cond_21

    .line 325
    .line 326
    :goto_10
    sget-object v1, Lfk/J;->a:Lfk/J;

    .line 327
    .line 328
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->latestYear:Ljava/lang/Integer;

    .line 329
    .line 330
    const/16 v3, 0x10

    .line 331
    .line 332
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 333
    .line 334
    .line 335
    :cond_21
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 336
    .line 337
    .line 338
    move-result v1

    .line 339
    if-eqz v1, :cond_22

    .line 340
    .line 341
    goto :goto_11

    .line 342
    :cond_22
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->isEndOfYear:Ljava/lang/Boolean;

    .line 343
    .line 344
    if-eqz v1, :cond_23

    .line 345
    .line 346
    :goto_11
    sget-object v1, Lfk/h;->a:Lfk/h;

    .line 347
    .line 348
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->isEndOfYear:Ljava/lang/Boolean;

    .line 349
    .line 350
    const/16 v3, 0x11

    .line 351
    .line 352
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 353
    .line 354
    .line 355
    :cond_23
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 356
    .line 357
    .line 358
    move-result v1

    .line 359
    if-eqz v1, :cond_24

    .line 360
    .line 361
    goto :goto_12

    .line 362
    :cond_24
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->highlightReel:Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;

    .line 363
    .line 364
    if-eqz v1, :cond_25

    .line 365
    .line 366
    :goto_12
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/HighlightReel$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/HighlightReel$$serializer;

    .line 367
    .line 368
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->highlightReel:Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;

    .line 369
    .line 370
    const/16 v3, 0x12

    .line 371
    .line 372
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 373
    .line 374
    .line 375
    :cond_25
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 376
    .line 377
    .line 378
    move-result v1

    .line 379
    if-eqz v1, :cond_26

    .line 380
    .line 381
    goto :goto_13

    .line 382
    :cond_26
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->title:Ljava/lang/String;

    .line 383
    .line 384
    if-eqz v1, :cond_27

    .line 385
    .line 386
    :goto_13
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 387
    .line 388
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->title:Ljava/lang/String;

    .line 389
    .line 390
    const/16 v3, 0x13

    .line 391
    .line 392
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    :cond_27
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 396
    .line 397
    .line 398
    move-result v1

    .line 399
    if-eqz v1, :cond_28

    .line 400
    .line 401
    goto :goto_14

    .line 402
    :cond_28
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->months:[Ljava/lang/Integer;

    .line 403
    .line 404
    if-eqz v1, :cond_29

    .line 405
    .line 406
    :goto_14
    const/16 v1, 0x14

    .line 407
    .line 408
    aget-object v2, v0, v1

    .line 409
    .line 410
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->months:[Ljava/lang/Integer;

    .line 411
    .line 412
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 413
    .line 414
    .line 415
    :cond_29
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 416
    .line 417
    .line 418
    move-result v1

    .line 419
    if-eqz v1, :cond_2a

    .line 420
    .line 421
    goto :goto_15

    .line 422
    :cond_2a
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->comparisonOrder:[Lcom/apple/android/music/mediaapi/models/internals/Comparison;

    .line 423
    .line 424
    if-eqz v1, :cond_2b

    .line 425
    .line 426
    :goto_15
    const/16 v1, 0x15

    .line 427
    .line 428
    aget-object v2, v0, v1

    .line 429
    .line 430
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->comparisonOrder:[Lcom/apple/android/music/mediaapi/models/internals/Comparison;

    .line 431
    .line 432
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 433
    .line 434
    .line 435
    :cond_2b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 436
    .line 437
    .line 438
    move-result v1

    .line 439
    if-eqz v1, :cond_2c

    .line 440
    .line 441
    goto :goto_16

    .line 442
    :cond_2c
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->catalogIds:[Ljava/lang/String;

    .line 443
    .line 444
    if-eqz v1, :cond_2d

    .line 445
    .line 446
    :goto_16
    const/16 v1, 0x16

    .line 447
    .line 448
    aget-object v0, v0, v1

    .line 449
    .line 450
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->catalogIds:[Ljava/lang/String;

    .line 451
    .line 452
    invoke-interface {p1, p2, v1, v0, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 453
    .line 454
    .line 455
    :cond_2d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 456
    .line 457
    .line 458
    move-result v0

    .line 459
    if-eqz v0, :cond_2e

    .line 460
    .line 461
    goto :goto_17

    .line 462
    :cond_2e
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->containers:Lcom/apple/android/music/mediaapi/models/internals/Containers;

    .line 463
    .line 464
    if-eqz v0, :cond_2f

    .line 465
    .line 466
    :goto_17
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Containers$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Containers$$serializer;

    .line 467
    .line 468
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->containers:Lcom/apple/android/music/mediaapi/models/internals/Containers;

    .line 469
    .line 470
    const/16 v2, 0x17

    .line 471
    .line 472
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 473
    .line 474
    .line 475
    :cond_2f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 476
    .line 477
    .line 478
    move-result v0

    .line 479
    if-eqz v0, :cond_30

    .line 480
    .line 481
    goto :goto_18

    .line 482
    :cond_30
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->count:Ljava/lang/Integer;

    .line 483
    .line 484
    if-eqz v0, :cond_31

    .line 485
    .line 486
    :goto_18
    sget-object v0, Lfk/J;->a:Lfk/J;

    .line 487
    .line 488
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->count:Ljava/lang/Integer;

    .line 489
    .line 490
    const/16 v1, 0x18

    .line 491
    .line 492
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 493
    .line 494
    .line 495
    :cond_31
    return-void
.end method


# virtual methods
.method public final getAccount()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->account:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAssociations()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Association;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->associations:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCatalogIds()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->catalogIds:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getComparisonOrder()[Lcom/apple/android/music/mediaapi/models/internals/Comparison;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->comparisonOrder:[Lcom/apple/android/music/mediaapi/models/internals/Comparison;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->container:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getContainers()Lcom/apple/android/music/mediaapi/models/internals/Containers;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->containers:Lcom/apple/android/music/mediaapi/models/internals/Containers;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getContributors()Lcom/apple/android/music/mediaapi/models/internals/Contributors;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->contributors:Lcom/apple/android/music/mediaapi/models/internals/Contributors;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCount()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->count:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEditorialCard()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->editorialCard:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFormerIds()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->formerIds:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHasPendingCollaborators()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->hasPendingCollaborators:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHighlightReel()Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->highlightReel:Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getInflectionPoints()Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->inflectionPoints:Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLatestYear()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->latestYear:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->metrics:Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMonths()[Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->months:[Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getReason()Lcom/apple/android/music/mediaapi/models/internals/Reason;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->reason:Lcom/apple/android/music/mediaapi/models/internals/Reason;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRedeliveryId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->redeliveryId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getResults()Lcom/apple/android/music/mediaapi/models/internals/Results;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->results:Lcom/apple/android/music/mediaapi/models/internals/Results;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRole()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->role:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSnippets()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/internals/Snippet;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->snippets:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSubtitle()Lcom/apple/android/music/mediaapi/models/internals/Subtitle;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->subtitle:Lcom/apple/android/music/mediaapi/models/internals/Subtitle;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getViews()Lcom/apple/android/music/mediaapi/models/internals/Views;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->views:Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isEndOfYear()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->isEndOfYear:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setAccount(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->account:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setAssociations(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Association;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->associations:Ljava/util/Map;

    .line 2
    .line 3
    return-void
.end method

.method public final setCatalogIds([Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->catalogIds:[Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setComparisonOrder([Lcom/apple/android/music/mediaapi/models/internals/Comparison;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->comparisonOrder:[Lcom/apple/android/music/mediaapi/models/internals/Comparison;

    .line 2
    .line 3
    return-void
.end method

.method public final setContainer(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->container:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public final setContainers(Lcom/apple/android/music/mediaapi/models/internals/Containers;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->containers:Lcom/apple/android/music/mediaapi/models/internals/Containers;

    .line 2
    .line 3
    return-void
.end method

.method public final setContributors(Lcom/apple/android/music/mediaapi/models/internals/Contributors;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->contributors:Lcom/apple/android/music/mediaapi/models/internals/Contributors;

    .line 2
    .line 3
    return-void
.end method

.method public final setCount(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->count:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public final setEndOfYear(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->isEndOfYear:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public final setFormerIds([Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->formerIds:[Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setHasPendingCollaborators(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->hasPendingCollaborators:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public final setHighlightReel(Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->highlightReel:Lcom/apple/android/music/mediaapi/models/internals/HighlightReel;

    .line 2
    .line 3
    return-void
.end method

.method public final setLatestYear(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->latestYear:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public final setMonths([Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->months:[Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public final setRedeliveryId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->redeliveryId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setResults(Lcom/apple/android/music/mediaapi/models/internals/Results;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->results:Lcom/apple/android/music/mediaapi/models/internals/Results;

    .line 2
    .line 3
    return-void
.end method

.method public final setRole(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->role:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setSnippets(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/internals/Snippet;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->snippets:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public final setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setViews(Lcom/apple/android/music/mediaapi/models/internals/Views;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Meta;->views:Lcom/apple/android/music/mediaapi/models/internals/Views;

    .line 2
    .line 3
    return-void
.end method
