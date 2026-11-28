.class public final Lcom/maxmpz/widget/player/EqKnobsList;
.super Lcom/maxmpz/widget/list/PowerList;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/StateBus;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;
.implements Lׅ/pk0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/maxmpz/widget/player/EqKnobsList$NewDataLoadedTrans;
    }
.end annotation


# static fields
.field public static final synthetic Q:I


# instance fields
.field public D:I

.field public E:I

.field public F:Z

.field public G:Z

.field public I:I

.field public J:Z

.field public L:Z

.field public final M:Lׅ/z4;

.field public final N:Lׅ/Н;

.field public q:I

.field public r:[Lcom/maxmpz/dsp/data/Band;

.field public final s:Lcom/maxmpz/widget/MsgBus;

.field public final t:Lׅ/u62;

.field public u:Lcom/maxmpz/widget/MsgBus;

.field public v:Lcom/maxmpz/widget/StateBus;

.field public final w:Lcom/maxmpz/widget/player/В;

.field public z:I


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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/EqKnobsList;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/EqKnobsList;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/list/PowerList;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/high16 p2, -0x80000000

    .line 4
    iput p2, p0, Lcom/maxmpz/widget/player/EqKnobsList;->q:I

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p2

    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    move-result-object p2

    iput-object p2, p0, Lcom/maxmpz/widget/player/EqKnobsList;->s:Lcom/maxmpz/widget/MsgBus;

    .line 6
    sget-object p2, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    iput-object p2, p0, Lcom/maxmpz/widget/player/EqKnobsList;->u:Lcom/maxmpz/widget/MsgBus;

    .line 7
    sget-object p2, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    iput-object p2, p0, Lcom/maxmpz/widget/player/EqKnobsList;->v:Lcom/maxmpz/widget/StateBus;

    .line 8
    new-instance p2, Lׅ/z4;

    const/16 p3, 0x16

    invoke-direct {p2, p3, p0}, Lׅ/z4;-><init>(ILjava/lang/Object;)V

    iput-object p2, p0, Lcom/maxmpz/widget/player/EqKnobsList;->M:Lׅ/z4;

    .line 9
    new-instance p2, Lׅ/Н;

    const/16 p3, 0x19

    invoke-direct {p2, p3, p0}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    iput-object p2, p0, Lcom/maxmpz/widget/player/EqKnobsList;->N:Lׅ/Н;

    .line 10
    invoke-static {p1}, Lׅ/oz1;->B(Landroid/content/Context;)Lׅ/u62;

    move-result-object p2

    iput-object p2, p0, Lcom/maxmpz/widget/player/EqKnobsList;->t:Lׅ/u62;

    .line 11
    new-instance p3, Lcom/maxmpz/widget/player/В;

    invoke-direct {p3, p0, p1, p2}, Lcom/maxmpz/widget/player/В;-><init>(Lcom/maxmpz/widget/player/EqKnobsList;Landroid/content/Context;Lׅ/u62;)V

    iput-object p3, p0, Lcom/maxmpz/widget/player/EqKnobsList;->w:Lcom/maxmpz/widget/player/В;

    const/4 p1, 0x1

    .line 12
    new-instance p2, Lׅ/bx;

    invoke-direct {p2, p1, p1}, Lׅ/bx;-><init>(IZ)V

    .line 13
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 14
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/EqKnobsList;->l0()Lׅ/k32;

    move-result-object p2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    iget-object p3, p2, Lׅ/k32;->A:Ljava/lang/Object;

    check-cast p3, Lׅ/aj0;

    iget-object p4, p2, Lׅ/k32;->X:Ljava/lang/Object;

    check-cast p4, Lׅ/a61;

    iget-object p2, p2, Lׅ/k32;->x:Ljava/lang/Object;

    check-cast p2, Lׅ/x61;

    invoke-virtual {p1, p3, p4, p2}, Lׅ/l32;->Х(Lׅ/aj0;Lׅ/a61;Lׅ/x61;)V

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

    .line 16
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/player/EqKnobsList;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final M(IIZ)V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->J:Z

    .line 2
    .line 3
    if-eq v0, p3, :cond_0

    .line 4
    .line 5
    const/4 v4, 0x0

    .line 6
    const/4 v5, 0x0

    .line 7
    iget-object v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->s:Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    const v2, 0x7f0d0162

    .line 10
    .line 11
    .line 12
    move-object v1, p0

    .line 13
    move v3, p3

    .line 14
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iput-boolean p3, p0, Lcom/maxmpz/widget/player/EqKnobsList;->J:Z

    .line 18
    .line 19
    :cond_0
    const v2, 0x7f0d0165

    .line 20
    .line 21
    .line 22
    const/4 v5, 0x0

    .line 23
    iget-object v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->s:Lcom/maxmpz/widget/MsgBus;

    .line 24
    .line 25
    move-object v1, p0

    .line 26
    move v4, p1

    .line 27
    move v3, p2

    .line 28
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final N(Z)V
    .locals 7

    .line 1
    const p1, 0x7f0400da

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/maxmpz/widget/player/EqKnobsList;->I:I

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const v0, 0x7f0d015d

    .line 11
    .line 12
    .line 13
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget v4, p0, Lcom/maxmpz/widget/player/EqKnobsList;->I:I

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    const/4 v6, 0x0

    .line 24
    const v3, 0x7f0d017e

    .line 25
    .line 26
    .line 27
    move-object v2, p0

    .line 28
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final b()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/list/PowerList;->b()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/EqKnobsList;->k0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final d()Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-boolean v1, p0, Lcom/maxmpz/widget/player/EqKnobsList;->L:Z

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    return v0
.end method

.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-virtual {p1, v3, v3, v1, v2}, Landroid/graphics/Canvas;->clipRect(IIII)Z

    .line 15
    .line 16
    .line 17
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final g()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/EqKnobsList;->k0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final getStateMsgBus()Lcom/maxmpz/widget/MsgBus;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->s:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h(Z)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/list/PowerList;->Y(I)V

    .line 3
    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x0

    .line 9
    iget-object v1, p0, Lcom/maxmpz/widget/player/EqKnobsList;->s:Lcom/maxmpz/widget/MsgBus;

    .line 10
    .line 11
    const v3, 0x7f0d0161

    .line 12
    .line 13
    .line 14
    const/4 v4, 0x1

    .line 15
    move-object v2, p0

    .line 16
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final k0()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->G:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    instance-of v1, v0, Lׅ/ov;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    check-cast v0, Lׅ/ov;

    .line 16
    .line 17
    invoke-interface {v0}, Lׅ/ov;->X()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-interface {v0}, Lׅ/ov;->о()Lׅ/dv0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lׅ/dv0;->X()V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/EqKnobsList;->n0()V

    .line 31
    .line 32
    .line 33
    :cond_1
    return-void
.end method

.method public final l0()Lׅ/k32;
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lׅ/sz;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    .line 16
    .line 17
    invoke-direct {v1, p0, v2}, Lׅ/sz;-><init>(Lcom/maxmpz/widget/player/EqKnobsList;F)V

    .line 18
    .line 19
    .line 20
    new-instance v2, Lׅ/z12;

    .line 21
    .line 22
    new-instance v3, Lׅ/k90;

    .line 23
    .line 24
    new-instance v4, Lׅ/qo;

    .line 25
    .line 26
    invoke-direct {v4, v0}, Lׅ/qo;-><init>(Landroid/content/Context;)V

    .line 27
    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    invoke-direct {v3, v4, v0}, Lׅ/k90;-><init>(Lׅ/qo;Z)V

    .line 31
    .line 32
    .line 33
    invoke-direct {v2, v3}, Lׅ/z12;-><init>(Lׅ/fc;)V

    .line 34
    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    iput-boolean v0, v2, Lׅ/z12;->d:Z

    .line 38
    .line 39
    new-instance v0, Lׅ/k32;

    .line 40
    .line 41
    iget-object v3, p0, Lcom/maxmpz/widget/player/EqKnobsList;->w:Lcom/maxmpz/widget/player/В;

    .line 42
    .line 43
    const/4 v4, 0x0

    .line 44
    invoke-direct {v0, v1, v3, v2, v4}, Lׅ/k32;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 45
    .line 46
    .line 47
    return-object v0
.end method

.method public final m()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/EqKnobsList;->n0()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final m0(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->v:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    sget-object v1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    const v1, 0x7f0d047a

    .line 9
    .line 10
    .line 11
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, [Lcom/maxmpz/dsp/data/Band;

    .line 16
    .line 17
    const v2, 0x7f0d05af

    .line 18
    .line 19
    .line 20
    invoke-interface {v0, v2}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    const v3, 0x7f0d0108

    .line 27
    .line 28
    .line 29
    invoke-interface {v0, v3}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v0, 0x0

    .line 38
    :goto_0
    iget-object v3, p0, Lcom/maxmpz/widget/player/EqKnobsList;->w:Lcom/maxmpz/widget/player/В;

    .line 39
    .line 40
    invoke-virtual {v3, v1, v2, v0, p1}, Lcom/maxmpz/widget/player/В;->c([Lcom/maxmpz/dsp/data/Band;ZZZ)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final n0()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->F:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->F:Z

    .line 7
    .line 8
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 9
    .line 10
    invoke-virtual {v0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    instance-of v1, v0, Lׅ/ov;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    check-cast v0, Lׅ/ov;

    .line 19
    .line 20
    invoke-interface {v0}, Lׅ/ov;->X()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-interface {v0}, Lׅ/ov;->о()Lׅ/dv0;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lׅ/dv0;->у()V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

.method public final o0(I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->r:[Lcom/maxmpz/dsp/data/Band;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    add-int/lit8 p1, p1, -0x1

    .line 6
    .line 7
    if-ltz p1, :cond_1

    .line 8
    .line 9
    array-length v1, v0

    .line 10
    if-ge p1, v1, :cond_1

    .line 11
    .line 12
    aget-object p1, v0, p1

    .line 13
    .line 14
    iget-boolean p1, p1, Lcom/maxmpz/dsp/data/Band;->К:Z

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const v0, 0x7f0d015d

    .line 23
    .line 24
    .line 25
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/EqKnobsList;->L:Z

    .line 30
    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    const p1, 0x7f080a61

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const p1, 0x7f080a62

    .line 38
    .line 39
    .line 40
    :goto_0
    const v0, 0x7f080117

    .line 41
    .line 42
    .line 43
    filled-new-array {v0, p1}, [I

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    const v3, 0x7f0d0056

    .line 48
    .line 49
    .line 50
    const v4, 0x7f010a6a

    .line 51
    .line 52
    .line 53
    const/4 v5, 0x0

    .line 54
    move-object v2, p0

    .line 55
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :cond_1
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lׅ/cx1;->В(Landroid/content/Context;)Lׅ/bx1;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lׅ/bx1;->A()Lׅ/bx1;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0, p0}, Lׅ/bx1;->А(Lcom/maxmpz/widget/StateBus;)V

    .line 14
    .line 15
    .line 16
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const v1, 0x7f0d0036

    .line 24
    .line 25
    .line 26
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    iput-object v1, p0, Lcom/maxmpz/widget/player/EqKnobsList;->u:Lcom/maxmpz/widget/MsgBus;

    .line 31
    .line 32
    const v1, 0x7f0d0035

    .line 33
    .line 34
    .line 35
    invoke-static {v0, v1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iput-object v1, p0, Lcom/maxmpz/widget/player/EqKnobsList;->v:Lcom/maxmpz/widget/StateBus;

    .line 40
    .line 41
    iget-object v1, p0, Lcom/maxmpz/widget/player/EqKnobsList;->s:Lcom/maxmpz/widget/MsgBus;

    .line 42
    .line 43
    invoke-interface {v1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, Lcom/maxmpz/widget/player/EqKnobsList;->v:Lcom/maxmpz/widget/StateBus;

    .line 47
    .line 48
    invoke-interface {v1}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-interface {v1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const v2, 0x7f0b0083

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    iput v1, p0, Lcom/maxmpz/widget/player/EqKnobsList;->z:I

    .line 67
    .line 68
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 69
    .line 70
    const/16 v2, 0x22

    .line 71
    .line 72
    const/high16 v3, 0x43480000    # 200.0f

    .line 73
    .line 74
    if-lt v1, v2, :cond_0

    .line 75
    .line 76
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    const/4 v1, 0x2

    .line 85
    invoke-static {v1, v3, v0}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    float-to-int v0, v0

    .line 90
    goto :goto_0

    .line 91
    :cond_0
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    iget v0, v0, Landroid/util/DisplayMetrics;->scaledDensity:F

    .line 100
    .line 101
    mul-float v0, v0, v3

    .line 102
    .line 103
    invoke-static {v0}, Lkotlin/math/MathKt;->А(F)I

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    :goto_0
    iput v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->E:I

    .line 108
    .line 109
    const/4 v0, 0x0

    .line 110
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/EqKnobsList;->m0(Z)V

    .line 111
    .line 112
    .line 113
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 9

    .line 1
    const v4, 0x7f0d00f1

    .line 2
    .line 3
    .line 4
    const/4 v5, 0x0

    .line 5
    if-ne p2, v4, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, v5}, Lcom/maxmpz/widget/player/EqKnobsList;->m0(Z)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const v4, 0x7f0d00f3

    .line 12
    .line 13
    .line 14
    const/4 v6, 0x1

    .line 15
    if-ne p2, v4, :cond_4

    .line 16
    .line 17
    if-ne p3, v6, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    :goto_0
    if-ne p4, v6, :cond_2

    .line 23
    .line 24
    const/4 v5, 0x1

    .line 25
    :cond_2
    if-eqz v0, :cond_3

    .line 26
    .line 27
    invoke-virtual {p0, v5}, Lcom/maxmpz/widget/player/EqKnobsList;->m0(Z)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_3
    invoke-virtual {p0, v6}, Lcom/maxmpz/widget/player/EqKnobsList;->q0(Z)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_4
    const v4, 0x7f0d00f7

    .line 36
    .line 37
    .line 38
    iget-object v7, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 39
    .line 40
    if-ne p2, v4, :cond_6

    .line 41
    .line 42
    const v0, 0x7f0d0108

    .line 43
    .line 44
    .line 45
    if-ne p3, v0, :cond_14

    .line 46
    .line 47
    if-ne p4, v6, :cond_5

    .line 48
    .line 49
    const/4 v5, 0x1

    .line 50
    :cond_5
    iget-object v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->w:Lcom/maxmpz/widget/player/В;

    .line 51
    .line 52
    iput-boolean v5, v0, Lcom/maxmpz/widget/player/В;->p:Z

    .line 53
    .line 54
    invoke-virtual {v7}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-static {v2, v0}, Lׅ/s21;->I(Lׅ/aj0;Lׅ/t51;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_6
    const v4, 0x7f0d0171

    .line 63
    .line 64
    .line 65
    iget-object v8, p0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 66
    .line 67
    if-ne p2, v4, :cond_8

    .line 68
    .line 69
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 70
    .line 71
    if-nez v0, :cond_7

    .line 72
    .line 73
    invoke-static {v8}, Lׅ/wn1;->B(Lׅ/wn1;)Z

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_7
    if-ne v0, v6, :cond_14

    .line 78
    .line 79
    invoke-virtual {v8, v6}, Lׅ/wn1;->х(Z)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_8
    const v4, 0x7f0d0172

    .line 84
    .line 85
    .line 86
    if-ne p2, v4, :cond_c

    .line 87
    .line 88
    if-eqz p3, :cond_b

    .line 89
    .line 90
    if-eq p3, v6, :cond_9

    .line 91
    .line 92
    goto/16 :goto_3

    .line 93
    .line 94
    :cond_9
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 95
    .line 96
    if-nez v0, :cond_14

    .line 97
    .line 98
    if-ltz p4, :cond_a

    .line 99
    .line 100
    invoke-virtual {v7}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {v7, v0, p4}, Lׅ/ej0;->у(Lׅ/aj0;I)Lׅ/s51;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    if-eqz v0, :cond_a

    .line 109
    .line 110
    iget v2, v0, Lׅ/s51;->А:I

    .line 111
    .line 112
    const v3, 0x7f0d044a

    .line 113
    .line 114
    .line 115
    if-ne v2, v3, :cond_a

    .line 116
    .line 117
    invoke-virtual {v8, v0, v6, v5, v5}, Lׅ/wn1;->A(Lׅ/s51;ZZZ)Z

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :cond_a
    invoke-static {v8}, Lׅ/wn1;->B(Lׅ/wn1;)Z

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :cond_b
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 126
    .line 127
    if-ne v0, v6, :cond_14

    .line 128
    .line 129
    invoke-virtual {v8, v6}, Lׅ/wn1;->х(Z)V

    .line 130
    .line 131
    .line 132
    return-void

    .line 133
    :cond_c
    const v2, 0x7f0d017d

    .line 134
    .line 135
    .line 136
    if-ne p2, v2, :cond_d

    .line 137
    .line 138
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 139
    .line 140
    if-ne v0, v6, :cond_14

    .line 141
    .line 142
    invoke-virtual {v8, v6}, Lׅ/wn1;->х(Z)V

    .line 143
    .line 144
    .line 145
    return-void

    .line 146
    :cond_d
    const v2, 0x7f0d016f

    .line 147
    .line 148
    .line 149
    if-ne p2, v2, :cond_e

    .line 150
    .line 151
    invoke-virtual {v8, v6, v6}, Lׅ/wn1;->у(ZZ)V

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :cond_e
    const v2, 0x7f0d0170

    .line 156
    .line 157
    .line 158
    if-ne p2, v2, :cond_f

    .line 159
    .line 160
    invoke-virtual {v8, v5, v6}, Lׅ/wn1;->у(ZZ)V

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :cond_f
    const v2, 0x7f0d03b2

    .line 165
    .line 166
    .line 167
    if-ne p2, v2, :cond_10

    .line 168
    .line 169
    invoke-virtual {v8}, Lׅ/wn1;->K()V

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :cond_10
    const v2, 0x7f0d0176

    .line 174
    .line 175
    .line 176
    if-ne p2, v2, :cond_11

    .line 177
    .line 178
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 179
    .line 180
    if-ne v0, v6, :cond_14

    .line 181
    .line 182
    iget v0, v7, Lׅ/ej0;->x:I

    .line 183
    .line 184
    if-nez v0, :cond_14

    .line 185
    .line 186
    iget v0, v8, Lׅ/wn1;->B:I

    .line 187
    .line 188
    if-lez v0, :cond_14

    .line 189
    .line 190
    invoke-virtual {v8}, Lׅ/wn1;->X()[J

    .line 191
    .line 192
    .line 193
    move-result-object v5

    .line 194
    if-eqz v5, :cond_14

    .line 195
    .line 196
    array-length v0, v5

    .line 197
    if-lez v0, :cond_14

    .line 198
    .line 199
    invoke-virtual {v8}, Lׅ/wn1;->Х()Z

    .line 200
    .line 201
    .line 202
    iget-object v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->u:Lcom/maxmpz/widget/MsgBus;

    .line 203
    .line 204
    const/4 v3, 0x0

    .line 205
    const/4 v4, 0x0

    .line 206
    const v2, 0x7f0d0477

    .line 207
    .line 208
    .line 209
    move-object v1, p0

    .line 210
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    return-void

    .line 214
    :cond_11
    const v2, 0x7f0d051e

    .line 215
    .line 216
    .line 217
    if-ne p2, v2, :cond_14

    .line 218
    .line 219
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 220
    .line 221
    if-ne v0, v6, :cond_14

    .line 222
    .line 223
    iget v0, v7, Lׅ/ej0;->x:I

    .line 224
    .line 225
    if-nez v0, :cond_14

    .line 226
    .line 227
    iget v0, v8, Lׅ/wn1;->B:I

    .line 228
    .line 229
    if-lez v0, :cond_14

    .line 230
    .line 231
    invoke-virtual {v8}, Lׅ/wn1;->X()[J

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    iget-object v2, p0, Lcom/maxmpz/widget/player/EqKnobsList;->r:[Lcom/maxmpz/dsp/data/Band;

    .line 236
    .line 237
    if-eqz v0, :cond_14

    .line 238
    .line 239
    array-length v3, v0

    .line 240
    if-lez v3, :cond_14

    .line 241
    .line 242
    if-eqz v2, :cond_14

    .line 243
    .line 244
    array-length v3, v2

    .line 245
    const/4 v4, 0x2

    .line 246
    if-le v3, v4, :cond_14

    .line 247
    .line 248
    aget-wide v3, v0, v5

    .line 249
    .line 250
    long-to-int v4, v3

    .line 251
    array-length v3, v2

    .line 252
    :goto_1
    if-ge v5, v3, :cond_13

    .line 253
    .line 254
    aget-object v7, v2, v5

    .line 255
    .line 256
    iget v8, v7, Lcom/maxmpz/dsp/data/Band;->Х:I

    .line 257
    .line 258
    if-ne v8, v4, :cond_12

    .line 259
    .line 260
    goto :goto_2

    .line 261
    :cond_12
    add-int/lit8 v5, v5, 0x1

    .line 262
    .line 263
    goto :goto_1

    .line 264
    :cond_13
    const/4 v7, 0x0

    .line 265
    :goto_2
    if-eqz v7, :cond_14

    .line 266
    .line 267
    iget-boolean v2, v7, Lcom/maxmpz/dsp/data/Band;->A:Z

    .line 268
    .line 269
    if-eqz v2, :cond_14

    .line 270
    .line 271
    iget-boolean v2, v7, Lcom/maxmpz/dsp/data/Band;->К:Z

    .line 272
    .line 273
    xor-int/lit8 v3, v2, 0x1

    .line 274
    .line 275
    move-object v5, v0

    .line 276
    iget-object v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->u:Lcom/maxmpz/widget/MsgBus;

    .line 277
    .line 278
    const v2, 0x7f0d051c

    .line 279
    .line 280
    .line 281
    const/4 v4, 0x0

    .line 282
    move-object v1, p0

    .line 283
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 284
    .line 285
    .line 286
    :cond_14
    :goto_3
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lׅ/cx1;->В(Landroid/content/Context;)Lׅ/bx1;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lׅ/bx1;->A()Lׅ/bx1;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0, p0}, Lׅ/bx1;->В(Lcom/maxmpz/widget/StateBus;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->s:Lcom/maxmpz/widget/MsgBus;

    .line 17
    .line 18
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->v:Lcom/maxmpz/widget/StateBus;

    .line 22
    .line 23
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 28
    .line 29
    .line 30
    invoke-super {p0}, Lcom/maxmpz/widget/list/PowerList;->onDetachedFromWindow()V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-interface {v0, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-super {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/list/PowerList;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    if-eq p4, p2, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    sub-int/2addr p2, p1

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    sub-int/2addr p2, p1

    .line 16
    iget-object p1, p0, Lcom/maxmpz/widget/player/EqKnobsList;->w:Lcom/maxmpz/widget/player/В;

    .line 17
    .line 18
    const/4 p3, 0x1

    .line 19
    invoke-virtual {p1, p3}, Lcom/maxmpz/widget/player/В;->o(I)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/player/EqKnobsList;->p0(II)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iput p1, p0, Lcom/maxmpz/widget/player/EqKnobsList;->D:I

    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final p0(II)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->t:Lׅ/u62;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/u62;->B(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lcom/maxmpz/widget/player/EqKnobsList;->w:Lcom/maxmpz/widget/player/В;

    .line 10
    .line 11
    invoke-virtual {v1, p1}, Lcom/maxmpz/widget/player/В;->о(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Lׅ/u62;->В(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {v0, v1, p1}, Lׅ/u62;->А(Landroid/view/View;I)Z

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Landroid/view/View;->forceLayout()V

    .line 22
    .line 23
    .line 24
    const/16 p1, 0x3e8

    .line 25
    .line 26
    if-nez p2, :cond_1

    .line 27
    .line 28
    const/16 p2, 0x3e8

    .line 29
    .line 30
    :cond_1
    const/4 v0, 0x0

    .line 31
    invoke-static {p1, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    const/high16 v0, 0x40000000    # 2.0f

    .line 36
    .line 37
    invoke-static {p2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    invoke-virtual {v1, p1, p2}, Landroid/view/View;->measure(II)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    invoke-virtual {v1}, Landroid/view/View;->forceLayout()V

    .line 49
    .line 50
    .line 51
    return p1
.end method

.method public final q(Z)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->q(Z)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    iget-object v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->s:Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    const v2, 0x7f0d0161

    .line 11
    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    move-object v1, p0

    .line 15
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final q0(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->N:Lׅ/Н;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->v:Lcom/maxmpz/widget/StateBus;

    .line 7
    .line 8
    sget-object v1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 9
    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const v1, 0x7f0d0108

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iget-object v1, p0, Lcom/maxmpz/widget/player/EqKnobsList;->w:Lcom/maxmpz/widget/player/В;

    .line 21
    .line 22
    iput-boolean p1, v1, Lcom/maxmpz/widget/player/В;->О:Z

    .line 23
    .line 24
    iput-boolean v0, v1, Lcom/maxmpz/widget/player/В;->p:Z

    .line 25
    .line 26
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 27
    .line 28
    invoke-virtual {p1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p1, v1}, Lׅ/s21;->I(Lׅ/aj0;Lׅ/t51;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final r(Z)V
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget p1, p0, Lcom/maxmpz/widget/player/EqKnobsList;->I:I

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const v0, 0x7f0d015d

    .line 12
    .line 13
    .line 14
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iget v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->I:I

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const/4 v2, 0x0

    .line 25
    const v3, 0x7f0d017f

    .line 26
    .line 27
    .line 28
    invoke-interface {p1, v3, v0, v1, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public final s(Lׅ/s51;Landroid/view/View;)Z
    .locals 3

    .line 1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/list/PowerList;->s(Lׅ/s51;Landroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    instance-of p2, p2, Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-virtual {p2, p1, v2, v1, v2}, Lׅ/wn1;->К(Lׅ/s51;ZZZ)Z

    .line 14
    .line 15
    .line 16
    return v0

    .line 17
    :cond_0
    iget p1, p1, Lׅ/s51;->В:I

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/EqKnobsList;->o0(I)V

    .line 20
    .line 21
    .line 22
    return v0
.end method

.method public final u(Lׅ/s51;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->u(Lׅ/s51;)V

    .line 2
    .line 3
    .line 4
    iget p1, p1, Lׅ/s51;->В:I

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/EqKnobsList;->o0(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final z(Lׅ/s51;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->z(Lׅ/s51;)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/EqKnobsList;->L:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    if-nez v0, :cond_2

    .line 15
    .line 16
    :cond_1
    iget p1, p1, Lׅ/s51;->А:I

    .line 17
    .line 18
    const v0, 0x7f0d0454

    .line 19
    .line 20
    .line 21
    if-ne p1, v0, :cond_2

    .line 22
    .line 23
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 24
    .line 25
    invoke-virtual {p1}, Lׅ/ej0;->X()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    const/4 v0, 0x3

    .line 30
    if-lt p1, v0, :cond_2

    .line 31
    .line 32
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    invoke-virtual {p1, v0, v1}, Lׅ/wn1;->В(ZZ)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    invoke-static {p0, v0}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 42
    .line 43
    .line 44
    :cond_2
    :goto_0
    return-void
.end method

.method public final К(Lׅ/s51;)Z
    .locals 10

    .line 1
    iget v0, p1, Lׅ/s51;->В:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-ltz v0, :cond_0

    .line 5
    .line 6
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->О:I

    .line 7
    .line 8
    and-int/lit8 v0, v0, -0x21

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    if-eq v0, v2, :cond_1

    .line 18
    .line 19
    :cond_0
    move-object v5, p0

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 22
    .line 23
    invoke-virtual {v0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v3, p0, Lcom/maxmpz/widget/list/PowerList;->y:Lׅ/x61;

    .line 28
    .line 29
    iget v4, p1, Lׅ/s51;->В:I

    .line 30
    .line 31
    instance-of v5, v0, Lׅ/ov;

    .line 32
    .line 33
    if-eqz v5, :cond_0

    .line 34
    .line 35
    instance-of v5, v3, Lׅ/z12;

    .line 36
    .line 37
    if-eqz v5, :cond_0

    .line 38
    .line 39
    iget v5, p1, Lׅ/s51;->А:I

    .line 40
    .line 41
    invoke-static {v0, v5, v4}, Lׅ/s21;->H(Lׅ/aj0;II)Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_0

    .line 46
    .line 47
    check-cast v0, Lׅ/ov;

    .line 48
    .line 49
    invoke-interface {v0}, Lׅ/ov;->о()Lׅ/dv0;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    move-object v7, v3

    .line 54
    check-cast v7, Lׅ/z12;

    .line 55
    .line 56
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const v3, 0x7f0c0024

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    iget-object v9, p0, Lcom/maxmpz/widget/player/EqKnobsList;->M:Lׅ/z4;

    .line 68
    .line 69
    move-object v5, p0

    .line 70
    move-object v6, p1

    .line 71
    invoke-virtual/range {v4 .. v9}, Lׅ/dv0;->А(Lcom/maxmpz/widget/list/PowerList;Lׅ/s51;Lׅ/z12;ILׅ/qv;)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_2

    .line 76
    .line 77
    invoke-static {p0, v1}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 78
    .line 79
    .line 80
    const/16 p1, 0x9

    .line 81
    .line 82
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->S(I)V

    .line 83
    .line 84
    .line 85
    iget-object p1, v5, Lcom/maxmpz/widget/list/PowerList;->Р:Lׅ/cr;

    .line 86
    .line 87
    invoke-virtual {p1}, Lׅ/cr;->А()V

    .line 88
    .line 89
    .line 90
    iput-boolean v2, v5, Lcom/maxmpz/widget/player/EqKnobsList;->G:Z

    .line 91
    .line 92
    return v2

    .line 93
    :cond_2
    :goto_0
    return v1
.end method
