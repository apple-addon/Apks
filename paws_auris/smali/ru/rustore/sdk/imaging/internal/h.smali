.class public final Lru/rustore/sdk/imaging/internal/h;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final a:Ljava/util/concurrent/ExecutorService;

.field public final b:Lru/rustore/sdk/imaging/internal/b;

.field public final c:Lru/rustore/sdk/imaging/internal/c;

.field public final d:Lru/rustore/sdk/imaging/internal/i;

.field public final e:Lru/rustore/sdk/imaging/internal/j;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/ThreadPoolExecutor;Lru/rustore/sdk/imaging/internal/b;Lru/rustore/sdk/imaging/internal/c;Lru/rustore/sdk/imaging/internal/i;Lru/rustore/sdk/imaging/internal/j;)V
    .locals 1

    .line 1
    const-string v0, "executorService"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "bitmapKeyRepository"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "bitmapRepository"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "imageViewDelegate"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "isValidUrlUseCase"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lru/rustore/sdk/imaging/internal/h;->a:Ljava/util/concurrent/ExecutorService;

    .line 30
    .line 31
    iput-object p2, p0, Lru/rustore/sdk/imaging/internal/h;->b:Lru/rustore/sdk/imaging/internal/b;

    .line 32
    .line 33
    iput-object p3, p0, Lru/rustore/sdk/imaging/internal/h;->c:Lru/rustore/sdk/imaging/internal/c;

    .line 34
    .line 35
    iput-object p4, p0, Lru/rustore/sdk/imaging/internal/h;->d:Lru/rustore/sdk/imaging/internal/i;

    .line 36
    .line 37
    iput-object p5, p0, Lru/rustore/sdk/imaging/internal/h;->e:Lru/rustore/sdk/imaging/internal/j;

    .line 38
    .line 39
    return-void
.end method

.method public static final a(Lru/rustore/sdk/imaging/internal/h;Lru/rustore/sdk/imaging/model/ImageRequest;Lru/rustore/sdk/imaging/internal/a;)V
    .locals 2

    .line 54
    :try_start_0
    iget-object v0, p0, Lru/rustore/sdk/imaging/internal/h;->c:Lru/rustore/sdk/imaging/internal/c;

    .line 55
    iget-object v1, p1, Lru/rustore/sdk/imaging/model/ImageRequest;->B:Ljava/lang/String;

    .line 56
    invoke-virtual {v0, v1, p2}, Lru/rustore/sdk/imaging/internal/c;->a(Ljava/lang/String;Lru/rustore/sdk/imaging/internal/a;)Landroid/graphics/Bitmap;

    move-result-object p2

    if-eqz p2, :cond_0

    .line 57
    invoke-virtual {p0, p2, p1}, Lru/rustore/sdk/imaging/internal/h;->a(Landroid/graphics/Bitmap;Lru/rustore/sdk/imaging/model/ImageRequest;)V

    .line 58
    sget-object p2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    goto :goto_1

    .line 59
    :goto_0
    invoke-static {p2}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object p2

    .line 60
    :goto_1
    invoke-static {p2}, Lkotlin/Result;->exceptionOrNull-impl(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p2

    if-eqz p2, :cond_1

    .line 61
    iget-object p0, p0, Lru/rustore/sdk/imaging/internal/h;->d:Lru/rustore/sdk/imaging/internal/i;

    invoke-virtual {p0, p1}, Lru/rustore/sdk/imaging/internal/i;->a(Lru/rustore/sdk/imaging/model/ImageRequest;)V

    :cond_1
    return-void
.end method


# virtual methods
.method public final a(Landroid/graphics/Bitmap;Lru/rustore/sdk/imaging/model/ImageRequest;)V
    .locals 4

    .line 1
    iget-object v0, p2, Lru/rustore/sdk/imaging/model/ImageRequest;->Х:Ljava/util/List;

    .line 2
    :try_start_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object v1

    if-nez v1, :cond_0

    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isMutable()Z

    move-result v2

    invoke-virtual {p1, v1, v2}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    .line 3
    :goto_1
    invoke-static {p1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object p1

    .line 4
    :goto_2
    instance-of v1, p1, Lkotlin/Result$Failure;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    move-object p1, v2

    .line 5
    :cond_1
    check-cast p1, Landroid/graphics/Bitmap;

    if-nez p1, :cond_2

    goto :goto_4

    .line 6
    :cond_2
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move-object v2, p1

    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lru/rustore/sdk/imaging/model/Transformation;

    .line 7
    invoke-virtual {v1, v2}, Lru/rustore/sdk/imaging/model/Transformation;->transform$sdk_public_imaging_release(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v1

    .line 8
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    .line 9
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->recycle()V

    :cond_3
    move-object v2, v1

    goto :goto_3

    :cond_4
    :goto_4
    if-eqz v2, :cond_5

    .line 10
    iget-object p1, p0, Lru/rustore/sdk/imaging/internal/h;->d:Lru/rustore/sdk/imaging/internal/i;

    invoke-virtual {p1, v2, p2}, Lru/rustore/sdk/imaging/internal/i;->a(Landroid/graphics/Bitmap;Lru/rustore/sdk/imaging/model/ImageRequest;)V

    goto :goto_5

    .line 11
    :cond_5
    iget-object p1, p0, Lru/rustore/sdk/imaging/internal/h;->d:Lru/rustore/sdk/imaging/internal/i;

    invoke-virtual {p1, p2}, Lru/rustore/sdk/imaging/internal/i;->a(Lru/rustore/sdk/imaging/model/ImageRequest;)V

    :goto_5
    return-void
.end method

.method public final a(Lru/rustore/sdk/imaging/model/ImageRequest;)V
    .locals 6

    .line 12
    invoke-virtual {p1}, Lru/rustore/sdk/imaging/model/ImageRequest;->getImageView$sdk_public_imaging_release()Landroid/widget/ImageView;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 13
    :cond_0
    iget-object v1, p1, Lru/rustore/sdk/imaging/model/ImageRequest;->B:Ljava/lang/String;

    const/16 v2, -0x2712

    .line 14
    invoke-virtual {v0, v2, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 15
    iget-object v0, p0, Lru/rustore/sdk/imaging/internal/h;->e:Lru/rustore/sdk/imaging/internal/j;

    .line 16
    iget-object v1, p1, Lru/rustore/sdk/imaging/model/ImageRequest;->B:Ljava/lang/String;

    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    const-string v0, "url"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    :try_start_0
    const-string v0, "https://"

    invoke-static {v1, v0}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_5

    const/16 v0, 0x8

    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_5

    .line 21
    invoke-virtual {v1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    const-string v3, "."

    invoke-static {v3, v0}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 22
    sget-object v0, Lru/rustore/sdk/imaging/internal/j;->a:Ljava/util/List;

    const/4 v3, 0x1

    if-eqz v0, :cond_1

    const/4 v4, 0x1

    goto :goto_0

    :cond_1
    const/4 v4, 0x0

    :goto_0
    if-eqz v4, :cond_2

    .line 23
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_2

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_3

    .line 24
    :cond_2
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 25
    invoke-static {v4, v1}, Lkotlin/text/StringsKt;->A(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_3

    goto :goto_2

    :cond_4
    :goto_1
    const/4 v2, 0x1

    .line 26
    :cond_5
    :goto_2
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    .line 27
    :goto_3
    invoke-static {v0}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v0

    .line 28
    :goto_4
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 29
    instance-of v2, v0, Lkotlin/Result$Failure;

    if-eqz v2, :cond_6

    move-object v0, v1

    .line 30
    :cond_6
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_7

    .line 31
    iget-object v0, p0, Lru/rustore/sdk/imaging/internal/h;->d:Lru/rustore/sdk/imaging/internal/i;

    invoke-virtual {v0, p1}, Lru/rustore/sdk/imaging/internal/i;->a(Lru/rustore/sdk/imaging/model/ImageRequest;)V

    return-void

    .line 32
    :cond_7
    iget-object v0, p0, Lru/rustore/sdk/imaging/internal/h;->b:Lru/rustore/sdk/imaging/internal/b;

    .line 33
    iget-object v1, p1, Lru/rustore/sdk/imaging/model/ImageRequest;->B:Ljava/lang/String;

    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Lru/rustore/sdk/imaging/internal/b;->a(Ljava/lang/String;)Lru/rustore/sdk/imaging/internal/a;

    move-result-object v0

    .line 35
    iget-object v1, p0, Lru/rustore/sdk/imaging/internal/h;->c:Lru/rustore/sdk/imaging/internal/c;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    iget-object v2, v1, Lru/rustore/sdk/imaging/internal/c;->a:Lru/rustore/sdk/imaging/internal/k;

    .line 37
    iget-object v3, v0, Lru/rustore/sdk/imaging/internal/a;->a:Ljava/lang/String;

    .line 38
    invoke-virtual {v2, v3}, Lru/rustore/sdk/imaging/internal/k;->a(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v2

    if-nez v2, :cond_a

    .line 39
    iget-object v1, v1, Lru/rustore/sdk/imaging/internal/c;->b:Lru/rustore/sdk/imaging/internal/g;

    .line 40
    iget-object v2, v0, Lru/rustore/sdk/imaging/internal/a;->a:Ljava/lang/String;

    .line 41
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    const-string v3, "key"

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    iget-object v3, v1, Lru/rustore/sdk/imaging/internal/g;->b:Ljava/lang/Object;

    monitor-enter v3

    const/4 v4, 0x0

    .line 44
    :try_start_1
    new-instance v5, Ljava/io/File;

    iget-object v1, v1, Lru/rustore/sdk/imaging/internal/g;->a:Ljava/io/File;

    invoke-direct {v5, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 45
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    move-result v1

    if-eqz v1, :cond_8

    .line 46
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_6

    :catchall_1
    move-exception v1

    goto :goto_5

    :cond_8
    move-object v1, v4

    goto :goto_6

    .line 47
    :goto_5
    :try_start_2
    invoke-static {v1}, Lkotlin/LazyKt;->createFailure(Ljava/lang/Throwable;)Lkotlin/Result$Failure;

    move-result-object v1

    .line 48
    :goto_6
    instance-of v2, v1, Lkotlin/Result$Failure;

    if-eqz v2, :cond_9

    goto :goto_7

    :cond_9
    move-object v4, v1

    .line 49
    :goto_7
    move-object v2, v4

    check-cast v2, Landroid/graphics/Bitmap;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 50
    monitor-exit v3

    goto :goto_8

    :catchall_2
    move-exception p1

    monitor-exit v3

    throw p1

    :cond_a
    :goto_8
    if-eqz v2, :cond_b

    .line 51
    invoke-virtual {p0, v2, p1}, Lru/rustore/sdk/imaging/internal/h;->a(Landroid/graphics/Bitmap;Lru/rustore/sdk/imaging/model/ImageRequest;)V

    return-void

    .line 52
    :cond_b
    iget-object v1, p0, Lru/rustore/sdk/imaging/internal/h;->d:Lru/rustore/sdk/imaging/internal/i;

    invoke-virtual {v1, p1}, Lru/rustore/sdk/imaging/internal/i;->b(Lru/rustore/sdk/imaging/model/ImageRequest;)V

    .line 53
    iget-object v1, p0, Lru/rustore/sdk/imaging/internal/h;->a:Ljava/util/concurrent/ExecutorService;

    new-instance v2, Lׅ/m;

    const/16 v3, 0x13

    invoke-direct {v2, p0, p1, v0, v3}, Lׅ/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
