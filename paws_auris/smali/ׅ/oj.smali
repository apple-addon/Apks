.class public final Lׅ/oj;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic x:Ljava/lang/Object;

.field public final synthetic y:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, Lׅ/oj;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/oj;->y:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/oj;->A:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lׅ/oj;->X:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p4, p0, Lׅ/oj;->x:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    iget v0, p0, Lׅ/oj;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/oj;->X:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Ljava/lang/String;

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/oj;->A:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lׅ/yf0;

    .line 13
    .line 14
    iget-object v1, v1, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Landroid/os/Messenger;

    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-object v2, p0, Lׅ/oj;->y:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v2, Lׅ/yf0;

    .line 25
    .line 26
    iget-object v3, v2, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v3, Lׅ/er0;

    .line 29
    .line 30
    iget-object v3, v3, Lׅ/er0;->y:Lׅ/k9;

    .line 31
    .line 32
    invoke-virtual {v3, v1}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Lׅ/sq0;

    .line 37
    .line 38
    if-nez v1, :cond_0

    .line 39
    .line 40
    new-instance v1, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    const-string v2, "getMediaItem for callback that isn\'t registered id="

    .line 43
    .line 44
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const-string v1, "MBServiceCompat"

    .line 55
    .line 56
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_0
    iget-object v0, v2, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v0, Lׅ/er0;

    .line 63
    .line 64
    iget-object v2, p0, Lׅ/oj;->x:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v2, Landroid/support/v4/os/ResultReceiver;

    .line 67
    .line 68
    iput-object v1, v0, Lׅ/er0;->K:Lׅ/sq0;

    .line 69
    .line 70
    const/4 v1, 0x2

    .line 71
    and-int/2addr v1, v1

    .line 72
    const/4 v3, 0x0

    .line 73
    if-eqz v1, :cond_1

    .line 74
    .line 75
    const/4 v1, -0x1

    .line 76
    invoke-virtual {v2, v1, v3}, Landroid/support/v4/os/ResultReceiver;->К(ILandroid/os/Bundle;)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    new-instance v1, Landroid/os/Bundle;

    .line 81
    .line 82
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 83
    .line 84
    .line 85
    const-string v4, "media_item"

    .line 86
    .line 87
    invoke-virtual {v1, v4, v3}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 88
    .line 89
    .line 90
    const/4 v4, 0x0

    .line 91
    invoke-virtual {v2, v4, v1}, Landroid/support/v4/os/ResultReceiver;->К(ILandroid/os/Bundle;)V

    .line 92
    .line 93
    .line 94
    :goto_0
    iput-object v3, v0, Lׅ/er0;->K:Lׅ/sq0;

    .line 95
    .line 96
    :goto_1
    return-void

    .line 97
    :pswitch_0
    iget-object v0, p0, Lׅ/oj;->X:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v0, Ljava/lang/String;

    .line 100
    .line 101
    iget-object v1, p0, Lׅ/oj;->A:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v1, Lׅ/yf0;

    .line 104
    .line 105
    iget-object v1, v1, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast v1, Landroid/os/Messenger;

    .line 108
    .line 109
    invoke-virtual {v1}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    iget-object v2, p0, Lׅ/oj;->y:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v2, Lׅ/yf0;

    .line 116
    .line 117
    iget-object v3, v2, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v3, Lׅ/er0;

    .line 120
    .line 121
    iget-object v3, v3, Lׅ/er0;->y:Lׅ/k9;

    .line 122
    .line 123
    invoke-virtual {v3, v1}, Lׅ/lv1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    check-cast v1, Lׅ/sq0;

    .line 128
    .line 129
    const-string v3, "MBServiceCompat"

    .line 130
    .line 131
    if-nez v1, :cond_2

    .line 132
    .line 133
    new-instance v1, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    const-string v2, "removeSubscription for callback that isn\'t registered id="

    .line 136
    .line 137
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-static {v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 148
    .line 149
    .line 150
    goto :goto_5

    .line 151
    :cond_2
    iget-object v1, v1, Lׅ/sq0;->X:Ljava/util/HashMap;

    .line 152
    .line 153
    iget-object v2, v2, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v2, Lׅ/er0;

    .line 156
    .line 157
    iget-object v4, p0, Lׅ/oj;->x:Ljava/lang/Object;

    .line 158
    .line 159
    check-cast v4, Landroid/os/IBinder;

    .line 160
    .line 161
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 162
    .line 163
    .line 164
    const/4 v5, 0x0

    .line 165
    const/4 v6, 0x1

    .line 166
    const/4 v7, 0x0

    .line 167
    if-nez v4, :cond_4

    .line 168
    .line 169
    :try_start_0
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 173
    if-eqz v1, :cond_3

    .line 174
    .line 175
    const/4 v5, 0x1

    .line 176
    :cond_3
    :goto_2
    iput-object v7, v2, Lׅ/er0;->K:Lׅ/sq0;

    .line 177
    .line 178
    goto :goto_4

    .line 179
    :catchall_0
    move-exception v0

    .line 180
    goto :goto_6

    .line 181
    :cond_4
    :try_start_1
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v8

    .line 185
    check-cast v8, Ljava/util/List;

    .line 186
    .line 187
    if-eqz v8, :cond_3

    .line 188
    .line 189
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 190
    .line 191
    .line 192
    move-result-object v9

    .line 193
    :cond_5
    :goto_3
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 194
    .line 195
    .line 196
    move-result v10

    .line 197
    if-eqz v10, :cond_6

    .line 198
    .line 199
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v10

    .line 203
    check-cast v10, Lׅ/r31;

    .line 204
    .line 205
    iget-object v10, v10, Lׅ/r31;->В:Ljava/lang/Object;

    .line 206
    .line 207
    if-ne v4, v10, :cond_5

    .line 208
    .line 209
    invoke-interface {v9}, Ljava/util/Iterator;->remove()V

    .line 210
    .line 211
    .line 212
    const/4 v5, 0x1

    .line 213
    goto :goto_3

    .line 214
    :cond_6
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 215
    .line 216
    .line 217
    move-result v4

    .line 218
    if-nez v4, :cond_3

    .line 219
    .line 220
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 221
    .line 222
    .line 223
    goto :goto_2

    .line 224
    :goto_4
    if-nez v5, :cond_7

    .line 225
    .line 226
    new-instance v1, Ljava/lang/StringBuilder;

    .line 227
    .line 228
    const-string v2, "removeSubscription called for "

    .line 229
    .line 230
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    const-string v0, " which is not subscribed"

    .line 237
    .line 238
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    invoke-static {v3, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 246
    .line 247
    .line 248
    :cond_7
    :goto_5
    return-void

    .line 249
    :goto_6
    iput-object v7, v2, Lׅ/er0;->K:Lׅ/sq0;

    .line 250
    .line 251
    throw v0

    .line 252
    :pswitch_1
    iget-object v0, p0, Lׅ/oj;->y:Ljava/lang/Object;

    .line 253
    .line 254
    check-cast v0, Lׅ/c5;

    .line 255
    .line 256
    iget-object v0, v0, Lׅ/c5;->A:Ljava/lang/Object;

    .line 257
    .line 258
    check-cast v0, Lׅ/qj;

    .line 259
    .line 260
    iget-object v1, p0, Lׅ/oj;->X:Ljava/lang/Object;

    .line 261
    .line 262
    check-cast v1, Lׅ/tt0;

    .line 263
    .line 264
    iget-object v2, p0, Lׅ/oj;->A:Ljava/lang/Object;

    .line 265
    .line 266
    check-cast v2, Lׅ/pj;

    .line 267
    .line 268
    if-eqz v2, :cond_8

    .line 269
    .line 270
    const/4 v3, 0x1

    .line 271
    iput-boolean v3, v0, Lׅ/qj;->h:Z

    .line 272
    .line 273
    iget-object v2, v2, Lׅ/pj;->B:Lׅ/ot0;

    .line 274
    .line 275
    const/4 v3, 0x0

    .line 276
    invoke-virtual {v2, v3}, Lׅ/ot0;->А(Z)V

    .line 277
    .line 278
    .line 279
    iput-boolean v3, v0, Lׅ/qj;->h:Z

    .line 280
    .line 281
    :cond_8
    invoke-virtual {v1}, Lׅ/tt0;->isEnabled()Z

    .line 282
    .line 283
    .line 284
    move-result v0

    .line 285
    if-eqz v0, :cond_9

    .line 286
    .line 287
    invoke-virtual {v1}, Lׅ/tt0;->hasSubMenu()Z

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    if-eqz v0, :cond_9

    .line 292
    .line 293
    iget-object v0, p0, Lׅ/oj;->x:Ljava/lang/Object;

    .line 294
    .line 295
    check-cast v0, Lׅ/ot0;

    .line 296
    .line 297
    const/4 v2, 0x4

    .line 298
    const/4 v3, 0x0

    .line 299
    invoke-virtual {v0, v1, v3, v2}, Lׅ/ot0;->P(Landroid/view/MenuItem;Lׅ/gu0;I)Z

    .line 300
    .line 301
    .line 302
    :cond_9
    return-void

    .line 303
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
