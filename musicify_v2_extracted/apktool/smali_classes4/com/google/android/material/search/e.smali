.class public final Lcom/google/android/material/search/e;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lcom/google/android/material/search/SearchView;

.field public final b:Landroid/view/View;

.field public final c:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

.field public final d:Landroid/widget/FrameLayout;

.field public final e:Landroid/widget/FrameLayout;

.field public final f:Lcom/google/android/material/appbar/MaterialToolbar;

.field public final g:Landroidx/appcompat/widget/Toolbar;

.field public final h:Landroid/widget/TextView;

.field public final i:Landroid/widget/EditText;

.field public final j:Landroid/widget/ImageButton;

.field public final k:Landroid/view/View;

.field public final l:Lcom/google/android/material/internal/TouchObserverFrameLayout;

.field public final m:Ltf/h;

.field public n:Landroid/animation/AnimatorSet;

.field public o:Lcom/google/android/material/search/SearchBar;


# direct methods
.method public constructor <init>(Lcom/google/android/material/search/SearchView;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/material/search/e;->a:Lcom/google/android/material/search/SearchView;

    .line 5
    .line 6
    iget-object v0, p1, Lcom/google/android/material/search/SearchView;->a:Landroid/view/View;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/google/android/material/search/e;->b:Landroid/view/View;

    .line 9
    .line 10
    iget-object v0, p1, Lcom/google/android/material/search/SearchView;->b:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/google/android/material/search/e;->c:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 13
    .line 14
    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->e:Landroid/widget/FrameLayout;

    .line 15
    .line 16
    iput-object v1, p0, Lcom/google/android/material/search/e;->d:Landroid/widget/FrameLayout;

    .line 17
    .line 18
    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->f:Landroid/widget/FrameLayout;

    .line 19
    .line 20
    iput-object v1, p0, Lcom/google/android/material/search/e;->e:Landroid/widget/FrameLayout;

    .line 21
    .line 22
    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->g:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 23
    .line 24
    iput-object v1, p0, Lcom/google/android/material/search/e;->f:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 25
    .line 26
    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->h:Landroidx/appcompat/widget/Toolbar;

    .line 27
    .line 28
    iput-object v1, p0, Lcom/google/android/material/search/e;->g:Landroidx/appcompat/widget/Toolbar;

    .line 29
    .line 30
    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->j:Landroid/widget/TextView;

    .line 31
    .line 32
    iput-object v1, p0, Lcom/google/android/material/search/e;->h:Landroid/widget/TextView;

    .line 33
    .line 34
    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->k:Landroid/widget/EditText;

    .line 35
    .line 36
    iput-object v1, p0, Lcom/google/android/material/search/e;->i:Landroid/widget/EditText;

    .line 37
    .line 38
    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->l:Landroid/widget/ImageButton;

    .line 39
    .line 40
    iput-object v1, p0, Lcom/google/android/material/search/e;->j:Landroid/widget/ImageButton;

    .line 41
    .line 42
    iget-object v1, p1, Lcom/google/android/material/search/SearchView;->x:Landroid/view/View;

    .line 43
    .line 44
    iput-object v1, p0, Lcom/google/android/material/search/e;->k:Landroid/view/View;

    .line 45
    .line 46
    iget-object p1, p1, Lcom/google/android/material/search/SearchView;->y:Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 47
    .line 48
    iput-object p1, p0, Lcom/google/android/material/search/e;->l:Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 49
    .line 50
    new-instance p1, Ltf/h;

    .line 51
    .line 52
    invoke-direct {p1, v0}, Ltf/h;-><init>(Landroid/view/View;)V

    .line 53
    .line 54
    .line 55
    iput-object p1, p0, Lcom/google/android/material/search/e;->m:Ltf/h;

    .line 56
    .line 57
    return-void
.end method

.method public static a(Lcom/google/android/material/search/e;F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/e;->j:Landroid/widget/ImageButton;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/material/search/e;->k:Landroid/view/View;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/google/android/material/search/e;->l:Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/google/android/material/search/e;->a:Lcom/google/android/material/search/SearchView;

    .line 17
    .line 18
    iget-boolean v0, v0, Lcom/google/android/material/search/SearchView;->b0:Z

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object p0, p0, Lcom/google/android/material/search/e;->f:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 23
    .line 24
    invoke-static {p0}, Lrf/y;->a(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method


# virtual methods
.method public final b(Landroid/animation/AnimatorSet;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x2

    .line 4
    iget-object v3, p0, Lcom/google/android/material/search/e;->f:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 5
    .line 6
    invoke-static {v3}, Lrf/y;->b(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/ImageButton;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    if-nez v3, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v3}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-static {v3}, Lo2/a;->b(Landroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    iget-object p0, p0, Lcom/google/android/material/search/e;->a:Lcom/google/android/material/search/SearchView;

    .line 22
    .line 23
    iget-boolean p0, p0, Lcom/google/android/material/search/SearchView;->a0:Z

    .line 24
    .line 25
    const/high16 v4, 0x3f800000    # 1.0f

    .line 26
    .line 27
    if-eqz p0, :cond_2

    .line 28
    .line 29
    instance-of p0, v3, Lm/b;

    .line 30
    .line 31
    if-eqz p0, :cond_1

    .line 32
    .line 33
    move-object p0, v3

    .line 34
    check-cast p0, Lm/b;

    .line 35
    .line 36
    new-array v4, v2, [F

    .line 37
    .line 38
    fill-array-data v4, :array_0

    .line 39
    .line 40
    .line 41
    invoke-static {v4}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    new-instance v5, Lzf/h;

    .line 46
    .line 47
    invoke-direct {v5, p0}, Lzf/h;-><init>(Lm/b;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v4, v5}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 51
    .line 52
    .line 53
    new-array p0, v1, [Landroid/animation/Animator;

    .line 54
    .line 55
    aput-object v4, p0, v0

    .line 56
    .line 57
    invoke-virtual {p1, p0}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    instance-of p0, v3, Lrf/e;

    .line 61
    .line 62
    if-eqz p0, :cond_4

    .line 63
    .line 64
    check-cast v3, Lrf/e;

    .line 65
    .line 66
    new-array p0, v2, [F

    .line 67
    .line 68
    fill-array-data p0, :array_1

    .line 69
    .line 70
    .line 71
    invoke-static {p0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    new-instance v2, Lzf/i;

    .line 76
    .line 77
    invoke-direct {v2, v3}, Lzf/i;-><init>(Lrf/e;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, v2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 81
    .line 82
    .line 83
    new-array v1, v1, [Landroid/animation/Animator;

    .line 84
    .line 85
    aput-object p0, v1, v0

    .line 86
    .line 87
    invoke-virtual {p1, v1}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :cond_2
    instance-of p0, v3, Lm/b;

    .line 92
    .line 93
    if-eqz p0, :cond_3

    .line 94
    .line 95
    move-object p0, v3

    .line 96
    check-cast p0, Lm/b;

    .line 97
    .line 98
    invoke-virtual {p0, v4}, Lm/b;->setProgress(F)V

    .line 99
    .line 100
    .line 101
    :cond_3
    instance-of p0, v3, Lrf/e;

    .line 102
    .line 103
    if-eqz p0, :cond_4

    .line 104
    .line 105
    check-cast v3, Lrf/e;

    .line 106
    .line 107
    invoke-virtual {v3, v4}, Lrf/e;->a(F)V

    .line 108
    .line 109
    .line 110
    :cond_4
    :goto_0
    return-void

    .line 111
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    :array_1
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final c(Z)Landroid/animation/AnimatorSet;
    .locals 11

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    new-instance v3, Landroid/animation/AnimatorSet;

    .line 5
    .line 6
    invoke-direct {v3}, Landroid/animation/AnimatorSet;-><init>()V

    .line 7
    .line 8
    .line 9
    iget-object v4, p0, Lcom/google/android/material/search/e;->f:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 10
    .line 11
    invoke-static {v4}, Lrf/y;->b(Landroidx/appcompat/widget/Toolbar;)Landroid/widget/ImageButton;

    .line 12
    .line 13
    .line 14
    move-result-object v5

    .line 15
    const/4 v6, 0x0

    .line 16
    if-nez v5, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0, v5}, Lcom/google/android/material/search/e;->f(Landroid/view/View;)I

    .line 20
    .line 21
    .line 22
    move-result v7

    .line 23
    int-to-float v7, v7

    .line 24
    new-array v8, v0, [F

    .line 25
    .line 26
    aput v7, v8, v2

    .line 27
    .line 28
    aput v6, v8, v1

    .line 29
    .line 30
    invoke-static {v8}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 31
    .line 32
    .line 33
    move-result-object v7

    .line 34
    new-array v8, v1, [Landroid/view/View;

    .line 35
    .line 36
    aput-object v5, v8, v2

    .line 37
    .line 38
    new-instance v9, Lrf/j;

    .line 39
    .line 40
    new-instance v10, LJ4/w1;

    .line 41
    .line 42
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-direct {v9, v10, v8}, Lrf/j;-><init>(Lrf/j$a;[Landroid/view/View;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v7, v9}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/google/android/material/search/e;->g()I

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    int-to-float v8, v8

    .line 56
    new-array v9, v0, [F

    .line 57
    .line 58
    aput v8, v9, v2

    .line 59
    .line 60
    aput v6, v9, v1

    .line 61
    .line 62
    invoke-static {v9}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 63
    .line 64
    .line 65
    move-result-object v8

    .line 66
    new-array v9, v1, [Landroid/view/View;

    .line 67
    .line 68
    aput-object v5, v9, v2

    .line 69
    .line 70
    invoke-static {v9}, Lrf/j;->a([Landroid/view/View;)Lrf/j;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-virtual {v8, v5}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 75
    .line 76
    .line 77
    new-array v5, v0, [Landroid/animation/Animator;

    .line 78
    .line 79
    aput-object v7, v5, v2

    .line 80
    .line 81
    aput-object v8, v5, v1

    .line 82
    .line 83
    invoke-virtual {v3, v5}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 84
    .line 85
    .line 86
    :goto_0
    invoke-static {v4}, Lrf/y;->a(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    if-nez v4, :cond_1

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_1
    invoke-virtual {p0, v4}, Lcom/google/android/material/search/e;->e(Landroid/view/View;)I

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    int-to-float v5, v5

    .line 98
    new-array v7, v0, [F

    .line 99
    .line 100
    aput v5, v7, v2

    .line 101
    .line 102
    aput v6, v7, v1

    .line 103
    .line 104
    invoke-static {v7}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    new-array v7, v1, [Landroid/view/View;

    .line 109
    .line 110
    aput-object v4, v7, v2

    .line 111
    .line 112
    new-instance v8, Lrf/j;

    .line 113
    .line 114
    new-instance v9, LJ4/w1;

    .line 115
    .line 116
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 117
    .line 118
    .line 119
    invoke-direct {v8, v9, v7}, Lrf/j;-><init>(Lrf/j$a;[Landroid/view/View;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v5, v8}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0}, Lcom/google/android/material/search/e;->g()I

    .line 126
    .line 127
    .line 128
    move-result p0

    .line 129
    int-to-float p0, p0

    .line 130
    new-array v7, v0, [F

    .line 131
    .line 132
    aput p0, v7, v2

    .line 133
    .line 134
    aput v6, v7, v1

    .line 135
    .line 136
    invoke-static {v7}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    new-array v6, v1, [Landroid/view/View;

    .line 141
    .line 142
    aput-object v4, v6, v2

    .line 143
    .line 144
    invoke-static {v6}, Lrf/j;->a([Landroid/view/View;)Lrf/j;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    invoke-virtual {p0, v4}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 149
    .line 150
    .line 151
    new-array v0, v0, [Landroid/animation/Animator;

    .line 152
    .line 153
    aput-object v5, v0, v2

    .line 154
    .line 155
    aput-object p0, v0, v1

    .line 156
    .line 157
    invoke-virtual {v3, v0}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 158
    .line 159
    .line 160
    :goto_1
    if-eqz p1, :cond_2

    .line 161
    .line 162
    const-wide/16 v0, 0x12c

    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_2
    const-wide/16 v0, 0xfa

    .line 166
    .line 167
    :goto_2
    invoke-virtual {v3, v0, v1}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 168
    .line 169
    .line 170
    sget-object p0, LXe/b;->b:Lo3/b;

    .line 171
    .line 172
    invoke-static {p1, p0}, Lrf/q;->a(ZLandroid/view/animation/Interpolator;)Landroid/animation/TimeInterpolator;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    invoke-virtual {v3, p0}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 177
    .line 178
    .line 179
    return-object v3
.end method

.method public final d(Z)Landroid/animation/AnimatorSet;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    const/16 v3, 0xb

    .line 6
    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x2

    .line 10
    new-instance v7, Landroid/animation/AnimatorSet;

    .line 11
    .line 12
    invoke-direct {v7}, Landroid/animation/AnimatorSet;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object v8, v0, Lcom/google/android/material/search/e;->n:Landroid/animation/AnimatorSet;

    .line 16
    .line 17
    if-eqz v8, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    new-instance v8, Landroid/animation/AnimatorSet;

    .line 21
    .line 22
    invoke-direct {v8}, Landroid/animation/AnimatorSet;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v8}, Lcom/google/android/material/search/e;->b(Landroid/animation/AnimatorSet;)V

    .line 26
    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    const-wide/16 v13, 0x12c

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const-wide/16 v13, 0xfa

    .line 34
    .line 35
    :goto_0
    invoke-virtual {v8, v13, v14}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 36
    .line 37
    .line 38
    sget-object v13, LXe/b;->b:Lo3/b;

    .line 39
    .line 40
    invoke-static {v1, v13}, Lrf/q;->a(ZLandroid/view/animation/Interpolator;)Landroid/animation/TimeInterpolator;

    .line 41
    .line 42
    .line 43
    move-result-object v13

    .line 44
    invoke-virtual {v8, v13}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual/range {p0 .. p1}, Lcom/google/android/material/search/e;->c(Z)Landroid/animation/AnimatorSet;

    .line 48
    .line 49
    .line 50
    move-result-object v13

    .line 51
    new-array v14, v6, [Landroid/animation/Animator;

    .line 52
    .line 53
    aput-object v8, v14, v5

    .line 54
    .line 55
    aput-object v13, v14, v4

    .line 56
    .line 57
    invoke-virtual {v7, v14}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 58
    .line 59
    .line 60
    :goto_1
    if-eqz v1, :cond_2

    .line 61
    .line 62
    sget-object v8, LXe/b;->a:Landroid/view/animation/LinearInterpolator;

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_2
    sget-object v8, LXe/b;->b:Lo3/b;

    .line 66
    .line 67
    :goto_2
    new-array v14, v6, [F

    .line 68
    .line 69
    fill-array-data v14, :array_0

    .line 70
    .line 71
    .line 72
    invoke-static {v14}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 73
    .line 74
    .line 75
    move-result-object v14

    .line 76
    if-eqz v1, :cond_3

    .line 77
    .line 78
    const-wide/16 v9, 0x12c

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_3
    const-wide/16 v9, 0xfa

    .line 82
    .line 83
    :goto_3
    invoke-virtual {v14, v9, v10}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 84
    .line 85
    .line 86
    invoke-static {v1, v8}, Lrf/q;->a(ZLandroid/view/animation/Interpolator;)Landroid/animation/TimeInterpolator;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    invoke-virtual {v14, v8}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 91
    .line 92
    .line 93
    iget-object v8, v0, Lcom/google/android/material/search/e;->b:Landroid/view/View;

    .line 94
    .line 95
    filled-new-array {v8}, [Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    new-instance v9, Lrf/j;

    .line 100
    .line 101
    new-instance v10, LH/a;

    .line 102
    .line 103
    invoke-direct {v10, v3}, LH/a;-><init>(I)V

    .line 104
    .line 105
    .line 106
    invoke-direct {v9, v10, v8}, Lrf/j;-><init>(Lrf/j$a;[Landroid/view/View;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v14, v9}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 110
    .line 111
    .line 112
    iget-object v8, v0, Lcom/google/android/material/search/e;->m:Ltf/h;

    .line 113
    .line 114
    iget-object v9, v8, Ltf/h;->j:Landroid/graphics/Rect;

    .line 115
    .line 116
    iget-object v10, v8, Ltf/h;->k:Landroid/graphics/Rect;

    .line 117
    .line 118
    iget-object v11, v0, Lcom/google/android/material/search/e;->a:Lcom/google/android/material/search/SearchView;

    .line 119
    .line 120
    if-eqz v9, :cond_4

    .line 121
    .line 122
    move/from16 v16, v5

    .line 123
    .line 124
    const/16 v17, 0x0

    .line 125
    .line 126
    goto :goto_4

    .line 127
    :cond_4
    new-instance v9, Landroid/graphics/Rect;

    .line 128
    .line 129
    invoke-virtual {v11}, Landroid/view/View;->getLeft()I

    .line 130
    .line 131
    .line 132
    move-result v12

    .line 133
    const/16 v17, 0x0

    .line 134
    .line 135
    invoke-virtual {v11}, Landroid/view/View;->getTop()I

    .line 136
    .line 137
    .line 138
    move-result v13

    .line 139
    invoke-virtual {v11}, Landroid/view/View;->getRight()I

    .line 140
    .line 141
    .line 142
    move-result v15

    .line 143
    move/from16 v16, v5

    .line 144
    .line 145
    invoke-virtual {v11}, Landroid/view/View;->getBottom()I

    .line 146
    .line 147
    .line 148
    move-result v5

    .line 149
    invoke-direct {v9, v12, v13, v15, v5}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 150
    .line 151
    .line 152
    :goto_4
    iget-object v5, v0, Lcom/google/android/material/search/e;->c:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 153
    .line 154
    if-eqz v10, :cond_5

    .line 155
    .line 156
    goto :goto_5

    .line 157
    :cond_5
    iget-object v10, v0, Lcom/google/android/material/search/e;->o:Lcom/google/android/material/search/SearchBar;

    .line 158
    .line 159
    invoke-static {v5, v10}, Lrf/A;->a(Landroid/view/View;Landroid/view/View;)Landroid/graphics/Rect;

    .line 160
    .line 161
    .line 162
    move-result-object v10

    .line 163
    :goto_5
    new-instance v12, Landroid/graphics/Rect;

    .line 164
    .line 165
    invoke-direct {v12, v10}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    .line 166
    .line 167
    .line 168
    iget-object v13, v0, Lcom/google/android/material/search/e;->o:Lcom/google/android/material/search/SearchBar;

    .line 169
    .line 170
    invoke-virtual {v13}, Lcom/google/android/material/search/SearchBar;->getCornerSize()F

    .line 171
    .line 172
    .line 173
    move-result v13

    .line 174
    invoke-virtual {v5}, Lcom/google/android/material/internal/ClippableRoundedCornerLayout;->getCornerRadius()F

    .line 175
    .line 176
    .line 177
    move-result v5

    .line 178
    invoke-virtual {v8}, Ltf/h;->b()I

    .line 179
    .line 180
    .line 181
    move-result v8

    .line 182
    int-to-float v8, v8

    .line 183
    invoke-static {v5, v8}, Ljava/lang/Math;->max(FF)F

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    new-instance v8, Lrf/p;

    .line 188
    .line 189
    invoke-direct {v8, v12}, Lrf/p;-><init>(Landroid/graphics/Rect;)V

    .line 190
    .line 191
    .line 192
    filled-new-array {v10, v9}, [Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v9

    .line 196
    invoke-static {v8, v9}, Landroid/animation/ValueAnimator;->ofObject(Landroid/animation/TypeEvaluator;[Ljava/lang/Object;)Landroid/animation/ValueAnimator;

    .line 197
    .line 198
    .line 199
    move-result-object v8

    .line 200
    new-instance v9, Lzf/g;

    .line 201
    .line 202
    invoke-direct {v9, v0, v13, v5, v12}, Lzf/g;-><init>(Lcom/google/android/material/search/e;FFLandroid/graphics/Rect;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v8, v9}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 206
    .line 207
    .line 208
    if-eqz v1, :cond_6

    .line 209
    .line 210
    const-wide/16 v9, 0x12c

    .line 211
    .line 212
    goto :goto_6

    .line 213
    :cond_6
    const-wide/16 v9, 0xfa

    .line 214
    .line 215
    :goto_6
    invoke-virtual {v8, v9, v10}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 216
    .line 217
    .line 218
    sget-object v5, LXe/b;->b:Lo3/b;

    .line 219
    .line 220
    invoke-static {v1, v5}, Lrf/q;->a(ZLandroid/view/animation/Interpolator;)Landroid/animation/TimeInterpolator;

    .line 221
    .line 222
    .line 223
    move-result-object v9

    .line 224
    invoke-virtual {v8, v9}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 225
    .line 226
    .line 227
    new-array v9, v6, [F

    .line 228
    .line 229
    fill-array-data v9, :array_1

    .line 230
    .line 231
    .line 232
    invoke-static {v9}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 233
    .line 234
    .line 235
    move-result-object v9

    .line 236
    if-eqz v1, :cond_7

    .line 237
    .line 238
    const-wide/16 v12, 0x32

    .line 239
    .line 240
    goto :goto_7

    .line 241
    :cond_7
    const-wide/16 v12, 0x2a

    .line 242
    .line 243
    :goto_7
    invoke-virtual {v9, v12, v13}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 244
    .line 245
    .line 246
    if-eqz v1, :cond_8

    .line 247
    .line 248
    const-wide/16 v12, 0xfa

    .line 249
    .line 250
    goto :goto_8

    .line 251
    :cond_8
    const-wide/16 v12, 0x0

    .line 252
    .line 253
    :goto_8
    invoke-virtual {v9, v12, v13}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 254
    .line 255
    .line 256
    sget-object v10, LXe/b;->a:Landroid/view/animation/LinearInterpolator;

    .line 257
    .line 258
    invoke-static {v1, v10}, Lrf/q;->a(ZLandroid/view/animation/Interpolator;)Landroid/animation/TimeInterpolator;

    .line 259
    .line 260
    .line 261
    move-result-object v12

    .line 262
    invoke-virtual {v9, v12}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 263
    .line 264
    .line 265
    iget-object v12, v0, Lcom/google/android/material/search/e;->j:Landroid/widget/ImageButton;

    .line 266
    .line 267
    new-array v13, v4, [Landroid/view/View;

    .line 268
    .line 269
    aput-object v12, v13, v16

    .line 270
    .line 271
    new-instance v12, Lrf/j;

    .line 272
    .line 273
    new-instance v15, LH/a;

    .line 274
    .line 275
    invoke-direct {v15, v3}, LH/a;-><init>(I)V

    .line 276
    .line 277
    .line 278
    invoke-direct {v12, v15, v13}, Lrf/j;-><init>(Lrf/j$a;[Landroid/view/View;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v9, v12}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 282
    .line 283
    .line 284
    new-instance v12, Landroid/animation/AnimatorSet;

    .line 285
    .line 286
    invoke-direct {v12}, Landroid/animation/AnimatorSet;-><init>()V

    .line 287
    .line 288
    .line 289
    new-array v13, v6, [F

    .line 290
    .line 291
    fill-array-data v13, :array_2

    .line 292
    .line 293
    .line 294
    invoke-static {v13}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 295
    .line 296
    .line 297
    move-result-object v13

    .line 298
    if-eqz v1, :cond_9

    .line 299
    .line 300
    const-wide/16 v20, 0x96

    .line 301
    .line 302
    :goto_9
    move v15, v4

    .line 303
    move-object/from16 v22, v5

    .line 304
    .line 305
    move-wide/from16 v4, v20

    .line 306
    .line 307
    goto :goto_a

    .line 308
    :cond_9
    const-wide/16 v20, 0x53

    .line 309
    .line 310
    goto :goto_9

    .line 311
    :goto_a
    invoke-virtual {v13, v4, v5}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 312
    .line 313
    .line 314
    if-eqz v1, :cond_a

    .line 315
    .line 316
    const-wide/16 v4, 0x4b

    .line 317
    .line 318
    goto :goto_b

    .line 319
    :cond_a
    const-wide/16 v4, 0x0

    .line 320
    .line 321
    :goto_b
    invoke-virtual {v13, v4, v5}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 322
    .line 323
    .line 324
    invoke-static {v1, v10}, Lrf/q;->a(ZLandroid/view/animation/Interpolator;)Landroid/animation/TimeInterpolator;

    .line 325
    .line 326
    .line 327
    move-result-object v4

    .line 328
    invoke-virtual {v13, v4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 329
    .line 330
    .line 331
    iget-object v4, v0, Lcom/google/android/material/search/e;->k:Landroid/view/View;

    .line 332
    .line 333
    iget-object v5, v0, Lcom/google/android/material/search/e;->l:Lcom/google/android/material/internal/TouchObserverFrameLayout;

    .line 334
    .line 335
    new-array v10, v6, [Landroid/view/View;

    .line 336
    .line 337
    aput-object v4, v10, v16

    .line 338
    .line 339
    aput-object v5, v10, v15

    .line 340
    .line 341
    move/from16 v18, v15

    .line 342
    .line 343
    new-instance v15, Lrf/j;

    .line 344
    .line 345
    new-instance v2, LH/a;

    .line 346
    .line 347
    invoke-direct {v2, v3}, LH/a;-><init>(I)V

    .line 348
    .line 349
    .line 350
    invoke-direct {v15, v2, v10}, Lrf/j;-><init>(Lrf/j$a;[Landroid/view/View;)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v13, v15}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    .line 357
    .line 358
    .line 359
    move-result v2

    .line 360
    int-to-float v2, v2

    .line 361
    const v3, 0x3d4cccd0    # 0.050000012f

    .line 362
    .line 363
    .line 364
    mul-float/2addr v2, v3

    .line 365
    const/high16 v3, 0x40000000    # 2.0f

    .line 366
    .line 367
    div-float/2addr v2, v3

    .line 368
    new-array v3, v6, [F

    .line 369
    .line 370
    aput v2, v3, v16

    .line 371
    .line 372
    aput v17, v3, v18

    .line 373
    .line 374
    invoke-static {v3}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 375
    .line 376
    .line 377
    move-result-object v2

    .line 378
    move-object v10, v7

    .line 379
    if-eqz v1, :cond_b

    .line 380
    .line 381
    const-wide/16 v6, 0x12c

    .line 382
    .line 383
    goto :goto_c

    .line 384
    :cond_b
    const-wide/16 v6, 0xfa

    .line 385
    .line 386
    :goto_c
    invoke-virtual {v2, v6, v7}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 387
    .line 388
    .line 389
    move-object/from16 v6, v22

    .line 390
    .line 391
    invoke-static {v1, v6}, Lrf/q;->a(ZLandroid/view/animation/Interpolator;)Landroid/animation/TimeInterpolator;

    .line 392
    .line 393
    .line 394
    move-result-object v7

    .line 395
    invoke-virtual {v2, v7}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 396
    .line 397
    .line 398
    filled-new-array {v4}, [Landroid/view/View;

    .line 399
    .line 400
    .line 401
    move-result-object v4

    .line 402
    invoke-static {v4}, Lrf/j;->a([Landroid/view/View;)Lrf/j;

    .line 403
    .line 404
    .line 405
    move-result-object v4

    .line 406
    invoke-virtual {v2, v4}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 407
    .line 408
    .line 409
    const/4 v3, 0x2

    .line 410
    new-array v4, v3, [F

    .line 411
    .line 412
    fill-array-data v4, :array_3

    .line 413
    .line 414
    .line 415
    invoke-static {v4}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 416
    .line 417
    .line 418
    move-result-object v4

    .line 419
    move-object v7, v2

    .line 420
    if-eqz v1, :cond_c

    .line 421
    .line 422
    const-wide/16 v2, 0x12c

    .line 423
    .line 424
    goto :goto_d

    .line 425
    :cond_c
    const-wide/16 v2, 0xfa

    .line 426
    .line 427
    :goto_d
    invoke-virtual {v4, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 428
    .line 429
    .line 430
    invoke-static {v1, v6}, Lrf/q;->a(ZLandroid/view/animation/Interpolator;)Landroid/animation/TimeInterpolator;

    .line 431
    .line 432
    .line 433
    move-result-object v2

    .line 434
    invoke-virtual {v4, v2}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 435
    .line 436
    .line 437
    move/from16 v15, v18

    .line 438
    .line 439
    new-array v2, v15, [Landroid/view/View;

    .line 440
    .line 441
    aput-object v5, v2, v16

    .line 442
    .line 443
    new-instance v3, Lrf/j;

    .line 444
    .line 445
    new-instance v5, LC3/J;

    .line 446
    .line 447
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 448
    .line 449
    .line 450
    invoke-direct {v3, v5, v2}, Lrf/j;-><init>(Lrf/j$a;[Landroid/view/View;)V

    .line 451
    .line 452
    .line 453
    invoke-virtual {v4, v3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 454
    .line 455
    .line 456
    const/4 v2, 0x3

    .line 457
    new-array v3, v2, [Landroid/animation/Animator;

    .line 458
    .line 459
    aput-object v13, v3, v16

    .line 460
    .line 461
    const/4 v15, 0x1

    .line 462
    aput-object v7, v3, v15

    .line 463
    .line 464
    const/4 v2, 0x2

    .line 465
    aput-object v4, v3, v2

    .line 466
    .line 467
    invoke-virtual {v12, v3}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 468
    .line 469
    .line 470
    iget-object v3, v0, Lcom/google/android/material/search/e;->d:Landroid/widget/FrameLayout;

    .line 471
    .line 472
    move/from16 v4, v16

    .line 473
    .line 474
    invoke-virtual {v0, v1, v4, v3}, Lcom/google/android/material/search/e;->i(ZZLandroid/view/View;)Landroid/animation/AnimatorSet;

    .line 475
    .line 476
    .line 477
    move-result-object v5

    .line 478
    iget-object v7, v0, Lcom/google/android/material/search/e;->g:Landroidx/appcompat/widget/Toolbar;

    .line 479
    .line 480
    invoke-virtual {v0, v1, v4, v7}, Lcom/google/android/material/search/e;->i(ZZLandroid/view/View;)Landroid/animation/AnimatorSet;

    .line 481
    .line 482
    .line 483
    move-result-object v13

    .line 484
    new-array v4, v2, [F

    .line 485
    .line 486
    fill-array-data v4, :array_4

    .line 487
    .line 488
    .line 489
    invoke-static {v4}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 490
    .line 491
    .line 492
    move-result-object v2

    .line 493
    if-eqz v1, :cond_d

    .line 494
    .line 495
    const-wide/16 v3, 0x12c

    .line 496
    .line 497
    goto :goto_e

    .line 498
    :cond_d
    const-wide/16 v3, 0xfa

    .line 499
    .line 500
    :goto_e
    invoke-virtual {v2, v3, v4}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 501
    .line 502
    .line 503
    invoke-static {v1, v6}, Lrf/q;->a(ZLandroid/view/animation/Interpolator;)Landroid/animation/TimeInterpolator;

    .line 504
    .line 505
    .line 506
    move-result-object v3

    .line 507
    invoke-virtual {v2, v3}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 508
    .line 509
    .line 510
    iget-boolean v3, v11, Lcom/google/android/material/search/SearchView;->b0:Z

    .line 511
    .line 512
    if-eqz v3, :cond_e

    .line 513
    .line 514
    invoke-static {v7}, Lrf/y;->a(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    .line 515
    .line 516
    .line 517
    move-result-object v3

    .line 518
    iget-object v4, v0, Lcom/google/android/material/search/e;->f:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 519
    .line 520
    invoke-static {v4}, Lrf/y;->a(Landroidx/appcompat/widget/Toolbar;)Landroidx/appcompat/widget/ActionMenuView;

    .line 521
    .line 522
    .line 523
    move-result-object v4

    .line 524
    new-instance v6, Lrf/f;

    .line 525
    .line 526
    invoke-direct {v6, v3, v4}, Lrf/f;-><init>(Landroidx/appcompat/widget/ActionMenuView;Landroidx/appcompat/widget/ActionMenuView;)V

    .line 527
    .line 528
    .line 529
    invoke-virtual {v2, v6}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 530
    .line 531
    .line 532
    :cond_e
    iget-object v3, v0, Lcom/google/android/material/search/e;->i:Landroid/widget/EditText;

    .line 533
    .line 534
    const/4 v15, 0x1

    .line 535
    invoke-virtual {v0, v1, v15, v3}, Lcom/google/android/material/search/e;->i(ZZLandroid/view/View;)Landroid/animation/AnimatorSet;

    .line 536
    .line 537
    .line 538
    move-result-object v3

    .line 539
    iget-object v4, v0, Lcom/google/android/material/search/e;->h:Landroid/widget/TextView;

    .line 540
    .line 541
    invoke-virtual {v0, v1, v15, v4}, Lcom/google/android/material/search/e;->i(ZZLandroid/view/View;)Landroid/animation/AnimatorSet;

    .line 542
    .line 543
    .line 544
    move-result-object v4

    .line 545
    const/16 v6, 0x9

    .line 546
    .line 547
    new-array v6, v6, [Landroid/animation/Animator;

    .line 548
    .line 549
    const/16 v16, 0x0

    .line 550
    .line 551
    aput-object v14, v6, v16

    .line 552
    .line 553
    aput-object v8, v6, v15

    .line 554
    .line 555
    const/16 v17, 0x2

    .line 556
    .line 557
    aput-object v9, v6, v17

    .line 558
    .line 559
    const/16 v19, 0x3

    .line 560
    .line 561
    aput-object v12, v6, v19

    .line 562
    .line 563
    const/4 v7, 0x4

    .line 564
    aput-object v5, v6, v7

    .line 565
    .line 566
    const/4 v5, 0x5

    .line 567
    aput-object v13, v6, v5

    .line 568
    .line 569
    const/4 v5, 0x6

    .line 570
    aput-object v2, v6, v5

    .line 571
    .line 572
    const/4 v2, 0x7

    .line 573
    aput-object v3, v6, v2

    .line 574
    .line 575
    const/16 v2, 0x8

    .line 576
    .line 577
    aput-object v4, v6, v2

    .line 578
    .line 579
    invoke-virtual {v10, v6}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 580
    .line 581
    .line 582
    new-instance v2, Lcom/google/android/material/search/e$a;

    .line 583
    .line 584
    invoke-direct {v2, v0, v1}, Lcom/google/android/material/search/e$a;-><init>(Lcom/google/android/material/search/e;Z)V

    .line 585
    .line 586
    .line 587
    invoke-virtual {v10, v2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 588
    .line 589
    .line 590
    return-object v10

    .line 591
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    :array_1
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    :array_2
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    :array_3
    .array-data 4
        0x3f733333    # 0.95f
        0x3f800000    # 1.0f
    .end array-data

    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    :array_4
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final e(Landroid/view/View;)I
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginEnd()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lcom/google/android/material/search/e;->o:Lcom/google/android/material/search/SearchBar;

    .line 12
    .line 13
    invoke-static {v0}, Lrf/A;->d(Landroid/view/View;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object p0, p0, Lcom/google/android/material/search/e;->o:Lcom/google/android/material/search/SearchBar;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getLeft()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    sub-int/2addr p0, p1

    .line 26
    return p0

    .line 27
    :cond_0
    iget-object v0, p0, Lcom/google/android/material/search/e;->o:Lcom/google/android/material/search/SearchBar;

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/view/View;->getRight()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object p0, p0, Lcom/google/android/material/search/e;->a:Lcom/google/android/material/search/SearchView;

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    sub-int/2addr v0, p0

    .line 40
    add-int/2addr v0, p1

    .line 41
    return v0
.end method

.method public final f(Landroid/view/View;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/ViewGroup$MarginLayoutParams;->getMarginStart()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lcom/google/android/material/search/e;->o:Lcom/google/android/material/search/SearchBar;

    .line 12
    .line 13
    sget-object v1, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getPaddingStart()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iget-object v1, p0, Lcom/google/android/material/search/e;->o:Lcom/google/android/material/search/SearchBar;

    .line 20
    .line 21
    invoke-static {v1}, Lrf/A;->d(Landroid/view/View;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    iget-object v1, p0, Lcom/google/android/material/search/e;->o:Lcom/google/android/material/search/SearchBar;

    .line 28
    .line 29
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    iget-object p0, p0, Lcom/google/android/material/search/e;->o:Lcom/google/android/material/search/SearchBar;

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getRight()I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    sub-int/2addr v1, p0

    .line 40
    add-int/2addr v1, p1

    .line 41
    sub-int/2addr v1, v0

    .line 42
    return v1

    .line 43
    :cond_0
    iget-object p0, p0, Lcom/google/android/material/search/e;->o:Lcom/google/android/material/search/SearchBar;

    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/view/View;->getLeft()I

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    sub-int/2addr p0, p1

    .line 50
    add-int/2addr p0, v0

    .line 51
    return p0
.end method

.method public final g()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/e;->e:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->getBottom()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    add-int/2addr v0, v1

    .line 12
    div-int/lit8 v0, v0, 0x2

    .line 13
    .line 14
    iget-object v1, p0, Lcom/google/android/material/search/e;->o:Lcom/google/android/material/search/SearchBar;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iget-object p0, p0, Lcom/google/android/material/search/e;->o:Lcom/google/android/material/search/SearchBar;

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getBottom()I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    add-int/2addr p0, v1

    .line 27
    div-int/lit8 p0, p0, 0x2

    .line 28
    .line 29
    sub-int/2addr p0, v0

    .line 30
    return p0
.end method

.method public final h(Z)Landroid/animation/AnimatorSet;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    new-instance v2, Landroid/animation/AnimatorSet;

    .line 4
    .line 5
    invoke-direct {v2}, Landroid/animation/AnimatorSet;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v3, p0, Lcom/google/android/material/search/e;->c:Lcom/google/android/material/internal/ClippableRoundedCornerLayout;

    .line 9
    .line 10
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    int-to-float v4, v4

    .line 15
    const/4 v5, 0x2

    .line 16
    new-array v5, v5, [F

    .line 17
    .line 18
    aput v4, v5, v1

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    aput v4, v5, v0

    .line 22
    .line 23
    invoke-static {v5}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    new-array v5, v0, [Landroid/view/View;

    .line 28
    .line 29
    aput-object v3, v5, v1

    .line 30
    .line 31
    invoke-static {v5}, Lrf/j;->a([Landroid/view/View;)Lrf/j;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v4, v3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 36
    .line 37
    .line 38
    new-array v0, v0, [Landroid/animation/Animator;

    .line 39
    .line 40
    aput-object v4, v0, v1

    .line 41
    .line 42
    invoke-virtual {v2, v0}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, v2}, Lcom/google/android/material/search/e;->b(Landroid/animation/AnimatorSet;)V

    .line 46
    .line 47
    .line 48
    sget-object p0, LXe/b;->b:Lo3/b;

    .line 49
    .line 50
    invoke-static {p1, p0}, Lrf/q;->a(ZLandroid/view/animation/Interpolator;)Landroid/animation/TimeInterpolator;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {v2, p0}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 55
    .line 56
    .line 57
    if-eqz p1, :cond_0

    .line 58
    .line 59
    const-wide/16 p0, 0x15e

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    const-wide/16 p0, 0x12c

    .line 63
    .line 64
    :goto_0
    invoke-virtual {v2, p0, p1}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 65
    .line 66
    .line 67
    return-object v2
.end method

.method public final i(ZZLandroid/view/View;)Landroid/animation/AnimatorSet;
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x2

    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, p3}, Lcom/google/android/material/search/e;->f(Landroid/view/View;)I

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p0, p3}, Lcom/google/android/material/search/e;->e(Landroid/view/View;)I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    :goto_0
    int-to-float p2, p2

    .line 16
    const/4 v3, 0x0

    .line 17
    new-array v4, v2, [F

    .line 18
    .line 19
    aput p2, v4, v1

    .line 20
    .line 21
    aput v3, v4, v0

    .line 22
    .line 23
    invoke-static {v4}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    filled-new-array {p3}, [Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    new-instance v5, Lrf/j;

    .line 32
    .line 33
    new-instance v6, LJ4/w1;

    .line 34
    .line 35
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-direct {v5, v6, v4}, Lrf/j;-><init>(Lrf/j$a;[Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p2, v5}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/google/android/material/search/e;->g()I

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    int-to-float p0, p0

    .line 49
    new-array v4, v2, [F

    .line 50
    .line 51
    aput p0, v4, v1

    .line 52
    .line 53
    aput v3, v4, v0

    .line 54
    .line 55
    invoke-static {v4}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    filled-new-array {p3}, [Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    invoke-static {p3}, Lrf/j;->a([Landroid/view/View;)Lrf/j;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    invoke-virtual {p0, p3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 68
    .line 69
    .line 70
    new-instance p3, Landroid/animation/AnimatorSet;

    .line 71
    .line 72
    invoke-direct {p3}, Landroid/animation/AnimatorSet;-><init>()V

    .line 73
    .line 74
    .line 75
    new-array v2, v2, [Landroid/animation/Animator;

    .line 76
    .line 77
    aput-object p2, v2, v1

    .line 78
    .line 79
    aput-object p0, v2, v0

    .line 80
    .line 81
    invoke-virtual {p3, v2}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 82
    .line 83
    .line 84
    if-eqz p1, :cond_1

    .line 85
    .line 86
    const-wide/16 v0, 0x12c

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_1
    const-wide/16 v0, 0xfa

    .line 90
    .line 91
    :goto_1
    invoke-virtual {p3, v0, v1}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 92
    .line 93
    .line 94
    sget-object p0, LXe/b;->b:Lo3/b;

    .line 95
    .line 96
    invoke-static {p1, p0}, Lrf/q;->a(ZLandroid/view/animation/Interpolator;)Landroid/animation/TimeInterpolator;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-virtual {p3, p0}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 101
    .line 102
    .line 103
    return-object p3
.end method

.method public final j()Landroid/animation/AnimatorSet;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/material/search/e;->o:Lcom/google/android/material/search/SearchBar;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/android/material/search/e;->a:Lcom/google/android/material/search/SearchView;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/google/android/material/search/SearchView;->g()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1}, Lcom/google/android/material/search/SearchView;->f()V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0, v2}, Lcom/google/android/material/search/e;->d(Z)Landroid/animation/AnimatorSet;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Lcom/google/android/material/search/b;

    .line 22
    .line 23
    invoke-direct {v1, p0}, Lcom/google/android/material/search/b;-><init>(Lcom/google/android/material/search/e;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    .line 30
    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_1
    invoke-virtual {v1}, Lcom/google/android/material/search/SearchView;->g()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-virtual {v1}, Lcom/google/android/material/search/SearchView;->f()V

    .line 40
    .line 41
    .line 42
    :cond_2
    invoke-virtual {p0, v2}, Lcom/google/android/material/search/e;->h(Z)Landroid/animation/AnimatorSet;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    new-instance v1, Lcom/google/android/material/search/d;

    .line 47
    .line 48
    invoke-direct {v1, p0}, Lcom/google/android/material/search/d;-><init>(Lcom/google/android/material/search/e;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->start()V

    .line 55
    .line 56
    .line 57
    return-object v0
.end method
