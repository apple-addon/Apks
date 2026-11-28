.class public final LKh/y;
.super LKh/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKh/y$b;,
        LKh/y$c;,
        LKh/y$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LKh/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final b:J

.field public final c:Ljava/util/concurrent/TimeUnit;

.field public final d:LOh/b;


# direct methods
.method public constructor <init>(Lzh/i;JLOh/b;)V
    .locals 1

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LKh/a;-><init>(Lzh/j;)V

    .line 4
    .line 5
    .line 6
    iput-wide p2, p0, LKh/y;->b:J

    .line 7
    .line 8
    iput-object v0, p0, LKh/y;->c:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p4, p0, LKh/y;->d:LOh/b;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final k(Lzh/k;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/k<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LKh/y$a;

    .line 2
    .line 3
    iget-object v1, p0, LKh/y;->d:LOh/b;

    .line 4
    .line 5
    invoke-virtual {v1}, LOh/b;->b()Lzh/l$b;

    .line 6
    .line 7
    .line 8
    move-result-object v5

    .line 9
    iget-wide v2, p0, LKh/y;->b:J

    .line 10
    .line 11
    iget-object v4, p0, LKh/y;->c:Ljava/util/concurrent/TimeUnit;

    .line 12
    .line 13
    move-object v1, p1

    .line 14
    invoke-direct/range {v0 .. v5}, LKh/y$a;-><init>(Lzh/k;JLjava/util/concurrent/TimeUnit;Lzh/l$b;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {v1, v0}, Lzh/k;->a(LAh/b;)V

    .line 18
    .line 19
    .line 20
    new-instance p1, LKh/y$c;

    .line 21
    .line 22
    const-wide/16 v1, 0x0

    .line 23
    .line 24
    invoke-direct {p1, v1, v2, v0}, LKh/y$c;-><init>(JLKh/y$b;)V

    .line 25
    .line 26
    .line 27
    iget-object v1, v0, LKh/y$a;->c:Ljava/util/concurrent/TimeUnit;

    .line 28
    .line 29
    iget-object v2, v0, LKh/y$a;->d:Lzh/l$b;

    .line 30
    .line 31
    iget-wide v3, v0, LKh/y$a;->b:J

    .line 32
    .line 33
    invoke-virtual {v2, p1, v3, v4, v1}, Lzh/l$b;->c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LAh/b;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget-object v1, v0, LKh/y$a;->e:LEh/e;

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    invoke-static {v1, p1}, LEh/b;->n(Ljava/util/concurrent/atomic/AtomicReference;LAh/b;)Z

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, LKh/a;->a:Lzh/j;

    .line 46
    .line 47
    invoke-interface {p0, v0}, Lzh/j;->d(Lzh/k;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method
