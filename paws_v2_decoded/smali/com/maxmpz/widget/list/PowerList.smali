.class public Lcom/maxmpz/widget/list/PowerList;
.super Landroid/view/ViewGroup;
.source "_"

# interfaces
.implements Lׅ/p51;
.implements Lׅ/cn1;
.implements Lׅ/o61;
.implements Lׅ/n61;
.implements Lׅ/x51;
.implements Lׅ/cm1;
.implements Lׅ/rl;
.implements Lׅ/v61;
.implements Lׅ/xb;
.implements Lׅ/dn1;
.implements Lׅ/bn1;
.implements Lׅ/u61;
.implements Lׅ/m61;
.implements Lׅ/k61;


# instance fields
.field public A:I

.field public final B:Lׅ/ej0;

.field public C:Lcom/maxmpz/audioplayer/widget/Navbar;

.field public final H:Lׅ/wn1;

.field public final K:Lׅ/l32;

.field public O:Lׅ/ql0;

.field public P:Lׅ/ug0;

.field public final a:I

.field public final b:I

.field public final c:Lׅ/sb;

.field public d:Lׅ/ok0;

.field public e:Z

.field public final f:Lׅ/g31;

.field public g:Z

.field public h:Z

.field public i:Z

.field public j:Z

.field public k:Z

.field public l:Landroid/graphics/Rect;

.field public m:Landroid/graphics/Rect;

.field public n:Lׅ/xj;

.field public o:Lcom/maxmpz/widget/base/FastLayout;

.field public p:Z

.field public x:Z

.field public y:Lׅ/x61;

.field public О:I

.field public final Р:Lׅ/cr;

.field public С:I

.field public о:Lׅ/ql0;

.field public р:Lׅ/nl0;

.field public final с:Lׅ/fn1;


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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/list/PowerList;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/list/PowerList;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 4

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 5
    sget-object v1, Lׅ/cb0;->B:Lׅ/cb0;

    iput-object v1, p0, Lcom/maxmpz/widget/list/PowerList;->y:Lׅ/x61;

    .line 6
    new-instance v1, Lׅ/fn1;

    .line 7
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object v1, p0, Lcom/maxmpz/widget/list/PowerList;->с:Lׅ/fn1;

    const/4 v1, -0x1

    .line 9
    iput v1, p0, Lcom/maxmpz/widget/list/PowerList;->a:I

    .line 10
    iput v1, p0, Lcom/maxmpz/widget/list/PowerList;->b:I

    .line 11
    new-instance v2, Lׅ/l32;

    invoke-direct {v2, p0}, Lׅ/l32;-><init>(Lcom/maxmpz/widget/list/PowerList;)V

    iput-object v2, p0, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 12
    new-instance v2, Lׅ/wn1;

    invoke-direct {v2, p0}, Lׅ/wn1;-><init>(Lcom/maxmpz/widget/list/PowerList;)V

    iput-object v2, p0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 13
    new-instance v2, Lׅ/cr;

    invoke-direct {v2, p0}, Lׅ/cr;-><init>(Lcom/maxmpz/widget/list/PowerList;)V

    iput-object v2, p0, Lcom/maxmpz/widget/list/PowerList;->Р:Lׅ/cr;

    .line 14
    new-instance v2, Lׅ/ej0;

    invoke-direct {v2, p0}, Lׅ/ej0;-><init>(Lcom/maxmpz/widget/list/PowerList;)V

    iput-object v2, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    const/4 v2, 0x0

    if-nez p2, :cond_0

    if-nez p3, :cond_0

    if-eqz p4, :cond_2

    .line 15
    :cond_0
    sget-object v3, Lׅ/m91;->j0:[I

    invoke-virtual {p1, p2, v3, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    .line 16
    invoke-virtual {p1, v0, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    iput p2, p0, Lcom/maxmpz/widget/list/PowerList;->a:I

    const/4 p2, 0x2

    .line 17
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    iput p2, p0, Lcom/maxmpz/widget/list/PowerList;->b:I

    const/high16 p2, -0x1000000

    .line 18
    invoke-virtual {p1, v2, p2}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    if-eqz p2, :cond_1

    .line 19
    new-instance p3, Lׅ/sb;

    invoke-direct {p3, p2}, Lׅ/sb;-><init>(I)V

    iput-object p3, p0, Lcom/maxmpz/widget/list/PowerList;->c:Lׅ/sb;

    .line 20
    :cond_1
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 21
    :cond_2
    invoke-virtual {p0, v2}, Landroid/view/View;->setScrollBarStyle(I)V

    .line 22
    invoke-virtual {p0, v2}, Lcom/maxmpz/widget/list/PowerList;->setOverScrollMode(I)V

    .line 23
    invoke-virtual {p0}, Landroid/view/View;->isVerticalScrollBarEnabled()Z

    move-result p1

    if-nez p1, :cond_3

    invoke-virtual {p0}, Landroid/view/View;->isHorizontalScrollBarEnabled()Z

    move-result p1

    if-eqz p1, :cond_4

    :cond_3
    const/4 v2, 0x1

    :cond_4
    iput-boolean v2, p0, Lcom/maxmpz/widget/list/PowerList;->h:Z

    if-eqz v2, :cond_5

    .line 24
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->i0()V

    .line 25
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lׅ/g31;->B(Landroid/content/Context;)Lׅ/g31;

    move-result-object p1

    iput-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->f:Lׅ/g31;

    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getImportantForAccessibility()I

    move-result p1

    if-nez p1, :cond_6

    .line 27
    invoke-virtual {p0, v0}, Landroid/view/View;->setImportantForAccessibility(I)V

    :cond_6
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

    .line 28
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/list/PowerList;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public A(I)V
    .locals 9

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->О:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0xc

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 8
    .line 9
    invoke-virtual {v0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iget-object v1, v2, Lׅ/aj0;->B:Lׅ/p9;

    .line 14
    .line 15
    invoke-virtual {v2}, Lׅ/aj0;->g()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_1

    .line 20
    .line 21
    :cond_0
    move-object v1, p0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    iget v3, v1, Lׅ/p9;->В:I

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->o()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Lׅ/p9;->В()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    instance-of v1, v2, Lׅ/P;

    .line 33
    .line 34
    const/4 v8, 0x0

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    move-object v1, v2

    .line 38
    check-cast v1, Lׅ/P;

    .line 39
    .line 40
    invoke-virtual {v1, p1, v4, v0}, Lׅ/P;->р(IILׅ/ej0;)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    instance-of v1, v2, Lׅ/zm1;

    .line 46
    .line 47
    if-eqz v1, :cond_3

    .line 48
    .line 49
    move-object v1, v2

    .line 50
    check-cast v1, Lׅ/zm1;

    .line 51
    .line 52
    invoke-interface {v1, p1, v4, v0}, Lׅ/zm1;->р(IILׅ/ej0;)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    goto :goto_0

    .line 57
    :cond_3
    const/4 p1, 0x0

    .line 58
    :goto_0
    if-eqz p1, :cond_4

    .line 59
    .line 60
    const/4 p1, 0x1

    .line 61
    invoke-virtual {v0, v8, p1}, Lׅ/ej0;->р(ZZ)V

    .line 62
    .line 63
    .line 64
    :cond_4
    const/4 v6, 0x0

    .line 65
    const/4 v7, 0x0

    .line 66
    const/4 v5, 0x0

    .line 67
    move-object v1, p0

    .line 68
    invoke-virtual/range {v1 .. v7}, Lcom/maxmpz/widget/list/PowerList;->g0(Lׅ/aj0;IIZFF)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->C()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v8, v8}, Lcom/maxmpz/widget/list/PowerList;->Y0(IZ)Z

    .line 75
    .line 76
    .line 77
    :goto_1
    return-void
.end method

.method public final B()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ej0;->B:Lׅ/rt;

    .line 4
    .line 5
    iget-object v1, v1, Lׅ/rt;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/aj0;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget v0, v1, Lׅ/aj0;->H:I

    .line 12
    .line 13
    return v0

    .line 14
    :cond_0
    iget-object v0, v0, Lׅ/ej0;->А:Lׅ/rt;

    .line 15
    .line 16
    iget-object v0, v0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lׅ/aj0;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget v0, v0, Lׅ/aj0;->H:I

    .line 23
    .line 24
    return v0

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    return v0
.end method

.method public final C()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->С:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/maxmpz/widget/list/PowerList;->С:I

    .line 6
    .line 7
    if-gez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/maxmpz/widget/list/PowerList;->С:I

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public D(Lׅ/aj0;ZZZ)V
    .locals 7

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->b0(Lׅ/aj0;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    iget-object p2, p1, Lׅ/aj0;->B:Lׅ/p9;

    .line 7
    .line 8
    iget v2, p2, Lׅ/p9;->В:I

    .line 9
    .line 10
    invoke-virtual {p2}, Lׅ/p9;->В()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v6, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    move-object v0, p0

    .line 18
    move-object v1, p1

    .line 19
    invoke-virtual/range {v0 .. v6}, Lcom/maxmpz/widget/list/PowerList;->g0(Lׅ/aj0;IIZFF)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public E(Lׅ/aj0;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final E0()Lׅ/r61;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->y:Lׅ/x61;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/m0;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const-string v1, "null cannot be cast to non-null type com.maxmpz.widget.base.PowerTouchHandler.TouchScrollerSupport"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Lׅ/m0;

    .line 13
    .line 14
    iget-object v0, v0, Lׅ/m0;->B:Lׅ/r61;

    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return-object v0
.end method

.method public G()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ej0;->B:Lׅ/rt;

    .line 4
    .line 5
    iget-object v1, v1, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/a61;

    .line 8
    .line 9
    instance-of v2, v1, Lׅ/u51;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    check-cast v1, Lׅ/u51;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v1, v3

    .line 18
    :goto_0
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-interface {v1}, Lׅ/u51;->A()V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-object v0, v0, Lׅ/ej0;->А:Lׅ/rt;

    .line 24
    .line 25
    iget-object v0, v0, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v0, Lׅ/a61;

    .line 28
    .line 29
    instance-of v1, v0, Lׅ/u51;

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    move-object v3, v0

    .line 34
    check-cast v3, Lׅ/u51;

    .line 35
    .line 36
    :cond_2
    if-eqz v3, :cond_3

    .line 37
    .line 38
    invoke-interface {v3}, Lׅ/u51;->A()V

    .line 39
    .line 40
    .line 41
    :cond_3
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->C:Lcom/maxmpz/audioplayer/widget/Navbar;

    .line 42
    .line 43
    if-eqz v0, :cond_4

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-virtual {v0, v1}, Lcom/maxmpz/audioplayer/widget/Navbar;->A1(Z)V

    .line 47
    .line 48
    .line 49
    :cond_4
    return-void
.end method

.method public I()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ej0;->B:Lׅ/rt;

    .line 4
    .line 5
    iget-object v1, v1, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/a61;

    .line 8
    .line 9
    instance-of v2, v1, Lׅ/u51;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    check-cast v1, Lׅ/u51;

    .line 14
    .line 15
    :cond_0
    iget-object v0, v0, Lׅ/ej0;->А:Lׅ/rt;

    .line 16
    .line 17
    iget-object v0, v0, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lׅ/a61;

    .line 20
    .line 21
    instance-of v1, v0, Lׅ/u51;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    check-cast v0, Lׅ/u51;

    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public J(Z)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/wn1;->X:[I

    .line 4
    .line 5
    iget-object v2, v0, Lׅ/wn1;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 6
    .line 7
    iget-object v3, v2, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 8
    .line 9
    invoke-virtual {v3}, Lׅ/ej0;->X()I

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    iget-object v5, v3, Lׅ/ej0;->B:Lׅ/rt;

    .line 14
    .line 15
    iget-object v6, v5, Lׅ/rt;->X:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v6, Lׅ/aj0;

    .line 18
    .line 19
    if-eqz v6, :cond_0

    .line 20
    .line 21
    :goto_0
    iget-object v5, v5, Lׅ/rt;->x:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v5, Lׅ/bh0;

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    iget-object v5, v3, Lׅ/ej0;->А:Lׅ/rt;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :goto_1
    instance-of v6, v5, Lׅ/dv0;

    .line 30
    .line 31
    const/4 v7, 0x0

    .line 32
    if-eqz v6, :cond_2

    .line 33
    .line 34
    check-cast v5, Lׅ/dv0;

    .line 35
    .line 36
    iget-object v4, v5, Lׅ/dv0;->x:Lׅ/bv0;

    .line 37
    .line 38
    if-nez v4, :cond_1

    .line 39
    .line 40
    const/4 v4, 0x0

    .line 41
    goto :goto_2

    .line 42
    :cond_1
    iget v4, v4, Lׅ/bv0;->l:I

    .line 43
    .line 44
    :cond_2
    :goto_2
    invoke-virtual {v3}, Lׅ/ej0;->K()Lׅ/a61;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    instance-of v5, v3, Lׅ/z51;

    .line 49
    .line 50
    if-eqz v5, :cond_3

    .line 51
    .line 52
    check-cast v3, Lׅ/z51;

    .line 53
    .line 54
    invoke-interface {v3, v4}, Lׅ/z51;->X(I)I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    :cond_3
    iput v4, v0, Lׅ/wn1;->А:I

    .line 59
    .line 60
    const/4 v3, 0x1

    .line 61
    if-eqz v1, :cond_5

    .line 62
    .line 63
    iput v4, v0, Lׅ/wn1;->A:I

    .line 64
    .line 65
    iget v0, v0, Lׅ/wn1;->B:I

    .line 66
    .line 67
    if-ne v4, v0, :cond_4

    .line 68
    .line 69
    const/4 v1, 0x1

    .line 70
    goto :goto_3

    .line 71
    :cond_4
    const/4 v1, 0x0

    .line 72
    :goto_3
    invoke-virtual {v2, v4, v0, v1}, Lcom/maxmpz/widget/list/PowerList;->M(IIZ)V

    .line 73
    .line 74
    .line 75
    :cond_5
    if-eqz p1, :cond_6

    .line 76
    .line 77
    sget-object p1, Lׅ/l61;->B:Lׅ/l61;

    .line 78
    .line 79
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->А(Lׅ/l61;)V

    .line 80
    .line 81
    .line 82
    :cond_6
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 83
    .line 84
    invoke-virtual {p1}, Lׅ/ej0;->X()I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-nez p1, :cond_7

    .line 89
    .line 90
    const/4 v7, 0x1

    .line 91
    :cond_7
    iget-boolean v0, p0, Lcom/maxmpz/widget/list/PowerList;->k:Z

    .line 92
    .line 93
    if-eq v0, v7, :cond_8

    .line 94
    .line 95
    iput-boolean v7, p0, Lcom/maxmpz/widget/list/PowerList;->k:Z

    .line 96
    .line 97
    invoke-virtual {p0, p1, v7}, Lcom/maxmpz/widget/list/PowerList;->n(IZ)V

    .line 98
    .line 99
    .line 100
    :cond_8
    return-void
.end method

.method public J0(Landroid/view/View;)I
    .locals 7

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->О:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x3

    .line 8
    return p1

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    instance-of v2, v0, Lcom/maxmpz/widget/list/PowerList;

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    check-cast v0, Lcom/maxmpz/widget/list/PowerList;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/list/PowerList;->J0(Landroid/view/View;)I

    .line 20
    .line 21
    .line 22
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    instance-of v0, v0, Lcom/maxmpz/widget/list/PowerList;

    .line 27
    .line 28
    const/4 v2, 0x2

    .line 29
    iget-object v3, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {v3, p1}, Lׅ/ej0;->x(Landroid/view/View;)Lׅ/s51;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    if-eqz p1, :cond_6

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->u(Lׅ/s51;)V

    .line 40
    .line 41
    .line 42
    return v2

    .line 43
    :cond_2
    move-object v0, p1

    .line 44
    :goto_0
    const/4 v4, 0x0

    .line 45
    if-eqz v0, :cond_4

    .line 46
    .line 47
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    instance-of v6, v5, Lcom/maxmpz/widget/list/PowerList;

    .line 52
    .line 53
    if-eqz v6, :cond_3

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    instance-of v0, v5, Landroid/view/View;

    .line 57
    .line 58
    if-eqz v0, :cond_4

    .line 59
    .line 60
    move-object v0, v5

    .line 61
    check-cast v0, Landroid/view/View;

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_4
    move-object v0, v4

    .line 65
    :goto_1
    if-eqz v0, :cond_6

    .line 66
    .line 67
    invoke-virtual {v3, v0}, Lׅ/ej0;->x(Landroid/view/View;)Lׅ/s51;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-eqz v0, :cond_6

    .line 72
    .line 73
    invoke-virtual {p0, v0, p1}, Lcom/maxmpz/widget/list/PowerList;->s(Lׅ/s51;Landroid/view/View;)Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-eqz p1, :cond_5

    .line 78
    .line 79
    return v2

    .line 80
    :cond_5
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/list/PowerList;->u(Lׅ/s51;)V

    .line 81
    .line 82
    .line 83
    :cond_6
    return v1
.end method

.method public final K(IIF)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->c:Lׅ/sb;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getOverScrollMode()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x2

    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    and-int/lit16 p2, p2, 0x1000

    .line 14
    .line 15
    if-eqz p2, :cond_2

    .line 16
    .line 17
    invoke-virtual {v0}, Lׅ/sb;->B()V

    .line 18
    .line 19
    .line 20
    if-lez p1, :cond_1

    .line 21
    .line 22
    iget-object p1, v0, Lׅ/sb;->A:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p1, Lׅ/qi0;

    .line 25
    .line 26
    if-eqz p1, :cond_4

    .line 27
    .line 28
    float-to-int p2, p3

    .line 29
    div-int/lit8 p2, p2, 0x5

    .line 30
    .line 31
    invoke-virtual {p1, p2}, Lׅ/qi0;->A(I)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    if-gez p1, :cond_4

    .line 36
    .line 37
    iget-object p1, v0, Lׅ/sb;->х:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p1, Lׅ/qi0;

    .line 40
    .line 41
    if-eqz p1, :cond_4

    .line 42
    .line 43
    float-to-int p2, p3

    .line 44
    div-int/lit8 p2, p2, 0x5

    .line 45
    .line 46
    invoke-virtual {p1, p2}, Lׅ/qi0;->A(I)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    invoke-virtual {v0}, Lׅ/sb;->В()V

    .line 51
    .line 52
    .line 53
    if-lez p1, :cond_3

    .line 54
    .line 55
    iget-object p1, v0, Lׅ/sb;->Х:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p1, Lׅ/qi0;

    .line 58
    .line 59
    if-eqz p1, :cond_4

    .line 60
    .line 61
    float-to-int p2, p3

    .line 62
    div-int/lit8 p2, p2, 0x5

    .line 63
    .line 64
    invoke-virtual {p1, p2}, Lׅ/qi0;->A(I)V

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    if-gez p1, :cond_4

    .line 69
    .line 70
    iget-object p1, v0, Lׅ/sb;->X:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast p1, Lׅ/qi0;

    .line 73
    .line 74
    if-eqz p1, :cond_4

    .line 75
    .line 76
    float-to-int p2, p3

    .line 77
    div-int/lit8 p2, p2, 0x5

    .line 78
    .line 79
    invoke-virtual {p1, p2}, Lׅ/qi0;->A(I)V

    .line 80
    .line 81
    .line 82
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 83
    .line 84
    .line 85
    :cond_4
    :goto_1
    return-void
.end method

.method public final L()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->f:Lׅ/g31;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/g31;->В()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public M(IIZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public N(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final N0()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->О:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return v1

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public final O(II)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->l:Landroid/graphics/Rect;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget v1, v0, Landroid/graphics/Rect;->left:I

    .line 6
    .line 7
    if-lt p1, v1, :cond_0

    .line 8
    .line 9
    iget v1, v0, Landroid/graphics/Rect;->top:I

    .line 10
    .line 11
    if-lt p2, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget v2, v0, Landroid/graphics/Rect;->right:I

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    if-gt p1, v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 27
    .line 28
    sub-int/2addr p1, v0

    .line 29
    if-le p2, p1, :cond_1

    .line 30
    .line 31
    :cond_0
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_1
    const/4 p1, 0x0

    .line 34
    return p1
.end method

.method public P(Ljava/lang/Class;)Lׅ/ql0;
    .locals 1

    .line 1
    const-class v0, Lcom/maxmpz/widget/list/A;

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
    new-instance p1, Lcom/maxmpz/widget/list/A;

    .line 10
    .line 11
    invoke-direct {p1, p0}, Lׅ/ql0;-><init>(Lcom/maxmpz/widget/list/PowerList;)V

    .line 12
    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_0
    const-class v0, Lcom/maxmpz/widget/list/В;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    new-instance p1, Lcom/maxmpz/widget/list/В;

    .line 24
    .line 25
    invoke-direct {p1, p0}, Lׅ/ql0;-><init>(Lcom/maxmpz/widget/list/PowerList;)V

    .line 26
    .line 27
    .line 28
    return-object p1

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    return-object p1
.end method

.method public Q()V
    .locals 0

    .line 1
    return-void
.end method

.method public final R(ILׅ/s51;)V
    .locals 4

    .line 1
    iget-object v0, p2, Lׅ/s51;->A:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eq v1, p0, :cond_1

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v1, Landroid/view/ViewGroup;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->removeViewInLayout(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v0, p2, Lׅ/s51;->A:Landroid/view/View;

    .line 19
    .line 20
    sget-object v1, Lׅ/j61;->INSTANCE:Lׅ/j61;

    .line 21
    .line 22
    const/4 v2, 0x1

    .line 23
    const/4 v3, -0x1

    .line 24
    invoke-virtual {p0, v0, v3, v1, v2}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;Z)Z

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2, p1}, Lׅ/s51;->В(I)Lׅ/bj0;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    iget p2, p1, Lׅ/bj0;->K:I

    .line 34
    .line 35
    or-int/lit8 p2, p2, 0x40

    .line 36
    .line 37
    iput p2, p1, Lׅ/bj0;->K:I

    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public final S(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->О:I

    .line 2
    .line 3
    or-int/2addr p1, v0

    .line 4
    iput p1, p0, Lcom/maxmpz/widget/list/PowerList;->О:I

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-boolean p1, p0, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    iput-boolean p1, p0, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->I()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public synthetic U(FFZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final V(Lׅ/nl0;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    iget-object v1, p0, Lcom/maxmpz/widget/list/PowerList;->с:Lׅ/fn1;

    .line 5
    .line 6
    invoke-interface {p1, v1}, Lׅ/nl0;->К(Lׅ/fn1;)V

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, p0}, Lׅ/nl0;->О(Lׅ/en1;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/maxmpz/widget/list/PowerList;->d:Lׅ/ok0;

    .line 13
    .line 14
    invoke-interface {p1, v1}, Lׅ/nl0;->х(Lׅ/ok0;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->р:Lׅ/nl0;

    .line 18
    .line 19
    iget-boolean p1, p0, Lcom/maxmpz/widget/list/PowerList;->h:Z

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/list/PowerList;->setVerticalScrollBarEnabled(Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/list/PowerList;->setHorizontalScrollBarEnabled(Z)V

    .line 27
    .line 28
    .line 29
    iput-boolean v0, p0, Lcom/maxmpz/widget/list/PowerList;->h:Z

    .line 30
    .line 31
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 32
    .line 33
    invoke-virtual {p1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->b0(Lׅ/aj0;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->р:Lׅ/nl0;

    .line 42
    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    invoke-interface {p1, v1}, Lׅ/nl0;->К(Lׅ/fn1;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {p1, v1}, Lׅ/nl0;->О(Lׅ/en1;)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p1, v1}, Lׅ/nl0;->х(Lׅ/ok0;)V

    .line 53
    .line 54
    .line 55
    iput-object v1, p0, Lcom/maxmpz/widget/list/PowerList;->р:Lׅ/nl0;

    .line 56
    .line 57
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->isVerticalScrollBarEnabled()Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-nez p1, :cond_3

    .line 62
    .line 63
    invoke-virtual {p0}, Landroid/view/View;->isHorizontalScrollBarEnabled()Z

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_4

    .line 68
    .line 69
    :cond_3
    const/4 v0, 0x1

    .line 70
    :cond_4
    iput-boolean v0, p0, Lcom/maxmpz/widget/list/PowerList;->h:Z

    .line 71
    .line 72
    return-void
.end method

.method public synthetic W(FFZ)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public X()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Lׅ/ys1;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    check-cast v0, Lׅ/ys1;

    .line 12
    .line 13
    invoke-interface {v0}, Lׅ/ys1;->H()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return v0
.end method

.method public final Y(I)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 8
    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lׅ/l2;->В(Landroid/content/Context;)Lׅ/l2;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    invoke-virtual {v0}, Lׅ/l2;->B()V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget v1, p0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 26
    .line 27
    if-ne v1, v0, :cond_2

    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, Lׅ/l2;->В(Landroid/content/Context;)Lׅ/l2;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-virtual {v0}, Lׅ/l2;->А()V

    .line 40
    .line 41
    .line 42
    :cond_2
    :goto_0
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 43
    .line 44
    if-eq v0, p1, :cond_3

    .line 45
    .line 46
    iput p1, p0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 47
    .line 48
    iget-boolean v0, p0, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 49
    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    if-eqz p1, :cond_3

    .line 53
    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    const/4 p1, 0x0

    .line 57
    iput-boolean p1, p0, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->I()V

    .line 60
    .line 61
    .line 62
    :cond_3
    return-void
.end method

.method public Y0(IZ)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->o:Lcom/maxmpz/widget/base/FastLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->X()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-interface {v0, v1, p1, p2}, Lׅ/wy0;->u0(IIZ)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p1, 0x1

    .line 15
    return p1
.end method

.method public final Z(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, v0, Lׅ/aj0;->B:Lׅ/p9;

    .line 8
    .line 9
    iget v1, v1, Lׅ/p9;->В:I

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->E0()Lׅ/r61;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    instance-of v2, v1, Lׅ/q61;

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    instance-of v2, v0, Lׅ/q51;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    check-cast v1, Lׅ/q61;

    .line 28
    .line 29
    check-cast v0, Lׅ/q51;

    .line 30
    .line 31
    invoke-interface {v1, p1, v0}, Lׅ/q61;->В(ILׅ/q51;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->A(I)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public a()F
    .locals 1

    .line 1
    const/high16 v0, 0x3e800000    # 0.25f

    .line 2
    .line 3
    return v0
.end method

.method public final a0(Lׅ/x61;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->y:Lׅ/x61;

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lׅ/x61;->B()V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->y:Lׅ/x61;

    .line 9
    .line 10
    invoke-interface {p1, p0}, Lׅ/x61;->Х(Lׅ/b22;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final awakenScrollBars()Z
    .locals 1

    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->р:Lׅ/nl0;

    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Lׅ/nl0;->awakenScrollBars()Z

    const/4 v0, 0x0

    return v0

    .line 6
    :cond_0
    invoke-super {p0}, Landroid/view/ViewGroup;->awakenScrollBars()Z

    move-result v0

    return v0
.end method

.method public final awakenScrollBars(IZ)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->р:Lׅ/nl0;

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0, p1, p2}, Lׅ/nl0;->awakenScrollBars(IZ)Z

    const/4 p1, 0x0

    return p1

    .line 3
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->awakenScrollBars(IZ)Z

    move-result p1

    return p1
.end method

.method public b()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 2
    .line 3
    iget v0, v0, Lׅ/ej0;->x:I

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    const/4 v2, 0x0

    .line 7
    iget-object v3, p0, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    const/4 v5, 0x0

    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v3, v4, v5, v5, v2}, Lׅ/l32;->A(ZZZF)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-boolean v0, v3, Lׅ/l32;->Х:Z

    .line 20
    .line 21
    xor-int/2addr v0, v4

    .line 22
    invoke-virtual {v3, v0, v5, v5, v2}, Lׅ/l32;->A(ZZZF)V

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_0
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 26
    .line 27
    if-ne v0, v4, :cond_2

    .line 28
    .line 29
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 30
    .line 31
    invoke-virtual {v0, v5}, Lׅ/wn1;->х(Z)V

    .line 32
    .line 33
    .line 34
    :cond_2
    return-void
.end method

.method public b0(Lׅ/aj0;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->р:Lׅ/nl0;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-interface {p1, v0}, Lׅ/nl0;->y(I)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final c(Landroid/view/View;I)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-eq v0, p0, :cond_5

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    instance-of v2, v0, Landroid/view/ViewGroup;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    check-cast v0, Landroid/view/ViewGroup;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    if-eqz v0, :cond_2

    .line 21
    .line 22
    instance-of v2, v0, Lcom/maxmpz/widget/list/PowerList;

    .line 23
    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    new-instance p1, Ljava/lang/RuntimeException;

    .line 28
    .line 29
    new-instance p2, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string v1, "oldParent="

    .line 32
    .line 33
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw p1

    .line 47
    :cond_2
    :goto_1
    if-eq v0, p0, :cond_9

    .line 48
    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    check-cast v0, Lcom/maxmpz/widget/list/PowerList;

    .line 52
    .line 53
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->removeViewInLayout(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 57
    .line 58
    .line 59
    :cond_3
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-lt p2, v0, :cond_4

    .line 64
    .line 65
    const/4 p2, -0x1

    .line 66
    :cond_4
    sget-object v0, Lׅ/j61;->INSTANCE:Lׅ/j61;

    .line 67
    .line 68
    invoke-virtual {p0, p1, p2, v0}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)Z

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_5
    if-eq p2, v1, :cond_9

    .line 73
    .line 74
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    if-ne v0, p0, :cond_8

    .line 79
    .line 80
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    const-string v2, "null cannot be cast to non-null type com.maxmpz.widget.list.PowerListLayoutParams"

    .line 85
    .line 86
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    check-cast v0, Lׅ/j61;

    .line 90
    .line 91
    invoke-virtual {p1}, Landroid/view/View;->dispatchStartTemporaryDetach()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->detachViewFromParent(Landroid/view/View;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    if-ge p2, v1, :cond_6

    .line 102
    .line 103
    const/4 p2, -0x1

    .line 104
    goto :goto_2

    .line 105
    :cond_6
    if-le p2, v2, :cond_7

    .line 106
    .line 107
    move p2, v2

    .line 108
    :cond_7
    :goto_2
    invoke-virtual {p0, p1, p2, v0}, Landroid/view/ViewGroup;->attachViewToParent(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1}, Landroid/view/View;->dispatchFinishTemporaryDetach()V

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :cond_8
    new-instance p2, Ljava/lang/RuntimeException;

    .line 116
    .line 117
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    new-instance v0, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    const-string v1, "view.getParent()="

    .line 124
    .line 125
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string p1, " this="

    .line 132
    .line 133
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-direct {p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw p2

    .line 147
    :cond_9
    return-void
.end method

.method public c0(Landroid/view/View;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->b:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_2

    .line 5
    .line 6
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    instance-of v2, v0, Lׅ/ok0;

    .line 11
    .line 12
    if-eqz v2, :cond_2

    .line 13
    .line 14
    check-cast v0, Lׅ/ok0;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/maxmpz/widget/list/PowerList;->р:Lׅ/nl0;

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-interface {v2, v0}, Lׅ/nl0;->х(Lׅ/ok0;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-object v2, p0, Lcom/maxmpz/widget/list/PowerList;->d:Lׅ/ok0;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    check-cast v2, Lcom/maxmpz/widget/list/ListIndexerPopupView;

    .line 29
    .line 30
    iput-object v3, v2, Lcom/maxmpz/widget/list/ListIndexerPopupView;->x0:Lcom/maxmpz/widget/list/PowerList;

    .line 31
    .line 32
    :cond_1
    iput-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->d:Lׅ/ok0;

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    check-cast v0, Lcom/maxmpz/widget/list/ListIndexerPopupView;

    .line 37
    .line 38
    iput-object p0, v0, Lcom/maxmpz/widget/list/ListIndexerPopupView;->x0:Lcom/maxmpz/widget/list/PowerList;

    .line 39
    .line 40
    :cond_2
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->a:I

    .line 41
    .line 42
    if-eq v0, v1, :cond_3

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    instance-of v0, p1, Lׅ/nl0;

    .line 49
    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    check-cast p1, Lׅ/nl0;

    .line 53
    .line 54
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->V(Lׅ/nl0;)V

    .line 55
    .line 56
    .line 57
    :cond_3
    const/4 p1, 0x1

    .line 58
    iput-boolean p1, p0, Lcom/maxmpz/widget/list/PowerList;->i:Z

    .line 59
    .line 60
    return-void
.end method

.method public final computeHorizontalScrollExtent()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->с:Lׅ/fn1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/fn1;->х:I

    .line 4
    .line 5
    return v0
.end method

.method public final computeHorizontalScrollOffset()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->с:Lׅ/fn1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/fn1;->Х:I

    .line 4
    .line 5
    return v0
.end method

.method public final computeHorizontalScrollRange()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->с:Lׅ/fn1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/fn1;->A:I

    .line 4
    .line 5
    return v0
.end method

.method public final computeVerticalScrollExtent()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->с:Lׅ/fn1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/fn1;->B:I

    .line 4
    .line 5
    return v0
.end method

.method public final computeVerticalScrollOffset()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->с:Lׅ/fn1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/fn1;->А:I

    .line 4
    .line 5
    return v0
.end method

.method public final computeVerticalScrollRange()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->с:Lׅ/fn1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/fn1;->В:I

    .line 4
    .line 5
    return v0
.end method

.method public d()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final d0(Ljava/lang/Class;Z)Lׅ/ql0;
    .locals 3

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->О:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x21

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_2

    .line 7
    .line 8
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->O:Lׅ/ql0;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {p1, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->P(Ljava/lang/Class;)Lׅ/ql0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    :goto_0
    if-eqz v0, :cond_2

    .line 28
    .line 29
    iput-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->O:Lׅ/ql0;

    .line 30
    .line 31
    invoke-virtual {v0, p2}, Lׅ/ql0;->Р(Z)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_2

    .line 36
    .line 37
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->о:Lׅ/ql0;

    .line 38
    .line 39
    if-eq v0, p1, :cond_1

    .line 40
    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    invoke-virtual {p1}, Lׅ/ql0;->А()V

    .line 44
    .line 45
    .line 46
    :cond_1
    iput-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->о:Lׅ/ql0;

    .line 47
    .line 48
    iput-object v1, p0, Lcom/maxmpz/widget/list/PowerList;->O:Lׅ/ql0;

    .line 49
    .line 50
    return-object v0

    .line 51
    :cond_2
    return-object v1
.end method

.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getFocusedChild()Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-virtual {p0, v0, p1}, Landroid/view/View;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :cond_0
    return v0
.end method

.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    and-int/lit16 v0, v0, 0xff

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x3

    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->y:Lׅ/x61;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-interface {v0, v1, v2}, Lׅ/x61;->A(Landroid/view/MotionEvent;Z)V

    .line 21
    .line 22
    .line 23
    :goto_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1
.end method

.method public final dispatchUnhandledMove(Landroid/view/View;I)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Lׅ/k0;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->dispatchUnhandledMove(Landroid/view/View;I)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    const/16 v1, 0x21

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    if-eq p2, v1, :cond_3

    .line 20
    .line 21
    const/16 v1, 0x82

    .line 22
    .line 23
    if-eq p2, v1, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    iget-object p1, v0, Lׅ/aj0;->B:Lׅ/p9;

    .line 27
    .line 28
    invoke-virtual {p1}, Lׅ/p9;->А()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iget-object p2, v0, Lׅ/aj0;->B:Lׅ/p9;

    .line 33
    .line 34
    invoke-virtual {p2}, Lׅ/p9;->В()I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    sub-int/2addr p2, v2

    .line 39
    if-ge p1, p2, :cond_2

    .line 40
    .line 41
    iget-object p1, v0, Lׅ/aj0;->B:Lׅ/p9;

    .line 42
    .line 43
    invoke-virtual {p1}, Lׅ/p9;->А()I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    add-int/2addr p1, v2

    .line 48
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->Z(I)V

    .line 49
    .line 50
    .line 51
    :cond_2
    return v2

    .line 52
    :cond_3
    iget-object v0, v0, Lׅ/aj0;->B:Lׅ/p9;

    .line 53
    .line 54
    invoke-virtual {v0}, Lׅ/p9;->B()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-lez v0, :cond_4

    .line 59
    .line 60
    sub-int/2addr v0, v2

    .line 61
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/list/PowerList;->Z(I)V

    .line 62
    .line 63
    .line 64
    return v2

    .line 65
    :cond_4
    :goto_0
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->dispatchUnhandledMove(Landroid/view/View;I)Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    return p1
.end method

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 9

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->draw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iget-object v1, p0, Lcom/maxmpz/widget/list/PowerList;->c:Lׅ/sb;

    .line 6
    .line 7
    if-eqz v1, :cond_a

    .line 8
    .line 9
    iget-object v2, v1, Lׅ/sb;->A:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v2, Lׅ/qi0;

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x4

    .line 15
    if-eqz v2, :cond_3

    .line 16
    .line 17
    invoke-virtual {v2}, Lׅ/qi0;->А()Z

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    if-nez v5, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 24
    .line 25
    .line 26
    move-result v5

    .line 27
    invoke-virtual {v2, p1}, Lׅ/qi0;->В(Landroid/graphics/Canvas;)Z

    .line 28
    .line 29
    .line 30
    move-result v6

    .line 31
    if-eqz v6, :cond_0

    .line 32
    .line 33
    iget v6, v1, Lׅ/sb;->B:I

    .line 34
    .line 35
    invoke-virtual {v2}, Lׅ/qi0;->B()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-virtual {p0, v0, v0, v6, v2}, Landroid/view/View;->postInvalidateOnAnimation(IIII)V

    .line 40
    .line 41
    .line 42
    const/4 v2, 0x3

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 v2, 0x4

    .line 45
    :goto_0
    invoke-virtual {p1, v5}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    const/4 v2, 0x4

    .line 50
    :goto_1
    iget-object v5, v1, Lׅ/sb;->х:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v5, Lׅ/qi0;

    .line 53
    .line 54
    if-eqz v5, :cond_4

    .line 55
    .line 56
    invoke-virtual {v5}, Lׅ/qi0;->А()Z

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    if-nez v6, :cond_4

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    iget v7, v1, Lׅ/sb;->B:I

    .line 67
    .line 68
    int-to-float v7, v7

    .line 69
    neg-float v7, v7

    .line 70
    iget v8, v1, Lׅ/sb;->А:I

    .line 71
    .line 72
    int-to-float v8, v8

    .line 73
    invoke-virtual {p1, v7, v8}, Landroid/graphics/Canvas;->translate(FF)V

    .line 74
    .line 75
    .line 76
    iget v7, v1, Lׅ/sb;->B:I

    .line 77
    .line 78
    int-to-float v7, v7

    .line 79
    const/high16 v8, 0x43340000    # 180.0f

    .line 80
    .line 81
    invoke-virtual {p1, v8, v7, v3}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v5, p1}, Lׅ/qi0;->В(Landroid/graphics/Canvas;)Z

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    if-eqz v7, :cond_2

    .line 89
    .line 90
    add-int/lit8 v2, v2, -0x1

    .line 91
    .line 92
    iget v7, v1, Lׅ/sb;->А:I

    .line 93
    .line 94
    invoke-virtual {v5}, Lׅ/qi0;->B()I

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    sub-int/2addr v7, v5

    .line 99
    iget v5, v1, Lׅ/sb;->B:I

    .line 100
    .line 101
    iget v8, v1, Lׅ/sb;->А:I

    .line 102
    .line 103
    invoke-virtual {p0, v0, v7, v5, v8}, Landroid/view/View;->postInvalidateOnAnimation(IIII)V

    .line 104
    .line 105
    .line 106
    :cond_2
    invoke-virtual {p1, v6}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_3
    const/4 v2, 0x4

    .line 111
    :cond_4
    :goto_2
    iget-object v5, v1, Lׅ/sb;->Х:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v5, Lׅ/qi0;

    .line 114
    .line 115
    if-eqz v5, :cond_8

    .line 116
    .line 117
    invoke-virtual {v5}, Lׅ/qi0;->А()Z

    .line 118
    .line 119
    .line 120
    move-result v6

    .line 121
    if-nez v6, :cond_6

    .line 122
    .line 123
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 124
    .line 125
    .line 126
    move-result v6

    .line 127
    const/high16 v7, 0x43870000    # 270.0f

    .line 128
    .line 129
    invoke-virtual {p1, v7}, Landroid/graphics/Canvas;->rotate(F)V

    .line 130
    .line 131
    .line 132
    iget v7, v1, Lׅ/sb;->А:I

    .line 133
    .line 134
    int-to-float v7, v7

    .line 135
    neg-float v7, v7

    .line 136
    invoke-virtual {p1, v7, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v5, p1}, Lׅ/qi0;->В(Landroid/graphics/Canvas;)Z

    .line 140
    .line 141
    .line 142
    move-result v7

    .line 143
    if-eqz v7, :cond_5

    .line 144
    .line 145
    add-int/lit8 v2, v2, -0x1

    .line 146
    .line 147
    invoke-virtual {v5}, Lׅ/qi0;->B()I

    .line 148
    .line 149
    .line 150
    move-result v5

    .line 151
    iget v7, v1, Lׅ/sb;->А:I

    .line 152
    .line 153
    invoke-virtual {p0, v0, v0, v5, v7}, Landroid/view/View;->postInvalidateOnAnimation(IIII)V

    .line 154
    .line 155
    .line 156
    :cond_5
    invoke-virtual {p1, v6}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 157
    .line 158
    .line 159
    :cond_6
    iget-object v5, v1, Lׅ/sb;->X:Ljava/lang/Object;

    .line 160
    .line 161
    check-cast v5, Lׅ/qi0;

    .line 162
    .line 163
    if-eqz v5, :cond_8

    .line 164
    .line 165
    invoke-virtual {v5}, Lׅ/qi0;->А()Z

    .line 166
    .line 167
    .line 168
    move-result v6

    .line 169
    if-nez v6, :cond_8

    .line 170
    .line 171
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 172
    .line 173
    .line 174
    move-result v6

    .line 175
    const/high16 v7, 0x42b40000    # 90.0f

    .line 176
    .line 177
    invoke-virtual {p1, v7}, Landroid/graphics/Canvas;->rotate(F)V

    .line 178
    .line 179
    .line 180
    iget v7, v1, Lׅ/sb;->B:I

    .line 181
    .line 182
    int-to-float v7, v7

    .line 183
    neg-float v7, v7

    .line 184
    invoke-virtual {p1, v3, v7}, Landroid/graphics/Canvas;->translate(FF)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v5, p1}, Lׅ/qi0;->В(Landroid/graphics/Canvas;)Z

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    if-eqz v3, :cond_7

    .line 192
    .line 193
    add-int/lit8 v2, v2, -0x1

    .line 194
    .line 195
    iget v3, v1, Lׅ/sb;->B:I

    .line 196
    .line 197
    invoke-virtual {v5}, Lׅ/qi0;->B()I

    .line 198
    .line 199
    .line 200
    move-result v5

    .line 201
    sub-int/2addr v3, v5

    .line 202
    iget v5, v1, Lׅ/sb;->B:I

    .line 203
    .line 204
    iget v1, v1, Lׅ/sb;->А:I

    .line 205
    .line 206
    invoke-virtual {p0, v3, v0, v5, v1}, Landroid/view/View;->postInvalidateOnAnimation(IIII)V

    .line 207
    .line 208
    .line 209
    :cond_7
    invoke-virtual {p1, v6}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 210
    .line 211
    .line 212
    :cond_8
    const/4 p1, 0x1

    .line 213
    if-ne v2, v4, :cond_9

    .line 214
    .line 215
    const/4 v1, 0x1

    .line 216
    goto :goto_3

    .line 217
    :cond_9
    const/4 v1, 0x0

    .line 218
    :goto_3
    if-ne v1, p1, :cond_a

    .line 219
    .line 220
    const/4 v0, 0x1

    .line 221
    :cond_a
    if-eqz v0, :cond_b

    .line 222
    .line 223
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->i0()V

    .line 224
    .line 225
    .line 226
    :cond_b
    return-void
.end method

.method public final e(FFZ)Z
    .locals 6

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->О:I

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x4

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    if-eqz p3, :cond_1

    .line 8
    .line 9
    :cond_0
    and-int/lit8 p3, v0, 0x8

    .line 10
    .line 11
    if-nez p3, :cond_3

    .line 12
    .line 13
    :cond_1
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->o()V

    .line 14
    .line 15
    .line 16
    iget-object v5, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 17
    .line 18
    invoke-virtual {v5}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iget-object p3, v0, Lׅ/aj0;->B:Lׅ/p9;

    .line 23
    .line 24
    check-cast p3, Lׅ/ki0;

    .line 25
    .line 26
    float-to-double v1, p1

    .line 27
    float-to-double p1, p2

    .line 28
    invoke-virtual {v0, v1, v2, p1, p2}, Lׅ/aj0;->k(DD)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    iget v1, p3, Lׅ/p9;->В:I

    .line 35
    .line 36
    iget v2, p3, Lׅ/ki0;->А:I

    .line 37
    .line 38
    iget v3, p3, Lׅ/ki0;->A:I

    .line 39
    .line 40
    iget-object p1, p3, Lׅ/ki0;->B:Lׅ/rt;

    .line 41
    .line 42
    iget v4, p1, Lׅ/rt;->А:I

    .line 43
    .line 44
    invoke-virtual/range {v0 .. v5}, Lׅ/aj0;->h(IIIILׅ/ej0;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->C()V

    .line 48
    .line 49
    .line 50
    const/4 p1, 0x1

    .line 51
    return p1

    .line 52
    :cond_3
    const/4 p1, 0x0

    .line 53
    return p1
.end method

.method public final e0()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isNestedScrollingEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 8
    .line 9
    invoke-virtual {v0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v0, v0, Lׅ/aj0;->H:I

    .line 14
    .line 15
    and-int/lit16 v0, v0, 0x1000

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x2

    .line 20
    invoke-virtual {p0, v0}, Landroid/view/View;->startNestedScroll(I)Z

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    const/4 v0, 0x1

    .line 25
    invoke-virtual {p0, v0}, Landroid/view/View;->startNestedScroll(I)Z

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public final f()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->О:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->Р:Lׅ/cr;

    .line 10
    .line 11
    iget-boolean v0, v0, Lׅ/cr;->B:Z

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    iget-boolean v1, p0, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 19
    .line 20
    if-eq v0, v1, :cond_1

    .line 21
    .line 22
    iput-boolean v0, p0, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->G()V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public final f0(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->О:I

    .line 2
    .line 3
    not-int p1, p1

    .line 4
    and-int/2addr p1, v0

    .line 5
    iput p1, p0, Lcom/maxmpz/widget/list/PowerList;->О:I

    .line 6
    .line 7
    return-void
.end method

.method public g()V
    .locals 0

    .line 1
    return-void
.end method

.method public g0(Lׅ/aj0;IIZFF)V
    .locals 7

    .line 1
    iget-boolean p4, p0, Lcom/maxmpz/widget/list/PowerList;->p:Z

    .line 2
    .line 3
    if-nez p4, :cond_0

    .line 4
    .line 5
    goto/16 :goto_2

    .line 6
    .line 7
    :cond_0
    iget-object p4, p0, Lcom/maxmpz/widget/list/PowerList;->р:Lׅ/nl0;

    .line 8
    .line 9
    const/4 p5, 0x1

    .line 10
    if-eqz p4, :cond_1

    .line 11
    .line 12
    invoke-interface {p4}, Lׅ/nl0;->у()I

    .line 13
    .line 14
    .line 15
    move-result p4

    .line 16
    if-nez p4, :cond_2

    .line 17
    .line 18
    :cond_1
    iget-boolean p4, p0, Lcom/maxmpz/widget/list/PowerList;->h:Z

    .line 19
    .line 20
    if-eqz p4, :cond_5

    .line 21
    .line 22
    :cond_2
    iget-object p4, p1, Lׅ/aj0;->B:Lׅ/p9;

    .line 23
    .line 24
    check-cast p4, Lׅ/ki0;

    .line 25
    .line 26
    instance-of p6, p1, Lׅ/xi0;

    .line 27
    .line 28
    if-eqz p6, :cond_3

    .line 29
    .line 30
    move-object v0, p1

    .line 31
    check-cast v0, Lׅ/xi0;

    .line 32
    .line 33
    iget v3, p4, Lׅ/ki0;->А:I

    .line 34
    .line 35
    iget v4, p4, Lׅ/ki0;->A:I

    .line 36
    .line 37
    iget-object v6, p0, Lcom/maxmpz/widget/list/PowerList;->с:Lׅ/fn1;

    .line 38
    .line 39
    iget-object v1, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 40
    .line 41
    move v2, p2

    .line 42
    move v5, p3

    .line 43
    invoke-interface/range {v0 .. v6}, Lׅ/xi0;->Н(Lׅ/ej0;IIIILׅ/fn1;)V

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_3
    move v5, p3

    .line 48
    iget p2, p4, Lׅ/ki0;->А:I

    .line 49
    .line 50
    iget p3, p4, Lׅ/ki0;->A:I

    .line 51
    .line 52
    iget-object p4, p0, Lcom/maxmpz/widget/list/PowerList;->с:Lׅ/fn1;

    .line 53
    .line 54
    iput p2, p4, Lׅ/fn1;->А:I

    .line 55
    .line 56
    if-le p3, p2, :cond_4

    .line 57
    .line 58
    sub-int/2addr p3, p2

    .line 59
    add-int/2addr p3, p5

    .line 60
    goto :goto_0

    .line 61
    :cond_4
    const/4 p3, 0x1

    .line 62
    :goto_0
    iput p3, p4, Lׅ/fn1;->B:I

    .line 63
    .line 64
    iput v5, p4, Lׅ/fn1;->В:I

    .line 65
    .line 66
    const/4 p2, 0x0

    .line 67
    iput p2, p4, Lׅ/fn1;->Х:I

    .line 68
    .line 69
    iput p2, p4, Lׅ/fn1;->A:I

    .line 70
    .line 71
    iput p2, p4, Lׅ/fn1;->х:I

    .line 72
    .line 73
    :cond_5
    :goto_1
    iget p1, p1, Lׅ/aj0;->H:I

    .line 74
    .line 75
    iget-boolean p2, p0, Lcom/maxmpz/widget/list/PowerList;->g:Z

    .line 76
    .line 77
    if-eqz p2, :cond_7

    .line 78
    .line 79
    iget-object p2, p0, Lcom/maxmpz/widget/list/PowerList;->c:Lׅ/sb;

    .line 80
    .line 81
    if-eqz p2, :cond_7

    .line 82
    .line 83
    and-int/lit8 p2, p1, 0x2

    .line 84
    .line 85
    if-nez p2, :cond_6

    .line 86
    .line 87
    const/16 p2, 0x24

    .line 88
    .line 89
    and-int/2addr p1, p2

    .line 90
    if-ne p1, p2, :cond_7

    .line 91
    .line 92
    :cond_6
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->i0()V

    .line 93
    .line 94
    .line 95
    :cond_7
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->awakenScrollBars()Z

    .line 96
    .line 97
    .line 98
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->n:Lׅ/xj;

    .line 99
    .line 100
    if-eqz p1, :cond_8

    .line 101
    .line 102
    iget-boolean p2, p1, Lׅ/xj;->A:Z

    .line 103
    .line 104
    if-nez p2, :cond_8

    .line 105
    .line 106
    iput-boolean p5, p1, Lׅ/xj;->A:Z

    .line 107
    .line 108
    iget-object p2, p1, Lׅ/xj;->X:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast p2, Lcom/maxmpz/widget/list/PowerList;

    .line 111
    .line 112
    const-wide/16 p3, 0x1f4

    .line 113
    .line 114
    invoke-virtual {p2, p1, p3, p4}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 115
    .line 116
    .line 117
    :cond_8
    :goto_2
    return-void
.end method

.method public final generateDefaultLayoutParams()Landroid/view/ViewGroup$LayoutParams;
    .locals 2

    .line 1
    const-string v0, "PowerList"

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-static {v0, v1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v0, Lׅ/j61;->INSTANCE:Lׅ/j61;

    .line 9
    .line 10
    return-object v0
.end method

.method public final generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 7
    const-string p1, "PowerList"

    const-string v0, ""

    .line 8
    invoke-static {p1, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    sget-object p1, Lׅ/j61;->INSTANCE:Lׅ/j61;

    return-object p1
.end method

.method public final generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 1

    .line 1
    const-string p1, "PowerList"

    const-string v0, ""

    .line 2
    invoke-static {p1, v0}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    sget-object p1, Lׅ/j61;->INSTANCE:Lׅ/j61;

    return-object p1
.end method

.method public final getAccessibilityClassName()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    const-string v0, "android.widget.ListView"

    .line 2
    .line 3
    return-object v0
.end method

.method public getBooleanState(I)Z
    .locals 4

    .line 1
    const v0, 0x7f0d0161

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iget-object v2, p0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    iget p1, p0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 11
    .line 12
    if-ne p1, v3, :cond_7

    .line 13
    .line 14
    iget-boolean p1, v2, Lׅ/wn1;->х:Z

    .line 15
    .line 16
    if-nez p1, :cond_7

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const v0, 0x7f0d0162

    .line 20
    .line 21
    .line 22
    if-ne p1, v0, :cond_1

    .line 23
    .line 24
    iget-object p1, v2, Lׅ/wn1;->X:[I

    .line 25
    .line 26
    if-eqz p1, :cond_7

    .line 27
    .line 28
    iget p1, v2, Lׅ/wn1;->A:I

    .line 29
    .line 30
    iget v0, v2, Lׅ/wn1;->B:I

    .line 31
    .line 32
    if-ne v0, p1, :cond_7

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const v0, 0x7f0d04f6

    .line 36
    .line 37
    .line 38
    if-ne p1, v0, :cond_3

    .line 39
    .line 40
    iget p1, v2, Lׅ/wn1;->B:I

    .line 41
    .line 42
    const/4 v0, 0x2

    .line 43
    if-lt p1, v0, :cond_2

    .line 44
    .line 45
    return v3

    .line 46
    :cond_2
    return v1

    .line 47
    :cond_3
    const v0, 0x7f0d0163

    .line 48
    .line 49
    .line 50
    if-ne p1, v0, :cond_4

    .line 51
    .line 52
    iget p1, v2, Lׅ/wn1;->B:I

    .line 53
    .line 54
    if-lez p1, :cond_7

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_4
    const v0, 0x7f0d03cf

    .line 58
    .line 59
    .line 60
    if-ne p1, v0, :cond_5

    .line 61
    .line 62
    iget p1, v2, Lׅ/wn1;->B:I

    .line 63
    .line 64
    if-ne p1, v3, :cond_7

    .line 65
    .line 66
    :goto_0
    return v3

    .line 67
    :cond_5
    const v0, 0x7f0d0168

    .line 68
    .line 69
    .line 70
    if-ne p1, v0, :cond_6

    .line 71
    .line 72
    iget-boolean p1, p0, Lcom/maxmpz/widget/list/PowerList;->k:Z

    .line 73
    .line 74
    return p1

    .line 75
    :cond_6
    const v0, 0x7f0d016a

    .line 76
    .line 77
    .line 78
    if-ne p1, v0, :cond_7

    .line 79
    .line 80
    iget-boolean p1, p0, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 81
    .line 82
    return p1

    .line 83
    :cond_7
    return v1
.end method

.method public getFloatState(I)F
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public getIntState(I)I
    .locals 2

    .line 1
    const v0, 0x7f0d0166

    .line 2
    .line 3
    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 7
    .line 8
    invoke-virtual {p1}, Lׅ/ej0;->X()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1

    .line 13
    :cond_0
    const v0, 0x7f0d0167

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 17
    .line 18
    if-ne p1, v0, :cond_1

    .line 19
    .line 20
    iget p1, v1, Lׅ/wn1;->A:I

    .line 21
    .line 22
    return p1

    .line 23
    :cond_1
    const v0, 0x7f0d0165

    .line 24
    .line 25
    .line 26
    if-ne p1, v0, :cond_2

    .line 27
    .line 28
    iget p1, v1, Lׅ/wn1;->B:I

    .line 29
    .line 30
    return p1

    .line 31
    :cond_2
    const v0, 0x7f0d070b

    .line 32
    .line 33
    .line 34
    if-ne p1, v0, :cond_3

    .line 35
    .line 36
    iget p1, v1, Lׅ/wn1;->А:I

    .line 37
    .line 38
    return p1

    .line 39
    :cond_3
    const/4 p1, 0x0

    .line 40
    return p1
.end method

.method public final getLongState(I)J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getObjectState(I)Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public getStateBusId()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public getStringState(I)Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public h(Z)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->Y(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public synthetic h0(FF)V
    .locals 0

    .line 1
    return-void
.end method

.method public final hasOverlappingRendering()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public i(Lׅ/aj0;Lׅ/aj0;IZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final i0()V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, Lcom/maxmpz/widget/list/PowerList;->c:Lׅ/sb;

    .line 4
    .line 5
    if-eqz v2, :cond_5

    .line 6
    .line 7
    iget-object v3, v2, Lׅ/sb;->Х:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v3, Lׅ/qi0;

    .line 10
    .line 11
    iget-object v4, v2, Lׅ/sb;->A:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v4, Lׅ/qi0;

    .line 14
    .line 15
    iget-object v5, v2, Lׅ/sb;->х:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v5, Lׅ/qi0;

    .line 18
    .line 19
    iget-object v6, v2, Lׅ/sb;->X:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v6, Lׅ/qi0;

    .line 22
    .line 23
    iget v2, v2, Lׅ/sb;->В:I

    .line 24
    .line 25
    if-eqz v2, :cond_4

    .line 26
    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    invoke-virtual {v4}, Lׅ/qi0;->А()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    :cond_0
    if-eqz v5, :cond_1

    .line 36
    .line 37
    invoke-virtual {v5}, Lׅ/qi0;->А()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_3

    .line 42
    .line 43
    :cond_1
    if-eqz v3, :cond_2

    .line 44
    .line 45
    invoke-virtual {v3}, Lׅ/qi0;->А()Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_3

    .line 50
    .line 51
    :cond_2
    if-eqz v6, :cond_4

    .line 52
    .line 53
    invoke-virtual {v6}, Lׅ/qi0;->А()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_3

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    const/4 v2, 0x0

    .line 61
    goto :goto_1

    .line 62
    :cond_4
    :goto_0
    const/4 v2, 0x1

    .line 63
    :goto_1
    if-eqz v2, :cond_7

    .line 64
    .line 65
    :cond_5
    iget-object v2, p0, Lcom/maxmpz/widget/list/PowerList;->р:Lׅ/nl0;

    .line 66
    .line 67
    if-nez v2, :cond_6

    .line 68
    .line 69
    iget-boolean v2, p0, Lcom/maxmpz/widget/list/PowerList;->h:Z

    .line 70
    .line 71
    if-nez v2, :cond_7

    .line 72
    .line 73
    :cond_6
    const/4 v0, 0x1

    .line 74
    :cond_7
    iget-boolean v1, p0, Lcom/maxmpz/widget/list/PowerList;->g:Z

    .line 75
    .line 76
    if-eq v0, v1, :cond_8

    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->o()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/list/PowerList;->setWillNotDraw(Z)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->C()V

    .line 85
    .line 86
    .line 87
    :cond_8
    return-void
.end method

.method public final j(FFZ)V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->o()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 5
    .line 6
    invoke-virtual {v0}, Lׅ/ej0;->B()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iget-object v1, v2, Lׅ/aj0;->B:Lׅ/p9;

    .line 14
    .line 15
    check-cast v1, Lׅ/ki0;

    .line 16
    .line 17
    iget-object v3, v1, Lׅ/ki0;->B:Lׅ/rt;

    .line 18
    .line 19
    iget v4, v3, Lׅ/rt;->А:I

    .line 20
    .line 21
    iget-object v0, v0, Lׅ/ej0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 22
    .line 23
    iget v3, v1, Lׅ/p9;->В:I

    .line 24
    .line 25
    move v6, p1

    .line 26
    move v7, p2

    .line 27
    move v5, p3

    .line 28
    move-object v1, v0

    .line 29
    invoke-virtual/range {v1 .. v7}, Lcom/maxmpz/widget/list/PowerList;->g0(Lׅ/aj0;IIZFF)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->C()V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final j0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->Р:Lׅ/cr;

    .line 2
    .line 3
    iget-boolean v0, v0, Lׅ/cr;->А:Z

    .line 4
    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->О:I

    .line 8
    .line 9
    and-int/lit8 v0, v0, 0x10

    .line 10
    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->o()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 17
    .line 18
    iget-object v1, v0, Lׅ/ej0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 21
    .line 22
    .line 23
    iget-object v1, v0, Lׅ/ej0;->B:Lׅ/rt;

    .line 24
    .line 25
    invoke-static {v1}, Lׅ/yn1;->j(Lׅ/rt;)V

    .line 26
    .line 27
    .line 28
    iget-object v1, v0, Lׅ/ej0;->B:Lׅ/rt;

    .line 29
    .line 30
    iget-object v1, v1, Lׅ/rt;->X:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v1, Lׅ/aj0;

    .line 33
    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {v1}, Lׅ/aj0;->e()[Lׅ/s51;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    invoke-static {v1}, Lׅ/mr;->N([Lׅ/s51;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    iget-object v1, v0, Lׅ/ej0;->А:Lׅ/rt;

    .line 46
    .line 47
    invoke-static {v1}, Lׅ/yn1;->j(Lׅ/rt;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, v0, Lׅ/ej0;->А:Lׅ/rt;

    .line 51
    .line 52
    iget-object v0, v0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v0, Lׅ/aj0;

    .line 55
    .line 56
    if-eqz v0, :cond_1

    .line 57
    .line 58
    invoke-virtual {v0}, Lׅ/aj0;->e()[Lׅ/s51;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    invoke-static {v0}, Lׅ/mr;->N([Lׅ/s51;)V

    .line 65
    .line 66
    .line 67
    :cond_1
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->C()V

    .line 68
    .line 69
    .line 70
    :cond_2
    return-void
.end method

.method public k(Lׅ/c4;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final l(Landroid/view/View;)I
    .locals 7

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->О:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x3

    .line 8
    return p1

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    instance-of v2, v0, Lcom/maxmpz/widget/list/PowerList;

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    check-cast v0, Lcom/maxmpz/widget/list/PowerList;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/list/PowerList;->l(Landroid/view/View;)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1

    .line 24
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    instance-of v0, v0, Lcom/maxmpz/widget/list/PowerList;

    .line 29
    .line 30
    const/4 v2, 0x2

    .line 31
    iget-object v3, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    invoke-virtual {v3, p1}, Lׅ/ej0;->x(Landroid/view/View;)Lׅ/s51;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz p1, :cond_6

    .line 40
    .line 41
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->z(Lׅ/s51;)V

    .line 42
    .line 43
    .line 44
    return v2

    .line 45
    :cond_2
    move-object v0, p1

    .line 46
    :goto_0
    const/4 v4, 0x0

    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    instance-of v6, v5, Lcom/maxmpz/widget/list/PowerList;

    .line 54
    .line 55
    if-eqz v6, :cond_3

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    instance-of v0, v5, Landroid/view/View;

    .line 59
    .line 60
    if-eqz v0, :cond_4

    .line 61
    .line 62
    move-object v0, v5

    .line 63
    check-cast v0, Landroid/view/View;

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_4
    move-object v0, v4

    .line 67
    :goto_1
    if-eqz v0, :cond_6

    .line 68
    .line 69
    invoke-virtual {v3, v0}, Lׅ/ej0;->x(Landroid/view/View;)Lׅ/s51;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    if-eqz v0, :cond_6

    .line 74
    .line 75
    invoke-virtual {p0, v0, p1}, Lcom/maxmpz/widget/list/PowerList;->t(Lׅ/s51;Landroid/view/View;)Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_5

    .line 80
    .line 81
    return v2

    .line 82
    :cond_5
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/list/PowerList;->z(Lׅ/s51;)V

    .line 83
    .line 84
    .line 85
    :cond_6
    return v1
.end method

.method public m()V
    .locals 0

    .line 1
    return-void
.end method

.method public n(IZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final o()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->С:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lcom/maxmpz/widget/list/PowerList;->С:I

    .line 6
    .line 7
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/list/PowerList;->j:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/maxmpz/widget/list/PowerList;->p:Z

    .line 7
    .line 8
    iput-boolean v0, p0, Lcom/maxmpz/widget/list/PowerList;->i:Z

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/list/PowerList;->V(Lׅ/nl0;)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/maxmpz/widget/list/PowerList;->р:Lׅ/nl0;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v1, v0}, Lׅ/nl0;->х(Lׅ/ok0;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v1, p0, Lcom/maxmpz/widget/list/PowerList;->d:Lׅ/ok0;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    check-cast v1, Lcom/maxmpz/widget/list/ListIndexerPopupView;

    .line 26
    .line 27
    iput-object v0, v1, Lcom/maxmpz/widget/list/ListIndexerPopupView;->x0:Lcom/maxmpz/widget/list/PowerList;

    .line 28
    .line 29
    :cond_1
    iput-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->d:Lׅ/ok0;

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->p()V

    .line 32
    .line 33
    .line 34
    :cond_2
    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onDrawForeground(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->р:Lׅ/nl0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroid/view/View;->onDrawScrollBars(Landroid/graphics/Canvas;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final onFinishTemporaryDetach()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onFinishTemporaryDetach()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/maxmpz/widget/list/PowerList;->j:Z

    .line 6
    .line 7
    return-void
.end method

.method public final onGenericMotionEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->y:Lׅ/x61;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lׅ/x61;->В(Landroid/view/MotionEvent;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    return p1
.end method

.method public final onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V

    .line 2
    .line 3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v1, 0x17

    .line 7
    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    const-string v0, "android.widget.ListView"

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setClassName(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setScrollable(Z)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/16 v1, 0x1000

    .line 24
    .line 25
    if-ne v0, v1, :cond_1

    .line 26
    .line 27
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 28
    .line 29
    invoke-virtual {v0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v0}, Lׅ/ej0;->X()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setItemCount(I)V

    .line 38
    .line 39
    .line 40
    iget-object v0, v1, Lׅ/aj0;->B:Lׅ/p9;

    .line 41
    .line 42
    invoke-virtual {v0}, Lׅ/p9;->B()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setFromIndex(I)V

    .line 47
    .line 48
    .line 49
    iget-object v0, v1, Lׅ/aj0;->B:Lׅ/p9;

    .line 50
    .line 51
    iget v0, v0, Lׅ/p9;->В:I

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityRecord;->setToIndex(I)V

    .line 54
    .line 55
    .line 56
    :cond_1
    return-void
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 2
    .line 3
    .line 4
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 5
    .line 6
    const/16 v1, 0x17

    .line 7
    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    const-string v2, "android.widget.ListView"

    .line 11
    .line 12
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v2, p0, Lcom/maxmpz/widget/list/PowerList;->n:Lׅ/xj;

    .line 16
    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    new-instance v2, Lׅ/xj;

    .line 20
    .line 21
    invoke-direct {v2, p0}, Lׅ/xj;-><init>(Lcom/maxmpz/widget/list/PowerList;)V

    .line 22
    .line 23
    .line 24
    iput-object v2, p0, Lcom/maxmpz/widget/list/PowerList;->n:Lׅ/xj;

    .line 25
    .line 26
    :cond_1
    const/4 v2, 0x1

    .line 27
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setScrollable(Z)V

    .line 28
    .line 29
    .line 30
    const/16 v3, 0x1000

    .line 31
    .line 32
    invoke-virtual {p1, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 33
    .line 34
    .line 35
    const/16 v3, 0x2000

    .line 36
    .line 37
    invoke-virtual {p1, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(I)V

    .line 38
    .line 39
    .line 40
    if-lt v0, v1, :cond_2

    .line 41
    .line 42
    invoke-static {}, Lׅ/l;->Х()Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 50
    .line 51
    invoke-virtual {v0}, Lׅ/ej0;->X()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    const/4 v1, 0x0

    .line 56
    invoke-static {v0, v2, v1, v1}, Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;->obtain(IIZI)Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCollectionInfo(Landroid/view/accessibility/AccessibilityNodeInfo$CollectionInfo;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->y:Lׅ/x61;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lׅ/x61;->х(Landroid/view/MotionEvent;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 11
    .line 12
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1

    .line 17
    :cond_0
    return v1

    .line 18
    :cond_1
    const/4 p1, 0x0

    .line 19
    return p1
.end method

.method public final onLayout(ZIIII)V
    .locals 2

    .line 1
    iget-boolean p2, p0, Lcom/maxmpz/widget/list/PowerList;->i:Z

    .line 2
    .line 3
    if-nez p2, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    goto/16 :goto_3

    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    if-eqz p2, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0, p2}, Lcom/maxmpz/widget/list/PowerList;->c0(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    const/16 p3, 0x8

    .line 27
    .line 28
    if-eq p2, p3, :cond_8

    .line 29
    .line 30
    const/4 p2, 0x1

    .line 31
    const/4 p3, 0x0

    .line 32
    if-nez p1, :cond_3

    .line 33
    .line 34
    iget-boolean p1, p0, Lcom/maxmpz/widget/list/PowerList;->p:Z

    .line 35
    .line 36
    if-eqz p1, :cond_3

    .line 37
    .line 38
    iget-boolean p1, p0, Lcom/maxmpz/widget/list/PowerList;->e:Z

    .line 39
    .line 40
    if-nez p1, :cond_3

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/view/View;->isInLayout()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-nez p1, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/view/View;->isLayoutRequested()Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    const/4 p1, 0x0

    .line 56
    goto :goto_1

    .line 57
    :cond_3
    :goto_0
    const/4 p1, 0x1

    .line 58
    :goto_1
    iput-boolean p2, p0, Lcom/maxmpz/widget/list/PowerList;->p:Z

    .line 59
    .line 60
    if-eqz p1, :cond_5

    .line 61
    .line 62
    iget-object p4, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 63
    .line 64
    iget p5, p4, Lׅ/ej0;->x:I

    .line 65
    .line 66
    if-nez p5, :cond_4

    .line 67
    .line 68
    invoke-virtual {p4, p2, p2}, Lׅ/ej0;->х(ZZ)V

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_4
    invoke-virtual {p4, p3, p3}, Lׅ/ej0;->х(ZZ)V

    .line 73
    .line 74
    .line 75
    :cond_5
    :goto_2
    if-eqz p1, :cond_7

    .line 76
    .line 77
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->c:Lׅ/sb;

    .line 78
    .line 79
    if-eqz p1, :cond_7

    .line 80
    .line 81
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 86
    .line 87
    .line 88
    move-result p4

    .line 89
    iput p2, p1, Lׅ/sb;->B:I

    .line 90
    .line 91
    iput p4, p1, Lׅ/sb;->А:I

    .line 92
    .line 93
    iget-object p5, p1, Lׅ/sb;->A:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast p5, Lׅ/qi0;

    .line 96
    .line 97
    iget-object v0, p1, Lׅ/sb;->х:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v0, Lׅ/qi0;

    .line 100
    .line 101
    if-eqz p5, :cond_6

    .line 102
    .line 103
    if-eqz v0, :cond_6

    .line 104
    .line 105
    const/high16 v1, 0x3f400000    # 0.75f

    .line 106
    .line 107
    invoke-virtual {p5, p2, p4, v1}, Lׅ/qi0;->X(IIF)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, p2, p4, v1}, Lׅ/qi0;->X(IIF)V

    .line 111
    .line 112
    .line 113
    :cond_6
    iget-object p5, p1, Lׅ/sb;->Х:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast p5, Lׅ/qi0;

    .line 116
    .line 117
    iget-object p1, p1, Lׅ/sb;->X:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast p1, Lׅ/qi0;

    .line 120
    .line 121
    if-eqz p5, :cond_7

    .line 122
    .line 123
    if-eqz p1, :cond_7

    .line 124
    .line 125
    const/high16 v0, 0x3f000000    # 0.5f

    .line 126
    .line 127
    invoke-virtual {p5, p4, p2, v0}, Lׅ/qi0;->X(IIF)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, p4, p2, v0}, Lׅ/qi0;->X(IIF)V

    .line 131
    .line 132
    .line 133
    :cond_7
    iput-boolean p3, p0, Lcom/maxmpz/widget/list/PowerList;->e:Z

    .line 134
    .line 135
    :cond_8
    :goto_3
    return-void
.end method

.method public onSizeChanged(IIII)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/widget/list/PowerList;->e:Z

    .line 3
    .line 4
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;->onSizeChanged(IIII)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onStartTemporaryDetach()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onStartTemporaryDetach()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/maxmpz/widget/list/PowerList;->j:Z

    .line 6
    .line 7
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->y:Lׅ/x61;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lׅ/x61;->А(Landroid/view/MotionEvent;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final p()V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->n:Lׅ/xj;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v2, v0, Lׅ/xj;->X:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v2, Lcom/maxmpz/widget/list/PowerList;

    .line 9
    .line 10
    invoke-virtual {v2, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    iput-boolean v1, v0, Lׅ/xj;->A:Z

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->y:Lׅ/x61;

    .line 16
    .line 17
    invoke-interface {v0}, Lׅ/x61;->B()V

    .line 18
    .line 19
    .line 20
    sget-object v0, Lׅ/cb0;->B:Lׅ/cb0;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->y:Lׅ/x61;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->O:Lׅ/ql0;

    .line 26
    .line 27
    iget-object v2, p0, Lcom/maxmpz/widget/list/PowerList;->о:Lׅ/ql0;

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {v2}, Lׅ/ql0;->А()V

    .line 32
    .line 33
    .line 34
    :cond_1
    iput-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->о:Lׅ/ql0;

    .line 35
    .line 36
    iget-object v3, p0, Lcom/maxmpz/widget/list/PowerList;->K:Lׅ/l32;

    .line 37
    .line 38
    iget-boolean v2, v3, Lׅ/l32;->х:Z

    .line 39
    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    const/4 v8, 0x0

    .line 43
    const/4 v9, 0x0

    .line 44
    const/4 v4, 0x0

    .line 45
    const/4 v5, 0x0

    .line 46
    const/4 v6, 0x0

    .line 47
    const/4 v7, 0x0

    .line 48
    invoke-virtual/range {v3 .. v9}, Lׅ/l32;->х(ZZZZFF)V

    .line 49
    .line 50
    .line 51
    :cond_2
    iput-object v0, v3, Lׅ/l32;->А:Lׅ/x61;

    .line 52
    .line 53
    iput-boolean v1, v3, Lׅ/l32;->х:Z

    .line 54
    .line 55
    iput-boolean v1, v3, Lׅ/l32;->Х:Z

    .line 56
    .line 57
    iget-object v2, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 58
    .line 59
    invoke-virtual {v2, v1}, Lׅ/ej0;->о(I)V

    .line 60
    .line 61
    .line 62
    iget-object v3, v2, Lׅ/ej0;->А:Lׅ/rt;

    .line 63
    .line 64
    iget-object v4, v3, Lׅ/rt;->X:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v4, Lׅ/aj0;

    .line 67
    .line 68
    if-eqz v4, :cond_3

    .line 69
    .line 70
    invoke-virtual {v2, v3, v1}, Lׅ/ej0;->A(Lׅ/rt;Z)V

    .line 71
    .line 72
    .line 73
    iget-object v3, v2, Lׅ/ej0;->А:Lׅ/rt;

    .line 74
    .line 75
    iput-object v0, v3, Lׅ/rt;->X:Ljava/lang/Object;

    .line 76
    .line 77
    :cond_3
    iget-object v3, v2, Lׅ/ej0;->B:Lׅ/rt;

    .line 78
    .line 79
    iget-object v5, v3, Lׅ/rt;->X:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast v5, Lׅ/aj0;

    .line 82
    .line 83
    if-eqz v5, :cond_4

    .line 84
    .line 85
    if-eq v5, v4, :cond_4

    .line 86
    .line 87
    invoke-virtual {v2, v3, v1}, Lׅ/ej0;->A(Lׅ/rt;Z)V

    .line 88
    .line 89
    .line 90
    :cond_4
    iget-object v1, v2, Lׅ/ej0;->А:Lׅ/rt;

    .line 91
    .line 92
    iget-object v1, v1, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v1, Lׅ/a61;

    .line 95
    .line 96
    if-eqz v1, :cond_5

    .line 97
    .line 98
    invoke-virtual {v1}, Lׅ/a61;->P()V

    .line 99
    .line 100
    .line 101
    :cond_5
    iget-object v3, v2, Lׅ/ej0;->А:Lׅ/rt;

    .line 102
    .line 103
    invoke-virtual {v3, v0}, Lׅ/rt;->B(Lׅ/a61;)V

    .line 104
    .line 105
    .line 106
    iget-object v0, v2, Lׅ/ej0;->B:Lׅ/rt;

    .line 107
    .line 108
    iget-object v0, v0, Lׅ/rt;->Х:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast v0, Lׅ/a61;

    .line 111
    .line 112
    if-eqz v0, :cond_6

    .line 113
    .line 114
    if-eq v0, v1, :cond_6

    .line 115
    .line 116
    invoke-virtual {v0}, Lׅ/a61;->P()V

    .line 117
    .line 118
    .line 119
    :cond_6
    iget-object v0, v2, Lׅ/ej0;->B:Lׅ/rt;

    .line 120
    .line 121
    iget-object v1, v2, Lׅ/ej0;->К:Lׅ/qx0;

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Lׅ/rt;->B(Lׅ/a61;)V

    .line 124
    .line 125
    .line 126
    iget-object v0, v2, Lׅ/ej0;->у:Lׅ/px0;

    .line 127
    .line 128
    const/4 v1, 0x1

    .line 129
    invoke-virtual {v2, v0, v1}, Lׅ/ej0;->o(Lׅ/aj0;Z)V

    .line 130
    .line 131
    .line 132
    return-void
.end method

.method public q(Z)V
    .locals 1

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->Y(I)V

    .line 3
    .line 4
    .line 5
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p1, v0}, Lׅ/ej0;->H(Z)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->f()V

    .line 12
    .line 13
    .line 14
    sget-object p1, Lׅ/l61;->X:Lׅ/l61;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->А(Lׅ/l61;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public r(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public final r0(Lׅ/q51;)I
    .locals 1

    .line 1
    instance-of v0, p1, Lׅ/aj0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lׅ/aj0;

    .line 6
    .line 7
    iget-object p1, p1, Lׅ/aj0;->B:Lׅ/p9;

    .line 8
    .line 9
    invoke-virtual {p1}, Lׅ/p9;->В()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 15
    .line 16
    invoke-virtual {p1}, Lׅ/ej0;->X()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1
.end method

.method public final requestChildFocus(Landroid/view/View;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->requestChildFocus(Landroid/view/View;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 5
    .line 6
    invoke-virtual {p1}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    instance-of p1, p1, Lׅ/k0;

    .line 11
    .line 12
    xor-int/lit8 p1, p1, 0x1

    .line 13
    .line 14
    invoke-virtual {p2}, Landroid/view/View;->isFocused()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    instance-of v0, p2, Lׅ/d61;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    invoke-static {p2, p1}, Lcom/maxmpz/utils/AUtils;->A(Landroid/view/View;Z)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_0

    .line 41
    .line 42
    check-cast p2, Lׅ/d61;

    .line 43
    .line 44
    invoke-interface {p2}, Lׅ/d61;->X()I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/list/PowerList;->Z(I)V

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void
.end method

.method public final requestLayout()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->С:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Landroid/view/ViewGroup;->requestLayout()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public s(Lׅ/s51;Landroid/view/View;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->P:Lׅ/ug0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lׅ/ug0;->O(Lׅ/s51;Landroid/view/View;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 p2, 0x1

    .line 10
    if-ne p1, p2, :cond_0

    .line 11
    .line 12
    return p2

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public s0()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public final scrollTo(II)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-super {p0, p1, p1}, Landroid/view/ViewGroup;->scrollTo(II)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final setHorizontalScrollBarEnabled(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->р:Lׅ/nl0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lׅ/nl0;->setHorizontalScrollBarEnabled(Z)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    if-nez p1, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->isVerticalScrollBarEnabled()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 v0, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 21
    :goto_1
    iput-boolean v0, p0, Lcom/maxmpz/widget/list/PowerList;->h:Z

    .line 22
    .line 23
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setHorizontalScrollBarEnabled(Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->i0()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final setOverScrollMode(I)V
    .locals 2

    .line 1
    :try_start_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    if-le v0, v1, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getOverScrollMode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    :goto_0
    const/4 v0, 0x2

    .line 18
    if-ne p1, v0, :cond_2

    .line 19
    .line 20
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->c:Lׅ/sb;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {v0}, Lׅ/sb;->А()V

    .line 25
    .line 26
    .line 27
    :cond_2
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->i0()V

    .line 28
    .line 29
    .line 30
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setOverScrollMode(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :goto_1
    const-string v0, "PowerList"

    .line 35
    .line 36
    const-string v1, ""

    .line 37
    .line 38
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final setVerticalScrollBarEnabled(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->р:Lׅ/nl0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lׅ/nl0;->setVerticalScrollBarEnabled(Z)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    if-nez p1, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->isHorizontalScrollBarEnabled()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 v0, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 21
    :goto_1
    iput-boolean v0, p0, Lcom/maxmpz/widget/list/PowerList;->h:Z

    .line 22
    .line 23
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setVerticalScrollBarEnabled(Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->i0()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final setWillNotDraw(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/maxmpz/widget/list/PowerList;->g:Z

    .line 2
    .line 3
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setWillNotDraw(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final shouldDelayChildPressedState()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public t(Lׅ/s51;Landroid/view/View;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->P:Lׅ/ug0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lׅ/ug0;->f(Lׅ/s51;Landroid/view/View;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 p2, 0x1

    .line 10
    if-ne p1, p2, :cond_0

    .line 11
    .line 12
    return p2

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public u(Lׅ/s51;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->P:Lׅ/ug0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lׅ/ug0;->onItemClick(Lׅ/s51;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final v()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->О:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final w()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->f:Lׅ/g31;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/g31;->А()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final y(II)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->m:Landroid/graphics/Rect;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget v1, v0, Landroid/graphics/Rect;->left:I

    .line 6
    .line 7
    if-lt p1, v1, :cond_0

    .line 8
    .line 9
    iget v1, v0, Landroid/graphics/Rect;->top:I

    .line 10
    .line 11
    if-lt p2, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget v2, v0, Landroid/graphics/Rect;->right:I

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    if-gt p1, v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 27
    .line 28
    sub-int/2addr p1, v0

    .line 29
    if-le p2, p1, :cond_1

    .line 30
    .line 31
    :cond_0
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_1
    const/4 p1, 0x0

    .line 34
    return p1
.end method

.method public z(Lׅ/s51;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->P:Lׅ/ug0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lׅ/ug0;->O0(Lׅ/s51;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final А(Lׅ/l61;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/list/PowerList;->p:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->y:Lׅ/x61;

    .line 6
    .line 7
    instance-of v1, v0, Lׅ/m0;

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    instance-of v1, v0, Lׅ/m0;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    const-string v1, "null cannot be cast to non-null type com.maxmpz.widget.base.PowerTouchHandler.TouchStateSupport"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    check-cast v0, Lׅ/m0;

    .line 21
    .line 22
    iget v0, v0, Lׅ/m0;->р:I

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->y:Lׅ/x61;

    .line 28
    .line 29
    const-string v1, "null cannot be cast to non-null type com.maxmpz.widget.base.PowerTouchHandler.TouchScrollerSupport"

    .line 30
    .line 31
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    check-cast v0, Lׅ/m0;

    .line 35
    .line 36
    iget-object v0, v0, Lׅ/m0;->B:Lׅ/r61;

    .line 37
    .line 38
    invoke-interface {v0, p1}, Lׅ/r61;->А(Lׅ/l61;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method public final В(FFZ)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/maxmpz/widget/list/PowerList;->у(FFI)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public synthetic Н(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public final Р()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/list/PowerList;->x:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 7
    .line 8
    iget-object v1, v0, Lׅ/ej0;->A:Lׅ/d82;

    .line 9
    .line 10
    iget-object v1, v1, Lׅ/d82;->x:[Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, [Lׅ/s51;

    .line 13
    .line 14
    invoke-static {v1}, Lׅ/mr;->Х([Lׅ/s51;)V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, Lׅ/ej0;->B:Lׅ/rt;

    .line 18
    .line 19
    iget-object v1, v1, Lׅ/rt;->X:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, Lׅ/aj0;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1}, Lׅ/aj0;->e()[Lׅ/s51;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-static {v1}, Lׅ/mr;->Х([Lׅ/s51;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-object v1, v0, Lׅ/ej0;->А:Lׅ/rt;

    .line 35
    .line 36
    iget-object v1, v1, Lׅ/rt;->х:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Lׅ/d82;

    .line 39
    .line 40
    iget-object v2, v0, Lׅ/ej0;->A:Lׅ/d82;

    .line 41
    .line 42
    if-eq v2, v1, :cond_2

    .line 43
    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    iget-object v1, v1, Lׅ/d82;->x:[Ljava/lang/Object;

    .line 47
    .line 48
    check-cast v1, [Lׅ/s51;

    .line 49
    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    invoke-static {v1}, Lׅ/mr;->Х([Lׅ/s51;)V

    .line 53
    .line 54
    .line 55
    :cond_2
    iget-object v1, v0, Lׅ/ej0;->А:Lׅ/rt;

    .line 56
    .line 57
    iget-object v1, v1, Lׅ/rt;->X:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v1, Lׅ/aj0;

    .line 60
    .line 61
    if-eqz v1, :cond_3

    .line 62
    .line 63
    invoke-virtual {v1}, Lׅ/aj0;->e()[Lׅ/s51;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    if-eqz v1, :cond_3

    .line 68
    .line 69
    invoke-static {v1}, Lׅ/mr;->Х([Lׅ/s51;)V

    .line 70
    .line 71
    .line 72
    :cond_3
    const/4 v1, 0x1

    .line 73
    invoke-virtual {v0, v1, v1}, Lׅ/ej0;->х(ZZ)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public С(ZZZ)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->C()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/maxmpz/widget/list/PowerList;->о:Lׅ/ql0;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lׅ/ql0;->y()V

    .line 9
    .line 10
    .line 11
    :cond_0
    if-nez p3, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 14
    .line 15
    .line 16
    :cond_1
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->f()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final Х()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ej0;->B:Lׅ/rt;

    .line 4
    .line 5
    iget-object v1, v1, Lׅ/rt;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/aj0;

    .line 8
    .line 9
    instance-of v2, v1, Lׅ/sz0;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    check-cast v1, Lׅ/sz0;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v1, v3

    .line 18
    :goto_0
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-interface {v1}, Lׅ/sz0;->Х()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    return v0

    .line 25
    :cond_1
    iget-object v0, v0, Lׅ/ej0;->А:Lׅ/rt;

    .line 26
    .line 27
    iget-object v0, v0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lׅ/aj0;

    .line 30
    .line 31
    instance-of v1, v0, Lׅ/sz0;

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    move-object v3, v0

    .line 36
    check-cast v3, Lׅ/sz0;

    .line 37
    .line 38
    :cond_2
    if-eqz v3, :cond_3

    .line 39
    .line 40
    invoke-interface {v3}, Lׅ/sz0;->Х()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    return v0

    .line 45
    :cond_3
    const/4 v0, 0x0

    .line 46
    return v0
.end method

.method public final о()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->c:Lׅ/sb;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/sb;->А()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final р(IIFFF)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->c:Lׅ/sb;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getOverScrollMode()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x2

    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getX()F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getY()F

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    and-int/lit16 p2, p2, 0x1000

    .line 22
    .line 23
    const/high16 v3, 0x3f800000    # 1.0f

    .line 24
    .line 25
    if-eqz p2, :cond_2

    .line 26
    .line 27
    invoke-virtual {v0}, Lׅ/sb;->B()V

    .line 28
    .line 29
    .line 30
    sub-float/2addr p3, v1

    .line 31
    if-lez p1, :cond_1

    .line 32
    .line 33
    iget-object p1, v0, Lׅ/sb;->A:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p1, Lׅ/qi0;

    .line 36
    .line 37
    if-eqz p1, :cond_4

    .line 38
    .line 39
    iget p2, v0, Lׅ/sb;->А:I

    .line 40
    .line 41
    int-to-float p2, p2

    .line 42
    div-float/2addr p5, p2

    .line 43
    iget p2, v0, Lׅ/sb;->B:I

    .line 44
    .line 45
    int-to-float p2, p2

    .line 46
    div-float/2addr p3, p2

    .line 47
    invoke-virtual {p1, p5, p3}, Lׅ/qi0;->х(FF)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    if-gez p1, :cond_4

    .line 52
    .line 53
    iget-object p1, v0, Lׅ/sb;->х:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p1, Lׅ/qi0;

    .line 56
    .line 57
    if-eqz p1, :cond_4

    .line 58
    .line 59
    neg-float p2, p5

    .line 60
    iget p4, v0, Lׅ/sb;->А:I

    .line 61
    .line 62
    int-to-float p4, p4

    .line 63
    div-float/2addr p2, p4

    .line 64
    iget p4, v0, Lׅ/sb;->B:I

    .line 65
    .line 66
    int-to-float p4, p4

    .line 67
    div-float/2addr p3, p4

    .line 68
    sub-float/2addr v3, p3

    .line 69
    invoke-virtual {p1, p2, v3}, Lׅ/qi0;->х(FF)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    invoke-virtual {v0}, Lׅ/sb;->В()V

    .line 74
    .line 75
    .line 76
    sub-float/2addr p4, v2

    .line 77
    if-lez p1, :cond_3

    .line 78
    .line 79
    iget-object p1, v0, Lׅ/sb;->Х:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast p1, Lׅ/qi0;

    .line 82
    .line 83
    if-eqz p1, :cond_4

    .line 84
    .line 85
    iget p2, v0, Lׅ/sb;->B:I

    .line 86
    .line 87
    int-to-float p2, p2

    .line 88
    div-float/2addr p5, p2

    .line 89
    iget p2, v0, Lׅ/sb;->А:I

    .line 90
    .line 91
    int-to-float p2, p2

    .line 92
    div-float/2addr p4, p2

    .line 93
    sub-float/2addr v3, p4

    .line 94
    invoke-virtual {p1, p5, v3}, Lׅ/qi0;->х(FF)V

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_3
    if-gez p1, :cond_4

    .line 99
    .line 100
    iget-object p1, v0, Lׅ/sb;->X:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast p1, Lׅ/qi0;

    .line 103
    .line 104
    if-eqz p1, :cond_4

    .line 105
    .line 106
    neg-float p2, p5

    .line 107
    iget p3, v0, Lׅ/sb;->B:I

    .line 108
    .line 109
    int-to-float p3, p3

    .line 110
    div-float/2addr p2, p3

    .line 111
    iget p3, v0, Lׅ/sb;->А:I

    .line 112
    .line 113
    int-to-float p3, p3

    .line 114
    div-float/2addr p4, p3

    .line 115
    invoke-virtual {p1, p2, p4}, Lׅ/qi0;->х(FF)V

    .line 116
    .line 117
    .line 118
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 119
    .line 120
    .line 121
    :cond_4
    :goto_1
    return-void
.end method

.method public с()F
    .locals 1

    .line 1
    const/high16 v0, 0x3f000000    # 0.5f

    .line 2
    .line 3
    return v0
.end method

.method public final у(FFI)V
    .locals 14

    .line 1
    and-int/lit8 v0, p3, 0x1

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v7, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v7, 0x0

    .line 10
    :goto_0
    iget v0, p0, Lcom/maxmpz/widget/list/PowerList;->О:I

    .line 11
    .line 12
    and-int/lit8 v3, v0, 0x4

    .line 13
    .line 14
    if-nez v3, :cond_1

    .line 15
    .line 16
    if-eqz v7, :cond_2

    .line 17
    .line 18
    :cond_1
    and-int/lit8 v0, v0, 0x8

    .line 19
    .line 20
    if-nez v0, :cond_9

    .line 21
    .line 22
    :cond_2
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->o()V

    .line 23
    .line 24
    .line 25
    iget-object v13, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 26
    .line 27
    invoke-virtual {v13}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    float-to-double v5, p1

    .line 32
    move/from16 v0, p2

    .line 33
    .line 34
    float-to-double v8, v0

    .line 35
    invoke-virtual {v4, v5, v6, v8, v9}, Lׅ/aj0;->k(DD)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_3

    .line 40
    .line 41
    and-int/lit8 v3, p3, 0x2

    .line 42
    .line 43
    if-eqz v3, :cond_4

    .line 44
    .line 45
    :cond_3
    const/4 v1, 0x1

    .line 46
    :cond_4
    iget-object v2, v4, Lׅ/aj0;->B:Lׅ/p9;

    .line 47
    .line 48
    instance-of v3, v2, Lׅ/ki0;

    .line 49
    .line 50
    if-eqz v3, :cond_5

    .line 51
    .line 52
    check-cast v2, Lׅ/ki0;

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_5
    const/4 v2, 0x0

    .line 56
    :goto_1
    if-nez v2, :cond_6

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_6
    iget-object v3, v2, Lׅ/ki0;->B:Lׅ/rt;

    .line 60
    .line 61
    iget v12, v3, Lׅ/rt;->А:I

    .line 62
    .line 63
    if-eqz v1, :cond_7

    .line 64
    .line 65
    iget v9, v2, Lׅ/p9;->В:I

    .line 66
    .line 67
    iget v10, v2, Lׅ/ki0;->А:I

    .line 68
    .line 69
    iget v11, v2, Lׅ/ki0;->A:I

    .line 70
    .line 71
    move-object v8, v4

    .line 72
    invoke-virtual/range {v8 .. v13}, Lׅ/aj0;->h(IIIILׅ/ej0;)V

    .line 73
    .line 74
    .line 75
    :cond_7
    invoke-virtual {v13}, Lׅ/ej0;->B()V

    .line 76
    .line 77
    .line 78
    if-eqz v1, :cond_8

    .line 79
    .line 80
    iget-object v3, v13, Lׅ/ej0;->В:Lcom/maxmpz/widget/list/PowerList;

    .line 81
    .line 82
    iget v5, v2, Lׅ/p9;->В:I

    .line 83
    .line 84
    move v8, p1

    .line 85
    move v9, v0

    .line 86
    move v6, v12

    .line 87
    invoke-virtual/range {v3 .. v9}, Lcom/maxmpz/widget/list/PowerList;->g0(Lׅ/aj0;IIZFF)V

    .line 88
    .line 89
    .line 90
    :cond_8
    :goto_2
    invoke-virtual {p0}, Lcom/maxmpz/widget/list/PowerList;->C()V

    .line 91
    .line 92
    .line 93
    :cond_9
    return-void
.end method

.method public final х()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/ej0;->B:Lׅ/rt;

    .line 4
    .line 5
    iget-object v1, v1, Lׅ/rt;->X:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/aj0;

    .line 8
    .line 9
    instance-of v2, v1, Lׅ/sz0;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    check-cast v1, Lׅ/sz0;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v1, v3

    .line 18
    :goto_0
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-interface {v1}, Lׅ/sz0;->х()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    return v0

    .line 25
    :cond_1
    iget-object v0, v0, Lׅ/ej0;->А:Lׅ/rt;

    .line 26
    .line 27
    iget-object v0, v0, Lׅ/rt;->X:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lׅ/aj0;

    .line 30
    .line 31
    instance-of v1, v0, Lׅ/sz0;

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    move-object v3, v0

    .line 36
    check-cast v3, Lׅ/sz0;

    .line 37
    .line 38
    :cond_2
    if-eqz v3, :cond_3

    .line 39
    .line 40
    invoke-interface {v3}, Lׅ/sz0;->х()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    return v0

    .line 45
    :cond_3
    const/4 v0, 0x0

    .line 46
    return v0
.end method
