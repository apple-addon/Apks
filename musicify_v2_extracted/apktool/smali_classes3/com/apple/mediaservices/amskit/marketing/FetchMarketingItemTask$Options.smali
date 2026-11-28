.class public final Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Options"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\r\u0018\u0000 #2\u00020\u0001:\u0001#B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007R\u0013\u0010\u0008\u001a\u0004\u0018\u00010\t8F\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u000bR\u0011\u0010\u000c\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u000fR#\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u00120\u00118F\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00178F\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u00138F\u00a2\u0006\u0006\u001a\u0004\u0008\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u00138F\u00a2\u0006\u0006\u001a\u0004\u0008\u001e\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\u00138F\u00a2\u0006\u0006\u001a\u0004\u0008 \u0010\u001cR\u0013\u0010!\u001a\u0004\u0018\u00010\u00138F\u00a2\u0006\u0006\u001a\u0004\u0008\"\u0010\u001c\u00a8\u0006$"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;",
        "accountIdentity",
        "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;",
        "getAccountIdentity",
        "()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;",
        "bagService",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "getBagService",
        "()Lcom/apple/mediaservices/amskit/bag/BagService;",
        "context",
        "",
        "Lkotlin/Pair;",
        "",
        "getContext",
        "()Ljava/util/List;",
        "hydrateRelatedContent",
        "",
        "getHydrateRelatedContent",
        "()Z",
        "offerHints",
        "getOfferHints",
        "()Ljava/lang/String;",
        "placement",
        "getPlacement",
        "serviceType",
        "getServiceType",
        "platform",
        "getPlatform",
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options$Companion;


# instance fields
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;->Companion:Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;)V
    .locals 1

    .line 1
    const-string v0, "internal"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getAccountIdentity()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;->getAccountIdentity()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return-object p0
.end method

.method public final getBagService()Lcom/apple/mediaservices/amskit/bag/BagService;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;->getBagService()Lcom/apple/mediaservices/amskit/bindings/BagService;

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

.method public final getContext()Ljava/util/List;
    .locals 1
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
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;->getContext()Lcom/apple/mediaservices/amskit/bindings/QueryParams;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "getContext(...)"

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {p0}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final getHydrateRelatedContent()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;->getHydrateRelatedContent()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOfferHints()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;->getOfferHints()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/utils/BytePointerUtilsKt;->stringOrEmpty(Lorg/bytedeco/javacpp/BytePointer;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getPlacement()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;->getPlacement()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/utils/BytePointerUtilsKt;->stringOrEmpty(Lorg/bytedeco/javacpp/BytePointer;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getPlatform()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;->getPlatform()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getServiceType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/FetchMarketingItemTask$Options;->internal:Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;->getServiceType()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/utils/BytePointerUtilsKt;->stringOrEmpty(Lorg/bytedeco/javacpp/BytePointer;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
