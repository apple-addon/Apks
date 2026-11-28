.class public final LBa/j0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LBa/j0;

.field public static final b:F

.field public static final c:F


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LBa/j0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LBa/j0;->a:LBa/j0;

    .line 7
    .line 8
    const v0, 0x3f0ccccd    # 0.55f

    .line 9
    .line 10
    .line 11
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Lui/a;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    const/high16 v3, 0x3f800000    # 1.0f

    .line 19
    .line 20
    invoke-direct {v1, v2, v3}, Lui/a;-><init>(FF)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0, v1}, Lui/j;->k(Ljava/lang/Comparable;Lui/b;)Ljava/lang/Comparable;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/lang/Number;

    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    sput v0, LBa/j0;->b:F

    .line 34
    .line 35
    const v0, 0x3f19999a    # 0.6f

    .line 36
    .line 37
    .line 38
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    new-instance v1, Lui/a;

    .line 43
    .line 44
    invoke-direct {v1, v2, v3}, Lui/a;-><init>(FF)V

    .line 45
    .line 46
    .line 47
    invoke-static {v0, v1}, Lui/j;->k(Ljava/lang/Comparable;Lui/b;)Ljava/lang/Comparable;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Ljava/lang/Number;

    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    sput v0, LBa/j0;->c:F

    .line 58
    .line 59
    return-void
.end method

.method public static final c(Landroid/graphics/drawable/LayerDrawable;LBa/l0;)V
    .locals 6

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "scheme"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v0, 0x7f0a0117

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, Landroid/graphics/drawable/LayerDrawable;->findDrawableByLayerId(I)Landroid/graphics/drawable/Drawable;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move-object v0, v1

    .line 27
    :goto_0
    instance-of v2, v0, Landroid/graphics/drawable/GradientDrawable;

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    check-cast v0, Landroid/graphics/drawable/GradientDrawable;

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move-object v0, v1

    .line 35
    :goto_1
    iget-boolean v2, p1, LBa/l0;->a:Z

    .line 36
    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    sget v3, LBa/j0;->c:F

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_2
    sget v3, LBa/j0;->b:F

    .line 43
    .line 44
    :goto_2
    const/16 v4, 0xff

    .line 45
    .line 46
    int-to-float v4, v4

    .line 47
    mul-float/2addr v3, v4

    .line 48
    invoke-static {v3}, Lqi/a;->b(F)I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    sget-object v4, LBa/l0;->c:LBa/l0;

    .line 53
    .line 54
    invoke-virtual {p1, v4}, LBa/l0;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    const v5, 0x7f0a075d

    .line 59
    .line 60
    .line 61
    if-eqz v4, :cond_5

    .line 62
    .line 63
    invoke-static {}, Lcom/apple/android/music/U;->a()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    const v4, 0x7f08066e

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, v4}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    instance-of v4, v2, Landroid/graphics/drawable/GradientDrawable;

    .line 75
    .line 76
    if-eqz v4, :cond_3

    .line 77
    .line 78
    check-cast v2, Landroid/graphics/drawable/GradientDrawable;

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_3
    move-object v2, v1

    .line 82
    :goto_3
    if-eqz v2, :cond_4

    .line 83
    .line 84
    invoke-static {v2, v3}, LBa/j0;->h(Landroid/graphics/drawable/GradientDrawable;I)V

    .line 85
    .line 86
    .line 87
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_4
    move-object v2, v1

    .line 91
    :goto_4
    invoke-virtual {p0, v5, v2}, Landroid/graphics/drawable/LayerDrawable;->setDrawableByLayerId(ILandroid/graphics/drawable/Drawable;)Z

    .line 92
    .line 93
    .line 94
    if-eqz v0, :cond_9

    .line 95
    .line 96
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 97
    .line 98
    .line 99
    goto :goto_7

    .line 100
    :cond_5
    if-eqz v2, :cond_6

    .line 101
    .line 102
    const v2, 0x7f08066f

    .line 103
    .line 104
    .line 105
    goto :goto_5

    .line 106
    :cond_6
    const v2, 0x7f080670

    .line 107
    .line 108
    .line 109
    :goto_5
    invoke-static {}, Lcom/apple/android/music/U;->a()Landroid/content/Context;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    invoke-virtual {v4, v2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    instance-of v4, v2, Landroid/graphics/drawable/GradientDrawable;

    .line 118
    .line 119
    if-eqz v4, :cond_7

    .line 120
    .line 121
    check-cast v2, Landroid/graphics/drawable/GradientDrawable;

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_7
    move-object v2, v1

    .line 125
    :goto_6
    if-eqz v2, :cond_8

    .line 126
    .line 127
    invoke-static {v2, v3}, LBa/j0;->h(Landroid/graphics/drawable/GradientDrawable;I)V

    .line 128
    .line 129
    .line 130
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 131
    .line 132
    move-object v1, v2

    .line 133
    :cond_8
    invoke-virtual {p0, v5, v1}, Landroid/graphics/drawable/LayerDrawable;->setDrawableByLayerId(ILandroid/graphics/drawable/Drawable;)Z

    .line 134
    .line 135
    .line 136
    new-instance p0, Landroid/graphics/ColorMatrix;

    .line 137
    .line 138
    invoke-direct {p0}, Landroid/graphics/ColorMatrix;-><init>()V

    .line 139
    .line 140
    .line 141
    const v1, 0x400ccccd    # 2.2f

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0, v1}, Landroid/graphics/ColorMatrix;->setSaturation(F)V

    .line 145
    .line 146
    .line 147
    if-eqz v0, :cond_9

    .line 148
    .line 149
    new-instance v1, Landroid/graphics/ColorMatrixColorFilter;

    .line 150
    .line 151
    invoke-direct {v1, p0}, Landroid/graphics/ColorMatrixColorFilter;-><init>(Landroid/graphics/ColorMatrix;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/GradientDrawable;->setColorFilter(Landroid/graphics/ColorFilter;)V

    .line 155
    .line 156
    .line 157
    :cond_9
    :goto_7
    if-eqz v0, :cond_a

    .line 158
    .line 159
    iget-object p0, p1, LBa/l0;->b:Loi/a;

    .line 160
    .line 161
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    check-cast p0, Ljava/lang/Number;

    .line 166
    .line 167
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 168
    .line 169
    .line 170
    move-result p0

    .line 171
    invoke-virtual {v0, p0}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 172
    .line 173
    .line 174
    :cond_a
    if-eqz v0, :cond_b

    .line 175
    .line 176
    invoke-static {v0, v3}, LBa/j0;->h(Landroid/graphics/drawable/GradientDrawable;I)V

    .line 177
    .line 178
    .line 179
    :cond_b
    return-void
.end method

.method public static d(LO0/i;LBa/l0;)LO0/i;
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    sget-object v0, LBa/l0;->c:LBa/l0;

    .line 9
    .line 10
    invoke-virtual {p1, v0}, LBa/l0;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    new-instance v0, LBa/c0;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-direct {v0, p1, v1}, LBa/c0;-><init>(Ljava/lang/Object;I)V

    .line 20
    .line 21
    .line 22
    invoke-static {p0, v0}, LS0/l;->a(LO0/i;Loi/l;)LO0/i;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    :cond_0
    return-object p0
.end method

.method public static h(Landroid/graphics/drawable/GradientDrawable;I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/GradientDrawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/graphics/drawable/GradientDrawable;->getColor()Landroid/content/res/ColorStateList;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Landroid/content/res/ColorStateList;->withAlpha(I)Landroid/content/res/ColorStateList;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    invoke-virtual {p0, p1}, Landroid/graphics/drawable/GradientDrawable;->setColor(Landroid/content/res/ColorStateList;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a(Lz0/n;I)V
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    const v1, -0xdd4482e

    .line 3
    .line 4
    .line 5
    invoke-interface {p1, v1}, Lz0/n;->i(I)Lz0/q;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    and-int/lit8 p1, p2, 0x1

    .line 10
    .line 11
    if-nez p1, :cond_1

    .line 12
    .line 13
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 21
    .line 22
    .line 23
    goto/16 :goto_4

    .line 24
    .line 25
    :cond_1
    :goto_0
    const p1, -0x14ee182a

    .line 26
    .line 27
    .line 28
    invoke-virtual {v5, p1}, Lz0/q;->P(I)V

    .line 29
    .line 30
    .line 31
    sget-object p1, Lf/g;->a:Lz0/J;

    .line 32
    .line 33
    invoke-virtual {v5, p1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Landroid/app/Activity;

    .line 38
    .line 39
    instance-of v1, p1, Le/i;

    .line 40
    .line 41
    const/4 v8, 0x0

    .line 42
    if-eqz v1, :cond_9

    .line 43
    .line 44
    check-cast p1, Landroidx/lifecycle/g0;

    .line 45
    .line 46
    instance-of v1, p1, Landroidx/lifecycle/q;

    .line 47
    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    move-object v1, p1

    .line 51
    check-cast v1, Landroidx/lifecycle/q;

    .line 52
    .line 53
    invoke-interface {v1}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    sget-object v1, Ls3/a$a;->b:Ls3/a$a;

    .line 59
    .line 60
    :goto_1
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 61
    .line 62
    const-class v3, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 63
    .line 64
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-static {v2, p1, v1, v5}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    .line 73
    .line 74
    .line 75
    check-cast p1, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/common/MainActivityViewModel;->isBottomGradientVisible()Landroidx/lifecycle/MutableLiveData;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-static {v1, v5}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Ljava/lang/Boolean;

    .line 90
    .line 91
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 92
    .line 93
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    const/high16 v9, 0x3f800000    # 1.0f

    .line 98
    .line 99
    const/4 v10, 0x0

    .line 100
    if-eqz v1, :cond_3

    .line 101
    .line 102
    move v2, v9

    .line 103
    goto :goto_2

    .line 104
    :cond_3
    move v2, v10

    .line 105
    :goto_2
    const/high16 v1, 0x43480000    # 200.0f

    .line 106
    .line 107
    const/4 v3, 0x5

    .line 108
    invoke-static {v10, v1, v8, v3}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    sget-object v1, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 113
    .line 114
    invoke-virtual {v1}, Landroid/util/Property;->getName()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    const-string v1, "getName(...)"

    .line 119
    .line 120
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    const/16 v6, 0x30

    .line 124
    .line 125
    const/16 v7, 0x14

    .line 126
    .line 127
    invoke-static/range {v2 .. v7}, LI/g;->b(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-virtual {p1}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavTabsHeight()Landroidx/lifecycle/MutableLiveData;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    const/16 v4, 0x30

    .line 140
    .line 141
    invoke-static {v2, v3, v5, v4}, Lcom/apple/android/music/library3/librarypin/j;->f(Landroidx/lifecycle/H;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    sget-object v3, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 146
    .line 147
    invoke-static {v5}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    iget-object v3, v3, LS/w1;->e:LS/b;

    .line 152
    .line 153
    invoke-static {v3, v5}, LS/x1;->b(LS/t1;Lz0/n;)LS/m0;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    invoke-virtual {v3}, LS/m0;->a()F

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v6

    .line 165
    check-cast v6, Ljava/lang/Integer;

    .line 166
    .line 167
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 168
    .line 169
    .line 170
    move-result v6

    .line 171
    if-lez v6, :cond_4

    .line 172
    .line 173
    const v6, 0x6426e910

    .line 174
    .line 175
    .line 176
    invoke-virtual {v5, v6}, Lz0/q;->P(I)V

    .line 177
    .line 178
    .line 179
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    check-cast v2, Ljava/lang/Integer;

    .line 184
    .line 185
    const-string v6, "BottomGradient$lambda$18(...)"

    .line 186
    .line 187
    invoke-static {v2, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 191
    .line 192
    .line 193
    move-result v2

    .line 194
    invoke-static {v5, v2}, Lcom/apple/android/music/utils/ExtensionsKt;->v(Lz0/n;I)F

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    .line 199
    .line 200
    .line 201
    goto :goto_3

    .line 202
    :cond_4
    const v2, 0x6427bf09

    .line 203
    .line 204
    .line 205
    invoke-virtual {v5, v2}, Lz0/q;->P(I)V

    .line 206
    .line 207
    .line 208
    const v2, 0x7f0705e0

    .line 209
    .line 210
    .line 211
    invoke-static {v5, v2}, LE1/M;->f(Lz0/n;I)F

    .line 212
    .line 213
    .line 214
    move-result v2

    .line 215
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    .line 216
    .line 217
    .line 218
    :goto_3
    int-to-float v6, v0

    .line 219
    invoke-static {v3, v6}, LO1/f;->a(FF)I

    .line 220
    .line 221
    .line 222
    move-result v7

    .line 223
    if-lez v7, :cond_5

    .line 224
    .line 225
    add-float v6, v3, v2

    .line 226
    .line 227
    :cond_5
    invoke-virtual {p1}, Lcom/apple/android/music/common/MainActivityViewModel;->getMusicContentContainerGradientsBaseColor()Landroidx/lifecycle/MutableLiveData;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    const v3, 0x7f060031

    .line 232
    .line 233
    .line 234
    invoke-static {v5, v3}, Lu1/a;->a(Lz0/n;I)J

    .line 235
    .line 236
    .line 237
    move-result-wide v11

    .line 238
    invoke-static {v11, v12}, LF3/m;->L(J)I

    .line 239
    .line 240
    .line 241
    move-result v3

    .line 242
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    invoke-static {v2, v3, v5, v0}, Lcom/apple/android/music/library3/librarypin/j;->f(Landroidx/lifecycle/H;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    invoke-virtual {p1}, Lcom/apple/android/music/common/MainActivityViewModel;->getMusicContentContainerBottomGradientOverlayColor()Landroidx/lifecycle/MutableLiveData;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 255
    .line 256
    .line 257
    move-result-object v3

    .line 258
    invoke-static {p1, v3, v5, v4}, Lcom/apple/android/music/library3/librarypin/j;->f(Landroidx/lifecycle/H;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 259
    .line 260
    .line 261
    move-result-object p1

    .line 262
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    check-cast v2, Ljava/lang/Integer;

    .line 267
    .line 268
    const-string v3, "BottomGradient$lambda$19(...)"

    .line 269
    .line 270
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 274
    .line 275
    .line 276
    move-result v2

    .line 277
    invoke-static {v2}, LF3/m;->c(I)J

    .line 278
    .line 279
    .line 280
    move-result-wide v2

    .line 281
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object p1

    .line 285
    check-cast p1, Ljava/lang/Integer;

    .line 286
    .line 287
    const-string v4, "BottomGradient$lambda$20(...)"

    .line 288
    .line 289
    invoke-static {p1, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 293
    .line 294
    .line 295
    move-result p1

    .line 296
    invoke-static {p1}, LF3/m;->c(I)J

    .line 297
    .line 298
    .line 299
    move-result-wide v11

    .line 300
    invoke-static {v11, v12, v2, v3}, LF3/m;->A(JJ)J

    .line 301
    .line 302
    .line 303
    move-result-wide v2

    .line 304
    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    sget-wide v11, LV0/y;->h:J

    .line 309
    .line 310
    new-instance v4, LV0/y;

    .line 311
    .line 312
    invoke-direct {v4, v11, v12}, LV0/y;-><init>(J)V

    .line 313
    .line 314
    .line 315
    new-instance v7, Lkotlin/Pair;

    .line 316
    .line 317
    invoke-direct {v7, p1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 318
    .line 319
    .line 320
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 321
    .line 322
    .line 323
    move-result-object p1

    .line 324
    new-instance v4, LV0/y;

    .line 325
    .line 326
    invoke-direct {v4, v2, v3}, LV0/y;-><init>(J)V

    .line 327
    .line 328
    .line 329
    new-instance v2, Lkotlin/Pair;

    .line 330
    .line 331
    invoke-direct {v2, p1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 332
    .line 333
    .line 334
    filled-new-array {v7, v2}, [Lkotlin/Pair;

    .line 335
    .line 336
    .line 337
    move-result-object p1

    .line 338
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 339
    .line 340
    invoke-static {v2, v9}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 341
    .line 342
    .line 343
    move-result-object v2

    .line 344
    invoke-static {v2, v6}, LS/f1;->i(LO0/i;F)LO0/i;

    .line 345
    .line 346
    .line 347
    move-result-object v2

    .line 348
    const v3, -0x260e8741

    .line 349
    .line 350
    .line 351
    invoke-virtual {v5, v3}, Lz0/q;->P(I)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v5, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 355
    .line 356
    .line 357
    move-result v3

    .line 358
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v4

    .line 362
    if-nez v3, :cond_6

    .line 363
    .line 364
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 365
    .line 366
    if-ne v4, v3, :cond_7

    .line 367
    .line 368
    :cond_6
    new-instance v4, LBa/a0;

    .line 369
    .line 370
    invoke-direct {v4, v1, v0}, LBa/a0;-><init>(Ljava/lang/Object;I)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v5, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 374
    .line 375
    .line 376
    :cond_7
    check-cast v4, Loi/l;

    .line 377
    .line 378
    invoke-virtual {v5, v0}, Lz0/q;->Y(Z)V

    .line 379
    .line 380
    .line 381
    invoke-static {v2, v4}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 382
    .line 383
    .line 384
    move-result-object v1

    .line 385
    const/4 v2, 0x2

    .line 386
    invoke-static {p1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object p1

    .line 390
    check-cast p1, [Lkotlin/Pair;

    .line 391
    .line 392
    const/16 v2, 0xe

    .line 393
    .line 394
    invoke-static {p1, v10, v10, v2}, LV0/v$a;->h([Lkotlin/Pair;FFI)LV0/S;

    .line 395
    .line 396
    .line 397
    move-result-object p1

    .line 398
    const/4 v2, 0x6

    .line 399
    invoke-static {v1, p1, v8, v2}, LK/w;->a(LO0/i;LV0/S;La0/g;I)LO0/i;

    .line 400
    .line 401
    .line 402
    move-result-object p1

    .line 403
    invoke-static {p1, v5, v0}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 404
    .line 405
    .line 406
    :goto_4
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 407
    .line 408
    .line 409
    move-result-object p1

    .line 410
    if-eqz p1, :cond_8

    .line 411
    .line 412
    new-instance v0, LBa/b0;

    .line 413
    .line 414
    invoke-direct {v0, p0, p2}, LBa/b0;-><init>(LBa/j0;I)V

    .line 415
    .line 416
    .line 417
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 418
    .line 419
    :cond_8
    return-void

    .line 420
    :cond_9
    new-instance p0, Landroid/content/ActivityNotFoundException;

    .line 421
    .line 422
    if-eqz p1, :cond_a

    .line 423
    .line 424
    invoke-static {p1}, LC3/b;->f(Ljava/lang/Object;)Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v8

    .line 428
    :cond_a
    const-string p1, "Activity ("

    .line 429
    .line 430
    const-string p2, ") is not a ViewModelStoreOwner"

    .line 431
    .line 432
    invoke-static {p1, v8, p2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object p1

    .line 436
    invoke-direct {p0, p1}, Landroid/content/ActivityNotFoundException;-><init>(Ljava/lang/String;)V

    .line 437
    .line 438
    .line 439
    throw p0
.end method

.method public final b(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, 0x49012404    # 528960.25f

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v4

    .line 8
    and-int/lit8 p1, p2, 0x1

    .line 9
    .line 10
    if-nez p1, :cond_1

    .line 11
    .line 12
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 20
    .line 21
    .line 22
    goto/16 :goto_3

    .line 23
    .line 24
    :cond_1
    :goto_0
    const p1, -0x14ee182a

    .line 25
    .line 26
    .line 27
    invoke-virtual {v4, p1}, Lz0/q;->P(I)V

    .line 28
    .line 29
    .line 30
    sget-object p1, Lf/g;->a:Lz0/J;

    .line 31
    .line 32
    invoke-virtual {v4, p1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Landroid/app/Activity;

    .line 37
    .line 38
    instance-of v0, p1, Le/i;

    .line 39
    .line 40
    const/4 v7, 0x0

    .line 41
    if-eqz v0, :cond_7

    .line 42
    .line 43
    check-cast p1, Landroidx/lifecycle/g0;

    .line 44
    .line 45
    instance-of v0, p1, Landroidx/lifecycle/q;

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    move-object v0, p1

    .line 50
    check-cast v0, Landroidx/lifecycle/q;

    .line 51
    .line 52
    invoke-interface {v0}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    goto :goto_1

    .line 57
    :cond_2
    sget-object v0, Ls3/a$a;->b:Ls3/a$a;

    .line 58
    .line 59
    :goto_1
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 60
    .line 61
    const-class v2, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 62
    .line 63
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-static {v1, p1, v0, v4}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const/4 v0, 0x0

    .line 72
    invoke-virtual {v4, v0}, Lz0/q;->Y(Z)V

    .line 73
    .line 74
    .line 75
    check-cast p1, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/common/MainActivityViewModel;->isTopGradientVisible()Landroidx/lifecycle/MutableLiveData;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-static {v1, v4}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Ljava/lang/Boolean;

    .line 90
    .line 91
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 92
    .line 93
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    const/high16 v8, 0x3f800000    # 1.0f

    .line 98
    .line 99
    const/4 v9, 0x0

    .line 100
    if-eqz v1, :cond_3

    .line 101
    .line 102
    move v1, v8

    .line 103
    goto :goto_2

    .line 104
    :cond_3
    move v1, v9

    .line 105
    :goto_2
    const/high16 v2, 0x43480000    # 200.0f

    .line 106
    .line 107
    const/4 v3, 0x5

    .line 108
    invoke-static {v9, v2, v7, v3}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    sget-object v3, Landroid/view/View;->ALPHA:Landroid/util/Property;

    .line 113
    .line 114
    invoke-virtual {v3}, Landroid/util/Property;->getName()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    const-string v5, "getName(...)"

    .line 119
    .line 120
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    const/16 v5, 0x30

    .line 124
    .line 125
    const/16 v6, 0x14

    .line 126
    .line 127
    invoke-static/range {v1 .. v6}, LI/g;->b(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    invoke-virtual {p1}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-static {v2, v3, v4, v5}, Lcom/apple/android/music/library3/librarypin/j;->f(Landroidx/lifecycle/H;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    check-cast v2, Ljava/lang/Integer;

    .line 148
    .line 149
    const-string v3, "TopGradient$lambda$10(...)"

    .line 150
    .line 151
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    invoke-static {v4, v2}, Lcom/apple/android/music/utils/ExtensionsKt;->v(Lz0/n;I)F

    .line 159
    .line 160
    .line 161
    move-result v2

    .line 162
    const/4 v3, 0x2

    .line 163
    int-to-float v6, v3

    .line 164
    mul-float/2addr v2, v6

    .line 165
    invoke-virtual {p1}, Lcom/apple/android/music/common/MainActivityViewModel;->getMusicContentContainerGradientsBaseColor()Landroidx/lifecycle/MutableLiveData;

    .line 166
    .line 167
    .line 168
    move-result-object v6

    .line 169
    const v10, 0x7f060031

    .line 170
    .line 171
    .line 172
    invoke-static {v4, v10}, Lu1/a;->a(Lz0/n;I)J

    .line 173
    .line 174
    .line 175
    move-result-wide v10

    .line 176
    invoke-static {v10, v11}, LF3/m;->L(J)I

    .line 177
    .line 178
    .line 179
    move-result v10

    .line 180
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 181
    .line 182
    .line 183
    move-result-object v10

    .line 184
    invoke-static {v6, v10, v4, v0}, Lcom/apple/android/music/library3/librarypin/j;->f(Landroidx/lifecycle/H;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 185
    .line 186
    .line 187
    move-result-object v6

    .line 188
    invoke-virtual {p1}, Lcom/apple/android/music/common/MainActivityViewModel;->getMusicContentContainerTopGradientOverlayColor()Landroidx/lifecycle/MutableLiveData;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 193
    .line 194
    .line 195
    move-result-object v10

    .line 196
    invoke-static {p1, v10, v4, v5}, Lcom/apple/android/music/library3/librarypin/j;->f(Landroidx/lifecycle/H;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v5

    .line 204
    check-cast v5, Ljava/lang/Integer;

    .line 205
    .line 206
    const-string v6, "TopGradient$lambda$11(...)"

    .line 207
    .line 208
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 212
    .line 213
    .line 214
    move-result v5

    .line 215
    invoke-static {v5}, LF3/m;->c(I)J

    .line 216
    .line 217
    .line 218
    move-result-wide v5

    .line 219
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    check-cast p1, Ljava/lang/Integer;

    .line 224
    .line 225
    const-string v10, "TopGradient$lambda$12(...)"

    .line 226
    .line 227
    invoke-static {p1, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 231
    .line 232
    .line 233
    move-result p1

    .line 234
    invoke-static {p1}, LF3/m;->c(I)J

    .line 235
    .line 236
    .line 237
    move-result-wide v10

    .line 238
    invoke-static {v10, v11, v5, v6}, LF3/m;->A(JJ)J

    .line 239
    .line 240
    .line 241
    move-result-wide v5

    .line 242
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    new-instance v10, LV0/y;

    .line 247
    .line 248
    invoke-direct {v10, v5, v6}, LV0/y;-><init>(J)V

    .line 249
    .line 250
    .line 251
    new-instance v5, Lkotlin/Pair;

    .line 252
    .line 253
    invoke-direct {v5, p1, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 254
    .line 255
    .line 256
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 257
    .line 258
    .line 259
    move-result-object p1

    .line 260
    sget-wide v10, LV0/y;->h:J

    .line 261
    .line 262
    new-instance v6, LV0/y;

    .line 263
    .line 264
    invoke-direct {v6, v10, v11}, LV0/y;-><init>(J)V

    .line 265
    .line 266
    .line 267
    new-instance v10, Lkotlin/Pair;

    .line 268
    .line 269
    invoke-direct {v10, p1, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    filled-new-array {v5, v10}, [Lkotlin/Pair;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 277
    .line 278
    invoke-static {v5, v8}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 279
    .line 280
    .line 281
    move-result-object v5

    .line 282
    invoke-static {v5, v2}, LS/f1;->i(LO0/i;F)LO0/i;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    const v5, -0x27df7ba5

    .line 287
    .line 288
    .line 289
    invoke-virtual {v4, v5}, Lz0/q;->P(I)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v4, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v5

    .line 296
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v6

    .line 300
    if-nez v5, :cond_4

    .line 301
    .line 302
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 303
    .line 304
    if-ne v6, v5, :cond_5

    .line 305
    .line 306
    :cond_4
    new-instance v6, LBa/W;

    .line 307
    .line 308
    const/4 v5, 0x0

    .line 309
    invoke-direct {v6, v1, v5}, LBa/W;-><init>(Ljava/lang/Object;I)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v4, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 313
    .line 314
    .line 315
    :cond_5
    check-cast v6, Loi/l;

    .line 316
    .line 317
    invoke-virtual {v4, v0}, Lz0/q;->Y(Z)V

    .line 318
    .line 319
    .line 320
    invoke-static {v2, v6}, LV0/L;->a(LO0/i;Loi/l;)LO0/i;

    .line 321
    .line 322
    .line 323
    move-result-object v1

    .line 324
    invoke-static {p1, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move-result-object p1

    .line 328
    check-cast p1, [Lkotlin/Pair;

    .line 329
    .line 330
    const/16 v2, 0xe

    .line 331
    .line 332
    invoke-static {p1, v9, v9, v2}, LV0/v$a;->h([Lkotlin/Pair;FFI)LV0/S;

    .line 333
    .line 334
    .line 335
    move-result-object p1

    .line 336
    const/4 v2, 0x6

    .line 337
    invoke-static {v1, p1, v7, v2}, LK/w;->a(LO0/i;LV0/S;La0/g;I)LO0/i;

    .line 338
    .line 339
    .line 340
    move-result-object p1

    .line 341
    invoke-static {p1, v4, v0}, LS/l;->a(LO0/i;Lz0/n;I)V

    .line 342
    .line 343
    .line 344
    :goto_3
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 345
    .line 346
    .line 347
    move-result-object p1

    .line 348
    if-eqz p1, :cond_6

    .line 349
    .line 350
    new-instance v0, LBa/Z;

    .line 351
    .line 352
    const/4 v1, 0x0

    .line 353
    invoke-direct {v0, p2, v1, p0}, LBa/Z;-><init>(IILjava/lang/Object;)V

    .line 354
    .line 355
    .line 356
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 357
    .line 358
    :cond_6
    return-void

    .line 359
    :cond_7
    new-instance p0, Landroid/content/ActivityNotFoundException;

    .line 360
    .line 361
    if-eqz p1, :cond_8

    .line 362
    .line 363
    invoke-static {p1}, LC3/b;->f(Ljava/lang/Object;)Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v7

    .line 367
    :cond_8
    const-string p1, "Activity ("

    .line 368
    .line 369
    const-string p2, ") is not a ViewModelStoreOwner"

    .line 370
    .line 371
    invoke-static {p1, v7, p2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object p1

    .line 375
    invoke-direct {p0, p1}, Landroid/content/ActivityNotFoundException;-><init>(Ljava/lang/String;)V

    .line 376
    .line 377
    .line 378
    throw p0
.end method

.method public final e(LU/L;IZLoi/l;Lz0/n;I)V
    .locals 17
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ComposableNaming"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LU/L;",
            "IZ",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v6, p4

    .line 4
    .line 5
    move/from16 v7, p6

    .line 6
    .line 7
    const-string v0, "lazyListState"

    .line 8
    .line 9
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "action"

    .line 13
    .line 14
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v0, -0x3756992

    .line 18
    .line 19
    .line 20
    move-object/from16 v1, p5

    .line 21
    .line 22
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v8

    .line 26
    and-int/lit8 v0, v7, 0x6

    .line 27
    .line 28
    const/4 v1, 0x4

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {v8, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    move v0, v1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v0, 0x2

    .line 40
    :goto_0
    or-int/2addr v0, v7

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move v0, v7

    .line 43
    :goto_1
    and-int/lit8 v3, v7, 0x30

    .line 44
    .line 45
    const/16 v4, 0x20

    .line 46
    .line 47
    if-nez v3, :cond_3

    .line 48
    .line 49
    move/from16 v3, p2

    .line 50
    .line 51
    invoke-virtual {v8, v3}, Lz0/q;->e(I)Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-eqz v5, :cond_2

    .line 56
    .line 57
    move v5, v4

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const/16 v5, 0x10

    .line 60
    .line 61
    :goto_2
    or-int/2addr v0, v5

    .line 62
    goto :goto_3

    .line 63
    :cond_3
    move/from16 v3, p2

    .line 64
    .line 65
    :goto_3
    and-int/lit16 v5, v7, 0x180

    .line 66
    .line 67
    const/16 v9, 0x100

    .line 68
    .line 69
    if-nez v5, :cond_5

    .line 70
    .line 71
    move/from16 v5, p3

    .line 72
    .line 73
    invoke-virtual {v8, v5}, Lz0/q;->c(Z)Z

    .line 74
    .line 75
    .line 76
    move-result v10

    .line 77
    if-eqz v10, :cond_4

    .line 78
    .line 79
    move v10, v9

    .line 80
    goto :goto_4

    .line 81
    :cond_4
    const/16 v10, 0x80

    .line 82
    .line 83
    :goto_4
    or-int/2addr v0, v10

    .line 84
    goto :goto_5

    .line 85
    :cond_5
    move/from16 v5, p3

    .line 86
    .line 87
    :goto_5
    and-int/lit16 v10, v7, 0xc00

    .line 88
    .line 89
    if-nez v10, :cond_7

    .line 90
    .line 91
    invoke-virtual {v8, v6}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v10

    .line 95
    if-eqz v10, :cond_6

    .line 96
    .line 97
    const/16 v10, 0x800

    .line 98
    .line 99
    goto :goto_6

    .line 100
    :cond_6
    const/16 v10, 0x400

    .line 101
    .line 102
    :goto_6
    or-int/2addr v0, v10

    .line 103
    :cond_7
    and-int/lit16 v10, v0, 0x493

    .line 104
    .line 105
    const/16 v11, 0x492

    .line 106
    .line 107
    if-ne v10, v11, :cond_9

    .line 108
    .line 109
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 110
    .line 111
    .line 112
    move-result v10

    .line 113
    if-nez v10, :cond_8

    .line 114
    .line 115
    goto :goto_7

    .line 116
    :cond_8
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 117
    .line 118
    .line 119
    goto/16 :goto_d

    .line 120
    .line 121
    :cond_9
    :goto_7
    const v10, 0x79481c57

    .line 122
    .line 123
    .line 124
    invoke-virtual {v8, v10}, Lz0/q;->P(I)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v10

    .line 131
    sget-object v11, Lz0/n$a;->a:Lz0/n$a$a;

    .line 132
    .line 133
    if-ne v10, v11, :cond_a

    .line 134
    .line 135
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 136
    .line 137
    invoke-static {v10}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 138
    .line 139
    .line 140
    move-result-object v10

    .line 141
    invoke-virtual {v8, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    :cond_a
    check-cast v10, LQj/j0;

    .line 145
    .line 146
    const/4 v12, 0x0

    .line 147
    invoke-virtual {v8, v12}, Lz0/q;->Y(Z)V

    .line 148
    .line 149
    .line 150
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 151
    .line 152
    .line 153
    move-result-object v13

    .line 154
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 155
    .line 156
    .line 157
    move-result-object v14

    .line 158
    const v15, 0x79482f0b

    .line 159
    .line 160
    .line 161
    invoke-virtual {v8, v15}, Lz0/q;->P(I)V

    .line 162
    .line 163
    .line 164
    and-int/lit16 v15, v0, 0x380

    .line 165
    .line 166
    const/16 v16, 0x1

    .line 167
    .line 168
    if-ne v15, v9, :cond_b

    .line 169
    .line 170
    move/from16 v9, v16

    .line 171
    .line 172
    goto :goto_8

    .line 173
    :cond_b
    move v9, v12

    .line 174
    :goto_8
    and-int/lit8 v15, v0, 0xe

    .line 175
    .line 176
    if-ne v15, v1, :cond_c

    .line 177
    .line 178
    move/from16 v1, v16

    .line 179
    .line 180
    goto :goto_9

    .line 181
    :cond_c
    move v1, v12

    .line 182
    :goto_9
    or-int/2addr v1, v9

    .line 183
    invoke-virtual {v8, v10}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    move-result v9

    .line 187
    or-int/2addr v1, v9

    .line 188
    and-int/lit8 v0, v0, 0x70

    .line 189
    .line 190
    if-ne v0, v4, :cond_d

    .line 191
    .line 192
    goto :goto_a

    .line 193
    :cond_d
    move/from16 v16, v12

    .line 194
    .line 195
    :goto_a
    or-int v0, v1, v16

    .line 196
    .line 197
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v1

    .line 201
    if-nez v0, :cond_f

    .line 202
    .line 203
    if-ne v1, v11, :cond_e

    .line 204
    .line 205
    goto :goto_b

    .line 206
    :cond_e
    move-object v3, v10

    .line 207
    goto :goto_c

    .line 208
    :cond_f
    :goto_b
    new-instance v0, LBa/j0$a;

    .line 209
    .line 210
    const/4 v5, 0x0

    .line 211
    move/from16 v1, p3

    .line 212
    .line 213
    move v4, v3

    .line 214
    move-object v3, v10

    .line 215
    invoke-direct/range {v0 .. v5}, LBa/j0$a;-><init>(ZLU/L;LQj/j0;ILkotlin/coroutines/Continuation;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v8, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    move-object v1, v0

    .line 222
    :goto_c
    check-cast v1, Loi/p;

    .line 223
    .line 224
    invoke-virtual {v8, v12}, Lz0/q;->Y(Z)V

    .line 225
    .line 226
    .line 227
    invoke-static {v2, v13, v14, v1, v8}, Lz0/V;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 228
    .line 229
    .line 230
    invoke-static {v3, v8}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-static {v6, v8}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v3

    .line 242
    check-cast v3, Ljava/lang/Boolean;

    .line 243
    .line 244
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 245
    .line 246
    .line 247
    const v4, 0x7948820e

    .line 248
    .line 249
    .line 250
    invoke-virtual {v8, v4}, Lz0/q;->P(I)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v8, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v4

    .line 257
    invoke-virtual {v8, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v5

    .line 261
    or-int/2addr v4, v5

    .line 262
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v5

    .line 266
    if-nez v4, :cond_10

    .line 267
    .line 268
    if-ne v5, v11, :cond_11

    .line 269
    .line 270
    :cond_10
    new-instance v5, LBa/d0;

    .line 271
    .line 272
    const/4 v4, 0x0

    .line 273
    invoke-direct {v5, v1, v4, v0}, LBa/d0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {v8, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 277
    .line 278
    .line 279
    :cond_11
    check-cast v5, Loi/l;

    .line 280
    .line 281
    invoke-virtual {v8, v12}, Lz0/q;->Y(Z)V

    .line 282
    .line 283
    .line 284
    invoke-static {v3, v5, v8}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 285
    .line 286
    .line 287
    :goto_d
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 288
    .line 289
    .line 290
    move-result-object v8

    .line 291
    if-eqz v8, :cond_12

    .line 292
    .line 293
    new-instance v0, LBa/e0;

    .line 294
    .line 295
    move-object/from16 v1, p0

    .line 296
    .line 297
    move/from16 v3, p2

    .line 298
    .line 299
    move/from16 v4, p3

    .line 300
    .line 301
    move-object v5, v6

    .line 302
    move v6, v7

    .line 303
    invoke-direct/range {v0 .. v6}, LBa/e0;-><init>(LBa/j0;LU/L;IZLoi/l;I)V

    .line 304
    .line 305
    .line 306
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 307
    .line 308
    :cond_12
    return-void
.end method

.method public final f(IILU/L;Lz0/n;)V
    .locals 8
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ComposableNaming"
        }
    .end annotation

    .line 1
    const v0, -0x36b224b4    # -843188.75f

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v6

    .line 8
    invoke-virtual {v6, p3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p4

    .line 12
    if-eqz p4, :cond_0

    .line 13
    .line 14
    const/4 p4, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p4, 0x2

    .line 17
    :goto_0
    or-int/2addr p4, p2

    .line 18
    invoke-virtual {v6, p1}, Lz0/q;->e(I)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/16 v0, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v0, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr p4, v0

    .line 30
    and-int/lit16 v0, p4, 0x93

    .line 31
    .line 32
    const/16 v1, 0x92

    .line 33
    .line 34
    if-ne v0, v1, :cond_3

    .line 35
    .line 36
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_2

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 44
    .line 45
    .line 46
    move-object v1, p0

    .line 47
    move v3, p1

    .line 48
    move-object v2, p3

    .line 49
    goto :goto_4

    .line 50
    :cond_3
    :goto_2
    invoke-static {v6}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-eqz v0, :cond_8

    .line 55
    .line 56
    instance-of v1, v0, Landroidx/lifecycle/q;

    .line 57
    .line 58
    if-eqz v1, :cond_4

    .line 59
    .line 60
    move-object v1, v0

    .line 61
    check-cast v1, Landroidx/lifecycle/q;

    .line 62
    .line 63
    invoke-interface {v1}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    goto :goto_3

    .line 68
    :cond_4
    sget-object v1, Ls3/a$a;->b:Ls3/a$a;

    .line 69
    .line 70
    :goto_3
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 71
    .line 72
    const-class v3, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 73
    .line 74
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-static {v2, v0, v1, v6}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    check-cast v0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 83
    .line 84
    const v1, 0x2518fd07

    .line 85
    .line 86
    .line 87
    invoke-virtual {v6, v1}, Lz0/q;->P(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v6, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    if-nez v1, :cond_5

    .line 99
    .line 100
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 101
    .line 102
    if-ne v2, v1, :cond_6

    .line 103
    .line 104
    :cond_5
    new-instance v2, LBa/X;

    .line 105
    .line 106
    const/4 v1, 0x0

    .line 107
    invoke-direct {v2, v0, v1}, LBa/X;-><init>(Ljava/lang/Object;I)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v6, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    :cond_6
    move-object v5, v2

    .line 114
    check-cast v5, Loi/l;

    .line 115
    .line 116
    const/4 v0, 0x0

    .line 117
    invoke-virtual {v6, v0}, Lz0/q;->Y(Z)V

    .line 118
    .line 119
    .line 120
    and-int/lit8 v0, p4, 0xe

    .line 121
    .line 122
    or-int/lit16 v0, v0, 0x180

    .line 123
    .line 124
    and-int/lit8 p4, p4, 0x70

    .line 125
    .line 126
    or-int/2addr p4, v0

    .line 127
    or-int/lit16 v7, p4, 0x6000

    .line 128
    .line 129
    const/4 v4, 0x0

    .line 130
    move-object v1, p0

    .line 131
    move v3, p1

    .line 132
    move-object v2, p3

    .line 133
    invoke-virtual/range {v1 .. v7}, LBa/j0;->e(LU/L;IZLoi/l;Lz0/n;I)V

    .line 134
    .line 135
    .line 136
    :goto_4
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    if-eqz p0, :cond_7

    .line 141
    .line 142
    new-instance p1, LBa/Y;

    .line 143
    .line 144
    invoke-direct {p1, v1, v2, v3, p2}, LBa/Y;-><init>(LBa/j0;LU/L;II)V

    .line 145
    .line 146
    .line 147
    iput-object p1, p0, Lz0/S0;->d:Loi/p;

    .line 148
    .line 149
    :cond_7
    return-void

    .line 150
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 151
    .line 152
    const-string p1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 153
    .line 154
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    throw p0
.end method

.method public final g(LU/L;Lz0/n;I)V
    .locals 8
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ComposableNaming"
        }
    .end annotation

    .line 1
    const-string v0, "lazyListState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x143160a6

    .line 7
    .line 8
    .line 9
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    and-int/lit8 p2, p3, 0x6

    .line 14
    .line 15
    if-nez p2, :cond_1

    .line 16
    .line 17
    invoke-virtual {v6, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    const/4 p2, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p2, 0x2

    .line 26
    :goto_0
    or-int/2addr p2, p3

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move p2, p3

    .line 29
    :goto_1
    and-int/lit8 v0, p3, 0x30

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    if-nez v0, :cond_3

    .line 33
    .line 34
    invoke-virtual {v6, v3}, Lz0/q;->e(I)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    const/16 v0, 0x20

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    const/16 v0, 0x10

    .line 44
    .line 45
    :goto_2
    or-int/2addr p2, v0

    .line 46
    :cond_3
    and-int/lit16 v0, p3, 0x180

    .line 47
    .line 48
    if-nez v0, :cond_5

    .line 49
    .line 50
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_4

    .line 55
    .line 56
    const/16 v0, 0x100

    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_4
    const/16 v0, 0x80

    .line 60
    .line 61
    :goto_3
    or-int/2addr p2, v0

    .line 62
    :cond_5
    and-int/lit16 v0, p2, 0x93

    .line 63
    .line 64
    const/16 v1, 0x92

    .line 65
    .line 66
    if-ne v0, v1, :cond_7

    .line 67
    .line 68
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-nez v0, :cond_6

    .line 73
    .line 74
    goto :goto_4

    .line 75
    :cond_6
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 76
    .line 77
    .line 78
    move-object v1, p0

    .line 79
    move-object v2, p1

    .line 80
    goto :goto_6

    .line 81
    :cond_7
    :goto_4
    invoke-static {v6}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    if-eqz v0, :cond_c

    .line 86
    .line 87
    instance-of v1, v0, Landroidx/lifecycle/q;

    .line 88
    .line 89
    if-eqz v1, :cond_8

    .line 90
    .line 91
    move-object v1, v0

    .line 92
    check-cast v1, Landroidx/lifecycle/q;

    .line 93
    .line 94
    invoke-interface {v1}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    goto :goto_5

    .line 99
    :cond_8
    sget-object v1, Ls3/a$a;->b:Ls3/a$a;

    .line 100
    .line 101
    :goto_5
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 102
    .line 103
    const-class v4, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 104
    .line 105
    invoke-virtual {v2, v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-static {v2, v0, v1, v6}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 114
    .line 115
    const v1, -0x545841c0

    .line 116
    .line 117
    .line 118
    invoke-virtual {v6, v1}, Lz0/q;->P(I)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v6, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    if-nez v1, :cond_9

    .line 130
    .line 131
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 132
    .line 133
    if-ne v2, v1, :cond_a

    .line 134
    .line 135
    :cond_9
    new-instance v2, LBa/f0;

    .line 136
    .line 137
    const/4 v1, 0x0

    .line 138
    invoke-direct {v2, v0, v1}, LBa/f0;-><init>(Ljava/lang/Object;I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v6, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    :cond_a
    move-object v5, v2

    .line 145
    check-cast v5, Loi/l;

    .line 146
    .line 147
    const/4 v0, 0x0

    .line 148
    invoke-virtual {v6, v0}, Lz0/q;->Y(Z)V

    .line 149
    .line 150
    .line 151
    and-int/lit8 v0, p2, 0xe

    .line 152
    .line 153
    or-int/lit16 v0, v0, 0x180

    .line 154
    .line 155
    and-int/lit8 v1, p2, 0x70

    .line 156
    .line 157
    or-int/2addr v0, v1

    .line 158
    const v1, 0xe000

    .line 159
    .line 160
    .line 161
    shl-int/lit8 p2, p2, 0x6

    .line 162
    .line 163
    and-int/2addr p2, v1

    .line 164
    or-int v7, v0, p2

    .line 165
    .line 166
    const/4 v4, 0x1

    .line 167
    move-object v1, p0

    .line 168
    move-object v2, p1

    .line 169
    invoke-virtual/range {v1 .. v7}, LBa/j0;->e(LU/L;IZLoi/l;Lz0/n;I)V

    .line 170
    .line 171
    .line 172
    :goto_6
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    if-eqz p0, :cond_b

    .line 177
    .line 178
    new-instance p1, LBa/g0;

    .line 179
    .line 180
    invoke-direct {p1, v1, v2, p3}, LBa/g0;-><init>(LBa/j0;LU/L;I)V

    .line 181
    .line 182
    .line 183
    iput-object p1, p0, Lz0/S0;->d:Loi/p;

    .line 184
    .line 185
    :cond_b
    return-void

    .line 186
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 187
    .line 188
    const-string p1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 189
    .line 190
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    throw p0
.end method
