.class public LR6/a;
.super Lcom/auraudio/music/ui/widgets/dragsortlistview/a;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;
.implements Landroid/view/GestureDetector$OnGestureListener;


# static fields
.field public static final I:I = 0x0

.field public static final K:I = 0x1

.field public static final L:I = 0x2

.field public static final M:I = 0x0

.field public static final O:I = 0x1

.field public static final Q:I = -0x1


# instance fields
.field public C:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

.field public D:I

.field public E:Z

.field public H:Landroid/view/GestureDetector$OnGestureListener;

.field public e:I

.field public f:Z

.field public g:I

.field public h:Z

.field public i:Z

.field public j:Landroid/view/GestureDetector;

.field public k:Landroid/view/GestureDetector;

.field public l:I

.field public m:I

.field public n:I

.field public o:I

.field public p:[I

.field public q:I

.field public r:I

.field public s:I

.field public t:I

.field public u:Z

.field public v:F

.field public w:I

.field public x:I

.field public y:I

.field public z:Z


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 2
    invoke-direct {p0, p1, v0, v0, v1}, LR6/a;-><init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;III)V

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;III)V
    .locals 6

    .line 3
    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    .line 4
    invoke-direct/range {v0 .. v5}, LR6/a;-><init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;IIII)V

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;IIII)V
    .locals 7

    .line 5
    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move v5, p5

    .line 6
    invoke-direct/range {v0 .. v6}, LR6/a;-><init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;IIIII)V

    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;IIIII)V
    .locals 4

    .line 7
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/a;-><init>(Landroid/widget/ListView;)V

    const/4 v0, 0x0

    .line 8
    iput v0, p0, LR6/a;->e:I

    const/4 v1, 0x1

    .line 9
    iput-boolean v1, p0, LR6/a;->f:Z

    .line 10
    iput-boolean v0, p0, LR6/a;->h:Z

    .line 11
    iput-boolean v0, p0, LR6/a;->i:Z

    const/4 v2, -0x1

    .line 12
    iput v2, p0, LR6/a;->m:I

    .line 13
    iput v2, p0, LR6/a;->n:I

    .line 14
    iput v2, p0, LR6/a;->o:I

    const/4 v2, 0x2

    .line 15
    new-array v2, v2, [I

    iput-object v2, p0, LR6/a;->p:[I

    .line 16
    iput-boolean v0, p0, LR6/a;->u:Z

    const/high16 v2, 0x43fa0000    # 500.0f

    .line 17
    iput v2, p0, LR6/a;->v:F

    .line 18
    iput-boolean v1, p0, LR6/a;->E:Z

    .line 19
    new-instance v1, LR6/a$a;

    invoke-direct {v1, p0}, LR6/a$a;-><init>(LR6/a;)V

    iput-object v1, p0, LR6/a;->H:Landroid/view/GestureDetector$OnGestureListener;

    .line 20
    iput-object p1, p0, LR6/a;->C:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 21
    new-instance v1, Landroid/view/GestureDetector;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-direct {v1, v2, p0}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    iput-object v1, p0, LR6/a;->j:Landroid/view/GestureDetector;

    .line 22
    new-instance v1, Landroid/view/GestureDetector;

    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    iget-object v3, p0, LR6/a;->H:Landroid/view/GestureDetector$OnGestureListener;

    invoke-direct {v1, v2, v3}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    iput-object v1, p0, LR6/a;->k:Landroid/view/GestureDetector;

    .line 23
    invoke-virtual {v1, v0}, Landroid/view/GestureDetector;->setIsLongpressEnabled(Z)V

    .line 24
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result p1

    iput p1, p0, LR6/a;->l:I

    .line 25
    iput p2, p0, LR6/a;->w:I

    .line 26
    iput p5, p0, LR6/a;->x:I

    .line 27
    iput p6, p0, LR6/a;->y:I

    .line 28
    invoke-virtual {p0, p4}, LR6/a;->w(I)V

    .line 29
    invoke-virtual {p0, p3}, LR6/a;->s(I)V

    return-void
.end method

.method public static synthetic e(LR6/a;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LR6/a;->h:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic f(LR6/a;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LR6/a;->i:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic g(LR6/a;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, LR6/a;->i:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic h(LR6/a;)Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;
    .locals 0

    .line 1
    iget-object p0, p0, LR6/a;->C:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic i(LR6/a;)F
    .locals 0

    .line 1
    iget p0, p0, LR6/a;->v:F

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic j(LR6/a;)I
    .locals 0

    .line 1
    iget p0, p0, LR6/a;->D:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public A(Landroid/view/MotionEvent;)I
    .locals 2

    .line 1
    iget v0, p0, LR6/a;->g:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, p1}, LR6/a;->l(Landroid/view/MotionEvent;)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, -0x1

    .line 12
    :goto_0
    return p1
.end method

.method public B(Landroid/view/MotionEvent;I)I
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    float-to-int v0, v0

    .line 6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    float-to-int v1, v1

    .line 11
    iget-object v2, p0, LR6/a;->C:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 12
    .line 13
    invoke-virtual {v2, v0, v1}, Landroid/widget/AbsListView;->pointToPosition(II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget-object v1, p0, LR6/a;->C:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 18
    .line 19
    invoke-virtual {v1}, Landroid/widget/ListView;->getHeaderViewsCount()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iget-object v2, p0, LR6/a;->C:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 24
    .line 25
    invoke-virtual {v2}, Landroid/widget/ListView;->getFooterViewsCount()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    iget-object v3, p0, LR6/a;->C:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 30
    .line 31
    invoke-virtual {v3}, Landroid/widget/AdapterView;->getCount()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    const/4 v4, -0x1

    .line 36
    if-eq v0, v4, :cond_1

    .line 37
    .line 38
    if-lt v0, v1, :cond_1

    .line 39
    .line 40
    sub-int/2addr v3, v2

    .line 41
    if-ge v0, v3, :cond_1

    .line 42
    .line 43
    iget-object v1, p0, LR6/a;->C:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 44
    .line 45
    invoke-virtual {v1}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    sub-int v2, v0, v2

    .line 50
    .line 51
    invoke-virtual {v1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    float-to-int v2, v2

    .line 60
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    float-to-int p1, p1

    .line 65
    if-nez p2, :cond_0

    .line 66
    .line 67
    move-object p2, v1

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    invoke-virtual {v1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    :goto_0
    if-eqz p2, :cond_1

    .line 74
    .line 75
    iget-object v3, p0, LR6/a;->p:[I

    .line 76
    .line 77
    invoke-virtual {p2, v3}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 78
    .line 79
    .line 80
    iget-object v3, p0, LR6/a;->p:[I

    .line 81
    .line 82
    const/4 v5, 0x0

    .line 83
    aget v5, v3, v5

    .line 84
    .line 85
    if-le v2, v5, :cond_1

    .line 86
    .line 87
    const/4 v6, 0x1

    .line 88
    aget v3, v3, v6

    .line 89
    .line 90
    if-le p1, v3, :cond_1

    .line 91
    .line 92
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    add-int/2addr v5, v3

    .line 97
    if-ge v2, v5, :cond_1

    .line 98
    .line 99
    iget-object v2, p0, LR6/a;->p:[I

    .line 100
    .line 101
    aget v2, v2, v6

    .line 102
    .line 103
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 104
    .line 105
    .line 106
    move-result p2

    .line 107
    add-int/2addr v2, p2

    .line 108
    if-ge p1, v2, :cond_1

    .line 109
    .line 110
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    iput p1, p0, LR6/a;->q:I

    .line 115
    .line 116
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    iput p1, p0, LR6/a;->r:I

    .line 121
    .line 122
    return v0

    .line 123
    :cond_1
    return v4
.end method

.method public c(Landroid/view/View;Landroid/graphics/Point;Landroid/graphics/Point;)V
    .locals 0

    .line 1
    iget-boolean p1, p0, LR6/a;->h:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, LR6/a;->i:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget p1, p2, Landroid/graphics/Point;->x:I

    .line 10
    .line 11
    iput p1, p0, LR6/a;->D:I

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public k(Landroid/view/MotionEvent;)I
    .locals 1

    .line 1
    iget v0, p0, LR6/a;->w:I

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LR6/a;->B(Landroid/view/MotionEvent;I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public l(Landroid/view/MotionEvent;)I
    .locals 1

    .line 1
    iget v0, p0, LR6/a;->y:I

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, LR6/a;->B(Landroid/view/MotionEvent;I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public m()I
    .locals 1

    .line 1
    iget v0, p0, LR6/a;->e:I

    .line 2
    .line 3
    return v0
.end method

.method public n()I
    .locals 1

    .line 1
    iget v0, p0, LR6/a;->g:I

    .line 2
    .line 3
    return v0
.end method

.method public o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LR6/a;->h:Z

    .line 2
    .line 3
    return v0
.end method

.method public onDown(Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    iget-boolean v0, p0, LR6/a;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, LR6/a;->g:I

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget v0, p0, LR6/a;->x:I

    .line 10
    .line 11
    invoke-virtual {p0, p1, v0}, LR6/a;->B(Landroid/view/MotionEvent;I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iput v0, p0, LR6/a;->o:I

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0, p1}, LR6/a;->z(Landroid/view/MotionEvent;)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iput v0, p0, LR6/a;->m:I

    .line 22
    .line 23
    const/4 v1, -0x1

    .line 24
    if-eq v0, v1, :cond_1

    .line 25
    .line 26
    iget v0, p0, LR6/a;->e:I

    .line 27
    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    const/high16 v0, -0x10000

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/widgets/dragsortlistview/a;->d(I)V

    .line 33
    .line 34
    .line 35
    iget v0, p0, LR6/a;->m:I

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    float-to-int v1, v1

    .line 42
    iget v2, p0, LR6/a;->q:I

    .line 43
    .line 44
    sub-int/2addr v1, v2

    .line 45
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    float-to-int v2, v2

    .line 50
    iget v3, p0, LR6/a;->r:I

    .line 51
    .line 52
    sub-int/2addr v2, v3

    .line 53
    invoke-virtual {p0, v0, v1, v2}, LR6/a;->y(III)Z

    .line 54
    .line 55
    .line 56
    :cond_1
    const/4 v0, 0x0

    .line 57
    iput-boolean v0, p0, LR6/a;->i:Z

    .line 58
    .line 59
    const/4 v1, 0x1

    .line 60
    iput-boolean v1, p0, LR6/a;->z:Z

    .line 61
    .line 62
    iput v0, p0, LR6/a;->D:I

    .line 63
    .line 64
    invoke-virtual {p0, p1}, LR6/a;->A(Landroid/view/MotionEvent;)I

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    iput p1, p0, LR6/a;->n:I

    .line 69
    .line 70
    return v1
.end method

.method public final onFling(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public onLongPress(Landroid/view/MotionEvent;)V
    .locals 3

    .line 1
    iget p1, p0, LR6/a;->m:I

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    iget p1, p0, LR6/a;->e:I

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, LR6/a;->C:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p1, v0}, Landroid/view/View;->performHapticFeedback(I)Z

    .line 15
    .line 16
    .line 17
    const p1, -0x777778

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/a;->d(I)V

    .line 21
    .line 22
    .line 23
    iget p1, p0, LR6/a;->m:I

    .line 24
    .line 25
    iget v0, p0, LR6/a;->s:I

    .line 26
    .line 27
    iget v1, p0, LR6/a;->q:I

    .line 28
    .line 29
    sub-int/2addr v0, v1

    .line 30
    iget v1, p0, LR6/a;->t:I

    .line 31
    .line 32
    iget v2, p0, LR6/a;->r:I

    .line 33
    .line 34
    sub-int/2addr v1, v2

    .line 35
    invoke-virtual {p0, p1, v0, v1}, LR6/a;->y(III)Z

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void
.end method

.method public onScroll(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 8

    .line 1
    const/4 p3, 0x0

    .line 2
    if-eqz p1, :cond_7

    .line 3
    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    goto/16 :goto_0

    .line 7
    .line 8
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 9
    .line 10
    .line 11
    move-result p4

    .line 12
    float-to-int p4, p4

    .line 13
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    float-to-int p1, p1

    .line 18
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    float-to-int v0, v0

    .line 23
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    float-to-int p2, p2

    .line 28
    iget v1, p0, LR6/a;->q:I

    .line 29
    .line 30
    sub-int v1, v0, v1

    .line 31
    .line 32
    iget v2, p0, LR6/a;->r:I

    .line 33
    .line 34
    sub-int v2, p2, v2

    .line 35
    .line 36
    iget-boolean v3, p0, LR6/a;->z:Z

    .line 37
    .line 38
    if-eqz v3, :cond_7

    .line 39
    .line 40
    iget-boolean v3, p0, LR6/a;->u:Z

    .line 41
    .line 42
    if-nez v3, :cond_7

    .line 43
    .line 44
    iget v3, p0, LR6/a;->m:I

    .line 45
    .line 46
    const/4 v4, -0x1

    .line 47
    if-ne v3, v4, :cond_1

    .line 48
    .line 49
    iget v5, p0, LR6/a;->n:I

    .line 50
    .line 51
    if-eq v5, v4, :cond_7

    .line 52
    .line 53
    :cond_1
    const/16 v5, 0x32

    .line 54
    .line 55
    const/high16 v6, -0x10000

    .line 56
    .line 57
    const/4 v7, 0x1

    .line 58
    if-eq v3, v4, :cond_4

    .line 59
    .line 60
    iget v3, p0, LR6/a;->e:I

    .line 61
    .line 62
    if-ne v3, v7, :cond_2

    .line 63
    .line 64
    sub-int v3, p2, p1

    .line 65
    .line 66
    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    iget v4, p0, LR6/a;->l:I

    .line 71
    .line 72
    if-le v3, v4, :cond_2

    .line 73
    .line 74
    iget-boolean v3, p0, LR6/a;->f:Z

    .line 75
    .line 76
    if-eqz v3, :cond_2

    .line 77
    .line 78
    iget-boolean v3, p0, LR6/a;->E:Z

    .line 79
    .line 80
    if-eqz v3, :cond_2

    .line 81
    .line 82
    invoke-virtual {p0, v6}, Lcom/auraudio/music/ui/widgets/dragsortlistview/a;->d(I)V

    .line 83
    .line 84
    .line 85
    iget p1, p0, LR6/a;->m:I

    .line 86
    .line 87
    invoke-virtual {p0, p1, v1, v2}, LR6/a;->y(III)Z

    .line 88
    .line 89
    .line 90
    goto/16 :goto_0

    .line 91
    .line 92
    :cond_2
    iget v3, p0, LR6/a;->e:I

    .line 93
    .line 94
    if-eqz v3, :cond_7

    .line 95
    .line 96
    sub-int/2addr v0, p4

    .line 97
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 98
    .line 99
    .line 100
    move-result p4

    .line 101
    iget v3, p0, LR6/a;->l:I

    .line 102
    .line 103
    if-le p4, v3, :cond_7

    .line 104
    .line 105
    sub-int/2addr p2, p1

    .line 106
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 107
    .line 108
    .line 109
    move-result p1

    .line 110
    iget p4, p0, LR6/a;->l:I

    .line 111
    .line 112
    if-ge p1, p4, :cond_7

    .line 113
    .line 114
    iget-boolean p1, p0, LR6/a;->h:Z

    .line 115
    .line 116
    if-eqz p1, :cond_7

    .line 117
    .line 118
    iget-boolean p1, p0, LR6/a;->E:Z

    .line 119
    .line 120
    if-eqz p1, :cond_7

    .line 121
    .line 122
    invoke-virtual {p0, v6}, Lcom/auraudio/music/ui/widgets/dragsortlistview/a;->d(I)V

    .line 123
    .line 124
    .line 125
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    if-le p1, v5, :cond_3

    .line 130
    .line 131
    iput-boolean v7, p0, LR6/a;->i:Z

    .line 132
    .line 133
    iget p1, p0, LR6/a;->n:I

    .line 134
    .line 135
    invoke-virtual {p0, p1, v1, v2}, LR6/a;->y(III)Z

    .line 136
    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_3
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    iget p2, p0, LR6/a;->l:I

    .line 144
    .line 145
    if-le p1, p2, :cond_7

    .line 146
    .line 147
    iput-boolean p3, p0, LR6/a;->z:Z

    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_4
    iget v3, p0, LR6/a;->n:I

    .line 151
    .line 152
    if-eq v3, v4, :cond_7

    .line 153
    .line 154
    sub-int/2addr v0, p4

    .line 155
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 156
    .line 157
    .line 158
    move-result p4

    .line 159
    iget v3, p0, LR6/a;->l:I

    .line 160
    .line 161
    if-le p4, v3, :cond_6

    .line 162
    .line 163
    iget-boolean p4, p0, LR6/a;->h:Z

    .line 164
    .line 165
    if-eqz p4, :cond_6

    .line 166
    .line 167
    iget-boolean p4, p0, LR6/a;->E:Z

    .line 168
    .line 169
    if-eqz p4, :cond_6

    .line 170
    .line 171
    invoke-virtual {p0, v6}, Lcom/auraudio/music/ui/widgets/dragsortlistview/a;->d(I)V

    .line 172
    .line 173
    .line 174
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 175
    .line 176
    .line 177
    move-result p4

    .line 178
    if-le p4, v5, :cond_5

    .line 179
    .line 180
    iput-boolean v7, p0, LR6/a;->i:Z

    .line 181
    .line 182
    iget p1, p0, LR6/a;->n:I

    .line 183
    .line 184
    invoke-virtual {p0, p1, v1, v2}, LR6/a;->y(III)Z

    .line 185
    .line 186
    .line 187
    goto :goto_0

    .line 188
    :cond_5
    sub-int/2addr p2, p1

    .line 189
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 190
    .line 191
    .line 192
    move-result p1

    .line 193
    iget p2, p0, LR6/a;->l:I

    .line 194
    .line 195
    if-le p1, p2, :cond_7

    .line 196
    .line 197
    iput-boolean p3, p0, LR6/a;->z:Z

    .line 198
    .line 199
    goto :goto_0

    .line 200
    :cond_6
    sub-int/2addr p2, p1

    .line 201
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 202
    .line 203
    .line 204
    move-result p1

    .line 205
    iget p2, p0, LR6/a;->l:I

    .line 206
    .line 207
    if-le p1, p2, :cond_7

    .line 208
    .line 209
    iput-boolean p3, p0, LR6/a;->z:Z

    .line 210
    .line 211
    :cond_7
    :goto_0
    return p3
.end method

.method public onShowPress(Landroid/view/MotionEvent;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onSingleTapUp(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget-boolean p1, p0, LR6/a;->h:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget p1, p0, LR6/a;->g:I

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget p1, p0, LR6/a;->o:I

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    if-eq p1, v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, LR6/a;->C:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/widget/ListView;->getHeaderViewsCount()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    sub-int/2addr p1, v1

    .line 21
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->t0(I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    const/4 p1, 0x1

    .line 25
    return p1
.end method

.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    iget-object p1, p0, LR6/a;->C:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->k0()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p1, :cond_6

    .line 9
    .line 10
    iget-object p1, p0, LR6/a;->C:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->l0()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    iget-object p1, p0, LR6/a;->j:Landroid/view/GestureDetector;

    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 22
    .line 23
    .line 24
    iget-boolean p1, p0, LR6/a;->h:Z

    .line 25
    .line 26
    const/4 v1, 0x1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    iget-boolean p1, p0, LR6/a;->u:Z

    .line 30
    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    iget p1, p0, LR6/a;->g:I

    .line 34
    .line 35
    if-ne p1, v1, :cond_1

    .line 36
    .line 37
    iget-object p1, p0, LR6/a;->k:Landroid/view/GestureDetector;

    .line 38
    .line 39
    invoke-virtual {p1, p2}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 40
    .line 41
    .line 42
    :cond_1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    and-int/lit16 p1, p1, 0xff

    .line 47
    .line 48
    if-eqz p1, :cond_5

    .line 49
    .line 50
    if-eq p1, v1, :cond_2

    .line 51
    .line 52
    const/4 p2, 0x3

    .line 53
    if-eq p1, p2, :cond_4

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    iget-boolean p1, p0, LR6/a;->h:Z

    .line 57
    .line 58
    if-eqz p1, :cond_4

    .line 59
    .line 60
    iget-boolean p1, p0, LR6/a;->i:Z

    .line 61
    .line 62
    if-eqz p1, :cond_4

    .line 63
    .line 64
    iget p1, p0, LR6/a;->D:I

    .line 65
    .line 66
    if-ltz p1, :cond_3

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    neg-int p1, p1

    .line 70
    :goto_0
    iget-object p2, p0, LR6/a;->C:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 71
    .line 72
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    div-int/lit8 p2, p2, 0x2

    .line 77
    .line 78
    if-le p1, p2, :cond_4

    .line 79
    .line 80
    iget-object p1, p0, LR6/a;->C:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 81
    .line 82
    const/4 p2, 0x0

    .line 83
    invoke-virtual {p1, v1, p2}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->C0(ZF)Z

    .line 84
    .line 85
    .line 86
    :cond_4
    iput-boolean v0, p0, LR6/a;->i:Z

    .line 87
    .line 88
    iput-boolean v0, p0, LR6/a;->u:Z

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_5
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    float-to-int p1, p1

    .line 96
    iput p1, p0, LR6/a;->s:I

    .line 97
    .line 98
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    float-to-int p1, p1

    .line 103
    iput p1, p0, LR6/a;->t:I

    .line 104
    .line 105
    :cond_6
    :goto_1
    return v0
.end method

.method public p()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LR6/a;->f:Z

    .line 2
    .line 3
    return v0
.end method

.method public q(I)V
    .locals 0

    .line 1
    iput p1, p0, LR6/a;->x:I

    .line 2
    .line 3
    return-void
.end method

.method public r(I)V
    .locals 0

    .line 1
    iput p1, p0, LR6/a;->w:I

    .line 2
    .line 3
    return-void
.end method

.method public s(I)V
    .locals 0

    .line 1
    iput p1, p0, LR6/a;->e:I

    .line 2
    .line 3
    return-void
.end method

.method public t(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LR6/a;->E:Z

    .line 2
    .line 3
    return-void
.end method

.method public u(I)V
    .locals 0

    .line 1
    iput p1, p0, LR6/a;->y:I

    .line 2
    .line 3
    return-void
.end method

.method public v(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LR6/a;->h:Z

    .line 2
    .line 3
    return-void
.end method

.method public w(I)V
    .locals 0

    .line 1
    iput p1, p0, LR6/a;->g:I

    .line 2
    .line 3
    return-void
.end method

.method public x(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LR6/a;->f:Z

    .line 2
    .line 3
    return-void
.end method

.method public y(III)Z
    .locals 3

    .line 1
    iget-boolean v0, p0, LR6/a;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, LR6/a;->i:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/16 v0, 0xc

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    iget-boolean v1, p0, LR6/a;->h:Z

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    iget-boolean v1, p0, LR6/a;->i:Z

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    or-int/lit8 v0, v0, 0x3

    .line 22
    .line 23
    :cond_1
    iget-object v1, p0, LR6/a;->C:Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;

    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/widget/ListView;->getHeaderViewsCount()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    sub-int/2addr p1, v2

    .line 30
    invoke-virtual {v1, p1, v0, p2, p3}, Lcom/auraudio/music/ui/widgets/dragsortlistview/DragSortListView;->y0(IIII)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    iput-boolean p1, p0, LR6/a;->u:Z

    .line 35
    .line 36
    return p1
.end method

.method public z(Landroid/view/MotionEvent;)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LR6/a;->k(Landroid/view/MotionEvent;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method
