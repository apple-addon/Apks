.class public Lr7/P;
.super Lr7/J;
.source "SourceFile"

# interfaces
.implements Lr7/I;
.implements Ls7/d;
.implements LE7/b;
.implements Lr7/M;


# instance fields
.field public d:Lr7/I;

.field public e:Lr7/M$a;

.field public f:I

.field public g:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lr7/J;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public D()Lr7/M$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/P;->e:Lr7/M$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public E()Lr7/I;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/P;->d:Lr7/I;

    .line 2
    .line 3
    return-object v0
.end method

.method public close()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lr7/P;->g:Z

    .line 3
    .line 4
    iget-object v0, p0, Lr7/P;->d:Lr7/I;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lr7/I;->close()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public getServer()Lr7/y;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/P;->d:Lr7/I;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->getServer()Lr7/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public isChunked()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/P;->d:Lr7/I;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->isChunked()Z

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
    iget-object v0, p0, Lr7/P;->d:Lr7/I;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->isPaused()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public j(Lr7/I;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lr7/P;->d:Lr7/I;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {v0, v1}, Lr7/I;->m(Ls7/d;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    iput-object p1, p0, Lr7/P;->d:Lr7/I;

    .line 10
    .line 11
    invoke-interface {p1, p0}, Lr7/I;->m(Ls7/d;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lr7/P;->d:Lr7/I;

    .line 15
    .line 16
    new-instance v0, Lr7/P$a;

    .line 17
    .line 18
    invoke-direct {v0, p0}, Lr7/P$a;-><init>(Lr7/P;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p1, v0}, Lr7/I;->L(Ls7/a;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public k()I
    .locals 1

    .line 1
    iget v0, p0, Lr7/P;->f:I

    .line 2
    .line 3
    return v0
.end method

.method public pause()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/P;->d:Lr7/I;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->pause()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public resume()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/P;->d:Lr7/I;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->resume()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public u(Lr7/M$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/P;->e:Lr7/M$a;

    .line 2
    .line 3
    return-void
.end method

.method public v()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/P;->d:Lr7/I;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-interface {v0}, Lr7/I;->v()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public w(Lr7/I;Lr7/G;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lr7/P;->g:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p2}, Lr7/G;->O()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    if-eqz p2, :cond_1

    .line 10
    .line 11
    iget p1, p0, Lr7/P;->f:I

    .line 12
    .line 13
    invoke-virtual {p2}, Lr7/G;->P()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    add-int/2addr p1, v0

    .line 18
    iput p1, p0, Lr7/P;->f:I

    .line 19
    .line 20
    :cond_1
    invoke-static {p0, p2}, Lr7/b0;->a(Lr7/I;Lr7/G;)V

    .line 21
    .line 22
    .line 23
    if-eqz p2, :cond_2

    .line 24
    .line 25
    iget p1, p0, Lr7/P;->f:I

    .line 26
    .line 27
    invoke-virtual {p2}, Lr7/G;->P()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    sub-int/2addr p1, v0

    .line 32
    iput p1, p0, Lr7/P;->f:I

    .line 33
    .line 34
    :cond_2
    iget-object p1, p0, Lr7/P;->e:Lr7/M$a;

    .line 35
    .line 36
    if-eqz p1, :cond_3

    .line 37
    .line 38
    if-eqz p2, :cond_3

    .line 39
    .line 40
    iget p2, p0, Lr7/P;->f:I

    .line 41
    .line 42
    invoke-interface {p1, p2}, Lr7/M$a;->a(I)V

    .line 43
    .line 44
    .line 45
    :cond_3
    return-void
.end method
