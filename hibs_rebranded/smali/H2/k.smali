.class public LH2/k;
.super LG2/m;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LG2/m<",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# static fields
.field public static final e:I = 0x3e8

.field public static final f:I = 0x2

.field public static final g:F = 2.0f

.field public static final h:Ljava/lang/Object;


# instance fields
.field public final a:LG2/o$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG2/o$b<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Landroid/graphics/Bitmap$Config;

.field public final c:I

.field public final d:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LH2/k;->h:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;LG2/o$b;IILandroid/graphics/Bitmap$Config;LG2/o$a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LG2/o$b<",
            "Landroid/graphics/Bitmap;",
            ">;II",
            "Landroid/graphics/Bitmap$Config;",
            "LG2/o$a;",
            ")V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0, p1, p6}, LG2/m;-><init>(ILjava/lang/String;LG2/o$a;)V

    .line 3
    .line 4
    .line 5
    new-instance p1, LG2/e;

    .line 6
    .line 7
    const/4 p6, 0x2

    .line 8
    const/high16 v0, 0x40000000    # 2.0f

    .line 9
    .line 10
    const/16 v1, 0x3e8

    .line 11
    .line 12
    invoke-direct {p1, v1, p6, v0}, LG2/e;-><init>(IIF)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1}, LG2/m;->setRetryPolicy(LG2/q;)LG2/m;

    .line 16
    .line 17
    .line 18
    iput-object p2, p0, LH2/k;->a:LG2/o$b;

    .line 19
    .line 20
    iput-object p5, p0, LH2/k;->b:Landroid/graphics/Bitmap$Config;

    .line 21
    .line 22
    iput p3, p0, LH2/k;->c:I

    .line 23
    .line 24
    iput p4, p0, LH2/k;->d:I

    .line 25
    .line 26
    return-void
.end method

.method public static e(IIII)I
    .locals 4

    .line 1
    int-to-double v0, p0

    .line 2
    int-to-double v2, p2

    .line 3
    div-double/2addr v0, v2

    .line 4
    int-to-double p0, p1

    .line 5
    int-to-double p2, p3

    .line 6
    div-double/2addr p0, p2

    .line 7
    invoke-static {v0, v1, p0, p1}, Ljava/lang/Math;->min(DD)D

    .line 8
    .line 9
    .line 10
    move-result-wide p0

    .line 11
    const/high16 p2, 0x3f800000    # 1.0f

    .line 12
    .line 13
    :goto_0
    const/high16 p3, 0x40000000    # 2.0f

    .line 14
    .line 15
    mul-float p3, p3, p2

    .line 16
    .line 17
    float-to-double v0, p3

    .line 18
    cmpg-double v2, v0, p0

    .line 19
    .line 20
    if-gtz v2, :cond_0

    .line 21
    .line 22
    move p2, p3

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    float-to-int p0, p2

    .line 25
    return p0
.end method

.method public static f(IIII)I
    .locals 4

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return p2

    .line 6
    :cond_0
    if-nez p0, :cond_1

    .line 7
    .line 8
    int-to-double p0, p1

    .line 9
    int-to-double v0, p3

    .line 10
    div-double/2addr p0, v0

    .line 11
    int-to-double p2, p2

    .line 12
    mul-double p2, p2, p0

    .line 13
    .line 14
    double-to-int p0, p2

    .line 15
    return p0

    .line 16
    :cond_1
    if-nez p1, :cond_2

    .line 17
    .line 18
    return p0

    .line 19
    :cond_2
    int-to-double v0, p3

    .line 20
    int-to-double p2, p2

    .line 21
    div-double/2addr v0, p2

    .line 22
    int-to-double p2, p0

    .line 23
    mul-double p2, p2, v0

    .line 24
    .line 25
    int-to-double v2, p1

    .line 26
    cmpl-double p1, p2, v2

    .line 27
    .line 28
    if-lez p1, :cond_3

    .line 29
    .line 30
    div-double/2addr v2, v0

    .line 31
    double-to-int p0, v2

    .line 32
    :cond_3
    return p0
.end method


# virtual methods
.method public c(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    iget-object v0, p0, LH2/k;->a:LG2/o$b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LG2/o$b;->onResponse(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final d(LG2/j;)LG2/o;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG2/j;",
            ")",
            "LG2/o<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p1, LG2/j;->b:[B

    .line 2
    .line 3
    new-instance v1, Landroid/graphics/BitmapFactory$Options;

    .line 4
    .line 5
    invoke-direct {v1}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 6
    .line 7
    .line 8
    iget v2, p0, LH2/k;->c:I

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    iget v2, p0, LH2/k;->d:I

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    iget-object v2, p0, LH2/k;->b:Landroid/graphics/Bitmap$Config;

    .line 18
    .line 19
    iput-object v2, v1, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 20
    .line 21
    array-length v2, v0

    .line 22
    invoke-static {v0, v3, v2, v1}, Landroid/graphics/BitmapFactory;->decodeByteArray([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v2, 0x1

    .line 28
    iput-boolean v2, v1, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 29
    .line 30
    array-length v4, v0

    .line 31
    invoke-static {v0, v3, v4, v1}, Landroid/graphics/BitmapFactory;->decodeByteArray([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 32
    .line 33
    .line 34
    iget v4, v1, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 35
    .line 36
    iget v5, v1, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 37
    .line 38
    iget v6, p0, LH2/k;->c:I

    .line 39
    .line 40
    iget v7, p0, LH2/k;->d:I

    .line 41
    .line 42
    invoke-static {v6, v7, v4, v5}, LH2/k;->f(IIII)I

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    iget v7, p0, LH2/k;->d:I

    .line 47
    .line 48
    iget v8, p0, LH2/k;->c:I

    .line 49
    .line 50
    invoke-static {v7, v8, v5, v4}, LH2/k;->f(IIII)I

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    iput-boolean v3, v1, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 55
    .line 56
    invoke-static {v4, v5, v6, v7}, LH2/k;->e(IIII)I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    iput v4, v1, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 61
    .line 62
    array-length v4, v0

    .line 63
    invoke-static {v0, v3, v4, v1}, Landroid/graphics/BitmapFactory;->decodeByteArray([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-eqz v0, :cond_2

    .line 68
    .line 69
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-gt v1, v6, :cond_1

    .line 74
    .line 75
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-le v1, v7, :cond_2

    .line 80
    .line 81
    :cond_1
    invoke-static {v0, v6, v7, v2}, Landroid/graphics/Bitmap;->createScaledBitmap(Landroid/graphics/Bitmap;IIZ)Landroid/graphics/Bitmap;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 86
    .line 87
    .line 88
    move-object v0, v1

    .line 89
    :cond_2
    :goto_0
    if-nez v0, :cond_3

    .line 90
    .line 91
    new-instance v0, LG2/l;

    .line 92
    .line 93
    invoke-direct {v0, p1}, LG2/l;-><init>(LG2/j;)V

    .line 94
    .line 95
    .line 96
    invoke-static {v0}, LG2/o;->a(LG2/t;)LG2/o;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    return-object p1

    .line 101
    :cond_3
    invoke-static {p1}, LH2/h;->a(LG2/j;)LG2/c$a;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-static {v0, p1}, LG2/o;->c(Ljava/lang/Object;LG2/c$a;)LG2/o;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    return-object p1
.end method

.method public bridge synthetic deliverResponse(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LH2/k;->c(Landroid/graphics/Bitmap;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getPriority()LG2/m$c;
    .locals 1

    .line 1
    sget-object v0, LG2/m$c;->a:LG2/m$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public parseNetworkResponse(LG2/j;)LG2/o;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG2/j;",
            ")",
            "LG2/o<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LH2/k;->h:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0, p1}, LH2/k;->d(LG2/j;)LG2/o;

    .line 5
    .line 6
    .line 7
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    :try_start_1
    monitor-exit v0

    .line 9
    return-object p1

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    goto :goto_0

    .line 12
    :catch_0
    move-exception v1

    .line 13
    const-string v2, "Caught OOM for %d byte image, url=%s"

    .line 14
    .line 15
    const/4 v3, 0x2

    .line 16
    new-array v3, v3, [Ljava/lang/Object;

    .line 17
    .line 18
    iget-object p1, p1, LG2/j;->b:[B

    .line 19
    .line 20
    array-length p1, p1

    .line 21
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const/4 v4, 0x0

    .line 26
    aput-object p1, v3, v4

    .line 27
    .line 28
    invoke-virtual {p0}, LG2/m;->getUrl()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const/4 v4, 0x1

    .line 33
    aput-object p1, v3, v4

    .line 34
    .line 35
    invoke-static {v2, v3}, LG2/u;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    new-instance p1, LG2/l;

    .line 39
    .line 40
    invoke-direct {p1, v1}, LG2/l;-><init>(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p1}, LG2/o;->a(LG2/t;)LG2/o;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    monitor-exit v0

    .line 48
    return-object p1

    .line 49
    :goto_0
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    throw p1
.end method
