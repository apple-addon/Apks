.class public final synthetic Lcom/apple/mediaservices/amskit/webcontainers/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebHandlerWrapper;->u(Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskResult;)Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
