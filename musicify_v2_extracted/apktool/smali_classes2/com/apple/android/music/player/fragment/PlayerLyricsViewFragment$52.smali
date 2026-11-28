.class Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$52;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->B2(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Landroidx/lifecycle/C;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$52;->this$0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Landroidx/lifecycle/C;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$52;->this$0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->m1:Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;

    invoke-virtual {v0}, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;->getPronunciationAvailableLiveResult()Landroidx/lifecycle/MutableLiveData;

    move-result-object v0

    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$52;->this$0:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->n0:Lcom/apple/android/music/player/i1;

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/i1;->g:Lcom/apple/android/music/collection/mediaapi/fragment/b;

    .line 4
    invoke-virtual {v0, p1, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroidx/lifecycle/C;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment$52;->onChanged(Landroidx/lifecycle/C;)V

    return-void
.end method
