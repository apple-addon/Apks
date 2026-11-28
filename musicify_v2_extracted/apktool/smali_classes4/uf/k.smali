.class public final Luf/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# instance fields
.field public final synthetic a:Lcom/google/android/material/navigation/NavigationView;


# direct methods
.method public constructor <init>(Lcom/google/android/material/navigation/NavigationView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Luf/k;->a:Lcom/google/android/material/navigation/NavigationView;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onGlobalLayout()V
    .locals 7

    .line 1
    iget-object p0, p0, Luf/k;->a:Lcom/google/android/material/navigation/NavigationView;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/google/android/material/navigation/NavigationView;->x:[I

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    aget v2, v0, v1

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    move v2, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v2, v3

    .line 17
    :goto_0
    iget-object v4, p0, Lcom/google/android/material/navigation/NavigationView;->j:Lrf/l;

    .line 18
    .line 19
    iget-boolean v5, v4, Lrf/l;->Z:Z

    .line 20
    .line 21
    if-eq v5, v2, :cond_3

    .line 22
    .line 23
    iput-boolean v2, v4, Lrf/l;->Z:Z

    .line 24
    .line 25
    iget-object v5, v4, Lrf/l;->b:Landroid/widget/LinearLayout;

    .line 26
    .line 27
    invoke-virtual {v5}, Landroid/view/ViewGroup;->getChildCount()I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-lez v5, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    iget-boolean v5, v4, Lrf/l;->Z:Z

    .line 35
    .line 36
    if-eqz v5, :cond_2

    .line 37
    .line 38
    iget v5, v4, Lrf/l;->b0:I

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    :goto_1
    move v5, v3

    .line 42
    :goto_2
    iget-object v4, v4, Lrf/l;->a:Lcom/google/android/material/internal/NavigationMenuView;

    .line 43
    .line 44
    invoke-virtual {v4}, Landroid/view/View;->getPaddingBottom()I

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    invoke-virtual {v4, v3, v5, v3, v6}, Landroid/view/View;->setPadding(IIII)V

    .line 49
    .line 50
    .line 51
    :cond_3
    if-eqz v2, :cond_4

    .line 52
    .line 53
    iget-boolean v2, p0, Lcom/google/android/material/navigation/NavigationView;->L:Z

    .line 54
    .line 55
    if-eqz v2, :cond_4

    .line 56
    .line 57
    move v2, v1

    .line 58
    goto :goto_3

    .line 59
    :cond_4
    move v2, v3

    .line 60
    :goto_3
    invoke-virtual {p0, v2}, Lrf/r;->setDrawTopInsetForeground(Z)V

    .line 61
    .line 62
    .line 63
    aget v2, v0, v3

    .line 64
    .line 65
    if-eqz v2, :cond_6

    .line 66
    .line 67
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    add-int/2addr v4, v2

    .line 72
    if-nez v4, :cond_5

    .line 73
    .line 74
    goto :goto_4

    .line 75
    :cond_5
    move v2, v3

    .line 76
    goto :goto_5

    .line 77
    :cond_6
    :goto_4
    move v2, v1

    .line 78
    :goto_5
    invoke-virtual {p0, v2}, Lrf/r;->setDrawLeftInsetForeground(Z)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    :goto_6
    instance-of v4, v2, Landroid/content/ContextWrapper;

    .line 86
    .line 87
    if-eqz v4, :cond_8

    .line 88
    .line 89
    instance-of v4, v2, Landroid/app/Activity;

    .line 90
    .line 91
    if-eqz v4, :cond_7

    .line 92
    .line 93
    check-cast v2, Landroid/app/Activity;

    .line 94
    .line 95
    goto :goto_7

    .line 96
    :cond_7
    check-cast v2, Landroid/content/ContextWrapper;

    .line 97
    .line 98
    invoke-virtual {v2}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    goto :goto_6

    .line 103
    :cond_8
    const/4 v2, 0x0

    .line 104
    :goto_7
    if-eqz v2, :cond_e

    .line 105
    .line 106
    const-string v4, "window"

    .line 107
    .line 108
    invoke-virtual {v2, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v4

    .line 112
    check-cast v4, Landroid/view/WindowManager;

    .line 113
    .line 114
    invoke-interface {v4}, Landroid/view/WindowManager;->getCurrentWindowMetrics()Landroid/view/WindowMetrics;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    invoke-virtual {v4}, Landroid/view/WindowMetrics;->getBounds()Landroid/graphics/Rect;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    invoke-virtual {v4}, Landroid/graphics/Rect;->height()I

    .line 123
    .line 124
    .line 125
    move-result v5

    .line 126
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 127
    .line 128
    .line 129
    move-result v6

    .line 130
    sub-int/2addr v5, v6

    .line 131
    aget v6, v0, v1

    .line 132
    .line 133
    if-ne v5, v6, :cond_9

    .line 134
    .line 135
    move v5, v1

    .line 136
    goto :goto_8

    .line 137
    :cond_9
    move v5, v3

    .line 138
    :goto_8
    invoke-virtual {v2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    invoke-virtual {v2}, Landroid/view/Window;->getNavigationBarColor()I

    .line 143
    .line 144
    .line 145
    move-result v2

    .line 146
    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    if-eqz v2, :cond_a

    .line 151
    .line 152
    move v2, v1

    .line 153
    goto :goto_9

    .line 154
    :cond_a
    move v2, v3

    .line 155
    :goto_9
    if-eqz v5, :cond_b

    .line 156
    .line 157
    if-eqz v2, :cond_b

    .line 158
    .line 159
    iget-boolean v2, p0, Lcom/google/android/material/navigation/NavigationView;->M:Z

    .line 160
    .line 161
    if-eqz v2, :cond_b

    .line 162
    .line 163
    move v2, v1

    .line 164
    goto :goto_a

    .line 165
    :cond_b
    move v2, v3

    .line 166
    :goto_a
    invoke-virtual {p0, v2}, Lrf/r;->setDrawBottomInsetForeground(Z)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v4}, Landroid/graphics/Rect;->width()I

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    aget v5, v0, v3

    .line 174
    .line 175
    if-eq v2, v5, :cond_d

    .line 176
    .line 177
    invoke-virtual {v4}, Landroid/graphics/Rect;->width()I

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 182
    .line 183
    .line 184
    move-result v4

    .line 185
    sub-int/2addr v2, v4

    .line 186
    aget v0, v0, v3

    .line 187
    .line 188
    if-ne v2, v0, :cond_c

    .line 189
    .line 190
    goto :goto_b

    .line 191
    :cond_c
    move v1, v3

    .line 192
    :cond_d
    :goto_b
    invoke-virtual {p0, v1}, Lrf/r;->setDrawRightInsetForeground(Z)V

    .line 193
    .line 194
    .line 195
    :cond_e
    return-void
.end method
