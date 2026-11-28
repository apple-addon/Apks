.class public final synthetic Lcom/apple/android/music/player/fragment/u0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/u0;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/player/fragment/u0;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/u0;->a:Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, v0, Lq8/la;->g0:Lcom/google/android/material/card/MaterialCardView;

    .line 8
    .line 9
    iget p0, p0, Lcom/apple/android/music/player/fragment/u0;->b:I

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Lcom/google/android/material/card/MaterialCardView;->setCardBackgroundColor(I)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const-string p0, "songViewBinding"

    .line 16
    .line 17
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    throw p0
.end method
