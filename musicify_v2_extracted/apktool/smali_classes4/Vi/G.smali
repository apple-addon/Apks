.class public final LVi/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LVi/G;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LVi/G;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, LVi/G;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LVi/G;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    check-cast v0, LDj/e;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LDj/e;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0

    .line 19
    :pswitch_0
    check-cast p1, Landroid/view/View;

    .line 20
    .line 21
    check-cast v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 22
    .line 23
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 24
    .line 25
    iget-object p0, p0, Lq8/X4;->p0:Lq8/T0;

    .line 26
    .line 27
    iget-object p0, p0, Lq8/T0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 28
    .line 29
    invoke-interface {p0}, LBf/n;->getShapeAppearanceModel()LBf/j;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iget-object v1, v1, LBf/j;->k:LBf/f;

    .line 34
    .line 35
    instance-of v2, v1, LV7/a;

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    if-eqz v2, :cond_0

    .line 39
    .line 40
    move-object v4, v1

    .line 41
    check-cast v4, LV7/a;

    .line 42
    .line 43
    iget v4, v4, LV7/a;->b:F

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    instance-of v4, v1, Lcom/apple/android/music/profiles/b;

    .line 47
    .line 48
    if-eqz v4, :cond_1

    .line 49
    .line 50
    move-object v4, v1

    .line 51
    check-cast v4, Lcom/apple/android/music/profiles/b;

    .line 52
    .line 53
    iget v4, v4, Lcom/apple/android/music/profiles/b;->a:F

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    move v4, v3

    .line 57
    :goto_0
    sget-object v5, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 58
    .line 59
    cmpg-float v3, v4, v3

    .line 60
    .line 61
    if-gez v3, :cond_6

    .line 62
    .line 63
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    const v4, 0x7f050016

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 75
    .line 76
    .line 77
    move-result v4

    .line 78
    invoke-virtual {p1}, Landroid/view/View;->getPaddingStart()I

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    sub-int/2addr v4, v5

    .line 83
    invoke-virtual {p1}, Landroid/view/View;->getPaddingEnd()I

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    sub-int/2addr v4, v5

    .line 88
    int-to-float v4, v4

    .line 89
    const/high16 v5, 0x40000000    # 2.0f

    .line 90
    .line 91
    div-float/2addr v4, v5

    .line 92
    invoke-virtual {p1}, Landroid/view/View;->getPaddingEnd()I

    .line 93
    .line 94
    .line 95
    move-result v5

    .line 96
    int-to-float v5, v5

    .line 97
    add-float/2addr v4, v5

    .line 98
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    instance-of v6, v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 103
    .line 104
    if-eqz v6, :cond_2

    .line 105
    .line 106
    check-cast v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 107
    .line 108
    invoke-virtual {v5}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginEnd()I

    .line 109
    .line 110
    .line 111
    move-result v5

    .line 112
    goto :goto_1

    .line 113
    :cond_2
    const/4 v5, 0x0

    .line 114
    :goto_1
    int-to-float v5, v5

    .line 115
    add-float/2addr v4, v5

    .line 116
    if-eqz v3, :cond_3

    .line 117
    .line 118
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    check-cast p1, Landroid/view/View;

    .line 123
    .line 124
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    invoke-virtual {p1}, Landroid/view/View;->getPaddingStart()I

    .line 129
    .line 130
    .line 131
    move-result v5

    .line 132
    sub-int/2addr v3, v5

    .line 133
    invoke-virtual {p1}, Landroid/view/View;->getPaddingEnd()I

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    sub-int/2addr v3, p1

    .line 138
    int-to-float p1, v3

    .line 139
    sub-float v4, p1, v4

    .line 140
    .line 141
    :cond_3
    invoke-interface {p0}, LBf/n;->getShapeAppearanceModel()LBf/j;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    iget-object p1, p1, LBf/j;->g:LBf/c;

    .line 146
    .line 147
    new-instance v3, Landroid/graphics/RectF;

    .line 148
    .line 149
    invoke-direct {v3}, Landroid/graphics/RectF;-><init>()V

    .line 150
    .line 151
    .line 152
    invoke-interface {p1, v3}, LBf/c;->a(Landroid/graphics/RectF;)F

    .line 153
    .line 154
    .line 155
    move-result p1

    .line 156
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 157
    .line 158
    iget-object v0, v0, Lq8/X4;->p0:Lq8/T0;

    .line 159
    .line 160
    iget-object v0, v0, Lq8/T0;->Z:Landroid/widget/FrameLayout;

    .line 161
    .line 162
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    sub-float/2addr v4, p1

    .line 167
    int-to-float p1, v0

    .line 168
    sub-float/2addr v4, p1

    .line 169
    if-eqz v2, :cond_4

    .line 170
    .line 171
    check-cast v1, LV7/a;

    .line 172
    .line 173
    iput v4, v1, LV7/a;->b:F

    .line 174
    .line 175
    goto :goto_2

    .line 176
    :cond_4
    instance-of p1, v1, Lcom/apple/android/music/profiles/b;

    .line 177
    .line 178
    if-eqz p1, :cond_5

    .line 179
    .line 180
    check-cast v1, Lcom/apple/android/music/profiles/b;

    .line 181
    .line 182
    iput v4, v1, Lcom/apple/android/music/profiles/b;->a:F

    .line 183
    .line 184
    :cond_5
    :goto_2
    invoke-interface {p0}, LBf/n;->getShapeAppearanceModel()LBf/j;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    invoke-interface {p0, p1}, LBf/n;->setShapeAppearanceModel(LBf/j;)V

    .line 189
    .line 190
    .line 191
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 192
    .line 193
    return-object p0

    .line 194
    :pswitch_1
    check-cast p1, LVi/Z$a$a;

    .line 195
    .line 196
    const-string p0, "$this$function"

    .line 197
    .line 198
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 199
    .line 200
    .line 201
    sget-object p0, LVi/Q;->a:LVi/h;

    .line 202
    .line 203
    filled-new-array {p0}, [LVi/h;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    check-cast v0, Ljava/lang/String;

    .line 208
    .line 209
    invoke-virtual {p1, v0, p0}, LVi/Z$a$a;->b(Ljava/lang/String;[LVi/h;)V

    .line 210
    .line 211
    .line 212
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 213
    .line 214
    return-object p0

    .line 215
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
