.class public final Lv7/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/v;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lv7/I;

.field public final synthetic c:Z

.field public final synthetic d:LAa/f;

.field public final synthetic e:J


# direct methods
.method public constructor <init>(Ljava/lang/String;Lv7/I;ZLAa/f;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv7/D;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lv7/D;->b:Lv7/I;

    .line 7
    .line 8
    iput-boolean p3, p0, Lv7/D;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lv7/D;->d:LAa/f;

    .line 11
    .line 12
    iput-wide p5, p0, Lv7/D;->e:J

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/v;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v3, p3

    .line 12
    .line 13
    check-cast v3, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const-string v4, "$this$BoxWithConstraints"

    .line 20
    .line 21
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v4, v3, 0x6

    .line 25
    .line 26
    if-nez v4, :cond_1

    .line 27
    .line 28
    invoke-interface {v2, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_0

    .line 33
    .line 34
    const/4 v4, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v4, 0x2

    .line 37
    :goto_0
    or-int/2addr v3, v4

    .line 38
    :cond_1
    and-int/lit8 v3, v3, 0x13

    .line 39
    .line 40
    const/16 v4, 0x12

    .line 41
    .line 42
    if-ne v3, v4, :cond_3

    .line 43
    .line 44
    invoke-interface {v2}, Lz0/n;->j()Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-nez v3, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-interface {v2}, Lz0/n;->I()V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_8

    .line 55
    .line 56
    :cond_3
    :goto_1
    const v3, -0x60ec391f

    .line 57
    .line 58
    .line 59
    invoke-interface {v2, v3}, Lz0/n;->P(I)V

    .line 60
    .line 61
    .line 62
    iget-object v3, v0, Lv7/D;->b:Lv7/I;

    .line 63
    .line 64
    const/4 v4, 0x1

    .line 65
    invoke-static {v3, v4, v2}, LP0/o;->o(Lv7/I;ZLz0/n;)Lz1/X;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    invoke-static {v2}, Lz1/U;->a(Lz0/n;)Lz1/T;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-interface {v1}, LS/v;->c()J

    .line 74
    .line 75
    .line 76
    move-result-wide v8

    .line 77
    invoke-static {v8, v9}, LO1/a;->h(J)I

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    const v8, 0x7e42904d

    .line 82
    .line 83
    .line 84
    invoke-interface {v2, v8}, Lz0/n;->P(I)V

    .line 85
    .line 86
    .line 87
    iget-object v8, v0, Lv7/D;->a:Ljava/lang/String;

    .line 88
    .line 89
    invoke-interface {v2, v8}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v9

    .line 93
    invoke-interface {v2, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v10

    .line 97
    or-int/2addr v9, v10

    .line 98
    invoke-interface {v2, v6}, Lz0/n;->e(I)Z

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    or-int/2addr v6, v9

    .line 103
    invoke-interface {v2, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v9

    .line 107
    or-int/2addr v6, v9

    .line 108
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v9

    .line 112
    const/4 v12, 0x0

    .line 113
    if-nez v6, :cond_5

    .line 114
    .line 115
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 116
    .line 117
    if-ne v9, v6, :cond_4

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_4
    move-object v6, v8

    .line 121
    goto :goto_4

    .line 122
    :cond_5
    :goto_2
    invoke-interface {v1}, LS/v;->c()J

    .line 123
    .line 124
    .line 125
    move-result-wide v9

    .line 126
    invoke-static {v9, v10}, LO1/a;->h(J)I

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    const/16 v6, 0xd

    .line 131
    .line 132
    invoke-static {v1, v12, v6}, LO1/b;->b(III)J

    .line 133
    .line 134
    .line 135
    move-result-wide v9

    .line 136
    move-object v6, v8

    .line 137
    const/4 v8, 0x0

    .line 138
    const/16 v11, 0x3d8

    .line 139
    .line 140
    invoke-static/range {v5 .. v11}, Lz1/T;->a(Lz1/T;Ljava/lang/String;Lz1/X;IJI)Lz1/Q;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    iget-object v1, v1, Lz1/Q;->b:Lz1/s;

    .line 145
    .line 146
    iget v1, v1, Lz1/s;->f:I

    .line 147
    .line 148
    if-ne v1, v4, :cond_6

    .line 149
    .line 150
    goto :goto_3

    .line 151
    :cond_6
    move v4, v12

    .line 152
    :goto_3
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 153
    .line 154
    .line 155
    move-result-object v9

    .line 156
    invoke-interface {v2, v9}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    :goto_4
    check-cast v9, Ljava/lang/Boolean;

    .line 160
    .line 161
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    invoke-interface {v2}, Lz0/n;->J()V

    .line 166
    .line 167
    .line 168
    if-eqz v1, :cond_7

    .line 169
    .line 170
    :goto_5
    move-object/from16 v22, v7

    .line 171
    .line 172
    goto :goto_6

    .line 173
    :cond_7
    invoke-static {v3, v12, v2}, LP0/o;->o(Lv7/I;ZLz0/n;)Lz1/X;

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    goto :goto_5

    .line 178
    :goto_6
    invoke-interface {v2}, Lz0/n;->J()V

    .line 179
    .line 180
    .line 181
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    .line 182
    .line 183
    const-string v1, "com.apple.android.music:id/artist_name"

    .line 184
    .line 185
    invoke-static {v7, v1, v2}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    iget-boolean v3, v0, Lv7/D;->c:Z

    .line 190
    .line 191
    if-eqz v3, :cond_8

    .line 192
    .line 193
    sget-object v4, Lv7/E;->a:LO0/i;

    .line 194
    .line 195
    invoke-interface {v1, v4}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    :cond_8
    if-eqz v3, :cond_9

    .line 200
    .line 201
    goto :goto_7

    .line 202
    :cond_9
    iget-object v11, v0, Lv7/D;->d:LAa/f;

    .line 203
    .line 204
    const/4 v10, 0x0

    .line 205
    const/16 v12, 0xf

    .line 206
    .line 207
    const/4 v8, 0x0

    .line 208
    const/4 v9, 0x0

    .line 209
    invoke-static/range {v7 .. v12}, LK/U;->c(LO0/i;ZLjava/lang/String;Lw1/l;Loi/a;I)LO0/i;

    .line 210
    .line 211
    .line 212
    move-result-object v7

    .line 213
    :goto_7
    invoke-interface {v1, v7}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 214
    .line 215
    .line 216
    move-result-object v3

    .line 217
    const/16 v25, 0x180

    .line 218
    .line 219
    const v26, 0x1aff8

    .line 220
    .line 221
    .line 222
    iget-wide v4, v0, Lv7/D;->e:J

    .line 223
    .line 224
    move-object/from16 v23, v2

    .line 225
    .line 226
    move-object v2, v6

    .line 227
    const-wide/16 v6, 0x0

    .line 228
    .line 229
    const/4 v8, 0x0

    .line 230
    const/4 v9, 0x0

    .line 231
    const/4 v10, 0x0

    .line 232
    const-wide/16 v11, 0x0

    .line 233
    .line 234
    const/4 v13, 0x0

    .line 235
    const/4 v14, 0x0

    .line 236
    const-wide/16 v15, 0x0

    .line 237
    .line 238
    const/16 v17, 0x2

    .line 239
    .line 240
    const/16 v18, 0x0

    .line 241
    .line 242
    const/16 v19, 0x3

    .line 243
    .line 244
    const/16 v20, 0x0

    .line 245
    .line 246
    const/16 v21, 0x0

    .line 247
    .line 248
    const/16 v24, 0x0

    .line 249
    .line 250
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 251
    .line 252
    .line 253
    :goto_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 254
    .line 255
    return-object v0
.end method
