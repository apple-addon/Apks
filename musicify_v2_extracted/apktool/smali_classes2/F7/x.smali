.class public final LF7/x;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LF7/x$a;
    }
.end annotation


# static fields
.field public static final synthetic p:I


# instance fields
.field public final a:Lu3/a;

.field public final b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

.field public final c:LE7/g;

.field public final d:LE7/r;

.field public final e:LF7/K;

.field public final f:LQj/l0;

.field public volatile g:Z

.field public final h:LQj/y0;

.field public final i:LQj/l0;

.field public final j:LQj/k0;

.field public final k:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap$KeySetView<",
            "Lt8/c;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public volatile l:Z

.field public final m:LQj/b;

.field public final n:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/String;",
            "LNj/r0;",
            ">;"
        }
    .end annotation
.end field

.field public o:Z


# direct methods
.method public constructor <init>(Lu3/a;Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LF7/x;->a:Lu3/a;

    .line 5
    .line 6
    iput-object p2, p0, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 7
    .line 8
    sget-object p2, LE7/g;->a:LE7/g;

    .line 9
    .line 10
    iput-object p2, p0, LF7/x;->c:LE7/g;

    .line 11
    .line 12
    new-instance p2, LE7/r;

    .line 13
    .line 14
    new-instance v0, LF7/y;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-direct {v0, p0, v1}, LF7/y;-><init>(LF7/x;Lkotlin/coroutines/Continuation;)V

    .line 18
    .line 19
    .line 20
    new-instance v2, LF7/r;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-direct {v2, p0, v3}, LF7/r;-><init>(Ljava/lang/Object;I)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p2, p1, v0, v2}, LE7/r;-><init>(Lu3/a;LF7/y;LF7/r;)V

    .line 27
    .line 28
    .line 29
    iput-object p2, p0, LF7/x;->d:LE7/r;

    .line 30
    .line 31
    new-instance p1, LF7/K;

    .line 32
    .line 33
    invoke-direct {p1}, LF7/K;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object p1, p0, LF7/x;->e:LF7/K;

    .line 37
    .line 38
    iget-object p1, p1, LF7/K;->b:LQj/l0;

    .line 39
    .line 40
    iput-object p1, p0, LF7/x;->f:LQj/l0;

    .line 41
    .line 42
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->m()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    iput-boolean p1, p0, LF7/x;->g:Z

    .line 47
    .line 48
    new-instance p1, LB7/i;

    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    invoke-direct {p1, v0}, LB7/i;-><init>(I)V

    .line 52
    .line 53
    .line 54
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iput-object p1, p0, LF7/x;->h:LQj/y0;

    .line 59
    .line 60
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iput-object p1, p0, LF7/x;->i:LQj/l0;

    .line 65
    .line 66
    iget-object p1, p2, LE7/r;->e:LQj/k0;

    .line 67
    .line 68
    iput-object p1, p0, LF7/x;->j:LQj/k0;

    .line 69
    .line 70
    invoke-static {}, Ljava/util/concurrent/ConcurrentHashMap;->newKeySet()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iput-object p1, p0, LF7/x;->k:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    .line 75
    .line 76
    new-instance p1, LF7/A;

    .line 77
    .line 78
    invoke-direct {p1, p0, v1}, LF7/A;-><init>(LF7/x;Lkotlin/coroutines/Continuation;)V

    .line 79
    .line 80
    .line 81
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->h(Loi/p;)LQj/b;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    iput-object p1, p0, LF7/x;->m:LQj/b;

    .line 86
    .line 87
    new-instance p1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 88
    .line 89
    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 90
    .line 91
    .line 92
    iput-object p1, p0, LF7/x;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 93
    .line 94
    return-void
.end method


# virtual methods
.method public final a(LD7/d;)Z
    .locals 13

    .line 1
    const-string v0, "action"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_f

    .line 19
    .line 20
    iget-object v0, p0, LF7/x;->i:LQj/l0;

    .line 21
    .line 22
    iget-object v0, v0, LQj/l0;->a:LQj/j0;

    .line 23
    .line 24
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, LB7/i;

    .line 29
    .line 30
    iget-object v0, v0, LB7/i;->b:LB7/h;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    move-object v2, v1

    .line 34
    :goto_0
    iget-object v3, p0, LF7/x;->h:LQj/y0;

    .line 35
    .line 36
    invoke-virtual {v3}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    move-object v5, v4

    .line 41
    check-cast v5, LB7/i;

    .line 42
    .line 43
    iget-object v6, v5, LB7/i;->d:LD7/d;

    .line 44
    .line 45
    if-eqz v6, :cond_0

    .line 46
    .line 47
    goto/16 :goto_6

    .line 48
    .line 49
    :cond_0
    sget-object v6, LE7/g;->a:LE7/g;

    .line 50
    .line 51
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    const-string v6, "current"

    .line 55
    .line 56
    invoke-static {v0, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sget-object v6, LD7/d$a;->a:LD7/d$a;

    .line 60
    .line 61
    invoke-virtual {p1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    if-eqz v6, :cond_2

    .line 66
    .line 67
    sget-object v6, LB7/h$e;->a:LB7/h$e;

    .line 68
    .line 69
    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    if-eqz v6, :cond_1

    .line 74
    .line 75
    sget-object v6, LB7/h$c;->a:LB7/h$c;

    .line 76
    .line 77
    :goto_1
    move-object v8, v6

    .line 78
    goto/16 :goto_5

    .line 79
    .line 80
    :cond_1
    :goto_2
    move-object v8, v1

    .line 81
    goto/16 :goto_5

    .line 82
    .line 83
    :cond_2
    sget-object v6, LD7/d$d;->a:LD7/d$d;

    .line 84
    .line 85
    invoke-virtual {p1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    if-eqz v6, :cond_6

    .line 90
    .line 91
    sget-object v6, LB7/h$c;->a:LB7/h$c;

    .line 92
    .line 93
    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-nez v6, :cond_5

    .line 98
    .line 99
    sget-object v6, LB7/h$a;->a:LB7/h$a;

    .line 100
    .line 101
    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    if-nez v6, :cond_5

    .line 106
    .line 107
    sget-object v6, LB7/h$b;->a:LB7/h$b;

    .line 108
    .line 109
    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v6

    .line 113
    if-eqz v6, :cond_3

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_3
    sget-object v6, LB7/h$e;->a:LB7/h$e;

    .line 117
    .line 118
    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v6

    .line 122
    if-nez v6, :cond_1

    .line 123
    .line 124
    sget-object v6, LB7/h$d;->a:LB7/h$d;

    .line 125
    .line 126
    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v6

    .line 130
    if-eqz v6, :cond_4

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_4
    new-instance p0, Lai/n;

    .line 134
    .line 135
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 136
    .line 137
    .line 138
    throw p0

    .line 139
    :cond_5
    :goto_3
    sget-object v6, LB7/h$d;->a:LB7/h$d;

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_6
    sget-object v6, LD7/d$b;->a:LD7/d$b;

    .line 143
    .line 144
    invoke-virtual {p1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v6

    .line 148
    if-eqz v6, :cond_7

    .line 149
    .line 150
    sget-object v6, LB7/h$c;->a:LB7/h$c;

    .line 151
    .line 152
    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v6

    .line 156
    if-eqz v6, :cond_1

    .line 157
    .line 158
    sget-object v6, LB7/h$b;->a:LB7/h$b;

    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_7
    sget-object v6, LD7/d$c;->a:LD7/d$c;

    .line 162
    .line 163
    invoke-virtual {p1, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v6

    .line 167
    if-eqz v6, :cond_e

    .line 168
    .line 169
    sget-object v6, LB7/h$a;->a:LB7/h$a;

    .line 170
    .line 171
    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result v6

    .line 175
    if-nez v6, :cond_a

    .line 176
    .line 177
    sget-object v6, LB7/h$b;->a:LB7/h$b;

    .line 178
    .line 179
    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v6

    .line 183
    if-eqz v6, :cond_8

    .line 184
    .line 185
    goto :goto_4

    .line 186
    :cond_8
    sget-object v6, LB7/h$e;->a:LB7/h$e;

    .line 187
    .line 188
    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v6

    .line 192
    if-nez v6, :cond_1

    .line 193
    .line 194
    sget-object v6, LB7/h$c;->a:LB7/h$c;

    .line 195
    .line 196
    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v6

    .line 200
    if-nez v6, :cond_1

    .line 201
    .line 202
    sget-object v6, LB7/h$d;->a:LB7/h$d;

    .line 203
    .line 204
    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v6

    .line 208
    if-eqz v6, :cond_9

    .line 209
    .line 210
    goto/16 :goto_2

    .line 211
    .line 212
    :cond_9
    new-instance p0, Lai/n;

    .line 213
    .line 214
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 215
    .line 216
    .line 217
    throw p0

    .line 218
    :cond_a
    :goto_4
    sget-object v6, LB7/h$c;->a:LB7/h$c;

    .line 219
    .line 220
    goto/16 :goto_1

    .line 221
    .line 222
    :goto_5
    if-nez v8, :cond_b

    .line 223
    .line 224
    :goto_6
    const/4 v6, 0x0

    .line 225
    move-object v9, p1

    .line 226
    goto :goto_7

    .line 227
    :cond_b
    const/4 v10, 0x0

    .line 228
    const/4 v11, 0x0

    .line 229
    const/4 v6, 0x0

    .line 230
    const/4 v7, 0x0

    .line 231
    const/16 v12, 0x33

    .line 232
    .line 233
    move-object v9, p1

    .line 234
    invoke-static/range {v5 .. v12}, LB7/i;->a(LB7/i;LB7/g;LB7/h;LB7/h;LD7/d;ZZI)LB7/i;

    .line 235
    .line 236
    .line 237
    move-result-object v5

    .line 238
    const/4 v6, 0x1

    .line 239
    move-object v2, v8

    .line 240
    :goto_7
    invoke-virtual {v3, v4, v5}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    move-result p1

    .line 244
    if-eqz p1, :cond_d

    .line 245
    .line 246
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    if-eqz v6, :cond_c

    .line 256
    .line 257
    invoke-virtual {p0}, LF7/x;->e()V

    .line 258
    .line 259
    .line 260
    :cond_c
    return v6

    .line 261
    :cond_d
    move-object p1, v9

    .line 262
    goto/16 :goto_0

    .line 263
    .line 264
    :cond_e
    new-instance p0, Lai/n;

    .line 265
    .line 266
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 267
    .line 268
    .line 269
    throw p0

    .line 270
    :cond_f
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 271
    .line 272
    const-string p1, "dispatchContainer must be called on the main thread"

    .line 273
    .line 274
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    throw p0
.end method

.method public final b(Lt8/d;)V
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lt8/d;->START:Lt8/d;

    .line 5
    .line 6
    if-eq p1, v0, :cond_0

    .line 7
    .line 8
    iget-boolean v0, p0, LF7/x;->l:Z

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 17
    .line 18
    invoke-interface {v0}, LF7/q;->currentContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget-object v1, LE7/s;->a:LE7/s;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-static {v0, p1}, LE7/s;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lt8/d;)V

    .line 28
    .line 29
    .line 30
    sget-object v1, LF7/x$a;->a:[I

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    aget v1, v1, v2

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    packed-switch v1, :pswitch_data_0

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :pswitch_0
    iput-boolean v2, p0, LF7/x;->l:Z

    .line 44
    .line 45
    sget-object v1, LB7/g$d;->a:LB7/g$d;

    .line 46
    .line 47
    invoke-virtual {p0, v1}, LF7/x;->h(LB7/g;)V

    .line 48
    .line 49
    .line 50
    invoke-static {v0, p1}, LE7/s;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lt8/d;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, LF7/x;->k()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, LF7/x;->c()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, LF7/x;->j()V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :pswitch_1
    iput-boolean v2, p0, LF7/x;->l:Z

    .line 64
    .line 65
    sget-object v1, LB7/g$a;->a:LB7/g$a;

    .line 66
    .line 67
    invoke-virtual {p0, v1}, LF7/x;->h(LB7/g;)V

    .line 68
    .line 69
    .line 70
    invoke-static {v0, p1}, LE7/s;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lt8/d;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, LF7/x;->k()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, LF7/x;->c()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, LF7/x;->j()V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :pswitch_2
    const/4 p1, 0x1

    .line 84
    iput-boolean p1, p0, LF7/x;->l:Z

    .line 85
    .line 86
    sget-object p1, LB7/g$b;->a:LB7/g$b;

    .line 87
    .line 88
    invoke-virtual {p0, p1}, LF7/x;->h(LB7/g;)V

    .line 89
    .line 90
    .line 91
    sget-object p1, LD7/d$b;->a:LD7/d$b;

    .line 92
    .line 93
    invoke-virtual {p0, p1}, LF7/x;->g(LD7/d;)V

    .line 94
    .line 95
    .line 96
    :goto_0
    invoke-virtual {p0}, LF7/x;->e()V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    nop

    .line 101
    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final c()V
    .locals 2

    .line 1
    iget-object v0, p0, LF7/x;->h:LQj/y0;

    .line 2
    .line 3
    invoke-virtual {v0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LB7/i;

    .line 8
    .line 9
    iget-object v0, v0, LB7/i;->d:LD7/d;

    .line 10
    .line 11
    sget-object v1, LD7/d$c;->a:LD7/d$c;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    sget-object v1, LD7/d$b;->a:LD7/d$b;

    .line 20
    .line 21
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-void

    .line 29
    :cond_1
    :goto_0
    invoke-virtual {p0, v0}, LF7/x;->g(LD7/d;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final d(Ljava/lang/String;)V
    .locals 11

    .line 1
    iget-object v0, p0, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LF7/q;->getItemById(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object v1, p0, LF7/x;->c:LE7/g;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, LE7/g;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;)LD7/o;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, LF7/x;->e:LF7/K;

    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    const-string v0, "id"

    .line 28
    .line 29
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object v0, p0, LF7/K;->a:LQj/y0;

    .line 33
    .line 34
    invoke-virtual {v0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    move-object v10, v1

    .line 39
    check-cast v10, LJj/a;

    .line 40
    .line 41
    invoke-interface {v10, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    check-cast v2, LD7/u$a;

    .line 46
    .line 47
    if-nez v2, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    const/4 v6, 0x0

    .line 51
    const/16 v9, 0x3e

    .line 52
    .line 53
    const/4 v4, 0x0

    .line 54
    const/4 v5, 0x0

    .line 55
    const/4 v7, 0x0

    .line 56
    const/4 v8, 0x0

    .line 57
    invoke-static/range {v2 .. v9}, LD7/u$a;->a(LD7/u$a;LD7/o;Ljava/lang/Float;ZZZZI)LD7/u$a;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_3

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    invoke-interface {v10, p1, v4}, LJj/a;->S(Ljava/lang/String;LD7/u$a;)LJj/a;

    .line 69
    .line 70
    .line 71
    move-result-object v10

    .line 72
    :goto_0
    invoke-virtual {v0, v1, v10}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_1

    .line 77
    .line 78
    return-void
.end method

.method public final e()V
    .locals 13

    .line 1
    iget-object v0, p0, LF7/x;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 2
    .line 3
    invoke-interface {v0}, LF7/q;->getLibraryItemCounts()Lkotlin/Pair;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    check-cast v2, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-virtual {v1}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    invoke-interface {v0}, LF7/q;->launchMode()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-object v3, p0, LF7/x;->h:LQj/y0;

    .line 32
    .line 33
    invoke-virtual {v3}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    check-cast v4, LB7/i;

    .line 38
    .line 39
    iget-boolean v4, v4, LB7/i;->f:Z

    .line 40
    .line 41
    iget-object p0, p0, LF7/x;->c:LE7/g;

    .line 42
    .line 43
    if-eqz v4, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    invoke-static {v0, v2, v1}, LE7/g;->a(III)Z

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    if-eqz v4, :cond_1

    .line 53
    .line 54
    :cond_0
    invoke-virtual {v3}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    move-object v5, v4

    .line 59
    check-cast v5, LB7/i;

    .line 60
    .line 61
    const/4 v10, 0x0

    .line 62
    const/4 v11, 0x0

    .line 63
    const/4 v6, 0x0

    .line 64
    const/4 v7, 0x0

    .line 65
    const/4 v8, 0x0

    .line 66
    const/4 v9, 0x0

    .line 67
    const/16 v12, 0x1f

    .line 68
    .line 69
    invoke-static/range {v5 .. v12}, LB7/i;->a(LB7/i;LB7/g;LB7/h;LB7/h;LD7/d;ZZI)LB7/i;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v3, v4, v5}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    if-eqz v4, :cond_0

    .line 78
    .line 79
    :cond_1
    invoke-virtual {v3}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    check-cast v4, LB7/i;

    .line 84
    .line 85
    iget-object v4, v4, LB7/i;->a:LB7/g;

    .line 86
    .line 87
    invoke-virtual {v3}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    check-cast v5, LB7/i;

    .line 92
    .line 93
    iget-boolean v5, v5, LB7/i;->f:Z

    .line 94
    .line 95
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    const-string p0, "downloadState"

    .line 99
    .line 100
    invoke-static {v4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-static {v0, v2, v1}, LE7/g;->a(III)Z

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    if-nez v5, :cond_2

    .line 111
    .line 112
    if-nez p0, :cond_2

    .line 113
    .line 114
    sget-object p0, LB7/h$e;->a:LB7/h$e;

    .line 115
    .line 116
    :goto_0
    move-object v6, p0

    .line 117
    goto :goto_2

    .line 118
    :cond_2
    sget-object p0, LB7/g$b;->a:LB7/g$b;

    .line 119
    .line 120
    invoke-virtual {v4, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result p0

    .line 124
    if-eqz p0, :cond_3

    .line 125
    .line 126
    sget-object p0, LB7/h$b;->a:LB7/h$b;

    .line 127
    .line 128
    goto :goto_0

    .line 129
    :cond_3
    sget-object p0, LB7/g$a;->a:LB7/g$a;

    .line 130
    .line 131
    invoke-virtual {v4, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result p0

    .line 135
    if-eqz p0, :cond_4

    .line 136
    .line 137
    sget-object p0, LB7/h$a;->a:LB7/h$a;

    .line 138
    .line 139
    goto :goto_0

    .line 140
    :cond_4
    sget-object p0, LB7/g$c;->a:LB7/g$c;

    .line 141
    .line 142
    invoke-virtual {v4, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result p0

    .line 146
    if-eqz p0, :cond_5

    .line 147
    .line 148
    sget-object p0, LB7/h$d;->a:LB7/h$d;

    .line 149
    .line 150
    goto :goto_0

    .line 151
    :cond_5
    sget-object p0, LB7/g$d;->a:LB7/g$d;

    .line 152
    .line 153
    invoke-virtual {v4, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result p0

    .line 157
    if-nez p0, :cond_7

    .line 158
    .line 159
    sget-object p0, LB7/g$e;->a:LB7/g$e;

    .line 160
    .line 161
    invoke-virtual {v4, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result p0

    .line 165
    if-eqz p0, :cond_6

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :cond_6
    new-instance p0, Lai/n;

    .line 169
    .line 170
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 171
    .line 172
    .line 173
    throw p0

    .line 174
    :cond_7
    :goto_1
    sget-object p0, LB7/h$c;->a:LB7/h$c;

    .line 175
    .line 176
    goto :goto_0

    .line 177
    :cond_8
    :goto_2
    invoke-virtual {v3}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    move-object v4, p0

    .line 182
    check-cast v4, LB7/i;

    .line 183
    .line 184
    iget-object v0, v4, LB7/i;->b:LB7/h;

    .line 185
    .line 186
    invoke-static {v0, v6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    if-eqz v0, :cond_9

    .line 191
    .line 192
    goto :goto_3

    .line 193
    :cond_9
    const/4 v8, 0x0

    .line 194
    const/16 v11, 0x3d

    .line 195
    .line 196
    const/4 v5, 0x0

    .line 197
    const/4 v7, 0x0

    .line 198
    const/4 v9, 0x0

    .line 199
    const/4 v10, 0x0

    .line 200
    invoke-static/range {v4 .. v11}, LB7/i;->a(LB7/i;LB7/g;LB7/h;LB7/h;LD7/d;ZZI)LB7/i;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    :goto_3
    invoke-virtual {v3, p0, v4}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result p0

    .line 208
    if-eqz p0, :cond_8

    .line 209
    .line 210
    return-void
.end method

.method public final f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_3

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 15
    .line 16
    .line 17
    move-result-wide v1

    .line 18
    const-wide/16 v3, 0x0

    .line 19
    .line 20
    cmp-long v3, v1, v3

    .line 21
    .line 22
    if-nez v3, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object v3, p0, LF7/x;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 26
    .line 27
    invoke-virtual {v3, v0}, Ljava/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_2

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    new-instance p1, LF7/H;

    .line 38
    .line 39
    const/4 v4, 0x0

    .line 40
    invoke-direct {p1, p0, v1, v2, v4}, LF7/H;-><init>(LF7/x;JLkotlin/coroutines/Continuation;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->h(Loi/p;)LQj/b;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    new-instance v1, LF7/x$b;

    .line 48
    .line 49
    invoke-direct {v1, p0, v0, v4}, LF7/x$b;-><init>(LF7/x;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 50
    .line 51
    .line 52
    new-instance v2, LQj/b0;

    .line 53
    .line 54
    invoke-direct {v2, p1, v1}, LQj/b0;-><init>(LQj/g;Loi/p;)V

    .line 55
    .line 56
    .line 57
    iget-object p0, p0, LF7/x;->a:Lu3/a;

    .line 58
    .line 59
    invoke-static {v2, p0}, Lcom/apple/android/music/library3/Q0;->B(LQj/g;LNj/G;)LNj/J0;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {v3, v0, p0}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    :cond_3
    :goto_0
    return-void
.end method

.method public final g(LD7/d;)V
    .locals 10

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    :cond_0
    iget-object v0, p0, LF7/x;->h:LQj/y0;

    .line 5
    .line 6
    invoke-virtual {v0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    move-object v2, v1

    .line 11
    check-cast v2, LB7/i;

    .line 12
    .line 13
    iget-object v3, v2, LB7/i;->d:LD7/d;

    .line 14
    .line 15
    invoke-static {v3, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v7, 0x0

    .line 23
    const/4 v8, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v6, 0x0

    .line 28
    const/16 v9, 0x33

    .line 29
    .line 30
    invoke-static/range {v2 .. v9}, LB7/i;->a(LB7/i;LB7/g;LB7/h;LB7/h;LD7/d;ZZI)LB7/i;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    :goto_0
    invoke-virtual {v0, v1, v2}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_0

    .line 39
    .line 40
    return-void
.end method

.method public final h(LB7/g;)V
    .locals 10

    .line 1
    :goto_0
    iget-object v0, p0, LF7/x;->h:LQj/y0;

    .line 2
    .line 3
    invoke-virtual {v0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    move-object v2, v1

    .line 8
    check-cast v2, LB7/i;

    .line 9
    .line 10
    iget-object v3, v2, LB7/i;->a:LB7/g;

    .line 11
    .line 12
    invoke-static {v3, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    move-object v3, p1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const/4 v7, 0x0

    .line 21
    const/4 v8, 0x0

    .line 22
    const/4 v4, 0x0

    .line 23
    const/4 v5, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    const/16 v9, 0x3e

    .line 26
    .line 27
    move-object v3, p1

    .line 28
    invoke-static/range {v2 .. v9}, LB7/i;->a(LB7/i;LB7/g;LB7/h;LB7/h;LD7/d;ZZI)LB7/i;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    :goto_1
    invoke-virtual {v0, v1, v2}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    move-object p1, v3

    .line 40
    goto :goto_0
.end method

.method public final i(Z)V
    .locals 10

    .line 1
    :goto_0
    iget-object v0, p0, LF7/x;->h:LQj/y0;

    .line 2
    .line 3
    invoke-virtual {v0}, LQj/y0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    move-object v2, v1

    .line 8
    check-cast v2, LB7/i;

    .line 9
    .line 10
    iget-boolean v3, v2, LB7/i;->e:Z

    .line 11
    .line 12
    if-ne v3, p1, :cond_0

    .line 13
    .line 14
    move v7, p1

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const/4 v6, 0x0

    .line 17
    const/4 v8, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    const/4 v5, 0x0

    .line 21
    const/16 v9, 0x2f

    .line 22
    .line 23
    move v7, p1

    .line 24
    invoke-static/range {v2 .. v9}, LB7/i;->a(LB7/i;LB7/g;LB7/h;LB7/h;LD7/d;ZZI)LB7/i;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    :goto_1
    invoke-virtual {v0, v1, v2}, LQj/y0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    move p1, v7

    .line 36
    goto :goto_0
.end method

.method public final j()V
    .locals 5

    .line 1
    iget-object v0, p0, LF7/x;->n:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->size()I

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->keySet()Ljava/util/Set;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-string v2, "<get-keys>(...)"

    .line 11
    .line 12
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    check-cast v1, Ljava/lang/Iterable;

    .line 16
    .line 17
    invoke-static {v1}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const-string v3, "<get-values>(...)"

    .line 26
    .line 27
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    check-cast v2, Ljava/lang/Iterable;

    .line 31
    .line 32
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_0

    .line 41
    .line 42
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    check-cast v3, LNj/r0;

    .line 47
    .line 48
    const/4 v4, 0x0

    .line 49
    invoke-interface {v3, v4}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 54
    .line 55
    .line 56
    check-cast v1, Ljava/util/Collection;

    .line 57
    .line 58
    new-instance v0, LF7/u;

    .line 59
    .line 60
    const/4 v2, 0x0

    .line 61
    invoke-direct {v0, v2}, LF7/u;-><init>(I)V

    .line 62
    .line 63
    .line 64
    iget-object p0, p0, LF7/x;->e:LF7/K;

    .line 65
    .line 66
    invoke-virtual {p0, v1, v0}, LF7/K;->a(Ljava/util/Collection;Loi/p;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final k()V
    .locals 2

    .line 1
    new-instance v0, LF7/w;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LF7/w;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iget-object p0, p0, LF7/x;->e:LF7/K;

    .line 9
    .line 10
    invoke-virtual {p0, v1, v0}, LF7/K;->a(Ljava/util/Collection;Loi/p;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
