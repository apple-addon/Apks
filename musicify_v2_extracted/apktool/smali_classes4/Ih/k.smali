.class public final LIh/k;
.super Lzh/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LIh/k$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzh/c<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# instance fields
.field public final b:LOh/b;

.field public final c:J

.field public final d:J

.field public final e:Ljava/util/concurrent/TimeUnit;


# direct methods
.method public constructor <init>(JJLOh/b;)V
    .locals 1

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    invoke-direct {p0}, Lzh/c;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-wide p1, p0, LIh/k;->c:J

    .line 7
    .line 8
    iput-wide p3, p0, LIh/k;->d:J

    .line 9
    .line 10
    iput-object v0, p0, LIh/k;->e:Ljava/util/concurrent/TimeUnit;

    .line 11
    .line 12
    iput-object p5, p0, LIh/k;->b:LOh/b;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final h(Lzh/f;)V
    .locals 7

    .line 1
    new-instance v1, LIh/k$a;

    .line 2
    .line 3
    invoke-direct {v1, p1}, LIh/k$a;-><init>(Lzh/f;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v1}, Lzk/b;->d(Lzk/c;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LIh/k;->b:LOh/b;

    .line 10
    .line 11
    iget-object p1, v1, LIh/k$a;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    iget-object v6, p0, LIh/k;->e:Ljava/util/concurrent/TimeUnit;

    .line 14
    .line 15
    iget-wide v2, p0, LIh/k;->c:J

    .line 16
    .line 17
    iget-wide v4, p0, LIh/k;->d:J

    .line 18
    .line 19
    invoke-virtual/range {v0 .. v6}, LOh/b;->e(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)LAh/b;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {p1, p0}, LEh/b;->o(Ljava/util/concurrent/atomic/AtomicReference;LAh/b;)Z

    .line 24
    .line 25
    .line 26
    return-void
.end method
