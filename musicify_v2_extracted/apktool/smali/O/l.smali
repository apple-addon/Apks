.class public final synthetic LO/l;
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
    iput p2, p0, LO/l;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LO/l;->b:Ljava/lang/Object;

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
    iget-object v0, p0, LO/l;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LO/l;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;->K1(Lcom/apple/android/music/replayinapp/ReplayRoomFragment;)Lkotlin/Unit;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :pswitch_0
    check-cast v0, Lw0/p2;

    .line 16
    .line 17
    iget-object p0, v0, Lw0/p2;->d:Loi/a;

    .line 18
    .line 19
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0

    .line 25
    :pswitch_1
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 26
    .line 27
    invoke-static {v0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->a(Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :pswitch_2
    sget p0, Lcom/apple/android/music/profiles2/ArtistInfoFragment;->b:I

    .line 33
    .line 34
    check-cast v0, Lcom/apple/android/music/profiles2/ArtistInfoFragment;

    .line 35
    .line 36
    const/4 p0, 0x0

    .line 37
    invoke-static {v0, p0}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 38
    .line 39
    .line 40
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_3
    sget p0, Lcom/apple/android/music/profiles2/ArtistFragment;->f:I

    .line 44
    .line 45
    new-instance v3, Landroid/os/Bundle;

    .line 46
    .line 47
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-static {v3}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->b(Landroid/os/Bundle;)V

    .line 51
    .line 52
    .line 53
    check-cast v0, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 54
    .line 55
    invoke-static {v0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const/4 v4, 0x0

    .line 60
    const/4 v5, 0x0

    .line 61
    const v2, 0x7f0a0319

    .line 62
    .line 63
    .line 64
    const/16 v6, 0xc

    .line 65
    .line 66
    invoke-static/range {v1 .. v6}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 67
    .line 68
    .line 69
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object p0

    .line 72
    :pswitch_4
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 73
    .line 74
    check-cast v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 75
    .line 76
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->v1()Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    sget-object v1, LSa/w;->CHROMECAST_APP_ID:LSa/w;

    .line 81
    .line 82
    const v2, 0x7f14083d

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    const-string v2, "getString(...)"

    .line 90
    .line 91
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    sget-object v2, Lja/B;->a:Lja/B;

    .line 95
    .line 96
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    sget-object v3, Lja/B;->d:LO2/e$a;

    .line 101
    .line 102
    invoke-virtual {v2, v3, v0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    check-cast v0, Ljava/lang/String;

    .line 107
    .line 108
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->showSelectionDialog(LSa/w;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 112
    .line 113
    return-object p0

    .line 114
    :pswitch_5
    check-cast v0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 115
    .line 116
    invoke-static {v0}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->u(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;)Lcom/apple/android/music/common/t0;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    return-object p0

    .line 121
    :pswitch_6
    check-cast v0, Lp0/Z;

    .line 122
    .line 123
    invoke-interface {v0}, Lp0/Z;->a()J

    .line 124
    .line 125
    .line 126
    move-result-wide v0

    .line 127
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    return-object p0

    .line 132
    :pswitch_7
    const/4 p0, 0x1

    .line 133
    check-cast v0, LT0/o;

    .line 134
    .line 135
    invoke-interface {v0, p0}, LT0/o;->x(Z)V

    .line 136
    .line 137
    .line 138
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    .line 140
    return-object p0

    .line 141
    :pswitch_8
    check-cast v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 142
    .line 143
    invoke-static {v0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->b(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)Lzh/m;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    return-object p0

    .line 148
    :pswitch_9
    check-cast v0, LO/p;

    .line 149
    .line 150
    iget-object p0, v0, LO/p;->l:Lz0/C0;

    .line 151
    .line 152
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    if-nez p0, :cond_1

    .line 157
    .line 158
    iget-object p0, v0, LO/p;->j:Lz0/z0;

    .line 159
    .line 160
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 161
    .line 162
    .line 163
    move-result v1

    .line 164
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    iget-object v2, v0, LO/p;->g:Lz0/C0;

    .line 169
    .line 170
    if-nez v1, :cond_0

    .line 171
    .line 172
    invoke-virtual {v0}, LO/p;->c()LO/Y;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 177
    .line 178
    .line 179
    move-result p0

    .line 180
    invoke-interface {v0, p0}, LO/Y;->b(F)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    if-nez p0, :cond_1

    .line 185
    .line 186
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    goto :goto_0

    .line 191
    :cond_0
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    :cond_1
    :goto_0
    return-object p0

    .line 196
    nop

    .line 197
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
