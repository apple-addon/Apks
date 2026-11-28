.class public final Lׅ/у;
.super Landroid/view/ViewOutlineProvider;
.source "_"


# instance fields
.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/у;->В:I

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/view/ViewOutlineProvider;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getOutline(Landroid/view/View;Landroid/graphics/Outline;)V
    .locals 12

    .line 1
    iget v0, p0, Lׅ/у;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/graphics/drawable/Drawable;->getOutline(Landroid/graphics/Outline;)V

    .line 13
    .line 14
    .line 15
    const p1, 0x3f7fbe77    # 0.999f

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2, p1}, Landroid/graphics/Outline;->setAlpha(F)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void

    .line 22
    :pswitch_0
    invoke-virtual {p1}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/graphics/drawable/Drawable;->getOutline(Landroid/graphics/Outline;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    const p1, 0x3f7ff972    # 0.9999f

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2, p1}, Landroid/graphics/Outline;->setAlpha(F)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_1
    check-cast p1, Lcom/maxmpz/widget/player/MilkFRS;

    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    iget p1, p1, Lcom/maxmpz/widget/player/MilkFRS;->О:I

    .line 49
    .line 50
    int-to-float v5, p1

    .line 51
    const/4 v1, 0x0

    .line 52
    const/4 v2, 0x0

    .line 53
    move-object v0, p2

    .line 54
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :pswitch_2
    move-object v6, p2

    .line 59
    check-cast p1, Lcom/maxmpz/widget/player/LinearKnob;

    .line 60
    .line 61
    iget-object p1, p1, Lcom/maxmpz/widget/player/LinearKnob;->F:Landroid/graphics/drawable/Drawable;

    .line 62
    .line 63
    if-eqz p1, :cond_2

    .line 64
    .line 65
    invoke-virtual {p1, v6}, Landroid/graphics/drawable/Drawable;->getOutline(Landroid/graphics/Outline;)V

    .line 66
    .line 67
    .line 68
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 69
    .line 70
    const/16 p2, 0x1c

    .line 71
    .line 72
    if-lt p1, p2, :cond_2

    .line 73
    .line 74
    const p1, 0x3f7fbe77    # 0.999f

    .line 75
    .line 76
    .line 77
    invoke-virtual {v6, p1}, Landroid/graphics/Outline;->setAlpha(F)V

    .line 78
    .line 79
    .line 80
    :cond_2
    return-void

    .line 81
    :pswitch_3
    move-object v6, p2

    .line 82
    move-object p2, p1

    .line 83
    check-cast p2, Lcom/maxmpz/widget/player/KnobLabelAndValue;

    .line 84
    .line 85
    iget-object p2, p2, Lcom/maxmpz/widget/player/KnobLabelAndValue;->x:Landroid/graphics/drawable/Drawable;

    .line 86
    .line 87
    if-eqz p2, :cond_3

    .line 88
    .line 89
    invoke-virtual {p2, v6}, Landroid/graphics/drawable/Drawable;->getOutline(Landroid/graphics/Outline;)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_3
    sget-object p2, Landroid/view/ViewOutlineProvider;->BACKGROUND:Landroid/view/ViewOutlineProvider;

    .line 94
    .line 95
    invoke-virtual {p2, p1, v6}, Landroid/view/ViewOutlineProvider;->getOutline(Landroid/view/View;Landroid/graphics/Outline;)V

    .line 96
    .line 97
    .line 98
    :goto_0
    return-void

    .line 99
    :pswitch_4
    move-object v6, p2

    .line 100
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 101
    .line 102
    .line 103
    move-result v9

    .line 104
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 105
    .line 106
    .line 107
    move-result v10

    .line 108
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    int-to-float p1, p1

    .line 113
    const/high16 p2, 0x40000000    # 2.0f

    .line 114
    .line 115
    div-float v11, p1, p2

    .line 116
    .line 117
    const/4 v7, 0x0

    .line 118
    const/4 v8, 0x0

    .line 119
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :pswitch_5
    move-object v6, p2

    .line 124
    move-object p2, p1

    .line 125
    check-cast p2, Lcom/maxmpz/widget/base/В;

    .line 126
    .line 127
    iget-object p2, p2, Lcom/maxmpz/widget/base/В;->v:Landroid/graphics/drawable/Drawable;

    .line 128
    .line 129
    if-eqz p2, :cond_4

    .line 130
    .line 131
    invoke-virtual {p2, v6}, Landroid/graphics/drawable/Drawable;->getOutline(Landroid/graphics/Outline;)V

    .line 132
    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 136
    .line 137
    .line 138
    move-result p2

    .line 139
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    const/4 v0, 0x0

    .line 144
    invoke-virtual {v6, v0, v0, p2, p1}, Landroid/graphics/Outline;->setRect(IIII)V

    .line 145
    .line 146
    .line 147
    const/4 p1, 0x0

    .line 148
    invoke-virtual {v6, p1}, Landroid/graphics/Outline;->setAlpha(F)V

    .line 149
    .line 150
    .line 151
    :goto_1
    return-void

    .line 152
    :pswitch_6
    move-object v6, p2

    .line 153
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 154
    .line 155
    .line 156
    move-result v9

    .line 157
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 158
    .line 159
    .line 160
    move-result v10

    .line 161
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 162
    .line 163
    .line 164
    move-result p1

    .line 165
    int-to-float p1, p1

    .line 166
    const/high16 p2, 0x40000000    # 2.0f

    .line 167
    .line 168
    div-float v11, p1, p2

    .line 169
    .line 170
    const/4 v7, 0x0

    .line 171
    const/4 v8, 0x0

    .line 172
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 173
    .line 174
    .line 175
    return-void

    .line 176
    :pswitch_7
    move-object v6, p2

    .line 177
    check-cast p1, Lcom/maxmpz/widget/player/list/AAImageView;

    .line 178
    .line 179
    iget-object p2, p1, Lcom/maxmpz/widget/player/list/AAImageView;->p:Landroid/graphics/RectF;

    .line 180
    .line 181
    iget-object v0, p1, Lcom/maxmpz/widget/player/list/AAImageView;->B:Landroid/graphics/Bitmap;

    .line 182
    .line 183
    if-eqz v0, :cond_6

    .line 184
    .line 185
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->hasAlpha()Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-nez v0, :cond_6

    .line 190
    .line 191
    invoke-virtual {p2}, Landroid/graphics/RectF;->isEmpty()Z

    .line 192
    .line 193
    .line 194
    move-result v0

    .line 195
    if-nez v0, :cond_6

    .line 196
    .line 197
    iget v0, p1, Lcom/maxmpz/widget/player/list/AAImageView;->K:I

    .line 198
    .line 199
    if-lez v0, :cond_5

    .line 200
    .line 201
    iget v1, p2, Landroid/graphics/RectF;->left:F

    .line 202
    .line 203
    float-to-int v7, v1

    .line 204
    iget v1, p2, Landroid/graphics/RectF;->top:F

    .line 205
    .line 206
    float-to-int v8, v1

    .line 207
    iget v1, p2, Landroid/graphics/RectF;->right:F

    .line 208
    .line 209
    float-to-int v9, v1

    .line 210
    iget p2, p2, Landroid/graphics/RectF;->bottom:F

    .line 211
    .line 212
    float-to-int v10, p2

    .line 213
    int-to-float v11, v0

    .line 214
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 215
    .line 216
    .line 217
    goto :goto_2

    .line 218
    :cond_5
    iget v0, p2, Landroid/graphics/RectF;->left:F

    .line 219
    .line 220
    float-to-int v0, v0

    .line 221
    iget v1, p2, Landroid/graphics/RectF;->top:F

    .line 222
    .line 223
    float-to-int v1, v1

    .line 224
    iget v2, p2, Landroid/graphics/RectF;->right:F

    .line 225
    .line 226
    float-to-int v2, v2

    .line 227
    iget p2, p2, Landroid/graphics/RectF;->bottom:F

    .line 228
    .line 229
    float-to-int p2, p2

    .line 230
    invoke-virtual {v6, v0, v1, v2, p2}, Landroid/graphics/Outline;->setRect(IIII)V

    .line 231
    .line 232
    .line 233
    :goto_2
    iget p1, p1, Lcom/maxmpz/widget/player/list/AAImageView;->f:F

    .line 234
    .line 235
    const/high16 p2, 0x3f800000    # 1.0f

    .line 236
    .line 237
    sub-float/2addr p2, p1

    .line 238
    const p1, 0x3f7fbe77    # 0.999f

    .line 239
    .line 240
    .line 241
    mul-float p1, p1, p2

    .line 242
    .line 243
    mul-float p1, p1, p2

    .line 244
    .line 245
    invoke-virtual {v6, p1}, Landroid/graphics/Outline;->setAlpha(F)V

    .line 246
    .line 247
    .line 248
    :cond_6
    return-void

    .line 249
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
