.class public Lxb/c;
.super Lvb/c;
.source "SourceFile"

# interfaces
.implements Lvb/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvb/c<",
        "Lxb/d;",
        ">;",
        "Lvb/a;"
    }
.end annotation


# instance fields
.field public V1:B

.field public b2:B

.field public g2:I

.field public h2:I

.field public p2:I

.field public q2:[B

.field public x2:Ldb/p;


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 1

    .line 5
    sget-object v0, Lvb/f;->u:[B

    invoke-direct {p0, p1, v0}, Lxb/c;-><init>(Ldb/i;[B)V

    return-void
.end method

.method public constructor <init>(Ldb/i;[B)V
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    invoke-direct {p0, p1, v0}, Lvb/c;-><init>(Ldb/i;I)V

    .line 3
    invoke-interface {p1}, Ldb/i;->q()I

    move-result v0

    invoke-interface {p1}, Ldb/i;->u0()I

    move-result p1

    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    add-int/lit8 p1, p1, -0x48

    and-int/lit8 p1, p1, -0x8

    iput p1, p0, Lxb/c;->g2:I

    .line 4
    iput-object p2, p0, Lxb/c;->q2:[B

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
    const-wide/16 v0, 0x29

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 4
    .line 5
    .line 6
    add-int/lit8 v0, p2, 0x2

    .line 7
    .line 8
    iget-byte v1, p0, Lxb/c;->V1:B

    .line 9
    .line 10
    aput-byte v1, p1, v0

    .line 11
    .line 12
    add-int/lit8 v0, p2, 0x3

    .line 13
    .line 14
    iget-byte v1, p0, Lxb/c;->b2:B

    .line 15
    .line 16
    aput-byte v1, p1, v0

    .line 17
    .line 18
    add-int/lit8 v0, p2, 0x4

    .line 19
    .line 20
    iget v1, p0, Lxb/c;->g2:I

    .line 21
    .line 22
    int-to-long v1, v1

    .line 23
    invoke-static {v1, v2, p1, v0}, LFb/a;->g(J[BI)V

    .line 24
    .line 25
    .line 26
    add-int/lit8 v0, p2, 0x8

    .line 27
    .line 28
    add-int/lit8 v1, p2, 0xc

    .line 29
    .line 30
    add-int/lit8 v2, p2, 0x10

    .line 31
    .line 32
    iget v3, p0, Lxb/c;->h2:I

    .line 33
    .line 34
    int-to-long v3, v3

    .line 35
    invoke-static {v3, v4, p1, v2}, LFb/a;->g(J[BI)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 v2, p2, 0x14

    .line 39
    .line 40
    iget v3, p0, Lxb/c;->p2:I

    .line 41
    .line 42
    int-to-long v3, v3

    .line 43
    invoke-static {v3, v4, p1, v2}, LFb/a;->g(J[BI)V

    .line 44
    .line 45
    .line 46
    add-int/lit8 v2, p2, 0x18

    .line 47
    .line 48
    iget-object v3, p0, Lxb/c;->q2:[B

    .line 49
    .line 50
    const/4 v4, 0x0

    .line 51
    const/16 v5, 0x10

    .line 52
    .line 53
    invoke-static {v3, v4, p1, v2, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 54
    .line 55
    .line 56
    add-int/lit8 v2, p2, 0x28

    .line 57
    .line 58
    iget-object v3, p0, Lxb/c;->x2:Ldb/p;

    .line 59
    .line 60
    if-nez v3, :cond_0

    .line 61
    .line 62
    const-wide/16 v3, 0x0

    .line 63
    .line 64
    invoke-static {v3, v4, p1, v0}, LFb/a;->f(J[BI)V

    .line 65
    .line 66
    .line 67
    invoke-static {v3, v4, p1, v1}, LFb/a;->g(J[BI)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    invoke-virtual {p0}, Lvb/b;->A0()I

    .line 72
    .line 73
    .line 74
    move-result v3

    .line 75
    sub-int v3, v2, v3

    .line 76
    .line 77
    int-to-long v3, v3

    .line 78
    invoke-static {v3, v4, p1, v0}, LFb/a;->f(J[BI)V

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, Lxb/c;->x2:Ldb/p;

    .line 82
    .line 83
    invoke-interface {v0, p1, v2}, Ldb/p;->k([BI)I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    int-to-long v3, v0

    .line 88
    invoke-static {v3, v4, p1, v1}, LFb/a;->g(J[BI)V

    .line 89
    .line 90
    .line 91
    add-int/2addr v2, v0

    .line 92
    :goto_0
    sub-int/2addr v2, p2

    .line 93
    return v2
.end method

.method public bridge synthetic Y0(Ldb/d;Lvb/c;)Lvb/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lxb/c;->e1(Ldb/d;Lvb/c;)Lxb/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e1(Ldb/d;Lvb/c;)Lxb/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Lvb/c<",
            "Lxb/d;",
            ">;)",
            "Lxb/d;"
        }
    .end annotation

    .line 1
    new-instance p2, Lxb/d;

    .line 2
    .line 3
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-byte v0, p0, Lxb/c;->V1:B

    .line 8
    .line 9
    iget-byte v1, p0, Lxb/c;->b2:B

    .line 10
    .line 11
    invoke-direct {p2, p1, v0, v1}, Lxb/d;-><init>(Ldb/i;BB)V

    .line 12
    .line 13
    .line 14
    return-object p2
.end method

.method public final f1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lxb/c;->h2:I

    .line 2
    .line 3
    return-void
.end method

.method public final g1(B)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lxb/c;->i1(B)V

    .line 3
    .line 4
    .line 5
    iput-byte p1, p0, Lxb/c;->b2:B

    .line 6
    .line 7
    return-void
.end method

.method public final h1(B)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, Lxb/c;->i1(B)V

    .line 3
    .line 4
    .line 5
    iput-byte p1, p0, Lxb/c;->b2:B

    .line 6
    .line 7
    return-void
.end method

.method public final i1(B)V
    .locals 0

    .line 1
    iput-byte p1, p0, Lxb/c;->V1:B

    .line 2
    .line 3
    return-void
.end method

.method public final j1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lxb/c;->p2:I

    .line 2
    .line 3
    return-void
.end method

.method public size()I
    .locals 2

    .line 1
    iget-object v0, p0, Lxb/c;->x2:Ldb/p;

    .line 2
    .line 3
    const/16 v1, 0x68

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Ldb/p;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    add-int/2addr v1, v0

    .line 12
    :cond_0
    invoke-static {v1}, Lvb/b;->U0(I)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    return v0
.end method

.method public t([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxb/c;->q2:[B

    .line 2
    .line 3
    return-void
.end method
