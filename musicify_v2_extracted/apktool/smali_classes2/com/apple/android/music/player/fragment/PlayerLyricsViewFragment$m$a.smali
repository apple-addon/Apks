.class public final Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$m$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$m;->a()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$m;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$m$a;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$m;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$m$a;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$m;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$m;->c:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 6
    .line 7
    new-instance v1, Ljava/util/LinkedList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    .line 10
    .line 11
    .line 12
    iget-wide v2, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$m;->a:J

    .line 13
    .line 14
    long-to-int v2, v2

    .line 15
    new-instance v3, Landroid/util/Pair;

    .line 16
    .line 17
    sget-object v4, Lcom/apple/android/music/player/i1$a;->PLAYBACK_POSITION:Lcom/apple/android/music/player/i1$a;

    .line 18
    .line 19
    iget-wide v5, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$m;->b:J

    .line 20
    .line 21
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-direct {v3, v4, p0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    filled-new-array {v3}, [Landroid/util/Pair;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {v0, v1, v2, p0}, Lcom/apple/android/music/player/i1;->P(Ljava/util/List;I[Landroid/util/Pair;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
