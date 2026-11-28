.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$j;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->checkForCollabLink()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$j$a;
    }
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
    c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel$checkForCollabLink$2"
    f = "PlaylistViewModel.kt"
    l = {
        0x2e6
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$j;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$j;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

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
    .locals 0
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
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$j;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$j;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$j;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$j;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$j;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$j;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$j;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    :cond_2
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUrl()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    new-instance p1, Lq9/l;

    .line 43
    .line 44
    invoke-direct {p1}, Lq9/l;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    if-eqz v1, :cond_3

    .line 52
    .line 53
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    goto :goto_0

    .line 58
    :cond_3
    const/4 v1, 0x0

    .line 59
    :goto_0
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getUrl()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    iput v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$j;->a:I

    .line 70
    .line 71
    invoke-virtual {p1, v1, v4, p0}, Lq9/l;->b(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-ne p1, v0, :cond_4

    .line 76
    .line 77
    return-object v0

    .line 78
    :cond_4
    :goto_1
    check-cast p1, Lr9/b;

    .line 79
    .line 80
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    iget-object p0, p1, Lr9/b;->a:Lcom/apple/android/music/mediaapi/models/Error;

    .line 87
    .line 88
    if-nez p0, :cond_8

    .line 89
    .line 90
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$j$a;->a:[I

    .line 91
    .line 92
    iget-object v0, p1, Lr9/b;->c:Lx6/b;

    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    aget p0, p0, v0

    .line 99
    .line 100
    if-eq p0, v3, :cond_10

    .line 101
    .line 102
    const/4 v0, 0x2

    .line 103
    if-eq p0, v0, :cond_10

    .line 104
    .line 105
    const/4 v0, 0x3

    .line 106
    if-eq p0, v0, :cond_6

    .line 107
    .line 108
    const/4 p1, 0x4

    .line 109
    if-ne p0, p1, :cond_5

    .line 110
    .line 111
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    const-string p1, "checkForCollabLink: CollabStatus unknown!"

    .line 116
    .line 117
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 118
    .line 119
    .line 120
    move-result p0

    .line 121
    invoke-static {p0}, LNj/K;->c(I)V

    .line 122
    .line 123
    .line 124
    goto/16 :goto_3

    .line 125
    .line 126
    :cond_5
    new-instance p0, Lai/n;

    .line 127
    .line 128
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 129
    .line 130
    .line 131
    throw p0

    .line 132
    :cond_6
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 133
    .line 134
    iget-object p1, p1, Lr9/b;->b:Ljava/lang/Boolean;

    .line 135
    .line 136
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result p0

    .line 140
    if-eqz p0, :cond_7

    .line 141
    .line 142
    sget-object p0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 143
    .line 144
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getCollabUpsellLiveData()Landroidx/lifecycle/H;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/f;->JOIN_UPSELL_OPENINVITATION:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 149
    .line 150
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 151
    .line 152
    .line 153
    invoke-static {p1, v0}, Lcom/apple/android/music/utils/i;->B(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    goto/16 :goto_3

    .line 157
    .line 158
    :cond_7
    sget-object p0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 159
    .line 160
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getCollabUpsellLiveData()Landroidx/lifecycle/H;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/f;->JOIN_UPSELL_CLOSEINVITATION:Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 165
    .line 166
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    invoke-static {p1, v0}, Lcom/apple/android/music/utils/i;->B(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 170
    .line 171
    .line 172
    goto/16 :goto_3

    .line 173
    .line 174
    :cond_8
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    iget-object p0, p1, Lr9/b;->a:Lcom/apple/android/music/mediaapi/models/Error;

    .line 178
    .line 179
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Error;->getCode()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/Error;->getCode()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    if-eqz p0, :cond_f

    .line 187
    .line 188
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    const v0, -0x4879d0b1

    .line 193
    .line 194
    .line 195
    if-eq p1, v0, :cond_d

    .line 196
    .line 197
    const v0, -0x32209a6e    # -4.6849696E8f

    .line 198
    .line 199
    .line 200
    if-eq p1, v0, :cond_b

    .line 201
    .line 202
    const v0, 0x50a89489

    .line 203
    .line 204
    .line 205
    if-eq p1, v0, :cond_9

    .line 206
    .line 207
    goto :goto_2

    .line 208
    :cond_9
    const-string p1, "COLLABORATION_MAX_ACTIVE_COLLABORATORS"

    .line 209
    .line 210
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result p0

    .line 214
    if-nez p0, :cond_a

    .line 215
    .line 216
    goto :goto_2

    .line 217
    :cond_a
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getErrorLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 218
    .line 219
    .line 220
    move-result-object p0

    .line 221
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 222
    .line 223
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->COLLAB_JOIN_ERROR_MAX_USERS:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 224
    .line 225
    invoke-direct {p1, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    goto :goto_3

    .line 232
    :cond_b
    const-string p1, "COLLABORATION_MAX_PENDING_REQUEST"

    .line 233
    .line 234
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result p0

    .line 238
    if-nez p0, :cond_c

    .line 239
    .line 240
    goto :goto_2

    .line 241
    :cond_c
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getErrorLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 246
    .line 247
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->COLLAB_JOIN_ERROR_MAX_PENDING:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 248
    .line 249
    invoke-direct {p1, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    goto :goto_3

    .line 256
    :cond_d
    const-string p1, "CAN_JOIN_COLLABORATION_INVITE_EXPIRED"

    .line 257
    .line 258
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result p0

    .line 262
    if-nez p0, :cond_e

    .line 263
    .line 264
    goto :goto_2

    .line 265
    :cond_e
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getErrorLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 269
    .line 270
    .line 271
    move-result-object p0

    .line 272
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 273
    .line 274
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->COLLAB_JOIN_ERROR_EXPIRED_INVITATION:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 275
    .line 276
    invoke-direct {p1, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    goto :goto_3

    .line 283
    :cond_f
    :goto_2
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->getErrorLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 284
    .line 285
    .line 286
    move-result-object p0

    .line 287
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 288
    .line 289
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->COLLAB_JOIN_ERROR_GENERIC:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 290
    .line 291
    invoke-direct {p1, v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 295
    .line 296
    .line 297
    :cond_10
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 298
    .line 299
    return-object p0
.end method
