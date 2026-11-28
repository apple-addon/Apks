.class public abstract LJ3/v;
.super LO3/v;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ3/v$a;
    }
.end annotation


# static fields
.field public static final n:LG3/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final c:LG3/y;

.field public final d:LG3/j;

.field public final e:LG3/y;

.field public final transient f:La4/b;

.field public final g:LG3/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final h:LS3/e;

.field public final i:LJ3/s;

.field public j:Ljava/lang/String;

.field public k:LO3/z;

.field public l:La4/E;

.field public m:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LK3/h;

    .line 2
    .line 3
    const-string v1, "No _valueDeserializer assigned"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LK3/h;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LJ3/v;->n:LG3/k;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(LG3/y;LG3/j;LG3/x;LG3/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/y;",
            "LG3/j;",
            "LG3/x;",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 16
    invoke-direct {p0, p3}, LO3/v;-><init>(LG3/x;)V

    const/4 p3, -0x1

    .line 17
    iput p3, p0, LJ3/v;->m:I

    if-nez p1, :cond_0

    .line 18
    sget-object p1, LG3/y;->g:LG3/y;

    iput-object p1, p0, LJ3/v;->c:LG3/y;

    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p1}, LG3/y;->h()LG3/y;

    move-result-object p1

    iput-object p1, p0, LJ3/v;->c:LG3/y;

    .line 20
    :goto_0
    iput-object p2, p0, LJ3/v;->d:LG3/j;

    const/4 p1, 0x0

    .line 21
    iput-object p1, p0, LJ3/v;->e:LG3/y;

    .line 22
    iput-object p1, p0, LJ3/v;->f:La4/b;

    .line 23
    iput-object p1, p0, LJ3/v;->l:La4/E;

    .line 24
    iput-object p1, p0, LJ3/v;->h:LS3/e;

    .line 25
    iput-object p4, p0, LJ3/v;->g:LG3/k;

    .line 26
    iput-object p4, p0, LJ3/v;->i:LJ3/s;

    return-void
.end method

.method public constructor <init>(LG3/y;LG3/j;LG3/y;LS3/e;La4/b;LG3/x;)V
    .locals 0

    .line 4
    invoke-direct {p0, p6}, LO3/v;-><init>(LG3/x;)V

    const/4 p6, -0x1

    .line 5
    iput p6, p0, LJ3/v;->m:I

    if-nez p1, :cond_0

    .line 6
    sget-object p1, LG3/y;->g:LG3/y;

    iput-object p1, p0, LJ3/v;->c:LG3/y;

    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p1}, LG3/y;->h()LG3/y;

    move-result-object p1

    iput-object p1, p0, LJ3/v;->c:LG3/y;

    .line 8
    :goto_0
    iput-object p2, p0, LJ3/v;->d:LG3/j;

    .line 9
    iput-object p3, p0, LJ3/v;->e:LG3/y;

    .line 10
    iput-object p5, p0, LJ3/v;->f:La4/b;

    const/4 p1, 0x0

    .line 11
    iput-object p1, p0, LJ3/v;->l:La4/E;

    if-eqz p4, :cond_1

    .line 12
    invoke-virtual {p4, p0}, LS3/e;->g(LG3/d;)LS3/e;

    move-result-object p4

    .line 13
    :cond_1
    iput-object p4, p0, LJ3/v;->h:LS3/e;

    .line 14
    sget-object p1, LJ3/v;->n:LG3/k;

    iput-object p1, p0, LJ3/v;->g:LG3/k;

    .line 15
    iput-object p1, p0, LJ3/v;->i:LJ3/s;

    return-void
.end method

.method public constructor <init>(LJ3/v;)V
    .locals 1

    .line 27
    invoke-direct {p0, p1}, LO3/v;-><init>(LO3/v;)V

    const/4 v0, -0x1

    .line 28
    iput v0, p0, LJ3/v;->m:I

    .line 29
    iget-object v0, p1, LJ3/v;->c:LG3/y;

    iput-object v0, p0, LJ3/v;->c:LG3/y;

    .line 30
    iget-object v0, p1, LJ3/v;->d:LG3/j;

    iput-object v0, p0, LJ3/v;->d:LG3/j;

    .line 31
    iget-object v0, p1, LJ3/v;->e:LG3/y;

    iput-object v0, p0, LJ3/v;->e:LG3/y;

    .line 32
    iget-object v0, p1, LJ3/v;->f:La4/b;

    iput-object v0, p0, LJ3/v;->f:La4/b;

    .line 33
    iget-object v0, p1, LJ3/v;->g:LG3/k;

    iput-object v0, p0, LJ3/v;->g:LG3/k;

    .line 34
    iget-object v0, p1, LJ3/v;->h:LS3/e;

    iput-object v0, p0, LJ3/v;->h:LS3/e;

    .line 35
    iget-object v0, p1, LJ3/v;->j:Ljava/lang/String;

    iput-object v0, p0, LJ3/v;->j:Ljava/lang/String;

    .line 36
    iget v0, p1, LJ3/v;->m:I

    iput v0, p0, LJ3/v;->m:I

    .line 37
    iget-object v0, p1, LJ3/v;->l:La4/E;

    iput-object v0, p0, LJ3/v;->l:La4/E;

    .line 38
    iget-object p1, p1, LJ3/v;->i:LJ3/s;

    iput-object p1, p0, LJ3/v;->i:LJ3/s;

    return-void
.end method

.method public constructor <init>(LJ3/v;LG3/k;LJ3/s;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ3/v;",
            "LG3/k<",
            "*>;",
            "LJ3/s;",
            ")V"
        }
    .end annotation

    .line 39
    invoke-direct {p0, p1}, LO3/v;-><init>(LO3/v;)V

    const/4 v0, -0x1

    .line 40
    iput v0, p0, LJ3/v;->m:I

    .line 41
    iget-object v0, p1, LJ3/v;->c:LG3/y;

    iput-object v0, p0, LJ3/v;->c:LG3/y;

    .line 42
    iget-object v0, p1, LJ3/v;->d:LG3/j;

    iput-object v0, p0, LJ3/v;->d:LG3/j;

    .line 43
    iget-object v0, p1, LJ3/v;->e:LG3/y;

    iput-object v0, p0, LJ3/v;->e:LG3/y;

    .line 44
    iget-object v0, p1, LJ3/v;->f:La4/b;

    iput-object v0, p0, LJ3/v;->f:La4/b;

    .line 45
    iget-object v0, p1, LJ3/v;->h:LS3/e;

    iput-object v0, p0, LJ3/v;->h:LS3/e;

    .line 46
    iget-object v0, p1, LJ3/v;->j:Ljava/lang/String;

    iput-object v0, p0, LJ3/v;->j:Ljava/lang/String;

    .line 47
    iget v0, p1, LJ3/v;->m:I

    iput v0, p0, LJ3/v;->m:I

    if-nez p2, :cond_0

    .line 48
    sget-object p2, LJ3/v;->n:LG3/k;

    iput-object p2, p0, LJ3/v;->g:LG3/k;

    goto :goto_0

    .line 49
    :cond_0
    iput-object p2, p0, LJ3/v;->g:LG3/k;

    .line 50
    :goto_0
    iget-object p1, p1, LJ3/v;->l:La4/E;

    iput-object p1, p0, LJ3/v;->l:La4/E;

    .line 51
    sget-object p1, LJ3/v;->n:LG3/k;

    if-ne p3, p1, :cond_1

    .line 52
    iget-object p3, p0, LJ3/v;->g:LG3/k;

    .line 53
    :cond_1
    iput-object p3, p0, LJ3/v;->i:LJ3/s;

    return-void
.end method

.method public constructor <init>(LJ3/v;LG3/y;)V
    .locals 1

    .line 54
    invoke-direct {p0, p1}, LO3/v;-><init>(LO3/v;)V

    const/4 v0, -0x1

    .line 55
    iput v0, p0, LJ3/v;->m:I

    .line 56
    iput-object p2, p0, LJ3/v;->c:LG3/y;

    .line 57
    iget-object p2, p1, LJ3/v;->d:LG3/j;

    iput-object p2, p0, LJ3/v;->d:LG3/j;

    .line 58
    iget-object p2, p1, LJ3/v;->e:LG3/y;

    iput-object p2, p0, LJ3/v;->e:LG3/y;

    .line 59
    iget-object p2, p1, LJ3/v;->f:La4/b;

    iput-object p2, p0, LJ3/v;->f:La4/b;

    .line 60
    iget-object p2, p1, LJ3/v;->g:LG3/k;

    iput-object p2, p0, LJ3/v;->g:LG3/k;

    .line 61
    iget-object p2, p1, LJ3/v;->h:LS3/e;

    iput-object p2, p0, LJ3/v;->h:LS3/e;

    .line 62
    iget-object p2, p1, LJ3/v;->j:Ljava/lang/String;

    iput-object p2, p0, LJ3/v;->j:Ljava/lang/String;

    .line 63
    iget p2, p1, LJ3/v;->m:I

    iput p2, p0, LJ3/v;->m:I

    .line 64
    iget-object p2, p1, LJ3/v;->l:La4/E;

    iput-object p2, p0, LJ3/v;->l:La4/E;

    .line 65
    iget-object p1, p1, LJ3/v;->i:LJ3/s;

    iput-object p1, p0, LJ3/v;->i:LJ3/s;

    return-void
.end method

.method public constructor <init>(LO3/s;LG3/j;LS3/e;La4/b;)V
    .locals 7

    .line 1
    invoke-virtual {p1}, LO3/s;->c()LG3/y;

    move-result-object v1

    invoke-virtual {p1}, LO3/s;->i()LG3/y;

    move-result-object v3

    .line 2
    invoke-virtual {p1}, LO3/s;->getMetadata()LG3/x;

    move-result-object v6

    move-object v0, p0

    move-object v2, p2

    move-object v4, p3

    move-object v5, p4

    .line 3
    invoke-direct/range {v0 .. v6}, LJ3/v;-><init>(LG3/y;LG3/j;LG3/y;LS3/e;La4/b;LG3/x;)V

    return-void
.end method


# virtual methods
.method public A()I
    .locals 1

    .line 1
    iget v0, p0, LJ3/v;->m:I

    .line 2
    .line 3
    return v0
.end method

.method public B()LG3/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LG3/k<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/v;->g:LG3/k;

    .line 2
    .line 3
    sget-object v1, LJ3/v;->n:LG3/k;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :cond_0
    return-object v0
.end method

.method public C()LS3/e;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v;->h:LS3/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public D()Z
    .locals 2

    .line 1
    iget-object v0, p0, LJ3/v;->g:LG3/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, LJ3/v;->n:LG3/k;

    .line 6
    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method public E()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v;->h:LS3/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public F()Z
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v;->l:La4/E;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public G()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public H()V
    .locals 0

    .line 1
    return-void
.end method

.method public abstract I(Ljava/lang/Object;Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract K(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public L(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ3/v;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public M(LO3/z;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ3/v;->k:LO3/z;

    .line 2
    .line 3
    return-void
.end method

.method public N([Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, LJ3/v;->l:La4/E;

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-static {p1}, La4/E;->a([Ljava/lang/Class;)La4/E;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, LJ3/v;->l:La4/E;

    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public O(Ljava/lang/Class;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/v;->l:La4/E;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0, p1}, La4/E;->b(Ljava/lang/Class;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 15
    :goto_1
    return p1
.end method

.method public abstract P(LG3/y;)LJ3/v;
.end method

.method public abstract Q(LJ3/s;)LJ3/v;
.end method

.method public R(Ljava/lang/String;)LJ3/v;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v;->c:LG3/y;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LG3/y;

    .line 6
    .line 7
    invoke-direct {v0, p1}, LG3/y;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {v0, p1}, LG3/y;->l(Ljava/lang/String;)LG3/y;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :goto_0
    iget-object p1, p0, LJ3/v;->c:LG3/y;

    .line 16
    .line 17
    if-ne v0, p1, :cond_1

    .line 18
    .line 19
    move-object p1, p0

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    invoke-virtual {p0, v0}, LJ3/v;->P(LG3/y;)LJ3/v;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    :goto_1
    return-object p1
.end method

.method public abstract S(LG3/k;)LJ3/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LG3/k<",
            "*>;)",
            "LJ3/v;"
        }
    .end annotation
.end method

.method public c()LG3/y;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v;->c:LG3/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract e()LO3/h;
.end method

.method public g(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/Class<",
            "TA;>;)TA;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LJ3/v;->f:La4/b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, La4/b;->get(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public abstract getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/Class<",
            "TA;>;)TA;"
        }
    .end annotation
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v;->c:LG3/y;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/y;->d()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getType()LG3/j;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v;->d:LG3/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(LQ3/l;LG3/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LO3/v;->isRequired()Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, p0}, LQ3/l;->o(LG3/d;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-interface {p1, p0}, LQ3/l;->q(LG3/d;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method public i()LG3/y;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v;->e:LG3/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public k(Lcom/fasterxml/jackson/core/l;Ljava/lang/Exception;)Ljava/io/IOException;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {p2}, La4/h;->o0(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, La4/h;->p0(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 5
    .line 6
    .line 7
    invoke-static {p2}, La4/h;->M(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-static {p2}, La4/h;->o(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {p1, v0, p2}, LG3/l;->o(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Ljava/lang/Throwable;)LG3/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    throw p1
.end method

.method public l(Ljava/lang/Exception;)Ljava/io/IOException;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, LJ3/v;->k(Lcom/fasterxml/jackson/core/l;Ljava/lang/Exception;)Ljava/io/IOException;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public m(Lcom/fasterxml/jackson/core/l;Ljava/lang/Exception;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    instance-of v0, p2, Ljava/lang/IllegalArgumentException;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-static {p3}, La4/h;->h(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v1, "Problem deserializing property \'"

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, LJ3/v;->getName()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, "\' (expected type: "

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, LJ3/v;->getType()LG3/j;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v1, "; actual type: "

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string p3, ")"

    .line 44
    .line 45
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-static {p2}, La4/h;->o(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p3

    .line 52
    if-eqz p3, :cond_0

    .line 53
    .line 54
    const-string v1, ", problem: "

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    const-string p3, " (no error message provided)"

    .line 64
    .line 65
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    :goto_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p3

    .line 72
    invoke-static {p1, p3, p2}, LG3/l;->o(Lcom/fasterxml/jackson/core/l;Ljava/lang/String;Ljava/lang/Throwable;)LG3/l;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    throw p1

    .line 77
    :cond_1
    invoke-virtual {p0, p1, p2}, LJ3/v;->k(Lcom/fasterxml/jackson/core/l;Ljava/lang/Exception;)Ljava/io/IOException;

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public n(Ljava/lang/Exception;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1, p2}, LJ3/v;->m(Lcom/fasterxml/jackson/core/l;Ljava/lang/Exception;Ljava/lang/Object;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public o(I)V
    .locals 3

    .line 1
    iget v0, p0, LJ3/v;->m:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iput p1, p0, LJ3/v;->m:I

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, "Property \'"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, LJ3/v;->getName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v2, "\' already had index ("

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    iget v2, p0, LJ3/v;->m:I

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v2, "), trying to assign "

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw v0
.end method

.method public final p(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/l;->u3(Lcom/fasterxml/jackson/core/p;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, LJ3/v;->i:LJ3/s;

    .line 10
    .line 11
    invoke-interface {p1, p2}, LJ3/s;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    iget-object v0, p0, LJ3/v;->h:LS3/e;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v1, p0, LJ3/v;->g:LG3/k;

    .line 21
    .line 22
    invoke-virtual {v1, p1, p2, v0}, LG3/k;->deserializeWithType(Lcom/fasterxml/jackson/core/l;LG3/g;LS3/e;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_1
    iget-object v0, p0, LJ3/v;->g:LG3/k;

    .line 28
    .line 29
    invoke-virtual {v0, p1, p2}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-nez p1, :cond_2

    .line 34
    .line 35
    iget-object p1, p0, LJ3/v;->i:LJ3/s;

    .line 36
    .line 37
    invoke-interface {p1, p2}, LJ3/s;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    :cond_2
    return-object p1
.end method

.method public abstract q(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract r(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public final s(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/core/p;->v:Lcom/fasterxml/jackson/core/p;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lcom/fasterxml/jackson/core/l;->u3(Lcom/fasterxml/jackson/core/p;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, LJ3/v;->i:LJ3/s;

    .line 10
    .line 11
    invoke-static {p1}, LK3/q;->c(LJ3/s;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    return-object p3

    .line 18
    :cond_0
    iget-object p1, p0, LJ3/v;->i:LJ3/s;

    .line 19
    .line 20
    invoke-interface {p1, p2}, LJ3/s;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_1
    iget-object v0, p0, LJ3/v;->h:LS3/e;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0}, LJ3/v;->getType()LG3/j;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p0}, LJ3/v;->getName()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const/4 v2, 0x1

    .line 38
    new-array v2, v2, [Ljava/lang/Object;

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    aput-object v1, v2, v3

    .line 42
    .line 43
    const-string v1, "Cannot merge polymorphic property \'%s\'"

    .line 44
    .line 45
    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {p2, v0, v1}, LG3/g;->z(LG3/j;Ljava/lang/String;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    :cond_2
    iget-object v0, p0, LJ3/v;->g:LG3/k;

    .line 53
    .line 54
    invoke-virtual {v0, p1, p2, p3}, LG3/k;->deserialize(Lcom/fasterxml/jackson/core/l;LG3/g;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-nez p1, :cond_4

    .line 59
    .line 60
    iget-object p1, p0, LJ3/v;->i:LJ3/s;

    .line 61
    .line 62
    invoke-static {p1}, LK3/q;->c(LJ3/s;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_3

    .line 67
    .line 68
    return-object p3

    .line 69
    :cond_3
    iget-object p1, p0, LJ3/v;->i:LJ3/s;

    .line 70
    .line 71
    invoke-interface {p1, p2}, LJ3/s;->getNullValue(LG3/g;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    :cond_4
    return-object p1
.end method

.method public t(LG3/f;)V
    .locals 0

    .line 1
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "[property \'"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LJ3/v;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, "\']"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method public u()I
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    invoke-virtual {p0}, LJ3/v;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const/4 v3, 0x2

    .line 16
    new-array v3, v3, [Ljava/lang/Object;

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    aput-object v1, v3, v4

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    aput-object v2, v3, v1

    .line 23
    .line 24
    const-string v1, "Internal error: no creator index for property \'%s\' (of type %s)"

    .line 25
    .line 26
    invoke-static {v1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw v0
.end method

.method public v()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LJ3/v;->e()LO3/h;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LO3/h;->o()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public w()Ljava/lang/Object;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public x()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v;->j:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public y()LJ3/s;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v;->i:LJ3/s;

    .line 2
    .line 3
    return-object v0
.end method

.method public z()LO3/z;
    .locals 1

    .line 1
    iget-object v0, p0, LJ3/v;->k:LO3/z;

    .line 2
    .line 3
    return-object v0
.end method
