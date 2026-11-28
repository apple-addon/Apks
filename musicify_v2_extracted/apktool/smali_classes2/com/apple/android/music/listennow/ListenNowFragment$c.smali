.class public final Lcom/apple/android/music/listennow/ListenNowFragment$c;
.super Ln8/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/listennow/ListenNowFragment;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ln8/a<",
        "Lj8/B;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Lcom/apple/android/music/listennow/ListenNowFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/listennow/ListenNowFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/listennow/ListenNowFragment$c;->b:Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ln8/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Lj8/B;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj8/B;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/listennow/ListenNowFragment$c$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/listennow/ListenNowFragment$c$a;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/listennow/ListenNowFragment$c$a;->d:I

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
    iput v1, v0, Lcom/apple/android/music/listennow/ListenNowFragment$c$a;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/listennow/ListenNowFragment$c$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/listennow/ListenNowFragment$c$a;-><init>(Lcom/apple/android/music/listennow/ListenNowFragment$c;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/listennow/ListenNowFragment$c$a;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/listennow/ListenNowFragment$c$a;->d:I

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
    iget-object p0, v0, Lcom/apple/android/music/listennow/ListenNowFragment$c$a;->a:Lcom/apple/android/music/listennow/ListenNowFragment$c;

    .line 37
    .line 38
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iput-object p0, v0, Lcom/apple/android/music/listennow/ListenNowFragment$c$a;->a:Lcom/apple/android/music/listennow/ListenNowFragment$c;

    .line 54
    .line 55
    iput v3, v0, Lcom/apple/android/music/listennow/ListenNowFragment$c$a;->d:I

    .line 56
    .line 57
    iget-object p2, p0, Ln8/a;->a:Ljava/util/concurrent/atomic/AtomicReference;

    .line 58
    .line 59
    invoke-virtual {p2, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    if-ne p1, v1, :cond_3

    .line 65
    .line 66
    return-object v1

    .line 67
    :cond_3
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/listennow/ListenNowFragment$c;->b:Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 68
    .line 69
    sget-object p1, Lcom/apple/android/music/listennow/ListenNowFragment;->d0:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/apple/android/music/listennow/ListenNowFragment;->D1()Lcom/apple/android/music/listennow/ListenNowViewModel;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-virtual {p0, v3}, Lcom/apple/android/music/listennow/ListenNowViewModel;->loadRecommendations(Z)Landroidx/lifecycle/H;

    .line 76
    .line 77
    .line 78
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    return-object p0
.end method

.method public final bridge synthetic emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lj8/B;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/listennow/ListenNowFragment$c;->c(Lj8/B;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
