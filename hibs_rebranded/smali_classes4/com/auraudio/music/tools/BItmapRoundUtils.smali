.class public Lcom/auraudio/music/tools/BItmapRoundUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final CORNER_ALL:I = 0xf

.field public static final CORNER_BOTTOM:I = 0xc

.field public static final CORNER_BOTTOM_LEFT:I = 0x4

.field public static final CORNER_BOTTOM_RIGHT:I = 0x8

.field public static final CORNER_LEFT:I = 0x5

.field public static final CORNER_NONE:I = 0x0

.field public static final CORNER_RIGHT:I = 0xa

.field public static final CORNER_TOP:I = 0x3

.field public static final CORNER_TOP_LEFT:I = 0x1

.field public static final CORNER_TOP_RIGHT:I = 0x2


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

.method private static clipBottomLeft(Landroid/graphics/Canvas;Landroid/graphics/Paint;III)V
    .locals 2

    .line 1
    new-instance p3, Landroid/graphics/Rect;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    sub-int v1, p4, p2

    .line 5
    .line 6
    invoke-direct {p3, v0, v1, p2, p4}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p3, p1}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private static clipBottomRight(Landroid/graphics/Canvas;Landroid/graphics/Paint;III)V
    .locals 2

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    sub-int v1, p3, p2

    .line 4
    .line 5
    sub-int p2, p4, p2

    .line 6
    .line 7
    invoke-direct {v0, v1, p2, p3, p4}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0, p1}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private static clipTopLeft(Landroid/graphics/Canvas;Landroid/graphics/Paint;III)V
    .locals 0

    .line 1
    new-instance p3, Landroid/graphics/Rect;

    .line 2
    .line 3
    const/4 p4, 0x0

    .line 4
    invoke-direct {p3, p4, p4, p2, p2}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p3, p1}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private static clipTopRight(Landroid/graphics/Canvas;Landroid/graphics/Paint;III)V
    .locals 2

    .line 1
    new-instance p4, Landroid/graphics/Rect;

    .line 2
    .line 3
    sub-int v0, p3, p2

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {p4, v0, v1, p3, p2}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p4, p1}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static roundBitMap(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    .locals 10

    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 10
    .line 11
    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    new-instance v3, Landroid/graphics/Canvas;

    .line 16
    .line 17
    invoke-direct {v3, v2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 18
    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    invoke-virtual {v3, v4, v4, v4, v4}, Landroid/graphics/Canvas;->drawARGB(IIII)V

    .line 22
    .line 23
    .line 24
    new-instance v5, Landroid/graphics/Paint;

    .line 25
    .line 26
    invoke-direct {v5}, Landroid/graphics/Paint;-><init>()V

    .line 27
    .line 28
    .line 29
    const/4 v6, 0x1

    .line 30
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 31
    .line 32
    .line 33
    const/high16 v6, -0x1000000

    .line 34
    .line 35
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 36
    .line 37
    .line 38
    new-instance v6, Landroid/graphics/RectF;

    .line 39
    .line 40
    int-to-float v7, v0

    .line 41
    int-to-float v8, v1

    .line 42
    const/4 v9, 0x0

    .line 43
    invoke-direct {v6, v9, v9, v7, v8}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 44
    .line 45
    .line 46
    int-to-float v7, p1

    .line 47
    invoke-virtual {v3, v6, v7, v7, v5}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 48
    .line 49
    .line 50
    xor-int/lit8 p2, p2, 0xf

    .line 51
    .line 52
    and-int/lit8 v6, p2, 0x1

    .line 53
    .line 54
    if-eqz v6, :cond_0

    .line 55
    .line 56
    invoke-static {v3, v5, p1, v0, v1}, Lcom/auraudio/music/tools/BItmapRoundUtils;->clipTopLeft(Landroid/graphics/Canvas;Landroid/graphics/Paint;III)V

    .line 57
    .line 58
    .line 59
    :cond_0
    and-int/lit8 v6, p2, 0x2

    .line 60
    .line 61
    if-eqz v6, :cond_1

    .line 62
    .line 63
    invoke-static {v3, v5, p1, v0, v1}, Lcom/auraudio/music/tools/BItmapRoundUtils;->clipTopRight(Landroid/graphics/Canvas;Landroid/graphics/Paint;III)V

    .line 64
    .line 65
    .line 66
    :cond_1
    and-int/lit8 v6, p2, 0x4

    .line 67
    .line 68
    if-eqz v6, :cond_2

    .line 69
    .line 70
    invoke-static {v3, v5, p1, v0, v1}, Lcom/auraudio/music/tools/BItmapRoundUtils;->clipBottomLeft(Landroid/graphics/Canvas;Landroid/graphics/Paint;III)V

    .line 71
    .line 72
    .line 73
    :cond_2
    and-int/lit8 p2, p2, 0x8

    .line 74
    .line 75
    if-eqz p2, :cond_3

    .line 76
    .line 77
    invoke-static {v3, v5, p1, v0, v1}, Lcom/auraudio/music/tools/BItmapRoundUtils;->clipBottomRight(Landroid/graphics/Canvas;Landroid/graphics/Paint;III)V

    .line 78
    .line 79
    .line 80
    :cond_3
    new-instance p1, Landroid/graphics/PorterDuffXfermode;

    .line 81
    .line 82
    sget-object p2, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 83
    .line 84
    invoke-direct {p1, p2}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v5, p1}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 88
    .line 89
    .line 90
    new-instance p1, Landroid/graphics/Rect;

    .line 91
    .line 92
    invoke-direct {p1, v4, v4, v0, v1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v3, p0, p1, p1, v5}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 96
    .line 97
    .line 98
    return-object v2

    .line 99
    :catch_0
    return-object p0
.end method
