.class public final LRc/n;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LRc/n$b;
    }
.end annotation


# static fields
.field public static final f:LIc/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LIc/h<",
            "LIc/b;",
            ">;"
        }
    .end annotation
.end field

.field public static final g:LIc/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LIc/h<",
            "LIc/j;",
            ">;"
        }
    .end annotation
.end field

.field public static final h:LIc/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LIc/h<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final i:LIc/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LIc/h<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final j:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final k:LRc/n$a;

.field public static final l:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;",
            ">;"
        }
    .end annotation
.end field

.field public static final m:Ljava/util/ArrayDeque;


# instance fields
.field public final a:LLc/b;

.field public final b:Landroid/util/DisplayMetrics;

.field public final c:LLc/g;

.field public final d:Ljava/util/ArrayList;

.field public final e:LRc/s;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-string v0, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat"

    .line 2
    .line 3
    sget-object v1, LIc/b;->DEFAULT:LIc/b;

    .line 4
    .line 5
    invoke-static {v1, v0}, LIc/h;->a(Ljava/lang/Object;Ljava/lang/String;)LIc/h;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, LRc/n;->f:LIc/h;

    .line 10
    .line 11
    new-instance v0, LIc/h;

    .line 12
    .line 13
    sget-object v1, LIc/h;->e:LIc/h$a;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const-string v3, "com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace"

    .line 17
    .line 18
    invoke-direct {v0, v3, v2, v1}, LIc/h;-><init>(Ljava/lang/String;Ljava/lang/Object;LIc/h$b;)V

    .line 19
    .line 20
    .line 21
    sput-object v0, LRc/n;->g:LIc/h;

    .line 22
    .line 23
    sget-object v0, LRc/m;->a:LRc/m$e;

    .line 24
    .line 25
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 26
    .line 27
    const-string v1, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize"

    .line 28
    .line 29
    invoke-static {v0, v1}, LIc/h;->a(Ljava/lang/Object;Ljava/lang/String;)LIc/h;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sput-object v1, LRc/n;->h:LIc/h;

    .line 34
    .line 35
    const-string v1, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode"

    .line 36
    .line 37
    invoke-static {v0, v1}, LIc/h;->a(Ljava/lang/Object;Ljava/lang/String;)LIc/h;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, LRc/n;->i:LIc/h;

    .line 42
    .line 43
    new-instance v0, Ljava/util/HashSet;

    .line 44
    .line 45
    const-string v1, "image/vnd.wap.wbmp"

    .line 46
    .line 47
    const-string v2, "image/x-ico"

    .line 48
    .line 49
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 58
    .line 59
    .line 60
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    sput-object v0, LRc/n;->j:Ljava/util/Set;

    .line 65
    .line 66
    new-instance v0, LRc/n$a;

    .line 67
    .line 68
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 69
    .line 70
    .line 71
    sput-object v0, LRc/n;->k:LRc/n$a;

    .line 72
    .line 73
    sget-object v0, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->JPEG:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 74
    .line 75
    sget-object v1, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->PNG_A:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 76
    .line 77
    sget-object v2, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->PNG:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 78
    .line 79
    invoke-static {v0, v1, v2}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;Ljava/lang/Enum;Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    sput-object v0, LRc/n;->l:Ljava/util/Set;

    .line 88
    .line 89
    sget-object v0, Led/l;->a:[C

    .line 90
    .line 91
    new-instance v0, Ljava/util/ArrayDeque;

    .line 92
    .line 93
    const/4 v1, 0x0

    .line 94
    invoke-direct {v0, v1}, Ljava/util/ArrayDeque;-><init>(I)V

    .line 95
    .line 96
    .line 97
    sput-object v0, LRc/n;->m:Ljava/util/ArrayDeque;

    .line 98
    .line 99
    return-void
.end method

.method public constructor <init>(Ljava/util/ArrayList;Landroid/util/DisplayMetrics;LLc/b;LLc/g;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, LRc/s;->a()LRc/s;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, LRc/n;->e:LRc/s;

    .line 9
    .line 10
    iput-object p1, p0, LRc/n;->d:Ljava/util/ArrayList;

    .line 11
    .line 12
    const-string p1, "Argument must not be null"

    .line 13
    .line 14
    invoke-static {p2, p1}, LP0/o;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iput-object p2, p0, LRc/n;->b:Landroid/util/DisplayMetrics;

    .line 18
    .line 19
    invoke-static {p3, p1}, LP0/o;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iput-object p3, p0, LRc/n;->a:LLc/b;

    .line 23
    .line 24
    invoke-static {p4, p1}, LP0/o;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iput-object p4, p0, LRc/n;->c:LLc/g;

    .line 28
    .line 29
    return-void
.end method

.method public static c(LRc/t;Landroid/graphics/BitmapFactory$Options;LRc/n$b;LLc/b;)Landroid/graphics/Bitmap;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p1, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p2}, LRc/n$b;->a()V

    .line 6
    .line 7
    .line 8
    invoke-interface {p0}, LRc/t;->b()V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget v0, p1, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 12
    .line 13
    iget v1, p1, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 14
    .line 15
    iget-object v2, p1, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 16
    .line 17
    sget-object v3, LRc/B;->d:Ljava/util/concurrent/locks/Lock;

    .line 18
    .line 19
    invoke-interface {v3}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 20
    .line 21
    .line 22
    :try_start_0
    invoke-interface {p0, p1}, LRc/t;->a(Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;

    .line 23
    .line 24
    .line 25
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    invoke-interface {v3}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 27
    .line 28
    .line 29
    return-object p0

    .line 30
    :catch_0
    move-exception v3

    .line 31
    :try_start_1
    new-instance v4, Ljava/io/IOException;

    .line 32
    .line 33
    const-string v5, "Exception decoding bitmap, outWidth: "

    .line 34
    .line 35
    const-string v6, ", outHeight: "

    .line 36
    .line 37
    const-string v7, ", outMimeType: "

    .line 38
    .line 39
    invoke-static {v5, v0, v6, v1, v7}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v1, ", inBitmap: "

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    iget-object v1, p1, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 52
    .line 53
    invoke-static {v1}, LRc/n;->d(Landroid/graphics/Bitmap;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-direct {v4, v0, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 65
    .line 66
    .line 67
    const-string v0, "Downsampler"

    .line 68
    .line 69
    const/4 v1, 0x3

    .line 70
    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 71
    .line 72
    .line 73
    iget-object v0, p1, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 74
    .line 75
    if-eqz v0, :cond_1

    .line 76
    .line 77
    :try_start_2
    invoke-interface {p3, v0}, LLc/b;->c(Landroid/graphics/Bitmap;)V

    .line 78
    .line 79
    .line 80
    const/4 v0, 0x0

    .line 81
    iput-object v0, p1, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 82
    .line 83
    invoke-static {p0, p1, p2, p3}, LRc/n;->c(LRc/t;Landroid/graphics/BitmapFactory$Options;LRc/n$b;LLc/b;)Landroid/graphics/Bitmap;

    .line 84
    .line 85
    .line 86
    move-result-object p0
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 87
    sget-object p1, LRc/B;->d:Ljava/util/concurrent/locks/Lock;

    .line 88
    .line 89
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 90
    .line 91
    .line 92
    return-object p0

    .line 93
    :catch_1
    :try_start_3
    throw v4

    .line 94
    :cond_1
    throw v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 95
    :catchall_0
    move-exception p0

    .line 96
    sget-object p1, LRc/B;->d:Ljava/util/concurrent/locks/Lock;

    .line 97
    .line 98
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 99
    .line 100
    .line 101
    throw p0
.end method

.method public static d(Landroid/graphics/Bitmap;)Ljava/lang/String;
    .locals 3
    .annotation build Landroid/annotation/TargetApi;
        value = 0x13
    .end annotation

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v1, " ("

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getAllocationByteCount()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v1, ")"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    const-string v2, "["

    .line 31
    .line 32
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v2, "x"

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v2, "] "

    .line 55
    .line 56
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0
.end method

.method public static e(Landroid/graphics/BitmapFactory$Options;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->inTempStorage:[B

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iput-boolean v1, p0, Landroid/graphics/BitmapFactory$Options;->inDither:Z

    .line 6
    .line 7
    iput-boolean v1, p0, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    iput v2, p0, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 11
    .line 12
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 13
    .line 14
    iput-boolean v1, p0, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 15
    .line 16
    iput v1, p0, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 17
    .line 18
    iput v1, p0, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 19
    .line 20
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->inPreferredColorSpace:Landroid/graphics/ColorSpace;

    .line 21
    .line 22
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->outColorSpace:Landroid/graphics/ColorSpace;

    .line 23
    .line 24
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->outConfig:Landroid/graphics/Bitmap$Config;

    .line 25
    .line 26
    iput v1, p0, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 27
    .line 28
    iput v1, p0, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 29
    .line 30
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->outMimeType:Ljava/lang/String;

    .line 31
    .line 32
    iput-object v0, p0, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 33
    .line 34
    iput-boolean v2, p0, Landroid/graphics/BitmapFactory$Options;->inMutable:Z

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final a(LRc/t;IILIc/i;LRc/n$b;)LRc/e;
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p4

    .line 2
    .line 3
    iget-object v2, p0, LRc/n;->c:LLc/g;

    .line 4
    .line 5
    const/high16 v3, 0x10000

    .line 6
    .line 7
    const-class v4, [B

    .line 8
    .line 9
    invoke-virtual {v2, v3, v4}, LLc/g;->d(ILjava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    move-object v12, v2

    .line 14
    check-cast v12, [B

    .line 15
    .line 16
    const-class v2, LRc/n;

    .line 17
    .line 18
    monitor-enter v2

    .line 19
    :try_start_0
    sget-object v13, LRc/n;->m:Ljava/util/ArrayDeque;

    .line 20
    .line 21
    monitor-enter v13
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    :try_start_1
    invoke-virtual {v13}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Landroid/graphics/BitmapFactory$Options;

    .line 27
    .line 28
    monitor-exit v13
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 29
    if-nez v3, :cond_0

    .line 30
    .line 31
    :try_start_2
    new-instance v3, Landroid/graphics/BitmapFactory$Options;

    .line 32
    .line 33
    invoke-direct {v3}, Landroid/graphics/BitmapFactory$Options;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-static {v3}, LRc/n;->e(Landroid/graphics/BitmapFactory$Options;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception v0

    .line 41
    goto/16 :goto_3

    .line 42
    .line 43
    :cond_0
    :goto_0
    monitor-exit v2

    .line 44
    iput-object v12, v3, Landroid/graphics/BitmapFactory$Options;->inTempStorage:[B

    .line 45
    .line 46
    sget-object v2, LRc/n;->f:LIc/h;

    .line 47
    .line 48
    invoke-virtual {v0, v2}, LIc/i;->c(LIc/h;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    move-object v5, v2

    .line 53
    check-cast v5, LIc/b;

    .line 54
    .line 55
    sget-object v2, LRc/n;->g:LIc/h;

    .line 56
    .line 57
    invoke-virtual {v0, v2}, LIc/i;->c(LIc/h;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    move-object v6, v2

    .line 62
    check-cast v6, LIc/j;

    .line 63
    .line 64
    sget-object v2, LRc/m;->f:LIc/h;

    .line 65
    .line 66
    invoke-virtual {v0, v2}, LIc/i;->c(LIc/h;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    move-object v4, v2

    .line 71
    check-cast v4, LRc/m;

    .line 72
    .line 73
    sget-object v2, LRc/n;->h:LIc/h;

    .line 74
    .line 75
    invoke-virtual {v0, v2}, LIc/i;->c(LIc/h;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    check-cast v2, Ljava/lang/Boolean;

    .line 80
    .line 81
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 82
    .line 83
    .line 84
    move-result v10

    .line 85
    sget-object v2, LRc/n;->i:LIc/h;

    .line 86
    .line 87
    invoke-virtual {v0, v2}, LIc/i;->c(LIc/h;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    if-eqz v7, :cond_1

    .line 92
    .line 93
    invoke-virtual {v0, v2}, LIc/i;->c(LIc/h;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Ljava/lang/Boolean;

    .line 98
    .line 99
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_1

    .line 104
    .line 105
    const/4 v0, 0x1

    .line 106
    :goto_1
    move-object v1, p0

    .line 107
    move-object v2, p1

    .line 108
    move/from16 v8, p2

    .line 109
    .line 110
    move/from16 v9, p3

    .line 111
    .line 112
    move-object/from16 v11, p5

    .line 113
    .line 114
    move v7, v0

    .line 115
    goto :goto_2

    .line 116
    :cond_1
    const/4 v0, 0x0

    .line 117
    goto :goto_1

    .line 118
    :goto_2
    :try_start_3
    invoke-virtual/range {v1 .. v11}, LRc/n;->b(LRc/t;Landroid/graphics/BitmapFactory$Options;LRc/m;LIc/b;LIc/j;ZIIZLRc/n$b;)Landroid/graphics/Bitmap;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    iget-object v2, p0, LRc/n;->a:LLc/b;

    .line 123
    .line 124
    invoke-static {v2, v0}, LRc/e;->d(LLc/b;Landroid/graphics/Bitmap;)LRc/e;

    .line 125
    .line 126
    .line 127
    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 128
    invoke-static {v3}, LRc/n;->e(Landroid/graphics/BitmapFactory$Options;)V

    .line 129
    .line 130
    .line 131
    monitor-enter v13

    .line 132
    :try_start_4
    invoke-virtual {v13, v3}, Ljava/util/ArrayDeque;->offer(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    monitor-exit v13
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 136
    iget-object v1, p0, LRc/n;->c:LLc/g;

    .line 137
    .line 138
    invoke-virtual {v1, v12}, LLc/g;->h(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    return-object v0

    .line 142
    :catchall_1
    move-exception v0

    .line 143
    :try_start_5
    monitor-exit v13
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 144
    throw v0

    .line 145
    :catchall_2
    move-exception v0

    .line 146
    invoke-static {v3}, LRc/n;->e(Landroid/graphics/BitmapFactory$Options;)V

    .line 147
    .line 148
    .line 149
    sget-object v4, LRc/n;->m:Ljava/util/ArrayDeque;

    .line 150
    .line 151
    monitor-enter v4

    .line 152
    :try_start_6
    invoke-virtual {v4, v3}, Ljava/util/ArrayDeque;->offer(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    monitor-exit v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 156
    iget-object v1, p0, LRc/n;->c:LLc/g;

    .line 157
    .line 158
    invoke-virtual {v1, v12}, LLc/g;->h(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    throw v0

    .line 162
    :catchall_3
    move-exception v0

    .line 163
    :try_start_7
    monitor-exit v4
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 164
    throw v0

    .line 165
    :catchall_4
    move-exception v0

    .line 166
    :try_start_8
    monitor-exit v13
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 167
    :try_start_9
    throw v0

    .line 168
    :goto_3
    monitor-exit v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 169
    throw v0
.end method

.method public final b(LRc/t;Landroid/graphics/BitmapFactory$Options;LRc/m;LIc/b;LIc/j;ZIIZLRc/n$b;)Landroid/graphics/Bitmap;
    .locals 28
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v5, p10

    .line 10
    .line 11
    const/4 v6, 0x1

    .line 12
    sget v7, Led/h;->a:I

    .line 13
    .line 14
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 15
    .line 16
    .line 17
    iput-boolean v6, v2, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 18
    .line 19
    iget-object v7, v0, LRc/n;->a:LLc/b;

    .line 20
    .line 21
    invoke-static {v1, v2, v5, v7}, LRc/n;->c(LRc/t;Landroid/graphics/BitmapFactory$Options;LRc/n$b;LLc/b;)Landroid/graphics/Bitmap;

    .line 22
    .line 23
    .line 24
    const/4 v8, 0x0

    .line 25
    iput-boolean v8, v2, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 26
    .line 27
    iget v9, v2, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 28
    .line 29
    iget v10, v2, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 30
    .line 31
    filled-new-array {v9, v10}, [I

    .line 32
    .line 33
    .line 34
    move-result-object v9

    .line 35
    aget v10, v9, v8

    .line 36
    .line 37
    aget v9, v9, v6

    .line 38
    .line 39
    const/4 v11, -0x1

    .line 40
    if-eq v10, v11, :cond_1

    .line 41
    .line 42
    if-ne v9, v11, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    move/from16 v11, p6

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    :goto_0
    move v11, v8

    .line 49
    :goto_1
    invoke-interface {v1}, LRc/t;->c()I

    .line 50
    .line 51
    .line 52
    move-result v12

    .line 53
    const/16 v13, 0x5a

    .line 54
    .line 55
    const/16 v14, 0x10e

    .line 56
    .line 57
    packed-switch v12, :pswitch_data_0

    .line 58
    .line 59
    .line 60
    move v15, v8

    .line 61
    goto :goto_2

    .line 62
    :pswitch_0
    move v15, v14

    .line 63
    goto :goto_2

    .line 64
    :pswitch_1
    move v15, v13

    .line 65
    goto :goto_2

    .line 66
    :pswitch_2
    const/16 v15, 0xb4

    .line 67
    .line 68
    :goto_2
    packed-switch v12, :pswitch_data_1

    .line 69
    .line 70
    .line 71
    move/from16 v16, v8

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :pswitch_3
    move/from16 v16, v6

    .line 75
    .line 76
    :goto_3
    const/high16 v8, -0x80000000

    .line 77
    .line 78
    move/from16 v6, p7

    .line 79
    .line 80
    if-ne v6, v8, :cond_4

    .line 81
    .line 82
    if-eq v15, v13, :cond_3

    .line 83
    .line 84
    if-ne v15, v14, :cond_2

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_2
    move/from16 v14, p8

    .line 88
    .line 89
    move v6, v10

    .line 90
    goto :goto_5

    .line 91
    :cond_3
    :goto_4
    move/from16 v14, p8

    .line 92
    .line 93
    move v6, v9

    .line 94
    goto :goto_5

    .line 95
    :cond_4
    move/from16 v14, p8

    .line 96
    .line 97
    :goto_5
    if-ne v14, v8, :cond_7

    .line 98
    .line 99
    if-eq v15, v13, :cond_6

    .line 100
    .line 101
    const/16 v8, 0x10e

    .line 102
    .line 103
    if-ne v15, v8, :cond_5

    .line 104
    .line 105
    goto :goto_6

    .line 106
    :cond_5
    move v14, v9

    .line 107
    goto :goto_7

    .line 108
    :cond_6
    :goto_6
    move v14, v10

    .line 109
    :cond_7
    :goto_7
    invoke-interface {v1}, LRc/t;->d()Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 110
    .line 111
    .line 112
    move-result-object v8

    .line 113
    const/16 p8, 0x0

    .line 114
    .line 115
    const/high16 v18, 0x3f800000    # 1.0f

    .line 116
    .line 117
    const-string v13, "Downsampler"

    .line 118
    .line 119
    if-lez v10, :cond_8

    .line 120
    .line 121
    if-gtz v9, :cond_9

    .line 122
    .line 123
    :cond_8
    move v4, v10

    .line 124
    move/from16 v19, v11

    .line 125
    .line 126
    move/from16 v17, v12

    .line 127
    .line 128
    const/4 v0, 0x3

    .line 129
    goto/16 :goto_12

    .line 130
    .line 131
    :cond_9
    move/from16 v17, v12

    .line 132
    .line 133
    const/16 v12, 0x5a

    .line 134
    .line 135
    if-eq v15, v12, :cond_b

    .line 136
    .line 137
    const/16 v12, 0x10e

    .line 138
    .line 139
    if-ne v15, v12, :cond_a

    .line 140
    .line 141
    goto :goto_8

    .line 142
    :cond_a
    move v15, v9

    .line 143
    move v12, v10

    .line 144
    goto :goto_9

    .line 145
    :cond_b
    :goto_8
    move v12, v9

    .line 146
    move v15, v10

    .line 147
    :goto_9
    invoke-virtual {v3, v12, v15, v6, v14}, LRc/m;->b(IIII)F

    .line 148
    .line 149
    .line 150
    move-result v4

    .line 151
    cmpg-float v19, v4, p8

    .line 152
    .line 153
    if-lez v19, :cond_19

    .line 154
    .line 155
    move/from16 v19, v11

    .line 156
    .line 157
    invoke-virtual {v3, v12, v15, v6, v14}, LRc/m;->a(IIII)LRc/m$g;

    .line 158
    .line 159
    .line 160
    move-result-object v11

    .line 161
    if-eqz v11, :cond_18

    .line 162
    .line 163
    int-to-float v0, v12

    .line 164
    move/from16 p6, v0

    .line 165
    .line 166
    mul-float v0, v4, p6

    .line 167
    .line 168
    move/from16 v21, v9

    .line 169
    .line 170
    move/from16 v20, v10

    .line 171
    .line 172
    float-to-double v9, v0

    .line 173
    const-wide/high16 v22, 0x3fe0000000000000L    # 0.5

    .line 174
    .line 175
    add-double v9, v9, v22

    .line 176
    .line 177
    double-to-int v0, v9

    .line 178
    int-to-float v9, v15

    .line 179
    mul-float v10, v4, v9

    .line 180
    .line 181
    move/from16 v24, v9

    .line 182
    .line 183
    float-to-double v9, v10

    .line 184
    add-double v9, v9, v22

    .line 185
    .line 186
    double-to-int v9, v9

    .line 187
    div-int v0, v12, v0

    .line 188
    .line 189
    div-int v9, v15, v9

    .line 190
    .line 191
    sget-object v10, LRc/m$g;->MEMORY:LRc/m$g;

    .line 192
    .line 193
    if-ne v11, v10, :cond_c

    .line 194
    .line 195
    invoke-static {v0, v9}, Ljava/lang/Math;->max(II)I

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    goto :goto_a

    .line 200
    :cond_c
    invoke-static {v0, v9}, Ljava/lang/Math;->min(II)I

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    :goto_a
    invoke-static {v0}, Ljava/lang/Integer;->highestOneBit(I)I

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    const/4 v9, 0x1

    .line 209
    invoke-static {v9, v0}, Ljava/lang/Math;->max(II)I

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    if-ne v11, v10, :cond_d

    .line 214
    .line 215
    int-to-float v10, v0

    .line 216
    div-float v4, v18, v4

    .line 217
    .line 218
    cmpg-float v4, v10, v4

    .line 219
    .line 220
    if-gez v4, :cond_d

    .line 221
    .line 222
    shl-int/2addr v0, v9

    .line 223
    :cond_d
    iput v0, v2, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 224
    .line 225
    sget-object v4, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->JPEG:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 226
    .line 227
    if-ne v8, v4, :cond_e

    .line 228
    .line 229
    const/16 v4, 0x8

    .line 230
    .line 231
    invoke-static {v0, v4}, Ljava/lang/Math;->min(II)I

    .line 232
    .line 233
    .line 234
    move-result v8

    .line 235
    int-to-float v8, v8

    .line 236
    div-float v9, p6, v8

    .line 237
    .line 238
    float-to-double v9, v9

    .line 239
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 240
    .line 241
    .line 242
    move-result-wide v9

    .line 243
    double-to-int v9, v9

    .line 244
    div-float v8, v24, v8

    .line 245
    .line 246
    float-to-double v10, v8

    .line 247
    invoke-static {v10, v11}, Ljava/lang/Math;->ceil(D)D

    .line 248
    .line 249
    .line 250
    move-result-wide v10

    .line 251
    double-to-int v8, v10

    .line 252
    div-int/2addr v0, v4

    .line 253
    if-lez v0, :cond_14

    .line 254
    .line 255
    div-int/2addr v9, v0

    .line 256
    div-int/2addr v8, v0

    .line 257
    goto :goto_d

    .line 258
    :cond_e
    sget-object v4, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->PNG:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 259
    .line 260
    if-eq v8, v4, :cond_13

    .line 261
    .line 262
    sget-object v4, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->PNG_A:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 263
    .line 264
    if-ne v8, v4, :cond_f

    .line 265
    .line 266
    goto :goto_c

    .line 267
    :cond_f
    invoke-virtual {v8}, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->isWebp()Z

    .line 268
    .line 269
    .line 270
    move-result v4

    .line 271
    if-eqz v4, :cond_10

    .line 272
    .line 273
    int-to-float v0, v0

    .line 274
    div-float v4, p6, v0

    .line 275
    .line 276
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 277
    .line 278
    .line 279
    move-result v9

    .line 280
    div-float v0, v24, v0

    .line 281
    .line 282
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 283
    .line 284
    .line 285
    move-result v8

    .line 286
    goto :goto_d

    .line 287
    :cond_10
    rem-int v4, v12, v0

    .line 288
    .line 289
    if-nez v4, :cond_11

    .line 290
    .line 291
    rem-int v4, v15, v0

    .line 292
    .line 293
    if-eqz v4, :cond_12

    .line 294
    .line 295
    :cond_11
    const/4 v9, 0x1

    .line 296
    goto :goto_b

    .line 297
    :cond_12
    div-int v9, v12, v0

    .line 298
    .line 299
    div-int v8, v15, v0

    .line 300
    .line 301
    goto :goto_d

    .line 302
    :goto_b
    iput-boolean v9, v2, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 303
    .line 304
    invoke-static {v1, v2, v5, v7}, LRc/n;->c(LRc/t;Landroid/graphics/BitmapFactory$Options;LRc/n$b;LLc/b;)Landroid/graphics/Bitmap;

    .line 305
    .line 306
    .line 307
    const/4 v0, 0x0

    .line 308
    iput-boolean v0, v2, Landroid/graphics/BitmapFactory$Options;->inJustDecodeBounds:Z

    .line 309
    .line 310
    iget v4, v2, Landroid/graphics/BitmapFactory$Options;->outWidth:I

    .line 311
    .line 312
    iget v8, v2, Landroid/graphics/BitmapFactory$Options;->outHeight:I

    .line 313
    .line 314
    filled-new-array {v4, v8}, [I

    .line 315
    .line 316
    .line 317
    move-result-object v4

    .line 318
    aget v8, v4, v0

    .line 319
    .line 320
    aget v0, v4, v9

    .line 321
    .line 322
    move v9, v8

    .line 323
    move v8, v0

    .line 324
    goto :goto_d

    .line 325
    :cond_13
    :goto_c
    int-to-float v0, v0

    .line 326
    div-float v4, p6, v0

    .line 327
    .line 328
    float-to-double v8, v4

    .line 329
    invoke-static {v8, v9}, Ljava/lang/Math;->floor(D)D

    .line 330
    .line 331
    .line 332
    move-result-wide v8

    .line 333
    double-to-int v9, v8

    .line 334
    div-float v0, v24, v0

    .line 335
    .line 336
    float-to-double v10, v0

    .line 337
    invoke-static {v10, v11}, Ljava/lang/Math;->floor(D)D

    .line 338
    .line 339
    .line 340
    move-result-wide v10

    .line 341
    double-to-int v8, v10

    .line 342
    :cond_14
    :goto_d
    invoke-virtual {v3, v9, v8, v6, v14}, LRc/m;->b(IIII)F

    .line 343
    .line 344
    .line 345
    move-result v0

    .line 346
    float-to-double v3, v0

    .line 347
    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    .line 348
    .line 349
    cmpg-double v0, v3, v8

    .line 350
    .line 351
    if-gtz v0, :cond_15

    .line 352
    .line 353
    move-wide v10, v3

    .line 354
    goto :goto_e

    .line 355
    :cond_15
    div-double v10, v8, v3

    .line 356
    .line 357
    :goto_e
    const-wide v24, 0x41dfffffffc00000L    # 2.147483647E9

    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    mul-double v10, v10, v24

    .line 363
    .line 364
    invoke-static {v10, v11}, Ljava/lang/Math;->round(D)J

    .line 365
    .line 366
    .line 367
    move-result-wide v10

    .line 368
    long-to-int v10, v10

    .line 369
    int-to-double v11, v10

    .line 370
    mul-double/2addr v11, v3

    .line 371
    add-double v11, v11, v22

    .line 372
    .line 373
    double-to-int v11, v11

    .line 374
    int-to-float v12, v11

    .line 375
    int-to-float v10, v10

    .line 376
    div-float/2addr v12, v10

    .line 377
    move-wide/from16 v26, v8

    .line 378
    .line 379
    float-to-double v8, v12

    .line 380
    div-double v8, v3, v8

    .line 381
    .line 382
    int-to-double v10, v11

    .line 383
    mul-double/2addr v8, v10

    .line 384
    add-double v8, v8, v22

    .line 385
    .line 386
    double-to-int v8, v8

    .line 387
    iput v8, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 388
    .line 389
    if-gtz v0, :cond_16

    .line 390
    .line 391
    goto :goto_f

    .line 392
    :cond_16
    div-double v3, v26, v3

    .line 393
    .line 394
    :goto_f
    mul-double v3, v3, v24

    .line 395
    .line 396
    invoke-static {v3, v4}, Ljava/lang/Math;->round(D)J

    .line 397
    .line 398
    .line 399
    move-result-wide v3

    .line 400
    long-to-int v0, v3

    .line 401
    iput v0, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 402
    .line 403
    iget v3, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 404
    .line 405
    if-lez v3, :cond_17

    .line 406
    .line 407
    if-lez v0, :cond_17

    .line 408
    .line 409
    if-eq v3, v0, :cond_17

    .line 410
    .line 411
    const/4 v9, 0x1

    .line 412
    iput-boolean v9, v2, Landroid/graphics/BitmapFactory$Options;->inScaled:Z

    .line 413
    .line 414
    :goto_10
    const/4 v0, 0x2

    .line 415
    goto :goto_11

    .line 416
    :cond_17
    const/4 v0, 0x0

    .line 417
    iput v0, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 418
    .line 419
    iput v0, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 420
    .line 421
    goto :goto_10

    .line 422
    :goto_11
    invoke-static {v13, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 423
    .line 424
    .line 425
    move-object/from16 v0, p0

    .line 426
    .line 427
    move/from16 v4, v20

    .line 428
    .line 429
    move/from16 v9, v21

    .line 430
    .line 431
    goto :goto_13

    .line 432
    :cond_18
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 433
    .line 434
    const-string v1, "Cannot round with null rounding"

    .line 435
    .line 436
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 437
    .line 438
    .line 439
    throw v0

    .line 440
    :cond_19
    move/from16 v21, v9

    .line 441
    .line 442
    move/from16 v20, v10

    .line 443
    .line 444
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 445
    .line 446
    new-instance v1, Ljava/lang/StringBuilder;

    .line 447
    .line 448
    const-string v2, "Cannot scale with factor: "

    .line 449
    .line 450
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 451
    .line 452
    .line 453
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 454
    .line 455
    .line 456
    const-string v2, " from: "

    .line 457
    .line 458
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 459
    .line 460
    .line 461
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 462
    .line 463
    .line 464
    const-string v2, ", source: ["

    .line 465
    .line 466
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 467
    .line 468
    .line 469
    const-string v2, "x"

    .line 470
    .line 471
    const-string v3, "], target: ["

    .line 472
    .line 473
    move/from16 v4, v20

    .line 474
    .line 475
    invoke-static {v1, v4, v2, v9, v3}, LI3/d;->f(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 476
    .line 477
    .line 478
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 479
    .line 480
    .line 481
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 482
    .line 483
    .line 484
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 485
    .line 486
    .line 487
    const-string v2, "]"

    .line 488
    .line 489
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 490
    .line 491
    .line 492
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 493
    .line 494
    .line 495
    move-result-object v1

    .line 496
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 497
    .line 498
    .line 499
    throw v0

    .line 500
    :goto_12
    invoke-static {v13, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 501
    .line 502
    .line 503
    move-result v3

    .line 504
    if-eqz v3, :cond_1a

    .line 505
    .line 506
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 507
    .line 508
    .line 509
    :cond_1a
    move-object/from16 v0, p0

    .line 510
    .line 511
    :goto_13
    iget-object v3, v0, LRc/n;->e:LRc/s;

    .line 512
    .line 513
    move/from16 v10, v16

    .line 514
    .line 515
    move/from16 v8, v19

    .line 516
    .line 517
    invoke-virtual {v3, v6, v14, v8, v10}, LRc/s;->b(IIZZ)Z

    .line 518
    .line 519
    .line 520
    move-result v3

    .line 521
    if-eqz v3, :cond_1b

    .line 522
    .line 523
    sget-object v8, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    .line 524
    .line 525
    iput-object v8, v2, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 526
    .line 527
    const/4 v8, 0x0

    .line 528
    iput-boolean v8, v2, Landroid/graphics/BitmapFactory$Options;->inMutable:Z

    .line 529
    .line 530
    goto :goto_14

    .line 531
    :cond_1b
    const/4 v8, 0x0

    .line 532
    :goto_14
    if-eqz v3, :cond_1d

    .line 533
    .line 534
    :cond_1c
    const/4 v3, 0x1

    .line 535
    goto :goto_17

    .line 536
    :cond_1d
    sget-object v3, LIc/b;->PREFER_ARGB_8888:LIc/b;

    .line 537
    .line 538
    move-object/from16 v10, p4

    .line 539
    .line 540
    if-eq v10, v3, :cond_20

    .line 541
    .line 542
    :try_start_0
    invoke-interface {v1}, LRc/t;->d()Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    .line 543
    .line 544
    .line 545
    move-result-object v3

    .line 546
    invoke-virtual {v3}, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->hasAlpha()Z

    .line 547
    .line 548
    .line 549
    move-result v3
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 550
    goto :goto_15

    .line 551
    :catch_0
    const/4 v3, 0x3

    .line 552
    invoke-static {v13, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 553
    .line 554
    .line 555
    move-result v3

    .line 556
    if-eqz v3, :cond_1e

    .line 557
    .line 558
    invoke-static {v10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 559
    .line 560
    .line 561
    :cond_1e
    move v3, v8

    .line 562
    :goto_15
    if-eqz v3, :cond_1f

    .line 563
    .line 564
    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 565
    .line 566
    goto :goto_16

    .line 567
    :cond_1f
    sget-object v3, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 568
    .line 569
    :goto_16
    iput-object v3, v2, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 570
    .line 571
    sget-object v10, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 572
    .line 573
    if-ne v3, v10, :cond_1c

    .line 574
    .line 575
    const/4 v3, 0x1

    .line 576
    iput-boolean v3, v2, Landroid/graphics/BitmapFactory$Options;->inDither:Z

    .line 577
    .line 578
    goto :goto_17

    .line 579
    :cond_20
    const/4 v3, 0x1

    .line 580
    sget-object v10, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 581
    .line 582
    iput-object v10, v2, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 583
    .line 584
    :goto_17
    if-ltz v4, :cond_21

    .line 585
    .line 586
    if-ltz v9, :cond_21

    .line 587
    .line 588
    if-eqz p9, :cond_21

    .line 589
    .line 590
    goto :goto_1a

    .line 591
    :cond_21
    iget v6, v2, Landroid/graphics/BitmapFactory$Options;->inTargetDensity:I

    .line 592
    .line 593
    if-lez v6, :cond_22

    .line 594
    .line 595
    iget v10, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 596
    .line 597
    if-lez v10, :cond_22

    .line 598
    .line 599
    if-eq v6, v10, :cond_22

    .line 600
    .line 601
    move v10, v3

    .line 602
    goto :goto_18

    .line 603
    :cond_22
    move v10, v8

    .line 604
    :goto_18
    if-eqz v10, :cond_23

    .line 605
    .line 606
    int-to-float v6, v6

    .line 607
    iget v10, v2, Landroid/graphics/BitmapFactory$Options;->inDensity:I

    .line 608
    .line 609
    int-to-float v10, v10

    .line 610
    div-float/2addr v6, v10

    .line 611
    goto :goto_19

    .line 612
    :cond_23
    move/from16 v6, v18

    .line 613
    .line 614
    :goto_19
    iget v10, v2, Landroid/graphics/BitmapFactory$Options;->inSampleSize:I

    .line 615
    .line 616
    int-to-float v4, v4

    .line 617
    int-to-float v10, v10

    .line 618
    div-float/2addr v4, v10

    .line 619
    float-to-double v11, v4

    .line 620
    invoke-static {v11, v12}, Ljava/lang/Math;->ceil(D)D

    .line 621
    .line 622
    .line 623
    move-result-wide v11

    .line 624
    double-to-int v4, v11

    .line 625
    int-to-float v9, v9

    .line 626
    div-float/2addr v9, v10

    .line 627
    float-to-double v9, v9

    .line 628
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 629
    .line 630
    .line 631
    move-result-wide v9

    .line 632
    double-to-int v9, v9

    .line 633
    int-to-float v4, v4

    .line 634
    mul-float/2addr v4, v6

    .line 635
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 636
    .line 637
    .line 638
    move-result v4

    .line 639
    int-to-float v9, v9

    .line 640
    mul-float/2addr v9, v6

    .line 641
    invoke-static {v9}, Ljava/lang/Math;->round(F)I

    .line 642
    .line 643
    .line 644
    move-result v14

    .line 645
    const/4 v6, 0x2

    .line 646
    invoke-static {v13, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 647
    .line 648
    .line 649
    move v6, v4

    .line 650
    :goto_1a
    if-lez v6, :cond_26

    .line 651
    .line 652
    if-lez v14, :cond_26

    .line 653
    .line 654
    iget-object v4, v2, Landroid/graphics/BitmapFactory$Options;->inPreferredConfig:Landroid/graphics/Bitmap$Config;

    .line 655
    .line 656
    sget-object v9, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    .line 657
    .line 658
    if-ne v4, v9, :cond_24

    .line 659
    .line 660
    goto :goto_1c

    .line 661
    :cond_24
    iget-object v9, v2, Landroid/graphics/BitmapFactory$Options;->outConfig:Landroid/graphics/Bitmap$Config;

    .line 662
    .line 663
    if-nez v9, :cond_25

    .line 664
    .line 665
    goto :goto_1b

    .line 666
    :cond_25
    move-object v4, v9

    .line 667
    :goto_1b
    invoke-interface {v7, v6, v14, v4}, LLc/b;->b(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 668
    .line 669
    .line 670
    move-result-object v4

    .line 671
    iput-object v4, v2, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 672
    .line 673
    :cond_26
    :goto_1c
    if-eqz p5, :cond_29

    .line 674
    .line 675
    sget-object v4, LIc/j;->DISPLAY_P3:LIc/j;

    .line 676
    .line 677
    move-object/from16 v6, p5

    .line 678
    .line 679
    if-ne v6, v4, :cond_27

    .line 680
    .line 681
    iget-object v4, v2, Landroid/graphics/BitmapFactory$Options;->outColorSpace:Landroid/graphics/ColorSpace;

    .line 682
    .line 683
    if-eqz v4, :cond_27

    .line 684
    .line 685
    invoke-virtual {v4}, Landroid/graphics/ColorSpace;->isWideGamut()Z

    .line 686
    .line 687
    .line 688
    move-result v4

    .line 689
    if-eqz v4, :cond_27

    .line 690
    .line 691
    move v6, v3

    .line 692
    goto :goto_1d

    .line 693
    :cond_27
    move v6, v8

    .line 694
    :goto_1d
    if-eqz v6, :cond_28

    .line 695
    .line 696
    sget-object v3, Landroid/graphics/ColorSpace$Named;->DISPLAY_P3:Landroid/graphics/ColorSpace$Named;

    .line 697
    .line 698
    goto :goto_1e

    .line 699
    :cond_28
    sget-object v3, Landroid/graphics/ColorSpace$Named;->SRGB:Landroid/graphics/ColorSpace$Named;

    .line 700
    .line 701
    :goto_1e
    invoke-static {v3}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 702
    .line 703
    .line 704
    move-result-object v3

    .line 705
    iput-object v3, v2, Landroid/graphics/BitmapFactory$Options;->inPreferredColorSpace:Landroid/graphics/ColorSpace;

    .line 706
    .line 707
    :cond_29
    invoke-static {v1, v2, v5, v7}, LRc/n;->c(LRc/t;Landroid/graphics/BitmapFactory$Options;LRc/n$b;LLc/b;)Landroid/graphics/Bitmap;

    .line 708
    .line 709
    .line 710
    move-result-object v1

    .line 711
    invoke-interface {v5, v7, v1}, LRc/n$b;->b(LLc/b;Landroid/graphics/Bitmap;)V

    .line 712
    .line 713
    .line 714
    const/4 v6, 0x2

    .line 715
    invoke-static {v13, v6}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 716
    .line 717
    .line 718
    move-result v3

    .line 719
    if-eqz v3, :cond_2a

    .line 720
    .line 721
    invoke-static {v1}, LRc/n;->d(Landroid/graphics/Bitmap;)Ljava/lang/String;

    .line 722
    .line 723
    .line 724
    iget-object v2, v2, Landroid/graphics/BitmapFactory$Options;->inBitmap:Landroid/graphics/Bitmap;

    .line 725
    .line 726
    invoke-static {v2}, LRc/n;->d(Landroid/graphics/Bitmap;)Ljava/lang/String;

    .line 727
    .line 728
    .line 729
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 730
    .line 731
    .line 732
    move-result-object v2

    .line 733
    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 734
    .line 735
    .line 736
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    .line 737
    .line 738
    .line 739
    :cond_2a
    if-eqz v1, :cond_2c

    .line 740
    .line 741
    iget-object v0, v0, LRc/n;->b:Landroid/util/DisplayMetrics;

    .line 742
    .line 743
    iget v0, v0, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 744
    .line 745
    invoke-virtual {v1, v0}, Landroid/graphics/Bitmap;->setDensity(I)V

    .line 746
    .line 747
    .line 748
    packed-switch v17, :pswitch_data_2

    .line 749
    .line 750
    .line 751
    move-object v3, v1

    .line 752
    goto/16 :goto_21

    .line 753
    .line 754
    :pswitch_4
    new-instance v0, Landroid/graphics/Matrix;

    .line 755
    .line 756
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 757
    .line 758
    .line 759
    const/high16 v2, 0x43340000    # 180.0f

    .line 760
    .line 761
    const/high16 v3, 0x42b40000    # 90.0f

    .line 762
    .line 763
    const/high16 v4, -0x3d4c0000    # -90.0f

    .line 764
    .line 765
    const/high16 v5, -0x40800000    # -1.0f

    .line 766
    .line 767
    packed-switch v17, :pswitch_data_3

    .line 768
    .line 769
    .line 770
    goto :goto_1f

    .line 771
    :pswitch_5
    invoke-virtual {v0, v4}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 772
    .line 773
    .line 774
    goto :goto_1f

    .line 775
    :pswitch_6
    invoke-virtual {v0, v4}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 776
    .line 777
    .line 778
    move/from16 v4, v18

    .line 779
    .line 780
    invoke-virtual {v0, v5, v4}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 781
    .line 782
    .line 783
    goto :goto_1f

    .line 784
    :pswitch_7
    invoke-virtual {v0, v3}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 785
    .line 786
    .line 787
    goto :goto_1f

    .line 788
    :pswitch_8
    move/from16 v4, v18

    .line 789
    .line 790
    invoke-virtual {v0, v3}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 791
    .line 792
    .line 793
    invoke-virtual {v0, v5, v4}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 794
    .line 795
    .line 796
    goto :goto_1f

    .line 797
    :pswitch_9
    move/from16 v4, v18

    .line 798
    .line 799
    invoke-virtual {v0, v2}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 800
    .line 801
    .line 802
    invoke-virtual {v0, v5, v4}, Landroid/graphics/Matrix;->postScale(FF)Z

    .line 803
    .line 804
    .line 805
    goto :goto_1f

    .line 806
    :pswitch_a
    invoke-virtual {v0, v2}, Landroid/graphics/Matrix;->setRotate(F)V

    .line 807
    .line 808
    .line 809
    goto :goto_1f

    .line 810
    :pswitch_b
    move/from16 v4, v18

    .line 811
    .line 812
    invoke-virtual {v0, v5, v4}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 813
    .line 814
    .line 815
    :goto_1f
    new-instance v2, Landroid/graphics/RectF;

    .line 816
    .line 817
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 818
    .line 819
    .line 820
    move-result v3

    .line 821
    int-to-float v3, v3

    .line 822
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 823
    .line 824
    .line 825
    move-result v4

    .line 826
    int-to-float v4, v4

    .line 827
    move/from16 v5, p8

    .line 828
    .line 829
    invoke-direct {v2, v5, v5, v3, v4}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 830
    .line 831
    .line 832
    invoke-virtual {v0, v2}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    .line 833
    .line 834
    .line 835
    invoke-virtual {v2}, Landroid/graphics/RectF;->width()F

    .line 836
    .line 837
    .line 838
    move-result v3

    .line 839
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 840
    .line 841
    .line 842
    move-result v3

    .line 843
    invoke-virtual {v2}, Landroid/graphics/RectF;->height()F

    .line 844
    .line 845
    .line 846
    move-result v4

    .line 847
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 848
    .line 849
    .line 850
    move-result v4

    .line 851
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 852
    .line 853
    .line 854
    move-result-object v5

    .line 855
    if-eqz v5, :cond_2b

    .line 856
    .line 857
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 858
    .line 859
    .line 860
    move-result-object v5

    .line 861
    goto :goto_20

    .line 862
    :cond_2b
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 863
    .line 864
    :goto_20
    invoke-interface {v7, v3, v4, v5}, LLc/b;->e(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 865
    .line 866
    .line 867
    move-result-object v3

    .line 868
    iget v4, v2, Landroid/graphics/RectF;->left:F

    .line 869
    .line 870
    neg-float v4, v4

    .line 871
    iget v2, v2, Landroid/graphics/RectF;->top:F

    .line 872
    .line 873
    neg-float v2, v2

    .line 874
    invoke-virtual {v0, v4, v2}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 875
    .line 876
    .line 877
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->hasAlpha()Z

    .line 878
    .line 879
    .line 880
    move-result v2

    .line 881
    invoke-virtual {v3, v2}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V

    .line 882
    .line 883
    .line 884
    invoke-static {v1, v3, v0}, LRc/B;->a(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Matrix;)V

    .line 885
    .line 886
    .line 887
    :goto_21
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 888
    .line 889
    .line 890
    move-result v0

    .line 891
    if-nez v0, :cond_2d

    .line 892
    .line 893
    invoke-interface {v7, v1}, LLc/b;->c(Landroid/graphics/Bitmap;)V

    .line 894
    .line 895
    .line 896
    goto :goto_22

    .line 897
    :cond_2c
    const/4 v3, 0x0

    .line 898
    :cond_2d
    :goto_22
    return-object v3

    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x2
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x2
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
    .end packed-switch

    :pswitch_data_3
    .packed-switch 0x2
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
    .end packed-switch
.end method
