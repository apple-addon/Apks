.class public final Lcom/apple/android/music/player/fragment/L;
.super Landroidx/recyclerview/widget/RecyclerView$s;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/L;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$s;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/L;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    if-eqz p2, :cond_1

    .line 6
    .line 7
    if-eq p2, v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p1, v1}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Lcom/apple/android/music/player/i1;->Q(Z)V

    .line 16
    .line 17
    .line 18
    iput-boolean v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->T0:Z

    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 22
    .line 23
    if-eqz p1, :cond_2

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 32
    .line 33
    iget-object p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->f1:Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 34
    .line 35
    invoke-virtual {p2}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/e;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 40
    .line 41
    invoke-static {p1, p2, v2}, Lcom/apple/android/music/player/f1;->l(Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    move p1, v1

    .line 47
    :goto_0
    if-nez p1, :cond_3

    .line 48
    .line 49
    iget p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->G0:I

    .line 50
    .line 51
    invoke-static {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->e2(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;I)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-nez p1, :cond_3

    .line 56
    .line 57
    iget p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->H0:I

    .line 58
    .line 59
    invoke-static {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->e2(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;I)Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-nez p1, :cond_3

    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->i2()Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-nez p1, :cond_3

    .line 70
    .line 71
    move v0, v1

    .line 72
    :cond_3
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->A2(Z)V

    .line 73
    .line 74
    .line 75
    return-void
.end method
