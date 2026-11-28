.class public LS7/e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS7/e$b;
    }
.end annotation


# static fields
.field public static final d:Ljava/lang/String; = "e"

.field public static final e:Ljava/lang/String; = "Initialize ImageLoader with configuration"

.field public static final f:Ljava/lang/String; = "Destroy ImageLoader"

.field public static final g:Ljava/lang/String; = "Load image from memory cache [%s]"

.field public static final h:Ljava/lang/String; = "Try to initialize ImageLoader which had already been initialized before. To re-init ImageLoader with new configuration call ImageLoader.destroy() at first."

.field public static final i:Ljava/lang/String; = "Wrong arguments were passed to displayImage() method (ImageView reference must not be null)"

.field public static final j:Ljava/lang/String; = "ImageLoader must be init with configuration before using"

.field public static final k:Ljava/lang/String; = "ImageLoader configuration can not be initialized with null"

.field public static volatile l:LS7/e;


# instance fields
.field public a:LS7/f;

.field public b:LS7/g;

.field public final c:LY7/a;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LY7/d;

    .line 5
    .line 6
    invoke-direct {v0}, LY7/d;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LS7/e;->c:LY7/a;

    .line 10
    .line 11
    return-void
.end method

.method public static g(Landroid/graphics/BitmapFactory$Options;II)I
    .locals 9

    .line 1
    iget v0, p0, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 2
    .line 3
    int-to-double v0, v0

    .line 4
    iget p0, p0, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 5
    .line 6
    int-to-double v2, p0

    .line 7
    const/4 p0, 0x1

    .line 8
    const/4 v4, -0x1

    .line 9
    if-ne p2, v4, :cond_0

    .line 10
    .line 11
    const/4 v5, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    mul-double v5, v0, v2

    .line 14
    .line 15
    int-to-double v7, p2

    .line 16
    div-double/2addr v5, v7

    .line 17
    invoke-static {v5, v6}, Ljava/lang/Math;->sqrt(D)D

    .line 18
    .line 19
    .line 20
    move-result-wide v5

    .line 21
    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    .line 22
    .line 23
    .line 24
    move-result-wide v5

    .line 25
    double-to-int v5, v5

    .line 26
    :goto_0
    if-ne p1, v4, :cond_1

    .line 27
    .line 28
    const/16 v0, 0x80

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    int-to-double v6, p1

    .line 32
    div-double/2addr v0, v6

    .line 33
    invoke-static {v0, v1}, Ljava/lang/Math;->floor(D)D

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    div-double/2addr v2, v6

    .line 38
    invoke-static {v2, v3}, Ljava/lang/Math;->floor(D)D

    .line 39
    .line 40
    .line 41
    move-result-wide v2

    .line 42
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->min(DD)D

    .line 43
    .line 44
    .line 45
    move-result-wide v0

    .line 46
    double-to-int v0, v0

    .line 47
    :goto_1
    if-ge v0, v5, :cond_2

    .line 48
    .line 49
    return v5

    .line 50
    :cond_2
    if-ne p2, v4, :cond_3

    .line 51
    .line 52
    if-ne p1, v4, :cond_3

    .line 53
    .line 54
    return p0

    .line 55
    :cond_3
    if-ne p1, v4, :cond_4

    .line 56
    .line 57
    return v5

    .line 58
    :cond_4
    return v0
.end method

.method public static h(Landroid/graphics/BitmapFactory$Options;II)I
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LS7/e;->g(Landroid/graphics/BitmapFactory$Options;II)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/16 p1, 0x8

    .line 6
    .line 7
    if-gt p0, p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    :goto_0
    if-ge p1, p0, :cond_1

    .line 11
    .line 12
    shl-int/lit8 p1, p1, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    add-int/lit8 p0, p0, 0x7

    .line 16
    .line 17
    div-int/2addr p0, p1

    .line 18
    mul-int/lit8 p1, p0, 0x8

    .line 19
    .line 20
    :cond_1
    return p1
.end method

.method public static i(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 5

    .line 1
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    .line 7
    .line 8
    const/16 v2, 0x64

    .line 9
    .line 10
    invoke-virtual {p0, v1, v2, v0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 11
    .line 12
    .line 13
    new-instance p0, Landroid/graphics/BitmapFactory$Options;

    .line 14
    .line 15
    invoke-direct {p0}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 16
    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    iput-boolean v1, p0, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->size()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/4 v3, 0x0

    .line 30
    invoke-static {v1, v3, v2, p0}, Landroid/graphics/BitmapFactory;->decodeByteArray([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const/4 v2, -0x1

    .line 35
    const/16 v4, 0x4000

    .line 36
    .line 37
    invoke-static {p0, v2, v4}, LS7/e;->h(Landroid/graphics/BitmapFactory$Options;II)I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    iput v2, p0, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 42
    .line 43
    iput-boolean v3, p0, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 44
    .line 45
    :try_start_0
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->size()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    invoke-static {v2, v3, v0, p0}, Landroid/graphics/BitmapFactory;->decodeByteArray([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 54
    .line 55
    .line 56
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    :catch_0
    return-object v1
.end method

.method public static j(LS7/c;)Landroid/os/Handler;
    .locals 2

    .line 1
    invoke-virtual {p0}, LS7/c;->y()Landroid/os/Handler;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LS7/c;->L()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    if-nez v0, :cond_1

    .line 14
    .line 15
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-ne p0, v1, :cond_1

    .line 24
    .line 25
    new-instance v0, Landroid/os/Handler;

    .line 26
    .line 27
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_0
    return-object v0
.end method

.method public static y()LS7/e;
    .locals 2

    .line 1
    sget-object v0, LS7/e;->l:LS7/e;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, LS7/e;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, LS7/e;->l:LS7/e;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, LS7/e;

    .line 13
    .line 14
    invoke-direct {v1}, LS7/e;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, LS7/e;->l:LS7/e;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, LS7/e;->l:LS7/e;

    .line 27
    .line 28
    return-object v0
.end method


# virtual methods
.method public A(Landroid/widget/ImageView;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, LS7/e;->b:LS7/g;

    .line 2
    .line 3
    new-instance v1, LX7/b;

    .line 4
    .line 5
    invoke-direct {v1, p1}, LX7/b;-><init>(Landroid/widget/ImageView;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, LS7/g;->h(LX7/a;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public B()LQ7/c;
    .locals 1

    .line 1
    invoke-virtual {p0}, LS7/e;->c()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LS7/e;->a:LS7/f;

    .line 5
    .line 6
    iget-object v0, v0, LS7/f;->n:LQ7/c;

    .line 7
    .line 8
    return-object v0
.end method

.method public C(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LS7/e;->b:LS7/g;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LS7/g;->l(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public declared-synchronized D(LS7/f;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    :try_start_0
    iget-object v0, p0, LS7/e;->a:LS7/f;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "Initialize ImageLoader with configuration"

    .line 10
    .line 11
    new-array v1, v1, [Ljava/lang/Object;

    .line 12
    .line 13
    invoke-static {v0, v1}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, LS7/g;

    .line 17
    .line 18
    invoke-direct {v0, p1}, LS7/g;-><init>(LS7/f;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, LS7/e;->b:LS7/g;

    .line 22
    .line 23
    iput-object p1, p0, LS7/e;->a:LS7/f;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    const-string p1, "Try to initialize ImageLoader which had already been initialized before. To re-init ImageLoader with new configuration call ImageLoader.destroy() at first."

    .line 29
    .line 30
    new-array v0, v1, [Ljava/lang/Object;

    .line 31
    .line 32
    invoke-static {p1, v0}, La8/d;->i(Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    :goto_0
    monitor-exit p0

    .line 36
    return-void

    .line 37
    :cond_1
    :try_start_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 38
    .line 39
    const-string v0, "ImageLoader configuration can not be initialized with null"

    .line 40
    .line 41
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    :goto_1
    monitor-exit p0

    .line 46
    throw p1
.end method

.method public E()Z
    .locals 1

    .line 1
    iget-object v0, p0, LS7/e;->a:LS7/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public F(Ljava/lang/String;LS7/c;LY7/a;)V
    .locals 6

    .line 1
    const/4 v2, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v3, p2

    .line 6
    move-object v4, p3

    .line 7
    invoke-virtual/range {v0 .. v5}, LS7/e;->H(Ljava/lang/String;LT7/e;LS7/c;LY7/a;LY7/b;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public G(Ljava/lang/String;LT7/e;LS7/c;LY7/a;)V
    .locals 6

    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, LS7/e;->H(Ljava/lang/String;LT7/e;LS7/c;LY7/a;LY7/b;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public H(Ljava/lang/String;LT7/e;LS7/c;LY7/a;LY7/b;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, LS7/e;->c()V

    .line 2
    .line 3
    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    iget-object p2, p0, LS7/e;->a:LS7/f;

    .line 7
    .line 8
    invoke-virtual {p2}, LS7/f;->b()LT7/e;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    :cond_0
    if-nez p3, :cond_1

    .line 13
    .line 14
    iget-object p3, p0, LS7/e;->a:LS7/f;

    .line 15
    .line 16
    iget-object p3, p3, LS7/f;->r:LS7/c;

    .line 17
    .line 18
    :cond_1
    move-object v3, p3

    .line 19
    new-instance v2, LX7/c;

    .line 20
    .line 21
    sget-object p3, LT7/h;->b:LT7/h;

    .line 22
    .line 23
    invoke-direct {v2, p1, p2, p3}, LX7/c;-><init>(Ljava/lang/String;LT7/e;LT7/h;)V

    .line 24
    .line 25
    .line 26
    move-object v0, p0

    .line 27
    move-object v1, p1

    .line 28
    move-object v4, p4

    .line 29
    move-object v5, p5

    .line 30
    invoke-virtual/range {v0 .. v5}, LS7/e;->p(Ljava/lang/String;LX7/a;LS7/c;LY7/a;LY7/b;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public I(Ljava/lang/String;LT7/e;LY7/a;)V
    .locals 6

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v4, p3

    .line 7
    invoke-virtual/range {v0 .. v5}, LS7/e;->H(Ljava/lang/String;LT7/e;LS7/c;LY7/a;LY7/b;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public J(Ljava/lang/String;LY7/a;)V
    .locals 6

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v4, p2

    .line 7
    invoke-virtual/range {v0 .. v5}, LS7/e;->H(Ljava/lang/String;LT7/e;LS7/c;LY7/a;LY7/b;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public K(Ljava/lang/String;)Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, LS7/e;->N(Ljava/lang/String;LT7/e;LS7/c;)Landroid/graphics/Bitmap;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public L(Ljava/lang/String;LS7/c;)Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, p2}, LS7/e;->N(Ljava/lang/String;LT7/e;LS7/c;)Landroid/graphics/Bitmap;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public M(Ljava/lang/String;LT7/e;)Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, v0}, LS7/e;->N(Ljava/lang/String;LT7/e;LS7/c;)Landroid/graphics/Bitmap;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public N(Ljava/lang/String;LT7/e;LS7/c;)Landroid/graphics/Bitmap;
    .locals 2

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    iget-object p3, p0, LS7/e;->a:LS7/f;

    .line 4
    .line 5
    iget-object p3, p3, LS7/f;->r:LS7/c;

    .line 6
    .line 7
    :cond_0
    new-instance v0, LS7/c$b;

    .line 8
    .line 9
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p3}, LS7/c$b;->C(LS7/c;)LS7/c$b;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-virtual {p3, v0}, LS7/c$b;->X(Z)LS7/c$b;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    invoke-virtual {p3}, LS7/c$b;->w()LS7/c;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    new-instance v0, LS7/e$b;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, v1}, LS7/e$b;-><init>(LS7/e$a;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, p1, p2, p3, v0}, LS7/e;->G(Ljava/lang/String;LT7/e;LS7/c;LY7/a;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, LS7/e$b;->a()Landroid/graphics/Bitmap;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public O()V
    .locals 1

    .line 1
    iget-object v0, p0, LS7/e;->b:LS7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LS7/g;->p()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public P()V
    .locals 1

    .line 1
    iget-object v0, p0, LS7/e;->b:LS7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LS7/g;->r()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public Q()V
    .locals 1

    .line 1
    iget-object v0, p0, LS7/e;->b:LS7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LS7/g;->s()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public a(LX7/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, LS7/e;->b:LS7/g;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LS7/g;->d(LX7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(Landroid/widget/ImageView;)V
    .locals 2

    .line 1
    iget-object v0, p0, LS7/e;->b:LS7/g;

    .line 2
    .line 3
    new-instance v1, LX7/b;

    .line 4
    .line 5
    invoke-direct {v1, p1}, LX7/b;-><init>(Landroid/widget/ImageView;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, LS7/g;->d(LX7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final c()V
    .locals 2

    .line 1
    iget-object v0, p0, LS7/e;->a:LS7/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "ImageLoader must be init with configuration before using"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public d()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LS7/e;->e()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public e()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LS7/e;->c()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LS7/e;->a:LS7/f;

    .line 5
    .line 6
    iget-object v0, v0, LS7/f;->o:LM7/a;

    .line 7
    .line 8
    invoke-interface {v0}, LM7/a;->clear()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public f()V
    .locals 1

    .line 1
    invoke-virtual {p0}, LS7/e;->c()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LS7/e;->a:LS7/f;

    .line 5
    .line 6
    iget-object v0, v0, LS7/f;->n:LQ7/c;

    .line 7
    .line 8
    invoke-interface {v0}, LQ7/c;->clear()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public k(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LS7/e;->b:LS7/g;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LS7/g;->f(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public l()V
    .locals 2

    .line 1
    iget-object v0, p0, LS7/e;->a:LS7/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    new-array v0, v0, [Ljava/lang/Object;

    .line 7
    .line 8
    const-string v1, "Destroy ImageLoader"

    .line 9
    .line 10
    invoke-static {v1, v0}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, LS7/e;->Q()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LS7/e;->a:LS7/f;

    .line 17
    .line 18
    iget-object v0, v0, LS7/f;->o:LM7/a;

    .line 19
    .line 20
    invoke-interface {v0}, LM7/a;->close()V

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    iput-object v0, p0, LS7/e;->b:LS7/g;

    .line 25
    .line 26
    iput-object v0, p0, LS7/e;->a:LS7/f;

    .line 27
    .line 28
    return-void
.end method

.method public m(Ljava/lang/String;LX7/a;)V
    .locals 6

    .line 1
    const/4 v4, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    const/4 v3, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    invoke-virtual/range {v0 .. v5}, LS7/e;->p(Ljava/lang/String;LX7/a;LS7/c;LY7/a;LY7/b;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public n(Ljava/lang/String;LX7/a;LS7/c;)V
    .locals 6

    .line 1
    const/4 v4, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    invoke-virtual/range {v0 .. v5}, LS7/e;->p(Ljava/lang/String;LX7/a;LS7/c;LY7/a;LY7/b;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public o(Ljava/lang/String;LX7/a;LS7/c;LY7/a;)V
    .locals 6

    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, LS7/e;->p(Ljava/lang/String;LX7/a;LS7/c;LY7/a;LY7/b;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public p(Ljava/lang/String;LX7/a;LS7/c;LY7/a;LY7/b;)V
    .locals 15

    .line 1
    move-object v1, p0

    .line 2
    move-object/from16 v0, p1

    .line 3
    .line 4
    move-object/from16 v4, p2

    .line 5
    .line 6
    invoke-virtual {p0}, LS7/e;->c()V

    .line 7
    .line 8
    .line 9
    if-eqz v4, :cond_b

    .line 10
    .line 11
    if-nez p4, :cond_0

    .line 12
    .line 13
    iget-object v2, v1, LS7/e;->c:LY7/a;

    .line 14
    .line 15
    move-object v8, v2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object/from16 v8, p4

    .line 18
    .line 19
    :goto_0
    if-nez p3, :cond_1

    .line 20
    .line 21
    iget-object v2, v1, LS7/e;->a:LS7/f;

    .line 22
    .line 23
    iget-object v2, v2, LS7/f;->r:LS7/c;

    .line 24
    .line 25
    move-object v11, v2

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move-object/from16 v11, p3

    .line 28
    .line 29
    :goto_1
    invoke-static/range {p1 .. p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    const/4 v3, 0x0

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    iget-object v2, v1, LS7/e;->b:LS7/g;

    .line 37
    .line 38
    invoke-virtual {v2, v4}, LS7/g;->d(LX7/a;)V

    .line 39
    .line 40
    .line 41
    invoke-interface/range {p2 .. p2}, LX7/a;->a()Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-interface {v8, v0, v2}, LY7/a;->onLoadingStarted(Ljava/lang/String;Landroid/view/View;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v11}, LS7/c;->P()Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_2

    .line 53
    .line 54
    iget-object v2, v1, LS7/e;->a:LS7/f;

    .line 55
    .line 56
    iget-object v2, v2, LS7/f;->a:Landroid/content/res/Resources;

    .line 57
    .line 58
    invoke-virtual {v11, v2}, LS7/c;->z(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-interface {v4, v2}, LX7/a;->b(Landroid/graphics/drawable/Drawable;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_2
    invoke-interface {v4, v3}, LX7/a;->b(Landroid/graphics/drawable/Drawable;)Z

    .line 67
    .line 68
    .line 69
    :goto_2
    invoke-interface/range {p2 .. p2}, LX7/a;->a()Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-interface {v8, v0, v2, v3}, LY7/a;->onLoadingComplete(Ljava/lang/String;Landroid/view/View;Landroid/graphics/Bitmap;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_3
    iget-object v2, v1, LS7/e;->a:LS7/f;

    .line 78
    .line 79
    invoke-virtual {v2}, LS7/f;->b()LT7/e;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-static {v4, v2}, La8/b;->e(LX7/a;LT7/e;)LT7/e;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    invoke-virtual {v11}, LS7/c;->K()Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    invoke-virtual {v11}, LS7/c;->D()I

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    invoke-static {v0, v5, v2, v6}, La8/e;->d(Ljava/lang/String;LT7/e;ZI)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v12

    .line 99
    iget-object v2, v1, LS7/e;->b:LS7/g;

    .line 100
    .line 101
    invoke-virtual {v2, v4, v12}, LS7/g;->q(LX7/a;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-interface/range {p2 .. p2}, LX7/a;->a()Landroid/view/View;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-interface {v8, v0, v2}, LY7/a;->onLoadingStarted(Ljava/lang/String;Landroid/view/View;)V

    .line 109
    .line 110
    .line 111
    iget-object v2, v1, LS7/e;->a:LS7/f;

    .line 112
    .line 113
    iget-object v2, v2, LS7/f;->n:LQ7/c;

    .line 114
    .line 115
    invoke-interface {v2, v12}, LQ7/c;->get(Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 116
    .line 117
    .line 118
    move-result-object v13

    .line 119
    if-eqz v13, :cond_6

    .line 120
    .line 121
    invoke-virtual {v13}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    if-nez v2, :cond_6

    .line 126
    .line 127
    const-string v2, "Load image from memory cache [%s]"

    .line 128
    .line 129
    const/4 v3, 0x1

    .line 130
    new-array v3, v3, [Ljava/lang/Object;

    .line 131
    .line 132
    const/4 v6, 0x0

    .line 133
    aput-object v12, v3, v6

    .line 134
    .line 135
    invoke-static {v2, v3}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    invoke-static {}, LS7/d;->f()LS7/d;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    invoke-virtual {v2, v0, v13}, LS7/d;->a(Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v11}, LS7/c;->N()Z

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    if-eqz v2, :cond_5

    .line 150
    .line 151
    new-instance v14, LS7/h;

    .line 152
    .line 153
    iget-object v2, v1, LS7/e;->b:LS7/g;

    .line 154
    .line 155
    invoke-virtual {v2, v0}, LS7/g;->i(Ljava/lang/String;)Ljava/util/concurrent/locks/ReentrantLock;

    .line 156
    .line 157
    .line 158
    move-result-object v10

    .line 159
    move-object v2, v14

    .line 160
    move-object/from16 v3, p1

    .line 161
    .line 162
    move-object/from16 v4, p2

    .line 163
    .line 164
    move-object v6, v12

    .line 165
    move-object v7, v11

    .line 166
    move-object/from16 v9, p5

    .line 167
    .line 168
    invoke-direct/range {v2 .. v10}, LS7/h;-><init>(Ljava/lang/String;LX7/a;LT7/e;Ljava/lang/String;LS7/c;LY7/a;LY7/b;Ljava/util/concurrent/locks/ReentrantLock;)V

    .line 169
    .line 170
    .line 171
    new-instance v0, LS7/j;

    .line 172
    .line 173
    iget-object v2, v1, LS7/e;->b:LS7/g;

    .line 174
    .line 175
    invoke-static {v11}, LS7/e;->j(LS7/c;)Landroid/os/Handler;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    invoke-direct {v0, v2, v13, v14, v3}, LS7/j;-><init>(LS7/g;Landroid/graphics/Bitmap;LS7/h;Landroid/os/Handler;)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v11}, LS7/c;->L()Z

    .line 183
    .line 184
    .line 185
    move-result v2

    .line 186
    if-eqz v2, :cond_4

    .line 187
    .line 188
    invoke-virtual {v0}, LS7/j;->run()V

    .line 189
    .line 190
    .line 191
    goto/16 :goto_4

    .line 192
    .line 193
    :cond_4
    iget-object v2, v1, LS7/e;->b:LS7/g;

    .line 194
    .line 195
    invoke-virtual {v2, v0}, LS7/g;->u(LS7/j;)V

    .line 196
    .line 197
    .line 198
    goto/16 :goto_4

    .line 199
    .line 200
    :cond_5
    invoke-virtual {v11}, LS7/c;->w()LW7/a;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    sget-object v3, LT7/f;->c:LT7/f;

    .line 205
    .line 206
    invoke-interface {v2, v13, v4, v3}, LW7/a;->display(Landroid/graphics/Bitmap;LX7/a;LT7/f;)V

    .line 207
    .line 208
    .line 209
    invoke-interface/range {p2 .. p2}, LX7/a;->a()Landroid/view/View;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    invoke-interface {v8, v0, v2, v13}, LY7/a;->onLoadingComplete(Ljava/lang/String;Landroid/view/View;Landroid/graphics/Bitmap;)V

    .line 214
    .line 215
    .line 216
    goto :goto_4

    .line 217
    :cond_6
    invoke-virtual {v11}, LS7/c;->R()Z

    .line 218
    .line 219
    .line 220
    move-result v2

    .line 221
    if-eqz v2, :cond_7

    .line 222
    .line 223
    iget-object v2, v1, LS7/e;->a:LS7/f;

    .line 224
    .line 225
    iget-object v2, v2, LS7/f;->a:Landroid/content/res/Resources;

    .line 226
    .line 227
    invoke-virtual {v11, v2}, LS7/c;->B(Landroid/content/res/Resources;)Landroid/graphics/drawable/Drawable;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    invoke-interface {v4, v2}, LX7/a;->b(Landroid/graphics/drawable/Drawable;)Z

    .line 232
    .line 233
    .line 234
    goto :goto_3

    .line 235
    :cond_7
    invoke-virtual {v11}, LS7/c;->J()Z

    .line 236
    .line 237
    .line 238
    move-result v2

    .line 239
    if-eqz v2, :cond_8

    .line 240
    .line 241
    invoke-interface {v4, v3}, LX7/a;->b(Landroid/graphics/drawable/Drawable;)Z

    .line 242
    .line 243
    .line 244
    :cond_8
    :goto_3
    new-instance v13, LS7/h;

    .line 245
    .line 246
    iget-object v2, v1, LS7/e;->b:LS7/g;

    .line 247
    .line 248
    invoke-virtual {v2, v0}, LS7/g;->i(Ljava/lang/String;)Ljava/util/concurrent/locks/ReentrantLock;

    .line 249
    .line 250
    .line 251
    move-result-object v10

    .line 252
    move-object v2, v13

    .line 253
    move-object/from16 v3, p1

    .line 254
    .line 255
    move-object/from16 v4, p2

    .line 256
    .line 257
    move-object v6, v12

    .line 258
    move-object v7, v11

    .line 259
    move-object/from16 v9, p5

    .line 260
    .line 261
    invoke-direct/range {v2 .. v10}, LS7/h;-><init>(Ljava/lang/String;LX7/a;LT7/e;Ljava/lang/String;LS7/c;LY7/a;LY7/b;Ljava/util/concurrent/locks/ReentrantLock;)V

    .line 262
    .line 263
    .line 264
    new-instance v2, LS7/i;

    .line 265
    .line 266
    iget-object v3, v1, LS7/e;->b:LS7/g;

    .line 267
    .line 268
    invoke-static {v11}, LS7/e;->j(LS7/c;)Landroid/os/Handler;

    .line 269
    .line 270
    .line 271
    move-result-object v4

    .line 272
    invoke-direct {v2, v3, v13, v4}, LS7/i;-><init>(LS7/g;LS7/h;Landroid/os/Handler;)V

    .line 273
    .line 274
    .line 275
    const-class v3, LS7/e;

    .line 276
    .line 277
    monitor-enter v3

    .line 278
    :try_start_0
    invoke-static {}, LS7/d;->f()LS7/d;

    .line 279
    .line 280
    .line 281
    move-result-object v4

    .line 282
    invoke-virtual {v4, v0}, LS7/d;->d(Ljava/lang/String;)Z

    .line 283
    .line 284
    .line 285
    move-result v4

    .line 286
    if-nez v4, :cond_a

    .line 287
    .line 288
    invoke-static {}, LS7/d;->f()LS7/d;

    .line 289
    .line 290
    .line 291
    move-result-object v4

    .line 292
    iget-object v5, v1, LS7/e;->b:LS7/g;

    .line 293
    .line 294
    invoke-virtual {v4, v5, v2, v0, v12}, LS7/d;->b(LS7/g;LS7/i;Ljava/lang/String;Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 298
    invoke-virtual {v11}, LS7/c;->L()Z

    .line 299
    .line 300
    .line 301
    move-result v0

    .line 302
    if-eqz v0, :cond_9

    .line 303
    .line 304
    invoke-virtual {v2}, LS7/i;->run()V

    .line 305
    .line 306
    .line 307
    goto :goto_4

    .line 308
    :cond_9
    iget-object v0, v1, LS7/e;->b:LS7/g;

    .line 309
    .line 310
    invoke-virtual {v0, v2}, LS7/g;->t(LS7/i;)V

    .line 311
    .line 312
    .line 313
    :goto_4
    return-void

    .line 314
    :catchall_0
    move-exception v0

    .line 315
    goto :goto_5

    .line 316
    :cond_a
    :try_start_1
    invoke-static {}, LS7/d;->f()LS7/d;

    .line 317
    .line 318
    .line 319
    move-result-object v4

    .line 320
    iget-object v5, v1, LS7/e;->b:LS7/g;

    .line 321
    .line 322
    invoke-virtual {v4, v5, v2, v0, v12}, LS7/d;->c(LS7/g;LS7/i;Ljava/lang/String;Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    monitor-exit v3

    .line 326
    return-void

    .line 327
    :goto_5
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 328
    throw v0

    .line 329
    :cond_b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 330
    .line 331
    const-string v2, "Wrong arguments were passed to displayImage() method (ImageView reference must not be null)"

    .line 332
    .line 333
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 334
    .line 335
    .line 336
    throw v0
.end method

.method public q(Ljava/lang/String;LX7/a;LY7/a;)V
    .locals 6

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v5, 0x0

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v4, p3

    .line 7
    invoke-virtual/range {v0 .. v5}, LS7/e;->p(Ljava/lang/String;LX7/a;LS7/c;LY7/a;LY7/b;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public r(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 6

    .line 1
    new-instance v2, LX7/b;

    .line 2
    .line 3
    invoke-direct {v2, p2}, LX7/b;-><init>(Landroid/widget/ImageView;)V

    .line 4
    .line 5
    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    move-object v0, p0

    .line 10
    move-object v1, p1

    .line 11
    invoke-virtual/range {v0 .. v5}, LS7/e;->p(Ljava/lang/String;LX7/a;LS7/c;LY7/a;LY7/b;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public s(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;)V
    .locals 6

    .line 1
    new-instance v2, LX7/b;

    .line 2
    .line 3
    invoke-direct {v2, p2}, LX7/b;-><init>(Landroid/widget/ImageView;)V

    .line 4
    .line 5
    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    move-object v3, p3

    .line 11
    invoke-virtual/range {v0 .. v5}, LS7/e;->p(Ljava/lang/String;LX7/a;LS7/c;LY7/a;LY7/b;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public t(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;LY7/a;)V
    .locals 6

    .line 1
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, LS7/e;->u(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;LY7/a;LY7/b;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public u(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;LY7/a;LY7/b;)V
    .locals 6

    .line 1
    new-instance v2, LX7/b;

    .line 2
    .line 3
    invoke-direct {v2, p2}, LX7/b;-><init>(Landroid/widget/ImageView;)V

    .line 4
    .line 5
    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    move-object v3, p3

    .line 9
    move-object v4, p4

    .line 10
    move-object v5, p5

    .line 11
    invoke-virtual/range {v0 .. v5}, LS7/e;->p(Ljava/lang/String;LX7/a;LS7/c;LY7/a;LY7/b;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public v(Ljava/lang/String;Landroid/widget/ImageView;LY7/a;)V
    .locals 6

    .line 1
    new-instance v2, LX7/b;

    .line 2
    .line 3
    invoke-direct {v2, p2}, LX7/b;-><init>(Landroid/widget/ImageView;)V

    .line 4
    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v1, p1

    .line 10
    move-object v4, p3

    .line 11
    invoke-virtual/range {v0 .. v5}, LS7/e;->p(Ljava/lang/String;LX7/a;LS7/c;LY7/a;LY7/b;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public w()LM7/a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0}, LS7/e;->x()LM7/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public x()LM7/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, LS7/e;->c()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LS7/e;->a:LS7/f;

    .line 5
    .line 6
    iget-object v0, v0, LS7/f;->o:LM7/a;

    .line 7
    .line 8
    return-object v0
.end method

.method public z(LX7/a;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LS7/e;->b:LS7/g;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LS7/g;->h(LX7/a;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
