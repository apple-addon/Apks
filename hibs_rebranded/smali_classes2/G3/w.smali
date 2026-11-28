.class public LG3/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/fasterxml/jackson/core/C;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG3/w$b;,
        LG3/w$a;
    }
.end annotation


# static fields
.field public static final g:Lcom/fasterxml/jackson/core/t;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:LG3/C;

.field public final b:LW3/k;

.field public final c:LW3/r;

.field public final d:Lcom/fasterxml/jackson/core/f;

.field public final e:LG3/w$a;

.field public final f:LG3/w$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LF3/k;

    .line 2
    .line 3
    invoke-direct {v0}, LF3/k;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LG3/w;->g:Lcom/fasterxml/jackson/core/t;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(LG3/u;LG3/C;)V
    .locals 0

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    iput-object p2, p0, LG3/w;->a:LG3/C;

    .line 13
    iget-object p2, p1, LG3/u;->h:LW3/k;

    iput-object p2, p0, LG3/w;->b:LW3/k;

    .line 14
    iget-object p2, p1, LG3/u;->i:LW3/r;

    iput-object p2, p0, LG3/w;->c:LW3/r;

    .line 15
    iget-object p1, p1, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    iput-object p1, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 16
    sget-object p1, LG3/w$a;->e:LG3/w$a;

    iput-object p1, p0, LG3/w;->e:LG3/w$a;

    .line 17
    sget-object p1, LG3/w$b;->d:LG3/w$b;

    iput-object p1, p0, LG3/w;->f:LG3/w$b;

    return-void
.end method

.method public constructor <init>(LG3/u;LG3/C;LG3/j;Lcom/fasterxml/jackson/core/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, LG3/w;->a:LG3/C;

    .line 3
    iget-object p2, p1, LG3/u;->h:LW3/k;

    iput-object p2, p0, LG3/w;->b:LW3/k;

    .line 4
    iget-object p2, p1, LG3/u;->i:LW3/r;

    iput-object p2, p0, LG3/w;->c:LW3/r;

    .line 5
    iget-object p1, p1, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    iput-object p1, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    if-nez p4, :cond_0

    .line 6
    sget-object p1, LG3/w$a;->e:LG3/w$a;

    goto :goto_0

    :cond_0
    new-instance p1, LG3/w$a;

    const/4 p2, 0x0

    invoke-direct {p1, p4, p2, p2, p2}, LG3/w$a;-><init>(Lcom/fasterxml/jackson/core/t;Lcom/fasterxml/jackson/core/d;LA3/b;Lcom/fasterxml/jackson/core/u;)V

    :goto_0
    iput-object p1, p0, LG3/w;->e:LG3/w$a;

    if-nez p3, :cond_1

    .line 7
    sget-object p1, LG3/w$b;->d:LG3/w$b;

    iput-object p1, p0, LG3/w;->f:LG3/w$b;

    goto :goto_1

    .line 8
    :cond_1
    const-class p1, Ljava/lang/Object;

    invoke-virtual {p3, p1}, LG3/j;->k(Ljava/lang/Class;)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 9
    sget-object p1, LG3/w$b;->d:LG3/w$b;

    invoke-virtual {p1, p0, p3}, LG3/w$b;->a(LG3/w;LG3/j;)LG3/w$b;

    move-result-object p1

    iput-object p1, p0, LG3/w;->f:LG3/w$b;

    goto :goto_1

    .line 10
    :cond_2
    sget-object p1, LG3/w$b;->d:LG3/w$b;

    invoke-virtual {p3}, LG3/j;->h0()LG3/j;

    move-result-object p2

    invoke-virtual {p1, p0, p2}, LG3/w$b;->a(LG3/w;LG3/j;)LG3/w$b;

    move-result-object p1

    iput-object p1, p0, LG3/w;->f:LG3/w$b;

    :goto_1
    return-void
.end method

.method public constructor <init>(LG3/u;LG3/C;Lcom/fasterxml/jackson/core/d;)V
    .locals 0

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    iput-object p2, p0, LG3/w;->a:LG3/C;

    .line 20
    iget-object p2, p1, LG3/u;->h:LW3/k;

    iput-object p2, p0, LG3/w;->b:LW3/k;

    .line 21
    iget-object p2, p1, LG3/u;->i:LW3/r;

    iput-object p2, p0, LG3/w;->c:LW3/r;

    .line 22
    iget-object p1, p1, LG3/u;->a:Lcom/fasterxml/jackson/core/f;

    iput-object p1, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    if-nez p3, :cond_0

    .line 23
    sget-object p1, LG3/w$a;->e:LG3/w$a;

    goto :goto_0

    :cond_0
    new-instance p1, LG3/w$a;

    const/4 p2, 0x0

    invoke-direct {p1, p2, p3, p2, p2}, LG3/w$a;-><init>(Lcom/fasterxml/jackson/core/t;Lcom/fasterxml/jackson/core/d;LA3/b;Lcom/fasterxml/jackson/core/u;)V

    :goto_0
    iput-object p1, p0, LG3/w;->e:LG3/w$a;

    .line 24
    sget-object p1, LG3/w$b;->d:LG3/w$b;

    iput-object p1, p0, LG3/w;->f:LG3/w$b;

    return-void
.end method

.method public constructor <init>(LG3/w;LG3/C;)V
    .locals 0

    .line 32
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 33
    iput-object p2, p0, LG3/w;->a:LG3/C;

    .line 34
    iget-object p2, p1, LG3/w;->b:LW3/k;

    iput-object p2, p0, LG3/w;->b:LW3/k;

    .line 35
    iget-object p2, p1, LG3/w;->c:LW3/r;

    iput-object p2, p0, LG3/w;->c:LW3/r;

    .line 36
    iget-object p2, p1, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    iput-object p2, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 37
    iget-object p2, p1, LG3/w;->e:LG3/w$a;

    iput-object p2, p0, LG3/w;->e:LG3/w$a;

    .line 38
    iget-object p1, p1, LG3/w;->f:LG3/w$b;

    iput-object p1, p0, LG3/w;->f:LG3/w$b;

    return-void
.end method

.method public constructor <init>(LG3/w;LG3/C;LG3/w$a;LG3/w$b;)V
    .locals 0

    .line 25
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 26
    iput-object p2, p0, LG3/w;->a:LG3/C;

    .line 27
    iget-object p2, p1, LG3/w;->b:LW3/k;

    iput-object p2, p0, LG3/w;->b:LW3/k;

    .line 28
    iget-object p2, p1, LG3/w;->c:LW3/r;

    iput-object p2, p0, LG3/w;->c:LW3/r;

    .line 29
    iget-object p1, p1, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    iput-object p1, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 30
    iput-object p3, p0, LG3/w;->e:LG3/w$a;

    .line 31
    iput-object p4, p0, LG3/w;->f:LG3/w$b;

    return-void
.end method

.method public constructor <init>(LG3/w;Lcom/fasterxml/jackson/core/f;)V
    .locals 3

    .line 39
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 40
    iget-object v0, p1, LG3/w;->a:LG3/C;

    sget-object v1, LG3/q;->t:LG3/q;

    .line 41
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/f;->F()Z

    move-result v2

    invoke-virtual {v0, v1, v2}, LI3/j;->i0(LG3/q;Z)LI3/j;

    move-result-object v0

    check-cast v0, LG3/C;

    iput-object v0, p0, LG3/w;->a:LG3/C;

    .line 42
    iget-object v0, p1, LG3/w;->b:LW3/k;

    iput-object v0, p0, LG3/w;->b:LW3/k;

    .line 43
    iget-object v0, p1, LG3/w;->c:LW3/r;

    iput-object v0, p0, LG3/w;->c:LW3/r;

    .line 44
    iput-object p2, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 45
    iget-object p2, p1, LG3/w;->e:LG3/w$a;

    iput-object p2, p0, LG3/w;->e:LG3/w$a;

    .line 46
    iget-object p1, p1, LG3/w;->f:LG3/w$b;

    iput-object p1, p0, LG3/w;->f:LG3/w$b;

    return-void
.end method


# virtual methods
.method public A(LA3/b;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->e:LG3/w$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/w$a;->c(LA3/b;)LG3/w$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, LG3/w;->f:LG3/w$b;

    .line 8
    .line 9
    invoke-virtual {p0, p1, v0}, LG3/w;->d(LG3/w$a;LG3/w$b;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public A0(Ljava/io/OutputStream;)LG3/B;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "out"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    sget-object v1, Lcom/fasterxml/jackson/core/e;->d:Lcom/fasterxml/jackson/core/e;

    .line 9
    .line 10
    invoke-virtual {v0, p1, v1}, Lcom/fasterxml/jackson/core/f;->j(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x1

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p0, v1, p1, v0}, LG3/w;->g(ZLcom/fasterxml/jackson/core/i;Z)LG3/B;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public B(LG3/D;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->V0(LG3/D;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public varargs C(LG3/D;[LG3/D;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/C;->W0(LG3/D;[LG3/D;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public C0(Ljava/io/Writer;)LG3/B;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "out"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->k(Ljava/io/Writer;)Lcom/fasterxml/jackson/core/i;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v0, 0x1

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p0, v1, p1, v0}, LG3/w;->g(ZLcom/fasterxml/jackson/core/i;Z)LG3/B;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public D(LI3/e;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->X0(LI3/e;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public D0(Lcom/fasterxml/jackson/core/i;)LG3/B;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "gen"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v0, p1, v1}, LG3/w;->g(ZLcom/fasterxml/jackson/core/i;Z)LG3/B;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public E(LW3/l;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/C;->N0()LW3/l;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, LG3/C;->h1(LW3/l;)LG3/C;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public E0(Ljava/io/DataOutput;)LG3/B;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "out"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->f(Ljava/io/DataOutput;)Lcom/fasterxml/jackson/core/i;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-virtual {p0, v0, p1, v0}, LG3/w;->g(ZLcom/fasterxml/jackson/core/i;Z)LG3/B;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public F(Lcom/fasterxml/jackson/core/a;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->r0(Lcom/fasterxml/jackson/core/a;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LG3/C;

    .line 8
    .line 9
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public F0(Ljava/io/File;)LG3/B;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "out"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    sget-object v1, Lcom/fasterxml/jackson/core/e;->d:Lcom/fasterxml/jackson/core/e;

    .line 9
    .line 10
    invoke-virtual {v0, p1, v1}, Lcom/fasterxml/jackson/core/f;->h(Ljava/io/File;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-virtual {p0, v0, p1, v0}, LG3/w;->g(ZLcom/fasterxml/jackson/core/i;Z)LG3/B;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public G(Lcom/fasterxml/jackson/core/c;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->a1(Lcom/fasterxml/jackson/core/c;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public G0(Ljava/io/OutputStream;)LG3/B;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "out"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    sget-object v1, Lcom/fasterxml/jackson/core/e;->d:Lcom/fasterxml/jackson/core/e;

    .line 9
    .line 10
    invoke-virtual {v0, p1, v1}, Lcom/fasterxml/jackson/core/f;->j(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-virtual {p0, v0, p1, v0}, LG3/w;->g(ZLcom/fasterxml/jackson/core/i;Z)LG3/B;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public H(Lcom/fasterxml/jackson/core/d;)LG3/w;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, LG3/w;->i(Lcom/fasterxml/jackson/core/d;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LG3/w;->e:LG3/w$a;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, LG3/w$a;->d(Lcom/fasterxml/jackson/core/d;)LG3/w$a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget-object v0, p0, LG3/w;->f:LG3/w$b;

    .line 11
    .line 12
    invoke-virtual {p0, p1, v0}, LG3/w;->d(LG3/w$a;LG3/w$b;)LG3/w;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public H0(Ljava/io/Writer;)LG3/B;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "out"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->k(Ljava/io/Writer;)Lcom/fasterxml/jackson/core/i;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-virtual {p0, v0, p1, v0}, LG3/w;->g(ZLcom/fasterxml/jackson/core/i;Z)LG3/B;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method

.method public I(Lcom/fasterxml/jackson/core/f;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    move-object p1, p0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p0, p0, p1}, LG3/w;->f(LG3/w;Lcom/fasterxml/jackson/core/f;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    :goto_0
    return-object p1
.end method

.method public K(Lcom/fasterxml/jackson/core/i$b;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->b1(Lcom/fasterxml/jackson/core/i$b;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public L(Lcom/fasterxml/jackson/core/t;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->e:LG3/w$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/w$a;->e(Lcom/fasterxml/jackson/core/t;)LG3/w$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, LG3/w;->f:LG3/w$b;

    .line 8
    .line 9
    invoke-virtual {p0, p1, v0}, LG3/w;->d(LG3/w$a;LG3/w$b;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public M(Ljava/text/DateFormat;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->c1(Ljava/text/DateFormat;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public N(Ljava/util/Locale;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->u0(Ljava/util/Locale;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LG3/C;

    .line 8
    .line 9
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public O(Ljava/util/TimeZone;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->v0(Ljava/util/TimeZone;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LG3/C;

    .line 8
    .line 9
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public P(Ljava/lang/Object;Ljava/lang/Object;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LI3/j;->y0(Ljava/lang/Object;Ljava/lang/Object;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LG3/C;

    .line 8
    .line 9
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public Q(Ljava/util/Map;)LG3/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "**>;)",
            "LG3/w;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->z0(Ljava/util/Map;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LG3/C;

    .line 8
    .line 9
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public R()LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/C;->M0()Lcom/fasterxml/jackson/core/t;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, LG3/w;->L(Lcom/fasterxml/jackson/core/t;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public varargs S([LG3/D;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->e1([LG3/D;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public varargs T([Lcom/fasterxml/jackson/core/c;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->f1([Lcom/fasterxml/jackson/core/c;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public varargs U([Lcom/fasterxml/jackson/core/i$b;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->g1([Lcom/fasterxml/jackson/core/i$b;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public V(LG3/y;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->j1(LG3/y;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public W(Ljava/lang/String;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->D0(Ljava/lang/String;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LG3/C;

    .line 8
    .line 9
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public X(Lcom/fasterxml/jackson/core/u;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->e:LG3/w$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/w$a;->f(Lcom/fasterxml/jackson/core/u;)LG3/w$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, LG3/w;->f:LG3/w$b;

    .line 8
    .line 9
    invoke-virtual {p0, p1, v0}, LG3/w;->d(LG3/w$a;LG3/w$b;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public Y(Ljava/lang/String;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->e:LG3/w$a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/w$a;->g(Ljava/lang/String;)LG3/w$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, LG3/w;->f:LG3/w$b;

    .line 8
    .line 9
    invoke-virtual {p0, p1, v0}, LG3/w;->d(LG3/w$a;LG3/w$b;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public Z(Lcom/fasterxml/jackson/core/d;)LG3/w;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LG3/w;->H(Lcom/fasterxml/jackson/core/d;)LG3/w;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final a(Ljava/lang/String;Ljava/lang/Object;)V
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

.method public final b(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LG3/w;->c(Lcom/fasterxml/jackson/core/i;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 5
    .line 6
    sget-object v1, LG3/D;->i:LG3/D;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LG3/C;->T0(LG3/D;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    instance-of v0, p2, Ljava/io/Closeable;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, p1, p2}, LG3/w;->j(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    :try_start_0
    iget-object v0, p0, LG3/w;->f:LG3/w$b;

    .line 23
    .line 24
    invoke-virtual {p0}, LG3/w;->h()LW3/k;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, p1, p2, v1}, LG3/w$b;->e(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;LW3/k;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->close()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :catch_0
    move-exception p2

    .line 36
    invoke-static {p1, p2}, La4/h;->k(Lcom/fasterxml/jackson/core/i;Ljava/lang/Exception;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public b0(LE3/b;)LG3/w;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LE3/b<",
            "*>;)",
            "LG3/w;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LG3/w;->o(LE3/b;)LG3/w;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final c(Lcom/fasterxml/jackson/core/i;)V
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->R0(Lcom/fasterxml/jackson/core/i;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/w;->e:LG3/w$a;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LG3/w$a;->b(Lcom/fasterxml/jackson/core/i;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public c0(LG3/j;)LG3/w;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LG3/w;->p(LG3/j;)LG3/w;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public d(LG3/w$a;LG3/w$b;)LG3/w;
    .locals 2

    .line 1
    iget-object v0, p0, LG3/w;->e:LG3/w$a;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LG3/w;->f:LG3/w$b;

    .line 6
    .line 7
    if-ne v0, p2, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v0, LG3/w;

    .line 11
    .line 12
    iget-object v1, p0, LG3/w;->a:LG3/C;

    .line 13
    .line 14
    invoke-direct {v0, p0, v1, p1, p2}, LG3/w;-><init>(LG3/w;LG3/C;LG3/w$a;LG3/w$b;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public d0(Ljava/lang/Class;)LG3/w;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/w;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LG3/w;->q(Ljava/lang/Class;)LG3/w;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e(LG3/w;LG3/C;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    if-ne p2, v0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance v0, LG3/w;

    .line 7
    .line 8
    invoke-direct {v0, p1, p2}, LG3/w;-><init>(LG3/w;LG3/C;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public e0(Ljava/lang/Class;)LG3/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/w;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->k1(Ljava/lang/Class;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public f(LG3/w;Lcom/fasterxml/jackson/core/f;)LG3/w;
    .locals 1

    .line 1
    new-instance v0, LG3/w;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LG3/w;-><init>(LG3/w;Lcom/fasterxml/jackson/core/f;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public f0(LG3/D;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->l1(LG3/D;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public g(ZLcom/fasterxml/jackson/core/i;Z)LG3/B;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p2}, LG3/w;->c(Lcom/fasterxml/jackson/core/i;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, LG3/B;

    .line 5
    .line 6
    invoke-virtual {p0}, LG3/w;->h()LW3/k;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget-object v2, p0, LG3/w;->f:LG3/w$b;

    .line 11
    .line 12
    invoke-direct {v0, v1, p2, p3, v2}, LG3/B;-><init>(LW3/k;Lcom/fasterxml/jackson/core/i;ZLG3/w$b;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1}, LG3/B;->i(Z)LG3/B;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public varargs g0(LG3/D;[LG3/D;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/C;->m1(LG3/D;[LG3/D;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public h()LW3/k;
    .locals 3

    .line 1
    iget-object v0, p0, LG3/w;->b:LW3/k;

    .line 2
    .line 3
    iget-object v1, p0, LG3/w;->a:LG3/C;

    .line 4
    .line 5
    iget-object v2, p0, LG3/w;->c:LW3/r;

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, LW3/k;->W0(LG3/C;LW3/r;)LW3/k;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public h0(Lcom/fasterxml/jackson/core/c;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->n1(Lcom/fasterxml/jackson/core/c;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public i(Lcom/fasterxml/jackson/core/d;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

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
    iget-object p1, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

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

.method public i0(Lcom/fasterxml/jackson/core/i$b;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->o1(Lcom/fasterxml/jackson/core/i$b;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final j(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object v0, p2

    .line 2
    check-cast v0, Ljava/io/Closeable;

    .line 3
    .line 4
    :try_start_0
    iget-object v1, p0, LG3/w;->f:LG3/w$b;

    .line 5
    .line 6
    invoke-virtual {p0}, LG3/w;->h()LW3/k;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    invoke-virtual {v1, p1, p2, v2}, LG3/w$b;->e(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;LW3/k;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 11
    .line 12
    .line 13
    :try_start_1
    invoke-interface {v0}, Ljava/io/Closeable;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->close()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catch_0
    move-exception p2

    .line 21
    const/4 v0, 0x0

    .line 22
    goto :goto_0

    .line 23
    :catch_1
    move-exception p2

    .line 24
    :goto_0
    invoke-static {p1, v0, p2}, La4/h;->j(Lcom/fasterxml/jackson/core/i;Ljava/io/Closeable;Ljava/lang/Exception;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public j0(Ljava/lang/Object;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/j;->G0(Ljava/lang/Object;)LI3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LG3/C;

    .line 8
    .line 9
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public k(LG3/j;LQ3/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "visitor"

    .line 7
    .line 8
    invoke-virtual {p0, v0, p2}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LG3/w;->h()LW3/k;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1, p2}, LW3/k;->T0(LG3/j;LQ3/g;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public varargs k0([LG3/D;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->p1([LG3/D;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public l(Ljava/lang/Class;LQ3/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LQ3/g;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "visitor"

    .line 7
    .line 8
    invoke-virtual {p0, v0, p2}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LI3/i;->g(Ljava/lang/Class;)LG3/j;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p0, p1, p2}, LG3/w;->k(LG3/j;LQ3/g;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public varargs l0([Lcom/fasterxml/jackson/core/c;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->q1([Lcom/fasterxml/jackson/core/c;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public m(Ljava/lang/Class;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LG3/w;->h()LW3/k;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, p1, v1}, LW3/k;->a1(Ljava/lang/Class;Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public varargs m0([Lcom/fasterxml/jackson/core/i$b;)LG3/w;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->r1([Lcom/fasterxml/jackson/core/i$b;)LG3/C;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p0, p1}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public n(Ljava/lang/Class;Ljava/util/concurrent/atomic/AtomicReference;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/lang/Throwable;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LG3/w;->h()LW3/k;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1, p2}, LW3/k;->a1(Ljava/lang/Class;Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public n0()LG3/w;
    .locals 2

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    sget-object v1, LG3/y;->g:LG3/y;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LG3/C;->j1(LG3/y;)LG3/C;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, p0, v0}, LG3/w;->e(LG3/w;LG3/C;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public o(LE3/b;)LG3/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LE3/b<",
            "*>;)",
            "LG3/w;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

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
    invoke-virtual {p0, p1}, LG3/w;->p(LG3/j;)LG3/w;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public o0(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "g"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LG3/w;->c(Lcom/fasterxml/jackson/core/i;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 10
    .line 11
    sget-object v1, LG3/D;->i:LG3/D;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LG3/C;->T0(LG3/D;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    instance-of v0, p2, Ljava/io/Closeable;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    move-object v0, p2

    .line 24
    check-cast v0, Ljava/io/Closeable;

    .line 25
    .line 26
    :try_start_0
    iget-object v1, p0, LG3/w;->f:LG3/w$b;

    .line 27
    .line 28
    invoke-virtual {p0}, LG3/w;->h()LW3/k;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1, p1, p2, v2}, LG3/w$b;->e(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;LW3/k;)V

    .line 33
    .line 34
    .line 35
    iget-object p2, p0, LG3/w;->a:LG3/C;

    .line 36
    .line 37
    sget-object v1, LG3/D;->j:LG3/D;

    .line 38
    .line 39
    invoke-virtual {p2, v1}, LG3/C;->T0(LG3/D;)Z

    .line 40
    .line 41
    .line 42
    move-result p2

    .line 43
    if-eqz p2, :cond_0

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->flush()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catch_0
    move-exception p1

    .line 50
    goto :goto_1

    .line 51
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    .line 52
    .line 53
    .line 54
    goto :goto_2

    .line 55
    :goto_1
    const/4 p2, 0x0

    .line 56
    invoke-static {p2, v0, p1}, La4/h;->j(Lcom/fasterxml/jackson/core/i;Ljava/io/Closeable;Ljava/lang/Exception;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    iget-object v0, p0, LG3/w;->f:LG3/w$b;

    .line 61
    .line 62
    invoke-virtual {p0}, LG3/w;->h()LW3/k;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v0, p1, p2, v1}, LG3/w$b;->e(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;LW3/k;)V

    .line 67
    .line 68
    .line 69
    iget-object p2, p0, LG3/w;->a:LG3/C;

    .line 70
    .line 71
    sget-object v0, LG3/D;->j:LG3/D;

    .line 72
    .line 73
    invoke-virtual {p2, v0}, LG3/C;->T0(LG3/D;)Z

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    if-eqz p2, :cond_2

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/i;->flush()V

    .line 80
    .line 81
    .line 82
    :cond_2
    :goto_2
    return-void
.end method

.method public p(LG3/j;)LG3/w;
    .locals 2

    .line 1
    iget-object v0, p0, LG3/w;->e:LG3/w$a;

    .line 2
    .line 3
    iget-object v1, p0, LG3/w;->f:LG3/w$b;

    .line 4
    .line 5
    invoke-virtual {v1, p0, p1}, LG3/w$b;->a(LG3/w;LG3/j;)LG3/w$b;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, v0, p1}, LG3/w;->d(LG3/w$a;LG3/w$b;)LG3/w;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public q(Ljava/lang/Class;)LG3/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/w;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LI3/i;->g(Ljava/lang/Class;)LG3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, LG3/w;->p(LG3/j;)LG3/w;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public q0(Ljava/io/DataOutput;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "out"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->f(Ljava/io/DataOutput;)Lcom/fasterxml/jackson/core/i;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1, p2}, LG3/w;->b(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public r()LI3/e;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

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

.method public r0(Ljava/io/File;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/h;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "resultFile"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    sget-object v1, Lcom/fasterxml/jackson/core/e;->d:Lcom/fasterxml/jackson/core/e;

    .line 9
    .line 10
    invoke-virtual {v0, p1, v1}, Lcom/fasterxml/jackson/core/f;->h(Ljava/io/File;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1, p2}, LG3/w;->b(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public s()LG3/C;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    return-object v0
.end method

.method public s0(Ljava/io/OutputStream;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/h;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "out"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    sget-object v1, Lcom/fasterxml/jackson/core/e;->d:Lcom/fasterxml/jackson/core/e;

    .line 9
    .line 10
    invoke-virtual {v0, p1, v1}, Lcom/fasterxml/jackson/core/f;->j(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, p1, p2}, LG3/w;->b(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public t()Lcom/fasterxml/jackson/core/f;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public u()LZ3/n;
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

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

.method public u0(Ljava/io/Writer;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/fasterxml/jackson/core/h;,
            LG3/l;
        }
    .end annotation

    .line 1
    const-string v0, "w"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->k(Ljava/io/Writer;)Lcom/fasterxml/jackson/core/i;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p0, p1, p2}, LG3/w;->b(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public v()Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->f:LG3/w$b;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/w$b;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public v0(Ljava/lang/Object;)[B
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    new-instance v0, LF3/c;

    .line 2
    .line 3
    iget-object v1, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/fasterxml/jackson/core/f;->X()LF3/a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, LF3/c;-><init>(LF3/a;)V

    .line 10
    .line 11
    .line 12
    :try_start_0
    iget-object v1, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 13
    .line 14
    sget-object v2, Lcom/fasterxml/jackson/core/e;->d:Lcom/fasterxml/jackson/core/e;

    .line 15
    .line 16
    invoke-virtual {v1, v0, v2}, Lcom/fasterxml/jackson/core/f;->j(Ljava/io/OutputStream;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p0, v1, p1}, LG3/w;->b(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/fasterxml/jackson/core/n; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, LF3/c;->J()[B

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v0}, LF3/c;->release()V

    .line 28
    .line 29
    .line 30
    return-object p1

    .line 31
    :catch_0
    move-exception p1

    .line 32
    goto :goto_0

    .line 33
    :catch_1
    move-exception p1

    .line 34
    goto :goto_1

    .line 35
    :goto_0
    invoke-static {p1}, LG3/l;->p(Ljava/io/IOException;)LG3/l;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    throw p1

    .line 40
    :goto_1
    throw p1
.end method

.method public version()Lcom/fasterxml/jackson/core/B;
    .locals 1

    .line 1
    sget-object v0, LI3/l;->a:Lcom/fasterxml/jackson/core/B;

    .line 2
    .line 3
    return-object v0
.end method

.method public w(LG3/q;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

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

.method public w0(Ljava/lang/Object;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/fasterxml/jackson/core/n;
        }
    .end annotation

    .line 1
    new-instance v0, LA3/l;

    .line 2
    .line 3
    iget-object v1, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/fasterxml/jackson/core/f;->X()LF3/a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, LA3/l;-><init>(LF3/a;)V

    .line 10
    .line 11
    .line 12
    :try_start_0
    iget-object v1, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 13
    .line 14
    invoke-virtual {v1, v0}, Lcom/fasterxml/jackson/core/f;->k(Ljava/io/Writer;)Lcom/fasterxml/jackson/core/i;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0, v1, p1}, LG3/w;->b(Lcom/fasterxml/jackson/core/i;Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/fasterxml/jackson/core/n; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, LA3/l;->c()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1

    .line 26
    :catch_0
    move-exception p1

    .line 27
    goto :goto_0

    .line 28
    :catch_1
    move-exception p1

    .line 29
    goto :goto_1

    .line 30
    :goto_0
    invoke-static {p1}, LG3/l;->p(Ljava/io/IOException;)LG3/l;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    throw p1

    .line 35
    :goto_1
    throw p1
.end method

.method public x(LG3/D;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->a:LG3/C;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/C;->T0(LG3/D;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public x0(Lcom/fasterxml/jackson/core/i;)LG3/B;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "g"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, LG3/w;->c(Lcom/fasterxml/jackson/core/i;)V

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p0, v0, p1, v0}, LG3/w;->g(ZLcom/fasterxml/jackson/core/i;Z)LG3/B;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public y(Lcom/fasterxml/jackson/core/i$b;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->D(Lcom/fasterxml/jackson/core/i$b;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public y0(Ljava/io/DataOutput;)LG3/B;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "out"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/fasterxml/jackson/core/f;->f(Ljava/io/DataOutput;)Lcom/fasterxml/jackson/core/i;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v0, 0x1

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p0, v1, p1, v0}, LG3/w;->g(ZLcom/fasterxml/jackson/core/i;Z)LG3/B;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public z(Lcom/fasterxml/jackson/core/l$a;)Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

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

.method public z0(Ljava/io/File;)LG3/B;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-string v0, "out"

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, LG3/w;->a(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LG3/w;->d:Lcom/fasterxml/jackson/core/f;

    .line 7
    .line 8
    sget-object v1, Lcom/fasterxml/jackson/core/e;->d:Lcom/fasterxml/jackson/core/e;

    .line 9
    .line 10
    invoke-virtual {v0, p1, v1}, Lcom/fasterxml/jackson/core/f;->h(Ljava/io/File;Lcom/fasterxml/jackson/core/e;)Lcom/fasterxml/jackson/core/i;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x1

    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-virtual {p0, v1, p1, v0}, LG3/w;->g(ZLcom/fasterxml/jackson/core/i;Z)LG3/B;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
