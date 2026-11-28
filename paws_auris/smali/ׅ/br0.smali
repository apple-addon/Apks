.class public final Lׅ/br0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/yf0;

.field public final synthetic B:I

.field public final synthetic H:Lׅ/yf0;

.field public final synthetic K:Landroid/os/Bundle;

.field public final synthetic X:I

.field public final synthetic x:Ljava/lang/String;

.field public final synthetic y:I


# direct methods
.method public constructor <init>(Lׅ/yf0;Lׅ/yf0;ILjava/lang/String;ILandroid/os/Bundle;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lׅ/br0;->B:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/br0;->H:Lׅ/yf0;

    iput-object p2, p0, Lׅ/br0;->A:Lׅ/yf0;

    iput p3, p0, Lׅ/br0;->X:I

    iput-object p4, p0, Lׅ/br0;->x:Ljava/lang/String;

    iput p5, p0, Lׅ/br0;->y:I

    iput-object p6, p0, Lׅ/br0;->K:Landroid/os/Bundle;

    return-void
.end method

.method public constructor <init>(Lׅ/yf0;Lׅ/yf0;Ljava/lang/String;IILandroid/os/Bundle;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lׅ/br0;->B:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/br0;->H:Lׅ/yf0;

    iput-object p2, p0, Lׅ/br0;->A:Lׅ/yf0;

    iput-object p3, p0, Lׅ/br0;->x:Ljava/lang/String;

    iput p4, p0, Lׅ/br0;->X:I

    iput p5, p0, Lׅ/br0;->y:I

    iput-object p6, p0, Lׅ/br0;->K:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 13

    .line 1
    iget v0, p0, Lׅ/br0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/br0;->A:Lׅ/yf0;

    .line 7
    .line 8
    iget-object v0, v0, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Landroid/os/Messenger;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lׅ/br0;->H:Lׅ/yf0;

    .line 17
    .line 18
    iget-object v2, v1, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v2, Lׅ/er0;

    .line 21
    .line 22
    iget-object v2, v2, Lׅ/er0;->y:Lׅ/k9;

    .line 23
    .line 24
    invoke-virtual {v2, v0}, Lׅ/lv1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    iget-object v2, v1, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v2, Lׅ/er0;

    .line 30
    .line 31
    iget-object v2, v2, Lׅ/er0;->x:Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    const/4 v4, 0x0

    .line 42
    if-eqz v3, :cond_3

    .line 43
    .line 44
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Lׅ/sq0;

    .line 49
    .line 50
    iget v5, v3, Lׅ/sq0;->А:I

    .line 51
    .line 52
    iget v6, p0, Lׅ/br0;->X:I

    .line 53
    .line 54
    if-ne v5, v6, :cond_0

    .line 55
    .line 56
    iget-object v5, p0, Lׅ/br0;->x:Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    if-nez v5, :cond_1

    .line 63
    .line 64
    iget v5, p0, Lׅ/br0;->y:I

    .line 65
    .line 66
    if-gtz v5, :cond_2

    .line 67
    .line 68
    :cond_1
    new-instance v6, Lׅ/sq0;

    .line 69
    .line 70
    iget-object v4, v1, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 71
    .line 72
    move-object v7, v4

    .line 73
    check-cast v7, Lׅ/er0;

    .line 74
    .line 75
    iget-object v8, v3, Lׅ/sq0;->В:Ljava/lang/String;

    .line 76
    .line 77
    iget v9, v3, Lׅ/sq0;->B:I

    .line 78
    .line 79
    iget v10, v3, Lׅ/sq0;->А:I

    .line 80
    .line 81
    iget-object v11, p0, Lׅ/br0;->K:Landroid/os/Bundle;

    .line 82
    .line 83
    iget-object v12, p0, Lׅ/br0;->A:Lׅ/yf0;

    .line 84
    .line 85
    invoke-direct/range {v6 .. v12}, Lׅ/sq0;-><init>(Lׅ/er0;Ljava/lang/String;IILandroid/os/Bundle;Lׅ/yf0;)V

    .line 86
    .line 87
    .line 88
    move-object v4, v6

    .line 89
    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->remove()V

    .line 90
    .line 91
    .line 92
    :cond_3
    if-nez v4, :cond_4

    .line 93
    .line 94
    new-instance v5, Lׅ/sq0;

    .line 95
    .line 96
    iget-object v2, v1, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 97
    .line 98
    move-object v6, v2

    .line 99
    check-cast v6, Lׅ/er0;

    .line 100
    .line 101
    iget-object v10, p0, Lׅ/br0;->K:Landroid/os/Bundle;

    .line 102
    .line 103
    iget-object v11, p0, Lׅ/br0;->A:Lׅ/yf0;

    .line 104
    .line 105
    iget-object v7, p0, Lׅ/br0;->x:Ljava/lang/String;

    .line 106
    .line 107
    iget v8, p0, Lׅ/br0;->y:I

    .line 108
    .line 109
    iget v9, p0, Lׅ/br0;->X:I

    .line 110
    .line 111
    invoke-direct/range {v5 .. v11}, Lׅ/sq0;-><init>(Lׅ/er0;Ljava/lang/String;IILandroid/os/Bundle;Lׅ/yf0;)V

    .line 112
    .line 113
    .line 114
    move-object v4, v5

    .line 115
    :cond_4
    iget-object v1, v1, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v1, Lׅ/er0;

    .line 118
    .line 119
    iget-object v1, v1, Lׅ/er0;->y:Lׅ/k9;

    .line 120
    .line 121
    invoke-virtual {v1, v0, v4}, Lׅ/lv1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    const/4 v1, 0x0

    .line 125
    :try_start_0
    invoke-interface {v0, v4, v1}, Landroid/os/IBinder;->linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 126
    .line 127
    .line 128
    goto :goto_0

    .line 129
    :catch_0
    const-string v0, "MBServiceCompat"

    .line 130
    .line 131
    const-string v1, "IBinder is already dead."

    .line 132
    .line 133
    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 134
    .line 135
    .line 136
    :goto_0
    return-void

    .line 137
    :pswitch_0
    iget-object v8, p0, Lׅ/br0;->A:Lׅ/yf0;

    .line 138
    .line 139
    iget-object v0, v8, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 140
    .line 141
    check-cast v0, Landroid/os/Messenger;

    .line 142
    .line 143
    invoke-virtual {v0}, Landroid/os/Messenger;->getBinder()Landroid/os/IBinder;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    iget-object v1, p0, Lׅ/br0;->H:Lׅ/yf0;

    .line 148
    .line 149
    iget-object v2, v1, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 150
    .line 151
    check-cast v2, Lׅ/er0;

    .line 152
    .line 153
    iget-object v2, v2, Lׅ/er0;->y:Lׅ/k9;

    .line 154
    .line 155
    invoke-virtual {v2, v0}, Lׅ/lv1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    new-instance v2, Lׅ/sq0;

    .line 159
    .line 160
    iget-object v1, v1, Lׅ/yf0;->A:Ljava/lang/Object;

    .line 161
    .line 162
    move-object v3, v1

    .line 163
    check-cast v3, Lׅ/er0;

    .line 164
    .line 165
    iget v6, p0, Lׅ/br0;->y:I

    .line 166
    .line 167
    iget-object v7, p0, Lׅ/br0;->K:Landroid/os/Bundle;

    .line 168
    .line 169
    iget-object v4, p0, Lׅ/br0;->x:Ljava/lang/String;

    .line 170
    .line 171
    iget v5, p0, Lׅ/br0;->X:I

    .line 172
    .line 173
    invoke-direct/range {v2 .. v8}, Lׅ/sq0;-><init>(Lׅ/er0;Ljava/lang/String;IILandroid/os/Bundle;Lׅ/yf0;)V

    .line 174
    .line 175
    .line 176
    iput-object v2, v3, Lׅ/er0;->K:Lׅ/sq0;

    .line 177
    .line 178
    iget-object v1, p0, Lׅ/br0;->K:Landroid/os/Bundle;

    .line 179
    .line 180
    invoke-virtual {v3, v4, v1}, Lׅ/er0;->B(Ljava/lang/String;Landroid/os/Bundle;)Lׅ/i7;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    iput-object v1, v2, Lׅ/sq0;->x:Lׅ/i7;

    .line 185
    .line 186
    const/4 v5, 0x0

    .line 187
    iput-object v5, v3, Lׅ/er0;->K:Lׅ/sq0;

    .line 188
    .line 189
    const/4 v6, 0x2

    .line 190
    const-string v7, "MBServiceCompat"

    .line 191
    .line 192
    if-nez v1, :cond_5

    .line 193
    .line 194
    const-string v0, "No root for client "

    .line 195
    .line 196
    const-string v1, " from service "

    .line 197
    .line 198
    invoke-static {v0, v4, v1}, Lׅ/fw1;->O(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    const-class v1, Lׅ/br0;

    .line 203
    .line 204
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    invoke-static {v7, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 216
    .line 217
    .line 218
    :try_start_1
    invoke-virtual {v8, v6, v5}, Lׅ/yf0;->O(ILandroid/os/Bundle;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 219
    .line 220
    .line 221
    goto :goto_1

    .line 222
    :catch_1
    const-string v0, "Calling onConnectFailed() failed. Ignoring. pkg="

    .line 223
    .line 224
    invoke-virtual {v0, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    invoke-static {v7, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 229
    .line 230
    .line 231
    goto :goto_1

    .line 232
    :cond_5
    :try_start_2
    iget-object v1, v3, Lׅ/er0;->y:Lׅ/k9;

    .line 233
    .line 234
    invoke-virtual {v1, v0, v2}, Lׅ/lv1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    const/4 v1, 0x0

    .line 238
    invoke-interface {v0, v2, v1}, Landroid/os/IBinder;->linkToDeath(Landroid/os/IBinder$DeathRecipient;I)V

    .line 239
    .line 240
    .line 241
    iget-object v1, v3, Lׅ/er0;->Р:Landroid/support/v4/media/session/MediaSessionCompat$Token;

    .line 242
    .line 243
    if-eqz v1, :cond_7

    .line 244
    .line 245
    iget-object v2, v2, Lׅ/sq0;->x:Lׅ/i7;

    .line 246
    .line 247
    iget-object v5, v2, Lׅ/i7;->A:Ljava/lang/Object;

    .line 248
    .line 249
    check-cast v5, Ljava/lang/String;

    .line 250
    .line 251
    iget-object v2, v2, Lׅ/i7;->X:Ljava/lang/Object;

    .line 252
    .line 253
    check-cast v2, Landroid/os/Bundle;

    .line 254
    .line 255
    if-nez v2, :cond_6

    .line 256
    .line 257
    new-instance v2, Landroid/os/Bundle;

    .line 258
    .line 259
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 260
    .line 261
    .line 262
    :cond_6
    const-string v9, "extra_service_version"

    .line 263
    .line 264
    invoke-virtual {v2, v9, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 265
    .line 266
    .line 267
    new-instance v6, Landroid/os/Bundle;

    .line 268
    .line 269
    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 270
    .line 271
    .line 272
    const-string v9, "data_media_item_id"

    .line 273
    .line 274
    invoke-virtual {v6, v9, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 275
    .line 276
    .line 277
    const-string v5, "data_media_session_token"

    .line 278
    .line 279
    invoke-virtual {v6, v5, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 280
    .line 281
    .line 282
    const-string v1, "data_root_hints"

    .line 283
    .line 284
    invoke-virtual {v6, v1, v2}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 285
    .line 286
    .line 287
    const/4 v1, 0x1

    .line 288
    invoke-virtual {v8, v1, v6}, Lׅ/yf0;->O(ILandroid/os/Bundle;)V
    :try_end_2
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2

    .line 289
    .line 290
    .line 291
    goto :goto_1

    .line 292
    :catch_2
    const-string v1, "Calling onConnect() failed. Dropping client. pkg="

    .line 293
    .line 294
    invoke-virtual {v1, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v1

    .line 298
    invoke-static {v7, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 299
    .line 300
    .line 301
    iget-object v1, v3, Lׅ/er0;->y:Lׅ/k9;

    .line 302
    .line 303
    invoke-virtual {v1, v0}, Lׅ/lv1;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    :cond_7
    :goto_1
    return-void

    .line 307
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
