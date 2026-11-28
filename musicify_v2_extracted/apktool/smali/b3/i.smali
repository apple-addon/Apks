.class public final synthetic Lb3/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lb3/i;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb3/i;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lb3/i;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget v0, p0, Lb3/i;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz0/n;

    .line 7
    .line 8
    check-cast p2, Ljava/lang/Integer;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    and-int/lit8 v0, p2, 0x3

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    const/4 v2, 0x1

    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    move v0, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    and-int/2addr p2, v2

    .line 24
    invoke-interface {p1, p2, v0}, Lz0/n;->s(IZ)Z

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    if-eqz p2, :cond_3

    .line 29
    .line 30
    sget-object p2, Lq0/w;->a:Lz0/T;

    .line 31
    .line 32
    sget-object v0, Lq0/x;->a:Lz0/T;

    .line 33
    .line 34
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, LV0/y;

    .line 39
    .line 40
    iget-wide v0, v0, LV0/y;->a:J

    .line 41
    .line 42
    sget-object v3, Lq0/p;->a:Lz0/E1;

    .line 43
    .line 44
    invoke-interface {p1, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Lq0/o;

    .line 49
    .line 50
    invoke-virtual {v3}, Lq0/o;->d()Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    const-wide/high16 v4, 0x3fe0000000000000L    # 0.5

    .line 55
    .line 56
    if-eqz v3, :cond_1

    .line 57
    .line 58
    invoke-static {v0, v1}, LF3/m;->D(J)F

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    float-to-double v0, v0

    .line 63
    cmpl-double v0, v0, v4

    .line 64
    .line 65
    if-lez v0, :cond_2

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    invoke-static {v0, v1}, LF3/m;->D(J)F

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    float-to-double v0, v0

    .line 73
    cmpg-double v0, v0, v4

    .line 74
    .line 75
    if-gez v0, :cond_2

    .line 76
    .line 77
    :goto_1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_2
    const v0, 0x3f5eb852    # 0.87f

    .line 81
    .line 82
    .line 83
    :goto_2
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {p2, v0}, Lz0/T;->b(Ljava/lang/Object;)Lz0/P0;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    new-instance v0, Lq0/O0;

    .line 92
    .line 93
    iget-object v1, p0, Lb3/i;->c:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v1, LH0/h;

    .line 96
    .line 97
    iget-object p0, p0, Lb3/i;->b:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast p0, LH0/h;

    .line 100
    .line 101
    invoke-direct {v0, p0, v1}, Lq0/O0;-><init>(LH0/h;LH0/h;)V

    .line 102
    .line 103
    .line 104
    const p0, 0x49b349dc    # 1468731.5f

    .line 105
    .line 106
    .line 107
    invoke-static {p0, v2, v0, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    const/16 v0, 0x38

    .line 112
    .line 113
    invoke-static {p2, p0, p1, v0}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 114
    .line 115
    .line 116
    goto :goto_3

    .line 117
    :cond_3
    invoke-interface {p1}, Lz0/n;->I()V

    .line 118
    .line 119
    .line 120
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    .line 122
    return-object p0

    .line 123
    :pswitch_0
    move-object v4, p1

    .line 124
    check-cast v4, Lz0/n;

    .line 125
    .line 126
    check-cast p2, Ljava/lang/Integer;

    .line 127
    .line 128
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    and-int/lit8 p1, p1, 0x3

    .line 133
    .line 134
    const/4 p2, 0x2

    .line 135
    if-ne p1, p2, :cond_5

    .line 136
    .line 137
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    if-nez p1, :cond_4

    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_4
    invoke-interface {v4}, Lz0/n;->I()V

    .line 145
    .line 146
    .line 147
    goto/16 :goto_8

    .line 148
    .line 149
    :cond_5
    :goto_4
    iget-object p1, p0, Lb3/i;->b:Ljava/lang/Object;

    .line 150
    .line 151
    check-cast p1, Ljava/util/ArrayList;

    .line 152
    .line 153
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    const/4 p2, 0x0

    .line 158
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-eqz v0, :cond_b

    .line 163
    .line 164
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    add-int/lit8 v6, p2, 0x1

    .line 169
    .line 170
    const/4 v1, 0x0

    .line 171
    if-ltz p2, :cond_a

    .line 172
    .line 173
    check-cast v0, Lkotlin/Pair;

    .line 174
    .line 175
    invoke-virtual {v0}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    check-cast v2, Ljava/lang/Long;

    .line 180
    .line 181
    invoke-virtual {v0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    check-cast v0, Loi/q;

    .line 186
    .line 187
    const-wide/high16 v7, -0x8000000000000000L

    .line 188
    .line 189
    if-nez v2, :cond_6

    .line 190
    .line 191
    goto :goto_6

    .line 192
    :cond_6
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 193
    .line 194
    .line 195
    move-result-wide v9

    .line 196
    cmp-long v3, v9, v7

    .line 197
    .line 198
    if-eqz v3, :cond_7

    .line 199
    .line 200
    :goto_6
    move-object v1, v2

    .line 201
    :cond_7
    if-eqz v1, :cond_8

    .line 202
    .line 203
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 204
    .line 205
    .line 206
    move-result-wide v1

    .line 207
    goto :goto_7

    .line 208
    :cond_8
    const-wide/high16 v1, -0x4000000000000000L    # -2.0

    .line 209
    .line 210
    int-to-long v9, p2

    .line 211
    sub-long/2addr v1, v9

    .line 212
    :goto_7
    cmp-long p2, v1, v7

    .line 213
    .line 214
    if-eqz p2, :cond_9

    .line 215
    .line 216
    new-instance p2, Lb3/j;

    .line 217
    .line 218
    const/4 v3, 0x0

    .line 219
    invoke-direct {p2, v0, v3}, Lb3/j;-><init>(Ljava/lang/Object;I)V

    .line 220
    .line 221
    .line 222
    const v0, 0x549cd86d

    .line 223
    .line 224
    .line 225
    const/4 v3, 0x1

    .line 226
    invoke-static {v0, v3, p2, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 227
    .line 228
    .line 229
    move-result-object v3

    .line 230
    iget-object p2, p0, Lb3/i;->c:Ljava/lang/Object;

    .line 231
    .line 232
    check-cast p2, Lg3/a;

    .line 233
    .line 234
    const/16 v5, 0x180

    .line 235
    .line 236
    move-wide v0, v1

    .line 237
    move-object v2, p2

    .line 238
    invoke-static/range {v0 .. v5}, Lb3/t;->b(JLg3/a;LH0/h;Lz0/n;I)V

    .line 239
    .line 240
    .line 241
    move p2, v6

    .line 242
    goto :goto_5

    .line 243
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 244
    .line 245
    const-string p1, "Implicit list item ids exhausted."

    .line 246
    .line 247
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    throw p0

    .line 251
    :cond_a
    invoke-static {}, Lbi/o;->z()V

    .line 252
    .line 253
    .line 254
    throw v1

    .line 255
    :cond_b
    :goto_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 256
    .line 257
    return-object p0

    .line 258
    nop

    .line 259
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
