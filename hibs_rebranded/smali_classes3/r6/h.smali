.class public Lr6/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr6/m;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(DDDI)Lq6/b;
    .locals 22

    .line 1
    const-wide v0, 0x401921fb54442d18L    # 6.283185307179586

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    mul-double v0, v0, p1

    .line 7
    .line 8
    move/from16 v2, p7

    .line 9
    .line 10
    int-to-double v2, v2

    .line 11
    div-double/2addr v0, v2

    .line 12
    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    const-wide/high16 v4, 0x4000000000000000L    # 2.0

    .line 17
    .line 18
    mul-double v6, p3, v4

    .line 19
    .line 20
    div-double/2addr v2, v6

    .line 21
    const-wide/high16 v6, 0x4044000000000000L    # 40.0

    .line 22
    .line 23
    div-double v6, p5, v6

    .line 24
    .line 25
    const-wide/high16 v8, 0x4024000000000000L    # 10.0

    .line 26
    .line 27
    invoke-static {v8, v9, v6, v7}, Ljava/lang/Math;->pow(DD)D

    .line 28
    .line 29
    .line 30
    move-result-wide v6

    .line 31
    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    .line 32
    .line 33
    add-double v10, v6, v8

    .line 34
    .line 35
    sub-double v8, v6, v8

    .line 36
    .line 37
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 38
    .line 39
    .line 40
    move-result-wide v12

    .line 41
    mul-double v12, v12, v8

    .line 42
    .line 43
    sub-double v12, v10, v12

    .line 44
    .line 45
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    .line 46
    .line 47
    .line 48
    move-result-wide v14

    .line 49
    mul-double v14, v14, v4

    .line 50
    .line 51
    mul-double v14, v14, v2

    .line 52
    .line 53
    add-double/2addr v12, v14

    .line 54
    mul-double v12, v12, v6

    .line 55
    .line 56
    mul-double v14, v6, v4

    .line 57
    .line 58
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 59
    .line 60
    .line 61
    move-result-wide v16

    .line 62
    mul-double v16, v16, v10

    .line 63
    .line 64
    sub-double v16, v8, v16

    .line 65
    .line 66
    mul-double v14, v14, v16

    .line 67
    .line 68
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 69
    .line 70
    .line 71
    move-result-wide v16

    .line 72
    mul-double v16, v16, v8

    .line 73
    .line 74
    sub-double v16, v10, v16

    .line 75
    .line 76
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    .line 77
    .line 78
    .line 79
    move-result-wide v18

    .line 80
    mul-double v18, v18, v4

    .line 81
    .line 82
    mul-double v18, v18, v2

    .line 83
    .line 84
    sub-double v16, v16, v18

    .line 85
    .line 86
    mul-double v4, v6, v16

    .line 87
    .line 88
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 89
    .line 90
    .line 91
    move-result-wide v16

    .line 92
    mul-double v16, v16, v8

    .line 93
    .line 94
    add-double v16, v10, v16

    .line 95
    .line 96
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    .line 97
    .line 98
    .line 99
    move-result-wide v18

    .line 100
    const-wide/high16 v20, 0x4000000000000000L    # 2.0

    .line 101
    .line 102
    mul-double v18, v18, v20

    .line 103
    .line 104
    mul-double v18, v18, v2

    .line 105
    .line 106
    move-wide/from16 p3, v4

    .line 107
    .line 108
    add-double v4, v16, v18

    .line 109
    .line 110
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 111
    .line 112
    .line 113
    move-result-wide v16

    .line 114
    mul-double v16, v16, v10

    .line 115
    .line 116
    add-double v16, v8, v16

    .line 117
    .line 118
    const-wide/high16 v18, -0x4000000000000000L    # -2.0

    .line 119
    .line 120
    move-wide/from16 p5, v4

    .line 121
    .line 122
    mul-double v4, v16, v18

    .line 123
    .line 124
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 125
    .line 126
    .line 127
    move-result-wide v0

    .line 128
    mul-double v8, v8, v0

    .line 129
    .line 130
    add-double/2addr v10, v8

    .line 131
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    .line 132
    .line 133
    .line 134
    move-result-wide v0

    .line 135
    const-wide/high16 v6, 0x4000000000000000L    # 2.0

    .line 136
    .line 137
    mul-double v0, v0, v6

    .line 138
    .line 139
    mul-double v0, v0, v2

    .line 140
    .line 141
    sub-double/2addr v10, v0

    .line 142
    new-instance v0, Lq6/b;

    .line 143
    .line 144
    invoke-direct {v0}, Lq6/b;-><init>()V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, v12, v13}, Lq6/b;->j(D)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0, v14, v15}, Lq6/b;->k(D)V

    .line 151
    .line 152
    .line 153
    move-wide/from16 v6, p3

    .line 154
    .line 155
    invoke-virtual {v0, v6, v7}, Lq6/b;->l(D)V

    .line 156
    .line 157
    .line 158
    move-wide/from16 v1, p5

    .line 159
    .line 160
    invoke-virtual {v0, v1, v2}, Lq6/b;->g(D)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v0, v4, v5}, Lq6/b;->h(D)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0, v10, v11}, Lq6/b;->i(D)V

    .line 167
    .line 168
    .line 169
    return-object v0
.end method
