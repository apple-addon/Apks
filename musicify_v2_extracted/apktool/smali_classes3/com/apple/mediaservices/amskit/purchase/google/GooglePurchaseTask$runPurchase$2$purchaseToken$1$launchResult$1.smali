.class final Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/android/billingclient/api/d;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1"
    f = "GooglePurchaseTask.kt"
    l = {}
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00070\u0001\u00a2\u0006\u0002\u0008\u0002*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LNj/G;",
        "Lcom/android/billingclient/api/d;",
        "Lkotlin/jvm/internal/EnhancedNullability;",
        "<anonymous>",
        "(LNj/G;)Lcom/android/billingclient/api/d;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $activity:Landroid/app/Activity;

.field final synthetic $flowParams:Lcom/android/billingclient/api/c;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Landroid/app/Activity;Lcom/android/billingclient/api/c;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;",
            "Landroid/app/Activity;",
            "Lcom/android/billingclient/api/c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;->this$0:Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;->$activity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;->$flowParams:Lcom/android/billingclient/api/c;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;->this$0:Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;->$activity:Landroid/app/Activity;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;->$flowParams:Lcom/android/billingclient/api/c;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;-><init>(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Landroid/app/Activity;Lcom/android/billingclient/api/c;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/android/billingclient/api/d;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;->label:I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;->this$0:Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->access$getBillingClient$p(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;)Lcom/android/billingclient/api/a;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;->$activity:Landroid/app/Activity;

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask$runPurchase$2$purchaseToken$1$launchResult$1;->$flowParams:Lcom/android/billingclient/api/c;

    .line 19
    .line 20
    invoke-virtual {p1, v0, p0}, Lcom/android/billingclient/api/a;->c(Landroid/app/Activity;Lcom/android/billingclient/api/c;)Lcom/android/billingclient/api/d;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p0
.end method
