.class public final synthetic Lcom/apple/android/music/common/activity/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/common/activity/e;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/activity/e;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/activity/e;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/activity/e;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/activity/e;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/common/activity/e;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 11
    .line 12
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 13
    .line 14
    invoke-static {v1, v0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->g(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    check-cast v1, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 19
    .line 20
    check-cast v0, Lcom/apple/android/music/e0;

    .line 21
    .line 22
    invoke-static {v1, v0, p1}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->q(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/e0;Landroid/view/View;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_1
    check-cast v1, LDh/e;

    .line 27
    .line 28
    check-cast v0, Ljava/util/ArrayList;

    .line 29
    .line 30
    sget p0, Lcom/apple/android/music/common/activity/BaseActivity;->R0:I

    .line 31
    .line 32
    :try_start_0
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 33
    .line 34
    invoke-interface {v1, p0}, LDh/e;->accept(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    const-string p0, "CastRemoteQueueOverwrite"

    .line 38
    .line 39
    sget-object p1, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 40
    .line 41
    new-instance p1, LL9/a;

    .line 42
    .line 43
    const/4 v1, 0x1

    .line 44
    const/4 v2, 0x0

    .line 45
    invoke-direct {p1, p0, v0, v1, v2}, LL9/a;-><init>(Ljava/lang/String;Ljava/util/ArrayList;ILjava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-static {}, LN8/j;->c()LN8/j;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    invoke-virtual {p0, p1}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception p0

    .line 57
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 58
    .line 59
    .line 60
    :goto_0
    return-void

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
