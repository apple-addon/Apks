.class public final synthetic Lcom/apple/android/music/common/G0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/common/G0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/G0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/G0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/common/G0;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Ljava/util/List;

    .line 9
    .line 10
    sget p0, Lcom/apple/android/music/room/PaginatedPathRoomFragment;->j:I

    .line 11
    .line 12
    new-instance p0, Lp7/a;

    .line 13
    .line 14
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    check-cast p1, Ljava/util/Collection;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    new-array v1, v1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 21
    .line 22
    invoke-interface {p1, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-direct {p0, p1, v1, v1}, Lp7/a;-><init>([Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 30
    .line 31
    .line 32
    check-cast v0, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->updateViewController(LZ6/f;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 39
    .line 40
    sget p0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->L:I

    .line 41
    .line 42
    const-string p0, "result"

    .line 43
    .line 44
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    check-cast v0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;

    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    if-nez p0, :cond_0

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 59
    .line 60
    sget-object v1, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 61
    .line 62
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 63
    .line 64
    if-ne p1, v1, :cond_1

    .line 65
    .line 66
    if-eqz p0, :cond_1

    .line 67
    .line 68
    iput-object p0, v0, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 69
    .line 70
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->q(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 71
    .line 72
    .line 73
    :cond_1
    :goto_0
    return-void

    .line 74
    nop

    .line 75
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
