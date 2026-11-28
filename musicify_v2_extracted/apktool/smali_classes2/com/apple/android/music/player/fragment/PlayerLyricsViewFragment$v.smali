.class public final Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$v;
.super Landroidx/recyclerview/widget/RecyclerView$m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "v"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;


# virtual methods
.method public final f(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/recyclerview/widget/RecyclerView$m;->f(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 2
    .line 3
    .line 4
    iget-object p4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$v;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 5
    .line 6
    if-eqz p4, :cond_2

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-static {p2}, Landroidx/recyclerview/widget/RecyclerView;->M(Landroid/view/View;)I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    if-nez p2, :cond_0

    .line 16
    .line 17
    iget-object p4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$v;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 18
    .line 19
    iget p4, p4, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;->a:I

    .line 20
    .line 21
    iput p4, p1, Landroid/graphics/Rect;->top:I

    .line 22
    .line 23
    :cond_0
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 24
    .line 25
    .line 26
    move-result-object p3

    .line 27
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    add-int/lit8 p3, p3, -0x1

    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$v;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;

    .line 34
    .line 35
    if-ne p2, p3, :cond_1

    .line 36
    .line 37
    iget p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;->c:I

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$x;->b:I

    .line 41
    .line 42
    :goto_0
    iput p0, p1, Landroid/graphics/Rect;->bottom:I

    .line 43
    .line 44
    :cond_2
    return-void
.end method
