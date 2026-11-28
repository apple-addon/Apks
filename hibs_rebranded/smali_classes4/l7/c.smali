.class public final Ll7/c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll7/c$a;
    }
.end annotation


# static fields
.field public static final a:I = 0x0

.field public static final b:I = 0x1

.field public static final c:I = 0x2

.field public static final d:I = 0x3

.field public static final e:I = 0x4

.field public static final f:I = 0x5

.field public static final g:I = 0x190

.field public static h:I = 0x14

.field public static i:F = 0.3f

.field public static j:I = 0x80


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 5
    .line 6
    const-string v1, "Do not need instantiate!"

    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    throw v0
.end method

.method public static synthetic a()I
    .locals 1

    .line 1
    sget v0, Ll7/c;->h:I

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic b()F
    .locals 1

    .line 1
    sget v0, Ll7/c;->i:F

    .line 2
    .line 3
    return v0
.end method

.method public static synthetic c()I
    .locals 1

    .line 1
    sget v0, Ll7/c;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public static d(Landroid/graphics/Bitmap;I)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-ge v1, v2, :cond_2

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    :goto_1
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-ge v2, v3, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0, v2, v1}, Landroid/graphics/Bitmap;->getPixel(II)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    shr-int/lit8 v4, v3, 0x10

    .line 21
    .line 22
    and-int/lit16 v4, v4, 0xff

    .line 23
    .line 24
    shr-int/lit8 v5, v3, 0x8

    .line 25
    .line 26
    and-int/lit16 v5, v5, 0xff

    .line 27
    .line 28
    and-int/lit16 v3, v3, 0xff

    .line 29
    .line 30
    const v6, 0x3e99999a    # 0.3f

    .line 31
    .line 32
    .line 33
    int-to-float v4, v4

    .line 34
    mul-float v4, v4, v6

    .line 35
    .line 36
    const v6, 0x3f170a3d    # 0.59f

    .line 37
    .line 38
    .line 39
    int-to-float v5, v5

    .line 40
    mul-float v5, v5, v6

    .line 41
    .line 42
    add-float/2addr v4, v5

    .line 43
    const v5, 0x3de147ae    # 0.11f

    .line 44
    .line 45
    .line 46
    int-to-float v3, v3

    .line 47
    mul-float v3, v3, v5

    .line 48
    .line 49
    add-float/2addr v4, v3

    .line 50
    int-to-float v3, p1

    .line 51
    cmpl-float v3, v4, v3

    .line 52
    .line 53
    if-lez v3, :cond_0

    .line 54
    .line 55
    const/4 v3, -0x1

    .line 56
    goto :goto_2

    .line 57
    :cond_0
    const/high16 v3, -0x1000000

    .line 58
    .line 59
    :goto_2
    invoke-virtual {p0, v2, v1, v3}, Landroid/graphics/Bitmap;->setPixel(III)V

    .line 60
    .line 61
    .line 62
    add-int/lit8 v2, v2, 0x1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    return-void
.end method

.method public static e(Ljava/lang/String;IIFIILandroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    const/4 v8, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move v5, p5

    .line 8
    move-object v6, p6

    .line 9
    move/from16 v7, p7

    .line 10
    .line 11
    invoke-static/range {v0 .. v8}, Ll7/c;->f(Ljava/lang/String;IIFIILandroid/graphics/Bitmap;ZZ)Landroid/graphics/Bitmap;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public static f(Ljava/lang/String;IIFIILandroid/graphics/Bitmap;ZZ)Landroid/graphics/Bitmap;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    const/4 v9, 0x0

    .line 2
    sget v10, Ll7/c;->j:I

    .line 3
    .line 4
    move-object v0, p0

    .line 5
    move v1, p1

    .line 6
    move v2, p2

    .line 7
    move v3, p3

    .line 8
    move v4, p4

    .line 9
    move/from16 v5, p5

    .line 10
    .line 11
    move-object/from16 v6, p6

    .line 12
    .line 13
    move/from16 v7, p7

    .line 14
    .line 15
    move/from16 v8, p8

    .line 16
    .line 17
    invoke-static/range {v0 .. v10}, Ll7/c;->h(Ljava/lang/String;IIFIILandroid/graphics/Bitmap;ZZZI)Landroid/graphics/Bitmap;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public static g(Ljava/lang/String;IIFIILandroid/graphics/Bitmap;ZZZ)Landroid/graphics/Bitmap;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    sget v10, Ll7/c;->j:I

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move v1, p1

    .line 5
    move v2, p2

    .line 6
    move v3, p3

    .line 7
    move v4, p4

    .line 8
    move/from16 v5, p5

    .line 9
    .line 10
    move-object/from16 v6, p6

    .line 11
    .line 12
    move/from16 v7, p7

    .line 13
    .line 14
    move/from16 v8, p8

    .line 15
    .line 16
    move/from16 v9, p9

    .line 17
    .line 18
    invoke-static/range {v0 .. v10}, Ll7/c;->h(Ljava/lang/String;IIFIILandroid/graphics/Bitmap;ZZZI)Landroid/graphics/Bitmap;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public static h(Ljava/lang/String;IIFIILandroid/graphics/Bitmap;ZZZI)Landroid/graphics/Bitmap;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_5

    .line 6
    .line 7
    if-ltz p1, :cond_4

    .line 8
    .line 9
    if-ltz p2, :cond_3

    .line 10
    .line 11
    mul-int/lit8 v0, p2, 0x2

    .line 12
    .line 13
    sub-int v1, p1, v0

    .line 14
    .line 15
    if-lez v1, :cond_2

    .line 16
    .line 17
    invoke-static {p0}, Ll7/c;->p(Ljava/lang/String;)Lcom/google/zxing/qrcode/encoder/ByteMatrix;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lcom/google/zxing/qrcode/encoder/ByteMatrix;->getWidth()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-lt v1, v2, :cond_1

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    cmpg-float v2, p3, v2

    .line 29
    .line 30
    if-ltz v2, :cond_0

    .line 31
    .line 32
    const/high16 v2, 0x3f800000    # 1.0f

    .line 33
    .line 34
    cmpl-float v2, p3, v2

    .line 35
    .line 36
    if-gtz v2, :cond_0

    .line 37
    .line 38
    move v2, p2

    .line 39
    move v3, p3

    .line 40
    move v4, p4

    .line 41
    move/from16 v5, p5

    .line 42
    .line 43
    move-object/from16 v6, p6

    .line 44
    .line 45
    move/from16 v7, p7

    .line 46
    .line 47
    move/from16 v8, p8

    .line 48
    .line 49
    move/from16 v9, p9

    .line 50
    .line 51
    move/from16 v10, p10

    .line 52
    .line 53
    invoke-static/range {v0 .. v10}, Ll7/c;->x(Lcom/google/zxing/qrcode/encoder/ByteMatrix;IIFIILandroid/graphics/Bitmap;ZZZI)Landroid/graphics/Bitmap;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    return-object v0

    .line 58
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 59
    .line 60
    const-string v1, "Error: an illegal data dot scale is given. (dataDotScale < 0 || dataDotScale > 1)"

    .line 61
    .line 62
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw v0

    .line 66
    :cond_1
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 67
    .line 68
    new-instance v2, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string v3, "Error: there is no space left for the QRCode. (size - 2 * margin < "

    .line 74
    .line 75
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Lcom/google/zxing/qrcode/encoder/ByteMatrix;->getWidth()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string v0, ")"

    .line 86
    .line 87
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    throw v1

    .line 98
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 99
    .line 100
    const-string v1, "Error: there is no space left for the QRCode. (size - 2 * margin <= 0)"

    .line 101
    .line 102
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    throw v0

    .line 106
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 107
    .line 108
    const-string v1, "Error: a negative margin is given. (margin < 0)"

    .line 109
    .line 110
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw v0

    .line 114
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 115
    .line 116
    const-string v1, "Error: a negative size is given. (size < 0)"

    .line 117
    .line 118
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw v0

    .line 122
    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 123
    .line 124
    const-string v1, "Error: contents is empty. (contents.isEmpty())"

    .line 125
    .line 126
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    throw v0
.end method

.method public static i(Ljava/lang/String;IIFLandroid/graphics/Bitmap;ZZ)Landroid/graphics/Bitmap;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    const/4 v8, 0x1

    .line 2
    sget v10, Ll7/c;->j:I

    .line 3
    .line 4
    const/high16 v4, -0x1000000

    .line 5
    .line 6
    const/4 v5, -0x1

    .line 7
    move-object v0, p0

    .line 8
    move v1, p1

    .line 9
    move v2, p2

    .line 10
    move v3, p3

    .line 11
    move-object v6, p4

    .line 12
    move/from16 v7, p5

    .line 13
    .line 14
    move/from16 v9, p6

    .line 15
    .line 16
    invoke-static/range {v0 .. v10}, Ll7/c;->h(Ljava/lang/String;IIFIILandroid/graphics/Bitmap;ZZZI)Landroid/graphics/Bitmap;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public static j(Ljava/lang/String;IIFLandroid/graphics/Bitmap;ZZI)Landroid/graphics/Bitmap;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    const/4 v5, -0x1

    .line 2
    const/4 v8, 0x1

    .line 3
    const/high16 v4, -0x1000000

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    move v1, p1

    .line 7
    move v2, p2

    .line 8
    move v3, p3

    .line 9
    move-object v6, p4

    .line 10
    move/from16 v7, p5

    .line 11
    .line 12
    move/from16 v9, p6

    .line 13
    .line 14
    move/from16 v10, p7

    .line 15
    .line 16
    invoke-static/range {v0 .. v10}, Ll7/c;->h(Ljava/lang/String;IIFIILandroid/graphics/Bitmap;ZZZI)Landroid/graphics/Bitmap;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public static k(Ljava/lang/String;IIII)Landroid/graphics/Bitmap;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    sget v3, Ll7/c;->i:F

    .line 2
    .line 3
    const/4 v7, 0x1

    .line 4
    const/4 v8, 0x1

    .line 5
    const/4 v6, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move v1, p1

    .line 8
    move v2, p2

    .line 9
    move v4, p3

    .line 10
    move v5, p4

    .line 11
    invoke-static/range {v0 .. v8}, Ll7/c;->f(Ljava/lang/String;IIFIILandroid/graphics/Bitmap;ZZ)Landroid/graphics/Bitmap;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static l(Ljava/lang/String;IIIILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    sget v3, Ll7/c;->i:F

    .line 2
    .line 3
    const/4 v7, 0x1

    .line 4
    const/4 v8, 0x1

    .line 5
    move-object v0, p0

    .line 6
    move v1, p1

    .line 7
    move v2, p2

    .line 8
    move v4, p3

    .line 9
    move v5, p4

    .line 10
    move-object v6, p5

    .line 11
    invoke-static/range {v0 .. v8}, Ll7/c;->f(Ljava/lang/String;IIFIILandroid/graphics/Bitmap;ZZ)Landroid/graphics/Bitmap;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static m(Ljava/lang/String;IIIILandroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalArgumentException;
        }
    .end annotation

    .line 1
    sget v3, Ll7/c;->i:F

    .line 2
    .line 3
    const/4 v8, 0x1

    .line 4
    move-object v0, p0

    .line 5
    move v1, p1

    .line 6
    move v2, p2

    .line 7
    move v4, p3

    .line 8
    move v5, p4

    .line 9
    move-object v6, p5

    .line 10
    move v7, p6

    .line 11
    invoke-static/range {v0 .. v8}, Ll7/c;->f(Ljava/lang/String;IIFIILandroid/graphics/Bitmap;ZZ)Landroid/graphics/Bitmap;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static n(Ljava/lang/String;IILandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 9

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result p3

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p3, :cond_0

    .line 7
    .line 8
    return-object v0

    .line 9
    :cond_0
    :try_start_0
    new-instance v6, Ljava/util/Hashtable;

    .line 10
    .line 11
    invoke-direct {v6}, Ljava/util/Hashtable;-><init>()V

    .line 12
    .line 13
    .line 14
    sget-object p3, Lcom/google/zxing/EncodeHintType;->CHARACTER_SET:Lcom/google/zxing/EncodeHintType;

    .line 15
    .line 16
    const-string v1, "utf-8"

    .line 17
    .line 18
    invoke-virtual {v6, p3, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    sget-object p3, Lcom/google/zxing/EncodeHintType;->ERROR_CORRECTION:Lcom/google/zxing/EncodeHintType;

    .line 22
    .line 23
    sget-object v1, Lcom/google/zxing/qrcode/decoder/ErrorCorrectionLevel;->M:Lcom/google/zxing/qrcode/decoder/ErrorCorrectionLevel;

    .line 24
    .line 25
    invoke-virtual {v6, p3, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    sget-object p3, Lcom/google/zxing/EncodeHintType;->MARGIN:Lcom/google/zxing/EncodeHintType;

    .line 29
    .line 30
    const/4 v7, 0x1

    .line 31
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v6, p3, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    new-instance v1, Lcom/google/zxing/qrcode/QRCodeWriter;

    .line 39
    .line 40
    invoke-direct {v1}, Lcom/google/zxing/qrcode/QRCodeWriter;-><init>()V

    .line 41
    .line 42
    .line 43
    sget-object v3, Lcom/google/zxing/BarcodeFormat;->QR_CODE:Lcom/google/zxing/BarcodeFormat;

    .line 44
    .line 45
    move-object v2, p0

    .line 46
    move v4, p1

    .line 47
    move v5, p2

    .line 48
    invoke-virtual/range {v1 .. v6}, Lcom/google/zxing/qrcode/QRCodeWriter;->encode(Ljava/lang/String;Lcom/google/zxing/BarcodeFormat;IILjava/util/Map;)Lcom/google/zxing/common/BitMatrix;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-static {p0, v7}, Ll7/c;->z(Lcom/google/zxing/common/BitMatrix;I)Lcom/google/zxing/common/BitMatrix;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-virtual {p0}, Lcom/google/zxing/common/BitMatrix;->getWidth()I

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    invoke-virtual {p0}, Lcom/google/zxing/common/BitMatrix;->getHeight()I

    .line 61
    .line 62
    .line 63
    move-result v8

    .line 64
    div-int/lit8 p1, v7, 0x2

    .line 65
    .line 66
    div-int/lit8 p2, v8, 0x2

    .line 67
    .line 68
    mul-int p3, v7, v8

    .line 69
    .line 70
    new-array v2, p3, [I
    :try_end_0
    .catch Lcom/google/zxing/WriterException; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    .line 72
    const/4 p3, 0x0

    .line 73
    const/4 v1, 0x0

    .line 74
    :goto_0
    if-ge v1, v8, :cond_5

    .line 75
    .line 76
    const/4 v3, 0x0

    .line 77
    :goto_1
    if-ge v3, v7, :cond_4

    .line 78
    .line 79
    if-lt v3, p1, :cond_2

    .line 80
    .line 81
    if-ge v3, p1, :cond_2

    .line 82
    .line 83
    if-lt v1, p2, :cond_2

    .line 84
    .line 85
    if-lt v1, p2, :cond_1

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_1
    throw v0

    .line 89
    :cond_2
    :goto_2
    :try_start_1
    invoke-virtual {p0, v3, v1}, Lcom/google/zxing/common/BitMatrix;->get(II)Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-eqz v4, :cond_3

    .line 94
    .line 95
    mul-int v4, v1, v7

    .line 96
    .line 97
    add-int/2addr v4, v3

    .line 98
    const/high16 v5, -0x1000000

    .line 99
    .line 100
    aput v5, v2, v4

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :catch_0
    move-exception p0

    .line 104
    goto :goto_4

    .line 105
    :cond_3
    mul-int v4, v1, v7

    .line 106
    .line 107
    add-int/2addr v4, v3

    .line 108
    const/4 v5, -0x1

    .line 109
    aput v5, v2, v4

    .line 110
    .line 111
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_5
    sget-object p0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 118
    .line 119
    invoke-static {v7, v8, p0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    const/4 v5, 0x0

    .line 124
    const/4 v6, 0x0

    .line 125
    const/4 v3, 0x0

    .line 126
    move-object v1, p0

    .line 127
    move v4, v7

    .line 128
    invoke-virtual/range {v1 .. v8}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V
    :try_end_1
    .catch Lcom/google/zxing/WriterException; {:try_start_1 .. :try_end_1} :catch_0

    .line 129
    .line 130
    .line 131
    return-object p0

    .line 132
    :goto_4
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 133
    .line 134
    .line 135
    return-object v0
.end method

.method public static o(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    invoke-static {p0, p1, p2, v0}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static p(Ljava/lang/String;)Lcom/google/zxing/qrcode/encoder/ByteMatrix;
    .locals 8

    .line 1
    :try_start_0
    sget-object v0, Lcom/google/zxing/qrcode/decoder/ErrorCorrectionLevel;->H:Lcom/google/zxing/qrcode/decoder/ErrorCorrectionLevel;

    .line 2
    .line 3
    invoke-static {p0, v0}, Ll7/c;->r(Ljava/lang/String;Lcom/google/zxing/qrcode/decoder/ErrorCorrectionLevel;)Lcom/google/zxing/qrcode/encoder/QRCode;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/google/zxing/qrcode/encoder/QRCode;->getVersion()Lcom/google/zxing/qrcode/decoder/Version;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/google/zxing/qrcode/decoder/Version;->getAlignmentPatternCenters()[I

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0}, Lcom/google/zxing/qrcode/encoder/QRCode;->getMatrix()Lcom/google/zxing/qrcode/encoder/ByteMatrix;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0}, Lcom/google/zxing/qrcode/encoder/ByteMatrix;->getWidth()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    :goto_0
    if-ge v3, v1, :cond_8

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    :goto_1
    if-ge v4, v1, :cond_7

    .line 29
    .line 30
    const/4 v5, 0x1

    .line 31
    invoke-static {v4, v3, v0, v5}, Ll7/c;->t(II[IZ)Z

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    const/4 v7, 0x5

    .line 36
    if-eqz v6, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0, v4, v3}, Lcom/google/zxing/qrcode/encoder/ByteMatrix;->get(II)B

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_0

    .line 43
    .line 44
    const/4 v5, 0x3

    .line 45
    invoke-virtual {p0, v4, v3, v5}, Lcom/google/zxing/qrcode/encoder/ByteMatrix;->set(III)V

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :catch_0
    move-exception p0

    .line 50
    goto :goto_3

    .line 51
    :cond_0
    invoke-virtual {p0, v4, v3, v7}, Lcom/google/zxing/qrcode/encoder/ByteMatrix;->set(III)V

    .line 52
    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_1
    invoke-static {v4, v3, v1, v5}, Ll7/c;->u(IIIZ)Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_3

    .line 60
    .line 61
    invoke-virtual {p0, v4, v3}, Lcom/google/zxing/qrcode/encoder/ByteMatrix;->get(II)B

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-eqz v5, :cond_2

    .line 66
    .line 67
    const/4 v5, 0x2

    .line 68
    invoke-virtual {p0, v4, v3, v5}, Lcom/google/zxing/qrcode/encoder/ByteMatrix;->set(III)V

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_2
    invoke-virtual {p0, v4, v3, v7}, Lcom/google/zxing/qrcode/encoder/ByteMatrix;->set(III)V

    .line 73
    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    invoke-static {v4, v3, v1}, Ll7/c;->v(III)Z

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    if-eqz v5, :cond_5

    .line 81
    .line 82
    invoke-virtual {p0, v4, v3}, Lcom/google/zxing/qrcode/encoder/ByteMatrix;->get(II)B

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    if-eqz v5, :cond_4

    .line 87
    .line 88
    const/4 v5, 0x4

    .line 89
    invoke-virtual {p0, v4, v3, v5}, Lcom/google/zxing/qrcode/encoder/ByteMatrix;->set(III)V

    .line 90
    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    invoke-virtual {p0, v4, v3, v7}, Lcom/google/zxing/qrcode/encoder/ByteMatrix;->set(III)V

    .line 94
    .line 95
    .line 96
    :cond_5
    :goto_2
    invoke-static {v4, v3, v1, v2}, Ll7/c;->u(IIIZ)Z

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-eqz v5, :cond_6

    .line 101
    .line 102
    invoke-virtual {p0, v4, v3}, Lcom/google/zxing/qrcode/encoder/ByteMatrix;->get(II)B

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    if-nez v5, :cond_6

    .line 107
    .line 108
    invoke-virtual {p0, v4, v3, v7}, Lcom/google/zxing/qrcode/encoder/ByteMatrix;->set(III)V
    :try_end_0
    .catch Lcom/google/zxing/WriterException; {:try_start_0 .. :try_end_0} :catch_0

    .line 109
    .line 110
    .line 111
    :cond_6
    add-int/lit8 v4, v4, 0x1

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_7
    add-int/lit8 v3, v3, 0x1

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_8
    return-object p0

    .line 118
    :goto_3
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 119
    .line 120
    .line 121
    const/4 p0, 0x0

    .line 122
    return-object p0
.end method

.method public static q(Landroid/graphics/Bitmap;)I
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x8

    .line 3
    .line 4
    invoke-static {p0, v1, v1, v0}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v6, 0x0

    .line 14
    :goto_0
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 15
    .line 16
    .line 17
    move-result v7

    .line 18
    const/16 v8, 0xff

    .line 19
    .line 20
    if-ge v2, v7, :cond_3

    .line 21
    .line 22
    const/4 v7, 0x0

    .line 23
    :goto_1
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 24
    .line 25
    .line 26
    move-result v9

    .line 27
    if-ge v7, v9, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0, v7, v2}, Landroid/graphics/Bitmap;->getPixel(II)I

    .line 30
    .line 31
    .line 32
    move-result v9

    .line 33
    shr-int/lit8 v10, v9, 0x10

    .line 34
    .line 35
    and-int/2addr v10, v8

    .line 36
    shr-int/lit8 v11, v9, 0x8

    .line 37
    .line 38
    and-int/2addr v11, v8

    .line 39
    and-int/2addr v9, v8

    .line 40
    const/16 v12, 0xc8

    .line 41
    .line 42
    if-gt v10, v12, :cond_1

    .line 43
    .line 44
    if-gt v11, v12, :cond_1

    .line 45
    .line 46
    if-le v9, v12, :cond_0

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_0
    add-int/2addr v3, v10

    .line 50
    add-int/2addr v5, v11

    .line 51
    add-int/2addr v6, v9

    .line 52
    add-int/lit8 v4, v4, 0x1

    .line 53
    .line 54
    :cond_1
    :goto_2
    add-int/lit8 v7, v7, 0x1

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->recycle()V

    .line 61
    .line 62
    .line 63
    div-int/2addr v3, v4

    .line 64
    invoke-static {v8, v3}, Ljava/lang/Math;->min(II)I

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    invoke-static {v0, p0}, Ljava/lang/Math;->max(II)I

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    div-int/2addr v5, v4

    .line 73
    invoke-static {v8, v5}, Ljava/lang/Math;->min(II)I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    div-int/2addr v6, v4

    .line 82
    invoke-static {v8, v6}, Ljava/lang/Math;->min(II)I

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    const/high16 v3, -0x1000000

    .line 91
    .line 92
    shl-int/lit8 p0, p0, 0x10

    .line 93
    .line 94
    or-int/2addr p0, v3

    .line 95
    shl-int/lit8 v1, v2, 0x8

    .line 96
    .line 97
    or-int/2addr p0, v1

    .line 98
    or-int/2addr p0, v0

    .line 99
    return p0
.end method

.method public static r(Ljava/lang/String;Lcom/google/zxing/qrcode/decoder/ErrorCorrectionLevel;)Lcom/google/zxing/qrcode/encoder/QRCode;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/zxing/WriterException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/google/zxing/EncodeHintType;->ERROR_CORRECTION:Lcom/google/zxing/EncodeHintType;

    .line 13
    .line 14
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    invoke-static {p0, p1, v0}, Lcom/google/zxing/qrcode/encoder/Encoder;->encode(Ljava/lang/String;Lcom/google/zxing/qrcode/decoder/ErrorCorrectionLevel;Ljava/util/Map;)Lcom/google/zxing/qrcode/encoder/QRCode;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 23
    .line 24
    const-string p1, "Found empty contents"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0
.end method

.method public static s(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;
    .locals 7

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance v5, Landroid/graphics/Matrix;

    .line 6
    .line 7
    invoke-direct {v5}, Landroid/graphics/Matrix;-><init>()V

    .line 8
    .line 9
    .line 10
    int-to-float p1, p1

    .line 11
    const/high16 v0, 0x3f800000    # 1.0f

    .line 12
    .line 13
    mul-float p1, p1, v0

    .line 14
    .line 15
    const/high16 v1, 0x40a00000    # 5.0f

    .line 16
    .line 17
    div-float/2addr p1, v1

    .line 18
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    int-to-float v2, v2

    .line 23
    div-float/2addr p1, v2

    .line 24
    int-to-float p2, p2

    .line 25
    mul-float p2, p2, v0

    .line 26
    .line 27
    div-float/2addr p2, v1

    .line 28
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    int-to-float v0, v0

    .line 33
    div-float/2addr p2, v0

    .line 34
    invoke-static {p1, p2}, Ljava/lang/Math;->min(FF)F

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    invoke-virtual {v5, p1, p1}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    const/4 v6, 0x0

    .line 50
    const/4 v1, 0x0

    .line 51
    const/4 v2, 0x0

    .line 52
    move-object v0, p0

    .line 53
    invoke-static/range {v0 .. v6}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0
.end method

.method public static t(II[IZ)Z
    .locals 10

    .line 1
    array-length v0, p2

    .line 2
    const/4 v1, 0x0

    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return v1

    .line 6
    :cond_0
    array-length v0, p2

    .line 7
    const/4 v2, 0x1

    .line 8
    sub-int/2addr v0, v2

    .line 9
    aget v0, p2, v0

    .line 10
    .line 11
    array-length v3, p2

    .line 12
    const/4 v4, 0x0

    .line 13
    :goto_0
    if-ge v4, v3, :cond_7

    .line 14
    .line 15
    aget v5, p2, v4

    .line 16
    .line 17
    array-length v6, p2

    .line 18
    const/4 v7, 0x0

    .line 19
    :goto_1
    if-ge v7, v6, :cond_6

    .line 20
    .line 21
    aget v8, p2, v7

    .line 22
    .line 23
    const/4 v9, 0x6

    .line 24
    if-eqz p3, :cond_1

    .line 25
    .line 26
    if-eq v8, v9, :cond_1

    .line 27
    .line 28
    if-eq v5, v9, :cond_1

    .line 29
    .line 30
    if-eq v8, v0, :cond_1

    .line 31
    .line 32
    if-eq v5, v0, :cond_1

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_1
    if-ne v8, v9, :cond_2

    .line 36
    .line 37
    if-eq v5, v9, :cond_5

    .line 38
    .line 39
    :cond_2
    if-ne v8, v9, :cond_3

    .line 40
    .line 41
    if-eq v5, v0, :cond_5

    .line 42
    .line 43
    :cond_3
    if-ne v5, v9, :cond_4

    .line 44
    .line 45
    if-ne v8, v0, :cond_4

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_4
    add-int/lit8 v9, v8, -0x2

    .line 49
    .line 50
    if-lt p0, v9, :cond_5

    .line 51
    .line 52
    add-int/lit8 v8, v8, 0x2

    .line 53
    .line 54
    if-gt p0, v8, :cond_5

    .line 55
    .line 56
    add-int/lit8 v8, v5, -0x2

    .line 57
    .line 58
    if-lt p1, v8, :cond_5

    .line 59
    .line 60
    add-int/lit8 v8, v5, 0x2

    .line 61
    .line 62
    if-gt p1, v8, :cond_5

    .line 63
    .line 64
    return v2

    .line 65
    :cond_5
    :goto_2
    add-int/lit8 v7, v7, 0x1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_6
    add-int/lit8 v4, v4, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_7
    return v1
.end method

.method public static u(IIIZ)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x7

    .line 4
    if-eqz p3, :cond_3

    .line 5
    .line 6
    if-ge p0, v2, :cond_0

    .line 7
    .line 8
    if-lt p1, v2, :cond_1

    .line 9
    .line 10
    add-int/lit8 p3, p2, -0x7

    .line 11
    .line 12
    if-ge p1, p3, :cond_1

    .line 13
    .line 14
    :cond_0
    sub-int/2addr p2, v2

    .line 15
    if-lt p0, p2, :cond_2

    .line 16
    .line 17
    if-ge p1, v2, :cond_2

    .line 18
    .line 19
    :cond_1
    const/4 v0, 0x1

    .line 20
    :cond_2
    return v0

    .line 21
    :cond_3
    if-gt p0, v2, :cond_4

    .line 22
    .line 23
    if-le p1, v2, :cond_5

    .line 24
    .line 25
    add-int/lit8 p3, p2, -0x8

    .line 26
    .line 27
    if-ge p1, p3, :cond_5

    .line 28
    .line 29
    :cond_4
    add-int/lit8 p2, p2, -0x8

    .line 30
    .line 31
    if-lt p0, p2, :cond_6

    .line 32
    .line 33
    if-gt p1, v2, :cond_6

    .line 34
    .line 35
    :cond_5
    const/4 v0, 0x1

    .line 36
    :cond_6
    return v0
.end method

.method public static v(III)Z
    .locals 3

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    if-ne p1, v1, :cond_0

    .line 5
    .line 6
    if-lt p0, v0, :cond_0

    .line 7
    .line 8
    add-int/lit8 v2, p2, -0x8

    .line 9
    .line 10
    if-lt p0, v2, :cond_1

    .line 11
    .line 12
    :cond_0
    if-ne p0, v1, :cond_2

    .line 13
    .line 14
    if-lt p1, v0, :cond_2

    .line 15
    .line 16
    sub-int/2addr p2, v0

    .line 17
    if-ge p1, p2, :cond_2

    .line 18
    .line 19
    :cond_1
    const/4 p0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_2
    const/4 p0, 0x0

    .line 22
    :goto_0
    return p0
.end method

.method public static w(Ljava/lang/String;)Ll7/c$a;
    .locals 1

    .line 1
    new-instance v0, Ll7/c$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ll7/c$a;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static x(Lcom/google/zxing/qrcode/encoder/ByteMatrix;IIFIILandroid/graphics/Bitmap;ZZZI)Landroid/graphics/Bitmap;
    .locals 18

    .line 1
    move/from16 v0, p1

    move/from16 v1, p2

    move-object/from16 v2, p6

    move/from16 v3, p10

    .line 2
    invoke-virtual/range {p0 .. p0}, Lcom/google/zxing/qrcode/encoder/ByteMatrix;->getWidth()I

    move-result v4

    int-to-float v5, v0

    int-to-float v4, v4

    div-float/2addr v5, v4

    if-eqz p7, :cond_0

    const/4 v6, 0x0

    goto :goto_0

    :cond_0
    mul-int/lit8 v6, v1, 0x2

    :goto_0
    add-int/2addr v6, v0

    if-eqz p7, :cond_1

    const/4 v7, 0x0

    goto :goto_1

    :cond_1
    mul-int/lit8 v7, v1, 0x2

    :goto_1
    add-int/2addr v7, v0

    .line 3
    sget-object v8, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 4
    invoke-static {v6, v7, v8}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v6

    if-eqz v2, :cond_2

    .line 5
    invoke-static {v2, v6}, Ll7/c;->y(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V

    :cond_2
    mul-int/lit8 v7, v1, 0x2

    add-int/2addr v0, v7

    .line 6
    invoke-static {v0, v0, v8}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    if-eqz p8, :cond_3

    if-eqz v2, :cond_3

    .line 7
    invoke-static/range {p6 .. p6}, Ll7/c;->q(Landroid/graphics/Bitmap;)I

    move-result v7

    goto :goto_2

    :cond_3
    move/from16 v7, p4

    :goto_2
    const/4 v8, -0x1

    const/16 v9, 0xff

    if-eqz p9, :cond_5

    if-eqz v2, :cond_5

    .line 8
    sget v2, Ll7/c;->j:I

    if-lez v3, :cond_4

    if-ge v3, v9, :cond_4

    move v2, v3

    .line 9
    :cond_4
    invoke-static {v6, v2}, Ll7/c;->d(Landroid/graphics/Bitmap;I)V

    const/high16 v7, -0x1000000

    const/4 v2, -0x1

    goto :goto_3

    :cond_5
    move/from16 v2, p5

    .line 10
    :goto_3
    new-instance v3, Landroid/graphics/Paint;

    invoke-direct {v3}, Landroid/graphics/Paint;-><init>()V

    .line 11
    new-instance v10, Landroid/graphics/Paint;

    invoke-direct {v10}, Landroid/graphics/Paint;-><init>()V

    .line 12
    invoke-virtual {v10, v7}, Landroid/graphics/Paint;->setColor(I)V

    const/4 v7, 0x1

    .line 13
    invoke-virtual {v10, v7}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 14
    new-instance v11, Landroid/graphics/Paint;

    invoke-direct {v11}, Landroid/graphics/Paint;-><init>()V

    .line 15
    invoke-virtual {v11, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 16
    invoke-virtual {v11, v7}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 17
    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    const/16 v12, 0x78

    .line 18
    invoke-static {v12, v9, v9, v9}, Landroid/graphics/Color;->argb(IIII)I

    move-result v9

    invoke-virtual {v2, v9}, Landroid/graphics/Paint;->setColor(I)V

    .line 19
    invoke-virtual {v2, v7}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 20
    new-instance v9, Landroid/graphics/Canvas;

    invoke-direct {v9, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 21
    invoke-virtual {v9, v8}, Landroid/graphics/Canvas;->drawColor(I)V

    const/4 v8, 0x0

    if-eqz p7, :cond_6

    int-to-float v12, v1

    goto :goto_4

    :cond_6
    const/4 v12, 0x0

    :goto_4
    if-eqz p7, :cond_7

    int-to-float v8, v1

    .line 22
    :cond_7
    invoke-virtual {v9, v6, v12, v8, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    const/4 v3, 0x0

    .line 23
    :goto_5
    invoke-virtual/range {p0 .. p0}, Lcom/google/zxing/qrcode/encoder/ByteMatrix;->getHeight()I

    move-result v6

    if-ge v3, v6, :cond_d

    .line 24
    const-string v6, ""

    const/4 v8, 0x0

    :goto_6
    invoke-virtual/range {p0 .. p0}, Lcom/google/zxing/qrcode/encoder/ByteMatrix;->getWidth()I

    move-result v12

    if-ge v8, v12, :cond_c

    move-object/from16 v12, p0

    .line 25
    invoke-virtual {v12, v8, v3}, Lcom/google/zxing/qrcode/encoder/ByteMatrix;->get(II)B

    move-result v13

    const/high16 v14, 0x3f000000    # 0.5f

    const/high16 v15, 0x3f800000    # 1.0f

    if-eqz v13, :cond_b

    if-eq v13, v7, :cond_a

    const/4 v14, 0x2

    if-eq v13, v14, :cond_9

    const/4 v14, 0x3

    if-eq v13, v14, :cond_9

    const/4 v14, 0x4

    if-eq v13, v14, :cond_9

    const/4 v14, 0x5

    if-eq v13, v14, :cond_8

    goto/16 :goto_8

    :cond_8
    int-to-float v13, v1

    int-to-float v14, v8

    mul-float v16, v14, v5

    add-float v16, v13, v16

    int-to-float v4, v3

    mul-float v17, v4, v5

    add-float v17, v13, v17

    add-float/2addr v14, v15

    mul-float v14, v14, v5

    add-float/2addr v14, v13

    add-float/2addr v4, v15

    mul-float v4, v4, v5

    add-float/2addr v4, v13

    move-object/from16 p4, v9

    move/from16 p5, v16

    move/from16 p6, v17

    move/from16 p7, v14

    move/from16 p8, v4

    move-object/from16 p9, v2

    .line 26
    invoke-virtual/range {p4 .. p9}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 27
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "\uff0b"

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    :goto_7
    move-object v6, v4

    goto/16 :goto_8

    :cond_9
    int-to-float v4, v1

    int-to-float v13, v8

    mul-float v14, v13, v5

    add-float/2addr v14, v4

    int-to-float v7, v3

    mul-float v16, v7, v5

    add-float v16, v4, v16

    add-float/2addr v13, v15

    mul-float v13, v13, v5

    add-float/2addr v13, v4

    add-float/2addr v7, v15

    mul-float v7, v7, v5

    add-float/2addr v4, v7

    move-object/from16 p4, v9

    move/from16 p5, v14

    move/from16 p6, v16

    move/from16 p7, v13

    move/from16 p8, v4

    move-object/from16 p9, v10

    .line 28
    invoke-virtual/range {p4 .. p9}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 29
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "\uff38"

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    goto :goto_7

    :cond_a
    int-to-float v4, v1

    int-to-float v7, v8

    sub-float v13, v15, p3

    mul-float v13, v13, v14

    add-float v16, v7, v13

    mul-float v16, v16, v5

    add-float v16, v4, v16

    int-to-float v14, v3

    add-float/2addr v13, v14

    mul-float v13, v13, v5

    add-float/2addr v13, v4

    add-float v15, p3, v15

    const/high16 v17, 0x3f000000    # 0.5f

    mul-float v15, v15, v17

    add-float/2addr v7, v15

    mul-float v7, v7, v5

    add-float/2addr v7, v4

    add-float/2addr v14, v15

    mul-float v14, v14, v5

    add-float/2addr v4, v14

    move-object/from16 p4, v9

    move/from16 p5, v16

    move/from16 p6, v13

    move/from16 p7, v7

    move/from16 p8, v4

    move-object/from16 p9, v10

    .line 30
    invoke-virtual/range {p4 .. p9}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 31
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "\u3007"

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    goto :goto_7

    :cond_b
    int-to-float v4, v1

    int-to-float v7, v8

    sub-float v13, v15, p3

    const/high16 v14, 0x3f000000    # 0.5f

    mul-float v13, v13, v14

    add-float v16, v7, v13

    mul-float v16, v16, v5

    add-float v16, v4, v16

    int-to-float v14, v3

    add-float/2addr v13, v14

    mul-float v13, v13, v5

    add-float/2addr v13, v4

    add-float v15, p3, v15

    const/high16 v17, 0x3f000000    # 0.5f

    mul-float v15, v15, v17

    add-float/2addr v7, v15

    mul-float v7, v7, v5

    add-float/2addr v7, v4

    add-float/2addr v14, v15

    mul-float v14, v14, v5

    add-float/2addr v4, v14

    move-object/from16 p4, v9

    move/from16 p5, v16

    move/from16 p6, v13

    move/from16 p7, v7

    move/from16 p8, v4

    move-object/from16 p9, v11

    .line 32
    invoke-virtual/range {p4 .. p9}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 33
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "\u3000"

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    goto/16 :goto_7

    :goto_8
    add-int/lit8 v8, v8, 0x1

    const/4 v7, 0x1

    goto/16 :goto_6

    :cond_c
    move-object/from16 v12, p0

    .line 34
    const-string v4, "QR_MAPPING"

    invoke-static {v4, v6}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    add-int/lit8 v3, v3, 0x1

    const/4 v7, 0x1

    goto/16 :goto_5

    :cond_d
    return-object v0
.end method

.method public static y(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V
    .locals 6

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setDither(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    int-to-float v1, v1

    .line 21
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    int-to-float v2, v2

    .line 26
    div-float/2addr v1, v2

    .line 27
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    int-to-float v2, v2

    .line 32
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    int-to-float v3, v3

    .line 37
    div-float/2addr v2, v3

    .line 38
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    int-to-float v3, v3

    .line 43
    const/high16 v4, 0x3f000000    # 0.5f

    .line 44
    .line 45
    mul-float v3, v3, v4

    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    int-to-float v5, v5

    .line 52
    mul-float v5, v5, v4

    .line 53
    .line 54
    new-instance v4, Landroid/graphics/Matrix;

    .line 55
    .line 56
    invoke-direct {v4}, Landroid/graphics/Matrix;-><init>()V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v4, v1, v2, v3, v5}, Landroid/graphics/Matrix;->setScale(FFFF)V

    .line 60
    .line 61
    .line 62
    new-instance v1, Landroid/graphics/Canvas;

    .line 63
    .line 64
    invoke-direct {v1, p1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v4}, Landroid/graphics/Canvas;->setMatrix(Landroid/graphics/Matrix;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    div-int/lit8 p1, p1, 0x2

    .line 75
    .line 76
    int-to-float p1, p1

    .line 77
    sub-float/2addr v3, p1

    .line 78
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    div-int/lit8 p1, p1, 0x2

    .line 83
    .line 84
    int-to-float p1, p1

    .line 85
    sub-float/2addr v5, p1

    .line 86
    invoke-virtual {v1, p0, v3, v5, v0}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method public static z(Lcom/google/zxing/common/BitMatrix;I)Lcom/google/zxing/common/BitMatrix;
    .locals 9

    .line 1
    mul-int/lit8 v0, p1, 0x2

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/google/zxing/common/BitMatrix;->getEnclosingRectangle()[I

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x2

    .line 8
    aget v2, v1, v2

    .line 9
    .line 10
    add-int/2addr v2, v0

    .line 11
    const/4 v3, 0x3

    .line 12
    aget v3, v1, v3

    .line 13
    .line 14
    add-int/2addr v3, v0

    .line 15
    new-instance v0, Lcom/google/zxing/common/BitMatrix;

    .line 16
    .line 17
    invoke-direct {v0, v2, v3}, Lcom/google/zxing/common/BitMatrix;-><init>(II)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/google/zxing/common/BitMatrix;->clear()V

    .line 21
    .line 22
    .line 23
    move v4, p1

    .line 24
    :goto_0
    sub-int v5, v2, p1

    .line 25
    .line 26
    if-ge v4, v5, :cond_2

    .line 27
    .line 28
    move v5, p1

    .line 29
    :goto_1
    sub-int v6, v3, p1

    .line 30
    .line 31
    if-ge v5, v6, :cond_1

    .line 32
    .line 33
    sub-int v6, v4, p1

    .line 34
    .line 35
    const/4 v7, 0x0

    .line 36
    aget v7, v1, v7

    .line 37
    .line 38
    add-int/2addr v6, v7

    .line 39
    sub-int v7, v5, p1

    .line 40
    .line 41
    const/4 v8, 0x1

    .line 42
    aget v8, v1, v8

    .line 43
    .line 44
    add-int/2addr v7, v8

    .line 45
    invoke-virtual {p0, v6, v7}, Lcom/google/zxing/common/BitMatrix;->get(II)Z

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    if-eqz v6, :cond_0

    .line 50
    .line 51
    invoke-virtual {v0, v4, v5}, Lcom/google/zxing/common/BitMatrix;->set(II)V

    .line 52
    .line 53
    .line 54
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    return-object v0
.end method
