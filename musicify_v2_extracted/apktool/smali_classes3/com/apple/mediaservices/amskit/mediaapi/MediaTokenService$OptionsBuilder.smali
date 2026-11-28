.class public final Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OptionsBuilder"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0008\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0004\u0010\u0006J\u0008\u0010\u0016\u001a\u00020\u0017H\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000RH\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\u00082\u0018\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\u00088G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u000fR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00108G@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;",
        "",
        "nativeOptionsBuilder",
        "Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;)V",
        "()V",
        "value",
        "",
        "Lkotlin/Pair;",
        "",
        "additionalQueryParams",
        "getAdditionalQueryParams",
        "()Ljava/util/List;",
        "setAdditionalQueryParams",
        "(Ljava/util/List;)V",
        "",
        "forceRefresh",
        "getForceRefresh",
        "()Z",
        "setForceRefresh",
        "(Z)V",
        "build",
        "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 3
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;

    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;-><init>()V

    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;)V

    return-void
.end method

.method private constructor <init>(Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;

    return-void
.end method


# virtual methods
.method public final build()Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;->build()Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptions;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "build(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;-><init>(Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptions;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final getAdditionalQueryParams()Ljava/util/List;
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final getForceRefresh()Z
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    new-instance p0, Lai/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lai/o;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p0
.end method

.method public final setAdditionalQueryParams(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;

    .line 7
    .line 8
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/QueryParams;->Companion:Lcom/apple/mediaservices/amskit/bindings/QueryParams$Companion;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/QueryParams$Companion;->fromPairs(Ljava/lang/Iterable;)Lcom/apple/mediaservices/amskit/bindings/QueryParams;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;->withAdditionalQueryParams(Lcom/apple/mediaservices/amskit/bindings/QueryParams;)Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final setForceRefresh(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;->nativeOptionsBuilder:Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;->withForceRefresh(Z)Lcom/apple/mediaservices/amskit/bindings/MediaTokenServiceOptionsBuilder;

    .line 4
    .line 5
    .line 6
    return-void
.end method
