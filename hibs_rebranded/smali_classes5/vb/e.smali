.class public Lvb/e;
.super Lvb/b;
.source "SourceFile"

# interfaces
.implements Llb/c;


# direct methods
.method public constructor <init>(Ldb/i;JJ)V
    .locals 1

    .line 1
    const/16 v0, 0xc

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, Lvb/b;-><init>(Ldb/i;I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p2, p3}, Lvb/b;->c(J)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p4, p5}, Lvb/b;->P0(J)V

    .line 10
    .line 11
    .line 12
    const-wide/16 p1, 0x0

    .line 13
    .line 14
    cmp-long p3, p4, p1

    .line 15
    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x2

    .line 19
    invoke-virtual {p0, p1}, Lvb/b;->o0(I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method


# virtual methods
.method public bridge synthetic C0()Lvb/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lvb/e;->Y0()Lvb/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public J()Llb/c;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public M0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public W0([BI)I
    .locals 2

    .line 1
    const-wide/16 v0, 0x4

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 4
    .line 5
    .line 6
    add-int/lit8 p1, p2, 0x4

    .line 7
    .line 8
    sub-int/2addr p1, p2

    .line 9
    return p1
.end method

.method public Y0()Lvb/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lvb/c<",
            "*>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public a0()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public b0()Ljava/lang/Integer;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public c0(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lvb/b;->T0(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public d0(Llb/c;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public bridge synthetic getNext()LOb/c;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lvb/e;->Y0()Lvb/c;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getNext()Llb/c;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lvb/e;->Y0()Lvb/c;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getResponse()LOb/e;
    .locals 1

    .line 1
    invoke-super {p0}, Lvb/b;->E0()Lvb/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public l0()Llb/c;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public o()I
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public p()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public s(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lvb/b;->Q0(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    const/16 v0, 0x44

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
