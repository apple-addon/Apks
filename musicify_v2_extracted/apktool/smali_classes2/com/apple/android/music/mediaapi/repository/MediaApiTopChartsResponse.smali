.class public final Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse$$serializer;,
        Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0018\u0008\u0007\u0018\u0000 +2\u00020\u0001:\u0002,+B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B?\u0008\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u000e\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\u0008\u0002\u0010\u000fJ\'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001\u00a2\u0006\u0004\u0008\u0016\u0010\u0017R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0007\u0010\u0019\u0012\u0004\u0008\u001e\u0010\u0003\u001a\u0004\u0008\u001a\u0010\u001b\"\u0004\u0008\u001c\u0010\u001dR*\u0010\t\u001a\u0004\u0018\u00010\u00088\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\t\u0010\u001f\u0012\u0004\u0008$\u0010\u0003\u001a\u0004\u0008 \u0010!\"\u0004\u0008\"\u0010#R0\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u000c\u0010%\u0012\u0004\u0008*\u0010\u0003\u001a\u0004\u0008&\u0010\'\"\u0004\u0008(\u0010)\u00a8\u0006-"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;",
        "",
        "<init>",
        "()V",
        "",
        "seen0",
        "Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;",
        "results",
        "Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "meta",
        "",
        "Lcom/apple/android/music/mediaapi/models/Error;",
        "errors",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILcom/apple/android/music/mediaapi/models/internals/TopChartsResult;Lcom/apple/android/music/mediaapi/models/internals/Meta;[Lcom/apple/android/music/mediaapi/models/Error;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;Lek/b;Ldk/e;)V",
        "write$Self",
        "Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;",
        "getResults",
        "()Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;",
        "setResults",
        "(Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;)V",
        "getResults$annotations",
        "Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "getMeta",
        "()Lcom/apple/android/music/mediaapi/models/internals/Meta;",
        "setMeta",
        "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V",
        "getMeta$annotations",
        "[Lcom/apple/android/music/mediaapi/models/Error;",
        "getErrors",
        "()[Lcom/apple/android/music/mediaapi/models/Error;",
        "setErrors",
        "([Lcom/apple/android/music/mediaapi/models/Error;)V",
        "getErrors$annotations",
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

.field public static final Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse$Companion;


# instance fields
.field private errors:[Lcom/apple/android/music/mediaapi/models/Error;

.field private meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

.field private results:Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse$Companion;

    .line 8
    .line 9
    new-instance v0, Lfk/i0;

    .line 10
    .line 11
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 12
    .line 13
    const-class v3, Lcom/apple/android/music/mediaapi/models/Error;

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Error$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/Error$$serializer;

    .line 20
    .line 21
    invoke-direct {v0, v2, v3}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 22
    .line 23
    .line 24
    const/4 v2, 0x3

    .line 25
    new-array v2, v2, [Lbk/c;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    aput-object v1, v2, v3

    .line 29
    .line 30
    const/4 v3, 0x1

    .line 31
    aput-object v1, v2, v3

    .line 32
    .line 33
    const/4 v1, 0x2

    .line 34
    aput-object v0, v2, v1

    .line 35
    .line 36
    sput-object v2, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->$childSerializers:[Lbk/c;

    .line 37
    .line 38
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILcom/apple/android/music/mediaapi/models/internals/TopChartsResult;Lcom/apple/android/music/mediaapi/models/internals/Meta;[Lcom/apple/android/music/mediaapi/models/Error;Lfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p5, p1, 0x1

    const/4 v0, 0x0

    if-nez p5, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->results:Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->results:Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    :goto_1
    and-int/lit8 p1, p1, 0x4

    if-nez p1, :cond_2

    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    return-void

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic getErrors$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getMeta$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getResults$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->$childSerializers:[Lbk/c;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->results:Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    :goto_0
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult$$serializer;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->results:Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    :goto_1
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 49
    .line 50
    if-eqz v1, :cond_5

    .line 51
    .line 52
    :goto_2
    const/4 v1, 0x2

    .line 53
    aget-object v0, v0, v1

    .line 54
    .line 55
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 56
    .line 57
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_5
    return-void
.end method


# virtual methods
.method public final getErrors()[Lcom/apple/android/music/mediaapi/models/Error;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getResults()Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->results:Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setErrors([Lcom/apple/android/music/mediaapi/models/Error;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->errors:[Lcom/apple/android/music/mediaapi/models/Error;

    .line 2
    .line 3
    return-void
.end method

.method public final setMeta(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->meta:Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 2
    .line 3
    return-void
.end method

.method public final setResults(Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiTopChartsResponse;->results:Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;

    .line 2
    .line 3
    return-void
.end method
