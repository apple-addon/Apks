.class public LLb/W;
.super LLb/P;
.source "SourceFile"

# interfaces
.implements Ldb/D;


# instance fields
.field public final s:I


# direct methods
.method public constructor <init>(Ljava/lang/String;ILdb/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 1
    and-int/lit16 v0, p2, 0x800

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-direct {p0, p1, p2, v0, p3}, LLb/W;-><init>(Ljava/lang/String;IZLdb/d;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IZLdb/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 3
    invoke-direct {p0, p1, p4}, LLb/P;-><init>(Ljava/lang/String;Ldb/d;)V

    .line 4
    iput p2, p0, LLb/W;->s:I

    .line 5
    invoke-virtual {p0, p3}, LLb/P;->F2(Z)V

    .line 6
    invoke-virtual {p0}, LLb/P;->X1()Ldb/G;

    move-result-object p1

    invoke-interface {p1}, Ldb/G;->j()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 7
    iget-object p1, p0, LLb/P;->k:LLb/d0;

    const/16 p2, 0x10

    invoke-virtual {p1, p2}, LLb/d0;->x(I)V

    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/net/MalformedURLException;

    const-string p2, "Named pipes are only valid on IPC$"

    invoke-direct {p1, p2}, Ljava/net/MalformedURLException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public Q0()Ldb/C;
    .locals 1

    .line 1
    new-instance v0, LLb/X;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LLb/X;-><init>(LLb/W;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public g(Lqb/k;Lqb/l;)V
    .locals 1

    .line 1
    const/16 v0, 0x16

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lqb/k;->d1(I)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    invoke-virtual {p2, p1}, Lqb/l;->n1(Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getType()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    return v0
.end method

.method public n()I
    .locals 1

    .line 1
    iget v0, p0, LLb/W;->s:I

    .line 2
    .line 3
    return v0
.end method
