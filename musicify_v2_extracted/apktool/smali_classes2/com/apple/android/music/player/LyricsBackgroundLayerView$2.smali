.class Lcom/apple/android/music/player/LyricsBackgroundLayerView$2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/LyricsBackgroundLayerView;->setViewLifecycleOwner(Landroidx/lifecycle/C;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/player/LyricsBackgroundLayerView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/LyricsBackgroundLayerView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView$2;->this$0:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Ljava/lang/Boolean;)V
    .locals 3

    .line 2
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    const p1, 0x40066666    # 2.1f

    goto :goto_0

    :cond_0
    const/high16 p1, 0x3f800000    # 1.0f

    .line 3
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView$2;->this$0:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    iget-object v0, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->H:Landroid/animation/ValueAnimator;

    const v1, 0x47ea6000    # 120000.0f

    mul-float/2addr v1, p1

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    int-to-long v1, v1

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 4
    iget-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView$2;->this$0:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    iget-object v0, v0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->L:Landroid/animation/ValueAnimator;

    const v1, 0x47afc800    # 90000.0f

    mul-float/2addr v1, p1

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    int-to-long v1, v1

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView$2;->this$0:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    iget-object p0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->M:Landroid/animation/ValueAnimator;

    const v0, 0x4788b800    # 70000.0f

    mul-float/2addr p1, v0

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    int-to-long v0, p1

    invoke-virtual {p0, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/LyricsBackgroundLayerView$2;->onChanged(Ljava/lang/Boolean;)V

    return-void
.end method
