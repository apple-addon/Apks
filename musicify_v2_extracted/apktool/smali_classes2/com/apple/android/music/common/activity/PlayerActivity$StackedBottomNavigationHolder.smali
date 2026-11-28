.class public final Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;
.super LM9/e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/activity/PlayerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "StackedBottomNavigationHolder"
.end annotation


# instance fields
.field public final c:Landroid/view/View;

.field public final d:Landroid/view/View;

.field public final e:Landroid/view/View;

.field public final f:Z

.field public final g:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:Lcom/apple/android/music/common/activity/PlayerActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/PlayerActivity;Landroid/view/View;Lcom/apple/android/music/player/PlayerBottomSheetBehavior;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;->h:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 2
    .line 3
    invoke-direct {p0}, LM9/e;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;->c:Landroid/view/View;

    .line 7
    .line 8
    iput-object p3, p0, LM9/e;->a:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 9
    .line 10
    const v0, 0x7f0a0168

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;->d:Landroid/view/View;

    .line 18
    .line 19
    const v0, 0x7f0a0831

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    iput-object p2, p0, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;->e:Landroid/view/View;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/apple/android/music/player/f1;->a(Lcom/apple/android/music/common/activity/PlayerActivity;)Z

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    iput-boolean p2, p0, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;->f:Z

    .line 33
    .line 34
    new-instance p2, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder$1;

    .line 35
    .line 36
    invoke-direct {p2, p0, p1, p3}, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder$1;-><init>(Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;Lcom/apple/android/music/common/activity/PlayerActivity;Lcom/apple/android/music/player/PlayerBottomSheetBehavior;)V

    .line 37
    .line 38
    .line 39
    iput-object p2, p0, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;->g:Landroidx/lifecycle/K;

    .line 40
    .line 41
    iget-object p0, p1, Lcom/apple/android/music/common/activity/PlayerActivity;->X0:Landroidx/lifecycle/MutableLiveData;

    .line 42
    .line 43
    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final b(F)V
    .locals 7

    .line 1
    iget v0, p0, LM9/e;->b:F

    .line 2
    .line 3
    mul-float/2addr v0, p1

    .line 4
    iget-boolean v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;->f:Z

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v1, p0, LM9/e;->a:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    const/high16 v1, 0x437f0000    # 255.0f

    .line 15
    .line 16
    mul-float/2addr v0, v1

    .line 17
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/high16 v1, -0x1000000

    .line 22
    .line 23
    invoke-static {v1, v0}, Ln2/a;->i(II)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget-object v1, p0, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;->c:Landroid/view/View;

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 30
    .line 31
    .line 32
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;->d:Landroid/view/View;

    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;->h:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 35
    .line 36
    const/high16 v1, -0x3e600000    # -20.0f

    .line 37
    .line 38
    const/high16 v2, 0x3f800000    # 1.0f

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    mul-float v4, p1, v1

    .line 44
    .line 45
    float-to-double v4, v4

    .line 46
    invoke-static {v4, v5}, Ljava/lang/Math;->exp(D)D

    .line 47
    .line 48
    .line 49
    move-result-wide v4

    .line 50
    double-to-float v4, v4

    .line 51
    sub-float v4, v2, v4

    .line 52
    .line 53
    iget-object v5, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->X0:Landroidx/lifecycle/MutableLiveData;

    .line 54
    .line 55
    invoke-virtual {v5}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    if-eqz v6, :cond_1

    .line 60
    .line 61
    invoke-virtual {v5}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    check-cast v5, Ljava/lang/Integer;

    .line 66
    .line 67
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    goto :goto_1

    .line 72
    :cond_1
    move v5, v3

    .line 73
    :goto_1
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    add-int/2addr v6, v5

    .line 78
    int-to-float v5, v6

    .line 79
    mul-float/2addr v4, v5

    .line 80
    invoke-virtual {v0, v4}, Landroid/view/View;->setTranslationY(F)V

    .line 81
    .line 82
    .line 83
    :cond_2
    new-instance v0, Landroid/animation/ArgbEvaluator;

    .line 84
    .line 85
    invoke-direct {v0}, Landroid/animation/ArgbEvaluator;-><init>()V

    .line 86
    .line 87
    .line 88
    const v4, 0x7f0a0167

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0, v4}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    const v6, 0x7f0a0166

    .line 96
    .line 97
    .line 98
    if-nez v5, :cond_3

    .line 99
    .line 100
    invoke-virtual {p0, v6}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    :cond_3
    if-eqz v5, :cond_5

    .line 105
    .line 106
    invoke-virtual {p0, v4}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    if-nez v4, :cond_4

    .line 111
    .line 112
    invoke-virtual {p0, v6}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    :cond_4
    invoke-virtual {v4}, Landroid/view/View;->getFitsSystemWindows()Z

    .line 117
    .line 118
    .line 119
    move-result v4

    .line 120
    xor-int/lit8 v4, v4, 0x1

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_5
    move v4, v3

    .line 124
    :goto_2
    if-eqz v4, :cond_6

    .line 125
    .line 126
    invoke-static {p0}, Lcom/apple/android/music/player/f1;->a(Lcom/apple/android/music/common/activity/PlayerActivity;)Z

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    goto :goto_3

    .line 131
    :cond_6
    move v4, v3

    .line 132
    :goto_3
    if-eqz v4, :cond_7

    .line 133
    .line 134
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    const/high16 v5, 0x40a00000    # 5.0f

    .line 139
    .line 140
    sub-float v6, p1, v2

    .line 141
    .line 142
    mul-float/2addr v6, v5

    .line 143
    float-to-double v5, v6

    .line 144
    invoke-static {v5, v6}, Ljava/lang/Math;->exp(D)D

    .line 145
    .line 146
    .line 147
    move-result-wide v5

    .line 148
    double-to-float v5, v5

    .line 149
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 150
    .line 151
    .line 152
    move-result-object v6

    .line 153
    invoke-virtual {v0, v5, v4, v6}, Landroid/animation/ArgbEvaluator;->evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    check-cast v4, Ljava/lang/Integer;

    .line 158
    .line 159
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 160
    .line 161
    .line 162
    move-result v4

    .line 163
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    invoke-virtual {v5, v4}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 168
    .line 169
    .line 170
    :cond_7
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    invoke-virtual {v4}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    invoke-virtual {v4}, Landroid/view/View;->getSystemUiVisibility()I

    .line 179
    .line 180
    .line 181
    move-result v4

    .line 182
    and-int/lit16 v4, v4, 0x202

    .line 183
    .line 184
    if-eqz v4, :cond_8

    .line 185
    .line 186
    const v4, 0x7f060032

    .line 187
    .line 188
    .line 189
    invoke-virtual {p0, v4}, Landroid/content/Context;->getColor(I)I

    .line 190
    .line 191
    .line 192
    move-result v4

    .line 193
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 194
    .line 195
    .line 196
    move-result-object v4

    .line 197
    mul-float/2addr p1, v1

    .line 198
    float-to-double v5, p1

    .line 199
    invoke-static {v5, v6}, Ljava/lang/Math;->exp(D)D

    .line 200
    .line 201
    .line 202
    move-result-wide v5

    .line 203
    double-to-float p1, v5

    .line 204
    sub-float/2addr v2, p1

    .line 205
    const p1, 0x3f7f7cee    # 0.998f

    .line 206
    .line 207
    .line 208
    invoke-static {v2, p1}, Ljava/lang/Math;->min(FF)F

    .line 209
    .line 210
    .line 211
    move-result p1

    .line 212
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    invoke-virtual {v0, p1, v4, v1}, Landroid/animation/ArgbEvaluator;->evaluate(FLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    check-cast p1, Ljava/lang/Integer;

    .line 221
    .line 222
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 223
    .line 224
    .line 225
    move-result p1

    .line 226
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 227
    .line 228
    .line 229
    move-result-object p0

    .line 230
    invoke-virtual {p0, p1}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 231
    .line 232
    .line 233
    :cond_8
    return-void
.end method

.method public final c(I)V
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity$StackedBottomNavigationHolder;->h:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 2
    .line 3
    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f050007

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_3

    .line 15
    .line 16
    const/4 v0, 0x3

    .line 17
    if-eq p1, v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    if-eq p1, v0, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->n1:Ljava/lang/Integer;

    .line 24
    .line 25
    if-eqz p1, :cond_3

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->n1:Ljava/lang/Integer;

    .line 36
    .line 37
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    invoke-virtual {p1, p0}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->n1:Ljava/lang/Integer;

    .line 46
    .line 47
    if-nez p1, :cond_2

    .line 48
    .line 49
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p1}, Landroid/view/View;->getSystemUiVisibility()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    iput-object p1, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->n1:Ljava/lang/Integer;

    .line 66
    .line 67
    :cond_2
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iget-object p0, p0, Lcom/apple/android/music/common/activity/PlayerActivity;->n1:Ljava/lang/Integer;

    .line 76
    .line 77
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    and-int/lit16 p0, p0, -0x2011

    .line 82
    .line 83
    invoke-virtual {p1, p0}, Landroid/view/View;->setSystemUiVisibility(I)V

    .line 84
    .line 85
    .line 86
    :cond_3
    :goto_0
    return-void
.end method
