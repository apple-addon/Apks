.class public abstract Lb9/x;
.super Lb9/b;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lb9/x;",
        "Lb9/b;",
        "<init>",
        "()V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic j:I


# instance fields
.field public final e:Lz0/C0;

.field public final f:Lz0/C0;

.field public final g:Lz0/C0;

.field public final h:Lz0/C0;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lb9/b;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iput-object v1, p0, Lb9/x;->e:Lz0/C0;

    .line 10
    .line 11
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iput-object v1, p0, Lb9/x;->f:Lz0/C0;

    .line 16
    .line 17
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lb9/x;->g:Lz0/C0;

    .line 22
    .line 23
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 24
    .line 25
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Lb9/x;->h:Lz0/C0;

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public A1()I
    .locals 0

    .line 1
    const p0, 0x7f140172

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final B1()Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-virtual {v1, v2}, Landroid/os/LocaleList;->get(I)Ljava/util/Locale;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    sget v3, LY8/b;->a:I

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_0

    .line 40
    .line 41
    const-string v1, "US"

    .line 42
    .line 43
    :cond_0
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;->setCountry(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Lb9/b;->y1()Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    if-eqz p0, :cond_1

    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->isUnder13()Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    :cond_1
    invoke-virtual {v0, v2}, Lcom/apple/android/music/storeapi/model/responses/icloud/TosDataRequest;->setUnder13(Z)V

    .line 57
    .line 58
    .line 59
    return-object v0
.end method

.method public abstract C1()V
.end method

.method public final s1(Lz0/n;I)V
    .locals 14

    .line 1
    const v1, 0x317ade1c

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    const v1, -0x375f5027

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 18
    .line 19
    if-ne v1, v2, :cond_0

    .line 20
    .line 21
    new-instance v1, Lw0/W4;

    .line 22
    .line 23
    invoke-direct {v1}, Lw0/W4;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    check-cast v1, Lw0/W4;

    .line 30
    .line 31
    invoke-interface {p1}, Lz0/n;->J()V

    .line 32
    .line 33
    .line 34
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    const v4, -0x375f3c2c

    .line 37
    .line 38
    .line 39
    invoke-interface {p1, v4}, Lz0/n;->P(I)V

    .line 40
    .line 41
    .line 42
    and-int/lit8 v4, p2, 0xe

    .line 43
    .line 44
    xor-int/lit8 v4, v4, 0x6

    .line 45
    .line 46
    const/4 v5, 0x1

    .line 47
    const/4 v6, 0x0

    .line 48
    const/4 v8, 0x4

    .line 49
    if-le v4, v8, :cond_1

    .line 50
    .line 51
    invoke-interface {p1, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v9

    .line 55
    if-nez v9, :cond_2

    .line 56
    .line 57
    :cond_1
    and-int/lit8 v9, p2, 0x6

    .line 58
    .line 59
    if-ne v9, v8, :cond_3

    .line 60
    .line 61
    :cond_2
    move v9, v5

    .line 62
    goto :goto_0

    .line 63
    :cond_3
    move v9, v6

    .line 64
    :goto_0
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v10

    .line 68
    if-nez v9, :cond_4

    .line 69
    .line 70
    if-ne v10, v2, :cond_5

    .line 71
    .line 72
    :cond_4
    new-instance v10, Lb9/x$a;

    .line 73
    .line 74
    const/4 v9, 0x0

    .line 75
    invoke-direct {v10, p0, v9}, Lb9/x$a;-><init>(Lb9/x;Lkotlin/coroutines/Continuation;)V

    .line 76
    .line 77
    .line 78
    invoke-interface {p1, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    :cond_5
    check-cast v10, Loi/p;

    .line 82
    .line 83
    invoke-interface {p1}, Lz0/n;->J()V

    .line 84
    .line 85
    .line 86
    invoke-static {v3, v10, p1}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0}, Lb9/x;->A1()I

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    invoke-static {p1, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    iget-object v9, p0, Lb9/x;->h:Lz0/C0;

    .line 98
    .line 99
    invoke-virtual {v9}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v9

    .line 103
    check-cast v9, Ljava/lang/Boolean;

    .line 104
    .line 105
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 106
    .line 107
    .line 108
    move-result v9

    .line 109
    const v10, 0x7f140b16

    .line 110
    .line 111
    .line 112
    invoke-static {p1, v10}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v10

    .line 116
    const v11, -0x375efa55

    .line 117
    .line 118
    .line 119
    invoke-interface {p1, v11}, Lz0/n;->P(I)V

    .line 120
    .line 121
    .line 122
    if-le v4, v8, :cond_6

    .line 123
    .line 124
    invoke-interface {p1, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v11

    .line 128
    if-nez v11, :cond_7

    .line 129
    .line 130
    :cond_6
    and-int/lit8 v11, p2, 0x6

    .line 131
    .line 132
    if-ne v11, v8, :cond_8

    .line 133
    .line 134
    :cond_7
    move v11, v5

    .line 135
    goto :goto_1

    .line 136
    :cond_8
    move v11, v6

    .line 137
    :goto_1
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v12

    .line 141
    if-nez v11, :cond_9

    .line 142
    .line 143
    if-ne v12, v2, :cond_a

    .line 144
    .line 145
    :cond_9
    new-instance v12, LBa/A;

    .line 146
    .line 147
    const/4 v11, 0x3

    .line 148
    invoke-direct {v12, p0, v11}, LBa/A;-><init>(Ljava/lang/Object;I)V

    .line 149
    .line 150
    .line 151
    invoke-interface {p1, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    :cond_a
    check-cast v12, Loi/a;

    .line 155
    .line 156
    invoke-interface {p1}, Lz0/n;->J()V

    .line 157
    .line 158
    .line 159
    new-instance v11, La9/i;

    .line 160
    .line 161
    invoke-direct {v11, v10, v5, v12}, La9/i;-><init>(Ljava/lang/String;ZLoi/a;)V

    .line 162
    .line 163
    .line 164
    const v10, 0x7f140b15

    .line 165
    .line 166
    .line 167
    invoke-static {p1, v10}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v10

    .line 171
    iget-object v12, p0, Lb9/x;->e:Lz0/C0;

    .line 172
    .line 173
    invoke-virtual {v12}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v12

    .line 177
    check-cast v12, Ljava/lang/String;

    .line 178
    .line 179
    if-eqz v12, :cond_b

    .line 180
    .line 181
    move v12, v5

    .line 182
    goto :goto_2

    .line 183
    :cond_b
    move v12, v6

    .line 184
    :goto_2
    const v13, -0x375eba57

    .line 185
    .line 186
    .line 187
    invoke-interface {p1, v13}, Lz0/n;->P(I)V

    .line 188
    .line 189
    .line 190
    if-le v4, v8, :cond_c

    .line 191
    .line 192
    invoke-interface {p1, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    move-result v4

    .line 196
    if-nez v4, :cond_d

    .line 197
    .line 198
    :cond_c
    and-int/lit8 v4, p2, 0x6

    .line 199
    .line 200
    if-ne v4, v8, :cond_e

    .line 201
    .line 202
    :cond_d
    move v6, v5

    .line 203
    :cond_e
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 204
    .line 205
    .line 206
    move-result-object v4

    .line 207
    if-nez v6, :cond_f

    .line 208
    .line 209
    if-ne v4, v2, :cond_10

    .line 210
    .line 211
    :cond_f
    new-instance v4, LG5/d;

    .line 212
    .line 213
    const/4 v2, 0x1

    .line 214
    invoke-direct {v4, p0, v2}, LG5/d;-><init>(Ljava/lang/Object;I)V

    .line 215
    .line 216
    .line 217
    invoke-interface {p1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    :cond_10
    check-cast v4, Loi/a;

    .line 221
    .line 222
    invoke-interface {p1}, Lz0/n;->J()V

    .line 223
    .line 224
    .line 225
    move-object v2, v3

    .line 226
    new-instance v3, La9/i;

    .line 227
    .line 228
    invoke-direct {v3, v10, v12, v4}, La9/i;-><init>(Ljava/lang/String;ZLoi/a;)V

    .line 229
    .line 230
    .line 231
    new-instance v4, Lb9/x$b;

    .line 232
    .line 233
    invoke-direct {v4, v1}, Lb9/x$b;-><init>(Lw0/W4;)V

    .line 234
    .line 235
    .line 236
    const v6, 0x139301ab

    .line 237
    .line 238
    .line 239
    invoke-static {v6, v5, v4, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 240
    .line 241
    .line 242
    move-result-object v4

    .line 243
    new-instance v6, Lb9/x$c;

    .line 244
    .line 245
    invoke-direct {v6, p0, v1}, Lb9/x$c;-><init>(Lb9/x;Lw0/W4;)V

    .line 246
    .line 247
    .line 248
    const v0, -0x6ec55c6

    .line 249
    .line 250
    .line 251
    invoke-static {v0, v5, v6, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 252
    .line 253
    .line 254
    move-result-object v6

    .line 255
    const/high16 v8, 0x1b0000

    .line 256
    .line 257
    const/4 v1, 0x0

    .line 258
    move-object v7, p1

    .line 259
    move-object v0, v2

    .line 260
    move-object v5, v4

    .line 261
    move v2, v9

    .line 262
    move-object v4, v11

    .line 263
    invoke-static/range {v0 .. v8}, La9/h;->a(Ljava/lang/String;LO0/i$a;ZLa9/i;La9/i;LH0/h;LH0/h;Lz0/n;I)V

    .line 264
    .line 265
    .line 266
    invoke-interface {p1}, Lz0/n;->J()V

    .line 267
    .line 268
    .line 269
    return-void
.end method

.method public final u1(Lcom/apple/android/music/common/viewmodel/a;)V
    .locals 2

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 7
    .line 8
    iget-object v1, p0, Lb9/x;->h:Lz0/C0;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-super {p0, p1}, Lb9/Z;->u1(Lcom/apple/android/music/common/viewmodel/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public abstract z1()V
.end method
