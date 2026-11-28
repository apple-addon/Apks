.class public final Lcom/apple/android/music/listennow/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/c0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/listennow/ListenNowRoomFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/listennow/ListenNowRoomFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/listennow/P;->a:Lcom/apple/android/music/listennow/ListenNowRoomFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lcom/airbnb/epoxy/o;)V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "result"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget p1, Lcom/apple/android/music/listennow/ListenNowRoomFragment;->j:I

    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/listennow/P;->a:Lcom/apple/android/music/listennow/ListenNowRoomFragment;

    .line 10
    .line 11
    iget-object v1, p1, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->c:Lcom/airbnb/epoxy/r;

    .line 12
    .line 13
    check-cast v1, Lcom/apple/android/music/room/epoxy/BaseMediaApiRoomEpoxyController;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v1, p0}, Lcom/airbnb/epoxy/r;->removeModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getItemAnimator()Landroidx/recyclerview/widget/RecyclerView$k;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-eqz p0, :cond_4

    .line 29
    .line 30
    iget-wide v1, p0, Landroidx/recyclerview/widget/RecyclerView$k;->c:J

    .line 31
    .line 32
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iget-wide v2, p0, Landroidx/recyclerview/widget/RecyclerView$k;->e:J

    .line 37
    .line 38
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    iget-wide v3, p0, Landroidx/recyclerview/widget/RecyclerView$k;->f:J

    .line 43
    .line 44
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    iget-wide v4, p0, Landroidx/recyclerview/widget/RecyclerView$k;->d:J

    .line 49
    .line 50
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    filled-new-array {v1, v2, v3, p0}, [Ljava/lang/Long;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, [Ljava/lang/Comparable;

    .line 59
    .line 60
    array-length v1, p0

    .line 61
    if-nez v1, :cond_1

    .line 62
    .line 63
    const/4 p0, 0x0

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    const/4 v1, 0x0

    .line 66
    aget-object v1, p0, v1

    .line 67
    .line 68
    array-length v2, p0

    .line 69
    sub-int/2addr v2, v0

    .line 70
    if-gt v0, v2, :cond_3

    .line 71
    .line 72
    move v3, v0

    .line 73
    :goto_0
    aget-object v4, p0, v3

    .line 74
    .line 75
    invoke-interface {v1, v4}, Ljava/lang/Comparable;->compareTo(Ljava/lang/Object;)I

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    if-gez v5, :cond_2

    .line 80
    .line 81
    move-object v1, v4

    .line 82
    :cond_2
    if-eq v3, v2, :cond_3

    .line 83
    .line 84
    add-int/2addr v3, v0

    .line 85
    goto :goto_0

    .line 86
    :cond_3
    move-object p0, v1

    .line 87
    :goto_1
    check-cast p0, Ljava/lang/Long;

    .line 88
    .line 89
    if-eqz p0, :cond_4

    .line 90
    .line 91
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 92
    .line 93
    .line 94
    move-result-wide v0

    .line 95
    goto :goto_2

    .line 96
    :cond_4
    const-wide/16 v0, 0x1f4

    .line 97
    .line 98
    :goto_2
    invoke-virtual {p1}, Lcom/apple/android/music/room/BaseMediaApiRoomFragment;->getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getItemAnimator()Landroidx/recyclerview/widget/RecyclerView$k;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    if-eqz p0, :cond_5

    .line 107
    .line 108
    new-instance v2, Lcom/apple/android/music/listennow/O;

    .line 109
    .line 110
    invoke-direct {v2, p1, v0, v1}, Lcom/apple/android/music/listennow/O;-><init>(Lcom/apple/android/music/listennow/ListenNowRoomFragment;J)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/RecyclerView$k;->h(Landroidx/recyclerview/widget/RecyclerView$k$a;)Z

    .line 114
    .line 115
    .line 116
    :cond_5
    return-void
.end method
