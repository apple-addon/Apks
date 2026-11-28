.class public final Lcom/apple/android/music/player/fragment/j0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerMainFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/j0;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onWindowFocusChanged(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/j0;->a:Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->d:Lq8/Z4;

    .line 4
    .line 5
    iget-object p0, p0, Lq8/Z4;->X:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    .line 6
    .line 7
    xor-int/lit8 p1, p1, 0x1

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->c(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
