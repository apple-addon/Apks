.class public Lyb/c;
.super Lvb/c;
.source "SourceFile"

# interfaces
.implements Lvb/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvb/c<",
        "Lyb/d;",
        ">;",
        "Lvb/a;"
    }
.end annotation


# static fields
.field public static V2:B = 0x1t

.field public static V3:I = 0x2

.field public static h3:I = 0x0

.field public static q3:I = 0x1


# instance fields
.field public C2:I

.field public I2:I

.field public V1:[B

.field public final b2:[B

.field public final g2:I

.field public h2:B

.field public p2:B

.field public q2:I

.field public x2:J

.field public y2:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Ldb/i;[B[BI)V
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, Lvb/c;-><init>(Ldb/i;I)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lyb/c;->V1:[B

    .line 7
    .line 8
    iput-object p3, p0, Lyb/c;->b2:[B

    .line 9
    .line 10
    iput p4, p0, Lyb/c;->g2:I

    .line 11
    .line 12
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
    const-wide/16 v0, 0x31

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 4
    .line 5
    .line 6
    add-int/lit8 v0, p2, 0x2

    .line 7
    .line 8
    iget-byte v1, p0, Lyb/c;->h2:B

    .line 9
    .line 10
    aput-byte v1, p1, v0

    .line 11
    .line 12
    add-int/lit8 v0, p2, 0x3

    .line 13
    .line 14
    iget-byte v1, p0, Lyb/c;->p2:B

    .line 15
    .line 16
    aput-byte v1, p1, v0

    .line 17
    .line 18
    add-int/lit8 v0, p2, 0x4

    .line 19
    .line 20
    iget v1, p0, Lyb/c;->q2:I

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
    iget-wide v1, p0, Lyb/c;->x2:J

    .line 29
    .line 30
    invoke-static {v1, v2, p1, v0}, LFb/a;->h(J[BI)V

    .line 31
    .line 32
    .line 33
    add-int/lit8 v0, p2, 0x10

    .line 34
    .line 35
    iget-object v1, p0, Lyb/c;->V1:[B

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    const/16 v3, 0x10

    .line 39
    .line 40
    invoke-static {v1, v2, p1, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 41
    .line 42
    .line 43
    add-int/lit8 v0, p2, 0x20

    .line 44
    .line 45
    iget v1, p0, Lyb/c;->y2:I

    .line 46
    .line 47
    int-to-long v3, v1

    .line 48
    invoke-static {v3, v4, p1, v0}, LFb/a;->g(J[BI)V

    .line 49
    .line 50
    .line 51
    add-int/lit8 v0, p2, 0x24

    .line 52
    .line 53
    iget v1, p0, Lyb/c;->C2:I

    .line 54
    .line 55
    int-to-long v3, v1

    .line 56
    invoke-static {v3, v4, p1, v0}, LFb/a;->g(J[BI)V

    .line 57
    .line 58
    .line 59
    add-int/lit8 v0, p2, 0x28

    .line 60
    .line 61
    iget v1, p0, Lyb/c;->I2:I

    .line 62
    .line 63
    int-to-long v3, v1

    .line 64
    invoke-static {v3, v4, p1, v0}, LFb/a;->g(J[BI)V

    .line 65
    .line 66
    .line 67
    add-int/lit8 v0, p2, 0x2c

    .line 68
    .line 69
    const-wide/16 v3, 0x0

    .line 70
    .line 71
    invoke-static {v3, v4, p1, v0}, LFb/a;->f(J[BI)V

    .line 72
    .line 73
    .line 74
    add-int/lit8 v0, p2, 0x2e

    .line 75
    .line 76
    invoke-static {v3, v4, p1, v0}, LFb/a;->f(J[BI)V

    .line 77
    .line 78
    .line 79
    add-int/lit8 v0, p2, 0x30

    .line 80
    .line 81
    aput-byte v2, p1, v0

    .line 82
    .line 83
    add-int/lit8 p1, p2, 0x31

    .line 84
    .line 85
    sub-int/2addr p1, p2

    .line 86
    return p1
.end method

.method public bridge synthetic Y0(Ldb/d;Lvb/c;)Lvb/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lyb/c;->e1(Ldb/d;Lvb/c;)Lyb/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e1(Ldb/d;Lvb/c;)Lyb/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Lvb/c<",
            "Lyb/d;",
            ">;)",
            "Lyb/d;"
        }
    .end annotation

    .line 1
    new-instance p2, Lyb/d;

    .line 2
    .line 3
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lyb/c;->b2:[B

    .line 8
    .line 9
    iget v1, p0, Lyb/c;->g2:I

    .line 10
    .line 11
    invoke-direct {p2, p1, v0, v1}, Lyb/d;-><init>(Ldb/i;[BI)V

    .line 12
    .line 13
    .line 14
    return-object p2
.end method

.method public f1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lyb/c;->y2:I

    .line 2
    .line 3
    return-void
.end method

.method public g1(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lyb/c;->x2:J

    .line 2
    .line 3
    return-void
.end method

.method public h1(B)V
    .locals 0

    .line 1
    iput-byte p1, p0, Lyb/c;->h2:B

    .line 2
    .line 3
    return-void
.end method

.method public i1(B)V
    .locals 0

    .line 1
    iput-byte p1, p0, Lyb/c;->p2:B

    .line 2
    .line 3
    return-void
.end method

.method public j1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lyb/c;->q2:I

    .line 2
    .line 3
    return-void
.end method

.method public k1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lyb/c;->I2:I

    .line 2
    .line 3
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    const/16 v0, 0x71

    .line 2
    .line 3
    invoke-static {v0}, Lvb/b;->U0(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public t([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lyb/c;->V1:[B

    .line 2
    .line 3
    return-void
.end method
