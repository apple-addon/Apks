.class public final LKh/g$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/k;
.implements LAh/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKh/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lzh/k<",
        "TT;>;",
        "LAh/b;"
    }
.end annotation


# instance fields
.field public final a:Lzh/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzh/k<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final b:Z

.field public c:LAh/b;

.field public d:J

.field public e:Z


# direct methods
.method public constructor <init>(Lzh/k;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKh/g$a;->a:Lzh/k;

    .line 5
    .line 6
    iput-boolean p2, p0, LKh/g$a;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LKh/g$a;->c:LAh/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, LEh/b;->p(LAh/b;LAh/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, LKh/g$a;->c:LAh/b;

    .line 10
    .line 11
    iget-object p1, p0, LKh/g$a;->a:Lzh/k;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lzh/k;->a(LAh/b;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LKh/g$a;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LKh/g$a;->e:Z

    .line 7
    .line 8
    iget-object v0, p0, LKh/g$a;->a:Lzh/k;

    .line 9
    .line 10
    iget-boolean p0, p0, LKh/g$a;->b:Z

    .line 11
    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 15
    .line 16
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {v0, p0}, Lzh/k;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    invoke-interface {v0}, Lzh/k;->b()V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LKh/g$a;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-wide v0, p0, LKh/g$a;->d:J

    .line 7
    .line 8
    const-wide/16 v2, 0x0

    .line 9
    .line 10
    cmp-long v2, v0, v2

    .line 11
    .line 12
    if-nez v2, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, LKh/g$a;->e:Z

    .line 16
    .line 17
    iget-object v0, p0, LKh/g$a;->c:LAh/b;

    .line 18
    .line 19
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, LKh/g$a;->a:Lzh/k;

    .line 23
    .line 24
    invoke-interface {p0, p1}, Lzh/k;->c(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p0}, Lzh/k;->b()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    const-wide/16 v2, 0x1

    .line 32
    .line 33
    add-long/2addr v0, v2

    .line 34
    iput-wide v0, p0, LKh/g$a;->d:J

    .line 35
    .line 36
    return-void
.end method

.method public final dispose()V
    .locals 0

    .line 1
    iget-object p0, p0, LKh/g$a;->c:LAh/b;

    .line 2
    .line 3
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-object p0, p0, LKh/g$a;->c:LAh/b;

    .line 2
    .line 3
    invoke-interface {p0}, LAh/b;->e()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LKh/g$a;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, LKh/g$a;->e:Z

    .line 11
    .line 12
    iget-object p0, p0, LKh/g$a;->a:Lzh/k;

    .line 13
    .line 14
    invoke-interface {p0, p1}, Lzh/k;->onError(Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
