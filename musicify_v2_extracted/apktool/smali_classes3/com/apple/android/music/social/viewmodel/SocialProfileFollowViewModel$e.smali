.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->loadMore()V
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
    c = "com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$loadMore$1"
    f = "SocialProfileFollowViewModel.kt"
    l = {
        0x4d
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$e;->c:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$e;->d:Ljava/lang/String;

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
    new-instance v0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$e;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$e;->c:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$e;->d:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$e;-><init>(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$e;->b:Ljava/lang/Object;

    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$e;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$e;->c:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$e;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, LNj/G;

    .line 15
    .line 16
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$e;->b:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p1, LNj/G;

    .line 34
    .line 35
    :try_start_1
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$getHelper$p(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;)LXa/c;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iget-object v4, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$e;->d:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    const/4 v4, 0x0

    .line 51
    :cond_2
    new-instance v1, Lkb/x;

    .line 52
    .line 53
    invoke-direct {v1, v4}, Lkb/x;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    new-instance v4, LMh/a;

    .line 57
    .line 58
    invoke-direct {v4, v1}, LMh/a;-><init>(Lzh/p;)V

    .line 59
    .line 60
    .line 61
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$e;->b:Ljava/lang/Object;

    .line 62
    .line 63
    iput v3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$e;->a:I

    .line 64
    .line 65
    invoke-static {v4, p0}, LB3/h;->g(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 69
    if-ne p0, v0, :cond_3

    .line 70
    .line 71
    return-object v0

    .line 72
    :cond_3
    move-object v5, p1

    .line 73
    move-object p1, p0

    .line 74
    move-object p0, v5

    .line 75
    :goto_0
    :try_start_2
    const-string v0, "await(...)"

    .line 76
    .line 77
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    check-cast p1, Lcom/apple/android/music/model/SocialProfileFollowRequestsResponse;

    .line 81
    .line 82
    iget-object v0, p1, Lcom/apple/android/music/model/SocialProfileFollowRequestsResponse;->nextPageUrl:Ljava/lang/String;

    .line 83
    .line 84
    invoke-static {v2, v0}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$setNextPageUrl$p(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$getRequests$p(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {p1}, Lcom/apple/android/music/model/SocialProfileFollowRequestsResponse;->getItemIds()Ljava/util/Collection;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseStorePlatformResponse;->getStorePlatformData()Ljava/util/Map;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-static {v2, v1, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$mapItems(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;Ljava/util/Collection;Ljava/util/Map;)Ljava/util/List;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    check-cast p1, Ljava/util/Collection;

    .line 104
    .line 105
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 106
    .line 107
    .line 108
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$publish(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :catch_0
    move-object p0, p1

    .line 113
    :catch_1
    new-instance p1, LF7/i;

    .line 114
    .line 115
    const/4 v0, 0x5

    .line 116
    invoke-direct {p1, v0}, LF7/i;-><init>(I)V

    .line 117
    .line 118
    .line 119
    invoke-static {p0, p1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 120
    .line 121
    .line 122
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 123
    .line 124
    return-object p0
.end method
