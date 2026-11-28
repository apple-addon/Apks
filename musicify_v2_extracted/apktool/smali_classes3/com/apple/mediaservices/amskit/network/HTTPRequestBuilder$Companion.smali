.class public final Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0008\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00080\u0006H\u0087\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder$Companion;",
        "",
        "<init>",
        "()V",
        "Ljava/net/URL;",
        "url",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;",
        "",
        "block",
        "Lcom/apple/mediaservices/amskit/network/HTTPRequest;",
        "build",
        "(Ljava/net/URL;Loi/l;)Lcom/apple/mediaservices/amskit/network/HTTPRequest;",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder$Companion;-><init>()V

    return-void
.end method

.method public static synthetic build$default(Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder$Companion;Ljava/net/URL;Loi/l;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/network/HTTPRequest;
    .locals 0

    .line 1
    and-int/lit8 p0, p3, 0x2

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object p2, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder$Companion$build$1;->INSTANCE:Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder$Companion$build$1;

    .line 6
    .line 7
    :cond_0
    const-string p0, "url"

    .line 8
    .line 9
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string p0, "block"

    .line 13
    .line 14
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance p0, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;

    .line 18
    .line 19
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;-><init>(Ljava/net/URL;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p2, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;->build()Lcom/apple/mediaservices/amskit/network/HTTPRequest;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method


# virtual methods
.method public final build(Ljava/net/URL;Loi/l;)Lcom/apple/mediaservices/amskit/network/HTTPRequest;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/URL;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/network/HTTPRequest;"
        }
    .end annotation

    .line 1
    const-string p0, "url"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "block"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;

    .line 12
    .line 13
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;-><init>(Ljava/net/URL;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p2, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/HTTPRequestBuilder;->build()Lcom/apple/mediaservices/amskit/network/HTTPRequest;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
