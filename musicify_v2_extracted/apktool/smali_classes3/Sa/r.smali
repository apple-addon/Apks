.class public final synthetic LSa/r;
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
    iput p2, p0, LSa/r;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSa/r;->b:Ljava/lang/Object;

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
    .locals 9

    .line 1
    iget-object v0, p0, LSa/r;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LSa/r;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;->I1(Lcom/apple/android/music/replayinapp/ReplayRoomFragment;)Lkotlin/Unit;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :pswitch_0
    check-cast v0, LU/L;

    .line 16
    .line 17
    invoke-virtual {v0}, LU/L;->j()LU/w;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-interface {p0}, LU/w;->c()J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    const-wide v2, 0xffffffffL

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    and-long/2addr v0, v2

    .line 31
    long-to-int p0, v0

    .line 32
    int-to-float p0, p0

    .line 33
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :pswitch_1
    check-cast v0, Lmc/a;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    instance-of p0, v0, Lmc/o;

    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    if-eqz p0, :cond_1

    .line 47
    .line 48
    sget-object p0, Lmc/O;->a:Lmc/O;

    .line 49
    .line 50
    check-cast v0, Lmc/o;

    .line 51
    .line 52
    iget-object v2, v0, Lmc/o;->h:Ljava/lang/Integer;

    .line 53
    .line 54
    if-eqz v2, :cond_0

    .line 55
    .line 56
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    move v2, v1

    .line 62
    :goto_0
    iget-object v0, v0, Lmc/o;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 63
    .line 64
    const/4 v3, 0x4

    .line 65
    invoke-static {p0, v0, v2, v1, v3}, Lmc/O;->k(Lmc/O;Lcom/apple/android/music/mediaapi/models/MediaEntity;IZI)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_1
    sget-object p0, Lmc/O;->a:Lmc/O;

    .line 70
    .line 71
    invoke-interface {v0}, Lmc/a;->a()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const/4 v2, 0x6

    .line 76
    invoke-static {p0, v0, v1, v1, v2}, Lmc/O;->k(Lmc/O;Lcom/apple/android/music/mediaapi/models/MediaEntity;IZI)V

    .line 77
    .line 78
    .line 79
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    .line 81
    return-object p0

    .line 82
    :pswitch_2
    check-cast v0, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 83
    .line 84
    invoke-static {v0}, Lcom/apple/android/music/profiles2/ArtistFragment;->t1(Lcom/apple/android/music/profiles2/ArtistFragment;)Lcom/apple/android/music/common/t0;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    return-object p0

    .line 89
    :pswitch_3
    check-cast v0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 90
    .line 91
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->m(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Z

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    return-object p0

    .line 100
    :pswitch_4
    check-cast v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 101
    .line 102
    invoke-static {v0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->a(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amsfacade/internal/ICloudCoordinator;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    return-object p0

    .line 107
    :pswitch_5
    check-cast v0, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;

    .line 108
    .line 109
    iget-object p0, v0, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;->f:LSb/s1;

    .line 110
    .line 111
    if-eqz p0, :cond_2

    .line 112
    .line 113
    const/4 v0, 0x3

    .line 114
    const/4 v1, 0x0

    .line 115
    invoke-static {p0, v1, v0}, LSb/m1;->a(LSb/m1;Ljava/lang/String;I)V

    .line 116
    .line 117
    .line 118
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 119
    .line 120
    return-object p0

    .line 121
    :pswitch_6
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 122
    .line 123
    move-object v1, v0

    .line 124
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 125
    .line 126
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->redo()V

    .line 131
    .line 132
    .line 133
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->REDO:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 134
    .line 135
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->getMetricPageId()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 140
    .line 141
    const/4 v6, 0x0

    .line 142
    const/4 v7, 0x0

    .line 143
    const/4 v4, 0x0

    .line 144
    const/16 v8, 0x1ec

    .line 145
    .line 146
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->C1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;I)V

    .line 147
    .line 148
    .line 149
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 150
    .line 151
    return-object p0

    .line 152
    :pswitch_7
    check-cast v0, Lb0/m1;

    .line 153
    .line 154
    invoke-interface {v0}, Lb0/m1;->onCancel()V

    .line 155
    .line 156
    .line 157
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 158
    .line 159
    return-object p0

    .line 160
    :pswitch_8
    check-cast v0, Landroidx/room/j;

    .line 161
    .line 162
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    .line 164
    .line 165
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 166
    .line 167
    return-object p0

    .line 168
    :pswitch_9
    check-cast v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 169
    .line 170
    invoke-static {v0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->c(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    return-object p0

    .line 175
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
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
