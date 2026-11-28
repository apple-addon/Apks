.class public final synthetic Lqg/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lqg/j$b;


# instance fields
.field public final synthetic a:Lqg/i;

.field public final synthetic b:Ljava/lang/Runnable;

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:Ljava/util/concurrent/TimeUnit;


# direct methods
.method public synthetic constructor <init>(Lqg/i;Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lqg/c;->a:Lqg/i;

    .line 5
    .line 6
    iput-object p2, p0, Lqg/c;->b:Ljava/lang/Runnable;

    .line 7
    .line 8
    iput-wide p3, p0, Lqg/c;->c:J

    .line 9
    .line 10
    iput-wide p5, p0, Lqg/c;->d:J

    .line 11
    .line 12
    iput-object p7, p0, Lqg/c;->e:Ljava/util/concurrent/TimeUnit;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Lqg/j$a;)Ljava/util/concurrent/ScheduledFuture;
    .locals 8

    .line 1
    iget-object v0, p0, Lqg/c;->a:Lqg/i;

    .line 2
    .line 3
    new-instance v2, Lcom/google/android/exoplayer2/source/d;

    .line 4
    .line 5
    iget-object v1, p0, Lqg/c;->b:Ljava/lang/Runnable;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    invoke-direct {v2, v0, v1, p1, v3}, Lcom/google/android/exoplayer2/source/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    iget-wide v5, p0, Lqg/c;->d:J

    .line 12
    .line 13
    iget-object v7, p0, Lqg/c;->e:Ljava/util/concurrent/TimeUnit;

    .line 14
    .line 15
    iget-object v1, v0, Lqg/i;->b:Ljava/util/concurrent/ScheduledExecutorService;

    .line 16
    .line 17
    iget-wide v3, p0, Lqg/c;->c:J

    .line 18
    .line 19
    invoke-interface/range {v1 .. v7}, Ljava/util/concurrent/ScheduledExecutorService;->scheduleAtFixedRate(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
