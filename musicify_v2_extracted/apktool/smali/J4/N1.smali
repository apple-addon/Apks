.class public final synthetic LJ4/N1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, LJ4/N1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/N1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LJ4/N1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LJ4/N1;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 15

    .line 1
    iget-object v0, p0, LJ4/N1;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/N1;->d:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, LJ4/N1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LJ4/N1;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    check-cast v2, LT1/c$a;

    .line 13
    .line 14
    check-cast v1, Loi/a;

    .line 15
    .line 16
    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    :try_start_0
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {v2, p0}, LT1/c$a;->a(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    move-object p0, v0

    .line 35
    invoke-virtual {v2, p0}, LT1/c$a;->c(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    return-void

    .line 39
    :pswitch_0
    check-cast v0, LK3/q;

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    sget p0, LC3/d0;->a:I

    .line 45
    .line 46
    iget-object p0, v0, LK3/q;->b:Landroidx/media3/exoplayer/c$b;

    .line 47
    .line 48
    iget-object p0, p0, Landroidx/media3/exoplayer/c$b;->a:Landroidx/media3/exoplayer/c;

    .line 49
    .line 50
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->s:LJ3/a;

    .line 54
    .line 55
    check-cast v2, Lz3/r;

    .line 56
    .line 57
    check-cast v1, LI3/f;

    .line 58
    .line 59
    invoke-interface {p0, v2, v1}, LJ3/a;->z(Lz3/r;LI3/f;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :pswitch_1
    move-object v4, v0

    .line 64
    check-cast v4, LJ6/q;

    .line 65
    .line 66
    iget-object p0, v4, LJ6/q;->l:Ljava/util/ArrayList;

    .line 67
    .line 68
    check-cast v2, Lcom/apple/android/medialibrary/results/l;

    .line 69
    .line 70
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    sget-object v0, LJ6/c;->a:LJ6/c;

    .line 78
    .line 79
    iget-boolean v3, v4, LJ6/q;->b:Z

    .line 80
    .line 81
    const/4 v5, 0x0

    .line 82
    invoke-virtual {v0, v2, v5, v3}, LJ6/c;->a(Lcom/apple/android/medialibrary/results/l;IZ)LJ6/b;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    new-instance v2, Ljava/util/LinkedList;

    .line 87
    .line 88
    invoke-direct {v2}, Ljava/util/LinkedList;-><init>()V

    .line 89
    .line 90
    .line 91
    new-instance v3, Ljava/util/LinkedList;

    .line 92
    .line 93
    invoke-direct {v3}, Ljava/util/LinkedList;-><init>()V

    .line 94
    .line 95
    .line 96
    iget-object v6, v0, LJ6/b;->a:Ljava/util/List;

    .line 97
    .line 98
    check-cast v6, Ljava/lang/Iterable;

    .line 99
    .line 100
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 105
    .line 106
    .line 107
    move-result v7

    .line 108
    if-eqz v7, :cond_3

    .line 109
    .line 110
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v7

    .line 114
    check-cast v7, Ljava/lang/String;

    .line 115
    .line 116
    invoke-static {v7}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 117
    .line 118
    .line 119
    move-result v8

    .line 120
    if-nez v8, :cond_2

    .line 121
    .line 122
    iget-object v8, v4, LJ6/q;->m:LJ6/d;

    .line 123
    .line 124
    invoke-virtual {v8, v7}, LJ6/d;->a(Ljava/lang/String;)Z

    .line 125
    .line 126
    .line 127
    move-result v8

    .line 128
    if-eqz v8, :cond_1

    .line 129
    .line 130
    invoke-virtual {v2, v7}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_1
    invoke-virtual {v3, v7}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_2
    new-instance p0, Ljava/lang/RuntimeException;

    .line 139
    .line 140
    const-string v0, "detectDuplicatesQueryResults Store id is cannot be null or blank"

    .line 141
    .line 142
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    throw p0

    .line 146
    :cond_3
    invoke-virtual {v2}, Ljava/util/LinkedList;->size()I

    .line 147
    .line 148
    .line 149
    invoke-virtual {v3}, Ljava/util/LinkedList;->size()I

    .line 150
    .line 151
    .line 152
    new-instance v6, Lkotlin/Pair;

    .line 153
    .line 154
    invoke-virtual {v2}, Ljava/util/LinkedList;->size()I

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    invoke-direct {v6, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v6}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    check-cast v2, Ljava/lang/Number;

    .line 170
    .line 171
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    invoke-virtual {v6}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    move-object v6, v3

    .line 180
    check-cast v6, Ljava/util/LinkedList;

    .line 181
    .line 182
    move-object v8, v1

    .line 183
    check-cast v8, Lcom/apple/android/music/model/CollectionItemView;

    .line 184
    .line 185
    if-lez v2, :cond_4

    .line 186
    .line 187
    new-instance v7, Ljava/util/concurrent/Semaphore;

    .line 188
    .line 189
    invoke-direct {v7, v5}, Ljava/util/concurrent/Semaphore;-><init>(I)V

    .line 190
    .line 191
    .line 192
    new-instance v1, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;

    .line 193
    .line 194
    invoke-virtual {v6}, Ljava/util/LinkedList;->size()I

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    new-instance v3, LJ6/h;

    .line 199
    .line 200
    move-object v5, v0

    .line 201
    invoke-direct/range {v3 .. v8}, LJ6/h;-><init>(LJ6/q;LJ6/b;Ljava/util/LinkedList;Ljava/util/concurrent/Semaphore;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 202
    .line 203
    .line 204
    invoke-direct {v1, v2, p0, v3}, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;-><init>(IILcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;)V

    .line 205
    .line 206
    .line 207
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    invoke-virtual {p0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    iget-object p0, v4, LJ6/q;->h:LXh/b;

    .line 215
    .line 216
    invoke-virtual {p0, v1}, LXh/b;->c(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    iget-object p0, v4, LJ6/q;->k:Landroidx/lifecycle/MutableLiveData;

    .line 220
    .line 221
    invoke-virtual {p0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v7}, Ljava/util/concurrent/Semaphore;->acquire()V

    .line 225
    .line 226
    .line 227
    goto :goto_5

    .line 228
    :cond_4
    move-object v5, v0

    .line 229
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    if-eqz v0, :cond_6

    .line 238
    .line 239
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    move-object v10, v0

    .line 244
    check-cast v10, Ljava/lang/String;

    .line 245
    .line 246
    iget-object v0, v5, LJ6/b;->e:LJ6/r;

    .line 247
    .line 248
    invoke-virtual {v0, v10}, LJ6/r;->a(Ljava/lang/String;)J

    .line 249
    .line 250
    .line 251
    move-result-wide v11

    .line 252
    if-eqz v8, :cond_5

    .line 253
    .line 254
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    :goto_3
    move-object v13, v0

    .line 259
    goto :goto_4

    .line 260
    :cond_5
    const/4 v0, 0x0

    .line 261
    goto :goto_3

    .line 262
    :goto_4
    iget-object v9, v4, LJ6/q;->f:LJ6/e;

    .line 263
    .line 264
    const/4 v14, 0x0

    .line 265
    invoke-virtual/range {v9 .. v14}, LJ6/e;->b(Ljava/lang/String;JLjava/lang/String;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 266
    .line 267
    .line 268
    goto :goto_2

    .line 269
    :cond_6
    invoke-virtual {v4}, LJ6/q;->e()V

    .line 270
    .line 271
    .line 272
    :goto_5
    return-void

    .line 273
    :pswitch_2
    check-cast v0, LJ4/R1;

    .line 274
    .line 275
    iget-object p0, v0, LJ4/n3;->l:LJ4/k;

    .line 276
    .line 277
    check-cast v2, LJ4/q2$e;

    .line 278
    .line 279
    const v3, 0xc352

    .line 280
    .line 281
    .line 282
    invoke-virtual {p0, v2, v3}, LJ4/k;->m(LJ4/q2$e;I)Z

    .line 283
    .line 284
    .line 285
    move-result p0

    .line 286
    if-nez p0, :cond_7

    .line 287
    .line 288
    goto :goto_6

    .line 289
    :cond_7
    iget-object p0, v0, LJ4/R1;->x:LJ4/b2;

    .line 290
    .line 291
    invoke-virtual {p0, v2}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    iget-object v3, p0, LJ4/b2;->H:LJ4/A1$b$b;

    .line 296
    .line 297
    iget-object v4, p0, LJ4/b2;->G:LJ4/A1$b;

    .line 298
    .line 299
    check-cast v1, Ljava/lang/String;

    .line 300
    .line 301
    invoke-interface {v3, v4, v0, v1}, LJ4/A1$b$b;->q(LJ4/A1$b;LJ4/q2$e;Ljava/lang/String;)LZf/o;

    .line 302
    .line 303
    .line 304
    move-result-object v0

    .line 305
    new-instance v3, LJ4/Z1;

    .line 306
    .line 307
    invoke-direct {v3, p0, v2, v1}, LJ4/Z1;-><init>(LJ4/b2;LJ4/q2$e;Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    new-instance v1, LJ4/U1;

    .line 311
    .line 312
    invoke-direct {v1, p0}, LJ4/U1;-><init>(LJ4/b2;)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v0, v3, v1}, LZf/o;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 316
    .line 317
    .line 318
    :goto_6
    return-void

    .line 319
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
