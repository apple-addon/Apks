.class public final Lb0/V1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/a0;


# instance fields
.field public final a:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Ljava/util/List<",
            "LU0/d;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/a;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "Loi/a<",
            "+",
            "Ljava/util/List<",
            "LU0/d;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/V1;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/V1;->b:Loi/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/d0;",
            "Ljava/util/List<",
            "+",
            "Lm1/Z;",
            ">;J)",
            "Lm1/b0;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    new-instance v2, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 12
    .line 13
    .line 14
    move-object v3, v1

    .line 15
    check-cast v3, Ljava/util/Collection;

    .line 16
    .line 17
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    const/4 v6, 0x0

    .line 22
    :goto_0
    if-ge v6, v4, :cond_1

    .line 23
    .line 24
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v7

    .line 28
    move-object v8, v7

    .line 29
    check-cast v8, Lm1/Z;

    .line 30
    .line 31
    invoke-interface {v8}, Lm1/u;->d()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v8

    .line 35
    instance-of v8, v8, Lb0/Y1;

    .line 36
    .line 37
    if-nez v8, :cond_0

    .line 38
    .line 39
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    :cond_0
    add-int/lit8 v6, v6, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget-object v4, v0, Lb0/V1;->b:Loi/a;

    .line 46
    .line 47
    invoke-interface {v4}, Loi/a;->invoke()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    check-cast v4, Ljava/util/List;

    .line 52
    .line 53
    if-eqz v4, :cond_5

    .line 54
    .line 55
    new-instance v7, Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 58
    .line 59
    .line 60
    move-result v8

    .line 61
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 62
    .line 63
    .line 64
    move-object v8, v4

    .line 65
    check-cast v8, Ljava/util/Collection;

    .line 66
    .line 67
    invoke-interface {v8}, Ljava/util/Collection;->size()I

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    const/4 v9, 0x0

    .line 72
    :goto_1
    if-ge v9, v8, :cond_4

    .line 73
    .line 74
    invoke-interface {v4, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v10

    .line 78
    check-cast v10, LU0/d;

    .line 79
    .line 80
    if-eqz v10, :cond_2

    .line 81
    .line 82
    new-instance v11, Lkotlin/Pair;

    .line 83
    .line 84
    invoke-virtual {v2, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v12

    .line 88
    check-cast v12, Lm1/Z;

    .line 89
    .line 90
    iget v13, v10, LU0/d;->c:F

    .line 91
    .line 92
    iget v14, v10, LU0/d;->a:F

    .line 93
    .line 94
    sub-float/2addr v13, v14

    .line 95
    float-to-double v5, v13

    .line 96
    invoke-static {v5, v6}, Ljava/lang/Math;->floor(D)D

    .line 97
    .line 98
    .line 99
    move-result-wide v5

    .line 100
    double-to-float v5, v5

    .line 101
    float-to-int v5, v5

    .line 102
    iget v6, v10, LU0/d;->d:F

    .line 103
    .line 104
    iget v10, v10, LU0/d;->b:F

    .line 105
    .line 106
    sub-float/2addr v6, v10

    .line 107
    move-object v13, v2

    .line 108
    move-object v15, v3

    .line 109
    float-to-double v2, v6

    .line 110
    invoke-static {v2, v3}, Ljava/lang/Math;->floor(D)D

    .line 111
    .line 112
    .line 113
    move-result-wide v2

    .line 114
    double-to-float v2, v2

    .line 115
    float-to-int v2, v2

    .line 116
    const/4 v3, 0x5

    .line 117
    invoke-static {v5, v2, v3}, LO1/b;->b(III)J

    .line 118
    .line 119
    .line 120
    move-result-wide v2

    .line 121
    invoke-interface {v12, v2, v3}, Lm1/Z;->z(J)Lm1/y0;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-static {v14}, Ljava/lang/Math;->round(F)I

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    .line 130
    .line 131
    .line 132
    move-result v5

    .line 133
    move-object v6, v4

    .line 134
    int-to-long v3, v3

    .line 135
    const/16 v10, 0x20

    .line 136
    .line 137
    shl-long/2addr v3, v10

    .line 138
    move-wide/from16 v16, v3

    .line 139
    .line 140
    int-to-long v3, v5

    .line 141
    const-wide v18, 0xffffffffL

    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    and-long v3, v3, v18

    .line 147
    .line 148
    or-long v3, v16, v3

    .line 149
    .line 150
    new-instance v5, LO1/j;

    .line 151
    .line 152
    invoke-direct {v5, v3, v4}, LO1/j;-><init>(J)V

    .line 153
    .line 154
    .line 155
    invoke-direct {v11, v2, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_2
    move-object v13, v2

    .line 160
    move-object v15, v3

    .line 161
    move-object v6, v4

    .line 162
    const/4 v11, 0x0

    .line 163
    :goto_2
    if-eqz v11, :cond_3

    .line 164
    .line 165
    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    :cond_3
    add-int/lit8 v9, v9, 0x1

    .line 169
    .line 170
    move-object v4, v6

    .line 171
    move-object v2, v13

    .line 172
    move-object v3, v15

    .line 173
    goto :goto_1

    .line 174
    :cond_4
    move-object v6, v7

    .line 175
    :goto_3
    move-object v15, v3

    .line 176
    goto :goto_4

    .line 177
    :cond_5
    const/4 v6, 0x0

    .line 178
    goto :goto_3

    .line 179
    :goto_4
    new-instance v2, Ljava/util/ArrayList;

    .line 180
    .line 181
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 182
    .line 183
    .line 184
    move-result v3

    .line 185
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 186
    .line 187
    .line 188
    invoke-interface {v15}, Ljava/util/Collection;->size()I

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    const/4 v5, 0x0

    .line 193
    :goto_5
    if-ge v5, v3, :cond_7

    .line 194
    .line 195
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v4

    .line 199
    move-object v7, v4

    .line 200
    check-cast v7, Lm1/Z;

    .line 201
    .line 202
    invoke-interface {v7}, Lm1/u;->d()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v7

    .line 206
    instance-of v7, v7, Lb0/Y1;

    .line 207
    .line 208
    if-eqz v7, :cond_6

    .line 209
    .line 210
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    :cond_6
    add-int/lit8 v5, v5, 0x1

    .line 214
    .line 215
    goto :goto_5

    .line 216
    :cond_7
    iget-object v0, v0, Lb0/V1;->a:Loi/a;

    .line 217
    .line 218
    invoke-static {v2, v0}, Lb0/S;->d(Ljava/util/List;Loi/a;)Ljava/util/ArrayList;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    invoke-static/range {p3 .. p4}, LO1/a;->h(J)I

    .line 223
    .line 224
    .line 225
    move-result v1

    .line 226
    invoke-static/range {p3 .. p4}, LO1/a;->g(J)I

    .line 227
    .line 228
    .line 229
    move-result v2

    .line 230
    new-instance v3, LAa/h;

    .line 231
    .line 232
    const/4 v4, 0x4

    .line 233
    invoke-direct {v3, v6, v4, v0}, LAa/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    sget-object v0, Lbi/y;->a:Lbi/y;

    .line 237
    .line 238
    move-object/from16 v4, p1

    .line 239
    .line 240
    invoke-interface {v4, v1, v2, v0, v3}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    return-object v0
.end method
