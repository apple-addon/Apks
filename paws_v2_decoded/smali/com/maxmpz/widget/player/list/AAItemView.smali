.class public Lcom/maxmpz/widget/player/list/AAItemView;
.super Lcom/maxmpz/widget/base/SceneFastLayout;
.source "_"

# interfaces
.implements Lׅ/b61;
.implements Lׅ/f61;
.implements Lׅ/i51;
.implements Lׅ/tk;
.implements Lׅ/ch0;
.implements Lׅ/hm1;
.implements Lׅ/qt0;
.implements Lׅ/cm0;
.implements Lׅ/u21;
.implements Lׅ/zg0;
.implements Lׅ/f5;
.implements Lׅ/nv;


# static fields
.field public static final l0:Z

.field public static final m0:Z


# instance fields
.field public D:Lcom/maxmpz/widget/base/FastTextView;

.field public E:Lcom/maxmpz/widget/base/FastTextView;

.field public F:Lcom/maxmpz/widget/base/FastTextView;

.field public G:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

.field public I:Lcom/maxmpz/widget/player/list/CatImage;

.field public J:Lcom/maxmpz/widget/player/list/LyricsButton;

.field public L:Lcom/maxmpz/widget/list/DragHandler;

.field public M:Lׅ/v91;

.field public N:Lcom/maxmpz/widget/base/FastTextView;

.field public Q:Lׅ/H;

.field public R:Lׅ/ba0;

.field public S:Lׅ/r72;

.field public T:Z

.field public U:Z

.field public V:Z

.field public W:Z

.field public a0:Z

.field public b0:I

.field public c0:F

.field public d0:F

.field public e0:J

.field public f0:Z

.field public g0:I

.field public h0:F

.field public i0:Z

.field public j0:Z

.field public k0:Z

.field public v:I

.field public w:J

.field public z:Lׅ/yg0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x17

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-gt v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    sput-boolean v1, Lcom/maxmpz/widget/player/list/AAItemView;->l0:Z

    .line 13
    .line 14
    const/16 v1, 0x1c

    .line 15
    .line 16
    if-lt v0, v1, :cond_1

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    :cond_1
    sput-boolean v2, Lcom/maxmpz/widget/player/list/AAItemView;->m0:Z

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1}, Lcom/maxmpz/widget/player/list/AAItemView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/maxmpz/widget/player/list/AAItemView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/maxmpz/widget/base/SceneFastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 4
    sget-object p1, Lׅ/yg0;->у:Lׅ/wg0;

    iput-object p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->z:Lׅ/yg0;

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->W:Z

    .line 6
    iput v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->b0:I

    .line 7
    invoke-virtual {p0, v0}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 8
    invoke-virtual {p0, p1}, Landroid/view/View;->setClickable(Z)V

    .line 9
    invoke-virtual {p0, p1}, Landroid/view/View;->setFocusable(Z)V

    .line 10
    invoke-virtual {p0, p1}, Landroid/view/View;->setLongClickable(Z)V

    .line 11
    invoke-virtual {p0, v0}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 12
    sget-boolean p2, Lׅ/y70;->B:Z

    if-eqz p2, :cond_0

    const p2, 0x461c4000    # 10000.0f

    .line 13
    invoke-virtual {p0, p2}, Landroid/view/View;->setCameraDistance(F)V

    .line 14
    :cond_0
    sget-boolean p2, Lcom/maxmpz/widget/player/list/AAItemView;->m0:Z

    if-eqz p2, :cond_1

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getHasOverlappingRendering()Z

    move-result p2

    if-nez p2, :cond_1

    .line 15
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->forceHasOverlappingRendering(Z)V

    :cond_1
    return-void
.end method


# virtual methods
.method public final A(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->v:I

    .line 2
    .line 3
    return-void
.end method

.method public final B()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->w:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final B0(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0d0402

    .line 6
    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    iput-object p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->M:Lׅ/v91;

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public H(IZ)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->T:Z

    .line 2
    .line 3
    if-eq p2, v0, :cond_5

    .line 4
    .line 5
    iput-boolean p2, p0, Lcom/maxmpz/widget/player/list/AAItemView;->T:Z

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->G:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 8
    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    if-eqz p2, :cond_0

    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/16 v3, 0x8

    .line 19
    .line 20
    :goto_0
    invoke-virtual {v0, v3, p1}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->o(II)V

    .line 21
    .line 22
    .line 23
    if-nez p2, :cond_2

    .line 24
    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    :goto_1
    invoke-virtual {p0, v2, v0}, Lcom/maxmpz/widget/player/list/AAItemView;->Q0(ZZ)Z

    .line 31
    .line 32
    .line 33
    :cond_2
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->L:Lcom/maxmpz/widget/list/DragHandler;

    .line 34
    .line 35
    if-eqz v0, :cond_5

    .line 36
    .line 37
    iget-boolean v3, p0, Lcom/maxmpz/widget/player/list/AAItemView;->a0:Z

    .line 38
    .line 39
    if-eqz v3, :cond_4

    .line 40
    .line 41
    if-eqz p2, :cond_3

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    :cond_3
    invoke-virtual {v0, v1, p1}, Lcom/maxmpz/widget/list/DragHandler;->V(II)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_4
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/list/DragHandler;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    :cond_5
    return-void
.end method

.method public final H0(III)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 9
    .line 10
    .line 11
    :cond_0
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/list/AAItemView;->z1(I)V

    .line 12
    .line 13
    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v8, 0x0

    .line 16
    iget-object v2, p0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    move v3, p1

    .line 20
    move v6, p2

    .line 21
    move v7, p3

    .line 22
    invoke-virtual/range {v2 .. v8}, Lׅ/rm1;->p(IZZIIZ)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    const/4 p2, 0x1

    .line 27
    if-ne p1, p2, :cond_1

    .line 28
    .line 29
    sget-boolean p1, Lcom/maxmpz/widget/player/list/AAItemView;->l0:Z

    .line 30
    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->V:Z

    .line 34
    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    const/4 p1, 0x0

    .line 38
    invoke-virtual {p0, v1, p1}, Lcom/maxmpz/widget/player/list/AAItemView;->setLayerType(ILandroid/graphics/Paint;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->z:Lׅ/yg0;

    .line 42
    .line 43
    invoke-interface {p1}, Lׅ/yg0;->N()V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final I0(Lׅ/nm1;IZ)V
    .locals 0

    .line 1
    sget-boolean p1, Lcom/maxmpz/widget/player/list/AAItemView;->l0:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    if-nez p3, :cond_0

    .line 6
    .line 7
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->V:Z

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/player/list/AAItemView;->setLayerType(ILandroid/graphics/Paint;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final Q(Lׅ/nm1;ZII)V
    .locals 0

    .line 1
    sget-boolean p1, Lcom/maxmpz/widget/player/list/AAItemView;->l0:Z

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    iget-boolean p2, p0, Lcom/maxmpz/widget/player/list/AAItemView;->V:Z

    .line 6
    .line 7
    if-nez p2, :cond_1

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getAlpha()F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/high16 p2, 0x3f800000    # 1.0f

    .line 16
    .line 17
    cmpg-float p1, p1, p2

    .line 18
    .line 19
    if-gez p1, :cond_1

    .line 20
    .line 21
    :cond_0
    const/4 p1, 0x2

    .line 22
    const/4 p2, 0x0

    .line 23
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/widget/player/list/AAItemView;->setLayerType(ILandroid/graphics/Paint;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public Q0(ZZ)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->U:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    iget-object v1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->G:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v1, p1}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->setChecked(Z)V

    .line 11
    .line 12
    .line 13
    if-nez p2, :cond_1

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->jumpDrawablesToCurrentState()V

    .line 16
    .line 17
    .line 18
    :cond_1
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->U:Z

    .line 19
    .line 20
    return v0
.end method

.method public final R()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/rm1;->X:I

    .line 4
    .line 5
    return v0
.end method

.method public final T0(III)Z
    .locals 9

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/list/AAItemView;->z1(I)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 5
    .line 6
    iget v1, v0, Lׅ/rm1;->B:I

    .line 7
    .line 8
    const/4 v7, 0x0

    .line 9
    const/4 v8, 0x1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    xor-int/lit8 v6, v1, 0x1

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    const/4 v3, 0x0

    .line 19
    move v1, p1

    .line 20
    move v4, p2

    .line 21
    move v5, p3

    .line 22
    invoke-virtual/range {v0 .. v6}, Lׅ/rm1;->p(IZZIIZ)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-ne p1, v8, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    invoke-virtual {p1, v7}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 35
    .line 36
    .line 37
    :cond_1
    const/4 v7, 0x1

    .line 38
    :cond_2
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->z:Lׅ/yg0;

    .line 39
    .line 40
    invoke-interface {p1}, Lׅ/yg0;->N()V

    .line 41
    .line 42
    .line 43
    return v7
.end method

.method public final U0()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    instance-of v2, v0, Landroid/graphics/drawable/LevelListDrawable;

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    check-cast v0, Landroid/graphics/drawable/LevelListDrawable;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/DrawableContainer;->setExitFadeDuration(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/DrawableContainer;->setEnterFadeDuration(I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->i0:Z

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Landroid/view/View;->setClickable(Z)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public final W0(Lׅ/nm1;F)V
    .locals 0

    .line 1
    return-void
.end method

.method public final X()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->v:I

    .line 2
    .line 3
    return v0
.end method

.method public final Z()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroid/view/View;->setPressed(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public b1(Lׅ/s51;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->z:Lׅ/yg0;

    .line 2
    .line 3
    invoke-interface {p1}, Lׅ/yg0;->v0()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final c()V
    .locals 0

    .line 1
    return-void
.end method

.method public final d0(Lׅ/pt0;Lׅ/a61;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->z:Lׅ/yg0;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Lׅ/qt0;->d0(Lׅ/pt0;Lׅ/a61;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getAlpha()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    cmpl-float v0, v0, v1

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public final dispatchUnhandledMove(Landroid/view/View;I)Z
    .locals 2

    .line 1
    const/16 v0, 0x11

    .line 2
    .line 3
    if-eq p2, v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x21

    .line 6
    .line 7
    if-eq p2, v0, :cond_0

    .line 8
    .line 9
    const/16 v0, 0x42

    .line 10
    .line 11
    if-eq p2, v0, :cond_0

    .line 12
    .line 13
    const/16 v0, 0x82

    .line 14
    .line 15
    if-eq p2, v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-virtual {v0, p0, v1, p2}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 30
    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    return p1

    .line 34
    :cond_1
    :goto_0
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->dispatchUnhandledMove(Landroid/view/View;I)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    return p1
.end method

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->draw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->S:Lׅ/r72;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lׅ/gn1;->b(Landroid/graphics/Canvas;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final drawableHotspotChanged(FF)V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    iput-wide v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->e0:J

    .line 4
    .line 5
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->drawableHotspotChanged(FF)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final f0(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/widget/player/list/AAItemView;->v1(Landroid/view/View;I)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->R:Lׅ/ba0;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v1, p1, v0}, Lׅ/ba0;->B(Landroid/view/View;I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public g()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->z:Lׅ/yg0;

    .line 2
    .line 3
    invoke-interface {v0}, Lׅ/yg0;->v0()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->k0:Z

    .line 8
    .line 9
    return-void
.end method

.method public final hasOverlappingRendering()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/maxmpz/widget/player/list/AAItemView;->m0:Z

    .line 2
    .line 3
    return v0
.end method

.method public final isChecked()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->U:Z

    .line 2
    .line 3
    return v0
.end method

.method public m(Lׅ/j;IJJILjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZIILjava/lang/String;IIIIZ)V
    .locals 13

    move-object/from16 v0, p8

    move-object/from16 v1, p10

    move/from16 v2, p14

    move/from16 v3, p15

    move-object/from16 v4, p16

    move/from16 v5, p17

    move/from16 v6, p18

    move/from16 v7, p19

    move/from16 v8, p20

    move/from16 v10, p7

    .line 1
    iput v10, p0, Lcom/maxmpz/widget/player/list/AAItemView;->v:I

    move-wide/from16 v11, p5

    .line 2
    iput-wide v11, p0, Lcom/maxmpz/widget/player/list/AAItemView;->w:J

    .line 3
    iput v2, p0, Lcom/maxmpz/widget/player/list/AAItemView;->b0:I

    .line 4
    iget-object v9, p0, Lcom/maxmpz/widget/player/list/AAItemView;->D:Lcom/maxmpz/widget/base/FastTextView;

    const/4 v12, 0x0

    if-eqz v9, :cond_1

    if-lez v6, :cond_0

    .line 5
    sget-object v11, Lׅ/kx1;->K:Ljava/lang/StringBuilder;

    .line 6
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 7
    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 8
    const-string v6, ". "

    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    invoke-virtual {v9, v11}, Lcom/maxmpz/widget/base/FastTextView;->R(Ljava/lang/StringBuilder;)V

    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {v9, v0}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 12
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->E:Lcom/maxmpz/widget/base/FastTextView;

    if-eqz v0, :cond_2

    move-object/from16 v6, p9

    .line 13
    invoke-virtual {v0, v6}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 14
    :cond_2
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->F:Lcom/maxmpz/widget/base/FastTextView;

    if-eqz v0, :cond_8

    move/from16 v6, p11

    .line 15
    invoke-virtual {v0, v6}, Lcom/maxmpz/widget/base/FastTextView;->e0(I)V

    .line 16
    const-string v6, " | "

    if-lez v7, :cond_5

    .line 17
    sget-object v9, Lׅ/kx1;->K:Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {v9, v12}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 19
    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    if-lez v8, :cond_3

    .line 20
    const-string v7, " / "

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    :cond_3
    if-eqz v1, :cond_4

    .line 21
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v7

    if-lez v7, :cond_4

    .line 22
    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {v9, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    :cond_4
    invoke-virtual {v0, v9}, Lcom/maxmpz/widget/base/FastTextView;->R(Ljava/lang/StringBuilder;)V

    goto :goto_1

    :cond_5
    if-lez v8, :cond_7

    .line 25
    sget-object v7, Lׅ/kx1;->K:Ljava/lang/StringBuilder;

    .line 26
    invoke-virtual {v7, v12}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 27
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    if-eqz v1, :cond_6

    .line 28
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v8

    if-lez v8, :cond_6

    .line 29
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    :cond_6
    invoke-virtual {v0, v7}, Lcom/maxmpz/widget/base/FastTextView;->R(Ljava/lang/StringBuilder;)V

    goto :goto_1

    .line 32
    :cond_7
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 33
    :cond_8
    :goto_1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->N:Lcom/maxmpz/widget/base/FastTextView;

    const/4 v1, 0x0

    if-eqz v0, :cond_b

    if-lez v5, :cond_9

    .line 34
    sget-object v6, Lׅ/kx1;->K:Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {v6, v12}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 36
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    invoke-virtual {v0, v6}, Lcom/maxmpz/widget/base/FastTextView;->R(Ljava/lang/StringBuilder;)V

    goto :goto_2

    :cond_9
    const/4 v6, -0x1

    if-ne v5, v6, :cond_a

    .line 38
    const-string v5, "-"

    invoke-virtual {v0, v5}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    goto :goto_2

    .line 39
    :cond_a
    invoke-virtual {v0, v1}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 40
    :cond_b
    :goto_2
    iget-object v5, p0, Lcom/maxmpz/widget/player/list/AAItemView;->z:Lׅ/yg0;

    move-object v6, p1

    move v7, p2

    move-wide/from16 v8, p3

    move/from16 v11, p12

    invoke-interface/range {v5 .. v11}, Lׅ/yg0;->P0(Lׅ/j;IJII)V

    .line 41
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    if-eqz p1, :cond_c

    .line 42
    invoke-virtual {p1, v12}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    :cond_c
    move/from16 p1, p13

    .line 43
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->a0:Z

    .line 44
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->M:Lׅ/v91;

    if-eqz p1, :cond_d

    .line 45
    invoke-interface {p1, v2, v12}, Lׅ/v91;->n(IZ)V

    .line 46
    :cond_d
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->I:Lcom/maxmpz/widget/player/list/CatImage;

    if-eqz p1, :cond_10

    if-nez v3, :cond_f

    if-eqz v4, :cond_e

    goto :goto_3

    .line 47
    :cond_e
    invoke-virtual {p1, v1}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 48
    invoke-virtual {p1, v1, v12}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    const/4 p2, 0x1

    .line 49
    iput-boolean p2, p1, Lcom/maxmpz/widget/player/list/CatImage;->w0:Z

    goto :goto_4

    .line 50
    :cond_f
    :goto_3
    invoke-virtual {p1, v4}, Lcom/maxmpz/widget/base/FastTextView;->p(Ljava/lang/CharSequence;)V

    .line 51
    invoke-virtual {p1, v3}, Lcom/maxmpz/widget/base/FastTextView;->D(I)V

    .line 52
    iput-boolean v12, p1, Lcom/maxmpz/widget/player/list/CatImage;->w0:Z

    .line 53
    :cond_10
    :goto_4
    iput-boolean v12, p0, Lcom/maxmpz/widget/player/list/AAItemView;->j0:Z

    move/from16 p1, p21

    .line 54
    invoke-virtual {p0, p1}, Landroid/view/View;->setActivated(Z)V

    .line 55
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->k0:Z

    if-nez p1, :cond_11

    invoke-virtual {p0}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    :cond_11
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->R:Lׅ/ba0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v2, v0, Lׅ/ba0;->X:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    invoke-interface {v2, v0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    sget-object v2, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 12
    .line 13
    iput-object v2, v0, Lׅ/ba0;->X:Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    iput-object v1, v0, Lׅ/ba0;->A:Lcom/maxmpz/widget/StateBus;

    .line 16
    .line 17
    iput-object v1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->R:Lׅ/ba0;

    .line 18
    .line 19
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-virtual {v0, v2}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 27
    .line 28
    .line 29
    :cond_1
    invoke-super {p0}, Lcom/maxmpz/widget/base/SceneFastLayout;->onDetachedFromWindow()V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->Q:Lׅ/H;

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    iget-object v0, v0, Lׅ/H;->В:Lcom/maxmpz/widget/base/FastTextView;

    .line 39
    .line 40
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeViewInLayout(Landroid/view/View;)V

    .line 41
    .line 42
    .line 43
    iput-object v1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->Q:Lׅ/H;

    .line 44
    .line 45
    :cond_2
    return-void
.end method

.method public onFinishInflate()V
    .locals 6

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_8

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Landroid/view/View;->getId()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const v4, 0x7f0d0014

    .line 20
    .line 21
    .line 22
    if-ne v3, v4, :cond_0

    .line 23
    .line 24
    check-cast v2, Lׅ/yg0;

    .line 25
    .line 26
    iput-object v2, p0, Lcom/maxmpz/widget/player/list/AAItemView;->z:Lׅ/yg0;

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const v4, 0x7f0d001d

    .line 30
    .line 31
    .line 32
    if-ne v3, v4, :cond_1

    .line 33
    .line 34
    check-cast v2, Lcom/maxmpz/widget/base/FastTextView;

    .line 35
    .line 36
    iput-object v2, p0, Lcom/maxmpz/widget/player/list/AAItemView;->D:Lcom/maxmpz/widget/base/FastTextView;

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const v4, 0x7f0d001e

    .line 40
    .line 41
    .line 42
    if-ne v3, v4, :cond_2

    .line 43
    .line 44
    check-cast v2, Lcom/maxmpz/widget/base/FastTextView;

    .line 45
    .line 46
    iput-object v2, p0, Lcom/maxmpz/widget/player/list/AAItemView;->E:Lcom/maxmpz/widget/base/FastTextView;

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    const v4, 0x7f0d025b

    .line 50
    .line 51
    .line 52
    if-ne v3, v4, :cond_3

    .line 53
    .line 54
    check-cast v2, Lcom/maxmpz/widget/base/FastTextView;

    .line 55
    .line 56
    iput-object v2, p0, Lcom/maxmpz/widget/player/list/AAItemView;->F:Lcom/maxmpz/widget/base/FastTextView;

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    const v4, 0x7f0d001c

    .line 60
    .line 61
    .line 62
    if-ne v3, v4, :cond_4

    .line 63
    .line 64
    check-cast v2, Lcom/maxmpz/widget/player/list/CatImage;

    .line 65
    .line 66
    iput-object v2, p0, Lcom/maxmpz/widget/player/list/AAItemView;->I:Lcom/maxmpz/widget/player/list/CatImage;

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_4
    const v4, 0x7f0d029a

    .line 70
    .line 71
    .line 72
    const/16 v5, 0x8

    .line 73
    .line 74
    if-ne v3, v4, :cond_5

    .line 75
    .line 76
    check-cast v2, Lcom/maxmpz/widget/list/DragHandler;

    .line 77
    .line 78
    iput-object v2, p0, Lcom/maxmpz/widget/player/list/AAItemView;->L:Lcom/maxmpz/widget/list/DragHandler;

    .line 79
    .line 80
    invoke-virtual {v2, v5}, Lcom/maxmpz/widget/list/DragHandler;->setVisibility(I)V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_5
    const v4, 0x7f0d0281

    .line 85
    .line 86
    .line 87
    if-ne v3, v4, :cond_6

    .line 88
    .line 89
    check-cast v2, Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 90
    .line 91
    iput-object v2, p0, Lcom/maxmpz/widget/player/list/AAItemView;->G:Lcom/maxmpz/widget/base/FastCheckBoxOnly;

    .line 92
    .line 93
    invoke-virtual {v2, v5}, Lcom/maxmpz/widget/base/FastCheckBoxOnly;->setVisibility(I)V

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_6
    const v4, 0x7f0d03e3

    .line 98
    .line 99
    .line 100
    if-ne v3, v4, :cond_7

    .line 101
    .line 102
    check-cast v2, Lcom/maxmpz/widget/base/FastTextView;

    .line 103
    .line 104
    iput-object v2, p0, Lcom/maxmpz/widget/player/list/AAItemView;->N:Lcom/maxmpz/widget/base/FastTextView;

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_7
    invoke-virtual {p0, v2, v3}, Lcom/maxmpz/widget/player/list/AAItemView;->v1(Landroid/view/View;I)V

    .line 108
    .line 109
    .line 110
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_8
    return-void
.end method

.method public final onGenericMotionEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->S:Lׅ/r72;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/gn1;->A:Lׅ/m0;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lׅ/m0;->В(Landroid/view/MotionEvent;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onGenericMotionEvent(Landroid/view/MotionEvent;)Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    return p1
.end method

.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->S:Lׅ/r72;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/gn1;->A:Lׅ/m0;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lׅ/m0;->х(Landroid/view/MotionEvent;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return v1

    .line 18
    :cond_1
    const/4 p1, 0x0

    .line 19
    return p1

    .line 20
    :cond_2
    :goto_0
    invoke-super {p0, p1}, Lcom/maxmpz/widget/base/FastLayout;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1
.end method

.method public final onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isFocused()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    const/16 v0, 0x16

    .line 8
    .line 9
    const/16 v1, 0x15

    .line 10
    .line 11
    if-eq p1, v1, :cond_0

    .line 12
    .line 13
    if-ne p1, v0, :cond_4

    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-object v3, p0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 20
    .line 21
    iget v4, v3, Lׅ/rm1;->B:I

    .line 22
    .line 23
    if-nez v4, :cond_4

    .line 24
    .line 25
    instance-of v4, v2, Lcom/maxmpz/widget/list/PowerList;

    .line 26
    .line 27
    if-eqz v4, :cond_4

    .line 28
    .line 29
    iget v3, v3, Lׅ/rm1;->X:I

    .line 30
    .line 31
    const v4, 0x7f0d028d

    .line 32
    .line 33
    .line 34
    if-eq v3, v4, :cond_1

    .line 35
    .line 36
    const v4, 0x7f0d0295

    .line 37
    .line 38
    .line 39
    if-eq v3, v4, :cond_1

    .line 40
    .line 41
    const v4, 0x7f0d0294

    .line 42
    .line 43
    .line 44
    if-ne v3, v4, :cond_4

    .line 45
    .line 46
    :cond_1
    if-eq p1, v1, :cond_3

    .line 47
    .line 48
    if-eq p1, v0, :cond_2

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    check-cast v2, Lcom/maxmpz/widget/list/PowerList;

    .line 52
    .line 53
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->v:I

    .line 54
    .line 55
    add-int/lit8 v0, v0, 0x1

    .line 56
    .line 57
    invoke-virtual {v2, v0}, Lcom/maxmpz/widget/list/PowerList;->Z(I)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    check-cast v2, Lcom/maxmpz/widget/list/PowerList;

    .line 62
    .line 63
    iget v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->v:I

    .line 64
    .line 65
    add-int/lit8 v0, v0, -0x1

    .line 66
    .line 67
    invoke-virtual {v2, v0}, Lcom/maxmpz/widget/list/PowerList;->Z(I)V

    .line 68
    .line 69
    .line 70
    :cond_4
    :goto_0
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    return p1
.end method

.method public final onLayout(ZIIII)V
    .locals 10

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->i0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sub-int v0, p4, p2

    .line 6
    .line 7
    int-to-float v0, v0

    .line 8
    invoke-virtual {p0, v0}, Landroid/view/View;->setPivotX(F)V

    .line 9
    .line 10
    .line 11
    sub-int v0, p5, p3

    .line 12
    .line 13
    int-to-float v0, v0

    .line 14
    invoke-virtual {p0, v0}, Landroid/view/View;->setPivotY(F)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 19
    .line 20
    const/16 v2, 0x1c

    .line 21
    .line 22
    if-lt v0, v2, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/view/ViewGroup;->resetPivot()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    sub-int v0, p4, p2

    .line 29
    .line 30
    div-int/lit8 v0, v0, 0x2

    .line 31
    .line 32
    int-to-float v0, v0

    .line 33
    invoke-virtual {p0, v0}, Landroid/view/View;->setPivotX(F)V

    .line 34
    .line 35
    .line 36
    sub-int v0, p5, p3

    .line 37
    .line 38
    div-int/lit8 v0, v0, 0x2

    .line 39
    .line 40
    int-to-float v0, v0

    .line 41
    invoke-virtual {p0, v0}, Landroid/view/View;->setPivotY(F)V

    .line 42
    .line 43
    .line 44
    :goto_0
    invoke-super/range {p0 .. p5}, Lcom/maxmpz/widget/base/SceneFastLayout;->onLayout(ZIIII)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->S:Lׅ/r72;

    .line 48
    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    const/4 v8, -0x1

    .line 52
    const/4 v9, -0x1

    .line 53
    const/4 v6, -0x1

    .line 54
    const/4 v7, -0x1

    .line 55
    move-object v1, p0

    .line 56
    move v2, p2

    .line 57
    move v3, p3

    .line 58
    move v4, p4

    .line 59
    move v5, p5

    .line 60
    invoke-virtual/range {v0 .. v9}, Lׅ/gn1;->onLayoutChange(Landroid/view/View;IIIIIIII)V

    .line 61
    .line 62
    .line 63
    :cond_2
    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->c0:F

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->d0:F

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getEventTime()J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->e0:J

    .line 18
    .line 19
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->S:Lׅ/r72;

    .line 20
    .line 21
    if-eqz v0, :cond_4

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, v0, Lׅ/gn1;->A:Lׅ/m0;

    .line 31
    .line 32
    invoke-virtual {v0, p1}, Lׅ/m0;->х(Landroid/view/MotionEvent;)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    :goto_0
    const/4 v0, -0x1

    .line 39
    :cond_1
    if-eqz v0, :cond_3

    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    if-eq v0, v1, :cond_2

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    return v1

    .line 46
    :cond_3
    const/4 p1, 0x0

    .line 47
    return p1

    .line 48
    :cond_4
    :goto_1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    return p1
.end method

.method public final performClick()Z
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->performClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->W:Z

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/list/AAItemView;->Z()V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-static {p0}, Lׅ/ww0;->b(Landroid/view/View;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    return v0

    .line 19
    :cond_1
    const/4 v0, 0x1

    .line 20
    return v0
.end method

.method public final performLongClick()Z
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->performLongClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p0}, Lׅ/ww0;->d(Landroid/view/View;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    return v0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    return v0
.end method

.method public final requestChildFocus(Landroid/view/View;Landroid/view/View;)V
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->S:Lׅ/r72;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lׅ/kx1;->В:Landroid/graphics/Rect;

    .line 8
    .line 9
    invoke-virtual {p2, v0}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {p0, p2, v0, v1}, Lcom/maxmpz/widget/player/list/AAItemView;->requestChildRectangleOnScreen(Landroid/view/View;Landroid/graphics/Rect;Z)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/base/FastLayout;->requestChildFocus(Landroid/view/View;Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final requestChildRectangleOnScreen(Landroid/view/View;Landroid/graphics/Rect;Z)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->S:Lׅ/r72;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2, p3}, Lׅ/gn1;->d(Landroid/view/View;Landroid/graphics/Rect;Z)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method public final setAlpha(F)V
    .locals 5

    .line 1
    sget-boolean v0, Lcom/maxmpz/widget/player/list/AAItemView;->l0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 8
    .line 9
    iget v3, v0, Lׅ/rm1;->X:I

    .line 10
    .line 11
    const v4, 0x7f0d028d

    .line 12
    .line 13
    .line 14
    if-eq v3, v4, :cond_2

    .line 15
    .line 16
    const v4, 0x7f0d0295

    .line 17
    .line 18
    .line 19
    if-eq v3, v4, :cond_2

    .line 20
    .line 21
    const v4, 0x7f0d0294

    .line 22
    .line 23
    .line 24
    if-eq v3, v4, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getAlpha()F

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    cmpl-float v3, v3, p1

    .line 31
    .line 32
    if-eqz v3, :cond_7

    .line 33
    .line 34
    const/high16 v3, 0x3f800000    # 1.0f

    .line 35
    .line 36
    cmpg-float v3, p1, v3

    .line 37
    .line 38
    if-gez v3, :cond_0

    .line 39
    .line 40
    iget v0, v0, Lׅ/rm1;->B:I

    .line 41
    .line 42
    if-nez v0, :cond_0

    .line 43
    .line 44
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->V:Z

    .line 45
    .line 46
    if-nez v0, :cond_1

    .line 47
    .line 48
    const/4 v0, 0x2

    .line 49
    invoke-virtual {p0, v0, v1}, Lcom/maxmpz/widget/player/list/AAItemView;->setLayerType(ILandroid/graphics/Paint;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->V:Z

    .line 54
    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    invoke-virtual {p0, v2, v1}, Lcom/maxmpz/widget/player/list/AAItemView;->setLayerType(ILandroid/graphics/Paint;)V

    .line 58
    .line 59
    .line 60
    :cond_1
    :goto_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setAlpha(F)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_2
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->V:Z

    .line 65
    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    invoke-virtual {p0, v2, v1}, Lcom/maxmpz/widget/player/list/AAItemView;->setLayerType(ILandroid/graphics/Paint;)V

    .line 69
    .line 70
    .line 71
    :cond_3
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setAlpha(F)V

    .line 72
    .line 73
    .line 74
    const/4 v0, 0x0

    .line 75
    const/4 v1, 0x1

    .line 76
    cmpl-float p1, p1, v0

    .line 77
    .line 78
    if-eqz p1, :cond_5

    .line 79
    .line 80
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->f0:Z

    .line 81
    .line 82
    if-eqz p1, :cond_7

    .line 83
    .line 84
    iput-boolean v2, p0, Lcom/maxmpz/widget/player/list/AAItemView;->f0:Z

    .line 85
    .line 86
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    :goto_1
    if-ge v2, p1, :cond_7

    .line 91
    .line 92
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    instance-of v3, v0, Lׅ/v21;

    .line 97
    .line 98
    if-eqz v3, :cond_4

    .line 99
    .line 100
    check-cast v0, Lׅ/v21;

    .line 101
    .line 102
    check-cast v0, Lcom/maxmpz/widget/base/MarqueeFastTextView;

    .line 103
    .line 104
    iput-boolean v1, v0, Lcom/maxmpz/widget/base/MarqueeFastTextView;->E0:Z

    .line 105
    .line 106
    invoke-virtual {v0}, Lcom/maxmpz/widget/base/MarqueeFastTextView;->Y()V

    .line 107
    .line 108
    .line 109
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_5
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->f0:Z

    .line 113
    .line 114
    if-nez p1, :cond_7

    .line 115
    .line 116
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->f0:Z

    .line 117
    .line 118
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    const/4 v0, 0x0

    .line 123
    :goto_2
    if-ge v0, p1, :cond_7

    .line 124
    .line 125
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    instance-of v3, v1, Lׅ/v21;

    .line 130
    .line 131
    if-eqz v3, :cond_6

    .line 132
    .line 133
    check-cast v1, Lׅ/v21;

    .line 134
    .line 135
    check-cast v1, Lcom/maxmpz/widget/base/MarqueeFastTextView;

    .line 136
    .line 137
    iput-boolean v2, v1, Lcom/maxmpz/widget/base/MarqueeFastTextView;->E0:Z

    .line 138
    .line 139
    invoke-virtual {v1}, Lcom/maxmpz/widget/base/MarqueeFastTextView;->Y()V

    .line 140
    .line 141
    .line 142
    :cond_6
    add-int/lit8 v0, v0, 0x1

    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_7
    return-void
.end method

.method public final setBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 8
    .line 9
    invoke-direct {p1, p0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    throw p1
.end method

.method public final setLayerType(ILandroid/graphics/Paint;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->V:Z

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    if-nez p1, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->V:Z

    .line 12
    .line 13
    :cond_1
    :goto_0
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->setLayerType(ILandroid/graphics/Paint;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final setOverScrollMode(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->S:Lׅ/r72;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lׅ/gn1;->g(I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setOverScrollMode(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final t(Lcom/maxmpz/widget/base/LoadableBehavior;III)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->R:Lׅ/ba0;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    invoke-virtual {p1, p2}, Lׅ/ba0;->А(Z)V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public u1(I)Z
    .locals 1

    .line 1
    const v0, 0x7f0d0289

    .line 2
    .line 3
    .line 4
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    const v0, 0x7f0d027d

    .line 7
    .line 8
    .line 9
    if-eq p1, v0, :cond_1

    .line 10
    .line 11
    const v0, 0x7f0d04f4

    .line 12
    .line 13
    .line 14
    if-ne p1, v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return p1

    .line 19
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 20
    return p1
.end method

.method public v1(Landroid/view/View;I)V
    .locals 1

    .line 1
    const v0, 0x7f0d0402

    .line 2
    .line 3
    .line 4
    if-ne p2, v0, :cond_0

    .line 5
    .line 6
    check-cast p1, Lׅ/v91;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->M:Lׅ/v91;

    .line 9
    .line 10
    iget p2, p0, Lcom/maxmpz/widget/player/list/AAItemView;->b0:I

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-interface {p1, p2, v0}, Lׅ/v91;->n(IZ)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const v0, 0x7f0d057e

    .line 18
    .line 19
    .line 20
    if-ne p2, v0, :cond_1

    .line 21
    .line 22
    check-cast p1, Lcom/maxmpz/widget/player/list/LyricsButton;

    .line 23
    .line 24
    iput-object p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->J:Lcom/maxmpz/widget/player/list/LyricsButton;

    .line 25
    .line 26
    iget-boolean p2, p0, Lcom/maxmpz/widget/player/list/AAItemView;->j0:Z

    .line 27
    .line 28
    xor-int/lit8 p2, p2, 0x1

    .line 29
    .line 30
    iput-boolean p2, p1, Lcom/maxmpz/widget/player/list/LyricsButton;->z0:Z

    .line 31
    .line 32
    :cond_1
    return-void
.end method

.method public w1(Lׅ/j;II)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->z:Lׅ/yg0;

    .line 2
    .line 3
    invoke-interface {v0}, Lׅ/yg0;->M()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    iget-object v1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->z:Lׅ/yg0;

    .line 8
    .line 9
    invoke-interface {v1}, Lׅ/yg0;->B()J

    .line 10
    .line 11
    .line 12
    move-result-wide v3

    .line 13
    move-object v1, p1

    .line 14
    move v5, p2

    .line 15
    move v6, p3

    .line 16
    invoke-interface/range {v0 .. v6}, Lׅ/yg0;->P0(Lׅ/j;IJII)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final x0()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-wide v1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->e0:J

    .line 8
    .line 9
    const-wide/16 v3, 0x0

    .line 10
    .line 11
    cmp-long v5, v1, v3

    .line 12
    .line 13
    if-eqz v5, :cond_0

    .line 14
    .line 15
    iget v1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->c0:F

    .line 16
    .line 17
    iget v2, p0, Lcom/maxmpz/widget/player/list/AAItemView;->d0:F

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/graphics/drawable/Drawable;->setHotspot(FF)V

    .line 20
    .line 21
    .line 22
    :cond_0
    const/16 v1, 0x8

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->isPressed()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    invoke-virtual {p0, v0}, Landroid/view/View;->setPressed(Z)V

    .line 35
    .line 36
    .line 37
    new-instance v0, Lׅ/Н;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-direct {v0, v1, p0}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 44
    .line 45
    .line 46
    :cond_1
    return-void
.end method

.method public final x1(I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->D:Lcom/maxmpz/widget/base/FastTextView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getScaleX()F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 11
    .line 12
    :goto_0
    iget-object v1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->Q:Lׅ/H;

    .line 13
    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    new-instance v1, Lcom/maxmpz/widget/base/FastTextView;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const/4 v3, 0x0

    .line 23
    const v4, 0x7f010855

    .line 24
    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    invoke-direct {v1, v2, v3, v4, v5}, Lcom/maxmpz/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 28
    .line 29
    .line 30
    new-instance v2, Lׅ/f30;

    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    invoke-direct {v2, v6, v3, v4, v5}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 37
    .line 38
    .line 39
    const/4 v3, -0x1

    .line 40
    invoke-virtual {p0, v1, v3, v2}, Landroid/view/ViewGroup;->addViewInLayout(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)Z

    .line 41
    .line 42
    .line 43
    new-instance v2, Lׅ/К;

    .line 44
    .line 45
    invoke-direct {v2, p0}, Lׅ/К;-><init>(Lcom/maxmpz/widget/player/list/AAItemView;)V

    .line 46
    .line 47
    .line 48
    new-instance v3, Lׅ/H;

    .line 49
    .line 50
    const/high16 v4, 0x3fc00000    # 1.5f

    .line 51
    .line 52
    mul-float v4, v4, v0

    .line 53
    .line 54
    invoke-direct {v3, v1, v2, v4, v0}, Lׅ/H;-><init>(Lcom/maxmpz/widget/base/FastTextView;Lׅ/К;FF)V

    .line 55
    .line 56
    .line 57
    iput-object v3, p0, Lcom/maxmpz/widget/player/list/AAItemView;->Q:Lׅ/H;

    .line 58
    .line 59
    move-object v1, v3

    .line 60
    :cond_1
    iget-object v0, v1, Lׅ/H;->В:Lcom/maxmpz/widget/base/FastTextView;

    .line 61
    .line 62
    const/4 v2, 0x0

    .line 63
    invoke-virtual {v0, v2}, Lcom/maxmpz/widget/base/FastTextView;->setAlpha(F)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    const v3, 0x7f080357

    .line 71
    .line 72
    .line 73
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-static {v2, v3, p1}, Lcom/maxmpz/utils/AUtils;->o(Landroid/content/Context;ILjava/lang/Object;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iget-object p1, v1, Lׅ/H;->B:Lׅ/К;

    .line 85
    .line 86
    const-wide/16 v0, 0x15e

    .line 87
    .line 88
    invoke-virtual {p1, v0, v1}, Lׅ/e5;->X(J)V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public final y1(IIZ)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    instance-of v1, v0, Landroid/graphics/drawable/LevelListDrawable;

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-eqz p3, :cond_0

    .line 12
    .line 13
    move-object p3, v0

    .line 14
    check-cast p3, Landroid/graphics/drawable/LevelListDrawable;

    .line 15
    .line 16
    invoke-virtual {p3, p2}, Landroid/graphics/drawable/DrawableContainer;->setEnterFadeDuration(I)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object p3, v0

    .line 21
    check-cast p3, Landroid/graphics/drawable/LevelListDrawable;

    .line 22
    .line 23
    invoke-virtual {p3, p2}, Landroid/graphics/drawable/DrawableContainer;->setExitFadeDuration(I)V

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 27
    .line 28
    .line 29
    :cond_2
    return-void
.end method

.method public final z0(ILjava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final z1(I)V
    .locals 6

    .line 1
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/list/AAItemView;->u1(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->R:Lׅ/ba0;

    .line 10
    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    new-instance v0, Lׅ/ba0;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lׅ/ba0;-><init>(Lcom/maxmpz/widget/player/list/AAItemView;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->R:Lׅ/ba0;

    .line 19
    .line 20
    iget v3, p0, Lcom/maxmpz/widget/player/list/AAItemView;->g0:I

    .line 21
    .line 22
    iput v3, v0, Lׅ/ba0;->x:I

    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    sub-int/2addr v3, v2

    .line 29
    :goto_0
    if-ltz v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-virtual {v4}, Landroid/view/View;->getId()I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    invoke-virtual {v0, v4, v5}, Lׅ/ba0;->B(Landroid/view/View;I)V

    .line 40
    .line 41
    .line 42
    add-int/lit8 v3, v3, -0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    invoke-static {p0, v2}, Lׅ/th;->р(Landroid/view/View;Z)Lcom/maxmpz/widget/list/PowerList;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    instance-of v4, v3, Lcom/maxmpz/widget/StateBus;

    .line 50
    .line 51
    if-eqz v4, :cond_2

    .line 52
    .line 53
    check-cast v3, Lcom/maxmpz/widget/StateBus;

    .line 54
    .line 55
    iput-object v3, v0, Lׅ/ba0;->A:Lcom/maxmpz/widget/StateBus;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Lׅ/ba0;->А(Z)V

    .line 58
    .line 59
    .line 60
    invoke-interface {v3}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    iput-object v3, v0, Lׅ/ba0;->X:Lcom/maxmpz/widget/MsgBus;

    .line 65
    .line 66
    invoke-interface {v3, v0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->R:Lׅ/ba0;

    .line 71
    .line 72
    if-eqz v0, :cond_2

    .line 73
    .line 74
    iget-object v3, v0, Lׅ/ba0;->X:Lcom/maxmpz/widget/MsgBus;

    .line 75
    .line 76
    invoke-interface {v3, v0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 77
    .line 78
    .line 79
    sget-object v3, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 80
    .line 81
    iput-object v3, v0, Lׅ/ba0;->X:Lcom/maxmpz/widget/MsgBus;

    .line 82
    .line 83
    const/4 v3, 0x0

    .line 84
    iput-object v3, v0, Lׅ/ba0;->A:Lcom/maxmpz/widget/StateBus;

    .line 85
    .line 86
    iput-object v3, p0, Lcom/maxmpz/widget/player/list/AAItemView;->R:Lׅ/ba0;

    .line 87
    .line 88
    :cond_2
    :goto_1
    const v0, 0x7f0d04f4

    .line 89
    .line 90
    .line 91
    if-ne p1, v0, :cond_3

    .line 92
    .line 93
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->i0:Z

    .line 94
    .line 95
    if-nez p1, :cond_4

    .line 96
    .line 97
    iget p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->h0:F

    .line 98
    .line 99
    invoke-virtual {p0, p1}, Landroid/view/View;->setTranslationZ(F)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0, v1}, Landroid/view/View;->setClickable(Z)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, v1}, Landroid/view/View;->setLongClickable(Z)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 109
    .line 110
    .line 111
    iput-boolean v2, p0, Lcom/maxmpz/widget/player/list/AAItemView;->i0:Z

    .line 112
    .line 113
    return-void

    .line 114
    :cond_3
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->i0:Z

    .line 115
    .line 116
    if-eqz p1, :cond_4

    .line 117
    .line 118
    const/4 p1, 0x0

    .line 119
    invoke-virtual {p0, p1}, Landroid/view/View;->setTranslationZ(F)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, v2}, Landroid/view/View;->setClickable(Z)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0, v2}, Landroid/view/View;->setLongClickable(Z)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0, v2}, Landroid/view/View;->setFocusable(Z)V

    .line 129
    .line 130
    .line 131
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->i0:Z

    .line 132
    .line 133
    :cond_4
    return-void
.end method

.method public final К(I)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-lez p1, :cond_0

    .line 3
    .line 4
    const/16 v1, 0xfa

    .line 5
    .line 6
    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    invoke-static {p1}, Lcom/maxmpz/widget/player/AnimTimeHelper;->В(I)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    const/16 v1, 0x10

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-virtual {p0, v1, p1, v2}, Lcom/maxmpz/widget/player/list/AAItemView;->y1(IIZ)V

    .line 20
    .line 21
    .line 22
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->i0:Z

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0, v2}, Landroid/view/View;->setClickable(Z)V

    .line 27
    .line 28
    .line 29
    :cond_1
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/list/AAItemView;->setOverScrollMode(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v2}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->S:Lׅ/r72;

    .line 36
    .line 37
    if-nez p1, :cond_2

    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    const v1, 0x7f0107db

    .line 44
    .line 45
    .line 46
    invoke-static {p1, v1}, Lcom/maxmpz/utils/AUtils;->v(Landroid/content/Context;I)I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    new-instance v1, Lׅ/r72;

    .line 51
    .line 52
    invoke-direct {v1, p1, p0, v0}, Lׅ/r72;-><init>(ILandroid/view/View;Z)V

    .line 53
    .line 54
    .line 55
    iput-object v1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->S:Lׅ/r72;

    .line 56
    .line 57
    iput-object v1, p0, Lcom/maxmpz/widget/base/FastLayout;->O:Lׅ/gn1;

    .line 58
    .line 59
    invoke-virtual {p0, v2}, Landroid/view/View;->setClipToOutline(Z)V

    .line 60
    .line 61
    .line 62
    :cond_2
    return-void
.end method

.method public final О(I)V
    .locals 2

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/list/AAItemView;->setOverScrollMode(I)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0, v0}, Landroid/view/View;->scrollTo(II)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->S:Lׅ/r72;

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/view/View;->setClipToOutline(Z)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->S:Lׅ/r72;

    .line 20
    .line 21
    invoke-virtual {v1}, Lׅ/gn1;->C()V

    .line 22
    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    iput-object v1, p0, Lcom/maxmpz/widget/player/list/AAItemView;->S:Lׅ/r72;

    .line 26
    .line 27
    iput-object v1, p0, Lcom/maxmpz/widget/base/FastLayout;->O:Lׅ/gn1;

    .line 28
    .line 29
    :cond_0
    if-lez p1, :cond_2

    .line 30
    .line 31
    add-int/lit8 v1, p1, -0x32

    .line 32
    .line 33
    if-gez v1, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    move p1, v1

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    const/4 p1, 0x0

    .line 39
    :goto_0
    invoke-virtual {p0, v0, p1, v0}, Lcom/maxmpz/widget/player/list/AAItemView;->y1(IIZ)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final Р(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1, p1}, Lׅ/rm1;->b(ZZ)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    sget-boolean p1, Lcom/maxmpz/widget/player/list/AAItemView;->l0:Z

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/list/AAItemView;->V:Z

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getAlpha()F

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    const/high16 v0, 0x3f800000    # 1.0f

    .line 25
    .line 26
    cmpg-float p1, p1, v0

    .line 27
    .line 28
    if-gez p1, :cond_1

    .line 29
    .line 30
    :cond_0
    const/4 p1, 0x2

    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/widget/player/list/AAItemView;->setLayerType(ILandroid/graphics/Paint;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public final о(F)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 4
    .line 5
    invoke-virtual {v2, p1, v0, v0, v1}, Lׅ/rm1;->r(FZIF)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
