.class public Lcom/auraudio/music/tools/ImageTransitionTool;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field static mInstance:Lcom/auraudio/music/tools/ImageTransitionTool;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/tools/ImageTransitionTool;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/ImageTransitionTool;->mInstance:Lcom/auraudio/music/tools/ImageTransitionTool;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/tools/ImageTransitionTool;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/tools/ImageTransitionTool;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/tools/ImageTransitionTool;->mInstance:Lcom/auraudio/music/tools/ImageTransitionTool;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/tools/ImageTransitionTool;->mInstance:Lcom/auraudio/music/tools/ImageTransitionTool;

    .line 13
    .line 14
    return-object v0
.end method

.method public static startImageTransition(Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    instance-of v2, v1, Landroid/graphics/drawable/TransitionDrawable;

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    check-cast v1, Landroid/graphics/drawable/TransitionDrawable;

    .line 12
    .line 13
    invoke-virtual {v1, v3}, Landroid/graphics/drawable/LayerDrawable;->getId(I)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-virtual {v1, v2}, Landroid/graphics/drawable/LayerDrawable;->findDrawableByLayerId(I)Landroid/graphics/drawable/Drawable;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Landroid/graphics/drawable/BitmapDrawable;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    instance-of v2, v1, Landroid/graphics/drawable/BitmapDrawable;

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    move-object v2, v1

    .line 30
    check-cast v2, Landroid/graphics/drawable/BitmapDrawable;

    .line 31
    .line 32
    move-object v1, v4

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move-object v1, v4

    .line 35
    move-object v2, v1

    .line 36
    :goto_0
    if-nez v1, :cond_2

    .line 37
    .line 38
    new-instance v1, Landroid/graphics/drawable/TransitionDrawable;

    .line 39
    .line 40
    new-instance v4, Landroid/graphics/drawable/BitmapDrawable;

    .line 41
    .line 42
    invoke-direct {v4, p1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/graphics/Bitmap;)V

    .line 43
    .line 44
    .line 45
    const/4 p1, 0x2

    .line 46
    new-array p1, p1, [Landroid/graphics/drawable/Drawable;

    .line 47
    .line 48
    aput-object v2, p1, v0

    .line 49
    .line 50
    aput-object v4, p1, v3

    .line 51
    .line 52
    invoke-direct {v1, p1}, Landroid/graphics/drawable/TransitionDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v0, v0}, Landroid/graphics/drawable/LayerDrawable;->setId(II)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v3, v3}, Landroid/graphics/drawable/LayerDrawable;->setId(II)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, v3}, Landroid/graphics/drawable/TransitionDrawable;->setCrossFadeEnabled(Z)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    invoke-virtual {v1, v0}, Landroid/graphics/drawable/LayerDrawable;->getId(I)I

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    invoke-virtual {v1, p0, v2}, Landroid/graphics/drawable/LayerDrawable;->setDrawableByLayerId(ILandroid/graphics/drawable/Drawable;)Z

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1, v3}, Landroid/graphics/drawable/LayerDrawable;->getId(I)I

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    new-instance v0, Landroid/graphics/drawable/BitmapDrawable;

    .line 80
    .line 81
    invoke-direct {v0, p1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/graphics/Bitmap;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, p0, v0}, Landroid/graphics/drawable/LayerDrawable;->setDrawableByLayerId(ILandroid/graphics/drawable/Drawable;)Z

    .line 85
    .line 86
    .line 87
    :goto_1
    const/16 p0, 0x12c

    .line 88
    .line 89
    invoke-virtual {v1, p0}, Landroid/graphics/drawable/TransitionDrawable;->startTransition(I)V

    .line 90
    .line 91
    .line 92
    return-void
.end method
