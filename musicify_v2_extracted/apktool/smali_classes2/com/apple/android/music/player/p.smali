.class public final synthetic Lcom/apple/android/music/player/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Z

.field public final synthetic c:I

.field public final synthetic d:Lcom/apple/android/music/player/A;


# direct methods
.method public synthetic constructor <init>(FZILcom/apple/android/music/player/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/player/p;->a:F

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/player/p;->b:Z

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/player/p;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player/p;->d:Lcom/apple/android/music/player/A;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    check-cast p1, Ljava/util/List;

    .line 4
    .line 5
    move-object v7, p2

    .line 6
    check-cast v7, [I

    .line 7
    .line 8
    check-cast p3, Ljava/lang/Boolean;

    .line 9
    .line 10
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 11
    .line 12
    .line 13
    move-result v5

    .line 14
    const-string p2, "allMasks"

    .line 15
    .line 16
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string p2, "gradientToUse"

    .line 20
    .line 21
    invoke-static {v7, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    check-cast p1, Ljava/lang/Iterable;

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    move p2, v0

    .line 31
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    if-eqz p3, :cond_6

    .line 36
    .line 37
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    add-int/lit8 v8, p2, 0x1

    .line 42
    .line 43
    if-ltz p2, :cond_5

    .line 44
    .line 45
    move-object v6, p3

    .line 46
    check-cast v6, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;

    .line 47
    .line 48
    iget v4, p0, Lcom/apple/android/music/player/p;->a:F

    .line 49
    .line 50
    const/high16 p3, 0x3f800000    # 1.0f

    .line 51
    .line 52
    if-nez v5, :cond_0

    .line 53
    .line 54
    new-instance v2, Lkotlin/Pair;

    .line 55
    .line 56
    const/4 v3, 0x0

    .line 57
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    int-to-float v9, v1

    .line 62
    mul-float v10, v4, p3

    .line 63
    .line 64
    add-float/2addr v10, v9

    .line 65
    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 66
    .line 67
    .line 68
    move-result-object v9

    .line 69
    invoke-direct {v2, v3, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_0
    new-instance v2, Lkotlin/Pair;

    .line 74
    .line 75
    mul-float v3, v4, p3

    .line 76
    .line 77
    neg-float v3, v3

    .line 78
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 83
    .line 84
    .line 85
    move-result-object v9

    .line 86
    invoke-direct {v2, v3, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    :goto_1
    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    check-cast v3, Ljava/lang/Number;

    .line 94
    .line 95
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    check-cast v2, Ljava/lang/Number;

    .line 104
    .line 105
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 106
    .line 107
    .line 108
    move-result v2

    .line 109
    iget-boolean v9, p0, Lcom/apple/android/music/player/p;->b:Z

    .line 110
    .line 111
    if-eqz v9, :cond_1

    .line 112
    .line 113
    iget v9, p0, Lcom/apple/android/music/player/p;->c:I

    .line 114
    .line 115
    if-ne p2, v9, :cond_1

    .line 116
    .line 117
    goto :goto_4

    .line 118
    :cond_1
    if-nez v5, :cond_2

    .line 119
    .line 120
    iget p2, v6, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->i:F

    .line 121
    .line 122
    cmpg-float v3, v3, p2

    .line 123
    .line 124
    if-gtz v3, :cond_4

    .line 125
    .line 126
    cmpg-float p2, p2, v2

    .line 127
    .line 128
    if-gez p2, :cond_4

    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_2
    iget p2, v6, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->i:F

    .line 132
    .line 133
    cmpg-float v3, v3, p2

    .line 134
    .line 135
    if-gez v3, :cond_4

    .line 136
    .line 137
    cmpg-float p2, p2, v2

    .line 138
    .line 139
    if-gtz p2, :cond_4

    .line 140
    .line 141
    :goto_2
    if-nez v5, :cond_3

    .line 142
    .line 143
    int-to-float p2, v1

    .line 144
    mul-float/2addr p3, v4

    .line 145
    add-float/2addr p3, p2

    .line 146
    goto :goto_3

    .line 147
    :cond_3
    mul-float/2addr p3, v4

    .line 148
    neg-float p3, p3

    .line 149
    :goto_3
    iget p2, v6, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->i:F

    .line 150
    .line 151
    const/4 v2, 0x2

    .line 152
    new-array v2, v2, [F

    .line 153
    .line 154
    aput p2, v2, v0

    .line 155
    .line 156
    aput p3, v2, v1

    .line 157
    .line 158
    invoke-static {v2}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 159
    .line 160
    .line 161
    move-result-object p2

    .line 162
    const/16 p3, 0xfa

    .line 163
    .line 164
    int-to-long v2, p3

    .line 165
    invoke-virtual {p2, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 166
    .line 167
    .line 168
    new-instance p3, Landroid/view/animation/LinearInterpolator;

    .line 169
    .line 170
    invoke-direct {p3}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p2, p3}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 174
    .line 175
    .line 176
    new-instance v2, Lcom/apple/android/music/player/w;

    .line 177
    .line 178
    iget-object v3, p0, Lcom/apple/android/music/player/p;->d:Lcom/apple/android/music/player/A;

    .line 179
    .line 180
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/player/w;-><init>(Lcom/apple/android/music/player/A;FZLcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;[I)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p2, v2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 184
    .line 185
    .line 186
    new-instance p3, Lcom/apple/android/music/player/K;

    .line 187
    .line 188
    invoke-direct {p3, v6, v5}, Lcom/apple/android/music/player/K;-><init>(Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;Z)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p2, p3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {p2}, Landroid/animation/ValueAnimator;->start()V

    .line 195
    .line 196
    .line 197
    goto :goto_5

    .line 198
    :cond_4
    :goto_4
    invoke-virtual {v6, v5}, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;->a(Z)V

    .line 199
    .line 200
    .line 201
    :goto_5
    move p2, v8

    .line 202
    goto/16 :goto_0

    .line 203
    .line 204
    :cond_5
    invoke-static {}, Lbi/o;->z()V

    .line 205
    .line 206
    .line 207
    const/4 p0, 0x0

    .line 208
    throw p0

    .line 209
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 210
    .line 211
    return-object p0
.end method
