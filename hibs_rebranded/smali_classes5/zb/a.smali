.class public Lzb/a;
.super Lvb/c;
.source "SourceFile"

# interfaces
.implements Lvb/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvb/c<",
        "Lzb/b;",
        ">;",
        "Lvb/a;"
    }
.end annotation


# static fields
.field public static final C2:I = 0x60194

.field public static final I2:I = 0x11400c

.field public static final I4:I = 0x1480f2

.field public static final R4:I = 0x1401d4

.field public static final R8:I = 0x601b0

.field public static final Sa:I = 0x140204

.field public static final Ta:I = 0x1

.field public static final V2:I = 0x110018

.field public static final V3:I = 0x144064

.field public static final b4:I = 0x140078

.field public static final ba:I = 0x98208

.field public static final h3:I = 0x11c017

.field public static final h4:I = 0x1441bb

.field public static final h5:I = 0x1401fc

.field public static final h6:I = 0x900a4

.field public static final q3:I = 0x1440f2


# instance fields
.field public V1:[B

.field public final b2:I

.field public final g2:[B

.field public h2:I

.field public p2:I

.field public q2:I

.field public x2:Ldb/p;

.field public y2:Ldb/p;


# direct methods
.method public constructor <init>(Ldb/i;I)V
    .locals 1

    .line 13
    sget-object v0, Lvb/f;->u:[B

    invoke-direct {p0, p1, p2, v0}, Lzb/a;-><init>(Ldb/i;I[B)V

    return-void
.end method

.method public constructor <init>(Ldb/i;I[B)V
    .locals 1

    .line 1
    const/16 v0, 0xb

    .line 2
    invoke-direct {p0, p1, v0}, Lvb/c;-><init>(Ldb/i;I)V

    .line 3
    iput p2, p0, Lzb/a;->b2:I

    .line 4
    iput-object p3, p0, Lzb/a;->V1:[B

    .line 5
    invoke-interface {p1}, Ldb/i;->g()I

    move-result p1

    and-int/lit8 p1, p1, -0x8

    iput p1, p0, Lzb/a;->h2:I

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lzb/a;->g2:[B

    return-void
.end method

.method public constructor <init>(Ldb/i;I[B[B)V
    .locals 1

    .line 7
    const/16 v0, 0xb

    .line 8
    invoke-direct {p0, p1, v0}, Lvb/c;-><init>(Ldb/i;I)V

    .line 9
    iput p2, p0, Lzb/a;->b2:I

    .line 10
    iput-object p3, p0, Lzb/a;->V1:[B

    .line 11
    iput-object p4, p0, Lzb/a;->g2:[B

    .line 12
    array-length p1, p4

    iput p1, p0, Lzb/a;->h2:I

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
    .locals 10

    .line 1
    const-wide/16 v0, 0x39

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 4
    .line 5
    .line 6
    add-int/lit8 v0, p2, 0x4

    .line 7
    .line 8
    iget v1, p0, Lzb/a;->b2:I

    .line 9
    .line 10
    int-to-long v1, v1

    .line 11
    invoke-static {v1, v2, p1, v0}, LFb/a;->g(J[BI)V

    .line 12
    .line 13
    .line 14
    add-int/lit8 v0, p2, 0x8

    .line 15
    .line 16
    iget-object v1, p0, Lzb/a;->V1:[B

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    const/16 v3, 0x10

    .line 20
    .line 21
    invoke-static {v1, v2, p1, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 22
    .line 23
    .line 24
    add-int/lit8 v0, p2, 0x18

    .line 25
    .line 26
    add-int/lit8 v1, p2, 0x1c

    .line 27
    .line 28
    add-int/lit8 v2, p2, 0x20

    .line 29
    .line 30
    iget v3, p0, Lzb/a;->p2:I

    .line 31
    .line 32
    int-to-long v3, v3

    .line 33
    invoke-static {v3, v4, p1, v2}, LFb/a;->g(J[BI)V

    .line 34
    .line 35
    .line 36
    add-int/lit8 v2, p2, 0x24

    .line 37
    .line 38
    add-int/lit8 v3, p2, 0x28

    .line 39
    .line 40
    add-int/lit8 v4, p2, 0x2c

    .line 41
    .line 42
    iget v5, p0, Lzb/a;->h2:I

    .line 43
    .line 44
    int-to-long v5, v5

    .line 45
    invoke-static {v5, v6, p1, v4}, LFb/a;->g(J[BI)V

    .line 46
    .line 47
    .line 48
    add-int/lit8 v4, p2, 0x30

    .line 49
    .line 50
    iget v5, p0, Lzb/a;->q2:I

    .line 51
    .line 52
    int-to-long v5, v5

    .line 53
    invoke-static {v5, v6, p1, v4}, LFb/a;->g(J[BI)V

    .line 54
    .line 55
    .line 56
    add-int/lit8 v4, p2, 0x38

    .line 57
    .line 58
    iget-object v5, p0, Lzb/a;->x2:Ldb/p;

    .line 59
    .line 60
    const-wide/16 v6, 0x0

    .line 61
    .line 62
    if-eqz v5, :cond_0

    .line 63
    .line 64
    invoke-virtual {p0}, Lvb/b;->A0()I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    sub-int v5, v4, v5

    .line 69
    .line 70
    int-to-long v8, v5

    .line 71
    invoke-static {v8, v9, p1, v0}, LFb/a;->g(J[BI)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, Lzb/a;->x2:Ldb/p;

    .line 75
    .line 76
    invoke-interface {v0, p1, v4}, Ldb/p;->k([BI)I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    int-to-long v8, v0

    .line 81
    invoke-static {v8, v9, p1, v1}, LFb/a;->g(J[BI)V

    .line 82
    .line 83
    .line 84
    add-int/2addr v4, v0

    .line 85
    goto :goto_0

    .line 86
    :cond_0
    invoke-static {v6, v7, p1, v0}, LFb/a;->g(J[BI)V

    .line 87
    .line 88
    .line 89
    invoke-static {v6, v7, p1, v1}, LFb/a;->g(J[BI)V

    .line 90
    .line 91
    .line 92
    :goto_0
    iget-object v0, p0, Lzb/a;->y2:Ldb/p;

    .line 93
    .line 94
    if-eqz v0, :cond_1

    .line 95
    .line 96
    invoke-virtual {p0}, Lvb/b;->A0()I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    sub-int v0, v4, v0

    .line 101
    .line 102
    int-to-long v0, v0

    .line 103
    invoke-static {v0, v1, p1, v2}, LFb/a;->g(J[BI)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Lzb/a;->y2:Ldb/p;

    .line 107
    .line 108
    invoke-interface {v0, p1, v4}, Ldb/p;->k([BI)I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    int-to-long v1, v0

    .line 113
    invoke-static {v1, v2, p1, v3}, LFb/a;->g(J[BI)V

    .line 114
    .line 115
    .line 116
    add-int/2addr v4, v0

    .line 117
    goto :goto_1

    .line 118
    :cond_1
    invoke-static {v6, v7, p1, v2}, LFb/a;->g(J[BI)V

    .line 119
    .line 120
    .line 121
    invoke-static {v6, v7, p1, v3}, LFb/a;->g(J[BI)V

    .line 122
    .line 123
    .line 124
    :goto_1
    sub-int/2addr v4, p2

    .line 125
    return v4
.end method

.method public bridge synthetic Y0(Ldb/d;Lvb/c;)Lvb/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lzb/a;->e1(Ldb/d;Lvb/c;)Lzb/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e1(Ldb/d;Lvb/c;)Lzb/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Lvb/c<",
            "Lzb/b;",
            ">;)",
            "Lzb/b;"
        }
    .end annotation

    .line 1
    new-instance p2, Lzb/b;

    .line 2
    .line 3
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lzb/a;->g2:[B

    .line 8
    .line 9
    iget v1, p0, Lzb/a;->b2:I

    .line 10
    .line 11
    invoke-direct {p2, p1, v0, v1}, Lzb/b;-><init>(Ldb/i;[BI)V

    .line 12
    .line 13
    .line 14
    return-object p2
.end method

.method public f1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lzb/a;->q2:I

    .line 2
    .line 3
    return-void
.end method

.method public g1(Ldb/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lzb/a;->x2:Ldb/p;

    .line 2
    .line 3
    return-void
.end method

.method public h1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lzb/a;->p2:I

    .line 2
    .line 3
    return-void
.end method

.method public i1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lzb/a;->h2:I

    .line 2
    .line 3
    return-void
.end method

.method public j1(Ldb/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lzb/a;->y2:Ldb/p;

    .line 2
    .line 3
    return-void
.end method

.method public size()I
    .locals 2

    .line 1
    iget-object v0, p0, Lzb/a;->x2:Ldb/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ldb/p;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v1, p0, Lzb/a;->y2:Ldb/p;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-interface {v1}, Ldb/p;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    add-int/2addr v0, v1

    .line 20
    :cond_1
    const/16 v1, 0x78

    .line 21
    .line 22
    add-int/2addr v1, v0

    .line 23
    invoke-static {v1}, Lvb/b;->U0(I)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    return v0
.end method

.method public t([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lzb/a;->V1:[B

    .line 2
    .line 3
    return-void
.end method
