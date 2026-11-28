.class public Lׅ/p62;
.super Lׅ/q62;
.source "_"


# instance fields
.field public final M:I

.field public final N:I

.field public final Q:I

.field public R:Lׅ/s51;

.field public S:Z


# direct methods
.method public constructor <init>(ILׅ/xk;IIIFILׅ/s51;I)V
    .locals 7

    .line 1
    move-object v0, p0

    .line 2
    move v1, p1

    .line 3
    move-object v2, p2

    .line 4
    move v3, p3

    .line 5
    move v4, p4

    .line 6
    move v6, p5

    .line 7
    move v5, p6

    .line 8
    invoke-direct/range {v0 .. v6}, Lׅ/q62;-><init>(ILׅ/xk;IIFI)V

    .line 9
    .line 10
    .line 11
    iput p7, p0, Lׅ/p62;->M:I

    .line 12
    .line 13
    const/16 p1, -0x67

    .line 14
    .line 15
    iput p1, p0, Lׅ/p62;->N:I

    .line 16
    .line 17
    move/from16 p1, p9

    .line 18
    .line 19
    iput p1, p0, Lׅ/p62;->Q:I

    .line 20
    .line 21
    invoke-virtual {p0, p8}, Lׅ/p62;->g0(Lׅ/s51;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final L()I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/p62;->R:Lׅ/s51;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/k0;->O:Lׅ/xk;

    .line 6
    .line 7
    iget v1, p0, Lׅ/p62;->M:I

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Lׅ/xk;->В(Lׅ/k0;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    add-int/2addr v0, v1

    .line 16
    return v0

    .line 17
    :cond_0
    return v1

    .line 18
    :cond_1
    invoke-super {p0}, Lׅ/k0;->L()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    return v0
.end method

.method public final c0(Lׅ/ej0;Lׅ/xk;IIII)Z
    .locals 8

    .line 1
    move-object v2, p2

    .line 2
    iget-object p2, p0, Lׅ/p62;->R:Lׅ/s51;

    .line 3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    iget v7, p0, Lׅ/p62;->M:I

    .line 7
    .line 8
    sub-int v6, p6, v7

    .line 9
    .line 10
    move-object v0, p0

    .line 11
    move-object v1, p1

    .line 12
    move v3, p3

    .line 13
    move v4, p4

    .line 14
    move v5, p5

    .line 15
    invoke-super/range {v0 .. v6}, Lׅ/k0;->c0(Lׅ/ej0;Lׅ/xk;IIII)Z

    .line 16
    .line 17
    .line 18
    iget p1, v0, Lׅ/p62;->N:I

    .line 19
    .line 20
    invoke-virtual {v1, p0, p2, p1}, Lׅ/ej0;->Р(Lׅ/aj0;Lׅ/s51;I)Z

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2, v3}, Lׅ/s51;->B(I)Lׅ/bj0;

    .line 24
    .line 25
    .line 26
    move-result-object p5

    .line 27
    add-int p1, v5, v6

    .line 28
    .line 29
    iget p3, v0, Lׅ/k0;->C:I

    .line 30
    .line 31
    invoke-virtual {p0, p5, p1, v7, p3}, Lׅ/n62;->Y(Lׅ/bj0;III)V

    .line 32
    .line 33
    .line 34
    iget p3, p2, Lׅ/s51;->В:I

    .line 35
    .line 36
    iget p6, v0, Lׅ/p62;->Q:I

    .line 37
    .line 38
    move-object p1, v0

    .line 39
    invoke-virtual/range {p1 .. p6}, Lׅ/q62;->W(Lׅ/s51;IILׅ/bj0;I)V

    .line 40
    .line 41
    .line 42
    const/4 p1, 0x1

    .line 43
    return p1

    .line 44
    :cond_0
    move-object v0, p0

    .line 45
    move-object v1, p1

    .line 46
    move v3, p3

    .line 47
    move v4, p4

    .line 48
    move v5, p5

    .line 49
    move v6, p6

    .line 50
    invoke-super/range {v0 .. v6}, Lׅ/k0;->c0(Lׅ/ej0;Lׅ/xk;IIII)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    return p1
.end method

.method public final g0(Lׅ/s51;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/p62;->R:Lׅ/s51;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/k0;->a:Lׅ/bx;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-virtual {v1, v0, v2}, Lׅ/bx;->X(Ljava/lang/Object;Z)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lׅ/s51;->Х()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iput-object p1, p0, Lׅ/p62;->R:Lׅ/s51;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
.end method

.method public final l(IZ)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lׅ/n62;->l(IZ)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lׅ/p62;->S:Z

    .line 6
    .line 7
    return-void
.end method

.method public final n(IZZ)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lׅ/n62;->n(IZZ)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lׅ/p62;->S:Z

    .line 6
    .line 7
    return-void
.end method

.method public final z(Lׅ/ej0;Lׅ/xk;IIIZ)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p6}, Lׅ/n62;->z(Lׅ/ej0;Lׅ/xk;IIIZ)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    iget-object p2, p1, Lׅ/p62;->R:Lׅ/s51;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    if-nez p6, :cond_0

    .line 10
    .line 11
    iget-boolean p3, p1, Lׅ/p62;->S:Z

    .line 12
    .line 13
    if-nez p3, :cond_0

    .line 14
    .line 15
    const/4 p3, 0x1

    .line 16
    invoke-virtual {p2, p3}, Lׅ/s51;->х(Z)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
