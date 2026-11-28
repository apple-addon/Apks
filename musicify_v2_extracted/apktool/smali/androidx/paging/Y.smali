.class public abstract Landroidx/paging/Y;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/Y$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lei/e;

.field public b:Landroidx/paging/F$b;

.field public c:LT4/z0;

.field public d:Landroidx/paging/S;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/S<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final e:Landroidx/paging/A;

.field public final f:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field

.field public final g:LT4/r0;

.field public volatile h:Z

.field public volatile i:I

.field public final j:LQj/y0;

.field public final k:LQj/l0;

.field public final l:LQj/o0;


# direct methods
.method public constructor <init>(Lei/e;Landroidx/paging/W;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lei/e;",
            "Landroidx/paging/W<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "mainContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Landroidx/paging/Y;->a:Lei/e;

    .line 10
    .line 11
    new-instance p1, Landroidx/paging/Y$b;

    .line 12
    .line 13
    invoke-direct {p1}, Landroidx/paging/Y$b;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Landroidx/paging/Y;->c:LT4/z0;

    .line 17
    .line 18
    sget-object p1, Landroidx/paging/S;->e:Landroidx/paging/S;

    .line 19
    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    iget-object p1, p2, Landroidx/paging/W;->d:Loi/a;

    .line 23
    .line 24
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Landroidx/paging/C$b;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 p1, 0x0

    .line 32
    :goto_0
    if-eqz p1, :cond_1

    .line 33
    .line 34
    new-instance v0, Landroidx/paging/S;

    .line 35
    .line 36
    invoke-direct {v0, p1}, Landroidx/paging/S;-><init>(Landroidx/paging/C$b;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    sget-object v0, Landroidx/paging/S;->e:Landroidx/paging/S;

    .line 41
    .line 42
    const-string p1, "null cannot be cast to non-null type androidx.paging.PageStore<T of androidx.paging.PageStore.Companion.initial>"

    .line 43
    .line 44
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :goto_1
    iput-object v0, p0, Landroidx/paging/Y;->d:Landroidx/paging/S;

    .line 48
    .line 49
    new-instance p1, Landroidx/paging/A;

    .line 50
    .line 51
    invoke-direct {p1}, Landroidx/paging/A;-><init>()V

    .line 52
    .line 53
    .line 54
    if-eqz p2, :cond_2

    .line 55
    .line 56
    iget-object p2, p2, Landroidx/paging/W;->d:Loi/a;

    .line 57
    .line 58
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    check-cast p2, Landroidx/paging/C$b;

    .line 63
    .line 64
    if-eqz p2, :cond_2

    .line 65
    .line 66
    iget-object v0, p2, Landroidx/paging/C$b;->e:Landroidx/paging/y;

    .line 67
    .line 68
    iget-object p2, p2, Landroidx/paging/C$b;->f:Landroidx/paging/y;

    .line 69
    .line 70
    invoke-virtual {p1, v0, p2}, Landroidx/paging/A;->d(Landroidx/paging/y;Landroidx/paging/y;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    iput-object p1, p0, Landroidx/paging/Y;->e:Landroidx/paging/A;

    .line 74
    .line 75
    new-instance p2, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 76
    .line 77
    invoke-direct {p2}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 78
    .line 79
    .line 80
    iput-object p2, p0, Landroidx/paging/Y;->f:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 81
    .line 82
    new-instance v0, LT4/r0;

    .line 83
    .line 84
    const/4 v1, 0x0

    .line 85
    invoke-direct {v0, v1}, LT4/r0;-><init>(I)V

    .line 86
    .line 87
    .line 88
    iput-object v0, p0, Landroidx/paging/Y;->g:LT4/r0;

    .line 89
    .line 90
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 91
    .line 92
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    iput-object v0, p0, Landroidx/paging/Y;->j:LQj/y0;

    .line 97
    .line 98
    iget-object p1, p1, Landroidx/paging/A;->c:LQj/l0;

    .line 99
    .line 100
    iput-object p1, p0, Landroidx/paging/Y;->k:LQj/l0;

    .line 101
    .line 102
    const/16 p1, 0x40

    .line 103
    .line 104
    sget-object v0, LPj/a;->DROP_OLDEST:LPj/a;

    .line 105
    .line 106
    invoke-static {v1, p1, v0}, LQj/q0;->a(IILPj/a;)LQj/o0;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    iput-object p1, p0, Landroidx/paging/Y;->l:LQj/o0;

    .line 111
    .line 112
    new-instance p1, Landroidx/paging/Y$a;

    .line 113
    .line 114
    invoke-direct {p1, p0}, Landroidx/paging/Y$a;-><init>(Landroidx/paging/Y;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p2, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    return-void
.end method

.method public static final a(Landroidx/paging/Y;Ljava/util/List;IIZLandroidx/paging/y;Landroidx/paging/y;Landroidx/paging/F$b;Lgi/c;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p8, LT4/d0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p8

    .line 9
    check-cast v0, LT4/d0;

    .line 10
    .line 11
    iget v1, v0, LT4/d0;->x:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, LT4/d0;->x:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LT4/d0;

    .line 24
    .line 25
    invoke-direct {v0, p0, p8}, LT4/d0;-><init>(Landroidx/paging/Y;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p8, v0, LT4/d0;->k:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v2, v0, LT4/d0;->x:I

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v2, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-boolean p4, v0, LT4/d0;->j:Z

    .line 40
    .line 41
    iget p3, v0, LT4/d0;->h:I

    .line 42
    .line 43
    iget p2, v0, LT4/d0;->g:I

    .line 44
    .line 45
    iget-object p0, v0, LT4/d0;->f:Landroidx/paging/S;

    .line 46
    .line 47
    iget-object p7, v0, LT4/d0;->e:LT4/z;

    .line 48
    .line 49
    iget-object p6, v0, LT4/d0;->d:Landroidx/paging/y;

    .line 50
    .line 51
    iget-object p5, v0, LT4/d0;->c:Landroidx/paging/y;

    .line 52
    .line 53
    iget-object p1, v0, LT4/d0;->b:Ljava/util/List;

    .line 54
    .line 55
    check-cast p1, Ljava/util/List;

    .line 56
    .line 57
    iget-object v0, v0, LT4/d0;->a:Landroidx/paging/Y;

    .line 58
    .line 59
    invoke-static {p8}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    move-object p8, p0

    .line 63
    move-object p0, v0

    .line 64
    goto :goto_2

    .line 65
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 66
    .line 67
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 68
    .line 69
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw p0

    .line 73
    :cond_2
    invoke-static {p8}, Lai/r;->b(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    if-eqz p4, :cond_4

    .line 77
    .line 78
    if-eqz p5, :cond_3

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 82
    .line 83
    const-string p1, "Cannot dispatch LoadStates in PagingDataPresenter without source LoadStates set."

    .line 84
    .line 85
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw p0

    .line 89
    :cond_4
    :goto_1
    const/4 p8, 0x0

    .line 90
    iput-boolean p8, p0, Landroidx/paging/Y;->h:Z

    .line 91
    .line 92
    new-instance p8, Landroidx/paging/S;

    .line 93
    .line 94
    invoke-direct {p8, p1, p2, p3}, Landroidx/paging/S;-><init>(Ljava/util/List;II)V

    .line 95
    .line 96
    .line 97
    iget-object v2, p0, Landroidx/paging/Y;->d:Landroidx/paging/S;

    .line 98
    .line 99
    const-string v4, "null cannot be cast to non-null type androidx.paging.PlaceholderPaddedList<T of androidx.paging.PagingDataPresenter>"

    .line 100
    .line 101
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iput-object p8, p0, Landroidx/paging/Y;->d:Landroidx/paging/S;

    .line 105
    .line 106
    iput-object p7, p0, Landroidx/paging/Y;->b:Landroidx/paging/F$b;

    .line 107
    .line 108
    new-instance v4, Landroidx/paging/X$e;

    .line 109
    .line 110
    invoke-direct {v4, p8, v2}, Landroidx/paging/X$e;-><init>(Landroidx/paging/S;LT4/g0;)V

    .line 111
    .line 112
    .line 113
    iput-object p0, v0, LT4/d0;->a:Landroidx/paging/Y;

    .line 114
    .line 115
    move-object v2, p1

    .line 116
    check-cast v2, Ljava/util/List;

    .line 117
    .line 118
    iput-object v2, v0, LT4/d0;->b:Ljava/util/List;

    .line 119
    .line 120
    iput-object p5, v0, LT4/d0;->c:Landroidx/paging/y;

    .line 121
    .line 122
    iput-object p6, v0, LT4/d0;->d:Landroidx/paging/y;

    .line 123
    .line 124
    iput-object p7, v0, LT4/d0;->e:LT4/z;

    .line 125
    .line 126
    iput-object p8, v0, LT4/d0;->f:Landroidx/paging/S;

    .line 127
    .line 128
    iput p2, v0, LT4/d0;->g:I

    .line 129
    .line 130
    iput p3, v0, LT4/d0;->h:I

    .line 131
    .line 132
    iput-boolean p4, v0, LT4/d0;->j:Z

    .line 133
    .line 134
    iput v3, v0, LT4/d0;->x:I

    .line 135
    .line 136
    invoke-virtual {p0}, Landroidx/paging/Y;->b()Lkotlin/Unit;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    if-ne v0, v1, :cond_5

    .line 141
    .line 142
    return-object v1

    .line 143
    :cond_5
    :goto_2
    sget-object v0, Landroid/os/Build;->ID:Ljava/lang/String;

    .line 144
    .line 145
    if-eqz v0, :cond_9

    .line 146
    .line 147
    const-string v0, "Paging"

    .line 148
    .line 149
    const/4 v1, 0x3

    .line 150
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    if-eqz v0, :cond_9

    .line 155
    .line 156
    new-instance v0, Ljava/lang/StringBuilder;

    .line 157
    .line 158
    const-string v1, "Presenting data (\n                            |   first item: "

    .line 159
    .line 160
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    invoke-static {p1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    check-cast v1, Landroidx/paging/n0;

    .line 168
    .line 169
    const/4 v2, 0x0

    .line 170
    if-eqz v1, :cond_6

    .line 171
    .line 172
    iget-object v1, v1, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 173
    .line 174
    if-eqz v1, :cond_6

    .line 175
    .line 176
    invoke-static {v1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    goto :goto_3

    .line 181
    :cond_6
    move-object v1, v2

    .line 182
    :goto_3
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    const-string v1, "\n                            |   last item: "

    .line 186
    .line 187
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-static {p1}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    check-cast p1, Landroidx/paging/n0;

    .line 195
    .line 196
    if-eqz p1, :cond_7

    .line 197
    .line 198
    iget-object p1, p1, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 199
    .line 200
    if-eqz p1, :cond_7

    .line 201
    .line 202
    invoke-static {p1}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    :cond_7
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    const-string p1, "\n                            |   placeholdersBefore: "

    .line 210
    .line 211
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    const-string p1, "\n                            |   placeholdersAfter: "

    .line 218
    .line 219
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    .line 221
    .line 222
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    const-string p1, "\n                            |   hintReceiver: "

    .line 226
    .line 227
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v0, p7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    const-string p1, "\n                            |   sourceLoadStates: "

    .line 234
    .line 235
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v0, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    const-string p1, "\n                        "

    .line 242
    .line 243
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    if-eqz p6, :cond_8

    .line 251
    .line 252
    new-instance p2, Ljava/lang/StringBuilder;

    .line 253
    .line 254
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 255
    .line 256
    .line 257
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    const-string p1, "|   mediatorLoadStates: "

    .line 261
    .line 262
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {p2, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 266
    .line 267
    .line 268
    const/16 p1, 0xa

    .line 269
    .line 270
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object p1

    .line 277
    :cond_8
    new-instance p2, Ljava/lang/StringBuilder;

    .line 278
    .line 279
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 280
    .line 281
    .line 282
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    const-string p1, "|)"

    .line 286
    .line 287
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    .line 289
    .line 290
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object p1

    .line 294
    invoke-static {p1}, LGj/s;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object p1

    .line 298
    const-string p2, "message"

    .line 299
    .line 300
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    :cond_9
    if-eqz p4, :cond_a

    .line 304
    .line 305
    iget-object p1, p0, Landroidx/paging/Y;->e:Landroidx/paging/A;

    .line 306
    .line 307
    invoke-static {p5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {p1, p5, p6}, Landroidx/paging/A;->d(Landroidx/paging/y;Landroidx/paging/y;)V

    .line 311
    .line 312
    .line 313
    :cond_a
    invoke-virtual {p8}, Landroidx/paging/S;->getSize()I

    .line 314
    .line 315
    .line 316
    move-result p1

    .line 317
    if-nez p1, :cond_b

    .line 318
    .line 319
    iget-object p0, p0, Landroidx/paging/Y;->b:Landroidx/paging/F$b;

    .line 320
    .line 321
    if-eqz p0, :cond_b

    .line 322
    .line 323
    iget p1, p8, Landroidx/paging/S;->b:I

    .line 324
    .line 325
    new-instance p2, Landroidx/paging/o0$b;

    .line 326
    .line 327
    div-int/lit8 p1, p1, 0x2

    .line 328
    .line 329
    invoke-virtual {p8}, Landroidx/paging/S;->b()I

    .line 330
    .line 331
    .line 332
    move-result p3

    .line 333
    invoke-virtual {p8}, Landroidx/paging/S;->c()I

    .line 334
    .line 335
    .line 336
    move-result p4

    .line 337
    invoke-direct {p2, p1, p1, p3, p4}, Landroidx/paging/o0;-><init>(IIII)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {p0, p2}, Landroidx/paging/F$b;->a(Landroidx/paging/o0;)V

    .line 341
    .line 342
    .line 343
    :cond_b
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 344
    .line 345
    return-object p0
.end method


# virtual methods
.method public abstract b()Lkotlin/Unit;
.end method

.method public final c()LT4/B;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LT4/B<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Landroidx/paging/Y;->d:Landroidx/paging/S;

    .line 2
    .line 3
    iget v0, p0, Landroidx/paging/S;->c:I

    .line 4
    .line 5
    iget v1, p0, Landroidx/paging/S;->d:I

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/paging/S;->a:Ljava/util/ArrayList;

    .line 8
    .line 9
    new-instance v2, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    check-cast v3, Landroidx/paging/n0;

    .line 29
    .line 30
    iget-object v3, v3, Landroidx/paging/n0;->b:Ljava/util/List;

    .line 31
    .line 32
    check-cast v3, Ljava/lang/Iterable;

    .line 33
    .line 34
    invoke-static {v3, v2}, Lbi/s;->D(Ljava/lang/Iterable;Ljava/util/Collection;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    new-instance p0, LT4/B;

    .line 39
    .line 40
    invoke-direct {p0, v2, v0, v1}, LT4/B;-><init>(Ljava/util/ArrayList;II)V

    .line 41
    .line 42
    .line 43
    return-object p0
.end method
