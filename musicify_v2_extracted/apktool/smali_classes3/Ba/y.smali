.class public final LBa/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/b1;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LBa/C$d;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:Lm1/A;

.field public final synthetic e:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;Loi/a;Lz0/t0;Lm1/A;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LBa/y;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, LBa/y;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, LBa/y;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, LBa/y;->d:Lm1/A;

    .line 11
    .line 12
    iput-object p5, p0, LBa/y;->e:Lz0/t0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, LS/b1;

    .line 2
    .line 3
    move-object v4, p2

    .line 4
    check-cast v4, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "$this$remember"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto/16 :goto_3

    .line 34
    .line 35
    :cond_1
    :goto_0
    const p1, 0x139cbeea

    .line 36
    .line 37
    .line 38
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, LBa/y;->c:Lz0/t0;

    .line 42
    .line 43
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 44
    .line 45
    iget-object p3, p0, LBa/y;->a:Ljava/util/List;

    .line 46
    .line 47
    if-nez p3, :cond_2

    .line 48
    .line 49
    move-object v7, v4

    .line 50
    goto/16 :goto_2

    .line 51
    .line 52
    :cond_2
    check-cast p3, Ljava/lang/Iterable;

    .line 53
    .line 54
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    const/4 v0, 0x0

    .line 59
    :goto_1
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_8

    .line 64
    .line 65
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    add-int/lit8 v10, v0, 0x1

    .line 70
    .line 71
    if-ltz v0, :cond_7

    .line 72
    .line 73
    check-cast v1, LBa/C$d;

    .line 74
    .line 75
    move v2, v0

    .line 76
    sget-object v0, LBa/C;->a:LBa/C;

    .line 77
    .line 78
    sget-object v3, LRb/n;->c:Lz0/E1;

    .line 79
    .line 80
    invoke-interface {v4, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    check-cast v5, Lbc/l;

    .line 85
    .line 86
    iget v5, v5, Lbc/l;->u:F

    .line 87
    .line 88
    move v6, v2

    .line 89
    new-instance v2, LS/T0;

    .line 90
    .line 91
    invoke-direct {v2, v5, v5, v5, v5}, LS/T0;-><init>(FFFF)V

    .line 92
    .line 93
    .line 94
    const v5, 0x139cf230

    .line 95
    .line 96
    .line 97
    invoke-interface {v4, v5}, Lz0/n;->P(I)V

    .line 98
    .line 99
    .line 100
    sget-object v5, LBa/j0;->a:LBa/j0;

    .line 101
    .line 102
    invoke-interface {v4, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    check-cast v3, Lbc/l;

    .line 107
    .line 108
    iget v3, v3, Lbc/l;->t:F

    .line 109
    .line 110
    invoke-static {p2, v3}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    check-cast v5, LBa/l0;

    .line 119
    .line 120
    invoke-static {v3, v5}, LBa/j0;->d(LO0/i;LBa/l0;)LO0/i;

    .line 121
    .line 122
    .line 123
    move-result-object v3

    .line 124
    const v5, 0x139cf875

    .line 125
    .line 126
    .line 127
    invoke-interface {v4, v5}, Lz0/n;->P(I)V

    .line 128
    .line 129
    .line 130
    iget-object v5, v1, LBa/C$d;->d:Loi/l;

    .line 131
    .line 132
    if-nez v5, :cond_3

    .line 133
    .line 134
    if-nez v6, :cond_6

    .line 135
    .line 136
    :cond_3
    const v5, 0x250405a2

    .line 137
    .line 138
    .line 139
    invoke-interface {v4, v5}, Lz0/n;->P(I)V

    .line 140
    .line 141
    .line 142
    invoke-interface {v4, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v5

    .line 146
    invoke-interface {v4, v6}, Lz0/n;->e(I)Z

    .line 147
    .line 148
    .line 149
    move-result v7

    .line 150
    or-int/2addr v5, v7

    .line 151
    iget-object v7, p0, LBa/y;->d:Lm1/A;

    .line 152
    .line 153
    invoke-interface {v4, v7}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v8

    .line 157
    or-int/2addr v5, v8

    .line 158
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v8

    .line 162
    if-nez v5, :cond_4

    .line 163
    .line 164
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 165
    .line 166
    if-ne v8, v5, :cond_5

    .line 167
    .line 168
    :cond_4
    new-instance v8, LBa/x;

    .line 169
    .line 170
    iget-object v5, p0, LBa/y;->e:Lz0/t0;

    .line 171
    .line 172
    invoke-direct {v8, v1, v6, v7, v5}, LBa/x;-><init>(LBa/C$d;ILm1/A;Lz0/t0;)V

    .line 173
    .line 174
    .line 175
    invoke-interface {v4, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    :cond_5
    check-cast v8, Loi/l;

    .line 179
    .line 180
    invoke-interface {v4}, Lz0/n;->J()V

    .line 181
    .line 182
    .line 183
    invoke-static {v3, v8}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    .line 184
    .line 185
    .line 186
    move-result-object v3

    .line 187
    :cond_6
    invoke-interface {v4}, Lz0/n;->J()V

    .line 188
    .line 189
    .line 190
    invoke-interface {v4}, Lz0/n;->J()V

    .line 191
    .line 192
    .line 193
    iget v5, v1, LBa/C$d;->b:I

    .line 194
    .line 195
    const/4 v6, 0x6

    .line 196
    invoke-static {v5, v4, v6}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 197
    .line 198
    .line 199
    move-result-object v5

    .line 200
    const/high16 v8, 0x180000

    .line 201
    .line 202
    const/4 v9, 0x0

    .line 203
    move-object v6, v1

    .line 204
    move-object v1, v3

    .line 205
    iget-object v3, v6, LBa/C$d;->a:Ljava/lang/String;

    .line 206
    .line 207
    move-object v7, v4

    .line 208
    move-object v4, v5

    .line 209
    iget-object v5, v6, LBa/C$d;->c:LV0/y;

    .line 210
    .line 211
    iget-object v6, v6, LBa/C$d;->e:Loi/a;

    .line 212
    .line 213
    invoke-virtual/range {v0 .. v9}, LBa/C;->f(LO0/i;LS/R0;Ljava/lang/String;Lb1/d;LV0/y;Loi/a;Lz0/n;II)V

    .line 214
    .line 215
    .line 216
    move-object v4, v7

    .line 217
    move v0, v10

    .line 218
    goto/16 :goto_1

    .line 219
    .line 220
    :cond_7
    invoke-static {}, Lbi/o;->z()V

    .line 221
    .line 222
    .line 223
    const/4 p0, 0x0

    .line 224
    throw p0

    .line 225
    :cond_8
    move-object v7, v4

    .line 226
    sget-object p3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 227
    .line 228
    :goto_2
    invoke-interface {v7}, Lz0/n;->J()V

    .line 229
    .line 230
    .line 231
    iget-object p3, p0, LBa/y;->b:Loi/a;

    .line 232
    .line 233
    if-eqz p3, :cond_9

    .line 234
    .line 235
    sget-object v0, LBa/C;->a:LBa/C;

    .line 236
    .line 237
    sget-object p3, LRb/n;->c:Lz0/E1;

    .line 238
    .line 239
    invoke-interface {v7, p3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    check-cast v1, Lbc/l;

    .line 244
    .line 245
    iget v1, v1, Lbc/l;->u:F

    .line 246
    .line 247
    new-instance v2, LS/T0;

    .line 248
    .line 249
    invoke-direct {v2, v1, v1, v1, v1}, LS/T0;-><init>(FFFF)V

    .line 250
    .line 251
    .line 252
    sget-object v1, LBa/j0;->a:LBa/j0;

    .line 253
    .line 254
    invoke-interface {v7, p3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    move-result-object p3

    .line 258
    check-cast p3, Lbc/l;

    .line 259
    .line 260
    iget p3, p3, Lbc/l;->t:F

    .line 261
    .line 262
    invoke-static {p2, p3}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 263
    .line 264
    .line 265
    move-result-object p2

    .line 266
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    check-cast p1, LBa/l0;

    .line 271
    .line 272
    invoke-static {p2, p1}, LBa/j0;->d(LO0/i;LBa/l0;)LO0/i;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    const/16 v5, 0xc00

    .line 277
    .line 278
    iget-object v3, p0, LBa/y;->b:Loi/a;

    .line 279
    .line 280
    move-object v4, v7

    .line 281
    invoke-virtual/range {v0 .. v5}, LBa/C;->g(LO0/i;LS/R0;Loi/a;Lz0/n;I)V

    .line 282
    .line 283
    .line 284
    :cond_9
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 285
    .line 286
    return-object p0
.end method
