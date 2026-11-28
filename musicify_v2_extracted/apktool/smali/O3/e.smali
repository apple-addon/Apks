.class public final LO3/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO3/o;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO3/e$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/media/MediaCodec;

.field public final b:LO3/g;

.field public final c:LO3/p;

.field public final d:LO3/n;

.field public e:Z

.field public f:I


# direct methods
.method public constructor <init>(Landroid/media/MediaCodec;Landroid/os/HandlerThread;LO3/p;LO3/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 5
    .line 6
    new-instance p1, LO3/g;

    .line 7
    .line 8
    invoke-direct {p1, p2}, LO3/g;-><init>(Landroid/os/HandlerThread;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LO3/e;->b:LO3/g;

    .line 12
    .line 13
    iput-object p3, p0, LO3/e;->c:LO3/p;

    .line 14
    .line 15
    iput-object p4, p0, LO3/e;->d:LO3/n;

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    iput p1, p0, LO3/e;->f:I

    .line 19
    .line 20
    return-void
.end method

.method public static r(LO3/e;Landroid/media/MediaFormat;Landroid/view/Surface;Landroid/media/MediaCrypto;I)V
    .locals 4

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LO3/e;->b:LO3/g;

    .line 11
    .line 12
    iget-object v1, v0, LO3/g;->c:Landroid/os/Handler;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    move v1, v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    :goto_0
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 21
    .line 22
    .line 23
    iget-object v1, v0, LO3/g;->b:Landroid/os/HandlerThread;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 26
    .line 27
    .line 28
    new-instance v3, Landroid/os/Handler;

    .line 29
    .line 30
    invoke-virtual {v1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-direct {v3, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 35
    .line 36
    .line 37
    iget-object v1, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 38
    .line 39
    invoke-virtual {v1, v0, v3}, Landroid/media/MediaCodec;->setCallback(Landroid/media/MediaCodec$Callback;Landroid/os/Handler;)V

    .line 40
    .line 41
    .line 42
    iput-object v3, v0, LO3/g;->c:Landroid/os/Handler;

    .line 43
    .line 44
    invoke-virtual {v1}, Landroid/media/MediaCodec;->getName()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    const-string v0, "configureCodec"

    .line 48
    .line 49
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, p1, p2, p3, p4}, Landroid/media/MediaCodec;->configure(Landroid/media/MediaFormat;Landroid/view/Surface;Landroid/media/MediaCrypto;I)V

    .line 53
    .line 54
    .line 55
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, LO3/e;->c:LO3/p;

    .line 59
    .line 60
    invoke-interface {p1}, LO3/p;->start()V

    .line 61
    .line 62
    .line 63
    const-string p1, "startCodec"

    .line 64
    .line 65
    invoke-static {p1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1}, Landroid/media/MediaCodec;->start()V

    .line 69
    .line 70
    .line 71
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 72
    .line 73
    .line 74
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 75
    .line 76
    const/16 p2, 0x23

    .line 77
    .line 78
    if-lt p1, p2, :cond_2

    .line 79
    .line 80
    iget-object p1, p0, LO3/e;->d:LO3/n;

    .line 81
    .line 82
    if-eqz p1, :cond_2

    .line 83
    .line 84
    iget-object p2, p1, LO3/n;->c:Landroid/media/LoudnessCodecController;

    .line 85
    .line 86
    if-eqz p2, :cond_1

    .line 87
    .line 88
    invoke-static {p2, v1}, LO3/j;->b(Landroid/media/LoudnessCodecController;Landroid/media/MediaCodec;)Z

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    if-nez p2, :cond_1

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_1
    iget-object p1, p1, LO3/n;->a:Ljava/util/HashSet;

    .line 96
    .line 97
    invoke-virtual {p1, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    invoke-static {p1}, LF3/m;->y(Z)V

    .line 102
    .line 103
    .line 104
    :cond_2
    :goto_1
    iput v2, p0, LO3/e;->f:I

    .line 105
    .line 106
    return-void
.end method

.method public static s(ILjava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    if-ne p0, p1, :cond_0

    .line 8
    .line 9
    const-string p0, "Audio"

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x2

    .line 16
    if-ne p0, p1, :cond_1

    .line 17
    .line 18
    const-string p0, "Video"

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const-string p1, "Unknown("

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p0, ")"

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    :goto_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method


# virtual methods
.method public final a(ILH3/c;JI)V
    .locals 0

    .line 1
    iget-object p0, p0, LO3/e;->c:LO3/p;

    .line 2
    .line 3
    invoke-interface/range {p0 .. p5}, LO3/p;->a(ILH3/c;JI)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iget-object p0, p0, LO3/e;->c:LO3/p;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LO3/p;->b(Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final c(IIJI)V
    .locals 0

    .line 1
    iget-object p0, p0, LO3/e;->c:LO3/p;

    .line 2
    .line 3
    invoke-interface/range {p0 .. p5}, LO3/p;->c(IIJI)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final d(LO3/t;)V
    .locals 1

    .line 1
    new-instance v0, LJ4/A2;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LJ4/A2;-><init>(LO3/e;LO3/t;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LO3/e;->b:LO3/g;

    .line 7
    .line 8
    iget-object p1, p0, LO3/g;->a:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter p1

    .line 11
    :try_start_0
    invoke-virtual {p0}, LO3/g;->b()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, LJ4/A2;->run()V

    .line 15
    .line 16
    .line 17
    monitor-exit p1

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p0

    .line 20
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw p0
.end method

.method public final e(LO3/u$b;)Z
    .locals 1

    .line 1
    iget-object p0, p0, LO3/e;->b:LO3/g;

    .line 2
    .line 3
    iget-object v0, p0, LO3/g;->a:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iput-object p1, p0, LO3/g;->o:LO3/u$b;

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :catchall_0
    move-exception p0

    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    throw p0
.end method

.method public final f()Landroid/media/MediaFormat;
    .locals 1

    .line 1
    iget-object p0, p0, LO3/e;->b:LO3/g;

    .line 2
    .line 3
    iget-object v0, p0, LO3/g;->a:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object p0, p0, LO3/g;->h:Landroid/media/MediaFormat;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    monitor-exit v0

    .line 11
    return-object p0

    .line 12
    :catchall_0
    move-exception p0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 17
    .line 18
    .line 19
    throw p0

    .line 20
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw p0
.end method

.method public final flush()V
    .locals 6

    .line 1
    iget-object v0, p0, LO3/e;->c:LO3/p;

    .line 2
    .line 3
    invoke-interface {v0}, LO3/p;->flush()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/media/MediaCodec;->flush()V
    :try_end_0
    .catch Landroid/media/MediaCodec$CodecException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LO3/e;->b:LO3/g;

    .line 12
    .line 13
    iget-object v1, v0, LO3/g;->a:Ljava/lang/Object;

    .line 14
    .line 15
    monitor-enter v1

    .line 16
    :try_start_1
    iget-wide v2, v0, LO3/g;->l:J

    .line 17
    .line 18
    const-wide/16 v4, 0x1

    .line 19
    .line 20
    add-long/2addr v2, v4

    .line 21
    iput-wide v2, v0, LO3/g;->l:J

    .line 22
    .line 23
    iget-object v2, v0, LO3/g;->c:Landroid/os/Handler;

    .line 24
    .line 25
    sget v3, LC3/d0;->a:I

    .line 26
    .line 27
    new-instance v3, LJ4/B2;

    .line 28
    .line 29
    const/4 v4, 0x1

    .line 30
    invoke-direct {v3, v0, v4}, LJ4/B2;-><init>(Ljava/lang/Object;I)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 34
    .line 35
    .line 36
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    iget-object p0, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/media/MediaCodec;->start()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception p0

    .line 44
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 45
    throw p0

    .line 46
    :catch_0
    move-exception v0

    .line 47
    iget-object p0, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 48
    .line 49
    invoke-virtual {p0}, Landroid/media/MediaCodec;->getName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    sget-object p0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 53
    .line 54
    throw v0
.end method

.method public final g()V
    .locals 0

    .line 1
    iget-object p0, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 2
    .line 3
    invoke-static {p0}, LO3/a;->a(Landroid/media/MediaCodec;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final h(I)Ljava/nio/ByteBuffer;
    .locals 0

    .line 1
    iget-object p0, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/media/MediaCodec;->getInputBuffer(I)Ljava/nio/ByteBuffer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final i(Landroid/view/Surface;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroid/media/MediaCodec;->setOutputSurface(Landroid/view/Surface;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final j(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 3
    .line 4
    invoke-virtual {p0, p1, v0}, Landroid/media/MediaCodec;->releaseOutputBuffer(IZ)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final k(IJ)V
    .locals 0

    .line 1
    iget-object p0, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Landroid/media/MediaCodec;->releaseOutputBuffer(IJ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final l()I
    .locals 6

    .line 1
    iget-object v0, p0, LO3/e;->c:LO3/p;

    .line 2
    .line 3
    invoke-interface {v0}, LO3/p;->d()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LO3/e;->b:LO3/g;

    .line 7
    .line 8
    iget-object v0, p0, LO3/g;->a:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v0

    .line 11
    :try_start_0
    invoke-virtual {p0}, LO3/g;->b()V

    .line 12
    .line 13
    .line 14
    iget-wide v1, p0, LO3/g;->l:J

    .line 15
    .line 16
    const-wide/16 v3, 0x0

    .line 17
    .line 18
    cmp-long v1, v1, v3

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v3, 0x1

    .line 22
    if-gtz v1, :cond_1

    .line 23
    .line 24
    iget-boolean v1, p0, LO3/g;->m:Z

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v1, v2

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    move v1, v3

    .line 32
    :goto_1
    const/4 v4, -0x1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    monitor-exit v0

    .line 36
    return v4

    .line 37
    :catchall_0
    move-exception p0

    .line 38
    goto :goto_3

    .line 39
    :cond_2
    iget-object p0, p0, LO3/g;->d:LC3/i;

    .line 40
    .line 41
    iget v1, p0, LC3/i;->b:I

    .line 42
    .line 43
    iget v5, p0, LC3/i;->c:I

    .line 44
    .line 45
    if-ne v1, v5, :cond_3

    .line 46
    .line 47
    move v2, v3

    .line 48
    :cond_3
    if-eqz v2, :cond_4

    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_4
    if-eq v1, v5, :cond_5

    .line 52
    .line 53
    iget-object v2, p0, LC3/i;->a:[I

    .line 54
    .line 55
    aget v4, v2, v1

    .line 56
    .line 57
    add-int/2addr v1, v3

    .line 58
    iget v2, p0, LC3/i;->d:I

    .line 59
    .line 60
    and-int/2addr v1, v2

    .line 61
    iput v1, p0, LC3/i;->b:I

    .line 62
    .line 63
    :goto_2
    monitor-exit v0

    .line 64
    return v4

    .line 65
    :cond_5
    new-instance p0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 66
    .line 67
    invoke-direct {p0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 68
    .line 69
    .line 70
    throw p0

    .line 71
    :goto_3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    throw p0
.end method

.method public final m(Landroid/media/MediaCodec$BufferInfo;)I
    .locals 9

    .line 1
    iget-object v0, p0, LO3/e;->c:LO3/p;

    .line 2
    .line 3
    invoke-interface {v0}, LO3/p;->d()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LO3/e;->b:LO3/g;

    .line 7
    .line 8
    iget-object v1, p0, LO3/g;->a:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v1

    .line 11
    :try_start_0
    invoke-virtual {p0}, LO3/g;->b()V

    .line 12
    .line 13
    .line 14
    iget-wide v2, p0, LO3/g;->l:J

    .line 15
    .line 16
    const-wide/16 v4, 0x0

    .line 17
    .line 18
    cmp-long v0, v2, v4

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    const/4 v3, 0x1

    .line 22
    if-gtz v0, :cond_1

    .line 23
    .line 24
    iget-boolean v0, p0, LO3/g;->m:Z

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v0, v2

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    :goto_0
    move v0, v3

    .line 32
    :goto_1
    const/4 v4, -0x1

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    monitor-exit v1

    .line 36
    return v4

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    move-object p0, v0

    .line 39
    goto :goto_3

    .line 40
    :cond_2
    iget-object v0, p0, LO3/g;->e:LC3/i;

    .line 41
    .line 42
    iget v5, v0, LC3/i;->b:I

    .line 43
    .line 44
    iget v6, v0, LC3/i;->c:I

    .line 45
    .line 46
    if-ne v5, v6, :cond_3

    .line 47
    .line 48
    move v2, v3

    .line 49
    :cond_3
    if-eqz v2, :cond_4

    .line 50
    .line 51
    monitor-exit v1

    .line 52
    return v4

    .line 53
    :cond_4
    if-eq v5, v6, :cond_7

    .line 54
    .line 55
    iget-object v2, v0, LC3/i;->a:[I

    .line 56
    .line 57
    aget v2, v2, v5

    .line 58
    .line 59
    add-int/2addr v5, v3

    .line 60
    iget v3, v0, LC3/i;->d:I

    .line 61
    .line 62
    and-int/2addr v3, v5

    .line 63
    iput v3, v0, LC3/i;->b:I

    .line 64
    .line 65
    if-ltz v2, :cond_5

    .line 66
    .line 67
    iget-object v0, p0, LO3/g;->h:Landroid/media/MediaFormat;

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    iget-object p0, p0, LO3/g;->f:Ljava/util/ArrayDeque;

    .line 73
    .line 74
    invoke-virtual {p0}, Ljava/util/ArrayDeque;->remove()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    check-cast p0, Landroid/media/MediaCodec$BufferInfo;

    .line 79
    .line 80
    iget v4, p0, Landroid/media/MediaCodec$BufferInfo;->offset:I

    .line 81
    .line 82
    iget v5, p0, Landroid/media/MediaCodec$BufferInfo;->size:I

    .line 83
    .line 84
    iget-wide v6, p0, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    .line 85
    .line 86
    iget v8, p0, Landroid/media/MediaCodec$BufferInfo;->flags:I

    .line 87
    .line 88
    move-object v3, p1

    .line 89
    invoke-virtual/range {v3 .. v8}, Landroid/media/MediaCodec$BufferInfo;->set(IIJI)V

    .line 90
    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_5
    const/4 p1, -0x2

    .line 94
    if-ne v2, p1, :cond_6

    .line 95
    .line 96
    iget-object p1, p0, LO3/g;->g:Ljava/util/ArrayDeque;

    .line 97
    .line 98
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->remove()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Landroid/media/MediaFormat;

    .line 103
    .line 104
    iput-object p1, p0, LO3/g;->h:Landroid/media/MediaFormat;

    .line 105
    .line 106
    :cond_6
    :goto_2
    monitor-exit v1

    .line 107
    return v2

    .line 108
    :cond_7
    new-instance p0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 109
    .line 110
    invoke-direct {p0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 111
    .line 112
    .line 113
    throw p0

    .line 114
    :goto_3
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 115
    throw p0
.end method

.method public final n(I)Ljava/nio/ByteBuffer;
    .locals 0

    .line 1
    iget-object p0, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/media/MediaCodec;->getOutputBuffer(I)Ljava/nio/ByteBuffer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final o(Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    iget-object p0, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 2
    .line 3
    invoke-static {p0, p1}, LJ3/b0;->b(Landroid/media/MediaCodec;Ljava/util/ArrayList;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final p(Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    iget-object p0, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 2
    .line 3
    invoke-static {p0, p1}, LJ3/a0;->b(Landroid/media/MediaCodec;Ljava/util/ArrayList;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final q(LX3/i$e;Landroid/os/Handler;)V
    .locals 1

    .line 1
    new-instance v0, LO3/b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LO3/b;-><init>(LO3/e;LX3/i$e;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 7
    .line 8
    invoke-virtual {p0, v0, p2}, Landroid/media/MediaCodec;->setOnFrameRenderedListener(Landroid/media/MediaCodec$OnFrameRenderedListener;Landroid/os/Handler;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final release()V
    .locals 6

    .line 1
    const/16 v0, 0x21

    .line 2
    .line 3
    const/16 v1, 0x23

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    :try_start_0
    iget v3, p0, LO3/e;->f:I

    .line 7
    .line 8
    if-ne v3, v2, :cond_0

    .line 9
    .line 10
    iget-object v3, p0, LO3/e;->c:LO3/p;

    .line 11
    .line 12
    invoke-interface {v3}, LO3/p;->shutdown()V

    .line 13
    .line 14
    .line 15
    iget-object v3, p0, LO3/e;->b:LO3/g;

    .line 16
    .line 17
    iget-object v4, v3, LO3/g;->a:Ljava/lang/Object;

    .line 18
    .line 19
    monitor-enter v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 20
    :try_start_1
    iput-boolean v2, v3, LO3/g;->m:Z

    .line 21
    .line 22
    iget-object v5, v3, LO3/g;->b:Landroid/os/HandlerThread;

    .line 23
    .line 24
    invoke-virtual {v5}, Landroid/os/HandlerThread;->quit()Z

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3}, LO3/g;->a()V

    .line 28
    .line 29
    .line 30
    monitor-exit v4

    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception v3

    .line 33
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    :try_start_2
    throw v3

    .line 35
    :catchall_1
    move-exception v3

    .line 36
    goto :goto_3

    .line 37
    :cond_0
    :goto_0
    const/4 v3, 0x2

    .line 38
    iput v3, p0, LO3/e;->f:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 39
    .line 40
    iget-boolean v3, p0, LO3/e;->e:Z

    .line 41
    .line 42
    if-nez v3, :cond_4

    .line 43
    .line 44
    :try_start_3
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 45
    .line 46
    if-ge v3, v0, :cond_1

    .line 47
    .line 48
    iget-object v0, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 49
    .line 50
    invoke-virtual {v0}, Landroid/media/MediaCodec;->stop()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :catchall_2
    move-exception v0

    .line 55
    goto :goto_2

    .line 56
    :cond_1
    :goto_1
    if-lt v3, v1, :cond_2

    .line 57
    .line 58
    iget-object v0, p0, LO3/e;->d:LO3/n;

    .line 59
    .line 60
    if-eqz v0, :cond_2

    .line 61
    .line 62
    iget-object v1, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 63
    .line 64
    invoke-virtual {v0, v1}, LO3/n;->a(Landroid/media/MediaCodec;)V

    .line 65
    .line 66
    .line 67
    :cond_2
    iget-object v0, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 68
    .line 69
    invoke-virtual {v0}, Landroid/media/MediaCodec;->release()V

    .line 70
    .line 71
    .line 72
    iput-boolean v2, p0, LO3/e;->e:Z

    .line 73
    .line 74
    return-void

    .line 75
    :goto_2
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 76
    .line 77
    if-lt v3, v1, :cond_3

    .line 78
    .line 79
    iget-object v1, p0, LO3/e;->d:LO3/n;

    .line 80
    .line 81
    if-eqz v1, :cond_3

    .line 82
    .line 83
    iget-object v3, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 84
    .line 85
    invoke-virtual {v1, v3}, LO3/n;->a(Landroid/media/MediaCodec;)V

    .line 86
    .line 87
    .line 88
    :cond_3
    iget-object v1, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 89
    .line 90
    invoke-virtual {v1}, Landroid/media/MediaCodec;->release()V

    .line 91
    .line 92
    .line 93
    iput-boolean v2, p0, LO3/e;->e:Z

    .line 94
    .line 95
    throw v0

    .line 96
    :cond_4
    return-void

    .line 97
    :goto_3
    iget-boolean v4, p0, LO3/e;->e:Z

    .line 98
    .line 99
    if-nez v4, :cond_8

    .line 100
    .line 101
    :try_start_4
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 102
    .line 103
    if-ge v4, v0, :cond_5

    .line 104
    .line 105
    iget-object v0, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 106
    .line 107
    invoke-virtual {v0}, Landroid/media/MediaCodec;->stop()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 108
    .line 109
    .line 110
    goto :goto_4

    .line 111
    :catchall_3
    move-exception v0

    .line 112
    goto :goto_5

    .line 113
    :cond_5
    :goto_4
    if-lt v4, v1, :cond_6

    .line 114
    .line 115
    iget-object v0, p0, LO3/e;->d:LO3/n;

    .line 116
    .line 117
    if-eqz v0, :cond_6

    .line 118
    .line 119
    iget-object v1, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 120
    .line 121
    invoke-virtual {v0, v1}, LO3/n;->a(Landroid/media/MediaCodec;)V

    .line 122
    .line 123
    .line 124
    :cond_6
    iget-object v0, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 125
    .line 126
    invoke-virtual {v0}, Landroid/media/MediaCodec;->release()V

    .line 127
    .line 128
    .line 129
    iput-boolean v2, p0, LO3/e;->e:Z

    .line 130
    .line 131
    goto :goto_6

    .line 132
    :goto_5
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 133
    .line 134
    if-lt v3, v1, :cond_7

    .line 135
    .line 136
    iget-object v1, p0, LO3/e;->d:LO3/n;

    .line 137
    .line 138
    if-eqz v1, :cond_7

    .line 139
    .line 140
    iget-object v3, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 141
    .line 142
    invoke-virtual {v1, v3}, LO3/n;->a(Landroid/media/MediaCodec;)V

    .line 143
    .line 144
    .line 145
    :cond_7
    iget-object v1, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 146
    .line 147
    invoke-virtual {v1}, Landroid/media/MediaCodec;->release()V

    .line 148
    .line 149
    .line 150
    iput-boolean v2, p0, LO3/e;->e:Z

    .line 151
    .line 152
    throw v0

    .line 153
    :cond_8
    :goto_6
    throw v3
.end method

.method public final setVideoScalingMode(I)V
    .locals 0

    .line 1
    iget-object p0, p0, LO3/e;->a:Landroid/media/MediaCodec;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroid/media/MediaCodec;->setVideoScalingMode(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
