.class public final synthetic Lcom/apple/android/music/player/fragment/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$k$a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/w;->a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/w;->a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 4
    .line 5
    new-instance v1, LJ4/m0;

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    invoke-direct {v1, p0, v2}, LJ4/m0;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method
