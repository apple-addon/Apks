.class public Lyb/e;
.super Lvb/c;
.source "SourceFile"

# interfaces
.implements Lvb/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvb/c<",
        "Lyb/f;",
        ">;",
        "Lvb/a;"
    }
.end annotation


# static fields
.field public static final C2:I = 0x70


# instance fields
.field public V1:[B

.field public b2:I

.field public g2:I

.field public h2:[B

.field public p2:J

.field public q2:I

.field public x2:I

.field public y2:I


# direct methods
.method public constructor <init>(Ldb/i;[B)V
    .locals 1

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, Lvb/c;-><init>(Ldb/i;I)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lyb/e;->h2:[B

    .line 7
    .line 8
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
    const-wide/16 v0, 0x31

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    add-int/lit8 v1, p2, 0x2

    .line 8
    .line 9
    add-int/lit8 v2, p2, 0x4

    .line 10
    .line 11
    iget v3, p0, Lyb/e;->g2:I

    .line 12
    .line 13
    int-to-long v3, v3

    .line 14
    invoke-static {v3, v4, p1, v2}, LFb/a;->g(J[BI)V

    .line 15
    .line 16
    .line 17
    add-int/lit8 v2, p2, 0x8

    .line 18
    .line 19
    iget-wide v3, p0, Lyb/e;->p2:J

    .line 20
    .line 21
    invoke-static {v3, v4, p1, v2}, LFb/a;->h(J[BI)V

    .line 22
    .line 23
    .line 24
    const/16 v2, 0x10

    .line 25
    .line 26
    add-int/lit8 v3, p2, 0x10

    .line 27
    .line 28
    iget-object v4, p0, Lyb/e;->h2:[B

    .line 29
    .line 30
    const/4 v5, 0x0

    .line 31
    invoke-static {v4, v5, p1, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v2, p2, 0x20

    .line 35
    .line 36
    iget v3, p0, Lyb/e;->q2:I

    .line 37
    .line 38
    int-to-long v3, v3

    .line 39
    invoke-static {v3, v4, p1, v2}, LFb/a;->g(J[BI)V

    .line 40
    .line 41
    .line 42
    add-int/lit8 v2, p2, 0x24

    .line 43
    .line 44
    iget v3, p0, Lyb/e;->x2:I

    .line 45
    .line 46
    int-to-long v3, v3

    .line 47
    invoke-static {v3, v4, p1, v2}, LFb/a;->g(J[BI)V

    .line 48
    .line 49
    .line 50
    add-int/lit8 v2, p2, 0x28

    .line 51
    .line 52
    const-wide/16 v3, 0x0

    .line 53
    .line 54
    invoke-static {v3, v4, p1, v2}, LFb/a;->f(J[BI)V

    .line 55
    .line 56
    .line 57
    add-int/lit8 v2, p2, 0x2a

    .line 58
    .line 59
    invoke-static {v3, v4, p1, v2}, LFb/a;->f(J[BI)V

    .line 60
    .line 61
    .line 62
    add-int/lit8 v2, p2, 0x2c

    .line 63
    .line 64
    iget v3, p0, Lyb/e;->y2:I

    .line 65
    .line 66
    int-to-long v3, v3

    .line 67
    invoke-static {v3, v4, p1, v2}, LFb/a;->g(J[BI)V

    .line 68
    .line 69
    .line 70
    add-int/lit8 v2, p2, 0x30

    .line 71
    .line 72
    invoke-virtual {p0}, Lvb/b;->A0()I

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    sub-int v3, v2, v3

    .line 77
    .line 78
    int-to-long v3, v3

    .line 79
    invoke-static {v3, v4, p1, v1}, LFb/a;->f(J[BI)V

    .line 80
    .line 81
    .line 82
    iget v1, p0, Lyb/e;->g2:I

    .line 83
    .line 84
    add-int v3, v2, v1

    .line 85
    .line 86
    array-length v4, p1

    .line 87
    if-gt v3, v4, :cond_0

    .line 88
    .line 89
    iget-object v0, p0, Lyb/e;->V1:[B

    .line 90
    .line 91
    iget v3, p0, Lyb/e;->b2:I

    .line 92
    .line 93
    invoke-static {v0, v3, p1, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 94
    .line 95
    .line 96
    iget p1, p0, Lyb/e;->g2:I

    .line 97
    .line 98
    add-int/2addr v2, p1

    .line 99
    sub-int/2addr v2, p2

    .line 100
    return v2

    .line 101
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 102
    .line 103
    array-length p1, p1

    .line 104
    sub-int/2addr p1, v2

    .line 105
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    iget v1, p0, Lyb/e;->g2:I

    .line 110
    .line 111
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    new-array v0, v0, [Ljava/lang/Object;

    .line 116
    .line 117
    aput-object p1, v0, v5

    .line 118
    .line 119
    const/4 p1, 0x1

    .line 120
    aput-object v1, v0, p1

    .line 121
    .line 122
    const-string p1, "Data exceeds buffer size ( remain buffer: %d data length: %d)"

    .line 123
    .line 124
    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    throw p2
.end method

.method public bridge synthetic Y0(Ldb/d;Lvb/c;)Lvb/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lyb/e;->e1(Ldb/d;Lvb/c;)Lyb/f;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e1(Ldb/d;Lvb/c;)Lyb/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Lvb/c<",
            "Lyb/f;",
            ">;)",
            "Lyb/f;"
        }
    .end annotation

    .line 1
    new-instance p2, Lyb/f;

    .line 2
    .line 3
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p2, p1}, Lyb/f;-><init>(Ldb/i;)V

    .line 8
    .line 9
    .line 10
    return-object p2
.end method

.method public f1([BII)V
    .locals 0

    .line 1
    iput-object p1, p0, Lyb/e;->V1:[B

    .line 2
    .line 3
    iput p2, p0, Lyb/e;->b2:I

    .line 4
    .line 5
    iput p3, p0, Lyb/e;->g2:I

    .line 6
    .line 7
    return-void
.end method

.method public g1(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lyb/e;->p2:J

    .line 2
    .line 3
    return-void
.end method

.method public h1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lyb/e;->x2:I

    .line 2
    .line 3
    return-void
.end method

.method public i1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lyb/e;->y2:I

    .line 2
    .line 3
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    iget v0, p0, Lyb/e;->g2:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x70

    .line 4
    .line 5
    invoke-static {v0}, Lvb/b;->U0(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public t([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lyb/e;->h2:[B

    .line 2
    .line 3
    return-void
.end method
