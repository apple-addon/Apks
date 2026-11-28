.class public final LVi/H;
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
    iput p2, p0, LVi/H;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LVi/H;->b:Ljava/lang/Object;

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
    iget-object v0, p0, LVi/H;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LVi/H;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Landroid/view/View;

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 11
    .line 12
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 13
    .line 14
    iget-object p0, p0, Lq8/X4;->n0:Lq8/T0;

    .line 15
    .line 16
    iget-object p0, p0, Lq8/T0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 17
    .line 18
    invoke-interface {p0}, LBf/n;->getShapeAppearanceModel()LBf/j;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-object v1, v1, LBf/j;->k:LBf/f;

    .line 23
    .line 24
    instance-of v2, v1, LV7/a;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    move-object v4, v1

    .line 30
    check-cast v4, LV7/a;

    .line 31
    .line 32
    iget v4, v4, LV7/a;->b:F

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    instance-of v4, v1, Lcom/apple/android/music/profiles/b;

    .line 36
    .line 37
    if-eqz v4, :cond_1

    .line 38
    .line 39
    move-object v4, v1

    .line 40
    check-cast v4, Lcom/apple/android/music/profiles/b;

    .line 41
    .line 42
    iget v4, v4, Lcom/apple/android/music/profiles/b;->a:F

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    move v4, v3

    .line 46
    :goto_0
    sget-object v5, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 47
    .line 48
    cmpg-float v3, v4, v3

    .line 49
    .line 50
    if-gez v3, :cond_6

    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    const v4, 0x7f050016

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    invoke-virtual {p1}, Landroid/view/View;->getPaddingStart()I

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    sub-int/2addr v4, v5

    .line 72
    invoke-virtual {p1}, Landroid/view/View;->getPaddingEnd()I

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    sub-int/2addr v4, v5

    .line 77
    int-to-float v4, v4

    .line 78
    const/high16 v5, 0x40000000    # 2.0f

    .line 79
    .line 80
    div-float/2addr v4, v5

    .line 81
    invoke-virtual {p1}, Landroid/view/View;->getPaddingStart()I

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    int-to-float v5, v5

    .line 86
    add-float/2addr v4, v5

    .line 87
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 88
    .line 89
    .line 90
    move-result-object v5

    .line 91
    instance-of v6, v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 92
    .line 93
    if-eqz v6, :cond_2

    .line 94
    .line 95
    check-cast v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 96
    .line 97
    invoke-virtual {v5}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    goto :goto_1

    .line 102
    :cond_2
    const/4 v5, 0x0

    .line 103
    :goto_1
    int-to-float v5, v5

    .line 104
    add-float/2addr v4, v5

    .line 105
    if-nez v3, :cond_3

    .line 106
    .line 107
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    check-cast p1, Landroid/view/View;

    .line 112
    .line 113
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    invoke-virtual {p1}, Landroid/view/View;->getPaddingStart()I

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    sub-int/2addr v3, v5

    .line 122
    invoke-virtual {p1}, Landroid/view/View;->getPaddingEnd()I

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    sub-int/2addr v3, p1

    .line 127
    int-to-float p1, v3

    .line 128
    sub-float v4, p1, v4

    .line 129
    .line 130
    :cond_3
    invoke-interface {p0}, LBf/n;->getShapeAppearanceModel()LBf/j;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    iget-object p1, p1, LBf/j;->g:LBf/c;

    .line 135
    .line 136
    new-instance v3, Landroid/graphics/RectF;

    .line 137
    .line 138
    invoke-direct {v3}, Landroid/graphics/RectF;-><init>()V

    .line 139
    .line 140
    .line 141
    invoke-interface {p1, v3}, LBf/c;->a(Landroid/graphics/RectF;)F

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 146
    .line 147
    iget-object v0, v0, Lq8/X4;->n0:Lq8/T0;

    .line 148
    .line 149
    iget-object v0, v0, Lq8/T0;->Z:Landroid/widget/FrameLayout;

    .line 150
    .line 151
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    sub-float/2addr v4, p1

    .line 156
    int-to-float p1, v0

    .line 157
    sub-float/2addr v4, p1

    .line 158
    if-eqz v2, :cond_4

    .line 159
    .line 160
    check-cast v1, LV7/a;

    .line 161
    .line 162
    iput v4, v1, LV7/a;->b:F

    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_4
    instance-of p1, v1, Lcom/apple/android/music/profiles/b;

    .line 166
    .line 167
    if-eqz p1, :cond_5

    .line 168
    .line 169
    check-cast v1, Lcom/apple/android/music/profiles/b;

    .line 170
    .line 171
    iput v4, v1, Lcom/apple/android/music/profiles/b;->a:F

    .line 172
    .line 173
    :cond_5
    :goto_2
    invoke-interface {p0}, LBf/n;->getShapeAppearanceModel()LBf/j;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    invoke-interface {p0, p1}, LBf/n;->setShapeAppearanceModel(LBf/j;)V

    .line 178
    .line 179
    .line 180
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 181
    .line 182
    return-object p0

    .line 183
    :pswitch_0
    check-cast p1, LVi/Z$a$a;

    .line 184
    .line 185
    const-string p0, "$this$function"

    .line 186
    .line 187
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    sget-object p0, LVi/Q;->b:LVi/h;

    .line 191
    .line 192
    filled-new-array {p0}, [LVi/h;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    check-cast v0, Ljava/lang/String;

    .line 197
    .line 198
    invoke-virtual {p1, v0, p0}, LVi/Z$a$a;->a(Ljava/lang/String;[LVi/h;)V

    .line 199
    .line 200
    .line 201
    sget-object p0, Llj/c;->BOOLEAN:Llj/c;

    .line 202
    .line 203
    invoke-virtual {p1, p0}, LVi/Z$a$a;->c(Llj/c;)V

    .line 204
    .line 205
    .line 206
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 207
    .line 208
    return-object p0

    .line 209
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
