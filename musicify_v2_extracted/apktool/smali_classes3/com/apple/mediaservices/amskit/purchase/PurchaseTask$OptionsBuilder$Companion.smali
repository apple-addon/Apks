.class public final Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J)\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\rH\u0086\u0002J/\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\rH\u0087\u0002\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder$Companion;",
        "",
        "<init>",
        "()V",
        "invoke",
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "buyParams",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "bagService",
        "Lcom/apple/mediaservices/amskit/bag/BagService;",
        "handler",
        "Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Lcom/apple/mediaservices/amskit/AMSKit;Ljava/lang/String;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Ljava/lang/String;",
            "Lcom/apple/mediaservices/amskit/bag/BagService;",
            "Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;",
            ">;"
        }
    .end annotation

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "buyParams"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "bagService"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "handler"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    sget-object v0, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/PurchaseTask;

    invoke-virtual {v0, p2}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask;->parseBuyParams(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object p2

    .line 13
    instance-of v0, p2, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    if-eqz v0, :cond_0

    check-cast p2, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    move-result-object p2

    .line 14
    check-cast p2, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 15
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder$Companion;->invoke(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;)Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;

    move-result-object p0

    invoke-virtual {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object p0

    return-object p0

    .line 16
    :cond_0
    instance-of p0, p2, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    if-eqz p0, :cond_1

    check-cast p2, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    move-result-object p0

    .line 17
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    move-result-object p0

    return-object p0

    .line 18
    :cond_1
    new-instance p0, Lai/n;

    .line 19
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 20
    throw p0
.end method

.method public final invoke(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;)Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;
    .locals 1

    const-string p0, "amsKit"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "buyParams"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "bagService"

    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "handler"

    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 2
    sget-object p0, LXj/b;->b:LXj/b;

    .line 3
    new-instance p1, LNj/F;

    const-string v0, "PurchaseTask"

    invoke-direct {p1, v0}, LNj/F;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Lei/a;->plus(Lei/e;)Lei/e;

    move-result-object p0

    invoke-static {p0}, LNj/H;->a(Lei/e;)LUj/d;

    move-result-object p0

    .line 4
    new-instance p1, Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl;

    invoke-direct {p1, p0, p4}, Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerImpl;-><init>(LNj/G;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandler;)V

    .line 5
    :try_start_0
    new-instance p4, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;

    .line 6
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    move-result-object p2

    .line 7
    check-cast p3, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/BagService;

    move-result-object p3

    .line 8
    invoke-direct {p4, p2, p3, p1}, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/BagService;Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerAdaptor;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V

    .line 10
    new-instance p1, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;

    const/4 p2, 0x0

    invoke-direct {p1, p4, p0, p2}, Lcom/apple/mediaservices/amskit/purchase/PurchaseTask$OptionsBuilder;-><init>(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptionsBuilder;LNj/G;Lkotlin/jvm/internal/g;)V

    return-object p1

    :catchall_0
    move-exception p0

    .line 11
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception p2

    invoke-static {p1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw p2
.end method
