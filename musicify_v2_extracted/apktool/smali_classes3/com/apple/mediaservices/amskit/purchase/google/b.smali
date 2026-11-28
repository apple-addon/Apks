.class public final synthetic Lcom/apple/mediaservices/amskit/purchase/google/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amskit/authentication/AuthContext;

.field public final synthetic b:Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;

.field public final synthetic c:Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/google/b;->a:Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/purchase/google/b;->b:Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/purchase/google/b;->c:Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/purchase/google/b;->c:Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;

    .line 2
    .line 3
    check-cast p1, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/purchase/google/b;->a:Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/google/b;->b:Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;

    .line 8
    .line 9
    invoke-static {v1, p0, v0, p1}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->h(Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;)Lkotlin/Unit;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
