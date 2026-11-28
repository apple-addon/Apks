.class public final Lcom/apple/android/music/player/mediarouter/cast/CastSender$DefaultImpls;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastSender;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "DefaultImpls"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static getMediaBrowser(Lcom/apple/android/music/player/mediarouter/cast/CastSender;)LJ4/x;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->access$getMediaBrowser$jd(Lcom/apple/android/music/player/mediarouter/cast/CastSender;)LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static showCannotConnectCastContent(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->access$showCannotConnectCastContent$jd(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static showCannotConnectCastLiveRadio(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->access$showCannotConnectCastLiveRadio$jd(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static showCannotConnectCastVideo(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->access$showCannotConnectCastVideo$jd(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static showCastErrorMessage(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->access$showCastErrorMessage$jd(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static showCastNotSupported(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/mediarouter/cast/CastSender;",
            "Lcom/apple/android/music/common/activity/BaseActivity;",
            "Lw2/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->access$showCastNotSupported$jd(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static showCastRadioNotSupported(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/mediarouter/cast/CastSender;",
            "Lcom/apple/android/music/common/activity/BaseActivity;",
            "Lw2/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->access$showCastRadioNotSupported$jd(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static showCastVideoNotSupported(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/player/mediarouter/cast/CastSender;",
            "Lcom/apple/android/music/common/activity/BaseActivity;",
            "Lw2/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->access$showCastVideoNotSupported$jd(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static tryConnectToCast(Lcom/apple/android/music/player/mediarouter/cast/CastSender;)Z
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->access$tryConnectToCast$jd(Lcom/apple/android/music/player/mediarouter/cast/CastSender;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method
