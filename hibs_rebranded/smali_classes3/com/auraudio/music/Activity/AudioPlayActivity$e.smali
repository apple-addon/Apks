.class public Lcom/auraudio/music/Activity/AudioPlayActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/AudioPlayActivity;->k4(Landroid/widget/ImageView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public a:F

.field public final synthetic b:I

.field public final synthetic c:Lcom/auraudio/music/Activity/AudioPlayActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AudioPlayActivity;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$e;->c:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$e;->b:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 3

    .line 1
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x1

    .line 6
    if-eqz p1, :cond_2

    .line 7
    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iget p2, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$e;->a:F

    .line 16
    .line 17
    sub-float/2addr p2, p1

    .line 18
    const/high16 p1, 0x41f00000    # 30.0f

    .line 19
    .line 20
    div-float/2addr p2, p1

    .line 21
    iget p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$e;->b:I

    .line 22
    .line 23
    int-to-float p1, p1

    .line 24
    cmpl-float p1, p2, p1

    .line 25
    .line 26
    if-lez p1, :cond_3

    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsEnableMatchLyricAndCoverOnline()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_3

    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-eqz p1, :cond_3

    .line 43
    .line 44
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->checkIsCloudPlay(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)Z

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    if-nez p2, :cond_3

    .line 49
    .line 50
    iget-object p2, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$e;->c:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 51
    .line 52
    iget-object p2, p2, Lcom/auraudio/music/Activity/AudioPlayActivity;->D:Landroidx/viewpager/widget/ViewPager;

    .line 53
    .line 54
    if-eqz p2, :cond_1

    .line 55
    .line 56
    invoke-virtual {p2}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    const/4 p2, 0x0

    .line 62
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$e;->c:Lcom/auraudio/music/Activity/AudioPlayActivity;

    .line 63
    .line 64
    new-instance v2, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 65
    .line 66
    invoke-direct {v2, p1}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 67
    .line 68
    .line 69
    invoke-static {v2}, LO5/f;->c(Lcom/auraudio/music/smartplayer/model/ItemModel;)Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-static {v1, p1, p2}, Lcom/auraudio/music/Activity/ChooseCoverAndLrcActivity;->W3(Landroid/content/Context;Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;I)V

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    iput p1, p0, Lcom/auraudio/music/Activity/AudioPlayActivity$e;->a:F

    .line 82
    .line 83
    :cond_3
    :goto_1
    return v0
.end method
