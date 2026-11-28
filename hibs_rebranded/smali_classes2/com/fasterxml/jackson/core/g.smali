.class public Lcom/fasterxml/jackson/core/g;
.super Lcom/fasterxml/jackson/core/x;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/fasterxml/jackson/core/x<",
        "Lcom/fasterxml/jackson/core/f;",
        "Lcom/fasterxml/jackson/core/g;",
        ">;"
    }
.end annotation


# instance fields
.field public i:LA3/b;

.field public j:Lcom/fasterxml/jackson/core/u;

.field public k:I

.field public l:C


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/fasterxml/jackson/core/x;-><init>()V

    const/16 v0, 0x22

    .line 2
    iput-char v0, p0, Lcom/fasterxml/jackson/core/g;->l:C

    .line 3
    sget-object v0, Lcom/fasterxml/jackson/core/f;->q:Lcom/fasterxml/jackson/core/u;

    iput-object v0, p0, Lcom/fasterxml/jackson/core/g;->j:Lcom/fasterxml/jackson/core/u;

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lcom/fasterxml/jackson/core/g;->k:I

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/core/f;)V
    .locals 1

    .line 5
    invoke-direct {p0, p1}, Lcom/fasterxml/jackson/core/x;-><init>(Lcom/fasterxml/jackson/core/f;)V

    const/16 v0, 0x22

    .line 6
    iput-char v0, p0, Lcom/fasterxml/jackson/core/g;->l:C

    .line 7
    invoke-virtual {p1}, Lcom/fasterxml/jackson/core/f;->z0()LA3/b;

    move-result-object v0

    iput-object v0, p0, Lcom/fasterxml/jackson/core/g;->i:LA3/b;

    .line 8
    iget-object v0, p1, Lcom/fasterxml/jackson/core/f;->j:Lcom/fasterxml/jackson/core/u;

    iput-object v0, p0, Lcom/fasterxml/jackson/core/g;->j:Lcom/fasterxml/jackson/core/u;

    .line 9
    iget p1, p1, Lcom/fasterxml/jackson/core/f;->k:I

    iput p1, p0, Lcom/fasterxml/jackson/core/g;->k:I

    return-void
.end method


# virtual methods
.method public L()LA3/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/g;->i:LA3/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public M(LA3/b;)Lcom/fasterxml/jackson/core/g;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/fasterxml/jackson/core/g;->i:LA3/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public N(LB3/e;Z)Lcom/fasterxml/jackson/core/g;
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/g;->T(LB3/e;)Lcom/fasterxml/jackson/core/g;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/g;->P(LB3/e;)Lcom/fasterxml/jackson/core/g;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :goto_0
    return-object p1
.end method

.method public O(LB3/g;Z)Lcom/fasterxml/jackson/core/g;
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/g;->V(LB3/g;)Lcom/fasterxml/jackson/core/g;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/g;->R(LB3/g;)Lcom/fasterxml/jackson/core/g;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :goto_0
    return-object p1
.end method

.method public P(LB3/e;)Lcom/fasterxml/jackson/core/g;
    .locals 0

    .line 1
    invoke-virtual {p1}, LB3/e;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->c(Lcom/fasterxml/jackson/core/l$a;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public varargs Q(LB3/e;[LB3/e;)Lcom/fasterxml/jackson/core/g;
    .locals 2

    .line 1
    invoke-virtual {p1}, LB3/e;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->c(Lcom/fasterxml/jackson/core/l$a;)V

    .line 6
    .line 7
    .line 8
    array-length p1, p2

    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-ge v0, p1, :cond_0

    .line 11
    .line 12
    aget-object v1, p2, v0

    .line 13
    .line 14
    invoke-virtual {v1}, LB3/e;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0, v1}, Lcom/fasterxml/jackson/core/x;->e(Lcom/fasterxml/jackson/core/l$a;)V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-object p0
.end method

.method public R(LB3/g;)Lcom/fasterxml/jackson/core/g;
    .locals 0

    .line 1
    invoke-virtual {p1}, LB3/g;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->b(Lcom/fasterxml/jackson/core/i$b;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public varargs S(LB3/g;[LB3/g;)Lcom/fasterxml/jackson/core/g;
    .locals 2

    .line 1
    invoke-virtual {p1}, LB3/g;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->b(Lcom/fasterxml/jackson/core/i$b;)V

    .line 6
    .line 7
    .line 8
    array-length p1, p2

    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-ge v0, p1, :cond_0

    .line 11
    .line 12
    aget-object v1, p2, v0

    .line 13
    .line 14
    invoke-virtual {v1}, LB3/g;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0, v1}, Lcom/fasterxml/jackson/core/x;->b(Lcom/fasterxml/jackson/core/i$b;)V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-object p0
.end method

.method public T(LB3/e;)Lcom/fasterxml/jackson/core/g;
    .locals 0

    .line 1
    invoke-virtual {p1}, LB3/e;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->e(Lcom/fasterxml/jackson/core/l$a;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public varargs U(LB3/e;[LB3/e;)Lcom/fasterxml/jackson/core/g;
    .locals 2

    .line 1
    invoke-virtual {p1}, LB3/e;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/fasterxml/jackson/core/x;->e(Lcom/fasterxml/jackson/core/l$a;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/g;->T(LB3/e;)Lcom/fasterxml/jackson/core/g;

    .line 9
    .line 10
    .line 11
    array-length p1, p2

    .line 12
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-ge v0, p1, :cond_0

    .line 14
    .line 15
    aget-object v1, p2, v0

    .line 16
    .line 17
    invoke-virtual {v1}, LB3/e;->e()Lcom/fasterxml/jackson/core/l$a;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p0, v1}, Lcom/fasterxml/jackson/core/x;->e(Lcom/fasterxml/jackson/core/l$a;)V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v0, v0, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-object p0
.end method

.method public V(LB3/g;)Lcom/fasterxml/jackson/core/g;
    .locals 0

    .line 1
    invoke-virtual {p1}, LB3/g;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->d(Lcom/fasterxml/jackson/core/i$b;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-object p0
.end method

.method public varargs W(LB3/g;[LB3/g;)Lcom/fasterxml/jackson/core/g;
    .locals 2

    .line 1
    invoke-virtual {p1}, LB3/g;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/x;->d(Lcom/fasterxml/jackson/core/i$b;)V

    .line 6
    .line 7
    .line 8
    array-length p1, p2

    .line 9
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-ge v0, p1, :cond_0

    .line 11
    .line 12
    aget-object v1, p2, v0

    .line 13
    .line 14
    invoke-virtual {v1}, LB3/g;->e()Lcom/fasterxml/jackson/core/i$b;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {p0, v1}, Lcom/fasterxml/jackson/core/x;->d(Lcom/fasterxml/jackson/core/i$b;)V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-object p0
.end method

.method public X()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/fasterxml/jackson/core/g;->k:I

    .line 2
    .line 3
    return v0
.end method

.method public Y(I)Lcom/fasterxml/jackson/core/g;
    .locals 1

    .line 1
    if-gtz p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/16 v0, 0x7f

    .line 6
    .line 7
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    :goto_0
    iput p1, p0, Lcom/fasterxml/jackson/core/g;->k:I

    .line 12
    .line 13
    return-object p0
.end method

.method public Z()C
    .locals 1

    .line 1
    iget-char v0, p0, Lcom/fasterxml/jackson/core/g;->l:C

    .line 2
    .line 3
    return v0
.end method

.method public a0(C)Lcom/fasterxml/jackson/core/g;
    .locals 1

    .line 1
    const/16 v0, 0x7f

    .line 2
    .line 3
    if-gt p1, v0, :cond_0

    .line 4
    .line 5
    iput-char p1, p0, Lcom/fasterxml/jackson/core/g;->l:C

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    const-string v0, "Can only use Unicode characters up to 0x7F as quote characters"

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1
.end method

.method public b0(Lcom/fasterxml/jackson/core/u;)Lcom/fasterxml/jackson/core/g;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/fasterxml/jackson/core/g;->j:Lcom/fasterxml/jackson/core/u;

    .line 2
    .line 3
    return-object p0
.end method

.method public c0(Ljava/lang/String;)Lcom/fasterxml/jackson/core/g;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    new-instance v0, LA3/m;

    .line 6
    .line 7
    invoke-direct {v0, p1}, LA3/m;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    move-object p1, v0

    .line 11
    :goto_0
    iput-object p1, p0, Lcom/fasterxml/jackson/core/g;->j:Lcom/fasterxml/jackson/core/u;

    .line 12
    .line 13
    return-object p0
.end method

.method public d0()Lcom/fasterxml/jackson/core/u;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fasterxml/jackson/core/g;->j:Lcom/fasterxml/jackson/core/u;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()Lcom/fasterxml/jackson/core/f;
    .locals 1

    .line 1
    new-instance v0, Lcom/fasterxml/jackson/core/f;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/fasterxml/jackson/core/f;-><init>(Lcom/fasterxml/jackson/core/g;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public bridge synthetic h(LB3/e;Z)Lcom/fasterxml/jackson/core/x;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/fasterxml/jackson/core/g;->N(LB3/e;Z)Lcom/fasterxml/jackson/core/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic i(LB3/g;Z)Lcom/fasterxml/jackson/core/x;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/fasterxml/jackson/core/g;->O(LB3/g;Z)Lcom/fasterxml/jackson/core/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic m(LB3/e;)Lcom/fasterxml/jackson/core/x;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/g;->P(LB3/e;)Lcom/fasterxml/jackson/core/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic n(LB3/e;[LB3/e;)Lcom/fasterxml/jackson/core/x;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/fasterxml/jackson/core/g;->Q(LB3/e;[LB3/e;)Lcom/fasterxml/jackson/core/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic o(LB3/g;)Lcom/fasterxml/jackson/core/x;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/g;->R(LB3/g;)Lcom/fasterxml/jackson/core/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic p(LB3/g;[LB3/g;)Lcom/fasterxml/jackson/core/x;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/fasterxml/jackson/core/g;->S(LB3/g;[LB3/g;)Lcom/fasterxml/jackson/core/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic v(LB3/e;)Lcom/fasterxml/jackson/core/x;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/g;->T(LB3/e;)Lcom/fasterxml/jackson/core/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic w(LB3/e;[LB3/e;)Lcom/fasterxml/jackson/core/x;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/fasterxml/jackson/core/g;->U(LB3/e;[LB3/e;)Lcom/fasterxml/jackson/core/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic x(LB3/g;)Lcom/fasterxml/jackson/core/x;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/fasterxml/jackson/core/g;->V(LB3/g;)Lcom/fasterxml/jackson/core/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic y(LB3/g;[LB3/g;)Lcom/fasterxml/jackson/core/x;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/fasterxml/jackson/core/g;->W(LB3/g;[LB3/g;)Lcom/fasterxml/jackson/core/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
