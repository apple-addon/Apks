.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getPlaylistData(ZZZZ)V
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
    c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$getPlaylistData$1"
    f = "PlaylistViewModel.kt"
    l = {
        0x243,
        0x247,
        0x269
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

.field public final synthetic c:Z

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:J


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;ZZZZJLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;",
            "ZZZZJ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->c:Z

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->d:Z

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->e:Z

    .line 8
    .line 9
    iput-boolean p5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->f:Z

    .line 10
    .line 11
    iput-wide p6, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->g:J

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p8}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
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
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;

    .line 2
    .line 3
    iget-boolean v5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->f:Z

    .line 4
    .line 5
    iget-wide v6, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->g:J

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 8
    .line 9
    iget-boolean v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->c:Z

    .line 10
    .line 11
    iget-boolean v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->d:Z

    .line 12
    .line 13
    iget-boolean v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->e:Z

    .line 14
    .line 15
    move-object v8, p2

    .line 16
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;ZZZZJLkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v1, :cond_3

    .line 11
    .line 12
    if-eq v1, v5, :cond_2

    .line 13
    .line 14
    if-eq v1, v4, :cond_1

    .line 15
    .line 16
    if-ne v1, v3, :cond_0

    .line 17
    .line 18
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto/16 :goto_4

    .line 22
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
    goto :goto_2

    .line 35
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUrl()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_6

    .line 47
    .line 48
    invoke-static {p1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_4

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_4
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const-string v1, "library-mix"

    .line 64
    .line 65
    invoke-interface {p1, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-eqz p1, :cond_6

    .line 70
    .line 71
    iput v5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->a:I

    .line 72
    .line 73
    invoke-static {v2, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$resolveFavoritesPlaylistId(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    if-ne p1, v0, :cond_5

    .line 78
    .line 79
    goto/16 :goto_3

    .line 80
    .line 81
    :cond_5
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-nez p1, :cond_6

    .line 88
    .line 89
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    .line 91
    return-object p0

    .line 92
    :cond_6
    :goto_1
    iput v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->a:I

    .line 93
    .line 94
    iget-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->c:Z

    .line 95
    .line 96
    iget-boolean v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->d:Z

    .line 97
    .line 98
    invoke-static {v2, p1, v1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getQueryCommand(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    if-ne p1, v0, :cond_7

    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_7
    :goto_2
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 106
    .line 107
    iget-boolean v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->e:Z

    .line 108
    .line 109
    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->setIgnoreCache(Z)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->setForceRefresh(Z)V

    .line 113
    .line 114
    .line 115
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getPlaylistUpdatedLocally$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-eqz v1, :cond_8

    .line 120
    .line 121
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getSources()Ljava/util/Set;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    new-instance v4, Ljava/lang/Integer;

    .line 126
    .line 127
    invoke-direct {v4, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 128
    .line 129
    .line 130
    invoke-interface {v1, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v1

    .line 134
    if-eqz v1, :cond_8

    .line 135
    .line 136
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->getSources()Ljava/util/Set;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    check-cast v1, Ljava/lang/Iterable;

    .line 141
    .line 142
    invoke-static {v1}, Lbi/v;->Q0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    new-instance v4, Ljava/lang/Integer;

    .line 147
    .line 148
    invoke-direct {v4, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 149
    .line 150
    .line 151
    invoke-interface {v1, v4}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    invoke-static {v1}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;->setSources(Ljava/util/Set;)V

    .line 159
    .line 160
    .line 161
    :cond_8
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$isCatalogSubmitted(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    const/4 v4, 0x0

    .line 166
    invoke-virtual {v1, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 167
    .line 168
    .line 169
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 170
    .line 171
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    invoke-interface {v1, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntityWithFlow(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;

    .line 180
    .line 181
    iget-boolean v5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->f:Z

    .line 182
    .line 183
    const/4 v6, 0x0

    .line 184
    invoke-direct {v4, v5, v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;-><init>(ZLkotlin/coroutines/Continuation;)V

    .line 185
    .line 186
    .line 187
    new-instance v5, LQj/M;

    .line 188
    .line 189
    invoke-direct {v5, v1, v4, v6}, LQj/M;-><init>(LQj/g;Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$a;Lkotlin/coroutines/Continuation;)V

    .line 190
    .line 191
    .line 192
    new-instance v1, LQj/m0;

    .line 193
    .line 194
    invoke-direct {v1, v5}, LQj/m0;-><init>(Loi/p;)V

    .line 195
    .line 196
    .line 197
    new-instance v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$b;

    .line 198
    .line 199
    iget-wide v5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->g:J

    .line 200
    .line 201
    invoke-direct {v4, v5, v6, v2, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p$b;-><init>(JLcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)V

    .line 202
    .line 203
    .line 204
    iput v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$p;->a:I

    .line 205
    .line 206
    invoke-virtual {v1, v4, p0}, LQj/a;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    if-ne p0, v0, :cond_9

    .line 211
    .line 212
    :goto_3
    return-object v0

    .line 213
    :cond_9
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 214
    .line 215
    return-object p0
.end method
