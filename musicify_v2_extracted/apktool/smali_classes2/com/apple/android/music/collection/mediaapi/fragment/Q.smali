.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Q;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Q;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    iget v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Q;->a:I

    .line 4
    .line 5
    packed-switch v2, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Q;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getCallbacks$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Lo7/J;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-interface {p0}, Lo7/J;->setOnCustomImageClick()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Q;->b:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v0, v0, Lq8/la;->c0:Lq8/R0;

    .line 29
    .line 30
    iget-object v0, v0, Lq8/R0;->Y:Landroid/widget/FrameLayout;

    .line 31
    .line 32
    const v2, 0x7f0a0858

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    invoke-virtual {p1, v1}, Landroid/view/View;->setClickable(Z)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->T1(Lcom/apple/android/music/player/viewmodel/EmojiBar;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void

    .line 50
    :cond_1
    const-string p0, "songViewBinding"

    .line 51
    .line 52
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const/4 p0, 0x0

    .line 56
    throw p0

    .line 57
    :pswitch_1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Q;->b:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 60
    .line 61
    sget-object p1, Lia/a;->f:LJ4/x;

    .line 62
    .line 63
    if-eqz p1, :cond_2

    .line 64
    .line 65
    new-instance v1, Landroid/os/Bundle;

    .line 66
    .line 67
    invoke-direct {v1, v0}, Landroid/os/Bundle;-><init>(I)V

    .line 68
    .line 69
    .line 70
    const-string v0, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"

    .line 71
    .line 72
    invoke-virtual {v1, v0, p0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 73
    .line 74
    .line 75
    const-string p0, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"

    .line 76
    .line 77
    const/4 v0, 0x6

    .line 78
    invoke-virtual {v1, p0, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 79
    .line 80
    .line 81
    new-instance p0, LJ4/r4;

    .line 82
    .line 83
    const-string v0, "com.apple.android.music.playback.action.PLAY_PROVIDER"

    .line 84
    .line 85
    invoke-direct {p0, v0, v1}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, p0, v1}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 89
    .line 90
    .line 91
    :cond_2
    return-void

    .line 92
    :pswitch_2
    sget p1, Lcom/apple/android/music/common/activity/BaseActivity;->R0:I

    .line 93
    .line 94
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Q;->b:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 97
    .line 98
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/activity/BaseActivity;->G0(Z)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :pswitch_3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Q;->b:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast p0, Lcom/apple/android/music/commerce/fragments/PriceChangeFragment;

    .line 105
    .line 106
    invoke-static {p0, v0}, Lcom/apple/android/music/commerce/fragments/p;->d1(Lcom/apple/android/music/commerce/fragments/p;I)V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :pswitch_4
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Q;->b:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;

    .line 113
    .line 114
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->b(Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;Landroid/view/View;)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    nop

    .line 119
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
