.class public final Lcom/apple/android/music/player/fragment/T;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/T;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/T;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    if-ne p7, p3, :cond_0

    .line 4
    .line 5
    if-ne p9, p5, :cond_0

    .line 6
    .line 7
    if-ne p6, p2, :cond_0

    .line 8
    .line 9
    if-eq p8, p4, :cond_6

    .line 10
    .line 11
    :cond_0
    const/4 p2, 0x2

    .line 12
    new-array p2, p2, [I

    .line 13
    .line 14
    iget-object p3, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 15
    .line 16
    iget-object p3, p3, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 17
    .line 18
    invoke-virtual {p3, p2}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 19
    .line 20
    .line 21
    const/4 p3, 0x0

    .line 22
    aget p4, p2, p3

    .line 23
    .line 24
    const/4 p5, 0x1

    .line 25
    aget p6, p2, p5

    .line 26
    .line 27
    iget-object p7, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 28
    .line 29
    iget-object p7, p7, Lq8/X4;->d0:Landroidx/recyclerview/widget/RecyclerView;

    .line 30
    .line 31
    invoke-virtual {p7, p2}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 32
    .line 33
    .line 34
    aget p7, p2, p3

    .line 35
    .line 36
    aget p8, p2, p5

    .line 37
    .line 38
    sub-int/2addr p4, p7

    .line 39
    aput p4, p2, p3

    .line 40
    .line 41
    sub-int/2addr p6, p8

    .line 42
    aput p6, p2, p5

    .line 43
    .line 44
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object p4

    .line 48
    const p6, 0x7f070233

    .line 49
    .line 50
    .line 51
    invoke-virtual {p4, p6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 52
    .line 53
    .line 54
    move-result p4

    .line 55
    aget p6, p2, p5

    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 58
    .line 59
    .line 60
    move-result p7

    .line 61
    add-int/2addr p7, p6

    .line 62
    sub-int/2addr p7, p4

    .line 63
    aget p5, p2, p5

    .line 64
    .line 65
    iget-object p6, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 66
    .line 67
    iget-object p6, p6, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 68
    .line 69
    invoke-virtual {p6}, Landroid/view/View;->getHeight()I

    .line 70
    .line 71
    .line 72
    move-result p6

    .line 73
    add-int/2addr p6, p5

    .line 74
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 75
    .line 76
    .line 77
    move-result p5

    .line 78
    sub-int/2addr p6, p5

    .line 79
    add-int/2addr p6, p4

    .line 80
    aget p5, p2, p3

    .line 81
    .line 82
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 83
    .line 84
    .line 85
    move-result p8

    .line 86
    add-int/2addr p8, p5

    .line 87
    sub-int/2addr p8, p4

    .line 88
    aget p2, p2, p3

    .line 89
    .line 90
    iget-object p3, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 91
    .line 92
    iget-object p3, p3, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 93
    .line 94
    invoke-virtual {p3}, Landroid/view/View;->getWidth()I

    .line 95
    .line 96
    .line 97
    move-result p3

    .line 98
    add-int/2addr p3, p2

    .line 99
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    sub-int/2addr p3, p1

    .line 104
    add-int/2addr p3, p4

    .line 105
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 106
    .line 107
    iget-object p1, p1, Lq8/X4;->j0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 108
    .line 109
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    const p4, 0x7f050016

    .line 114
    .line 115
    .line 116
    invoke-virtual {p2, p4}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 117
    .line 118
    .line 119
    move-result p2

    .line 120
    if-eqz p2, :cond_3

    .line 121
    .line 122
    iget p2, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->j:I

    .line 123
    .line 124
    if-ne p2, p7, :cond_1

    .line 125
    .line 126
    iget p2, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->k:I

    .line 127
    .line 128
    if-ne p2, p6, :cond_1

    .line 129
    .line 130
    iget p2, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->l:I

    .line 131
    .line 132
    if-ne p2, p8, :cond_1

    .line 133
    .line 134
    iget p2, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->x:I

    .line 135
    .line 136
    if-eq p2, p3, :cond_2

    .line 137
    .line 138
    :cond_1
    iput p7, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->j:I

    .line 139
    .line 140
    iput p6, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->k:I

    .line 141
    .line 142
    iput p8, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->l:I

    .line 143
    .line 144
    iput p3, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->x:I

    .line 145
    .line 146
    iget p2, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 147
    .line 148
    or-int/lit8 p2, p2, 0x4

    .line 149
    .line 150
    iput p2, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 151
    .line 152
    :cond_2
    iget p2, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 153
    .line 154
    if-eqz p2, :cond_6

    .line 155
    .line 156
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 157
    .line 158
    .line 159
    goto :goto_0

    .line 160
    :cond_3
    iget p2, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->y:I

    .line 161
    .line 162
    if-ne p2, p7, :cond_4

    .line 163
    .line 164
    iget p2, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->H:I

    .line 165
    .line 166
    if-ne p2, p6, :cond_4

    .line 167
    .line 168
    iget p2, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->L:I

    .line 169
    .line 170
    if-ne p2, p8, :cond_4

    .line 171
    .line 172
    iget p2, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->M:I

    .line 173
    .line 174
    if-eq p2, p3, :cond_5

    .line 175
    .line 176
    :cond_4
    iput p7, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->y:I

    .line 177
    .line 178
    iput p6, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->H:I

    .line 179
    .line 180
    iput p8, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->L:I

    .line 181
    .line 182
    iput p3, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->M:I

    .line 183
    .line 184
    iget p2, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 185
    .line 186
    or-int/lit8 p2, p2, 0x8

    .line 187
    .line 188
    iput p2, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 189
    .line 190
    :cond_5
    iget p2, p1, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->n0:I

    .line 191
    .line 192
    if-eqz p2, :cond_6

    .line 193
    .line 194
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 195
    .line 196
    .line 197
    :cond_6
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->l0:Lq8/X4;

    .line 198
    .line 199
    iget-object p1, p0, Lq8/X4;->j0:Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;

    .line 200
    .line 201
    iget-object p0, p0, Lq8/X4;->r0:Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 202
    .line 203
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->getRadius()F

    .line 204
    .line 205
    .line 206
    move-result p0

    .line 207
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/views/AlphaGradientFrameLayout;->setEndGradientCornerRadius(F)V

    .line 208
    .line 209
    .line 210
    return-void
.end method
