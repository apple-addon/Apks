.class Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$14;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Lkotlin/Pair<",
        "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;",
        "Ljava/lang/Exception;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$14;->this$0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lkotlin/Pair;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$14;->onChanged(Lkotlin/Pair;)V

    return-void
.end method

.method public onChanged(Lkotlin/Pair;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/Pair<",
            "Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;",
            "Ljava/lang/Exception;",
            ">;)V"
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$14;->this$0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    invoke-virtual {p1}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    invoke-virtual {p1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Exception;

    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->w2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;)V

    return-void
.end method
