.class public final Lcom/apple/android/music/library/FastScroller$d;
.super Landroidx/recyclerview/widget/RecyclerView$s;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/library/FastScroller;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public final a:Landroidx/recyclerview/widget/RecyclerView;

.field public final b:Lcom/apple/android/music/library/FastScroller;

.field public c:I

.field public final d:Landroid/os/Handler;

.field public e:Z

.field public final f:Lcom/apple/android/music/library/FastScroller$d$a;


# direct methods
.method public constructor <init>(Landroidx/recyclerview/widget/RecyclerView;Lcom/apple/android/music/library/FastScroller;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$s;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Handler;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/library/FastScroller$d;->d:Landroid/os/Handler;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/apple/android/music/library/FastScroller$d;->e:Z

    .line 13
    .line 14
    new-instance v0, Lcom/apple/android/music/library/FastScroller$d$a;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/FastScroller$d$a;-><init>(Lcom/apple/android/music/library/FastScroller$d;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/apple/android/music/library/FastScroller$d;->f:Lcom/apple/android/music/library/FastScroller$d$a;

    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/library/FastScroller$d;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 22
    .line 23
    iput-object p2, p0, Lcom/apple/android/music/library/FastScroller$d;->b:Lcom/apple/android/music/library/FastScroller;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final a(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 3

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/apple/android/music/library/FastScroller$d;->e:Z

    .line 3
    .line 4
    iget-object p1, p0, Lcom/apple/android/music/library/FastScroller$d;->f:Lcom/apple/android/music/library/FastScroller$d$a;

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/library/FastScroller$d;->d:Landroid/os/Handler;

    .line 7
    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    const-wide/16 v1, 0x4b0

    .line 11
    .line 12
    invoke-virtual {v0, p1, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {v0, p1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/library/FastScroller$d;->b:Lcom/apple/android/music/library/FastScroller;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->isActivated()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
.end method

.method public final c(Landroidx/recyclerview/widget/RecyclerView;II)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/library/FastScroller$d;->b:Lcom/apple/android/music/library/FastScroller;

    .line 2
    .line 3
    iget-boolean p2, p1, Lcom/apple/android/music/library/FastScroller;->x:Z

    .line 4
    .line 5
    if-nez p2, :cond_5

    .line 6
    .line 7
    iget-boolean p2, p0, Lcom/apple/android/music/library/FastScroller$d;->e:Z

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->isActivated()Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    const/4 p3, 0x0

    .line 17
    if-eqz p2, :cond_1

    .line 18
    .line 19
    invoke-virtual {p1, p3}, Landroid/view/View;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/library/FastScroller;->getScrollBase()Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/library/FastScroller;->getBubble()Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    iget-object p2, p0, Lcom/apple/android/music/library/FastScroller$d;->a:Landroidx/recyclerview/widget/RecyclerView;

    .line 37
    .line 38
    invoke-virtual {p2, p3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {v0}, Landroidx/recyclerview/widget/RecyclerView;->M(Landroid/view/View;)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    add-int/2addr v1, v0

    .line 51
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    if-nez v0, :cond_2

    .line 60
    .line 61
    move v0, p3

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    add-int/lit8 v2, p2, -0x1

    .line 64
    .line 65
    if-ne v1, v2, :cond_3

    .line 66
    .line 67
    move v0, v2

    .line 68
    :cond_3
    :goto_0
    int-to-float v0, v0

    .line 69
    int-to-float p2, p2

    .line 70
    div-float/2addr v0, p2

    .line 71
    sget-boolean p2, Lcom/apple/android/music/library/FastScroller;->H:Z

    .line 72
    .line 73
    if-nez p2, :cond_4

    .line 74
    .line 75
    iget p0, p0, Lcom/apple/android/music/library/FastScroller$d;->c:I

    .line 76
    .line 77
    int-to-float p0, p0

    .line 78
    mul-float/2addr p0, v0

    .line 79
    invoke-static {p1, p0}, Lcom/apple/android/music/library/FastScroller;->a(Lcom/apple/android/music/library/FastScroller;F)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/apple/android/music/library/FastScroller;->getScrollBase()Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    const/4 p1, 0x4

    .line 87
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :cond_4
    invoke-static {p1}, Lcom/apple/android/music/library/FastScroller;->c(Lcom/apple/android/music/library/FastScroller;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/apple/android/music/library/FastScroller;->getScrollBase()Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-virtual {p0, p3}, Landroid/view/View;->setVisibility(I)V

    .line 99
    .line 100
    .line 101
    :cond_5
    :goto_1
    return-void
.end method
