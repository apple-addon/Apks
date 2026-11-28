.class public final LQ7/m;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
    c = "com.apple.android.music.common.banner.UpsellBannerUtils$Companion$subscribeForBanners$1"
    f = "UpsellBannerUtils.kt"
    l = {
        0x80
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

.field public final synthetic c:Lcom/apple/android/music/common/Q0;

.field public final synthetic d:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "LR7/a<",
            "Lcom/apple/android/music/common/w0;",
            ">;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/notifications/BannerTargetLocation;Lcom/apple/android/music/common/Q0;Landroidx/lifecycle/MutableLiveData;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/notifications/BannerTargetLocation;",
            "Lcom/apple/android/music/common/Q0;",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "LR7/a<",
            "Lcom/apple/android/music/common/w0;",
            ">;>;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LQ7/m;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LQ7/m;->b:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 2
    .line 3
    iput-object p2, p0, LQ7/m;->c:Lcom/apple/android/music/common/Q0;

    .line 4
    .line 5
    iput-object p3, p0, LQ7/m;->d:Landroidx/lifecycle/MutableLiveData;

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
    new-instance p1, LQ7/m;

    .line 2
    .line 3
    iget-object v0, p0, LQ7/m;->c:Lcom/apple/android/music/common/Q0;

    .line 4
    .line 5
    iget-object v1, p0, LQ7/m;->d:Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    iget-object p0, p0, LQ7/m;->b:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, LQ7/m;-><init>(Lcom/apple/android/music/model/notifications/BannerTargetLocation;Lcom/apple/android/music/common/Q0;Landroidx/lifecycle/MutableLiveData;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, LQ7/m;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LQ7/m;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LQ7/m;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LQ7/m;->a:I

    .line 4
    .line 5
    iget-object v2, p0, LQ7/m;->d:Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    iget-object v3, p0, LQ7/m;->b:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    if-ne v1, v4, :cond_0

    .line 14
    .line 15
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :try_start_1
    new-instance p1, LR7/e;

    .line 33
    .line 34
    invoke-direct {p1}, LR7/e;-><init>()V

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, LQ7/m;->c:Lcom/apple/android/music/common/Q0;

    .line 38
    .line 39
    new-instance v6, Lcom/apple/android/music/common/w0;

    .line 40
    .line 41
    const/4 v7, 0x0

    .line 42
    invoke-direct {v6, v5, v7}, Lcom/apple/android/music/common/w0;-><init>(Lcom/apple/android/music/model/BaseCollectionItemView;Z)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v3, v1, v6}, LR7/e;->a(Lcom/apple/android/music/model/notifications/BannerTargetLocation;Lcom/apple/android/music/common/Q0;Lcom/apple/android/music/common/w0;)LMh/e;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput v4, p0, LQ7/m;->a:I

    .line 50
    .line 51
    invoke-static {p1, p0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-ne p1, v0, :cond_2

    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_2
    :goto_0
    const-string p0, "toSuspendable(...)"

    .line 59
    .line 60
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    check-cast p1, LR7/a;

    .line 64
    .line 65
    new-instance p0, Lcom/apple/android/music/common/T0;

    .line 66
    .line 67
    sget-object v0, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 68
    .line 69
    invoke-direct {p0, v0, p1, v5}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :goto_1
    sget-object p1, LQ7/n;->a:LQ7/n$a;

    .line 77
    .line 78
    invoke-virtual {v3}, Lcom/apple/android/music/model/notifications/BannerTargetLocation;->getLocation()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 82
    .line 83
    sget-object v0, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 84
    .line 85
    invoke-direct {p1, v0, v5, p0}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object p0

    .line 94
    :catch_0
    move-exception p0

    .line 95
    throw p0
.end method
