.class public final Lha/d$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/TypeEvaluator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lha/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/animation/TypeEvaluator<",
        "Landroid/graphics/Matrix;",
        ">;"
    }
.end annotation


# instance fields
.field public a:Landroid/animation/FloatEvaluator;


# virtual methods
.method public final evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    const/4 v5, 0x4

    .line 4
    const/4 v6, 0x3

    .line 5
    const/4 v7, 0x2

    .line 6
    const/4 v8, 0x1

    .line 7
    const/4 v9, 0x0

    .line 8
    const/16 v10, 0x9

    .line 9
    .line 10
    move-object/from16 v11, p2

    .line 11
    .line 12
    check-cast v11, Landroid/graphics/Matrix;

    .line 13
    .line 14
    move-object/from16 v12, p3

    .line 15
    .line 16
    check-cast v12, Landroid/graphics/Matrix;

    .line 17
    .line 18
    new-array v13, v10, [F

    .line 19
    .line 20
    invoke-virtual {v11, v13}, Landroid/graphics/Matrix;->getValues([F)V

    .line 21
    .line 22
    .line 23
    new-array v11, v10, [F

    .line 24
    .line 25
    invoke-virtual {v12, v11}, Landroid/graphics/Matrix;->getValues([F)V

    .line 26
    .line 27
    .line 28
    move-object/from16 v12, p0

    .line 29
    .line 30
    iget-object v12, v12, Lha/d$b;->a:Landroid/animation/FloatEvaluator;

    .line 31
    .line 32
    aget v14, v13, v9

    .line 33
    .line 34
    invoke-static {v14}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 35
    .line 36
    .line 37
    move-result-object v14

    .line 38
    aget v15, v11, v9

    .line 39
    .line 40
    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 41
    .line 42
    .line 43
    move-result-object v15

    .line 44
    invoke-virtual {v12, v0, v14, v15}, Landroid/animation/FloatEvaluator;->evaluate(FLjava/lang/Number;Ljava/lang/Number;)Ljava/lang/Float;

    .line 45
    .line 46
    .line 47
    move-result-object v14

    .line 48
    invoke-virtual {v14}, Ljava/lang/Float;->floatValue()F

    .line 49
    .line 50
    .line 51
    move-result v14

    .line 52
    aget v15, v13, v8

    .line 53
    .line 54
    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 55
    .line 56
    .line 57
    move-result-object v15

    .line 58
    aget v16, v11, v8

    .line 59
    .line 60
    const/16 v17, 0x8

    .line 61
    .line 62
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v12, v0, v15, v1}, Landroid/animation/FloatEvaluator;->evaluate(FLjava/lang/Number;Ljava/lang/Number;)Ljava/lang/Float;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    aget v15, v13, v7

    .line 75
    .line 76
    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 77
    .line 78
    .line 79
    move-result-object v15

    .line 80
    aget v16, v11, v7

    .line 81
    .line 82
    const/16 v18, 0x7

    .line 83
    .line 84
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-virtual {v12, v0, v15, v2}, Landroid/animation/FloatEvaluator;->evaluate(FLjava/lang/Number;Ljava/lang/Number;)Ljava/lang/Float;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    aget v15, v13, v6

    .line 97
    .line 98
    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 99
    .line 100
    .line 101
    move-result-object v15

    .line 102
    aget v16, v11, v6

    .line 103
    .line 104
    const/16 v19, 0x6

    .line 105
    .line 106
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    invoke-virtual {v12, v0, v15, v3}, Landroid/animation/FloatEvaluator;->evaluate(FLjava/lang/Number;Ljava/lang/Number;)Ljava/lang/Float;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    aget v15, v13, v5

    .line 119
    .line 120
    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 121
    .line 122
    .line 123
    move-result-object v15

    .line 124
    aget v16, v11, v5

    .line 125
    .line 126
    const/16 v20, 0x5

    .line 127
    .line 128
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    invoke-virtual {v12, v0, v15, v4}, Landroid/animation/FloatEvaluator;->evaluate(FLjava/lang/Number;Ljava/lang/Number;)Ljava/lang/Float;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    aget v15, v13, v20

    .line 141
    .line 142
    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 143
    .line 144
    .line 145
    move-result-object v15

    .line 146
    aget v16, v11, v20

    .line 147
    .line 148
    move/from16 v21, v5

    .line 149
    .line 150
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    invoke-virtual {v12, v0, v15, v5}, Landroid/animation/FloatEvaluator;->evaluate(FLjava/lang/Number;Ljava/lang/Number;)Ljava/lang/Float;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 159
    .line 160
    .line 161
    move-result v5

    .line 162
    aget v15, v13, v19

    .line 163
    .line 164
    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 165
    .line 166
    .line 167
    move-result-object v15

    .line 168
    aget v16, v11, v19

    .line 169
    .line 170
    move/from16 v22, v6

    .line 171
    .line 172
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 173
    .line 174
    .line 175
    move-result-object v6

    .line 176
    invoke-virtual {v12, v0, v15, v6}, Landroid/animation/FloatEvaluator;->evaluate(FLjava/lang/Number;Ljava/lang/Number;)Ljava/lang/Float;

    .line 177
    .line 178
    .line 179
    move-result-object v6

    .line 180
    invoke-virtual {v6}, Ljava/lang/Float;->floatValue()F

    .line 181
    .line 182
    .line 183
    move-result v6

    .line 184
    aget v15, v13, v18

    .line 185
    .line 186
    invoke-static {v15}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 187
    .line 188
    .line 189
    move-result-object v15

    .line 190
    aget v16, v11, v18

    .line 191
    .line 192
    move/from16 v23, v7

    .line 193
    .line 194
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 195
    .line 196
    .line 197
    move-result-object v7

    .line 198
    invoke-virtual {v12, v0, v15, v7}, Landroid/animation/FloatEvaluator;->evaluate(FLjava/lang/Number;Ljava/lang/Number;)Ljava/lang/Float;

    .line 199
    .line 200
    .line 201
    move-result-object v7

    .line 202
    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    .line 203
    .line 204
    .line 205
    move-result v7

    .line 206
    aget v13, v13, v17

    .line 207
    .line 208
    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 209
    .line 210
    .line 211
    move-result-object v13

    .line 212
    aget v11, v11, v17

    .line 213
    .line 214
    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 215
    .line 216
    .line 217
    move-result-object v11

    .line 218
    invoke-virtual {v12, v0, v13, v11}, Landroid/animation/FloatEvaluator;->evaluate(FLjava/lang/Number;Ljava/lang/Number;)Ljava/lang/Float;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    new-array v10, v10, [F

    .line 227
    .line 228
    aput v14, v10, v9

    .line 229
    .line 230
    aput v1, v10, v8

    .line 231
    .line 232
    aput v2, v10, v23

    .line 233
    .line 234
    aput v3, v10, v22

    .line 235
    .line 236
    aput v4, v10, v21

    .line 237
    .line 238
    aput v5, v10, v20

    .line 239
    .line 240
    aput v6, v10, v19

    .line 241
    .line 242
    aput v7, v10, v18

    .line 243
    .line 244
    aput v0, v10, v17

    .line 245
    .line 246
    new-instance v0, Landroid/graphics/Matrix;

    .line 247
    .line 248
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v0, v10}, Landroid/graphics/Matrix;->setValues([F)V

    .line 252
    .line 253
    .line 254
    return-object v0
.end method
