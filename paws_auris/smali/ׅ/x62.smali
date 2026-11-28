.class public final Lׅ/x62;
.super Lׅ/z62;
.source "_"

# interfaces
.implements Lׅ/ax;
.implements Lׅ/bx;


# instance fields
.field public final M:Lׅ/rb;

.field public N:Lׅ/kw0;


# direct methods
.method public constructor <init>(ILׅ/el;IIFILׅ/rb;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lׅ/z62;-><init>(ILׅ/el;IIFI)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    iput-object p7, p1, Lׅ/x62;->M:Lׅ/rb;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final X()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/x62;->N:Lׅ/kw0;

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

.method public final a0(Lׅ/sj0;IIIIIII)V
    .locals 0

    .line 1
    iget-object p2, p0, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 2
    .line 3
    iget p2, p2, Landroid/graphics/Rect;->left:I

    .line 4
    .line 5
    iget p5, p0, Lׅ/w62;->v:I

    .line 6
    .line 7
    mul-int p3, p3, p5

    .line 8
    .line 9
    add-int/2addr p3, p2

    .line 10
    add-int/2addr p3, p8

    .line 11
    iget-object p2, p0, Lׅ/rj0;->X:Landroid/graphics/Rect;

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
    invoke-virtual {p1, p3, p6, p5, p7}, Lׅ/sj0;->у(IIII)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lׅ/x62;->N:Lׅ/kw0;

    .line 22
    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p2, p1, p4}, Lׅ/kw0;->К(Lׅ/sj0;I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final x(Lׅ/x61;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public final о()Lׅ/kw0;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/x62;->N:Lׅ/kw0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lׅ/kw0;

    .line 7
    .line 8
    iget-object v1, p0, Lׅ/x62;->M:Lׅ/rb;

    .line 9
    .line 10
    const/16 v2, 0xc

    .line 11
    .line 12
    invoke-direct {v0, p0, v1, v2}, Lׅ/kw0;-><init>(Lׅ/h0;Lׅ/rb;I)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lׅ/x62;->N:Lׅ/kw0;

    .line 16
    .line 17
    return-object v0
.end method
