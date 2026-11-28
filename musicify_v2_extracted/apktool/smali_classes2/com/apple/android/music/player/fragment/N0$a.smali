.class public final Lcom/apple/android/music/player/fragment/N0$a;
.super Lcom/apple/android/music/player/fragment/PlayerSongViewFragment$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/N0;->a()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final a:Landroid/view/TextureView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p1, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->o0:Lq8/Z4;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-static {p1}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->P1(Lq8/Z4;)Lq8/Xf;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-object p1, p1, Lq8/Xf;->b0:Landroid/view/TextureView;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/N0$a;->a:Landroid/view/TextureView;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final onAnimationStart(Landroid/view/animation/Animation;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/N0$a;->a:Landroid/view/TextureView;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/apple/android/music/player/g1;->b(Landroid/view/TextureView;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    invoke-virtual {p1, p0}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
