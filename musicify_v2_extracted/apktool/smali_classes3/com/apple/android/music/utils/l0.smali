.class public final Lcom/apple/android/music/utils/l0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(Landroid/graphics/Bitmap;IF)V
    .locals 15

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-void

    .line 5
    :cond_0
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v4

    .line 9
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 10
    .line 11
    .line 12
    move-result v8

    .line 13
    mul-int v9, v4, v8

    .line 14
    .line 15
    new-array v2, v9, [I

    .line 16
    .line 17
    const/4 v5, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    move v7, v4

    .line 21
    move-object v1, p0

    .line 22
    invoke-virtual/range {v1 .. v8}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    .line 23
    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    :goto_0
    if-ge v1, v9, :cond_3

    .line 27
    .line 28
    aget v3, v2, v1

    .line 29
    .line 30
    sget-object v5, Lcom/apple/android/music/utils/F;->a:Lcom/apple/android/music/utils/F;

    .line 31
    .line 32
    invoke-static {v3}, Landroid/graphics/Color;->red(I)I

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    invoke-static {v3}, Landroid/graphics/Color;->green(I)I

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    invoke-static {v3}, Landroid/graphics/Color;->blue(I)I

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    invoke-static/range {p1 .. p1}, Landroid/graphics/Color;->red(I)I

    .line 49
    .line 50
    .line 51
    move-result v10

    .line 52
    invoke-static/range {p1 .. p1}, Landroid/graphics/Color;->green(I)I

    .line 53
    .line 54
    .line 55
    move-result v11

    .line 56
    invoke-static/range {p1 .. p1}, Landroid/graphics/Color;->blue(I)I

    .line 57
    .line 58
    .line 59
    move-result v12

    .line 60
    invoke-static/range {p1 .. p1}, Landroid/graphics/Color;->alpha(I)I

    .line 61
    .line 62
    .line 63
    move-result v13

    .line 64
    int-to-float v5, v5

    .line 65
    mul-float v5, v5, p2

    .line 66
    .line 67
    int-to-float v10, v10

    .line 68
    int-to-float v14, v0

    .line 69
    sub-float v14, v14, p2

    .line 70
    .line 71
    mul-float/2addr v10, v14

    .line 72
    add-float/2addr v10, v5

    .line 73
    float-to-int v5, v10

    .line 74
    int-to-float v6, v6

    .line 75
    mul-float v6, v6, p2

    .line 76
    .line 77
    int-to-float v10, v11

    .line 78
    mul-float/2addr v10, v14

    .line 79
    add-float/2addr v10, v6

    .line 80
    float-to-int v6, v10

    .line 81
    int-to-float v7, v7

    .line 82
    mul-float v7, v7, p2

    .line 83
    .line 84
    int-to-float v10, v12

    .line 85
    mul-float/2addr v10, v14

    .line 86
    add-float/2addr v10, v7

    .line 87
    float-to-int v7, v10

    .line 88
    if-eqz v3, :cond_1

    .line 89
    .line 90
    invoke-static {v3, v5, v6, v7}, Landroid/graphics/Color;->argb(IIII)I

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    goto :goto_1

    .line 95
    :cond_1
    if-eqz v13, :cond_2

    .line 96
    .line 97
    invoke-static {v13, v5, v6, v7}, Landroid/graphics/Color;->argb(IIII)I

    .line 98
    .line 99
    .line 100
    move-result v3

    .line 101
    goto :goto_1

    .line 102
    :cond_2
    invoke-static {v5, v6, v7}, Landroid/graphics/Color;->rgb(III)I

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    :goto_1
    aput v3, v2, v1

    .line 107
    .line 108
    add-int/2addr v1, v0

    .line 109
    goto :goto_0

    .line 110
    :cond_3
    const/4 v5, 0x0

    .line 111
    const/4 v6, 0x0

    .line 112
    const/4 v3, 0x0

    .line 113
    move v7, v4

    .line 114
    move-object v1, p0

    .line 115
    invoke-virtual/range {v1 .. v8}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    .line 116
    .line 117
    .line 118
    return-void
.end method

.method public static b(Landroid/graphics/Bitmap;F)V
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-void

    .line 5
    :cond_0
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v4

    .line 9
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 10
    .line 11
    .line 12
    move-result v8

    .line 13
    mul-int v9, v4, v8

    .line 14
    .line 15
    new-array v2, v9, [I

    .line 16
    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    move v7, v4

    .line 21
    move-object v1, p0

    .line 22
    invoke-virtual/range {v1 .. v8}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    .line 23
    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    :goto_0
    if-ge p0, v9, :cond_1

    .line 27
    .line 28
    aget v3, v2, p0

    .line 29
    .line 30
    sget-object v5, Lcom/apple/android/music/utils/F;->a:Lcom/apple/android/music/utils/F;

    .line 31
    .line 32
    const/4 v5, 0x3

    .line 33
    new-array v5, v5, [F

    .line 34
    .line 35
    invoke-static {v3, v5}, Landroid/graphics/Color;->colorToHSV(I[F)V

    .line 36
    .line 37
    .line 38
    aget v3, v5, v0

    .line 39
    .line 40
    mul-float/2addr v3, p1

    .line 41
    aput v3, v5, v0

    .line 42
    .line 43
    invoke-static {v5}, Landroid/graphics/Color;->HSVToColor([F)I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    aput v3, v2, p0

    .line 48
    .line 49
    add-int/2addr p0, v0

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    const/4 v6, 0x0

    .line 52
    const/4 v3, 0x0

    .line 53
    const/4 v5, 0x0

    .line 54
    move v7, v4

    .line 55
    invoke-virtual/range {v1 .. v8}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public static c(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getExternalCacheDir()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/content/Context;->getExternalCacheDir()Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    new-instance v1, Ljava/io/File;

    .line 17
    .line 18
    invoke-direct {v1, v0, p2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const/4 p2, 0x0

    .line 22
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {p0, p1}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    .line 27
    .line 28
    .line 29
    move-result-object p0
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    goto :goto_1

    .line 31
    :catch_0
    move-exception p0

    .line 32
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 33
    .line 34
    .line 35
    move-object p0, p2

    .line 36
    :goto_1
    :try_start_1
    new-instance p1, Ljava/io/FileOutputStream;

    .line 37
    .line 38
    invoke-direct {p1, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 39
    .line 40
    .line 41
    const/16 v0, 0x800

    .line 42
    .line 43
    new-array v0, v0, [B

    .line 44
    .line 45
    :goto_2
    invoke-virtual {p0, v0}, Ljava/io/InputStream;->read([B)I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    const/4 v3, -0x1

    .line 50
    if-eq v2, v3, :cond_1

    .line 51
    .line 52
    const/4 v3, 0x0

    .line 53
    invoke-virtual {p1, v0, v3, v2}, Ljava/io/FileOutputStream;->write([BII)V

    .line 54
    .line 55
    .line 56
    goto :goto_2

    .line 57
    :catch_1
    move-exception p0

    .line 58
    goto :goto_3

    .line 59
    :catch_2
    move-exception p0

    .line 60
    goto :goto_4

    .line 61
    :cond_1
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/io/FileOutputStream;->close()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V

    .line 68
    .line 69
    .line 70
    invoke-static {v1}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 71
    .line 72
    .line 73
    move-result-object p0
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 74
    return-object p0

    .line 75
    :goto_3
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 76
    .line 77
    .line 78
    goto :goto_5

    .line 79
    :goto_4
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 80
    .line 81
    .line 82
    :goto_5
    return-object p2
.end method

.method public static d(Landroid/graphics/Bitmap;FF)Landroid/graphics/Bitmap;
    .locals 9

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    new-instance v7, Landroid/graphics/Matrix;

    .line 14
    .line 15
    invoke-direct {v7}, Landroid/graphics/Matrix;-><init>()V

    .line 16
    .line 17
    .line 18
    int-to-float v0, v0

    .line 19
    div-float/2addr p1, v0

    .line 20
    int-to-float v0, v1

    .line 21
    div-float/2addr p2, v0

    .line 22
    invoke-virtual {v7, p1, p2}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    const/4 v8, 0x1

    .line 34
    const/4 v3, 0x0

    .line 35
    const/4 v4, 0x0

    .line 36
    move-object v2, p0

    .line 37
    invoke-static/range {v2 .. v8}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method
