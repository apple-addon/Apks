.class public Lyb/f;
.super Lvb/d;
.source "SourceFile"


# instance fields
.field public p2:I

.field public q2:I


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
.method public M0([BI)I
    .locals 2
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
    const/16 v1, 0x11

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    add-int/lit8 v0, p2, 0x4

    .line 10
    .line 11
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, Lyb/f;->p2:I

    .line 16
    .line 17
    add-int/lit8 v0, p2, 0x8

    .line 18
    .line 19
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iput p1, p0, Lyb/f;->q2:I

    .line 24
    .line 25
    add-int/lit8 p1, p2, 0x10

    .line 26
    .line 27
    sub-int/2addr p1, p2

    .line 28
    return p1

    .line 29
    :cond_0
    new-instance p1, Llb/h;

    .line 30
    .line 31
    const-string p2, "Expected structureSize = 17"

    .line 32
    .line 33
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw p1
.end method

.method public W0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final b1()I
    .locals 1

    .line 1
    iget v0, p0, Lyb/f;->p2:I

    .line 2
    .line 3
    return v0
.end method

.method public final c1()I
    .locals 1

    .line 1
    iget v0, p0, Lyb/f;->q2:I

    .line 2
    .line 3
    return v0
.end method
