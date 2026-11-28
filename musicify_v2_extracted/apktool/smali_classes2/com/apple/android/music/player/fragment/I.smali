.class public final Lcom/apple/android/music/player/fragment/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$k$a;


# instance fields
.field public final synthetic a:Ljava/util/ArrayList;

.field public final synthetic b:Ljava/lang/Long;

.field public final synthetic c:Ljava/lang/Long;

.field public final synthetic d:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;Ljava/util/ArrayList;Ljava/lang/Long;Ljava/lang/Long;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/I;->d:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/I;->a:Ljava/util/ArrayList;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/player/fragment/I;->b:Ljava/lang/Long;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player/fragment/I;->c:Ljava/lang/Long;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/I;->d:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/m;->b:Lcom/apple/android/music/player/Y0;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget v1, v1, Lcom/apple/android/music/player/Y0;->d:I

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 15
    .line 16
    new-instance v1, Lcom/apple/android/music/player/fragment/I$a;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lcom/apple/android/music/player/fragment/I$a;-><init>(Lcom/apple/android/music/player/fragment/I;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
