.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->loadMore()V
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
    c = "com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel$loadMore$1"
    f = "SocialProfileRoomViewModel.kt"
    l = {
        0x9a
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;->d:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;->e:Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;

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
    new-instance v0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;->d:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;->e:Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;-><init>(Ljava/lang/String;Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;->c:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;->e:Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;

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
    iget v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;->a:I

    .line 14
    .line 15
    iget-object v5, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;->c:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v5, LNj/G;

    .line 18
    .line 19
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    .line 27
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p0

    .line 31
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;->c:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p1, LNj/G;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;->d:Ljava/lang/String;

    .line 39
    .line 40
    move-object v5, p1

    .line 41
    move-object p1, v1

    .line 42
    move v1, v3

    .line 43
    move v6, v1

    .line 44
    :goto_0
    if-nez v6, :cond_9

    .line 45
    .line 46
    const/4 v6, 0x5

    .line 47
    if-ge v1, v6, :cond_9

    .line 48
    .line 49
    if-nez p1, :cond_2

    .line 50
    .line 51
    goto :goto_4

    .line 52
    :cond_2
    :try_start_1
    sget-object v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 53
    .line 54
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApi()Lw9/a;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    invoke-static {v2, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$nextPageQueryParams(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Ljava/lang/String;)Ljava/util/Map;

    .line 59
    .line 60
    .line 61
    move-result-object v7

    .line 62
    iput-object v5, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;->c:Ljava/lang/Object;

    .line 63
    .line 64
    iput v1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;->a:I

    .line 65
    .line 66
    iput v4, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel$c;->b:I

    .line 67
    .line 68
    invoke-interface {v6, p0, p1, v7}, Lw9/a;->T(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-ne p1, v0, :cond_3

    .line 73
    .line 74
    return-object v0

    .line 75
    :cond_3
    :goto_1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 76
    .line 77
    add-int/2addr v1, v4

    .line 78
    const/4 v6, 0x0

    .line 79
    if-eqz p1, :cond_4

    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getNext()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v7

    .line 85
    goto :goto_2

    .line 86
    :cond_4
    move-object v7, v6

    .line 87
    :goto_2
    if-eqz p1, :cond_5

    .line 88
    .line 89
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-eqz p1, :cond_5

    .line 94
    .line 95
    invoke-static {p1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    :cond_5
    if-nez v6, :cond_6

    .line 100
    .line 101
    sget-object v6, Lbi/x;->a:Lbi/x;

    .line 102
    .line 103
    :cond_6
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$isPeople$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)Z

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-eqz p1, :cond_7

    .line 108
    .line 109
    invoke-static {v2, v6}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$addPeople(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Ljava/util/List;)Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    move v6, p1

    .line 114
    goto :goto_3

    .line 115
    :cond_7
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$getContent$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)Ljava/util/List;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    move-object v8, v6

    .line 120
    check-cast v8, Ljava/util/Collection;

    .line 121
    .line 122
    invoke-interface {p1, v8}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 123
    .line 124
    .line 125
    check-cast v6, Ljava/util/Collection;

    .line 126
    .line 127
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    if-nez p1, :cond_8

    .line 132
    .line 133
    move v6, v4

    .line 134
    goto :goto_3

    .line 135
    :cond_8
    move v6, v3

    .line 136
    :goto_3
    move-object p1, v7

    .line 137
    goto :goto_0

    .line 138
    :cond_9
    :goto_4
    invoke-static {v2, p1}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$setNextPageUrl$p(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->access$publish(Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 142
    .line 143
    .line 144
    goto :goto_5

    .line 145
    :catch_0
    new-instance p0, LK/V0;

    .line 146
    .line 147
    const/4 p1, 0x6

    .line 148
    invoke-direct {p0, p1}, LK/V0;-><init>(I)V

    .line 149
    .line 150
    .line 151
    invoke-static {v5, p0}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 152
    .line 153
    .line 154
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 155
    .line 156
    return-object p0
.end method
