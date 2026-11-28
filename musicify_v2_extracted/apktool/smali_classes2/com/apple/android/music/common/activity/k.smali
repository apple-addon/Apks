.class public final synthetic Lcom/apple/android/music/common/activity/k;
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
    iput p2, p0, Lcom/apple/android/music/common/activity/k;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/activity/k;->b:Ljava/lang/Object;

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
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iget v1, p0, Lcom/apple/android/music/common/activity/k;->a:I

    .line 3
    .line 4
    packed-switch v1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/activity/k;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 10
    .line 11
    sget-object p1, Lia/a;->f:LJ4/x;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    new-instance v0, Landroid/os/Bundle;

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(I)V

    .line 19
    .line 20
    .line 21
    const-string v1, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"

    .line 22
    .line 23
    invoke-virtual {v0, v1, p0}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 24
    .line 25
    .line 26
    const-string p0, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"

    .line 27
    .line 28
    const/4 v1, 0x5

    .line 29
    invoke-virtual {v0, p0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 30
    .line 31
    .line 32
    new-instance p0, LJ4/r4;

    .line 33
    .line 34
    const-string v1, "com.apple.android.music.playback.action.PLAY_PROVIDER"

    .line 35
    .line 36
    invoke-direct {p0, v1, v0}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, p0, v0}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void

    .line 43
    :pswitch_0
    sget v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->w0:I

    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/music/common/activity/k;->b:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->K1(Landroid/content/Context;)V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :pswitch_1
    iget-object p0, p0, Lcom/apple/android/music/common/activity/k;->b:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;

    .line 63
    .line 64
    iget-object p1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 65
    .line 66
    iget-object p1, p1, Lq8/eg;->Z:Landroid/widget/ImageView;

    .line 67
    .line 68
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    iget-object v1, p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->e:Lq8/eg;

    .line 73
    .line 74
    if-nez p1, :cond_1

    .line 75
    .line 76
    iget-object p1, v1, Lq8/eg;->Z:Landroid/widget/ImageView;

    .line 77
    .line 78
    invoke-virtual {p1}, Landroid/view/View;->isActivated()Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-eqz p1, :cond_1

    .line 83
    .line 84
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->r(Z)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_1
    iget-object p1, v1, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 89
    .line 90
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-nez p1, :cond_2

    .line 95
    .line 96
    iget-object p1, v1, Lq8/eg;->a0:Lcom/apple/android/music/common/views/MaskingView;

    .line 97
    .line 98
    invoke-virtual {p1}, Landroid/view/View;->isActivated()Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-eqz p1, :cond_2

    .line 103
    .line 104
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/views/VocalAttenuationControl;->q(Z)V

    .line 105
    .line 106
    .line 107
    :cond_2
    :goto_0
    return-void

    .line 108
    :pswitch_2
    sget p1, Lcom/apple/android/music/common/activity/BaseActivity;->R0:I

    .line 109
    .line 110
    iget-object p0, p0, Lcom/apple/android/music/common/activity/k;->b:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 113
    .line 114
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/BaseActivity;->G0(Z)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    nop

    .line 119
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
