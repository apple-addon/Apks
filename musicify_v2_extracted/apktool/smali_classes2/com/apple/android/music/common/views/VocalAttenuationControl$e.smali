.class public final Lcom/apple/android/music/common/views/VocalAttenuationControl$e;
.super Landroid/view/GestureDetector$SimpleOnGestureListener;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/views/VocalAttenuationControl;->o()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public a:Lkotlin/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/Pair<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Landroid/view/GestureDetector;

.field public final synthetic c:Lcom/apple/android/music/common/views/VocalAttenuationControl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$e;->c:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/view/GestureDetector$SimpleOnGestureListener;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lkotlin/Pair;

    .line 7
    .line 8
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 9
    .line 10
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-direct {v0, v1, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$e;->a:Lkotlin/Pair;

    .line 18
    .line 19
    new-instance v0, Landroid/view/GestureDetector;

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {v0, p1, p0}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    .line 26
    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    invoke-virtual {v0, p1}, Landroid/view/GestureDetector;->setIsLongpressEnabled(Z)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$e;->b:Landroid/view/GestureDetector;

    .line 33
    .line 34
    return-void
.end method


# virtual methods
.method public final onDoubleTap(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0
.end method

.method public final onDoubleTapEvent(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0
.end method

.method public final onDown(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    const-string p0, "e"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0
.end method

.method public final onFling(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 0

    .line 1
    const-string p0, "e2"

    .line 2
    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0
.end method

.method public final onScroll(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 2

    .line 1
    const-string p1, "e2"

    .line 2
    .line 3
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$e;->c:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 7
    .line 8
    iget-object p3, p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 9
    .line 10
    iget-object p3, p3, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 11
    .line 12
    invoke-virtual {p3}, Landroid/view/View;->getVisibility()I

    .line 13
    .line 14
    .line 15
    move-result p3

    .line 16
    if-nez p3, :cond_b

    .line 17
    .line 18
    iget-object p3, p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 19
    .line 20
    iget-object p3, p3, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 21
    .line 22
    invoke-virtual {p3}, Landroid/view/View;->isActivated()Z

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    if-eqz p3, :cond_b

    .line 27
    .line 28
    iget-boolean p3, p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->l:Z

    .line 29
    .line 30
    if-nez p3, :cond_0

    .line 31
    .line 32
    invoke-static {p1}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->k(Lcom/apple/android/music/common/views/VocalAttenuationControl;)V

    .line 33
    .line 34
    .line 35
    goto/16 :goto_3

    .line 36
    .line 37
    :cond_0
    iget-boolean p3, p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->x:Z

    .line 38
    .line 39
    if-eqz p3, :cond_b

    .line 40
    .line 41
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 46
    .line 47
    .line 48
    move-result p3

    .line 49
    int-to-float p3, p3

    .line 50
    sub-float/2addr p2, p3

    .line 51
    iget-object p3, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$e;->a:Lkotlin/Pair;

    .line 52
    .line 53
    invoke-virtual {p3}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    check-cast p3, Ljava/lang/Number;

    .line 58
    .line 59
    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    .line 60
    .line 61
    .line 62
    move-result p3

    .line 63
    invoke-static {p3}, Ljava/lang/Float;->isNaN(F)Z

    .line 64
    .line 65
    .line 66
    move-result p3

    .line 67
    if-eqz p3, :cond_1

    .line 68
    .line 69
    iget-object p3, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$e;->a:Lkotlin/Pair;

    .line 70
    .line 71
    invoke-virtual {p3}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p3

    .line 75
    check-cast p3, Ljava/lang/Number;

    .line 76
    .line 77
    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    .line 78
    .line 79
    .line 80
    move-result p3

    .line 81
    invoke-static {p3}, Ljava/lang/Float;->isNaN(F)Z

    .line 82
    .line 83
    .line 84
    move-result p3

    .line 85
    if-eqz p3, :cond_1

    .line 86
    .line 87
    new-instance p3, Lkotlin/Pair;

    .line 88
    .line 89
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 90
    .line 91
    .line 92
    move-result-object p4

    .line 93
    iget v0, p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->H:F

    .line 94
    .line 95
    sget v1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->f0:F

    .line 96
    .line 97
    mul-float/2addr v0, v1

    .line 98
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-direct {p3, p4, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    iput-object p3, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$e;->a:Lkotlin/Pair;

    .line 106
    .line 107
    :cond_1
    iget-object p3, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$e;->a:Lkotlin/Pair;

    .line 108
    .line 109
    invoke-virtual {p3}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p3

    .line 113
    check-cast p3, Ljava/lang/Number;

    .line 114
    .line 115
    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    .line 116
    .line 117
    .line 118
    move-result p3

    .line 119
    invoke-static {p3}, Ljava/lang/Float;->isNaN(F)Z

    .line 120
    .line 121
    .line 122
    move-result p3

    .line 123
    const/4 p4, 0x0

    .line 124
    if-nez p3, :cond_5

    .line 125
    .line 126
    iget p3, p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->H:F

    .line 127
    .line 128
    sget v0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->k0:F

    .line 129
    .line 130
    cmpg-float v0, p3, v0

    .line 131
    .line 132
    if-nez v0, :cond_2

    .line 133
    .line 134
    sget v0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->f0:F

    .line 135
    .line 136
    cmpl-float v0, p2, v0

    .line 137
    .line 138
    if-gtz v0, :cond_5

    .line 139
    .line 140
    :cond_2
    const/high16 v0, 0x3f800000    # 1.0f

    .line 141
    .line 142
    cmpg-float p3, p3, v0

    .line 143
    .line 144
    if-nez p3, :cond_3

    .line 145
    .line 146
    cmpg-float p3, p2, p4

    .line 147
    .line 148
    if-gez p3, :cond_3

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$e;->a:Lkotlin/Pair;

    .line 152
    .line 153
    invoke-virtual {p0}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p3

    .line 157
    check-cast p3, Ljava/lang/Number;

    .line 158
    .line 159
    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    .line 160
    .line 161
    .line 162
    move-result p3

    .line 163
    invoke-virtual {p0}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    check-cast p0, Ljava/lang/Number;

    .line 168
    .line 169
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 170
    .line 171
    .line 172
    move-result p0

    .line 173
    sub-float/2addr p2, p3

    .line 174
    sub-float/2addr p0, p2

    .line 175
    cmpg-float p2, p0, p4

    .line 176
    .line 177
    if-gez p2, :cond_4

    .line 178
    .line 179
    goto :goto_0

    .line 180
    :cond_4
    move p4, p0

    .line 181
    :goto_0
    sget p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->f0:F

    .line 182
    .line 183
    cmpl-float p2, p4, p0

    .line 184
    .line 185
    if-lez p2, :cond_9

    .line 186
    .line 187
    move p4, p0

    .line 188
    goto :goto_2

    .line 189
    :cond_5
    :goto_1
    iget-object p3, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$e;->a:Lkotlin/Pair;

    .line 190
    .line 191
    invoke-virtual {p3}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p3

    .line 195
    check-cast p3, Ljava/lang/Number;

    .line 196
    .line 197
    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    .line 198
    .line 199
    .line 200
    move-result p3

    .line 201
    invoke-static {p3}, Ljava/lang/Float;->isNaN(F)Z

    .line 202
    .line 203
    .line 204
    move-result p3

    .line 205
    if-nez p3, :cond_6

    .line 206
    .line 207
    new-instance p3, Lkotlin/Pair;

    .line 208
    .line 209
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 210
    .line 211
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    iget-object v1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$e;->a:Lkotlin/Pair;

    .line 216
    .line 217
    invoke-virtual {v1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    invoke-direct {p3, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    iput-object p3, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$e;->a:Lkotlin/Pair;

    .line 225
    .line 226
    :cond_6
    cmpg-float p0, p2, p4

    .line 227
    .line 228
    if-gez p0, :cond_7

    .line 229
    .line 230
    move p2, p4

    .line 231
    :cond_7
    sget p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->f0:F

    .line 232
    .line 233
    cmpl-float p3, p2, p0

    .line 234
    .line 235
    if-lez p3, :cond_8

    .line 236
    .line 237
    move p2, p0

    .line 238
    :cond_8
    sub-float p4, p0, p2

    .line 239
    .line 240
    :cond_9
    :goto_2
    sget p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->f0:F

    .line 241
    .line 242
    div-float/2addr p4, p0

    .line 243
    sget p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->k0:F

    .line 244
    .line 245
    cmpg-float p2, p4, p0

    .line 246
    .line 247
    if-gez p2, :cond_a

    .line 248
    .line 249
    move p4, p0

    .line 250
    :cond_a
    invoke-static {p1, p4}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->m(Lcom/apple/android/music/common/views/VocalAttenuationControl;F)V

    .line 251
    .line 252
    .line 253
    iget p0, p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->H:F

    .line 254
    .line 255
    iget-object p1, p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->L:Lcom/apple/android/music/utils/V0;

    .line 256
    .line 257
    if-eqz p1, :cond_b

    .line 258
    .line 259
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 260
    .line 261
    .line 262
    move-result-object p0

    .line 263
    invoke-virtual {p1, p0}, Lcom/apple/android/music/utils/V0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    :cond_b
    :goto_3
    const/4 p0, 0x1

    .line 267
    return p0
.end method

.method public final onShowPress(Landroid/view/MotionEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->T:I

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$e;->c:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 9
    .line 10
    iget-boolean p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->l:Z

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 15
    .line 16
    iget-object v0, p1, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    iget-object p1, p1, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/view/View;->isActivated()Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    invoke-static {p0}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->k(Lcom/apple/android/music/common/views/VocalAttenuationControl;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public final onSingleTapUp(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->T:I

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$e;->c:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 9
    .line 10
    iget-boolean p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->x:Z

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->performClick()Z

    .line 15
    .line 16
    .line 17
    :cond_0
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    const/4 v0, 0x3

    .line 2
    const-string v1, "v"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string p1, "event"

    .line 8
    .line 9
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$e;->c:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 13
    .line 14
    iget-object v1, p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 15
    .line 16
    iget-object v1, v1, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/view/View;->isActivated()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iget-object v2, p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 23
    .line 24
    const/4 v3, 0x1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    iget-object v1, v2, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 28
    .line 29
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    :cond_0
    iget-object v1, v2, Lq8/eg;->Z:Landroid/widget/ImageView;

    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/view/View;->isActivated()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_9

    .line 42
    .line 43
    iget-object v1, v2, Lq8/eg;->Z:Landroid/widget/ImageView;

    .line 44
    .line 45
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    goto/16 :goto_2

    .line 52
    .line 53
    :cond_1
    iget-object v1, v2, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 54
    .line 55
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_8

    .line 60
    .line 61
    iget-object v1, v2, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 62
    .line 63
    invoke-virtual {v1}, Landroid/view/View;->isActivated()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_8

    .line 68
    .line 69
    iget-boolean v1, p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->l:Z

    .line 70
    .line 71
    const/4 v2, 0x0

    .line 72
    if-eqz v1, :cond_6

    .line 73
    .line 74
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-eq v1, v3, :cond_2

    .line 79
    .line 80
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-ne v1, v0, :cond_6

    .line 85
    .line 86
    :cond_2
    sget v1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->T:I

    .line 87
    .line 88
    iget v1, p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->H:F

    .line 89
    .line 90
    const/high16 v3, 0x3f800000    # 1.0f

    .line 91
    .line 92
    cmpg-float v1, v1, v3

    .line 93
    .line 94
    if-gez v1, :cond_4

    .line 95
    .line 96
    iget-object v1, p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->a:Landroidx/lifecycle/C;

    .line 97
    .line 98
    if-eqz v1, :cond_3

    .line 99
    .line 100
    invoke-static {v1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    new-instance v3, Lcom/apple/android/music/common/views/H0;

    .line 105
    .line 106
    invoke-direct {v3, p1, v2}, Lcom/apple/android/music/common/views/H0;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;Lkotlin/coroutines/Continuation;)V

    .line 107
    .line 108
    .line 109
    invoke-static {v1, v2, v2, v3, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    new-instance v2, LE8/a;

    .line 114
    .line 115
    invoke-direct {v2, p1, v0}, LE8/a;-><init>(Ljava/lang/Object;I)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1, v2}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 119
    .line 120
    .line 121
    :cond_3
    iget-boolean v0, p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->M:Z

    .line 122
    .line 123
    if-eqz v0, :cond_5

    .line 124
    .line 125
    invoke-virtual {p1}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->p()LNj/r0;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    iput-object v0, p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->Q:LNj/r0;

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$e;->a:Lkotlin/Pair;

    .line 133
    .line 134
    invoke-virtual {v1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    check-cast v1, Ljava/lang/Number;

    .line 139
    .line 140
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    sget v3, Lcom/apple/android/music/common/views/VocalAttenuationControl;->f0:F

    .line 145
    .line 146
    div-float/2addr v1, v3

    .line 147
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    iget-object v3, p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->a:Landroidx/lifecycle/C;

    .line 152
    .line 153
    if-eqz v3, :cond_5

    .line 154
    .line 155
    invoke-static {v3}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    new-instance v4, Lcom/apple/android/music/common/views/M0;

    .line 160
    .line 161
    invoke-direct {v4, p1, v2}, Lcom/apple/android/music/common/views/M0;-><init>(Lcom/apple/android/music/common/views/VocalAttenuationControl;Lkotlin/coroutines/Continuation;)V

    .line 162
    .line 163
    .line 164
    invoke-static {v3, v2, v2, v4, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    new-instance v2, LK/I;

    .line 169
    .line 170
    const/4 v3, 0x4

    .line 171
    invoke-direct {v2, p1, v3, v1}, LK/I;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0, v2}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 175
    .line 176
    .line 177
    :cond_5
    :goto_0
    new-instance p1, Lkotlin/Pair;

    .line 178
    .line 179
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 180
    .line 181
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-direct {p1, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    iput-object p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$e;->a:Lkotlin/Pair;

    .line 193
    .line 194
    goto :goto_1

    .line 195
    :cond_6
    iget-object v0, p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->Q:LNj/r0;

    .line 196
    .line 197
    if-eqz v0, :cond_7

    .line 198
    .line 199
    const-string v1, "vocalOn touch: User touch activity detected again; cancel the previous auto-off task"

    .line 200
    .line 201
    invoke-static {v0, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    :cond_7
    iput-object v2, p1, Lcom/apple/android/music/common/views/VocalAttenuationControl;->Q:LNj/r0;

    .line 205
    .line 206
    :cond_8
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$e;->b:Landroid/view/GestureDetector;

    .line 207
    .line 208
    invoke-virtual {p0, p2}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 209
    .line 210
    .line 211
    move-result p0

    .line 212
    return p0

    .line 213
    :cond_9
    :goto_2
    return v3
.end method
