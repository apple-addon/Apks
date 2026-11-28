.class public final synthetic LQg/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LQg/e;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LQg/e;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    iget v1, p0, LQg/e;->a:I

    .line 3
    .line 4
    packed-switch v1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    sget v0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0:I

    .line 8
    .line 9
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 10
    .line 11
    iget-object p0, p0, LQg/e;->b:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Loi/l;

    .line 14
    .line 15
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_0
    iget-object p0, p0, LQg/e;->b:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, Landroidx/lifecycle/N;

    .line 22
    .line 23
    iget v1, p0, Landroidx/lifecycle/N;->b:I

    .line 24
    .line 25
    iget-object v2, p0, Landroidx/lifecycle/N;->f:Landroidx/lifecycle/D;

    .line 26
    .line 27
    if-nez v1, :cond_0

    .line 28
    .line 29
    iput-boolean v0, p0, Landroidx/lifecycle/N;->c:Z

    .line 30
    .line 31
    sget-object v1, Landroidx/lifecycle/u$a;->ON_PAUSE:Landroidx/lifecycle/u$a;

    .line 32
    .line 33
    invoke-virtual {v2, v1}, Landroidx/lifecycle/D;->g(Landroidx/lifecycle/u$a;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget v1, p0, Landroidx/lifecycle/N;->a:I

    .line 37
    .line 38
    if-nez v1, :cond_1

    .line 39
    .line 40
    iget-boolean v1, p0, Landroidx/lifecycle/N;->c:Z

    .line 41
    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    sget-object v1, Landroidx/lifecycle/u$a;->ON_STOP:Landroidx/lifecycle/u$a;

    .line 45
    .line 46
    invoke-virtual {v2, v1}, Landroidx/lifecycle/D;->g(Landroidx/lifecycle/u$a;)V

    .line 47
    .line 48
    .line 49
    iput-boolean v0, p0, Landroidx/lifecycle/N;->d:Z

    .line 50
    .line 51
    :cond_1
    return-void

    .line 52
    :pswitch_1
    iget-object p0, p0, LQg/e;->b:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p0, LQg/f;

    .line 55
    .line 56
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    sget-object v1, LQg/f;->m:Ljava/lang/Object;

    .line 60
    .line 61
    monitor-enter v1

    .line 62
    :try_start_0
    iget-object v2, p0, LQg/f;->a:Lkg/f;

    .line 63
    .line 64
    invoke-virtual {v2}, Lkg/f;->a()V

    .line 65
    .line 66
    .line 67
    iget-object v2, v2, Lkg/f;->a:Landroid/content/Context;

    .line 68
    .line 69
    invoke-static {v2}, LQg/b;->c(Landroid/content/Context;)LQg/b;

    .line 70
    .line 71
    .line 72
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    :try_start_1
    iget-object v3, p0, LQg/f;->c:LSg/c;

    .line 74
    .line 75
    invoke-virtual {v3}, LSg/c;->c()LSg/a;

    .line 76
    .line 77
    .line 78
    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    .line 79
    if-eqz v2, :cond_2

    .line 80
    .line 81
    :try_start_2
    invoke-virtual {v2}, LQg/b;->d()V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :catchall_0
    move-exception p0

    .line 86
    goto/16 :goto_d

    .line 87
    .line 88
    :cond_2
    :goto_0
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 89
    :try_start_3
    invoke-virtual {v3}, LSg/a;->f()LSg/c$a;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    sget-object v4, LSg/c$a;->REGISTER_ERROR:LSg/c$a;

    .line 94
    .line 95
    const/4 v5, 0x0

    .line 96
    if-ne v2, v4, :cond_3

    .line 97
    .line 98
    move v2, v0

    .line 99
    goto :goto_1

    .line 100
    :cond_3
    move v2, v5

    .line 101
    :goto_1
    if-nez v2, :cond_6

    .line 102
    .line 103
    invoke-virtual {v3}, LSg/a;->f()LSg/c$a;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    sget-object v4, LSg/c$a;->UNREGISTERED:LSg/c$a;

    .line 108
    .line 109
    if-ne v2, v4, :cond_4

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_4
    move v0, v5

    .line 113
    :goto_2
    if-eqz v0, :cond_5

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_5
    iget-object v0, p0, LQg/f;->d:LQg/n;

    .line 117
    .line 118
    invoke-virtual {v0, v3}, LQg/n;->a(LSg/a;)Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-eqz v0, :cond_e

    .line 123
    .line 124
    invoke-virtual {p0, v3}, LQg/f;->b(LSg/a;)LSg/a;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    goto :goto_4

    .line 129
    :catch_0
    move-exception v0

    .line 130
    goto/16 :goto_b

    .line 131
    .line 132
    :cond_6
    :goto_3
    invoke-virtual {p0, v3}, LQg/f;->e(LSg/a;)LSg/a;

    .line 133
    .line 134
    .line 135
    move-result-object v0
    :try_end_3
    .catch LQg/h; {:try_start_3 .. :try_end_3} :catch_0

    .line 136
    :goto_4
    monitor-enter v1

    .line 137
    :try_start_4
    iget-object v2, p0, LQg/f;->a:Lkg/f;

    .line 138
    .line 139
    invoke-virtual {v2}, Lkg/f;->a()V

    .line 140
    .line 141
    .line 142
    iget-object v2, v2, Lkg/f;->a:Landroid/content/Context;

    .line 143
    .line 144
    invoke-static {v2}, LQg/b;->c(Landroid/content/Context;)LQg/b;

    .line 145
    .line 146
    .line 147
    move-result-object v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 148
    :try_start_5
    iget-object v4, p0, LQg/f;->c:LSg/c;

    .line 149
    .line 150
    invoke-virtual {v4, v0}, LSg/c;->b(LSg/a;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 151
    .line 152
    .line 153
    if-eqz v2, :cond_7

    .line 154
    .line 155
    :try_start_6
    invoke-virtual {v2}, LQg/b;->d()V

    .line 156
    .line 157
    .line 158
    goto :goto_5

    .line 159
    :catchall_1
    move-exception p0

    .line 160
    goto/16 :goto_a

    .line 161
    .line 162
    :cond_7
    :goto_5
    monitor-exit v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 163
    monitor-enter p0

    .line 164
    :try_start_7
    iget-object v1, p0, LQg/f;->k:Ljava/util/HashSet;

    .line 165
    .line 166
    invoke-virtual {v1}, Ljava/util/HashSet;->size()I

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    if-eqz v1, :cond_8

    .line 171
    .line 172
    iget-object v1, v3, LSg/a;->b:Ljava/lang/String;

    .line 173
    .line 174
    iget-object v2, v0, LSg/a;->b:Ljava/lang/String;

    .line 175
    .line 176
    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    if-nez v1, :cond_8

    .line 181
    .line 182
    iget-object v1, p0, LQg/f;->k:Ljava/util/HashSet;

    .line 183
    .line 184
    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    if-eqz v2, :cond_8

    .line 193
    .line 194
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    check-cast v2, LRg/a;

    .line 199
    .line 200
    invoke-interface {v2}, LRg/a;->a()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 201
    .line 202
    .line 203
    goto :goto_6

    .line 204
    :catchall_2
    move-exception v0

    .line 205
    goto :goto_9

    .line 206
    :cond_8
    monitor-exit p0

    .line 207
    invoke-virtual {v0}, LSg/a;->f()LSg/c$a;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    sget-object v2, LSg/c$a;->REGISTERED:LSg/c$a;

    .line 212
    .line 213
    if-ne v1, v2, :cond_9

    .line 214
    .line 215
    iget-object v1, v0, LSg/a;->b:Ljava/lang/String;

    .line 216
    .line 217
    monitor-enter p0

    .line 218
    :try_start_8
    iput-object v1, p0, LQg/f;->j:Ljava/lang/String;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 219
    .line 220
    monitor-exit p0

    .line 221
    goto :goto_7

    .line 222
    :catchall_3
    move-exception v0

    .line 223
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 224
    throw v0

    .line 225
    :cond_9
    :goto_7
    invoke-virtual {v0}, LSg/a;->f()LSg/c$a;

    .line 226
    .line 227
    .line 228
    move-result-object v1

    .line 229
    sget-object v2, LSg/c$a;->REGISTER_ERROR:LSg/c$a;

    .line 230
    .line 231
    if-ne v1, v2, :cond_a

    .line 232
    .line 233
    new-instance v0, LQg/h;

    .line 234
    .line 235
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 236
    .line 237
    .line 238
    invoke-virtual {p0, v0}, LQg/f;->f(Ljava/lang/Exception;)V

    .line 239
    .line 240
    .line 241
    goto :goto_c

    .line 242
    :cond_a
    sget-object v1, LSg/c$a;->NOT_GENERATED:LSg/c$a;

    .line 243
    .line 244
    iget-object v2, v0, LSg/a;->c:LSg/c$a;

    .line 245
    .line 246
    if-eq v2, v1, :cond_c

    .line 247
    .line 248
    sget-object v1, LSg/c$a;->ATTEMPT_MIGRATION:LSg/c$a;

    .line 249
    .line 250
    if-ne v2, v1, :cond_b

    .line 251
    .line 252
    goto :goto_8

    .line 253
    :cond_b
    invoke-virtual {p0, v0}, LQg/f;->g(LSg/a;)V

    .line 254
    .line 255
    .line 256
    goto :goto_c

    .line 257
    :cond_c
    :goto_8
    new-instance v0, Ljava/io/IOException;

    .line 258
    .line 259
    const-string v1, "Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."

    .line 260
    .line 261
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {p0, v0}, LQg/f;->f(Ljava/lang/Exception;)V

    .line 265
    .line 266
    .line 267
    goto :goto_c

    .line 268
    :goto_9
    :try_start_a
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 269
    throw v0

    .line 270
    :catchall_4
    move-exception p0

    .line 271
    if-eqz v2, :cond_d

    .line 272
    .line 273
    :try_start_b
    invoke-virtual {v2}, LQg/b;->d()V

    .line 274
    .line 275
    .line 276
    :cond_d
    throw p0

    .line 277
    :goto_a
    monitor-exit v1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 278
    throw p0

    .line 279
    :goto_b
    invoke-virtual {p0, v0}, LQg/f;->f(Ljava/lang/Exception;)V

    .line 280
    .line 281
    .line 282
    :cond_e
    :goto_c
    return-void

    .line 283
    :catchall_5
    move-exception p0

    .line 284
    if-eqz v2, :cond_f

    .line 285
    .line 286
    :try_start_c
    invoke-virtual {v2}, LQg/b;->d()V

    .line 287
    .line 288
    .line 289
    :cond_f
    throw p0

    .line 290
    :goto_d
    monitor-exit v1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 291
    throw p0

    .line 292
    nop

    .line 293
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
