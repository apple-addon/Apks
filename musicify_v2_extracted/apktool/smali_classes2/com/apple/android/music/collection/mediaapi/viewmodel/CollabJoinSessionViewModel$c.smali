.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->proceedWithSession(Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$c$a;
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
    c = "com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel$proceedWithSession$1"
    f = "CollabJoinSessionViewModel.kt"
    l = {
        0xd5,
        0xde
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$c;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;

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
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$c;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$c;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$c;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$c;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$c;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v4, :cond_1

    .line 12
    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto/16 :goto_1

    .line 19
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
    goto/16 :goto_3

    .line 32
    .line 33
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getInProgressLiveData()Landroidx/lifecycle/H;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 41
    .line 42
    invoke-static {v2, p1, v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->access$post(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->access$getUpsellType$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;)Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-nez p1, :cond_3

    .line 50
    .line 51
    const/4 p1, -0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$c$a;->a:[I

    .line 54
    .line 55
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    aget p1, v1, p1

    .line 60
    .line 61
    :goto_0
    if-eq p1, v4, :cond_7

    .line 62
    .line 63
    if-eq p1, v3, :cond_4

    .line 64
    .line 65
    const/4 v1, 0x3

    .line 66
    if-eq p1, v1, :cond_4

    .line 67
    .line 68
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getTAG()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->access$getUpsellType$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;)Lcom/apple/android/music/collection/mediaapi/viewmodel/f;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    new-instance v0, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    const-string v1, "proceedWithSession: unhandled upsellType "

    .line 79
    .line 80
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    invoke-static {p0}, LNj/K;->c(I)V

    .line 95
    .line 96
    .line 97
    goto/16 :goto_4

    .line 98
    .line 99
    :cond_4
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getTAG()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getPlaylistId()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->access$getCollabUrl$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getPlaylistId()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    if-eqz p1, :cond_6

    .line 113
    .line 114
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->access$getCollabUrl$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    if-eqz p1, :cond_6

    .line 119
    .line 120
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->access$getCollaborationApi$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;)Lq9/l;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getPlaylistId()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->access$getCollabUrl$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    iput v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$c;->a:I

    .line 139
    .line 140
    invoke-virtual {p1, v1, v4, p0}, Lq9/l;->g(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    if-ne p1, v0, :cond_5

    .line 145
    .line 146
    goto :goto_2

    .line 147
    :cond_5
    :goto_1
    check-cast p1, Lr9/f;

    .line 148
    .line 149
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getTAG()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getJoinCollabLiveData()Landroidx/lifecycle/H;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    invoke-static {v2, p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->access$post(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    goto :goto_4

    .line 163
    :cond_6
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getTAG()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getPlaylistId()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->access$getCollabUrl$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    new-instance v1, Ljava/lang/StringBuilder;

    .line 176
    .line 177
    const-string v2, "proceedWithSession: unable to proceed with join! playlistId = "

    .line 178
    .line 179
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    const-string p1, ", collabUrl = "

    .line 186
    .line 187
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 198
    .line 199
    .line 200
    move-result p0

    .line 201
    invoke-static {p0}, LNj/K;->c(I)V

    .line 202
    .line 203
    .line 204
    goto :goto_4

    .line 205
    :cond_7
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getTAG()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getPlaylistPID()Ljava/lang/Long;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getApproveCollabChecked()Z

    .line 212
    .line 213
    .line 214
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getPlaylistPID()Ljava/lang/Long;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    if-eqz p1, :cond_9

    .line 219
    .line 220
    invoke-static {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->access$getCollaborationApi$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;)Lq9/l;

    .line 221
    .line 222
    .line 223
    move-result-object p1

    .line 224
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getPlaylistPID()Ljava/lang/Long;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 232
    .line 233
    .line 234
    move-result-wide v5

    .line 235
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getApproveCollabChecked()Z

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    xor-int/2addr v1, v4

    .line 240
    iput v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel$c;->a:I

    .line 241
    .line 242
    invoke-virtual {p1, v5, v6, v1, p0}, Lq9/l;->k(JZLgi/c;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    if-ne p1, v0, :cond_8

    .line 247
    .line 248
    :goto_2
    return-object v0

    .line 249
    :cond_8
    :goto_3
    check-cast p1, Lr9/j;

    .line 250
    .line 251
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getTAG()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    iget-object p0, p1, Lr9/j;->b:Ljava/lang/String;

    .line 255
    .line 256
    invoke-virtual {p1}, Lr9/j;->toString()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->getStartCollabLiveData()Landroidx/lifecycle/H;

    .line 260
    .line 261
    .line 262
    move-result-object p0

    .line 263
    invoke-static {v2, p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->access$post(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 264
    .line 265
    .line 266
    :cond_9
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 267
    .line 268
    return-object p0
.end method
