.class public final Lcom/apple/android/music/player/fragment/I$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/I;->a()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/I;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/I;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/I$a;->a:Lcom/apple/android/music/player/fragment/I;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/I$a;->a:Lcom/apple/android/music/player/fragment/I;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/I;->d:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 6
    .line 7
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/player/fragment/I;->a:Ljava/util/ArrayList;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/player/fragment/I;->b:Ljava/lang/Long;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Long;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    new-instance v3, Landroid/util/Pair;

    .line 18
    .line 19
    sget-object v4, Lcom/apple/android/music/player/i1$a;->PLAYBACK_POSITION:Lcom/apple/android/music/player/i1$a;

    .line 20
    .line 21
    iget-object v5, p0, Lcom/apple/android/music/player/fragment/I;->c:Ljava/lang/Long;

    .line 22
    .line 23
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 24
    .line 25
    .line 26
    move-result-wide v5

    .line 27
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/I;->d:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;

    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$f;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->Z0:Lcom/apple/android/music/ttml/f;

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/f;->a()Lcom/apple/android/music/ttml/SongInfoTimeProcessor;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/ttml/javanative/SongInfoTimeProcessorJavaCpp$SongInfoTimeProcessorNative;->getSuggestedLineOffset()I

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    int-to-long v7, p0

    .line 42
    sub-long/2addr v5, v7

    .line 43
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-direct {v3, v4, p0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    filled-new-array {v3}, [Landroid/util/Pair;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {v0, v1, v2, p0}, Lcom/apple/android/music/player/i1;->P(Ljava/util/List;I[Landroid/util/Pair;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method
