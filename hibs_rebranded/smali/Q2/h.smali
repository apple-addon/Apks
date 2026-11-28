.class public LQ2/h;
.super Lk3/f;
.source "SourceFile"

# interfaces
.implements LQ2/i;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lk3/f<",
        "LM2/c;",
        "LO2/l<",
        "*>;>;",
        "LQ2/i;"
    }
.end annotation


# instance fields
.field public e:LQ2/i$a;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lk3/f;-><init>(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public d(I)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .line 1
    const/16 v0, 0x3c

    .line 2
    .line 3
    if-lt p1, v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lk3/f;->e()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 v0, 0x28

    .line 10
    .line 11
    if-lt p1, v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lk3/f;->b()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    div-int/lit8 p1, p1, 0x2

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lk3/f;->p(I)V

    .line 20
    .line 21
    .line 22
    :cond_1
    :goto_0
    return-void
.end method

.method public bridge synthetic f(LM2/c;)LO2/l;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lk3/f;->o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LO2/l;

    .line 6
    .line 7
    return-object p1
.end method

.method public g(LQ2/i$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ2/h;->e:LQ2/i$a;

    .line 2
    .line 3
    return-void
.end method

.method public bridge synthetic h(LM2/c;LO2/l;)LO2/l;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lk3/f;->n(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, LO2/l;

    .line 6
    .line 7
    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, LO2/l;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LQ2/h;->q(LO2/l;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public bridge synthetic m(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LM2/c;

    .line 2
    .line 3
    check-cast p2, LO2/l;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LQ2/h;->r(LM2/c;LO2/l;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public q(LO2/l;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO2/l<",
            "*>;)I"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, LO2/l;->getSize()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public r(LM2/c;LO2/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/c;",
            "LO2/l<",
            "*>;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, LQ2/h;->e:LQ2/i$a;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1, p2}, LQ2/i$a;->d(LO2/l;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
