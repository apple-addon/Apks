.class public abstract Lv7/o;
.super Lr7/P;
.source "SourceFile"

# interfaces
.implements Lr7/I;
.implements Lv7/n;
.implements Lv7/g$i;


# instance fields
.field public h:Ls7/a;

.field public i:Lv7/m;

.field public j:Lr7/A;

.field public k:Lv7/B;

.field public l:Z

.field public m:I

.field public n:Ljava/lang/String;

.field public o:Ljava/lang/String;

.field public p:Z

.field public q:Lr7/L;


# direct methods
.method public constructor <init>(Lv7/m;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lr7/P;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lv7/o$b;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lv7/o$b;-><init>(Lv7/o;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lv7/o;->h:Ls7/a;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lv7/o;->l:Z

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Lv7/o;->p:Z

    .line 16
    .line 17
    iput-object p1, p0, Lv7/o;->i:Lv7/m;

    .line 18
    .line 19
    return-void
.end method

.method public static synthetic O(Lv7/o;)Lr7/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lv7/o;->j:Lr7/A;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public G(Lr7/L;)Lv7/g$i;
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/o;->q:Lr7/L;

    .line 2
    .line 3
    return-object p0
.end method

.method public H()Lr7/L;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/o;->q:Lr7/L;

    .line 2
    .line 3
    return-object v0
.end method

.method public N(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lr7/J;->N(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lv7/o;->T()V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lv7/o;->j:Lr7/A;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-interface {p1, v0}, Lr7/L;->setWriteableCallback(Ls7/j;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lv7/o;->j:Lr7/A;

    .line 14
    .line 15
    invoke-interface {p1, v0}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lv7/o;->j:Lr7/A;

    .line 19
    .line 20
    invoke-interface {p1, v0}, Lr7/I;->L(Ls7/a;)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    iput-boolean p1, p0, Lv7/o;->l:Z

    .line 25
    .line 26
    return-void
.end method

.method public final P()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lv7/o;->p:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lv7/o;->p:Z

    .line 8
    .line 9
    return-void
.end method

.method public Q()V
    .locals 0

    .line 1
    return-void
.end method

.method public R()V
    .locals 4

    .line 1
    iget-object v0, p0, Lv7/o;->i:Lv7/m;

    .line 2
    .line 3
    invoke-virtual {v0}, Lv7/m;->f()Lw7/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lv7/o;->i:Lv7/m;

    .line 10
    .line 11
    iget-object v2, p0, Lv7/o;->q:Lr7/L;

    .line 12
    .line 13
    new-instance v3, Lv7/o$a;

    .line 14
    .line 15
    invoke-direct {v3, p0}, Lv7/o$a;-><init>(Lv7/o;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1, v2, v3}, Lw7/a;->f(Lv7/m;Lr7/L;Ls7/a;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p0, v0}, Lv7/o;->S(Ljava/lang/Exception;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method

.method public S(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final T()V
    .locals 2

    .line 1
    iget-object v0, p0, Lv7/o;->j:Lr7/A;

    .line 2
    .line 3
    new-instance v1, Lv7/o$c;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lv7/o$c;-><init>(Lv7/o;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lr7/I;->m(Ls7/d;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public close()V
    .locals 0

    .line 1
    invoke-super {p0}, Lr7/P;->close()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lv7/o;->T()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public code()I
    .locals 1

    .line 1
    iget v0, p0, Lv7/o;->m:I

    return v0
.end method

.method public code(I)Lv7/g$i;
    .locals 0

    .line 2
    iput p1, p0, Lv7/o;->m:I

    return-object p0
.end method

.method public e(Ljava/lang/String;)Lv7/g$i;
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/o;->n:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRequest()Lv7/m;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/o;->i:Lv7/m;

    .line 2
    .line 3
    return-object v0
.end method

.method public getServer()Lr7/y;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/o;->j:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/A;->getServer()Lr7/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public headers()Lv7/B;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/o;->k:Lv7/B;

    .line 2
    .line 3
    return-object v0
.end method

.method public message()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/o;->o:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public protocol()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/o;->n:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public q()Lr7/I;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lr7/P;->E()Lr7/I;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public r(Lr7/I;)Lv7/g$i;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lr7/P;->j(Lr7/I;)V

    .line 2
    .line 3
    .line 4
    return-object p0
.end method

.method public setSocket(Lr7/A;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lv7/o;->j:Lr7/A;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lv7/o;->h:Ls7/a;

    .line 7
    .line 8
    invoke-interface {p1, v0}, Lr7/I;->L(Ls7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public socket()Lr7/A;
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/o;->j:Lr7/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public t(Ljava/lang/String;)Lv7/g$i;
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/o;->o:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lv7/o;->k:Lv7/B;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object v2, p0, Lv7/o;->n:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    const-string v2, " "

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget v3, p0, Lv7/o;->m:I

    .line 26
    .line 27
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    iget-object v2, p0, Lv7/o;->o:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, v1}, Lv7/B;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    return-object v0
.end method

.method public v()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lv7/o;->headers()Lv7/B;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "Content-Type"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lv7/B;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lv7/G;->s(Ljava/lang/String;)Lv7/G;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const-string v1, "charset"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lv7/G;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-static {v0}, Ljava/nio/charset/Charset;->isSupported(Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_0
    const/4 v0, 0x0

    .line 33
    return-object v0
.end method

.method public z(Lv7/B;)Lv7/g$i;
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/o;->k:Lv7/B;

    .line 2
    .line 3
    return-object p0
.end method
