.class public final synthetic LJ4/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LTf/r;


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 6

    .line 1
    const-string p0, "android"

    .line 2
    .line 3
    const-string v0, "dimen"

    .line 4
    .line 5
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/16 v2, 0x1f

    .line 10
    .line 11
    :try_start_0
    const-string v3, "notification_right_icon_size"

    .line 12
    .line 13
    invoke-virtual {v1, v3, v0, p0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 22
    .line 23
    if-ge v4, v2, :cond_1

    .line 24
    .line 25
    const-string v4, "notification_media_image_max_height"

    .line 26
    .line 27
    invoke-virtual {v1, v4, v0, p0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    invoke-virtual {v1, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    const-string v5, "notification_media_image_max_width"

    .line 36
    .line 37
    invoke-virtual {v1, v5, v0, p0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    invoke-virtual {v1, p0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    invoke-static {v3, p0}, Ljava/lang/Integer;->max(II)I

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    invoke-static {p0, v4}, Ljava/lang/Integer;->max(II)I

    .line 50
    .line 51
    .line 52
    move-result v3
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 53
    goto :goto_1

    .line 54
    :catch_0
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 55
    .line 56
    if-ge p0, v2, :cond_0

    .line 57
    .line 58
    const/16 p0, 0x118

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    const/16 p0, 0x30

    .line 62
    .line 63
    :goto_0
    int-to-float p0, p0

    .line 64
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 69
    .line 70
    mul-float/2addr p0, v0

    .line 71
    float-to-int v3, p0

    .line 72
    :cond_1
    :goto_1
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0
.end method
