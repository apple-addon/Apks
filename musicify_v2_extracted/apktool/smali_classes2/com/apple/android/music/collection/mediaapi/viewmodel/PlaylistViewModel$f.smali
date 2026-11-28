.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->addItemToEntities(Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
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
    c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$addItemToEntities$2"
    f = "PlaylistViewModel.kt"
    l = {
        0x76f,
        0x1b0
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LZj/a;

.field public b:Ljava/util/List;

.field public c:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

.field public d:I

.field public e:I

.field public final synthetic f:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

.field public final synthetic g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;ILkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->f:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->h:Ljava/util/List;

    .line 6
    .line 7
    iput p4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->j:I

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->h:Ljava/util/List;

    .line 4
    .line 5
    iget v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->j:I

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->f:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/List;ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->e:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    const/4 v4, 0x1

    .line 9
    iget-object v5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->f:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 10
    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    if-eq v1, v4, :cond_1

    .line 14
    .line 15
    if-ne v1, v2, :cond_0

    .line 16
    .line 17
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto/16 :goto_4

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
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->d:I

    .line 31
    .line 32
    iget-object v6, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->c:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 33
    .line 34
    iget-object v7, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->b:Ljava/util/List;

    .line 35
    .line 36
    check-cast v7, Ljava/util/List;

    .line 37
    .line 38
    iget-object v8, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->a:LZj/a;

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getMutex$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)LZj/a;

    .line 48
    .line 49
    .line 50
    move-result-object v8

    .line 51
    iput-object v8, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->a:LZj/a;

    .line 52
    .line 53
    iget-object v7, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->h:Ljava/util/List;

    .line 54
    .line 55
    move-object p1, v7

    .line 56
    check-cast p1, Ljava/util/List;

    .line 57
    .line 58
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->b:Ljava/util/List;

    .line 59
    .line 60
    iput-object v5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->c:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 61
    .line 62
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->j:I

    .line 63
    .line 64
    iput v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->d:I

    .line 65
    .line 66
    iput v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->e:I

    .line 67
    .line 68
    invoke-interface {v8, p0}, LZj/a;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-ne p1, v0, :cond_3

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_3
    move-object v6, v5

    .line 76
    :goto_0
    const/4 p1, 0x0

    .line 77
    if-eqz v7, :cond_4

    .line 78
    .line 79
    :try_start_0
    invoke-interface {v7, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v9

    .line 83
    check-cast v9, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :catchall_0
    move-exception p0

    .line 87
    goto/16 :goto_6

    .line 88
    .line 89
    :cond_4
    :goto_1
    if-eqz v7, :cond_5

    .line 90
    .line 91
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 92
    .line 93
    .line 94
    move-result v9

    .line 95
    goto :goto_2

    .line 96
    :cond_5
    const/4 v9, 0x0

    .line 97
    :goto_2
    const/4 v10, 0x5

    .line 98
    if-le v9, v10, :cond_6

    .line 99
    .line 100
    if-eqz v7, :cond_6

    .line 101
    .line 102
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 103
    .line 104
    .line 105
    move-result v9

    .line 106
    sub-int/2addr v9, v4

    .line 107
    invoke-interface {v7, v9}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    invoke-interface {v7, v1, v4}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :cond_6
    invoke-static {v6}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getMTrackSuggestionsResult(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {v1, v7}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 122
    .line 123
    invoke-interface {v8, p1}, LZj/a;->b(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->refreshData()V

    .line 127
    .line 128
    .line 129
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->a:LZj/a;

    .line 130
    .line 131
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->b:Ljava/util/List;

    .line 132
    .line 133
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->c:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 134
    .line 135
    iput v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$f;->e:I

    .line 136
    .line 137
    invoke-static {v5, v3, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$addSuggestedItemToPlaylist(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    if-ne p1, v0, :cond_7

    .line 142
    .line 143
    :goto_3
    return-object v0

    .line 144
    :cond_7
    :goto_4
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 145
    .line 146
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    sget-object v0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 151
    .line 152
    if-ne p0, v0, :cond_8

    .line 153
    .line 154
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    if-eqz p0, :cond_a

    .line 165
    .line 166
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    goto :goto_5

    .line 170
    :cond_8
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    if-eqz p1, :cond_9

    .line 185
    .line 186
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    :cond_9
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    new-instance p0, Ljava/lang/Throwable;

    .line 193
    .line 194
    invoke-direct {p0}, Ljava/lang/Throwable;-><init>()V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p0}, Ljava/lang/Throwable;->fillInStackTrace()Ljava/lang/Throwable;

    .line 198
    .line 199
    .line 200
    :cond_a
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 201
    .line 202
    return-object p0

    .line 203
    :goto_6
    invoke-interface {v8, p1}, LZj/a;->b(Ljava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    throw p0
.end method
