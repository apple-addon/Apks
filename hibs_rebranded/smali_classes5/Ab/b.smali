.class public LAb/b;
.super Lvb/c;
.source "SourceFile"

# interfaces
.implements Lvb/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvb/c<",
        "LAb/c;",
        ">;",
        "Lvb/a;"
    }
.end annotation


# instance fields
.field public V1:I

.field public b2:I

.field public g2:[B

.field public final h2:[LAb/a;


# direct methods
.method public constructor <init>(Ldb/i;[B[LAb/a;)V
    .locals 1

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, Lvb/c;-><init>(Ldb/i;I)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LAb/b;->g2:[B

    .line 7
    .line 8
    iput-object p3, p0, LAb/b;->h2:[LAb/a;

    .line 9
    .line 10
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
    const-wide/16 v0, 0x30

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LAb/b;->h2:[LAb/a;

    .line 7
    .line 8
    array-length v0, v0

    .line 9
    int-to-long v0, v0

    .line 10
    add-int/lit8 v2, p2, 0x2

    .line 11
    .line 12
    invoke-static {v0, v1, p1, v2}, LFb/a;->f(J[BI)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 v0, p2, 0x4

    .line 16
    .line 17
    iget v1, p0, LAb/b;->V1:I

    .line 18
    .line 19
    and-int/lit8 v1, v1, 0xf

    .line 20
    .line 21
    shl-int/lit8 v1, v1, 0x1c

    .line 22
    .line 23
    iget v2, p0, LAb/b;->b2:I

    .line 24
    .line 25
    const v3, 0xfffffff

    .line 26
    .line 27
    .line 28
    and-int/2addr v2, v3

    .line 29
    or-int/2addr v1, v2

    .line 30
    int-to-long v1, v1

    .line 31
    invoke-static {v1, v2, p1, v0}, LFb/a;->g(J[BI)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v0, p2, 0x8

    .line 35
    .line 36
    iget-object v1, p0, LAb/b;->g2:[B

    .line 37
    .line 38
    const/16 v2, 0x10

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    invoke-static {v1, v3, p1, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 42
    .line 43
    .line 44
    add-int/lit8 v0, p2, 0x18

    .line 45
    .line 46
    iget-object v1, p0, LAb/b;->h2:[LAb/a;

    .line 47
    .line 48
    array-length v2, v1

    .line 49
    :goto_0
    if-ge v3, v2, :cond_0

    .line 50
    .line 51
    aget-object v4, v1, v3

    .line 52
    .line 53
    invoke-virtual {v4, p1, v0}, LAb/a;->k([BI)I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    add-int/2addr v0, v4

    .line 58
    add-int/lit8 v3, v3, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    sub-int/2addr v0, p2

    .line 62
    return v0
.end method

.method public bridge synthetic Y0(Ldb/d;Lvb/c;)Lvb/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LAb/b;->e1(Ldb/d;Lvb/c;)LAb/c;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e1(Ldb/d;Lvb/c;)LAb/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Lvb/c<",
            "LAb/c;",
            ">;)",
            "LAb/c;"
        }
    .end annotation

    .line 1
    new-instance p2, LAb/c;

    .line 2
    .line 3
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p2, p1}, LAb/c;-><init>(Ldb/i;)V

    .line 8
    .line 9
    .line 10
    return-object p2
.end method

.method public size()I
    .locals 5

    .line 1
    iget-object v0, p0, LAb/b;->h2:[LAb/a;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/16 v2, 0x58

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    :goto_0
    if-ge v3, v1, :cond_0

    .line 8
    .line 9
    aget-object v4, v0, v3

    .line 10
    .line 11
    invoke-virtual {v4}, LAb/a;->size()I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    add-int/2addr v2, v4

    .line 16
    add-int/lit8 v3, v3, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-static {v2}, Lvb/b;->U0(I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    return v0
.end method

.method public t([B)V
    .locals 0

    .line 1
    iput-object p1, p0, LAb/b;->g2:[B

    .line 2
    .line 3
    return-void
.end method
