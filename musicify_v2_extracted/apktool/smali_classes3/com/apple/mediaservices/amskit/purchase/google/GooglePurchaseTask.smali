.class public final Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$RecoverPurchaseTokenResult;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001OB!\u0008\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nB\u0019\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\t\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u000cH\u0082@\u00a2\u0006\u0004\u0008\r\u0010\u000eJ^\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u001e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000c0\u001bH\u0083@\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010\"\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u001e\u0010(\u001a\u0008\u0012\u0004\u0012\u00020%0\u001e2\u0006\u0010$\u001a\u00020\u0015H\u0087@\u00a2\u0006\u0004\u0008&\u0010\'Jb\u0010/\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u001e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00192\u0008\u0010*\u001a\u0004\u0018\u00010)2\n\u0008\u0002\u0010,\u001a\u0004\u0018\u00010+H\u0087@\u00a2\u0006\u0004\u0008-\u0010.J`\u0010/\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u001e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00192\u0006\u0010*\u001a\u0002002\n\u0008\u0002\u0010,\u001a\u0004\u0018\u00010+H\u0081@\u00a2\u0006\u0004\u00081\u00102J\u001c\u00105\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u000204030\u001eH\u0087@\u00a2\u0006\u0004\u00085\u0010\u000eJ4\u00109\u001a\u0008\u0012\u0004\u0012\u0002080\u001e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0014\u0008\u0002\u00107\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000c0\u001bH\u0087@\u00a2\u0006\u0004\u00089\u0010:J\u001e\u0010;\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u001e2\u0006\u0010/\u001a\u000204H\u0087@\u00a2\u0006\u0004\u0008;\u0010<J\u001e\u0010;\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u001e2\u0006\u0010>\u001a\u00020=H\u0087@\u00a2\u0006\u0004\u0008?\u0010\'J\u0010\u0010A\u001a\u00020@H\u0086@\u00a2\u0006\u0004\u0008A\u0010\u000eJ0\u0010C\u001a\u0008\u0012\u0004\u0012\u00020B0\u001e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0008\u0010*\u001a\u0004\u0018\u00010)H\u0087@\u00a2\u0006\u0004\u0008C\u0010DR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010ER\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010FR.\u0010J\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020I\u0012\u000c\u0012\n\u0012\u0004\u0012\u000204\u0018\u0001030H0G8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008J\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008M\u0010N\u00a8\u0006P"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;",
        "Ljava/lang/AutoCloseable;",
        "Lkotlin/AutoCloseable;",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "amsKit",
        "Landroid/content/Context;",
        "appContext",
        "Lcom/android/billingclient/api/a$a;",
        "billingClientBuilder",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Landroid/content/Context;Lcom/android/billingclient/api/a$a;)V",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Landroid/content/Context;)V",
        "",
        "requireBillingIsConnected",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroid/app/Activity;",
        "activity",
        "Lcom/apple/mediaservices/amskit/bag/Bag;",
        "bag",
        "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
        "account",
        "Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;",
        "externalStoreSKU",
        "Lcom/apple/mediaservices/amskit/purchase/google/OfferTag;",
        "externalOfferTag",
        "",
        "prorationMode",
        "Lkotlin/Function1;",
        "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;",
        "configureHandler",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "runPurchase-nV0Vn4s",
        "(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILoi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "runPurchase",
        "close",
        "()V",
        "sku",
        "Lcom/android/billingclient/api/e;",
        "getProductDetails-7I980sI",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getProductDetails",
        "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;",
        "handler",
        "Lcom/apple/mediaservices/amskit/authentication/AuthContext;",
        "authContext",
        "purchase-DFOHRDs",
        "(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "purchase",
        "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;",
        "purchase-DFOHRDs$AMSKit_fullRelease",
        "(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "Ls6/k;",
        "queryPurchases",
        "Ls6/g$a;",
        "builder",
        "Ls6/i;",
        "showInAppMessages",
        "(Landroid/app/Activity;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "acknowledgePendingPurchases",
        "(Ls6/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;",
        "purchaseToken",
        "acknowledgePendingPurchases-V6noIYI",
        "Ls6/e;",
        "getUserConfig",
        "Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$RecoverPurchaseTokenResult;",
        "recoverPurchaseTokenAndAcknowledgePurchase",
        "(Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "Landroid/content/Context;",
        "LPj/h;",
        "Lkotlin/Pair;",
        "Lcom/android/billingclient/api/d;",
        "purchaseResults",
        "LPj/h;",
        "Lcom/android/billingclient/api/a;",
        "billingClient",
        "Lcom/android/billingclient/api/a;",
        "RecoverPurchaseTokenResult",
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


# instance fields
.field private final amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

.field private final appContext:Landroid/content/Context;

.field private final billingClient:Lcom/android/billingclient/api/a;

.field private final purchaseResults:LPj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/h<",
            "Lkotlin/Pair<",
            "Lcom/android/billingclient/api/d;",
            "Ljava/util/List<",
            "Ls6/k;",
            ">;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Landroid/content/Context;)V
    .locals 1

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "appContext"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lcom/android/billingclient/api/a$a;

    invoke-direct {v0, p2}, Lcom/android/billingclient/api/a$a;-><init>(Landroid/content/Context;)V

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;-><init>(Lcom/apple/mediaservices/amskit/AMSKit;Landroid/content/Context;Lcom/android/billingclient/api/a$a;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/AMSKit;Landroid/content/Context;Lcom/android/billingclient/api/a$a;)V
    .locals 1

    const-string v0, "amsKit"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "appContext"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "billingClientBuilder"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 5
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->appContext:Landroid/content/Context;

    const/4 p1, -0x1

    const/4 p2, 0x0

    const/4 v0, 0x6

    .line 6
    invoke-static {p1, v0, p2}, LPj/k;->a(IILPj/a;)LPj/c;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->purchaseResults:LPj/h;

    .line 7
    new-instance p1, LJ4/P0;

    const/4 p2, 0x4

    invoke-direct {p1, p0, p2}, LJ4/P0;-><init>(Ljava/lang/Object;I)V

    .line 8
    iput-object p1, p3, Lcom/android/billingclient/api/a$a;->c:Ls6/n;

    .line 9
    new-instance p1, LBh/b;

    const/16 p2, 0xb

    .line 10
    invoke-direct {p1, p2}, LBh/b;-><init>(I)V

    .line 11
    iput-object p1, p3, Lcom/android/billingclient/api/a$a;->a:LBh/b;

    .line 12
    invoke-virtual {p3}, Lcom/android/billingclient/api/a$a;->a()Lcom/android/billingclient/api/b;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->billingClient:Lcom/android/billingclient/api/a;

    return-void
.end method

.method public static synthetic a(Ls6/g$a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->showInAppMessages$lambda$17(Ls6/g$a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getBillingClient$p(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;)Lcom/android/billingclient/api/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->billingClient:Lcom/android/billingclient/api/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getPurchaseResults$p(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;)LPj/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->purchaseResults:LPj/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$requireBillingIsConnected(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->requireBillingIsConnected(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$runPurchase-nV0Vn4s(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILoi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p8}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->runPurchase-nV0Vn4s(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILoi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->purchase_DFOHRDs$lambda$9(Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final billingClient$lambda$0(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lcom/android/billingclient/api/d;Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "billingResult"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->purchaseResults:LPj/h;

    .line 7
    .line 8
    new-instance v0, Lkotlin/Pair;

    .line 9
    .line 10
    invoke-direct {v0, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p0, v0}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static synthetic c(Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->recoverPurchaseTokenAndAcknowledgePurchase$lambda$30$lambda$26(Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->purchase_DFOHRDs$lambda$11(Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lcom/android/billingclient/api/d;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->billingClient$lambda$0(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lcom/android/billingclient/api/d;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic purchase-DFOHRDs$AMSKit_fullRelease$default(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move/from16 v0, p10

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x20

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    move v8, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move/from16 v8, p6

    .line 11
    .line 12
    :goto_0
    and-int/lit16 v0, v0, 0x80

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    move-object v10, v0

    .line 18
    :goto_1
    move-object v2, p0

    .line 19
    move-object v3, p1

    .line 20
    move-object v4, p2

    .line 21
    move-object v5, p3

    .line 22
    move-object/from16 v6, p4

    .line 23
    .line 24
    move-object/from16 v7, p5

    .line 25
    .line 26
    move-object/from16 v9, p7

    .line 27
    .line 28
    move-object/from16 v11, p9

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_1
    move-object/from16 v10, p8

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :goto_2
    invoke-virtual/range {v2 .. v11}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->purchase-DFOHRDs$AMSKit_fullRelease(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method

.method public static synthetic purchase-DFOHRDs$default(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move/from16 v0, p10

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x20

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    move v8, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move/from16 v8, p6

    .line 11
    .line 12
    :goto_0
    and-int/lit16 v0, v0, 0x80

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    sget-object v0, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->Companion:Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;->purchaseOrFreeTrial(Ljava/lang/String;)Lcom/apple/mediaservices/amskit/authentication/AuthContext;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    move-object v10, v0

    .line 24
    :goto_1
    move-object v2, p0

    .line 25
    move-object v3, p1

    .line 26
    move-object v4, p2

    .line 27
    move-object v5, p3

    .line 28
    move-object/from16 v6, p4

    .line 29
    .line 30
    move-object/from16 v7, p5

    .line 31
    .line 32
    move-object/from16 v9, p7

    .line 33
    .line 34
    move-object/from16 v11, p9

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_1
    move-object/from16 v10, p8

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :goto_2
    invoke-virtual/range {v2 .. v11}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->purchase-DFOHRDs(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method private static final purchase_DFOHRDs$lambda$11(Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$runPurchase"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p3, p1}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;->withHandler$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p2, p2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 13
    .line 14
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/AuthContext;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {p2, p1, p0}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->wrapFinanceRequestHandlerWithDefaultAuthContext(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;Lcom/apple/mediaservices/amskit/bindings/AuthContext;)Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    :try_start_0
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p3, p0}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;->withHandler$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;)V

    .line 30
    .line 31
    .line 32
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    .line 35
    .line 36
    .line 37
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 42
    :catchall_1
    move-exception p2

    .line 43
    invoke-static {p0, p1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    throw p2
.end method

.method private static final purchase_DFOHRDs$lambda$9(Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;)Lkotlin/Unit;
    .locals 2

    .line 1
    const-string v0, "$this$runPurchase"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p0, :cond_0

    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    iget-object v0, p1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 12
    .line 13
    invoke-virtual {p3}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;->getHandlerCoroutineScope$AMSKit_fullRelease()LNj/G;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {p0, v0, v1}, Lcom/apple/mediaservices/amskit/network/IHandlerAdaptorKt;->wrap(Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/AMSKit;LNj/G;)Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    if-nez p2, :cond_1

    .line 22
    .line 23
    :try_start_0
    invoke-virtual {p3, p0}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;->withHandler$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    iget-object p1, p1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->getSessionOrThrow()Lcom/apple/mediaservices/amskit/bindings/Session;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p2}, Lcom/apple/mediaservices/amskit/authentication/AuthContext;->getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/AuthContext;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-static {p1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->wrapFinanceRequestHandlerWithDefaultAuthContext(Lcom/apple/mediaservices/amskit/bindings/Session;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;Lcom/apple/mediaservices/amskit/bindings/AuthContext;)Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;

    .line 40
    .line 41
    .line 42
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    :try_start_1
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p3, p1}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;->withHandler$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;)V

    .line 47
    .line 48
    .line 49
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 50
    .line 51
    :try_start_2
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V

    .line 52
    .line 53
    .line 54
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 55
    .line 56
    const/4 p2, 0x0

    .line 57
    invoke-static {p0, p2}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    return-object p1

    .line 61
    :catchall_1
    move-exception p2

    .line 62
    :try_start_3
    throw p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 63
    :catchall_2
    move-exception p3

    .line 64
    :try_start_4
    invoke-static {p1, p2}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 65
    .line 66
    .line 67
    throw p3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 68
    :goto_1
    :try_start_5
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 69
    :catchall_3
    move-exception p2

    .line 70
    invoke-static {p0, p1}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 71
    .line 72
    .line 73
    throw p2
.end method

.method private static final recoverPurchaseTokenAndAcknowledgePurchase$lambda$30$lambda$26(Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$perform"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    iget-object p1, p1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 9
    .line 10
    invoke-virtual {p2, p1, p0}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;->withHandler(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$IHandler;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0
.end method

.method private final requireBillingIsConnected(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$requireBillingIsConnected$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$requireBillingIsConnected$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$requireBillingIsConnected$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$requireBillingIsConnected$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$requireBillingIsConnected$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$requireBillingIsConnected$1;-><init>(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$requireBillingIsConnected$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$requireBillingIsConnected$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->billingClient:Lcom/android/billingclient/api/a;

    .line 52
    .line 53
    check-cast p1, Lcom/android/billingclient/api/b;

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/android/billingclient/api/b;->J()Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-eqz p1, :cond_3

    .line 60
    .line 61
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_3
    iput v3, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$requireBillingIsConnected$1;->label:I

    .line 65
    .line 66
    new-instance p1, LNj/l;

    .line 67
    .line 68
    invoke-static {v0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-direct {p1, v3, v0}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1}, LNj/l;->s()V

    .line 76
    .line 77
    .line 78
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->access$getBillingClient$p(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;)Lcom/android/billingclient/api/a;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$requireBillingIsConnected$responseCode$1$1;

    .line 83
    .line 84
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$requireBillingIsConnected$responseCode$1$1;-><init>(LNj/j;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, v0}, Lcom/android/billingclient/api/a;->f(Ls6/d;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1}, LNj/l;->r()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    if-ne p1, v1, :cond_4

    .line 95
    .line 96
    return-object v1

    .line 97
    :cond_4
    :goto_1
    check-cast p1, Ljava/lang/Number;

    .line 98
    .line 99
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    if-nez p0, :cond_5

    .line 104
    .line 105
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 106
    .line 107
    return-object p0

    .line 108
    :cond_5
    new-instance p1, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    const-string v0, "Failed to connect to billing service, status = "

    .line 111
    .line 112
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;

    .line 127
    .line 128
    const/4 v2, 0x0

    .line 129
    const/4 v3, 0x0

    .line 130
    const/4 v4, 0x6

    .line 131
    const/4 v5, 0x0

    .line 132
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 133
    .line 134
    .line 135
    throw v0
.end method

.method private final runPurchase-nV0Vn4s(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILoi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "I",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$OptionsBuilder;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p8

    .line 4
    .line 5
    instance-of v2, v1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v1

    .line 10
    check-cast v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->label:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->label:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;

    .line 25
    .line 26
    invoke-direct {v2, v0, v1}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;-><init>(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v1, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->result:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->label:I

    .line 34
    .line 35
    packed-switch v4, :pswitch_data_0

    .line 36
    .line 37
    .line 38
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 41
    .line 42
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v0

    .line 46
    :pswitch_0
    iget-object v0, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$2:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 49
    .line 50
    iget-object v3, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$1:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v3, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 53
    .line 54
    iget-object v2, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$0:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 57
    .line 58
    :try_start_0
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    .line 61
    goto/16 :goto_a

    .line 62
    .line 63
    :catchall_0
    move-exception v0

    .line 64
    goto/16 :goto_c

    .line 65
    .line 66
    :catch_0
    move-exception v0

    .line 67
    goto/16 :goto_d

    .line 68
    .line 69
    :pswitch_1
    iget-object v4, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$3:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v4, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 72
    .line 73
    iget-object v6, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$2:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v6, Ljava/lang/String;

    .line 76
    .line 77
    iget-object v7, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$1:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v7, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 80
    .line 81
    iget-object v8, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$0:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v8, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 84
    .line 85
    :try_start_1
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_1 .. :try_end_1} :catch_5
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    .line 86
    .line 87
    .line 88
    move-object/from16 v19, v1

    .line 89
    .line 90
    move-object v1, v0

    .line 91
    move-object v0, v4

    .line 92
    move-object v4, v2

    .line 93
    move-object/from16 v2, v19

    .line 94
    .line 95
    goto/16 :goto_8

    .line 96
    .line 97
    :pswitch_2
    iget-object v4, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$7:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v4, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 100
    .line 101
    iget-object v6, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$6:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v6, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 104
    .line 105
    iget-object v7, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$5:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v7, Lcom/android/billingclient/api/e$b;

    .line 108
    .line 109
    iget-object v8, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$4:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v8, Ljava/lang/String;

    .line 112
    .line 113
    iget-object v9, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$3:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v9, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 116
    .line 117
    iget-object v10, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$2:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v10, Loi/l;

    .line 120
    .line 121
    iget-object v11, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$1:Ljava/lang/Object;

    .line 122
    .line 123
    check-cast v11, Ljava/lang/String;

    .line 124
    .line 125
    iget-object v12, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$0:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v12, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 128
    .line 129
    :try_start_2
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 130
    .line 131
    .line 132
    move-object v5, v1

    .line 133
    move-object v1, v0

    .line 134
    move-object v0, v6

    .line 135
    move-object v6, v4

    .line 136
    move-object v4, v2

    .line 137
    move-object v2, v9

    .line 138
    goto/16 :goto_7

    .line 139
    .line 140
    :catchall_1
    move-exception v0

    .line 141
    goto/16 :goto_e

    .line 142
    .line 143
    :catch_1
    move-exception v0

    .line 144
    goto/16 :goto_f

    .line 145
    .line 146
    :pswitch_3
    iget-object v4, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$9:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast v4, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 149
    .line 150
    iget-object v6, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$8:Ljava/lang/Object;

    .line 151
    .line 152
    check-cast v6, Lcom/android/billingclient/api/e$b;

    .line 153
    .line 154
    iget-object v7, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$7:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v7, Lcom/android/billingclient/api/e$d;

    .line 157
    .line 158
    iget-object v8, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$6:Ljava/lang/Object;

    .line 159
    .line 160
    check-cast v8, Ljava/lang/String;

    .line 161
    .line 162
    iget-object v9, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$5:Ljava/lang/Object;

    .line 163
    .line 164
    check-cast v9, Lcom/android/billingclient/api/e;

    .line 165
    .line 166
    iget-object v10, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$4:Ljava/lang/Object;

    .line 167
    .line 168
    check-cast v10, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 169
    .line 170
    iget-object v11, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$3:Ljava/lang/Object;

    .line 171
    .line 172
    check-cast v11, Loi/l;

    .line 173
    .line 174
    iget-object v12, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$2:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast v12, Ljava/lang/String;

    .line 177
    .line 178
    iget-object v13, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$1:Ljava/lang/Object;

    .line 179
    .line 180
    check-cast v13, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 181
    .line 182
    iget-object v14, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$0:Ljava/lang/Object;

    .line 183
    .line 184
    check-cast v14, Landroid/app/Activity;

    .line 185
    .line 186
    :try_start_3
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_3
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 187
    .line 188
    .line 189
    move-object v15, v6

    .line 190
    move-object v6, v4

    .line 191
    move-object v4, v2

    .line 192
    move-object v2, v10

    .line 193
    move-object v10, v11

    .line 194
    move-object v11, v12

    .line 195
    move-object v12, v13

    .line 196
    goto/16 :goto_6

    .line 197
    .line 198
    :catchall_2
    move-exception v0

    .line 199
    move-object v9, v10

    .line 200
    goto/16 :goto_e

    .line 201
    .line 202
    :catch_2
    move-exception v0

    .line 203
    move-object v9, v10

    .line 204
    goto/16 :goto_f

    .line 205
    .line 206
    :pswitch_4
    iget v4, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->I$0:I

    .line 207
    .line 208
    iget-object v6, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$8:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast v6, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 211
    .line 212
    iget-object v7, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$7:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast v7, Ljava/lang/String;

    .line 215
    .line 216
    iget-object v8, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$6:Ljava/lang/Object;

    .line 217
    .line 218
    check-cast v8, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 219
    .line 220
    iget-object v9, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$5:Ljava/lang/Object;

    .line 221
    .line 222
    check-cast v9, Loi/l;

    .line 223
    .line 224
    iget-object v10, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$4:Ljava/lang/Object;

    .line 225
    .line 226
    check-cast v10, Ljava/lang/String;

    .line 227
    .line 228
    iget-object v11, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$3:Ljava/lang/Object;

    .line 229
    .line 230
    check-cast v11, Ljava/lang/String;

    .line 231
    .line 232
    iget-object v12, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$2:Ljava/lang/Object;

    .line 233
    .line 234
    check-cast v12, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 235
    .line 236
    iget-object v13, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$1:Ljava/lang/Object;

    .line 237
    .line 238
    check-cast v13, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 239
    .line 240
    iget-object v14, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$0:Ljava/lang/Object;

    .line 241
    .line 242
    check-cast v14, Landroid/app/Activity;

    .line 243
    .line 244
    :try_start_4
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_4
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_4 .. :try_end_4} :catch_5
    .catchall {:try_start_4 .. :try_end_4} :catchall_5

    .line 245
    .line 246
    .line 247
    move-object/from16 v19, v8

    .line 248
    .line 249
    move-object v8, v7

    .line 250
    move-object/from16 v7, v19

    .line 251
    .line 252
    goto/16 :goto_5

    .line 253
    .line 254
    :goto_1
    move-object v9, v8

    .line 255
    goto/16 :goto_e

    .line 256
    .line 257
    :goto_2
    move-object v9, v8

    .line 258
    goto/16 :goto_f

    .line 259
    .line 260
    :pswitch_5
    iget v4, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->I$0:I

    .line 261
    .line 262
    iget-object v6, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$7:Ljava/lang/Object;

    .line 263
    .line 264
    check-cast v6, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 265
    .line 266
    iget-object v7, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$6:Ljava/lang/Object;

    .line 267
    .line 268
    check-cast v7, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 269
    .line 270
    iget-object v8, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$5:Ljava/lang/Object;

    .line 271
    .line 272
    check-cast v8, Loi/l;

    .line 273
    .line 274
    iget-object v9, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$4:Ljava/lang/Object;

    .line 275
    .line 276
    check-cast v9, Ljava/lang/String;

    .line 277
    .line 278
    iget-object v10, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$3:Ljava/lang/Object;

    .line 279
    .line 280
    check-cast v10, Ljava/lang/String;

    .line 281
    .line 282
    iget-object v11, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$2:Ljava/lang/Object;

    .line 283
    .line 284
    check-cast v11, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 285
    .line 286
    iget-object v12, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$1:Ljava/lang/Object;

    .line 287
    .line 288
    check-cast v12, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 289
    .line 290
    iget-object v13, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$0:Ljava/lang/Object;

    .line 291
    .line 292
    check-cast v13, Landroid/app/Activity;

    .line 293
    .line 294
    :try_start_5
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_5
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_5 .. :try_end_5} :catch_3
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 295
    .line 296
    .line 297
    move-object/from16 v19, v9

    .line 298
    .line 299
    move-object v9, v8

    .line 300
    move-object v8, v12

    .line 301
    move-object v12, v11

    .line 302
    move-object v11, v10

    .line 303
    move-object/from16 v10, v19

    .line 304
    .line 305
    goto/16 :goto_4

    .line 306
    .line 307
    :catchall_3
    move-exception v0

    .line 308
    move-object v9, v7

    .line 309
    goto/16 :goto_e

    .line 310
    .line 311
    :catch_3
    move-exception v0

    .line 312
    move-object v9, v7

    .line 313
    goto/16 :goto_f

    .line 314
    .line 315
    :pswitch_6
    iget v4, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->I$0:I

    .line 316
    .line 317
    iget-object v6, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$7:Ljava/lang/Object;

    .line 318
    .line 319
    check-cast v6, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 320
    .line 321
    iget-object v7, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$6:Ljava/lang/Object;

    .line 322
    .line 323
    check-cast v7, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 324
    .line 325
    iget-object v8, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$5:Ljava/lang/Object;

    .line 326
    .line 327
    check-cast v8, Loi/l;

    .line 328
    .line 329
    iget-object v9, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$4:Ljava/lang/Object;

    .line 330
    .line 331
    check-cast v9, Ljava/lang/String;

    .line 332
    .line 333
    iget-object v10, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$3:Ljava/lang/Object;

    .line 334
    .line 335
    check-cast v10, Ljava/lang/String;

    .line 336
    .line 337
    iget-object v11, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$2:Ljava/lang/Object;

    .line 338
    .line 339
    check-cast v11, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 340
    .line 341
    iget-object v12, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$1:Ljava/lang/Object;

    .line 342
    .line 343
    check-cast v12, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 344
    .line 345
    iget-object v13, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$0:Ljava/lang/Object;

    .line 346
    .line 347
    check-cast v13, Landroid/app/Activity;

    .line 348
    .line 349
    :try_start_6
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_6
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_6 .. :try_end_6} :catch_4
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 350
    .line 351
    .line 352
    move-object/from16 v19, v9

    .line 353
    .line 354
    move-object v9, v7

    .line 355
    move-object v7, v10

    .line 356
    move-object v10, v8

    .line 357
    move-object/from16 v8, v19

    .line 358
    .line 359
    goto :goto_3

    .line 360
    :catchall_4
    move-exception v0

    .line 361
    move-object v2, v7

    .line 362
    goto/16 :goto_c

    .line 363
    .line 364
    :catch_4
    move-exception v0

    .line 365
    move-object v2, v7

    .line 366
    goto/16 :goto_d

    .line 367
    .line 368
    :pswitch_7
    invoke-static {v1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 369
    .line 370
    .line 371
    sget-object v9, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 372
    .line 373
    move-object/from16 v1, p1

    .line 374
    .line 375
    :try_start_7
    iput-object v1, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$0:Ljava/lang/Object;

    .line 376
    .line 377
    move-object/from16 v4, p2

    .line 378
    .line 379
    iput-object v4, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$1:Ljava/lang/Object;

    .line 380
    .line 381
    move-object/from16 v6, p3

    .line 382
    .line 383
    iput-object v6, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$2:Ljava/lang/Object;

    .line 384
    .line 385
    move-object/from16 v7, p4

    .line 386
    .line 387
    iput-object v7, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$3:Ljava/lang/Object;

    .line 388
    .line 389
    move-object/from16 v8, p5

    .line 390
    .line 391
    iput-object v8, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$4:Ljava/lang/Object;

    .line 392
    .line 393
    move-object/from16 v10, p7

    .line 394
    .line 395
    iput-object v10, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$5:Ljava/lang/Object;

    .line 396
    .line 397
    iput-object v9, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$6:Ljava/lang/Object;

    .line 398
    .line 399
    iput-object v9, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$7:Ljava/lang/Object;

    .line 400
    .line 401
    move/from16 v11, p6

    .line 402
    .line 403
    iput v11, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->I$0:I

    .line 404
    .line 405
    const/4 v12, 0x1

    .line 406
    iput v12, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->label:I

    .line 407
    .line 408
    invoke-direct {v0, v2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->requireBillingIsConnected(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v12

    .line 412
    if-ne v12, v3, :cond_1

    .line 413
    .line 414
    goto/16 :goto_9

    .line 415
    .line 416
    :cond_1
    move-object v13, v1

    .line 417
    move-object v12, v4

    .line 418
    move v4, v11

    .line 419
    move-object v11, v6

    .line 420
    move-object v6, v9

    .line 421
    :goto_3
    iput-object v13, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$0:Ljava/lang/Object;

    .line 422
    .line 423
    iput-object v12, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$1:Ljava/lang/Object;

    .line 424
    .line 425
    iput-object v11, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$2:Ljava/lang/Object;

    .line 426
    .line 427
    iput-object v7, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$3:Ljava/lang/Object;

    .line 428
    .line 429
    iput-object v8, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$4:Ljava/lang/Object;

    .line 430
    .line 431
    iput-object v10, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$5:Ljava/lang/Object;

    .line 432
    .line 433
    iput-object v9, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$6:Ljava/lang/Object;

    .line 434
    .line 435
    iput-object v6, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$7:Ljava/lang/Object;

    .line 436
    .line 437
    iput v4, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->I$0:I

    .line 438
    .line 439
    const/4 v1, 0x2

    .line 440
    iput v1, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->label:I

    .line 441
    .line 442
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->getUserConfig(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 443
    .line 444
    .line 445
    move-result-object v1
    :try_end_7
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 446
    if-ne v1, v3, :cond_2

    .line 447
    .line 448
    goto/16 :goto_9

    .line 449
    .line 450
    :cond_2
    move-object/from16 v19, v11

    .line 451
    .line 452
    move-object v11, v7

    .line 453
    move-object v7, v9

    .line 454
    move-object v9, v10

    .line 455
    move-object v10, v8

    .line 456
    move-object v8, v12

    .line 457
    move-object/from16 v12, v19

    .line 458
    .line 459
    :goto_4
    :try_start_8
    check-cast v1, Ls6/e;

    .line 460
    .line 461
    iget-object v1, v1, Ls6/e;->a:Ljava/lang/String;

    .line 462
    .line 463
    const-string v14, "getCountryCode(...)"

    .line 464
    .line 465
    invoke-static {v1, v14}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 466
    .line 467
    .line 468
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/purchase/google/Marketplace;->constructor-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 469
    .line 470
    .line 471
    move-result-object v1

    .line 472
    iput-object v13, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$0:Ljava/lang/Object;

    .line 473
    .line 474
    iput-object v8, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$1:Ljava/lang/Object;

    .line 475
    .line 476
    iput-object v12, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$2:Ljava/lang/Object;

    .line 477
    .line 478
    iput-object v11, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$3:Ljava/lang/Object;

    .line 479
    .line 480
    iput-object v10, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$4:Ljava/lang/Object;

    .line 481
    .line 482
    iput-object v9, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$5:Ljava/lang/Object;

    .line 483
    .line 484
    iput-object v7, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$6:Ljava/lang/Object;

    .line 485
    .line 486
    iput-object v1, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$7:Ljava/lang/Object;

    .line 487
    .line 488
    iput-object v6, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$8:Ljava/lang/Object;

    .line 489
    .line 490
    iput v4, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->I$0:I

    .line 491
    .line 492
    const/4 v14, 0x3

    .line 493
    iput v14, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->label:I

    .line 494
    .line 495
    invoke-virtual {v0, v11, v2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->getProductDetails-7I980sI(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    move-result-object v14

    .line 499
    if-ne v14, v3, :cond_3

    .line 500
    .line 501
    goto/16 :goto_9

    .line 502
    .line 503
    :cond_3
    move-object/from16 v19, v8

    .line 504
    .line 505
    move-object v8, v1

    .line 506
    move-object v1, v14

    .line 507
    move-object v14, v13

    .line 508
    move-object/from16 v13, v19

    .line 509
    .line 510
    :goto_5
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 511
    .line 512
    invoke-interface {v1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 513
    .line 514
    .line 515
    move-result-object v1

    .line 516
    check-cast v1, Lcom/android/billingclient/api/e;

    .line 517
    .line 518
    invoke-static {v1, v10}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTaskKt;->getOfferByTag-RCouACE(Lcom/android/billingclient/api/e;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 519
    .line 520
    .line 521
    move-result-object v15

    .line 522
    invoke-interface {v15}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 523
    .line 524
    .line 525
    move-result-object v15

    .line 526
    check-cast v15, Lkotlin/Pair;

    .line 527
    .line 528
    invoke-virtual {v15}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 529
    .line 530
    .line 531
    move-result-object v16

    .line 532
    move-object/from16 v5, v16

    .line 533
    .line 534
    check-cast v5, Lcom/android/billingclient/api/e$d;

    .line 535
    .line 536
    invoke-virtual {v15}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 537
    .line 538
    .line 539
    move-result-object v15

    .line 540
    check-cast v15, Lcom/android/billingclient/api/e$b;

    .line 541
    .line 542
    sget-object v16, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask;

    .line 543
    .line 544
    move/from16 p3, v4

    .line 545
    .line 546
    iget-object v4, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 547
    .line 548
    move-object/from16 p8, v4

    .line 549
    .line 550
    iget-object v4, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->appContext:Landroid/content/Context;

    .line 551
    .line 552
    new-instance v17, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;

    .line 553
    .line 554
    iget-object v0, v15, Lcom/android/billingclient/api/e$b;->a:Ljava/lang/String;

    .line 555
    .line 556
    move-object/from16 v18, v4

    .line 557
    .line 558
    const-string v4, "getFormattedPrice(...)"

    .line 559
    .line 560
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 561
    .line 562
    .line 563
    const/4 v4, 0x0

    .line 564
    move-object/from16 p5, v0

    .line 565
    .line 566
    move-object/from16 p7, v4

    .line 567
    .line 568
    move-object/from16 p6, v8

    .line 569
    .line 570
    move-object/from16 p4, v10

    .line 571
    .line 572
    move-object/from16 p2, v11

    .line 573
    .line 574
    move-object/from16 p1, v17

    .line 575
    .line 576
    invoke-direct/range {p1 .. p7}, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/g;)V

    .line 577
    .line 578
    .line 579
    move-object/from16 v4, p1

    .line 580
    .line 581
    move-object/from16 v0, p6

    .line 582
    .line 583
    iput-object v14, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$0:Ljava/lang/Object;

    .line 584
    .line 585
    iput-object v13, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$1:Ljava/lang/Object;

    .line 586
    .line 587
    iput-object v11, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$2:Ljava/lang/Object;

    .line 588
    .line 589
    iput-object v9, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$3:Ljava/lang/Object;

    .line 590
    .line 591
    iput-object v7, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$4:Ljava/lang/Object;

    .line 592
    .line 593
    iput-object v1, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$5:Ljava/lang/Object;

    .line 594
    .line 595
    iput-object v0, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$6:Ljava/lang/Object;

    .line 596
    .line 597
    iput-object v5, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$7:Ljava/lang/Object;

    .line 598
    .line 599
    iput-object v15, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$8:Ljava/lang/Object;

    .line 600
    .line 601
    iput-object v6, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$9:Ljava/lang/Object;

    .line 602
    .line 603
    const/4 v8, 0x4

    .line 604
    iput v8, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->label:I

    .line 605
    .line 606
    move-object/from16 p2, p8

    .line 607
    .line 608
    move-object/from16 p8, v2

    .line 609
    .line 610
    move-object/from16 p6, v4

    .line 611
    .line 612
    move-object/from16 p7, v9

    .line 613
    .line 614
    move-object/from16 p4, v12

    .line 615
    .line 616
    move-object/from16 p3, v13

    .line 617
    .line 618
    move-object/from16 p1, v16

    .line 619
    .line 620
    move-object/from16 p5, v18

    .line 621
    .line 622
    invoke-virtual/range {p1 .. p8}, Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask;->perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Landroid/content/Context;Lcom/apple/mediaservices/amskit/purchase/google/VerifyEligibilityTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 623
    .line 624
    .line 625
    move-result-object v2
    :try_end_8
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_8 .. :try_end_8} :catch_4
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 626
    move-object/from16 v8, p3

    .line 627
    .line 628
    move-object/from16 v9, p7

    .line 629
    .line 630
    move-object/from16 v4, p8

    .line 631
    .line 632
    if-ne v2, v3, :cond_4

    .line 633
    .line 634
    goto/16 :goto_9

    .line 635
    .line 636
    :cond_4
    move-object v12, v8

    .line 637
    move-object v10, v9

    .line 638
    move-object v8, v0

    .line 639
    move-object v9, v1

    .line 640
    move-object v1, v2

    .line 641
    move-object v2, v7

    .line 642
    move-object v7, v5

    .line 643
    :goto_6
    :try_start_9
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 644
    .line 645
    invoke-interface {v1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 646
    .line 647
    .line 648
    move-result-object v0

    .line 649
    check-cast v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;

    .line 650
    .line 651
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;->getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 652
    .line 653
    .line 654
    move-result-object v0

    .line 655
    if-eqz v0, :cond_b

    .line 656
    .line 657
    new-instance v1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;

    .line 658
    .line 659
    const/4 v5, 0x0

    .line 660
    move-object/from16 p4, p0

    .line 661
    .line 662
    move-object/from16 p1, v1

    .line 663
    .line 664
    move-object/from16 p6, v5

    .line 665
    .line 666
    move-object/from16 p3, v7

    .line 667
    .line 668
    move-object/from16 p2, v9

    .line 669
    .line 670
    move-object/from16 p5, v14

    .line 671
    .line 672
    invoke-direct/range {p1 .. p6}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;-><init>(Lcom/android/billingclient/api/e;Lcom/android/billingclient/api/e$d;Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Landroid/app/Activity;Lkotlin/coroutines/Continuation;)V

    .line 673
    .line 674
    .line 675
    move-object/from16 v5, p1

    .line 676
    .line 677
    move-object/from16 v1, p4

    .line 678
    .line 679
    iput-object v12, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$0:Ljava/lang/Object;

    .line 680
    .line 681
    iput-object v11, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$1:Ljava/lang/Object;

    .line 682
    .line 683
    iput-object v10, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$2:Ljava/lang/Object;

    .line 684
    .line 685
    iput-object v2, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$3:Ljava/lang/Object;

    .line 686
    .line 687
    iput-object v8, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$4:Ljava/lang/Object;

    .line 688
    .line 689
    iput-object v15, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$5:Ljava/lang/Object;

    .line 690
    .line 691
    iput-object v0, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$6:Ljava/lang/Object;

    .line 692
    .line 693
    iput-object v6, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$7:Ljava/lang/Object;

    .line 694
    .line 695
    const/4 v7, 0x0

    .line 696
    iput-object v7, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$8:Ljava/lang/Object;

    .line 697
    .line 698
    iput-object v7, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$9:Ljava/lang/Object;

    .line 699
    .line 700
    const/4 v7, 0x5

    .line 701
    iput v7, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->label:I

    .line 702
    .line 703
    invoke-static {v5, v4}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 704
    .line 705
    .line 706
    move-result-object v5

    .line 707
    if-ne v5, v3, :cond_5

    .line 708
    .line 709
    goto/16 :goto_9

    .line 710
    .line 711
    :cond_5
    move-object v7, v15

    .line 712
    :goto_7
    check-cast v5, Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;

    .line 713
    .line 714
    invoke-virtual {v5}, Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;->unbox-impl()Ljava/lang/String;

    .line 715
    .line 716
    .line 717
    move-result-object v5

    .line 718
    invoke-static {v5}, Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;->toString-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 719
    .line 720
    .line 721
    sget-object v9, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;

    .line 722
    .line 723
    iget-object v13, v1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->appContext:Landroid/content/Context;

    .line 724
    .line 725
    iget-object v14, v1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 726
    .line 727
    new-instance v15, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;

    .line 728
    .line 729
    move-object/from16 p3, v5

    .line 730
    .line 731
    new-instance v5, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;

    .line 732
    .line 733
    invoke-direct {v5, v7}, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;-><init>(Lcom/android/billingclient/api/e$b;)V

    .line 734
    .line 735
    .line 736
    const/4 v7, 0x0

    .line 737
    move-object/from16 p4, v5

    .line 738
    .line 739
    move-object/from16 p6, v7

    .line 740
    .line 741
    move-object/from16 p5, v8

    .line 742
    .line 743
    move-object/from16 p2, v11

    .line 744
    .line 745
    move-object/from16 p1, v15

    .line 746
    .line 747
    invoke-direct/range {p1 .. p6}, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;Ljava/lang/String;Lkotlin/jvm/internal/g;)V

    .line 748
    .line 749
    .line 750
    move-object/from16 v7, p1

    .line 751
    .line 752
    move-object/from16 v5, p3

    .line 753
    .line 754
    iput-object v2, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$0:Ljava/lang/Object;

    .line 755
    .line 756
    iput-object v0, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$1:Ljava/lang/Object;

    .line 757
    .line 758
    iput-object v5, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$2:Ljava/lang/Object;

    .line 759
    .line 760
    iput-object v6, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$3:Ljava/lang/Object;

    .line 761
    .line 762
    const/4 v8, 0x0

    .line 763
    iput-object v8, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$4:Ljava/lang/Object;

    .line 764
    .line 765
    iput-object v8, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$5:Ljava/lang/Object;

    .line 766
    .line 767
    iput-object v8, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$6:Ljava/lang/Object;

    .line 768
    .line 769
    iput-object v8, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$7:Ljava/lang/Object;

    .line 770
    .line 771
    const/4 v8, 0x6

    .line 772
    iput v8, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->label:I

    .line 773
    .line 774
    move-object/from16 p5, v0

    .line 775
    .line 776
    move-object/from16 p8, v4

    .line 777
    .line 778
    move-object/from16 p6, v7

    .line 779
    .line 780
    move-object/from16 p1, v9

    .line 781
    .line 782
    move-object/from16 p7, v10

    .line 783
    .line 784
    move-object/from16 p4, v12

    .line 785
    .line 786
    move-object/from16 p2, v13

    .line 787
    .line 788
    move-object/from16 p3, v14

    .line 789
    .line 790
    invoke-virtual/range {p1 .. p8}, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;->perform(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 791
    .line 792
    .line 793
    move-result-object v0
    :try_end_9
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 794
    move-object/from16 v7, p5

    .line 795
    .line 796
    move-object/from16 v4, p8

    .line 797
    .line 798
    if-ne v0, v3, :cond_6

    .line 799
    .line 800
    goto :goto_9

    .line 801
    :cond_6
    move-object v8, v2

    .line 802
    move-object v2, v0

    .line 803
    move-object v0, v6

    .line 804
    move-object v6, v5

    .line 805
    :goto_8
    :try_start_a
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 806
    .line 807
    instance-of v5, v2, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 808
    .line 809
    if-eqz v5, :cond_7

    .line 810
    .line 811
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 812
    .line 813
    invoke-virtual {v2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 814
    .line 815
    .line 816
    move-object v2, v8

    .line 817
    goto :goto_b

    .line 818
    :catchall_5
    move-exception v0

    .line 819
    goto/16 :goto_1

    .line 820
    .line 821
    :catch_5
    move-exception v0

    .line 822
    goto/16 :goto_2

    .line 823
    .line 824
    :cond_7
    instance-of v5, v2, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 825
    .line 826
    if-eqz v5, :cond_a

    .line 827
    .line 828
    iput-object v8, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$0:Ljava/lang/Object;

    .line 829
    .line 830
    iput-object v2, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$1:Ljava/lang/Object;

    .line 831
    .line 832
    iput-object v0, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$2:Ljava/lang/Object;

    .line 833
    .line 834
    const/4 v7, 0x0

    .line 835
    iput-object v7, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->L$3:Ljava/lang/Object;

    .line 836
    .line 837
    const/4 v5, 0x7

    .line 838
    iput v5, v4, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$1;->label:I

    .line 839
    .line 840
    invoke-virtual {v1, v6, v4}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->acknowledgePendingPurchases-V6noIYI(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 841
    .line 842
    .line 843
    move-result-object v1
    :try_end_a
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_a .. :try_end_a} :catch_5
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 844
    if-ne v1, v3, :cond_8

    .line 845
    .line 846
    :goto_9
    return-object v3

    .line 847
    :cond_8
    move-object v3, v2

    .line 848
    move-object v2, v8

    .line 849
    :goto_a
    :try_start_b
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 850
    .line 851
    invoke-interface {v1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 852
    .line 853
    .line 854
    check-cast v3, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 855
    .line 856
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 857
    .line 858
    .line 859
    move-result-object v1

    .line 860
    check-cast v1, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;

    .line 861
    .line 862
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;->getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 863
    .line 864
    .line 865
    move-result-object v7

    .line 866
    :goto_b
    if-eqz v7, :cond_9

    .line 867
    .line 868
    invoke-virtual {v0, v7}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 869
    .line 870
    .line 871
    move-result-object v0

    .line 872
    return-object v0

    .line 873
    :cond_9
    const-string v0, "UpdateTokenTask result missing account"

    .line 874
    .line 875
    new-instance v1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;

    .line 876
    .line 877
    const/4 v3, 0x0

    .line 878
    const/4 v4, 0x0

    .line 879
    const/4 v5, 0x6

    .line 880
    const/4 v6, 0x0

    .line 881
    move-object/from16 p1, v0

    .line 882
    .line 883
    move-object/from16 p0, v1

    .line 884
    .line 885
    move-object/from16 p2, v3

    .line 886
    .line 887
    move-object/from16 p3, v4

    .line 888
    .line 889
    move/from16 p4, v5

    .line 890
    .line 891
    move-object/from16 p5, v6

    .line 892
    .line 893
    invoke-direct/range {p0 .. p5}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 894
    .line 895
    .line 896
    move-object/from16 v0, p0

    .line 897
    .line 898
    throw v0
    :try_end_b
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_b .. :try_end_b} :catch_0
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 899
    :cond_a
    :try_start_c
    new-instance v0, Lai/n;

    .line 900
    .line 901
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 902
    .line 903
    .line 904
    throw v0
    :try_end_c
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_c .. :try_end_c} :catch_5
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    .line 905
    :cond_b
    :try_start_d
    const-string v0, "VerifyEligibilityTask result missing account"

    .line 906
    .line 907
    new-instance v1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;

    .line 908
    .line 909
    const/4 v3, 0x0

    .line 910
    const/4 v4, 0x0

    .line 911
    const/4 v5, 0x6

    .line 912
    const/4 v6, 0x0

    .line 913
    move-object/from16 p1, v0

    .line 914
    .line 915
    move-object/from16 p0, v1

    .line 916
    .line 917
    move-object/from16 p2, v3

    .line 918
    .line 919
    move-object/from16 p3, v4

    .line 920
    .line 921
    move/from16 p4, v5

    .line 922
    .line 923
    move-object/from16 p5, v6

    .line 924
    .line 925
    invoke-direct/range {p0 .. p5}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 926
    .line 927
    .line 928
    move-object/from16 v0, p0

    .line 929
    .line 930
    throw v0
    :try_end_d
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_d .. :try_end_d} :catch_0
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 931
    :goto_c
    move-object v9, v2

    .line 932
    goto :goto_e

    .line 933
    :goto_d
    move-object v9, v2

    .line 934
    goto :goto_f

    .line 935
    :goto_e
    new-instance v1, Lcom/apple/mediaservices/amskit/AMSException;

    .line 936
    .line 937
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 938
    .line 939
    sget-object v3, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 940
    .line 941
    const/16 v4, 0x28

    .line 942
    .line 943
    const/4 v5, 0x0

    .line 944
    const-string v6, "unknown jni error"

    .line 945
    .line 946
    const/4 v7, 0x0

    .line 947
    const/4 v8, 0x0

    .line 948
    move-object/from16 p5, v0

    .line 949
    .line 950
    move-object/from16 p0, v1

    .line 951
    .line 952
    move-object/from16 p1, v2

    .line 953
    .line 954
    move-object/from16 p2, v3

    .line 955
    .line 956
    move/from16 p7, v4

    .line 957
    .line 958
    move-object/from16 p8, v5

    .line 959
    .line 960
    move-object/from16 p3, v6

    .line 961
    .line 962
    move-object/from16 p4, v7

    .line 963
    .line 964
    move-object/from16 p6, v8

    .line 965
    .line 966
    invoke-direct/range {p0 .. p8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 967
    .line 968
    .line 969
    move-object/from16 v0, p0

    .line 970
    .line 971
    invoke-virtual {v9, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 972
    .line 973
    .line 974
    move-result-object v0

    .line 975
    goto :goto_10

    .line 976
    :goto_f
    invoke-virtual {v9, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 977
    .line 978
    .line 979
    move-result-object v0

    .line 980
    :goto_10
    return-object v0

    .line 981
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static synthetic showInAppMessages$default(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Landroid/app/Activity;Loi/l;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 2
    .line 3
    if-eqz p4, :cond_0

    .line 4
    .line 5
    new-instance p2, LO4/a;

    .line 6
    .line 7
    const/4 p4, 0x5

    .line 8
    invoke-direct {p2, p4}, LO4/a;-><init>(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->showInAppMessages(Landroid/app/Activity;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private static final showInAppMessages$lambda$17(Ls6/g$a;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ls6/g$a;->a:Ljava/util/HashSet;

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method


# virtual methods
.method public final acknowledgePendingPurchases(Ls6/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls6/k;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ls6/k;->a()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "getPurchaseToken(...)"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;->constructor-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->acknowledgePendingPurchases-V6noIYI(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public final acknowledgePendingPurchases-V6noIYI(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;-><init>(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->L$3:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 42
    .line 43
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->L$2:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;

    .line 46
    .line 47
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->L$1:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p1, Ls6/b;

    .line 50
    .line 51
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->L$0:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 54
    .line 55
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    .line 58
    goto/16 :goto_3

    .line 59
    .line 60
    :catchall_0
    move-exception v0

    .line 61
    move-object p0, v0

    .line 62
    goto/16 :goto_4

    .line 63
    .line 64
    :catch_0
    move-exception v0

    .line 65
    move-object p0, v0

    .line 66
    goto/16 :goto_5

    .line 67
    .line 68
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 69
    .line 70
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 71
    .line 72
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw p0

    .line 76
    :cond_2
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->L$2:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 79
    .line 80
    iget-object v2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->L$1:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 83
    .line 84
    iget-object v5, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->L$0:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v5, Ljava/lang/String;

    .line 87
    .line 88
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    sget-object v2, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 96
    .line 97
    :try_start_2
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->L$0:Ljava/lang/Object;

    .line 98
    .line 99
    iput-object v2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->L$1:Ljava/lang/Object;

    .line 100
    .line 101
    iput-object v2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->L$2:Ljava/lang/Object;

    .line 102
    .line 103
    iput v4, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->label:I

    .line 104
    .line 105
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->requireBillingIsConnected(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p2

    .line 109
    if-ne p2, v1, :cond_4

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_4
    move-object v5, p1

    .line 113
    move-object p1, v2

    .line 114
    :goto_1
    if-eqz v5, :cond_6

    .line 115
    .line 116
    new-instance p2, Ls6/b;

    .line 117
    .line 118
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 119
    .line 120
    .line 121
    iput-object v5, p2, Ls6/b;->a:Ljava/lang/String;

    .line 122
    .line 123
    iput-object v2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->L$0:Ljava/lang/Object;

    .line 124
    .line 125
    iput-object p2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->L$1:Ljava/lang/Object;

    .line 126
    .line 127
    iput-object v0, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->L$2:Ljava/lang/Object;

    .line 128
    .line 129
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->L$3:Ljava/lang/Object;

    .line 130
    .line 131
    iput v3, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$2;->label:I

    .line 132
    .line 133
    new-instance v3, LNj/l;

    .line 134
    .line 135
    invoke-static {v0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-direct {v3, v4, v0}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v3}, LNj/l;->s()V

    .line 143
    .line 144
    .line 145
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->access$getBillingClient$p(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;)Lcom/android/billingclient/api/a;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$3$billingResult$1$1;

    .line 150
    .line 151
    invoke-direct {v0, v3}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$acknowledgePendingPurchases$3$billingResult$1$1;-><init>(LNj/j;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0, p2, v0}, Lcom/android/billingclient/api/a;->a(Ls6/b;Ls6/c;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v3}, LNj/l;->r()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p2
    :try_end_2
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 161
    if-ne p2, v1, :cond_5

    .line 162
    .line 163
    :goto_2
    return-object v1

    .line 164
    :cond_5
    move-object p0, p1

    .line 165
    move-object p1, v2

    .line 166
    :goto_3
    :try_start_3
    const-string v0, "suspendCancellableCoroutine(...)"

    .line 167
    .line 168
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    check-cast p2, Lcom/android/billingclient/api/d;

    .line 172
    .line 173
    const-string v0, "acknowledgePurchase"

    .line 174
    .line 175
    invoke-static {p2, v0}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTaskKt;->access$requireSuccessfulBillingResult(Lcom/android/billingclient/api/d;Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 179
    .line 180
    invoke-virtual {p0, p2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 181
    .line 182
    .line 183
    move-result-object p0
    :try_end_3
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 184
    return-object p0

    .line 185
    :goto_4
    move-object v8, p0

    .line 186
    move-object v2, p1

    .line 187
    goto :goto_7

    .line 188
    :goto_5
    move-object v2, p1

    .line 189
    goto :goto_8

    .line 190
    :catchall_1
    move-exception v0

    .line 191
    move-object p0, v0

    .line 192
    goto :goto_6

    .line 193
    :cond_6
    :try_start_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 194
    .line 195
    const-string p1, "Purchase token must be set"

    .line 196
    .line 197
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    throw p0
    :try_end_4
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 201
    :catch_1
    move-exception v0

    .line 202
    move-object p0, v0

    .line 203
    goto :goto_8

    .line 204
    :goto_6
    move-object v8, p0

    .line 205
    :goto_7
    new-instance v3, Lcom/apple/mediaservices/amskit/AMSException;

    .line 206
    .line 207
    sget-object v4, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 208
    .line 209
    sget-object v5, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 210
    .line 211
    const/4 v7, 0x0

    .line 212
    const/4 v9, 0x0

    .line 213
    const-string v6, "unknown jni error"

    .line 214
    .line 215
    const/16 v10, 0x28

    .line 216
    .line 217
    const/4 v11, 0x0

    .line 218
    invoke-direct/range {v3 .. v11}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v2, v3}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    goto :goto_9

    .line 226
    :goto_8
    invoke-virtual {v2, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    :goto_9
    return-object p0
.end method

.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->billingClient:Lcom/android/billingclient/api/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/android/billingclient/api/a;->b()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->purchaseResults:LPj/h;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-interface {p0, v0}, LPj/w;->H(Ljava/lang/Throwable;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final getProductDetails-7I980sI(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/android/billingclient/api/e;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;-><init>(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->L$3:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 42
    .line 43
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->L$2:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;

    .line 46
    .line 47
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->L$1:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 50
    .line 51
    iget-object v0, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->L$0:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v0, Ljava/lang/String;

    .line 54
    .line 55
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    .line 58
    goto/16 :goto_3

    .line 59
    .line 60
    :catchall_0
    move-exception v0

    .line 61
    move-object p0, v0

    .line 62
    goto/16 :goto_5

    .line 63
    .line 64
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 65
    .line 66
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 67
    .line 68
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p0

    .line 72
    :cond_2
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->L$2:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 75
    .line 76
    iget-object v2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->L$1:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 79
    .line 80
    iget-object v5, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->L$0:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v5, Ljava/lang/String;

    .line 83
    .line 84
    :try_start_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 85
    .line 86
    .line 87
    goto :goto_1

    .line 88
    :catchall_1
    move-exception v0

    .line 89
    move-object p0, v0

    .line 90
    goto/16 :goto_6

    .line 91
    .line 92
    :catch_0
    move-exception v0

    .line 93
    move-object p0, v0

    .line 94
    goto/16 :goto_8

    .line 95
    .line 96
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    sget-object v2, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 100
    .line 101
    :try_start_2
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->L$0:Ljava/lang/Object;

    .line 102
    .line 103
    iput-object v2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->L$1:Ljava/lang/Object;

    .line 104
    .line 105
    iput-object v2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->L$2:Ljava/lang/Object;

    .line 106
    .line 107
    iput v4, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->label:I

    .line 108
    .line 109
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->requireBillingIsConnected(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    if-ne p2, v1, :cond_4

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_4
    move-object v5, p1

    .line 117
    move-object p1, v2

    .line 118
    :goto_1
    iput-object v5, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->L$0:Ljava/lang/Object;

    .line 119
    .line 120
    iput-object v2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->L$1:Ljava/lang/Object;

    .line 121
    .line 122
    iput-object v0, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->L$2:Ljava/lang/Object;

    .line 123
    .line 124
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->L$3:Ljava/lang/Object;

    .line 125
    .line 126
    iput v3, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$1;->label:I

    .line 127
    .line 128
    new-instance p2, LNj/l;

    .line 129
    .line 130
    invoke-static {v0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-direct {p2, v4, v0}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p2}, LNj/l;->s()V

    .line 138
    .line 139
    .line 140
    new-instance v0, Lcom/android/billingclient/api/f$a;

    .line 141
    .line 142
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 143
    .line 144
    .line 145
    new-instance v3, Lcom/android/billingclient/api/f$b$a;

    .line 146
    .line 147
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 148
    .line 149
    .line 150
    iput-object v5, v3, Lcom/android/billingclient/api/f$b$a;->a:Ljava/lang/String;

    .line 151
    .line 152
    const-string v4, "subs"

    .line 153
    .line 154
    iput-object v4, v3, Lcom/android/billingclient/api/f$b$a;->b:Ljava/lang/String;

    .line 155
    .line 156
    invoke-virtual {v3}, Lcom/android/billingclient/api/f$b$a;->a()Lcom/android/billingclient/api/f$b;

    .line 157
    .line 158
    .line 159
    move-result-object v3

    .line 160
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    invoke-virtual {v0, v3}, Lcom/android/billingclient/api/f$a;->b(Ljava/util/List;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v0}, Lcom/android/billingclient/api/f$a;->a()Lcom/android/billingclient/api/f;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->access$getBillingClient$p(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;)Lcom/android/billingclient/api/a;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    new-instance v3, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$2$productDetailsList$1$1;

    .line 176
    .line 177
    invoke-direct {v3, p2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getProductDetails$2$productDetailsList$1$1;-><init>(LNj/j;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, v0, v3}, Lcom/android/billingclient/api/a;->d(Lcom/android/billingclient/api/f;Ls6/j;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p2}, LNj/l;->r()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object p2
    :try_end_2
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 187
    if-ne p2, v1, :cond_5

    .line 188
    .line 189
    :goto_2
    return-object v1

    .line 190
    :cond_5
    move-object p0, p1

    .line 191
    move-object p1, v2

    .line 192
    move-object v0, v5

    .line 193
    :goto_3
    :try_start_3
    check-cast p2, Ljava/util/List;

    .line 194
    .line 195
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 196
    .line 197
    .line 198
    move-result-object p2

    .line 199
    :cond_6
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    if-eqz v1, :cond_7

    .line 204
    .line 205
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    move-object v2, v1

    .line 210
    check-cast v2, Lcom/android/billingclient/api/e;

    .line 211
    .line 212
    iget-object v2, v2, Lcom/android/billingclient/api/e;->c:Ljava/lang/String;

    .line 213
    .line 214
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 215
    .line 216
    .line 217
    move-result v2

    .line 218
    if-eqz v2, :cond_6

    .line 219
    .line 220
    goto :goto_4

    .line 221
    :catch_1
    move-exception v0

    .line 222
    move-object p0, v0

    .line 223
    goto :goto_9

    .line 224
    :cond_7
    const/4 v1, 0x0

    .line 225
    :goto_4
    check-cast v1, Lcom/android/billingclient/api/e;

    .line 226
    .line 227
    if-eqz v1, :cond_8

    .line 228
    .line 229
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    return-object p0

    .line 234
    :cond_8
    const-string v1, "productDetailsList was null or empty"

    .line 235
    .line 236
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;

    .line 237
    .line 238
    const/4 v4, 0x6

    .line 239
    const/4 v5, 0x0

    .line 240
    const/4 v2, 0x0

    .line 241
    const/4 v3, 0x0

    .line 242
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 243
    .line 244
    .line 245
    throw v0
    :try_end_3
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 246
    :goto_5
    move-object v8, p0

    .line 247
    goto :goto_7

    .line 248
    :goto_6
    move-object p1, v2

    .line 249
    goto :goto_5

    .line 250
    :goto_7
    new-instance v3, Lcom/apple/mediaservices/amskit/AMSException;

    .line 251
    .line 252
    sget-object v4, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 253
    .line 254
    sget-object v5, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 255
    .line 256
    const/4 v7, 0x0

    .line 257
    const/4 v9, 0x0

    .line 258
    const-string v6, "unknown jni error"

    .line 259
    .line 260
    const/16 v10, 0x28

    .line 261
    .line 262
    const/4 v11, 0x0

    .line 263
    invoke-direct/range {v3 .. v11}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {p1, v3}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 267
    .line 268
    .line 269
    move-result-object p0

    .line 270
    goto :goto_a

    .line 271
    :goto_8
    move-object p1, v2

    .line 272
    :goto_9
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 273
    .line 274
    .line 275
    move-result-object p0

    .line 276
    :goto_a
    return-object p0
.end method

.method public final getUserConfig(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ls6/e;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p1}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->access$getBillingClient$p(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;)Lcom/android/billingclient/api/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    new-instance p1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getUserConfig$2$1;

    .line 19
    .line 20
    invoke-direct {p1, v0}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$getUserConfig$2$1;-><init>(LNj/j;)V

    .line 21
    .line 22
    .line 23
    check-cast p0, Lcom/android/billingclient/api/b;

    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    new-instance v1, Ls6/u;

    .line 29
    .line 30
    invoke-direct {v1, p0, p1}, Ls6/u;-><init>(Lcom/android/billingclient/api/b;Ls6/f;)V

    .line 31
    .line 32
    .line 33
    new-instance v4, LRe/o3;

    .line 34
    .line 35
    invoke-direct {v4, p0, p1}, LRe/o3;-><init>(Lcom/android/billingclient/api/b;Ls6/f;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->i()Landroid/os/Handler;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->g()Ljava/util/concurrent/ExecutorService;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    const-wide/16 v2, 0x7530

    .line 47
    .line 48
    invoke-static/range {v1 .. v6}, Lcom/android/billingclient/api/b;->h(Ljava/util/concurrent/Callable;JLjava/lang/Runnable;Landroid/os/Handler;Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/Future;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    if-nez v1, :cond_0

    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/android/billingclient/api/b;->l()Lcom/android/billingclient/api/d;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    sget-object v2, Lcom/google/android/gms/internal/play_billing/A2;->zzy:Lcom/google/android/gms/internal/play_billing/A2;

    .line 59
    .line 60
    const/16 v3, 0xd

    .line 61
    .line 62
    invoke-virtual {p0, v3, v1, v2}, Lcom/android/billingclient/api/b;->u(ILcom/android/billingclient/api/d;Lcom/google/android/gms/internal/play_billing/A2;)V

    .line 63
    .line 64
    .line 65
    const/4 p0, 0x0

    .line 66
    invoke-interface {p1, v1, p0}, Ls6/f;->onBillingConfigResponse(Lcom/android/billingclient/api/d;Ls6/e;)V

    .line 67
    .line 68
    .line 69
    :cond_0
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 74
    .line 75
    return-object p0
.end method

.method public final purchase-DFOHRDs(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "I",
            "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;",
            "Lcom/apple/mediaservices/amskit/authentication/AuthContext;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object v0, p7

    .line 2
    new-instance p7, Lcom/apple/mediaservices/amskit/purchase/google/a;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-direct {p7, v0, p0, p8, v1}, Lcom/apple/mediaservices/amskit/purchase/google/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 6
    .line 7
    .line 8
    move-object p8, p9

    .line 9
    invoke-direct/range {p0 .. p8}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->runPurchase-nV0Vn4s(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILoi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final purchase-DFOHRDs$AMSKit_fullRelease(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "I",
            "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;",
            "Lcom/apple/mediaservices/amskit/authentication/AuthContext;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object v0, p7

    .line 2
    new-instance p7, Lcom/apple/mediaservices/amskit/purchase/google/b;

    .line 3
    .line 4
    invoke-direct {p7, p8, v0, p0}, Lcom/apple/mediaservices/amskit/purchase/google/b;-><init>(Lcom/apple/mediaservices/amskit/authentication/AuthContext;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;)V

    .line 5
    .line 6
    .line 7
    move-object p8, p9

    .line 8
    invoke-direct/range {p0 .. p8}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->runPurchase-nV0Vn4s(Landroid/app/Activity;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Ljava/lang/String;Ljava/lang/String;ILoi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final queryPurchases(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/util/List<",
            "Ls6/k;",
            ">;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;-><init>(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;->L$3:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 42
    .line 43
    iget-object v1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;->L$2:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v1, Ls6/p;

    .line 46
    .line 47
    iget-object v1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;->L$1:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;

    .line 50
    .line 51
    iget-object v0, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;->L$0:Ljava/lang/Object;

    .line 52
    .line 53
    move-object v1, v0

    .line 54
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 55
    .line 56
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    .line 59
    goto/16 :goto_3

    .line 60
    .line 61
    :catchall_0
    move-exception v0

    .line 62
    move-object p0, v0

    .line 63
    goto/16 :goto_4

    .line 64
    .line 65
    :catch_0
    move-exception v0

    .line 66
    move-object p0, v0

    .line 67
    goto/16 :goto_5

    .line 68
    .line 69
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 70
    .line 71
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 72
    .line 73
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p0

    .line 77
    :cond_2
    iget-object v2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;->L$1:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v2, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 80
    .line 81
    iget-object v5, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;->L$0:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v5, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 84
    .line 85
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 86
    .line 87
    .line 88
    move-object p1, v2

    .line 89
    goto :goto_1

    .line 90
    :catchall_1
    move-exception v0

    .line 91
    move-object p0, v0

    .line 92
    goto :goto_6

    .line 93
    :catch_1
    move-exception v0

    .line 94
    move-object p0, v0

    .line 95
    goto :goto_8

    .line 96
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 100
    .line 101
    :try_start_2
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;->L$0:Ljava/lang/Object;

    .line 102
    .line 103
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;->L$1:Ljava/lang/Object;

    .line 104
    .line 105
    iput v4, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;->label:I

    .line 106
    .line 107
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->requireBillingIsConnected(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v2
    :try_end_2
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 111
    if-ne v2, v1, :cond_4

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_4
    move-object v5, p1

    .line 115
    :goto_1
    :try_start_3
    new-instance v2, Ls6/p$a;

    .line 116
    .line 117
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 118
    .line 119
    .line 120
    const-string v6, "subs"

    .line 121
    .line 122
    iput-object v6, v2, Ls6/p$a;->a:Ljava/lang/String;

    .line 123
    .line 124
    new-instance v6, Ls6/p;

    .line 125
    .line 126
    invoke-direct {v6, v2}, Ls6/p;-><init>(Ls6/p$a;)V

    .line 127
    .line 128
    .line 129
    iput-object v5, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;->L$0:Ljava/lang/Object;

    .line 130
    .line 131
    iput-object v0, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;->L$1:Ljava/lang/Object;

    .line 132
    .line 133
    iput-object v6, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;->L$2:Ljava/lang/Object;

    .line 134
    .line 135
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;->L$3:Ljava/lang/Object;

    .line 136
    .line 137
    iput v3, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$1;->label:I

    .line 138
    .line 139
    new-instance v2, LNj/l;

    .line 140
    .line 141
    invoke-static {v0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-direct {v2, v4, v0}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v2}, LNj/l;->s()V

    .line 149
    .line 150
    .line 151
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->access$getBillingClient$p(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;)Lcom/android/billingclient/api/a;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$2$1$1;

    .line 156
    .line 157
    invoke-direct {v0, v2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$queryPurchases$2$1$1;-><init>(LNj/j;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p0, v6, v0}, Lcom/android/billingclient/api/a;->e(Ls6/p;Ls6/m;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v2}, LNj/l;->r()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p0
    :try_end_3
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 167
    if-ne p0, v1, :cond_5

    .line 168
    .line 169
    :goto_2
    return-object v1

    .line 170
    :cond_5
    move-object v1, p1

    .line 171
    move-object p1, p0

    .line 172
    move-object p0, v1

    .line 173
    move-object v1, v5

    .line 174
    :goto_3
    :try_start_4
    check-cast p1, Ljava/util/List;

    .line 175
    .line 176
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 177
    .line 178
    .line 179
    move-result-object p0
    :try_end_4
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 180
    return-object p0

    .line 181
    :goto_4
    move-object v5, p0

    .line 182
    move-object p1, v1

    .line 183
    goto :goto_9

    .line 184
    :goto_5
    move-object p1, v1

    .line 185
    goto :goto_a

    .line 186
    :goto_6
    move-object p1, v5

    .line 187
    :goto_7
    move-object v5, p0

    .line 188
    goto :goto_9

    .line 189
    :goto_8
    move-object p1, v5

    .line 190
    goto :goto_a

    .line 191
    :catchall_2
    move-exception v0

    .line 192
    move-object p0, v0

    .line 193
    goto :goto_7

    .line 194
    :catch_2
    move-exception v0

    .line 195
    move-object p0, v0

    .line 196
    goto :goto_a

    .line 197
    :goto_9
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 198
    .line 199
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 200
    .line 201
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 202
    .line 203
    const/4 v4, 0x0

    .line 204
    const/4 v6, 0x0

    .line 205
    const-string v3, "unknown jni error"

    .line 206
    .line 207
    const/16 v7, 0x28

    .line 208
    .line 209
    const/4 v8, 0x0

    .line 210
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 214
    .line 215
    .line 216
    move-result-object p0

    .line 217
    goto :goto_b

    .line 218
    :goto_a
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 219
    .line 220
    .line 221
    move-result-object p0

    .line 222
    :goto_b
    return-object p0
.end method

.method public final recoverPurchaseTokenAndAcknowledgePurchase(Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bag/Bag;",
            "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;",
            "Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$RecoverPurchaseTokenResult;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p4

    .line 4
    .line 5
    instance-of v2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    move-object v2, v0

    .line 10
    check-cast v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;

    .line 11
    .line 12
    iget v3, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->label:I

    .line 13
    .line 14
    const/high16 v4, -0x80000000

    .line 15
    .line 16
    and-int v5, v3, v4

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    sub-int/2addr v3, v4

    .line 21
    iput v3, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->label:I

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;

    .line 25
    .line 26
    invoke-direct {v2, v1, v0}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;-><init>(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-object v0, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->result:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object v3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget v4, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->label:I

    .line 34
    .line 35
    const/4 v5, 0x1

    .line 36
    const-string v6, "GooglePurchaseTask"

    .line 37
    .line 38
    const/4 v8, 0x5

    .line 39
    const/4 v9, 0x4

    .line 40
    const/4 v10, 0x3

    .line 41
    const/4 v11, 0x2

    .line 42
    if-eqz v4, :cond_6

    .line 43
    .line 44
    if-eq v4, v5, :cond_5

    .line 45
    .line 46
    if-eq v4, v11, :cond_4

    .line 47
    .line 48
    if-eq v4, v10, :cond_3

    .line 49
    .line 50
    if-eq v4, v9, :cond_2

    .line 51
    .line 52
    if-ne v4, v8, :cond_1

    .line 53
    .line 54
    iget v4, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->I$0:I

    .line 55
    .line 56
    iget-object v11, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$8:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast v11, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 59
    .line 60
    iget-object v13, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$7:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v13, Ls6/k;

    .line 63
    .line 64
    iget-object v14, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$6:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v14, Ljava/util/Iterator;

    .line 67
    .line 68
    iget-object v15, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$5:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v15, Ljava/util/List;

    .line 71
    .line 72
    iget-object v7, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$4:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v7, Lkotlin/jvm/internal/F;

    .line 75
    .line 76
    iget-object v8, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$3:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v8, Ljava/lang/String;

    .line 79
    .line 80
    iget-object v9, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$2:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v9, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 83
    .line 84
    iget-object v12, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$1:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v12, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    .line 87
    .line 88
    iget-object v10, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$0:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v10, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 91
    .line 92
    :try_start_0
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    .line 94
    .line 95
    move-object v5, v11

    .line 96
    move-object v11, v7

    .line 97
    move-object v7, v5

    .line 98
    move-object v5, v12

    .line 99
    move-object v12, v8

    .line 100
    move-object v8, v10

    .line 101
    move-object v10, v15

    .line 102
    move-object v15, v5

    .line 103
    const/4 v5, 0x0

    .line 104
    goto/16 :goto_c

    .line 105
    .line 106
    :catchall_0
    move-exception v0

    .line 107
    goto/16 :goto_13

    .line 108
    .line 109
    :catch_0
    move-exception v0

    .line 110
    goto/16 :goto_1a

    .line 111
    .line 112
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 113
    .line 114
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 115
    .line 116
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    throw v0

    .line 120
    :cond_2
    iget v4, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->I$0:I

    .line 121
    .line 122
    iget-object v7, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$8:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v7, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 125
    .line 126
    iget-object v8, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$7:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast v8, Ls6/k;

    .line 129
    .line 130
    iget-object v9, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$6:Ljava/lang/Object;

    .line 131
    .line 132
    check-cast v9, Ljava/util/Iterator;

    .line 133
    .line 134
    iget-object v10, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$5:Ljava/lang/Object;

    .line 135
    .line 136
    check-cast v10, Ljava/util/List;

    .line 137
    .line 138
    iget-object v11, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$4:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v11, Lkotlin/jvm/internal/F;

    .line 141
    .line 142
    iget-object v12, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$3:Ljava/lang/Object;

    .line 143
    .line 144
    check-cast v12, Ljava/lang/String;

    .line 145
    .line 146
    iget-object v13, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$2:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast v13, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 149
    .line 150
    iget-object v14, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$1:Ljava/lang/Object;

    .line 151
    .line 152
    check-cast v14, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    .line 153
    .line 154
    iget-object v15, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$0:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v15, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 157
    .line 158
    :try_start_1
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 159
    .line 160
    .line 161
    move-object/from16 v22, v14

    .line 162
    .line 163
    move-object v14, v2

    .line 164
    const/4 v2, 0x4

    .line 165
    goto/16 :goto_8

    .line 166
    .line 167
    :catchall_1
    move-exception v0

    .line 168
    move-object v9, v13

    .line 169
    goto/16 :goto_13

    .line 170
    .line 171
    :catch_1
    move-exception v0

    .line 172
    move-object v1, v2

    .line 173
    :goto_1
    const/4 v2, 0x0

    .line 174
    const/16 v17, 0x4

    .line 175
    .line 176
    goto/16 :goto_15

    .line 177
    .line 178
    :cond_3
    iget v4, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->I$0:I

    .line 179
    .line 180
    iget-object v7, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$9:Ljava/lang/Object;

    .line 181
    .line 182
    check-cast v7, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 183
    .line 184
    iget-object v8, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$8:Ljava/lang/Object;

    .line 185
    .line 186
    check-cast v8, Ljava/lang/String;

    .line 187
    .line 188
    iget-object v9, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$7:Ljava/lang/Object;

    .line 189
    .line 190
    check-cast v9, Ls6/k;

    .line 191
    .line 192
    iget-object v10, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$6:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast v10, Ljava/util/Iterator;

    .line 195
    .line 196
    iget-object v11, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$5:Ljava/lang/Object;

    .line 197
    .line 198
    check-cast v11, Ljava/util/List;

    .line 199
    .line 200
    iget-object v12, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$4:Ljava/lang/Object;

    .line 201
    .line 202
    check-cast v12, Lkotlin/jvm/internal/F;

    .line 203
    .line 204
    iget-object v13, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$3:Ljava/lang/Object;

    .line 205
    .line 206
    check-cast v13, Ljava/lang/String;

    .line 207
    .line 208
    iget-object v14, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$2:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast v14, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 211
    .line 212
    iget-object v15, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$1:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast v15, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    .line 215
    .line 216
    iget-object v5, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$0:Ljava/lang/Object;

    .line 217
    .line 218
    check-cast v5, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 219
    .line 220
    :try_start_2
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_2
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 221
    .line 222
    .line 223
    move-object/from16 v20, v14

    .line 224
    .line 225
    move-object v14, v2

    .line 226
    move-object v2, v7

    .line 227
    move-object v7, v11

    .line 228
    move-object v11, v15

    .line 229
    move-object v15, v10

    .line 230
    move-object v10, v5

    .line 231
    move-object v5, v9

    .line 232
    move-object/from16 v9, v20

    .line 233
    .line 234
    move-object/from16 v20, v8

    .line 235
    .line 236
    move-object v8, v12

    .line 237
    move-object/from16 v23, v13

    .line 238
    .line 239
    goto/16 :goto_7

    .line 240
    .line 241
    :catchall_2
    move-exception v0

    .line 242
    goto/16 :goto_12

    .line 243
    .line 244
    :catch_2
    move-exception v0

    .line 245
    move-object v8, v5

    .line 246
    move-object v5, v14

    .line 247
    move-object/from16 v22, v15

    .line 248
    .line 249
    const/16 v17, 0x4

    .line 250
    .line 251
    move-object v14, v2

    .line 252
    move-object v15, v10

    .line 253
    move-object v10, v11

    .line 254
    move-object v11, v12

    .line 255
    move-object v12, v13

    .line 256
    const/4 v2, 0x0

    .line 257
    goto/16 :goto_16

    .line 258
    .line 259
    :cond_4
    iget-object v4, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$5:Ljava/lang/Object;

    .line 260
    .line 261
    check-cast v4, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 262
    .line 263
    iget-object v5, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$4:Ljava/lang/Object;

    .line 264
    .line 265
    check-cast v5, Ljava/util/List;

    .line 266
    .line 267
    iget-object v7, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$3:Ljava/lang/Object;

    .line 268
    .line 269
    move-object v9, v7

    .line 270
    check-cast v9, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 271
    .line 272
    iget-object v7, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$2:Ljava/lang/Object;

    .line 273
    .line 274
    check-cast v7, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    .line 275
    .line 276
    iget-object v8, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$1:Ljava/lang/Object;

    .line 277
    .line 278
    check-cast v8, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 279
    .line 280
    iget-object v10, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$0:Ljava/lang/Object;

    .line 281
    .line 282
    check-cast v10, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 283
    .line 284
    :try_start_3
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_3
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 285
    .line 286
    .line 287
    const/4 v15, 0x1

    .line 288
    goto/16 :goto_4

    .line 289
    .line 290
    :cond_5
    iget-object v4, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$4:Ljava/lang/Object;

    .line 291
    .line 292
    check-cast v4, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 293
    .line 294
    iget-object v5, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$3:Ljava/lang/Object;

    .line 295
    .line 296
    move-object v9, v5

    .line 297
    check-cast v9, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 298
    .line 299
    iget-object v5, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$2:Ljava/lang/Object;

    .line 300
    .line 301
    check-cast v5, Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;

    .line 302
    .line 303
    iget-object v7, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$1:Ljava/lang/Object;

    .line 304
    .line 305
    check-cast v7, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 306
    .line 307
    iget-object v8, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$0:Ljava/lang/Object;

    .line 308
    .line 309
    check-cast v8, Lcom/apple/mediaservices/amskit/bag/Bag;

    .line 310
    .line 311
    :try_start_4
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_4
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 312
    .line 313
    .line 314
    move-object/from16 v26, v7

    .line 315
    .line 316
    move-object v7, v0

    .line 317
    move-object v0, v8

    .line 318
    move-object v8, v9

    .line 319
    move-object v9, v4

    .line 320
    move-object/from16 v4, v26

    .line 321
    .line 322
    goto :goto_2

    .line 323
    :cond_6
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 324
    .line 325
    .line 326
    sget-object v9, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 327
    .line 328
    move-object/from16 v0, p1

    .line 329
    .line 330
    :try_start_5
    iput-object v0, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$0:Ljava/lang/Object;

    .line 331
    .line 332
    move-object/from16 v4, p2

    .line 333
    .line 334
    iput-object v4, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$1:Ljava/lang/Object;

    .line 335
    .line 336
    move-object/from16 v5, p3

    .line 337
    .line 338
    iput-object v5, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$2:Ljava/lang/Object;

    .line 339
    .line 340
    iput-object v9, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$3:Ljava/lang/Object;

    .line 341
    .line 342
    iput-object v9, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$4:Ljava/lang/Object;

    .line 343
    .line 344
    const/4 v7, 0x1

    .line 345
    iput v7, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->label:I

    .line 346
    .line 347
    invoke-virtual {v1, v2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->queryPurchases(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 348
    .line 349
    .line 350
    move-result-object v7
    :try_end_5
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 351
    if-ne v7, v3, :cond_7

    .line 352
    .line 353
    goto/16 :goto_b

    .line 354
    .line 355
    :cond_7
    move-object v8, v9

    .line 356
    :goto_2
    :try_start_6
    check-cast v7, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 357
    .line 358
    invoke-interface {v7}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v7

    .line 362
    check-cast v7, Ljava/lang/Iterable;

    .line 363
    .line 364
    new-instance v10, Ljava/util/ArrayList;

    .line 365
    .line 366
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 367
    .line 368
    .line 369
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 370
    .line 371
    .line 372
    move-result-object v7

    .line 373
    :cond_8
    :goto_3
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 374
    .line 375
    .line 376
    move-result v12

    .line 377
    if-eqz v12, :cond_9

    .line 378
    .line 379
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    move-result-object v12

    .line 383
    move-object v13, v12

    .line 384
    check-cast v13, Ls6/k;

    .line 385
    .line 386
    iget-object v13, v13, Ls6/k;->c:Lorg/json/JSONObject;

    .line 387
    .line 388
    const-string v14, "acknowledged"

    .line 389
    .line 390
    const/4 v15, 0x1

    .line 391
    invoke-virtual {v13, v14, v15}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 392
    .line 393
    .line 394
    move-result v13

    .line 395
    if-nez v13, :cond_8

    .line 396
    .line 397
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 398
    .line 399
    .line 400
    goto :goto_3

    .line 401
    :catchall_3
    move-exception v0

    .line 402
    move-object v9, v8

    .line 403
    goto/16 :goto_13

    .line 404
    .line 405
    :catch_3
    move-exception v0

    .line 406
    move-object v9, v8

    .line 407
    goto/16 :goto_1a

    .line 408
    .line 409
    :cond_9
    const/4 v15, 0x1

    .line 410
    iput-object v0, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$0:Ljava/lang/Object;

    .line 411
    .line 412
    iput-object v4, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$1:Ljava/lang/Object;

    .line 413
    .line 414
    iput-object v5, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$2:Ljava/lang/Object;

    .line 415
    .line 416
    iput-object v8, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$3:Ljava/lang/Object;

    .line 417
    .line 418
    iput-object v10, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$4:Ljava/lang/Object;

    .line 419
    .line 420
    iput-object v9, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$5:Ljava/lang/Object;

    .line 421
    .line 422
    iput v11, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->label:I

    .line 423
    .line 424
    invoke-virtual {v1, v2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->getUserConfig(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v7
    :try_end_6
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 428
    if-ne v7, v3, :cond_a

    .line 429
    .line 430
    goto/16 :goto_b

    .line 431
    .line 432
    :cond_a
    move-object/from16 v26, v10

    .line 433
    .line 434
    move-object v10, v0

    .line 435
    move-object v0, v7

    .line 436
    move-object v7, v5

    .line 437
    move-object/from16 v5, v26

    .line 438
    .line 439
    move-object/from16 v26, v8

    .line 440
    .line 441
    move-object v8, v4

    .line 442
    move-object v4, v9

    .line 443
    move-object/from16 v9, v26

    .line 444
    .line 445
    :goto_4
    :try_start_7
    check-cast v0, Ls6/e;

    .line 446
    .line 447
    iget-object v0, v0, Ls6/e;->a:Ljava/lang/String;

    .line 448
    .line 449
    const-string v11, "getCountryCode(...)"

    .line 450
    .line 451
    invoke-static {v0, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 452
    .line 453
    .line 454
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/purchase/google/Marketplace;->constructor-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 455
    .line 456
    .line 457
    move-result-object v0

    .line 458
    new-instance v11, Lkotlin/jvm/internal/F;

    .line 459
    .line 460
    invoke-direct {v11}, Lkotlin/jvm/internal/F;-><init>()V

    .line 461
    .line 462
    .line 463
    iput-object v8, v11, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 464
    .line 465
    new-instance v8, Ljava/util/ArrayList;

    .line 466
    .line 467
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 468
    .line 469
    .line 470
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 471
    .line 472
    .line 473
    move-result-object v5
    :try_end_7
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 474
    move-object v12, v9

    .line 475
    move-object v9, v5

    .line 476
    move-object v5, v12

    .line 477
    move-object v12, v10

    .line 478
    move-object v10, v8

    .line 479
    move-object v8, v12

    .line 480
    move-object v12, v0

    .line 481
    move-object v14, v7

    .line 482
    move-object v7, v4

    .line 483
    const/4 v4, 0x0

    .line 484
    :goto_5
    :try_start_8
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 485
    .line 486
    .line 487
    move-result v0

    .line 488
    if-eqz v0, :cond_13

    .line 489
    .line 490
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    move-result-object v0

    .line 494
    move-object v13, v0

    .line 495
    check-cast v13, Ls6/k;

    .line 496
    .line 497
    invoke-virtual {v13}, Ls6/k;->b()Ljava/util/ArrayList;

    .line 498
    .line 499
    .line 500
    move-result-object v0

    .line 501
    invoke-static {v0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    move-result-object v0

    .line 505
    check-cast v0, Ljava/lang/String;

    .line 506
    .line 507
    if-eqz v0, :cond_b

    .line 508
    .line 509
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/purchase/google/StoreSKU;->constructor-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v0

    .line 513
    goto :goto_6

    .line 514
    :catchall_4
    move-exception v0

    .line 515
    move-object v9, v5

    .line 516
    goto/16 :goto_13

    .line 517
    .line 518
    :catch_4
    move-exception v0

    .line 519
    move-object v9, v5

    .line 520
    goto/16 :goto_1a

    .line 521
    .line 522
    :cond_b
    const/4 v0, 0x0

    .line 523
    :goto_6
    if-nez v0, :cond_c

    .line 524
    .line 525
    const-string v0, "Found purchase with empty product list"

    .line 526
    .line 527
    invoke-static {v6, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 528
    .line 529
    .line 530
    move-result v0

    .line 531
    invoke-static {v0}, LNj/K;->c(I)V
    :try_end_8
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_8 .. :try_end_8} :catch_4
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 532
    .line 533
    .line 534
    move-object v0, v11

    .line 535
    move-object v11, v7

    .line 536
    move-object v7, v0

    .line 537
    move-object v0, v9

    .line 538
    move-object v15, v10

    .line 539
    move-object v9, v5

    .line 540
    move-object v10, v8

    .line 541
    move-object v8, v12

    .line 542
    move-object v12, v14

    .line 543
    move-object v14, v2

    .line 544
    const/4 v2, 0x4

    .line 545
    goto/16 :goto_a

    .line 546
    .line 547
    :cond_c
    :try_start_9
    iput-object v8, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$0:Ljava/lang/Object;

    .line 548
    .line 549
    iput-object v14, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$1:Ljava/lang/Object;

    .line 550
    .line 551
    iput-object v5, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$2:Ljava/lang/Object;

    .line 552
    .line 553
    iput-object v12, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$3:Ljava/lang/Object;

    .line 554
    .line 555
    iput-object v11, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$4:Ljava/lang/Object;

    .line 556
    .line 557
    iput-object v10, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$5:Ljava/lang/Object;

    .line 558
    .line 559
    iput-object v9, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$6:Ljava/lang/Object;

    .line 560
    .line 561
    iput-object v13, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$7:Ljava/lang/Object;

    .line 562
    .line 563
    iput-object v0, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$8:Ljava/lang/Object;

    .line 564
    .line 565
    iput-object v7, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$9:Ljava/lang/Object;

    .line 566
    .line 567
    iput v4, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->I$0:I

    .line 568
    .line 569
    const/4 v15, 0x3

    .line 570
    iput v15, v2, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->label:I

    .line 571
    .line 572
    invoke-virtual {v1, v0, v2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->getProductDetails-7I980sI(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 573
    .line 574
    .line 575
    move-result-object v15
    :try_end_9
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_9 .. :try_end_9} :catch_d
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 576
    if-ne v15, v3, :cond_d

    .line 577
    .line 578
    goto/16 :goto_b

    .line 579
    .line 580
    :cond_d
    move-object/from16 v20, v14

    .line 581
    .line 582
    move-object v14, v2

    .line 583
    move-object v2, v7

    .line 584
    move-object v7, v10

    .line 585
    move-object v10, v8

    .line 586
    move-object v8, v11

    .line 587
    move-object/from16 v11, v20

    .line 588
    .line 589
    move-object/from16 v20, v0

    .line 590
    .line 591
    move-object/from16 v23, v12

    .line 592
    .line 593
    move-object v0, v15

    .line 594
    move-object v15, v9

    .line 595
    move-object v9, v5

    .line 596
    move-object v5, v13

    .line 597
    :goto_7
    :try_start_a
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 598
    .line 599
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 600
    .line 601
    .line 602
    move-result-object v0

    .line 603
    check-cast v0, Lcom/android/billingclient/api/e;
    :try_end_a
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_a .. :try_end_a} :catch_b
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    .line 604
    .line 605
    const/4 v12, 0x0

    .line 606
    :try_start_b
    invoke-static {v0, v12}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTaskKt;->getOfferByTag-RCouACE(Lcom/android/billingclient/api/e;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 607
    .line 608
    .line 609
    move-result-object v0
    :try_end_b
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_b .. :try_end_b} :catch_c
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 610
    :try_start_c
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 611
    .line 612
    .line 613
    move-result-object v0

    .line 614
    check-cast v0, Lkotlin/Pair;

    .line 615
    .line 616
    invoke-virtual {v0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 617
    .line 618
    .line 619
    move-result-object v0

    .line 620
    check-cast v0, Lcom/android/billingclient/api/e$b;

    .line 621
    .line 622
    sget-object v12, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;->INSTANCE:Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;

    .line 623
    .line 624
    iget-object v13, v1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->appContext:Landroid/content/Context;

    .line 625
    .line 626
    move-object/from16 p1, v12

    .line 627
    .line 628
    iget-object v12, v1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->amsKit:Lcom/apple/mediaservices/amskit/AMSKit;

    .line 629
    .line 630
    move-object/from16 p2, v12

    .line 631
    .line 632
    iget-object v12, v8, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 633
    .line 634
    check-cast v12, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 635
    .line 636
    new-instance v19, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;

    .line 637
    .line 638
    move-object/from16 p3, v12

    .line 639
    .line 640
    invoke-virtual {v5}, Ls6/k;->a()Ljava/lang/String;

    .line 641
    .line 642
    .line 643
    move-result-object v12

    .line 644
    move-object/from16 v25, v13

    .line 645
    .line 646
    const-string v13, "getPurchaseToken(...)"

    .line 647
    .line 648
    invoke-static {v12, v13}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 649
    .line 650
    .line 651
    invoke-static {v12}, Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;->constructor-impl(Ljava/lang/String;)Ljava/lang/String;

    .line 652
    .line 653
    .line 654
    move-result-object v21

    .line 655
    new-instance v12, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;

    .line 656
    .line 657
    invoke-direct {v12, v0}, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;-><init>(Lcom/android/billingclient/api/e$b;)V

    .line 658
    .line 659
    .line 660
    const/16 v24, 0x0

    .line 661
    .line 662
    move-object/from16 v22, v12

    .line 663
    .line 664
    invoke-direct/range {v19 .. v24}, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$PriceInfo;Ljava/lang/String;Lkotlin/jvm/internal/g;)V
    :try_end_c
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_c .. :try_end_c} :catch_b
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 665
    .line 666
    .line 667
    move-object/from16 v12, v23

    .line 668
    .line 669
    :try_start_d
    new-instance v13, Lcom/apple/mediaservices/amskit/purchase/google/c;

    .line 670
    .line 671
    invoke-direct {v13, v11, v1}, Lcom/apple/mediaservices/amskit/purchase/google/c;-><init>(Lcom/apple/mediaservices/amskit/network/FinanceRequestHandler;Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;)V

    .line 672
    .line 673
    .line 674
    iput-object v10, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$0:Ljava/lang/Object;

    .line 675
    .line 676
    iput-object v11, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$1:Ljava/lang/Object;

    .line 677
    .line 678
    iput-object v9, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$2:Ljava/lang/Object;

    .line 679
    .line 680
    iput-object v12, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$3:Ljava/lang/Object;

    .line 681
    .line 682
    iput-object v8, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$4:Ljava/lang/Object;

    .line 683
    .line 684
    iput-object v7, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$5:Ljava/lang/Object;

    .line 685
    .line 686
    iput-object v15, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$6:Ljava/lang/Object;

    .line 687
    .line 688
    iput-object v5, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$7:Ljava/lang/Object;

    .line 689
    .line 690
    iput-object v2, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$8:Ljava/lang/Object;
    :try_end_d
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_d .. :try_end_d} :catch_a
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 691
    .line 692
    move-object/from16 v20, v2

    .line 693
    .line 694
    const/4 v2, 0x0

    .line 695
    :try_start_e
    iput-object v2, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$9:Ljava/lang/Object;
    :try_end_e
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_e .. :try_end_e} :catch_9
    .catchall {:try_start_e .. :try_end_e} :catchall_6

    .line 696
    .line 697
    :try_start_f
    iput v4, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->I$0:I

    .line 698
    .line 699
    const/4 v2, 0x4

    .line 700
    iput v2, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->label:I
    :try_end_f
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_f .. :try_end_f} :catch_8
    .catchall {:try_start_f .. :try_end_f} :catchall_6

    .line 701
    .line 702
    move-object/from16 v17, v7

    .line 703
    .line 704
    move-object/from16 v21, v9

    .line 705
    .line 706
    move-object/from16 v22, v11

    .line 707
    .line 708
    move-object/from16 v23, v12

    .line 709
    .line 710
    move-object/from16 v12, v19

    .line 711
    .line 712
    move-object/from16 v7, p1

    .line 713
    .line 714
    move-object/from16 v9, p2

    .line 715
    .line 716
    move-object/from16 v11, p3

    .line 717
    .line 718
    move-object/from16 v19, v8

    .line 719
    .line 720
    move-object/from16 v8, v25

    .line 721
    .line 722
    :try_start_10
    invoke-virtual/range {v7 .. v14}, Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask;->perform(Landroid/content/Context;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/purchase/google/UpdateTokenTask$Options;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 723
    .line 724
    .line 725
    move-result-object v0
    :try_end_10
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_10 .. :try_end_10} :catch_7
    .catchall {:try_start_10 .. :try_end_10} :catchall_5

    .line 726
    if-ne v0, v3, :cond_e

    .line 727
    .line 728
    goto/16 :goto_b

    .line 729
    .line 730
    :cond_e
    move-object v8, v5

    .line 731
    move-object v9, v15

    .line 732
    move-object/from16 v11, v19

    .line 733
    .line 734
    move-object/from16 v7, v20

    .line 735
    .line 736
    move-object/from16 v13, v21

    .line 737
    .line 738
    move-object/from16 v12, v23

    .line 739
    .line 740
    move-object v15, v10

    .line 741
    move-object/from16 v10, v17

    .line 742
    .line 743
    :goto_8
    :try_start_11
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 744
    .line 745
    invoke-interface {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 746
    .line 747
    .line 748
    move-result-object v0

    .line 749
    check-cast v0, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;

    .line 750
    .line 751
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/network/ExecuteHTTPRequestTask$Result;->getAccount()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 752
    .line 753
    .line 754
    move-result-object v0
    :try_end_11
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_11 .. :try_end_11} :catch_6
    .catchall {:try_start_11 .. :try_end_11} :catchall_1

    .line 755
    if-eqz v0, :cond_f

    .line 756
    .line 757
    :try_start_12
    iput-object v0, v11, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;
    :try_end_12
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_12 .. :try_end_12} :catch_5
    .catchall {:try_start_12 .. :try_end_12} :catchall_1

    .line 758
    .line 759
    goto :goto_9

    .line 760
    :catch_5
    move-exception v0

    .line 761
    move/from16 v17, v2

    .line 762
    .line 763
    move-object v1, v14

    .line 764
    move-object/from16 v14, v22

    .line 765
    .line 766
    const/4 v2, 0x0

    .line 767
    goto/16 :goto_15

    .line 768
    .line 769
    :cond_f
    :goto_9
    move-object v0, v11

    .line 770
    move-object v11, v7

    .line 771
    move-object v7, v0

    .line 772
    move-object v0, v15

    .line 773
    move-object v15, v10

    .line 774
    move-object v10, v0

    .line 775
    move-object v0, v9

    .line 776
    move-object v9, v13

    .line 777
    const/4 v4, 0x1

    .line 778
    move-object v13, v8

    .line 779
    move-object v8, v12

    .line 780
    move-object/from16 v12, v22

    .line 781
    .line 782
    :goto_a
    :try_start_13
    iput-object v10, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$0:Ljava/lang/Object;

    .line 783
    .line 784
    iput-object v12, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$1:Ljava/lang/Object;

    .line 785
    .line 786
    iput-object v9, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$2:Ljava/lang/Object;

    .line 787
    .line 788
    iput-object v8, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$3:Ljava/lang/Object;

    .line 789
    .line 790
    iput-object v7, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$4:Ljava/lang/Object;

    .line 791
    .line 792
    iput-object v15, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$5:Ljava/lang/Object;

    .line 793
    .line 794
    iput-object v0, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$6:Ljava/lang/Object;

    .line 795
    .line 796
    iput-object v13, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$7:Ljava/lang/Object;

    .line 797
    .line 798
    iput-object v11, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$8:Ljava/lang/Object;

    .line 799
    .line 800
    const/4 v5, 0x0

    .line 801
    iput-object v5, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->L$9:Ljava/lang/Object;

    .line 802
    .line 803
    iput v4, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->I$0:I

    .line 804
    .line 805
    const/4 v2, 0x5

    .line 806
    iput v2, v14, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$recoverPurchaseTokenAndAcknowledgePurchase$1;->label:I

    .line 807
    .line 808
    invoke-virtual {v1, v13, v14}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->acknowledgePendingPurchases(Ls6/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 809
    .line 810
    .line 811
    move-result-object v2

    .line 812
    if-ne v2, v3, :cond_10

    .line 813
    .line 814
    :goto_b
    return-object v3

    .line 815
    :cond_10
    move-object/from16 v26, v14

    .line 816
    .line 817
    move-object v14, v0

    .line 818
    move-object v0, v2

    .line 819
    move-object/from16 v2, v26

    .line 820
    .line 821
    move-object/from16 v26, v11

    .line 822
    .line 823
    move-object v11, v7

    .line 824
    move-object/from16 v7, v26

    .line 825
    .line 826
    move-object/from16 v26, v12

    .line 827
    .line 828
    move-object v12, v8

    .line 829
    move-object v8, v10

    .line 830
    move-object v10, v15

    .line 831
    move-object/from16 v15, v26

    .line 832
    .line 833
    :goto_c
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 834
    .line 835
    instance-of v5, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 836
    .line 837
    if-eqz v5, :cond_11

    .line 838
    .line 839
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 840
    .line 841
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 842
    .line 843
    .line 844
    goto :goto_d

    .line 845
    :cond_11
    instance-of v5, v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 846
    .line 847
    if-eqz v5, :cond_12

    .line 848
    .line 849
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 850
    .line 851
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 852
    .line 853
    .line 854
    move-result-object v0

    .line 855
    new-instance v5, Ljava/lang/StringBuilder;

    .line 856
    .line 857
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 858
    .line 859
    .line 860
    const-string v1, "acknowledgePendingPurchases failed "

    .line 861
    .line 862
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 863
    .line 864
    .line 865
    invoke-virtual {v5, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 866
    .line 867
    .line 868
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 869
    .line 870
    .line 871
    move-result-object v1

    .line 872
    invoke-static {v6, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 873
    .line 874
    .line 875
    move-result v0

    .line 876
    invoke-static {v0}, LNj/K;->c(I)V

    .line 877
    .line 878
    .line 879
    :goto_d
    move-object/from16 v1, p0

    .line 880
    .line 881
    move-object v5, v9

    .line 882
    move-object v9, v14

    .line 883
    move-object v14, v15

    .line 884
    :goto_e
    const/4 v15, 0x1

    .line 885
    goto/16 :goto_5

    .line 886
    .line 887
    :cond_12
    new-instance v0, Lai/n;

    .line 888
    .line 889
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 890
    .line 891
    .line 892
    throw v0
    :try_end_13
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_13 .. :try_end_13} :catch_0
    .catchall {:try_start_13 .. :try_end_13} :catchall_0

    .line 893
    :catch_6
    move-exception v0

    .line 894
    move-object v1, v14

    .line 895
    move-object/from16 v14, v22

    .line 896
    .line 897
    goto/16 :goto_1

    .line 898
    .line 899
    :catchall_5
    move-exception v0

    .line 900
    :goto_f
    move-object/from16 v14, v21

    .line 901
    .line 902
    goto :goto_12

    .line 903
    :catch_7
    move-exception v0

    .line 904
    :goto_10
    const/4 v2, 0x0

    .line 905
    goto :goto_14

    .line 906
    :catchall_6
    move-exception v0

    .line 907
    move-object/from16 v21, v9

    .line 908
    .line 909
    goto :goto_f

    .line 910
    :catch_8
    move-exception v0

    .line 911
    :goto_11
    move-object/from16 v17, v7

    .line 912
    .line 913
    move-object/from16 v19, v8

    .line 914
    .line 915
    move-object/from16 v21, v9

    .line 916
    .line 917
    move-object/from16 v22, v11

    .line 918
    .line 919
    move-object/from16 v23, v12

    .line 920
    .line 921
    goto :goto_10

    .line 922
    :catch_9
    move-exception v0

    .line 923
    move-object/from16 v17, v7

    .line 924
    .line 925
    move-object/from16 v19, v8

    .line 926
    .line 927
    move-object/from16 v21, v9

    .line 928
    .line 929
    move-object/from16 v22, v11

    .line 930
    .line 931
    move-object/from16 v23, v12

    .line 932
    .line 933
    goto :goto_14

    .line 934
    :catch_a
    move-exception v0

    .line 935
    move-object/from16 v20, v2

    .line 936
    .line 937
    goto :goto_11

    .line 938
    :catch_b
    move-exception v0

    .line 939
    move-object/from16 v20, v2

    .line 940
    .line 941
    move-object/from16 v17, v7

    .line 942
    .line 943
    move-object/from16 v19, v8

    .line 944
    .line 945
    move-object/from16 v21, v9

    .line 946
    .line 947
    move-object/from16 v22, v11

    .line 948
    .line 949
    goto :goto_10

    .line 950
    :catch_c
    move-exception v0

    .line 951
    move-object/from16 v20, v2

    .line 952
    .line 953
    move-object/from16 v17, v7

    .line 954
    .line 955
    move-object/from16 v19, v8

    .line 956
    .line 957
    move-object/from16 v21, v9

    .line 958
    .line 959
    move-object/from16 v22, v11

    .line 960
    .line 961
    move-object v2, v12

    .line 962
    goto :goto_14

    .line 963
    :goto_12
    move-object v9, v14

    .line 964
    :goto_13
    move-object v15, v0

    .line 965
    goto/16 :goto_19

    .line 966
    .line 967
    :goto_14
    move-object v9, v5

    .line 968
    move-object v8, v10

    .line 969
    move-object/from16 v10, v17

    .line 970
    .line 971
    move-object/from16 v11, v19

    .line 972
    .line 973
    move-object/from16 v7, v20

    .line 974
    .line 975
    move-object/from16 v5, v21

    .line 976
    .line 977
    move-object/from16 v12, v23

    .line 978
    .line 979
    const/16 v17, 0x4

    .line 980
    .line 981
    goto :goto_16

    .line 982
    :catch_d
    move-exception v0

    .line 983
    move-object v1, v2

    .line 984
    const/4 v2, 0x0

    .line 985
    const/16 v17, 0x4

    .line 986
    .line 987
    move-object v15, v8

    .line 988
    move-object v8, v13

    .line 989
    move-object v13, v5

    .line 990
    :goto_15
    move-object v5, v9

    .line 991
    move-object v9, v8

    .line 992
    move-object v8, v15

    .line 993
    move-object v15, v5

    .line 994
    move-object v5, v13

    .line 995
    move-object/from16 v22, v14

    .line 996
    .line 997
    move-object v14, v1

    .line 998
    :goto_16
    :try_start_14
    invoke-static {v9}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 999
    .line 1000
    .line 1001
    invoke-interface {v10, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1002
    .line 1003
    .line 1004
    move-object/from16 v1, p0

    .line 1005
    .line 1006
    move-object v2, v14

    .line 1007
    move-object v9, v15

    .line 1008
    move-object/from16 v14, v22

    .line 1009
    .line 1010
    goto :goto_e

    .line 1011
    :cond_13
    invoke-interface {v10}, Ljava/util/Collection;->isEmpty()Z

    .line 1012
    .line 1013
    .line 1014
    move-result v0

    .line 1015
    if-nez v0, :cond_15

    .line 1016
    .line 1017
    new-instance v12, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;

    .line 1018
    .line 1019
    const-string v13, "recover purchase token failed"

    .line 1020
    .line 1021
    invoke-static {v10}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 1022
    .line 1023
    .line 1024
    move-result-object v0

    .line 1025
    move-object v15, v0

    .line 1026
    check-cast v15, Ljava/lang/Throwable;

    .line 1027
    .line 1028
    const/16 v17, 0x0

    .line 1029
    .line 1030
    const/4 v14, 0x0

    .line 1031
    const/16 v16, 0x2

    .line 1032
    .line 1033
    invoke-direct/range {v12 .. v17}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseError;-><init>(Ljava/lang/String;Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/Throwable;ILkotlin/jvm/internal/g;)V

    .line 1034
    .line 1035
    .line 1036
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 1037
    .line 1038
    .line 1039
    move-result v0

    .line 1040
    const/4 v1, 0x1

    .line 1041
    :goto_17
    if-ge v1, v0, :cond_14

    .line 1042
    .line 1043
    invoke-interface {v10, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v2

    .line 1047
    check-cast v2, Ljava/lang/Throwable;

    .line 1048
    .line 1049
    invoke-static {v12, v2}, LL0/a;->g(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 1050
    .line 1051
    .line 1052
    add-int/lit8 v1, v1, 0x1

    .line 1053
    .line 1054
    goto :goto_17

    .line 1055
    :cond_14
    throw v12

    .line 1056
    :cond_15
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$RecoverPurchaseTokenResult;

    .line 1057
    .line 1058
    iget-object v1, v11, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 1059
    .line 1060
    check-cast v1, Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 1061
    .line 1062
    if-eqz v4, :cond_16

    .line 1063
    .line 1064
    const/4 v2, 0x1

    .line 1065
    goto :goto_18

    .line 1066
    :cond_16
    const/4 v2, 0x0

    .line 1067
    :goto_18
    invoke-direct {v0, v1, v2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$RecoverPurchaseTokenResult;-><init>(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Z)V

    .line 1068
    .line 1069
    .line 1070
    invoke-virtual {v7, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 1071
    .line 1072
    .line 1073
    move-result-object v0
    :try_end_14
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_14 .. :try_end_14} :catch_4
    .catchall {:try_start_14 .. :try_end_14} :catchall_4

    .line 1074
    goto :goto_1b

    .line 1075
    :goto_19
    new-instance v10, Lcom/apple/mediaservices/amskit/AMSException;

    .line 1076
    .line 1077
    sget-object v11, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 1078
    .line 1079
    sget-object v12, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 1080
    .line 1081
    const/4 v14, 0x0

    .line 1082
    const/16 v16, 0x0

    .line 1083
    .line 1084
    const-string v13, "unknown jni error"

    .line 1085
    .line 1086
    const/16 v17, 0x28

    .line 1087
    .line 1088
    const/16 v18, 0x0

    .line 1089
    .line 1090
    invoke-direct/range {v10 .. v18}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 1091
    .line 1092
    .line 1093
    invoke-virtual {v9, v10}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 1094
    .line 1095
    .line 1096
    move-result-object v0

    .line 1097
    goto :goto_1b

    .line 1098
    :goto_1a
    invoke-virtual {v9, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 1099
    .line 1100
    .line 1101
    move-result-object v0

    .line 1102
    :goto_1b
    return-object v0
.end method

.method public final showInAppMessages(Landroid/app/Activity;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Loi/l<",
            "-",
            "Ls6/g$a;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ls6/i;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;-><init>(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->L$1:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 42
    .line 43
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->L$0:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 46
    .line 47
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    .line 50
    goto/16 :goto_4

    .line 51
    .line 52
    :catchall_0
    move-exception v0

    .line 53
    move-object p0, v0

    .line 54
    goto/16 :goto_5

    .line 55
    .line 56
    :catch_0
    move-exception v0

    .line 57
    move-object p0, v0

    .line 58
    goto/16 :goto_6

    .line 59
    .line 60
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 61
    .line 62
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 63
    .line 64
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p0

    .line 68
    :cond_2
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->L$3:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 71
    .line 72
    iget-object p2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->L$2:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast p2, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 75
    .line 76
    iget-object v2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->L$1:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v2, Loi/l;

    .line 79
    .line 80
    iget-object v4, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->L$0:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v4, Landroid/app/Activity;

    .line 83
    .line 84
    :try_start_1
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 85
    .line 86
    .line 87
    goto :goto_2

    .line 88
    :catchall_1
    move-exception v0

    .line 89
    move-object p0, v0

    .line 90
    :goto_1
    move-object v5, p0

    .line 91
    goto/16 :goto_7

    .line 92
    .line 93
    :catch_1
    move-exception v0

    .line 94
    move-object p0, v0

    .line 95
    goto/16 :goto_8

    .line 96
    .line 97
    :cond_3
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    sget-object p3, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 101
    .line 102
    :try_start_2
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->L$0:Ljava/lang/Object;

    .line 103
    .line 104
    iput-object p2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->L$1:Ljava/lang/Object;

    .line 105
    .line 106
    iput-object p3, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->L$2:Ljava/lang/Object;

    .line 107
    .line 108
    iput-object p3, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->L$3:Ljava/lang/Object;

    .line 109
    .line 110
    iput v4, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->label:I

    .line 111
    .line 112
    invoke-direct {p0, v0}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->requireBillingIsConnected(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v2
    :try_end_2
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 116
    if-ne v2, v1, :cond_4

    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_4
    move-object v4, p1

    .line 120
    move-object v2, p2

    .line 121
    move-object p1, p3

    .line 122
    move-object p2, p1

    .line 123
    :goto_2
    :try_start_3
    new-instance p3, Ls6/g$a;

    .line 124
    .line 125
    invoke-direct {p3}, Ls6/g$a;-><init>()V

    .line 126
    .line 127
    .line 128
    invoke-interface {v2, p3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    new-instance v2, Ls6/g;

    .line 132
    .line 133
    iget-object p3, p3, Ls6/g$a;->a:Ljava/util/HashSet;

    .line 134
    .line 135
    invoke-direct {v2, p3}, Ls6/g;-><init>(Ljava/util/HashSet;)V

    .line 136
    .line 137
    .line 138
    sget-object p3, LNj/Y;->a:LXj/c;

    .line 139
    .line 140
    sget-object p3, LUj/q;->a:LOj/e;

    .line 141
    .line 142
    new-instance v5, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;

    .line 143
    .line 144
    const/4 v6, 0x0

    .line 145
    invoke-direct {v5, p0, v4, v2, v6}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$3$1;-><init>(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Landroid/app/Activity;Ls6/g;Lkotlin/coroutines/Continuation;)V

    .line 146
    .line 147
    .line 148
    iput-object p2, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->L$0:Ljava/lang/Object;

    .line 149
    .line 150
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->L$1:Ljava/lang/Object;

    .line 151
    .line 152
    iput-object v6, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->L$2:Ljava/lang/Object;

    .line 153
    .line 154
    iput-object v6, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->L$3:Ljava/lang/Object;

    .line 155
    .line 156
    iput v3, v0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$showInAppMessages$1;->label:I

    .line 157
    .line 158
    invoke-static {p3, v5, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p3
    :try_end_3
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 162
    if-ne p3, v1, :cond_5

    .line 163
    .line 164
    :goto_3
    return-object v1

    .line 165
    :cond_5
    move-object p0, p1

    .line 166
    move-object p1, p2

    .line 167
    :goto_4
    :try_start_4
    check-cast p3, Ls6/i;

    .line 168
    .line 169
    invoke-virtual {p0, p3}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 170
    .line 171
    .line 172
    move-result-object p0
    :try_end_4
    .catch Lcom/apple/mediaservices/amskit/AMSException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 173
    return-object p0

    .line 174
    :goto_5
    move-object v5, p0

    .line 175
    move-object p2, p1

    .line 176
    goto :goto_7

    .line 177
    :goto_6
    move-object p2, p1

    .line 178
    goto :goto_8

    .line 179
    :catchall_2
    move-exception v0

    .line 180
    move-object p0, v0

    .line 181
    move-object p2, p3

    .line 182
    goto :goto_1

    .line 183
    :catch_2
    move-exception v0

    .line 184
    move-object p0, v0

    .line 185
    move-object p2, p3

    .line 186
    goto :goto_8

    .line 187
    :goto_7
    new-instance v0, Lcom/apple/mediaservices/amskit/AMSException;

    .line 188
    .line 189
    sget-object v1, Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;->jniError:Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;

    .line 190
    .line 191
    sget-object v2, Lcom/apple/mediaservices/amskit/AMSException$Category;->Jni:Lcom/apple/mediaservices/amskit/AMSException$Category;

    .line 192
    .line 193
    const/4 v4, 0x0

    .line 194
    const/4 v6, 0x0

    .line 195
    const-string v3, "unknown jni error"

    .line 196
    .line 197
    const/16 v7, 0x28

    .line 198
    .line 199
    const/4 v8, 0x0

    .line 200
    invoke-direct/range {v0 .. v8}, Lcom/apple/mediaservices/amskit/AMSException;-><init>(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;ILkotlin/jvm/internal/g;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p2, v0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    goto :goto_9

    .line 208
    :goto_8
    invoke-virtual {p2, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    :goto_9
    return-object p0
.end method
