.class public abstract Lae/o;
.super LEe/p;
.source "MusicApp"


# virtual methods
.method public final s(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    const/16 p2, 0x9

    .line 2
    .line 3
    const/4 p3, 0x0

    .line 4
    const/4 v0, 0x1

    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    const/4 p2, 0x2

    .line 8
    if-eq p1, p2, :cond_0

    .line 9
    .line 10
    return p3

    .line 11
    :cond_0
    check-cast p0, Lae/s;

    .line 12
    .line 13
    invoke-virtual {p0}, Lae/s;->A()V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lae/s;->f:Lcom/google/android/gms/auth/api/signin/RevocationBoundService;

    .line 17
    .line 18
    invoke-static {p0}, Lae/n;->a(Landroid/content/Context;)Lae/n;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Lae/n;->b()V

    .line 23
    .line 24
    .line 25
    return v0

    .line 26
    :cond_1
    check-cast p0, Lae/s;

    .line 27
    .line 28
    invoke-virtual {p0}, Lae/s;->A()V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lae/s;->f:Lcom/google/android/gms/auth/api/signin/RevocationBoundService;

    .line 32
    .line 33
    invoke-static {p1}, Lae/b;->a(Landroid/content/Context;)Lae/b;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p1}, Lae/b;->b()Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    sget-object v2, Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;->l:Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;

    .line 42
    .line 43
    const/4 v3, 0x0

    .line 44
    if-eqz v1, :cond_4

    .line 45
    .line 46
    const-string v2, "defaultGoogleSignInAccount"

    .line 47
    .line 48
    invoke-virtual {p1, v2}, Lae/b;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_2

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    const-string v4, "googleSignInOptions"

    .line 60
    .line 61
    invoke-static {v4, v2}, Lae/b;->f(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {p1, v2}, Lae/b;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-eqz p1, :cond_3

    .line 70
    .line 71
    :try_start_0
    invoke-static {p1}, Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;->a0(Ljava/lang/String;)Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;

    .line 72
    .line 73
    .line 74
    move-result-object p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 75
    move-object v2, p1

    .line 76
    goto :goto_1

    .line 77
    :catch_0
    :cond_3
    :goto_0
    move-object v2, v3

    .line 78
    :cond_4
    :goto_1
    move-object v8, v2

    .line 79
    new-instance v4, LZd/a;

    .line 80
    .line 81
    invoke-static {v8}, Lne/m;->h(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    sget-object v7, LWd/a;->a:Lke/a;

    .line 85
    .line 86
    new-instance p1, LEi/k0;

    .line 87
    .line 88
    invoke-direct {p1, p2}, LEi/k0;-><init>(I)V

    .line 89
    .line 90
    .line 91
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    new-instance v9, Lke/f$a;

    .line 96
    .line 97
    invoke-direct {v9, p1, v2}, Lke/f$a;-><init>(LEi/k0;Landroid/os/Looper;)V

    .line 98
    .line 99
    .line 100
    const/4 v6, 0x0

    .line 101
    iget-object v5, p0, Lae/s;->f:Lcom/google/android/gms/auth/api/signin/RevocationBoundService;

    .line 102
    .line 103
    invoke-direct/range {v4 .. v9}, Lke/f;-><init>(Landroid/content/Context;Landroid/app/Activity;Lke/a;Lke/a$d;Lke/f$a;)V

    .line 104
    .line 105
    .line 106
    const/4 p0, 0x3

    .line 107
    iget-object p1, v4, Lke/f;->i:Lle/D;

    .line 108
    .line 109
    iget-object v2, v4, Lke/f;->a:Landroid/content/Context;

    .line 110
    .line 111
    if-eqz v1, :cond_9

    .line 112
    .line 113
    invoke-virtual {v4}, LZd/a;->e()I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    if-ne v1, p0, :cond_5

    .line 118
    .line 119
    move v1, v0

    .line 120
    goto :goto_2

    .line 121
    :cond_5
    move v1, p3

    .line 122
    :goto_2
    new-array p3, p3, [Ljava/lang/Object;

    .line 123
    .line 124
    sget-object v4, Lae/m;->a:Lqe/a;

    .line 125
    .line 126
    iget v5, v4, Lqe/a;->c:I

    .line 127
    .line 128
    if-gt v5, p0, :cond_6

    .line 129
    .line 130
    const-string p0, "Revoking access"

    .line 131
    .line 132
    invoke-virtual {v4, p0, p3}, Lqe/a;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :cond_6
    invoke-static {v2}, Lae/b;->a(Landroid/content/Context;)Lae/b;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    const-string p3, "refreshToken"

    .line 140
    .line 141
    invoke-virtual {p0, p3}, Lae/b;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-static {v2}, Lae/m;->a(Landroid/content/Context;)V

    .line 146
    .line 147
    .line 148
    if-eqz v1, :cond_8

    .line 149
    .line 150
    if-nez p0, :cond_7

    .line 151
    .line 152
    sget-object p0, Lae/e;->c:Lqe/a;

    .line 153
    .line 154
    new-instance p0, Lcom/google/android/gms/common/api/Status;

    .line 155
    .line 156
    const/4 p1, 0x4

    .line 157
    invoke-direct {p0, p1, v3, v3, v3}, Lcom/google/android/gms/common/api/Status;-><init>(ILjava/lang/String;Landroid/app/PendingIntent;Lje/b;)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p0}, Lcom/google/android/gms/common/api/Status;->a0()Z

    .line 161
    .line 162
    .line 163
    move-result p1

    .line 164
    xor-int/2addr p1, v0

    .line 165
    const-string p3, "Status code must not be SUCCESS"

    .line 166
    .line 167
    invoke-static {p3, p1}, Lne/m;->a(Ljava/lang/String;Z)V

    .line 168
    .line 169
    .line 170
    new-instance p1, Lke/n;

    .line 171
    .line 172
    invoke-direct {p1, p0}, Lke/n;-><init>(Lcom/google/android/gms/common/api/Status;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p1, p0}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->g(Lke/k;)V

    .line 176
    .line 177
    .line 178
    goto :goto_3

    .line 179
    :cond_7
    new-instance p1, Lae/e;

    .line 180
    .line 181
    invoke-direct {p1, p0}, Lae/e;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    new-instance p0, Ljava/lang/Thread;

    .line 185
    .line 186
    invoke-direct {p0, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    .line 190
    .line 191
    .line 192
    iget-object p1, p1, Lae/e;->b:Lle/o;

    .line 193
    .line 194
    goto :goto_3

    .line 195
    :cond_8
    new-instance p0, Lae/k;

    .line 196
    .line 197
    invoke-direct {p0, p1}, Lae/l;-><init>(Lle/D;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p1, p0}, Lle/D;->a(Lae/l;)Lcom/google/android/gms/common/api/internal/a;

    .line 201
    .line 202
    .line 203
    move-object p1, p0

    .line 204
    :goto_3
    new-instance p0, Lk8/V;

    .line 205
    .line 206
    invoke-direct {p0, p2}, Lk8/V;-><init>(I)V

    .line 207
    .line 208
    .line 209
    new-instance p2, LVe/l;

    .line 210
    .line 211
    invoke-direct {p2}, LVe/l;-><init>()V

    .line 212
    .line 213
    .line 214
    new-instance p3, Lne/C;

    .line 215
    .line 216
    invoke-direct {p3, p1, p2, p0}, Lne/C;-><init>(Lcom/google/android/gms/common/api/internal/BasePendingResult;LVe/l;Lk8/V;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p1, p3}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->b(Lke/h$a;)V

    .line 220
    .line 221
    .line 222
    goto :goto_6

    .line 223
    :cond_9
    invoke-virtual {v4}, LZd/a;->e()I

    .line 224
    .line 225
    .line 226
    move-result v1

    .line 227
    if-ne v1, p0, :cond_a

    .line 228
    .line 229
    move v1, v0

    .line 230
    goto :goto_4

    .line 231
    :cond_a
    move v1, p3

    .line 232
    :goto_4
    new-array p3, p3, [Ljava/lang/Object;

    .line 233
    .line 234
    sget-object v3, Lae/m;->a:Lqe/a;

    .line 235
    .line 236
    iget v4, v3, Lqe/a;->c:I

    .line 237
    .line 238
    if-gt v4, p0, :cond_b

    .line 239
    .line 240
    const-string p0, "Signing out"

    .line 241
    .line 242
    invoke-virtual {v3, p0, p3}, Lqe/a;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    :cond_b
    invoke-static {v2}, Lae/m;->a(Landroid/content/Context;)V

    .line 246
    .line 247
    .line 248
    if-eqz v1, :cond_c

    .line 249
    .line 250
    sget-object p0, Lcom/google/android/gms/common/api/Status;->e:Lcom/google/android/gms/common/api/Status;

    .line 251
    .line 252
    const-string p3, "Result must not be null"

    .line 253
    .line 254
    invoke-static {p0, p3}, Lne/m;->i(Ljava/lang/Object;Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    new-instance p3, Lle/o;

    .line 258
    .line 259
    invoke-direct {p3, p1}, Lcom/google/android/gms/common/api/internal/BasePendingResult;-><init>(Lle/D;)V

    .line 260
    .line 261
    .line 262
    invoke-virtual {p3, p0}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->g(Lke/k;)V

    .line 263
    .line 264
    .line 265
    goto :goto_5

    .line 266
    :cond_c
    new-instance p3, Lae/i;

    .line 267
    .line 268
    invoke-direct {p3, p1}, Lae/l;-><init>(Lle/D;)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {p1, p3}, Lle/D;->a(Lae/l;)Lcom/google/android/gms/common/api/internal/a;

    .line 272
    .line 273
    .line 274
    :goto_5
    new-instance p0, Lk8/V;

    .line 275
    .line 276
    invoke-direct {p0, p2}, Lk8/V;-><init>(I)V

    .line 277
    .line 278
    .line 279
    new-instance p1, LVe/l;

    .line 280
    .line 281
    invoke-direct {p1}, LVe/l;-><init>()V

    .line 282
    .line 283
    .line 284
    new-instance p2, Lne/C;

    .line 285
    .line 286
    invoke-direct {p2, p3, p1, p0}, Lne/C;-><init>(Lcom/google/android/gms/common/api/internal/BasePendingResult;LVe/l;Lk8/V;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {p3, p2}, Lcom/google/android/gms/common/api/internal/BasePendingResult;->b(Lke/h$a;)V

    .line 290
    .line 291
    .line 292
    :goto_6
    return v0
.end method
