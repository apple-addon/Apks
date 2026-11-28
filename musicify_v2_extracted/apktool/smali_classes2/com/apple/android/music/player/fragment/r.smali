.class public final synthetic Lcom/apple/android/music/player/fragment/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$k$a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

.field public final synthetic b:LC3/h0;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;LC3/h0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/r;->a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/fragment/r;->b:LC3/h0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->J0:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/r;->a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/r;->b:LC3/h0;

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method
