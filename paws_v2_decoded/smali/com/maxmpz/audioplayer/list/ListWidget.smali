.class public final Lcom/maxmpz/audioplayer/list/ListWidget;
.super Lׅ/vl0;
.source "_"

# interfaces
.implements Lׅ/qt1;


# instance fields
.field public A0:Lׅ/s52;

.field public B0:Lׅ/ls0;

.field public final z0:Lׅ/n21;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/list/ListWidget;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 2
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/audioplayer/list/ListWidget;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/vl0;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 4
    new-instance p2, Lׅ/n21;

    invoke-direct {p2, p1, p0}, Lׅ/n21;-><init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/list/ListWidget;)V

    iput-object p2, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 5
    sget-object p1, Lׅ/q20;->b:Lׅ/mt1;

    .line 6
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    if-eqz p1, :cond_0

    .line 7
    iget p1, p0, Lׅ/vl0;->k0:I

    const/4 p2, 0x2

    if-ne p1, p2, :cond_0

    const/4 p1, 0x3

    .line 8
    iput p1, p0, Lׅ/vl0;->k0:I

    :cond_0
    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_1

    const/4 p4, 0x0

    .line 9
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/audioplayer/list/ListWidget;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final G()V
    .locals 7

    .line 1
    invoke-super {p0}, Lׅ/vl0;->G()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 5
    .line 6
    iget-object v1, v0, Lׅ/n21;->c:Lׅ/bx;

    .line 7
    .line 8
    iget-object v2, v1, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v2, [Lׅ/sd;

    .line 11
    .line 12
    iget v1, v1, Lׅ/bx;->A:I

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    :goto_0
    if-ge v3, v1, :cond_2

    .line 16
    .line 17
    aget-object v4, v2, v3

    .line 18
    .line 19
    if-eqz v4, :cond_1

    .line 20
    .line 21
    iget v5, v4, Lׅ/sd;->x:I

    .line 22
    .line 23
    const/4 v6, 0x3

    .line 24
    if-ne v5, v6, :cond_1

    .line 25
    .line 26
    iget-object v5, v4, Lׅ/sd;->С:Lׅ/kl0;

    .line 27
    .line 28
    if-nez v5, :cond_0

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    invoke-virtual {v4, v5}, Lׅ/sd;->О(Lׅ/kl0;)V

    .line 32
    .line 33
    .line 34
    const/4 v5, 0x0

    .line 35
    iput-object v5, v4, Lׅ/sd;->С:Lׅ/kl0;

    .line 36
    .line 37
    :cond_1
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    iget-object v1, v0, Lׅ/n21;->O:Lׅ/sd;

    .line 41
    .line 42
    if-nez v1, :cond_3

    .line 43
    .line 44
    invoke-virtual {v0}, Lׅ/n21;->e()V

    .line 45
    .line 46
    .line 47
    :cond_3
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/list/ListWidget;->x0()V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public final L0(Lׅ/x22;ZZZ)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/vl0;->S:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_2

    .line 5
    .line 6
    iput v1, p0, Lׅ/vl0;->S:I

    .line 7
    .line 8
    if-eqz p3, :cond_0

    .line 9
    .line 10
    or-int/lit8 p3, p4, 0x2

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move p3, p4

    .line 14
    :goto_0
    if-eqz p2, :cond_1

    .line 15
    .line 16
    or-int/lit8 p3, p3, 0x4

    .line 17
    .line 18
    :cond_1
    iget-object p2, p0, Lׅ/vl0;->N:Lcom/maxmpz/widget/MsgBus;

    .line 19
    .line 20
    const v0, 0x7f0d016e

    .line 21
    .line 22
    .line 23
    invoke-interface {p2, v0, v1, p3, p1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    :cond_2
    iget-object p1, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 27
    .line 28
    iget-object p2, p1, Lׅ/n21;->о:Lׅ/sd;

    .line 29
    .line 30
    if-eqz p4, :cond_3

    .line 31
    .line 32
    if-eqz p2, :cond_3

    .line 33
    .line 34
    const/4 p3, 0x1

    .line 35
    invoke-virtual {p1, p2, p3}, Lׅ/n21;->f(Lׅ/sd;Z)V

    .line 36
    .line 37
    .line 38
    :cond_3
    iget-object p2, p1, Lׅ/n21;->O:Lׅ/sd;

    .line 39
    .line 40
    if-eqz p2, :cond_4

    .line 41
    .line 42
    invoke-virtual {p1}, Lׅ/n21;->e()V

    .line 43
    .line 44
    .line 45
    :cond_4
    return-void
.end method

.method public final P(Ljava/lang/Class;)Lׅ/ql0;
    .locals 1

    .line 1
    const-class v0, Lcom/maxmpz/widget/list/А;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance p1, Lcom/maxmpz/widget/list/А;

    .line 10
    .line 11
    invoke-direct {p1, p0}, Lcom/maxmpz/widget/list/А;-><init>(Lcom/maxmpz/audioplayer/list/ListWidget;)V

    .line 12
    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_0
    const-class v0, Lcom/maxmpz/widget/list/B;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    new-instance p1, Lcom/maxmpz/widget/list/B;

    .line 24
    .line 25
    invoke-direct {p1, p0}, Lcom/maxmpz/widget/list/А;-><init>(Lcom/maxmpz/audioplayer/list/ListWidget;)V

    .line 26
    .line 27
    .line 28
    return-object p1

    .line 29
    :cond_1
    invoke-super {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->P(Ljava/lang/Class;)Lׅ/ql0;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method

.method public final U(FFZ)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->A0:Lׅ/s52;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/s52;->B:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/ls0;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz p3, :cond_2

    .line 11
    .line 12
    iget-boolean p3, v0, Lׅ/s52;->В:Z

    .line 13
    .line 14
    if-eqz p3, :cond_0

    .line 15
    .line 16
    const/4 p3, -0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p3, 0x1

    .line 19
    :goto_0
    int-to-float p3, p3

    .line 20
    const v0, 0x43fa8000    # 501.0f

    .line 21
    .line 22
    .line 23
    mul-float p3, p3, v0

    .line 24
    .line 25
    iget-object v0, p0, Lׅ/vl0;->T:Lׅ/nk0;

    .line 26
    .line 27
    iget v0, v0, Lׅ/nk0;->В:F

    .line 28
    .line 29
    mul-float p3, p3, v0

    .line 30
    .line 31
    cmpl-float v0, p3, v2

    .line 32
    .line 33
    if-lez v0, :cond_1

    .line 34
    .line 35
    invoke-static {p3, p1}, Ljava/lang/Math;->max(FF)F

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-static {p3, p1}, Ljava/lang/Math;->min(FF)F

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    :goto_1
    invoke-virtual {v1, p1, p2}, Lׅ/ls0;->K(FF)V

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    invoke-virtual {v1, v2, v2}, Lׅ/ls0;->K(FF)V

    .line 49
    .line 50
    .line 51
    :cond_3
    :goto_2
    const/4 p1, 0x0

    .line 52
    iput-object p1, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->B0:Lׅ/ls0;

    .line 53
    .line 54
    return-void
.end method

.method public final W(FFZ)Z
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget-object v0, p0, Lׅ/vl0;->L:Lcom/maxmpz/widget/StateBus;

    .line 18
    .line 19
    const v1, 0x7f0d0087

    .line 20
    .line 21
    .line 22
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    new-instance v6, Landroid/graphics/PointF;

    .line 29
    .line 30
    invoke-direct {v6}, Landroid/graphics/PointF;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v6, p1, p2}, Landroid/graphics/PointF;->set(FF)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->B0:Lׅ/ls0;

    .line 37
    .line 38
    if-nez v0, :cond_0

    .line 39
    .line 40
    new-instance v0, Lׅ/ls0;

    .line 41
    .line 42
    invoke-direct {v0, p0}, Lׅ/ls0;-><init>(Lׅ/v61;)V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->B0:Lׅ/ls0;

    .line 46
    .line 47
    :cond_0
    move-object v1, v0

    .line 48
    const/4 v0, 0x1

    .line 49
    if-eqz p3, :cond_1

    .line 50
    .line 51
    const/4 v2, -0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/4 v2, 0x1

    .line 54
    :goto_0
    int-to-float v7, v2

    .line 55
    const/4 v8, 0x0

    .line 56
    move v4, p1

    .line 57
    move v5, p2

    .line 58
    move v2, p1

    .line 59
    move v3, p2

    .line 60
    invoke-virtual/range {v1 .. v8}, Lׅ/ls0;->H(FFFFLandroid/graphics/PointF;FF)Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-eqz p1, :cond_2

    .line 65
    .line 66
    new-instance p1, Lׅ/s52;

    .line 67
    .line 68
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 69
    .line 70
    .line 71
    iput-object v1, p1, Lׅ/s52;->B:Ljava/lang/Object;

    .line 72
    .line 73
    iput-object v6, p1, Lׅ/s52;->А:Ljava/lang/Object;

    .line 74
    .line 75
    iput-boolean p3, p1, Lׅ/s52;->В:Z

    .line 76
    .line 77
    iput-object p1, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->A0:Lׅ/s52;

    .line 78
    .line 79
    return v0

    .line 80
    :cond_2
    const/4 p1, 0x0

    .line 81
    return p1
.end method

.method public final Y0(IZ)Z
    .locals 10

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->X()I

    .line 2
    .line 3
    .line 4
    move-result v3

    .line 5
    iget-object v5, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 6
    .line 7
    const/4 v6, 0x1

    .line 8
    if-eqz p2, :cond_2

    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    iget-object v0, v5, Lׅ/n21;->K:Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    move-object v1, v5

    .line 16
    const/4 v5, 0x0

    .line 17
    const v2, 0x7f0d00cb

    .line 18
    .line 19
    .line 20
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    move-object v1, v5

    .line 25
    iget-boolean v0, v1, Lׅ/n21;->u:Z

    .line 26
    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    if-ne p1, v6, :cond_1

    .line 31
    .line 32
    iget-object v4, v1, Lׅ/n21;->K:Lcom/maxmpz/widget/MsgBus;

    .line 33
    .line 34
    const/4 v8, 0x0

    .line 35
    const/4 v9, 0x0

    .line 36
    const v6, 0x7f0d00dc

    .line 37
    .line 38
    .line 39
    const/4 v7, 0x0

    .line 40
    move-object v5, v1

    .line 41
    invoke-interface/range {v4 .. v9}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    :goto_0
    const/4 v6, 0x0

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const/4 v2, -0x1

    .line 47
    if-ne p1, v2, :cond_3

    .line 48
    .line 49
    iget-object v4, v1, Lׅ/n21;->K:Lcom/maxmpz/widget/MsgBus;

    .line 50
    .line 51
    const/4 v8, 0x0

    .line 52
    const/4 v9, 0x0

    .line 53
    const v6, 0x7f0d00dd

    .line 54
    .line 55
    .line 56
    const/4 v7, 0x0

    .line 57
    move-object v5, v1

    .line 58
    invoke-interface/range {v4 .. v9}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    move-object v1, v5

    .line 63
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    :cond_3
    :goto_1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/list/PowerList;->Y0(IZ)Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    and-int/2addr p1, v6

    .line 71
    return p1
.end method

.method public final b0(Lׅ/aj0;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->р:Lׅ/nl0;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v1, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 6
    .line 7
    iget-object v2, v1, Lׅ/n21;->о:Lׅ/sd;

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    iget-object v3, v2, Lׅ/sd;->р:Lׅ/aj0;

    .line 12
    .line 13
    if-ne v3, p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2}, Lׅ/sd;->r()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v2, v1, Lׅ/n21;->O:Lׅ/sd;

    .line 21
    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    iget-object v3, v2, Lׅ/sd;->р:Lׅ/aj0;

    .line 25
    .line 26
    if-ne v3, p1, :cond_1

    .line 27
    .line 28
    invoke-virtual {v2}, Lׅ/sd;->r()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 p1, 0x0

    .line 34
    :goto_0
    const/4 v2, 0x2

    .line 35
    if-ne p1, v2, :cond_2

    .line 36
    .line 37
    iget-object v1, v1, Lׅ/n21;->P:Ljava/lang/String;

    .line 38
    .line 39
    invoke-interface {v0, v1}, Lׅ/nl0;->Н(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    invoke-interface {v0, p1}, Lׅ/nl0;->y(I)V

    .line 43
    .line 44
    .line 45
    :cond_3
    return-void
.end method

.method public final c1(Ljava/lang/Class;Lׅ/x22;[I)Lׅ/k32;
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/n21;->O:Lׅ/sd;

    .line 4
    .line 5
    const/4 v6, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    goto/16 :goto_6

    .line 9
    .line 10
    :cond_0
    iget-object v1, v0, Lׅ/n21;->о:Lׅ/sd;

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    goto/16 :goto_6

    .line 15
    .line 16
    :cond_1
    const-class v2, Lcom/maxmpz/widget/list/PowerListSharedItemTransition$PowerListSharedMoveUpItemTransition;

    .line 17
    .line 18
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v7, 0x0

    .line 23
    const/4 v8, 0x1

    .line 24
    if-eqz v2, :cond_6

    .line 25
    .line 26
    iget-object p1, v0, Lׅ/n21;->о:Lׅ/sd;

    .line 27
    .line 28
    instance-of p2, p1, Lׅ/С;

    .line 29
    .line 30
    if-nez p2, :cond_2

    .line 31
    .line 32
    goto/16 :goto_6

    .line 33
    .line 34
    :cond_2
    sget-object p2, Lׅ/q20;->h0:Lׅ/pt1;

    .line 35
    .line 36
    iget p2, p2, Lׅ/zf0;->А:I

    .line 37
    .line 38
    if-nez p2, :cond_3

    .line 39
    .line 40
    goto/16 :goto_6

    .line 41
    .line 42
    :cond_3
    invoke-virtual {v0, v7, v8, v8}, Lׅ/n21;->c(ZZZ)Lׅ/sd;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    if-eqz p2, :cond_1d

    .line 47
    .line 48
    check-cast p1, Lׅ/С;

    .line 49
    .line 50
    invoke-static {p1, p2, v8, p3}, Lׅ/n21;->A(Lׅ/С;Lׅ/sd;Z[I)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-nez p1, :cond_4

    .line 55
    .line 56
    goto/16 :goto_6

    .line 57
    .line 58
    :cond_4
    invoke-virtual {p2}, Lׅ/sd;->L()Z

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    if-nez p1, :cond_5

    .line 63
    .line 64
    goto/16 :goto_6

    .line 65
    .line 66
    :cond_5
    invoke-virtual {v0, p2}, Lׅ/n21;->g(Lׅ/sd;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2}, Lׅ/sd;->u()Lׅ/k32;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    return-object p1

    .line 74
    :cond_6
    const-class v2, Lcom/maxmpz/widget/list/TransType$TransTypeSharedItem;

    .line 75
    .line 76
    invoke-virtual {v2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    const/high16 v3, -0x80000000

    .line 81
    .line 82
    if-eqz v2, :cond_d

    .line 83
    .line 84
    iget-object p1, v0, Lׅ/n21;->о:Lׅ/sd;

    .line 85
    .line 86
    instance-of p2, p1, Lׅ/oo0;

    .line 87
    .line 88
    if-eqz p2, :cond_8

    .line 89
    .line 90
    invoke-virtual {v0, v7, v8, v8}, Lׅ/n21;->C(ZZZ)Lׅ/sd;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    instance-of v1, p2, Lׅ/С;

    .line 95
    .line 96
    if-eqz v1, :cond_1d

    .line 97
    .line 98
    move-object v1, p2

    .line 99
    check-cast v1, Lׅ/С;

    .line 100
    .line 101
    invoke-static {v1, p1, v7, p3}, Lׅ/n21;->A(Lׅ/С;Lׅ/sd;Z[I)Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-nez v2, :cond_7

    .line 106
    .line 107
    goto/16 :goto_6

    .line 108
    .line 109
    :cond_7
    move-object v2, v1

    .line 110
    const/4 v3, 0x0

    .line 111
    move-object v1, p1

    .line 112
    goto :goto_0

    .line 113
    :cond_8
    instance-of p2, p1, Lׅ/С;

    .line 114
    .line 115
    if-eqz p2, :cond_1d

    .line 116
    .line 117
    move-object p2, p1

    .line 118
    check-cast p2, Lׅ/С;

    .line 119
    .line 120
    invoke-virtual {p2, v3}, Lׅ/С;->e(I)Landroid/net/Uri;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    if-eqz v1, :cond_1d

    .line 125
    .line 126
    sget-object v2, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 127
    .line 128
    if-ne v1, v2, :cond_9

    .line 129
    .line 130
    goto/16 :goto_6

    .line 131
    .line 132
    :cond_9
    const/4 v4, -0x1

    .line 133
    const/4 v5, 0x1

    .line 134
    const/4 v2, 0x0

    .line 135
    const/4 v3, 0x0

    .line 136
    invoke-virtual/range {v0 .. v5}, Lׅ/n21;->a(Landroid/net/Uri;ZZIZ)Lׅ/sd;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    move-object v2, p2

    .line 141
    move-object p2, v1

    .line 142
    const/4 v3, 0x1

    .line 143
    :goto_0
    if-eqz p2, :cond_1d

    .line 144
    .line 145
    if-eqz v1, :cond_1d

    .line 146
    .line 147
    invoke-static {v2, v1, v3, p3}, Lׅ/n21;->A(Lׅ/С;Lׅ/sd;Z[I)Z

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    if-nez v1, :cond_a

    .line 152
    .line 153
    goto/16 :goto_6

    .line 154
    .line 155
    :cond_a
    invoke-virtual {p2}, Lׅ/sd;->L()Z

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    if-nez v1, :cond_b

    .line 160
    .line 161
    goto/16 :goto_6

    .line 162
    .line 163
    :cond_b
    invoke-virtual {v0, p2}, Lׅ/n21;->g(Lׅ/sd;)V

    .line 164
    .line 165
    .line 166
    aget v0, p3, v7

    .line 167
    .line 168
    const/4 v1, -0x1

    .line 169
    if-eq v0, v1, :cond_c

    .line 170
    .line 171
    aget p3, p3, v8

    .line 172
    .line 173
    if-eq p3, v1, :cond_c

    .line 174
    .line 175
    check-cast p1, Lׅ/yc;

    .line 176
    .line 177
    invoke-virtual {p1, p2, v0}, Lׅ/sd;->e0(Lׅ/sd;I)V

    .line 178
    .line 179
    .line 180
    :cond_c
    invoke-virtual {p2}, Lׅ/sd;->u()Lׅ/k32;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    return-object p1

    .line 185
    :cond_d
    const-class v2, Lcom/maxmpz/widget/list/TransType$TransTypeZoomBase;

    .line 186
    .line 187
    invoke-virtual {v2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 188
    .line 189
    .line 190
    move-result v2

    .line 191
    if-eqz v2, :cond_14

    .line 192
    .line 193
    invoke-virtual {v1}, Lׅ/sd;->L()Z

    .line 194
    .line 195
    .line 196
    move-result p3

    .line 197
    if-nez p3, :cond_e

    .line 198
    .line 199
    goto/16 :goto_6

    .line 200
    .line 201
    :cond_e
    iget p3, v1, Lׅ/sd;->O:I

    .line 202
    .line 203
    if-ne p3, v3, :cond_f

    .line 204
    .line 205
    goto/16 :goto_6

    .line 206
    .line 207
    :cond_f
    instance-of v2, p2, Lcom/maxmpz/widget/list/TransType$TransTypeZoomWithTargetZoom;

    .line 208
    .line 209
    if-eqz v2, :cond_10

    .line 210
    .line 211
    check-cast p2, Lcom/maxmpz/widget/list/TransType$TransTypeZoomWithTargetZoom;

    .line 212
    .line 213
    invoke-interface {p2}, Lcom/maxmpz/widget/list/TransType$TransTypeZoomWithTargetZoom;->А()I

    .line 214
    .line 215
    .line 216
    move-result p1

    .line 217
    goto :goto_2

    .line 218
    :cond_10
    const-class p2, Lcom/maxmpz/widget/list/TransType$TransTypeZoomIn;

    .line 219
    .line 220
    invoke-virtual {p2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 221
    .line 222
    .line 223
    move-result p1

    .line 224
    if-eqz p1, :cond_11

    .line 225
    .line 226
    invoke-virtual {v1, p3}, Lׅ/sd;->j(I)I

    .line 227
    .line 228
    .line 229
    move-result p1

    .line 230
    goto :goto_1

    .line 231
    :cond_11
    invoke-virtual {v1, p3}, Lׅ/sd;->q(I)I

    .line 232
    .line 233
    .line 234
    move-result p1

    .line 235
    :goto_1
    const/4 v7, 0x1

    .line 236
    :goto_2
    if-eq p1, v3, :cond_1d

    .line 237
    .line 238
    invoke-virtual {v1, p1}, Lׅ/sd;->u0(I)Z

    .line 239
    .line 240
    .line 241
    move-result p2

    .line 242
    if-nez p2, :cond_12

    .line 243
    .line 244
    goto/16 :goto_6

    .line 245
    .line 246
    :cond_12
    invoke-virtual {v1, p1, v7}, Lׅ/sd;->p(IZ)Lׅ/sd;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    if-nez p1, :cond_13

    .line 251
    .line 252
    goto/16 :goto_6

    .line 253
    .line 254
    :cond_13
    invoke-virtual {v0, p1}, Lׅ/n21;->g(Lׅ/sd;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v0, p1}, Lׅ/n21;->p(Lׅ/sd;)V

    .line 258
    .line 259
    .line 260
    iput-boolean v8, v0, Lׅ/n21;->n:Z

    .line 261
    .line 262
    invoke-virtual {p1}, Lׅ/sd;->u()Lׅ/k32;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    return-object p1

    .line 267
    :cond_14
    const-class p2, Lcom/maxmpz/widget/list/TransType$TransTypeNavigationBase;

    .line 268
    .line 269
    invoke-virtual {p2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 270
    .line 271
    .line 272
    move-result p1

    .line 273
    if-eqz p1, :cond_1d

    .line 274
    .line 275
    iget-object p1, v0, Lׅ/n21;->O:Lׅ/sd;

    .line 276
    .line 277
    if-eqz p1, :cond_15

    .line 278
    .line 279
    goto :goto_3

    .line 280
    :cond_15
    iget-object p1, v0, Lׅ/n21;->о:Lׅ/sd;

    .line 281
    .line 282
    if-nez p1, :cond_16

    .line 283
    .line 284
    :goto_3
    move-object v1, v6

    .line 285
    goto :goto_4

    .line 286
    :cond_16
    invoke-virtual {p1}, Lׅ/sd;->l()Landroid/net/Uri;

    .line 287
    .line 288
    .line 289
    move-result-object p1

    .line 290
    move-object v1, p1

    .line 291
    :goto_4
    if-nez v1, :cond_19

    .line 292
    .line 293
    iget-object p1, v0, Lׅ/n21;->о:Lׅ/sd;

    .line 294
    .line 295
    instance-of p2, p1, Lׅ/oo0;

    .line 296
    .line 297
    if-eqz p2, :cond_17

    .line 298
    .line 299
    invoke-virtual {v0, v7, v8, v8}, Lׅ/n21;->C(ZZZ)Lׅ/sd;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    goto :goto_5

    .line 304
    :cond_17
    instance-of p2, p1, Lׅ/kj0;

    .line 305
    .line 306
    if-eqz p2, :cond_18

    .line 307
    .line 308
    invoke-virtual {v0, v7, v8, v8}, Lׅ/n21;->C(ZZZ)Lׅ/sd;

    .line 309
    .line 310
    .line 311
    move-result-object p1

    .line 312
    goto :goto_5

    .line 313
    :cond_18
    instance-of p1, p1, Lׅ/jn1;

    .line 314
    .line 315
    if-eqz p1, :cond_1d

    .line 316
    .line 317
    invoke-virtual {v0, v7, v8, v8}, Lׅ/n21;->C(ZZZ)Lׅ/sd;

    .line 318
    .line 319
    .line 320
    move-result-object p1

    .line 321
    goto :goto_5

    .line 322
    :cond_19
    const/4 v4, -0x1

    .line 323
    const/4 v5, 0x1

    .line 324
    const/4 v2, 0x0

    .line 325
    const/4 v3, 0x0

    .line 326
    invoke-virtual/range {v0 .. v5}, Lׅ/n21;->a(Landroid/net/Uri;ZZIZ)Lׅ/sd;

    .line 327
    .line 328
    .line 329
    move-result-object p1

    .line 330
    :goto_5
    if-eqz p1, :cond_1d

    .line 331
    .line 332
    iget-object p2, v0, Lׅ/n21;->о:Lׅ/sd;

    .line 333
    .line 334
    if-ne p1, p2, :cond_1a

    .line 335
    .line 336
    goto :goto_6

    .line 337
    :cond_1a
    invoke-virtual {p1}, Lׅ/sd;->L()Z

    .line 338
    .line 339
    .line 340
    move-result p2

    .line 341
    if-nez p2, :cond_1b

    .line 342
    .line 343
    goto :goto_6

    .line 344
    :cond_1b
    invoke-virtual {v0, p1}, Lׅ/n21;->g(Lׅ/sd;)V

    .line 345
    .line 346
    .line 347
    iget-object p2, v0, Lׅ/n21;->о:Lׅ/sd;

    .line 348
    .line 349
    if-eqz p2, :cond_1c

    .line 350
    .line 351
    invoke-static {p2, p1, p3}, Lׅ/n21;->В(Lׅ/sd;Lׅ/sd;[I)Z

    .line 352
    .line 353
    .line 354
    :cond_1c
    invoke-virtual {p1}, Lׅ/sd;->u()Lׅ/k32;

    .line 355
    .line 356
    .line 357
    move-result-object p1

    .line 358
    return-object p1

    .line 359
    :cond_1d
    :goto_6
    return-object v6
.end method

.method public final getBooleanState(I)Z
    .locals 4

    .line 1
    const v0, 0x7f0d0164

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x1

    .line 5
    const/4 v2, 0x0

    .line 6
    iget-object v3, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    iget-object p1, v3, Lׅ/n21;->A:Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 11
    .line 12
    iget v0, p1, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 13
    .line 14
    if-ne v0, v1, :cond_a

    .line 15
    .line 16
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 17
    .line 18
    iget v0, p1, Lׅ/wn1;->B:I

    .line 19
    .line 20
    if-ne v0, v1, :cond_a

    .line 21
    .line 22
    invoke-virtual {p1}, Lׅ/wn1;->x()[I

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_a

    .line 27
    .line 28
    array-length v0, p1

    .line 29
    if-ne v0, v1, :cond_a

    .line 30
    .line 31
    iget-object v0, v3, Lׅ/n21;->о:Lׅ/sd;

    .line 32
    .line 33
    if-eqz v0, :cond_a

    .line 34
    .line 35
    aget p1, p1, v2

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Lׅ/sd;->R(I)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    return p1

    .line 42
    :cond_0
    const v0, 0x7f0d04d1

    .line 43
    .line 44
    .line 45
    if-ne p1, v0, :cond_1

    .line 46
    .line 47
    iget-object p1, v3, Lׅ/n21;->A:Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 48
    .line 49
    iget v0, p1, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 50
    .line 51
    if-ne v0, v1, :cond_a

    .line 52
    .line 53
    iget-object p1, p1, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 54
    .line 55
    iget v0, p1, Lׅ/wn1;->B:I

    .line 56
    .line 57
    if-ne v0, v1, :cond_a

    .line 58
    .line 59
    invoke-virtual {p1}, Lׅ/wn1;->x()[I

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    if-eqz p1, :cond_a

    .line 64
    .line 65
    array-length v0, p1

    .line 66
    if-ne v0, v1, :cond_a

    .line 67
    .line 68
    iget-object v0, v3, Lׅ/n21;->о:Lׅ/sd;

    .line 69
    .line 70
    if-eqz v0, :cond_a

    .line 71
    .line 72
    aget p1, p1, v2

    .line 73
    .line 74
    invoke-virtual {v0, p1}, Lׅ/sd;->J(I)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    return p1

    .line 79
    :cond_1
    const v0, 0x7f0d030c

    .line 80
    .line 81
    .line 82
    if-ne p1, v0, :cond_3

    .line 83
    .line 84
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 85
    .line 86
    iget p1, p1, Lׅ/wn1;->B:I

    .line 87
    .line 88
    if-lez p1, :cond_a

    .line 89
    .line 90
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    sget-object p1, Lׅ/p20;->Z:Lׅ/mt1;

    .line 94
    .line 95
    iget-boolean p1, p1, Lׅ/hh;->А:Z

    .line 96
    .line 97
    if-eqz p1, :cond_2

    .line 98
    .line 99
    goto/16 :goto_1

    .line 100
    .line 101
    :cond_2
    iget-object p1, v3, Lׅ/n21;->о:Lׅ/sd;

    .line 102
    .line 103
    if-eqz p1, :cond_a

    .line 104
    .line 105
    invoke-virtual {p1}, Lׅ/sd;->с()Lׅ/rg1;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    instance-of v0, p1, Lׅ/qg1;

    .line 110
    .line 111
    if-nez v0, :cond_9

    .line 112
    .line 113
    instance-of p1, p1, Lׅ/nf1;

    .line 114
    .line 115
    if-eqz p1, :cond_a

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_3
    const v0, 0x7f0d06fd

    .line 119
    .line 120
    .line 121
    if-ne p1, v0, :cond_6

    .line 122
    .line 123
    iget-object p1, v3, Lׅ/n21;->o:Lׅ/С;

    .line 124
    .line 125
    if-eqz p1, :cond_a

    .line 126
    .line 127
    iget-object p1, p1, Lׅ/sd;->H:Lׅ/ii1;

    .line 128
    .line 129
    iget-object p1, p1, Lׅ/ii1;->В:Lׅ/rg1;

    .line 130
    .line 131
    instance-of v0, p1, Lׅ/mh1;

    .line 132
    .line 133
    if-eqz v0, :cond_4

    .line 134
    .line 135
    const/4 p1, 0x0

    .line 136
    goto :goto_0

    .line 137
    :cond_4
    sget-object v0, Lׅ/p20;->Z:Lׅ/mt1;

    .line 138
    .line 139
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 140
    .line 141
    if-eqz v0, :cond_5

    .line 142
    .line 143
    const/4 p1, 0x1

    .line 144
    goto :goto_0

    .line 145
    :cond_5
    instance-of p1, p1, Lׅ/qg1;

    .line 146
    .line 147
    :goto_0
    if-ne p1, v1, :cond_a

    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_6
    const v0, 0x7f0d03bd

    .line 151
    .line 152
    .line 153
    if-ne p1, v0, :cond_8

    .line 154
    .line 155
    iget-object p1, v3, Lׅ/n21;->о:Lׅ/sd;

    .line 156
    .line 157
    instance-of v0, p1, Lׅ/jn1;

    .line 158
    .line 159
    if-eqz v0, :cond_7

    .line 160
    .line 161
    check-cast p1, Lׅ/jn1;

    .line 162
    .line 163
    invoke-virtual {p1}, Lׅ/jn1;->V0()Z

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    if-nez p1, :cond_9

    .line 168
    .line 169
    :cond_7
    iget-object p1, v3, Lׅ/n21;->O:Lׅ/sd;

    .line 170
    .line 171
    instance-of v0, p1, Lׅ/jn1;

    .line 172
    .line 173
    if-eqz v0, :cond_a

    .line 174
    .line 175
    check-cast p1, Lׅ/jn1;

    .line 176
    .line 177
    invoke-virtual {p1}, Lׅ/jn1;->V0()Z

    .line 178
    .line 179
    .line 180
    move-result p1

    .line 181
    if-eqz p1, :cond_a

    .line 182
    .line 183
    goto :goto_1

    .line 184
    :cond_8
    const v0, 0x7f0d06ff

    .line 185
    .line 186
    .line 187
    if-ne p1, v0, :cond_b

    .line 188
    .line 189
    iget-object p1, v3, Lׅ/n21;->o:Lׅ/С;

    .line 190
    .line 191
    if-eqz p1, :cond_a

    .line 192
    .line 193
    iget-object p1, p1, Lׅ/sd;->C:Lׅ/m22;

    .line 194
    .line 195
    if-eqz p1, :cond_a

    .line 196
    .line 197
    iget-boolean p1, p1, Lׅ/m22;->m:Z

    .line 198
    .line 199
    if-ne p1, v1, :cond_a

    .line 200
    .line 201
    :cond_9
    :goto_1
    return v1

    .line 202
    :cond_a
    return v2

    .line 203
    :cond_b
    invoke-super {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->getBooleanState(I)Z

    .line 204
    .line 205
    .line 206
    move-result p1

    .line 207
    return p1
.end method

.method public final getIntState(I)I
    .locals 1

    .line 1
    const v0, 0x7f0d0304

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_1

    .line 5
    .line 6
    iget-object p1, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 7
    .line 8
    iget-object p1, p1, Lׅ/n21;->о:Lׅ/sd;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Lׅ/sd;->z()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1

    .line 17
    :cond_0
    const/4 p1, -0x1

    .line 18
    return p1

    .line 19
    :cond_1
    const v0, 0x7f0d04f8

    .line 20
    .line 21
    .line 22
    if-ne p1, v0, :cond_2

    .line 23
    .line 24
    sget-object p1, Lׅ/q20;->b0:Lׅ/pt1;

    .line 25
    .line 26
    iget p1, p1, Lׅ/zf0;->А:I

    .line 27
    .line 28
    return p1

    .line 29
    :cond_2
    const v0, 0x7f0d04f9

    .line 30
    .line 31
    .line 32
    if-ne p1, v0, :cond_3

    .line 33
    .line 34
    sget-object p1, Lׅ/q20;->c0:Lׅ/pt1;

    .line 35
    .line 36
    iget p1, p1, Lׅ/zf0;->А:I

    .line 37
    .line 38
    return p1

    .line 39
    :cond_3
    const v0, 0x7f0d04f7

    .line 40
    .line 41
    .line 42
    if-ne p1, v0, :cond_4

    .line 43
    .line 44
    sget-object p1, Lׅ/q20;->d0:Lׅ/pt1;

    .line 45
    .line 46
    iget p1, p1, Lׅ/zf0;->А:I

    .line 47
    .line 48
    return p1

    .line 49
    :cond_4
    invoke-super {p0, p1}, Lׅ/vl0;->getIntState(I)I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    return p1
.end method

.method public final getObjectState(I)Ljava/lang/Object;
    .locals 1

    .line 1
    const v0, 0x7f0d016c

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_1

    .line 5
    .line 6
    iget-object p1, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 7
    .line 8
    iget-object p1, p1, Lׅ/n21;->о:Lׅ/sd;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p1, Lׅ/sd;->H:Lׅ/ii1;

    .line 13
    .line 14
    iget-object p1, p1, Lׅ/ii1;->B:Landroid/net/Uri;

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->clearQuery()Landroid/net/Uri$Builder;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_0
    const/4 p1, 0x0

    .line 30
    return-object p1

    .line 31
    :cond_1
    invoke-super {p0, p1}, Lׅ/vl0;->getObjectState(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public final getStringState(I)Ljava/lang/String;
    .locals 2

    .line 1
    const v0, 0x7f0d03bd

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_2

    .line 5
    .line 6
    iget-object p1, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 7
    .line 8
    iget-object v0, p1, Lׅ/n21;->о:Lׅ/sd;

    .line 9
    .line 10
    iget-object p1, p1, Lׅ/n21;->O:Lׅ/sd;

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    instance-of v1, v0, Lׅ/jn1;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    check-cast v0, Lׅ/jn1;

    .line 19
    .line 20
    invoke-virtual {v0}, Lׅ/jn1;->V0()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    iget-object p1, v0, Lׅ/jn1;->t:Ljava/lang/String;

    .line 27
    .line 28
    return-object p1

    .line 29
    :cond_0
    instance-of v0, p1, Lׅ/jn1;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    check-cast p1, Lׅ/jn1;

    .line 34
    .line 35
    invoke-virtual {p1}, Lׅ/jn1;->V0()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    iget-object p1, p1, Lׅ/jn1;->t:Ljava/lang/String;

    .line 42
    .line 43
    return-object p1

    .line 44
    :cond_1
    const/4 p1, 0x0

    .line 45
    return-object p1

    .line 46
    :cond_2
    invoke-super {p0, p1}, Lׅ/vl0;->getStringState(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1
.end method

.method public final h0(FF)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->A0:Lׅ/s52;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, v0, Lׅ/s52;->А:Ljava/lang/Object;

    .line 6
    .line 7
    move-object v7, v1

    .line 8
    check-cast v7, Landroid/graphics/PointF;

    .line 9
    .line 10
    iget-object v0, v0, Lׅ/s52;->B:Ljava/lang/Object;

    .line 11
    .line 12
    move-object v2, v0

    .line 13
    check-cast v2, Lׅ/ls0;

    .line 14
    .line 15
    move v5, p1

    .line 16
    move v6, p2

    .line 17
    move v3, p1

    .line 18
    move v4, p2

    .line 19
    invoke-virtual/range {v2 .. v7}, Lׅ/ls0;->p(FFFFLandroid/graphics/PointF;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v7, v3, v4}, Landroid/graphics/PointF;->set(FF)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 5

    .line 1
    invoke-super {p0}, Lׅ/vl0;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/vl0;->q:Lׅ/u62;

    .line 5
    .line 6
    iget-object v1, p0, Lׅ/vl0;->G:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    iget-object v2, p0, Lׅ/vl0;->L:Lcom/maxmpz/widget/StateBus;

    .line 9
    .line 10
    iget-object v3, p0, Lׅ/vl0;->J:Lcom/maxmpz/widget/StateBus;

    .line 11
    .line 12
    iget-object v4, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 13
    .line 14
    iput-object v0, v4, Lׅ/n21;->p:Lׅ/u62;

    .line 15
    .line 16
    iget-object v0, v4, Lׅ/n21;->X:Lׅ/i;

    .line 17
    .line 18
    invoke-virtual {v0}, Lׅ/i;->А()V

    .line 19
    .line 20
    .line 21
    iget-object v0, v4, Lׅ/n21;->р:Lcom/maxmpz/widget/MsgBus;

    .line 22
    .line 23
    invoke-interface {v0, v4}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 24
    .line 25
    .line 26
    iput-object v1, v4, Lׅ/n21;->Р:Lcom/maxmpz/widget/MsgBus;

    .line 27
    .line 28
    iput-object v2, v4, Lׅ/n21;->О:Lcom/maxmpz/widget/StateBus;

    .line 29
    .line 30
    const v0, 0x7f0d0308

    .line 31
    .line 32
    .line 33
    invoke-interface {v3, v0}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iput-boolean v0, v4, Lׅ/n21;->G:Z

    .line 38
    .line 39
    iget-object v0, v4, Lׅ/n21;->H:Lcom/maxmpz/widget/StateBus;

    .line 40
    .line 41
    const v1, 0x7f0d00a0

    .line 42
    .line 43
    .line 44
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    invoke-virtual {v4, v0, v0, v0}, Lׅ/n21;->H(IZZ)V

    .line 52
    .line 53
    .line 54
    :cond_0
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 7

    .line 1
    const v0, 0x7f0d0483

    .line 2
    .line 3
    .line 4
    if-ne p2, v0, :cond_0

    .line 5
    .line 6
    sget-object p1, Lׅ/q20;->c0:Lׅ/pt1;

    .line 7
    .line 8
    invoke-virtual {p1, p3}, Lׅ/zf0;->у(I)V

    .line 9
    .line 10
    .line 11
    if-nez p4, :cond_2

    .line 12
    .line 13
    const p1, 0x7f08024a

    .line 14
    .line 15
    .line 16
    const p2, 0x7f0f000f

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p3, p1, p2}, Lcom/maxmpz/audioplayer/list/ListWidget;->y0(III)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    const v0, 0x7f0d0482

    .line 24
    .line 25
    .line 26
    if-ne p2, v0, :cond_1

    .line 27
    .line 28
    sget-object p1, Lׅ/q20;->b0:Lׅ/pt1;

    .line 29
    .line 30
    invoke-virtual {p1, p3}, Lׅ/zf0;->у(I)V

    .line 31
    .line 32
    .line 33
    if-nez p4, :cond_2

    .line 34
    .line 35
    const p1, 0x7f080041

    .line 36
    .line 37
    .line 38
    const p2, 0x7f0f0003

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, p3, p1, p2}, Lcom/maxmpz/audioplayer/list/ListWidget;->y0(III)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_1
    const v0, 0x7f0d03b3

    .line 46
    .line 47
    .line 48
    if-ne p2, v0, :cond_3

    .line 49
    .line 50
    sget-object p1, Lׅ/q20;->d0:Lׅ/pt1;

    .line 51
    .line 52
    invoke-virtual {p1, p3}, Lׅ/zf0;->у(I)V

    .line 53
    .line 54
    .line 55
    if-nez p4, :cond_2

    .line 56
    .line 57
    const p1, 0x7f080854

    .line 58
    .line 59
    .line 60
    const p2, 0x7f0f0029

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, p3, p1, p2}, Lcom/maxmpz/audioplayer/list/ListWidget;->y0(III)V

    .line 64
    .line 65
    .line 66
    :cond_2
    return-void

    .line 67
    :cond_3
    move-object v0, p0

    .line 68
    move-object v1, p1

    .line 69
    move v2, p2

    .line 70
    move v3, p3

    .line 71
    move v4, p4

    .line 72
    move-object v5, p5

    .line 73
    invoke-super/range {v0 .. v5}, Lׅ/vl0;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object p1, v0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 77
    .line 78
    move-object v6, v5

    .line 79
    move v5, v4

    .line 80
    move v4, v3

    .line 81
    move v3, v2

    .line 82
    move-object v2, v1

    .line 83
    move-object v1, p1

    .line 84
    invoke-virtual/range {v1 .. v6}, Lׅ/n21;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 7

    .line 1
    invoke-super {p0}, Lׅ/vl0;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 5
    .line 6
    iget-object v1, v0, Lׅ/n21;->р:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    invoke-interface {v1, v0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    sget-object v1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 12
    .line 13
    iput-object v1, v0, Lׅ/n21;->О:Lcom/maxmpz/widget/StateBus;

    .line 14
    .line 15
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 16
    .line 17
    iput-object v1, v0, Lׅ/n21;->Р:Lcom/maxmpz/widget/MsgBus;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    iput v1, v0, Lׅ/n21;->e:I

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    iput-object v2, v0, Lׅ/n21;->f:Landroid/net/Uri;

    .line 24
    .line 25
    iput-boolean v1, v0, Lׅ/n21;->g:Z

    .line 26
    .line 27
    const/4 v3, -0x1

    .line 28
    iput v3, v0, Lׅ/n21;->h:I

    .line 29
    .line 30
    iput-object v2, v0, Lׅ/n21;->i:Landroid/net/Uri;

    .line 31
    .line 32
    iput-boolean v1, v0, Lׅ/n21;->j:Z

    .line 33
    .line 34
    iput v1, v0, Lׅ/n21;->k:I

    .line 35
    .line 36
    iput v1, v0, Lׅ/n21;->l:I

    .line 37
    .line 38
    iget-object v3, v0, Lׅ/n21;->L:Lׅ/v8;

    .line 39
    .line 40
    const/4 v4, 0x2

    .line 41
    invoke-virtual {v3, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 42
    .line 43
    .line 44
    iput-boolean v1, v0, Lׅ/n21;->a:Z

    .line 45
    .line 46
    iput v1, v0, Lׅ/n21;->b:I

    .line 47
    .line 48
    iput-boolean v1, v0, Lׅ/n21;->d:Z

    .line 49
    .line 50
    iput-boolean v1, v0, Lׅ/n21;->v:Z

    .line 51
    .line 52
    const/4 v4, 0x1

    .line 53
    invoke-virtual {v3, v4}, Landroid/os/Handler;->removeMessages(I)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Lׅ/n21;->O()V

    .line 57
    .line 58
    .line 59
    iget-object v3, v0, Lׅ/n21;->c:Lׅ/bx;

    .line 60
    .line 61
    iget v4, v3, Lׅ/bx;->A:I

    .line 62
    .line 63
    const/4 v5, 0x0

    .line 64
    :goto_0
    if-ge v5, v4, :cond_1

    .line 65
    .line 66
    iget-object v6, v3, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v6, [Lׅ/sd;

    .line 69
    .line 70
    aget-object v6, v6, v5

    .line 71
    .line 72
    if-eqz v6, :cond_0

    .line 73
    .line 74
    invoke-virtual {v6}, Lׅ/sd;->i0()V

    .line 75
    .line 76
    .line 77
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    invoke-virtual {v3}, Lׅ/bx;->clear()V

    .line 81
    .line 82
    .line 83
    iput-object v2, v0, Lׅ/n21;->O:Lׅ/sd;

    .line 84
    .line 85
    iput-object v2, v0, Lׅ/n21;->о:Lׅ/sd;

    .line 86
    .line 87
    iput-object v2, v0, Lׅ/n21;->o:Lׅ/С;

    .line 88
    .line 89
    iput-boolean v1, v0, Lׅ/n21;->n:Z

    .line 90
    .line 91
    iget-object v0, v0, Lׅ/n21;->X:Lׅ/i;

    .line 92
    .line 93
    invoke-virtual {v0}, Lׅ/i;->К()V

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method public final s(Lׅ/s51;Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/n21;->о:Lׅ/sd;

    .line 4
    .line 5
    instance-of v1, v0, Lׅ/z11;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const-string v1, "null cannot be cast to non-null type com.maxmpz.audioplayer.list.Page.PageItemViewClickSupport"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    check-cast v0, Lׅ/z11;

    .line 15
    .line 16
    invoke-interface {v0, p1, p2}, Lׅ/z11;->y(Lׅ/s51;Landroid/view/View;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    :goto_0
    if-nez v0, :cond_1

    .line 23
    .line 24
    invoke-super {p0, p1, p2}, Lׅ/vl0;->s(Lׅ/s51;Landroid/view/View;)Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    return p1

    .line 32
    :cond_1
    return v0
.end method

.method public final s0()Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lׅ/vl0;->L:Lcom/maxmpz/widget/StateBus;

    .line 15
    .line 16
    const v2, 0x7f0d0087

    .line 17
    .line 18
    .line 19
    invoke-interface {v0, v2}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    iget-boolean v0, p0, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    iget-object v0, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lׅ/n21;->X(Z)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    return v0

    .line 36
    :cond_0
    const/4 v0, 0x1

    .line 37
    return v0

    .line 38
    :cond_1
    return v1
.end method

.method public final smoothScrollToPosition(I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 2
    .line 3
    invoke-virtual {p1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    instance-of v0, p1, Lׅ/k0;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    instance-of p1, p1, Lׅ/jo0;

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    const/4 p1, -0x1

    .line 16
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->Z(I)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final t(Lׅ/s51;Landroid/view/View;)Z
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/n21;->о:Lׅ/sd;

    .line 4
    .line 5
    instance-of v1, v0, Lׅ/С;

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    if-eqz v1, :cond_4

    .line 10
    .line 11
    const-string v1, "null cannot be cast to non-null type com.maxmpz.audioplayer.list.Page.PageItemViewLongClickSupport"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    move-object v5, v0

    .line 17
    check-cast v5, Lׅ/С;

    .line 18
    .line 19
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const v1, 0x7f0d057e

    .line 24
    .line 25
    .line 26
    if-ne v0, v1, :cond_0

    .line 27
    .line 28
    iget-object v0, v5, Lׅ/sd;->A:Landroid/content/Context;

    .line 29
    .line 30
    const v1, 0x7f0d0037

    .line 31
    .line 32
    .line 33
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    const/4 v8, 0x0

    .line 38
    const/4 v9, 0x0

    .line 39
    const v6, 0x7f0d0060

    .line 40
    .line 41
    .line 42
    const/4 v7, 0x0

    .line 43
    invoke-interface/range {v4 .. v9}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :goto_0
    const/4 v3, 0x1

    .line 47
    goto :goto_3

    .line 48
    :cond_0
    const v1, 0x7f0d001e

    .line 49
    .line 50
    .line 51
    if-ne v0, v1, :cond_3

    .line 52
    .line 53
    sget-object v0, Lׅ/p20;->q2:Lׅ/zf0;

    .line 54
    .line 55
    sget-object v1, Lׅ/mi0;->В:Ljava/nio/ByteBuffer;

    .line 56
    .line 57
    const/4 v3, 0x2

    .line 58
    invoke-static {v1, v3}, Lׅ/ik1;->В(Ljava/nio/ByteBuffer;I)I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-lt v3, v2, :cond_1

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    const/4 v3, 0x4

    .line 66
    invoke-virtual {v1, v3}, Ljava/nio/ByteBuffer;->getInt(I)I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-ne v1, v3, :cond_2

    .line 71
    .line 72
    :goto_1
    iget v0, v0, Lׅ/zf0;->А:I

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_2
    iget v0, v0, Lׅ/zf0;->B:I

    .line 76
    .line 77
    :goto_2
    invoke-virtual {v5, v0}, Lׅ/С;->z0(I)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_3
    const v1, 0x7f0d0021

    .line 82
    .line 83
    .line 84
    if-ne v0, v1, :cond_4

    .line 85
    .line 86
    invoke-virtual {v5}, Lׅ/С;->A0()Z

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    :cond_4
    :goto_3
    if-nez v3, :cond_5

    .line 91
    .line 92
    invoke-super {p0, p1, p2}, Lׅ/vl0;->t(Lׅ/s51;Landroid/view/View;)Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-eqz p1, :cond_5

    .line 97
    .line 98
    return v2

    .line 99
    :cond_5
    return v3
.end method

.method public final t0(Ljava/lang/Class;)Ljava/lang/Class;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/n21;->о:Lׅ/sd;

    .line 4
    .line 5
    instance-of v1, v0, Lׅ/oo0;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    instance-of v0, v0, Lׅ/С;

    .line 10
    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    sget-object v0, Lׅ/q20;->o:Lׅ/mt1;

    .line 14
    .line 15
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    :cond_0
    const-class v0, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase$PowerListHeaderToItemTransition$PowerListForwardSwipeHeaderToItemTransition;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    const-class p1, Lcom/maxmpz/widget/list/PowerListSharedItemTransition$PowerListSharedMoveDownForwardItemTransition;

    .line 28
    .line 29
    return-object p1

    .line 30
    :cond_1
    const-class v0, Lcom/maxmpz/widget/list/PowerListHeaderToItemTransitionBase$PowerListHeaderToItemTransition$PowerListBackSwipeHeaderToItemTransition;

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    const-class p1, Lcom/maxmpz/widget/list/PowerListSharedItemTransition$PowerListSharedMoveDownReverseItemTransition;

    .line 39
    .line 40
    :cond_2
    return-object p1
.end method

.method public final x0()V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/vl0;->v0:Lׅ/s52;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/s52;->B:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lcom/maxmpz/audioplayer/list/ListWidget;

    .line 6
    .line 7
    iget-object v2, v0, Lׅ/s52;->А:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, Lׅ/zb;

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    goto :goto_2

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v5, 0x1

    .line 20
    if-eqz v3, :cond_3

    .line 21
    .line 22
    iget-boolean v3, p0, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 23
    .line 24
    if-eqz v3, :cond_2

    .line 25
    .line 26
    iget-object v3, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 27
    .line 28
    iget-object v6, v3, Lׅ/n21;->о:Lׅ/sd;

    .line 29
    .line 30
    if-nez v6, :cond_1

    .line 31
    .line 32
    iget-object v6, v3, Lׅ/n21;->O:Lׅ/sd;

    .line 33
    .line 34
    if-nez v6, :cond_1

    .line 35
    .line 36
    iget v6, v3, Lׅ/n21;->e:I

    .line 37
    .line 38
    if-nez v6, :cond_1

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {v3, v5}, Lׅ/n21;->X(Z)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    :goto_0
    if-eqz v3, :cond_3

    .line 47
    .line 48
    :cond_2
    const/4 v3, 0x1

    .line 49
    goto :goto_1

    .line 50
    :cond_3
    const/4 v3, 0x0

    .line 51
    :goto_1
    if-eqz v3, :cond_4

    .line 52
    .line 53
    iget-boolean v3, v0, Lׅ/s52;->В:Z

    .line 54
    .line 55
    if-nez v3, :cond_5

    .line 56
    .line 57
    iput-boolean v5, v0, Lׅ/s52;->В:Z

    .line 58
    .line 59
    invoke-virtual {v2, v1}, Lׅ/zb;->B(Lׅ/xb;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_4
    iget-boolean v3, v0, Lׅ/s52;->В:Z

    .line 64
    .line 65
    if-eqz v3, :cond_5

    .line 66
    .line 67
    iput-boolean v4, v0, Lׅ/s52;->В:Z

    .line 68
    .line 69
    invoke-virtual {v2, v1}, Lׅ/zb;->х(Lׅ/xb;)V

    .line 70
    .line 71
    .line 72
    :cond_5
    :goto_2
    return-void
.end method

.method public final y0(III)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const v2, 0x7f0f001c

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    if-ltz p1, :cond_0

    .line 17
    .line 18
    array-length v2, v1

    .line 19
    if-ge p1, v2, :cond_0

    .line 20
    .line 21
    invoke-static {v0, p3, p1}, Lcom/maxmpz/utils/AUtils;->D(Landroid/content/Context;II)I

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    const v2, 0x7f0803b6

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    aget-object p1, v1, p1

    .line 37
    .line 38
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {p1, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const/4 v1, 0x2

    .line 47
    new-array v1, v1, [Ljava/lang/Object;

    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    aput-object p2, v1, v3

    .line 51
    .line 52
    const/4 p2, 0x1

    .line 53
    aput-object p1, v1, p2

    .line 54
    .line 55
    invoke-static {v2, v1}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iget-object p2, p0, Lׅ/vl0;->G:Lcom/maxmpz/widget/MsgBus;

    .line 60
    .line 61
    new-instance v1, Lׅ/n12;

    .line 62
    .line 63
    const v2, 0x7f08013d

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-direct {v1, v0, p1}, Lׅ/n12;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const p1, 0x7f0d0056

    .line 74
    .line 75
    .line 76
    const/16 v0, 0xbb8

    .line 77
    .line 78
    invoke-interface {p2, p1, p3, v0, v1}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    :cond_0
    return-void
.end method

.method public final О()F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/n21;->o:Lׅ/С;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/sd;->р:Lׅ/aj0;

    .line 8
    .line 9
    check-cast v0, Lׅ/P;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget v0, v0, Lׅ/P;->n:F

    .line 14
    .line 15
    return v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0
.end method

.method public final С(ZZZ)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lׅ/vl0;->С(ZZZ)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/maxmpz/audioplayer/list/ListWidget;->z0:Lׅ/n21;

    .line 5
    .line 6
    invoke-virtual {p2, p1}, Lׅ/n21;->р(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
