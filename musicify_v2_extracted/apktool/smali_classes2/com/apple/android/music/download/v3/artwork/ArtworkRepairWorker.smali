.class public final Lcom/apple/android/music/download/v3/artwork/ArtworkRepairWorker;
.super Landroidx/work/Worker;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements Lzh/k;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/work/Worker;",
        "LDh/e<",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
        ">;",
        "Lzh/k<",
        "LO7/d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0008\u0012\u0004\u0012\u00020\u00050\u0004B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/android/music/download/v3/artwork/ArtworkRepairWorker;",
        "Landroidx/work/Worker;",
        "LDh/e;",
        "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;",
        "Lzh/k;",
        "LO7/d;",
        "Landroid/content/Context;",
        "context",
        "Landroidx/work/WorkerParameters;",
        "workerParams",
        "<init>",
        "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public a:LHh/i;

.field public b:LAh/b;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "workerParams"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 1

    .line 1
    const-string v0, "disposable"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/download/v3/artwork/ArtworkRepairWorker;->b:LAh/b;

    .line 7
    .line 8
    return-void
.end method

.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 2
    .line 3
    const-string v0, "mediaLibraryState"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 9
    .line 10
    if-ne p1, v0, :cond_0

    .line 11
    .line 12
    invoke-static {}, LO7/g;->c()LO7/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, LO7/g;->g()V

    .line 17
    .line 18
    .line 19
    invoke-static {}, LO7/g;->c()LO7/g;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object p1, p1, LO7/g;->e:LXh/b;

    .line 24
    .line 25
    invoke-virtual {p1, p0}, Lzh/i;->d(Lzh/k;)V

    .line 26
    .line 27
    .line 28
    invoke-static {}, LO7/g;->c()LO7/g;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, LO7/g;->e()V

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, Lcom/apple/android/music/download/v3/artwork/ArtworkRepairWorker;->a:LHh/i;

    .line 36
    .line 37
    if-eqz p0, :cond_1

    .line 38
    .line 39
    invoke-static {p0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 44
    .line 45
    if-ne p1, v0, :cond_1

    .line 46
    .line 47
    iget-object p0, p0, Lcom/apple/android/music/download/v3/artwork/ArtworkRepairWorker;->a:LHh/i;

    .line 48
    .line 49
    if-eqz p0, :cond_1

    .line 50
    .line 51
    invoke-static {p0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/download/v3/artwork/ArtworkRepairWorker;->a:LHh/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/download/v3/artwork/ArtworkRepairWorker;->b:LAh/b;

    .line 9
    .line 10
    if-eqz p0, :cond_1

    .line 11
    .line 12
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 13
    .line 14
    .line 15
    :cond_1
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, LO7/d;

    .line 2
    .line 3
    const-string v0, "event"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v0, p1, LO7/d;->a:I

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eq v0, v1, :cond_2

    .line 13
    .line 14
    const/4 p1, 0x4

    .line 15
    if-eq v0, p1, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/download/v3/artwork/ArtworkRepairWorker;->b:LAh/b;

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-interface {p1}, LAh/b;->dispose()V

    .line 23
    .line 24
    .line 25
    :cond_1
    iput-object v2, p0, Lcom/apple/android/music/download/v3/artwork/ArtworkRepairWorker;->b:LAh/b;

    .line 26
    .line 27
    return-void

    .line 28
    :cond_2
    iget v0, p1, LO7/d;->b:I

    .line 29
    .line 30
    if-lez v0, :cond_3

    .line 31
    .line 32
    invoke-static {}, LO7/g;->c()LO7/g;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    iget-object p1, p1, LO7/d;->c:Ljava/util/List;

    .line 37
    .line 38
    invoke-virtual {p0, p1}, LO7/g;->d(Ljava/util/List;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/download/v3/artwork/ArtworkRepairWorker;->b:LAh/b;

    .line 43
    .line 44
    if-eqz p1, :cond_4

    .line 45
    .line 46
    invoke-interface {p1}, LAh/b;->dispose()V

    .line 47
    .line 48
    .line 49
    :cond_4
    iput-object v2, p0, Lcom/apple/android/music/download/v3/artwork/ArtworkRepairWorker;->b:LAh/b;

    .line 50
    .line 51
    return-void
.end method

.method public final doWork()Landroidx/work/c$a;
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance p0, Landroidx/work/c$a$a;

    .line 8
    .line 9
    invoke-direct {p0}, Landroidx/work/c$a$a;-><init>()V

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 14
    .line 15
    iget-object v1, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 16
    .line 17
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 21
    .line 22
    if-ne v1, v2, :cond_1

    .line 23
    .line 24
    new-instance p0, Landroidx/work/c$a$a;

    .line 25
    .line 26
    invoke-direct {p0}, Landroidx/work/c$a$a;-><init>()V

    .line 27
    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_1
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 31
    .line 32
    if-ne v1, v2, :cond_2

    .line 33
    .line 34
    invoke-static {}, LO7/g;->c()LO7/g;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, LO7/g;->g()V

    .line 39
    .line 40
    .line 41
    invoke-static {}, LO7/g;->c()LO7/g;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    iget-object v0, v0, LO7/g;->e:LXh/b;

    .line 46
    .line 47
    invoke-virtual {v0, p0}, Lzh/i;->d(Lzh/k;)V

    .line 48
    .line 49
    .line 50
    invoke-static {}, LO7/g;->c()LO7/g;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {p0}, LO7/g;->e()V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    sget-object v1, LWh/a;->c:LOh/f;

    .line 59
    .line 60
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->p:LXh/c;

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Lzh/i;->l(LOh/f;)LKh/u;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    sget-object v1, LFh/a;->e:LFh/a$j;

    .line 67
    .line 68
    invoke-virtual {v0, p0, v1}, Lzh/i;->j(LDh/e;LDh/e;)LHh/i;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iput-object v0, p0, Lcom/apple/android/music/download/v3/artwork/ArtworkRepairWorker;->a:LHh/i;

    .line 73
    .line 74
    :goto_0
    new-instance p0, Landroidx/work/c$a$c;

    .line 75
    .line 76
    invoke-direct {p0}, Landroidx/work/c$a$c;-><init>()V

    .line 77
    .line 78
    .line 79
    return-object p0
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/download/v3/artwork/ArtworkRepairWorker;->b:LAh/b;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-interface {p1}, LAh/b;->dispose()V

    .line 11
    .line 12
    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    iput-object p1, p0, Lcom/apple/android/music/download/v3/artwork/ArtworkRepairWorker;->b:LAh/b;

    .line 15
    .line 16
    return-void
.end method
