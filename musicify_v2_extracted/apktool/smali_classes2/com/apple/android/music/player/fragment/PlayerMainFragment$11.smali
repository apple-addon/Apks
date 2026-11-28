.class Lcom/apple/android/music/player/fragment/PlayerMainFragment$11;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/player/fragment/PlayerMainFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$11;->this$0:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;)V
    .locals 2

    if-eqz p1, :cond_3

    .line 2
    sget-object v0, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$c;->ALL_BLACK_BACKGROUND_REQUESTED:Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$c;

    iget-object v1, p1, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;->a:Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$c;

    if-ne v1, v0, :cond_1

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$11;->this$0:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    iget-object p0, p0, Lq8/Z4;->X:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    .line 4
    iget-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->b:Landroid/graphics/Bitmap;

    .line 5
    sget-object v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->d0:Landroid/graphics/Bitmap;

    if-ne p1, v0, :cond_0

    return-void

    .line 6
    :cond_0
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->setArtwork(Landroid/graphics/Bitmap;)V

    return-void

    .line 7
    :cond_1
    iget-object p1, p1, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;->b:Landroid/graphics/Bitmap;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v0

    if-nez v0, :cond_2

    .line 8
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g0:Ljava/lang/String;

    .line 9
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$11;->this$0:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    iget-object p0, p0, Lq8/Z4;->X:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->setArtwork(Landroid/graphics/Bitmap;)V

    return-void

    .line 10
    :cond_2
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result p0

    if-eqz p0, :cond_3

    .line 11
    sget-object p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->g0:Ljava/lang/String;

    :cond_3
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/fragment/PlayerMainFragment$11;->onChanged(Lcom/apple/android/music/player/viewmodel/PlayerCoverArtViewModel$b;)V

    return-void
.end method
