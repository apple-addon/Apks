.class public final LKh/t$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/k;
.implements LAh/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKh/t;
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
.field public final a:Lzh/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzh/o<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final b:Ljava/lang/Boolean;

.field public c:LAh/b;

.field public d:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public e:Z


# direct methods
.method public constructor <init>(Lzh/o;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKh/t$a;->a:Lzh/o;

    .line 5
    .line 6
    iput-object p2, p0, LKh/t$a;->b:Ljava/lang/Boolean;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LKh/t$a;->c:LAh/b;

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
    iput-object p1, p0, LKh/t$a;->c:LAh/b;

    .line 10
    .line 11
    iget-object p1, p0, LKh/t$a;->a:Lzh/o;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lzh/o;->a(LAh/b;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final b()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LKh/t$a;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LKh/t$a;->e:Z

    .line 8
    .line 9
    iget-object v0, p0, LKh/t$a;->d:Ljava/lang/Object;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-object v1, p0, LKh/t$a;->d:Ljava/lang/Object;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, LKh/t$a;->b:Ljava/lang/Boolean;

    .line 17
    .line 18
    :cond_1
    iget-object p0, p0, LKh/t$a;->a:Lzh/o;

    .line 19
    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    invoke-interface {p0, v0}, Lzh/o;->onSuccess(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_2
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-interface {p0, v0}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LKh/t$a;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, LKh/t$a;->d:Ljava/lang/Object;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, LKh/t$a;->e:Z

    .line 12
    .line 13
    iget-object p1, p0, LKh/t$a;->c:LAh/b;

    .line 14
    .line 15
    invoke-interface {p1}, LAh/b;->dispose()V

    .line 16
    .line 17
    .line 18
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    const-string v0, "Sequence contains more than one element!"

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, LKh/t$a;->a:Lzh/o;

    .line 26
    .line 27
    invoke-interface {p0, p1}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_1
    iput-object p1, p0, LKh/t$a;->d:Ljava/lang/Object;

    .line 32
    .line 33
    return-void
.end method

.method public final dispose()V
    .locals 0

    .line 1
    iget-object p0, p0, LKh/t$a;->c:LAh/b;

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
    iget-object p0, p0, LKh/t$a;->c:LAh/b;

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
    iget-boolean v0, p0, LKh/t$a;->e:Z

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
    iput-boolean v0, p0, LKh/t$a;->e:Z

    .line 11
    .line 12
    iget-object p0, p0, LKh/t$a;->a:Lzh/o;

    .line 13
    .line 14
    invoke-interface {p0, p1}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
