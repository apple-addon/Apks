.class public final Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003JG\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u000cH\u0086\n\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012JM\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\u000cH\u0086\n\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0015\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options$Companion;",
        "",
        "<init>",
        "()V",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "buyParams",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "bagService",
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;",
        "handler",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;",
        "",
        "block",
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;",
        "invoke",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;Loi/l;)Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;",
        "",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/bag/BagService;",
            "Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;",
            ">;"
        }
    .end annotation

    const-string p0, "amsKit"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "buyParams"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "bagService"

    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "handler"

    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "block"

    invoke-static {p5, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->Companion:Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder$Companion;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder$Companion;->invoke(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object p0

    .line 3
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    if-eqz p1, :cond_0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    move-result-object p0

    .line 4
    invoke-interface {p5, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;

    .line 5
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;

    move-result-object p0

    .line 6
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object p0

    return-object p0

    .line 7
    :cond_0
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    if-eqz p1, :cond_1

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    move-result-object p0

    .line 8
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object p0

    return-object p0

    .line 9
    :cond_1
    new-instance p0, Lai/n;

    .line 10
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 11
    throw p0
.end method

.method public final invoke(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;Loi/l;)Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
            "Lcom/apple/mediaservices/amskit/bag/BagService;",
            "Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;",
            "Lkotlin/Unit;",
            ">;)",
            "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;"
        }
    .end annotation

    const-string p0, "amsKit"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "buyParams"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "bagService"

    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "handler"

    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "block"

    invoke-static {p5, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->Companion:Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder$Companion;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder$Companion;->invoke(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;)Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;

    move-result-object p0

    invoke-interface {p5, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;->build()Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$Options;

    move-result-object p0

    return-object p0
.end method
