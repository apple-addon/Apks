.class public final LG5/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LG5/i;
.implements LRe/u2;
.implements LRe/n4;
.implements LDh/e;
.implements Ljk/f;


# instance fields
.field public a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG5/m;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(ILjava/io/IOException;[B)V
    .locals 16

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    const-string v3, "gad_source"

    .line 8
    .line 9
    const-string v4, "gbraid"

    .line 10
    .line 11
    const-string v5, "gclid"

    .line 12
    .line 13
    const-string v6, ""

    .line 14
    .line 15
    move-object/from16 v7, p0

    .line 16
    .line 17
    iget-object v7, v7, LG5/m;->a:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v7, LRe/R0;

    .line 20
    .line 21
    const/16 v8, 0xc8

    .line 22
    .line 23
    if-eq v0, v8, :cond_0

    .line 24
    .line 25
    const/16 v8, 0xcc

    .line 26
    .line 27
    if-eq v0, v8, :cond_0

    .line 28
    .line 29
    const/16 v8, 0x130

    .line 30
    .line 31
    if-ne v0, v8, :cond_8

    .line 32
    .line 33
    :cond_0
    if-nez v1, :cond_8

    .line 34
    .line 35
    iget-object v0, v7, LRe/R0;->h:LRe/x0;

    .line 36
    .line 37
    iget-object v1, v7, LRe/R0;->x:LRe/o4;

    .line 38
    .line 39
    invoke-static {v0}, LRe/R0;->g(LRe/u1;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, v0, LRe/x0;->W:LRe/w0;

    .line 43
    .line 44
    const/4 v8, 0x1

    .line 45
    invoke-virtual {v0, v8}, LRe/w0;->a(Z)V

    .line 46
    .line 47
    .line 48
    iget-object v8, v7, LRe/R0;->j:LRe/m0;

    .line 49
    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    array-length v0, v2

    .line 53
    if-nez v0, :cond_2

    .line 54
    .line 55
    :cond_1
    move-object v1, v8

    .line 56
    goto/16 :goto_3

    .line 57
    .line 58
    :cond_2
    new-instance v0, Ljava/lang/String;

    .line 59
    .line 60
    invoke-direct {v0, v2}, Ljava/lang/String;-><init>([B)V

    .line 61
    .line 62
    .line 63
    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    .line 64
    .line 65
    invoke-direct {v2, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const-string v0, "deeplink"

    .line 69
    .line 70
    invoke-virtual {v2, v0, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 75
    .line 76
    .line 77
    move-result v9

    .line 78
    if-eqz v9, :cond_3

    .line 79
    .line 80
    invoke-static {v8}, LRe/R0;->h(LRe/x1;)V

    .line 81
    .line 82
    .line 83
    iget-object v0, v8, LRe/m0;->y:LRe/o0;

    .line 84
    .line 85
    const-string v1, "Deferred Deep Link is empty."

    .line 86
    .line 87
    invoke-virtual {v0, v1}, LRe/o0;->b(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :catch_0
    move-exception v0

    .line 92
    move-object v1, v8

    .line 93
    goto/16 :goto_2

    .line 94
    .line 95
    :cond_3
    invoke-virtual {v2, v5, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v9

    .line 99
    invoke-virtual {v2, v4, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v10

    .line 103
    invoke-virtual {v2, v3, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    const-string v11, "timestamp"

    .line 108
    .line 109
    const-wide/16 v12, 0x0

    .line 110
    .line 111
    invoke-virtual {v2, v11, v12, v13}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    .line 112
    .line 113
    .line 114
    move-result-wide v11

    .line 115
    new-instance v2, Landroid/os/Bundle;

    .line 116
    .line 117
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 118
    .line 119
    .line 120
    invoke-static {v1}, LRe/R0;->g(LRe/u1;)V

    .line 121
    .line 122
    .line 123
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 124
    .line 125
    .line 126
    move-result v13
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 127
    if-nez v13, :cond_6

    .line 128
    .line 129
    :try_start_1
    iget-object v13, v1, LRe/u1;->a:LRe/R0;

    .line 130
    .line 131
    iget-object v13, v13, LRe/R0;->a:Landroid/content/Context;

    .line 132
    .line 133
    invoke-virtual {v13}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 134
    .line 135
    .line 136
    move-result-object v13

    .line 137
    new-instance v14, Landroid/content/Intent;

    .line 138
    .line 139
    const-string v15, "android.intent.action.VIEW"
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_2

    .line 140
    .line 141
    move-object/from16 p0, v8

    .line 142
    .line 143
    :try_start_2
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 144
    .line 145
    .line 146
    move-result-object v8

    .line 147
    invoke-direct {v14, v15, v8}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 148
    .line 149
    .line 150
    const/4 v8, 0x0

    .line 151
    invoke-virtual {v13, v14, v8}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    .line 152
    .line 153
    .line 154
    move-result-object v8

    .line 155
    if-eqz v8, :cond_7

    .line 156
    .line 157
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    .line 158
    .line 159
    .line 160
    move-result v8

    .line 161
    if-nez v8, :cond_7

    .line 162
    .line 163
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 164
    .line 165
    .line 166
    move-result v8

    .line 167
    if-nez v8, :cond_4

    .line 168
    .line 169
    invoke-virtual {v2, v4, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    goto :goto_1

    .line 173
    :catch_1
    move-exception v0

    .line 174
    :goto_0
    move-object/from16 v1, p0

    .line 175
    .line 176
    goto :goto_2

    .line 177
    :cond_4
    :goto_1
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    if-nez v4, :cond_5

    .line 182
    .line 183
    invoke-virtual {v2, v3, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    :cond_5
    invoke-virtual {v2, v5, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    const-string v3, "_cis"

    .line 190
    .line 191
    const-string v4, "ddp"

    .line 192
    .line 193
    invoke-virtual {v2, v3, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    iget-object v3, v7, LRe/R0;->M:LRe/I1;

    .line 197
    .line 198
    const-string v4, "auto"

    .line 199
    .line 200
    const-string v5, "_cmp"

    .line 201
    .line 202
    invoke-virtual {v3, v4, v5, v2}, LRe/I1;->K(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v1, v0, v11, v12}, LRe/o4;->L(Ljava/lang/String;D)V

    .line 206
    .line 207
    .line 208
    return-void

    .line 209
    :catch_2
    move-exception v0

    .line 210
    move-object/from16 p0, v8

    .line 211
    .line 212
    goto :goto_0

    .line 213
    :cond_6
    move-object/from16 p0, v8

    .line 214
    .line 215
    :cond_7
    invoke-static/range {p0 .. p0}, LRe/R0;->h(LRe/x1;)V
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_1

    .line 216
    .line 217
    .line 218
    move-object/from16 v1, p0

    .line 219
    .line 220
    :try_start_3
    iget-object v2, v1, LRe/m0;->j:LRe/o0;

    .line 221
    .line 222
    const-string v3, "Deferred Deep Link validation failed. gclid, gbraid, deep link"

    .line 223
    .line 224
    invoke-virtual {v2, v3, v9, v10, v0}, LRe/o0;->d(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_3

    .line 225
    .line 226
    .line 227
    return-void

    .line 228
    :catch_3
    move-exception v0

    .line 229
    :goto_2
    invoke-static {v1}, LRe/R0;->h(LRe/x1;)V

    .line 230
    .line 231
    .line 232
    const-string v2, "Failed to parse the Deferred Deep Link response. exception"

    .line 233
    .line 234
    iget-object v1, v1, LRe/m0;->f:LRe/o0;

    .line 235
    .line 236
    invoke-virtual {v1, v0, v2}, LRe/o0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    return-void

    .line 240
    :goto_3
    invoke-static {v1}, LRe/R0;->h(LRe/x1;)V

    .line 241
    .line 242
    .line 243
    const-string v0, "Deferred Deep Link response empty."

    .line 244
    .line 245
    iget-object v1, v1, LRe/m0;->y:LRe/o0;

    .line 246
    .line 247
    invoke-virtual {v1, v0}, LRe/o0;->b(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    return-void

    .line 251
    :cond_8
    iget-object v2, v7, LRe/R0;->j:LRe/m0;

    .line 252
    .line 253
    invoke-static {v2}, LRe/R0;->h(LRe/x1;)V

    .line 254
    .line 255
    .line 256
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 257
    .line 258
    .line 259
    move-result-object v0

    .line 260
    iget-object v2, v2, LRe/m0;->j:LRe/o0;

    .line 261
    .line 262
    const-string v3, "Network Request for Deferred Deep Link failed. response, exception"

    .line 263
    .line 264
    invoke-virtual {v2, v3, v0, v1}, LRe/o0;->c(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    return-void
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Lorg/json/JSONObject;

    .line 2
    .line 3
    const-string v0, "bagInfo"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LG5/m;->a:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lcom/apple/android/music/player/m0;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/player/m0;->x:LUj/d;

    .line 13
    .line 14
    new-instance v1, Lcom/apple/android/music/player/s0;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/player/s0;-><init>(Lcom/apple/android/music/player/m0;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x3

    .line 21
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onFailure(Ljk/e;Ljava/io/IOException;)V
    .locals 1

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p1, Ly9/k;->c:I

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LG5/m;->a:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, LNj/l;

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public onResponse(Ljk/e;Ljk/D;)V
    .locals 1

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Ljk/D;->c()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iget-object p0, p0, LG5/m;->a:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, LNj/l;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0, p2}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object p1, p2, Ljk/D;->g:Ljk/F;

    .line 21
    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p1}, Ljk/F;->i()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    :goto_0
    sget v0, Ly9/k;->c:I

    .line 31
    .line 32
    new-instance v0, LC9/b;

    .line 33
    .line 34
    if-nez p1, :cond_2

    .line 35
    .line 36
    iget-object p1, p2, Ljk/D;->c:Ljava/lang/String;

    .line 37
    .line 38
    :cond_2
    iget p2, p2, Ljk/D;->d:I

    .line 39
    .line 40
    invoke-direct {v0, p2, p1}, LC9/b;-><init>(ILjava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v0}, Lai/r;->a(Ljava/lang/Throwable;)Lai/q$a;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public p(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 8

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object p0, p0, LG5/m;->a:Ljava/lang/Object;

    .line 6
    .line 7
    move-object v0, p0

    .line 8
    check-cast v0, LRe/I1;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object p0, v0, LRe/u1;->a:LRe/R0;

    .line 13
    .line 14
    iget-object p0, p0, LRe/R0;->H:Lse/a;

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 20
    .line 21
    .line 22
    move-result-wide v6

    .line 23
    const/4 v4, 0x1

    .line 24
    const/4 v5, 0x1

    .line 25
    const-string v1, "auto"

    .line 26
    .line 27
    const-string v2, "_err"

    .line 28
    .line 29
    move-object v3, p3

    .line 30
    invoke-virtual/range {v0 .. v7}, LRe/I1;->A(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;ZZJ)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    iget-object p0, v0, LRe/u1;->a:LRe/R0;

    .line 35
    .line 36
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 40
    .line 41
    const-string p1, "Unexpected call on client side"

    .line 42
    .line 43
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p0
.end method
