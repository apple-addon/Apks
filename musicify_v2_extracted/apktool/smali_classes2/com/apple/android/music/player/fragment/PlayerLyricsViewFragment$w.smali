.class public final Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;
.super Landroidx/recyclerview/widget/LinearLayoutManager;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "w"
.end annotation


# instance fields
.field public h0:Z


# virtual methods
.method public final s()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$w;->h0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->s()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
.end method
