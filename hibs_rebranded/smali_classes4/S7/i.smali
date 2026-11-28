.class public final LS7/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;
.implements La8/c$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS7/i$d;
    }
.end annotation


# static fields
.field public static final C:Ljava/lang/String; = "PreProcess image before caching in memory [%s]"

.field public static final D:Ljava/lang/String; = "PostProcess image before displaying [%s]"

.field public static final E:Ljava/lang/String; = "Cache image in memory [%s]"

.field public static final H:Ljava/lang/String; = "Cache image on disk [%s]"

.field public static final I:Ljava/lang/String; = "Process image before cache on disk [%s]"

.field public static final K:Ljava/lang/String; = "ImageAware is reused for another image. Task is cancelled. [%s]"

.field public static final L:Ljava/lang/String; = "ImageAware was collected by GC. Task is cancelled. [%s]"

.field public static final M:Ljava/lang/String; = "Task was interrupted [%s]"

.field public static final O:Ljava/lang/String; = "No stream for image [%s]"

.field public static final Q:Ljava/lang/String; = "Pre-processor returned null [%s]"

.field public static final T:Ljava/lang/String; = "Post-processor returned null [%s]"

.field public static final X:Ljava/lang/String; = "Bitmap processor for disk cache returned null [%s]"

.field public static final r:Ljava/lang/String; = "ImageLoader is paused. Waiting...  [%s]"

.field public static final s:Ljava/lang/String; = ".. Resume loading [%s]"

.field public static final t:Ljava/lang/String; = "Delay %d ms before loading...  [%s]"

.field public static final u:Ljava/lang/String; = "Start display image task [%s]"

.field public static final v:Ljava/lang/String; = "Image already is loading. Waiting... [%s]"

.field public static final w:Ljava/lang/String; = "...Get cached bitmap from memory after waiting. [%s]"

.field public static final x:Ljava/lang/String; = "Load image from network [%s]"

.field public static final y:Ljava/lang/String; = "Load image from disk cache [%s]"

.field public static final z:Ljava/lang/String; = "Resize image in disk cache [%s]"


# instance fields
.field public final a:LS7/g;

.field public final b:LS7/h;

.field public final c:Landroid/os/Handler;

.field public final d:LS7/f;

.field public final e:Lcom/nostra13/universalimageloader/core/download/b;

.field public final f:Lcom/nostra13/universalimageloader/core/download/b;

.field public final g:Lcom/nostra13/universalimageloader/core/download/b;

.field public final h:LV7/b;

.field public final i:Ljava/lang/String;

.field public final j:Ljava/lang/String;

.field public final k:LX7/a;

.field public final l:LT7/e;

.field public final m:LS7/c;

.field public final n:LY7/a;

.field public final o:LY7/b;

.field public final p:Z

.field public q:LT7/f;


# direct methods
.method public constructor <init>(LS7/g;LS7/h;Landroid/os/Handler;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LT7/f;->a:LT7/f;

    .line 5
    .line 6
    iput-object v0, p0, LS7/i;->q:LT7/f;

    .line 7
    .line 8
    iput-object p1, p0, LS7/i;->a:LS7/g;

    .line 9
    .line 10
    iput-object p2, p0, LS7/i;->b:LS7/h;

    .line 11
    .line 12
    iput-object p3, p0, LS7/i;->c:Landroid/os/Handler;

    .line 13
    .line 14
    iget-object p1, p1, LS7/g;->a:LS7/f;

    .line 15
    .line 16
    iput-object p1, p0, LS7/i;->d:LS7/f;

    .line 17
    .line 18
    iget-object p3, p1, LS7/f;->p:Lcom/nostra13/universalimageloader/core/download/b;

    .line 19
    .line 20
    iput-object p3, p0, LS7/i;->e:Lcom/nostra13/universalimageloader/core/download/b;

    .line 21
    .line 22
    iget-object p3, p1, LS7/f;->s:Lcom/nostra13/universalimageloader/core/download/b;

    .line 23
    .line 24
    iput-object p3, p0, LS7/i;->f:Lcom/nostra13/universalimageloader/core/download/b;

    .line 25
    .line 26
    iget-object p3, p1, LS7/f;->t:Lcom/nostra13/universalimageloader/core/download/b;

    .line 27
    .line 28
    iput-object p3, p0, LS7/i;->g:Lcom/nostra13/universalimageloader/core/download/b;

    .line 29
    .line 30
    iget-object p1, p1, LS7/f;->q:LV7/b;

    .line 31
    .line 32
    iput-object p1, p0, LS7/i;->h:LV7/b;

    .line 33
    .line 34
    iget-object p1, p2, LS7/h;->a:Ljava/lang/String;

    .line 35
    .line 36
    iput-object p1, p0, LS7/i;->i:Ljava/lang/String;

    .line 37
    .line 38
    iget-object p1, p2, LS7/h;->b:Ljava/lang/String;

    .line 39
    .line 40
    iput-object p1, p0, LS7/i;->j:Ljava/lang/String;

    .line 41
    .line 42
    iget-object p1, p2, LS7/h;->c:LX7/a;

    .line 43
    .line 44
    iput-object p1, p0, LS7/i;->k:LX7/a;

    .line 45
    .line 46
    iget-object p1, p2, LS7/h;->d:LT7/e;

    .line 47
    .line 48
    iput-object p1, p0, LS7/i;->l:LT7/e;

    .line 49
    .line 50
    iget-object p1, p2, LS7/h;->e:LS7/c;

    .line 51
    .line 52
    iput-object p1, p0, LS7/i;->m:LS7/c;

    .line 53
    .line 54
    iget-object p3, p2, LS7/h;->f:LY7/a;

    .line 55
    .line 56
    iput-object p3, p0, LS7/i;->n:LY7/a;

    .line 57
    .line 58
    iget-object p2, p2, LS7/h;->g:LY7/b;

    .line 59
    .line 60
    iput-object p2, p0, LS7/i;->o:LY7/b;

    .line 61
    .line 62
    invoke-virtual {p1}, LS7/c;->L()Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    iput-boolean p1, p0, LS7/i;->p:Z

    .line 67
    .line 68
    return-void
.end method

.method public static synthetic b(LS7/i;)LS7/f;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/i;->d:LS7/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static t(Ljava/lang/Runnable;ZLandroid/os/Handler;LS7/g;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    if-nez p2, :cond_1

    .line 8
    .line 9
    invoke-virtual {p3, p0}, LS7/g;->g(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_1
    invoke-virtual {p2, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method


# virtual methods
.method public a(II)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LS7/i;->p:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LS7/i;->l(II)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 15
    :goto_1
    return p1
.end method

.method public final c()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LS7/i$d;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LS7/i;->o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, LS7/i$d;

    .line 9
    .line 10
    invoke-direct {v0, p0}, LS7/i$d;-><init>(LS7/i;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public final d()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LS7/i$d;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LS7/i;->e()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LS7/i;->f()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final e()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LS7/i$d;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LS7/i;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, LS7/i$d;

    .line 9
    .line 10
    invoke-direct {v0, p0}, LS7/i$d;-><init>(LS7/i;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public final f()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LS7/i$d;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LS7/i;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, LS7/i$d;

    .line 9
    .line 10
    invoke-direct {v0, p0}, LS7/i$d;-><init>(LS7/i;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public final g(Ljava/lang/String;)Landroid/graphics/Bitmap;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LS7/i;->k:LX7/a;

    .line 2
    .line 3
    invoke-interface {v0}, LX7/a;->d()LT7/h;

    .line 4
    .line 5
    .line 6
    move-result-object v6

    .line 7
    new-instance v0, LV7/c;

    .line 8
    .line 9
    iget-object v2, p0, LS7/i;->j:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v4, p0, LS7/i;->i:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v5, p0, LS7/i;->l:LT7/e;

    .line 14
    .line 15
    invoke-virtual {p0}, LS7/i;->m()Lcom/nostra13/universalimageloader/core/download/b;

    .line 16
    .line 17
    .line 18
    move-result-object v7

    .line 19
    iget-object v8, p0, LS7/i;->m:LS7/c;

    .line 20
    .line 21
    move-object v1, v0

    .line 22
    move-object v3, p1

    .line 23
    invoke-direct/range {v1 .. v8}, LV7/c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LT7/e;LT7/h;Lcom/nostra13/universalimageloader/core/download/b;LS7/c;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, LS7/i;->h:LV7/b;

    .line 27
    .line 28
    invoke-interface {p1, v0}, LV7/b;->a(LV7/c;)Landroid/graphics/Bitmap;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method

.method public final h()Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LS7/i;->m:LS7/c;

    .line 4
    .line 5
    invoke-virtual {v2}, LS7/c;->M()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    iget-object v2, p0, LS7/i;->m:LS7/c;

    .line 12
    .line 13
    invoke-virtual {v2}, LS7/c;->v()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iget-object v3, p0, LS7/i;->j:Ljava/lang/String;

    .line 22
    .line 23
    const/4 v4, 0x2

    .line 24
    new-array v4, v4, [Ljava/lang/Object;

    .line 25
    .line 26
    aput-object v2, v4, v1

    .line 27
    .line 28
    aput-object v3, v4, v0

    .line 29
    .line 30
    const-string v2, "Delay %d ms before loading...  [%s]"

    .line 31
    .line 32
    invoke-static {v2, v4}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :try_start_0
    iget-object v2, p0, LS7/i;->m:LS7/c;

    .line 36
    .line 37
    invoke-virtual {v2}, LS7/c;->v()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    int-to-long v2, v2

    .line 42
    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, LS7/i;->p()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    return v0

    .line 50
    :catch_0
    iget-object v2, p0, LS7/i;->j:Ljava/lang/String;

    .line 51
    .line 52
    new-array v3, v0, [Ljava/lang/Object;

    .line 53
    .line 54
    aput-object v2, v3, v1

    .line 55
    .line 56
    const-string v1, "Task was interrupted [%s]"

    .line 57
    .line 58
    invoke-static {v1, v3}, La8/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    return v0

    .line 62
    :cond_0
    return v1
.end method

.method public final i()Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0}, LS7/i;->m()Lcom/nostra13/universalimageloader/core/download/b;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    iget-object v2, p0, LS7/i;->i:Ljava/lang/String;

    .line 7
    .line 8
    iget-object v3, p0, LS7/i;->m:LS7/c;

    .line 9
    .line 10
    invoke-virtual {v3}, LS7/c;->x()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    invoke-interface {v1, v2, v3}, Lcom/nostra13/universalimageloader/core/download/b;->getStream(Ljava/lang/String;Ljava/lang/Object;)Ljava/io/InputStream;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    iget-object v1, p0, LS7/i;->j:Ljava/lang/String;

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    new-array v2, v2, [Ljava/lang/Object;

    .line 24
    .line 25
    aput-object v1, v2, v0

    .line 26
    .line 27
    const-string v1, "No stream for image [%s]"

    .line 28
    .line 29
    invoke-static {v1, v2}, La8/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return v0

    .line 33
    :cond_0
    :try_start_0
    iget-object v0, p0, LS7/i;->d:LS7/f;

    .line 34
    .line 35
    iget-object v0, v0, LS7/f;->o:LM7/a;

    .line 36
    .line 37
    iget-object v2, p0, LS7/i;->i:Ljava/lang/String;

    .line 38
    .line 39
    invoke-interface {v0, v2, v1, p0}, LM7/a;->c(Ljava/lang/String;Ljava/io/InputStream;La8/c$a;)Z

    .line 40
    .line 41
    .line 42
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    invoke-static {v1}, La8/c;->a(Ljava/io/Closeable;)V

    .line 44
    .line 45
    .line 46
    return v0

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    invoke-static {v1}, La8/c;->a(Ljava/io/Closeable;)V

    .line 49
    .line 50
    .line 51
    throw v0
.end method

.method public final j()V
    .locals 4

    .line 1
    invoke-static {}, LS7/d;->f()LS7/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LS7/i;->i:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, LS7/d;->d(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, LS7/d;->f()LS7/d;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, LS7/i;->i:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, LS7/d;->g(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-boolean v0, p0, LS7/i;->p:Z

    .line 23
    .line 24
    if-nez v0, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, LS7/i;->o()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    new-instance v0, LS7/i$c;

    .line 34
    .line 35
    invoke-direct {v0, p0}, LS7/i$c;-><init>(LS7/i;)V

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, LS7/i;->c:Landroid/os/Handler;

    .line 39
    .line 40
    iget-object v2, p0, LS7/i;->a:LS7/g;

    .line 41
    .line 42
    const/4 v3, 0x0

    .line 43
    invoke-static {v0, v3, v1, v2}, LS7/i;->t(Ljava/lang/Runnable;ZLandroid/os/Handler;LS7/g;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    :goto_0
    return-void
.end method

.method public final k(LT7/b$a;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    invoke-static {}, LS7/d;->f()LS7/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LS7/i;->i:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, LS7/d;->d(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, LS7/d;->f()LS7/d;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, LS7/i;->i:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, LS7/d;->g(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-boolean v0, p0, LS7/i;->p:Z

    .line 23
    .line 24
    if-nez v0, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, LS7/i;->o()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0}, LS7/i;->p()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    new-instance v0, LS7/i$b;

    .line 40
    .line 41
    invoke-direct {v0, p0, p1, p2}, LS7/i$b;-><init>(LS7/i;LT7/b$a;Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    iget-object p1, p0, LS7/i;->c:Landroid/os/Handler;

    .line 45
    .line 46
    iget-object p2, p0, LS7/i;->a:LS7/g;

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    invoke-static {v0, v1, p1, p2}, LS7/i;->t(Ljava/lang/Runnable;ZLandroid/os/Handler;LS7/g;)V

    .line 50
    .line 51
    .line 52
    :cond_2
    :goto_0
    return-void
.end method

.method public final l(II)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, LS7/i;->o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_2

    .line 7
    .line 8
    invoke-virtual {p0}, LS7/i;->p()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, LS7/i;->o:LY7/b;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    new-instance v0, LS7/i$a;

    .line 20
    .line 21
    invoke-direct {v0, p0, p1, p2}, LS7/i$a;-><init>(LS7/i;II)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, LS7/i;->c:Landroid/os/Handler;

    .line 25
    .line 26
    iget-object p2, p0, LS7/i;->a:LS7/g;

    .line 27
    .line 28
    invoke-static {v0, v1, p1, p2}, LS7/i;->t(Ljava/lang/Runnable;ZLandroid/os/Handler;LS7/g;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_2
    :goto_0
    return v1
.end method

.method public final m()Lcom/nostra13/universalimageloader/core/download/b;
    .locals 1

    .line 1
    iget-object v0, p0, LS7/i;->a:LS7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LS7/g;->n()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LS7/i;->f:Lcom/nostra13/universalimageloader/core/download/b;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, LS7/i;->a:LS7/g;

    .line 13
    .line 14
    invoke-virtual {v0}, LS7/g;->o()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, LS7/i;->g:Lcom/nostra13/universalimageloader/core/download/b;

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget-object v0, p0, LS7/i;->e:Lcom/nostra13/universalimageloader/core/download/b;

    .line 24
    .line 25
    :goto_0
    return-object v0
.end method

.method public n()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LS7/i;->i:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final o()Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    iget-object v2, p0, LS7/i;->j:Ljava/lang/String;

    .line 10
    .line 11
    new-array v3, v1, [Ljava/lang/Object;

    .line 12
    .line 13
    aput-object v2, v3, v0

    .line 14
    .line 15
    const-string v0, "Task was interrupted [%s]"

    .line 16
    .line 17
    invoke-static {v0, v3}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return v1

    .line 21
    :cond_0
    return v0
.end method

.method public final p()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, LS7/i;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, LS7/i;->r()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    :goto_1
    return v0
.end method

.method public final q()Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LS7/i;->k:LX7/a;

    .line 4
    .line 5
    invoke-interface {v2}, LX7/a;->c()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    iget-object v2, p0, LS7/i;->j:Ljava/lang/String;

    .line 12
    .line 13
    new-array v3, v1, [Ljava/lang/Object;

    .line 14
    .line 15
    aput-object v2, v3, v0

    .line 16
    .line 17
    const-string v0, "ImageAware was collected by GC. Task is cancelled. [%s]"

    .line 18
    .line 19
    invoke-static {v0, v3}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return v1

    .line 23
    :cond_0
    return v0
.end method

.method public final r()Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LS7/i;->a:LS7/g;

    .line 4
    .line 5
    iget-object v3, p0, LS7/i;->k:LX7/a;

    .line 6
    .line 7
    invoke-virtual {v2, v3}, LS7/g;->h(LX7/a;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, LS7/i;->j:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    xor-int/2addr v2, v1

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    iget-object v2, p0, LS7/i;->j:Ljava/lang/String;

    .line 21
    .line 22
    new-array v3, v1, [Ljava/lang/Object;

    .line 23
    .line 24
    aput-object v2, v3, v0

    .line 25
    .line 26
    const-string v0, "ImageAware is reused for another image. Task is cancelled. [%s]"

    .line 27
    .line 28
    invoke-static {v0, v3}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_0
    return v0
.end method

.method public run()V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0}, LS7/i;->w()Z

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    invoke-static {}, LS7/d;->f()LS7/d;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, LS7/i;->i:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, LS7/d;->g(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    invoke-virtual {p0}, LS7/i;->h()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-static {}, LS7/d;->f()LS7/d;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, LS7/i;->i:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, LS7/d;->g(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    iget-object v2, p0, LS7/i;->b:LS7/h;

    .line 36
    .line 37
    iget-object v2, v2, LS7/h;->h:Ljava/util/concurrent/locks/ReentrantLock;

    .line 38
    .line 39
    iget-object v3, p0, LS7/i;->j:Ljava/lang/String;

    .line 40
    .line 41
    new-array v4, v1, [Ljava/lang/Object;

    .line 42
    .line 43
    aput-object v3, v4, v0

    .line 44
    .line 45
    const-string v3, "Start display image task [%s]"

    .line 46
    .line 47
    invoke-static {v3, v4}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantLock;->isLocked()Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_2

    .line 55
    .line 56
    iget-object v3, p0, LS7/i;->j:Ljava/lang/String;

    .line 57
    .line 58
    new-array v4, v1, [Ljava/lang/Object;

    .line 59
    .line 60
    aput-object v3, v4, v0

    .line 61
    .line 62
    const-string v3, "Image already is loading. Waiting... [%s]"

    .line 63
    .line 64
    invoke-static {v3, v4}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :cond_2
    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    .line 68
    .line 69
    .line 70
    :try_start_0
    invoke-virtual {p0}, LS7/i;->d()V

    .line 71
    .line 72
    .line 73
    iget-object v3, p0, LS7/i;->d:LS7/f;

    .line 74
    .line 75
    iget-object v3, v3, LS7/f;->n:LQ7/c;

    .line 76
    .line 77
    iget-object v4, p0, LS7/i;->j:Ljava/lang/String;

    .line 78
    .line 79
    invoke-interface {v3, v4}, LQ7/c;->get(Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    if-eqz v3, :cond_4

    .line 84
    .line 85
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 86
    .line 87
    .line 88
    move-result v4

    .line 89
    if-eqz v4, :cond_3

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_3
    invoke-static {}, LS7/d;->f()LS7/d;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    iget-object v5, p0, LS7/i;->i:Ljava/lang/String;

    .line 97
    .line 98
    invoke-virtual {v4, v5, v3}, LS7/d;->a(Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 99
    .line 100
    .line 101
    sget-object v4, LT7/f;->c:LT7/f;

    .line 102
    .line 103
    iput-object v4, p0, LS7/i;->q:LT7/f;

    .line 104
    .line 105
    const-string v4, "...Get cached bitmap from memory after waiting. [%s]"

    .line 106
    .line 107
    new-array v5, v1, [Ljava/lang/Object;

    .line 108
    .line 109
    iget-object v6, p0, LS7/i;->j:Ljava/lang/String;

    .line 110
    .line 111
    aput-object v6, v5, v0

    .line 112
    .line 113
    invoke-static {v4, v5}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    goto :goto_2

    .line 117
    :catchall_0
    move-exception v0

    .line 118
    goto/16 :goto_3

    .line 119
    .line 120
    :cond_4
    :goto_0
    invoke-virtual {p0}, LS7/i;->v()Landroid/graphics/Bitmap;

    .line 121
    .line 122
    .line 123
    move-result-object v3
    :try_end_0
    .catch LS7/i$d; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 124
    if-nez v3, :cond_5

    .line 125
    .line 126
    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :cond_5
    :try_start_1
    invoke-virtual {p0}, LS7/i;->d()V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0}, LS7/i;->c()V

    .line 134
    .line 135
    .line 136
    invoke-static {}, LS7/d;->f()LS7/d;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    iget-object v5, p0, LS7/i;->i:Ljava/lang/String;

    .line 141
    .line 142
    invoke-virtual {v4, v5, v3}, LS7/d;->a(Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 143
    .line 144
    .line 145
    iget-object v4, p0, LS7/i;->m:LS7/c;

    .line 146
    .line 147
    invoke-virtual {v4}, LS7/c;->G()Z

    .line 148
    .line 149
    .line 150
    move-result v4

    .line 151
    if-eqz v4, :cond_7

    .line 152
    .line 153
    const-string v4, "Cache image in memory [%s]"

    .line 154
    .line 155
    new-array v5, v1, [Ljava/lang/Object;

    .line 156
    .line 157
    iget-object v6, p0, LS7/i;->j:Ljava/lang/String;

    .line 158
    .line 159
    aput-object v6, v5, v0

    .line 160
    .line 161
    invoke-static {v4, v5}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    invoke-static {}, LS7/d;->f()LS7/d;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    iget-object v5, p0, LS7/i;->i:Ljava/lang/String;

    .line 169
    .line 170
    invoke-virtual {v4, v5}, LS7/d;->e(Ljava/lang/String;)Ljava/util/List;

    .line 171
    .line 172
    .line 173
    move-result-object v4

    .line 174
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 175
    .line 176
    .line 177
    move-result v5

    .line 178
    if-lez v5, :cond_6

    .line 179
    .line 180
    const/4 v5, 0x0

    .line 181
    :goto_1
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 182
    .line 183
    .line 184
    move-result v6

    .line 185
    if-ge v5, v6, :cond_7

    .line 186
    .line 187
    iget-object v6, p0, LS7/i;->d:LS7/f;

    .line 188
    .line 189
    iget-object v6, v6, LS7/f;->n:LQ7/c;

    .line 190
    .line 191
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v7

    .line 195
    check-cast v7, Ljava/lang/String;

    .line 196
    .line 197
    invoke-interface {v6, v7, v3}, LQ7/c;->a(Ljava/lang/String;Landroid/graphics/Bitmap;)Z

    .line 198
    .line 199
    .line 200
    add-int/2addr v5, v1

    .line 201
    goto :goto_1

    .line 202
    :cond_6
    iget-object v4, p0, LS7/i;->d:LS7/f;

    .line 203
    .line 204
    iget-object v4, v4, LS7/f;->n:LQ7/c;

    .line 205
    .line 206
    iget-object v5, p0, LS7/i;->j:Ljava/lang/String;

    .line 207
    .line 208
    invoke-interface {v4, v5, v3}, LQ7/c;->a(Ljava/lang/String;Landroid/graphics/Bitmap;)Z

    .line 209
    .line 210
    .line 211
    :cond_7
    :goto_2
    iget-object v4, p0, LS7/i;->m:LS7/c;

    .line 212
    .line 213
    invoke-virtual {v4}, LS7/c;->N()Z

    .line 214
    .line 215
    .line 216
    move-result v4

    .line 217
    if-eqz v4, :cond_8

    .line 218
    .line 219
    const-string v4, "PostProcess image before displaying [%s]"

    .line 220
    .line 221
    new-array v5, v1, [Ljava/lang/Object;

    .line 222
    .line 223
    iget-object v6, p0, LS7/i;->j:Ljava/lang/String;

    .line 224
    .line 225
    aput-object v6, v5, v0

    .line 226
    .line 227
    invoke-static {v4, v5}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 228
    .line 229
    .line 230
    iget-object v4, p0, LS7/i;->m:LS7/c;

    .line 231
    .line 232
    invoke-virtual {v4}, LS7/c;->E()LZ7/a;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    invoke-interface {v4, v3}, LZ7/a;->a(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 237
    .line 238
    .line 239
    move-result-object v3

    .line 240
    if-nez v3, :cond_8

    .line 241
    .line 242
    const-string v4, "Post-processor returned null [%s]"

    .line 243
    .line 244
    new-array v1, v1, [Ljava/lang/Object;

    .line 245
    .line 246
    iget-object v5, p0, LS7/i;->j:Ljava/lang/String;

    .line 247
    .line 248
    aput-object v5, v1, v0

    .line 249
    .line 250
    invoke-static {v4, v1}, La8/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    :cond_8
    invoke-virtual {p0}, LS7/i;->d()V

    .line 254
    .line 255
    .line 256
    invoke-virtual {p0}, LS7/i;->c()V
    :try_end_1
    .catch LS7/i$d; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 257
    .line 258
    .line 259
    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 260
    .line 261
    .line 262
    new-instance v0, LS7/b;

    .line 263
    .line 264
    iget-object v1, p0, LS7/i;->b:LS7/h;

    .line 265
    .line 266
    iget-object v2, p0, LS7/i;->a:LS7/g;

    .line 267
    .line 268
    iget-object v4, p0, LS7/i;->q:LT7/f;

    .line 269
    .line 270
    invoke-direct {v0, v3, v1, v2, v4}, LS7/b;-><init>(Landroid/graphics/Bitmap;LS7/h;LS7/g;LT7/f;)V

    .line 271
    .line 272
    .line 273
    iget-boolean v1, p0, LS7/i;->p:Z

    .line 274
    .line 275
    iget-object v2, p0, LS7/i;->c:Landroid/os/Handler;

    .line 276
    .line 277
    iget-object v3, p0, LS7/i;->a:LS7/g;

    .line 278
    .line 279
    invoke-static {v0, v1, v2, v3}, LS7/i;->t(Ljava/lang/Runnable;ZLandroid/os/Handler;LS7/g;)V

    .line 280
    .line 281
    .line 282
    invoke-static {}, LS7/d;->f()LS7/d;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    iget-object v1, p0, LS7/i;->i:Ljava/lang/String;

    .line 287
    .line 288
    invoke-virtual {v0, v1}, LS7/d;->d(Ljava/lang/String;)Z

    .line 289
    .line 290
    .line 291
    move-result v0

    .line 292
    if-eqz v0, :cond_9

    .line 293
    .line 294
    invoke-static {}, LS7/d;->f()LS7/d;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    iget-object v1, p0, LS7/i;->i:Ljava/lang/String;

    .line 299
    .line 300
    invoke-virtual {v0, v1}, LS7/d;->g(Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    :cond_9
    return-void

    .line 304
    :catch_0
    :try_start_2
    invoke-virtual {p0}, LS7/i;->j()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 305
    .line 306
    .line 307
    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 308
    .line 309
    .line 310
    return-void

    .line 311
    :goto_3
    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    .line 312
    .line 313
    .line 314
    throw v0
.end method

.method public final s(II)Z
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LS7/i;->d:LS7/f;

    .line 4
    .line 5
    iget-object v2, v2, LS7/f;->o:LM7/a;

    .line 6
    .line 7
    iget-object v3, p0, LS7/i;->i:Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {v2, v3}, LM7/a;->get(Ljava/lang/String;)Ljava/io/File;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_1

    .line 20
    .line 21
    new-instance v8, LT7/e;

    .line 22
    .line 23
    invoke-direct {v8, p1, p2}, LT7/e;-><init>(II)V

    .line 24
    .line 25
    .line 26
    new-instance p1, LS7/c$b;

    .line 27
    .line 28
    invoke-direct {p1}, LS7/c$b;-><init>()V

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, LS7/i;->m:LS7/c;

    .line 32
    .line 33
    invoke-virtual {p1, p2}, LS7/c$b;->C(LS7/c;)LS7/c$b;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    sget-object p2, LT7/d;->d:LT7/d;

    .line 38
    .line 39
    invoke-virtual {p1, p2}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, LS7/c$b;->w()LS7/c;

    .line 44
    .line 45
    .line 46
    move-result-object v11

    .line 47
    new-instance p1, LV7/c;

    .line 48
    .line 49
    iget-object v5, p0, LS7/i;->j:Ljava/lang/String;

    .line 50
    .line 51
    sget-object p2, Lcom/nostra13/universalimageloader/core/download/b$a;->e:Lcom/nostra13/universalimageloader/core/download/b$a;

    .line 52
    .line 53
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {p2, v2}, Lcom/nostra13/universalimageloader/core/download/b$a;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    iget-object v7, p0, LS7/i;->i:Ljava/lang/String;

    .line 62
    .line 63
    sget-object v9, LT7/h;->a:LT7/h;

    .line 64
    .line 65
    invoke-virtual {p0}, LS7/i;->m()Lcom/nostra13/universalimageloader/core/download/b;

    .line 66
    .line 67
    .line 68
    move-result-object v10

    .line 69
    move-object v4, p1

    .line 70
    invoke-direct/range {v4 .. v11}, LV7/c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LT7/e;LT7/h;Lcom/nostra13/universalimageloader/core/download/b;LS7/c;)V

    .line 71
    .line 72
    .line 73
    iget-object p2, p0, LS7/i;->h:LV7/b;

    .line 74
    .line 75
    invoke-interface {p2, p1}, LV7/b;->a(LV7/c;)Landroid/graphics/Bitmap;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-eqz p1, :cond_0

    .line 80
    .line 81
    iget-object p2, p0, LS7/i;->d:LS7/f;

    .line 82
    .line 83
    iget-object p2, p2, LS7/f;->f:LZ7/a;

    .line 84
    .line 85
    if-eqz p2, :cond_0

    .line 86
    .line 87
    iget-object p2, p0, LS7/i;->j:Ljava/lang/String;

    .line 88
    .line 89
    new-array v2, v0, [Ljava/lang/Object;

    .line 90
    .line 91
    aput-object p2, v2, v1

    .line 92
    .line 93
    const-string p2, "Process image before cache on disk [%s]"

    .line 94
    .line 95
    invoke-static {p2, v2}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    iget-object p2, p0, LS7/i;->d:LS7/f;

    .line 99
    .line 100
    iget-object p2, p2, LS7/f;->f:LZ7/a;

    .line 101
    .line 102
    invoke-interface {p2, p1}, LZ7/a;->a(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    if-nez p1, :cond_0

    .line 107
    .line 108
    iget-object p2, p0, LS7/i;->j:Ljava/lang/String;

    .line 109
    .line 110
    new-array v0, v0, [Ljava/lang/Object;

    .line 111
    .line 112
    aput-object p2, v0, v1

    .line 113
    .line 114
    const-string p2, "Bitmap processor for disk cache returned null [%s]"

    .line 115
    .line 116
    invoke-static {p2, v0}, La8/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    :cond_0
    if-eqz p1, :cond_1

    .line 120
    .line 121
    iget-object p2, p0, LS7/i;->d:LS7/f;

    .line 122
    .line 123
    iget-object p2, p2, LS7/f;->o:LM7/a;

    .line 124
    .line 125
    iget-object v0, p0, LS7/i;->i:Ljava/lang/String;

    .line 126
    .line 127
    invoke-interface {p2, v0, p1}, LM7/a;->b(Ljava/lang/String;Landroid/graphics/Bitmap;)Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    .line 132
    .line 133
    .line 134
    :cond_1
    return v1
.end method

.method public final u()Z
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LS7/i$d;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LS7/i;->j:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    new-array v2, v1, [Ljava/lang/Object;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    aput-object v0, v2, v3

    .line 8
    .line 9
    const-string v0, "Cache image on disk [%s]"

    .line 10
    .line 11
    invoke-static {v0, v2}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    :try_start_0
    invoke-virtual {p0}, LS7/i;->i()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v2, p0, LS7/i;->d:LS7/f;

    .line 21
    .line 22
    iget v4, v2, LS7/f;->d:I

    .line 23
    .line 24
    iget v2, v2, LS7/f;->e:I

    .line 25
    .line 26
    if-gtz v4, :cond_0

    .line 27
    .line 28
    if-lez v2, :cond_1

    .line 29
    .line 30
    :cond_0
    const-string v5, "Resize image in disk cache [%s]"

    .line 31
    .line 32
    new-array v1, v1, [Ljava/lang/Object;

    .line 33
    .line 34
    iget-object v6, p0, LS7/i;->j:Ljava/lang/String;

    .line 35
    .line 36
    aput-object v6, v1, v3

    .line 37
    .line 38
    invoke-static {v5, v1}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v4, v2}, LS7/i;->s(II)Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :catch_0
    move-exception v0

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    :goto_0
    move v3, v0

    .line 48
    goto :goto_2

    .line 49
    :goto_1
    invoke-static {v0}, La8/d;->d(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    :goto_2
    return v3
.end method

.method public final v()Landroid/graphics/Bitmap;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LS7/i$d;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, LS7/i;->d:LS7/f;

    .line 3
    .line 4
    iget-object v1, v1, LS7/f;->o:LM7/a;

    .line 5
    .line 6
    iget-object v2, p0, LS7/i;->i:Ljava/lang/String;

    .line 7
    .line 8
    invoke-interface {v1, v2}, LM7/a;->get(Ljava/lang/String;)Ljava/io/File;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    const-string v4, "Load image from disk cache [%s]"

    .line 23
    .line 24
    new-array v5, v3, [Ljava/lang/Object;

    .line 25
    .line 26
    iget-object v6, p0, LS7/i;->j:Ljava/lang/String;

    .line 27
    .line 28
    aput-object v6, v5, v2

    .line 29
    .line 30
    invoke-static {v4, v5}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    sget-object v4, LT7/f;->b:LT7/f;

    .line 34
    .line 35
    iput-object v4, p0, LS7/i;->q:LT7/f;

    .line 36
    .line 37
    invoke-virtual {p0}, LS7/i;->d()V

    .line 38
    .line 39
    .line 40
    sget-object v4, Lcom/nostra13/universalimageloader/core/download/b$a;->e:Lcom/nostra13/universalimageloader/core/download/b$a;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v4, v1}, Lcom/nostra13/universalimageloader/core/download/b$a;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {p0, v1}, LS7/i;->g(Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 51
    .line 52
    .line 53
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_3
    .catch LS7/i$d; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    move-exception v1

    .line 56
    goto/16 :goto_2

    .line 57
    .line 58
    :catch_0
    move-exception v1

    .line 59
    goto/16 :goto_4

    .line 60
    .line 61
    :catch_1
    move-exception v1

    .line 62
    goto/16 :goto_5

    .line 63
    .line 64
    :catch_2
    move-exception v0

    .line 65
    goto/16 :goto_6

    .line 66
    .line 67
    :catch_3
    move-object v1, v0

    .line 68
    goto/16 :goto_7

    .line 69
    .line 70
    :cond_0
    move-object v1, v0

    .line 71
    :goto_0
    if-eqz v1, :cond_1

    .line 72
    .line 73
    :try_start_1
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    if-lez v4, :cond_1

    .line 78
    .line 79
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-gtz v4, :cond_4

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :catchall_1
    move-exception v0

    .line 87
    move-object v7, v1

    .line 88
    move-object v1, v0

    .line 89
    move-object v0, v7

    .line 90
    goto :goto_2

    .line 91
    :catch_4
    move-exception v0

    .line 92
    move-object v7, v1

    .line 93
    move-object v1, v0

    .line 94
    move-object v0, v7

    .line 95
    goto :goto_4

    .line 96
    :catch_5
    move-exception v0

    .line 97
    move-object v7, v1

    .line 98
    move-object v1, v0

    .line 99
    move-object v0, v7

    .line 100
    goto :goto_5

    .line 101
    :cond_1
    :goto_1
    const-string v4, "Load image from network [%s]"

    .line 102
    .line 103
    new-array v3, v3, [Ljava/lang/Object;

    .line 104
    .line 105
    iget-object v5, p0, LS7/i;->j:Ljava/lang/String;

    .line 106
    .line 107
    aput-object v5, v3, v2

    .line 108
    .line 109
    invoke-static {v4, v3}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    sget-object v2, LT7/f;->a:LT7/f;

    .line 113
    .line 114
    iput-object v2, p0, LS7/i;->q:LT7/f;

    .line 115
    .line 116
    iget-object v2, p0, LS7/i;->i:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v3, p0, LS7/i;->m:LS7/c;

    .line 119
    .line 120
    invoke-virtual {v3}, LS7/c;->H()Z

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    if-eqz v3, :cond_2

    .line 125
    .line 126
    invoke-virtual {p0}, LS7/i;->u()Z

    .line 127
    .line 128
    .line 129
    move-result v3

    .line 130
    if-eqz v3, :cond_2

    .line 131
    .line 132
    iget-object v3, p0, LS7/i;->d:LS7/f;

    .line 133
    .line 134
    iget-object v3, v3, LS7/f;->o:LM7/a;

    .line 135
    .line 136
    iget-object v4, p0, LS7/i;->i:Ljava/lang/String;

    .line 137
    .line 138
    invoke-interface {v3, v4}, LM7/a;->get(Ljava/lang/String;)Ljava/io/File;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    if-eqz v3, :cond_2

    .line 143
    .line 144
    sget-object v2, Lcom/nostra13/universalimageloader/core/download/b$a;->e:Lcom/nostra13/universalimageloader/core/download/b$a;

    .line 145
    .line 146
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    invoke-virtual {v2, v3}, Lcom/nostra13/universalimageloader/core/download/b$a;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    :cond_2
    invoke-virtual {p0}, LS7/i;->d()V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0, v2}, LS7/i;->g(Ljava/lang/String;)Landroid/graphics/Bitmap;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    if-eqz v1, :cond_3

    .line 162
    .line 163
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    if-lez v2, :cond_3

    .line 168
    .line 169
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 170
    .line 171
    .line 172
    move-result v2

    .line 173
    if-gtz v2, :cond_4

    .line 174
    .line 175
    :cond_3
    sget-object v2, LT7/b$a;->b:LT7/b$a;

    .line 176
    .line 177
    invoke-virtual {p0, v2, v0}, LS7/i;->k(LT7/b$a;Ljava/lang/Throwable;)V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_6
    .catch LS7/i$d; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_5
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_4
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 178
    .line 179
    .line 180
    goto :goto_8

    .line 181
    :goto_2
    invoke-static {v1}, La8/d;->d(Ljava/lang/Throwable;)V

    .line 182
    .line 183
    .line 184
    sget-object v2, LT7/b$a;->e:LT7/b$a;

    .line 185
    .line 186
    invoke-virtual {p0, v2, v1}, LS7/i;->k(LT7/b$a;Ljava/lang/Throwable;)V

    .line 187
    .line 188
    .line 189
    :goto_3
    move-object v1, v0

    .line 190
    goto :goto_8

    .line 191
    :goto_4
    invoke-static {v1}, La8/d;->d(Ljava/lang/Throwable;)V

    .line 192
    .line 193
    .line 194
    sget-object v2, LT7/b$a;->d:LT7/b$a;

    .line 195
    .line 196
    invoke-virtual {p0, v2, v1}, LS7/i;->k(LT7/b$a;Ljava/lang/Throwable;)V

    .line 197
    .line 198
    .line 199
    goto :goto_3

    .line 200
    :goto_5
    invoke-static {v1}, La8/d;->d(Ljava/lang/Throwable;)V

    .line 201
    .line 202
    .line 203
    sget-object v2, LT7/b$a;->a:LT7/b$a;

    .line 204
    .line 205
    invoke-virtual {p0, v2, v1}, LS7/i;->k(LT7/b$a;Ljava/lang/Throwable;)V

    .line 206
    .line 207
    .line 208
    goto :goto_3

    .line 209
    :goto_6
    throw v0

    .line 210
    :catch_6
    :goto_7
    sget-object v2, LT7/b$a;->c:LT7/b$a;

    .line 211
    .line 212
    invoke-virtual {p0, v2, v0}, LS7/i;->k(LT7/b$a;Ljava/lang/Throwable;)V

    .line 213
    .line 214
    .line 215
    :cond_4
    :goto_8
    return-object v1
.end method

.method public final w()Z
    .locals 6

    .line 1
    iget-object v0, p0, LS7/i;->a:LS7/g;

    .line 2
    .line 3
    invoke-virtual {v0}, LS7/g;->j()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    iget-object v1, p0, LS7/i;->a:LS7/g;

    .line 14
    .line 15
    invoke-virtual {v1}, LS7/g;->k()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    monitor-enter v1

    .line 20
    :try_start_0
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const-string v0, "ImageLoader is paused. Waiting...  [%s]"

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    new-array v3, v2, [Ljava/lang/Object;

    .line 30
    .line 31
    iget-object v4, p0, LS7/i;->j:Ljava/lang/String;

    .line 32
    .line 33
    const/4 v5, 0x0

    .line 34
    aput-object v4, v3, v5

    .line 35
    .line 36
    invoke-static {v0, v3}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    .line 39
    :try_start_1
    iget-object v0, p0, LS7/i;->a:LS7/g;

    .line 40
    .line 41
    invoke-virtual {v0}, LS7/g;->k()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    .line 47
    .line 48
    :try_start_2
    const-string v0, ".. Resume loading [%s]"

    .line 49
    .line 50
    new-array v2, v2, [Ljava/lang/Object;

    .line 51
    .line 52
    iget-object v3, p0, LS7/i;->j:Ljava/lang/String;

    .line 53
    .line 54
    aput-object v3, v2, v5

    .line 55
    .line 56
    invoke-static {v0, v2}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :catchall_0
    move-exception v0

    .line 61
    goto :goto_1

    .line 62
    :catch_0
    const-string v0, "Task was interrupted [%s]"

    .line 63
    .line 64
    new-array v3, v2, [Ljava/lang/Object;

    .line 65
    .line 66
    iget-object v4, p0, LS7/i;->j:Ljava/lang/String;

    .line 67
    .line 68
    aput-object v4, v3, v5

    .line 69
    .line 70
    invoke-static {v0, v3}, La8/d;->c(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    monitor-exit v1

    .line 74
    return v2

    .line 75
    :cond_0
    :goto_0
    monitor-exit v1

    .line 76
    goto :goto_2

    .line 77
    :goto_1
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 78
    throw v0

    .line 79
    :cond_1
    :goto_2
    invoke-virtual {p0}, LS7/i;->p()Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    return v0
.end method
