.class public Lqb/v;
.super Lpb/c;
.source "SourceFile"


# instance fields
.field public V2:I

.field public h3:I

.field public q3:J


# direct methods
.method public constructor <init>(Ldb/i;I)V
    .locals 1

    .line 1
    const/16 v0, 0x12

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, Lpb/c;-><init>(Ldb/i;B)V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lqb/v;->V2:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public D0([BI)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public F0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public T0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public V0([BI)I
    .locals 3

    .line 1
    iget v0, p0, Lqb/v;->V2:I

    .line 2
    .line 3
    int-to-long v0, v0

    .line 4
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 5
    .line 6
    .line 7
    add-int/lit8 v0, p2, 0x2

    .line 8
    .line 9
    iget v1, p0, Lqb/v;->h3:I

    .line 10
    .line 11
    int-to-long v1, v1

    .line 12
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 v0, p2, 0x4

    .line 16
    .line 17
    iget-wide v1, p0, Lqb/v;->q3:J

    .line 18
    .line 19
    invoke-static {v1, v2, p1, v0}, LFb/a;->g(J[BI)V

    .line 20
    .line 21
    .line 22
    add-int/lit8 p1, p2, 0x8

    .line 23
    .line 24
    sub-int/2addr p1, p2

    .line 25
    return p1
.end method

.method public Y0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lqb/v;->V2:I

    .line 2
    .line 3
    return-void
.end method

.method public final Z0(I)V
    .locals 0

    .line 1
    iput p1, p0, Lqb/v;->h3:I

    .line 2
    .line 3
    return-void
.end method

.method public final a1(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lqb/v;->q3:J

    .line 2
    .line 3
    return-void
.end method
