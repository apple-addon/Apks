.class public final Lg0/o;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LS1/T;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LS1/T;

    .line 2
    .line 3
    const/16 v1, 0xe

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v0, v2, v1}, LS1/T;-><init>(ZI)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lg0/o;->a:LS1/T;

    .line 10
    .line 11
    return-void
.end method

.method public static final a(Le0/g;Le0/c;Lz0/n;I)V
    .locals 7

    .line 1
    const v0, 0x71816bae

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v4

    .line 8
    invoke-virtual {v4, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const/4 v0, 0x4

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    move p2, v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p2, 0x2

    .line 18
    :goto_0
    or-int/2addr p2, p3

    .line 19
    invoke-virtual {v4, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    const/16 v1, 0x20

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/16 v1, 0x10

    .line 29
    .line 30
    :goto_1
    or-int/2addr p2, v1

    .line 31
    and-int/lit8 v1, p2, 0x13

    .line 32
    .line 33
    const/16 v2, 0x12

    .line 34
    .line 35
    const/4 v3, 0x1

    .line 36
    const/4 v5, 0x0

    .line 37
    if-eq v1, v2, :cond_2

    .line 38
    .line 39
    move v1, v3

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    move v1, v5

    .line 42
    :goto_2
    and-int/lit8 v2, p2, 0x1

    .line 43
    .line 44
    invoke-virtual {v4, v2, v1}, Lz0/q;->s(IZ)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_6

    .line 49
    .line 50
    const v1, -0x3c2b7b58

    .line 51
    .line 52
    .line 53
    invoke-virtual {v4, v1}, Lz0/q;->P(I)V

    .line 54
    .line 55
    .line 56
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 57
    .line 58
    invoke-virtual {v4, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Landroid/content/Context;

    .line 63
    .line 64
    invoke-virtual {v4, v5}, Lz0/q;->Y(Z)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v4, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    and-int/lit8 p2, p2, 0xe

    .line 72
    .line 73
    if-eq p2, v0, :cond_3

    .line 74
    .line 75
    move v3, v5

    .line 76
    :cond_3
    or-int p2, v2, v3

    .line 77
    .line 78
    invoke-virtual {v4, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    or-int/2addr p2, v0

    .line 83
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    if-nez p2, :cond_4

    .line 88
    .line 89
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 90
    .line 91
    if-ne v0, p2, :cond_5

    .line 92
    .line 93
    :cond_4
    new-instance v0, Lcom/apple/mediaservices/amsuikit/ui/components/e;

    .line 94
    .line 95
    const/4 p2, 0x1

    .line 96
    invoke-direct {v0, p1, v1, p0, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v4, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    :cond_5
    move-object v3, v0

    .line 103
    check-cast v3, Loi/l;

    .line 104
    .line 105
    const/4 v1, 0x0

    .line 106
    const/4 v2, 0x0

    .line 107
    const/4 v5, 0x0

    .line 108
    const/4 v6, 0x3

    .line 109
    invoke-static/range {v1 .. v6}, LN/n;->b(LO0/i;LN/d;Loi/l;Lz0/n;II)V

    .line 110
    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_6
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 114
    .line 115
    .line 116
    :goto_3
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    if-eqz p2, :cond_7

    .line 121
    .line 122
    new-instance v0, Lcom/apple/android/music/commerce/activities/g;

    .line 123
    .line 124
    invoke-direct {v0, p0, p1, p3}, Lcom/apple/android/music/commerce/activities/g;-><init>(Le0/g;Le0/c;I)V

    .line 125
    .line 126
    .line 127
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 128
    .line 129
    :cond_7
    return-void
.end method

.method public static final b(IJLz0/n;I)V
    .locals 19

    .line 1
    move/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    move/from16 v3, p4

    .line 6
    .line 7
    const v4, -0x49eca00d

    .line 8
    .line 9
    .line 10
    move-object/from16 v5, p3

    .line 11
    .line 12
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    and-int/lit8 v5, v3, 0x6

    .line 17
    .line 18
    const/4 v6, 0x4

    .line 19
    if-nez v5, :cond_1

    .line 20
    .line 21
    invoke-virtual {v4, v0}, Lz0/q;->e(I)Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    move v5, v6

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v5, 0x2

    .line 30
    :goto_0
    or-int/2addr v5, v3

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v5, v3

    .line 33
    :goto_1
    and-int/lit8 v7, v3, 0x30

    .line 34
    .line 35
    const/16 v8, 0x20

    .line 36
    .line 37
    if-nez v7, :cond_3

    .line 38
    .line 39
    invoke-virtual {v4, v1, v2}, Lz0/q;->f(J)Z

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    if-eqz v7, :cond_2

    .line 44
    .line 45
    move v7, v8

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    const/16 v7, 0x10

    .line 48
    .line 49
    :goto_2
    or-int/2addr v5, v7

    .line 50
    :cond_3
    and-int/lit8 v7, v5, 0x13

    .line 51
    .line 52
    const/4 v9, 0x1

    .line 53
    const/16 v10, 0x12

    .line 54
    .line 55
    const/4 v11, 0x0

    .line 56
    if-eq v7, v10, :cond_4

    .line 57
    .line 58
    move v7, v9

    .line 59
    goto :goto_3

    .line 60
    :cond_4
    move v7, v11

    .line 61
    :goto_3
    and-int/lit8 v10, v5, 0x1

    .line 62
    .line 63
    invoke-virtual {v4, v10, v7}, Lz0/q;->s(IZ)Z

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    if-eqz v7, :cond_d

    .line 68
    .line 69
    sget-object v7, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 70
    .line 71
    invoke-virtual {v4, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    check-cast v7, Landroid/content/Context;

    .line 76
    .line 77
    invoke-virtual {v4, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v10

    .line 81
    and-int/lit8 v12, v5, 0xe

    .line 82
    .line 83
    if-ne v12, v6, :cond_5

    .line 84
    .line 85
    move v6, v9

    .line 86
    goto :goto_4

    .line 87
    :cond_5
    move v6, v11

    .line 88
    :goto_4
    or-int/2addr v6, v10

    .line 89
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v10

    .line 93
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 94
    .line 95
    const/4 v13, -0x1

    .line 96
    if-nez v6, :cond_6

    .line 97
    .line 98
    if-ne v10, v12, :cond_7

    .line 99
    .line 100
    :cond_6
    filled-new-array {v0}, [I

    .line 101
    .line 102
    .line 103
    move-result-object v6

    .line 104
    invoke-virtual {v7, v6}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    .line 105
    .line 106
    .line 107
    move-result-object v6

    .line 108
    invoke-virtual {v6, v11, v13}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 109
    .line 110
    .line 111
    move-result v6

    .line 112
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object v10

    .line 116
    invoke-virtual {v4, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    :cond_7
    check-cast v10, Ljava/lang/Number;

    .line 120
    .line 121
    invoke-virtual {v10}, Ljava/lang/Number;->intValue()I

    .line 122
    .line 123
    .line 124
    move-result v6

    .line 125
    if-ne v6, v13, :cond_8

    .line 126
    .line 127
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    if-eqz v4, :cond_e

    .line 132
    .line 133
    new-instance v5, Lg0/l;

    .line 134
    .line 135
    invoke-direct {v5, v0, v1, v2, v3}, Lg0/l;-><init>(IJI)V

    .line 136
    .line 137
    .line 138
    iput-object v5, v4, Lz0/S0;->d:Loi/p;

    .line 139
    .line 140
    return-void

    .line 141
    :cond_8
    invoke-static {v6, v4, v11}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 142
    .line 143
    .line 144
    move-result-object v13

    .line 145
    and-int/lit8 v5, v5, 0x70

    .line 146
    .line 147
    if-ne v5, v8, :cond_9

    .line 148
    .line 149
    goto :goto_5

    .line 150
    :cond_9
    move v9, v11

    .line 151
    :goto_5
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v5

    .line 155
    if-nez v9, :cond_a

    .line 156
    .line 157
    if-ne v5, v12, :cond_c

    .line 158
    .line 159
    :cond_a
    const-wide/16 v5, 0x10

    .line 160
    .line 161
    cmp-long v5, v1, v5

    .line 162
    .line 163
    if-nez v5, :cond_b

    .line 164
    .line 165
    const/4 v5, 0x0

    .line 166
    goto :goto_6

    .line 167
    :cond_b
    new-instance v5, LV0/r;

    .line 168
    .line 169
    const/4 v6, 0x5

    .line 170
    invoke-direct {v5, v1, v2, v6}, LV0/r;-><init>(JI)V

    .line 171
    .line 172
    .line 173
    :goto_6
    invoke-virtual {v4, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    :cond_c
    move-object/from16 v17, v5

    .line 177
    .line 178
    check-cast v17, LV0/z;

    .line 179
    .line 180
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 181
    .line 182
    sget v6, LN/h;->j:F

    .line 183
    .line 184
    invoke-static {v5, v6}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 185
    .line 186
    .line 187
    move-result-object v12

    .line 188
    sget-object v15, Lm1/k$a;->b:Lm1/k$a$e;

    .line 189
    .line 190
    const/4 v14, 0x0

    .line 191
    const/16 v16, 0x0

    .line 192
    .line 193
    const/16 v18, 0x16

    .line 194
    .line 195
    invoke-static/range {v12 .. v18}, LS0/r;->a(LO0/i;LZ0/c;LO0/c;Lm1/k;FLV0/z;I)LO0/i;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    invoke-static {v5, v4, v11}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 200
    .line 201
    .line 202
    goto :goto_7

    .line 203
    :cond_d
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 204
    .line 205
    .line 206
    :goto_7
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 207
    .line 208
    .line 209
    move-result-object v4

    .line 210
    if-eqz v4, :cond_e

    .line 211
    .line 212
    new-instance v5, Lg0/m;

    .line 213
    .line 214
    invoke-direct {v5, v0, v1, v2, v3}, Lg0/m;-><init>(IJI)V

    .line 215
    .line 216
    .line 217
    iput-object v5, v4, Lz0/S0;->d:Loi/p;

    .line 218
    .line 219
    :cond_e
    return-void
.end method

.method public static final c(Le0/g;Li0/h;Loi/a;Lz0/n;I)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Le0/g;",
            "Li0/h;",
            "Loi/a<",
            "+",
            "Lm1/A;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, -0x799dedcc

    .line 2
    .line 3
    .line 4
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v5

    .line 8
    and-int/lit8 p3, p4, 0x6

    .line 9
    .line 10
    const/4 v0, 0x4

    .line 11
    if-nez p3, :cond_2

    .line 12
    .line 13
    and-int/lit8 p3, p4, 0x8

    .line 14
    .line 15
    if-nez p3, :cond_0

    .line 16
    .line 17
    invoke-virtual {v5, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v5, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    :goto_0
    if-eqz p3, :cond_1

    .line 27
    .line 28
    move p3, v0

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 p3, 0x2

    .line 31
    :goto_1
    or-int/2addr p3, p4

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    move p3, p4

    .line 34
    :goto_2
    and-int/lit8 v1, p4, 0x30

    .line 35
    .line 36
    const/16 v2, 0x20

    .line 37
    .line 38
    if-nez v1, :cond_5

    .line 39
    .line 40
    and-int/lit8 v1, p4, 0x40

    .line 41
    .line 42
    if-nez v1, :cond_3

    .line 43
    .line 44
    invoke-virtual {v5, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    goto :goto_3

    .line 49
    :cond_3
    invoke-virtual {v5, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    :goto_3
    if-eqz v1, :cond_4

    .line 54
    .line 55
    move v1, v2

    .line 56
    goto :goto_4

    .line 57
    :cond_4
    const/16 v1, 0x10

    .line 58
    .line 59
    :goto_4
    or-int/2addr p3, v1

    .line 60
    :cond_5
    and-int/lit16 v1, p4, 0x180

    .line 61
    .line 62
    if-nez v1, :cond_7

    .line 63
    .line 64
    invoke-virtual {v5, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_6

    .line 69
    .line 70
    const/16 v1, 0x100

    .line 71
    .line 72
    goto :goto_5

    .line 73
    :cond_6
    const/16 v1, 0x80

    .line 74
    .line 75
    :goto_5
    or-int/2addr p3, v1

    .line 76
    :cond_7
    and-int/lit16 v1, p3, 0x93

    .line 77
    .line 78
    const/4 v3, 0x1

    .line 79
    const/16 v4, 0x92

    .line 80
    .line 81
    const/4 v6, 0x0

    .line 82
    if-eq v1, v4, :cond_8

    .line 83
    .line 84
    move v1, v3

    .line 85
    goto :goto_6

    .line 86
    :cond_8
    move v1, v6

    .line 87
    :goto_6
    and-int/lit8 v4, p3, 0x1

    .line 88
    .line 89
    invoke-virtual {v5, v4, v1}, Lz0/q;->s(IZ)Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_11

    .line 94
    .line 95
    and-int/lit8 v1, p3, 0x70

    .line 96
    .line 97
    if-eq v1, v2, :cond_a

    .line 98
    .line 99
    and-int/lit8 v1, p3, 0x40

    .line 100
    .line 101
    if-eqz v1, :cond_9

    .line 102
    .line 103
    invoke-virtual {v5, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_9

    .line 108
    .line 109
    goto :goto_7

    .line 110
    :cond_9
    move v1, v6

    .line 111
    goto :goto_8

    .line 112
    :cond_a
    :goto_7
    move v1, v3

    .line 113
    :goto_8
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 118
    .line 119
    if-nez v1, :cond_b

    .line 120
    .line 121
    if-ne v2, v4, :cond_c

    .line 122
    .line 123
    :cond_b
    new-instance v2, Lg0/q;

    .line 124
    .line 125
    new-instance v1, LCk/q0;

    .line 126
    .line 127
    new-instance v7, LX/g;

    .line 128
    .line 129
    const/4 v8, 0x3

    .line 130
    invoke-direct {v7, p1, v8, p2}, LX/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    invoke-direct {v1, v7}, LCk/q0;-><init>(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    invoke-direct {v2, v1}, Lg0/q;-><init>(LCk/q0;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v5, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_c
    move-object v1, v2

    .line 143
    check-cast v1, Lg0/q;

    .line 144
    .line 145
    and-int/lit8 v2, p3, 0xe

    .line 146
    .line 147
    if-eq v2, v0, :cond_d

    .line 148
    .line 149
    and-int/lit8 p3, p3, 0x8

    .line 150
    .line 151
    if-eqz p3, :cond_e

    .line 152
    .line 153
    invoke-virtual {v5, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result p3

    .line 157
    if-eqz p3, :cond_e

    .line 158
    .line 159
    :cond_d
    move v6, v3

    .line 160
    :cond_e
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object p3

    .line 164
    if-nez v6, :cond_f

    .line 165
    .line 166
    if-ne p3, v4, :cond_10

    .line 167
    .line 168
    :cond_f
    new-instance p3, Lcom/apple/android/music/library2/q;

    .line 169
    .line 170
    const/4 v0, 0x3

    .line 171
    invoke-direct {p3, p0, v0}, Lcom/apple/android/music/library2/q;-><init>(Ljava/lang/Object;I)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v5, p3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    :cond_10
    move-object v2, p3

    .line 178
    check-cast v2, Loi/a;

    .line 179
    .line 180
    new-instance p3, Lg0/n;

    .line 181
    .line 182
    const/4 v0, 0x0

    .line 183
    invoke-direct {p3, p1, v0, p0}, Lg0/n;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    const v0, 0x4e63add6    # 9.5495514E8f

    .line 187
    .line 188
    .line 189
    invoke-static {v0, v3, p3, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 190
    .line 191
    .line 192
    move-result-object v4

    .line 193
    const/4 v7, 0x0

    .line 194
    sget-object v3, Lg0/o;->a:LS1/T;

    .line 195
    .line 196
    const/16 v6, 0xd80

    .line 197
    .line 198
    invoke-static/range {v1 .. v7}, LS1/k;->a(LS1/S;Loi/a;LS1/T;LH0/h;Lz0/n;II)V

    .line 199
    .line 200
    .line 201
    goto :goto_9

    .line 202
    :cond_11
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 203
    .line 204
    .line 205
    :goto_9
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 206
    .line 207
    .line 208
    move-result-object p3

    .line 209
    if-eqz p3, :cond_12

    .line 210
    .line 211
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/y;

    .line 212
    .line 213
    const/4 v5, 0x1

    .line 214
    move-object v1, p0

    .line 215
    move-object v2, p1

    .line 216
    move-object v3, p2

    .line 217
    move v4, p4

    .line 218
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/y;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lai/f;II)V

    .line 219
    .line 220
    .line 221
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 222
    .line 223
    :cond_12
    return-void
.end method

.method public static final d(LO0/i;LH0/h;Lz0/n;I)V
    .locals 3

    .line 1
    const v0, 0x52f9d6eb

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    and-int/lit8 v0, p3, 0x6

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p2, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x2

    .line 21
    :goto_0
    or-int/2addr v0, p3

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v0, p3

    .line 24
    :goto_1
    and-int/lit8 v1, p3, 0x30

    .line 25
    .line 26
    if-nez v1, :cond_3

    .line 27
    .line 28
    invoke-virtual {p2, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    const/16 v1, 0x20

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v1, 0x10

    .line 38
    .line 39
    :goto_2
    or-int/2addr v0, v1

    .line 40
    :cond_3
    and-int/lit8 v1, v0, 0x13

    .line 41
    .line 42
    const/16 v2, 0x12

    .line 43
    .line 44
    if-eq v1, v2, :cond_4

    .line 45
    .line 46
    const/4 v1, 0x1

    .line 47
    goto :goto_3

    .line 48
    :cond_4
    const/4 v1, 0x0

    .line 49
    :goto_3
    and-int/lit8 v2, v0, 0x1

    .line 50
    .line 51
    invoke-virtual {p2, v2, v1}, Lz0/q;->s(IZ)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_5

    .line 56
    .line 57
    sget-object v1, Li0/j;->a:Lz0/T;

    .line 58
    .line 59
    and-int/lit8 v2, v0, 0xe

    .line 60
    .line 61
    or-int/lit16 v2, v2, 0x1b0

    .line 62
    .line 63
    shl-int/lit8 v0, v0, 0x6

    .line 64
    .line 65
    and-int/lit16 v0, v0, 0x1c00

    .line 66
    .line 67
    or-int/2addr v0, v2

    .line 68
    invoke-static {p0, v1, p1, p2, v0}, Li0/g;->a(LO0/i;Lz0/T;LH0/h;Lz0/n;I)V

    .line 69
    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_5
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 73
    .line 74
    .line 75
    :goto_4
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    if-eqz p2, :cond_6

    .line 80
    .line 81
    new-instance v0, Lb0/f0;

    .line 82
    .line 83
    const/4 v1, 0x1

    .line 84
    invoke-direct {v0, p0, p1, p3, v1}, Lb0/f0;-><init>(Ljava/lang/Object;LH0/h;II)V

    .line 85
    .line 86
    .line 87
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 88
    .line 89
    :cond_6
    return-void
.end method
