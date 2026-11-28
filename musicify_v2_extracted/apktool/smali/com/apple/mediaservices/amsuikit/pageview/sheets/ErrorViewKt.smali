.class public final Lcom/apple/mediaservices/amsuikit/pageview/sheets/ErrorViewKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u001a5\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a7\u0010\u000c\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u00002\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a\u000f\u0010\u000e\u001a\u00020\u0003H\u0003\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "",
        "message",
        "Lkotlin/Function0;",
        "",
        "onDismiss",
        "onRetry",
        "ErrorView",
        "(Ljava/lang/String;Loi/a;Loi/a;Lz0/n;I)V",
        "buttonLabel",
        "LO0/i;",
        "modifier",
        "onClick",
        "ErrorViewContents",
        "(Ljava/lang/String;Ljava/lang/String;LO0/i;Loi/a;Lz0/n;II)V",
        "Preview",
        "(Lz0/n;I)V",
        "AMSUIKit_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final ErrorView(Ljava/lang/String;Loi/a;Loi/a;Lz0/n;I)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "message"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onDismiss"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v0, 0x42dda069

    .line 12
    .line 13
    .line 14
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    and-int/lit8 p3, p4, 0x6

    .line 19
    .line 20
    if-nez p3, :cond_1

    .line 21
    .line 22
    invoke-virtual {v4, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    if-eqz p3, :cond_0

    .line 27
    .line 28
    const/4 p3, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p3, 0x2

    .line 31
    :goto_0
    or-int/2addr p3, p4

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move p3, p4

    .line 34
    :goto_1
    and-int/lit8 v0, p4, 0x30

    .line 35
    .line 36
    const/16 v8, 0x20

    .line 37
    .line 38
    if-nez v0, :cond_3

    .line 39
    .line 40
    invoke-virtual {v4, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    move v0, v8

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 v0, 0x10

    .line 49
    .line 50
    :goto_2
    or-int/2addr p3, v0

    .line 51
    :cond_3
    and-int/lit16 v0, p4, 0x180

    .line 52
    .line 53
    if-nez v0, :cond_5

    .line 54
    .line 55
    invoke-virtual {v4, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_4

    .line 60
    .line 61
    const/16 v0, 0x100

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    const/16 v0, 0x80

    .line 65
    .line 66
    :goto_3
    or-int/2addr p3, v0

    .line 67
    :cond_5
    and-int/lit16 v0, p3, 0x93

    .line 68
    .line 69
    const/16 v1, 0x92

    .line 70
    .line 71
    if-ne v0, v1, :cond_7

    .line 72
    .line 73
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_6

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_6
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 81
    .line 82
    .line 83
    move-object v5, v4

    .line 84
    goto/16 :goto_9

    .line 85
    .line 86
    :cond_7
    :goto_4
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 87
    .line 88
    const/4 v9, 0x0

    .line 89
    if-nez p2, :cond_8

    .line 90
    .line 91
    const v1, 0x3cf1330c

    .line 92
    .line 93
    .line 94
    invoke-virtual {v4, v1}, Lz0/q;->P(I)V

    .line 95
    .line 96
    .line 97
    sget v1, Lcom/apple/applemediaservices/amsuikit/R$string;->dialog_ok:I

    .line 98
    .line 99
    invoke-static {v4, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    const-string v2, "ok-button"

    .line 104
    .line 105
    invoke-static {v0, v2}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v4, v9}, Lz0/q;->Y(Z)V

    .line 110
    .line 111
    .line 112
    move-object v5, v4

    .line 113
    move-object v4, p1

    .line 114
    :goto_5
    move-object v3, v2

    .line 115
    move-object v2, v1

    .line 116
    goto :goto_6

    .line 117
    :cond_8
    const v1, 0x3cf36dc3

    .line 118
    .line 119
    .line 120
    invoke-virtual {v4, v1}, Lz0/q;->P(I)V

    .line 121
    .line 122
    .line 123
    sget v1, Lcom/apple/applemediaservices/amsuikit/R$string;->retry_button_text:I

    .line 124
    .line 125
    invoke-static {v4, v1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    const-string v2, "retry-button"

    .line 130
    .line 131
    invoke-static {v0, v2}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    invoke-virtual {v4, v9}, Lz0/q;->Y(Z)V

    .line 136
    .line 137
    .line 138
    move-object v5, v4

    .line 139
    move-object v4, p2

    .line 140
    goto :goto_5

    .line 141
    :goto_6
    and-int/lit8 v6, p3, 0xe

    .line 142
    .line 143
    const/4 v7, 0x0

    .line 144
    move-object v1, p0

    .line 145
    invoke-static/range {v1 .. v7}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ErrorViewKt;->ErrorViewContents(Ljava/lang/String;Ljava/lang/String;LO0/i;Loi/a;Lz0/n;II)V

    .line 146
    .line 147
    .line 148
    sget-object v1, LO0/c$a;->a:LO0/e;

    .line 149
    .line 150
    invoke-static {v1, v9}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    iget-wide v2, v5, Lz0/q;->T:J

    .line 155
    .line 156
    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    invoke-virtual {v5}, Lz0/q;->T()Lz0/J0;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    invoke-static {v0, v5}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 169
    .line 170
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    .line 172
    .line 173
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 174
    .line 175
    invoke-virtual {v5}, Lz0/q;->G()V

    .line 176
    .line 177
    .line 178
    iget-boolean v6, v5, Lz0/q;->S:Z

    .line 179
    .line 180
    if-eqz v6, :cond_9

    .line 181
    .line 182
    invoke-virtual {v5, v4}, Lz0/q;->H(Loi/a;)V

    .line 183
    .line 184
    .line 185
    goto :goto_7

    .line 186
    :cond_9
    invoke-virtual {v5}, Lz0/q;->r()V

    .line 187
    .line 188
    .line 189
    :goto_7
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 190
    .line 191
    invoke-static {v1, v4, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 192
    .line 193
    .line 194
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 195
    .line 196
    invoke-static {v3, v1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 197
    .line 198
    .line 199
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 204
    .line 205
    invoke-static {v5, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 206
    .line 207
    .line 208
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 209
    .line 210
    invoke-static {v5, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 211
    .line 212
    .line 213
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 214
    .line 215
    invoke-static {v0, v1, v5}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 216
    .line 217
    .line 218
    const v0, 0x4c5de2

    .line 219
    .line 220
    .line 221
    invoke-virtual {v5, v0}, Lz0/q;->P(I)V

    .line 222
    .line 223
    .line 224
    and-int/lit8 p3, p3, 0x70

    .line 225
    .line 226
    const/4 v0, 0x1

    .line 227
    if-ne p3, v8, :cond_a

    .line 228
    .line 229
    move p3, v0

    .line 230
    goto :goto_8

    .line 231
    :cond_a
    move p3, v9

    .line 232
    :goto_8
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v1

    .line 236
    if-nez p3, :cond_b

    .line 237
    .line 238
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 239
    .line 240
    if-ne v1, p3, :cond_c

    .line 241
    .line 242
    :cond_b
    new-instance v1, Lcb/B0;

    .line 243
    .line 244
    const/4 p3, 0x1

    .line 245
    invoke-direct {v1, p3, p1}, Lcb/B0;-><init>(ILoi/a;)V

    .line 246
    .line 247
    .line 248
    invoke-virtual {v5, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 249
    .line 250
    .line 251
    :cond_c
    move-object v3, v1

    .line 252
    check-cast v3, Loi/a;

    .line 253
    .line 254
    invoke-virtual {v5, v9}, Lz0/q;->Y(Z)V

    .line 255
    .line 256
    .line 257
    const/4 v6, 0x1

    .line 258
    const-wide/16 v1, 0x0

    .line 259
    .line 260
    move-object v4, v5

    .line 261
    const/4 v5, 0x0

    .line 262
    invoke-static/range {v1 .. v6}, Lcom/apple/mediaservices/amsuikit/ui/components/ModalTopBarKt;->ModalTopBar-3J-VO9M(JLoi/a;Lz0/n;II)V

    .line 263
    .line 264
    .line 265
    move-object v5, v4

    .line 266
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    .line 267
    .line 268
    .line 269
    :goto_9
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 270
    .line 271
    .line 272
    move-result-object p3

    .line 273
    if-eqz p3, :cond_d

    .line 274
    .line 275
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;

    .line 276
    .line 277
    invoke-direct {v0, p0, p1, p2, p4}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/h;-><init>(Ljava/lang/String;Loi/a;Loi/a;I)V

    .line 278
    .line 279
    .line 280
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 281
    .line 282
    :cond_d
    return-void
.end method

.method private static final ErrorView$lambda$2$lambda$1$lambda$0(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method

.method private static final ErrorView$lambda$3(Ljava/lang/String;Loi/a;Loi/a;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 2
    .line 3
    invoke-static {p3}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    invoke-static {p0, p1, p2, p4, p3}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ErrorViewKt;->ErrorView(Ljava/lang/String;Loi/a;Loi/a;Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static final ErrorViewContents(Ljava/lang/String;Ljava/lang/String;LO0/i;Loi/a;Lz0/n;II)V
    .locals 34
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LO0/i;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move/from16 v3, p5

    .line 8
    .line 9
    const-string v4, "message"

    .line 10
    .line 11
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v4, "buttonLabel"

    .line 15
    .line 16
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v4, "onClick"

    .line 20
    .line 21
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const v4, 0x4d02cb49    # 1.3714754E8f

    .line 25
    .line 26
    .line 27
    move-object/from16 v5, p4

    .line 28
    .line 29
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    and-int/lit8 v4, p6, 0x1

    .line 34
    .line 35
    if-eqz v4, :cond_0

    .line 36
    .line 37
    or-int/lit8 v4, v3, 0x6

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_0
    and-int/lit8 v4, v3, 0x6

    .line 41
    .line 42
    if-nez v4, :cond_2

    .line 43
    .line 44
    invoke-virtual {v7, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_1

    .line 49
    .line 50
    const/4 v4, 0x4

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    const/4 v4, 0x2

    .line 53
    :goto_0
    or-int/2addr v4, v3

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    move v4, v3

    .line 56
    :goto_1
    and-int/lit8 v5, p6, 0x2

    .line 57
    .line 58
    const/16 v6, 0x10

    .line 59
    .line 60
    if-eqz v5, :cond_3

    .line 61
    .line 62
    or-int/lit8 v4, v4, 0x30

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_3
    and-int/lit8 v5, v3, 0x30

    .line 66
    .line 67
    if-nez v5, :cond_5

    .line 68
    .line 69
    invoke-virtual {v7, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    if-eqz v5, :cond_4

    .line 74
    .line 75
    const/16 v5, 0x20

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_4
    move v5, v6

    .line 79
    :goto_2
    or-int/2addr v4, v5

    .line 80
    :cond_5
    :goto_3
    and-int/lit8 v5, p6, 0x4

    .line 81
    .line 82
    if-eqz v5, :cond_7

    .line 83
    .line 84
    or-int/lit16 v4, v4, 0x180

    .line 85
    .line 86
    :cond_6
    move-object/from16 v8, p2

    .line 87
    .line 88
    goto :goto_5

    .line 89
    :cond_7
    and-int/lit16 v8, v3, 0x180

    .line 90
    .line 91
    if-nez v8, :cond_6

    .line 92
    .line 93
    move-object/from16 v8, p2

    .line 94
    .line 95
    invoke-virtual {v7, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v9

    .line 99
    if-eqz v9, :cond_8

    .line 100
    .line 101
    const/16 v9, 0x100

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_8
    const/16 v9, 0x80

    .line 105
    .line 106
    :goto_4
    or-int/2addr v4, v9

    .line 107
    :goto_5
    and-int/lit8 v9, p6, 0x8

    .line 108
    .line 109
    const/16 v10, 0x800

    .line 110
    .line 111
    if-eqz v9, :cond_9

    .line 112
    .line 113
    or-int/lit16 v4, v4, 0xc00

    .line 114
    .line 115
    goto :goto_7

    .line 116
    :cond_9
    and-int/lit16 v9, v3, 0xc00

    .line 117
    .line 118
    if-nez v9, :cond_b

    .line 119
    .line 120
    invoke-virtual {v7, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v9

    .line 124
    if-eqz v9, :cond_a

    .line 125
    .line 126
    move v9, v10

    .line 127
    goto :goto_6

    .line 128
    :cond_a
    const/16 v9, 0x400

    .line 129
    .line 130
    :goto_6
    or-int/2addr v4, v9

    .line 131
    :cond_b
    :goto_7
    and-int/lit16 v9, v4, 0x493

    .line 132
    .line 133
    const/16 v11, 0x492

    .line 134
    .line 135
    if-ne v9, v11, :cond_d

    .line 136
    .line 137
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 138
    .line 139
    .line 140
    move-result v9

    .line 141
    if-nez v9, :cond_c

    .line 142
    .line 143
    goto :goto_8

    .line 144
    :cond_c
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 145
    .line 146
    .line 147
    move-object v12, v2

    .line 148
    move-object v3, v8

    .line 149
    goto/16 :goto_e

    .line 150
    .line 151
    :cond_d
    :goto_8
    sget-object v9, LO0/i$a;->a:LO0/i$a;

    .line 152
    .line 153
    if-eqz v5, :cond_e

    .line 154
    .line 155
    move-object v8, v9

    .line 156
    :cond_e
    const/high16 v5, 0x3f800000    # 1.0f

    .line 157
    .line 158
    invoke-static {v9, v5}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 159
    .line 160
    .line 161
    move-result-object v11

    .line 162
    int-to-float v6, v6

    .line 163
    const/16 v12, 0x55

    .line 164
    .line 165
    int-to-float v12, v12

    .line 166
    const/16 v13, 0x19

    .line 167
    .line 168
    int-to-float v13, v13

    .line 169
    invoke-static {v11, v6, v12, v6, v13}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    .line 170
    .line 171
    .line 172
    move-result-object v6

    .line 173
    sget-object v11, LS/e;->e:LS/e$c;

    .line 174
    .line 175
    sget-object v12, LO0/c$a;->n:LO0/e$a;

    .line 176
    .line 177
    const/16 v13, 0x36

    .line 178
    .line 179
    invoke-static {v11, v12, v7, v13}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 180
    .line 181
    .line 182
    move-result-object v11

    .line 183
    iget-wide v12, v7, Lz0/q;->T:J

    .line 184
    .line 185
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 186
    .line 187
    .line 188
    move-result v12

    .line 189
    invoke-virtual {v7}, Lz0/q;->T()Lz0/J0;

    .line 190
    .line 191
    .line 192
    move-result-object v13

    .line 193
    invoke-static {v6, v7}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    sget-object v14, Lo1/g;->I:Lo1/g$a;

    .line 198
    .line 199
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    sget-object v14, Lo1/g$a;->b:Lo1/E$a;

    .line 203
    .line 204
    invoke-virtual {v7}, Lz0/q;->G()V

    .line 205
    .line 206
    .line 207
    iget-boolean v15, v7, Lz0/q;->S:Z

    .line 208
    .line 209
    if-eqz v15, :cond_f

    .line 210
    .line 211
    invoke-virtual {v7, v14}, Lz0/q;->H(Loi/a;)V

    .line 212
    .line 213
    .line 214
    goto :goto_9

    .line 215
    :cond_f
    invoke-virtual {v7}, Lz0/q;->r()V

    .line 216
    .line 217
    .line 218
    :goto_9
    sget-object v14, Lo1/g$a;->f:Lo1/g$a$c;

    .line 219
    .line 220
    invoke-static {v11, v14, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 221
    .line 222
    .line 223
    sget-object v11, Lo1/g$a;->e:Lo1/g$a$e;

    .line 224
    .line 225
    invoke-static {v13, v11, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 226
    .line 227
    .line 228
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 229
    .line 230
    .line 231
    move-result-object v11

    .line 232
    sget-object v12, Lo1/g$a;->g:Lo1/g$a$b;

    .line 233
    .line 234
    invoke-static {v7, v11, v12}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 235
    .line 236
    .line 237
    sget-object v11, Lo1/g$a;->h:Lo1/g$a$a;

    .line 238
    .line 239
    invoke-static {v7, v11}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 240
    .line 241
    .line 242
    sget-object v11, Lo1/g$a;->d:Lo1/g$a$d;

    .line 243
    .line 244
    invoke-static {v6, v11, v7}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 245
    .line 246
    .line 247
    const-string v6, "error-view-message"

    .line 248
    .line 249
    invoke-static {v9, v6}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    sget-object v11, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->INSTANCE:Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;

    .line 254
    .line 255
    const/4 v12, 0x6

    .line 256
    invoke-virtual {v11, v7, v12}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getColorScheme(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;

    .line 257
    .line 258
    .line 259
    move-result-object v13

    .line 260
    invoke-virtual {v13}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;->getAppleColorScheme()Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;

    .line 261
    .line 262
    .line 263
    move-result-object v13

    .line 264
    invoke-virtual {v13}, Lcom/apple/mediaservices/amsuikit/ui/theme/AppleColorScheme;->getLabelPrimary-0d7_KjU()J

    .line 265
    .line 266
    .line 267
    move-result-wide v13

    .line 268
    invoke-virtual {v11, v7, v12}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTheme;->getTypography(Lz0/n;I)Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;

    .line 269
    .line 270
    .line 271
    move-result-object v11

    .line 272
    invoke-virtual {v11}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;->getTitle1Emph()Lz1/X;

    .line 273
    .line 274
    .line 275
    move-result-object v20

    .line 276
    new-instance v12, LK1/h;

    .line 277
    .line 278
    const/4 v11, 0x3

    .line 279
    invoke-direct {v12, v11}, LK1/h;-><init>(I)V

    .line 280
    .line 281
    .line 282
    and-int/lit8 v15, v4, 0xe

    .line 283
    .line 284
    or-int/lit8 v22, v15, 0x30

    .line 285
    .line 286
    const/16 v18, 0x0

    .line 287
    .line 288
    const/16 v19, 0x0

    .line 289
    .line 290
    move v15, v4

    .line 291
    move/from16 v16, v5

    .line 292
    .line 293
    const-wide/16 v4, 0x0

    .line 294
    .line 295
    move-object v1, v6

    .line 296
    const/4 v6, 0x0

    .line 297
    move-object/from16 v21, v7

    .line 298
    .line 299
    const/4 v7, 0x0

    .line 300
    move-object/from16 v17, v8

    .line 301
    .line 302
    const/4 v8, 0x0

    .line 303
    move-object/from16 v24, v9

    .line 304
    .line 305
    move/from16 v23, v10

    .line 306
    .line 307
    const-wide/16 v9, 0x0

    .line 308
    .line 309
    move/from16 v25, v11

    .line 310
    .line 311
    const/4 v11, 0x0

    .line 312
    move-wide v2, v13

    .line 313
    const-wide/16 v13, 0x0

    .line 314
    .line 315
    move/from16 v26, v15

    .line 316
    .line 317
    const/4 v15, 0x0

    .line 318
    move/from16 v27, v16

    .line 319
    .line 320
    const/16 v16, 0x0

    .line 321
    .line 322
    move-object/from16 v28, v17

    .line 323
    .line 324
    const/16 v17, 0x0

    .line 325
    .line 326
    move/from16 v29, v23

    .line 327
    .line 328
    const/16 v23, 0x0

    .line 329
    .line 330
    move-object/from16 v30, v24

    .line 331
    .line 332
    const v24, 0x1fbf8

    .line 333
    .line 334
    .line 335
    move/from16 v31, v26

    .line 336
    .line 337
    move-object/from16 v33, v28

    .line 338
    .line 339
    move-object/from16 v32, v30

    .line 340
    .line 341
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 342
    .line 343
    .line 344
    move-object/from16 v7, v21

    .line 345
    .line 346
    const/high16 v0, 0x3f800000    # 1.0f

    .line 347
    .line 348
    float-to-double v1, v0

    .line 349
    const-wide/16 v3, 0x0

    .line 350
    .line 351
    cmpl-double v1, v1, v3

    .line 352
    .line 353
    if-lez v1, :cond_10

    .line 354
    .line 355
    goto :goto_a

    .line 356
    :cond_10
    const-string v1, "invalid weight; must be greater than zero"

    .line 357
    .line 358
    invoke-static {v1}, LT/a;->a(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    :goto_a
    new-instance v1, LS/x0;

    .line 362
    .line 363
    const/4 v10, 0x1

    .line 364
    invoke-direct {v1, v0, v10}, LS/x0;-><init>(FZ)V

    .line 365
    .line 366
    .line 367
    invoke-static {v1, v7}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 368
    .line 369
    .line 370
    move-object/from16 v1, v32

    .line 371
    .line 372
    invoke-static {v1, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 373
    .line 374
    .line 375
    move-result-object v0

    .line 376
    move-object/from16 v11, v33

    .line 377
    .line 378
    invoke-interface {v0, v11}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 379
    .line 380
    .line 381
    move-result-object v1

    .line 382
    const v0, 0x4c5de2

    .line 383
    .line 384
    .line 385
    invoke-virtual {v7, v0}, Lz0/q;->P(I)V

    .line 386
    .line 387
    .line 388
    move/from16 v15, v31

    .line 389
    .line 390
    and-int/lit16 v0, v15, 0x1c00

    .line 391
    .line 392
    const/4 v2, 0x0

    .line 393
    const/16 v3, 0x800

    .line 394
    .line 395
    if-ne v0, v3, :cond_11

    .line 396
    .line 397
    move v0, v10

    .line 398
    goto :goto_b

    .line 399
    :cond_11
    move v0, v2

    .line 400
    :goto_b
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v3

    .line 404
    if-nez v0, :cond_13

    .line 405
    .line 406
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 407
    .line 408
    if-ne v3, v0, :cond_12

    .line 409
    .line 410
    goto :goto_c

    .line 411
    :cond_12
    move-object/from16 v12, p3

    .line 412
    .line 413
    goto :goto_d

    .line 414
    :cond_13
    :goto_c
    new-instance v3, LN5/B;

    .line 415
    .line 416
    const/16 v0, 0x9

    .line 417
    .line 418
    move-object/from16 v12, p3

    .line 419
    .line 420
    invoke-direct {v3, v12, v0}, LN5/B;-><init>(Ljava/lang/Object;I)V

    .line 421
    .line 422
    .line 423
    invoke-virtual {v7, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 424
    .line 425
    .line 426
    :goto_d
    move-object v6, v3

    .line 427
    check-cast v6, Loi/a;

    .line 428
    .line 429
    invoke-virtual {v7, v2}, Lz0/q;->Y(Z)V

    .line 430
    .line 431
    .line 432
    shr-int/lit8 v0, v15, 0x3

    .line 433
    .line 434
    and-int/lit8 v8, v0, 0xe

    .line 435
    .line 436
    const/4 v4, 0x0

    .line 437
    const/4 v5, 0x0

    .line 438
    const/4 v2, 0x0

    .line 439
    const/4 v3, 0x0

    .line 440
    const/16 v9, 0x3c

    .line 441
    .line 442
    move-object/from16 v0, p1

    .line 443
    .line 444
    invoke-static/range {v0 .. v9}, Lcom/apple/mediaservices/amsuikit/ui/components/LargeButtonKt;->LargeButton(Ljava/lang/String;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;Lz0/n;II)V

    .line 445
    .line 446
    .line 447
    invoke-virtual {v7, v10}, Lz0/q;->Y(Z)V

    .line 448
    .line 449
    .line 450
    move-object v3, v11

    .line 451
    :goto_e
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 452
    .line 453
    .line 454
    move-result-object v7

    .line 455
    if-eqz v7, :cond_14

    .line 456
    .line 457
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;

    .line 458
    .line 459
    move-object/from16 v1, p0

    .line 460
    .line 461
    move-object/from16 v2, p1

    .line 462
    .line 463
    move/from16 v5, p5

    .line 464
    .line 465
    move/from16 v6, p6

    .line 466
    .line 467
    move-object v4, v12

    .line 468
    invoke-direct/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/g;-><init>(Ljava/lang/String;Ljava/lang/String;LO0/i;Loi/a;II)V

    .line 469
    .line 470
    .line 471
    iput-object v0, v7, Lz0/S0;->d:Loi/p;

    .line 472
    .line 473
    :cond_14
    return-void
.end method

.method private static final ErrorViewContents$lambda$6$lambda$5$lambda$4(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method

.method private static final ErrorViewContents$lambda$7(Ljava/lang/String;Ljava/lang/String;LO0/i;Loi/a;IILz0/n;I)Lkotlin/Unit;
    .locals 7

    .line 1
    or-int/lit8 p4, p4, 0x1

    .line 2
    .line 3
    invoke-static {p4}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v5

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move v6, p5

    .line 12
    move-object v4, p6

    .line 13
    invoke-static/range {v0 .. v6}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ErrorViewKt;->ErrorViewContents(Ljava/lang/String;Ljava/lang/String;LO0/i;Loi/a;Lz0/n;II)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method

.method private static final Preview(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, -0x56ef283b

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v9

    .line 8
    if-nez p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 18
    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    sget-object p0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$ErrorViewKt;->INSTANCE:Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$ErrorViewKt;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ComposableSingletons$ErrorViewKt;->getLambda$-1585085303$AMSUIKit_release()Loi/p;

    .line 24
    .line 25
    .line 26
    move-result-object v8

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    const/4 v1, 0x0

    .line 30
    const/4 v2, 0x0

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    const/high16 v10, 0xc00000

    .line 35
    .line 36
    const/16 v11, 0x7f

    .line 37
    .line 38
    invoke-static/range {v1 .. v11}, Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitThemeKt;->AMSUIKitTheme(ZZLcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitModalBottomSheetTheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitConstants;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUiKitColorScheme;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitTypography;Lcom/apple/mediaservices/amsuikit/ui/theme/AMSUIKitWebContainerTheme;Loi/p;Lz0/n;II)V

    .line 39
    .line 40
    .line 41
    :goto_1
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    if-eqz p0, :cond_2

    .line 46
    .line 47
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/sheets/i;

    .line 48
    .line 49
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/i;-><init>(I)V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lz0/S0;->d:Loi/p;

    .line 53
    .line 54
    :cond_2
    return-void
.end method

.method private static final Preview$lambda$8(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    or-int/lit8 p0, p0, 0x1

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ErrorViewKt;->Preview(Lz0/n;I)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method public static synthetic a(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ErrorViewKt;->ErrorViewContents$lambda$6$lambda$5$lambda$4(Loi/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Ljava/lang/String;Ljava/lang/String;LO0/i;Loi/a;IILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ErrorViewKt;->ErrorViewContents$lambda$7(Ljava/lang/String;Ljava/lang/String;LO0/i;Loi/a;IILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Loi/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ErrorViewKt;->ErrorView$lambda$2$lambda$1$lambda$0(Loi/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ErrorViewKt;->Preview$lambda$8(ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Ljava/lang/String;Loi/a;Loi/a;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/mediaservices/amsuikit/pageview/sheets/ErrorViewKt;->ErrorView$lambda$3(Ljava/lang/String;Loi/a;Loi/a;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
