.class public final Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0086\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options$Companion;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;",
        "invoke",
        "()Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;",
        "",
        "block",
        "build",
        "(Loi/l;)Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options$Companion;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options$Companion;->invoke$lambda$0(Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invoke$lambda$0(Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$build"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method


# virtual methods
.method public final build(Loi/l;)Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;"
        }
    .end annotation

    .line 1
    const-string p0, "block"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public final invoke()Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;
    .locals 2

    .line 1
    new-instance v0, LAa/g;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, LAa/g;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options$Companion;->build(Loi/l;)Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenService$Options;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
