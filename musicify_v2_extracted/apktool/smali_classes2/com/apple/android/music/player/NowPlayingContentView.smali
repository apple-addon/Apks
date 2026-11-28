.class public Lcom/apple/android/music/player/NowPlayingContentView;
.super Landroid/widget/FrameLayout;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/b;


# instance fields
.field public a:F

.field public b:F

.field public final c:Lcom/apple/android/music/player/PlayerTransitionImageView;

.field public final d:Landroid/view/TextureView;

.field public e:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/apple/android/music/player/NowPlayingContentView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/player/NowPlayingContentView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/high16 v0, 0x3f800000    # 1.0f

    .line 4
    iput v0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->a:F

    .line 5
    iput v0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->b:F

    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->e:Z

    .line 7
    new-instance v0, Lcom/apple/android/music/player/PlayerTransitionImageView;

    invoke-direct {v0, p1, p2, p3}, Lcom/apple/android/music/player/PlayerTransitionImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    iput-object v0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 8
    new-instance v1, Landroid/view/TextureView;

    invoke-direct {v1, p1, p2, p3}, Landroid/view/TextureView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    iput-object v1, p0, Lcom/apple/android/music/player/NowPlayingContentView;->d:Landroid/view/TextureView;

    .line 9
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 10
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public final e()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/CustomImageView;->e()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final f(Lad/h;Lj7/a;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/common/CustomImageView;->f(Lad/h;Lj7/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final varargs g(Lad/h;[Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/CustomImageView;->g(Lad/h;[Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getArtworkView()Lcom/apple/android/music/player/PlayerTransitionImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCornerRadius()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/CustomImageView;->getRadius()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public getVideoAspectRatio()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->a:F

    .line 2
    .line 3
    return p0
.end method

.method public getVideoDisplay()Landroid/view/TextureView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->d:Landroid/view/TextureView;

    .line 2
    .line 3
    return-object p0
.end method

.method public final h(Lad/h;Lj7/a;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/common/CustomImageView;->h(Lad/h;Lj7/a;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/player/NowPlayingContentView;->d:Landroid/view/TextureView;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredHeight()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    const/4 p4, 0x0

    .line 12
    invoke-virtual {p1, p4, p4, p2, p3}, Landroid/view/View;->layout(IIII)V

    .line 13
    .line 14
    .line 15
    iget-boolean p1, p0, Lcom/apple/android/music/player/NowPlayingContentView;->e:Z

    .line 16
    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    invoke-virtual {p0, p4, p4, p1, p2}, Landroid/view/View;->layout(IIII)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-lez p1, :cond_0

    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public final onMeasure(II)V
    .locals 8

    .line 1
    iget v1, p0, Lcom/apple/android/music/player/NowPlayingContentView;->b:F

    .line 2
    .line 3
    const/high16 v2, 0x3f800000    # 1.0f

    .line 4
    .line 5
    cmpl-float v1, v1, v2

    .line 6
    .line 7
    const/4 v6, -0x2

    .line 8
    const/high16 v7, 0x40000000    # 2.0f

    .line 9
    .line 10
    if-ltz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget v1, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 17
    .line 18
    if-eq v1, v6, :cond_0

    .line 19
    .line 20
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    int-to-float v1, v1

    .line 25
    iget v2, p0, Lcom/apple/android/music/player/NowPlayingContentView;->b:F

    .line 26
    .line 27
    div-float/2addr v1, v2

    .line 28
    float-to-int v1, v1

    .line 29
    invoke-static {v1, v7}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    iget-object v1, p0, Lcom/apple/android/music/player/NowPlayingContentView;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 36
    .line 37
    move-object v0, p0

    .line 38
    move v2, p1

    .line 39
    invoke-virtual/range {v0 .. v5}, Landroid/view/ViewGroup;->measureChildWithMargins(Landroid/view/View;IIII)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    int-to-float v1, v1

    .line 48
    iget v2, p0, Lcom/apple/android/music/player/NowPlayingContentView;->b:F

    .line 49
    .line 50
    mul-float/2addr v1, v2

    .line 51
    float-to-int v1, v1

    .line 52
    invoke-static {v1, v7}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    const/4 v3, 0x0

    .line 57
    const/4 v5, 0x0

    .line 58
    iget-object v1, p0, Lcom/apple/android/music/player/NowPlayingContentView;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 59
    .line 60
    move-object v0, p0

    .line 61
    move v4, p2

    .line 62
    invoke-virtual/range {v0 .. v5}, Landroid/view/ViewGroup;->measureChildWithMargins(Landroid/view/View;IIII)V

    .line 63
    .line 64
    .line 65
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    iget v1, v1, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 70
    .line 71
    iget-object v2, p0, Lcom/apple/android/music/player/NowPlayingContentView;->d:Landroid/view/TextureView;

    .line 72
    .line 73
    if-ne v1, v6, :cond_1

    .line 74
    .line 75
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    int-to-float v1, v1

    .line 80
    iget v3, p0, Lcom/apple/android/music/player/NowPlayingContentView;->a:F

    .line 81
    .line 82
    mul-float/2addr v1, v3

    .line 83
    float-to-int v1, v1

    .line 84
    invoke-static {v1, v7}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    const/4 v3, 0x0

    .line 89
    const/4 v5, 0x0

    .line 90
    move-object v0, v2

    .line 91
    move v2, v1

    .line 92
    move-object v1, v0

    .line 93
    move-object v0, p0

    .line 94
    move v4, p2

    .line 95
    invoke-virtual/range {v0 .. v5}, Landroid/view/ViewGroup;->measureChildWithMargins(Landroid/view/View;IIII)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_1
    move-object v1, v2

    .line 100
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    int-to-float v2, v2

    .line 105
    iget v3, p0, Lcom/apple/android/music/player/NowPlayingContentView;->a:F

    .line 106
    .line 107
    div-float/2addr v2, v3

    .line 108
    float-to-int v2, v2

    .line 109
    invoke-static {v2, v7}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    const/4 v3, 0x0

    .line 114
    const/4 v5, 0x0

    .line 115
    move-object v0, p0

    .line 116
    move v2, p1

    .line 117
    invoke-virtual/range {v0 .. v5}, Landroid/view/ViewGroup;->measureChildWithMargins(Landroid/view/View;IIII)V

    .line 118
    .line 119
    .line 120
    :goto_1
    iget-boolean v2, p0, Lcom/apple/android/music/player/NowPlayingContentView;->e:Z

    .line 121
    .line 122
    if-eqz v2, :cond_2

    .line 123
    .line 124
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    invoke-virtual {p0, v2, v1}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/player/NowPlayingContentView;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 137
    .line 138
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    invoke-virtual {p0, v2, v1}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 147
    .line 148
    .line 149
    return-void
.end method

.method public setBackgroundColor(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setCircularImage(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/CustomImageView;->setCircularImage(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setImageDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/CustomImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setPlaceholderId(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/CustomImageView;->setPlaceholderId(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setScaleType(Landroid/widget/ImageView$ScaleType;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setVideoAspectRatio(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->a:F

    .line 2
    .line 3
    cmpl-float v0, v0, p1

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/player/NowPlayingContentView;->a:F

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setVideoEnabled(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->e:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    iput-boolean p1, p0, Lcom/apple/android/music/player/NowPlayingContentView;->e:Z

    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public setVideoThumbnailAspectRatio(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/player/NowPlayingContentView;->b:F

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/NowPlayingContentView;->c:Lcom/apple/android/music/player/PlayerTransitionImageView;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
