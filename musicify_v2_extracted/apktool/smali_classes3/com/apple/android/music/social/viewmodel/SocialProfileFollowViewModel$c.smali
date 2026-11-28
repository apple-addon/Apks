.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->decline(Ljava/lang/String;)V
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
    c = "com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$decline$1"
    f = "SocialProfileFollowViewModel.kt"
    l = {
        0x6e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->c:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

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
    new-instance v0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->c:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 6
    .line 7
    invoke-direct {v0, p0, v1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;-><init>(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->b:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->a:I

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
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->b:Ljava/lang/Object;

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
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->b:Ljava/lang/Object;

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
    iget-object v3, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->c:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v3}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->b:Ljava/lang/Object;

    .line 46
    .line 47
    iput v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->a:I

    .line 48
    .line 49
    invoke-interface {v1, v3, p0}, Lw9/a;->X(Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 53
    if-ne v1, v0, :cond_2

    .line 54
    .line 55
    return-object v0

    .line 56
    :cond_2
    move-object v0, p1

    .line 57
    move-object p1, v1

    .line 58
    :goto_0
    :try_start_2
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 59
    .line 60
    invoke-static {p1}, LO2/j;->i(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-nez v1, :cond_3

    .line 65
    .line 66
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->c:Ljava/lang/String;

    .line 67
    .line 68
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/U0;

    .line 69
    .line 70
    const/4 v3, 0x3

    .line 71
    invoke-direct {v2, v1, v3, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/U0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    invoke-static {v0, v2}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 78
    .line 79
    invoke-static {p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$get_actionFailed$p(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 84
    .line 85
    invoke-virtual {p1, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
    .line 90
    return-object p0

    .line 91
    :cond_3
    sget-object p1, LXa/q;->a:LXa/q;

    .line 92
    .line 93
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    sput-boolean v2, LXa/q;->g:Z

    .line 97
    .line 98
    invoke-static {v2}, Lja/T0;->n(Z)V

    .line 99
    .line 100
    .line 101
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 102
    .line 103
    invoke-static {p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$getRequests$p(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;)Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->c:Ljava/lang/String;

    .line 108
    .line 109
    new-instance v2, LU5/B;

    .line 110
    .line 111
    const/4 v3, 0x1

    .line 112
    invoke-direct {v2, v1, v3}, LU5/B;-><init>(Ljava/lang/String;I)V

    .line 113
    .line 114
    .line 115
    invoke-static {p1, v2}, Lbi/s;->K(Ljava/util/List;Loi/l;)Z

    .line 116
    .line 117
    .line 118
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 119
    .line 120
    invoke-static {p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$publish(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 121
    .line 122
    .line 123
    goto :goto_1

    .line 124
    :catch_0
    move-object v0, p1

    .line 125
    :catch_1
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->c:Ljava/lang/String;

    .line 126
    .line 127
    new-instance v1, Lcom/apple/android/music/library2/q;

    .line 128
    .line 129
    const/4 v2, 0x2

    .line 130
    invoke-direct {v1, p1, v2}, Lcom/apple/android/music/library2/q;-><init>(Ljava/lang/Object;I)V

    .line 131
    .line 132
    .line 133
    invoke-static {v0, v1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 134
    .line 135
    .line 136
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$c;->d:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 137
    .line 138
    invoke-static {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$get_actionFailed$p(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 143
    .line 144
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 148
    .line 149
    return-object p0
.end method
