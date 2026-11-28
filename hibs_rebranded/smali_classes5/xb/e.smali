.class public Lxb/e;
.super Lvb/c;
.source "SourceFile"

# interfaces
.implements Lvb/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvb/c<",
        "Lxb/f;",
        ">;",
        "Lvb/a;"
    }
.end annotation


# instance fields
.field public V1:[B

.field public b2:B

.field public g2:B

.field public h2:I

.field public p2:Ldb/p;


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 1

    .line 4
    sget-object v0, Lvb/f;->u:[B

    invoke-direct {p0, p1, v0}, Lxb/e;-><init>(Ldb/i;[B)V

    return-void
.end method

.method public constructor <init>(Ldb/i;[B)V
    .locals 1

    .line 1
    const/16 v0, 0x11

    .line 2
    invoke-direct {p0, p1, v0}, Lvb/c;-><init>(Ldb/i;I)V

    .line 3
    iput-object p2, p0, Lxb/e;->V1:[B

    return-void
.end method


# virtual methods
.method public M0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public W0([BI)I
    .locals 6

    .line 1
    const-wide/16 v0, 0x21

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 4
    .line 5
    .line 6
    add-int/lit8 v0, p2, 0x2

    .line 7
    .line 8
    iget-byte v1, p0, Lxb/e;->b2:B

    .line 9
    .line 10
    aput-byte v1, p1, v0

    .line 11
    .line 12
    add-int/lit8 v0, p2, 0x3

    .line 13
    .line 14
    iget-byte v1, p0, Lxb/e;->g2:B

    .line 15
    .line 16
    aput-byte v1, p1, v0

    .line 17
    .line 18
    add-int/lit8 v0, p2, 0x4

    .line 19
    .line 20
    add-int/lit8 v1, p2, 0x8

    .line 21
    .line 22
    add-int/lit8 v2, p2, 0xc

    .line 23
    .line 24
    iget v3, p0, Lxb/e;->h2:I

    .line 25
    .line 26
    int-to-long v3, v3

    .line 27
    invoke-static {v3, v4, p1, v2}, LFb/a;->g(J[BI)V

    .line 28
    .line 29
    .line 30
    add-int/lit8 v2, p2, 0x10

    .line 31
    .line 32
    iget-object v3, p0, Lxb/e;->V1:[B

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    const/16 v5, 0x10

    .line 36
    .line 37
    invoke-static {v3, v4, p1, v2, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 38
    .line 39
    .line 40
    add-int/lit8 v2, p2, 0x20

    .line 41
    .line 42
    invoke-virtual {p0}, Lvb/b;->A0()I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    sub-int v3, v2, v3

    .line 47
    .line 48
    int-to-long v3, v3

    .line 49
    invoke-static {v3, v4, p1, v1}, LFb/a;->f(J[BI)V

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, Lxb/e;->p2:Ldb/p;

    .line 53
    .line 54
    invoke-interface {v1, p1, v2}, Ldb/p;->k([BI)I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    int-to-long v3, v1

    .line 59
    invoke-static {v3, v4, p1, v0}, LFb/a;->g(J[BI)V

    .line 60
    .line 61
    .line 62
    add-int/2addr v2, v1

    .line 63
    sub-int/2addr v2, p2

    .line 64
    return v2
.end method

.method public bridge synthetic Y0(Ldb/d;Lvb/c;)Lvb/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lxb/e;->e1(Ldb/d;Lvb/c;)Lxb/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e1(Ldb/d;Lvb/c;)Lxb/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Lvb/c<",
            "Lxb/f;",
            ">;)",
            "Lxb/f;"
        }
    .end annotation

    .line 1
    new-instance p2, Lxb/f;

    .line 2
    .line 3
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p2, p1}, Lxb/f;-><init>(Ldb/i;)V

    .line 8
    .line 9
    .line 10
    return-object p2
.end method

.method public f1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lxb/e;->h2:I

    .line 2
    .line 3
    return-void
.end method

.method public g1(B)V
    .locals 0

    .line 1
    iput-byte p1, p0, Lxb/e;->g2:B

    .line 2
    .line 3
    return-void
.end method

.method public h1(Lob/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lob/g;",
            ":",
            "Ldb/p;",
            ">(TT;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lxb/e;->j1(B)V

    .line 3
    .line 4
    .line 5
    invoke-interface {p1}, Lob/g;->e()B

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0, v0}, Lxb/e;->g1(B)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lxb/e;->i1(Ldb/p;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public i1(Ldb/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxb/e;->p2:Ldb/p;

    .line 2
    .line 3
    return-void
.end method

.method public j1(B)V
    .locals 0

    .line 1
    iput-byte p1, p0, Lxb/e;->b2:B

    .line 2
    .line 3
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lxb/e;->p2:Ldb/p;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/p;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, 0x60

    .line 8
    .line 9
    invoke-static {v0}, Lvb/b;->U0(I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public t([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxb/e;->V1:[B

    .line 2
    .line 3
    return-void
.end method
