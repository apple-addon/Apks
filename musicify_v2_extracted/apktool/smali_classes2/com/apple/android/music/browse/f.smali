.class public final synthetic Lcom/apple/android/music/browse/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/browse/TopChartRoomFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/browse/TopChartRoomFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/browse/f;->a:Lcom/apple/android/music/browse/TopChartRoomFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    check-cast p1, Lcom/apple/android/music/player/a;

    .line 3
    .line 4
    sget v1, Lcom/apple/android/music/browse/TopChartRoomFragment;->x:I

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/browse/f;->a:Lcom/apple/android/music/browse/TopChartRoomFragment;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomFragment;->c:LZ6/e;

    .line 9
    .line 10
    if-eqz p0, :cond_2

    .line 11
    .line 12
    iget-object v1, p0, LZ6/e;->o:Lcom/apple/android/music/player/a;

    .line 13
    .line 14
    iput-object p1, p0, LZ6/e;->o:Lcom/apple/android/music/player/a;

    .line 15
    .line 16
    iget-object v2, p0, LT4/Y;->d:Landroidx/paging/a;

    .line 17
    .line 18
    invoke-virtual {v2}, Landroidx/paging/a;->a()Landroidx/paging/T;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-nez v2, :cond_0

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    iget-object v2, v2, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 26
    .line 27
    invoke-virtual {v2}, Landroidx/paging/V;->getSize()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    const/4 v4, 0x0

    .line 32
    :goto_0
    if-ge v4, v3, :cond_2

    .line 33
    .line 34
    invoke-virtual {v2, v4}, Landroidx/paging/V;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    check-cast v5, Lcom/apple/android/music/model/CollectionItemView;

    .line 39
    .line 40
    if-eqz v5, :cond_1

    .line 41
    .line 42
    invoke-virtual {v1, v5}, Lcom/apple/android/music/player/a;->d(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    invoke-virtual {p1, v5}, Lcom/apple/android/music/player/a;->d(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    if-eq v6, v5, :cond_1

    .line 51
    .line 52
    sget-object v5, LZ6/e;->p:Ljava/lang/Object;

    .line 53
    .line 54
    iget-object v6, p0, Landroidx/recyclerview/widget/RecyclerView$f;->a:Landroidx/recyclerview/widget/RecyclerView$g;

    .line 55
    .line 56
    invoke-virtual {v6, v4, v0, v5}, Landroidx/recyclerview/widget/RecyclerView$g;->d(IILjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_1
    add-int/2addr v4, v0

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    :goto_1
    return-void
.end method
