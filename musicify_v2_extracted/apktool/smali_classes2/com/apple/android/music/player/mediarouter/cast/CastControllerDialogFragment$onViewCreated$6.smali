.class public final Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$6;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u000b\u001a\u00020\u00032\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016\u00a8\u0006\u000c"
    }
    d2 = {
        "com/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$6",
        "Landroid/widget/SeekBar$OnSeekBarChangeListener;",
        "onProgressChanged",
        "",
        "seekBar",
        "Landroid/widget/SeekBar;",
        "progress",
        "",
        "fromUser",
        "",
        "onStartTrackingTouch",
        "onStopTrackingTouch",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$6;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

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
    .locals 2

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$6;->this$0:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

    .line 4
    .line 5
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->access$getCastSession$p(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)Lce/e;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    int-to-double p1, p2

    .line 12
    const/16 p3, 0x14

    .line 13
    .line 14
    int-to-double v0, p3

    .line 15
    div-double/2addr p1, v0

    .line 16
    invoke-virtual {p0, p1, p2}, Lce/e;->n(D)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catch_0
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->access$getTAG$cp()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    .line 1
    return-void
.end method
