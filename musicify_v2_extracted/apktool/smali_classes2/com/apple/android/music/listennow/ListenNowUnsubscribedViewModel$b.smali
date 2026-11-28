.class public final Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->loadUnsubscribedMarketingItems()Landroidx/lifecycle/H;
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
    c = "com.apple.android.music.listennow.ListenNowUnsubscribedViewModel$loadUnsubscribedMarketingItems$1"
    f = "ListenNowUnsubscribedViewModel.kt"
    l = {
        0x68,
        0x6d
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ljava/util/LinkedHashMap;

.field public final synthetic c:Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;


# direct methods
.method public constructor <init>(Ljava/util/LinkedHashMap;Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$b;->b:Ljava/util/LinkedHashMap;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$b;->c:Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance p1, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$b;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$b;->b:Ljava/util/LinkedHashMap;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$b;->c:Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$b;-><init>(Ljava/util/LinkedHashMap;Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$b;->a:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    new-instance p1, Lw9/Q;

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-direct {p1, v1}, Lw9/Q;-><init>(Z)V

    .line 36
    .line 37
    .line 38
    iput v3, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$b;->a:I

    .line 39
    .line 40
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$b;->b:Ljava/util/LinkedHashMap;

    .line 41
    .line 42
    invoke-virtual {p1, v1, p0}, Lw9/Q;->J(Ljava/util/LinkedHashMap;Lgi/c;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-ne p1, v0, :cond_3

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;

    .line 50
    .line 51
    if-eqz p1, :cond_5

    .line 52
    .line 53
    iget-object v1, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$b;->c:Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;

    .line 54
    .line 55
    invoke-static {v1, p1}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->access$checkIfCIPOffer(Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiEngagementResponse;)V

    .line 56
    .line 57
    .line 58
    new-instance v3, Landroidx/lifecycle/MutableLiveData;

    .line 59
    .line 60
    invoke-direct {v3, p1}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 64
    .line 65
    sget-object p1, LUj/q;->a:LOj/e;

    .line 66
    .line 67
    new-instance v4, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$b$a;

    .line 68
    .line 69
    const/4 v5, 0x0

    .line 70
    invoke-direct {v4, v1, v3, v5}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$b$a;-><init>(Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;Landroidx/lifecycle/MutableLiveData;Lkotlin/coroutines/Continuation;)V

    .line 71
    .line 72
    .line 73
    iput v2, p0, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel$b;->a:I

    .line 74
    .line 75
    invoke-static {p1, v4, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-ne p0, v0, :cond_4

    .line 80
    .line 81
    :goto_1
    return-object v0

    .line 82
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 83
    .line 84
    return-object p0

    .line 85
    :cond_5
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
    .line 90
    return-object p0
.end method
