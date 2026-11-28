.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->loadFollowRequests()V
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
    c = "com.apple.android.music.social.viewmodel.SocialProfileFollowViewModel$loadFollowRequests$1"
    f = "SocialProfileFollowViewModel.kt"
    l = {
        0x3a
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$d;->c:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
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
    new-instance v0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$d;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$d;->c:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$d;-><init>(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$d;->b:Ljava/lang/Object;

    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$d;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$d;->c:Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-ne v1, v4, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$d;->b:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, LNj/G;

    .line 16
    .line 17
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catch_0
    move-exception p1

    .line 22
    goto/16 :goto_2

    .line 23
    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$d;->b:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p1, LNj/G;

    .line 38
    .line 39
    :try_start_1
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$getHelper$p(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;)LXa/c;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 47
    .line 48
    .line 49
    new-instance v1, Lkb/x;

    .line 50
    .line 51
    invoke-direct {v1, v3}, Lkb/x;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    new-instance v5, LMh/a;

    .line 55
    .line 56
    invoke-direct {v5, v1}, LMh/a;-><init>(Lzh/p;)V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$d;->b:Ljava/lang/Object;

    .line 60
    .line 61
    iput v4, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel$d;->a:I

    .line 62
    .line 63
    invoke-static {v5, p0}, LB3/h;->g(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 67
    if-ne p0, v0, :cond_2

    .line 68
    .line 69
    return-object v0

    .line 70
    :cond_2
    move-object v6, p1

    .line 71
    move-object p1, p0

    .line 72
    move-object p0, v6

    .line 73
    :goto_0
    :try_start_2
    const-string v0, "await(...)"

    .line 74
    .line 75
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    check-cast p1, Lcom/apple/android/music/model/SocialProfileFollowRequestsResponse;

    .line 79
    .line 80
    const-string v0, "<this>"

    .line 81
    .line 82
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    iget-object v0, p1, Lcom/apple/android/music/model/SocialProfileFollowRequestsResponse;->nextPageUrl:Ljava/lang/String;

    .line 86
    .line 87
    invoke-static {v2, v0}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$setNextPageUrl$p(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$getRequests$p(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;)Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 95
    .line 96
    .line 97
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$getRequests$p(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;)Ljava/util/List;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {p1}, Lcom/apple/android/music/model/SocialProfileFollowRequestsResponse;->getItemIds()Ljava/util/Collection;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseStorePlatformResponse;->getStorePlatformData()Ljava/util/Map;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-static {v2, v1, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$mapItems(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;Ljava/util/Collection;Ljava/util/Map;)Ljava/util/List;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    check-cast p1, Ljava/util/Collection;

    .line 114
    .line 115
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 116
    .line 117
    .line 118
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$publish(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 126
    .line 127
    sget-object v1, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 128
    .line 129
    invoke-direct {v0, v1, v3, v3}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 133
    .line 134
    .line 135
    goto :goto_3

    .line 136
    :goto_1
    move-object v6, p1

    .line 137
    move-object p1, p0

    .line 138
    move-object p0, v6

    .line 139
    goto :goto_2

    .line 140
    :catch_1
    move-exception p0

    .line 141
    goto :goto_1

    .line 142
    :goto_2
    new-instance v0, LSa/G;

    .line 143
    .line 144
    const/16 v1, 0x8

    .line 145
    .line 146
    invoke-direct {v0, v1}, LSa/G;-><init>(I)V

    .line 147
    .line 148
    .line 149
    invoke-static {p0, v0}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 150
    .line 151
    .line 152
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->access$get_uiState$p(Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    new-instance v0, Lcom/apple/android/music/social/viewmodel/b$b;

    .line 157
    .line 158
    invoke-direct {v0, p1}, Lcom/apple/android/music/social/viewmodel/b$b;-><init>(Ljava/lang/Exception;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v2}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 169
    .line 170
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 171
    .line 172
    invoke-direct {v0, v1, v3, p1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 179
    .line 180
    return-object p0
.end method
