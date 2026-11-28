.class public LO4/w;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO4/w$a;,
        LO4/w$b;
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LR4/m;

.field public final c:LR4/e;

.field public final d:Landroid/app/Activity;

.field public e:Z

.field public final f:LO4/w$c;

.field public final g:Z

.field public final h:Lai/t;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO4/w;->a:Landroid/content/Context;

    .line 5
    .line 6
    new-instance v0, LR4/m;

    .line 7
    .line 8
    new-instance v1, LF7/j;

    .line 9
    .line 10
    const/4 v2, 0x2

    .line 11
    invoke-direct {v1, p0, v2}, LF7/j;-><init>(Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0, v1}, LR4/m;-><init>(LO4/w;LF7/j;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LO4/w;->b:LR4/m;

    .line 18
    .line 19
    new-instance v0, LR4/e;

    .line 20
    .line 21
    invoke-direct {v0, p1}, LR4/e;-><init>(Landroid/content/Context;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, LO4/w;->c:LR4/e;

    .line 25
    .line 26
    new-instance v0, LCc/a;

    .line 27
    .line 28
    const/4 v1, 0x3

    .line 29
    invoke-direct {v0, v1}, LCc/a;-><init>(I)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0, p1}, LFj/p;->x(Loi/l;Ljava/lang/Object;)LFj/i;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-interface {p1}, LFj/i;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    move-object v1, v0

    .line 51
    check-cast v1, Landroid/content/Context;

    .line 52
    .line 53
    instance-of v1, v1, Landroid/app/Activity;

    .line 54
    .line 55
    if-eqz v1, :cond_0

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const/4 v0, 0x0

    .line 59
    :goto_0
    check-cast v0, Landroid/app/Activity;

    .line 60
    .line 61
    iput-object v0, p0, LO4/w;->d:Landroid/app/Activity;

    .line 62
    .line 63
    new-instance p1, LO4/w$c;

    .line 64
    .line 65
    invoke-direct {p1, p0}, LO4/w$c;-><init>(LO4/w;)V

    .line 66
    .line 67
    .line 68
    iput-object p1, p0, LO4/w;->f:LO4/w$c;

    .line 69
    .line 70
    const/4 p1, 0x1

    .line 71
    iput-boolean p1, p0, LO4/w;->g:Z

    .line 72
    .line 73
    iget-object p1, p0, LO4/w;->b:LR4/m;

    .line 74
    .line 75
    iget-object p1, p1, LR4/m;->s:LO4/T;

    .line 76
    .line 77
    new-instance v0, LO4/I;

    .line 78
    .line 79
    invoke-direct {v0, p1}, LO4/I;-><init>(LO4/T;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, v0}, LO4/T;->a(LO4/S;)V

    .line 83
    .line 84
    .line 85
    iget-object p1, p0, LO4/w;->b:LR4/m;

    .line 86
    .line 87
    iget-object p1, p1, LR4/m;->s:LO4/T;

    .line 88
    .line 89
    new-instance v0, LO4/b;

    .line 90
    .line 91
    iget-object v1, p0, LO4/w;->a:Landroid/content/Context;

    .line 92
    .line 93
    invoke-direct {v0, v1}, LO4/b;-><init>(Landroid/content/Context;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, v0}, LO4/T;->a(LO4/S;)V

    .line 97
    .line 98
    .line 99
    new-instance p1, LO4/u;

    .line 100
    .line 101
    const/4 v0, 0x0

    .line 102
    invoke-direct {p1, p0, v0}, LO4/u;-><init>(Ljava/lang/Object;I)V

    .line 103
    .line 104
    .line 105
    invoke-static {p1}, Lai/l;->b(Loi/a;)Lai/t;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    iput-object p1, p0, LO4/w;->h:Lai/t;

    .line 110
    .line 111
    return-void
.end method


# virtual methods
.method public final a(LO4/w$b;)V
    .locals 2

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LO4/w;->b:LR4/m;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LR4/m;->p:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LR4/m;->f:Lbi/l;

    .line 17
    .line 18
    invoke-virtual {v0}, Lbi/l;->isEmpty()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Lbi/l;->last()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, LO4/s;

    .line 29
    .line 30
    iget-object v1, v0, LO4/s;->b:LO4/G;

    .line 31
    .line 32
    iget-object v0, v0, LO4/s;->h:LR4/c;

    .line 33
    .line 34
    invoke-virtual {v0}, LR4/c;->a()Landroid/os/Bundle;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object p0, p0, LR4/m;->a:LO4/w;

    .line 39
    .line 40
    invoke-interface {p1, p0, v1, v0}, LO4/w$b;->a(LO4/w;LO4/G;Landroid/os/Bundle;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
.end method

.method public final b()I
    .locals 2

    .line 1
    iget-object p0, p0, LO4/w;->b:LR4/m;

    .line 2
    .line 3
    iget-object p0, p0, LR4/m;->f:Lbi/l;

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    return v0

    .line 15
    :cond_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    :cond_1
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_3

    .line 24
    .line 25
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, LO4/s;

    .line 30
    .line 31
    iget-object v1, v1, LO4/s;->b:LO4/G;

    .line 32
    .line 33
    instance-of v1, v1, LO4/H;

    .line 34
    .line 35
    if-nez v1, :cond_1

    .line 36
    .line 37
    add-int/lit8 v0, v0, 0x1

    .line 38
    .line 39
    if-ltz v0, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-static {}, Lbi/o;->y()V

    .line 43
    .line 44
    .line 45
    const/4 p0, 0x0

    .line 46
    throw p0

    .line 47
    :cond_3
    return v0
.end method

.method public final c()LO4/K;
    .locals 0

    .line 1
    iget-object p0, p0, LO4/w;->h:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LO4/K;

    .line 8
    .line 9
    return-object p0
.end method

.method public final d(Landroid/content/Intent;)Z
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v10, 0x0

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    goto/16 :goto_11

    .line 11
    .line 12
    :cond_0
    invoke-virtual {v1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    const/4 v14, 0x0

    .line 17
    if-eqz v4, :cond_1

    .line 18
    .line 19
    :try_start_0
    const-string v5, "android-support-nav:controller:deepLinkIds"

    .line 20
    .line 21
    invoke-virtual {v4, v5}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    .line 22
    .line 23
    .line 24
    move-result-object v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    goto :goto_0

    .line 26
    :catch_0
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    :cond_1
    move-object v5, v14

    .line 30
    :goto_0
    if-eqz v4, :cond_2

    .line 31
    .line 32
    const-string v6, "android-support-nav:controller:deepLinkArgs"

    .line 33
    .line 34
    invoke-virtual {v4, v6}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object v6, v14

    .line 40
    :goto_1
    new-array v7, v10, [Lkotlin/Pair;

    .line 41
    .line 42
    invoke-static {v7, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v7

    .line 46
    check-cast v7, [Lkotlin/Pair;

    .line 47
    .line 48
    invoke-static {v7}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    if-eqz v4, :cond_3

    .line 53
    .line 54
    const-string v8, "android-support-nav:controller:deepLinkExtras"

    .line 55
    .line 56
    invoke-virtual {v4, v8}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    move-object v4, v14

    .line 62
    :goto_2
    if-eqz v4, :cond_4

    .line 63
    .line 64
    invoke-virtual {v7, v4}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 65
    .line 66
    .line 67
    :cond_4
    iget-object v15, v0, LO4/w;->b:LR4/m;

    .line 68
    .line 69
    if-eqz v5, :cond_5

    .line 70
    .line 71
    array-length v4, v5

    .line 72
    if-nez v4, :cond_7

    .line 73
    .line 74
    :cond_5
    invoke-virtual {v15}, LR4/m;->i()LO4/H;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    new-instance v8, LEi/S;

    .line 79
    .line 80
    invoke-virtual {v1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 81
    .line 82
    .line 83
    move-result-object v9

    .line 84
    invoke-virtual {v1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v11

    .line 88
    invoke-virtual {v1}, Landroid/content/Intent;->getType()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v12

    .line 92
    const/4 v13, 0x2

    .line 93
    invoke-direct {v8, v9, v11, v12, v13}, LEi/S;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v4, v8, v4}, LO4/H;->A(LEi/S;LO4/G;)LO4/G$b;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    if-eqz v4, :cond_7

    .line 101
    .line 102
    iget-object v5, v4, LO4/G$b;->a:LO4/G;

    .line 103
    .line 104
    invoke-virtual {v5, v14}, LO4/G;->e(LO4/G;)[I

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    iget-object v4, v4, LO4/G$b;->b:Landroid/os/Bundle;

    .line 109
    .line 110
    invoke-virtual {v5, v4}, LO4/G;->d(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    if-eqz v4, :cond_6

    .line 115
    .line 116
    invoke-virtual {v7, v4}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 117
    .line 118
    .line 119
    :cond_6
    move-object v4, v6

    .line 120
    move-object v6, v14

    .line 121
    goto :goto_3

    .line 122
    :cond_7
    move-object v4, v5

    .line 123
    :goto_3
    if-eqz v4, :cond_1f

    .line 124
    .line 125
    array-length v5, v4

    .line 126
    if-nez v5, :cond_8

    .line 127
    .line 128
    goto/16 :goto_11

    .line 129
    .line 130
    :cond_8
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    .line 132
    .line 133
    iget-object v5, v15, LR4/m;->c:LO4/H;

    .line 134
    .line 135
    array-length v8, v4

    .line 136
    move v9, v10

    .line 137
    :goto_4
    if-ge v9, v8, :cond_e

    .line 138
    .line 139
    aget v11, v4, v9

    .line 140
    .line 141
    if-nez v9, :cond_a

    .line 142
    .line 143
    iget-object v12, v15, LR4/m;->c:LO4/H;

    .line 144
    .line 145
    invoke-static {v12}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    iget-object v12, v12, LO4/G;->b:LR4/o;

    .line 149
    .line 150
    iget v12, v12, LR4/o;->e:I

    .line 151
    .line 152
    if-ne v12, v11, :cond_9

    .line 153
    .line 154
    iget-object v12, v15, LR4/m;->c:LO4/H;

    .line 155
    .line 156
    goto :goto_5

    .line 157
    :cond_9
    move-object v12, v14

    .line 158
    goto :goto_5

    .line 159
    :cond_a
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v5, v11}, LO4/H;->y(I)LO4/G;

    .line 163
    .line 164
    .line 165
    move-result-object v12

    .line 166
    :goto_5
    if-nez v12, :cond_b

    .line 167
    .line 168
    sget v5, LO4/G;->f:I

    .line 169
    .line 170
    iget-object v5, v15, LR4/m;->a:LO4/w;

    .line 171
    .line 172
    iget-object v5, v5, LO4/w;->c:LR4/e;

    .line 173
    .line 174
    invoke-static {v5, v11}, LO4/G$a;->a(LR4/e;I)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    goto :goto_7

    .line 179
    :cond_b
    array-length v11, v4

    .line 180
    sub-int/2addr v11, v3

    .line 181
    if-eq v9, v11, :cond_d

    .line 182
    .line 183
    instance-of v11, v12, LO4/H;

    .line 184
    .line 185
    if-eqz v11, :cond_d

    .line 186
    .line 187
    check-cast v12, LO4/H;

    .line 188
    .line 189
    :goto_6
    invoke-static {v12}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    iget-object v5, v12, LO4/H;->g:LR4/q;

    .line 193
    .line 194
    iget v11, v5, LR4/q;->c:I

    .line 195
    .line 196
    invoke-virtual {v12, v11}, LO4/H;->y(I)LO4/G;

    .line 197
    .line 198
    .line 199
    move-result-object v11

    .line 200
    instance-of v11, v11, LO4/H;

    .line 201
    .line 202
    if-eqz v11, :cond_c

    .line 203
    .line 204
    iget v5, v5, LR4/q;->c:I

    .line 205
    .line 206
    invoke-virtual {v12, v5}, LO4/H;->y(I)LO4/G;

    .line 207
    .line 208
    .line 209
    move-result-object v5

    .line 210
    move-object v12, v5

    .line 211
    check-cast v12, LO4/H;

    .line 212
    .line 213
    goto :goto_6

    .line 214
    :cond_c
    move-object v5, v12

    .line 215
    :cond_d
    add-int/2addr v9, v3

    .line 216
    goto :goto_4

    .line 217
    :cond_e
    move-object v5, v14

    .line 218
    :goto_7
    if-eqz v5, :cond_f

    .line 219
    .line 220
    new-instance v0, Ljava/lang/StringBuilder;

    .line 221
    .line 222
    const-string v2, "Could not find destination "

    .line 223
    .line 224
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    const-string v2, " in the navigation graph, ignoring the deep link from "

    .line 231
    .line 232
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    const-string v1, "message"

    .line 243
    .line 244
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    goto/16 :goto_11

    .line 248
    .line 249
    :cond_f
    const-string v5, "android-support-nav:controller:deepLinkIntent"

    .line 250
    .line 251
    invoke-virtual {v7, v5, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 252
    .line 253
    .line 254
    array-length v5, v4

    .line 255
    new-array v8, v5, [Landroid/os/Bundle;

    .line 256
    .line 257
    move v9, v10

    .line 258
    :goto_8
    if-ge v9, v5, :cond_11

    .line 259
    .line 260
    new-array v11, v10, [Lkotlin/Pair;

    .line 261
    .line 262
    invoke-static {v11, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v11

    .line 266
    check-cast v11, [Lkotlin/Pair;

    .line 267
    .line 268
    invoke-static {v11}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 269
    .line 270
    .line 271
    move-result-object v11

    .line 272
    invoke-virtual {v11, v7}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 273
    .line 274
    .line 275
    if-eqz v6, :cond_10

    .line 276
    .line 277
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v12

    .line 281
    check-cast v12, Landroid/os/Bundle;

    .line 282
    .line 283
    if-eqz v12, :cond_10

    .line 284
    .line 285
    invoke-virtual {v11, v12}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 286
    .line 287
    .line 288
    :cond_10
    aput-object v11, v8, v9

    .line 289
    .line 290
    add-int/2addr v9, v3

    .line 291
    goto :goto_8

    .line 292
    :cond_11
    invoke-virtual {v1}, Landroid/content/Intent;->getFlags()I

    .line 293
    .line 294
    .line 295
    move-result v5

    .line 296
    const/high16 v6, 0x10000000

    .line 297
    .line 298
    and-int/2addr v6, v5

    .line 299
    if-eqz v6, :cond_13

    .line 300
    .line 301
    const v7, 0x8000

    .line 302
    .line 303
    .line 304
    and-int/2addr v5, v7

    .line 305
    if-nez v5, :cond_13

    .line 306
    .line 307
    invoke-virtual {v1, v7}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 308
    .line 309
    .line 310
    new-instance v2, Lk2/x;

    .line 311
    .line 312
    iget-object v4, v0, LO4/w;->a:Landroid/content/Context;

    .line 313
    .line 314
    invoke-direct {v2, v4}, Lk2/x;-><init>(Landroid/content/Context;)V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v2, v1}, Lk2/x;->d(Landroid/content/Intent;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v2}, Lk2/x;->f()V

    .line 321
    .line 322
    .line 323
    iget-object v0, v0, LO4/w;->d:Landroid/app/Activity;

    .line 324
    .line 325
    if-eqz v0, :cond_12

    .line 326
    .line 327
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v0, v10, v10}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 331
    .line 332
    .line 333
    :cond_12
    :goto_9
    move v1, v3

    .line 334
    goto/16 :goto_10

    .line 335
    .line 336
    :cond_13
    if-eqz v6, :cond_14

    .line 337
    .line 338
    move v1, v3

    .line 339
    goto :goto_a

    .line 340
    :cond_14
    move v1, v10

    .line 341
    :goto_a
    const-string v5, "Deep Linking failed: destination "

    .line 342
    .line 343
    iget-object v6, v0, LO4/w;->c:LR4/e;

    .line 344
    .line 345
    if-eqz v1, :cond_18

    .line 346
    .line 347
    iget-object v1, v15, LR4/m;->f:Lbi/l;

    .line 348
    .line 349
    invoke-virtual {v1}, Lbi/l;->isEmpty()Z

    .line 350
    .line 351
    .line 352
    move-result v1

    .line 353
    if-nez v1, :cond_15

    .line 354
    .line 355
    iget-object v1, v15, LR4/m;->c:LO4/H;

    .line 356
    .line 357
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 358
    .line 359
    .line 360
    iget-object v1, v1, LO4/G;->b:LR4/o;

    .line 361
    .line 362
    iget v1, v1, LR4/o;->e:I

    .line 363
    .line 364
    invoke-virtual {v15, v1, v3, v10}, LR4/m;->m(IZZ)Z

    .line 365
    .line 366
    .line 367
    :cond_15
    :goto_b
    array-length v1, v4

    .line 368
    if-ge v10, v1, :cond_17

    .line 369
    .line 370
    aget v1, v4, v10

    .line 371
    .line 372
    add-int/lit8 v7, v10, 0x1

    .line 373
    .line 374
    aget-object v9, v8, v10

    .line 375
    .line 376
    invoke-virtual {v15, v1, v14}, LR4/m;->c(ILO4/G;)LO4/G;

    .line 377
    .line 378
    .line 379
    move-result-object v10

    .line 380
    if-eqz v10, :cond_16

    .line 381
    .line 382
    new-instance v1, LO4/v;

    .line 383
    .line 384
    invoke-direct {v1, v10, v2, v0}, LO4/v;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 385
    .line 386
    .line 387
    new-instance v11, LO4/M;

    .line 388
    .line 389
    invoke-direct {v11}, LO4/M;-><init>()V

    .line 390
    .line 391
    .line 392
    invoke-interface {v1, v11}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    iget-boolean v1, v11, LO4/M;->b:Z

    .line 396
    .line 397
    iget-object v12, v11, LO4/M;->a:LO4/L$a;

    .line 398
    .line 399
    iput-boolean v1, v12, LO4/L$a;->a:Z

    .line 400
    .line 401
    iget-boolean v1, v11, LO4/M;->c:Z

    .line 402
    .line 403
    iput-boolean v1, v12, LO4/L$a;->b:Z

    .line 404
    .line 405
    iget v1, v11, LO4/M;->d:I

    .line 406
    .line 407
    iget-boolean v11, v11, LO4/M;->e:Z

    .line 408
    .line 409
    iput v1, v12, LO4/L$a;->c:I

    .line 410
    .line 411
    iput-boolean v2, v12, LO4/L$a;->d:Z

    .line 412
    .line 413
    iput-boolean v11, v12, LO4/L$a;->e:Z

    .line 414
    .line 415
    invoke-virtual {v12}, LO4/L$a;->a()LO4/L;

    .line 416
    .line 417
    .line 418
    move-result-object v1

    .line 419
    invoke-virtual {v15, v10, v9, v1, v14}, LR4/m;->k(LO4/G;Landroid/os/Bundle;LO4/L;LO4/S$a;)V

    .line 420
    .line 421
    .line 422
    move v10, v7

    .line 423
    goto :goto_b

    .line 424
    :cond_16
    sget v0, LO4/G;->f:I

    .line 425
    .line 426
    invoke-static {v6, v1}, LO4/G$a;->a(LR4/e;I)Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 431
    .line 432
    const-string v2, " cannot be found from the current destination "

    .line 433
    .line 434
    invoke-static {v5, v0, v2}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 435
    .line 436
    .line 437
    move-result-object v0

    .line 438
    invoke-virtual {v15}, LR4/m;->f()LO4/G;

    .line 439
    .line 440
    .line 441
    move-result-object v2

    .line 442
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 443
    .line 444
    .line 445
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object v0

    .line 449
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 450
    .line 451
    .line 452
    throw v1

    .line 453
    :cond_17
    iput-boolean v3, v0, LO4/w;->e:Z

    .line 454
    .line 455
    goto :goto_9

    .line 456
    :cond_18
    iget-object v1, v15, LR4/m;->c:LO4/H;

    .line 457
    .line 458
    array-length v2, v4

    .line 459
    move v7, v10

    .line 460
    :goto_c
    if-ge v7, v2, :cond_1e

    .line 461
    .line 462
    aget v9, v4, v7

    .line 463
    .line 464
    aget-object v11, v8, v7

    .line 465
    .line 466
    if-nez v7, :cond_19

    .line 467
    .line 468
    iget-object v12, v15, LR4/m;->c:LO4/H;

    .line 469
    .line 470
    goto :goto_d

    .line 471
    :cond_19
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 472
    .line 473
    .line 474
    invoke-virtual {v1, v9}, LO4/H;->y(I)LO4/G;

    .line 475
    .line 476
    .line 477
    move-result-object v12

    .line 478
    :goto_d
    if-eqz v12, :cond_1d

    .line 479
    .line 480
    array-length v9, v4

    .line 481
    sub-int/2addr v9, v3

    .line 482
    if-eq v7, v9, :cond_1c

    .line 483
    .line 484
    instance-of v9, v12, LO4/H;

    .line 485
    .line 486
    if-eqz v9, :cond_1b

    .line 487
    .line 488
    check-cast v12, LO4/H;

    .line 489
    .line 490
    :goto_e
    invoke-static {v12}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 491
    .line 492
    .line 493
    iget-object v1, v12, LO4/H;->g:LR4/q;

    .line 494
    .line 495
    iget v9, v1, LR4/q;->c:I

    .line 496
    .line 497
    invoke-virtual {v12, v9}, LO4/H;->y(I)LO4/G;

    .line 498
    .line 499
    .line 500
    move-result-object v9

    .line 501
    instance-of v9, v9, LO4/H;

    .line 502
    .line 503
    if-eqz v9, :cond_1a

    .line 504
    .line 505
    iget v1, v1, LR4/q;->c:I

    .line 506
    .line 507
    invoke-virtual {v12, v1}, LO4/H;->y(I)LO4/G;

    .line 508
    .line 509
    .line 510
    move-result-object v1

    .line 511
    move-object v12, v1

    .line 512
    check-cast v12, LO4/H;

    .line 513
    .line 514
    goto :goto_e

    .line 515
    :cond_1a
    move/from16 v17, v2

    .line 516
    .line 517
    move/from16 v16, v3

    .line 518
    .line 519
    move-object/from16 v22, v4

    .line 520
    .line 521
    move-object v3, v5

    .line 522
    move-object/from16 v23, v6

    .line 523
    .line 524
    move/from16 v19, v7

    .line 525
    .line 526
    move-object/from16 v18, v8

    .line 527
    .line 528
    move-object v1, v12

    .line 529
    goto :goto_f

    .line 530
    :cond_1b
    move/from16 v17, v2

    .line 531
    .line 532
    move/from16 v16, v3

    .line 533
    .line 534
    move-object/from16 v22, v4

    .line 535
    .line 536
    move-object v3, v5

    .line 537
    move-object/from16 v23, v6

    .line 538
    .line 539
    move/from16 v19, v7

    .line 540
    .line 541
    move-object/from16 v18, v8

    .line 542
    .line 543
    goto :goto_f

    .line 544
    :cond_1c
    iget-object v9, v15, LR4/m;->c:LO4/H;

    .line 545
    .line 546
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 547
    .line 548
    .line 549
    iget-object v9, v9, LO4/G;->b:LR4/o;

    .line 550
    .line 551
    iget v9, v9, LR4/o;->e:I

    .line 552
    .line 553
    move-object v13, v4

    .line 554
    new-instance v4, LO4/L;

    .line 555
    .line 556
    move-object/from16 v16, v5

    .line 557
    .line 558
    const/4 v5, 0x0

    .line 559
    move-object/from16 v17, v6

    .line 560
    .line 561
    const/4 v6, 0x0

    .line 562
    move-object/from16 v18, v8

    .line 563
    .line 564
    const/4 v8, 0x1

    .line 565
    move/from16 v19, v7

    .line 566
    .line 567
    move v7, v9

    .line 568
    const/4 v9, 0x0

    .line 569
    move-object/from16 v20, v12

    .line 570
    .line 571
    const/4 v12, -0x1

    .line 572
    move-object/from16 v21, v11

    .line 573
    .line 574
    move v11, v10

    .line 575
    move-object/from16 v22, v13

    .line 576
    .line 577
    move v13, v12

    .line 578
    move-object/from16 v0, v16

    .line 579
    .line 580
    move/from16 v16, v3

    .line 581
    .line 582
    move-object v3, v0

    .line 583
    move-object/from16 v23, v17

    .line 584
    .line 585
    move-object/from16 v0, v20

    .line 586
    .line 587
    move/from16 v17, v2

    .line 588
    .line 589
    move-object/from16 v2, v21

    .line 590
    .line 591
    invoke-direct/range {v4 .. v13}, LO4/L;-><init>(ZZIZZIIII)V

    .line 592
    .line 593
    .line 594
    invoke-virtual {v15, v0, v2, v4, v14}, LR4/m;->k(LO4/G;Landroid/os/Bundle;LO4/L;LO4/S$a;)V

    .line 595
    .line 596
    .line 597
    :goto_f
    add-int/lit8 v7, v19, 0x1

    .line 598
    .line 599
    move-object/from16 v0, p0

    .line 600
    .line 601
    move-object v5, v3

    .line 602
    move/from16 v3, v16

    .line 603
    .line 604
    move/from16 v2, v17

    .line 605
    .line 606
    move-object/from16 v8, v18

    .line 607
    .line 608
    move-object/from16 v4, v22

    .line 609
    .line 610
    move-object/from16 v6, v23

    .line 611
    .line 612
    goto/16 :goto_c

    .line 613
    .line 614
    :cond_1d
    move-object v3, v5

    .line 615
    move-object/from16 v23, v6

    .line 616
    .line 617
    sget v0, LO4/G;->f:I

    .line 618
    .line 619
    move-object/from16 v0, v23

    .line 620
    .line 621
    invoke-static {v0, v9}, LO4/G$a;->a(LR4/e;I)Ljava/lang/String;

    .line 622
    .line 623
    .line 624
    move-result-object v0

    .line 625
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 626
    .line 627
    new-instance v4, Ljava/lang/StringBuilder;

    .line 628
    .line 629
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 630
    .line 631
    .line 632
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 633
    .line 634
    .line 635
    const-string v0, " cannot be found in graph "

    .line 636
    .line 637
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 638
    .line 639
    .line 640
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 641
    .line 642
    .line 643
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 644
    .line 645
    .line 646
    move-result-object v0

    .line 647
    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 648
    .line 649
    .line 650
    throw v2

    .line 651
    :cond_1e
    move v1, v3

    .line 652
    iput-boolean v1, v0, LO4/w;->e:Z

    .line 653
    .line 654
    :goto_10
    return v1

    .line 655
    :cond_1f
    :goto_11
    return v10
.end method

.method public final e(ILandroid/os/Bundle;LO4/L;LO4/S$a;)V
    .locals 8

    .line 1
    iget-object v0, p0, LO4/w;->b:LR4/m;

    .line 2
    .line 3
    iget-object v1, v0, LR4/m;->f:Lbi/l;

    .line 4
    .line 5
    invoke-virtual {v1}, Lbi/l;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object v1, v0, LR4/m;->c:LO4/H;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v1, v0, LR4/m;->f:Lbi/l;

    .line 15
    .line 16
    invoke-virtual {v1}, Lbi/l;->last()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LO4/s;

    .line 21
    .line 22
    iget-object v1, v1, LO4/s;->b:LO4/G;

    .line 23
    .line 24
    :goto_0
    if-eqz v1, :cond_c

    .line 25
    .line 26
    invoke-virtual {v1, p1}, LO4/G;->f(I)LO4/q;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const/4 v3, 0x0

    .line 31
    const/4 v4, 0x0

    .line 32
    if-eqz v2, :cond_3

    .line 33
    .line 34
    if-nez p3, :cond_1

    .line 35
    .line 36
    iget-object p3, v2, LO4/q;->b:LO4/L;

    .line 37
    .line 38
    :cond_1
    iget-object v5, v2, LO4/q;->c:Landroid/os/Bundle;

    .line 39
    .line 40
    iget v6, v2, LO4/q;->a:I

    .line 41
    .line 42
    if-eqz v5, :cond_2

    .line 43
    .line 44
    new-array v7, v4, [Lkotlin/Pair;

    .line 45
    .line 46
    invoke-static {v7, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    check-cast v7, [Lkotlin/Pair;

    .line 51
    .line 52
    invoke-static {v7}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    invoke-virtual {v7, v5}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 57
    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    :goto_1
    move-object v7, v3

    .line 61
    goto :goto_2

    .line 62
    :cond_3
    move v6, p1

    .line 63
    goto :goto_1

    .line 64
    :goto_2
    if-eqz p2, :cond_5

    .line 65
    .line 66
    if-nez v7, :cond_4

    .line 67
    .line 68
    new-array v5, v4, [Lkotlin/Pair;

    .line 69
    .line 70
    invoke-static {v5, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    check-cast v4, [Lkotlin/Pair;

    .line 75
    .line 76
    invoke-static {v4}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 77
    .line 78
    .line 79
    move-result-object v7

    .line 80
    :cond_4
    invoke-virtual {v7, p2}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 81
    .line 82
    .line 83
    :cond_5
    if-nez v6, :cond_8

    .line 84
    .line 85
    if-eqz p3, :cond_8

    .line 86
    .line 87
    const/4 p2, -0x1

    .line 88
    iget v4, p3, LO4/L;->c:I

    .line 89
    .line 90
    if-ne v4, p2, :cond_6

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_6
    if-eq v4, p2, :cond_7

    .line 94
    .line 95
    iget-boolean p1, p3, LO4/L;->d:Z

    .line 96
    .line 97
    invoke-virtual {p0, v4, p1}, LO4/w;->g(IZ)V

    .line 98
    .line 99
    .line 100
    :cond_7
    return-void

    .line 101
    :cond_8
    :goto_3
    if-eqz v6, :cond_b

    .line 102
    .line 103
    invoke-virtual {v0, v6, v3}, LR4/m;->c(ILO4/G;)LO4/G;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    if-nez p2, :cond_a

    .line 108
    .line 109
    sget p2, LO4/G;->f:I

    .line 110
    .line 111
    iget-object p0, p0, LO4/w;->c:LR4/e;

    .line 112
    .line 113
    invoke-static {p0, v6}, LO4/G$a;->a(LR4/e;I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    const-string p3, " cannot be found from the current destination "

    .line 118
    .line 119
    if-nez v2, :cond_9

    .line 120
    .line 121
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 122
    .line 123
    new-instance p1, Ljava/lang/StringBuilder;

    .line 124
    .line 125
    const-string p4, "Navigation action/destination "

    .line 126
    .line 127
    invoke-direct {p1, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw p0

    .line 147
    :cond_9
    const-string p4, "Navigation destination "

    .line 148
    .line 149
    const-string v0, " referenced from action "

    .line 150
    .line 151
    invoke-static {p4, p2, v0}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    move-result-object p2

    .line 155
    invoke-static {p0, p1}, LO4/G$a;->a(LR4/e;I)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 173
    .line 174
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    throw p1

    .line 182
    :cond_a
    invoke-virtual {v0, p2, v7, p3, p4}, LR4/m;->k(LO4/G;Landroid/os/Bundle;LO4/L;LO4/S$a;)V

    .line 183
    .line 184
    .line 185
    return-void

    .line 186
    :cond_b
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 187
    .line 188
    const-string p1, "Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo"

    .line 189
    .line 190
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    throw p0

    .line 194
    :cond_c
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 195
    .line 196
    new-instance p2, Ljava/lang/StringBuilder;

    .line 197
    .line 198
    const-string p3, "No current destination found. Ensure a navigation graph has been set for NavController "

    .line 199
    .line 200
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    const/16 p0, 0x2e

    .line 207
    .line 208
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 216
    .line 217
    .line 218
    throw p1
.end method

.method public final f()Z
    .locals 14

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0}, LO4/w;->b()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    const/4 v2, 0x0

    .line 7
    iget-object v3, p0, LO4/w;->b:LR4/m;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    if-ne v1, v4, :cond_12

    .line 11
    .line 12
    iget-object v1, p0, LO4/w;->d:Landroid/app/Activity;

    .line 13
    .line 14
    const/4 v5, 0x0

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 18
    .line 19
    .line 20
    move-result-object v6

    .line 21
    if-eqz v6, :cond_0

    .line 22
    .line 23
    invoke-virtual {v6}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 24
    .line 25
    .line 26
    move-result-object v6

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object v6, v5

    .line 29
    :goto_0
    const-string v7, "android-support-nav:controller:deepLinkIds"

    .line 30
    .line 31
    if-eqz v6, :cond_1

    .line 32
    .line 33
    invoke-virtual {v6, v7}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    .line 34
    .line 35
    .line 36
    move-result-object v6

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move-object v6, v5

    .line 39
    :goto_1
    const-string v8, "android-support-nav:controller:deepLinkIntent"

    .line 40
    .line 41
    const-string v9, "android-support-nav:controller:deepLinkExtras"

    .line 42
    .line 43
    if-eqz v6, :cond_b

    .line 44
    .line 45
    iget-boolean v6, p0, LO4/w;->e:Z

    .line 46
    .line 47
    if-nez v6, :cond_2

    .line 48
    .line 49
    goto/16 :goto_6

    .line 50
    .line 51
    :cond_2
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    invoke-virtual {v6}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 59
    .line 60
    .line 61
    move-result-object v10

    .line 62
    invoke-static {v10}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v10, v7}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    invoke-static {v7}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-static {v7}, Lbi/n;->o0([I)Ljava/util/ArrayList;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    const-string v11, "android-support-nav:controller:deepLinkArgs"

    .line 77
    .line 78
    invoke-virtual {v10, v11}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 79
    .line 80
    .line 81
    move-result-object v11

    .line 82
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 83
    .line 84
    .line 85
    move-result v12

    .line 86
    if-ge v12, v0, :cond_3

    .line 87
    .line 88
    goto/16 :goto_6

    .line 89
    .line 90
    :cond_3
    invoke-static {v7}, Lbi/s;->M(Ljava/util/List;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Ljava/lang/Number;

    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-eqz v11, :cond_4

    .line 101
    .line 102
    invoke-static {v11}, Lbi/s;->M(Ljava/util/List;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v12

    .line 106
    check-cast v12, Landroid/os/Bundle;

    .line 107
    .line 108
    :cond_4
    invoke-virtual {v3}, LR4/m;->g()LO4/H;

    .line 109
    .line 110
    .line 111
    move-result-object v12

    .line 112
    invoke-static {v0, v12, v5, v2}, LR4/m;->d(ILO4/G;LO4/G;Z)LO4/G;

    .line 113
    .line 114
    .line 115
    move-result-object v12

    .line 116
    instance-of v13, v12, LO4/H;

    .line 117
    .line 118
    if-eqz v13, :cond_5

    .line 119
    .line 120
    sget v0, LO4/H;->h:I

    .line 121
    .line 122
    check-cast v12, LO4/H;

    .line 123
    .line 124
    invoke-static {v12}, LO4/H$a;->a(LO4/H;)LO4/G;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    iget-object v0, v0, LO4/G;->b:LR4/o;

    .line 129
    .line 130
    iget v0, v0, LR4/o;->e:I

    .line 131
    .line 132
    :cond_5
    invoke-virtual {v3}, LR4/m;->f()LO4/G;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    if-eqz v3, :cond_11

    .line 137
    .line 138
    iget-object v3, v3, LO4/G;->b:LR4/o;

    .line 139
    .line 140
    iget v3, v3, LR4/o;->e:I

    .line 141
    .line 142
    if-ne v0, v3, :cond_11

    .line 143
    .line 144
    new-instance v0, LO4/F;

    .line 145
    .line 146
    invoke-direct {v0, p0}, LO4/F;-><init>(LO4/w;)V

    .line 147
    .line 148
    .line 149
    new-array p0, v2, [Lkotlin/Pair;

    .line 150
    .line 151
    invoke-static {p0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    check-cast p0, [Lkotlin/Pair;

    .line 156
    .line 157
    invoke-static {p0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    invoke-virtual {p0, v8, v6}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v10, v9}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    if-eqz v3, :cond_6

    .line 169
    .line 170
    invoke-virtual {p0, v3}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 171
    .line 172
    .line 173
    :cond_6
    iget-object v3, v0, LO4/F;->c:Landroid/content/Intent;

    .line 174
    .line 175
    invoke-virtual {v3, v9, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    if-eqz v3, :cond_a

    .line 187
    .line 188
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    add-int/lit8 v6, v2, 0x1

    .line 193
    .line 194
    if-ltz v2, :cond_9

    .line 195
    .line 196
    check-cast v3, Ljava/lang/Number;

    .line 197
    .line 198
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 199
    .line 200
    .line 201
    move-result v3

    .line 202
    if-eqz v11, :cond_7

    .line 203
    .line 204
    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    check-cast v2, Landroid/os/Bundle;

    .line 209
    .line 210
    goto :goto_3

    .line 211
    :cond_7
    move-object v2, v5

    .line 212
    :goto_3
    iget-object v7, v0, LO4/F;->e:Ljava/util/ArrayList;

    .line 213
    .line 214
    new-instance v8, LO4/F$a;

    .line 215
    .line 216
    invoke-direct {v8, v3, v2}, LO4/F$a;-><init>(ILandroid/os/Bundle;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    iget-object v2, v0, LO4/F;->d:LO4/H;

    .line 223
    .line 224
    if-eqz v2, :cond_8

    .line 225
    .line 226
    invoke-virtual {v0}, LO4/F;->c()V

    .line 227
    .line 228
    .line 229
    :cond_8
    move v2, v6

    .line 230
    goto :goto_2

    .line 231
    :cond_9
    invoke-static {}, Lbi/o;->z()V

    .line 232
    .line 233
    .line 234
    throw v5

    .line 235
    :cond_a
    invoke-virtual {v0}, LO4/F;->a()Lk2/x;

    .line 236
    .line 237
    .line 238
    move-result-object p0

    .line 239
    invoke-virtual {p0}, Lk2/x;->f()V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v1}, Landroid/app/Activity;->finish()V

    .line 243
    .line 244
    .line 245
    return v4

    .line 246
    :cond_b
    invoke-virtual {v3}, LR4/m;->f()LO4/G;

    .line 247
    .line 248
    .line 249
    move-result-object v6

    .line 250
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    iget-object v7, v6, LO4/G;->b:LR4/o;

    .line 254
    .line 255
    iget v7, v7, LR4/o;->e:I

    .line 256
    .line 257
    iget-object v6, v6, LO4/G;->c:LO4/H;

    .line 258
    .line 259
    :goto_4
    if-eqz v6, :cond_11

    .line 260
    .line 261
    iget-object v10, v6, LO4/H;->g:LR4/q;

    .line 262
    .line 263
    iget v10, v10, LR4/q;->c:I

    .line 264
    .line 265
    iget-object v11, v6, LO4/G;->b:LR4/o;

    .line 266
    .line 267
    if-eq v10, v7, :cond_10

    .line 268
    .line 269
    new-array v6, v2, [Lkotlin/Pair;

    .line 270
    .line 271
    invoke-static {v6, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v2

    .line 275
    check-cast v2, [Lkotlin/Pair;

    .line 276
    .line 277
    invoke-static {v2}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    if-eqz v1, :cond_d

    .line 282
    .line 283
    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 284
    .line 285
    .line 286
    move-result-object v6

    .line 287
    if-eqz v6, :cond_d

    .line 288
    .line 289
    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 290
    .line 291
    .line 292
    move-result-object v6

    .line 293
    invoke-virtual {v6}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 294
    .line 295
    .line 296
    move-result-object v6

    .line 297
    if-eqz v6, :cond_d

    .line 298
    .line 299
    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 300
    .line 301
    .line 302
    move-result-object v6

    .line 303
    const-string v7, "getIntent(...)"

    .line 304
    .line 305
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v2, v8, v6}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v3}, LR4/m;->i()LO4/H;

    .line 312
    .line 313
    .line 314
    move-result-object v3

    .line 315
    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 316
    .line 317
    .line 318
    move-result-object v6

    .line 319
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    new-instance v7, LEi/S;

    .line 323
    .line 324
    invoke-virtual {v6}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 325
    .line 326
    .line 327
    move-result-object v8

    .line 328
    invoke-virtual {v6}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v10

    .line 332
    invoke-virtual {v6}, Landroid/content/Intent;->getType()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v6

    .line 336
    invoke-direct {v7, v8, v10, v6, v0}, LEi/S;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v3, v7, v3}, LO4/H;->A(LEi/S;LO4/G;)LO4/G$b;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    if-eqz v0, :cond_c

    .line 344
    .line 345
    iget-object v3, v0, LO4/G$b;->b:Landroid/os/Bundle;

    .line 346
    .line 347
    goto :goto_5

    .line 348
    :cond_c
    move-object v3, v5

    .line 349
    :goto_5
    if-eqz v3, :cond_d

    .line 350
    .line 351
    iget-object v3, v0, LO4/G$b;->a:LO4/G;

    .line 352
    .line 353
    iget-object v0, v0, LO4/G$b;->b:Landroid/os/Bundle;

    .line 354
    .line 355
    invoke-virtual {v3, v0}, LO4/G;->d(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    if-eqz v0, :cond_d

    .line 360
    .line 361
    invoke-virtual {v2, v0}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    .line 362
    .line 363
    .line 364
    :cond_d
    new-instance v0, LO4/F;

    .line 365
    .line 366
    invoke-direct {v0, p0}, LO4/F;-><init>(LO4/w;)V

    .line 367
    .line 368
    .line 369
    iget p0, v11, LR4/o;->e:I

    .line 370
    .line 371
    iget-object v3, v0, LO4/F;->e:Ljava/util/ArrayList;

    .line 372
    .line 373
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 374
    .line 375
    .line 376
    new-instance v6, LO4/F$a;

    .line 377
    .line 378
    invoke-direct {v6, p0, v5}, LO4/F$a;-><init>(ILandroid/os/Bundle;)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 382
    .line 383
    .line 384
    iget-object p0, v0, LO4/F;->d:LO4/H;

    .line 385
    .line 386
    if-eqz p0, :cond_e

    .line 387
    .line 388
    invoke-virtual {v0}, LO4/F;->c()V

    .line 389
    .line 390
    .line 391
    :cond_e
    iget-object p0, v0, LO4/F;->c:Landroid/content/Intent;

    .line 392
    .line 393
    invoke-virtual {p0, v9, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 394
    .line 395
    .line 396
    invoke-virtual {v0}, LO4/F;->a()Lk2/x;

    .line 397
    .line 398
    .line 399
    move-result-object p0

    .line 400
    invoke-virtual {p0}, Lk2/x;->f()V

    .line 401
    .line 402
    .line 403
    if-eqz v1, :cond_f

    .line 404
    .line 405
    invoke-virtual {v1}, Landroid/app/Activity;->finish()V

    .line 406
    .line 407
    .line 408
    :cond_f
    return v4

    .line 409
    :cond_10
    iget v7, v11, LR4/o;->e:I

    .line 410
    .line 411
    iget-object v6, v6, LO4/G;->c:LO4/H;

    .line 412
    .line 413
    goto/16 :goto_4

    .line 414
    .line 415
    :cond_11
    :goto_6
    return v2

    .line 416
    :cond_12
    iget-object p0, v3, LR4/m;->f:Lbi/l;

    .line 417
    .line 418
    invoke-virtual {p0}, Lbi/l;->isEmpty()Z

    .line 419
    .line 420
    .line 421
    move-result p0

    .line 422
    if-eqz p0, :cond_13

    .line 423
    .line 424
    return v2

    .line 425
    :cond_13
    invoke-virtual {v3}, LR4/m;->f()LO4/G;

    .line 426
    .line 427
    .line 428
    move-result-object p0

    .line 429
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 430
    .line 431
    .line 432
    iget-object p0, p0, LO4/G;->b:LR4/o;

    .line 433
    .line 434
    iget p0, p0, LR4/o;->e:I

    .line 435
    .line 436
    invoke-virtual {v3, p0, v4}, LR4/m;->l(IZ)Z

    .line 437
    .line 438
    .line 439
    move-result p0

    .line 440
    return p0
.end method

.method public final g(IZ)V
    .locals 0

    .line 1
    iget-object p0, p0, LO4/w;->b:LR4/m;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LR4/m;->l(IZ)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final h(LO4/w$b;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LO4/w;->b:LR4/m;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LR4/m;->p:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method
