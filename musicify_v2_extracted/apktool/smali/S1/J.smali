.class public final LS1/J;
.super Le/m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS1/J$c;
    }
.end annotation


# instance fields
.field public d:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public e:LS1/H;

.field public final f:Landroid/view/View;

.field public final g:LS1/G;

.field public h:Z


# direct methods
.method public constructor <init>(Loi/a;LS1/H;Landroid/view/View;LO1/n;LO1/c;Ljava/util/UUID;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LS1/H;",
            "Landroid/view/View;",
            "LO1/n;",
            "LO1/c;",
            "Ljava/util/UUID;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Landroid/view/ContextThemeWrapper;

    .line 2
    .line 3
    invoke-virtual {p3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-boolean v2, p2, LS1/H;->e:Z

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    const v2, 0x7f1501a9

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const v2, 0x7f1501d9

    .line 16
    .line 17
    .line 18
    :goto_0
    invoke-direct {v0, v1, v2}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {p0, v0, v1}, Le/m;-><init>(Landroid/content/Context;I)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, LS1/J;->d:Loi/a;

    .line 26
    .line 27
    iput-object p2, p0, LS1/J;->e:LS1/H;

    .line 28
    .line 29
    iput-object p3, p0, LS1/J;->f:Landroid/view/View;

    .line 30
    .line 31
    const/16 p1, 0x8

    .line 32
    .line 33
    int-to-float p1, p1

    .line 34
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    if-eqz p2, :cond_4

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    invoke-virtual {p2, v0}, Landroid/view/Window;->requestFeature(I)Z

    .line 42
    .line 43
    .line 44
    const v0, 0x106000d

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, v0}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, LS1/J;->e:LS1/H;

    .line 51
    .line 52
    iget-boolean v0, v0, LS1/H;->e:Z

    .line 53
    .line 54
    invoke-static {p2, v0}, Lx2/T;->a(Landroid/view/Window;Z)V

    .line 55
    .line 56
    .line 57
    const/16 v0, 0x11

    .line 58
    .line 59
    invoke-virtual {p2, v0}, Landroid/view/Window;->setGravity(I)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, LS1/J;->e:LS1/H;

    .line 63
    .line 64
    iget-boolean v0, v0, LS1/H;->e:Z

    .line 65
    .line 66
    if-nez v0, :cond_1

    .line 67
    .line 68
    const v0, 0x10100

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2, v0}, Landroid/view/Window;->addFlags(I)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    sget-object v2, LS1/A;->a:LS1/A;

    .line 79
    .line 80
    invoke-virtual {v2, v0}, LS1/A;->a(Landroid/view/WindowManager$LayoutParams;)V

    .line 81
    .line 82
    .line 83
    sget-object v2, LS1/B;->a:LS1/B;

    .line 84
    .line 85
    invoke-virtual {v2, v0, v1}, LS1/B;->b(Landroid/view/WindowManager$LayoutParams;I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2, v0, v1}, LS1/B;->c(Landroid/view/WindowManager$LayoutParams;I)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p2, v0}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 92
    .line 93
    .line 94
    :cond_1
    new-instance v0, LS1/G;

    .line 95
    .line 96
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    invoke-direct {v0, v2, p2}, LS1/G;-><init>(Landroid/content/Context;Landroid/view/Window;)V

    .line 101
    .line 102
    .line 103
    iget-object v2, p0, LS1/J;->e:LS1/H;

    .line 104
    .line 105
    iget-object v2, v2, LS1/H;->f:Ljava/lang/String;

    .line 106
    .line 107
    invoke-virtual {p0, v2}, Landroid/app/Dialog;->setTitle(Ljava/lang/CharSequence;)V

    .line 108
    .line 109
    .line 110
    new-instance v2, Ljava/lang/StringBuilder;

    .line 111
    .line 112
    const-string v3, "Dialog:"

    .line 113
    .line 114
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p6

    .line 124
    const v2, 0x7f0a0292

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, v2, p6}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 131
    .line 132
    .line 133
    invoke-interface {p5, p1}, LO1/c;->A1(F)F

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    invoke-virtual {v0, p1}, Landroid/view/View;->setElevation(F)V

    .line 138
    .line 139
    .line 140
    new-instance p1, LS1/J$a;

    .line 141
    .line 142
    invoke-direct {p1}, Landroid/view/ViewOutlineProvider;-><init>()V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 146
    .line 147
    .line 148
    iput-object v0, p0, LS1/J;->g:LS1/G;

    .line 149
    .line 150
    invoke-virtual {p2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    instance-of p2, p1, Landroid/view/ViewGroup;

    .line 155
    .line 156
    if-eqz p2, :cond_2

    .line 157
    .line 158
    check-cast p1, Landroid/view/ViewGroup;

    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_2
    const/4 p1, 0x0

    .line 162
    :goto_1
    if-eqz p1, :cond_3

    .line 163
    .line 164
    invoke-static {p1}, LS1/J;->c(Landroid/view/ViewGroup;)V

    .line 165
    .line 166
    .line 167
    :cond_3
    invoke-virtual {p0, v0}, Le/m;->setContentView(Landroid/view/View;)V

    .line 168
    .line 169
    .line 170
    invoke-static {p3}, LJc/a;->b(Landroid/view/View;)Landroidx/lifecycle/C;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-static {v0, p1}, LJc/a;->e(Landroid/view/View;Landroidx/lifecycle/C;)V

    .line 175
    .line 176
    .line 177
    invoke-static {p3}, LD1/v;->d(Landroid/view/View;)Landroidx/lifecycle/g0;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-static {v0, p1}, LD1/v;->k(Landroid/view/View;Landroidx/lifecycle/g0;)V

    .line 182
    .line 183
    .line 184
    invoke-static {p3}, LW/K;->d(Landroid/view/View;)Lk5/e;

    .line 185
    .line 186
    .line 187
    move-result-object p1

    .line 188
    invoke-static {v0, p1}, LW/K;->h(Landroid/view/View;Lk5/e;)V

    .line 189
    .line 190
    .line 191
    iget-object p1, p0, LS1/J;->d:Loi/a;

    .line 192
    .line 193
    iget-object p2, p0, LS1/J;->e:LS1/H;

    .line 194
    .line 195
    invoke-virtual {p0, p1, p2, p4}, LS1/J;->d(Loi/a;LS1/H;LO1/n;)V

    .line 196
    .line 197
    .line 198
    iget-object p1, p0, Le/m;->c:Le/y;

    .line 199
    .line 200
    new-instance p2, LS1/J$b;

    .line 201
    .line 202
    invoke-direct {p2, p0}, LS1/J$b;-><init>(LS1/J;)V

    .line 203
    .line 204
    .line 205
    invoke-static {p1, p0, p2}, LL0/a;->f(Le/y;Landroidx/lifecycle/C;Loi/l;)V

    .line 206
    .line 207
    .line 208
    return-void

    .line 209
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 210
    .line 211
    const-string p1, "Dialog has no window"

    .line 212
    .line 213
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    throw p0
.end method

.method public static final c(Landroid/view/ViewGroup;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 3
    .line 4
    .line 5
    instance-of v1, p0, LS1/G;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_2

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    :goto_0
    if-ge v0, v1, :cond_3

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    instance-of v3, v2, Landroid/view/ViewGroup;

    .line 21
    .line 22
    if-eqz v3, :cond_1

    .line 23
    .line 24
    check-cast v2, Landroid/view/ViewGroup;

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/4 v2, 0x0

    .line 28
    :goto_1
    if-eqz v2, :cond_2

    .line 29
    .line 30
    invoke-static {v2}, LS1/J;->c(Landroid/view/ViewGroup;)V

    .line 31
    .line 32
    .line 33
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_3
    :goto_2
    return-void
.end method


# virtual methods
.method public final cancel()V
    .locals 0

    .line 1
    return-void
.end method

.method public final d(Loi/a;LS1/H;LO1/n;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LS1/H;",
            "LO1/n;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LS1/J;->d:Loi/a;

    .line 2
    .line 3
    iput-object p2, p0, LS1/J;->e:LS1/H;

    .line 4
    .line 5
    iget-object p1, p2, LS1/H;->c:LS1/U;

    .line 6
    .line 7
    iget-object v0, p0, LS1/J;->f:Landroid/view/View;

    .line 8
    .line 9
    invoke-static {v0}, LS1/k;->b(Landroid/view/View;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    sget-object v1, LS1/V;->a:[I

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    aget p1, v1, p1

    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    const/4 v2, 0x1

    .line 23
    const/4 v3, 0x0

    .line 24
    if-eq p1, v2, :cond_2

    .line 25
    .line 26
    if-eq p1, v1, :cond_1

    .line 27
    .line 28
    const/4 v4, 0x3

    .line 29
    if-ne p1, v4, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance p0, Lai/n;

    .line 33
    .line 34
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 35
    .line 36
    .line 37
    throw p0

    .line 38
    :cond_1
    move v0, v2

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    move v0, v3

    .line 41
    :goto_0
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    const/16 v4, 0x2000

    .line 49
    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    move v0, v4

    .line 53
    goto :goto_1

    .line 54
    :cond_3
    const/16 v0, -0x2001

    .line 55
    .line 56
    :goto_1
    invoke-virtual {p1, v0, v4}, Landroid/view/Window;->setFlags(II)V

    .line 57
    .line 58
    .line 59
    sget-object p1, LS1/J$c;->a:[I

    .line 60
    .line 61
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 62
    .line 63
    .line 64
    move-result p3

    .line 65
    aget p1, p1, p3

    .line 66
    .line 67
    if-eq p1, v2, :cond_5

    .line 68
    .line 69
    if-ne p1, v1, :cond_4

    .line 70
    .line 71
    move p1, v2

    .line 72
    goto :goto_2

    .line 73
    :cond_4
    new-instance p0, Lai/n;

    .line 74
    .line 75
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 76
    .line 77
    .line 78
    throw p0

    .line 79
    :cond_5
    move p1, v3

    .line 80
    :goto_2
    iget-object p3, p0, LS1/J;->g:LS1/G;

    .line 81
    .line 82
    invoke-virtual {p3, p1}, Landroid/view/View;->setLayoutDirection(I)V

    .line 83
    .line 84
    .line 85
    iget-boolean p1, p3, LS1/G;->H:Z

    .line 86
    .line 87
    iget-boolean v0, p2, LS1/H;->e:Z

    .line 88
    .line 89
    iget-boolean v1, p2, LS1/H;->d:Z

    .line 90
    .line 91
    if-eqz p1, :cond_7

    .line 92
    .line 93
    iget-boolean p1, p3, LS1/G;->x:Z

    .line 94
    .line 95
    if-ne v1, p1, :cond_7

    .line 96
    .line 97
    iget-boolean p1, p3, LS1/G;->y:Z

    .line 98
    .line 99
    if-eq v0, p1, :cond_6

    .line 100
    .line 101
    goto :goto_3

    .line 102
    :cond_6
    move p1, v3

    .line 103
    goto :goto_4

    .line 104
    :cond_7
    :goto_3
    move p1, v2

    .line 105
    :goto_4
    iput-boolean v1, p3, LS1/G;->x:Z

    .line 106
    .line 107
    iput-boolean v0, p3, LS1/G;->y:Z

    .line 108
    .line 109
    if-eqz p1, :cond_a

    .line 110
    .line 111
    iget-object p1, p3, LS1/G;->k:Landroid/view/Window;

    .line 112
    .line 113
    invoke-virtual {p1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    const/4 v5, -0x2

    .line 118
    if-eqz v1, :cond_8

    .line 119
    .line 120
    move v1, v5

    .line 121
    goto :goto_5

    .line 122
    :cond_8
    const/4 v1, -0x1

    .line 123
    :goto_5
    iget v4, v4, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 124
    .line 125
    if-ne v1, v4, :cond_9

    .line 126
    .line 127
    iget-boolean v4, p3, LS1/G;->H:Z

    .line 128
    .line 129
    if-nez v4, :cond_a

    .line 130
    .line 131
    :cond_9
    invoke-virtual {p1, v1, v5}, Landroid/view/Window;->setLayout(II)V

    .line 132
    .line 133
    .line 134
    iput-boolean v2, p3, LS1/G;->H:Z

    .line 135
    .line 136
    :cond_a
    iget-boolean p1, p2, LS1/H;->b:Z

    .line 137
    .line 138
    invoke-virtual {p0, p1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    if-eqz p0, :cond_d

    .line 146
    .line 147
    if-eqz v0, :cond_b

    .line 148
    .line 149
    goto :goto_6

    .line 150
    :cond_b
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 151
    .line 152
    const/16 p2, 0x1f

    .line 153
    .line 154
    if-ge p1, p2, :cond_c

    .line 155
    .line 156
    const/16 v3, 0x10

    .line 157
    .line 158
    goto :goto_6

    .line 159
    :cond_c
    const/16 v3, 0x30

    .line 160
    .line 161
    :goto_6
    invoke-virtual {p0, v3}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 162
    .line 163
    .line 164
    :cond_d
    return-void
.end method

.method public final onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LS1/J;->e:LS1/H;

    .line 2
    .line 3
    iget-boolean v0, v0, LS1/H;->a:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p2}, Landroid/view/KeyEvent;->isTracking()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p2}, Landroid/view/KeyEvent;->isCanceled()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    const/16 v0, 0x6f

    .line 20
    .line 21
    if-ne p1, v0, :cond_0

    .line 22
    .line 23
    iget-object p0, p0, LS1/J;->d:Loi/a;

    .line 24
    .line 25
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x1

    .line 29
    return p0

    .line 30
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/app/Dialog;->onKeyUp(ILandroid/view/KeyEvent;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    return p0
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 9

    .line 1
    invoke-super {p0, p1}, Landroid/app/Dialog;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, LS1/J;->e:LS1/H;

    .line 6
    .line 7
    iget-boolean v1, v1, LS1/H;->b:Z

    .line 8
    .line 9
    const/4 v2, 0x3

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x1

    .line 12
    if-eqz v1, :cond_5

    .line 13
    .line 14
    iget-object v1, p0, LS1/J;->g:LS1/G;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    invoke-static {v5}, Ljava/lang/Float;->isInfinite(F)Z

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    if-nez v6, :cond_1

    .line 28
    .line 29
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    if-nez v5, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    invoke-static {v5}, Ljava/lang/Float;->isInfinite(F)Z

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    if-nez v6, :cond_1

    .line 44
    .line 45
    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-nez v5, :cond_1

    .line 50
    .line 51
    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    if-nez v5, :cond_0

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    invoke-virtual {v5}, Landroid/view/View;->getLeft()I

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    add-int/2addr v7, v6

    .line 67
    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    add-int/2addr v6, v7

    .line 72
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    add-int/2addr v8, v1

    .line 81
    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    add-int/2addr v1, v8

    .line 86
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    invoke-static {v5}, Lqi/a;->b(F)I

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    if-gt v7, v5, :cond_1

    .line 95
    .line 96
    if-gt v5, v6, :cond_1

    .line 97
    .line 98
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 99
    .line 100
    .line 101
    move-result v5

    .line 102
    invoke-static {v5}, Lqi/a;->b(F)I

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    if-gt v8, v5, :cond_1

    .line 107
    .line 108
    if-gt v5, v1, :cond_1

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_1
    :goto_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-eqz p1, :cond_4

    .line 116
    .line 117
    if-eq p1, v4, :cond_3

    .line 118
    .line 119
    if-eq p1, v2, :cond_2

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_2
    iput-boolean v3, p0, LS1/J;->h:Z

    .line 123
    .line 124
    return v0

    .line 125
    :cond_3
    iget-boolean p1, p0, LS1/J;->h:Z

    .line 126
    .line 127
    if-eqz p1, :cond_6

    .line 128
    .line 129
    iget-object p1, p0, LS1/J;->d:Loi/a;

    .line 130
    .line 131
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    iput-boolean v3, p0, LS1/J;->h:Z

    .line 135
    .line 136
    return v4

    .line 137
    :cond_4
    iput-boolean v4, p0, LS1/J;->h:Z

    .line 138
    .line 139
    return v4

    .line 140
    :cond_5
    :goto_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    if-eqz p1, :cond_7

    .line 145
    .line 146
    if-eq p1, v4, :cond_7

    .line 147
    .line 148
    if-eq p1, v2, :cond_7

    .line 149
    .line 150
    :cond_6
    :goto_2
    return v0

    .line 151
    :cond_7
    iput-boolean v3, p0, LS1/J;->h:Z

    .line 152
    .line 153
    return v0
.end method
