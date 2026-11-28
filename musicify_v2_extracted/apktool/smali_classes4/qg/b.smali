.class public final synthetic Lqg/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lqg/j$b;


# instance fields
.field public final synthetic a:Lqg/i;

.field public final synthetic b:Ljava/lang/Runnable;

.field public final synthetic c:J

.field public final synthetic d:Ljava/util/concurrent/TimeUnit;


# direct methods
.method public synthetic constructor <init>(Lqg/i;Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lqg/b;->a:Lqg/i;

    .line 5
    .line 6
    iput-object p2, p0, Lqg/b;->b:Ljava/lang/Runnable;

    .line 7
    .line 8
    iput-wide p3, p0, Lqg/b;->c:J

    .line 9
    .line 10
    iput-object p5, p0, Lqg/b;->d:Ljava/util/concurrent/TimeUnit;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Lqg/j$a;)Ljava/util/concurrent/ScheduledFuture;
    .locals 4

    .line 1
    iget-object v0, p0, Lqg/b;->a:Lqg/i;

    .line 2
    .line 3
    new-instance v1, LR2/e;

    .line 4
    .line 5
    iget-object v2, p0, Lqg/b;->b:Ljava/lang/Runnable;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    invoke-direct {v1, v0, v2, p1, v3}, LR2/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    iget-wide v2, p0, Lqg/b;->c:J

    .line 12
    .line 13
    iget-object p0, p0, Lqg/b;->d:Ljava/util/concurrent/TimeUnit;

    .line 14
    .line 15
    iget-object p1, v0, Lqg/i;->b:Ljava/util/concurrent/ScheduledExecutorService;

    .line 16
    .line 17
    invoke-interface {p1, v1, v2, v3, p0}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
