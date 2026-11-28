.class public abstract Lvb/c;
.super Lvb/b;
.source "SourceFile"

# interfaces
.implements Llb/c;
.implements Llb/f;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lvb/d;",
        ">",
        "Lvb/b;",
        "Llb/c;",
        "Llb/f<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public I1:Lvb/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public T1:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Ldb/i;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lvb/b;-><init>(Ldb/i;)V

    return-void
.end method

.method public constructor <init>(Ldb/i;I)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lvb/b;-><init>(Ldb/i;I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic C0()Lvb/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lvb/c;->Z0()Lvb/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public E0()Lvb/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lvb/c;->I1:Lvb/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public J()Llb/c;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lvb/c;->Z0()Lvb/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {p0, v1}, Lvb/c;->c1(Lvb/c;)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x4

    .line 12
    invoke-virtual {v0, v1}, Lvb/b;->q0(I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-object v0
.end method

.method public bridge synthetic K()Llb/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lvb/c;->a1()Lvb/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic R(Ldb/d;)Llb/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lvb/c;->b1(Ldb/d;)Lvb/d;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public abstract Y0(Ldb/d;Lvb/c;)Lvb/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Lvb/c<",
            "TT;>;)TT;"
        }
    .end annotation
.end method

.method public Z0()Lvb/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lvb/c<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lvb/b;->C0()Lvb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lvb/c;

    .line 6
    .line 7
    return-object v0
.end method

.method public a0()Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Lvb/b;->s0()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long v4, v0, v2

    .line 8
    .line 9
    if-eqz v4, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public a1()Lvb/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lvb/c<",
            "TT;>;"
        }
    .end annotation

    .line 1
    return-object p0
.end method

.method public final b0()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lvb/c;->T1:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public b1(Ldb/d;)Lvb/d;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            ")TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p0}, Lvb/c;->Y0(Ldb/d;Lvb/c;)Lvb/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    invoke-virtual {p0}, Lvb/b;->w0()Lvb/i;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Lvb/b;->Y(Llb/i;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lvb/c;->g0(Llb/d;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lvb/c;->Z0()Lvb/c;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    instance-of v2, v1, Lvb/c;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    invoke-virtual {v1, p1}, Lvb/c;->b1(Ldb/d;)Lvb/d;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {v0, p1}, Lvb/b;->R0(Lvb/b;)V

    .line 32
    .line 33
    .line 34
    :cond_1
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

.method public c1(Lvb/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lvb/c<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lvb/b;->R0(Lvb/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public d0(Llb/c;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lvb/b;->t0()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Ldb/i;->P(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Lvb/b;->t0()Ldb/i;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-interface {v0, p1}, Ldb/i;->P(Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    const/4 p1, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 p1, 0x0

    .line 40
    :goto_0
    return p1
.end method

.method public final d1(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lvb/c;->T1:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public final g0(Llb/d;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    instance-of v0, p1, Lvb/b;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 9
    .line 10
    const-string v0, "Incompatible response"

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    throw p1

    .line 16
    :cond_1
    :goto_0
    check-cast p1, Lvb/d;

    .line 17
    .line 18
    iput-object p1, p0, Lvb/c;->I1:Lvb/d;

    .line 19
    .line 20
    return-void
.end method

.method public bridge synthetic getNext()LOb/c;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lvb/c;->Z0()Lvb/c;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getNext()Llb/c;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lvb/c;->Z0()Lvb/c;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getResponse()LOb/e;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lvb/c;->E0()Lvb/d;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getResponse()Llb/d;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lvb/c;->E0()Lvb/d;

    move-result-object v0

    return-object v0
.end method

.method public k([BI)I
    .locals 3

    .line 1
    invoke-super {p0, p1, p2}, Lvb/b;->k([BI)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-interface {p0}, Llb/c;->size()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0}, Lvb/b;->B0()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-ne p2, v0, :cond_0

    .line 14
    .line 15
    return p1

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const/4 v1, 0x2

    .line 27
    new-array v1, v1, [Ljava/lang/Object;

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    aput-object p2, v1, v2

    .line 31
    .line 32
    const/4 p2, 0x1

    .line 33
    aput-object v0, v1, p2

    .line 34
    .line 35
    const-string p2, "Wrong size calculation have %d expect %d"

    .line 36
    .line 37
    invoke-static {p2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p1
.end method

.method public l0()Llb/c;
    .locals 7

    .line 1
    new-instance v6, Lvb/e;

    .line 2
    .line 3
    invoke-virtual {p0}, Lvb/b;->t0()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, Lvb/b;->b()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    invoke-virtual {p0}, Lvb/b;->s0()J

    .line 12
    .line 13
    .line 14
    move-result-wide v4

    .line 15
    move-object v0, v6

    .line 16
    invoke-direct/range {v0 .. v5}, Lvb/e;-><init>(Ldb/i;JJ)V

    .line 17
    .line 18
    .line 19
    return-object v6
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
    const/4 v0, 0x0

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
