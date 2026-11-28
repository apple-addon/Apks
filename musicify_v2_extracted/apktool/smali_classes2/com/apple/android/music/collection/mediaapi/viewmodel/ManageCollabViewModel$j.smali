.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$j;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->queryPlaylistCollaborators(Z)V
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
    c = "com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel$queryPlaylistCollaborators$2"
    f = "ManageCollabViewModel.kt"
    l = {
        0x77
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:LM6/d;

.field public b:I

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

.field public final synthetic d:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$j;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$j;->c:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$j;->d:Z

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
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$j;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$j;->c:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$j;->d:Z

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$j;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;ZLkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$j;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$j;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 3
    .line 4
    iget v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$j;->b:I

    .line 5
    .line 6
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$j;->c:Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 7
    .line 8
    if-eqz v2, :cond_1

    .line 9
    .line 10
    if-ne v2, v0, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$j;->a:LM6/d;

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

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
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-nez p1, :cond_2

    .line 34
    .line 35
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_2
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 42
    .line 43
    sget-object v4, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 44
    .line 45
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getPlaylistCollectionItemView()Lcom/apple/android/music/model/Playlist;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-virtual {v5}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 50
    .line 51
    .line 52
    move-result-wide v5

    .line 53
    new-instance v7, LM6/d;

    .line 54
    .line 55
    invoke-direct {v7, v2, v4, v5, v6}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 56
    .line 57
    .line 58
    iget-boolean v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$j;->d:Z

    .line 59
    .line 60
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 61
    .line 62
    invoke-virtual {p1, v7, v2}, Lcom/apple/android/medialibrary/library/a;->m0(LM6/d;Z)Lzh/m;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iput-object v7, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$j;->a:LM6/d;

    .line 67
    .line 68
    iput v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel$j;->b:I

    .line 69
    .line 70
    invoke-static {p1, p0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-ne p1, v1, :cond_3

    .line 75
    .line 76
    return-object v1

    .line 77
    :cond_3
    move-object p0, v7

    .line 78
    :goto_0
    const-string v1, "toSuspendable(...)"

    .line 79
    .line 80
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 84
    .line 85
    const/4 v1, 0x0

    .line 86
    const/4 v2, 0x0

    .line 87
    const/4 v4, 0x6

    .line 88
    invoke-static {p1, v1, v2, v4}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, LM6/d;->d()V

    .line 96
    .line 97
    .line 98
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    if-eqz v4, :cond_4

    .line 102
    .line 103
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    if-eqz p0, :cond_4

    .line 108
    .line 109
    array-length p0, p0

    .line 110
    new-instance p1, Ljava/lang/Integer;

    .line 111
    .line 112
    invoke-direct {p1, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 113
    .line 114
    .line 115
    :cond_4
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->getManageCollabLiveData()Landroidx/lifecycle/H;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    new-instance p1, Lr9/c;

    .line 123
    .line 124
    invoke-direct {p1}, Lr9/c;-><init>()V

    .line 125
    .line 126
    .line 127
    if-eqz v4, :cond_a

    .line 128
    .line 129
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    if-eqz v5, :cond_a

    .line 134
    .line 135
    new-instance v6, Ljava/util/ArrayList;

    .line 136
    .line 137
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 138
    .line 139
    .line 140
    array-length v7, v5

    .line 141
    move v8, v1

    .line 142
    :goto_1
    if-ge v8, v7, :cond_9

    .line 143
    .line 144
    aget-object v9, v5, v8

    .line 145
    .line 146
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 147
    .line 148
    .line 149
    move-result-object v10

    .line 150
    if-eqz v10, :cond_5

    .line 151
    .line 152
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getRole()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v10

    .line 156
    goto :goto_2

    .line 157
    :cond_5
    move-object v10, v2

    .line 158
    :goto_2
    const-string v11, "Collaborator"

    .line 159
    .line 160
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v10

    .line 164
    if-nez v10, :cond_7

    .line 165
    .line 166
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 167
    .line 168
    .line 169
    move-result-object v10

    .line 170
    if-eqz v10, :cond_6

    .line 171
    .line 172
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getRole()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v10

    .line 176
    goto :goto_3

    .line 177
    :cond_6
    move-object v10, v2

    .line 178
    :goto_3
    const-string v11, "Host"

    .line 179
    .line 180
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v10

    .line 184
    if-eqz v10, :cond_8

    .line 185
    .line 186
    :cond_7
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    :cond_8
    add-int/2addr v8, v0

    .line 190
    goto :goto_1

    .line 191
    :cond_9
    invoke-static {v6}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 192
    .line 193
    .line 194
    move-result-object v5

    .line 195
    goto :goto_4

    .line 196
    :cond_a
    move-object v5, v2

    .line 197
    :goto_4
    iput-object v5, p1, Lr9/c;->a:Ljava/util/ArrayList;

    .line 198
    .line 199
    if-eqz v4, :cond_e

    .line 200
    .line 201
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    if-eqz v4, :cond_e

    .line 206
    .line 207
    new-instance v5, Ljava/util/ArrayList;

    .line 208
    .line 209
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 210
    .line 211
    .line 212
    array-length v6, v4

    .line 213
    :goto_5
    if-ge v1, v6, :cond_d

    .line 214
    .line 215
    aget-object v7, v4, v1

    .line 216
    .line 217
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 218
    .line 219
    .line 220
    move-result-object v8

    .line 221
    if-eqz v8, :cond_b

    .line 222
    .line 223
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getRole()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v8

    .line 227
    goto :goto_6

    .line 228
    :cond_b
    move-object v8, v2

    .line 229
    :goto_6
    const-string v9, "Pending"

    .line 230
    .line 231
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v8

    .line 235
    if-eqz v8, :cond_c

    .line 236
    .line 237
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    :cond_c
    add-int/2addr v1, v0

    .line 241
    goto :goto_5

    .line 242
    :cond_d
    invoke-static {v5}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    :cond_e
    iput-object v2, p1, Lr9/c;->b:Ljava/util/ArrayList;

    .line 247
    .line 248
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 249
    .line 250
    invoke-static {v3, p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->access$post(Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 254
    .line 255
    return-object p0
.end method
