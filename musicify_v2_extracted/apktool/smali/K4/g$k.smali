.class public final LK4/g$k;
.super Landroid/os/Handler;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK4/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "k"
.end annotation


# instance fields
.field public a:LK4/g;


# virtual methods
.method public final a(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p0, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final handleMessage(Landroid/os/Message;)V
    .locals 12

    .line 1
    iget-object v0, p0, LK4/g$k;->a:LK4/g;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget v1, p1, Landroid/os/Message;->what:I

    .line 10
    .line 11
    const-string v2, "data_callback_token"

    .line 12
    .line 13
    const-string v3, "data_media_item_id"

    .line 14
    .line 15
    const-string v4, "data_result_receiver"

    .line 16
    .line 17
    iget-object v6, v0, LK4/g;->b:LK4/g$i;

    .line 18
    .line 19
    packed-switch v1, :pswitch_data_0

    .line 20
    .line 21
    .line 22
    new-instance p0, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    const-string v0, "Unhandled message: "

    .line 25
    .line 26
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v0, "\n  Service version: 2\n  Client version: "

    .line 33
    .line 34
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    iget p1, p1, Landroid/os/Message;->arg1:I

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :pswitch_0
    const-string v0, "data_custom_action_extras"

    .line 51
    .line 52
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-static {v0}, LC3/d0;->n(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 57
    .line 58
    .line 59
    move-result-object v9

    .line 60
    const-string v0, "data_custom_action"

    .line 61
    .line 62
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v8

    .line 66
    invoke-virtual {p0, v4}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    move-object v10, p0

    .line 71
    check-cast v10, Ld/b;

    .line 72
    .line 73
    new-instance v7, LK4/g$j;

    .line 74
    .line 75
    iget-object p0, p1, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 76
    .line 77
    invoke-direct {v7, p0}, LK4/g$j;-><init>(Landroid/os/Messenger;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    if-nez p0, :cond_3

    .line 88
    .line 89
    if-nez v10, :cond_0

    .line 90
    .line 91
    goto/16 :goto_0

    .line 92
    .line 93
    :cond_0
    iget-object p0, v6, LK4/g$i;->a:LK4/g;

    .line 94
    .line 95
    iget-object p0, p0, LK4/g;->g:LK4/g$k;

    .line 96
    .line 97
    new-instance v5, LK4/v;

    .line 98
    .line 99
    invoke-direct/range {v5 .. v10}, LK4/v;-><init>(LK4/g$i;LK4/g$j;Ljava/lang/String;Landroid/os/Bundle;Ld/b;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0, v5}, LK4/g$k;->a(Ljava/lang/Runnable;)V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :pswitch_1
    const-string v0, "data_search_extras"

    .line 107
    .line 108
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-static {v0}, LC3/d0;->n(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 113
    .line 114
    .line 115
    move-result-object v9

    .line 116
    const-string v0, "data_search_query"

    .line 117
    .line 118
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v8

    .line 122
    invoke-virtual {p0, v4}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    move-object v10, p0

    .line 127
    check-cast v10, Ld/b;

    .line 128
    .line 129
    new-instance v7, LK4/g$j;

    .line 130
    .line 131
    iget-object p0, p1, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 132
    .line 133
    invoke-direct {v7, p0}, LK4/g$j;-><init>(Landroid/os/Messenger;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    .line 138
    .line 139
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 140
    .line 141
    .line 142
    move-result p0

    .line 143
    if-nez p0, :cond_3

    .line 144
    .line 145
    if-nez v10, :cond_1

    .line 146
    .line 147
    goto/16 :goto_0

    .line 148
    .line 149
    :cond_1
    iget-object p0, v6, LK4/g$i;->a:LK4/g;

    .line 150
    .line 151
    iget-object p0, p0, LK4/g;->g:LK4/g$k;

    .line 152
    .line 153
    new-instance v5, LK4/u;

    .line 154
    .line 155
    invoke-direct/range {v5 .. v10}, LK4/u;-><init>(LK4/g$i;LK4/g$j;Ljava/lang/String;Landroid/os/Bundle;Ld/b;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p0, v5}, LK4/g$k;->a(Ljava/lang/Runnable;)V

    .line 159
    .line 160
    .line 161
    return-void

    .line 162
    :pswitch_2
    new-instance p0, LK4/g$j;

    .line 163
    .line 164
    iget-object p1, p1, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 165
    .line 166
    invoke-direct {p0, p1}, LK4/g$j;-><init>(Landroid/os/Messenger;)V

    .line 167
    .line 168
    .line 169
    iget-object p1, v6, LK4/g$i;->a:LK4/g;

    .line 170
    .line 171
    iget-object p1, p1, LK4/g;->g:LK4/g$k;

    .line 172
    .line 173
    new-instance v0, LK4/t;

    .line 174
    .line 175
    invoke-direct {v0, v6, p0}, LK4/t;-><init>(LK4/g$i;LK4/g$j;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p1, v0}, LK4/g$k;->a(Ljava/lang/Runnable;)V

    .line 179
    .line 180
    .line 181
    return-void

    .line 182
    :pswitch_3
    const-string v0, "data_root_hints"

    .line 183
    .line 184
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    invoke-static {v0}, LC3/d0;->n(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 189
    .line 190
    .line 191
    move-result-object v11

    .line 192
    new-instance v7, LK4/g$j;

    .line 193
    .line 194
    iget-object p1, p1, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 195
    .line 196
    invoke-direct {v7, p1}, LK4/g$j;-><init>(Landroid/os/Messenger;)V

    .line 197
    .line 198
    .line 199
    const-string p1, "data_package_name"

    .line 200
    .line 201
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v9

    .line 205
    const-string p1, "data_calling_pid"

    .line 206
    .line 207
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 208
    .line 209
    .line 210
    move-result v10

    .line 211
    const-string p1, "data_calling_uid"

    .line 212
    .line 213
    invoke-virtual {p0, p1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 214
    .line 215
    .line 216
    move-result v8

    .line 217
    iget-object p0, v6, LK4/g$i;->a:LK4/g;

    .line 218
    .line 219
    iget-object p0, p0, LK4/g;->g:LK4/g$k;

    .line 220
    .line 221
    new-instance v5, LK4/s;

    .line 222
    .line 223
    invoke-direct/range {v5 .. v11}, LK4/s;-><init>(LK4/g$i;LK4/g$j;ILjava/lang/String;ILandroid/os/Bundle;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {p0, v5}, LK4/g$k;->a(Ljava/lang/Runnable;)V

    .line 227
    .line 228
    .line 229
    return-void

    .line 230
    :pswitch_4
    invoke-virtual {p0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-virtual {p0, v4}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    check-cast p0, Ld/b;

    .line 239
    .line 240
    new-instance v1, LK4/g$j;

    .line 241
    .line 242
    iget-object p1, p1, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 243
    .line 244
    invoke-direct {v1, p1}, LK4/g$j;-><init>(Landroid/os/Messenger;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 248
    .line 249
    .line 250
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 251
    .line 252
    .line 253
    move-result p1

    .line 254
    if-nez p1, :cond_3

    .line 255
    .line 256
    if-nez p0, :cond_2

    .line 257
    .line 258
    goto :goto_0

    .line 259
    :cond_2
    iget-object p1, v6, LK4/g$i;->a:LK4/g;

    .line 260
    .line 261
    iget-object p1, p1, LK4/g;->g:LK4/g$k;

    .line 262
    .line 263
    new-instance v2, LK4/r;

    .line 264
    .line 265
    invoke-direct {v2, v6, v1, v0, p0}, LK4/r;-><init>(LK4/g$i;LK4/g$j;Ljava/lang/String;Ld/b;)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {p1, v2}, LK4/g$k;->a(Ljava/lang/Runnable;)V

    .line 269
    .line 270
    .line 271
    :cond_3
    :goto_0
    return-void

    .line 272
    :pswitch_5
    invoke-virtual {p0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    invoke-virtual {p0, v2}, Landroid/os/Bundle;->getBinder(Ljava/lang/String;)Landroid/os/IBinder;

    .line 277
    .line 278
    .line 279
    move-result-object p0

    .line 280
    new-instance v1, LK4/g$j;

    .line 281
    .line 282
    iget-object p1, p1, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 283
    .line 284
    invoke-direct {v1, p1}, LK4/g$j;-><init>(Landroid/os/Messenger;)V

    .line 285
    .line 286
    .line 287
    iget-object p1, v6, LK4/g$i;->a:LK4/g;

    .line 288
    .line 289
    iget-object p1, p1, LK4/g;->g:LK4/g$k;

    .line 290
    .line 291
    new-instance v2, LK4/q;

    .line 292
    .line 293
    invoke-direct {v2, v6, v1, v0, p0}, LK4/q;-><init>(LK4/g$i;LK4/g$j;Ljava/lang/String;Landroid/os/IBinder;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {p1, v2}, LK4/g$k;->a(Ljava/lang/Runnable;)V

    .line 297
    .line 298
    .line 299
    return-void

    .line 300
    :pswitch_6
    const-string v0, "data_options"

    .line 301
    .line 302
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    invoke-static {v0}, LC3/d0;->n(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 307
    .line 308
    .line 309
    move-result-object v10

    .line 310
    invoke-virtual {p0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v8

    .line 314
    invoke-virtual {p0, v2}, Landroid/os/Bundle;->getBinder(Ljava/lang/String;)Landroid/os/IBinder;

    .line 315
    .line 316
    .line 317
    move-result-object v9

    .line 318
    new-instance v7, LK4/g$j;

    .line 319
    .line 320
    iget-object p0, p1, Landroid/os/Message;->replyTo:Landroid/os/Messenger;

    .line 321
    .line 322
    invoke-direct {v7, p0}, LK4/g$j;-><init>(Landroid/os/Messenger;)V

    .line 323
    .line 324
    .line 325
    iget-object p0, v6, LK4/g$i;->a:LK4/g;

    .line 326
    .line 327
    iget-object p0, p0, LK4/g;->g:LK4/g$k;

    .line 328
    .line 329
    new-instance v5, LK4/p;

    .line 330
    .line 331
    invoke-direct/range {v5 .. v10}, LK4/p;-><init>(LK4/g$i;LK4/g$j;Ljava/lang/String;Landroid/os/IBinder;Landroid/os/Bundle;)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {p0, v5}, LK4/g$k;->a(Ljava/lang/Runnable;)V

    .line 335
    .line 336
    .line 337
    return-void

    .line 338
    :cond_4
    const/4 p1, 0x0

    .line 339
    invoke-virtual {p0, p1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 340
    .line 341
    .line 342
    return-void

    .line 343
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final sendMessageAtTime(Landroid/os/Message;J)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, LK4/d;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    .line 15
    .line 16
    .line 17
    const-string v1, "data_calling_uid"

    .line 18
    .line 19
    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Landroid/os/Binder;->getCallingPid()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const-string v2, "data_calling_pid"

    .line 31
    .line 32
    if-lez v1, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_1

    .line 43
    .line 44
    const/4 v1, -0x1

    .line 45
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 46
    .line 47
    .line 48
    :cond_1
    :goto_0
    invoke-super {p0, p1, p2, p3}, Landroid/os/Handler;->sendMessageAtTime(Landroid/os/Message;J)Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    return p0
.end method
