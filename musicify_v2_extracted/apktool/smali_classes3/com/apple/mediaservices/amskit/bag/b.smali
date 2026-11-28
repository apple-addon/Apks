.class public final synthetic Lcom/apple/mediaservices/amskit/bag/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserverToken;

.field public final synthetic b:Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1$callback$1;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserverToken;Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1$callback$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bag/b;->a:Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserverToken;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bag/b;->b:Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1$callback$1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bag/b;->b:Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1$callback$1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bag/b;->a:Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserverToken;

    .line 4
    .line 5
    invoke-static {p0, v0}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1;->c(Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserverToken;Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1$callback$1;)Lkotlin/Unit;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
