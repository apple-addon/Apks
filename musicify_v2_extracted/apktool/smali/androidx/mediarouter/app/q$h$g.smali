.class public final Landroidx/mediarouter/app/q$h$g;
.super Landroidx/mediarouter/app/q$f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/mediarouter/app/q$h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "g"
.end annotation


# instance fields
.field public final A:Landroid/widget/ProgressBar;

.field public final B:Landroid/widget/TextView;

.field public final C:Landroid/widget/RelativeLayout;

.field public final D:Landroid/widget/CheckBox;

.field public final E:F

.field public final F:I

.field public final G:Landroidx/mediarouter/app/q$h$g$a;

.field public final synthetic H:Landroidx/mediarouter/app/q$h;

.field public final y:Landroid/view/View;

.field public final z:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>(Landroidx/mediarouter/app/q$h;Landroid/view/View;)V
    .locals 4

    .line 1
    iput-object p1, p0, Landroidx/mediarouter/app/q$h$g;->H:Landroidx/mediarouter/app/q$h;

    .line 2
    .line 3
    iget-object v0, p1, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 4
    .line 5
    const v1, 0x7f0a07cb

    .line 6
    .line 7
    .line 8
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroid/widget/ImageButton;

    .line 13
    .line 14
    const v2, 0x7f0a07d1

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Landroidx/mediarouter/app/MediaRouteVolumeSlider;

    .line 22
    .line 23
    invoke-direct {p0, v0, p2, v1, v2}, Landroidx/mediarouter/app/q$f;-><init>(Landroidx/mediarouter/app/q;Landroid/view/View;Landroid/widget/ImageButton;Landroidx/mediarouter/app/MediaRouteVolumeSlider;)V

    .line 24
    .line 25
    .line 26
    new-instance v0, Landroidx/mediarouter/app/q$h$g$a;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Landroidx/mediarouter/app/q$h$g$a;-><init>(Landroidx/mediarouter/app/q$h$g;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Landroidx/mediarouter/app/q$h$g;->G:Landroidx/mediarouter/app/q$h$g$a;

    .line 32
    .line 33
    iput-object p2, p0, Landroidx/mediarouter/app/q$h$g;->y:Landroid/view/View;

    .line 34
    .line 35
    const v0, 0x7f0a07cc

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroid/widget/ImageView;

    .line 43
    .line 44
    iput-object v0, p0, Landroidx/mediarouter/app/q$h$g;->z:Landroid/widget/ImageView;

    .line 45
    .line 46
    const v0, 0x7f0a07ce

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Landroid/widget/ProgressBar;

    .line 54
    .line 55
    iput-object v0, p0, Landroidx/mediarouter/app/q$h$g;->A:Landroid/widget/ProgressBar;

    .line 56
    .line 57
    const v1, 0x7f0a07cd

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, Landroid/widget/TextView;

    .line 65
    .line 66
    iput-object v1, p0, Landroidx/mediarouter/app/q$h$g;->B:Landroid/widget/TextView;

    .line 67
    .line 68
    const v1, 0x7f0a07d0

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    check-cast v1, Landroid/widget/RelativeLayout;

    .line 76
    .line 77
    iput-object v1, p0, Landroidx/mediarouter/app/q$h$g;->C:Landroid/widget/RelativeLayout;

    .line 78
    .line 79
    const v1, 0x7f0a07be

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    check-cast p2, Landroid/widget/CheckBox;

    .line 87
    .line 88
    iput-object p2, p0, Landroidx/mediarouter/app/q$h$g;->D:Landroid/widget/CheckBox;

    .line 89
    .line 90
    iget-object p1, p1, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 91
    .line 92
    iget-object v1, p1, Landroidx/mediarouter/app/q;->H:Landroid/content/Context;

    .line 93
    .line 94
    const v2, 0x7f080710

    .line 95
    .line 96
    .line 97
    invoke-static {v1, v2}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-static {v1}, Landroidx/mediarouter/app/s;->h(Landroid/content/Context;)Z

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    if-eqz v3, :cond_0

    .line 106
    .line 107
    const v3, 0x7f060380

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1, v3}, Landroid/content/Context;->getColor(I)I

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    invoke-virtual {v2, v1}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 115
    .line 116
    .line 117
    :cond_0
    invoke-virtual {p2, v2}, Landroid/widget/CompoundButton;->setButtonDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 118
    .line 119
    .line 120
    iget-object p2, p1, Landroidx/mediarouter/app/q;->H:Landroid/content/Context;

    .line 121
    .line 122
    invoke-static {p2, v0}, Landroidx/mediarouter/app/s;->i(Landroid/content/Context;Landroid/widget/ProgressBar;)V

    .line 123
    .line 124
    .line 125
    iget-object p2, p1, Landroidx/mediarouter/app/q;->H:Landroid/content/Context;

    .line 126
    .line 127
    invoke-static {p2}, Landroidx/mediarouter/app/s;->c(Landroid/content/Context;)F

    .line 128
    .line 129
    .line 130
    move-result p2

    .line 131
    iput p2, p0, Landroidx/mediarouter/app/q$h$g;->E:F

    .line 132
    .line 133
    iget-object p1, p1, Landroidx/mediarouter/app/q;->H:Landroid/content/Context;

    .line 134
    .line 135
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    new-instance v0, Landroid/util/TypedValue;

    .line 144
    .line 145
    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    .line 146
    .line 147
    .line 148
    const v1, 0x7f070419

    .line 149
    .line 150
    .line 151
    const/4 v2, 0x1

    .line 152
    invoke-virtual {p1, v1, v0, v2}, Landroid/content/res/Resources;->getValue(ILandroid/util/TypedValue;Z)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0, p2}, Landroid/util/TypedValue;->getDimension(Landroid/util/DisplayMetrics;)F

    .line 156
    .line 157
    .line 158
    move-result p1

    .line 159
    float-to-int p1, p1

    .line 160
    iput p1, p0, Landroidx/mediarouter/app/q$h$g;->F:I

    .line 161
    .line 162
    return-void
.end method


# virtual methods
.method public final u(LN4/m$g;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, LN4/m$g;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object p0, p0, Landroidx/mediarouter/app/q$h$g;->H:Landroidx/mediarouter/app/q$h;

    .line 9
    .line 10
    iget-object p0, p0, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 11
    .line 12
    iget-object p0, p0, Landroidx/mediarouter/app/q;->j:LN4/m$g;

    .line 13
    .line 14
    invoke-virtual {p0}, LN4/m$g;->a()LN4/m$d;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    if-eqz p0, :cond_2

    .line 19
    .line 20
    iget-object p0, p0, LN4/m$d;->x:LF/a;

    .line 21
    .line 22
    iget-object p1, p1, LN4/m$g;->c:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, LN4/i$b$a;

    .line 29
    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    iget p0, p0, LN4/i$b$a;->b:I

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 p0, 0x4

    .line 36
    :goto_0
    const/4 p1, 0x3

    .line 37
    if-ne p0, p1, :cond_2

    .line 38
    .line 39
    :goto_1
    const/4 p0, 0x1

    .line 40
    return p0

    .line 41
    :cond_2
    const/4 p0, 0x0

    .line 42
    return p0
.end method

.method public final v(ZZ)V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/mediarouter/app/q$h$g;->D:Landroid/widget/CheckBox;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v2, p0, Landroidx/mediarouter/app/q$h$g;->y:Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {v2, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 13
    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Landroidx/mediarouter/app/q$h$g;->z:Landroid/widget/ImageView;

    .line 18
    .line 19
    const/4 v2, 0x4

    .line 20
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Landroidx/mediarouter/app/q$h$g;->A:Landroid/widget/ProgressBar;

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    if-eqz p2, :cond_2

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    iget v1, p0, Landroidx/mediarouter/app/q$h$g;->F:I

    .line 33
    .line 34
    :cond_1
    iget-object p1, p0, Landroidx/mediarouter/app/q$h$g;->H:Landroidx/mediarouter/app/q$h;

    .line 35
    .line 36
    iget-object p0, p0, Landroidx/mediarouter/app/q$h$g;->C:Landroid/widget/RelativeLayout;

    .line 37
    .line 38
    invoke-virtual {p1, p0, v1}, Landroidx/mediarouter/app/q$h;->w(Landroid/view/View;I)V

    .line 39
    .line 40
    .line 41
    :cond_2
    return-void
.end method
