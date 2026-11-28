.class public final Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/recyclerview/widget/RecyclerView$k$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->X1(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:J

.field public final synthetic b:J

.field public final synthetic c:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;JJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$o;->c:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$o;->a:J

    .line 7
    .line 8
    iput-wide p4, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$o;->b:J

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$o;->c:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/m;->V:Landroid/os/Handler;

    .line 4
    .line 5
    new-instance v1, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$o$a;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$o$a;-><init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$o;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method
