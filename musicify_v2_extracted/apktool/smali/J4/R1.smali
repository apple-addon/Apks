.class public final LJ4/R1;
.super LJ4/n3;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/R1$a;,
        LJ4/R1$b;
    }
.end annotation


# instance fields
.field public final x:LJ4/b2;


# direct methods
.method public constructor <init>(LJ4/b2;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LJ4/n3;-><init>(LJ4/G2;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/R1;->x:LJ4/b2;

    .line 5
    .line 6
    return-void
.end method

.method public static m(LJ4/R1;LJ4/u;)LZf/v;
    .locals 8

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const-string v0, "LibraryResult must not be null"

    .line 5
    .line 6
    invoke-static {p1, v0}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    new-instance v6, LZf/v;

    .line 10
    .line 11
    invoke-direct {v6}, LZf/b;-><init>()V

    .line 12
    .line 13
    .line 14
    iget v0, p1, LJ4/u;->a:I

    .line 15
    .line 16
    const/4 v7, 0x0

    .line 17
    if-nez v0, :cond_4

    .line 18
    .line 19
    iget-object p1, p1, LJ4/u;->c:Ljava/lang/Object;

    .line 20
    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_0
    move-object v4, p1

    .line 25
    check-cast v4, LUf/E;

    .line 26
    .line 27
    invoke-virtual {v4}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    new-instance p0, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v6, p0}, LZf/b;->l(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    return-object v6

    .line 42
    :cond_1
    new-instance v5, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    new-instance p1, LJ4/G1;

    .line 48
    .line 49
    const/4 v0, 0x0

    .line 50
    invoke-direct {p1, v6, v0, v5}, LJ4/G1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    sget-object v0, LZf/h;->INSTANCE:LZf/h;

    .line 54
    .line 55
    invoke-virtual {v6, p1, v0}, LZf/b;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 56
    .line 57
    .line 58
    new-instance v3, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 59
    .line 60
    const/4 p1, 0x0

    .line 61
    invoke-direct {v3, p1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 62
    .line 63
    .line 64
    new-instance v1, LJ4/H1;

    .line 65
    .line 66
    move-object v2, p0

    .line 67
    invoke-direct/range {v1 .. v6}, LJ4/H1;-><init>(LJ4/R1;Ljava/util/concurrent/atomic/AtomicInteger;LUf/E;Ljava/util/ArrayList;LZf/v;)V

    .line 68
    .line 69
    .line 70
    :goto_0
    invoke-virtual {v4}, Ljava/util/AbstractCollection;->size()I

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    if-ge p1, p0, :cond_3

    .line 75
    .line 76
    invoke-interface {v4, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    check-cast p0, Lz3/w;

    .line 81
    .line 82
    iget-object p0, p0, Lz3/w;->d:Lz3/y;

    .line 83
    .line 84
    iget-object p0, p0, Lz3/y;->k:[B

    .line 85
    .line 86
    if-nez p0, :cond_2

    .line 87
    .line 88
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1}, LJ4/H1;->run()V

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_2
    iget-object v0, v2, LJ4/R1;->x:LJ4/b2;

    .line 96
    .line 97
    iget-object v0, v0, LJ4/G2;->m:LC3/g;

    .line 98
    .line 99
    invoke-interface {v0, p0}, LC3/g;->c([B)LZf/q;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    invoke-virtual {v5, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    sget-object v0, LZf/h;->INSTANCE:LZf/h;

    .line 107
    .line 108
    invoke-interface {p0, v1, v0}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 109
    .line 110
    .line 111
    :goto_1
    add-int/lit8 p1, p1, 0x1

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_3
    return-object v6

    .line 115
    :cond_4
    :goto_2
    invoke-virtual {v6, v7}, LZf/b;->l(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    return-object v6
.end method


# virtual methods
.method public final b(Ljava/lang/String;Landroid/os/Bundle;LK4/j;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, LJ4/R1;->n()LJ4/q2$e;

    .line 2
    .line 3
    .line 4
    move-result-object v3

    .line 5
    if-nez v3, :cond_0

    .line 6
    .line 7
    invoke-virtual {p3}, LK4/g$g;->e()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p3}, LK4/g$g;->a()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LJ4/R1;->x:LJ4/b2;

    .line 15
    .line 16
    iget-object v6, v0, LJ4/G2;->l:Landroid/os/Handler;

    .line 17
    .line 18
    new-instance v0, LJ4/J1;

    .line 19
    .line 20
    move-object v1, p0

    .line 21
    move-object v2, p1

    .line 22
    move-object v5, p2

    .line 23
    move-object v4, p3

    .line 24
    invoke-direct/range {v0 .. v5}, LJ4/J1;-><init>(LJ4/R1;Ljava/lang/String;LJ4/q2$e;LK4/j;Landroid/os/Bundle;)V

    .line 25
    .line 26
    .line 27
    invoke-static {v6, v0}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final c(Ljava/lang/String;ILandroid/os/Bundle;)LK4/g$b;
    .locals 7

    .line 1
    invoke-super {p0, p1, p2, p3}, LJ4/n3;->c(Ljava/lang/String;ILandroid/os/Bundle;)LK4/g$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 p2, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0}, LJ4/R1;->n()LJ4/q2$e;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    if-nez v3, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    iget-object p1, p0, LJ4/n3;->l:LJ4/k;

    .line 17
    .line 18
    const v0, 0xc350

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v3, v0}, LJ4/k;->m(LJ4/q2$e;I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    :goto_0
    return-object p2

    .line 28
    :cond_2
    iget-object v6, p0, LJ4/R1;->x:LJ4/b2;

    .line 29
    .line 30
    iget-object v0, v6, LJ4/G2;->f:Landroid/content/Context;

    .line 31
    .line 32
    invoke-static {v0, p3}, LJ4/t;->h(Landroid/content/Context;Landroid/os/Bundle;)LJ4/A1$a;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    new-instance v2, Ljava/util/concurrent/atomic/AtomicReference;

    .line 37
    .line 38
    invoke-direct {v2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 39
    .line 40
    .line 41
    new-instance v5, LC3/n;

    .line 42
    .line 43
    invoke-direct {v5}, LC3/n;-><init>()V

    .line 44
    .line 45
    .line 46
    iget-object p3, v6, LJ4/G2;->l:Landroid/os/Handler;

    .line 47
    .line 48
    new-instance v0, LJ4/C1;

    .line 49
    .line 50
    move-object v1, p0

    .line 51
    invoke-direct/range {v0 .. v5}, LJ4/C1;-><init>(LJ4/R1;Ljava/util/concurrent/atomic/AtomicReference;LJ4/q2$e;LJ4/A1$a;LC3/n;)V

    .line 52
    .line 53
    .line 54
    invoke-static {p3, v0}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 55
    .line 56
    .line 57
    :try_start_0
    invoke-virtual {v5}, LC3/n;->a()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    check-cast p0, LZf/q;

    .line 65
    .line 66
    invoke-interface {p0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    check-cast p0, LJ4/u;

    .line 71
    .line 72
    const-string p3, "LibraryResult must not be null"

    .line 73
    .line 74
    invoke-static {p0, p3}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :catch_0
    move-exception v0

    .line 79
    move-object p0, v0

    .line 80
    const-string p3, "Couldn\'t get a result from onGetLibraryRoot"

    .line 81
    .line 82
    invoke-static {p3, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 83
    .line 84
    .line 85
    move-object p0, p2

    .line 86
    :goto_1
    if-eqz p0, :cond_c

    .line 87
    .line 88
    iget p3, p0, LJ4/u;->a:I

    .line 89
    .line 90
    if-nez p3, :cond_c

    .line 91
    .line 92
    iget-object p3, p0, LJ4/u;->c:Ljava/lang/Object;

    .line 93
    .line 94
    if-eqz p3, :cond_c

    .line 95
    .line 96
    const/4 p2, 0x0

    .line 97
    iget-object p0, p0, LJ4/u;->e:LJ4/A1$a;

    .line 98
    .line 99
    if-eqz p0, :cond_5

    .line 100
    .line 101
    new-instance v0, Landroid/os/Bundle;

    .line 102
    .line 103
    iget-object v1, p0, LJ4/A1$a;->a:Landroid/os/Bundle;

    .line 104
    .line 105
    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 106
    .line 107
    .line 108
    const-string v2, "androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY"

    .line 109
    .line 110
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    if-eqz v4, :cond_4

    .line 115
    .line 116
    invoke-virtual {v1, v2, p2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    if-eqz v1, :cond_3

    .line 124
    .line 125
    const/4 v1, 0x1

    .line 126
    goto :goto_2

    .line 127
    :cond_3
    const/4 v1, 0x3

    .line 128
    :goto_2
    const-string v2, "androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_SUPPORTED_FLAGS"

    .line 129
    .line 130
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 131
    .line 132
    .line 133
    :cond_4
    const-string v1, "android.service.media.extra.RECENT"

    .line 134
    .line 135
    iget-boolean v2, p0, LJ4/A1$a;->b:Z

    .line 136
    .line 137
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 138
    .line 139
    .line 140
    const-string v1, "android.service.media.extra.OFFLINE"

    .line 141
    .line 142
    iget-boolean v2, p0, LJ4/A1$a;->c:Z

    .line 143
    .line 144
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 145
    .line 146
    .line 147
    const-string v1, "android.service.media.extra.SUGGESTED"

    .line 148
    .line 149
    iget-boolean p0, p0, LJ4/A1$a;->d:Z

    .line 150
    .line 151
    invoke-virtual {v0, v1, p0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 152
    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_5
    new-instance v0, Landroid/os/Bundle;

    .line 156
    .line 157
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 158
    .line 159
    .line 160
    :goto_3
    const p0, 0xc355

    .line 161
    .line 162
    .line 163
    invoke-virtual {p1, v3, p0}, LJ4/k;->m(LJ4/q2$e;I)Z

    .line 164
    .line 165
    .line 166
    move-result p0

    .line 167
    const-string p1, "android.media.browse.SEARCH_SUPPORTED"

    .line 168
    .line 169
    invoke-virtual {v0, p1, p0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 170
    .line 171
    .line 172
    iget-object p0, v6, LJ4/G2;->r:LUf/l0;

    .line 173
    .line 174
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 175
    .line 176
    .line 177
    move-result p1

    .line 178
    if-nez p1, :cond_b

    .line 179
    .line 180
    new-instance p1, Ljava/util/ArrayList;

    .line 181
    .line 182
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 183
    .line 184
    .line 185
    :goto_4
    iget v1, p0, LUf/l0;->d:I

    .line 186
    .line 187
    if-ge p2, v1, :cond_a

    .line 188
    .line 189
    invoke-virtual {p0, p2}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    check-cast v1, LJ4/f;

    .line 194
    .line 195
    iget-object v2, v1, LJ4/f;->a:LJ4/r4;

    .line 196
    .line 197
    if-eqz v2, :cond_9

    .line 198
    .line 199
    iget v3, v2, LJ4/r4;->a:I

    .line 200
    .line 201
    if-nez v3, :cond_9

    .line 202
    .line 203
    new-instance v3, Landroid/os/Bundle;

    .line 204
    .line 205
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 206
    .line 207
    .line 208
    if-eqz v2, :cond_6

    .line 209
    .line 210
    const-string v4, "androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_ID"

    .line 211
    .line 212
    iget-object v2, v2, LJ4/r4;->b:Ljava/lang/String;

    .line 213
    .line 214
    invoke-virtual {v3, v4, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    :cond_6
    iget-object v2, v1, LJ4/f;->f:Ljava/lang/CharSequence;

    .line 218
    .line 219
    invoke-interface {v2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    const-string v4, "androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_LABEL"

    .line 224
    .line 225
    invoke-virtual {v3, v4, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    iget-object v2, v1, LJ4/f;->e:Landroid/net/Uri;

    .line 229
    .line 230
    if-eqz v2, :cond_7

    .line 231
    .line 232
    const-string v4, "androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_ICON_URI"

    .line 233
    .line 234
    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    invoke-virtual {v3, v4, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    :cond_7
    iget-object v1, v1, LJ4/f;->g:Landroid/os/Bundle;

    .line 242
    .line 243
    invoke-virtual {v1}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 244
    .line 245
    .line 246
    move-result v2

    .line 247
    if-nez v2, :cond_8

    .line 248
    .line 249
    const-string v2, "androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_EXTRAS"

    .line 250
    .line 251
    invoke-virtual {v3, v2, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 252
    .line 253
    .line 254
    :cond_8
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    :cond_9
    add-int/lit8 p2, p2, 0x1

    .line 258
    .line 259
    goto :goto_4

    .line 260
    :cond_a
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 261
    .line 262
    .line 263
    move-result p0

    .line 264
    if-nez p0, :cond_b

    .line 265
    .line 266
    const-string p0, "androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ROOT_LIST"

    .line 267
    .line 268
    invoke-virtual {v0, p0, p1}, Landroid/os/Bundle;->putParcelableArrayList(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 269
    .line 270
    .line 271
    :cond_b
    new-instance p0, LK4/g$b;

    .line 272
    .line 273
    check-cast p3, Lz3/w;

    .line 274
    .line 275
    iget-object p1, p3, Lz3/w;->a:Ljava/lang/String;

    .line 276
    .line 277
    invoke-direct {p0, p1, v0}, LK4/g$b;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 278
    .line 279
    .line 280
    return-object p0

    .line 281
    :cond_c
    if-eqz p0, :cond_d

    .line 282
    .line 283
    iget p0, p0, LJ4/u;->a:I

    .line 284
    .line 285
    if-eqz p0, :cond_d

    .line 286
    .line 287
    goto :goto_5

    .line 288
    :cond_d
    sget-object p2, LJ4/k4;->a:LK4/g$b;

    .line 289
    .line 290
    :goto_5
    return-object p2
.end method

.method public final d(Ljava/lang/String;LK4/g$g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LK4/g$g<",
            "Ljava/util/List<",
            "LK4/d$h;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, LJ4/R1;->e(Ljava/lang/String;LK4/g$g;Landroid/os/Bundle;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final e(Ljava/lang/String;LK4/g$g;Landroid/os/Bundle;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LK4/g$g<",
            "Ljava/util/List<",
            "LK4/d$h;",
            ">;>;",
            "Landroid/os/Bundle;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ4/R1;->n()LJ4/q2$e;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez v2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p2, v0}, LK4/g$g;->f(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    new-instance p0, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string p1, "onLoadChildren(): Ignoring empty parentId from "

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, v0}, LK4/g$g;->f(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    invoke-virtual {p2}, LK4/g$g;->a()V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, LJ4/R1;->x:LJ4/b2;

    .line 43
    .line 44
    iget-object v6, v0, LJ4/G2;->l:Landroid/os/Handler;

    .line 45
    .line 46
    new-instance v0, LJ4/K1;

    .line 47
    .line 48
    move-object v1, p0

    .line 49
    move-object v5, p1

    .line 50
    move-object v3, p2

    .line 51
    move-object v4, p3

    .line 52
    invoke-direct/range {v0 .. v5}, LJ4/K1;-><init>(LJ4/R1;LJ4/q2$e;LK4/g$g;Landroid/os/Bundle;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v6, v0}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final f(Ljava/lang/String;LK4/g$g;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LK4/g$g<",
            "LK4/d$h;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ4/R1;->n()LJ4/q2$e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p2, v1}, LK4/g$g;->f(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    new-instance p0, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string p1, "Ignoring empty itemId from "

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, v1}, LK4/g$g;->f(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    invoke-virtual {p2}, LK4/g$g;->a()V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, LJ4/R1;->x:LJ4/b2;

    .line 43
    .line 44
    iget-object v1, v1, LJ4/G2;->l:Landroid/os/Handler;

    .line 45
    .line 46
    new-instance v2, LJ4/L1;

    .line 47
    .line 48
    invoke-direct {v2, p0, v0, p2, p1}, LJ4/L1;-><init>(LJ4/R1;LJ4/q2$e;LK4/g$g;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-static {v1, v2}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public final g(Ljava/lang/String;Landroid/os/Bundle;LK4/i;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, LJ4/R1;->n()LJ4/q2$e;

    .line 2
    .line 3
    .line 4
    move-result-object v2

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez v2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p3, v0}, LK4/g$g;->f(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    new-instance p0, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string p1, "Ignoring empty query from "

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p3, v0}, LK4/g$g;->f(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    iget-object v0, v2, LJ4/q2$e;->d:LJ4/q2$d;

    .line 40
    .line 41
    instance-of v0, v0, LJ4/R1$a;

    .line 42
    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    return-void

    .line 46
    :cond_2
    invoke-virtual {p3}, LK4/g$g;->a()V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, LJ4/R1;->x:LJ4/b2;

    .line 50
    .line 51
    iget-object v6, v0, LJ4/G2;->l:Landroid/os/Handler;

    .line 52
    .line 53
    new-instance v0, LJ4/M1;

    .line 54
    .line 55
    move-object v1, p0

    .line 56
    move-object v4, p1

    .line 57
    move-object v5, p2

    .line 58
    move-object v3, p3

    .line 59
    invoke-direct/range {v0 .. v5}, LJ4/M1;-><init>(LJ4/R1;LJ4/q2$e;LK4/i;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 60
    .line 61
    .line 62
    invoke-static {v6, v0}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final h(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "RestrictedApi"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ4/R1;->n()LJ4/q2$e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    new-instance p0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string p1, "onSubscribe(): Ignoring empty id from "

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    iget-object v1, p0, LJ4/R1;->x:LJ4/b2;

    .line 33
    .line 34
    iget-object v1, v1, LJ4/G2;->l:Landroid/os/Handler;

    .line 35
    .line 36
    new-instance v2, LJ4/I1;

    .line 37
    .line 38
    invoke-direct {v2, p0, v0, p2, p1}, LJ4/I1;-><init>(LJ4/R1;LJ4/q2$e;Landroid/os/Bundle;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-static {v1, v2}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final i(Ljava/lang/String;)V
    .locals 4
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "RestrictedApi"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ4/R1;->n()LJ4/q2$e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    new-instance p0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string p1, "onUnsubscribe(): Ignoring empty id from "

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    iget-object v1, p0, LJ4/R1;->x:LJ4/b2;

    .line 33
    .line 34
    iget-object v1, v1, LJ4/G2;->l:Landroid/os/Handler;

    .line 35
    .line 36
    new-instance v2, LJ4/N1;

    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-direct {v2, p0, v0, p1, v3}, LJ4/N1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 40
    .line 41
    .line 42
    invoke-static {v1, v2}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final k(LK4/B$b;Landroid/os/Bundle;)LJ4/q2$e;
    .locals 7

    .line 1
    new-instance v0, LJ4/q2$e;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/n3;->j:LK4/B;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, LK4/B;->b(LK4/B$b;)Z

    .line 6
    .line 7
    .line 8
    move-result v4

    .line 9
    new-instance v5, LJ4/R1$a;

    .line 10
    .line 11
    invoke-direct {v5, p0, p1}, LJ4/R1$a;-><init>(LJ4/R1;LK4/B$b;)V

    .line 12
    .line 13
    .line 14
    sget-object p0, LJ4/t;->a:LUf/L;

    .line 15
    .line 16
    const-string p0, "androidx.media.utils.MediaBrowserCompat.extras.CUSTOM_BROWSER_ACTION_LIMIT"

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {p2, p0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    invoke-static {v1, p0}, Ljava/lang/Math;->max(II)I

    .line 24
    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    const/4 v3, 0x0

    .line 28
    move-object v1, p1

    .line 29
    move-object v6, p2

    .line 30
    invoke-direct/range {v0 .. v6}, LJ4/q2$e;-><init>(LK4/B$b;IIZLJ4/q2$d;Landroid/os/Bundle;)V

    .line 31
    .line 32
    .line 33
    return-object v0
.end method

.method public final n()LJ4/q2$e;
    .locals 3

    .line 1
    iget-object v0, p0, LK4/g;->a:LK4/g$f;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, v0, LK4/g$f;->f:LK4/g;

    .line 7
    .line 8
    iget-object v2, v1, LK4/g;->f:LK4/g$c;

    .line 9
    .line 10
    if-eqz v2, :cond_1

    .line 11
    .line 12
    iget-object v1, v1, LK4/g;->c:LK4/g$c;

    .line 13
    .line 14
    if-ne v2, v1, :cond_0

    .line 15
    .line 16
    new-instance v1, LK4/B$b;

    .line 17
    .line 18
    iget-object v0, v0, LK4/g$d;->b:LK4/g$d$a;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/service/media/MediaBrowserService;->getCurrentBrowserInfo()Landroid/media/session/MediaSessionManager$RemoteUserInfo;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-direct {v1, v0}, LK4/B$b;-><init>(Landroid/media/session/MediaSessionManager$RemoteUserInfo;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object v1, v2, LK4/g$c;->d:LK4/B$b;

    .line 32
    .line 33
    :goto_0
    iget-object p0, p0, LJ4/n3;->l:LJ4/k;

    .line 34
    .line 35
    invoke-virtual {p0, v1}, LJ4/k;->g(Ljava/lang/Object;)LJ4/q2$e;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string v0, "This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods"

    .line 43
    .line 44
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0
.end method
