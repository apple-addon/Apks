.class public final Lׅ/io0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/li0;


# instance fields
.field public A:J

.field public B:Z

.field public А:J

.field public final В:Lׅ/jo0;

.field public х:Lׅ/ho0;


# direct methods
.method public constructor <init>(Lׅ/jo0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/io0;->В:Lׅ/jo0;

    .line 5
    .line 6
    sget-object p1, Lׅ/ho0;->B:Lׅ/ho0;

    .line 7
    .line 8
    iput-object p1, p0, Lׅ/io0;->х:Lׅ/ho0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/io0;->B:Z

    .line 3
    .line 4
    return-void
.end method

.method public final А()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/io0;->B:Z

    .line 2
    .line 3
    return v0
.end method

.method public final В(IIILׅ/ej0;J)Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    iget-boolean v3, v0, Lׅ/io0;->B:Z

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    if-nez v3, :cond_0

    .line 11
    .line 12
    return v4

    .line 13
    :cond_0
    iget-object v3, v0, Lׅ/io0;->В:Lׅ/jo0;

    .line 14
    .line 15
    iget-object v5, v3, Lׅ/jo0;->T:Lׅ/nk0;

    .line 16
    .line 17
    iget v5, v5, Lׅ/nk0;->В:F

    .line 18
    .line 19
    const/high16 v6, 0x40800000    # 4.0f

    .line 20
    .line 21
    mul-float v6, v6, v5

    .line 22
    .line 23
    const/high16 v7, 0x40400000    # 3.0f

    .line 24
    .line 25
    mul-float v5, v5, v7

    .line 26
    .line 27
    if-gt v1, v2, :cond_9

    .line 28
    .line 29
    move-object/from16 v7, p4

    .line 30
    .line 31
    move v8, v1

    .line 32
    const/4 v9, 0x0

    .line 33
    :goto_0
    invoke-virtual {v7, v3, v8}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 34
    .line 35
    .line 36
    move-result-object v10

    .line 37
    if-nez v10, :cond_1

    .line 38
    .line 39
    move/from16 v11, p1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move/from16 v11, p1

    .line 43
    .line 44
    invoke-virtual {v10, v11}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 45
    .line 46
    .line 47
    move-result-object v10

    .line 48
    if-nez v10, :cond_3

    .line 49
    .line 50
    :goto_1
    move/from16 v16, v5

    .line 51
    .line 52
    :cond_2
    const/4 v5, 0x0

    .line 53
    goto :goto_2

    .line 54
    :cond_3
    sub-int v12, v8, v1

    .line 55
    .line 56
    mul-int/lit8 v13, v12, 0x19

    .line 57
    .line 58
    add-int/lit8 v13, v13, -0xc

    .line 59
    .line 60
    iget-wide v14, v0, Lׅ/io0;->A:J

    .line 61
    .line 62
    move/from16 v16, v5

    .line 63
    .line 64
    int-to-long v4, v13

    .line 65
    add-long/2addr v14, v4

    .line 66
    sub-long v4, p5, v14

    .line 67
    .line 68
    long-to-float v4, v4

    .line 69
    iget-wide v13, v0, Lׅ/io0;->А:J

    .line 70
    .line 71
    long-to-float v5, v13

    .line 72
    div-float/2addr v4, v5

    .line 73
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    const/high16 v13, 0x3f800000    # 1.0f

    .line 78
    .line 79
    if-nez v5, :cond_4

    .line 80
    .line 81
    invoke-static {v4}, Ljava/lang/Float;->isInfinite(F)Z

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    if-eqz v5, :cond_5

    .line 86
    .line 87
    :cond_4
    const/high16 v4, 0x3f800000    # 1.0f

    .line 88
    .line 89
    :cond_5
    const/4 v5, 0x0

    .line 90
    invoke-static {v4, v5, v13}, Lcom/maxmpz/utils/Utils;->y(FFF)F

    .line 91
    .line 92
    .line 93
    move-result v4

    .line 94
    cmpg-float v14, v4, v13

    .line 95
    .line 96
    if-gez v14, :cond_6

    .line 97
    .line 98
    const/4 v9, 0x1

    .line 99
    :cond_6
    iget v14, v10, Lׅ/bj0;->К:F

    .line 100
    .line 101
    invoke-static {v4, v5, v13}, Lcom/maxmpz/utils/Utils;->Х(FFF)F

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    mul-float v5, v5, v14

    .line 106
    .line 107
    invoke-virtual {v10, v5}, Lׅ/bj0;->x(F)V

    .line 108
    .line 109
    .line 110
    iget-object v5, v0, Lׅ/io0;->х:Lׅ/ho0;

    .line 111
    .line 112
    sget-object v14, Lׅ/ho0;->X:Lׅ/ho0;

    .line 113
    .line 114
    if-ne v5, v14, :cond_7

    .line 115
    .line 116
    sub-float/2addr v13, v4

    .line 117
    mul-float v4, v13, v13

    .line 118
    .line 119
    mul-float v4, v4, v13

    .line 120
    .line 121
    int-to-float v5, v12

    .line 122
    mul-float v5, v5, v6

    .line 123
    .line 124
    add-float v5, v5, v16

    .line 125
    .line 126
    mul-float v5, v5, v4

    .line 127
    .line 128
    invoke-static {v5}, Lkotlin/math/MathKt;->А(F)I

    .line 129
    .line 130
    .line 131
    move-result v4

    .line 132
    const/4 v5, 0x0

    .line 133
    invoke-virtual {v10, v4, v5}, Lׅ/bj0;->Х(II)V

    .line 134
    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_7
    sget-object v14, Lׅ/ho0;->A:Lׅ/ho0;

    .line 138
    .line 139
    if-ne v5, v14, :cond_2

    .line 140
    .line 141
    sub-float/2addr v13, v4

    .line 142
    mul-float v4, v13, v13

    .line 143
    .line 144
    mul-float v4, v4, v13

    .line 145
    .line 146
    int-to-float v5, v12

    .line 147
    mul-float v5, v5, v6

    .line 148
    .line 149
    add-float v5, v5, v16

    .line 150
    .line 151
    mul-float v5, v5, v4

    .line 152
    .line 153
    invoke-static {v5}, Lkotlin/math/MathKt;->А(F)I

    .line 154
    .line 155
    .line 156
    move-result v4

    .line 157
    neg-int v4, v4

    .line 158
    const/4 v5, 0x0

    .line 159
    invoke-virtual {v10, v4, v5}, Lׅ/bj0;->Х(II)V

    .line 160
    .line 161
    .line 162
    :goto_2
    if-eq v8, v2, :cond_8

    .line 163
    .line 164
    add-int/lit8 v8, v8, 0x1

    .line 165
    .line 166
    move/from16 v5, v16

    .line 167
    .line 168
    const/4 v4, 0x0

    .line 169
    goto/16 :goto_0

    .line 170
    .line 171
    :cond_8
    move v4, v9

    .line 172
    goto :goto_3

    .line 173
    :cond_9
    const/4 v5, 0x0

    .line 174
    const/4 v4, 0x0

    .line 175
    :goto_3
    iput-boolean v4, v0, Lׅ/io0;->B:Z

    .line 176
    .line 177
    return v4
.end method
