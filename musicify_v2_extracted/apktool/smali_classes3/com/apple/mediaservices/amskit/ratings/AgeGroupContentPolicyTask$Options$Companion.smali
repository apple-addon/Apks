.class public final Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options$Companion;",
        "",
        "<init>",
        "()V",
        "build",
        "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;",
        "account",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "bagService",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "mediaType",
        "Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final build(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;)Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;
    .locals 0

    .line 1
    const-string p0, "account"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "bagService"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "mediaType"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance p0, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptionsBuilder;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p2, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    .line 23
    .line 24
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/BagService;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyMediaType;->getNative$AMSKit_fullRelease()B

    .line 29
    .line 30
    .line 31
    move-result p3

    .line 32
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;Lcom/apple/mediaservices/amskit/bindings/BagService;B)V

    .line 33
    .line 34
    .line 35
    new-instance p1, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptionsBuilder;->build()Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const-string p2, "build(...)"

    .line 42
    .line 43
    invoke-static {p0, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-direct {p1, p0}, Lcom/apple/mediaservices/amskit/ratings/AgeGroupContentPolicyTask$Options;-><init>(Lcom/apple/mediaservices/amskit/bindings/AgeGroupContentPolicyTaskOptions;)V

    .line 47
    .line 48
    .line 49
    return-object p1
.end method
