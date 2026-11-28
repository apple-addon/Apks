.class public final synthetic LSa/t;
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
    iput p2, p0, LSa/t;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSa/t;->b:Ljava/lang/Object;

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
    .locals 4

    .line 1
    iget-object v0, p0, LSa/t;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LSa/t;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;->F1(Lcom/apple/android/music/replayinapp/ReplayRoomFragment;)Lkotlin/Unit;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :pswitch_0
    check-cast v0, Lv0/a;

    .line 16
    .line 17
    invoke-static {v0}, Lo1/s;->a(Lo1/r;)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0

    .line 23
    :pswitch_1
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->b(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0

    .line 30
    :pswitch_2
    sget-object p0, Lq0/q0;->a:Lz0/T;

    .line 31
    .line 32
    check-cast v0, Lq0/I;

    .line 33
    .line 34
    invoke-static {v0, p0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lq0/p0;

    .line 39
    .line 40
    sget-object p0, Lq0/x;->a:Lz0/T;

    .line 41
    .line 42
    invoke-static {v0, p0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, LV0/y;

    .line 47
    .line 48
    iget-wide v1, p0, LV0/y;->a:J

    .line 49
    .line 50
    sget-object p0, Lq0/p;->a:Lz0/E1;

    .line 51
    .line 52
    invoke-static {v0, p0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    check-cast p0, Lq0/o;

    .line 57
    .line 58
    invoke-virtual {p0}, Lq0/o;->d()Z

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    if-eqz p0, :cond_1

    .line 63
    .line 64
    invoke-static {v1, v2}, LF3/m;->D(J)F

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    float-to-double v0, p0

    .line 69
    const-wide/high16 v2, 0x3fe0000000000000L    # 0.5

    .line 70
    .line 71
    cmpl-double p0, v0, v2

    .line 72
    .line 73
    if-lez p0, :cond_0

    .line 74
    .line 75
    sget-object p0, Lq0/q0;->c:Lv0/b;

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    sget-object p0, Lq0/q0;->d:Lv0/b;

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_1
    sget-object p0, Lq0/q0;->e:Lv0/b;

    .line 82
    .line 83
    :goto_0
    return-object p0

    .line 84
    :pswitch_3
    sget p0, Lcom/apple/android/music/profiles2/ArtistInfoFragment;->b:I

    .line 85
    .line 86
    check-cast v0, Lcom/apple/android/music/profiles2/ArtistInfoFragment;

    .line 87
    .line 88
    invoke-virtual {v0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 89
    .line 90
    .line 91
    move-result p0

    .line 92
    if-eqz p0, :cond_2

    .line 93
    .line 94
    invoke-static {v0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 99
    .line 100
    .line 101
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 102
    .line 103
    return-object p0

    .line 104
    :pswitch_4
    check-cast v0, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;

    .line 105
    .line 106
    invoke-static {v0}, Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;->a(Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;)Lcom/apple/mediaservices/amskit/idms/IdMSBagService;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    return-object p0

    .line 111
    :pswitch_5
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 112
    .line 113
    check-cast v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 114
    .line 115
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    if-eqz p0, :cond_3

    .line 120
    .line 121
    new-instance p0, Landroid/content/Intent;

    .line 122
    .line 123
    const-string v1, "android.intent.action.VIEW"

    .line 124
    .line 125
    invoke-direct {p0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    const-string v1, "music://itunes.apple.com/sonosAuth?callbackUrl=sonos-2"

    .line 129
    .line 130
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-virtual {p0, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0, p0}, Landroidx/fragment/app/o;->startActivity(Landroid/content/Intent;)V

    .line 138
    .line 139
    .line 140
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    .line 142
    return-object p0

    .line 143
    :pswitch_6
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 144
    .line 145
    check-cast v0, Lz0/t0;

    .line 146
    .line 147
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p0

    .line 151
    check-cast p0, Lcom/apple/android/music/library/model/LibraryState;

    .line 152
    .line 153
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_PINS:Lcom/apple/android/music/library/model/LibraryState;

    .line 154
    .line 155
    if-ne p0, v0, :cond_4

    .line 156
    .line 157
    const/4 p0, 0x1

    .line 158
    goto :goto_1

    .line 159
    :cond_4
    const/4 p0, 0x0

    .line 160
    :goto_1
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    return-object p0

    .line 165
    :pswitch_7
    check-cast v0, Loi/a;

    .line 166
    .line 167
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 171
    .line 172
    return-object p0

    .line 173
    :pswitch_8
    sget p0, Lb9/Z;->c:I

    .line 174
    .line 175
    check-cast v0, Lb9/Z;

    .line 176
    .line 177
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 182
    .line 183
    .line 184
    move-result-object p0

    .line 185
    const-string v0, "null cannot be cast to non-null type com.apple.android.music.AppleMusicApplication"

    .line 186
    .line 187
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    check-cast p0, Lcom/apple/android/music/AppleMusicApplication;

    .line 191
    .line 192
    invoke-virtual {p0}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    return-object p0

    .line 197
    :pswitch_9
    check-cast v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 198
    .line 199
    invoke-static {v0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->a(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    return-object p0

    .line 204
    nop

    .line 205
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
