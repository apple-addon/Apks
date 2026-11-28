.class public final Lcom/apple/android/music/common/views/c0$a;
.super Lbd/g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/views/c0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lbd/g<",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final b:I

.field public final c:I

.field public final d:Landroid/graphics/Canvas;

.field public final synthetic e:Lcom/apple/android/music/common/views/c0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/views/c0;Landroid/graphics/Canvas;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/c0$a;->e:Lcom/apple/android/music/common/views/c0;

    .line 2
    .line 3
    invoke-direct {p0}, Lbd/g;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/views/c0$a;->d:Landroid/graphics/Canvas;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/common/views/c0$a;->b:I

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/common/views/c0$a;->c:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)V
    .locals 5

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/views/c0$a;->e:Lcom/apple/android/music/common/views/c0;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/apple/android/music/common/views/c0;->b:Ljava/util/Set;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lcom/apple/android/music/common/views/c0$a;->e:Lcom/apple/android/music/common/views/c0;

    .line 9
    .line 10
    iget-object v1, v1, Lcom/apple/android/music/common/views/c0;->b:Ljava/util/Set;

    .line 11
    .line 12
    invoke-interface {v1}, Ljava/util/Set;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    iget v1, p0, Lcom/apple/android/music/common/views/c0$a;->b:I

    .line 19
    .line 20
    rem-int/lit8 v2, v1, 0x2

    .line 21
    .line 22
    div-int/lit8 v1, v1, 0x2

    .line 23
    .line 24
    iget v3, p0, Lcom/apple/android/music/common/views/c0$a;->c:I

    .line 25
    .line 26
    mul-int/2addr v2, v3

    .line 27
    int-to-float v2, v2

    .line 28
    mul-int/2addr v1, v3

    .line 29
    int-to-float v1, v1

    .line 30
    iget-object v3, p0, Lcom/apple/android/music/common/views/c0$a;->d:Landroid/graphics/Canvas;

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    invoke-virtual {v3, p1, v2, v1, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/apple/android/music/common/views/c0$a;->e:Lcom/apple/android/music/common/views/c0;

    .line 37
    .line 38
    iget-object p1, p1, Lcom/apple/android/music/common/views/c0;->b:Ljava/util/Set;

    .line 39
    .line 40
    invoke-interface {p1, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lcom/apple/android/music/common/views/c0$a;->e:Lcom/apple/android/music/common/views/c0;

    .line 44
    .line 45
    iget-object p1, p1, Lcom/apple/android/music/common/views/c0;->b:Ljava/util/Set;

    .line 46
    .line 47
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    if-ne p1, v1, :cond_0

    .line 62
    .line 63
    iget-object p0, p0, Lcom/apple/android/music/common/views/c0$a;->e:Lcom/apple/android/music/common/views/c0;

    .line 64
    .line 65
    iget-object p1, p0, Lcom/apple/android/music/common/views/H;->a:Landroid/view/View;

    .line 66
    .line 67
    iget-object p0, p0, Lcom/apple/android/music/common/views/c0;->c:Landroid/graphics/Bitmap;

    .line 68
    .line 69
    invoke-interface {p1, p0}, Lcom/apple/android/music/common/views/f0$a;->d(Landroid/graphics/Bitmap;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :catchall_0
    move-exception p0

    .line 74
    goto :goto_1

    .line 75
    :cond_0
    new-instance p1, Landroid/os/Handler;

    .line 76
    .line 77
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-direct {p1, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 82
    .line 83
    .line 84
    new-instance v1, Lcom/apple/android/music/common/views/d0;

    .line 85
    .line 86
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/views/d0;-><init>(Lcom/apple/android/music/common/views/c0$a;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 90
    .line 91
    .line 92
    :cond_1
    :goto_0
    monitor-exit v0

    .line 93
    return-void

    .line 94
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    throw p0
.end method

.method public final g(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/views/c0$a;->d:Landroid/graphics/Canvas;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final i(Landroid/graphics/drawable/Drawable;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/views/c0$a;->e:Lcom/apple/android/music/common/views/c0;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/apple/android/music/common/views/c0;->b:Ljava/util/Set;

    .line 4
    .line 5
    monitor-enter p1

    .line 6
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/common/views/c0$a;->e:Lcom/apple/android/music/common/views/c0;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/apple/android/music/common/views/c0;->b:Ljava/util/Set;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/common/views/c0$a;->e:Lcom/apple/android/music/common/views/c0;

    .line 17
    .line 18
    iget-object v0, v0, Lcom/apple/android/music/common/views/c0;->b:Ljava/util/Set;

    .line 19
    .line 20
    invoke-interface {v0, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/common/views/c0$a;->e:Lcom/apple/android/music/common/views/c0;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/apple/android/music/common/views/c0;->b:Ljava/util/Set;

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-ne v0, v1, :cond_0

    .line 42
    .line 43
    iget-object p0, p0, Lcom/apple/android/music/common/views/c0$a;->e:Lcom/apple/android/music/common/views/c0;

    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/music/common/views/H;->a:Landroid/view/View;

    .line 46
    .line 47
    invoke-interface {p0}, Lcom/apple/android/music/common/views/f0$a;->c()V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :catchall_0
    move-exception p0

    .line 52
    goto :goto_1

    .line 53
    :cond_0
    new-instance v0, Landroid/os/Handler;

    .line 54
    .line 55
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 60
    .line 61
    .line 62
    new-instance v1, Lcom/apple/android/music/common/views/c0$a$a;

    .line 63
    .line 64
    invoke-direct {v1, p0}, Lcom/apple/android/music/common/views/c0$a$a;-><init>(Lcom/apple/android/music/common/views/c0$a;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 68
    .line 69
    .line 70
    :cond_1
    :goto_0
    monitor-exit p1

    .line 71
    return-void

    .line 72
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    throw p0
.end method
