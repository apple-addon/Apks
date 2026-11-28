.class public final LKh/v$a;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "MusicApp"

# interfaces
.implements Lzh/k;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKh/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicReference<",
        "LAh/b;",
        ">;",
        "Lzh/k<",
        "TR;>;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x3540c639803a63b9L


# instance fields
.field public final a:LKh/v$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKh/v$b<",
            "TT;TR;>;"
        }
    .end annotation
.end field

.field public final b:J

.field public final c:I

.field public volatile d:LTh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTh/g<",
            "TR;>;"
        }
    .end annotation
.end field

.field public volatile e:Z


# direct methods
.method public constructor <init>(LKh/v$b;JI)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKh/v$b<",
            "TT;TR;>;JI)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKh/v$a;->a:LKh/v$b;

    .line 5
    .line 6
    iput-wide p2, p0, LKh/v$a;->b:J

    .line 7
    .line 8
    iput p4, p0, LKh/v$a;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 2

    .line 1
    invoke-static {p0, p1}, LEh/b;->o(Ljava/util/concurrent/atomic/AtomicReference;LAh/b;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    instance-of v0, p1, LTh/b;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    check-cast p1, LTh/b;

    .line 12
    .line 13
    const/4 v0, 0x7

    .line 14
    invoke-interface {p1, v0}, LTh/c;->g(I)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x1

    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    iput-object p1, p0, LKh/v$a;->d:LTh/g;

    .line 22
    .line 23
    iput-boolean v1, p0, LKh/v$a;->e:Z

    .line 24
    .line 25
    iget-object p0, p0, LKh/v$a;->a:LKh/v$b;

    .line 26
    .line 27
    invoke-virtual {p0}, LKh/v$b;->d()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    const/4 v1, 0x2

    .line 32
    if-ne v0, v1, :cond_1

    .line 33
    .line 34
    iput-object p1, p0, LKh/v$a;->d:LTh/g;

    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    new-instance p1, LTh/i;

    .line 38
    .line 39
    iget v0, p0, LKh/v$a;->c:I

    .line 40
    .line 41
    invoke-direct {p1, v0}, LTh/i;-><init>(I)V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, LKh/v$a;->d:LTh/g;

    .line 45
    .line 46
    :cond_2
    return-void
.end method

.method public final b()V
    .locals 4

    .line 1
    iget-wide v0, p0, LKh/v$a;->b:J

    .line 2
    .line 3
    iget-object v2, p0, LKh/v$a;->a:LKh/v$b;

    .line 4
    .line 5
    iget-wide v2, v2, LKh/v$b;->j:J

    .line 6
    .line 7
    cmp-long v0, v0, v2

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, LKh/v$a;->e:Z

    .line 13
    .line 14
    iget-object p0, p0, LKh/v$a;->a:LKh/v$b;

    .line 15
    .line 16
    invoke-virtual {p0}, LKh/v$b;->d()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TR;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LKh/v$a;->d:LTh/g;

    .line 2
    .line 3
    iget-wide v1, p0, LKh/v$a;->b:J

    .line 4
    .line 5
    iget-object v3, p0, LKh/v$a;->a:LKh/v$b;

    .line 6
    .line 7
    iget-wide v3, v3, LKh/v$b;->j:J

    .line 8
    .line 9
    cmp-long v1, v1, v3

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0, p1}, LTh/g;->offer(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object p0, p0, LKh/v$a;->a:LKh/v$b;

    .line 21
    .line 22
    invoke-virtual {p0}, LKh/v$b;->d()V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 5

    .line 1
    iget-object v0, p0, LKh/v$a;->a:LKh/v$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-wide v1, p0, LKh/v$a;->b:J

    .line 7
    .line 8
    iget-wide v3, v0, LKh/v$b;->j:J

    .line 9
    .line 10
    cmp-long v1, v1, v3

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    iget-object v1, v0, LKh/v$b;->d:LRh/c;

    .line 15
    .line 16
    invoke-virtual {v1, p1}, LRh/c;->b(Ljava/lang/Throwable;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    iget-object p1, v0, LKh/v$b;->g:LAh/b;

    .line 23
    .line 24
    invoke-interface {p1}, LAh/b;->dispose()V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    iput-boolean p1, v0, LKh/v$b;->e:Z

    .line 29
    .line 30
    iput-boolean p1, p0, LKh/v$a;->e:Z

    .line 31
    .line 32
    invoke-virtual {v0}, LKh/v$b;->d()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_0
    invoke-static {p1}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method
