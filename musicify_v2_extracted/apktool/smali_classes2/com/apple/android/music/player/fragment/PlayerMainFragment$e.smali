.class public final Lcom/apple/android/music/player/fragment/PlayerMainFragment$e;
.super Lcom/apple/android/music/player/fragment/PlayerMainFragment$j;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/PlayerMainFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final b:F

.field public final c:F

.field public final synthetic d:Lcom/apple/android/music/player/fragment/PlayerMainFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$e;->d:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/view/ViewOutlineProvider;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$j;->a:F

    .line 8
    .line 9
    iget-object v0, p1, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 10
    .line 11
    iget-object v0, v0, Lq8/Z4;->X:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    .line 12
    .line 13
    iget v0, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->a:F

    .line 14
    .line 15
    iput v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$e;->b:F

    .line 16
    .line 17
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const v0, 0x7f0700d7

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    iput p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$e;->c:F

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final getOutline(Landroid/view/View;Landroid/graphics/Outline;)V
    .locals 11

    .line 1
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g0:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$e;->d:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget v1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$e;->c:F

    .line 10
    .line 11
    iget v2, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$e;->b:F

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 16
    .line 17
    const/16 v3, 0x21

    .line 18
    .line 19
    if-lt v0, v3, :cond_0

    .line 20
    .line 21
    new-instance v0, Landroid/graphics/Path;

    .line 22
    .line 23
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 24
    .line 25
    .line 26
    sub-float v3, v1, v2

    .line 27
    .line 28
    iget p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$j;->a:F

    .line 29
    .line 30
    mul-float/2addr v3, p0

    .line 31
    add-float/2addr v3, v2

    .line 32
    invoke-static {v1, v2, p0, v2}, LI6/P;->a(FFFF)F

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    invoke-static {v1, v2, p0, v2}, LI6/P;->a(FFFF)F

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    invoke-static {v1, v2, p0, v2}, LI6/P;->a(FFFF)F

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    const/4 v6, 0x0

    .line 45
    invoke-static {v1, v6, p0, v6}, LI6/P;->a(FFFF)F

    .line 46
    .line 47
    .line 48
    move-result v7

    .line 49
    invoke-static {v1, v6, p0, v6}, LI6/P;->a(FFFF)F

    .line 50
    .line 51
    .line 52
    move-result v8

    .line 53
    invoke-static {v1, v6, p0, v6}, LI6/P;->a(FFFF)F

    .line 54
    .line 55
    .line 56
    move-result v9

    .line 57
    invoke-static {v1, v6, p0, v6}, LI6/P;->a(FFFF)F

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    const/16 v1, 0x8

    .line 62
    .line 63
    new-array v1, v1, [F

    .line 64
    .line 65
    const/4 v10, 0x0

    .line 66
    aput v3, v1, v10

    .line 67
    .line 68
    const/4 v3, 0x1

    .line 69
    aput v4, v1, v3

    .line 70
    .line 71
    const/4 v3, 0x2

    .line 72
    aput v5, v1, v3

    .line 73
    .line 74
    const/4 v3, 0x3

    .line 75
    aput v2, v1, v3

    .line 76
    .line 77
    const/4 v2, 0x4

    .line 78
    aput v7, v1, v2

    .line 79
    .line 80
    const/4 v2, 0x5

    .line 81
    aput v8, v1, v2

    .line 82
    .line 83
    const/4 v2, 0x6

    .line 84
    aput v9, v1, v2

    .line 85
    .line 86
    const/4 v2, 0x7

    .line 87
    aput p0, v1, v2

    .line 88
    .line 89
    new-instance p0, Landroid/graphics/RectF;

    .line 90
    .line 91
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    int-to-float v2, v2

    .line 96
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    int-to-float p1, p1

    .line 101
    invoke-direct {p0, v6, v6, v2, p1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 102
    .line 103
    .line 104
    sget-object p1, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 105
    .line 106
    invoke-virtual {v0, p0, v1, p1}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {p2, v0}, Landroid/graphics/Outline;->setPath(Landroid/graphics/Path;)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 114
    .line 115
    .line 116
    move-result v5

    .line 117
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 118
    .line 119
    .line 120
    move-result v6

    .line 121
    sub-float/2addr v1, v2

    .line 122
    iget p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$j;->a:F

    .line 123
    .line 124
    mul-float/2addr v1, p0

    .line 125
    add-float v7, v1, v2

    .line 126
    .line 127
    const/4 v3, 0x0

    .line 128
    const/4 v4, 0x0

    .line 129
    move-object v2, p2

    .line 130
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 131
    .line 132
    .line 133
    return-void
.end method
