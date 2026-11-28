.class public final Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$l$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$l;->a()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$l;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$l$a;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$l$a;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$l;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$l;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->I0:Ljava/util/Collection;

    .line 6
    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_2

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$l;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 16
    .line 17
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->J0:Landroid/util/SparseArray;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    new-instance v0, Landroid/util/Pair;

    .line 28
    .line 29
    sget-object v1, Lcom/apple/android/music/player/i1$a;->WORD_HIGHLIGHT_IDS:Lcom/apple/android/music/player/i1$a;

    .line 30
    .line 31
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->J0:Landroid/util/SparseArray;

    .line 32
    .line 33
    invoke-direct {v0, v1, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->K0:Landroid/util/SparseArray;

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    new-instance v0, Landroid/util/Pair;

    .line 47
    .line 48
    sget-object v1, Lcom/apple/android/music/player/i1$a;->BG_WORD_HIGHLIGHT_IDS:Lcom/apple/android/music/player/i1$a;

    .line 49
    .line 50
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->K0:Landroid/util/SparseArray;

    .line 51
    .line 52
    invoke-direct {v0, v1, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    new-instance v0, Ljava/util/LinkedList;

    .line 56
    .line 57
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 58
    .line 59
    .line 60
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->I0:Ljava/util/Collection;

    .line 61
    .line 62
    new-instance v0, Landroid/util/SparseArray;

    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    invoke-direct {v0, v1}, Landroid/util/SparseArray;-><init>(I)V

    .line 66
    .line 67
    .line 68
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->J0:Landroid/util/SparseArray;

    .line 69
    .line 70
    new-instance v0, Landroid/util/SparseArray;

    .line 71
    .line 72
    invoke-direct {v0, v1}, Landroid/util/SparseArray;-><init>(I)V

    .line 73
    .line 74
    .line 75
    iput-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->K0:Landroid/util/SparseArray;

    .line 76
    .line 77
    :cond_2
    return-void
.end method
