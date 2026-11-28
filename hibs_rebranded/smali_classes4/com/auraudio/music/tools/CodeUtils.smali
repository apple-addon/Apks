.class public Lcom/auraudio/music/tools/CodeUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final BASE_PADDING_LEFT:I = 0x14

.field private static final BASE_PADDING_TOP:I = 0x46

.field private static final CHARS:[C

.field private static final DEFAULT_CODE_LENGTH:I = 0x4

.field private static final DEFAULT_COLOR:I = 0x0

.field private static final DEFAULT_FONT_SIZE:I = 0x3c

.field private static final DEFAULT_HEIGHT:I = 0x64

.field private static final DEFAULT_LINE_NUMBER:I = 0x3

.field private static final DEFAULT_WIDTH:I = 0xf0

.field private static final RANGE_PADDING_LEFT:I = 0x1e

.field private static final RANGE_PADDING_TOP:I = 0xf

.field private static mCodeUtils:Lcom/auraudio/music/tools/CodeUtils;


# instance fields
.field private code:Ljava/lang/String;

.field private mBuilder:Ljava/lang/StringBuilder;

.field private mPaddingLeft:I

.field private mPaddingTop:I

.field private mRandom:Ljava/util/Random;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x1a

    .line 2
    .line 3
    new-array v0, v0, [C

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/auraudio/music/tools/CodeUtils;->CHARS:[C

    .line 9
    .line 10
    return-void

    .line 11
    :array_0
    .array-data 2
        0x61s
        0x62s
        0x63s
        0x64s
        0x65s
        0x66s
        0x67s
        0x68s
        0x69s
        0x6as
        0x6bs
        0x6cs
        0x6ds
        0x6es
        0x6fs
        0x70s
        0x71s
        0x72s
        0x73s
        0x74s
        0x75s
        0x76s
        0x77s
        0x78s
        0x79s
        0x7as
    .end array-data
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/tools/CodeUtils;->mBuilder:Ljava/lang/StringBuilder;

    .line 10
    .line 11
    new-instance v0, Ljava/util/Random;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/tools/CodeUtils;->mRandom:Ljava/util/Random;

    .line 17
    .line 18
    return-void
.end method

.method private drawLine(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V
    .locals 12

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/CodeUtils;->randomColor()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/tools/CodeUtils;->mRandom:Ljava/util/Random;

    .line 6
    .line 7
    const/16 v2, 0xf0

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v3, p0, Lcom/auraudio/music/tools/CodeUtils;->mRandom:Ljava/util/Random;

    .line 14
    .line 15
    const/16 v4, 0x64

    .line 16
    .line 17
    invoke-virtual {v3, v4}, Ljava/util/Random;->nextInt(I)I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    iget-object v5, p0, Lcom/auraudio/music/tools/CodeUtils;->mRandom:Ljava/util/Random;

    .line 22
    .line 23
    invoke-virtual {v5, v2}, Ljava/util/Random;->nextInt(I)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    iget-object v5, p0, Lcom/auraudio/music/tools/CodeUtils;->mRandom:Ljava/util/Random;

    .line 28
    .line 29
    invoke-virtual {v5, v4}, Ljava/util/Random;->nextInt(I)I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    const/high16 v5, 0x3f800000    # 1.0f

    .line 34
    .line 35
    invoke-virtual {p2, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 39
    .line 40
    .line 41
    int-to-float v7, v1

    .line 42
    int-to-float v8, v3

    .line 43
    int-to-float v9, v2

    .line 44
    int-to-float v10, v4

    .line 45
    move-object v6, p1

    .line 46
    move-object v11, p2

    .line 47
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/tools/CodeUtils;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/CodeUtils;->mCodeUtils:Lcom/auraudio/music/tools/CodeUtils;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/tools/CodeUtils;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/tools/CodeUtils;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/tools/CodeUtils;->mCodeUtils:Lcom/auraudio/music/tools/CodeUtils;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/tools/CodeUtils;->mCodeUtils:Lcom/auraudio/music/tools/CodeUtils;

    .line 13
    .line 14
    return-object v0
.end method

.method private randomColor()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/CodeUtils;->mBuilder:Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v2, v1}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    :goto_0
    const/4 v0, 0x3

    .line 12
    if-ge v2, v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/tools/CodeUtils;->mRandom:Ljava/util/Random;

    .line 15
    .line 16
    const/16 v1, 0xff

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/4 v3, 0x1

    .line 31
    if-ne v1, v3, :cond_0

    .line 32
    .line 33
    new-instance v1, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v3, "0"

    .line 39
    .line 40
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/tools/CodeUtils;->mBuilder:Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    add-int/lit8 v2, v2, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v1, "#"

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Lcom/auraudio/music/tools/CodeUtils;->mBuilder:Ljava/lang/StringBuilder;

    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    return v0
.end method

.method private randomPadding()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/tools/CodeUtils;->mPaddingLeft:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/tools/CodeUtils;->mRandom:Ljava/util/Random;

    .line 4
    .line 5
    const/16 v2, 0x1e

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    add-int/lit8 v1, v1, 0x14

    .line 12
    .line 13
    add-int/2addr v0, v1

    .line 14
    iput v0, p0, Lcom/auraudio/music/tools/CodeUtils;->mPaddingLeft:I

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/tools/CodeUtils;->mRandom:Ljava/util/Random;

    .line 17
    .line 18
    const/16 v1, 0xf

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    add-int/lit8 v0, v0, 0x46

    .line 25
    .line 26
    iput v0, p0, Lcom/auraudio/music/tools/CodeUtils;->mPaddingTop:I

    .line 27
    .line 28
    return-void
.end method

.method private randomTextStyle(Landroid/graphics/Paint;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/CodeUtils;->randomColor()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/tools/CodeUtils;->mRandom:Ljava/util/Random;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/util/Random;->nextBoolean()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/tools/CodeUtils;->mRandom:Ljava/util/Random;

    .line 18
    .line 19
    const/16 v1, 0xb

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    div-int/lit8 v0, v0, 0xa

    .line 26
    .line 27
    int-to-float v0, v0

    .line 28
    iget-object v1, p0, Lcom/auraudio/music/tools/CodeUtils;->mRandom:Ljava/util/Random;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/util/Random;->nextBoolean()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    neg-float v0, v0

    .line 38
    :goto_0
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setTextSkewX(F)V

    .line 39
    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public createBitmap(Landroid/content/Context;)Landroid/graphics/Bitmap;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/auraudio/music/tools/CodeUtils;->mPaddingLeft:I

    .line 3
    .line 4
    iput v0, p0, Lcom/auraudio/music/tools/CodeUtils;->mPaddingTop:I

    .line 5
    .line 6
    const/16 v1, 0x64

    .line 7
    .line 8
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 9
    .line 10
    const/16 v3, 0xf0

    .line 11
    .line 12
    invoke-static {v3, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    new-instance v2, Landroid/graphics/Canvas;

    .line 17
    .line 18
    invoke-direct {v2, v1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/auraudio/music/tools/CodeUtils;->createCode()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iput-object v3, p0, Lcom/auraudio/music/tools/CodeUtils;->code:Ljava/lang/String;

    .line 26
    .line 27
    new-instance v3, Landroid/graphics/Paint;

    .line 28
    .line 29
    invoke-direct {v3}, Landroid/graphics/Paint;-><init>()V

    .line 30
    .line 31
    .line 32
    const/high16 v4, 0x42700000    # 60.0f

    .line 33
    .line 34
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const v4, 0x7f08030d

    .line 42
    .line 43
    .line 44
    invoke-static {p1, v4}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    const/high16 v4, 0x43700000    # 240.0f

    .line 49
    .line 50
    const/high16 v5, 0x42c80000    # 100.0f

    .line 51
    .line 52
    invoke-virtual {v2, p1, v4, v5, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 53
    .line 54
    .line 55
    const/4 p1, 0x0

    .line 56
    :goto_0
    iget-object v4, p0, Lcom/auraudio/music/tools/CodeUtils;->code:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-ge p1, v4, :cond_0

    .line 63
    .line 64
    invoke-direct {p0, v3}, Lcom/auraudio/music/tools/CodeUtils;->randomTextStyle(Landroid/graphics/Paint;)V

    .line 65
    .line 66
    .line 67
    invoke-direct {p0}, Lcom/auraudio/music/tools/CodeUtils;->randomPadding()V

    .line 68
    .line 69
    .line 70
    new-instance v4, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 73
    .line 74
    .line 75
    iget-object v5, p0, Lcom/auraudio/music/tools/CodeUtils;->code:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v5, p1}, Ljava/lang/String;->charAt(I)C

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    const-string v5, ""

    .line 85
    .line 86
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    iget v5, p0, Lcom/auraudio/music/tools/CodeUtils;->mPaddingLeft:I

    .line 94
    .line 95
    int-to-float v5, v5

    .line 96
    iget v6, p0, Lcom/auraudio/music/tools/CodeUtils;->mPaddingTop:I

    .line 97
    .line 98
    int-to-float v6, v6

    .line 99
    invoke-virtual {v2, v4, v5, v6, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 100
    .line 101
    .line 102
    add-int/lit8 p1, p1, 0x1

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_0
    :goto_1
    const/4 p1, 0x3

    .line 106
    if-ge v0, p1, :cond_1

    .line 107
    .line 108
    invoke-direct {p0, v2, v3}, Lcom/auraudio/music/tools/CodeUtils;->drawLine(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V

    .line 109
    .line 110
    .line 111
    add-int/lit8 v0, v0, 0x1

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_1
    invoke-virtual {v2}, Landroid/graphics/Canvas;->save()I

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2}, Landroid/graphics/Canvas;->restore()V

    .line 118
    .line 119
    .line 120
    return-object v1
.end method

.method public createCode()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/CodeUtils;->mBuilder:Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v2, v1}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    :goto_0
    const/4 v0, 0x4

    .line 12
    if-ge v2, v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/tools/CodeUtils;->mBuilder:Ljava/lang/StringBuilder;

    .line 15
    .line 16
    sget-object v1, Lcom/auraudio/music/tools/CodeUtils;->CHARS:[C

    .line 17
    .line 18
    iget-object v3, p0, Lcom/auraudio/music/tools/CodeUtils;->mRandom:Ljava/util/Random;

    .line 19
    .line 20
    array-length v4, v1

    .line 21
    invoke-virtual {v3, v4}, Ljava/util/Random;->nextInt(I)I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    aget-char v1, v1, v3

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/CodeUtils;->mBuilder:Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0
.end method

.method public getCode()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/CodeUtils;->code:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
