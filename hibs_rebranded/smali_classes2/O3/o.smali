.class public LO3/o;
.super LG3/b;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:LG3/b;

.field public final b:LG3/b;


# direct methods
.method public constructor <init>(LG3/b;LG3/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LG3/b;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO3/o;->a:LG3/b;

    .line 5
    .line 6
    iput-object p2, p0, LO3/o;->b:LG3/b;

    .line 7
    .line 8
    return-void
.end method

.method public static Q0(LG3/b;LG3/b;)LG3/b;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-object p1

    .line 4
    :cond_0
    if-nez p1, :cond_1

    .line 5
    .line 6
    return-object p0

    .line 7
    :cond_1
    new-instance v0, LO3/o;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, LO3/o;-><init>(LG3/b;LG3/b;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method


# virtual methods
.method public A(LO3/h;)Ljava/lang/Object;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->A(LO3/h;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->A(LO3/h;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public A0(LO3/a;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->A0(LO3/a;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->A0(LO3/a;)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public B(LO3/a;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->B(LO3/a;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, LG3/p$a;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, LO3/o;->P0(Ljava/lang/Object;Ljava/lang/Class;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, LG3/b;->B(LO3/a;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1, v1}, LO3/o;->O0(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public C(LO3/a;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->C(LO3/a;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, LG3/o$a;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, LO3/o;->P0(Ljava/lang/Object;Ljava/lang/Class;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, LG3/b;->C(LO3/a;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1, v1}, LO3/o;->O0(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public C0(LO3/i;)Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->C0(LO3/i;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->C0(LO3/i;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 21
    :goto_1
    return p1
.end method

.method public D(LO3/a;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->D(LO3/a;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->D(LO3/a;)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public D0(LO3/a;)Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->D0(LO3/a;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->D0(LO3/a;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 21
    :goto_1
    return p1
.end method

.method public E(LO3/a;)LG3/y;
    .locals 2

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->E(LO3/a;)LG3/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->E(LO3/a;)LG3/y;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v1, LG3/y;->f:LG3/y;

    .line 17
    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    iget-object v1, p0, LO3/o;->b:LG3/b;

    .line 21
    .line 22
    invoke-virtual {v1, p1}, LG3/b;->E(LO3/a;)LG3/y;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    move-object v0, p1

    .line 29
    :cond_1
    :goto_0
    return-object v0
.end method

.method public E0(LO3/h;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->E0(LO3/h;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->E0(LO3/h;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 21
    :goto_1
    return p1
.end method

.method public F(LO3/a;)LG3/y;
    .locals 2

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->F(LO3/a;)LG3/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->F(LO3/a;)LG3/y;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v1, LG3/y;->f:LG3/y;

    .line 17
    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    iget-object v1, p0, LO3/o;->b:LG3/b;

    .line 21
    .line 22
    invoke-virtual {v1, p1}, LG3/b;->F(LO3/a;)LG3/y;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    move-object v0, p1

    .line 29
    :cond_1
    :goto_0
    return-object v0
.end method

.method public F0(LO3/h;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->F0(LO3/h;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->F0(LO3/h;)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public G(LO3/b;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->G(LO3/b;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->G(LO3/b;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public G0(Ljava/lang/annotation/Annotation;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->G0(Ljava/lang/annotation/Annotation;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->G0(Ljava/lang/annotation/Annotation;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 21
    :goto_1
    return p1
.end method

.method public H(LO3/a;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->H(LO3/a;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, LG3/o$a;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, LO3/o;->P0(Ljava/lang/Object;Ljava/lang/Class;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, LG3/b;->H(LO3/a;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1, v1}, LO3/o;->O0(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public H0(LO3/b;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->H0(LO3/b;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->H0(LO3/b;)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public I(LO3/a;)LO3/z;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->I(LO3/a;)LO3/z;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->I(LO3/a;)LO3/z;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public I0(LO3/h;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->I0(LO3/h;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->I0(LO3/h;)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public K(LO3/a;LO3/z;)LO3/z;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/b;->K(LO3/a;LO3/z;)LO3/z;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 8
    .line 9
    invoke-virtual {v0, p1, p2}, LG3/b;->K(LO3/a;LO3/z;)LO3/z;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public L(LO3/b;)Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/b;",
            ")",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->L(LO3/b;)Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->L(LO3/b;)Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public L0(LI3/i;LO3/a;LG3/j;)LG3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LO3/a;",
            "LG3/j;",
            ")",
            "LG3/j;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LG3/b;->L0(LI3/i;LO3/a;LG3/j;)LG3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 8
    .line 9
    invoke-virtual {v0, p1, p2, p3}, LG3/b;->L0(LI3/i;LO3/a;LG3/j;)LG3/j;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public M(LO3/b;)LH3/e$a;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->M(LO3/b;)LH3/e$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->M(LO3/b;)LH3/e$a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public M0(LI3/i;LO3/a;LG3/j;)LG3/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LO3/a;",
            "LG3/j;",
            ")",
            "LG3/j;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LG3/b;->M0(LI3/i;LO3/a;LG3/j;)LG3/j;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 8
    .line 9
    invoke-virtual {v0, p1, p2, p3}, LG3/b;->M0(LI3/i;LO3/a;LG3/j;)LG3/j;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public N(LO3/a;)[Ljava/lang/String;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->N(LO3/a;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->N(LO3/a;)[Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public N0(LI3/i;LO3/i;LO3/i;)LO3/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LO3/i;",
            "LO3/i;",
            ")",
            "LO3/i;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LG3/b;->N0(LI3/i;LO3/i;LO3/i;)LO3/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2, p3}, LG3/b;->N0(LI3/i;LO3/i;LO3/i;)LO3/i;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public O(LO3/a;Z)[Ljava/lang/String;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/b;->O(LO3/a;Z)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2}, LG3/b;->O(LO3/a;Z)[Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public O0(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    if-ne p1, p2, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    instance-of p2, p1, Ljava/lang/Class;

    .line 8
    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    move-object p2, p1

    .line 12
    check-cast p2, Ljava/lang/Class;

    .line 13
    .line 14
    invoke-static {p2}, La4/h;->R(Ljava/lang/Class;)Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-eqz p2, :cond_1

    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_1
    return-object p1

    .line 22
    :cond_2
    :goto_0
    return-object v0
.end method

.method public P(LO3/a;)Lv3/x$a;
    .locals 2

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->P(LO3/a;)Lv3/x$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v1, Lv3/x$a;->a:Lv3/x$a;

    .line 10
    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, LG3/b;->P(LO3/a;)Lv3/x$a;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    return-object p1

    .line 23
    :cond_1
    sget-object p1, Lv3/x$a;->a:Lv3/x$a;

    .line 24
    .line 25
    return-object p1
.end method

.method public P0(Ljava/lang/Object;Ljava/lang/Class;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    if-ne p1, p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    instance-of p2, p1, Ljava/lang/Class;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    if-eqz p2, :cond_1

    .line 10
    .line 11
    check-cast p1, Ljava/lang/Class;

    .line 12
    .line 13
    invoke-static {p1}, La4/h;->R(Ljava/lang/Class;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    xor-int/2addr p1, v0

    .line 18
    return p1

    .line 19
    :cond_1
    return v0

    .line 20
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 21
    return p1
.end method

.method public Q(LO3/a;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/a;",
            ")",
            "Ljava/util/List<",
            "LG3/y;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->Q(LO3/a;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->Q(LO3/a;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public R(LI3/i;LO3/h;LG3/j;)LS3/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LO3/h;",
            "LG3/j;",
            ")",
            "LS3/g<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LG3/b;->R(LI3/i;LO3/h;LG3/j;)LS3/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2, p3}, LG3/b;->R(LI3/i;LO3/h;LG3/j;)LS3/g;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public S(LO3/a;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->S(LO3/a;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, LG3/b;->S(LO3/a;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :cond_1
    return-object v0
.end method

.method public T(LO3/a;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->T(LO3/a;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->T(LO3/a;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public U(LO3/a;)Lv3/s$a;
    .locals 2

    .line 1
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->U(LO3/a;)Lv3/s$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LO3/o;->a:LG3/b;

    .line 8
    .line 9
    invoke-virtual {v1, p1}, LG3/b;->U(LO3/a;)Lv3/s$a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v0, p1}, Lv3/s$a;->A(Lv3/s$a;)Lv3/s$a;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :goto_0
    return-object p1
.end method

.method public V(LO3/a;)Lv3/u$b;
    .locals 2

    .line 1
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->V(LO3/a;)Lv3/u$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LO3/o;->a:LG3/b;

    .line 8
    .line 9
    invoke-virtual {v1, p1}, LG3/b;->V(LO3/a;)Lv3/u$b;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    invoke-virtual {v0, p1}, Lv3/u$b;->n(Lv3/u$b;)Lv3/u$b;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public W(LO3/a;)Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->W(LO3/a;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->W(LO3/a;)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public X(LI3/i;LO3/h;LG3/j;)LS3/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LO3/h;",
            "LG3/j;",
            ")",
            "LS3/g<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LG3/b;->X(LI3/i;LO3/h;LG3/j;)LS3/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2, p3}, LG3/b;->X(LI3/i;LO3/h;LG3/j;)LS3/g;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public Y(LO3/h;)LG3/b$a;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->Y(LO3/h;)LG3/b$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->Y(LO3/h;)LG3/b$a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public Z(LO3/b;)LG3/y;
    .locals 2

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->Z(LO3/b;)LG3/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->Z(LO3/b;)LG3/y;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1

    .line 16
    :cond_0
    invoke-virtual {v0}, LG3/y;->f()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_1
    iget-object v1, p0, LO3/o;->b:LG3/b;

    .line 24
    .line 25
    invoke-virtual {v1, p1}, LG3/b;->Z(LO3/b;)LG3/y;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-nez p1, :cond_2

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    move-object v0, p1

    .line 33
    :goto_0
    return-object v0
.end method

.method public b0(LO3/h;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->b0(LO3/h;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->b0(LO3/h;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public c0(LO3/a;LG3/j;)Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/a;",
            "LG3/j;",
            ")",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/b;->c0(LO3/a;LG3/j;)Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2}, LG3/b;->c0(LO3/a;LG3/j;)Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public d()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "LG3/b;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, LO3/o;->e(Ljava/util/Collection;)Ljava/util/Collection;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public d0(LO3/a;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->d0(LO3/a;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->d0(LO3/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public e(Ljava/util/Collection;)Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "LG3/b;",
            ">;)",
            "Ljava/util/Collection<",
            "LG3/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->e(Ljava/util/Collection;)Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LG3/b;->e(Ljava/util/Collection;)Ljava/util/Collection;

    .line 9
    .line 10
    .line 11
    return-object p1
.end method

.method public e0(LO3/a;Lv3/u$a;)Lv3/u$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/b;->e0(LO3/a;Lv3/u$a;)Lv3/u$a;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 8
    .line 9
    invoke-virtual {v0, p1, p2}, LG3/b;->e0(LO3/a;Lv3/u$a;)Lv3/u$a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public f(LI3/i;LO3/b;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LO3/b;",
            "Ljava/util/List<",
            "LW3/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LG3/b;->f(LI3/i;LO3/b;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, p3}, LG3/b;->f(LI3/i;LO3/b;Ljava/util/List;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public f0(LO3/a;Lv3/u$a;)Lv3/u$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/b;->f0(LO3/a;Lv3/u$a;)Lv3/u$a;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 8
    .line 9
    invoke-virtual {v0, p1, p2}, LG3/b;->f0(LO3/a;Lv3/u$a;)Lv3/u$a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public g(LO3/b;LO3/F;)LO3/F;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/b;",
            "LO3/F<",
            "*>;)",
            "LO3/F<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/b;->g(LO3/b;LO3/F;)LO3/F;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 8
    .line 9
    invoke-virtual {v0, p1, p2}, LG3/b;->g(LO3/b;LO3/F;)LO3/F;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public g0(LO3/a;LG3/j;)Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/a;",
            "LG3/j;",
            ")",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/b;->g0(LO3/a;LG3/j;)Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2}, LG3/b;->g0(LO3/a;LG3/j;)Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public h(LO3/b;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->h(LO3/b;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, LG3/b;->h(LO3/b;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :cond_1
    return-object v0
.end method

.method public h0(LO3/b;)[Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->h0(LO3/b;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->h0(LO3/b;)[Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public i(LO3/a;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->i(LO3/a;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, LG3/k$a;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, LO3/o;->P0(Ljava/lang/Object;Ljava/lang/Class;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, LG3/b;->i(LO3/a;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1, v1}, LO3/o;->O0(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public i0(LO3/a;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->i0(LO3/a;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->i0(LO3/a;)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public j(LO3/a;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->j(LO3/a;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, LG3/o$a;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, LO3/o;->P0(Ljava/lang/Object;Ljava/lang/Class;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, LG3/b;->j(LO3/a;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1, v1}, LO3/o;->O0(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public j0(LO3/a;)Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/a;",
            ")",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->j0(LO3/a;)Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->j0(LO3/a;)Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public k(LI3/i;LO3/a;)Lv3/k$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LO3/a;",
            ")",
            "Lv3/k$a;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/b;->k(LI3/i;LO3/a;)Lv3/k$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2}, LG3/b;->k(LI3/i;LO3/a;)Lv3/k$a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public k0(LO3/a;)LH3/f$b;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->k0(LO3/a;)LH3/f$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->k0(LO3/a;)LH3/f$b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public l(LO3/a;)Lv3/k$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->l(LO3/a;)Lv3/k$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, LG3/b;->l(LO3/a;)Lv3/k$a;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public l0(LO3/a;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->l0(LO3/a;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, LG3/o$a;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, LO3/o;->P0(Ljava/lang/Object;Ljava/lang/Class;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, LG3/b;->l0(LO3/a;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1, v1}, LO3/o;->O0(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public m(Ljava/lang/Class;)Ljava/lang/Enum;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "Ljava/lang/Enum<",
            "*>;>;)",
            "Ljava/lang/Enum<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->m(Ljava/lang/Class;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->m(Ljava/lang/Class;)Ljava/lang/Enum;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public m0(LO3/a;)Lv3/C$a;
    .locals 2

    .line 1
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->m0(LO3/a;)Lv3/C$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LO3/o;->a:LG3/b;

    .line 8
    .line 9
    invoke-virtual {v1, p1}, LG3/b;->m0(LO3/a;)Lv3/C$a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v0, p1}, Lv3/C$a;->o(Lv3/C$a;)Lv3/C$a;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :goto_0
    return-object p1
.end method

.method public n(LO3/h;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->n(LO3/h;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->n(LO3/h;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public n0(LO3/a;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/a;",
            ")",
            "Ljava/util/List<",
            "LS3/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->n0(LO3/a;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LO3/o;->b:LG3/b;

    .line 8
    .line 9
    invoke-virtual {v1, p1}, LG3/b;->n0(LO3/a;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz v0, :cond_3

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    if-eqz p1, :cond_2

    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    add-int/2addr v2, v3

    .line 42
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 49
    .line 50
    .line 51
    return-object v1

    .line 52
    :cond_2
    :goto_0
    return-object v0

    .line 53
    :cond_3
    :goto_1
    return-object p1
.end method

.method public o(LO3/a;LG3/j;)Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/a;",
            "LG3/j;",
            ")",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/b;->o(LO3/a;LG3/j;)Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2}, LG3/b;->o(LO3/a;LG3/j;)Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public o0(LO3/b;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->o0(LO3/b;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, LG3/b;->o0(LO3/b;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :cond_1
    return-object v0
.end method

.method public p(LO3/a;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->p(LO3/a;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->p(LO3/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public q(LO3/a;LG3/j;)Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/a;",
            "LG3/j;",
            ")",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/b;->q(LO3/a;LG3/j;)Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2}, LG3/b;->q(LO3/a;LG3/j;)Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public q0(LI3/i;LO3/b;LG3/j;)LS3/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "LO3/b;",
            "LG3/j;",
            ")",
            "LS3/g<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LG3/b;->q0(LI3/i;LO3/b;LG3/j;)LS3/g;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1, p2, p3}, LG3/b;->q0(LI3/i;LO3/b;LG3/j;)LS3/g;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public r(LO3/a;LG3/j;)Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/a;",
            "LG3/j;",
            ")",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LG3/b;->r(LO3/a;LG3/j;)Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 11
    .line 12
    invoke-virtual {v0, p1, p2}, LG3/b;->r(LO3/a;LG3/j;)Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :goto_0
    return-object v0
.end method

.method public r0(LO3/h;)La4/s;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->r0(LO3/h;)La4/s;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->r0(LO3/h;)La4/s;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public s(LO3/a;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->s(LO3/a;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, LG3/k$a;

    .line 8
    .line 9
    invoke-virtual {p0, v0, v1}, LO3/o;->P0(Ljava/lang/Object;Ljava/lang/Class;)Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, LG3/b;->s(LO3/a;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p0, p1, v1}, LO3/o;->O0(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public s0(LO3/b;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->s0(LO3/b;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->s0(LO3/b;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public t(Ljava/lang/Enum;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Enum<",
            "*>;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->t(Ljava/lang/Enum;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->t(Ljava/lang/Enum;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public u(Ljava/lang/Class;[Ljava/lang/Enum;[Ljava/lang/String;)[Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;[",
            "Ljava/lang/Enum<",
            "*>;[",
            "Ljava/lang/String;",
            ")[",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LG3/b;->u(Ljava/lang/Class;[Ljava/lang/Enum;[Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 8
    .line 9
    invoke-virtual {v0, p1, p2, p3}, LG3/b;->u(Ljava/lang/Class;[Ljava/lang/Enum;[Ljava/lang/String;)[Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public u0(LO3/a;)[Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/a;",
            ")[",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->u0(LO3/a;)[Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->u0(LO3/a;)[Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public v(LO3/a;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->v(LO3/a;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->v(LO3/a;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public v0(LO3/a;)LG3/y;
    .locals 2

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->v0(LO3/a;)LG3/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->v0(LO3/a;)LG3/y;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v1, LG3/y;->f:LG3/y;

    .line 17
    .line 18
    if-ne v0, v1, :cond_1

    .line 19
    .line 20
    iget-object v1, p0, LO3/o;->b:LG3/b;

    .line 21
    .line 22
    invoke-virtual {v1, p1}, LG3/b;->v0(LO3/a;)LG3/y;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    move-object v0, p1

    .line 29
    :cond_1
    :goto_0
    return-object v0
.end method

.method public version()Lcom/fasterxml/jackson/core/B;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LG3/b;->version()Lcom/fasterxml/jackson/core/B;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public w(LO3/a;)Lv3/n$d;
    .locals 2

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->w(LO3/a;)Lv3/n$d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LO3/o;->b:LG3/b;

    .line 8
    .line 9
    invoke-virtual {v1, p1}, LG3/b;->w(LO3/a;)Lv3/n$d;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    invoke-virtual {p1, v0}, Lv3/n$d;->A(Lv3/n$d;)Lv3/n$d;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public w0(LO3/a;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->w0(LO3/a;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->w0(LO3/a;)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public x(LO3/b;)Ljava/lang/Boolean;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->x(LO3/b;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->x(LO3/b;)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public x0(LO3/i;)Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->x0(LO3/i;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->x0(LO3/i;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 21
    :goto_1
    return p1
.end method

.method public y(LO3/h;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->y(LO3/h;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->y(LO3/h;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public y0(LO3/a;)Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->y0(LO3/a;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->y0(LO3/a;)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public z(LO3/h;)Lv3/d$a;
    .locals 1

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->z(LO3/h;)Lv3/d$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->z(LO3/h;)Lv3/d$a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public z0(LO3/i;)Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LO3/o;->a:LG3/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LG3/b;->z0(LO3/i;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, LO3/o;->b:LG3/b;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LG3/b;->z0(LO3/i;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 21
    :goto_1
    return p1
.end method
