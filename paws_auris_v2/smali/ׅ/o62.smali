.class public final Lׅ/o62;
.super Lׅ/q62;
.source "_"

# interfaces
.implements Lׅ/ov;
.implements Lׅ/pv;


# instance fields
.field public final M:Lׅ/b0;

.field public N:Lׅ/dv0;


# direct methods
.method public constructor <init>(ILׅ/xk;IIFILׅ/b0;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lׅ/q62;-><init>(ILׅ/xk;IIFI)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    iput-object p7, p1, Lׅ/o62;->M:Lׅ/b0;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final X()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/o62;->N:Lׅ/dv0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final a0(Lׅ/bj0;IIIIIII)V
    .locals 0

    .line 1
    iget-object p2, p0, Lׅ/aj0;->A:Landroid/graphics/Rect;

    .line 2
    .line 3
    iget p2, p2, Landroid/graphics/Rect;->left:I

    .line 4
    .line 5
    iget p5, p0, Lׅ/n62;->v:I

    .line 6
    .line 7
    mul-int p3, p3, p5

    .line 8
    .line 9
    add-int/2addr p3, p2

    .line 10
    add-int/2addr p3, p8

    .line 11
    iget-object p2, p0, Lׅ/aj0;->X:Landroid/graphics/Rect;

    .line 12
    .line 13
    iget p2, p2, Landroid/graphics/Rect;->left:I

    .line 14
    .line 15
    add-int/2addr p3, p2

    .line 16
    add-int/2addr p5, p3

    .line 17
    add-int/2addr p7, p6

    .line 18
    invoke-virtual {p1, p3, p6, p5, p7}, Lׅ/bj0;->у(IIII)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lׅ/o62;->N:Lׅ/dv0;

    .line 22
    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p2, p1, p4}, Lׅ/dv0;->К(Lׅ/bj0;I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final x(Lׅ/s51;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public final о()Lׅ/dv0;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/o62;->N:Lׅ/dv0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lׅ/dv0;

    .line 7
    .line 8
    iget-object v1, p0, Lׅ/o62;->M:Lׅ/b0;

    .line 9
    .line 10
    const/16 v2, 0xc

    .line 11
    .line 12
    invoke-direct {v0, p0, v1, v2}, Lׅ/dv0;-><init>(Lׅ/k0;Lׅ/b0;I)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lׅ/o62;->N:Lׅ/dv0;

    .line 16
    .line 17
    return-object v0
.end method
