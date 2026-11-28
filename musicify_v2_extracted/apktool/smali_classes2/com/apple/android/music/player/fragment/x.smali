.class public final synthetic Lcom/apple/android/music/player/fragment/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$k$a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

.field public final synthetic b:Lcom/apple/android/music/player/fragment/C;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;Lcom/apple/android/music/player/fragment/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/x;->a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/x;->b:Lcom/apple/android/music/player/fragment/C;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/x;->a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 4
    .line 5
    new-instance v2, LJ3/K0;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/x;->b:Lcom/apple/android/music/player/fragment/C;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    invoke-direct {v2, p0, v3, v0}, LJ3/K0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method
