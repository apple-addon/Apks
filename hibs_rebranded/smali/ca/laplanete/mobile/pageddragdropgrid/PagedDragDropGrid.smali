.class public Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;
.super Landroid/widget/HorizontalScrollView;
.source "SourceFile"

# interfaces
.implements Lx1/c;
.implements Landroid/view/GestureDetector$OnGestureListener;


# static fields
.field public static final i:I = 0x1f4


# instance fields
.field public a:I

.field public b:Z

.field public c:Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;

.field public d:Lx1/d;

.field public e:Landroid/view/View$OnClickListener;

.field public f:Landroid/view/GestureDetector;

.field public g:Lx1/b;

.field public h:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 13
    invoke-direct {p0, p1}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    .line 14
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->a:I

    .line 15
    iput-boolean p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->b:Z

    .line 16
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->k()V

    .line 17
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->j()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 7
    invoke-direct {p0, p1, p2}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x0

    .line 8
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->a:I

    .line 9
    iput-boolean p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->b:Z

    .line 10
    invoke-direct {p0, p2}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->setBackground(Landroid/util/AttributeSet;)V

    .line 11
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->k()V

    .line 12
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->j()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    .line 2
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->a:I

    .line 3
    iput-boolean p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->b:Z

    .line 4
    invoke-direct {p0, p2}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->setBackground(Landroid/util/AttributeSet;)V

    .line 5
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->k()V

    .line 6
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->j()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;ILx1/d;)V
    .locals 0

    .line 18
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    .line 19
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->a:I

    .line 20
    iput-boolean p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->b:Z

    .line 21
    invoke-direct {p0, p2}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->setBackground(Landroid/util/AttributeSet;)V

    .line 22
    iput-object p4, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->d:Lx1/d;

    .line 23
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->k()V

    .line 24
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->j()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;Lx1/d;)V
    .locals 0

    .line 25
    invoke-direct {p0, p1, p2}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x0

    .line 26
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->a:I

    .line 27
    iput-boolean p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->b:Z

    .line 28
    invoke-direct {p0, p2}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->setBackground(Landroid/util/AttributeSet;)V

    .line 29
    iput-object p3, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->d:Lx1/d;

    .line 30
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->k()V

    .line 31
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->j()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lx1/d;)V
    .locals 0

    .line 32
    invoke-direct {p0, p1}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    .line 33
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->a:I

    .line 34
    iput-boolean p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->b:Z

    .line 35
    iput-object p2, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->d:Lx1/d;

    .line 36
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->k()V

    .line 37
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->j()V

    return-void
.end method

.method public static synthetic i(Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;)Landroid/view/GestureDetector;
    .locals 0

    .line 1
    iget-object p0, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->f:Landroid/view/GestureDetector;

    .line 2
    .line 3
    return-object p0
.end method

.method private setBackground(Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    const-string v0, "background"

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const-string v2, "http://schemas.android.com/apk/res/android"

    .line 5
    .line 6
    invoke-interface {p1, v2, v0, v1}, Landroid/util/AttributeSet;->getAttributeResourceValue(Ljava/lang/String;Ljava/lang/String;I)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->h:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 2

    .line 1
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->a:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    sub-int/2addr v0, v1

    .line 5
    if-ltz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    :goto_0
    return v1
.end method

.method public b()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->requestDisallowInterceptTouchEvent(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public c()I
    .locals 1

    .line 1
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public d()V
    .locals 2

    .line 1
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->a:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->e()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->g(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public e()Z
    .locals 3

    .line 1
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->a:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iget-object v2, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->d:Lx1/d;

    .line 6
    .line 7
    invoke-interface {v2}, Lx1/d;->b()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v0, v2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    return v1
.end method

.method public f()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->requestDisallowInterceptTouchEvent(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public g(I)V
    .locals 2

    .line 1
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->a:I

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int v0, v0, p1

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0, v0, v1}, Landroid/widget/HorizontalScrollView;->smoothScrollTo(II)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->g:Lx1/b;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {v0, p0, p1}, Lx1/b;->a(Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public h()V
    .locals 2

    .line 1
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->a:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->a()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->g(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final j()V
    .locals 3

    .line 1
    new-instance v0, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->c:Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;

    .line 11
    .line 12
    iget v1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->h:I

    .line 13
    .line 14
    const/4 v2, -0x1

    .line 15
    if-eq v1, v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->c:Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public k()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroid/view/View;->setScrollBarStyle(I)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Landroid/view/GestureDetector;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, v1, p0}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->f:Landroid/view/GestureDetector;

    .line 21
    .line 22
    :cond_0
    new-instance v0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid$a;

    .line 23
    .line 24
    invoke-direct {v0, p0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid$a;-><init>(Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public l()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->j()V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->c:Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;

    .line 8
    .line 9
    iget-object v1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->d:Lx1/d;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->setAdapter(Lx1/d;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->c:Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->setContainer(Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->c:Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;

    .line 20
    .line 21
    iget-object v1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->e:Landroid/view/View$OnClickListener;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public m(Landroid/view/View;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->c:Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->onLongClick(Landroid/view/View;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public n(II)V
    .locals 3

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "index:"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->c:Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;

    .line 24
    .line 25
    invoke-virtual {v0, p1, p2}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->s0(II)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public o(I)V
    .locals 0

    .line 1
    iput p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->a:I

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->b:Z

    .line 5
    .line 6
    return-void
.end method

.method public onDown(Landroid/view/MotionEvent;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public onFling(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 0

    .line 1
    const/high16 p1, -0x3c060000    # -500.0f

    .line 2
    .line 3
    const/4 p2, 0x1

    .line 4
    cmpg-float p1, p3, p1

    .line 5
    .line 6
    if-gez p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->d()V

    .line 9
    .line 10
    .line 11
    return p2

    .line 12
    :cond_0
    const/high16 p1, 0x43fa0000    # 500.0f

    .line 13
    .line 14
    cmpl-float p1, p3, p1

    .line 15
    .line 16
    if-lez p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->h()V

    .line 19
    .line 20
    .line 21
    return p2

    .line 22
    :cond_1
    const/4 p1, 0x0

    .line 23
    return p1
.end method

.method public onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/widget/HorizontalScrollView;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->b:Z

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    iput-boolean p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->b:Z

    .line 10
    .line 11
    invoke-virtual {p0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->p()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onLongPress(Landroid/view/MotionEvent;)V
    .locals 0

    return-void
.end method

.method public onScroll(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public onShowPress(Landroid/view/MotionEvent;)V
    .locals 0

    return-void
.end method

.method public onSingleTapUp(Landroid/view/MotionEvent;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final p()V
    .locals 1

    .line 1
    iget v0, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->a:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->g(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setAdapter(Lx1/d;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->d:Lx1/d;

    .line 2
    .line 3
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->c:Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->setAdapter(Lx1/d;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->c:Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;

    .line 9
    .line 10
    invoke-virtual {p1, p0}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->setContainer(Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public setClickListener(Landroid/view/View$OnClickListener;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->e:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->c:Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lca/laplanete/mobile/pageddragdropgrid/DragDropGrid;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setOnPageChangedListener(Lx1/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->g:Lx1/b;

    .line 2
    .line 3
    return-void
.end method
