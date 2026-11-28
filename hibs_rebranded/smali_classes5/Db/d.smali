.class public LDb/d;
.super Lvb/d;
.source "SourceFile"


# static fields
.field public static final C2:I = 0x4

.field public static final x2:I = 0x1

.field public static final y2:I = 0x2


# instance fields
.field public p2:I

.field public q2:[B


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lvb/d;-><init>(Ldb/i;)V

    .line 2
    .line 3
    .line 4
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
    const v1, -0x3fffffea    # -2.0000052f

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
    .locals 6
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
    add-int/lit8 v0, p2, 0x2

    .line 10
    .line 11
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, LDb/d;->p2:I

    .line 16
    .line 17
    add-int/lit8 v0, p2, 0x4

    .line 18
    .line 19
    invoke-static {p1, v0}, LFb/a;->a([BI)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    add-int/lit8 v1, p2, 0x6

    .line 24
    .line 25
    invoke-static {p1, v1}, LFb/a;->a([BI)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    add-int/lit8 v2, p2, 0x8

    .line 30
    .line 31
    invoke-virtual {p0}, Lvb/b;->A0()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    add-int/2addr v3, v0

    .line 36
    sub-int v3, v2, v3

    .line 37
    .line 38
    new-array v4, v1, [B

    .line 39
    .line 40
    iput-object v4, p0, LDb/d;->q2:[B

    .line 41
    .line 42
    invoke-virtual {p0}, Lvb/b;->A0()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    add-int/2addr v4, v0

    .line 47
    iget-object v0, p0, LDb/d;->q2:[B

    .line 48
    .line 49
    const/4 v5, 0x0

    .line 50
    invoke-static {p1, v4, v0, v5, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 51
    .line 52
    .line 53
    add-int/2addr v2, v3

    .line 54
    add-int/2addr v2, v1

    .line 55
    sub-int/2addr v2, p2

    .line 56
    return v2

    .line 57
    :cond_0
    new-instance p1, Llb/h;

    .line 58
    .line 59
    const-string p2, "Structure size != 9"

    .line 60
    .line 61
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p1
.end method

.method public V(Llb/c;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lvb/d;->n0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lvb/b;->F0()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-interface {p1, v0, v1}, Llb/b;->P(J)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-super {p0, p1}, Lvb/d;->V(Llb/c;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public W0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public b1()[B
    .locals 1

    .line 1
    iget-object v0, p0, LDb/d;->q2:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public c1()I
    .locals 1

    .line 1
    iget v0, p0, LDb/d;->p2:I

    .line 2
    .line 3
    return v0
.end method

.method public d1()Z
    .locals 1

    .line 1
    iget v0, p0, LDb/d;->p2:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x3

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method
