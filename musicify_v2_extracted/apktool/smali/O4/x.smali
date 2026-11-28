.class public final synthetic LO4/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LO4/x;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iget p0, p0, LO4/x;->a:I

    .line 3
    .line 4
    packed-switch p0, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;

    .line 8
    .line 9
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse$Companion;->a(Lcom/apple/mediaservices/amskit/bindings/WebJSResponse;)Lcom/apple/mediaservices/amskit/webcontainers/WebJSResponse;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :pswitch_0
    check-cast p1, Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$OptionsBuilder;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$Options$Companion;->a(Lcom/apple/mediaservices/amskit/campaignattribution/CampaignAttributionTask$OptionsBuilder;)Lkotlin/Unit;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :pswitch_1
    check-cast p1, Ljava/lang/Float;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    const p1, 0x3c1118c2    # 0.008856f

    .line 28
    .line 29
    .line 30
    cmpl-float p1, p0, p1

    .line 31
    .line 32
    if-lez p1, :cond_0

    .line 33
    .line 34
    float-to-double p0, p0

    .line 35
    const v0, 0x3eaaaaab

    .line 36
    .line 37
    .line 38
    float-to-double v0, v0

    .line 39
    invoke-static {p0, p1, v0, v1}, Ljava/lang/Math;->pow(DD)D

    .line 40
    .line 41
    .line 42
    move-result-wide p0

    .line 43
    double-to-float p0, p0

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const p1, 0x40f92f1b    # 7.787f

    .line 46
    .line 47
    .line 48
    mul-float/2addr p0, p1

    .line 49
    const p1, 0x3e0d3dcb

    .line 50
    .line 51
    .line 52
    add-float/2addr p0, p1

    .line 53
    :goto_0
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0

    .line 58
    :pswitch_2
    check-cast p1, LV/x;

    .line 59
    .line 60
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 61
    .line 62
    const-string p0, "$this$item"

    .line 63
    .line 64
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const/16 p0, 0xc

    .line 68
    .line 69
    invoke-static {p0}, LGj/a;->b(I)J

    .line 70
    .line 71
    .line 72
    move-result-wide p0

    .line 73
    new-instance v0, LV/c;

    .line 74
    .line 75
    invoke-direct {v0, p0, p1}, LV/c;-><init>(J)V

    .line 76
    .line 77
    .line 78
    return-object v0

    .line 79
    :pswitch_3
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/SubscriptionStatus;

    .line 80
    .line 81
    sget p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0:I

    .line 82
    .line 83
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p0

    .line 89
    :pswitch_4
    check-cast p1, LH/q;

    .line 90
    .line 91
    const-string p0, "$this$AnimatedContent"

    .line 92
    .line 93
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    sget-object p0, LI/D;->d:LI/C;

    .line 97
    .line 98
    new-instance p1, LI/R0;

    .line 99
    .line 100
    const/16 v1, 0x280

    .line 101
    .line 102
    const/16 v2, 0xa0

    .line 103
    .line 104
    invoke-direct {p1, v1, v2, p0}, LI/R0;-><init>(IILI/B;)V

    .line 105
    .line 106
    .line 107
    const/4 v3, 0x2

    .line 108
    invoke-static {p1, v3}, LH/p0;->e(LI/E;I)LH/N0;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    const/4 v4, 0x4

    .line 113
    invoke-static {v1, v2, v0, v4}, LI/m;->f(IILI/B;I)LI/R0;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    const v6, 0x3f666666    # 0.9f

    .line 118
    .line 119
    .line 120
    invoke-static {v5, v6}, LH/p0;->g(LI/E;F)LH/N0;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    invoke-virtual {p1, v5}, LH/M0;->b(LH/M0;)LH/N0;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    new-instance v5, LI/R0;

    .line 129
    .line 130
    invoke-direct {v5, v1, v2, p0}, LI/R0;-><init>(IILI/B;)V

    .line 131
    .line 132
    .line 133
    invoke-static {v5, v3}, LH/p0;->f(LI/E;I)LH/P0;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-static {v1, v2, v0, v4}, LI/m;->f(IILI/B;I)LI/R0;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-static {v0}, LH/p0;->h(LI/E;)LH/P0;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {p0, v0}, LH/O0;->b(LH/O0;)LH/P0;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    sget v0, LH/c;->b:I

    .line 150
    .line 151
    new-instance v0, LH/b0;

    .line 152
    .line 153
    invoke-direct {v0, p1, p0}, LH/b0;-><init>(LH/M0;LH/O0;)V

    .line 154
    .line 155
    .line 156
    return-object v0

    .line 157
    :pswitch_5
    check-cast p1, Ljava/lang/Integer;

    .line 158
    .line 159
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 160
    .line 161
    .line 162
    return-object v0

    .line 163
    :pswitch_6
    check-cast p1, Lkotlin/Pair;

    .line 164
    .line 165
    invoke-static {p1}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetCache;->g(Lkotlin/Pair;)Ljava/lang/Comparable;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    return-object p0

    .line 170
    :pswitch_7
    check-cast p1, Ljava/lang/Boolean;

    .line 171
    .line 172
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 173
    .line 174
    .line 175
    move-result p0

    .line 176
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->v(Z)Lkotlin/Unit;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    return-object p0

    .line 181
    :pswitch_8
    check-cast p1, Ls3/a;

    .line 182
    .line 183
    const-string p0, "$this$initializer"

    .line 184
    .line 185
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    new-instance p0, Landroidx/navigation/NavControllerViewModel;

    .line 189
    .line 190
    invoke-direct {p0}, Landroidx/navigation/NavControllerViewModel;-><init>()V

    .line 191
    .line 192
    .line 193
    return-object p0

    .line 194
    nop

    .line 195
    :pswitch_data_0
    .packed-switch 0x0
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
