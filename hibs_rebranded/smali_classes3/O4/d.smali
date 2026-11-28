.class public LO4/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field public a:I

.field public b:LO4/a;

.field public c:Z

.field public d:D

.field public e:I

.field public f:D

.field public g:I

.field public h:Z

.field public i:Z

.field public j:Z

.field public k:Ljava/text/NumberFormat;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const v0, -0xffff01

    .line 5
    .line 6
    .line 7
    iput v0, p0, LO4/d;->a:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, LO4/d;->c:Z

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, LO4/d;->h:Z

    .line 14
    .line 15
    iput-boolean v0, p0, LO4/d;->j:Z

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public a()Ljava/text/NumberFormat;
    .locals 1

    .line 1
    iget-object v0, p0, LO4/d;->k:Ljava/text/NumberFormat;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()I
    .locals 1

    .line 1
    iget v0, p0, LO4/d;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public c()I
    .locals 1

    .line 1
    iget v0, p0, LO4/d;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public d()D
    .locals 2

    .line 1
    iget-wide v0, p0, LO4/d;->d:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public e()I
    .locals 1

    .line 1
    iget v0, p0, LO4/d;->g:I

    .line 2
    .line 3
    return v0
.end method

.method public f()D
    .locals 2

    .line 1
    iget-wide v0, p0, LO4/d;->f:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public g()LO4/a;
    .locals 1

    .line 1
    iget-object v0, p0, LO4/d;->b:LO4/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/d;->j:Z

    .line 2
    .line 3
    return v0
.end method

.method public i()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/d;->c:Z

    .line 2
    .line 3
    return v0
.end method

.method public j()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/d;->i:Z

    .line 2
    .line 3
    return v0
.end method

.method public k()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO4/d;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public l(Ljava/text/NumberFormat;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO4/d;->k:Ljava/text/NumberFormat;

    .line 2
    .line 3
    return-void
.end method

.method public m(I)V
    .locals 0

    .line 1
    iput p1, p0, LO4/d;->a:I

    .line 2
    .line 3
    return-void
.end method

.method public n(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/d;->j:Z

    .line 2
    .line 3
    return-void
.end method

.method public o(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/d;->c:Z

    .line 2
    .line 3
    return-void
.end method

.method public p(DI)V
    .locals 0

    .line 1
    iput-wide p1, p0, LO4/d;->d:D

    .line 2
    .line 3
    iput p3, p0, LO4/d;->e:I

    .line 4
    .line 5
    return-void
.end method

.method public q(DI)V
    .locals 0

    .line 1
    iput-wide p1, p0, LO4/d;->f:D

    .line 2
    .line 3
    iput p3, p0, LO4/d;->g:I

    .line 4
    .line 5
    return-void
.end method

.method public r(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/d;->i:Z

    .line 2
    .line 3
    return-void
.end method

.method public s(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO4/d;->h:Z

    .line 2
    .line 3
    return-void
.end method

.method public t(LO4/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO4/d;->b:LO4/a;

    .line 2
    .line 3
    return-void
.end method
