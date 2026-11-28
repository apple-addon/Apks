.class public final Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/purchase/PurchaseTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Options"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 02\u00020\u0001:\u00010B\u0019\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0008\u001a\u0004\u0008\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000e8F\u00a2\u0006\u0006\u001a\u0004\u0008\u000f\u0010\u0010R#\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00130\u00128F\u00a2\u0006\u0006\u001a\u0004\u0008\u0015\u0010\u0016R\u0011\u0010\u001b\u001a\u00020\u00188F\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u001aR\u0011\u0010\u001f\u001a\u00020\u001c8F\u00a2\u0006\u0006\u001a\u0004\u0008\u001d\u0010\u001eR\u0011\u0010!\u001a\u00020\u00188F\u00a2\u0006\u0006\u001a\u0004\u0008 \u0010\u001aR\u0011\u0010%\u001a\u00020\"8F\u00a2\u0006\u0006\u001a\u0004\u0008#\u0010$R\u0011\u0010\'\u001a\u00020&8F\u00a2\u0006\u0006\u001a\u0004\u0008\'\u0010(R\u0013\u0010+\u001a\u0004\u0018\u00010\u00148F\u00a2\u0006\u0006\u001a\u0004\u0008)\u0010*R\u0011\u0010/\u001a\u00020,8F\u00a2\u0006\u0006\u001a\u0004\u0008-\u0010.\u00a8\u00061"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;",
        "internal",
        "LNj/G;",
        "handlerCoroutineScope",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;LNj/G;)V",
        "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;",
        "LNj/G;",
        "getHandlerCoroutineScope$AMSKit_fullRelease",
        "()LNj/G;",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "getAccount",
        "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "account",
        "LFj/i;",
        "Lkotlin/Pair;",
        "",
        "getAdditionalHTTPHeaders",
        "()LFj/i;",
        "additionalHTTPHeaders",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "getAdditionalMetricFields",
        "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "additionalMetricFields",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "getBagService",
        "()Lcom/apple/mediaservices/amskit/bag/BagService;",
        "bagService",
        "getBuyParams",
        "buyParams",
        "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;",
        "getEncoding",
        "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;",
        "encoding",
        "",
        "isRedownload",
        "()Z",
        "getStorefrontOverride",
        "()Ljava/lang/String;",
        "storefrontOverride",
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;",
        "getType",
        "()Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;",
        "type",
        "Companion",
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


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options$Companion;


# instance fields
.field private final handlerCoroutineScope:LNj/G;

.field private final internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;->Companion:Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;LNj/G;)V
    .locals 1

    .line 1
    const-string v0, "internal"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "handlerCoroutineScope"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;->handlerCoroutineScope:LNj/G;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;->getAccount()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/Pointer;->isNull()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)V

    .line 19
    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method

.method public final getAdditionalHTTPHeaders()LFj/i;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LFj/i<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;->getAdditionalHTTPHeaders()Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap;->asSequence()LFj/i;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getAdditionalMetricFields()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;->getAdditionalMetricFields()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getBagService()Lcom/apple/mediaservices/amskit/bag/BagService;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;->getBagService()Lcom/apple/mediaservices/amskit/bindings/BagService;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v1, "getBagService(...)"

    .line 10
    .line 11
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;-><init>(Lcom/apple/mediaservices/amskit/bindings/BagService;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final getBuyParams()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;->getBuyParams()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getEncoding()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;->getEncoding()B

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 v0, 0x1

    .line 8
    if-ne p0, v0, :cond_0

    .line 9
    .line 10
    sget-object p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Json;->INSTANCE:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Json;

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    const/4 v0, 0x3

    .line 14
    if-ne p0, v0, :cond_1

    .line 15
    .line 16
    sget-object p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Plist;->INSTANCE:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Plist;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_1
    const/4 v0, 0x2

    .line 20
    if-ne p0, v0, :cond_2

    .line 21
    .line 22
    sget-object p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Percent;->INSTANCE:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Percent;

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_2
    const/4 v0, 0x4

    .line 26
    if-ne p0, v0, :cond_3

    .line 27
    .line 28
    sget-object p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Utf8String;->INSTANCE:Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Utf8String;

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_3
    new-instance p0, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-object p0
.end method

.method public final getHandlerCoroutineScope$AMSKit_fullRelease()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;->handlerCoroutineScope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStorefrontOverride()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;->getStorefrontOverride()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getType()Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;->Companion:Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type$Companion;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;->getType()B

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type$Companion;->fromByte$AMSKit_fullRelease(B)Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Type;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final isRedownload()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;->getIsRedownload()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
