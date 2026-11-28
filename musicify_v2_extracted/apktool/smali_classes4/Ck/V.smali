.class public final synthetic LCk/V;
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
    iput p2, p0, LCk/V;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCk/V;->b:Ljava/lang/Object;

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
    iget-object v0, p0, LCk/V;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LCk/V;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;->C1(Lcom/apple/android/music/replayinapp/ReplayRoomFragment;)Lkotlin/Unit;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :pswitch_0
    check-cast v0, Lw0/N4;

    .line 16
    .line 17
    invoke-interface {v0}, Lw0/N4;->dismiss()V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0

    .line 23
    :pswitch_1
    new-instance p0, Lw0/y1;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-direct {p0, v1}, Lw0/y1;-><init>(I)V

    .line 27
    .line 28
    .line 29
    check-cast v0, Loi/l;

    .line 30
    .line 31
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_2
    sget p0, Lcom/apple/android/music/profiles2/ArtistFragment;->f:I

    .line 38
    .line 39
    new-instance p0, Lla/L1;

    .line 40
    .line 41
    check-cast v0, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 42
    .line 43
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-direct {p0, v1, v0}, Lla/L1;-><init>(Landroidx/fragment/app/t;Landroid/os/Bundle;)V

    .line 52
    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_3
    const-string p0, "android.permission.ACCESS_COARSE_LOCATION"

    .line 56
    .line 57
    check-cast v0, Lf/j;

    .line 58
    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-virtual {v0, p0, v1}, Lf/j;->a(Ljava/lang/Object;Lk2/d$a;)V

    .line 61
    .line 62
    .line 63
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    .line 65
    return-object p0

    .line 66
    :pswitch_4
    check-cast v0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 67
    .line 68
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->a(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Z

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    return-object p0

    .line 77
    :pswitch_5
    check-cast v0, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 78
    .line 79
    invoke-static {v0}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->h(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amsfacade/internal/UIAuthCoordinator;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    return-object p0

    .line 84
    :pswitch_6
    check-cast v0, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;

    .line 85
    .line 86
    invoke-virtual {v0}, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;->g1()Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileEditViewModel;->loadEditProfile()V

    .line 91
    .line 92
    .line 93
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    return-object p0

    .line 96
    :pswitch_7
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 97
    .line 98
    move-object v1, v0

    .line 99
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 100
    .line 101
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->undo()V

    .line 106
    .line 107
    .line 108
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->UNDO:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 109
    .line 110
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->getMetricPageId()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 115
    .line 116
    const/4 v6, 0x0

    .line 117
    const/4 v7, 0x0

    .line 118
    const/4 v4, 0x0

    .line 119
    const/16 v8, 0x1ec

    .line 120
    .line 121
    invoke-static/range {v1 .. v8}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->C1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;I)V

    .line 122
    .line 123
    .line 124
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 125
    .line 126
    return-object p0

    .line 127
    :pswitch_8
    check-cast v0, Lb0/m1;

    .line 128
    .line 129
    invoke-interface {v0}, Lb0/m1;->a()V

    .line 130
    .line 131
    .line 132
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 133
    .line 134
    return-object p0

    .line 135
    :pswitch_9
    check-cast v0, Ljava/util/Map;

    .line 136
    .line 137
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    new-instance v0, Ljava/lang/StringBuilder;

    .line 142
    .line 143
    const-string v1, "update(): PATCH rejected for "

    .line 144
    .line 145
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    return-object p0

    .line 156
    :pswitch_a
    check-cast v0, LV/Z;

    .line 157
    .line 158
    invoke-virtual {v0}, LV/Z;->i()LV/E;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    invoke-interface {p0}, LV/E;->a()LO/D0;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    sget-object v1, LCk/Y$a;->a:[I

    .line 167
    .line 168
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    aget v0, v1, v0

    .line 173
    .line 174
    const/4 v1, 0x1

    .line 175
    if-eq v0, v1, :cond_1

    .line 176
    .line 177
    const/4 v1, 0x2

    .line 178
    if-ne v0, v1, :cond_0

    .line 179
    .line 180
    invoke-interface {p0}, LV/E;->c()J

    .line 181
    .line 182
    .line 183
    move-result-wide v0

    .line 184
    const/16 p0, 0x20

    .line 185
    .line 186
    shr-long/2addr v0, p0

    .line 187
    :goto_0
    long-to-int p0, v0

    .line 188
    goto :goto_1

    .line 189
    :cond_0
    new-instance p0, Lai/n;

    .line 190
    .line 191
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 192
    .line 193
    .line 194
    throw p0

    .line 195
    :cond_1
    invoke-interface {p0}, LV/E;->c()J

    .line 196
    .line 197
    .line 198
    move-result-wide v0

    .line 199
    const-wide v2, 0xffffffffL

    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    and-long/2addr v0, v2

    .line 205
    goto :goto_0

    .line 206
    :goto_1
    int-to-float p0, p0

    .line 207
    const v0, 0x3d4ccccd    # 0.05f

    .line 208
    .line 209
    .line 210
    mul-float/2addr p0, v0

    .line 211
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 212
    .line 213
    .line 214
    move-result-object p0

    .line 215
    return-object p0

    .line 216
    nop

    .line 217
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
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
