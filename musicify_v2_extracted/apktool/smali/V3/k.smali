.class public final LV3/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LV3/j$d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV3/k$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LV3/j$d;"
    }
.end annotation


# instance fields
.field public final a:J

.field public final b:LF3/n;

.field public final c:I

.field public final d:LF3/A;

.field public final e:LV3/k$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV3/k$a<",
            "+TT;>;"
        }
    .end annotation
.end field

.field public volatile f:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LF3/f;LF3/n;LV3/k$a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LF3/A;

    .line 5
    .line 6
    invoke-direct {v0, p1}, LF3/A;-><init>(LF3/f;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LV3/k;->d:LF3/A;

    .line 10
    .line 11
    iput-object p2, p0, LV3/k;->b:LF3/n;

    .line 12
    .line 13
    const/4 p1, 0x4

    .line 14
    iput p1, p0, LV3/k;->c:I

    .line 15
    .line 16
    iput-object p3, p0, LV3/k;->e:LV3/k$a;

    .line 17
    .line 18
    sget-object p1, LR3/q;->g:Ljava/util/concurrent/atomic/AtomicLong;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    .line 21
    .line 22
    .line 23
    move-result-wide p1

    .line 24
    iput-wide p1, p0, LV3/k;->a:J

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final cancelLoad()V
    .locals 0

    .line 1
    return-void
.end method

.method public final load()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LV3/k;->d:LF3/A;

    .line 2
    .line 3
    const-wide/16 v1, 0x0

    .line 4
    .line 5
    iput-wide v1, v0, LF3/A;->b:J

    .line 6
    .line 7
    new-instance v0, LF3/l;

    .line 8
    .line 9
    iget-object v1, p0, LV3/k;->d:LF3/A;

    .line 10
    .line 11
    iget-object v2, p0, LV3/k;->b:LF3/n;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2}, LF3/l;-><init>(LF3/f;LF3/n;)V

    .line 14
    .line 15
    .line 16
    :try_start_0
    invoke-virtual {v0}, LF3/l;->a()V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, LV3/k;->d:LF3/A;

    .line 20
    .line 21
    iget-object v1, v1, LF3/A;->a:LF3/f;

    .line 22
    .line 23
    invoke-interface {v1}, LF3/f;->getUri()Landroid/net/Uri;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    iget-object v2, p0, LV3/k;->e:LV3/k$a;

    .line 31
    .line 32
    invoke-interface {v2, v1, v0}, LV3/k$a;->a(Landroid/net/Uri;LF3/l;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iput-object v1, p0, LV3/k;->f:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    invoke-static {v0}, LC3/d0;->h(Ljava/io/Closeable;)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :catchall_0
    move-exception p0

    .line 43
    invoke-static {v0}, LC3/d0;->h(Ljava/io/Closeable;)V

    .line 44
    .line 45
    .line 46
    throw p0
.end method
