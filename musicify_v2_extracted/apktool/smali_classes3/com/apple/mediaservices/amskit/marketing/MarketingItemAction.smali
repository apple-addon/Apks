.class public final Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction$Companion;,
        Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction$Type;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0010 \n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u0000 (2\u00020\u0001:\u0002\'(B\u0015\u0008\u0000\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0008\u0010\t\u001a\u0004\u0018\u00010\nJ\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u000cJ\u0008\u0010\r\u001a\u0004\u0018\u00010\u000cJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u000fJ\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u000cJ\u0006\u0010\u0014\u001a\u00020\nJ\u0008\u0010\u0015\u001a\u0004\u0018\u00010\nJ\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u000cJ\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u000cJ\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u000cJ\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u000cJ\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u000cJ\u000c\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u001cJ\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u000cJ\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u0000J\u0008\u0010\u001f\u001a\u0004\u0018\u00010\nJ\u0008\u0010 \u001a\u0004\u0018\u00010\u000cJ\u0006\u0010!\u001a\u00020\"J\u0008\u0010#\u001a\u0004\u0018\u00010$J\u0008\u0010%\u001a\u0004\u0018\u00010\u000cJ\u0008\u0010&\u001a\u0004\u0018\u00010\u000cR\u0018\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008\u00a8\u0006)"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;",
        "Lcom/apple/mediaservices/amskit/marketing/MarketingItemActionBinding;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;",
        "getBuyParams",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "getCallToActionLabel",
        "",
        "getDisclaimerText",
        "getIsActiveSubscription",
        "",
        "getIsDefault",
        "getIsFamily",
        "getIsRecommended",
        "getLinkParams",
        "getMap",
        "getMetricsOverlay",
        "getOfferName",
        "getPriceDifferenceForDisplay",
        "getPriceForDisplay",
        "getProductCode",
        "getServiceTitle",
        "getServiceTypes",
        "",
        "getSubtitle",
        "getSuccessAction",
        "getTemplateParameters",
        "getTitle",
        "getType",
        "Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction$Type;",
        "getURL",
        "Ljava/net/URL;",
        "getValuePropositionDetails",
        "getValuePropositionInformation",
        "Type",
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
.field public static final Companion:Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction$Companion;


# instance fields
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->Companion:Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;)V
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
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/bindings/StringReferenceWrapper;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->getServiceTypes$lambda$0(Lcom/apple/mediaservices/amskit/bindings/StringReferenceWrapper;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final getServiceTypes$lambda$0(Lcom/apple/mediaservices/amskit/bindings/StringReferenceWrapper;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/StringReferenceWrapper;->get()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final getBuyParams()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getBuyParams()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final getCallToActionLabel()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getCallToActionLabel()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final getDisclaimerText()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getDisclaimerText()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIsActiveSubscription()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getIsActiveSubscription()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getIsDefault()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getIsDefault()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getIsFamily()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getIsFamily()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getIsRecommended()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getIsRecommended()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getLinkParams()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getLinkParams()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getMap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getMap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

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

.method public final getMetricsOverlay()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getMetricsOverlay()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final getOfferName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getOfferName()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final getPriceDifferenceForDisplay()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getPriceDifferenceForDisplay()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final getPriceForDisplay()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getPriceForDisplay()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final getProductCode()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getProductCode()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getServiceTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getServiceTitle()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final getServiceTypes()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getServiceTypes()Lcom/apple/mediaservices/amskit/bindings/StringReferenceWrapper;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/utils/PointerExtKt;->fromPointerVector(Lorg/bytedeco/javacpp/Pointer;)LFj/i;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    new-instance v0, LI/Z0;

    .line 12
    .line 13
    const/4 v1, 0x2

    .line 14
    invoke-direct {v0, v1}, LI/Z0;-><init>(I)V

    .line 15
    .line 16
    .line 17
    invoke-static {p0, v0}, LFj/t;->H(LFj/i;Loi/l;)LFj/x;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {p0}, LFj/t;->M(LFj/i;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public final getSubtitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getSubtitle()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final getSuccessAction()Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getSuccessAction()Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;-><init>(Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final getTemplateParameters()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getTemplateParameters()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getTitle()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final getType()Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction$Type;
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getType()B

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {}, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction$Type;->getEntries()Lhi/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction$Type;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction$Type;->getValue$AMSKit_fullRelease()B

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-ne v2, p0, :cond_0

    .line 32
    .line 33
    return-object v1

    .line 34
    :cond_1
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 35
    .line 36
    const-string v0, "Collection contains no element matching the predicate."

    .line 37
    .line 38
    invoke-direct {p0, v0}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p0
.end method

.method public final getURL()Ljava/net/URL;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getURL()Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AMSURL;->toURL$AMSKit_fullRelease()Ljava/net/URL;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final getValuePropositionDetails()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getValuePropositionDetails()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final getValuePropositionInformation()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MarketingItemAction;->internal:Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MarketingItemAction;->getValuePropositionInformation()Lorg/bytedeco/javacpp/BytePointer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method
