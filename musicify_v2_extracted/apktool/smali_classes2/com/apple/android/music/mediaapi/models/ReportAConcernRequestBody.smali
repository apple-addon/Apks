.class public final Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody$$serializer;,
        Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000f\u0008\u0007\u0018\u0000 %2\u00020\u0001:\u0002&%B5\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tBM\u0008\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000c\u0012\u001a\u0010\u000f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000c\u0018\u00010\u000e\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008\u0008\u0010\u0012J\'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR,\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000c8\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\r\u0010\u001c\u0012\u0004\u0008\u001f\u0010 \u001a\u0004\u0008\u001d\u0010\u001eR2\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000c0\u000e8\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010!\u0012\u0004\u0008$\u0010 \u001a\u0004\u0008\"\u0010#\u00a8\u0006\'"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;",
        "",
        "",
        "kind",
        "reason",
        "comments",
        "songId",
        "artistId",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
        "",
        "seen0",
        "",
        "concern",
        "",
        "contents",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/util/Map;Ljava/util/List;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;Lek/b;Ldk/e;)V",
        "write$Self",
        "Ljava/util/Map;",
        "getConcern",
        "()Ljava/util/Map;",
        "getConcern$annotations",
        "()V",
        "Ljava/util/List;",
        "getContents",
        "()Ljava/util/List;",
        "getContents$annotations",
        "Companion",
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

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody$Companion;


# instance fields
.field private final concern:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final contents:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;->Companion:Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody$Companion;

    .line 8
    .line 9
    new-instance v0, Lfk/L;

    .line 10
    .line 11
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 12
    .line 13
    invoke-direct {v0, v1, v1}, Lfk/L;-><init>(Lbk/c;Lbk/c;)V

    .line 14
    .line 15
    .line 16
    new-instance v2, Lfk/e;

    .line 17
    .line 18
    new-instance v3, Lfk/L;

    .line 19
    .line 20
    invoke-direct {v3, v1, v1}, Lfk/L;-><init>(Lbk/c;Lbk/c;)V

    .line 21
    .line 22
    .line 23
    invoke-direct {v2, v3}, Lfk/e;-><init>(Lbk/c;)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x2

    .line 27
    new-array v1, v1, [Lbk/c;

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    aput-object v0, v1, v3

    .line 31
    .line 32
    const/4 v0, 0x1

    .line 33
    aput-object v2, v1, v0

    .line 34
    .line 35
    sput-object v1, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;->$childSerializers:[Lbk/c;

    .line 36
    .line 37
    return-void
.end method

.method public synthetic constructor <init>(ILjava/util/Map;Ljava/util/List;Lfk/k0;)V
    .locals 1

    and-int/lit8 p4, p1, 0x3

    const/4 v0, 0x3

    if-ne v0, p4, :cond_0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;->concern:Ljava/util/Map;

    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;->contents:Ljava/util/List;

    return-void

    :cond_0
    sget-object p0, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody$$serializer;

    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody$$serializer;->getDescriptor()Ldk/e;

    move-result-object p0

    invoke-static {p1, v0, p0}, LJi/e;->h(IILdk/e;)V

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    const-string v0, "kind"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "reason"

    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "comments"

    invoke-static {p3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 4
    new-instance p1, Lkotlin/Pair;

    invoke-direct {p1, v1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 5
    new-instance p2, Lkotlin/Pair;

    invoke-direct {p2, v2, p3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 6
    filled-new-array {v3, p1, p2}, [Lkotlin/Pair;

    move-result-object p1

    .line 7
    invoke-static {p1}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;->concern:Ljava/util/Map;

    .line 8
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    const-string p2, "type"

    const-string p3, "id"

    if-eqz p4, :cond_0

    .line 10
    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, p3, p4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 11
    new-instance p4, Lkotlin/Pair;

    const-string v1, "songs"

    invoke-direct {p4, p2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 12
    filled-new-array {v0, p4}, [Lkotlin/Pair;

    move-result-object p4

    .line 13
    invoke-static {p4}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p4

    .line 14
    invoke-virtual {p1, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    if-eqz p5, :cond_1

    .line 15
    new-instance p4, Lkotlin/Pair;

    invoke-direct {p4, p3, p5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 16
    new-instance p3, Lkotlin/Pair;

    const-string p5, "credit-artists"

    invoke-direct {p3, p2, p5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    filled-new-array {p4, p3}, [Lkotlin/Pair;

    move-result-object p2

    .line 18
    invoke-static {p2}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p2

    .line 19
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    :cond_1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;->contents:Ljava/util/List;

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic getConcern$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getContents$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v2, v0, v1

    .line 5
    .line 6
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;->concern:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->v(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    aget-object v0, v0, v1

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;->contents:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->v(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final getConcern()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;->concern:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getContents()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;->contents:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method
