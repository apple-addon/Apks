.class public Lcom/auraudio/music/Activity/AudioPlayTVActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/AudioPlayTVActivity;->I3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/AudioPlayTVActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$e;->a:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 0

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$e;->a:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 5
    .line 6
    invoke-static {p1, p3}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->y3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;Z)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$e;->a:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->B3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)Lt5/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p1}, Lt5/l;->closeTimingUpdate()V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$e;->a:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->y3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;Z)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getProgress()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$e;->a:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->C3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)Landroid/widget/SeekBar;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$e;->a:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->B3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;)Lt5/l;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {v0, p1}, Lt5/l;->onChangeSeekBarProgress(I)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/Activity/AudioPlayTVActivity$e;->a:Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/AudioPlayTVActivity;->y3(Lcom/auraudio/music/Activity/AudioPlayTVActivity;Z)Z

    .line 27
    .line 28
    .line 29
    return-void
.end method
