.class public final Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J9\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0008\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0008H\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000e\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options$Companion;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "bag",
        "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
        "bundleInfo",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;",
        "",
        "cb",
        "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;",
        "build",
        "(Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Loi/l;)Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options$Companion;-><init>()V

    return-void
.end method

.method public static synthetic build$default(Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options$Companion;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Loi/l;ILjava/lang/Object;)Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;
    .locals 0

    .line 1
    and-int/lit8 p0, p4, 0x4

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object p3, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options$Companion$build$1;->INSTANCE:Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options$Companion$build$1;

    .line 6
    .line 7
    :cond_0
    const-string p0, "bag"

    .line 8
    .line 9
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string p0, "bundleInfo"

    .line 13
    .line 14
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string p0, "cb"

    .line 18
    .line 19
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;

    .line 23
    .line 24
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p3, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method


# virtual methods
.method public final build(Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Loi/l;)Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;"
        }
    .end annotation

    .line 1
    const-string p0, "bag"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "bundleInfo"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "cb"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance p0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;

    .line 17
    .line 18
    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p3, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Options;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method
