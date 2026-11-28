.class public final synthetic Lcom/apple/android/music/listennow/O;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$k$a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowRoomFragment;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/listennow/ListenNowRoomFragment;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/O;->a:Lcom/apple/android/music/listennow/ListenNowRoomFragment;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/apple/android/music/listennow/O;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/listennow/O;->a:Lcom/apple/android/music/listennow/ListenNowRoomFragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroid/view/View;->isLaidOut()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    iget-wide v3, p0, Lcom/apple/android/music/listennow/O;->b:J

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/view/View;->isLayoutRequested()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    new-instance v1, Lcom/apple/android/music/listennow/P$a;

    .line 26
    .line 27
    invoke-direct {v1, v0}, Lcom/apple/android/music/listennow/P$a;-><init>(Lcom/apple/android/music/listennow/ListenNowRoomFragment;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v1, v3, v4}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    new-instance p0, Lcom/apple/android/music/listennow/P$b;

    .line 35
    .line 36
    invoke-direct {p0, v0, v3, v4}, Lcom/apple/android/music/listennow/P$b;-><init>(Lcom/apple/android/music/listennow/ListenNowRoomFragment;J)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, p0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
