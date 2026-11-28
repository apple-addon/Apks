.class public LDb/c;
.super Lvb/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvb/c<",
        "LDb/d;",
        ">;"
    }
.end annotation


# instance fields
.field public V1:[B

.field public b2:I

.field public g2:Z

.field public h2:J

.field public p2:I


# direct methods
.method public constructor <init>(Ldb/d;IIJ[B)V
    .locals 1

    .line 1
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-direct {p0, p1, v0}, Lvb/c;-><init>(Ldb/i;I)V

    .line 7
    .line 8
    .line 9
    iput p2, p0, LDb/c;->p2:I

    .line 10
    .line 11
    iput p3, p0, LDb/c;->b2:I

    .line 12
    .line 13
    iput-wide p4, p0, LDb/c;->h2:J

    .line 14
    .line 15
    iput-object p6, p0, LDb/c;->V1:[B

    .line 16
    .line 17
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
    .locals 5

    .line 1
    const-wide/16 v0, 0x19

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 4
    .line 5
    .line 6
    add-int/lit8 v0, p2, 0x2

    .line 7
    .line 8
    iget-boolean v1, p0, LDb/c;->g2:Z

    .line 9
    .line 10
    int-to-byte v1, v1

    .line 11
    aput-byte v1, p1, v0

    .line 12
    .line 13
    add-int/lit8 v0, p2, 0x3

    .line 14
    .line 15
    iget v1, p0, LDb/c;->p2:I

    .line 16
    .line 17
    int-to-byte v1, v1

    .line 18
    aput-byte v1, p1, v0

    .line 19
    .line 20
    add-int/lit8 v0, p2, 0x4

    .line 21
    .line 22
    iget v1, p0, LDb/c;->b2:I

    .line 23
    .line 24
    int-to-long v1, v1

    .line 25
    invoke-static {v1, v2, p1, v0}, LFb/a;->g(J[BI)V

    .line 26
    .line 27
    .line 28
    add-int/lit8 v0, p2, 0x8

    .line 29
    .line 30
    const-wide/16 v1, 0x0

    .line 31
    .line 32
    invoke-static {v1, v2, p1, v0}, LFb/a;->g(J[BI)V

    .line 33
    .line 34
    .line 35
    add-int/lit8 v0, p2, 0xc

    .line 36
    .line 37
    add-int/lit8 v3, p2, 0xe

    .line 38
    .line 39
    iget-object v4, p0, LDb/c;->V1:[B

    .line 40
    .line 41
    if-eqz v4, :cond_0

    .line 42
    .line 43
    array-length v1, v4

    .line 44
    int-to-long v1, v1

    .line 45
    :cond_0
    invoke-static {v1, v2, p1, v3}, LFb/a;->f(J[BI)V

    .line 46
    .line 47
    .line 48
    add-int/lit8 v1, p2, 0x10

    .line 49
    .line 50
    iget-wide v2, p0, LDb/c;->h2:J

    .line 51
    .line 52
    invoke-static {v2, v3, p1, v1}, LFb/a;->h(J[BI)V

    .line 53
    .line 54
    .line 55
    add-int/lit8 v1, p2, 0x18

    .line 56
    .line 57
    invoke-virtual {p0}, Lvb/b;->A0()I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    sub-int v2, v1, v2

    .line 62
    .line 63
    int-to-long v2, v2

    .line 64
    invoke-static {v2, v3, p1, v0}, LFb/a;->f(J[BI)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, v1}, Lvb/b;->L0(I)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    add-int/2addr v1, v0

    .line 72
    iget-object v0, p0, LDb/c;->V1:[B

    .line 73
    .line 74
    if-eqz v0, :cond_1

    .line 75
    .line 76
    const/4 v2, 0x0

    .line 77
    array-length v3, v0

    .line 78
    invoke-static {v0, v2, p1, v1, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, LDb/c;->V1:[B

    .line 82
    .line 83
    array-length p1, p1

    .line 84
    add-int/2addr v1, p1

    .line 85
    :cond_1
    sub-int/2addr v1, p2

    .line 86
    return v1
.end method

.method public bridge synthetic Y0(Ldb/d;Lvb/c;)Lvb/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LDb/c;->e1(Ldb/d;Lvb/c;)LDb/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e1(Ldb/d;Lvb/c;)LDb/d;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Lvb/c<",
            "LDb/d;",
            ">;)",
            "LDb/d;"
        }
    .end annotation

    .line 1
    new-instance p2, LDb/d;

    .line 2
    .line 3
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p2, p1}, LDb/d;-><init>(Ldb/i;)V

    .line 8
    .line 9
    .line 10
    return-object p2
.end method

.method public f1(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LDb/c;->g2:Z

    .line 2
    .line 3
    return-void
.end method

.method public p0(Lvb/b;)Z
    .locals 2

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    invoke-virtual {p1, v0, v1}, Lvb/b;->P(J)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lvb/b;->p0(Lvb/b;)Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, LDb/c;->V1:[B

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    array-length v0, v0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    add-int/lit8 v0, v0, 0x58

    .line 9
    .line 10
    invoke-static {v0}, Lvb/b;->U0(I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    return v0
.end method
