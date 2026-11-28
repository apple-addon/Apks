.class public Lcom/auraudio/music/smartplayer/utils/GetSize;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field static LRCHEIGHT:I

.field static SIZEWORD:I


# instance fields
.field public hvWidth:I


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

.method public static dip2px(Landroid/content/Context;F)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    .line 10
    .line 11
    mul-float p1, p1, p0

    .line 12
    .line 13
    const/high16 p0, 0x3f000000    # 0.5f

    .line 14
    .line 15
    add-float/2addr p1, p0

    .line 16
    float-to-int p0, p1

    .line 17
    return p0
.end method

.method public static getdestric(Landroid/content/Context;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget p0, p0, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 10
    .line 11
    return p0
.end method

.method public static getlrcHeight(Landroid/content/Context;)I
    .locals 3

    .line 1
    const/4 v0, 0x5

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iget p0, p0, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 14
    .line 15
    const/16 v1, 0x500

    .line 16
    .line 17
    if-lt p0, v1, :cond_1

    .line 18
    .line 19
    const/16 v2, 0xa

    .line 20
    .line 21
    sput v2, Lcom/auraudio/music/smartplayer/utils/GetSize;->LRCHEIGHT:I

    .line 22
    .line 23
    :cond_1
    const/16 v2, 0x384

    .line 24
    .line 25
    if-lt p0, v2, :cond_2

    .line 26
    .line 27
    if-ge p0, v1, :cond_2

    .line 28
    .line 29
    sput v0, Lcom/auraudio/music/smartplayer/utils/GetSize;->LRCHEIGHT:I

    .line 30
    .line 31
    :cond_2
    const/16 v0, 0x320

    .line 32
    .line 33
    if-lt p0, v0, :cond_3

    .line 34
    .line 35
    if-ge p0, v2, :cond_3

    .line 36
    .line 37
    const/4 v1, 0x1

    .line 38
    sput v1, Lcom/auraudio/music/smartplayer/utils/GetSize;->LRCHEIGHT:I

    .line 39
    .line 40
    :cond_3
    if-ge p0, v0, :cond_4

    .line 41
    .line 42
    const/4 p0, 0x0

    .line 43
    sput p0, Lcom/auraudio/music/smartplayer/utils/GetSize;->LRCHEIGHT:I

    .line 44
    .line 45
    :cond_4
    sget p0, Lcom/auraudio/music/smartplayer/utils/GetSize;->LRCHEIGHT:I

    .line 46
    .line 47
    return p0
.end method

.method public static getscreenHeight(Landroid/content/Context;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget p0, p0, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 10
    .line 11
    return p0
.end method

.method public static getscreenWidth(Landroid/content/Context;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget p0, p0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 10
    .line 11
    return p0
.end method

.method public static getsongtitlesize(Landroid/content/Context;)I
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget p0, p0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 10
    .line 11
    int-to-double v0, p0

    .line 12
    const-wide/high16 v2, 0x4004000000000000L    # 2.5

    .line 13
    .line 14
    div-double/2addr v0, v2

    .line 15
    double-to-int p0, v0

    .line 16
    return p0
.end method

.method public static getwordsize(Landroid/content/Context;)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget p0, p0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 10
    .line 11
    const/16 v0, 0x2d0

    .line 12
    .line 13
    if-lt p0, v0, :cond_0

    .line 14
    .line 15
    const/16 v1, 0x23

    .line 16
    .line 17
    sput v1, Lcom/auraudio/music/smartplayer/utils/GetSize;->SIZEWORD:I

    .line 18
    .line 19
    :cond_0
    const/16 v1, 0x1f4

    .line 20
    .line 21
    if-lt p0, v1, :cond_1

    .line 22
    .line 23
    if-ge p0, v0, :cond_1

    .line 24
    .line 25
    const/16 v0, 0x1e

    .line 26
    .line 27
    sput v0, Lcom/auraudio/music/smartplayer/utils/GetSize;->SIZEWORD:I

    .line 28
    .line 29
    :cond_1
    const/16 v0, 0x1e0

    .line 30
    .line 31
    if-lt p0, v0, :cond_2

    .line 32
    .line 33
    if-ge p0, v1, :cond_2

    .line 34
    .line 35
    const/16 v1, 0x17

    .line 36
    .line 37
    sput v1, Lcom/auraudio/music/smartplayer/utils/GetSize;->SIZEWORD:I

    .line 38
    .line 39
    :cond_2
    if-ge p0, v0, :cond_3

    .line 40
    .line 41
    const/16 p0, 0x13

    .line 42
    .line 43
    sput p0, Lcom/auraudio/music/smartplayer/utils/GetSize;->SIZEWORD:I

    .line 44
    .line 45
    :cond_3
    sget p0, Lcom/auraudio/music/smartplayer/utils/GetSize;->SIZEWORD:I

    .line 46
    .line 47
    return p0
.end method

.method public static px2dip(Landroid/content/Context;F)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    .line 10
    .line 11
    div-float/2addr p1, p0

    .line 12
    const/high16 p0, 0x3f000000    # 0.5f

    .line 13
    .line 14
    add-float/2addr p1, p0

    .line 15
    float-to-int p0, p1

    .line 16
    return p0
.end method
