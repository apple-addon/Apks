.class public final Lcom/apple/android/music/player/fragment/K$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/K;->a(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/K;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/K;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/K$a;->a:Lcom/apple/android/music/player/fragment/K;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/K$a;->a:Lcom/apple/android/music/player/fragment/K;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/K;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 4
    .line 5
    invoke-interface {v0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/K;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 12
    .line 13
    invoke-virtual {v0}, LJ4/B;->getPlaybackState()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->X1(I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method
