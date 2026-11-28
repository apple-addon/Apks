.class public Lcom/auraudio/music/tools/BitmapTool;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "NewApi"
    }
.end annotation


# static fields
.field private static logger:Lorg/apache/log4j/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/tools/BitmapTool;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/auraudio/music/tools/BitmapTool;->logger:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Landroid/renderscript/RenderScript;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/BitmapTool;->lambda$destroyScriptWhenIdle$0(Landroid/renderscript/RenderScript;)Z

    move-result p0

    return p0
.end method

.method public static compressImage(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 5

    .line 1
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    .line 7
    .line 8
    const/16 v2, 0x64

    .line 9
    .line 10
    invoke-virtual {p0, v1, v2, v0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 11
    .line 12
    .line 13
    const/16 v1, 0x32

    .line 14
    .line 15
    :goto_0
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    array-length v2, v2

    .line 20
    div-int/lit16 v2, v2, 0x400

    .line 21
    .line 22
    const/16 v3, 0x20

    .line 23
    .line 24
    if-le v2, v3, :cond_0

    .line 25
    .line 26
    const/16 v2, 0x9

    .line 27
    .line 28
    if-le v1, v2, :cond_0

    .line 29
    .line 30
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 31
    .line 32
    new-instance v3, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    const-string v4, "tag-n debug 3-29 bitmap size : "

    .line 38
    .line 39
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    array-length v4, v4

    .line 47
    div-int/lit16 v4, v4, 0x400

    .line 48
    .line 49
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    const-string v4, "  kb"

    .line 53
    .line 54
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->reset()V

    .line 65
    .line 66
    .line 67
    sget-object v2, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    .line 68
    .line 69
    invoke-virtual {p0, v2, v1, v0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 70
    .line 71
    .line 72
    add-int/lit8 v1, v1, -0xa

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_0
    new-instance p0, Ljava/io/ByteArrayInputStream;

    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-direct {p0, v0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 82
    .line 83
    .line 84
    const/4 v0, 0x0

    .line 85
    invoke-static {p0, v0, v0}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    return-object p0
.end method

.method public static createBimapRound(Landroid/graphics/Bitmap;FF)Landroid/graphics/Bitmap;
    .locals 7

    .line 1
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
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_4444:Landroid/graphics/Bitmap$Config;

    .line 10
    .line 11
    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Landroid/graphics/Canvas;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 18
    .line 19
    .line 20
    new-instance v2, Landroid/graphics/Paint;

    .line 21
    .line 22
    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    .line 23
    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 27
    .line 28
    .line 29
    new-instance v3, Landroid/graphics/Rect;

    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    const/4 v6, 0x0

    .line 40
    invoke-direct {v3, v6, v6, v4, v5}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 41
    .line 42
    .line 43
    new-instance v4, Landroid/graphics/RectF;

    .line 44
    .line 45
    invoke-direct {v4, v3}, Landroid/graphics/RectF;-><init>(Landroid/graphics/Rect;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, v6, v6, v6, v6}, Landroid/graphics/Canvas;->drawARGB(IIII)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v4, p1, p2, v2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 52
    .line 53
    .line 54
    new-instance p1, Landroid/graphics/PorterDuffXfermode;

    .line 55
    .line 56
    sget-object p2, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 57
    .line 58
    invoke-direct {p1, p2}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1, p0, v3, v3, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 65
    .line 66
    .line 67
    return-object v0
.end method

.method public static createBitmapThumbnail(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v3

    .line 5
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v4

    .line 9
    const/16 v0, 0x64

    .line 10
    .line 11
    int-to-float v0, v0

    .line 12
    int-to-float v1, v3

    .line 13
    div-float v1, v0, v1

    .line 14
    .line 15
    int-to-float v2, v4

    .line 16
    div-float/2addr v0, v2

    .line 17
    new-instance v5, Landroid/graphics/Matrix;

    .line 18
    .line 19
    invoke-direct {v5}, Landroid/graphics/Matrix;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v5, v1, v0}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    const/4 v6, 0x1

    .line 27
    const/4 v1, 0x0

    .line 28
    move-object v0, p0

    .line 29
    invoke-static/range {v0 .. v6}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method

.method private static destroyScriptWhenIdle(Landroid/renderscript/RenderScript;)V
    .locals 2

    .line 1
    :try_start_0
    invoke-static {}, Landroid/os/Looper;->prepare()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    :catch_0
    invoke-static {}, Landroid/os/Looper;->myQueue()Landroid/os/MessageQueue;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Lcom/auraudio/music/tools/l0;

    .line 9
    .line 10
    invoke-direct {v1, p0}, Lcom/auraudio/music/tools/l0;-><init>(Landroid/renderscript/RenderScript;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/os/MessageQueue;->addIdleHandler(Landroid/os/MessageQueue$IdleHandler;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static doBlur(Landroid/content/Context;Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    .line 2
    invoke-static {p0}, Landroid/renderscript/RenderScript;->create(Landroid/content/Context;)Landroid/renderscript/RenderScript;

    move-result-object p0

    .line 3
    invoke-static {p0, p1}, Landroid/renderscript/Allocation;->createFromBitmap(Landroid/renderscript/RenderScript;Landroid/graphics/Bitmap;)Landroid/renderscript/Allocation;

    move-result-object p1

    .line 4
    invoke-static {p0}, Landroid/renderscript/Element;->U8_4(Landroid/renderscript/RenderScript;)Landroid/renderscript/Element;

    move-result-object v1

    invoke-static {p0, v1}, Landroid/renderscript/ScriptIntrinsicBlur;->create(Landroid/renderscript/RenderScript;Landroid/renderscript/Element;)Landroid/renderscript/ScriptIntrinsicBlur;

    move-result-object v1

    .line 5
    invoke-virtual {v1, p1}, Landroid/renderscript/ScriptIntrinsicBlur;->setInput(Landroid/renderscript/Allocation;)V

    int-to-float p2, p2

    .line 6
    invoke-virtual {v1, p2}, Landroid/renderscript/ScriptIntrinsicBlur;->setRadius(F)V

    .line 7
    invoke-virtual {v1, p1}, Landroid/renderscript/ScriptIntrinsicBlur;->forEach(Landroid/renderscript/Allocation;)V

    .line 8
    invoke-virtual {p1, v0}, Landroid/renderscript/Allocation;->copyTo(Landroid/graphics/Bitmap;)V

    .line 9
    invoke-virtual {p0}, Landroid/renderscript/RenderScript;->destroy()V

    return-object v0
.end method

.method public static doBlur(Landroid/graphics/Bitmap;IZ)Landroid/graphics/Bitmap;
    .locals 37

    move/from16 v0, p1

    const/16 v1, 0x64

    move-object/from16 v2, p0

    .line 10
    invoke-static {v2, v1, v1}, Lcom/auraudio/music/tools/BitmapTool;->scaleByMatrix(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;

    move-result-object v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    if-eqz v1, :cond_1

    .line 11
    :try_start_0
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object v4

    invoke-virtual {v1, v4, v2}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    nop

    :cond_1
    move-object v1, v3

    :goto_0
    if-nez v1, :cond_2

    return-object v3

    :cond_2
    if-ge v0, v2, :cond_3

    return-object v3

    .line 12
    :cond_3
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    .line 13
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v12

    mul-int v13, v3, v12

    .line 14
    new-array v14, v13, [I

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v6, 0x0

    move-object v4, v1

    move-object v5, v14

    move v7, v3

    move v10, v3

    move v11, v12

    .line 15
    invoke-virtual/range {v4 .. v11}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    add-int/lit8 v4, v3, -0x1

    add-int/lit8 v5, v12, -0x1

    add-int v6, v0, v0

    add-int/lit8 v7, v6, 0x1

    .line 16
    new-array v8, v13, [I

    .line 17
    new-array v9, v13, [I

    .line 18
    new-array v10, v13, [I

    .line 19
    invoke-static {v3, v12}, Ljava/lang/Math;->max(II)I

    move-result v11

    new-array v11, v11, [I

    const/4 v13, 0x2

    add-int/2addr v6, v13

    shr-int/2addr v6, v2

    mul-int v6, v6, v6

    mul-int/lit16 v15, v6, 0x100

    .line 20
    new-array v13, v15, [I

    const/4 v2, 0x0

    :goto_1
    if-ge v2, v15, :cond_4

    .line 21
    div-int v17, v2, v6

    aput v17, v13, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_4
    const/4 v2, 0x3

    .line 22
    filled-new-array {v7, v2}, [I

    move-result-object v2

    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    invoke-static {v6, v2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [[I

    add-int/lit8 v6, v0, 0x1

    const/4 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    :goto_2
    if-ge v15, v12, :cond_9

    move-object/from16 v19, v1

    neg-int v1, v0

    move/from16 v28, v12

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    move v12, v1

    const/4 v1, 0x0

    :goto_3
    const v29, 0xff00

    const/high16 v30, 0xff0000

    if-gt v12, v0, :cond_6

    move/from16 v31, v5

    move-object/from16 v32, v11

    const/4 v5, 0x0

    .line 23
    invoke-static {v12, v5}, Ljava/lang/Math;->max(II)I

    move-result v11

    invoke-static {v4, v11}, Ljava/lang/Math;->min(II)I

    move-result v11

    add-int v11, v17, v11

    aget v11, v14, v11

    add-int v33, v12, v0

    .line 24
    aget-object v33, v2, v33

    and-int v30, v11, v30

    shr-int/lit8 v30, v30, 0x10

    .line 25
    aput v30, v33, v5

    and-int v29, v11, v29

    shr-int/lit8 v29, v29, 0x8

    const/16 v16, 0x1

    .line 26
    aput v29, v33, v16

    and-int/lit16 v11, v11, 0xff

    const/16 v29, 0x2

    .line 27
    aput v11, v33, v29

    .line 28
    invoke-static {v12}, Ljava/lang/Math;->abs(I)I

    move-result v11

    sub-int v11, v6, v11

    .line 29
    aget v30, v33, v5

    mul-int v5, v30, v11

    add-int/2addr v1, v5

    .line 30
    aget v5, v33, v16

    mul-int v34, v5, v11

    add-int v20, v20, v34

    .line 31
    aget v33, v33, v29

    mul-int v11, v11, v33

    add-int v21, v21, v11

    if-lez v12, :cond_5

    add-int v25, v25, v30

    add-int v26, v26, v5

    add-int v27, v27, v33

    goto :goto_4

    :cond_5
    add-int v22, v22, v30

    add-int v23, v23, v5

    add-int v24, v24, v33

    :goto_4
    add-int/lit8 v12, v12, 0x1

    move/from16 v5, v31

    move-object/from16 v11, v32

    goto :goto_3

    :cond_6
    move/from16 v31, v5

    move-object/from16 v32, v11

    move v11, v0

    move v5, v1

    const/4 v1, 0x0

    :goto_5
    if-ge v1, v3, :cond_8

    .line 32
    aget v12, v13, v5

    aput v12, v8, v17

    .line 33
    aget v12, v13, v20

    aput v12, v9, v17

    .line 34
    aget v12, v13, v21

    aput v12, v10, v17

    sub-int v5, v5, v22

    sub-int v20, v20, v23

    sub-int v21, v21, v24

    sub-int v12, v11, v0

    add-int/2addr v12, v7

    .line 35
    rem-int/2addr v12, v7

    aget-object v12, v2, v12

    const/16 v33, 0x0

    .line 36
    aget v34, v12, v33

    sub-int v22, v22, v34

    const/16 v16, 0x1

    .line 37
    aget v33, v12, v16

    sub-int v23, v23, v33

    const/16 v33, 0x2

    .line 38
    aget v34, v12, v33

    sub-int v24, v24, v34

    if-nez v15, :cond_7

    add-int v33, v1, v0

    move-object/from16 v34, v13

    add-int/lit8 v13, v33, 0x1

    .line 39
    invoke-static {v13, v4}, Ljava/lang/Math;->min(II)I

    move-result v13

    aput v13, v32, v1

    goto :goto_6

    :cond_7
    move-object/from16 v34, v13

    .line 40
    :goto_6
    aget v13, v32, v1

    add-int v13, v18, v13

    aget v13, v14, v13

    and-int v33, v13, v30

    shr-int/lit8 v33, v33, 0x10

    const/16 v35, 0x0

    .line 41
    aput v33, v12, v35

    and-int v35, v13, v29

    shr-int/lit8 v35, v35, 0x8

    const/16 v16, 0x1

    .line 42
    aput v35, v12, v16

    and-int/lit16 v13, v13, 0xff

    const/16 v36, 0x2

    .line 43
    aput v13, v12, v36

    add-int v25, v25, v33

    add-int v26, v26, v35

    add-int v27, v27, v13

    add-int v5, v5, v25

    add-int v20, v20, v26

    add-int v21, v21, v27

    add-int/lit8 v11, v11, 0x1

    .line 44
    rem-int/2addr v11, v7

    .line 45
    rem-int v12, v11, v7

    aget-object v12, v2, v12

    const/4 v13, 0x0

    .line 46
    aget v33, v12, v13

    add-int v22, v22, v33

    const/4 v13, 0x1

    .line 47
    aget v35, v12, v13

    add-int v23, v23, v35

    const/4 v13, 0x2

    .line 48
    aget v12, v12, v13

    add-int v24, v24, v12

    sub-int v25, v25, v33

    sub-int v26, v26, v35

    sub-int v27, v27, v12

    add-int/lit8 v17, v17, 0x1

    add-int/lit8 v1, v1, 0x1

    move-object/from16 v13, v34

    goto/16 :goto_5

    :cond_8
    move-object/from16 v34, v13

    add-int v18, v18, v3

    add-int/lit8 v15, v15, 0x1

    move-object/from16 v1, v19

    move/from16 v12, v28

    move/from16 v5, v31

    move-object/from16 v11, v32

    goto/16 :goto_2

    :cond_9
    move-object/from16 v19, v1

    move/from16 v31, v5

    move-object/from16 v32, v11

    move/from16 v28, v12

    move-object/from16 v34, v13

    const/4 v5, 0x0

    :goto_7
    if-ge v5, v3, :cond_f

    neg-int v1, v0

    mul-int v4, v1, v3

    move/from16 v21, v7

    move-object/from16 v22, v14

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x0

    move v7, v1

    move v14, v4

    const/4 v1, 0x0

    const/4 v4, 0x0

    :goto_8
    if-gt v7, v0, :cond_c

    move/from16 v23, v3

    const/4 v3, 0x0

    .line 49
    invoke-static {v3, v14}, Ljava/lang/Math;->max(II)I

    move-result v24

    add-int v24, v24, v5

    add-int v25, v7, v0

    .line 50
    aget-object v25, v2, v25

    .line 51
    aget v26, v8, v24

    aput v26, v25, v3

    .line 52
    aget v3, v9, v24

    const/16 v16, 0x1

    aput v3, v25, v16

    .line 53
    aget v3, v10, v24

    const/16 v26, 0x2

    aput v3, v25, v26

    .line 54
    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    move-result v3

    sub-int v3, v6, v3

    .line 55
    aget v26, v8, v24

    mul-int v26, v26, v3

    add-int v1, v1, v26

    .line 56
    aget v26, v9, v24

    mul-int v26, v26, v3

    add-int v4, v4, v26

    .line 57
    aget v24, v10, v24

    mul-int v24, v24, v3

    add-int v11, v11, v24

    if-lez v7, :cond_a

    const/4 v3, 0x0

    .line 58
    aget v24, v25, v3

    add-int v17, v17, v24

    const/16 v16, 0x1

    .line 59
    aget v24, v25, v16

    add-int v18, v18, v24

    const/16 v24, 0x2

    .line 60
    aget v25, v25, v24

    add-int v20, v20, v25

    :goto_9
    move/from16 v3, v31

    goto :goto_a

    :cond_a
    const/4 v3, 0x0

    const/16 v16, 0x1

    const/16 v24, 0x2

    .line 61
    aget v26, v25, v3

    add-int v12, v12, v26

    .line 62
    aget v3, v25, v16

    add-int/2addr v13, v3

    .line 63
    aget v3, v25, v24

    add-int/2addr v15, v3

    goto :goto_9

    :goto_a
    if-ge v7, v3, :cond_b

    add-int v14, v14, v23

    :cond_b
    add-int/lit8 v7, v7, 0x1

    move/from16 v31, v3

    move/from16 v3, v23

    goto :goto_8

    :cond_c
    move/from16 v23, v3

    move/from16 v3, v31

    move/from16 v25, v0

    move/from16 v24, v5

    move/from16 v14, v28

    const/4 v7, 0x0

    :goto_b
    if-ge v7, v14, :cond_e

    const/high16 v26, -0x1000000

    .line 64
    aget v27, v22, v24

    and-int v26, v27, v26

    aget v27, v34, v1

    shl-int/lit8 v27, v27, 0x10

    or-int v26, v26, v27

    aget v27, v34, v4

    shl-int/lit8 v27, v27, 0x8

    or-int v26, v26, v27

    aget v27, v34, v11

    or-int v26, v26, v27

    aput v26, v22, v24

    sub-int/2addr v1, v12

    sub-int/2addr v4, v13

    sub-int/2addr v11, v15

    sub-int v26, v25, v0

    add-int v26, v26, v21

    .line 65
    rem-int v26, v26, v21

    aget-object v26, v2, v26

    const/16 v27, 0x0

    .line 66
    aget v28, v26, v27

    sub-int v12, v12, v28

    const/16 v16, 0x1

    .line 67
    aget v27, v26, v16

    sub-int v13, v13, v27

    const/16 v27, 0x2

    .line 68
    aget v28, v26, v27

    sub-int v15, v15, v28

    if-nez v5, :cond_d

    add-int v0, v7, v6

    .line 69
    invoke-static {v0, v3}, Ljava/lang/Math;->min(II)I

    move-result v0

    mul-int v0, v0, v23

    aput v0, v32, v7

    .line 70
    :cond_d
    aget v0, v32, v7

    add-int/2addr v0, v5

    .line 71
    aget v27, v8, v0

    const/16 v28, 0x0

    aput v27, v26, v28

    .line 72
    aget v28, v9, v0

    const/16 v16, 0x1

    aput v28, v26, v16

    .line 73
    aget v0, v10, v0

    const/16 v29, 0x2

    aput v0, v26, v29

    add-int v17, v17, v27

    add-int v18, v18, v28

    add-int v20, v20, v0

    add-int v1, v1, v17

    add-int v4, v4, v18

    add-int v11, v11, v20

    add-int/lit8 v25, v25, 0x1

    .line 74
    rem-int v25, v25, v21

    .line 75
    aget-object v0, v2, v25

    const/16 v26, 0x0

    .line 76
    aget v27, v0, v26

    add-int v12, v12, v27

    const/16 v16, 0x1

    .line 77
    aget v28, v0, v16

    add-int v13, v13, v28

    const/16 v29, 0x2

    .line 78
    aget v0, v0, v29

    add-int/2addr v15, v0

    sub-int v17, v17, v27

    sub-int v18, v18, v28

    sub-int v20, v20, v0

    add-int v24, v24, v23

    add-int/lit8 v7, v7, 0x1

    move/from16 v0, p1

    goto/16 :goto_b

    :cond_e
    const/16 v16, 0x1

    const/16 v26, 0x0

    const/16 v29, 0x2

    add-int/lit8 v5, v5, 0x1

    move/from16 v0, p1

    move/from16 v31, v3

    move/from16 v28, v14

    move/from16 v7, v21

    move-object/from16 v14, v22

    move/from16 v3, v23

    goto/16 :goto_7

    :cond_f
    move/from16 v23, v3

    move-object/from16 v22, v14

    move/from16 v14, v28

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v6, 0x0

    move-object/from16 v4, v19

    move-object/from16 v5, v22

    move/from16 v7, v23

    move/from16 v10, v23

    move v11, v14

    .line 79
    invoke-virtual/range {v4 .. v11}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    return-object v19
.end method

.method public static doBlurForRenderScript(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 14
    .line 15
    invoke-static {v1, v2, v3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {p0}, Landroid/renderscript/RenderScript;->create(Landroid/content/Context;)Landroid/renderscript/RenderScript;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0}, Landroid/renderscript/Element;->U8_4(Landroid/renderscript/RenderScript;)Landroid/renderscript/Element;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-static {p0, v2}, Landroid/renderscript/ScriptIntrinsicBlur;->create(Landroid/renderscript/RenderScript;Landroid/renderscript/Element;)Landroid/renderscript/ScriptIntrinsicBlur;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    if-nez v3, :cond_1

    .line 36
    .line 37
    new-instance v3, Ljava/io/ByteArrayOutputStream;

    .line 38
    .line 39
    invoke-direct {v3}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 40
    .line 41
    .line 42
    sget-object v4, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    .line 43
    .line 44
    const/16 v5, 0x64

    .line 45
    .line 46
    invoke-virtual {p1, v4, v5, v3}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 47
    .line 48
    .line 49
    new-instance v4, Landroid/graphics/BitmapFactory$Options;

    .line 50
    .line 51
    invoke-direct {v4}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 52
    .line 53
    .line 54
    const/4 v5, 0x1

    .line 55
    iput v5, v4, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 56
    .line 57
    sget-object v6, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 58
    .line 59
    iput-object v6, v4, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 60
    .line 61
    const/4 v6, 0x0

    .line 62
    const/4 v7, 0x0

    .line 63
    :goto_0
    const/16 v8, 0x8

    .line 64
    .line 65
    if-ge v7, v8, :cond_1

    .line 66
    .line 67
    :try_start_0
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->size()I

    .line 72
    .line 73
    .line 74
    move-result v9

    .line 75
    invoke-static {v8, v6, v9, v4}, Landroid/graphics/BitmapFactory;->decodeByteArray([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 76
    .line 77
    .line 78
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    goto :goto_3

    .line 80
    :catch_0
    move-exception p0

    .line 81
    goto :goto_1

    .line 82
    :catch_1
    move-exception v8

    .line 83
    goto :goto_2

    .line 84
    :goto_1
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 85
    .line 86
    .line 87
    return-object v0

    .line 88
    :goto_2
    invoke-static {v8}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    iget v8, v4, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 92
    .line 93
    add-int/2addr v8, v5

    .line 94
    iput v8, v4, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 95
    .line 96
    add-int/lit8 v7, v7, 0x1

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_1
    :goto_3
    invoke-static {p0, p1}, Landroid/renderscript/Allocation;->createFromBitmap(Landroid/renderscript/RenderScript;Landroid/graphics/Bitmap;)Landroid/renderscript/Allocation;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-static {p0, v1}, Landroid/renderscript/Allocation;->createFromBitmap(Landroid/renderscript/RenderScript;Landroid/graphics/Bitmap;)Landroid/renderscript/Allocation;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    const/high16 v3, 0x41700000    # 15.0f

    .line 108
    .line 109
    invoke-virtual {v2, v3}, Landroid/renderscript/ScriptIntrinsicBlur;->setRadius(F)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v2, p1}, Landroid/renderscript/ScriptIntrinsicBlur;->setInput(Landroid/renderscript/Allocation;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v2, v0}, Landroid/renderscript/ScriptIntrinsicBlur;->forEach(Landroid/renderscript/Allocation;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0, v1}, Landroid/renderscript/Allocation;->copyTo(Landroid/graphics/Bitmap;)V

    .line 119
    .line 120
    .line 121
    invoke-static {p0}, Lcom/auraudio/music/tools/BitmapTool;->destroyScriptWhenIdle(Landroid/renderscript/RenderScript;)V

    .line 122
    .line 123
    .line 124
    return-object v1
.end method

.method public static drawableToBitmap(Landroid/graphics/drawable/Drawable;)Landroid/graphics/Bitmap;
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getOpacity()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, -0x1

    .line 14
    if-eq v2, v3, :cond_0

    .line 15
    .line 16
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sget-object v2, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 20
    .line 21
    :goto_0
    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Landroid/graphics/Canvas;

    .line 26
    .line 27
    invoke-direct {v1, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    const/4 v4, 0x0

    .line 39
    invoke-virtual {p0, v4, v4, v2, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 43
    .line 44
    .line 45
    return-object v0
.end method

.method public static generateBitmapAverage(Landroid/graphics/Bitmap;)I
    .locals 8

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/BitmapTool;->getBitmapPixels(Landroid/graphics/Bitmap;)[I

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    array-length v0, p0

    .line 6
    const-wide/16 v1, 0x0

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    :goto_0
    if-ge v3, v0, :cond_1

    .line 11
    .line 12
    aget v5, p0, v3

    .line 13
    .line 14
    invoke-static {v5}, Landroid/graphics/Color;->alpha(I)I

    .line 15
    .line 16
    .line 17
    move-result v6

    .line 18
    const/16 v7, 0x64

    .line 19
    .line 20
    if-ge v6, v7, :cond_0

    .line 21
    .line 22
    add-int/lit8 v4, v4, 0x1

    .line 23
    .line 24
    :cond_0
    long-to-float v1, v1

    .line 25
    invoke-static {v5}, Landroid/graphics/Color;->red(I)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    int-to-float v2, v2

    .line 30
    const v6, 0x3e991687    # 0.299f

    .line 31
    .line 32
    .line 33
    mul-float v2, v2, v6

    .line 34
    .line 35
    invoke-static {v5}, Landroid/graphics/Color;->green(I)I

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    int-to-float v6, v6

    .line 40
    const v7, 0x3f1645a2    # 0.587f

    .line 41
    .line 42
    .line 43
    mul-float v6, v6, v7

    .line 44
    .line 45
    add-float/2addr v2, v6

    .line 46
    invoke-static {v5}, Landroid/graphics/Color;->blue(I)I

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    int-to-float v5, v5

    .line 51
    const v6, 0x3de978d5    # 0.114f

    .line 52
    .line 53
    .line 54
    mul-float v5, v5, v6

    .line 55
    .line 56
    add-float/2addr v2, v5

    .line 57
    add-float/2addr v1, v2

    .line 58
    float-to-long v1, v1

    .line 59
    add-int/lit8 v3, v3, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    array-length v0, p0

    .line 63
    div-int/lit8 v0, v0, 0x2

    .line 64
    .line 65
    if-le v4, v0, :cond_2

    .line 66
    .line 67
    const/16 p0, 0x80

    .line 68
    .line 69
    return p0

    .line 70
    :cond_2
    array-length p0, p0

    .line 71
    int-to-long v3, p0

    .line 72
    div-long/2addr v1, v3

    .line 73
    long-to-int p0, v1

    .line 74
    return p0
.end method

.method public static getBitmapPixels(Landroid/graphics/Bitmap;)[I
    .locals 10

    .line 1
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    div-int/lit8 v0, v0, 0x3

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    mul-int v2, v1, v0

    .line 12
    .line 13
    div-int/lit8 v2, v2, 0x2

    .line 14
    .line 15
    new-array v3, v2, [I

    .line 16
    .line 17
    div-int/lit8 v4, v1, 0x4

    .line 18
    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    :goto_0
    mul-int/lit8 v7, v1, 0x3

    .line 22
    .line 23
    div-int/lit8 v7, v7, 0x4

    .line 24
    .line 25
    if-ge v4, v7, :cond_2

    .line 26
    .line 27
    const/4 v7, 0x0

    .line 28
    :goto_1
    if-ge v7, v0, :cond_1

    .line 29
    .line 30
    if-lt v6, v2, :cond_0

    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_0
    add-int/lit8 v8, v6, 0x1

    .line 34
    .line 35
    invoke-virtual {p0, v4, v7}, Landroid/graphics/Bitmap;->getPixel(II)I

    .line 36
    .line 37
    .line 38
    move-result v9

    .line 39
    aput v9, v3, v6

    .line 40
    .line 41
    add-int/lit8 v7, v7, 0x1

    .line 42
    .line 43
    move v6, v8

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    return-object v3
.end method

.method public static imageCenterArea(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v3

    .line 5
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v4

    .line 9
    int-to-float v0, p1

    .line 10
    int-to-float v1, v3

    .line 11
    div-float/2addr v0, v1

    .line 12
    int-to-float v1, p2

    .line 13
    int-to-float v2, v4

    .line 14
    div-float/2addr v1, v2

    .line 15
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v7, 0x0

    .line 20
    cmpl-float v0, v1, v0

    .line 21
    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    const/4 v8, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v8, 0x0

    .line 28
    :goto_0
    new-instance v5, Landroid/graphics/Matrix;

    .line 29
    .line 30
    invoke-direct {v5}, Landroid/graphics/Matrix;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v5, v1, v1}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 34
    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    const/4 v6, 0x1

    .line 38
    const/4 v1, 0x0

    .line 39
    move-object v0, p0

    .line 40
    invoke-static/range {v0 .. v6}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-eqz v8, :cond_1

    .line 53
    .line 54
    sub-int/2addr v1, p2

    .line 55
    invoke-static {p0, v7, v1, v0, p2}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    sub-int/2addr v0, p1

    .line 61
    invoke-static {p0, v0, v7, p1, v1}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    :goto_1
    return-object p0
.end method

.method public static isMainWhite(I)Z
    .locals 1

    const/16 v0, 0x80

    if-lt p0, v0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method private static synthetic lambda$destroyScriptWhenIdle$0(Landroid/renderscript/RenderScript;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/renderscript/RenderScript;->destroy()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return p0
.end method

.method public static scaleBitmap(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-static {p0, p1, p2, v0}, Lcom/auraudio/music/tools/BitmapTool;->scaleBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    move-result-object p0

    return-object p0
.end method

.method public static scaleBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;
    .locals 7

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    .line 2
    :cond_0
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    .line 3
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    int-to-float p1, p1

    int-to-float v0, v3

    div-float/2addr p1, v0

    int-to-float p2, p2

    int-to-float v0, v4

    div-float/2addr p2, v0

    .line 4
    new-instance v5, Landroid/graphics/Matrix;

    invoke-direct {v5}, Landroid/graphics/Matrix;-><init>()V

    .line 5
    invoke-virtual {v5, p1, p2}, Landroid/graphics/Matrix;->postScale(FF)Z

    const/4 v2, 0x0

    const/4 v6, 0x0

    const/4 v1, 0x0

    move-object v0, p0

    .line 6
    invoke-static/range {v0 .. v6}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    move-result-object p1

    if-eqz p3, :cond_1

    .line 7
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result p2

    if-nez p2, :cond_1

    .line 8
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->recycle()V

    :cond_1
    return-object p1
.end method

.method public static scaleByMatrix(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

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
    move-result v5

    .line 13
    if-eqz v4, :cond_2

    .line 14
    .line 15
    if-nez v5, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    int-to-float p1, p1

    .line 19
    int-to-float v0, v4

    .line 20
    div-float/2addr p1, v0

    .line 21
    int-to-float p2, p2

    .line 22
    int-to-float v0, v5

    .line 23
    div-float/2addr p2, v0

    .line 24
    new-instance v6, Landroid/graphics/Matrix;

    .line 25
    .line 26
    invoke-direct {v6}, Landroid/graphics/Matrix;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v6, p1, p2}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 30
    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v7, 0x1

    .line 34
    const/4 v2, 0x0

    .line 35
    move-object v1, p0

    .line 36
    invoke-static/range {v1 .. v7}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_2
    :goto_0
    return-object v0
.end method

.method public static scaleByMatrix2(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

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
    move-result v5

    .line 13
    if-eqz v4, :cond_4

    .line 14
    .line 15
    if-nez v5, :cond_1

    .line 16
    .line 17
    goto :goto_2

    .line 18
    :cond_1
    int-to-float p1, p1

    .line 19
    int-to-float v0, v4

    .line 20
    div-float/2addr p1, v0

    .line 21
    int-to-float p2, p2

    .line 22
    int-to-float v0, v5

    .line 23
    div-float/2addr p2, v0

    .line 24
    new-instance v6, Landroid/graphics/Matrix;

    .line 25
    .line 26
    invoke-direct {v6}, Landroid/graphics/Matrix;-><init>()V

    .line 27
    .line 28
    .line 29
    const/high16 v0, 0x3f800000    # 1.0f

    .line 30
    .line 31
    cmpl-float v1, p1, v0

    .line 32
    .line 33
    if-gtz v1, :cond_3

    .line 34
    .line 35
    cmpl-float v0, p2, v0

    .line 36
    .line 37
    if-lez v0, :cond_2

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-static {p1, p2}, Ljava/lang/Math;->max(FF)F

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    invoke-virtual {v6, p1, p1}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    :goto_0
    invoke-static {p1, p2}, Ljava/lang/Math;->min(FF)F

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    invoke-virtual {v6, p1, p1}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 53
    .line 54
    .line 55
    :goto_1
    const/4 v3, 0x0

    .line 56
    const/4 v7, 0x1

    .line 57
    const/4 v2, 0x0

    .line 58
    move-object v1, p0

    .line 59
    invoke-static/range {v1 .. v7}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0

    .line 64
    :cond_4
    :goto_2
    return-object v0
.end method

.method public static scaleByOptions(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    .locals 6

    .line 13
    new-instance v0, Landroid/graphics/BitmapFactory$Options;

    invoke-direct {v0}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    const/4 v1, 0x1

    .line 14
    iput-boolean v1, v0, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 15
    new-instance v2, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v2}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 16
    sget-object v3, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    const/16 v4, 0x64

    invoke-virtual {p0, v3, v4, v2}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 17
    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p0

    .line 18
    array-length v2, p0

    const/4 v3, 0x0

    invoke-static {p0, v3, v2, v0}, Landroid/graphics/BitmapFactory;->decodeByteArray([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 19
    iget v2, v0, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 20
    iget v4, v0, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 21
    iput-boolean v3, v0, Landroid/graphics/BitmapFactory$Options;->inDither:Z

    .line 22
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    iput-object v5, v0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 23
    iput v1, v0, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    if-eqz v2, :cond_0

    if-eqz v4, :cond_0

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    .line 24
    div-int/2addr v2, p1

    div-int/2addr v4, p2

    add-int/2addr v2, v4

    div-int/lit8 v2, v2, 0x2

    .line 25
    iput v2, v0, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 26
    :cond_0
    iput-boolean v3, v0, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 27
    array-length p1, p0

    invoke-static {p0, v3, p1, v0}, Landroid/graphics/BitmapFactory;->decodeByteArray([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    move-result-object p0

    return-object p0
.end method

.method public static scaleByOptions(Ljava/lang/String;II)Landroid/graphics/Bitmap;
    .locals 6

    .line 1
    new-instance v0, Landroid/graphics/BitmapFactory$Options;

    invoke-direct {v0}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    const/4 v1, 0x1

    .line 2
    iput-boolean v1, v0, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 3
    invoke-static {p0, v0}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 4
    iget v2, v0, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 5
    iget v3, v0, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    const/4 v4, 0x0

    .line 6
    iput-boolean v4, v0, Landroid/graphics/BitmapFactory$Options;->inDither:Z

    .line 7
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    iput-object v5, v0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 8
    iput v1, v0, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    if-eqz v2, :cond_0

    if-eqz v3, :cond_0

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    .line 9
    div-int/2addr v2, p1

    div-int/2addr v3, p2

    add-int/2addr v2, v3

    div-int/lit8 v2, v2, 0x2

    .line 10
    iput v2, v0, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 11
    :cond_0
    iput-boolean v4, v0, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 12
    invoke-static {p0, v0}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    move-result-object p0

    return-object p0
.end method

.method public static zoomBitmap(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    .locals 9

    .line 1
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
    new-instance v7, Landroid/graphics/Matrix;

    .line 10
    .line 11
    invoke-direct {v7}, Landroid/graphics/Matrix;-><init>()V

    .line 12
    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-le v0, v1, :cond_0

    .line 16
    .line 17
    int-to-float v3, p2

    .line 18
    int-to-float v4, v1

    .line 19
    div-float/2addr v3, v4

    .line 20
    mul-int p1, p1, v1

    .line 21
    .line 22
    div-int/2addr p1, p2

    .line 23
    sub-int p1, v0, p1

    .line 24
    .line 25
    div-int/lit8 p1, p1, 0x2

    .line 26
    .line 27
    int-to-float p1, p1

    .line 28
    move v2, p1

    .line 29
    :goto_0
    move p2, v3

    .line 30
    const/4 p1, 0x0

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    if-ge v0, v1, :cond_1

    .line 33
    .line 34
    int-to-float v3, p1

    .line 35
    int-to-float v4, v0

    .line 36
    div-float/2addr v3, v4

    .line 37
    mul-int p2, p2, v0

    .line 38
    .line 39
    div-int/2addr p2, p1

    .line 40
    sub-int p1, v1, p2

    .line 41
    .line 42
    div-int/lit8 p1, p1, 0x2

    .line 43
    .line 44
    int-to-float p1, p1

    .line 45
    move p2, v3

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    int-to-float p1, p1

    .line 48
    int-to-float p2, v0

    .line 49
    div-float v3, p1, p2

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :goto_1
    invoke-virtual {v7, v3, p2}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 53
    .line 54
    .line 55
    float-to-int v3, v2

    .line 56
    float-to-int v4, p1

    .line 57
    int-to-float p2, v0

    .line 58
    sub-float/2addr p2, v2

    .line 59
    float-to-int v5, p2

    .line 60
    int-to-float p2, v1

    .line 61
    sub-float/2addr p2, p1

    .line 62
    float-to-int v6, p2

    .line 63
    const/4 v8, 0x1

    .line 64
    move-object v2, p0

    .line 65
    :try_start_0
    invoke-static/range {v2 .. v8}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    .line 66
    .line 67
    .line 68
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    return-object p0

    .line 70
    :catch_0
    move-exception p1

    .line 71
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    return-object p0
.end method
