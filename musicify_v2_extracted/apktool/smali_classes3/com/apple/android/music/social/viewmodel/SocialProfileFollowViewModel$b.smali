.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->approveAll()V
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
    c = "com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$approveAll$1"
    f = "SocialProfileFollowViewModel.kt"
    l = {
        0x84
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/util/ArrayList;

.field public final synthetic d:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;->c:Ljava/util/ArrayList;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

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
    new-instance v0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;->c:Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;-><init>(Ljava/util/ArrayList;Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;->a:I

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
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, LNj/G;

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;->b:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast p1, LNj/G;

    .line 32
    .line 33
    :try_start_1
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApi()Lw9/a;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iget-object v3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;->c:Ljava/util/ArrayList;

    .line 40
    .line 41
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;->b:Ljava/lang/Object;

    .line 42
    .line 43
    iput v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;->a:I

    .line 44
    .line 45
    invoke-interface {v1, v3, p0}, Lw9/a;->m(Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 49
    if-ne v1, v0, :cond_2

    .line 50
    .line 51
    return-object v0

    .line 52
    :cond_2
    move-object v0, p1

    .line 53
    move-object p1, v1

    .line 54
    :goto_0
    :try_start_2
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 55
    .line 56
    invoke-static {p1}, LO2/j;->i(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-nez v1, :cond_3

    .line 61
    .line 62
    new-instance v1, LI/A0;

    .line 63
    .line 64
    const/16 v2, 0xe

    .line 65
    .line 66
    invoke-direct {v1, p1, v2}, LI/A0;-><init>(Ljava/lang/Object;I)V

    .line 67
    .line 68
    .line 69
    invoke-static {v0, v1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 73
    .line 74
    invoke-static {p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$get_actionFailed$p(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 79
    .line 80
    invoke-virtual {p1, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    return-object p0

    .line 86
    :cond_3
    sget-object p1, LXa/q;->a:LXa/q;

    .line 87
    .line 88
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    sput-boolean v2, LXa/q;->g:Z

    .line 92
    .line 93
    invoke-static {v2}, Lja/T0;->n(Z)V

    .line 94
    .line 95
    .line 96
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 97
    .line 98
    invoke-static {p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$getRequests$p(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;)Ljava/util/List;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 103
    .line 104
    .line 105
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 106
    .line 107
    invoke-static {p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$publish(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :catch_0
    move-object v0, p1

    .line 112
    :catch_1
    new-instance p1, LN0/i;

    .line 113
    .line 114
    const/4 v1, 0x4

    .line 115
    invoke-direct {p1, v1}, LN0/i;-><init>(I)V

    .line 116
    .line 117
    .line 118
    invoke-static {v0, p1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 119
    .line 120
    .line 121
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$b;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 122
    .line 123
    invoke-static {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$get_actionFailed$p(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 128
    .line 129
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    .line 134
    return-object p0
.end method
