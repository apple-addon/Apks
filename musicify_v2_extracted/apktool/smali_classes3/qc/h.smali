.class public final Lqc/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lg3/k;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, Lqc/h;->a:Z

    .line 5
    .line 6
    iput-object p1, p0, Lqc/h;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, p0, Lqc/h;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lg3/k;

    .line 6
    .line 7
    move-object/from16 v6, p2

    .line 8
    .line 9
    check-cast v6, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    const-string v2, "$this$Column"

    .line 19
    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v4, Ll3/f;

    .line 24
    .line 25
    sget-object v1, LX2/j;->e:Lz0/E1;

    .line 26
    .line 27
    invoke-interface {v6, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Lf3/a;

    .line 32
    .line 33
    iget-object v8, v2, Lf3/a;->t:Lm3/a;

    .line 34
    .line 35
    iget-boolean v13, v0, Lqc/h;->a:Z

    .line 36
    .line 37
    if-eqz v13, :cond_0

    .line 38
    .line 39
    sget-wide v2, Lqc/s;->f:J

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    sget-wide v2, Lqc/s;->e:J

    .line 43
    .line 44
    :goto_0
    new-instance v9, LO1/p;

    .line 45
    .line 46
    invoke-direct {v9, v2, v3}, LO1/p;-><init>(J)V

    .line 47
    .line 48
    .line 49
    const/4 v11, 0x0

    .line 50
    const/16 v12, 0x7c

    .line 51
    .line 52
    const/4 v10, 0x0

    .line 53
    move-object v7, v4

    .line 54
    invoke-direct/range {v7 .. v12}, Ll3/f;-><init>(Lm3/a;LO1/p;Ll3/b;Ll3/c;I)V

    .line 55
    .line 56
    .line 57
    sget-object v9, LX2/s$a;->a:LX2/s$a;

    .line 58
    .line 59
    invoke-static {v9}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    iget-object v2, v0, Lqc/h;->b:Ljava/lang/String;

    .line 64
    .line 65
    const/16 v7, 0xc00

    .line 66
    .line 67
    const/4 v8, 0x0

    .line 68
    const/4 v5, 0x1

    .line 69
    invoke-static/range {v2 .. v8}, Ll3/e;->a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V

    .line 70
    .line 71
    .line 72
    iget-object v2, v0, Lqc/h;->c:Ljava/lang/String;

    .line 73
    .line 74
    if-eqz v2, :cond_8

    .line 75
    .line 76
    invoke-static {v2}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_1

    .line 81
    .line 82
    goto/16 :goto_7

    .line 83
    .line 84
    :cond_1
    sget-object v2, LX2/j;->b:Lz0/E1;

    .line 85
    .line 86
    invoke-interface {v6, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    check-cast v2, Landroid/content/Context;

    .line 91
    .line 92
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-virtual {v2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    iget v2, v2, Landroid/content/res/Configuration;->fontScale:F

    .line 101
    .line 102
    sget-object v3, LX2/j;->a:Lz0/E1;

    .line 103
    .line 104
    invoke-interface {v6, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    check-cast v4, LO1/h;

    .line 109
    .line 110
    iget-wide v4, v4, LO1/h;->a:J

    .line 111
    .line 112
    invoke-static {v4, v5}, LO1/h;->b(J)F

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    invoke-interface {v6, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    check-cast v3, LO1/h;

    .line 121
    .line 122
    iget-wide v7, v3, LO1/h;->a:J

    .line 123
    .line 124
    invoke-static {v7, v8}, LO1/h;->c(J)F

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    sget v5, Loc/b;->i:F

    .line 129
    .line 130
    invoke-static {v3, v5}, LO1/f;->a(FF)I

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    const/4 v5, 0x1

    .line 135
    const/4 v7, 0x0

    .line 136
    if-gez v3, :cond_2

    .line 137
    .line 138
    move v3, v5

    .line 139
    goto :goto_1

    .line 140
    :cond_2
    move v3, v7

    .line 141
    :goto_1
    sget v8, Lqc/s;->l:F

    .line 142
    .line 143
    mul-float/2addr v8, v2

    .line 144
    invoke-static {v4, v8}, LO1/f;->a(FF)I

    .line 145
    .line 146
    .line 147
    move-result v8

    .line 148
    if-ltz v8, :cond_3

    .line 149
    .line 150
    move v8, v5

    .line 151
    goto :goto_2

    .line 152
    :cond_3
    move v8, v7

    .line 153
    :goto_2
    sget v10, Lqc/s;->m:F

    .line 154
    .line 155
    invoke-static {v4, v10}, LO1/f;->a(FF)I

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    const-wide/high16 v10, 0x3ff0000000000000L    # 1.0

    .line 160
    .line 161
    if-gez v4, :cond_4

    .line 162
    .line 163
    float-to-double v14, v2

    .line 164
    cmpl-double v4, v14, v10

    .line 165
    .line 166
    if-lez v4, :cond_4

    .line 167
    .line 168
    move v4, v5

    .line 169
    goto :goto_3

    .line 170
    :cond_4
    move v4, v7

    .line 171
    :goto_3
    if-eqz v3, :cond_5

    .line 172
    .line 173
    float-to-double v2, v2

    .line 174
    cmpl-double v2, v2, v10

    .line 175
    .line 176
    if-lez v2, :cond_5

    .line 177
    .line 178
    goto :goto_4

    .line 179
    :cond_5
    move v5, v7

    .line 180
    :goto_4
    if-eqz v13, :cond_6

    .line 181
    .line 182
    if-nez v4, :cond_8

    .line 183
    .line 184
    goto :goto_5

    .line 185
    :cond_6
    if-eqz v8, :cond_8

    .line 186
    .line 187
    if-nez v5, :cond_8

    .line 188
    .line 189
    :goto_5
    new-instance v14, Ll3/f;

    .line 190
    .line 191
    invoke-interface {v6, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    check-cast v1, Lf3/a;

    .line 196
    .line 197
    iget-object v15, v1, Lf3/a;->e:Lm3/a;

    .line 198
    .line 199
    if-eqz v13, :cond_7

    .line 200
    .line 201
    sget-wide v1, Lqc/s;->f:J

    .line 202
    .line 203
    goto :goto_6

    .line 204
    :cond_7
    sget-wide v1, Lqc/s;->e:J

    .line 205
    .line 206
    :goto_6
    new-instance v3, LO1/p;

    .line 207
    .line 208
    invoke-direct {v3, v1, v2}, LO1/p;-><init>(J)V

    .line 209
    .line 210
    .line 211
    const/16 v18, 0x0

    .line 212
    .line 213
    const/16 v19, 0x7c

    .line 214
    .line 215
    const/16 v17, 0x0

    .line 216
    .line 217
    move-object/from16 v16, v3

    .line 218
    .line 219
    invoke-direct/range {v14 .. v19}, Ll3/f;-><init>(Lm3/a;LO1/p;Ll3/b;Ll3/c;I)V

    .line 220
    .line 221
    .line 222
    move-object v7, v9

    .line 223
    sget v9, Lqc/s;->g:F

    .line 224
    .line 225
    const/4 v8, 0x0

    .line 226
    const/16 v12, 0xd

    .line 227
    .line 228
    const/4 v10, 0x0

    .line 229
    const/4 v11, 0x0

    .line 230
    invoke-static/range {v7 .. v12}, Lg3/t;->d(LX2/s;FFFFI)LX2/s;

    .line 231
    .line 232
    .line 233
    move-result-object v3

    .line 234
    const/16 v7, 0xc00

    .line 235
    .line 236
    const/4 v8, 0x0

    .line 237
    iget-object v2, v0, Lqc/h;->c:Ljava/lang/String;

    .line 238
    .line 239
    const/4 v5, 0x1

    .line 240
    move-object v4, v14

    .line 241
    invoke-static/range {v2 .. v8}, Ll3/e;->a(Ljava/lang/String;LX2/s;Ll3/f;ILz0/n;II)V

    .line 242
    .line 243
    .line 244
    :cond_8
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 245
    .line 246
    return-object v0
.end method
