.class public final synthetic LSa/s;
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
    iput p2, p0, LSa/s;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSa/s;->b:Ljava/lang/Object;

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
    .locals 5

    .line 1
    iget-object v0, p0, LSa/s;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LSa/s;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lz0/q0;

    .line 9
    .line 10
    invoke-interface {v0}, Lz0/W;->a()F

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :pswitch_0
    sget p0, Lcom/apple/android/music/profiles2/ArtistInfoFragment;->b:I

    .line 20
    .line 21
    check-cast v0, Lcom/apple/android/music/profiles2/ArtistInfoFragment;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_0

    .line 28
    .line 29
    const-string v0, "artist_info_data"

    .line 30
    .line 31
    const-class v1, Lla/U0;

    .line 32
    .line 33
    invoke-static {p0, v0, v1}, Lr2/b;->a(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Lla/U0;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 p0, 0x0

    .line 41
    :goto_0
    return-object p0

    .line 42
    :pswitch_1
    sget p0, Lcom/apple/android/music/profiles2/ArtistFragment;->f:I

    .line 43
    .line 44
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/controller/b;

    .line 45
    .line 46
    check-cast v0, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 47
    .line 48
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const-string v1, "requireContext(...)"

    .line 53
    .line 54
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 58
    .line 59
    const/4 v2, 0x0

    .line 60
    invoke-direct {p0, v0, v2, v2, v1}, Lcom/apple/android/music/collection/mediaapi/controller/b;-><init>(Landroid/content/Context;ZZLjava/lang/Boolean;)V

    .line 61
    .line 62
    .line 63
    return-object p0

    .line 64
    :pswitch_2
    check-cast v0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 65
    .line 66
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->h(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Lcom/apple/mediaservices/amskit/network/HTTPMetrics;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    return-object p0

    .line 71
    :pswitch_3
    check-cast v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 72
    .line 73
    invoke-static {v0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->c(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amskit/mediaapi/MediaTokenProvider;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    return-object p0

    .line 78
    :pswitch_4
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 79
    .line 80
    check-cast v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 81
    .line 82
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    const-string v1, "getChildFragmentManager(...)"

    .line 87
    .line 88
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Landroidx/fragment/app/G;->Q()Z

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    if-nez p0, :cond_1

    .line 96
    .line 97
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    if-eqz p0, :cond_1

    .line 102
    .line 103
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 104
    .line 105
    new-instance v1, Lkotlin/Pair;

    .line 106
    .line 107
    const-string v2, "needs_privacy_acceptance"

    .line 108
    .line 109
    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    new-instance v2, Lkotlin/Pair;

    .line 113
    .line 114
    const-string v3, "show_whats_new"

    .line 115
    .line 116
    invoke-direct {v2, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    new-instance v3, Lkotlin/Pair;

    .line 120
    .line 121
    const-string v4, "debug_ui_mode"

    .line 122
    .line 123
    invoke-direct {v3, v4, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    filled-new-array {v1, v2, v3}, [Lkotlin/Pair;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-static {v0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    const/4 v1, 0x4

    .line 135
    const v2, 0x7f0a0b72

    .line 136
    .line 137
    .line 138
    invoke-static {p0, v2, v0, v1}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 139
    .line 140
    .line 141
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 142
    .line 143
    return-object p0

    .line 144
    :pswitch_5
    check-cast v0, Landroidx/room/j;

    .line 145
    .line 146
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 147
    .line 148
    .line 149
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 150
    .line 151
    return-object p0

    .line 152
    :pswitch_6
    new-instance p0, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    const-string v1, "Generation loading message completed: "

    .line 155
    .line 156
    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    check-cast v0, Ljava/lang/String;

    .line 160
    .line 161
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    const-string v0, "PlaylistMetalShader"

    .line 169
    .line 170
    invoke-static {v0, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 174
    .line 175
    return-object p0

    .line 176
    :pswitch_7
    check-cast v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 177
    .line 178
    invoke-static {v0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->g(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    return-object p0

    .line 183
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
