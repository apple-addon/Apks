.class final Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->queryEntity(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)Landroidx/lifecycle/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Landroidx/lifecycle/I<",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl$queryEntity$1"
    f = "MediaApiRepositoryImpl.kt"
    l = {
        0x8a,
        0x92,
        0x9a
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroidx/lifecycle/I;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "",
        "<anonymous>",
        "(Landroidx/lifecycle/I;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $queryCmd:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->$queryCmd:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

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
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->$queryCmd:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->L$0:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Landroidx/lifecycle/I;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/I<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, Landroidx/lifecycle/I;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->invoke(Landroidx/lifecycle/I;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    if-eq v1, v4, :cond_2

    .line 12
    .line 13
    if-eq v1, v3, :cond_1

    .line 14
    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto/16 :goto_2

    .line 21
    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->L$0:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v1, Landroidx/lifecycle/I;

    .line 33
    .line 34
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    .line 37
    goto/16 :goto_2

    .line 38
    .line 39
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->L$0:Ljava/lang/Object;

    .line 47
    .line 48
    move-object v1, p1

    .line 49
    check-cast v1, Landroidx/lifecycle/I;

    .line 50
    .line 51
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 52
    .line 53
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->$queryCmd:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getSources()Ljava/util/Set;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iget-object v6, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->$queryCmd:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 63
    .line 64
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getForceRefresh()Z

    .line 65
    .line 66
    .line 67
    iget-object v6, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->$queryCmd:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 68
    .line 69
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMediaEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    if-eqz v6, :cond_4

    .line 74
    .line 75
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    :cond_4
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->$queryCmd:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getMediaEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-nez p1, :cond_6

    .line 88
    .line 89
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->$queryCmd:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->isCustomPath()Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-nez p1, :cond_6

    .line 96
    .line 97
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 98
    .line 99
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    iput v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->label:I

    .line 103
    .line 104
    invoke-interface {v1, v5, p0}, Landroidx/lifecycle/I;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    if-ne p0, v0, :cond_5

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_5
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    .line 113
    return-object p0

    .line 114
    :cond_6
    :try_start_1
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 115
    .line 116
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->$queryCmd:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 117
    .line 118
    new-instance v6, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1$1;

    .line 119
    .line 120
    invoke-direct {v6, v1, v5}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1$1;-><init>(Landroidx/lifecycle/I;Lkotlin/coroutines/Continuation;)V

    .line 121
    .line 122
    .line 123
    iput-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->L$0:Ljava/lang/Object;

    .line 124
    .line 125
    iput v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->label:I

    .line 126
    .line 127
    invoke-static {p1, v4, v6, p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$performQuery(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 131
    if-ne p0, v0, :cond_7

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :catch_0
    invoke-interface {p0}, Lkotlin/coroutines/Continuation;->getContext()Lei/e;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-static {p1}, LNj/u0;->i(Lei/e;)V

    .line 139
    .line 140
    .line 141
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->this$0:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;

    .line 142
    .line 143
    invoke-static {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;->access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    iput-object v5, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->L$0:Ljava/lang/Object;

    .line 147
    .line 148
    iput v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryImpl$queryEntity$1;->label:I

    .line 149
    .line 150
    invoke-interface {v1, v5, p0}, Landroidx/lifecycle/I;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    if-ne p0, v0, :cond_7

    .line 155
    .line 156
    :goto_1
    return-object v0

    .line 157
    :cond_7
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 158
    .line 159
    return-object p0
.end method
