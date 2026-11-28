.class public final Lw0/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/a0;


# direct methods
.method public static final a(Ljava/util/ArrayList;Lkotlin/jvm/internal/D;Lm1/d0;Ljava/util/ArrayList;Ljava/util/ArrayList;Lkotlin/jvm/internal/D;Ljava/util/ArrayList;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;)V
    .locals 2

    .line 1
    sget v0, Lw0/l;->d:F

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    iget v1, p1, Lkotlin/jvm/internal/D;->a:I

    .line 10
    .line 11
    invoke-interface {p2, v0}, LO1/c;->x0(F)I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    add-int/2addr p2, v1

    .line 16
    iput p2, p1, Lkotlin/jvm/internal/D;->a:I

    .line 17
    .line 18
    :cond_0
    invoke-static {p3}, Lbi/v;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p0, v0, p2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget p0, p5, Lkotlin/jvm/internal/D;->a:I

    .line 27
    .line 28
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-interface {p4, p0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    iget p0, p1, Lkotlin/jvm/internal/D;->a:I

    .line 36
    .line 37
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-interface {p6, p0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    iget p0, p1, Lkotlin/jvm/internal/D;->a:I

    .line 45
    .line 46
    iget p2, p5, Lkotlin/jvm/internal/D;->a:I

    .line 47
    .line 48
    add-int/2addr p0, p2

    .line 49
    iput p0, p1, Lkotlin/jvm/internal/D;->a:I

    .line 50
    .line 51
    iget p0, p7, Lkotlin/jvm/internal/D;->a:I

    .line 52
    .line 53
    iget p1, p8, Lkotlin/jvm/internal/D;->a:I

    .line 54
    .line 55
    invoke-static {p0, p1}, Ljava/lang/Math;->max(II)I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    iput p0, p7, Lkotlin/jvm/internal/D;->a:I

    .line 60
    .line 61
    invoke-virtual {p3}, Ljava/util/ArrayList;->clear()V

    .line 62
    .line 63
    .line 64
    iput v0, p8, Lkotlin/jvm/internal/D;->a:I

    .line 65
    .line 66
    iput v0, p5, Lkotlin/jvm/internal/D;->a:I

    .line 67
    .line 68
    return-void
.end method


# virtual methods
.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 17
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
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v9, p2

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v4, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    new-instance v6, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance v7, Lkotlin/jvm/internal/D;

    .line 21
    .line 22
    invoke-direct {v7}, Lkotlin/jvm/internal/D;-><init>()V

    .line 23
    .line 24
    .line 25
    new-instance v1, Lkotlin/jvm/internal/D;

    .line 26
    .line 27
    invoke-direct {v1}, Lkotlin/jvm/internal/D;-><init>()V

    .line 28
    .line 29
    .line 30
    new-instance v3, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    new-instance v8, Lkotlin/jvm/internal/D;

    .line 36
    .line 37
    invoke-direct {v8}, Lkotlin/jvm/internal/D;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance v5, Lkotlin/jvm/internal/D;

    .line 41
    .line 42
    invoke-direct {v5}, Lkotlin/jvm/internal/D;-><init>()V

    .line 43
    .line 44
    .line 45
    move-object v10, v9

    .line 46
    check-cast v10, Ljava/util/Collection;

    .line 47
    .line 48
    invoke-interface {v10}, Ljava/util/Collection;->size()I

    .line 49
    .line 50
    .line 51
    move-result v10

    .line 52
    const/4 v11, 0x0

    .line 53
    :goto_0
    if-ge v11, v10, :cond_3

    .line 54
    .line 55
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v12

    .line 59
    check-cast v12, Lm1/Z;

    .line 60
    .line 61
    move-wide/from16 v13, p3

    .line 62
    .line 63
    invoke-interface {v12, v13, v14}, Lm1/Z;->z(J)Lm1/y0;

    .line 64
    .line 65
    .line 66
    move-result-object v12

    .line 67
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 68
    .line 69
    .line 70
    move-result v15

    .line 71
    sget v9, Lw0/l;->c:F

    .line 72
    .line 73
    if-nez v15, :cond_1

    .line 74
    .line 75
    iget v15, v8, Lkotlin/jvm/internal/D;->a:I

    .line 76
    .line 77
    invoke-interface {v2, v9}, LO1/c;->x0(F)I

    .line 78
    .line 79
    .line 80
    move-result v16

    .line 81
    add-int v16, v16, v15

    .line 82
    .line 83
    iget v15, v12, Lm1/y0;->a:I

    .line 84
    .line 85
    add-int v15, v16, v15

    .line 86
    .line 87
    move-object/from16 p0, v0

    .line 88
    .line 89
    invoke-static {v13, v14}, LO1/a;->h(J)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-gt v15, v0, :cond_0

    .line 94
    .line 95
    move-object/from16 v0, p0

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_0
    sget v0, Lw0/l;->a:F

    .line 99
    .line 100
    move-object/from16 v0, p0

    .line 101
    .line 102
    invoke-static/range {v0 .. v8}, Lw0/h;->a(Ljava/util/ArrayList;Lkotlin/jvm/internal/D;Lm1/d0;Ljava/util/ArrayList;Ljava/util/ArrayList;Lkotlin/jvm/internal/D;Ljava/util/ArrayList;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;)V

    .line 103
    .line 104
    .line 105
    :cond_1
    :goto_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 106
    .line 107
    .line 108
    move-result v15

    .line 109
    if-nez v15, :cond_2

    .line 110
    .line 111
    iget v15, v8, Lkotlin/jvm/internal/D;->a:I

    .line 112
    .line 113
    invoke-interface {v2, v9}, LO1/c;->x0(F)I

    .line 114
    .line 115
    .line 116
    move-result v9

    .line 117
    add-int/2addr v9, v15

    .line 118
    iput v9, v8, Lkotlin/jvm/internal/D;->a:I

    .line 119
    .line 120
    :cond_2
    invoke-virtual {v3, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    iget v9, v8, Lkotlin/jvm/internal/D;->a:I

    .line 124
    .line 125
    iget v15, v12, Lm1/y0;->a:I

    .line 126
    .line 127
    add-int/2addr v9, v15

    .line 128
    iput v9, v8, Lkotlin/jvm/internal/D;->a:I

    .line 129
    .line 130
    iget v9, v5, Lkotlin/jvm/internal/D;->a:I

    .line 131
    .line 132
    iget v12, v12, Lm1/y0;->b:I

    .line 133
    .line 134
    invoke-static {v9, v12}, Ljava/lang/Math;->max(II)I

    .line 135
    .line 136
    .line 137
    move-result v9

    .line 138
    iput v9, v5, Lkotlin/jvm/internal/D;->a:I

    .line 139
    .line 140
    add-int/lit8 v11, v11, 0x1

    .line 141
    .line 142
    move-object/from16 v9, p2

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_3
    move-wide/from16 v13, p3

    .line 146
    .line 147
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 148
    .line 149
    .line 150
    move-result v9

    .line 151
    if-nez v9, :cond_4

    .line 152
    .line 153
    sget v9, Lw0/l;->a:F

    .line 154
    .line 155
    invoke-static/range {v0 .. v8}, Lw0/h;->a(Ljava/util/ArrayList;Lkotlin/jvm/internal/D;Lm1/d0;Ljava/util/ArrayList;Ljava/util/ArrayList;Lkotlin/jvm/internal/D;Ljava/util/ArrayList;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;)V

    .line 156
    .line 157
    .line 158
    :cond_4
    iget v3, v7, Lkotlin/jvm/internal/D;->a:I

    .line 159
    .line 160
    invoke-static {v13, v14}, LO1/a;->j(J)I

    .line 161
    .line 162
    .line 163
    move-result v4

    .line 164
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    iget v1, v1, Lkotlin/jvm/internal/D;->a:I

    .line 169
    .line 170
    invoke-static {v13, v14}, LO1/a;->i(J)I

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    new-instance v4, Lw0/g;

    .line 179
    .line 180
    sget v5, Lw0/l;->a:F

    .line 181
    .line 182
    invoke-direct {v4, v0, v2, v3, v6}, Lw0/g;-><init>(Ljava/util/ArrayList;Lm1/d0;ILjava/util/ArrayList;)V

    .line 183
    .line 184
    .line 185
    sget-object v0, Lbi/y;->a:Lbi/y;

    .line 186
    .line 187
    invoke-interface {v2, v3, v1, v0, v4}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    return-object v0
.end method
