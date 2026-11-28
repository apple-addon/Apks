.class public abstract Lׅ/i1;
.super Lׅ/sz1;
.source "_"


# static fields
.field public static final P:Lׅ/vv0;


# instance fields
.field public H:Z

.field public K:I

.field public X:Z

.field public x:Ljava/util/Timer;

.field public y:Lׅ/h1;

.field public final Р:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget v0, Lׅ/an0;->В:I

    .line 2
    .line 3
    const-class v0, Lׅ/i1;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lׅ/an0;->B(Ljava/lang/String;)Lׅ/vv0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lׅ/i1;->P:Lׅ/vv0;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-direct {p0, v0}, Lׅ/sz1;-><init>(I)V

    .line 3
    .line 4
    .line 5
    const/16 v0, 0x3c

    .line 6
    .line 7
    iput v0, p0, Lׅ/i1;->K:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lׅ/i1;->H:Z

    .line 11
    .line 12
    new-instance v0, Ljava/lang/Object;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lׅ/i1;->Р:Ljava/lang/Object;

    .line 18
    .line 19
    return-void
.end method

.method public static a(Lׅ/i1;Lׅ/c92;J)V
    .locals 3

    .line 1
    sget-object p0, Lׅ/i1;->P:Lׅ/vv0;

    .line 2
    .line 3
    instance-of v0, p1, Lׅ/e92;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    check-cast p1, Lׅ/e92;

    .line 9
    .line 10
    iget-wide v0, p1, Lׅ/e92;->P:J

    .line 11
    .line 12
    cmp-long v2, v0, p2

    .line 13
    .line 14
    if-gez v2, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    const-string p0, "The connection was closed because the other endpoint did not respond with a pong in time. For more information check: https://github.com/TooTallNate/Java-WebSocket/wiki/Lost-connection-detection"

    .line 20
    .line 21
    const/4 p2, 0x0

    .line 22
    const/16 p3, 0x3ee

    .line 23
    .line 24
    invoke-virtual {p1, p0, p3, p2}, Lׅ/e92;->B(Ljava/lang/String;IZ)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iget p2, p1, Lׅ/e92;->x:I

    .line 29
    .line 30
    const/4 p3, 0x2

    .line 31
    if-ne p2, p3, :cond_3

    .line 32
    .line 33
    iget-object p0, p1, Lׅ/e92;->p:Lׅ/l31;

    .line 34
    .line 35
    if-nez p0, :cond_2

    .line 36
    .line 37
    new-instance p0, Lׅ/l31;

    .line 38
    .line 39
    const/4 p2, 0x4

    .line 40
    const/4 p3, 0x0

    .line 41
    invoke-direct {p0, p2, p3}, Lׅ/ro;-><init>(II)V

    .line 42
    .line 43
    .line 44
    iput-object p0, p1, Lׅ/e92;->p:Lׅ/l31;

    .line 45
    .line 46
    :cond_2
    iget-object p0, p1, Lׅ/e92;->p:Lׅ/l31;

    .line 47
    .line 48
    invoke-static {p0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {p1, p0}, Lׅ/e92;->у(Ljava/util/Collection;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/i1;->x:Ljava/util/Timer;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, Lׅ/i1;->x:Ljava/util/Timer;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lׅ/i1;->y:Lׅ/h1;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/util/TimerTask;->cancel()Z

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Lׅ/i1;->y:Lׅ/h1;

    .line 19
    .line 20
    :cond_1
    new-instance v0, Ljava/util/Timer;

    .line 21
    .line 22
    const-string v1, "WebSocketTimer"

    .line 23
    .line 24
    invoke-direct {v0, v1}, Ljava/util/Timer;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, Lׅ/i1;->x:Ljava/util/Timer;

    .line 28
    .line 29
    new-instance v3, Lׅ/h1;

    .line 30
    .line 31
    invoke-direct {v3, p0}, Lׅ/h1;-><init>(Lׅ/i1;)V

    .line 32
    .line 33
    .line 34
    iput-object v3, p0, Lׅ/i1;->y:Lׅ/h1;

    .line 35
    .line 36
    iget-object v2, p0, Lׅ/i1;->x:Ljava/util/Timer;

    .line 37
    .line 38
    iget v0, p0, Lׅ/i1;->K:I

    .line 39
    .line 40
    int-to-long v0, v0

    .line 41
    const-wide/16 v4, 0x3e8

    .line 42
    .line 43
    mul-long v4, v4, v0

    .line 44
    .line 45
    move-wide v6, v4

    .line 46
    invoke-virtual/range {v2 .. v7}, Ljava/util/Timer;->scheduleAtFixedRate(Ljava/util/TimerTask;JJ)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final d()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/i1;->Р:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget v1, p0, Lׅ/i1;->K:I

    .line 5
    .line 6
    if-gtz v1, :cond_0

    .line 7
    .line 8
    sget-object v1, Lׅ/i1;->P:Lׅ/vv0;

    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    monitor-exit v0

    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    sget-object v1, Lׅ/i1;->P:Lׅ/vv0;

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    iput-boolean v1, p0, Lׅ/i1;->H:Z

    .line 24
    .line 25
    invoke-virtual {p0}, Lׅ/i1;->b()V

    .line 26
    .line 27
    .line 28
    monitor-exit v0

    .line 29
    return-void

    .line 30
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    throw v1
.end method
