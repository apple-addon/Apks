.class public Lxb/a;
.super Lvb/c;
.source "SourceFile"

# interfaces
.implements Lvb/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvb/c<",
        "Lxb/b;",
        ">;",
        "Lvb/a;"
    }
.end annotation


# static fields
.field public static final C2:B = 0x3t

.field public static final I2:B = 0xct

.field public static final V2:B = 0x24t

.field public static final V3:B = 0x2t

.field public static final b4:B = 0x4t

.field public static final h3:B = 0x26t

.field public static final h4:B = 0x10t

.field public static final q3:B = 0x1t

.field public static final x2:B = 0x1t

.field public static final y2:B = 0x2t


# instance fields
.field public V1:B

.field public b2:B

.field public g2:I

.field public h2:[B

.field public p2:I

.field public q2:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 1

    .line 6
    sget-object v0, Lvb/f;->u:[B

    invoke-direct {p0, p1, v0}, Lxb/a;-><init>(Ldb/i;[B)V

    return-void
.end method

.method public constructor <init>(Ldb/i;[B)V
    .locals 1

    .line 1
    const/16 v0, 0xe

    .line 2
    invoke-direct {p0, p1, v0}, Lvb/c;-><init>(Ldb/i;I)V

    const/4 v0, 0x3

    .line 3
    iput-byte v0, p0, Lxb/a;->V1:B

    .line 4
    invoke-interface {p1}, Ldb/i;->q()I

    move-result v0

    invoke-interface {p1}, Ldb/i;->u0()I

    move-result p1

    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    add-int/lit8 p1, p1, -0x48

    and-int/lit8 p1, p1, -0x8

    iput p1, p0, Lxb/a;->p2:I

    .line 5
    iput-object p2, p0, Lxb/a;->h2:[B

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
    .locals 7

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
    iget-byte v1, p0, Lxb/a;->V1:B

    .line 9
    .line 10
    aput-byte v1, p1, v0

    .line 11
    .line 12
    add-int/lit8 v0, p2, 0x3

    .line 13
    .line 14
    iget-byte v1, p0, Lxb/a;->b2:B

    .line 15
    .line 16
    aput-byte v1, p1, v0

    .line 17
    .line 18
    add-int/lit8 v0, p2, 0x4

    .line 19
    .line 20
    iget v1, p0, Lxb/a;->g2:I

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
    iget-object v1, p0, Lxb/a;->h2:[B

    .line 29
    .line 30
    const/16 v2, 0x10

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-static {v1, v3, p1, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 34
    .line 35
    .line 36
    add-int/lit8 v0, p2, 0x18

    .line 37
    .line 38
    add-int/lit8 v1, p2, 0x1a

    .line 39
    .line 40
    add-int/lit8 v2, p2, 0x1c

    .line 41
    .line 42
    iget v4, p0, Lxb/a;->p2:I

    .line 43
    .line 44
    int-to-long v4, v4

    .line 45
    invoke-static {v4, v5, p1, v2}, LFb/a;->g(J[BI)V

    .line 46
    .line 47
    .line 48
    add-int/lit8 v2, p2, 0x20

    .line 49
    .line 50
    iget-object v4, p0, Lxb/a;->q2:Ljava/lang/String;

    .line 51
    .line 52
    if-nez v4, :cond_0

    .line 53
    .line 54
    const-wide/16 v3, 0x0

    .line 55
    .line 56
    invoke-static {v3, v4, p1, v0}, LFb/a;->f(J[BI)V

    .line 57
    .line 58
    .line 59
    invoke-static {v3, v4, p1, v1}, LFb/a;->f(J[BI)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    sget-object v5, Ljava/nio/charset/StandardCharsets;->UTF_16LE:Ljava/nio/charset/Charset;

    .line 64
    .line 65
    invoke-virtual {v4, v5}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-virtual {p0}, Lvb/b;->A0()I

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    sub-int v5, v2, v5

    .line 74
    .line 75
    int-to-long v5, v5

    .line 76
    invoke-static {v5, v6, p1, v0}, LFb/a;->f(J[BI)V

    .line 77
    .line 78
    .line 79
    array-length v0, v4

    .line 80
    int-to-long v5, v0

    .line 81
    invoke-static {v5, v6, p1, v1}, LFb/a;->f(J[BI)V

    .line 82
    .line 83
    .line 84
    array-length v0, v4

    .line 85
    invoke-static {v4, v3, p1, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 86
    .line 87
    .line 88
    array-length p1, v4

    .line 89
    add-int/2addr v2, p1

    .line 90
    :goto_0
    sub-int/2addr v2, p2

    .line 91
    return v2
.end method

.method public bridge synthetic Y0(Ldb/d;Lvb/c;)Lvb/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lxb/a;->e1(Ldb/d;Lvb/c;)Lxb/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e1(Ldb/d;Lvb/c;)Lxb/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Lvb/c<",
            "Lxb/b;",
            ">;)",
            "Lxb/b;"
        }
    .end annotation

    .line 1
    new-instance p2, Lxb/b;

    .line 2
    .line 3
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-byte v0, p0, Lxb/a;->V1:B

    .line 8
    .line 9
    invoke-direct {p2, p1, v0}, Lxb/b;-><init>(Ldb/i;B)V

    .line 10
    .line 11
    .line 12
    return-object p2
.end method

.method public f1(I)V
    .locals 0

    .line 1
    iput p1, p0, Lxb/a;->g2:I

    .line 2
    .line 3
    return-void
.end method

.method public g1(B)V
    .locals 0

    .line 1
    iput-byte p1, p0, Lxb/a;->V1:B

    .line 2
    .line 3
    return-void
.end method

.method public h1(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxb/a;->q2:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public i1(B)V
    .locals 0

    .line 1
    iput-byte p1, p0, Lxb/a;->b2:B

    .line 2
    .line 3
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lxb/a;->q2:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    mul-int/lit8 v0, v0, 0x2

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    add-int/lit8 v0, v0, 0x60

    .line 14
    .line 15
    invoke-static {v0}, Lvb/b;->U0(I)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0
.end method

.method public t([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxb/a;->h2:[B

    .line 2
    .line 3
    return-void
.end method
