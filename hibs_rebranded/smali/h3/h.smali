.class public Lh3/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh3/d;
.implements Lh3/c;


# instance fields
.field public a:Lh3/c;

.field public b:Lh3/c;

.field public c:Lh3/d;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lh3/h;-><init>(Lh3/d;)V

    return-void
.end method

.method public constructor <init>(Lh3/d;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lh3/h;->c:Lh3/d;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lh3/h;->a:Lh3/c;

    .line 2
    .line 3
    invoke-interface {v0}, Lh3/c;->a()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lh3/h;->b:Lh3/c;

    .line 7
    .line 8
    invoke-interface {v0}, Lh3/c;->a()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public b()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lh3/h;->l()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lh3/h;->d()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    :goto_1
    return v0
.end method

.method public c(Lh3/c;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lh3/h;->j()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lh3/h;->a:Lh3/c;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lh3/h;->b()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    :goto_0
    return p1
.end method

.method public clear()V
    .locals 1

    .line 1
    iget-object v0, p0, Lh3/h;->b:Lh3/c;

    .line 2
    .line 3
    invoke-interface {v0}, Lh3/c;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lh3/h;->a:Lh3/c;

    .line 7
    .line 8
    invoke-interface {v0}, Lh3/c;->clear()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public d()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lh3/h;->a:Lh3/c;

    .line 2
    .line 3
    invoke-interface {v0}, Lh3/c;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lh3/h;->b:Lh3/c;

    .line 10
    .line 11
    invoke-interface {v0}, Lh3/c;->d()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 21
    :goto_1
    return v0
.end method

.method public e(Lh3/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lh3/h;->b:Lh3/c;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, Lh3/h;->c:Lh3/d;

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-interface {p1, p0}, Lh3/d;->e(Lh3/c;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    iget-object p1, p0, Lh3/h;->b:Lh3/c;

    .line 18
    .line 19
    invoke-interface {p1}, Lh3/c;->h()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_2

    .line 24
    .line 25
    iget-object p1, p0, Lh3/h;->b:Lh3/c;

    .line 26
    .line 27
    invoke-interface {p1}, Lh3/c;->clear()V

    .line 28
    .line 29
    .line 30
    :cond_2
    return-void
.end method

.method public f()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lh3/h;->a:Lh3/c;

    .line 2
    .line 3
    invoke-interface {v0}, Lh3/c;->f()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public g(Lh3/c;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lh3/h;->k()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lh3/h;->a:Lh3/c;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lh3/h;->a:Lh3/c;

    .line 16
    .line 17
    invoke-interface {p1}, Lh3/c;->d()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    :cond_0
    const/4 p1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 p1, 0x0

    .line 26
    :goto_0
    return p1
.end method

.method public h()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lh3/h;->a:Lh3/c;

    .line 2
    .line 3
    invoke-interface {v0}, Lh3/c;->h()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lh3/h;->b:Lh3/c;

    .line 10
    .line 11
    invoke-interface {v0}, Lh3/c;->h()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 21
    :goto_1
    return v0
.end method

.method public i()V
    .locals 1

    .line 1
    iget-object v0, p0, Lh3/h;->b:Lh3/c;

    .line 2
    .line 3
    invoke-interface {v0}, Lh3/c;->isRunning()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lh3/h;->b:Lh3/c;

    .line 10
    .line 11
    invoke-interface {v0}, Lh3/c;->i()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lh3/h;->a:Lh3/c;

    .line 15
    .line 16
    invoke-interface {v0}, Lh3/c;->isRunning()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, Lh3/h;->a:Lh3/c;

    .line 23
    .line 24
    invoke-interface {v0}, Lh3/c;->i()V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public isCancelled()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lh3/h;->a:Lh3/c;

    .line 2
    .line 3
    invoke-interface {v0}, Lh3/c;->isCancelled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isPaused()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lh3/h;->a:Lh3/c;

    .line 2
    .line 3
    invoke-interface {v0}, Lh3/c;->isPaused()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isRunning()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lh3/h;->a:Lh3/c;

    .line 2
    .line 3
    invoke-interface {v0}, Lh3/c;->isRunning()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final j()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lh3/h;->c:Lh3/d;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lh3/d;->c(Lh3/c;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    :goto_1
    return v0
.end method

.method public final k()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lh3/h;->c:Lh3/d;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lh3/d;->g(Lh3/c;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    :goto_1
    return v0
.end method

.method public final l()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lh3/h;->c:Lh3/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lh3/d;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public m(Lh3/c;Lh3/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh3/h;->a:Lh3/c;

    .line 2
    .line 3
    iput-object p2, p0, Lh3/h;->b:Lh3/c;

    .line 4
    .line 5
    return-void
.end method

.method public pause()V
    .locals 1

    .line 1
    iget-object v0, p0, Lh3/h;->a:Lh3/c;

    .line 2
    .line 3
    invoke-interface {v0}, Lh3/c;->pause()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lh3/h;->b:Lh3/c;

    .line 7
    .line 8
    invoke-interface {v0}, Lh3/c;->pause()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
