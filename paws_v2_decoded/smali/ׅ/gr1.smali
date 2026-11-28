.class public final synthetic Lׅ/gr1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;

.field public final synthetic x:Ljava/lang/Object;

.field public final synthetic y:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/gr1;->B:I

    iput-object p3, p0, Lׅ/gr1;->X:Ljava/lang/Object;

    iput p1, p0, Lׅ/gr1;->A:I

    iput-object p4, p0, Lׅ/gr1;->x:Ljava/lang/Object;

    iput-object p5, p0, Lׅ/gr1;->y:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lׅ/e52;Lׅ/ob;ILjava/lang/Runnable;)V
    .locals 1

    .line 2
    const/4 v0, 0x2

    iput v0, p0, Lׅ/gr1;->B:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/gr1;->X:Ljava/lang/Object;

    iput-object p2, p0, Lׅ/gr1;->x:Ljava/lang/Object;

    iput p3, p0, Lׅ/gr1;->A:I

    iput-object p4, p0, Lׅ/gr1;->y:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 15

    .line 1
    iget v0, p0, Lׅ/gr1;->B:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    iget-object v4, p0, Lׅ/gr1;->y:Ljava/lang/Object;

    .line 7
    .line 8
    iget v5, p0, Lׅ/gr1;->A:I

    .line 9
    .line 10
    iget-object v6, p0, Lׅ/gr1;->x:Ljava/lang/Object;

    .line 11
    .line 12
    iget-object v7, p0, Lׅ/gr1;->X:Ljava/lang/Object;

    .line 13
    .line 14
    packed-switch v0, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    check-cast v7, Lׅ/e52;

    .line 18
    .line 19
    check-cast v6, Lׅ/ob;

    .line 20
    .line 21
    check-cast v4, Ljava/lang/Runnable;

    .line 22
    .line 23
    iget-object v0, v7, Lׅ/e52;->Х:Lׅ/xy1;

    .line 24
    .line 25
    :try_start_0
    iget-object v1, v7, Lׅ/e52;->А:Lׅ/r00;

    .line 26
    .line 27
    new-instance v8, Lׅ/X;

    .line 28
    .line 29
    const/16 v9, 0x12

    .line 30
    .line 31
    invoke-direct {v8, v9, v1}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    move-object v1, v0

    .line 35
    check-cast v1, Lׅ/nk1;

    .line 36
    .line 37
    invoke-virtual {v1, v8}, Lׅ/nk1;->Х(Lׅ/wy1;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    iget-object v1, v7, Lׅ/e52;->В:Landroid/content/Context;

    .line 41
    .line 42
    const-string v8, "connectivity"

    .line 43
    .line 44
    invoke-virtual {v1, v8}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Landroid/net/ConnectivityManager;

    .line 49
    .line 50
    invoke-virtual {v1}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    if-eqz v1, :cond_0

    .line 55
    .line 56
    invoke-virtual {v1}, Landroid/net/NetworkInfo;->isConnected()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_0

    .line 61
    .line 62
    invoke-virtual {v7, v6, v5}, Lׅ/e52;->В(Lׅ/ob;I)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    goto :goto_2

    .line 68
    :cond_0
    new-instance v1, Lׅ/b52;

    .line 69
    .line 70
    invoke-direct {v1, v7, v6, v5}, Lׅ/b52;-><init>(Lׅ/e52;Lׅ/ob;I)V

    .line 71
    .line 72
    .line 73
    check-cast v0, Lׅ/nk1;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Lׅ/nk1;->Х(Lׅ/wy1;)Ljava/lang/Object;
    :try_end_0
    .catch Lׅ/vy1; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    .line 77
    .line 78
    :goto_0
    invoke-interface {v4}, Ljava/lang/Runnable;->run()V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :catch_0
    :try_start_1
    iget-object v0, v7, Lׅ/e52;->A:Lׅ/ls0;

    .line 83
    .line 84
    add-int/2addr v5, v2

    .line 85
    invoke-virtual {v0, v6, v5, v3}, Lׅ/ls0;->M(Lׅ/ob;IZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :goto_1
    return-void

    .line 90
    :goto_2
    invoke-interface {v4}, Ljava/lang/Runnable;->run()V

    .line 91
    .line 92
    .line 93
    throw v0

    .line 94
    :pswitch_0
    check-cast v7, Lׅ/jn0;

    .line 95
    .line 96
    check-cast v6, Landroid/content/Context;

    .line 97
    .line 98
    check-cast v4, Lׅ/s52;

    .line 99
    .line 100
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    const v2, 0x186a0

    .line 105
    .line 106
    .line 107
    div-int/2addr v0, v2

    .line 108
    new-instance v2, Ljava/util/ArrayList;

    .line 109
    .line 110
    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 111
    .line 112
    .line 113
    :try_start_2
    invoke-static {v6, v4, v0, v2}, Lׅ/jn0;->B(Landroid/content/Context;Lׅ/s52;ILjava/util/ArrayList;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 114
    .line 115
    .line 116
    goto :goto_3

    .line 117
    :catchall_1
    move-exception v0

    .line 118
    new-instance v1, Ljava/lang/StringBuilder;

    .line 119
    .line 120
    const-string v3, "runAttempt FAIL id="

    .line 121
    .line 122
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    const-string v3, "ShizukuGrant"

    .line 133
    .line 134
    invoke-static {v3, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    :goto_3
    invoke-static {v6}, Lׅ/jn0;->А(Landroid/content/Context;)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    iget-object v1, v7, Lׅ/jn0;->B:Landroid/os/Handler;

    .line 149
    .line 150
    new-instance v3, Lׅ/li;

    .line 151
    .line 152
    invoke-direct {v3, v7, v5, v0, v2}, Lׅ/li;-><init>(Lׅ/jn0;IZLjava/util/ArrayList;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v1, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 156
    .line 157
    .line 158
    return-void

    .line 159
    :pswitch_1
    check-cast v7, Lׅ/lr1;

    .line 160
    .line 161
    check-cast v6, Lcom/maxmpz/audioplayer/preference/ProgressPreference;

    .line 162
    .line 163
    check-cast v4, Lcom/maxmpz/audioplayer/preference/ProgressPreference;

    .line 164
    .line 165
    iget-boolean v0, v7, Lׅ/yq1;->с:Z

    .line 166
    .line 167
    if-eqz v0, :cond_1

    .line 168
    .line 169
    goto/16 :goto_5

    .line 170
    .line 171
    :cond_1
    if-ne v5, v2, :cond_2

    .line 172
    .line 173
    invoke-virtual {v6, v2}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 174
    .line 175
    .line 176
    const v0, 0x7f0808c5

    .line 177
    .line 178
    .line 179
    invoke-virtual {v6, v0}, Landroid/preference/Preference;->setTitle(I)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v6, v3}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v4, v3}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 186
    .line 187
    .line 188
    goto :goto_4

    .line 189
    :cond_2
    if-ne v5, v1, :cond_3

    .line 190
    .line 191
    invoke-virtual {v6, v2}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 192
    .line 193
    .line 194
    const v0, 0x7f0808c6

    .line 195
    .line 196
    .line 197
    invoke-virtual {v6, v0}, Landroid/preference/Preference;->setTitle(I)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v6, v3}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {v4, v3}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 204
    .line 205
    .line 206
    goto :goto_4

    .line 207
    :cond_3
    if-nez v5, :cond_4

    .line 208
    .line 209
    invoke-virtual {v4, v2}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v6, v3}, Lcom/maxmpz/audioplayer/preference/ProgressPreference;->setProgress(Z)V

    .line 213
    .line 214
    .line 215
    const v0, 0x7f0806c0

    .line 216
    .line 217
    .line 218
    invoke-virtual {v6, v0}, Landroid/preference/Preference;->setTitle(I)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v6, v2}, Landroid/preference/Preference;->setEnabled(Z)V

    .line 222
    .line 223
    .line 224
    :cond_4
    :goto_4
    iget-object v0, v7, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 225
    .line 226
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    const-string v1, "__DataAPI"

    .line 231
    .line 232
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    check-cast v0, Lׅ/yq;

    .line 237
    .line 238
    invoke-virtual {v0}, Lׅ/yq;->В()Lׅ/nc;

    .line 239
    .line 240
    .line 241
    move-result-object v1

    .line 242
    new-instance v2, Lׅ/nc;

    .line 243
    .line 244
    const/4 v3, 0x7

    .line 245
    invoke-direct {v2, v7, v6, v3}, Lׅ/nc;-><init>(Lcom/maxmpz/widget/MsgBusSubscriber;Ljava/lang/Object;I)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v1, v2}, Lׅ/ez0;->А(Lׅ/ez0;)V

    .line 249
    .line 250
    .line 251
    iget-object v0, v0, Lׅ/yq;->А:Lׅ/e10;

    .line 252
    .line 253
    iget-object v0, v0, Lׅ/e10;->В:Lׅ/gd;

    .line 254
    .line 255
    invoke-virtual {v2, v0}, Lׅ/ez0;->y(Lׅ/a10;)V

    .line 256
    .line 257
    .line 258
    new-instance v8, Lׅ/kl0;

    .line 259
    .line 260
    const-string v0, "sum(folders.num_files)"

    .line 261
    .line 262
    const-string v1, "(SELECT COUNT(*) FROM playlists)"

    .line 263
    .line 264
    const-string v3, "count(*)"

    .line 265
    .line 266
    filled-new-array {v3, v0, v1}, [Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v9

    .line 270
    iget-object v0, v7, Lׅ/yq1;->Р:Lׅ/bf1;

    .line 271
    .line 272
    invoke-virtual {v0}, Lׅ/bf1;->getFolders()Lׅ/ne1;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 277
    .line 278
    .line 279
    move-result-object v10

    .line 280
    const/4 v14, -0x1

    .line 281
    const/4 v12, -0x1

    .line 282
    const/4 v11, 0x0

    .line 283
    const/4 v13, 0x0

    .line 284
    invoke-direct/range {v8 .. v14}, Lׅ/kl0;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;I)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v2, v8}, Lׅ/ez0;->х(Ljava/lang/Object;)Lׅ/ez0;

    .line 288
    .line 289
    .line 290
    :goto_5
    return-void

    .line 291
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
