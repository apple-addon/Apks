.class public LP6/c2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final o:[C

.field public static p:LP6/c2; = null

.field public static final q:I = 0x6

.field public static final r:I = 0x3c

.field public static final s:I = 0x5

.field public static final t:I = 0x1e

.field public static final u:I = 0xf

.field public static final v:I = 0x2a

.field public static final w:I = 0xf

.field public static final x:I = 0xc8

.field public static final y:I = 0x46


# instance fields
.field public final a:I

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field public j:I

.field public k:Ljava/lang/String;

.field public l:I

.field public m:I

.field public n:Ljava/util/Random;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x3e

    .line 2
    .line 3
    new-array v0, v0, [C

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, LP6/c2;->o:[C

    .line 9
    .line 10
    return-void

    .line 11
    :array_0
    .array-data 2
        0x30s
        0x31s
        0x32s
        0x33s
        0x34s
        0x35s
        0x36s
        0x37s
        0x38s
        0x39s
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
        0x41s
        0x42s
        0x43s
        0x44s
        0x45s
        0x46s
        0x47s
        0x48s
        0x49s
        0x4as
        0x4bs
        0x4cs
        0x4ds
        0x4es
        0x4fs
        0x50s
        0x51s
        0x52s
        0x53s
        0x54s
        0x55s
        0x56s
        0x57s
        0x58s
        0x59s
        0x5as
    .end array-data
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0xff

    .line 5
    .line 6
    iput v0, p0, LP6/c2;->a:I

    .line 7
    .line 8
    const/16 v0, 0xc8

    .line 9
    .line 10
    iput v0, p0, LP6/c2;->b:I

    .line 11
    .line 12
    const/16 v0, 0x46

    .line 13
    .line 14
    iput v0, p0, LP6/c2;->c:I

    .line 15
    .line 16
    const/16 v0, 0x1e

    .line 17
    .line 18
    iput v0, p0, LP6/c2;->d:I

    .line 19
    .line 20
    const/16 v0, 0xf

    .line 21
    .line 22
    iput v0, p0, LP6/c2;->e:I

    .line 23
    .line 24
    const/16 v1, 0x2a

    .line 25
    .line 26
    iput v1, p0, LP6/c2;->f:I

    .line 27
    .line 28
    iput v0, p0, LP6/c2;->g:I

    .line 29
    .line 30
    const/4 v0, 0x6

    .line 31
    iput v0, p0, LP6/c2;->h:I

    .line 32
    .line 33
    const/4 v0, 0x5

    .line 34
    iput v0, p0, LP6/c2;->i:I

    .line 35
    .line 36
    const/16 v0, 0x3c

    .line 37
    .line 38
    iput v0, p0, LP6/c2;->j:I

    .line 39
    .line 40
    new-instance v0, Ljava/util/Random;

    .line 41
    .line 42
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, LP6/c2;->n:Ljava/util/Random;

    .line 46
    .line 47
    return-void
.end method

.method public static f()LP6/c2;
    .locals 1

    .line 1
    sget-object v0, LP6/c2;->p:LP6/c2;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LP6/c2;

    .line 6
    .line 7
    invoke-direct {v0}, LP6/c2;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, LP6/c2;->p:LP6/c2;

    .line 11
    .line 12
    :cond_0
    sget-object v0, LP6/c2;->p:LP6/c2;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public final a()Landroid/graphics/Bitmap;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, LP6/c2;->l:I

    .line 3
    .line 4
    iget v1, p0, LP6/c2;->b:I

    .line 5
    .line 6
    iget v2, p0, LP6/c2;->c:I

    .line 7
    .line 8
    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 9
    .line 10
    invoke-static {v1, v2, v3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    new-instance v2, Landroid/graphics/Canvas;

    .line 15
    .line 16
    invoke-direct {v2, v1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, LP6/c2;->b()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    iput-object v3, p0, LP6/c2;->k:Ljava/lang/String;

    .line 24
    .line 25
    const/16 v3, 0xff

    .line 26
    .line 27
    invoke-static {v3, v3, v3}, Landroid/graphics/Color;->rgb(III)I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    invoke-virtual {v2, v3}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 32
    .line 33
    .line 34
    new-instance v3, Landroid/graphics/Paint;

    .line 35
    .line 36
    invoke-direct {v3}, Landroid/graphics/Paint;-><init>()V

    .line 37
    .line 38
    .line 39
    iget v4, p0, LP6/c2;->j:I

    .line 40
    .line 41
    int-to-float v4, v4

    .line 42
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 43
    .line 44
    .line 45
    const/4 v4, 0x0

    .line 46
    :goto_0
    iget-object v5, p0, LP6/c2;->k:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-ge v4, v5, :cond_1

    .line 53
    .line 54
    invoke-virtual {p0, v3}, LP6/c2;->j(Landroid/graphics/Paint;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, LP6/c2;->i()V

    .line 58
    .line 59
    .line 60
    if-nez v4, :cond_0

    .line 61
    .line 62
    const/16 v5, 0xa

    .line 63
    .line 64
    iput v5, p0, LP6/c2;->l:I

    .line 65
    .line 66
    :cond_0
    new-instance v5, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 69
    .line 70
    .line 71
    iget-object v6, p0, LP6/c2;->k:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v6, v4}, Ljava/lang/String;->charAt(I)C

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v6, ""

    .line 81
    .line 82
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    iget v6, p0, LP6/c2;->l:I

    .line 90
    .line 91
    int-to-float v6, v6

    .line 92
    iget v7, p0, LP6/c2;->m:I

    .line 93
    .line 94
    int-to-float v7, v7

    .line 95
    invoke-virtual {v2, v5, v6, v7, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 96
    .line 97
    .line 98
    add-int/lit8 v4, v4, 0x1

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_1
    :goto_1
    iget v4, p0, LP6/c2;->i:I

    .line 102
    .line 103
    if-ge v0, v4, :cond_2

    .line 104
    .line 105
    invoke-virtual {p0, v2, v3}, LP6/c2;->c(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V

    .line 106
    .line 107
    .line 108
    add-int/lit8 v0, v0, 0x1

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_2
    invoke-virtual {v2}, Landroid/graphics/Canvas;->save()I

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2}, Landroid/graphics/Canvas;->restore()V

    .line 115
    .line 116
    .line 117
    return-object v1
.end method

.method public final b()Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    iget v2, p0, LP6/c2;->h:I

    .line 8
    .line 9
    if-ge v1, v2, :cond_0

    .line 10
    .line 11
    sget-object v2, LP6/c2;->o:[C

    .line 12
    .line 13
    iget-object v3, p0, LP6/c2;->n:Ljava/util/Random;

    .line 14
    .line 15
    array-length v4, v2

    .line 16
    invoke-virtual {v3, v4}, Ljava/util/Random;->nextInt(I)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    aget-char v2, v2, v3

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method

.method public final c(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V
    .locals 12

    .line 1
    invoke-virtual {p0}, LP6/c2;->g()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, LP6/c2;->n:Ljava/util/Random;

    .line 6
    .line 7
    iget v2, p0, LP6/c2;->b:I

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, LP6/c2;->n:Ljava/util/Random;

    .line 14
    .line 15
    iget v3, p0, LP6/c2;->c:I

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Ljava/util/Random;->nextInt(I)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    iget-object v3, p0, LP6/c2;->n:Ljava/util/Random;

    .line 22
    .line 23
    iget v4, p0, LP6/c2;->b:I

    .line 24
    .line 25
    invoke-virtual {v3, v4}, Ljava/util/Random;->nextInt(I)I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    iget-object v4, p0, LP6/c2;->n:Ljava/util/Random;

    .line 30
    .line 31
    iget v5, p0, LP6/c2;->c:I

    .line 32
    .line 33
    invoke-virtual {v4, v5}, Ljava/util/Random;->nextInt(I)I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    const/high16 v5, 0x3f800000    # 1.0f

    .line 38
    .line 39
    invoke-virtual {p2, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 43
    .line 44
    .line 45
    int-to-float v7, v1

    .line 46
    int-to-float v8, v2

    .line 47
    int-to-float v9, v3

    .line 48
    int-to-float v10, v4

    .line 49
    move-object v6, p1

    .line 50
    move-object v11, p2

    .line 51
    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public d()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    invoke-virtual {p0}, LP6/c2;->a()Landroid/graphics/Bitmap;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LP6/c2;->k:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final g()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, LP6/c2;->h(I)I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    return v0
.end method

.method public final h(I)I
    .locals 4

    .line 1
    iget-object v0, p0, LP6/c2;->n:Ljava/util/Random;

    .line 2
    .line 3
    const/16 v1, 0x100

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    div-int/2addr v0, p1

    .line 10
    iget-object v2, p0, LP6/c2;->n:Ljava/util/Random;

    .line 11
    .line 12
    invoke-virtual {v2, v1}, Ljava/util/Random;->nextInt(I)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    div-int/2addr v2, p1

    .line 17
    iget-object v3, p0, LP6/c2;->n:Ljava/util/Random;

    .line 18
    .line 19
    invoke-virtual {v3, v1}, Ljava/util/Random;->nextInt(I)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    div-int/2addr v1, p1

    .line 24
    invoke-static {v0, v2, v1}, Landroid/graphics/Color;->rgb(III)I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    return p1
.end method

.method public final i()V
    .locals 4

    .line 1
    iget v0, p0, LP6/c2;->l:I

    .line 2
    .line 3
    iget v1, p0, LP6/c2;->d:I

    .line 4
    .line 5
    iget-object v2, p0, LP6/c2;->n:Ljava/util/Random;

    .line 6
    .line 7
    iget v3, p0, LP6/c2;->e:I

    .line 8
    .line 9
    invoke-virtual {v2, v3}, Ljava/util/Random;->nextInt(I)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    add-int/2addr v1, v2

    .line 14
    add-int/2addr v0, v1

    .line 15
    iput v0, p0, LP6/c2;->l:I

    .line 16
    .line 17
    iget v0, p0, LP6/c2;->f:I

    .line 18
    .line 19
    iget-object v1, p0, LP6/c2;->n:Ljava/util/Random;

    .line 20
    .line 21
    iget v2, p0, LP6/c2;->g:I

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    add-int/2addr v0, v1

    .line 28
    iput v0, p0, LP6/c2;->m:I

    .line 29
    .line 30
    return-void
.end method

.method public final j(Landroid/graphics/Paint;)V
    .locals 1

    .line 1
    const v0, -0xff0100

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setFakeBoldText(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public k(I)V
    .locals 0

    .line 1
    iput p1, p0, LP6/c2;->j:I

    .line 2
    .line 3
    return-void
.end method

.method public l(II)V
    .locals 0

    .line 1
    iput p1, p0, LP6/c2;->b:I

    .line 2
    .line 3
    iput p2, p0, LP6/c2;->c:I

    .line 4
    .line 5
    return-void
.end method
