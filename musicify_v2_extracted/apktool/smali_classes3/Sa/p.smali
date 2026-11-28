.class public final synthetic LSa/p;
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
    iput p2, p0, LSa/p;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSa/p;->b:Ljava/lang/Object;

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
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LSa/p;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LSa/p;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;

    .line 11
    .line 12
    invoke-static {v2}, Lcom/apple/android/music/replayinapp/ReplayRoomFragment;->A1(Lcom/apple/android/music/replayinapp/ReplayRoomFragment;)Lkotlin/Unit;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :pswitch_0
    new-instance p0, Lw0/y1;

    .line 18
    .line 19
    invoke-direct {p0, v1}, Lw0/y1;-><init>(I)V

    .line 20
    .line 21
    .line 22
    check-cast v2, Loi/l;

    .line 23
    .line 24
    invoke-interface {v2, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0

    .line 30
    :pswitch_1
    check-cast v2, Lt7/e;

    .line 31
    .line 32
    invoke-virtual {v2}, Lt7/e;->a()F

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    const/4 v3, 0x0

    .line 37
    cmpl-float p0, p0, v3

    .line 38
    .line 39
    if-lez p0, :cond_0

    .line 40
    .line 41
    iget-object p0, v2, Lt7/e;->e:Lz0/M;

    .line 42
    .line 43
    invoke-virtual {p0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Ljava/lang/Number;

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    invoke-virtual {v2}, Lt7/e;->a()F

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    iget-object v2, v2, Lt7/e;->f:Lt7/a;

    .line 58
    .line 59
    invoke-virtual {v2}, Lt7/a;->a()F

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    mul-float/2addr v2, v3

    .line 64
    cmpg-float p0, p0, v2

    .line 65
    .line 66
    if-gez p0, :cond_0

    .line 67
    .line 68
    move v0, v1

    .line 69
    :cond_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0

    .line 74
    :pswitch_2
    sget p0, Lcom/apple/android/music/profiles2/ArtistFragment;->f:I

    .line 75
    .line 76
    const-string p0, "concertsBadge"

    .line 77
    .line 78
    check-cast v2, Lcom/apple/android/music/profiles2/ArtistFragment;

    .line 79
    .line 80
    invoke-virtual {v2, p0}, Lcom/apple/android/music/profiles2/ArtistFragment;->z1(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    return-object p0

    .line 86
    :pswitch_3
    check-cast v2, Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 87
    .line 88
    invoke-static {v2}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->n(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Z

    .line 89
    .line 90
    .line 91
    move-result p0

    .line 92
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0

    .line 97
    :pswitch_4
    check-cast v2, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;

    .line 98
    .line 99
    invoke-static {v2}, Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;->k(Lcom/apple/mediaservices/amsfacade/internal/AmsApiImpl;)Lcom/apple/mediaservices/amsfacade/internal/AccountManager;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0

    .line 104
    :pswitch_5
    check-cast v2, Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment;

    .line 105
    .line 106
    invoke-static {v2}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 111
    .line 112
    .line 113
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 114
    .line 115
    return-object p0

    .line 116
    :pswitch_6
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialEditProfileFragment;

    .line 117
    .line 118
    invoke-virtual {v2}, Lcom/google/android/material/bottomsheet/c;->dismiss()V

    .line 119
    .line 120
    .line 121
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 122
    .line 123
    return-object p0

    .line 124
    :pswitch_7
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 125
    .line 126
    check-cast v2, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 127
    .line 128
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    if-eqz p0, :cond_1

    .line 133
    .line 134
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    sget-object v0, LNj/k0;->a:LNj/k0;

    .line 139
    .line 140
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 141
    .line 142
    sget-object v1, LXj/b;->b:LXj/b;

    .line 143
    .line 144
    new-instance v2, LOa/a;

    .line 145
    .line 146
    const/4 v3, 0x0

    .line 147
    invoke-direct {v2, p0, v3}, LOa/a;-><init>(Landroid/content/Context;Lkotlin/coroutines/Continuation;)V

    .line 148
    .line 149
    .line 150
    const/4 p0, 0x2

    .line 151
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 152
    .line 153
    .line 154
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 155
    .line 156
    return-object p0

    .line 157
    :pswitch_8
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 158
    .line 159
    check-cast v2, Lcom/apple/android/music/library3/G;

    .line 160
    .line 161
    iget p0, v2, Lcom/apple/android/music/library3/G;->d:I

    .line 162
    .line 163
    int-to-float p0, p0

    .line 164
    const/high16 v0, 0x42c80000    # 100.0f

    .line 165
    .line 166
    div-float/2addr p0, v0

    .line 167
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    return-object p0

    .line 172
    :pswitch_9
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 173
    .line 174
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 175
    .line 176
    check-cast v2, Lz0/t0;

    .line 177
    .line 178
    invoke-interface {v2, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 182
    .line 183
    return-object p0

    .line 184
    :pswitch_a
    check-cast v2, LWb/A;

    .line 185
    .line 186
    iget-object p0, v2, LWb/A;->i:Lz0/M;

    .line 187
    .line 188
    invoke-virtual {p0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    check-cast p0, LWb/C;

    .line 193
    .line 194
    if-eqz p0, :cond_2

    .line 195
    .line 196
    invoke-virtual {v2}, LWb/A;->d()F

    .line 197
    .line 198
    .line 199
    move-result v3

    .line 200
    invoke-virtual {v2, p0}, LWb/A;->a(LWb/C;)I

    .line 201
    .line 202
    .line 203
    move-result p0

    .line 204
    int-to-float p0, p0

    .line 205
    invoke-virtual {v2}, LWb/A;->e()F

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    mul-float/2addr v2, p0

    .line 210
    cmpl-float p0, v3, v2

    .line 211
    .line 212
    if-lez p0, :cond_2

    .line 213
    .line 214
    move v0, v1

    .line 215
    :cond_2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    return-object p0

    .line 220
    :pswitch_b
    check-cast v2, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;

    .line 221
    .line 222
    invoke-static {v2}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->a(Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;)Lkotlin/Unit;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    return-object p0

    .line 227
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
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
