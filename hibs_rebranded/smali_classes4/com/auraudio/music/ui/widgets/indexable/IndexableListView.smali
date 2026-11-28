.class public Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;
.super Landroid/widget/ListView;
.source "SourceFile"


# static fields
.field public static final h:Ljava/lang/String; = "IndexableListView"


# instance fields
.field public a:Z

.field public b:Lcom/auraudio/music/ui/widgets/indexable/a;

.field public c:Landroid/view/GestureDetector;

.field public d:I

.field public e:I

.field public f:I

.field public g:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/widget/ListView;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->a:Z

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->c:Landroid/view/GestureDetector;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2}, Landroid/widget/ListView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->a:Z

    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 8
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->c:Landroid/view/GestureDetector;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 9
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/ListView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p1, 0x0

    .line 10
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->a:Z

    const/4 p1, 0x0

    .line 11
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 12
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->c:Landroid/view/GestureDetector;

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->c()V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;)Lcom/auraudio/music/ui/widgets/indexable/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final synthetic c()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    instance-of v0, v0, Landroid/widget/BaseAdapter;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroid/widget/BaseAdapter;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/widget/ListView;->draw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->m(Landroid/graphics/Canvas;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public isFastScrollEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->a:Z

    .line 2
    .line 3
    return v0
.end method

.method public layoutChildren()V
    .locals 4

    .line 1
    :try_start_0
    invoke-super {p0}, Landroid/widget/ListView;->layoutChildren()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    goto :goto_0

    .line 5
    :catchall_0
    move-exception v0

    .line 6
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->h:Ljava/lang/String;

    .line 10
    .line 11
    new-instance v2, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v3, "ERR, msg->"

    .line 17
    .line 18
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 33
    .line 34
    .line 35
    :goto_0
    return-void
.end method

.method public onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/indexable/a;->s()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/ui/widgets/indexable/a;->l(FF)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/ListView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    return p1
.end method

.method public onSizeChanged(IIII)V
    .locals 1

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/ListView;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->d:I

    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->e:I

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->f:I

    .line 9
    .line 10
    iput p4, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->g:I

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/auraudio/music/ui/widgets/indexable/a;->t(IIII)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->u(Landroid/view/MotionEvent;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    return p1

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->c:Landroid/view/GestureDetector;

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    new-instance v0, Landroid/view/GestureDetector;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    new-instance v2, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView$a;

    .line 24
    .line 25
    invoke-direct {v2, p0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView$a;-><init>(Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;)V

    .line 26
    .line 27
    .line 28
    invoke-direct {v0, v1, v2}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->c:Landroid/view/GestureDetector;

    .line 32
    .line 33
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->c:Landroid/view/GestureDetector;

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 36
    .line 37
    .line 38
    invoke-super {p0, p1}, Landroid/widget/ListView;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    return p1
.end method

.method public bridge synthetic setAdapter(Landroid/widget/Adapter;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/widget/ListAdapter;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->setAdapter(Landroid/widget/ListAdapter;)V

    return-void
.end method

.method public setAdapter(Landroid/widget/ListAdapter;)V
    .locals 1

    .line 2
    invoke-super {p0, p1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    if-eqz v0, :cond_0

    .line 4
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->w(Landroid/widget/Adapter;)V

    :cond_0
    return-void
.end method

.method public setFastScrollEnabled(Z)V
    .locals 5

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->a:Z

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_2

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    new-instance p1, Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-direct {p1, v1, p0}, Lcom/auraudio/music/ui/widgets/indexable/a;-><init>(Landroid/content/Context;Landroid/widget/ListView;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 20
    .line 21
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 22
    .line 23
    new-instance v1, LS6/b;

    .line 24
    .line 25
    invoke-direct {v1, p0}, LS6/b;-><init>(Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v1}, Lcom/auraudio/music/ui/widgets/indexable/a;->setOnCallBackRefreshListener(Lcom/auraudio/music/ui/widgets/indexable/a$b;)V

    .line 29
    .line 30
    .line 31
    iget p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->d:I

    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 36
    .line 37
    iget v2, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->e:I

    .line 38
    .line 39
    iget v3, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->f:I

    .line 40
    .line 41
    iget v4, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->g:I

    .line 42
    .line 43
    invoke-virtual {v1, p1, v2, v3, v4}, Lcom/auraudio/music/ui/widgets/indexable/a;->t(IIII)V

    .line 44
    .line 45
    .line 46
    :cond_1
    invoke-super {p0, v0}, Landroid/widget/ListView;->setFastScrollEnabled(Z)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 51
    .line 52
    if-eqz p1, :cond_3

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->r()V

    .line 55
    .line 56
    .line 57
    const/4 p1, 0x0

    .line 58
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 59
    .line 60
    :cond_3
    invoke-super {p0, v0}, Landroid/widget/ListView;->setFastScrollEnabled(Z)V

    .line 61
    .line 62
    .line 63
    :goto_0
    return-void
.end method

.method public setOnIndexScrollerTouchUpListener(Lcom/auraudio/music/ui/widgets/indexable/a$c;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/indexable/IndexableListView;->b:Lcom/auraudio/music/ui/widgets/indexable/a;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/indexable/a;->setOnIndexScrollerTouchUpListener(Lcom/auraudio/music/ui/widgets/indexable/a$c;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public setSelection(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/ListView;->setSelection(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
