.class public Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->k()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;


# direct methods
.method public constructor <init>(Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid$a;->a:Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid$a;->a:Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;

    .line 2
    .line 3
    invoke-static {v0}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->i(Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;)Landroid/view/GestureDetector;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p2}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x1

    .line 18
    if-eq v1, v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    const/4 v1, 0x3

    .line 25
    if-ne p2, v1, :cond_1

    .line 26
    .line 27
    :cond_0
    iget-object p2, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid$a;->a:Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;

    .line 28
    .line 29
    invoke-virtual {p2}, Landroid/view/View;->getScrollX()I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    div-int/lit8 v0, p1, 0x2

    .line 38
    .line 39
    add-int/2addr p2, v0

    .line 40
    div-int/2addr p2, p1

    .line 41
    iget-object p1, p0, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid$a;->a:Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Lca/laplanete/mobile/pageddragdropgrid/PagedDragDropGrid;->g(I)V

    .line 44
    .line 45
    .line 46
    return v2

    .line 47
    :cond_1
    return v0
.end method
