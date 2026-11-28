.class public final Lׅ/ov0;
.super Lׅ/P;
.source "_"

# interfaces
.implements Lׅ/pj0;


# instance fields
.field public final a0:I


# direct methods
.method public constructor <init>(I)V
    .locals 25

    .line 1
    const/high16 v23, 0x3fe00000    # 1.75f

    .line 2
    .line 3
    const/16 v24, 0x0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const/high16 v2, 0x3f800000    # 1.0f

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v8, 0x0

    .line 14
    const/4 v9, 0x0

    .line 15
    const/4 v10, 0x0

    .line 16
    const/4 v11, 0x0

    .line 17
    const/4 v12, 0x0

    .line 18
    const/4 v13, 0x0

    .line 19
    const/4 v14, 0x0

    .line 20
    const/4 v15, 0x0

    .line 21
    const/16 v16, 0x0

    .line 22
    .line 23
    const/16 v17, 0x0

    .line 24
    .line 25
    const/16 v18, 0x0

    .line 26
    .line 27
    const/16 v19, 0x0

    .line 28
    .line 29
    const/16 v20, 0x0

    .line 30
    .line 31
    const/16 v21, 0x0

    .line 32
    .line 33
    const/high16 v22, 0x3f800000    # 1.0f

    .line 34
    .line 35
    move-object/from16 v0, p0

    .line 36
    .line 37
    invoke-direct/range {v0 .. v24}, Lׅ/P;-><init>(IFIIIIIIIIIIIIFZFZFZFFFF)V

    .line 38
    .line 39
    .line 40
    move/from16 v1, p1

    .line 41
    .line 42
    iput v1, v0, Lׅ/ov0;->a0:I

    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public final f(Landroid/graphics/Rect;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final s(IIIIII)V
    .locals 8

    .line 1
    const/4 v0, -0x1

    .line 2
    iget v3, p0, Lׅ/ov0;->a0:I

    .line 3
    .line 4
    if-eq v3, v0, :cond_0

    .line 5
    .line 6
    move-object v1, p0

    .line 7
    move v2, p1

    .line 8
    move v4, p3

    .line 9
    move v5, p4

    .line 10
    move v6, p5

    .line 11
    move v7, p6

    .line 12
    invoke-super/range {v1 .. v7}, Lׅ/P;->s(IIIIII)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-super/range {p0 .. p6}, Lׅ/P;->s(IIIIII)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final v()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    int-to-float v0, v0

    .line 8
    iput v0, p0, Lׅ/P;->m:F

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public final w(IILׅ/sj0;)F
    .locals 4

    .line 1
    iget p1, p0, Lׅ/P;->n:F

    .line 2
    .line 3
    int-to-float p2, p2

    .line 4
    add-float/2addr p1, p2

    .line 5
    iget p2, p0, Lׅ/P;->w:F

    .line 6
    .line 7
    iget v0, p0, Lׅ/P;->z:F

    .line 8
    .line 9
    sub-float/2addr p2, v0

    .line 10
    iget v0, p0, Lׅ/P;->m:F

    .line 11
    .line 12
    mul-float v0, v0, p1

    .line 13
    .line 14
    add-float/2addr v0, p2

    .line 15
    iget-object p2, p0, Lׅ/rj0;->A:Landroid/graphics/Rect;

    .line 16
    .line 17
    iget v1, p0, Lׅ/ov0;->a0:I

    .line 18
    .line 19
    if-ltz v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    :goto_0
    const/high16 v2, 0x3f000000    # 0.5f

    .line 27
    .line 28
    add-float v3, v0, v2

    .line 29
    .line 30
    float-to-int v3, v3

    .line 31
    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    int-to-float p2, p2

    .line 36
    add-float/2addr v0, p2

    .line 37
    add-float/2addr v0, v2

    .line 38
    float-to-int p2, v0

    .line 39
    const/4 v0, 0x0

    .line 40
    invoke-virtual {p3, v3, v0, p2, v1}, Lׅ/sj0;->у(IIII)V

    .line 41
    .line 42
    .line 43
    const/high16 p2, 0x3f800000    # 1.0f

    .line 44
    .line 45
    invoke-virtual {p3, p2, p2, v0}, Lׅ/sj0;->y(FFI)V

    .line 46
    .line 47
    .line 48
    return p1
.end method

.method public final К()F
    .locals 1

    .line 1
    iget v0, p0, Lׅ/P;->m:F

    .line 2
    .line 3
    return v0
.end method
