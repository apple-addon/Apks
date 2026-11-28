.class public final synthetic LBa/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LBa/P;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LBa/P;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, LBa/P;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LBa/P;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Le7/a;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    sget-object p0, Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;->Production:Lcom/apple/mediaservices/amskit/idms/IdMSBagService$Environment;

    .line 14
    .line 15
    return-object p0

    .line 16
    :pswitch_0
    sget p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Y:I

    .line 17
    .line 18
    check-cast v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;

    .line 19
    .line 20
    invoke-static {v0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object v4, v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->d:LO4/L;

    .line 25
    .line 26
    const/4 v5, 0x0

    .line 27
    const v2, 0x7f0a09b9

    .line 28
    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    const/16 v6, 0xa

    .line 32
    .line 33
    invoke-static/range {v1 .. v6}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_1
    sget p0, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;->f:I

    .line 40
    .line 41
    sget-object p0, Lcom/apple/android/music/settings2/model/a;->DOWNLOAD:Lcom/apple/android/music/settings2/model/a;

    .line 42
    .line 43
    check-cast v0, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;

    .line 44
    .line 45
    invoke-virtual {v0, p0}, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;->s1(Lcom/apple/android/music/settings2/model/a;)V

    .line 46
    .line 47
    .line 48
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    return-object p0

    .line 51
    :pswitch_2
    check-cast v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 52
    .line 53
    invoke-static {v0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->t(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;)Lcom/apple/android/music/common/t0;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0

    .line 58
    :pswitch_3
    new-instance p0, Lcom/apple/android/music/common/views/b0;

    .line 59
    .line 60
    const v1, 0x7f0a083b

    .line 61
    .line 62
    .line 63
    invoke-direct {p0, v1}, Lcom/apple/android/music/common/views/b0;-><init>(I)V

    .line 64
    .line 65
    .line 66
    check-cast v0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 67
    .line 68
    invoke-virtual {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 69
    .line 70
    .line 71
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    return-object p0

    .line 74
    :pswitch_4
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 75
    .line 76
    check-cast v0, Loi/l;

    .line 77
    .line 78
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0

    .line 84
    :pswitch_5
    const/4 p0, 0x0

    .line 85
    check-cast v0, Lm0/q;

    .line 86
    .line 87
    invoke-virtual {v0, p0}, Lm0/q;->j(Z)Lm0/e;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0

    .line 92
    :pswitch_6
    check-cast v0, LY9/f;

    .line 93
    .line 94
    iget-object p0, v0, LY9/f;->e:Lcom/apple/android/music/playback/queue/LocalPlaybackQueueManager;

    .line 95
    .line 96
    invoke-interface {p0}, Lcom/apple/android/music/playback/queue/PlaybackQueueManager;->restoreState()V

    .line 97
    .line 98
    .line 99
    iget-object p0, v0, LY9/f;->c:Ljava/util/AbstractSet;

    .line 100
    .line 101
    invoke-interface {p0}, Ljava/util/Set;->size()I

    .line 102
    .line 103
    .line 104
    iget-object p0, v0, LY9/f;->c:Ljava/util/AbstractSet;

    .line 105
    .line 106
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    if-eqz v1, :cond_0

    .line 115
    .line 116
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    check-cast v1, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;

    .line 121
    .line 122
    invoke-interface {v1, v0}, Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;->onPlayerStateRestored(Lcom/apple/android/music/playback/controller/MediaPlayerController;)V

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 127
    .line 128
    return-object p0

    .line 129
    :pswitch_7
    const p0, 0x7f0a006f

    .line 130
    .line 131
    .line 132
    const/4 v1, 0x0

    .line 133
    check-cast v0, Landroid/content/Context;

    .line 134
    .line 135
    const/4 v2, 0x6

    .line 136
    invoke-static {v0, p0, v1, v2}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 137
    .line 138
    .line 139
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 140
    .line 141
    return-object p0

    .line 142
    nop

    .line 143
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
