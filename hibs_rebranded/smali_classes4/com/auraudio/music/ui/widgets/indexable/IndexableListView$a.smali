.class public Lcom/auraudio/music/ui/widgets/indexable/IndexableListView$a;
.super Landroid/view/GestureDetector$SimpleOnGestureListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->onTouchEvent(Landroid/view/MotionEvent;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView$a;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/view/GestureDetector$SimpleOnGestureListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFling(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView$a;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->b(Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;)Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView$a;->a:Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->b(Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;)Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/indexable/a;->A()V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/GestureDetector$SimpleOnGestureListener;->onFling(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1
.end method
