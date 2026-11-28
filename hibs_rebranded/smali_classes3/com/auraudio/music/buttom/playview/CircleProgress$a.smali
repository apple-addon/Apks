.class public Lcom/auraudio/music/buttom/playview/CircleProgress$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/buttom/playview/CircleProgress;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/buttom/playview/CircleProgress$a$b;
    }
.end annotation


# static fields
.field public static final j:I = 0x10


# instance fields
.field public a:Landroid/os/Handler;

.field public b:Z

.field public c:Ljava/util/Timer;

.field public d:Lcom/auraudio/music/buttom/playview/CircleProgress$a$b;

.field public e:I

.field public f:I

.field public g:F

.field public h:J

.field public final synthetic i:Lcom/auraudio/music/buttom/playview/CircleProgress;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/buttom/playview/CircleProgress;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->i:Lcom/auraudio/music/buttom/playview/CircleProgress;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/auraudio/music/buttom/playview/CircleProgress$a$a;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/buttom/playview/CircleProgress$a$a;-><init>(Lcom/auraudio/music/buttom/playview/CircleProgress$a;Lcom/auraudio/music/buttom/playview/CircleProgress;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->a:Landroid/os/Handler;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput-boolean p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->b:Z

    .line 15
    .line 16
    new-instance v0, Ljava/util/Timer;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/Timer;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->c:Ljava/util/Timer;

    .line 22
    .line 23
    iput p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->e:I

    .line 24
    .line 25
    const/16 p1, 0x32

    .line 26
    .line 27
    iput p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->f:I

    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    iput p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->g:F

    .line 31
    .line 32
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/buttom/playview/CircleProgress$a;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->h:J

    .line 2
    .line 3
    return-wide p1
.end method


# virtual methods
.method public declared-synchronized b(I)V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    if-lez p1, :cond_1

    .line 3
    .line 4
    :try_start_0
    iget-boolean v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->b:Z

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    iput-wide v2, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->h:J

    .line 13
    .line 14
    iput-boolean v1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->b:Z

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->i:Lcom/auraudio/music/buttom/playview/CircleProgress;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/buttom/playview/CircleProgress;->setMainProgress(I)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->i:Lcom/auraudio/music/buttom/playview/CircleProgress;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lcom/auraudio/music/buttom/playview/CircleProgress;->setSubProgress(I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->i:Lcom/auraudio/music/buttom/playview/CircleProgress;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/buttom/playview/CircleProgress;->a(Lcom/auraudio/music/buttom/playview/CircleProgress;)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iput v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->e:I

    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->i:Lcom/auraudio/music/buttom/playview/CircleProgress;

    .line 36
    .line 37
    iget v1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->f:I

    .line 38
    .line 39
    const/16 v2, 0x3e8

    .line 40
    .line 41
    div-int/2addr v2, v1

    .line 42
    mul-int v2, v2, p1

    .line 43
    .line 44
    invoke-static {v0, v2}, Lcom/auraudio/music/buttom/playview/CircleProgress;->b(Lcom/auraudio/music/buttom/playview/CircleProgress;I)I

    .line 45
    .line 46
    .line 47
    const/4 p1, 0x0

    .line 48
    iput p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->g:F

    .line 49
    .line 50
    new-instance v1, Lcom/auraudio/music/buttom/playview/CircleProgress$a$b;

    .line 51
    .line 52
    invoke-direct {v1, p0}, Lcom/auraudio/music/buttom/playview/CircleProgress$a$b;-><init>(Lcom/auraudio/music/buttom/playview/CircleProgress$a;)V

    .line 53
    .line 54
    .line 55
    iput-object v1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->d:Lcom/auraudio/music/buttom/playview/CircleProgress$a$b;

    .line 56
    .line 57
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->c:Ljava/util/Timer;

    .line 58
    .line 59
    iget p1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->f:I

    .line 60
    .line 61
    int-to-long v2, p1

    .line 62
    int-to-long v4, p1

    .line 63
    invoke-virtual/range {v0 .. v5}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;JJ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    .line 65
    .line 66
    monitor-exit p0

    .line 67
    return-void

    .line 68
    :catchall_0
    move-exception p1

    .line 69
    monitor-exit p0

    .line 70
    throw p1

    .line 71
    :cond_1
    :goto_0
    monitor-exit p0

    .line 72
    return-void
.end method

.method public declared-synchronized c()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :try_start_1
    iput-boolean v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->b:Z

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->i:Lcom/auraudio/music/buttom/playview/CircleProgress;

    .line 12
    .line 13
    iget v2, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->e:I

    .line 14
    .line 15
    invoke-static {v1, v2}, Lcom/auraudio/music/buttom/playview/CircleProgress;->b(Lcom/auraudio/music/buttom/playview/CircleProgress;I)I

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->i:Lcom/auraudio/music/buttom/playview/CircleProgress;

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Lcom/auraudio/music/buttom/playview/CircleProgress;->setMainProgress(I)V

    .line 21
    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->i:Lcom/auraudio/music/buttom/playview/CircleProgress;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Lcom/auraudio/music/buttom/playview/CircleProgress;->setSubProgress(I)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->d:Lcom/auraudio/music/buttom/playview/CircleProgress$a$b;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/util/TimerTask;->cancel()Z

    .line 33
    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    iput-object v0, p0, Lcom/auraudio/music/buttom/playview/CircleProgress$a;->d:Lcom/auraudio/music/buttom/playview/CircleProgress$a$b;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    :goto_0
    monitor-exit p0

    .line 42
    return-void

    .line 43
    :goto_1
    monitor-exit p0

    .line 44
    throw v0
.end method
