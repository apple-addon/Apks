.class public final Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;->displayCancellationButtonDetails(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)LK7/a;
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
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.commerce.subscription.Subscriptions3ViewModel$displayCancellationButtonDetails$1"
    f = "Subscriptions3ViewModel.kt"
    l = {
        0x120
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;

.field public final synthetic c:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:LK7/a;

.field public final synthetic e:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Lkotlin/jvm/internal/F;LK7/a;Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;",
            "Lkotlin/jvm/internal/F<",
            "Ljava/lang/String;",
            ">;",
            "LK7/a;",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;->b:Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;->c:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;->d:LK7/a;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;->e:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;->d:LK7/a;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;->e:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;->b:Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;->c:Lkotlin/jvm/internal/F;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;-><init>(Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;Lkotlin/jvm/internal/F;LK7/a;Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    sget-object p1, Lcom/apple/android/music/utils/I0;->a:Lcom/apple/android/music/utils/I0;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;->b:Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel;

    .line 28
    .line 29
    invoke-virtual {v1}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const-string v3, "getApplicationContext(...)"

    .line 38
    .line 39
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;->c:Lkotlin/jvm/internal/F;

    .line 43
    .line 44
    iget-object v1, v1, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v1, Ljava/lang/String;

    .line 47
    .line 48
    iput v2, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;->a:I

    .line 49
    .line 50
    invoke-virtual {p1, v1, p0}, Lcom/apple/android/music/utils/I0;->h(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    if-ne p1, v0, :cond_2

    .line 55
    .line 56
    return-object v0

    .line 57
    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/String;

    .line 58
    .line 59
    iget-object v0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;->d:LK7/a;

    .line 60
    .line 61
    if-eqz p1, :cond_3

    .line 62
    .line 63
    iput-object p1, v0, LK7/a;->b:Ljava/lang/String;

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/commerce/subscription/Subscriptions3ViewModel$a;->e:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 67
    .line 68
    invoke-static {p0}, Lcom/apple/android/music/utils/O0;->c(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    iput-object p0, v0, LK7/a;->b:Ljava/lang/String;

    .line 73
    .line 74
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0
.end method
