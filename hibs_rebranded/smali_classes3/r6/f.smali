.class public Lr6/f;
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
    add-double/2addr v12, v10

    .line 44
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    .line 45
    .line 46
    .line 47
    move-result-wide v14

    .line 48
    mul-double v14, v14, v4

    .line 49
    .line 50
    mul-double v14, v14, v2

    .line 51
    .line 52
    add-double/2addr v12, v14

    .line 53
    mul-double v12, v12, v6

    .line 54
    .line 55
    const-wide/high16 v14, -0x4000000000000000L    # -2.0

    .line 56
    .line 57
    mul-double v14, v14, v6

    .line 58
    .line 59
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 60
    .line 61
    .line 62
    move-result-wide v16

    .line 63
    mul-double v16, v16, v10

    .line 64
    .line 65
    add-double v16, v8, v16

    .line 66
    .line 67
    mul-double v14, v14, v16

    .line 68
    .line 69
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 70
    .line 71
    .line 72
    move-result-wide v16

    .line 73
    mul-double v16, v16, v8

    .line 74
    .line 75
    add-double v16, v10, v16

    .line 76
    .line 77
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    .line 78
    .line 79
    .line 80
    move-result-wide v18

    .line 81
    mul-double v18, v18, v4

    .line 82
    .line 83
    mul-double v18, v18, v2

    .line 84
    .line 85
    sub-double v16, v16, v18

    .line 86
    .line 87
    mul-double v4, v6, v16

    .line 88
    .line 89
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 90
    .line 91
    .line 92
    move-result-wide v16

    .line 93
    mul-double v16, v16, v8

    .line 94
    .line 95
    sub-double v16, v10, v16

    .line 96
    .line 97
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    .line 98
    .line 99
    .line 100
    move-result-wide v18

    .line 101
    const-wide/high16 v20, 0x4000000000000000L    # 2.0

    .line 102
    .line 103
    mul-double v18, v18, v20

    .line 104
    .line 105
    mul-double v18, v18, v2

    .line 106
    .line 107
    move-wide/from16 p1, v4

    .line 108
    .line 109
    add-double v4, v16, v18

    .line 110
    .line 111
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 112
    .line 113
    .line 114
    move-result-wide v16

    .line 115
    mul-double v16, v16, v10

    .line 116
    .line 117
    sub-double v16, v8, v16

    .line 118
    .line 119
    move-wide/from16 p3, v4

    .line 120
    .line 121
    mul-double v4, v16, v20

    .line 122
    .line 123
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 124
    .line 125
    .line 126
    move-result-wide v0

    .line 127
    mul-double v8, v8, v0

    .line 128
    .line 129
    sub-double/2addr v10, v8

    .line 130
    invoke-static {v6, v7}, Ljava/lang/Math;->sqrt(D)D

    .line 131
    .line 132
    .line 133
    move-result-wide v0

    .line 134
    mul-double v0, v0, v20

    .line 135
    .line 136
    mul-double v0, v0, v2

    .line 137
    .line 138
    sub-double/2addr v10, v0

    .line 139
    new-instance v0, Lq6/b;

    .line 140
    .line 141
    invoke-direct {v0}, Lq6/b;-><init>()V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, v12, v13}, Lq6/b;->j(D)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, v14, v15}, Lq6/b;->k(D)V

    .line 148
    .line 149
    .line 150
    move-wide/from16 v6, p1

    .line 151
    .line 152
    invoke-virtual {v0, v6, v7}, Lq6/b;->l(D)V

    .line 153
    .line 154
    .line 155
    move-wide/from16 v1, p3

    .line 156
    .line 157
    invoke-virtual {v0, v1, v2}, Lq6/b;->g(D)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v0, v4, v5}, Lq6/b;->h(D)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v0, v10, v11}, Lq6/b;->i(D)V

    .line 164
    .line 165
    .line 166
    return-object v0
.end method
