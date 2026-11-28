.class public abstract Le2/e;
.super LX1/o;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le2/e$e;,
        Le2/e$b;,
        Le2/e$m;,
        Le2/e$l;,
        Le2/e$k;,
        Le2/e$j;,
        Le2/e$i;,
        Le2/e$d;,
        Le2/e$h;,
        Le2/e$g;,
        Le2/e$f;,
        Le2/e$a;,
        Le2/e$c;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LX1/o;->b:I

    .line 6
    .line 7
    const/16 v1, 0xa

    .line 8
    .line 9
    new-array v2, v1, [I

    .line 10
    .line 11
    iput-object v2, p0, LX1/o;->c:[I

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    new-array v2, v2, [I

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    const/4 v4, 0x3

    .line 18
    aput v4, v2, v3

    .line 19
    .line 20
    aput v1, v2, v0

    .line 21
    .line 22
    sget-object v1, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 23
    .line 24
    invoke-static {v1, v2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, [[F

    .line 29
    .line 30
    iput-object v1, p0, LX1/o;->d:[[F

    .line 31
    .line 32
    new-array v1, v4, [F

    .line 33
    .line 34
    iput-object v1, p0, LX1/o;->g:[F

    .line 35
    .line 36
    iput-boolean v0, p0, LX1/o;->h:Z

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final d(FJLM0/k;Landroid/view/View;)F
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v3, p4

    .line 6
    .line 7
    move-object/from16 v4, p5

    .line 8
    .line 9
    iget-object v5, v0, LX1/o;->a:LX1/b;

    .line 10
    .line 11
    move/from16 v6, p1

    .line 12
    .line 13
    float-to-double v6, v6

    .line 14
    iget-object v8, v0, LX1/o;->g:[F

    .line 15
    .line 16
    invoke-virtual {v5, v6, v7, v8}, LX1/b;->d(D[F)V

    .line 17
    .line 18
    .line 19
    iget-object v5, v0, LX1/o;->g:[F

    .line 20
    .line 21
    const/4 v6, 0x1

    .line 22
    aget v7, v5, v6

    .line 23
    .line 24
    const/4 v8, 0x0

    .line 25
    cmpl-float v9, v7, v8

    .line 26
    .line 27
    const/4 v10, 0x2

    .line 28
    const/4 v11, 0x0

    .line 29
    if-nez v9, :cond_0

    .line 30
    .line 31
    iput-boolean v11, v0, LX1/o;->h:Z

    .line 32
    .line 33
    aget v0, v5, v10

    .line 34
    .line 35
    return v0

    .line 36
    :cond_0
    iget v5, v0, Le2/e;->last_cycle:F

    .line 37
    .line 38
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_1

    .line 43
    .line 44
    iget-object v5, v0, LX1/o;->f:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v3, v4, v5}, LM0/k;->f(Landroid/view/View;Ljava/lang/String;)F

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    iput v5, v0, Le2/e;->last_cycle:F

    .line 51
    .line 52
    iget v5, v0, Le2/e;->last_cycle:F

    .line 53
    .line 54
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_1

    .line 59
    .line 60
    iput v8, v0, Le2/e;->last_cycle:F

    .line 61
    .line 62
    :cond_1
    iget-wide v12, v0, Le2/e;->last_time:J

    .line 63
    .line 64
    sub-long v12, v1, v12

    .line 65
    .line 66
    iget v5, v0, Le2/e;->last_cycle:F

    .line 67
    .line 68
    float-to-double v14, v5

    .line 69
    long-to-double v12, v12

    .line 70
    const-wide v16, 0x3e112e0be826d695L    # 1.0E-9

    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    mul-double v12, v12, v16

    .line 76
    .line 77
    move/from16 p1, v8

    .line 78
    .line 79
    move v5, v9

    .line 80
    float-to-double v8, v7

    .line 81
    mul-double/2addr v12, v8

    .line 82
    add-double/2addr v12, v14

    .line 83
    const-wide/high16 v7, 0x3ff0000000000000L    # 1.0

    .line 84
    .line 85
    rem-double/2addr v12, v7

    .line 86
    double-to-float v7, v12

    .line 87
    iput v7, v0, Le2/e;->last_cycle:F

    .line 88
    .line 89
    iget-object v7, v0, LX1/o;->f:Ljava/lang/String;

    .line 90
    .line 91
    iget v8, v0, Le2/e;->last_cycle:F

    .line 92
    .line 93
    iget-object v3, v3, LM0/k;->a:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v3, Ljava/util/HashMap;

    .line 96
    .line 97
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v9

    .line 101
    if-nez v9, :cond_2

    .line 102
    .line 103
    new-instance v9, Ljava/util/HashMap;

    .line 104
    .line 105
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 106
    .line 107
    .line 108
    new-array v12, v6, [F

    .line 109
    .line 110
    aput v8, v12, v11

    .line 111
    .line 112
    invoke-virtual {v9, v7, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v3, v4, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_2
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v9

    .line 123
    check-cast v9, Ljava/util/HashMap;

    .line 124
    .line 125
    if-nez v9, :cond_3

    .line 126
    .line 127
    new-instance v9, Ljava/util/HashMap;

    .line 128
    .line 129
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 130
    .line 131
    .line 132
    :cond_3
    invoke-virtual {v9, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v12

    .line 136
    if-nez v12, :cond_4

    .line 137
    .line 138
    new-array v12, v6, [F

    .line 139
    .line 140
    aput v8, v12, v11

    .line 141
    .line 142
    invoke-virtual {v9, v7, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v3, v4, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_4
    invoke-virtual {v9, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    check-cast v3, [F

    .line 154
    .line 155
    if-nez v3, :cond_5

    .line 156
    .line 157
    new-array v3, v11, [F

    .line 158
    .line 159
    :cond_5
    array-length v4, v3

    .line 160
    if-gtz v4, :cond_6

    .line 161
    .line 162
    invoke-static {v3, v6}, Ljava/util/Arrays;->copyOf([FI)[F

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    :cond_6
    aput v8, v3, v11

    .line 167
    .line 168
    invoke-virtual {v9, v7, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    :goto_0
    iput-wide v1, v0, Le2/e;->last_time:J

    .line 172
    .line 173
    iget-object v1, v0, LX1/o;->g:[F

    .line 174
    .line 175
    aget v1, v1, v11

    .line 176
    .line 177
    iget v2, v0, Le2/e;->last_cycle:F

    .line 178
    .line 179
    invoke-virtual {v0, v2}, LX1/o;->a(F)F

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    iget-object v3, v0, LX1/o;->g:[F

    .line 184
    .line 185
    aget v3, v3, v10

    .line 186
    .line 187
    mul-float/2addr v2, v1

    .line 188
    add-float/2addr v2, v3

    .line 189
    cmpl-float v1, v1, p1

    .line 190
    .line 191
    if-nez v1, :cond_8

    .line 192
    .line 193
    if-eqz v5, :cond_7

    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_7
    move v6, v11

    .line 197
    :cond_8
    :goto_1
    iput-boolean v6, v0, LX1/o;->h:Z

    .line 198
    .line 199
    return v2
.end method

.method public abstract e(FJLM0/k;Landroid/view/View;)Z
.end method
