.class public LG3/v;
.super Lcom/fasterxml/jackson/core/s;
.source "SourceFile"

# interfaces
.implements Lcom/fasterxml/jackson/core/C;
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x2L


# instance fields
.field public final a:LG3/f;

.field public final b:LJ3/m;

.field public final c:Lcom/fasterxml/jackson/core/f;

.field public final d:Z

.field public final e:Ly3/d;

.field public final f:LG3/j;

.field public final g:LG3/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final h:Ljava/lang/Object;

.field public final i:Lcom/fasterxml/jackson/core/d;

.field public final j:LG3/i;

.field public final k:LJ3/l;

.field public final l:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "LG3/j;",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field public transient m:LG3/j;


# direct methods
.method public constructor <init>(LG3/u;LG3/f;)V
    .locals 7

    .line 1
    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    .line 2
    invoke-direct/range {v0 .. v6}, LG3/v;-><init>(LG3/u;LG3/f;LG3/j;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;)V

    return-void
.end method

.method public constructor <init>(LG3/u;LG3/f;LG3/j;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Lcom/fasterxml/jackson/core/s;-><init>()V

    .line 4
    iput-object p2, p0, LG3/v;->a:LG3/f;

    .line 5
    iget-object v0, p1, LG3/u;->k:LJ3/m;

    iput-object v0, p0, LG3/v;->b:LJ3/m;

    .line 6
    iget-object v0, p1, LG3/u;->m:Ljava/util/concurrent/ConcurrentHashMap;

    iput-object v0, p0, LG3/v;->l:Ljava/util/concurrent/ConcurrentHashMap;

    .line 7
    iget-object p1, p1, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    iput-object p1, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 8
    iput-object p3, p0, LG3/v;->f:LG3/j;

    .line 9
    iput-object p4, p0, LG3/v;->h:Ljava/lang/Object;

    .line 10
    iput-object p5, p0, LG3/v;->i:Lcom/fasterxml/jackson/core/d;

    .line 11
    iput-object p6, p0, LG3/v;->j:LG3/i;

    .line 12
    invoke-virtual {p2}, LG3/f;->X()Z

    move-result p1

    iput-boolean p1, p0, LG3/v;->d:Z

    .line 13
    invoke-virtual {p0, p3}, LG3/v;->P(LG3/j;)LG3/k;

    move-result-object p1

    iput-object p1, p0, LG3/v;->g:LG3/k;

    const/4 p1, 0x0

    .line 14
    iput-object p1, p0, LG3/v;->k:LJ3/l;

    .line 15
    iput-object p1, p0, LG3/v;->e:Ly3/d;

    return-void
.end method

.method public constructor <init>(LG3/v;LG3/f;)V
    .locals 1

    .line 29
    invoke-direct {p0}, Lcom/fasterxml/jackson/core/s;-><init>()V

    .line 30
    iput-object p2, p0, LG3/v;->a:LG3/f;

    .line 31
    iget-object v0, p1, LG3/v;->b:LJ3/m;

    iput-object v0, p0, LG3/v;->b:LJ3/m;

    .line 32
    iget-object v0, p1, LG3/v;->l:Ljava/util/concurrent/ConcurrentHashMap;

    iput-object v0, p0, LG3/v;->l:Ljava/util/concurrent/ConcurrentHashMap;

    .line 33
    iget-object v0, p1, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    iput-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 34
    iget-object v0, p1, LG3/v;->f:LG3/j;

    iput-object v0, p0, LG3/v;->f:LG3/j;

    .line 35
    iget-object v0, p1, LG3/v;->g:LG3/k;

    iput-object v0, p0, LG3/v;->g:LG3/k;

    .line 36
    iget-object v0, p1, LG3/v;->h:Ljava/lang/Object;

    iput-object v0, p0, LG3/v;->h:Ljava/lang/Object;

    .line 37
    iget-object v0, p1, LG3/v;->i:Lcom/fasterxml/jackson/core/d;

    iput-object v0, p0, LG3/v;->i:Lcom/fasterxml/jackson/core/d;

    .line 38
    iget-object v0, p1, LG3/v;->j:LG3/i;

    iput-object v0, p0, LG3/v;->j:LG3/i;

    .line 39
    invoke-virtual {p2}, LG3/f;->X()Z

    move-result p2

    iput-boolean p2, p0, LG3/v;->d:Z

    .line 40
    iget-object p2, p1, LG3/v;->k:LJ3/l;

    iput-object p2, p0, LG3/v;->k:LJ3/l;

    .line 41
    iget-object p1, p1, LG3/v;->e:Ly3/d;

    iput-object p1, p0, LG3/v;->e:Ly3/d;

    return-void
.end method

.method public constructor <init>(LG3/v;LG3/f;LG3/j;LG3/k;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;LJ3/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/v;",
            "LG3/f;",
            "LG3/j;",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            "Lcom/fasterxml/jackson/core/d;",
            "LG3/i;",
            "LJ3/l;",
            ")V"
        }
    .end annotation

    .line 16
    invoke-direct {p0}, Lcom/fasterxml/jackson/core/s;-><init>()V

    .line 17
    iput-object p2, p0, LG3/v;->a:LG3/f;

    .line 18
    iget-object v0, p1, LG3/v;->b:LJ3/m;

    iput-object v0, p0, LG3/v;->b:LJ3/m;

    .line 19
    iget-object v0, p1, LG3/v;->l:Ljava/util/concurrent/ConcurrentHashMap;

    iput-object v0, p0, LG3/v;->l:Ljava/util/concurrent/ConcurrentHashMap;

    .line 20
    iget-object v0, p1, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    iput-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 21
    iput-object p3, p0, LG3/v;->f:LG3/j;

    .line 22
    iput-object p4, p0, LG3/v;->g:LG3/k;

    .line 23
    iput-object p5, p0, LG3/v;->h:Ljava/lang/Object;

    .line 24
    iput-object p6, p0, LG3/v;->i:Lcom/fasterxml/jackson/core/d;

    .line 25
    iput-object p7, p0, LG3/v;->j:LG3/i;

    .line 26
    invoke-virtual {p2}, LG3/f;->X()Z

    move-result p2

    iput-boolean p2, p0, LG3/v;->d:Z

    .line 27
    iput-object p8, p0, LG3/v;->k:LJ3/l;

    .line 28
    iget-object p1, p1, LG3/v;->e:Ly3/d;

    iput-object p1, p0, LG3/v;->e:Ly3/d;

    return-void
.end method

.method public constructor <init>(LG3/v;Lcom/fasterxml/jackson/core/f;)V
    .locals 3

    .line 42
    invoke-direct {p0}, Lcom/fasterxml/jackson/core/s;-><init>()V

    .line 43
    iget-object v0, p1, LG3/v;->a:LG3/f;

    sget-object v1, LG3/q;->t:LG3/q;

    .line 44
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/f;->F()Z

    move-result v2

    invoke-virtual {v0, v1, v2}, LI3/j;->i0(LG3/q;Z)LI3/j;

    move-result-object v0

    check-cast v0, LG3/f;

    iput-object v0, p0, LG3/v;->a:LG3/f;

    .line 45
    iget-object v0, p1, LG3/v;->b:LJ3/m;

    iput-object v0, p0, LG3/v;->b:LJ3/m;

    .line 46
    iget-object v0, p1, LG3/v;->l:Ljava/util/concurrent/ConcurrentHashMap;

    iput-object v0, p0, LG3/v;->l:Ljava/util/concurrent/ConcurrentHashMap;

    .line 47
    iput-object p2, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 48
    iget-object p2, p1, LG3/v;->f:LG3/j;

    iput-object p2, p0, LG3/v;->f:LG3/j;

    .line 49
    iget-object p2, p1, LG3/v;->g:LG3/k;

    iput-object p2, p0, LG3/v;->g:LG3/k;

    .line 50
    iget-object p2, p1, LG3/v;->h:Ljava/lang/Object;

    iput-object p2, p0, LG3/v;->h:Ljava/lang/Object;

    .line 51
    iget-object p2, p1, LG3/v;->i:Lcom/fasterxml/jackson/core/d;

    iput-object p2, p0, LG3/v;->i:Lcom/fasterxml/jackson/core/d;

    .line 52
    iget-object p2, p1, LG3/v;->j:LG3/i;

    iput-object p2, p0, LG3/v;->j:LG3/i;

    .line 53
    iget-boolean p2, p1, LG3/v;->d:Z

    iput-boolean p2, p0, LG3/v;->d:Z

    .line 54
    iget-object p2, p1, LG3/v;->k:LJ3/l;

    iput-object p2, p0, LG3/v;->k:LJ3/l;

    .line 55
    iget-object p1, p1, LG3/v;->e:Ly3/d;

    iput-object p1, p0, LG3/v;->e:Ly3/d;

    return-void
.end method

.method public constructor <init>(LG3/v;Ly3/d;)V
    .locals 1

    .line 56
    invoke-direct {p0}, Lcom/fasterxml/jackson/core/s;-><init>()V

    .line 57
    iget-object v0, p1, LG3/v;->a:LG3/f;

    iput-object v0, p0, LG3/v;->a:LG3/f;

    .line 58
    iget-object v0, p1, LG3/v;->b:LJ3/m;

    iput-object v0, p0, LG3/v;->b:LJ3/m;

    .line 59
    iget-object v0, p1, LG3/v;->l:Ljava/util/concurrent/ConcurrentHashMap;

    iput-object v0, p0, LG3/v;->l:Ljava/util/concurrent/ConcurrentHashMap;

    .line 60
    iget-object v0, p1, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    iput-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 61
    iget-object v0, p1, LG3/v;->f:LG3/j;

    iput-object v0, p0, LG3/v;->f:LG3/j;

    .line 62
    iget-object v0, p1, LG3/v;->g:LG3/k;

    iput-object v0, p0, LG3/v;->g:LG3/k;

    .line 63
    iget-object v0, p1, LG3/v;->h:Ljava/lang/Object;

    iput-object v0, p0, LG3/v;->h:Ljava/lang/Object;

    .line 64
    iget-object v0, p1, LG3/v;->i:Lcom/fasterxml/jackson/core/d;

    iput-object v0, p0, LG3/v;->i:Lcom/fasterxml/jackson/core/d;

    .line 65
    iget-object v0, p1, LG3/v;->j:LG3/i;

    iput-object v0, p0, LG3/v;->j:LG3/i;

    .line 66
    iget-boolean v0, p1, LG3/v;->d:Z

    iput-boolean v0, p0, LG3/v;->d:Z

    .line 67
    iget-object p1, p1, LG3/v;->k:LJ3/l;

    iput-object p1, p0, LG3/v;->k:LJ3/l;

    .line 68
    iput-object p2, p0, LG3/v;->e:Ly3/d;

    return-void
.end method


# virtual methods
.method public A([BII)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LJ3/l;->d([BII)LJ3/l$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, LJ3/l$b;->f()Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    iget-object p2, p0, LG3/v;->k:LJ3/l;

    .line 14
    .line 15
    invoke-virtual {p0, p2, p1}, LG3/v;->R(LJ3/l;LJ3/l$b;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p1}, LJ3/l$b;->a()Lcom/fasterxml/jackson/core/l;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p1}, LJ3/l$b;->e()LG3/v;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1, p2}, LG3/v;->t(Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public A0(Ljava/io/DataInput;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/DataInput;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LG3/v;->Q(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->m(Ljava/io/DataInput;)Lcom/fasterxml/jackson/core/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p0, p1, v0}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, LG3/v;->t(Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public A1(Lcom/fasterxml/jackson/core/l$a;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->r1(Lcom/fasterxml/jackson/core/l$a;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public B(Ljava/io/InputStream;)LG3/m;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LJ3/l;->b(Ljava/io/InputStream;)LJ3/l$b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, LJ3/l$b;->f()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 14
    .line 15
    invoke-virtual {p0, v0, p1}, LG3/v;->R(LJ3/l;LJ3/l$b;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p1}, LJ3/l$b;->a()Lcom/fasterxml/jackson/core/l;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sget-object v1, Lcom/fasterxml/jackson/core/l$a;->c:Lcom/fasterxml/jackson/core/l$a;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lcom/fasterxml/jackson/core/l;->d0(Lcom/fasterxml/jackson/core/l$a;)Lcom/fasterxml/jackson/core/l;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, LJ3/l$b;->e()LG3/v;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1, v0}, LG3/v;->u(Lcom/fasterxml/jackson/core/l;)LG3/m;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public B1(Ljava/lang/Object;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->G0(Ljava/lang/Object;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LG3/f;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public C(LJ3/l$b;Z)LG3/r;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LJ3/l$b;",
            "Z)",
            "LG3/r<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LJ3/l$b;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, LG3/v;->R(LJ3/l;LJ3/l$b;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-virtual {p1}, LJ3/l$b;->a()Lcom/fasterxml/jackson/core/l;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz p2, :cond_1

    .line 17
    .line 18
    sget-object p2, Lcom/fasterxml/jackson/core/l$a;->c:Lcom/fasterxml/jackson/core/l$a;

    .line 19
    .line 20
    invoke-virtual {v0, p2}, Lcom/fasterxml/jackson/core/l;->d0(Lcom/fasterxml/jackson/core/l$a;)Lcom/fasterxml/jackson/core/l;

    .line 21
    .line 22
    .line 23
    :cond_1
    invoke-virtual {p1}, LJ3/l$b;->e()LG3/v;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1, v0}, LG3/v;->v(Lcom/fasterxml/jackson/core/l;)LG3/r;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public C0(Ljava/io/File;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/File;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LG3/v;->H(Ljava/io/File;)Ljava/io/InputStream;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {v0, p1}, LJ3/l;->b(Ljava/io/InputStream;)LJ3/l$b;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-virtual {p0, p1, v0}, LG3/v;->z(LJ3/l$b;Z)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->n(Ljava/io/File;)Lcom/fasterxml/jackson/core/l;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-virtual {p0, p1, v0}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, LG3/v;->t(Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    return-object p1
.end method

.method public varargs C1([LG3/h;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->s1([LG3/h;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public D(LG3/g;)LG3/k;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/g;",
            ")",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/v;->g:LG3/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, LG3/v;->f:LG3/j;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const-string v2, "No value type configured for ObjectReader"

    .line 12
    .line 13
    invoke-virtual {p1, v1, v2}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    :cond_1
    iget-object v1, p0, LG3/v;->l:Ljava/util/concurrent/ConcurrentHashMap;

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, LG3/k;

    .line 23
    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    return-object v1

    .line 27
    :cond_2
    invoke-virtual {p1, v0}, LG3/g;->R(LG3/j;)LG3/k;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    if-nez v1, :cond_3

    .line 32
    .line 33
    new-instance v2, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v3, "Cannot find a deserializer for type "

    .line 39
    .line 40
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {p1, v0, v2}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    :cond_3
    iget-object p1, p0, LG3/v;->l:Ljava/util/concurrent/ConcurrentHashMap;

    .line 54
    .line 55
    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    return-object v1
.end method

.method public D0(Ljava/io/InputStream;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/InputStream;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LJ3/l;->b(Ljava/io/InputStream;)LJ3/l$b;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1, v1}, LG3/v;->z(LJ3/l$b;Z)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->o(Ljava/io/InputStream;)Lcom/fasterxml/jackson/core/l;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1, v1}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p0, p1}, LG3/v;->t(Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method

.method public varargs D1([Lcom/fasterxml/jackson/core/c;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->t1([Lcom/fasterxml/jackson/core/c;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public E(LG3/g;)LG3/k;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/g;",
            ")",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LG3/v;->K()LG3/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LG3/v;->l:Ljava/util/concurrent/ConcurrentHashMap;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, LG3/k;

    .line 12
    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1, v0}, LG3/g;->R(LG3/j;)LG3/k;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    new-instance v2, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v3, "Cannot find a deserializer for type "

    .line 27
    .line 28
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {p1, v0, v2}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    :cond_0
    iget-object p1, p0, LG3/v;->l:Ljava/util/concurrent/ConcurrentHashMap;

    .line 42
    .line 43
    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    :cond_1
    return-object v1
.end method

.method public E0(Ljava/io/Reader;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/Reader;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LG3/v;->Q(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->p(Ljava/io/Reader;)Lcom/fasterxml/jackson/core/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p0, p1, v0}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, LG3/v;->t(Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public varargs E1([Lcom/fasterxml/jackson/core/l$a;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->u1([Lcom/fasterxml/jackson/core/l$a;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public F(LG3/g;Lcom/fasterxml/jackson/core/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LG3/v;->i:Lcom/fasterxml/jackson/core/d;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p2, p1}, Lcom/fasterxml/jackson/core/l;->c4(Lcom/fasterxml/jackson/core/d;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object p1, p0, LG3/v;->a:LG3/f;

    .line 9
    .line 10
    invoke-virtual {p1, p2}, LG3/f;->S0(Lcom/fasterxml/jackson/core/l;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public F0(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/n;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LG3/v;->Q(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    :try_start_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->q(Ljava/lang/String;)Lcom/fasterxml/jackson/core/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p0, p1, v0}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, LG3/v;->t(Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1
    :try_end_0
    .catch Lcom/fasterxml/jackson/core/n; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    return-object p1

    .line 29
    :catch_0
    move-exception p1

    .line 30
    goto :goto_0

    .line 31
    :catch_1
    move-exception p1

    .line 32
    goto :goto_1

    .line 33
    :goto_0
    invoke-static {p1}, LG3/l;->p(Ljava/io/IOException;)LG3/l;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    throw p1

    .line 38
    :goto_1
    throw p1
.end method

.method public F1()LG3/v;
    .locals 2

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    sget-object v1, LG3/y;->g:LG3/y;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LG3/f;->m1(LG3/y;)LG3/f;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, LG3/v;->V(LG3/f;)LG3/v;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public G(LG3/g;Lcom/fasterxml/jackson/core/l;)Lcom/fasterxml/jackson/core/p;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/v;->i:Lcom/fasterxml/jackson/core/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p2, v0}, Lcom/fasterxml/jackson/core/l;->c4(Lcom/fasterxml/jackson/core/d;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 9
    .line 10
    invoke-virtual {v0, p2}, LG3/f;->S0(Lcom/fasterxml/jackson/core/l;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    iget-object p2, p0, LG3/v;->f:LG3/j;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    new-array v1, v1, [Ljava/lang/Object;

    .line 29
    .line 30
    const-string v2, "No content to map due to end-of-input"

    .line 31
    .line 32
    invoke-virtual {p1, p2, v2, v1}, LG3/g;->S0(LG3/j;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    :cond_1
    return-object v0
.end method

.method public G0(Ljava/net/URL;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/net/URL;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LG3/v;->I(Ljava/net/URL;)Ljava/io/InputStream;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {v0, p1}, LJ3/l;->b(Ljava/io/InputStream;)LJ3/l$b;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-virtual {p0, p1, v0}, LG3/v;->z(LJ3/l$b;Z)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->r(Ljava/net/URL;)Lcom/fasterxml/jackson/core/l;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-virtual {p0, p1, v0}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, LG3/v;->t(Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    return-object p1
.end method

.method public H(Ljava/io/File;)Ljava/io/InputStream;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/FileInputStream;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public H0([B)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([B)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    array-length v0, p1

    .line 12
    invoke-virtual {p0, p1, v1, v0}, LG3/v;->A([BII)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->s([B)Lcom/fasterxml/jackson/core/l;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p0, p1, v1}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p0, p1}, LG3/v;->t(Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public I(Ljava/net/URL;)Ljava/io/InputStream;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/net/URL;->openStream()Ljava/io/InputStream;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public I0([BII)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([BII)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1, p2, p3}, LG3/v;->A([BII)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 16
    .line 17
    invoke-virtual {v0, p1, p2, p3}, Lcom/fasterxml/jackson/core/f;->t([BII)Lcom/fasterxml/jackson/core/l;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const/4 p2, 0x0

    .line 22
    invoke-virtual {p0, p1, p2}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1}, LG3/v;->t(Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public J0(Lcom/fasterxml/jackson/core/l;)LG3/r;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            ")",
            "LG3/r<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LG3/v;->Z(Lcom/fasterxml/jackson/core/l;)LJ3/m;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0, v0}, LG3/v;->D(LG3/g;)LG3/k;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {p0, p1, v0, v1, v2}, LG3/v;->O(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/k;Z)LG3/r;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final K()LG3/j;
    .locals 2

    .line 1
    iget-object v0, p0, LG3/v;->m:LG3/j;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LG3/v;->i0()LZ3/n;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-class v1, LG3/m;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LG3/v;->m:LG3/j;

    .line 16
    .line 17
    :cond_0
    return-object v0
.end method

.method public K0(Ljava/io/DataInput;)LG3/r;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/DataInput;",
            ")",
            "LG3/r<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LG3/v;->Q(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->m(Ljava/io/DataInput;)Lcom/fasterxml/jackson/core/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-virtual {p0, p1, v0}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, LG3/v;->v(Lcom/fasterxml/jackson/core/l;)LG3/r;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public L(LG3/v;LG3/f;)LG3/v;
    .locals 1

    .line 1
    new-instance v0, LG3/v;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LG3/v;-><init>(LG3/v;LG3/f;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public L0(Ljava/io/File;)LG3/r;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/File;",
            ")",
            "LG3/r<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LG3/v;->H(Ljava/io/File;)Ljava/io/InputStream;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {v0, p1}, LJ3/l;->b(Ljava/io/InputStream;)LJ3/l$b;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-virtual {p0, p1, v0}, LG3/v;->C(LJ3/l$b;Z)LG3/r;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->n(Ljava/io/File;)Lcom/fasterxml/jackson/core/l;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const/4 v0, 0x1

    .line 31
    invoke-virtual {p0, p1, v0}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0, p1}, LG3/v;->v(Lcom/fasterxml/jackson/core/l;)LG3/r;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    return-object p1
.end method

.method public M(LG3/v;LG3/f;LG3/j;LG3/k;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;LJ3/l;)LG3/v;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/v;",
            "LG3/f;",
            "LG3/j;",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            "Lcom/fasterxml/jackson/core/d;",
            "LG3/i;",
            "LJ3/l;",
            ")",
            "LG3/v;"
        }
    .end annotation

    .line 1
    new-instance v9, LG3/v;

    .line 2
    .line 3
    move-object v0, v9

    .line 4
    move-object v1, p1

    .line 5
    move-object v2, p2

    .line 6
    move-object v3, p3

    .line 7
    move-object v4, p4

    .line 8
    move-object v5, p5

    .line 9
    move-object/from16 v6, p6

    .line 10
    .line 11
    move-object/from16 v7, p7

    .line 12
    .line 13
    move-object/from16 v8, p8

    .line 14
    .line 15
    invoke-direct/range {v0 .. v8}, LG3/v;-><init>(LG3/v;LG3/f;LG3/j;LG3/k;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;LJ3/l;)V

    .line 16
    .line 17
    .line 18
    return-object v9
.end method

.method public M0(Ljava/io/InputStream;)LG3/r;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/InputStream;",
            ")",
            "LG3/r<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, LJ3/l;->b(Ljava/io/InputStream;)LJ3/l$b;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p0, p1, v0}, LG3/v;->C(LJ3/l$b;Z)LG3/r;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->o(Ljava/io/InputStream;)Lcom/fasterxml/jackson/core/l;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const/4 v0, 0x1

    .line 27
    invoke-virtual {p0, p1, v0}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p0, p1}, LG3/v;->v(Lcom/fasterxml/jackson/core/l;)LG3/r;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public N(LG3/v;Lcom/fasterxml/jackson/core/f;)LG3/v;
    .locals 1

    .line 1
    new-instance v0, LG3/v;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LG3/v;-><init>(LG3/v;Lcom/fasterxml/jackson/core/f;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public N0(Ljava/io/Reader;)LG3/r;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/Reader;",
            ")",
            "LG3/r<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LG3/v;->Q(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->p(Ljava/io/Reader;)Lcom/fasterxml/jackson/core/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-virtual {p0, p1, v0}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, LG3/v;->Z(Lcom/fasterxml/jackson/core/l;)LJ3/m;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {p0, v1, p1}, LG3/v;->F(LG3/g;Lcom/fasterxml/jackson/core/l;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v1}, LG3/v;->D(LG3/g;)LG3/k;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {p0, p1, v1, v2, v0}, LG3/v;->O(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/k;Z)LG3/r;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1
.end method

.method public O(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/k;Z)LG3/r;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "LG3/g;",
            "LG3/k<",
            "*>;Z)",
            "LG3/r<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v7, LG3/r;

    .line 2
    .line 3
    iget-object v1, p0, LG3/v;->f:LG3/j;

    .line 4
    .line 5
    iget-object v6, p0, LG3/v;->h:Ljava/lang/Object;

    .line 6
    .line 7
    move-object v0, v7

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move v5, p4

    .line 12
    invoke-direct/range {v0 .. v6}, LG3/r;-><init>(LG3/j;Lcom/fasterxml/jackson/core/l;LG3/g;LG3/k;ZLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-object v7
.end method

.method public O0(Ljava/lang/String;)LG3/r;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            ")",
            "LG3/r<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "json"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LG3/v;->Q(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->q(Ljava/lang/String;)Lcom/fasterxml/jackson/core/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-virtual {p0, p1, v0}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, LG3/v;->Z(Lcom/fasterxml/jackson/core/l;)LJ3/m;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {p0, v1, p1}, LG3/v;->F(LG3/g;Lcom/fasterxml/jackson/core/l;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v1}, LG3/v;->D(LG3/g;)LG3/k;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {p0, p1, v1, v2, v0}, LG3/v;->O(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/k;Z)LG3/r;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    return-object p1
.end method

.method public P(LG3/j;)LG3/k;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/j;",
            ")",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    iget-object v1, p0, LG3/v;->a:LG3/f;

    .line 5
    .line 6
    sget-object v2, LG3/h;->H:LG3/h;

    .line 7
    .line 8
    invoke-virtual {v1, v2}, LG3/f;->W0(LG3/h;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v1, p0, LG3/v;->l:Ljava/util/concurrent/ConcurrentHashMap;

    .line 16
    .line 17
    invoke-virtual {v1, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, LG3/k;

    .line 22
    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    :try_start_0
    invoke-virtual {p0, v0}, LG3/v;->Z(Lcom/fasterxml/jackson/core/l;)LJ3/m;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0, p1}, LG3/g;->R(LG3/j;)LG3/k;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, LG3/v;->l:Ljava/util/concurrent/ConcurrentHashMap;

    .line 36
    .line 37
    invoke-virtual {v0, p1, v1}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Lcom/fasterxml/jackson/core/n; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    .line 40
    :catch_0
    :cond_1
    return-object v1

    .line 41
    :cond_2
    :goto_0
    return-object v0
.end method

.method public P0(Ljava/net/URL;)LG3/r;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/net/URL;",
            ")",
            "LG3/r<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1}, LG3/v;->I(Ljava/net/URL;)Ljava/io/InputStream;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, LJ3/l;->b(Ljava/io/InputStream;)LJ3/l$b;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0, p1, v1}, LG3/v;->C(LJ3/l$b;Z)LG3/r;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->r(Ljava/net/URL;)Lcom/fasterxml/jackson/core/l;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p0, p1, v1}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p0, p1}, LG3/v;->v(Lcom/fasterxml/jackson/core/l;)LG3/r;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public Q(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/k;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/fasterxml/jackson/core/k;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Cannot use source of type "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string p1, " with format auto-detection: must be byte- not char-based"

    .line 25
    .line 26
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-direct {v0, v1, p1}, Lcom/fasterxml/jackson/core/k;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v0
.end method

.method public final Q0([B)LG3/r;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([B)",
            "LG3/r<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    array-length v0, p1

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, p1, v1, v0}, LG3/v;->R0([BII)LG3/r;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public R(LJ3/l;LJ3/l$b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    new-instance p2, Lcom/fasterxml/jackson/core/k;

    .line 2
    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "Cannot detect format from input, does not look like any of detectable formats "

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, LJ3/l;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-direct {p2, v0, p1}, Lcom/fasterxml/jackson/core/k;-><init>(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p2
.end method

.method public R0([BII)LG3/r;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([BII)",
            "LG3/r<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1, p2, p3}, LJ3/l;->d([BII)LJ3/l$b;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 p2, 0x0

    .line 15
    invoke-virtual {p0, p1, p2}, LG3/v;->C(LJ3/l$b;Z)LG3/r;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1

    .line 20
    :cond_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2, p3}, Lcom/fasterxml/jackson/core/f;->t([BII)Lcom/fasterxml/jackson/core/l;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const/4 p2, 0x1

    .line 27
    invoke-virtual {p0, p1, p2}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p0, p1}, LG3/v;->v(Lcom/fasterxml/jackson/core/l;)LG3/r;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public S(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/j;LG3/k;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/core/l;",
            "LG3/g;",
            "LG3/j;",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x2

    .line 4
    iget-object v3, p0, LG3/v;->a:LG3/f;

    .line 5
    .line 6
    invoke-virtual {v3, p3}, LI3/j;->i(LG3/j;)LG3/y;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    invoke-virtual {v3}, LG3/y;->d()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    sget-object v5, Lcom/fasterxml/jackson/core/p;->k:Lcom/fasterxml/jackson/core/p;

    .line 19
    .line 20
    if-eq v4, v5, :cond_0

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    new-array v6, v2, [Ljava/lang/Object;

    .line 27
    .line 28
    aput-object v3, v6, v1

    .line 29
    .line 30
    aput-object v4, v6, v0

    .line 31
    .line 32
    const-string v4, "Current token not START_OBJECT (needed to unwrap root name \'%s\'), but %s"

    .line 33
    .line 34
    invoke-virtual {p2, p3, v5, v4, v6}, LG3/g;->d1(LG3/j;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    sget-object v5, Lcom/fasterxml/jackson/core/p;->o:Lcom/fasterxml/jackson/core/p;

    .line 42
    .line 43
    if-eq v4, v5, :cond_1

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    new-array v6, v2, [Ljava/lang/Object;

    .line 50
    .line 51
    aput-object v3, v6, v1

    .line 52
    .line 53
    aput-object v4, v6, v0

    .line 54
    .line 55
    const-string v4, "Current token not FIELD_NAME (to contain expected root name \'%s\'), but %s"

    .line 56
    .line 57
    invoke-virtual {p2, p3, v5, v4, v6}, LG3/g;->d1(LG3/j;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->S0()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    if-nez v5, :cond_2

    .line 69
    .line 70
    const-string v5, "Root name \'%s\' does not match expected (\'%s\') for type %s"

    .line 71
    .line 72
    const/4 v6, 0x3

    .line 73
    new-array v6, v6, [Ljava/lang/Object;

    .line 74
    .line 75
    aput-object v4, v6, v1

    .line 76
    .line 77
    aput-object v3, v6, v0

    .line 78
    .line 79
    aput-object p3, v6, v2

    .line 80
    .line 81
    invoke-virtual {p2, p3, v4, v5, v6}, LG3/g;->X0(LG3/j;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    :cond_2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 85
    .line 86
    .line 87
    iget-object v4, p0, LG3/v;->h:Ljava/lang/Object;

    .line 88
    .line 89
    if-nez v4, :cond_3

    .line 90
    .line 91
    invoke-virtual {p4, p1, p2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p4

    .line 95
    goto :goto_0

    .line 96
    :cond_3
    invoke-virtual {p4, p1, p2, v4}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    iget-object p4, p0, LG3/v;->h:Ljava/lang/Object;

    .line 100
    .line 101
    :goto_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    sget-object v5, Lcom/fasterxml/jackson/core/p;->l:Lcom/fasterxml/jackson/core/p;

    .line 106
    .line 107
    if-eq v4, v5, :cond_4

    .line 108
    .line 109
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    new-array v2, v2, [Ljava/lang/Object;

    .line 114
    .line 115
    aput-object v3, v2, v1

    .line 116
    .line 117
    aput-object v4, v2, v0

    .line 118
    .line 119
    const-string v0, "Current token not END_OBJECT (to match wrapper object with root name \'%s\'), but %s"

    .line 120
    .line 121
    invoke-virtual {p2, p3, v5, v0, v2}, LG3/g;->d1(LG3/j;Lcom/fasterxml/jackson/core/p;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    :cond_4
    iget-object p3, p0, LG3/v;->a:LG3/f;

    .line 125
    .line 126
    sget-object v0, LG3/h;->q:LG3/h;

    .line 127
    .line 128
    invoke-virtual {p3, v0}, LG3/f;->W0(LG3/h;)Z

    .line 129
    .line 130
    .line 131
    move-result p3

    .line 132
    if-eqz p3, :cond_5

    .line 133
    .line 134
    iget-object p3, p0, LG3/v;->f:LG3/j;

    .line 135
    .line 136
    invoke-virtual {p0, p1, p2, p3}, LG3/v;->T(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/j;)V

    .line 137
    .line 138
    .line 139
    :cond_5
    return-object p4
.end method

.method public S0(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "LG3/j;",
            ")",
            "Ljava/util/Iterator<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2}, LG3/v;->d0(LG3/j;)LG3/v;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p2, p1}, LG3/v;->J0(Lcom/fasterxml/jackson/core/l;)LG3/r;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final T(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/j;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-static {p3}, La4/h;->j0(LG3/j;)Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    if-nez p3, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, LG3/v;->h:Ljava/lang/Object;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    :cond_0
    invoke-virtual {p2, p3, p1, v0}, LG3/g;->a1(Ljava/lang/Class;Lcom/fasterxml/jackson/core/l;Lcom/fasterxml/jackson/core/p;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method public T0(LG3/f;)LG3/v;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public U(Lcom/fasterxml/jackson/core/d;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->e(Lcom/fasterxml/jackson/core/d;)Z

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
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v2, "Cannot use FormatSchema of type "

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string p1, " for format "

    .line 36
    .line 37
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f;->x()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw v0

    .line 57
    :cond_1
    :goto_0
    return-void
.end method

.method public U0(LG3/h;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->a1(LG3/h;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public V(LG3/f;)LG3/v;
    .locals 2

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-virtual {p0, p0, p1}, LG3/v;->L(LG3/v;LG3/f;)LG3/v;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, LG3/v;->k:LJ3/l;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {v1, p1}, LJ3/l;->e(LG3/f;)LJ3/l;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {v0, p1}, LG3/v;->m1(LJ3/l;)LG3/v;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    :cond_1
    return-object v0
.end method

.method public varargs V0(LG3/h;[LG3/h;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/f;->b1(LG3/h;[LG3/h;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public W(Lcom/fasterxml/jackson/core/m;)LG3/v;
    .locals 2

    .line 1
    const-string v0, "pointer"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LG3/v;

    .line 7
    .line 8
    new-instance v1, Ly3/c;

    .line 9
    .line 10
    invoke-direct {v1, p1}, Ly3/c;-><init>(Lcom/fasterxml/jackson/core/m;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {v0, p0, v1}, LG3/v;-><init>(LG3/v;Ly3/d;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public W0(LG3/i;)LG3/v;
    .locals 10

    .line 1
    iget-object v0, p0, LG3/v;->j:LG3/i;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    iget-object v3, p0, LG3/v;->a:LG3/f;

    .line 7
    .line 8
    iget-object v4, p0, LG3/v;->f:LG3/j;

    .line 9
    .line 10
    iget-object v5, p0, LG3/v;->g:LG3/k;

    .line 11
    .line 12
    iget-object v6, p0, LG3/v;->h:Ljava/lang/Object;

    .line 13
    .line 14
    iget-object v7, p0, LG3/v;->i:Lcom/fasterxml/jackson/core/d;

    .line 15
    .line 16
    iget-object v9, p0, LG3/v;->k:LJ3/l;

    .line 17
    .line 18
    move-object v1, p0

    .line 19
    move-object v2, p0

    .line 20
    move-object v8, p1

    .line 21
    invoke-virtual/range {v1 .. v9}, LG3/v;->M(LG3/v;LG3/f;LG3/j;LG3/k;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;LJ3/l;)LG3/v;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public X(Ljava/lang/String;)LG3/v;
    .locals 2

    .line 1
    const-string v0, "pointerExpr"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LG3/v;

    .line 7
    .line 8
    new-instance v1, Ly3/c;

    .line 9
    .line 10
    invoke-direct {v1, p1}, Ly3/c;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-direct {v0, p0, v1}, LG3/v;-><init>(LG3/v;Ly3/d;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public X0(LI3/e;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->c1(LI3/e;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public Y()LG3/m;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/f;->O0()LV3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LV3/n;->K()LV3/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public Z(Lcom/fasterxml/jackson/core/l;)LJ3/m;
    .locals 3

    .line 1
    iget-object v0, p0, LG3/v;->b:LJ3/m;

    .line 2
    .line 3
    iget-object v1, p0, LG3/v;->a:LG3/f;

    .line 4
    .line 5
    iget-object v2, p0, LG3/v;->j:LG3/i;

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1, v2}, LJ3/m;->s1(LG3/f;Lcom/fasterxml/jackson/core/l;LG3/i;)LJ3/m;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public Z0(LV3/n;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->e1(LV3/n;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public bridge synthetic a()Lcom/fasterxml/jackson/core/A;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/v;->Y()LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public a1(Lcom/fasterxml/jackson/core/a;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->r0(Lcom/fasterxml/jackson/core/a;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LG3/f;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public bridge synthetic b()Lcom/fasterxml/jackson/core/A;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/v;->b0()LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public b0()LG3/m;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/f;->O0()LV3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LV3/n;->L()LV3/v;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public b1(Lcom/fasterxml/jackson/core/c;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->f1(Lcom/fasterxml/jackson/core/c;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public bridge synthetic c()Lcom/fasterxml/jackson/core/A;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/v;->n0()LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c0(LE3/b;)LG3/v;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LE3/b<",
            "*>;)",
            "LG3/v;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/i;->M()LZ3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, LE3/b;->b()Ljava/lang/reflect/Type;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v0, p1}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, LG3/v;->d0(LG3/j;)LG3/v;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public c1(Lcom/fasterxml/jackson/core/d;)LG3/v;
    .locals 10

    .line 1
    iget-object v0, p0, LG3/v;->i:Lcom/fasterxml/jackson/core/d;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-virtual {p0, p1}, LG3/v;->U(Lcom/fasterxml/jackson/core/d;)V

    .line 7
    .line 8
    .line 9
    iget-object v3, p0, LG3/v;->a:LG3/f;

    .line 10
    .line 11
    iget-object v4, p0, LG3/v;->f:LG3/j;

    .line 12
    .line 13
    iget-object v5, p0, LG3/v;->g:LG3/k;

    .line 14
    .line 15
    iget-object v6, p0, LG3/v;->h:Ljava/lang/Object;

    .line 16
    .line 17
    iget-object v8, p0, LG3/v;->j:LG3/i;

    .line 18
    .line 19
    iget-object v9, p0, LG3/v;->k:LJ3/l;

    .line 20
    .line 21
    move-object v1, p0

    .line 22
    move-object v2, p0

    .line 23
    move-object v7, p1

    .line 24
    invoke-virtual/range {v1 .. v9}, LG3/v;->M(LG3/v;LG3/f;LG3/j;LG3/k;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;LJ3/l;)LG3/v;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public bridge synthetic d()Lcom/fasterxml/jackson/core/A;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG3/v;->o0()LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d0(LG3/j;)LG3/v;
    .locals 10

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LG3/v;->f:LG3/j;

    .line 4
    .line 5
    invoke-virtual {p1, v0}, LG3/j;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {p0, p1}, LG3/v;->P(LG3/j;)LG3/k;

    .line 13
    .line 14
    .line 15
    move-result-object v5

    .line 16
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0, p1}, LJ3/l;->j(LG3/j;)LJ3/l;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :cond_1
    move-object v9, v0

    .line 25
    iget-object v3, p0, LG3/v;->a:LG3/f;

    .line 26
    .line 27
    iget-object v6, p0, LG3/v;->h:Ljava/lang/Object;

    .line 28
    .line 29
    iget-object v7, p0, LG3/v;->i:Lcom/fasterxml/jackson/core/d;

    .line 30
    .line 31
    iget-object v8, p0, LG3/v;->j:LG3/i;

    .line 32
    .line 33
    move-object v1, p0

    .line 34
    move-object v2, p0

    .line 35
    move-object v4, p1

    .line 36
    invoke-virtual/range {v1 .. v9}, LG3/v;->M(LG3/v;LG3/f;LG3/j;LG3/k;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;LJ3/l;)LG3/v;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method

.method public d1(Lcom/fasterxml/jackson/core/f;)LG3/v;
    .locals 2

    .line 1
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-virtual {p0, p0, p1}, LG3/v;->N(LG3/v;Lcom/fasterxml/jackson/core/f;)LG3/v;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f;->A0()Lcom/fasterxml/jackson/core/s;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/f;->N0(Lcom/fasterxml/jackson/core/s;)Lcom/fasterxml/jackson/core/f;

    .line 17
    .line 18
    .line 19
    :cond_1
    return-object v0
.end method

.method public e(Lcom/fasterxml/jackson/core/l;)Lcom/fasterxml/jackson/core/A;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/fasterxml/jackson/core/A;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LG3/v;->x(Lcom/fasterxml/jackson/core/l;)LG3/m;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public e0(Ljava/lang/Class;)LG3/v;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/v;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/i;->g(Ljava/lang/Class;)LG3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->d0(LG3/j;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public e1(Lcom/fasterxml/jackson/core/l$a;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->g1(Lcom/fasterxml/jackson/core/l$a;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public f(Lcom/fasterxml/jackson/core/A;)Lcom/fasterxml/jackson/core/l;
    .locals 2

    .line 1
    const-string v0, "n"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, LG3/v;->v1(Ljava/lang/Object;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, LV3/z;

    .line 12
    .line 13
    check-cast p1, LG3/m;

    .line 14
    .line 15
    invoke-direct {v1, p1, v0}, LV3/z;-><init>(LG3/m;Lcom/fasterxml/jackson/core/s;)V

    .line 16
    .line 17
    .line 18
    return-object v1
.end method

.method public f0()LI3/e;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/j;->m()LI3/e;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public f1(Ljava/util/Locale;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->u0(Ljava/util/Locale;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LG3/f;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public g(Lcom/fasterxml/jackson/core/i;Lcom/fasterxml/jackson/core/A;)V
    .locals 0

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 4
    .line 5
    .line 6
    throw p1
.end method

.method public g0()LG3/f;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public g1(Ljava/util/TimeZone;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->v0(Ljava/util/TimeZone;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LG3/f;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public h()Lcom/fasterxml/jackson/core/f;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public h0()LG3/i;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->j:LG3/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public h1(Ljava/lang/Object;Ljava/lang/Object;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LI3/j;->y0(Ljava/lang/Object;Ljava/lang/Object;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LG3/f;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public i0()LZ3/n;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/i;->M()LZ3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public i1(Ljava/util/Map;)LG3/v;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "LG3/v;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->z0(Ljava/util/Map;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LG3/f;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public j(Lcom/fasterxml/jackson/core/l;LE3/a;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "LE3/a;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    check-cast p2, LG3/j;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, LG3/v;->d0(LG3/j;)LG3/v;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {p2, p1}, LG3/v;->y0(Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public j0()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->f:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public varargs j1([LG3/h;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->h1([LG3/h;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public k(Lcom/fasterxml/jackson/core/l;LE3/b;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "LE3/b<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2}, LG3/v;->c0(LE3/b;)LG3/v;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p2, p1}, LG3/v;->y0(Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public k0(LG3/h;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->W0(LG3/h;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public varargs k1([Lcom/fasterxml/jackson/core/c;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->i1([Lcom/fasterxml/jackson/core/c;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public l(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2}, LG3/v;->e0(Ljava/lang/Class;)LG3/v;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p2, p1}, LG3/v;->y0(Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public l0(LG3/q;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/i;->T(LG3/q;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public varargs l1([Lcom/fasterxml/jackson/core/l$a;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->j1([Lcom/fasterxml/jackson/core/l$a;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public m(Lcom/fasterxml/jackson/core/l;LE3/a;)Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "LE3/a;",
            ")",
            "Ljava/util/Iterator<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    check-cast p2, LG3/j;

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, LG3/v;->S0(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public m0(Lcom/fasterxml/jackson/core/l$a;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->E(Lcom/fasterxml/jackson/core/l$a;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public m1(LJ3/l;)LG3/v;
    .locals 9

    .line 1
    iget-object v2, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    iget-object v3, p0, LG3/v;->f:LG3/j;

    .line 4
    .line 5
    iget-object v4, p0, LG3/v;->g:LG3/k;

    .line 6
    .line 7
    iget-object v5, p0, LG3/v;->h:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v6, p0, LG3/v;->i:Lcom/fasterxml/jackson/core/d;

    .line 10
    .line 11
    iget-object v7, p0, LG3/v;->j:LG3/i;

    .line 12
    .line 13
    move-object v0, p0

    .line 14
    move-object v1, p0

    .line 15
    move-object v8, p1

    .line 16
    invoke-virtual/range {v0 .. v8}, LG3/v;->M(LG3/v;LG3/f;LG3/j;LG3/k;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;LJ3/l;)LG3/v;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public n(Lcom/fasterxml/jackson/core/l;LE3/b;)Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "LE3/b<",
            "TT;>;)",
            "Ljava/util/Iterator<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2}, LG3/v;->c0(LE3/b;)LG3/v;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p2, p1}, LG3/v;->J0(Lcom/fasterxml/jackson/core/l;)LG3/r;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public n0()LG3/m;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/f;->O0()LV3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LV3/n;->l()LG3/m;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public varargs n1([LG3/v;)LG3/v;
    .locals 1

    .line 1
    new-instance v0, LJ3/l;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LJ3/l;-><init>([LG3/v;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LG3/v;->m1(LJ3/l;)LG3/v;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public o(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;)Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Ljava/util/Iterator<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2}, LG3/v;->e0(Ljava/lang/Class;)LG3/v;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p2, p1}, LG3/v;->J0(Lcom/fasterxml/jackson/core/l;)LG3/r;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public o0()LG3/m;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/f;->O0()LV3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LV3/n;->n()LV3/t;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public o1(LJ3/n;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->k1(LJ3/n;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public p(Lcom/fasterxml/jackson/core/A;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/A;",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    const-string v0, "n"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0, p1}, LG3/v;->f(Lcom/fasterxml/jackson/core/A;)Lcom/fasterxml/jackson/core/l;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1, p2}, LG3/v;->l(Lcom/fasterxml/jackson/core/l;Ljava/lang/Class;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1
    :try_end_0
    .catch Lcom/fasterxml/jackson/core/n; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    return-object p1

    .line 15
    :catch_0
    move-exception p1

    .line 16
    goto :goto_0

    .line 17
    :catch_1
    move-exception p1

    .line 18
    goto :goto_1

    .line 19
    :goto_0
    invoke-static {p1}, LG3/l;->p(Ljava/io/IOException;)LG3/l;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    throw p1

    .line 24
    :goto_1
    throw p1
.end method

.method public p1(LG3/y;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->m1(LG3/y;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public q(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p2, "Not implemented for ObjectReader"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public q0(Ljava/io/DataInput;)LG3/m;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LG3/v;->Q(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->m(Ljava/io/DataInput;)Lcom/fasterxml/jackson/core/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p0, p1, v0}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, LG3/v;->u(Lcom/fasterxml/jackson/core/l;)LG3/m;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public q1(Ljava/lang/String;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->D0(Ljava/lang/String;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LG3/f;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final r(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 3

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 5
    .line 6
    const-string v0, "argument \"%s\" is null"

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    new-array v1, v1, [Ljava/lang/Object;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    aput-object p1, v1, v2

    .line 13
    .line 14
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p2
.end method

.method public r0(Ljava/io/InputStream;)LG3/m;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LG3/v;->B(Ljava/io/InputStream;)LG3/m;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1

    .line 15
    :cond_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->o(Ljava/io/InputStream;)Lcom/fasterxml/jackson/core/l;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const/4 v0, 0x0

    .line 22
    invoke-virtual {p0, p1, v0}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1}, LG3/v;->u(Lcom/fasterxml/jackson/core/l;)LG3/m;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method

.method public r1(LE3/b;)LG3/v;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LE3/b<",
            "*>;)",
            "LG3/v;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/i;->M()LZ3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, LE3/b;->b()Ljava/lang/reflect/Type;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v0, p1}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, LG3/v;->d0(LG3/j;)LG3/v;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public s(Lcom/fasterxml/jackson/core/l;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LG3/v;->Z(Lcom/fasterxml/jackson/core/l;)LJ3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0, p1}, LG3/v;->G(LG3/g;Lcom/fasterxml/jackson/core/l;)Lcom/fasterxml/jackson/core/p;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    if-nez p2, :cond_4

    .line 14
    .line 15
    invoke-virtual {p0, v0}, LG3/v;->D(LG3/g;)LG3/k;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {p2, v0}, LG3/k;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    sget-object v2, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    .line 25
    .line 26
    if-eq v1, v2, :cond_4

    .line 27
    .line 28
    sget-object v2, Lcom/fasterxml/jackson/core/p;->l:Lcom/fasterxml/jackson/core/p;

    .line 29
    .line 30
    if-ne v1, v2, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {p0, v0}, LG3/v;->D(LG3/g;)LG3/k;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iget-boolean v2, p0, LG3/v;->d:Z

    .line 38
    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    iget-object p2, p0, LG3/v;->f:LG3/j;

    .line 42
    .line 43
    invoke-virtual {p0, p1, v0, p2, v1}, LG3/v;->S(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/j;LG3/k;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    if-nez p2, :cond_3

    .line 49
    .line 50
    invoke-virtual {v1, p1, v0}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    goto :goto_0

    .line 55
    :cond_3
    invoke-virtual {v1, p1, v0, p2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    :cond_4
    :goto_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->C()V

    .line 60
    .line 61
    .line 62
    iget-object v1, p0, LG3/v;->a:LG3/f;

    .line 63
    .line 64
    sget-object v2, LG3/h;->q:LG3/h;

    .line 65
    .line 66
    invoke-virtual {v1, v2}, LG3/f;->W0(LG3/h;)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_5

    .line 71
    .line 72
    iget-object v1, p0, LG3/v;->f:LG3/j;

    .line 73
    .line 74
    invoke-virtual {p0, p1, v0, v1}, LG3/v;->T(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/j;)V

    .line 75
    .line 76
    .line 77
    :cond_5
    return-object p2
.end method

.method public s0(Ljava/io/Reader;)LG3/m;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LG3/v;->Q(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->p(Ljava/io/Reader;)Lcom/fasterxml/jackson/core/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p0, p1, v0}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, LG3/v;->u(Lcom/fasterxml/jackson/core/l;)LG3/m;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public s1(LG3/j;)LG3/v;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LG3/v;->d0(LG3/j;)LG3/v;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public t(Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, LG3/v;->Z(Lcom/fasterxml/jackson/core/l;)LJ3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0, p1}, LG3/v;->G(LG3/g;Lcom/fasterxml/jackson/core/l;)Lcom/fasterxml/jackson/core/p;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, LG3/v;->h:Ljava/lang/Object;

    .line 14
    .line 15
    if-nez v1, :cond_5

    .line 16
    .line 17
    invoke-virtual {p0, v0}, LG3/v;->D(LG3/g;)LG3/k;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1, v0}, LG3/k;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    goto :goto_1

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    goto :goto_2

    .line 28
    :cond_0
    sget-object v2, Lcom/fasterxml/jackson/core/p;->n:Lcom/fasterxml/jackson/core/p;

    .line 29
    .line 30
    if-eq v1, v2, :cond_4

    .line 31
    .line 32
    sget-object v2, Lcom/fasterxml/jackson/core/p;->l:Lcom/fasterxml/jackson/core/p;

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-virtual {p0, v0}, LG3/v;->D(LG3/g;)LG3/k;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-boolean v2, p0, LG3/v;->d:Z

    .line 42
    .line 43
    if-eqz v2, :cond_2

    .line 44
    .line 45
    iget-object v2, p0, LG3/v;->f:LG3/j;

    .line 46
    .line 47
    invoke-virtual {p0, p1, v0, v2, v1}, LG3/v;->S(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/j;LG3/k;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    iget-object v2, p0, LG3/v;->h:Ljava/lang/Object;

    .line 53
    .line 54
    if-nez v2, :cond_3

    .line 55
    .line 56
    invoke-virtual {v1, p1, v0}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    goto :goto_1

    .line 61
    :cond_3
    invoke-virtual {v1, p1, v0, v2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    iget-object v1, p0, LG3/v;->h:Ljava/lang/Object;

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_4
    :goto_0
    iget-object v1, p0, LG3/v;->h:Ljava/lang/Object;

    .line 68
    .line 69
    :cond_5
    :goto_1
    iget-object v2, p0, LG3/v;->a:LG3/f;

    .line 70
    .line 71
    sget-object v3, LG3/h;->q:LG3/h;

    .line 72
    .line 73
    invoke-virtual {v2, v3}, LG3/f;->W0(LG3/h;)Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-eqz v2, :cond_6

    .line 78
    .line 79
    iget-object v2, p0, LG3/v;->f:LG3/j;

    .line 80
    .line 81
    invoke-virtual {p0, p1, v0, v2}, LG3/v;->T(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/j;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    .line 83
    .line 84
    :cond_6
    if-eqz p1, :cond_7

    .line 85
    .line 86
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->close()V

    .line 87
    .line 88
    .line 89
    :cond_7
    return-object v1

    .line 90
    :goto_2
    :try_start_1
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 91
    :catchall_1
    move-exception v1

    .line 92
    if-eqz p1, :cond_8

    .line 93
    .line 94
    :try_start_2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 95
    .line 96
    .line 97
    goto :goto_3

    .line 98
    :catchall_2
    move-exception p1

    .line 99
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 100
    .line 101
    .line 102
    :cond_8
    :goto_3
    throw v1
.end method

.method public t1(Ljava/lang/Class;)LG3/v;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/v;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/i;->g(Ljava/lang/Class;)LG3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->d0(LG3/j;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final u(Lcom/fasterxml/jackson/core/l;)LG3/m;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, LG3/v;->w(Lcom/fasterxml/jackson/core/l;)LG3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->close()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-object v0

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    :try_start_1
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 13
    :catchall_1
    move-exception v1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    :try_start_2
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_2
    move-exception p1

    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    :goto_0
    throw v1
.end method

.method public u0(Ljava/lang/String;)LG3/m;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/n;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "json"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LG3/v;->Q(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    :try_start_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->q(Ljava/lang/String;)Lcom/fasterxml/jackson/core/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p0, p1, v0}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, LG3/v;->u(Lcom/fasterxml/jackson/core/l;)LG3/m;

    .line 25
    .line 26
    .line 27
    move-result-object p1
    :try_end_0
    .catch Lcom/fasterxml/jackson/core/n; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    return-object p1

    .line 29
    :catch_0
    move-exception p1

    .line 30
    goto :goto_0

    .line 31
    :catch_1
    move-exception p1

    .line 32
    goto :goto_1

    .line 33
    :goto_0
    invoke-static {p1}, LG3/l;->p(Ljava/io/IOException;)LG3/l;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    throw p1

    .line 38
    :goto_1
    throw p1
.end method

.method public u1(Ljava/lang/reflect/Type;)LG3/v;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LI3/i;->M()LZ3/n;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, LZ3/n;->Y(Ljava/lang/reflect/Type;)LG3/j;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, p1}, LG3/v;->d0(LG3/j;)LG3/v;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public v(Lcom/fasterxml/jackson/core/l;)LG3/r;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            ")",
            "LG3/r<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LG3/v;->Z(Lcom/fasterxml/jackson/core/l;)LJ3/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0, p1}, LG3/v;->F(LG3/g;Lcom/fasterxml/jackson/core/l;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, LG3/v;->D(LG3/g;)LG3/k;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-virtual {p0, p1, v0, v1, v2}, LG3/v;->O(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/k;Z)LG3/r;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public v0([B)LG3/m;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "json"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LG3/v;->Q(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->s([B)Lcom/fasterxml/jackson/core/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p0, p1, v0}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, LG3/v;->u(Lcom/fasterxml/jackson/core/l;)LG3/m;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public v1(Ljava/lang/Object;)LG3/v;
    .locals 10

    .line 1
    iget-object v0, p0, LG3/v;->h:Ljava/lang/Object;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    if-nez p1, :cond_1

    .line 7
    .line 8
    iget-object v3, p0, LG3/v;->a:LG3/f;

    .line 9
    .line 10
    iget-object v4, p0, LG3/v;->f:LG3/j;

    .line 11
    .line 12
    iget-object v5, p0, LG3/v;->g:LG3/k;

    .line 13
    .line 14
    iget-object v7, p0, LG3/v;->i:Lcom/fasterxml/jackson/core/d;

    .line 15
    .line 16
    iget-object v8, p0, LG3/v;->j:LG3/i;

    .line 17
    .line 18
    iget-object v9, p0, LG3/v;->k:LJ3/l;

    .line 19
    .line 20
    const/4 v6, 0x0

    .line 21
    move-object v1, p0

    .line 22
    move-object v2, p0

    .line 23
    invoke-virtual/range {v1 .. v9}, LG3/v;->M(LG3/v;LG3/f;LG3/j;LG3/k;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;LJ3/l;)LG3/v;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1

    .line 28
    :cond_1
    iget-object v0, p0, LG3/v;->f:LG3/j;

    .line 29
    .line 30
    if-nez v0, :cond_2

    .line 31
    .line 32
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, LI3/i;->g(Ljava/lang/Class;)LG3/j;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    :cond_2
    move-object v4, v0

    .line 43
    iget-object v3, p0, LG3/v;->a:LG3/f;

    .line 44
    .line 45
    iget-object v5, p0, LG3/v;->g:LG3/k;

    .line 46
    .line 47
    iget-object v7, p0, LG3/v;->i:Lcom/fasterxml/jackson/core/d;

    .line 48
    .line 49
    iget-object v8, p0, LG3/v;->j:LG3/i;

    .line 50
    .line 51
    iget-object v9, p0, LG3/v;->k:LJ3/l;

    .line 52
    .line 53
    move-object v1, p0

    .line 54
    move-object v2, p0

    .line 55
    move-object v6, p1

    .line 56
    invoke-virtual/range {v1 .. v9}, LG3/v;->M(LG3/v;LG3/f;LG3/j;LG3/k;Ljava/lang/Object;Lcom/fasterxml/jackson/core/d;LG3/i;LJ3/l;)LG3/v;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    return-object p1
.end method

.method public version()Lcom/fasterxml/jackson/core/B;
    .locals 1

    .line 1
    sget-object v0, LI3/l;->a:Lcom/fasterxml/jackson/core/B;

    .line 2
    .line 3
    return-object v0
.end method

.method public final w(Lcom/fasterxml/jackson/core/l;)LG3/m;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->S0(Lcom/fasterxml/jackson/core/l;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->i:Lcom/fasterxml/jackson/core/d;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/l;->c4(Lcom/fasterxml/jackson/core/d;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    iget-object p1, p0, LG3/v;->a:LG3/f;

    .line 26
    .line 27
    invoke-virtual {p1}, LG3/f;->O0()LV3/n;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, LV3/n;->l()LG3/m;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1

    .line 36
    :cond_1
    iget-object v1, p0, LG3/v;->a:LG3/f;

    .line 37
    .line 38
    sget-object v2, LG3/h;->q:LG3/h;

    .line 39
    .line 40
    invoke-virtual {v1, v2}, LG3/f;->W0(LG3/h;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    sget-object v3, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 45
    .line 46
    if-ne v0, v3, :cond_3

    .line 47
    .line 48
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 49
    .line 50
    invoke-virtual {v0}, LG3/f;->O0()LV3/n;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, LV3/n;->n()LV3/t;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    if-nez v1, :cond_2

    .line 59
    .line 60
    return-object v0

    .line 61
    :cond_2
    invoke-virtual {p0, p1}, LG3/v;->Z(Lcom/fasterxml/jackson/core/l;)LJ3/m;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    goto :goto_0

    .line 66
    :cond_3
    invoke-virtual {p0, p1}, LG3/v;->Z(Lcom/fasterxml/jackson/core/l;)LJ3/m;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {p0, v1}, LG3/v;->E(LG3/g;)LG3/k;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iget-boolean v3, p0, LG3/v;->d:Z

    .line 75
    .line 76
    if-eqz v3, :cond_4

    .line 77
    .line 78
    invoke-virtual {p0}, LG3/v;->K()LG3/j;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    invoke-virtual {p0, p1, v1, v3, v0}, LG3/v;->S(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/j;LG3/k;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    check-cast v0, LG3/m;

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_4
    invoke-virtual {v0, p1, v1}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, LG3/m;

    .line 94
    .line 95
    :goto_0
    iget-object v3, p0, LG3/v;->a:LG3/f;

    .line 96
    .line 97
    invoke-virtual {v3, v2}, LG3/f;->W0(LG3/h;)Z

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-eqz v2, :cond_5

    .line 102
    .line 103
    invoke-virtual {p0}, LG3/v;->K()LG3/j;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {p0, p1, v1, v2}, LG3/v;->T(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/j;)V

    .line 108
    .line 109
    .line 110
    :cond_5
    return-object v0
.end method

.method public w0([BII)LG3/m;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "json"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LG3/v;->Q(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, LG3/v;->c:Lcom/fasterxml/jackson/core/f;

    .line 14
    .line 15
    invoke-virtual {v0, p1, p2, p3}, Lcom/fasterxml/jackson/core/f;->t([BII)Lcom/fasterxml/jackson/core/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 p2, 0x0

    .line 20
    invoke-virtual {p0, p1, p2}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p0, p1}, LG3/v;->u(Lcom/fasterxml/jackson/core/l;)LG3/m;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public w1(Ljava/lang/Class;)LG3/v;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/v;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->n1(Ljava/lang/Class;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final x(Lcom/fasterxml/jackson/core/l;)LG3/m;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->S0(Lcom/fasterxml/jackson/core/l;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->i:Lcom/fasterxml/jackson/core/d;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/l;->c4(Lcom/fasterxml/jackson/core/d;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->Y0()Lcom/fasterxml/jackson/core/p;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/l;->H3()Lcom/fasterxml/jackson/core/p;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    return-object p1

    .line 27
    :cond_1
    iget-object v1, p0, LG3/v;->a:LG3/f;

    .line 28
    .line 29
    sget-object v2, LG3/h;->q:LG3/h;

    .line 30
    .line 31
    invoke-virtual {v1, v2}, LG3/f;->W0(LG3/h;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    sget-object v2, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 36
    .line 37
    if-ne v0, v2, :cond_3

    .line 38
    .line 39
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 40
    .line 41
    invoke-virtual {v0}, LG3/f;->O0()LV3/n;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, LV3/n;->n()LV3/t;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    if-nez v1, :cond_2

    .line 50
    .line 51
    return-object v0

    .line 52
    :cond_2
    invoke-virtual {p0, p1}, LG3/v;->Z(Lcom/fasterxml/jackson/core/l;)LJ3/m;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    goto :goto_0

    .line 57
    :cond_3
    invoke-virtual {p0, p1}, LG3/v;->Z(Lcom/fasterxml/jackson/core/l;)LJ3/m;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {p0, v2}, LG3/v;->E(LG3/g;)LG3/k;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget-boolean v3, p0, LG3/v;->d:Z

    .line 66
    .line 67
    if-eqz v3, :cond_4

    .line 68
    .line 69
    invoke-virtual {p0}, LG3/v;->K()LG3/j;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    invoke-virtual {p0, p1, v2, v3, v0}, LG3/v;->S(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/j;LG3/k;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, LG3/m;

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_4
    invoke-virtual {v0, p1, v2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, LG3/m;

    .line 85
    .line 86
    :goto_0
    if-eqz v1, :cond_5

    .line 87
    .line 88
    invoke-virtual {p0}, LG3/v;->K()LG3/j;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-virtual {p0, p1, v2, v1}, LG3/v;->T(Lcom/fasterxml/jackson/core/l;LG3/g;LG3/j;)V

    .line 93
    .line 94
    .line 95
    :cond_5
    return-object v0
.end method

.method public x0(LG3/m;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LG3/m;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "src"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LG3/v;->Q(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0, p1}, LG3/v;->f(Lcom/fasterxml/jackson/core/A;)Lcom/fasterxml/jackson/core/l;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p0, p1, v0}, LG3/v;->y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1}, LG3/v;->t(Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public x1(LG3/h;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->o1(LG3/h;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public y(Lcom/fasterxml/jackson/core/l;Z)Lcom/fasterxml/jackson/core/l;
    .locals 3

    .line 1
    iget-object v0, p0, LG3/v;->e:Ly3/d;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const-class v0, Ly3/b;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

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
    new-instance v0, Ly3/b;

    .line 15
    .line 16
    iget-object v1, p0, LG3/v;->e:Ly3/d;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-direct {v0, p1, v1, v2, p2}, Ly3/b;-><init>(Lcom/fasterxml/jackson/core/l;Ly3/d;ZZ)V

    .line 20
    .line 21
    .line 22
    move-object p1, v0

    .line 23
    :cond_1
    :goto_0
    return-object p1
.end method

.method public y0(Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/v;->h:Ljava/lang/Object;

    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, LG3/v;->s(Lcom/fasterxml/jackson/core/l;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public varargs y1(LG3/h;[LG3/h;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/f;->p1(LG3/h;[LG3/h;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public z(LJ3/l$b;Z)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LJ3/l$b;->f()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LG3/v;->k:LJ3/l;

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, LG3/v;->R(LJ3/l;LJ3/l$b;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-virtual {p1}, LJ3/l$b;->a()Lcom/fasterxml/jackson/core/l;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz p2, :cond_1

    .line 17
    .line 18
    sget-object p2, Lcom/fasterxml/jackson/core/l$a;->c:Lcom/fasterxml/jackson/core/l$a;

    .line 19
    .line 20
    invoke-virtual {v0, p2}, Lcom/fasterxml/jackson/core/l;->d0(Lcom/fasterxml/jackson/core/l$a;)Lcom/fasterxml/jackson/core/l;

    .line 21
    .line 22
    .line 23
    :cond_1
    invoke-virtual {p1}, LJ3/l$b;->e()LG3/v;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1, v0}, LG3/v;->t(Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method

.method public z0(Lcom/fasterxml/jackson/core/l;LG3/j;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/fasterxml/jackson/core/l;",
            "LG3/j;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "p"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/v;->r(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2}, LG3/v;->d0(LG3/j;)LG3/v;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-virtual {p2, p1}, LG3/v;->y0(Lcom/fasterxml/jackson/core/l;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public z1(Lcom/fasterxml/jackson/core/c;)LG3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/v;->a:LG3/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/f;->q1(Lcom/fasterxml/jackson/core/c;)LG3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/v;->V(LG3/f;)LG3/v;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
