.class public final Lcom/apple/android/music/player/fragment/c$a;
.super Landroid/view/GestureDetector$SimpleOnGestureListener;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/fragment/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/c;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/c$a;->a:Lcom/apple/android/music/player/fragment/c;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/view/GestureDetector$SimpleOnGestureListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onLongPress(Landroid/view/MotionEvent;)V
    .locals 3

    .line 1
    const/4 p1, 0x1

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/c$a;->a:Lcom/apple/android/music/player/fragment/c;

    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/player/fragment/c;->e:Z

    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/c;->b:Ljava/util/LinkedList;

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/c;->h:Lcom/apple/android/music/player/fragment/e;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/view/MotionEvent;

    .line 31
    .line 32
    invoke-virtual {v1}, Lcom/apple/android/music/player/fragment/e;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-virtual {v2, v0}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/view/MotionEvent;->recycle()V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-virtual {p1}, Ljava/util/LinkedList;->clear()V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/c;->f:Landroid/view/MotionEvent;

    .line 48
    .line 49
    if-eqz p1, :cond_2

    .line 50
    .line 51
    invoke-virtual {v1}, Lcom/apple/android/music/player/fragment/e;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/c;->f:Landroid/view/MotionEvent;

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/c;->f:Landroid/view/MotionEvent;

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    .line 63
    .line 64
    .line 65
    const/4 p1, 0x0

    .line 66
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/c;->f:Landroid/view/MotionEvent;

    .line 67
    .line 68
    :cond_2
    return-void
.end method
