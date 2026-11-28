.class public abstract LR3/g;
.super LR3/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LR3/g$b;,
        LR3/g$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LR3/a;"
    }
.end annotation


# instance fields
.field public final h:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "TT;",
            "LR3/g$b<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field public i:Landroid/os/Handler;

.field public j:LF3/C;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LR3/a;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LR3/g;->h:Ljava/util/HashMap;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public maybeThrowSourceInfoRefreshError()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LR3/g;->h:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, LR3/g$b;

    .line 22
    .line 23
    iget-object v0, v0, LR3/g$b;->a:LR3/v;

    .line 24
    .line 25
    invoke-interface {v0}, LR3/v;->maybeThrowSourceInfoRefreshError()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return-void
.end method

.method public final p()V
    .locals 2

    .line 1
    iget-object p0, p0, LR3/g;->h:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, LR3/g$b;

    .line 22
    .line 23
    iget-object v1, v0, LR3/g$b;->a:LR3/v;

    .line 24
    .line 25
    iget-object v0, v0, LR3/g$b;->b:LR3/f;

    .line 26
    .line 27
    invoke-interface {v1, v0}, LR3/v;->m(LR3/v$c;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method public final q()V
    .locals 2

    .line 1
    iget-object p0, p0, LR3/g;->h:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, LR3/g$b;

    .line 22
    .line 23
    iget-object v1, v0, LR3/g$b;->a:LR3/v;

    .line 24
    .line 25
    iget-object v0, v0, LR3/g$b;->b:LR3/f;

    .line 26
    .line 27
    invoke-interface {v1, v0}, LR3/v;->a(LR3/v$c;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method public t()V
    .locals 4

    .line 1
    iget-object p0, p0, LR3/g;->h:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, LR3/g$b;

    .line 22
    .line 23
    iget-object v2, v1, LR3/g$b;->a:LR3/v;

    .line 24
    .line 25
    iget-object v3, v1, LR3/g$b;->b:LR3/f;

    .line 26
    .line 27
    invoke-interface {v2, v3}, LR3/v;->d(LR3/v$c;)V

    .line 28
    .line 29
    .line 30
    iget-object v2, v1, LR3/g$b;->c:LR3/g$a;

    .line 31
    .line 32
    iget-object v1, v1, LR3/g$b;->a:LR3/v;

    .line 33
    .line 34
    invoke-interface {v1, v2}, LR3/v;->n(LR3/z;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {v1, v2}, LR3/v;->f(Landroidx/media3/exoplayer/drm/j;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {p0}, Ljava/util/HashMap;->clear()V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public abstract u(Ljava/lang/Object;LR3/v$b;)LR3/v$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "LR3/v$b;",
            ")",
            "LR3/v$b;"
        }
    .end annotation
.end method

.method public v(Ljava/lang/Object;J)J
    .locals 0

    .line 1
    return-wide p2
.end method

.method public w(Ljava/lang/Object;I)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;I)I"
        }
    .end annotation

    .line 1
    return p2
.end method

.method public abstract x(Ljava/lang/Object;LR3/a;Lz3/M;)V
.end method

.method public final y(Ljava/lang/Object;LR3/v;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "LR3/v;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LR3/g;->h:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    xor-int/lit8 v1, v1, 0x1

    .line 8
    .line 9
    invoke-static {v1}, LF3/m;->n(Z)V

    .line 10
    .line 11
    .line 12
    new-instance v1, LR3/f;

    .line 13
    .line 14
    invoke-direct {v1, p0, p1}, LR3/f;-><init>(LR3/g;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, LR3/g$a;

    .line 18
    .line 19
    invoke-direct {v2, p0, p1}, LR3/g$a;-><init>(LR3/g;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, LR3/g$b;

    .line 23
    .line 24
    invoke-direct {v3, p2, v1, v2}, LR3/g$b;-><init>(LR3/v;LR3/f;LR3/g$a;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, LR3/g;->i:Landroid/os/Handler;

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-interface {p2, p1, v2}, LR3/v;->o(Landroid/os/Handler;LR3/z;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, LR3/g;->i:Landroid/os/Handler;

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-interface {p2, p1, v2}, LR3/v;->e(Landroid/os/Handler;Landroidx/media3/exoplayer/drm/j;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, LR3/g;->j:LF3/C;

    .line 47
    .line 48
    iget-object v0, p0, LR3/a;->g:LJ3/R0;

    .line 49
    .line 50
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    invoke-interface {p2, v1, p1, v0}, LR3/v;->c(LR3/v$c;LF3/C;LJ3/R0;)V

    .line 54
    .line 55
    .line 56
    iget-object p0, p0, LR3/a;->b:Ljava/util/HashSet;

    .line 57
    .line 58
    invoke-virtual {p0}, Ljava/util/HashSet;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    if-eqz p0, :cond_0

    .line 63
    .line 64
    invoke-interface {p2, v1}, LR3/v;->m(LR3/v$c;)V

    .line 65
    .line 66
    .line 67
    :cond_0
    return-void
.end method
