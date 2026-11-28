.class public final synthetic LN5/W;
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
    iput p4, p0, LN5/W;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LN5/W;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LN5/W;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LN5/W;->d:Ljava/lang/Object;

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
    .locals 12

    .line 1
    iget v0, p0, LN5/W;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LN5/W;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroidx/work/impl/WorkDatabase;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->g()LU5/A;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, LN5/W;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Ljava/lang/String;

    .line 17
    .line 18
    invoke-interface {v0, v1}, LU5/A;->k(Ljava/lang/String;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Ljava/lang/String;

    .line 37
    .line 38
    iget-object v2, p0, LN5/W;->d:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v2, LN5/Z;

    .line 41
    .line 42
    invoke-static {v2, v1}, Landroidx/work/impl/utils/c;->a(LN5/Z;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    return-void

    .line 47
    :pswitch_0
    iget-object v0, p0, LN5/W;->b:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v0, LN5/X;

    .line 50
    .line 51
    iget-object v1, p0, LN5/W;->c:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v1, LN5/v;

    .line 54
    .line 55
    iget-object p0, p0, LN5/W;->d:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p0, Landroidx/work/WorkerParameters$a;

    .line 58
    .line 59
    iget-object v6, v0, LN5/X;->a:LN5/p;

    .line 60
    .line 61
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    iget-object v0, v1, LN5/v;->a:LU5/r;

    .line 65
    .line 66
    iget-object v10, v0, LU5/r;->a:Ljava/lang/String;

    .line 67
    .line 68
    new-instance v9, Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 71
    .line 72
    .line 73
    iget-object v2, v6, LN5/p;->e:Landroidx/work/impl/WorkDatabase;

    .line 74
    .line 75
    new-instance v3, LN5/m;

    .line 76
    .line 77
    invoke-direct {v3, v6, v9, v10}, LN5/m;-><init>(LN5/p;Ljava/util/ArrayList;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, v3}, Landroidx/room/w;->runInTransaction(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    move-object v8, v2

    .line 85
    check-cast v8, LU5/z;

    .line 86
    .line 87
    if-nez v8, :cond_1

    .line 88
    .line 89
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    invoke-virtual {v0}, LU5/r;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    .line 98
    .line 99
    iget-object p0, v6, LN5/p;->d:LV5/c;

    .line 100
    .line 101
    new-instance v1, LN5/o;

    .line 102
    .line 103
    invoke-direct {v1, v6, v0}, LN5/o;-><init>(LN5/p;LU5/r;)V

    .line 104
    .line 105
    .line 106
    iget-object p0, p0, LV5/c;->d:LV5/c$a;

    .line 107
    .line 108
    invoke-virtual {p0, v1}, LV5/c$a;->execute(Ljava/lang/Runnable;)V

    .line 109
    .line 110
    .line 111
    goto/16 :goto_3

    .line 112
    .line 113
    :cond_1
    iget-object v11, v6, LN5/p;->k:Ljava/lang/Object;

    .line 114
    .line 115
    monitor-enter v11

    .line 116
    :try_start_0
    iget-object v2, v6, LN5/p;->k:Ljava/lang/Object;

    .line 117
    .line 118
    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 119
    :try_start_1
    invoke-virtual {v6, v10}, LN5/p;->c(Ljava/lang/String;)LN5/j0;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    if-eqz v3, :cond_2

    .line 124
    .line 125
    const/4 v3, 0x1

    .line 126
    goto :goto_1

    .line 127
    :cond_2
    const/4 v3, 0x0

    .line 128
    :goto_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 129
    if-eqz v3, :cond_4

    .line 130
    .line 131
    :try_start_2
    iget-object p0, v6, LN5/p;->h:Ljava/util/HashMap;

    .line 132
    .line 133
    invoke-virtual {p0, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    check-cast p0, Ljava/util/Set;

    .line 138
    .line 139
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    check-cast v2, LN5/v;

    .line 148
    .line 149
    iget-object v2, v2, LN5/v;->a:LU5/r;

    .line 150
    .line 151
    iget v2, v2, LU5/r;->b:I

    .line 152
    .line 153
    iget v3, v0, LU5/r;->b:I

    .line 154
    .line 155
    if-ne v2, v3, :cond_3

    .line 156
    .line 157
    invoke-interface {p0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    invoke-virtual {v0}, LU5/r;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 168
    .line 169
    .line 170
    goto :goto_2

    .line 171
    :catchall_0
    move-exception v0

    .line 172
    move-object p0, v0

    .line 173
    goto/16 :goto_4

    .line 174
    .line 175
    :cond_3
    iget-object p0, v6, LN5/p;->d:LV5/c;

    .line 176
    .line 177
    new-instance v1, LN5/o;

    .line 178
    .line 179
    invoke-direct {v1, v6, v0}, LN5/o;-><init>(LN5/p;LU5/r;)V

    .line 180
    .line 181
    .line 182
    iget-object p0, p0, LV5/c;->d:LV5/c$a;

    .line 183
    .line 184
    invoke-virtual {p0, v1}, LV5/c$a;->execute(Ljava/lang/Runnable;)V

    .line 185
    .line 186
    .line 187
    :goto_2
    monitor-exit v11

    .line 188
    goto :goto_3

    .line 189
    :cond_4
    iget v2, v8, LU5/z;->t:I

    .line 190
    .line 191
    iget v3, v0, LU5/r;->b:I

    .line 192
    .line 193
    if-eq v2, v3, :cond_5

    .line 194
    .line 195
    iget-object p0, v6, LN5/p;->d:LV5/c;

    .line 196
    .line 197
    new-instance v1, LN5/o;

    .line 198
    .line 199
    invoke-direct {v1, v6, v0}, LN5/o;-><init>(LN5/p;LU5/r;)V

    .line 200
    .line 201
    .line 202
    iget-object p0, p0, LV5/c;->d:LV5/c$a;

    .line 203
    .line 204
    invoke-virtual {p0, v1}, LV5/c$a;->execute(Ljava/lang/Runnable;)V

    .line 205
    .line 206
    .line 207
    monitor-exit v11

    .line 208
    goto :goto_3

    .line 209
    :cond_5
    new-instance v2, LN5/j0$a;

    .line 210
    .line 211
    iget-object v3, v6, LN5/p;->b:Landroid/content/Context;

    .line 212
    .line 213
    iget-object v4, v6, LN5/p;->c:Landroidx/work/a;

    .line 214
    .line 215
    iget-object v5, v6, LN5/p;->d:LV5/c;

    .line 216
    .line 217
    iget-object v7, v6, LN5/p;->e:Landroidx/work/impl/WorkDatabase;

    .line 218
    .line 219
    invoke-direct/range {v2 .. v9}, LN5/j0$a;-><init>(Landroid/content/Context;Landroidx/work/a;LV5/c;LT5/a;Landroidx/work/impl/WorkDatabase;LU5/z;Ljava/util/ArrayList;)V

    .line 220
    .line 221
    .line 222
    if-eqz p0, :cond_6

    .line 223
    .line 224
    iput-object p0, v2, LN5/j0$a;->h:Landroidx/work/WorkerParameters$a;

    .line 225
    .line 226
    :cond_6
    new-instance p0, LN5/j0;

    .line 227
    .line 228
    invoke-direct {p0, v2}, LN5/j0;-><init>(LN5/j0$a;)V

    .line 229
    .line 230
    .line 231
    iget-object v2, p0, LN5/j0;->e:LV5/c;

    .line 232
    .line 233
    iget-object v2, v2, LV5/c;->b:LNj/C;

    .line 234
    .line 235
    invoke-static {}, LNj/u0;->c()LNj/t0;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    invoke-virtual {v2, v3}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    new-instance v3, LN5/l0;

    .line 244
    .line 245
    const/4 v4, 0x0

    .line 246
    invoke-direct {v3, p0, v4}, LN5/l0;-><init>(LN5/j0;Lkotlin/coroutines/Continuation;)V

    .line 247
    .line 248
    .line 249
    invoke-static {v2, v3}, LM5/q;->b(Lei/e;Loi/p;)LT1/c$d;

    .line 250
    .line 251
    .line 252
    move-result-object v2

    .line 253
    new-instance v3, LN5/n;

    .line 254
    .line 255
    invoke-direct {v3, v6, v2, p0}, LN5/n;-><init>(LN5/p;LT1/c$d;LN5/j0;)V

    .line 256
    .line 257
    .line 258
    iget-object v4, v6, LN5/p;->d:LV5/c;

    .line 259
    .line 260
    iget-object v4, v4, LV5/c;->d:LV5/c$a;

    .line 261
    .line 262
    iget-object v2, v2, LT1/c$d;->b:LT1/c$d$a;

    .line 263
    .line 264
    invoke-virtual {v2, v3, v4}, LT1/b;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 265
    .line 266
    .line 267
    iget-object v2, v6, LN5/p;->g:Ljava/util/HashMap;

    .line 268
    .line 269
    invoke-virtual {v2, v10, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    new-instance p0, Ljava/util/HashSet;

    .line 273
    .line 274
    invoke-direct {p0}, Ljava/util/HashSet;-><init>()V

    .line 275
    .line 276
    .line 277
    invoke-virtual {p0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    iget-object v1, v6, LN5/p;->h:Ljava/util/HashMap;

    .line 281
    .line 282
    invoke-virtual {v1, v10, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    monitor-exit v11
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 286
    invoke-static {}, LM5/r;->a()LM5/r;

    .line 287
    .line 288
    .line 289
    move-result-object p0

    .line 290
    invoke-virtual {v0}, LU5/r;->toString()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 294
    .line 295
    .line 296
    :goto_3
    return-void

    .line 297
    :catchall_1
    move-exception v0

    .line 298
    move-object p0, v0

    .line 299
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 300
    :try_start_4
    throw p0

    .line 301
    :goto_4
    monitor-exit v11
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 302
    throw p0

    .line 303
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
