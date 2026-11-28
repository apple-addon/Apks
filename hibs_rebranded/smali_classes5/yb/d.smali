.class public Lyb/d;
.super Lvb/d;
.source "SourceFile"


# static fields
.field public static final C2:I = 0x50


# instance fields
.field public p2:I

.field public q2:I

.field public x2:[B

.field public y2:I


# direct methods
.method public constructor <init>(Ldb/i;[BI)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lvb/d;-><init>(Ldb/i;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lyb/d;->x2:[B

    .line 5
    .line 6
    iput p3, p0, Lyb/d;->y2:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public J0()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lvb/b;->G0()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, -0x7ffffffb

    .line 6
    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    invoke-super {p0}, Lvb/b;->J0()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    return v0
.end method

.method public M0([BI)I
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, LFb/a;->a([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x9

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Lvb/b;->N0([BI)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    const/16 v1, 0x11

    .line 15
    .line 16
    if-ne v0, v1, :cond_2

    .line 17
    .line 18
    add-int/lit8 v0, p2, 0x2

    .line 19
    .line 20
    aget-byte v0, p1, v0

    .line 21
    .line 22
    int-to-short v0, v0

    .line 23
    add-int/lit8 v1, p2, 0x4

    .line 24
    .line 25
    invoke-static {p1, v1}, LFb/a;->b([BI)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    iput v1, p0, Lyb/d;->q2:I

    .line 30
    .line 31
    add-int/lit8 v1, p2, 0x8

    .line 32
    .line 33
    invoke-static {p1, v1}, LFb/a;->b([BI)I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    iput v1, p0, Lyb/d;->p2:I

    .line 38
    .line 39
    add-int/lit8 v1, p2, 0x10

    .line 40
    .line 41
    invoke-virtual {p0}, Lvb/b;->A0()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    add-int/2addr v2, v0

    .line 46
    iget v0, p0, Lyb/d;->q2:I

    .line 47
    .line 48
    iget v3, p0, Lyb/d;->y2:I

    .line 49
    .line 50
    add-int v4, v0, v3

    .line 51
    .line 52
    iget-object v5, p0, Lyb/d;->x2:[B

    .line 53
    .line 54
    array-length v6, v5

    .line 55
    if-gt v4, v6, :cond_1

    .line 56
    .line 57
    invoke-static {p1, v2, v5, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 58
    .line 59
    .line 60
    iget p1, p0, Lyb/d;->q2:I

    .line 61
    .line 62
    add-int/2addr v2, p1

    .line 63
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    sub-int/2addr p1, p2

    .line 68
    return p1

    .line 69
    :cond_1
    new-instance p1, Llb/h;

    .line 70
    .line 71
    const-string p2, "Buffer to small for read response"

    .line 72
    .line 73
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p1

    .line 77
    :cond_2
    new-instance p1, Llb/h;

    .line 78
    .line 79
    const-string p2, "Expected structureSize = 17"

    .line 80
    .line 81
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p1
.end method

.method public W0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public b1()I
    .locals 1

    .line 1
    iget v0, p0, Lyb/d;->q2:I

    .line 2
    .line 3
    return v0
.end method

.method public c1()I
    .locals 1

    .line 1
    iget v0, p0, Lyb/d;->p2:I

    .line 2
    .line 3
    return v0
.end method
