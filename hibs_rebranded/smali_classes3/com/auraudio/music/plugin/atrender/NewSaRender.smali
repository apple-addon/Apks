.class public Lcom/auraudio/music/plugin/atrender/NewSaRender;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt6/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/plugin/atrender/NewSaRender$f;,
        Lcom/auraudio/music/plugin/atrender/NewSaRender$c;,
        Lcom/auraudio/music/plugin/atrender/NewSaRender$b;,
        Lcom/auraudio/music/plugin/atrender/NewSaRender$g;,
        Lcom/auraudio/music/plugin/atrender/NewSaRender$e;,
        Lcom/auraudio/music/plugin/atrender/NewSaRender$d;
    }
.end annotation


# static fields
.field public static d:Lorg/apache/log4j/Logger; = null

.field public static final e:I = 0x0

.field public static final f:I = 0x1

.field public static g:I


# instance fields
.field public a:Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

.field public b:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

.field public c:Lcom/auraudio/music/plugin/atrender/NewSaRender$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/plugin/atrender/NewSaRender;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->d:Lorg/apache/log4j/Logger;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    sput v0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->g:I

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$f;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 7
    .line 8
    new-instance v0, Lcom/auraudio/music/plugin/atrender/NewSaRender$c;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Lcom/auraudio/music/plugin/atrender/NewSaRender$c;-><init>(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$c;

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic i()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->d:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic j(Ljava/nio/ByteBuffer;I)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->poll(Ljava/nio/ByteBuffer;I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic k(Lcom/auraudio/music/plugin/atrender/NewSaRender;III)I
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->native_audioCreate(III)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic l(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->native_notify()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->native_lock()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic n(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->native_unlock()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private native native_audioCreate(III)I
.end method

.method private native native_audioDestroy()V
.end method

.method private native native_audioStop()V
.end method

.method private native native_clearBuffer()V
.end method

.method private native native_lock()V
.end method

.method private native native_notify()V
.end method

.method private native native_unlock()V
.end method

.method private native native_wait()V
.end method

.method public static synthetic o(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->native_wait()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic p(Lcom/auraudio/music/plugin/atrender/NewSaRender;)Lcom/auraudio/music/plugin/atrender/NewSaRender$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$c;

    .line 2
    .line 3
    return-object p0
.end method

.method private static final native poll(Ljava/nio/ByteBuffer;I)I
.end method

.method public static synthetic q(Lcom/auraudio/music/plugin/atrender/NewSaRender;)Lcom/auraudio/music/plugin/atrender/NewSaRender$f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic r(Lcom/auraudio/music/plugin/atrender/NewSaRender;Lcom/auraudio/music/plugin/atrender/NewSaRender$f;)Lcom/auraudio/music/plugin/atrender/NewSaRender$f;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic s(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->native_audioStop()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final native setBufferSize(I)V
.end method

.method public static synthetic t(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->native_audioDestroy()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->native_clearBuffer()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(III)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/auraudio/music/plugin/atrender/NewSaRender;->d:Lorg/apache/log4j/Logger;

    .line 6
    .line 7
    const-string p2, "audioCreate Thread already exist, destroy it first."

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/plugin/atrender/NewSaRender;->g()V

    .line 13
    .line 14
    .line 15
    :cond_0
    monitor-enter p0

    .line 16
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    sget-object p1, Lcom/auraudio/music/plugin/atrender/NewSaRender;->d:Lorg/apache/log4j/Logger;

    .line 21
    .line 22
    const-string p2, "Thread already exist. 2"

    .line 23
    .line 24
    invoke-virtual {p1, p2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    monitor-exit p0

    .line 28
    const/4 p1, 0x1

    .line 29
    return p1

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    new-instance p1, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

    .line 33
    .line 34
    invoke-direct {p1, p0}, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;-><init>(Lcom/auraudio/music/plugin/atrender/NewSaRender;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->b()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    monitor-exit p0

    .line 49
    return p1

    .line 50
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 51
    throw p1
.end method

.method public b()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

    .line 3
    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 7
    .line 8
    sget-object v2, Lcom/auraudio/music/plugin/atrender/NewSaRender$f;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->d()V

    .line 14
    .line 15
    .line 16
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    sget-object v0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->d:Lorg/apache/log4j/Logger;

    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v2, "audioPause mThread = "

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget-object v2, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v2, ", mRenderState = "

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    iget-object v2, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    monitor-exit p0

    .line 55
    return-void

    .line 56
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    throw v0
.end method

.method public c()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

    .line 3
    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 7
    .line 8
    sget-object v2, Lcom/auraudio/music/plugin/atrender/NewSaRender$f;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->a()V

    .line 14
    .line 15
    .line 16
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    sget-object v0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->d:Lorg/apache/log4j/Logger;

    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v2, "clearBuffer mThread = "

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget-object v2, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v2, ", mRenderState = "

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    iget-object v2, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    monitor-exit p0

    .line 55
    return-void

    .line 56
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    throw v0
.end method

.method public d(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public e()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

    .line 3
    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 7
    .line 8
    sget-object v2, Lcom/auraudio/music/plugin/atrender/NewSaRender$f;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->g()V

    .line 14
    .line 15
    .line 16
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    sget-object v0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->d:Lorg/apache/log4j/Logger;

    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v2, "audioStop mThread = "

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget-object v2, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v2, ", mRenderState = "

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    iget-object v2, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    monitor-exit p0

    .line 55
    return-void

    .line 56
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    throw v0
.end method

.method public f()I
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

    .line 3
    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 7
    .line 8
    sget-object v2, Lcom/auraudio/music/plugin/atrender/NewSaRender$f;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->i()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    monitor-exit p0

    .line 18
    return v0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    :goto_0
    sget-object v0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->d:Lorg/apache/log4j/Logger;

    .line 22
    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v2, "audioPause mThread = "

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    iget-object v2, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v2, ", mRenderState = "

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    iget-object v2, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    monitor-exit p0

    .line 56
    const/4 v0, 0x0

    .line 57
    return v0

    .line 58
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    throw v0
.end method

.method public g()V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->d:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    const-string v1, "audio destroy 0 "

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

    .line 9
    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 13
    .line 14
    sget-object v1, Lcom/auraudio/music/plugin/atrender/NewSaRender$f;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 15
    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    goto :goto_3

    .line 19
    :cond_0
    monitor-enter p0

    .line 20
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-object v2, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 25
    .line 26
    if-ne v2, v1, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-virtual {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    :try_start_1
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/Thread;->join()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception v0

    .line 39
    goto :goto_2

    .line 40
    :catch_0
    move-exception v0

    .line 41
    :try_start_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    :goto_0
    const/4 v0, 0x0

    .line 45
    iput-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

    .line 46
    .line 47
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 48
    sget-object v0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->d:Lorg/apache/log4j/Logger;

    .line 49
    .line 50
    const-string v1, "audio destroy 2"

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_2
    :goto_1
    :try_start_3
    monitor-exit p0

    .line 57
    return-void

    .line 58
    :goto_2
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 59
    throw v0

    .line 60
    :cond_3
    :goto_3
    sget-object v0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->d:Lorg/apache/log4j/Logger;

    .line 61
    .line 62
    const-string v1, "audio destroy -1 "

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public h()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

    .line 3
    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 7
    .line 8
    sget-object v2, Lcom/auraudio/music/plugin/atrender/NewSaRender$f;->c:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/plugin/atrender/NewSaRender$b;->f()V

    .line 14
    .line 15
    .line 16
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    sget-object v0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->d:Lorg/apache/log4j/Logger;

    .line 21
    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 25
    .line 26
    .line 27
    const-string v2, "audioStart mThread = "

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget-object v2, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->a:Lcom/auraudio/music/plugin/atrender/NewSaRender$b;

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v2, ", mRenderState = "

    .line 38
    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    iget-object v2, p0, Lcom/auraudio/music/plugin/atrender/NewSaRender;->b:Lcom/auraudio/music/plugin/atrender/NewSaRender$f;

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    monitor-exit p0

    .line 55
    return-void

    .line 56
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    throw v0
.end method
