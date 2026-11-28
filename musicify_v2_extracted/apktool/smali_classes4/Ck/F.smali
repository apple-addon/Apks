.class public final synthetic LCk/F;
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
    iput p2, p0, LCk/F;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LCk/F;->b:Ljava/lang/Object;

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
    iget-object v0, p0, LCk/F;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LCk/F;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lx0/v;

    .line 9
    .line 10
    invoke-virtual {v0}, Lx0/v;->e()Lx0/V;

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
    invoke-virtual {v0}, LU/L;->h()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :pswitch_1
    check-cast v0, Lp0/r;

    .line 27
    .line 28
    invoke-interface {v0}, Lp0/r;->a()J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    const-wide v2, 0x7fffffff7fffffffL

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    and-long/2addr v0, v2

    .line 38
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    cmp-long p0, v0, v2

    .line 44
    .line 45
    if-eqz p0, :cond_0

    .line 46
    .line 47
    const/4 p0, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 p0, 0x0

    .line 50
    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :pswitch_2
    check-cast v0, Ll0/t;

    .line 56
    .line 57
    iget-object p0, v0, Ll0/t;->U:Lb0/U0;

    .line 58
    .line 59
    iget-object p0, p0, Lb0/U0;->w:LBa/a0;

    .line 60
    .line 61
    iget-object v0, v0, Ll0/t;->Z:LE1/q;

    .line 62
    .line 63
    iget v0, v0, LE1/q;->e:I

    .line 64
    .line 65
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    iget-object p0, p0, LBa/a0;->b:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast p0, Lb0/U0;

    .line 71
    .line 72
    iget-object p0, p0, Lb0/U0;->r:Lb0/Q0;

    .line 73
    .line 74
    invoke-virtual {p0, v0}, Lb0/Q0;->b(I)Z

    .line 75
    .line 76
    .line 77
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 80
    .line 81
    return-object p0

    .line 82
    :pswitch_3
    new-instance p0, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$a;

    .line 83
    .line 84
    check-cast v0, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;

    .line 85
    .line 86
    iget-object v1, v0, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;->a:Ljava/lang/String;

    .line 87
    .line 88
    iget-object v0, v0, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;->b:Ljava/lang/Object;

    .line 89
    .line 90
    invoke-direct {p0, v1, v0}, Lcom/apple/android/music/concerts/ConcertHubRoomViewModel$a;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 91
    .line 92
    .line 93
    return-object p0

    .line 94
    :pswitch_4
    check-cast v0, Lcom/apple/mediaservices/amskit/network/HTTPResponse;

    .line 95
    .line 96
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/network/HTTPResponse;->b(Lcom/apple/mediaservices/amskit/network/HTTPResponse;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    return-object p0

    .line 101
    :pswitch_5
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 102
    .line 103
    check-cast v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 104
    .line 105
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->v1()Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    sget-object v1, LSa/w;->PRESTO_APP_ID:LSa/w;

    .line 110
    .line 111
    const v2, 0x7f14081b

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v2}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    const-string v2, "getString(...)"

    .line 119
    .line 120
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    sget-object v2, Lja/B;->a:Lja/B;

    .line 124
    .line 125
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    sget-object v3, Lja/B;->s:LO2/e$a;

    .line 130
    .line 131
    invoke-virtual {v2, v3, v0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    check-cast v0, Ljava/lang/String;

    .line 136
    .line 137
    invoke-virtual {p0, v1, v0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->showSelectionDialog(LSa/w;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    .line 142
    return-object p0

    .line 143
    :pswitch_6
    check-cast v0, LWb/A;

    .line 144
    .line 145
    iget-object p0, v0, LWb/A;->e:Lz0/z0;

    .line 146
    .line 147
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 148
    .line 149
    .line 150
    move-result p0

    .line 151
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 152
    .line 153
    .line 154
    move-result p0

    .line 155
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    return-object p0

    .line 160
    :pswitch_7
    check-cast v0, Lz0/t0;

    .line 161
    .line 162
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    check-cast p0, Ljava/lang/Number;

    .line 167
    .line 168
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 169
    .line 170
    .line 171
    move-result p0

    .line 172
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    return-object p0

    .line 177
    :pswitch_8
    check-cast v0, LCk/K;

    .line 178
    .line 179
    invoke-virtual {v0}, LCk/K;->d()LCk/l;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    if-eqz p0, :cond_1

    .line 184
    .line 185
    iget-object v1, v0, LCk/K;->a:LCk/n;

    .line 186
    .line 187
    invoke-interface {v1}, LCk/n;->n0()LCk/m;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    invoke-interface {v1}, LCk/m;->k()I

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    int-to-float v1, v1

    .line 196
    invoke-interface {p0}, LCk/l;->d()J

    .line 197
    .line 198
    .line 199
    move-result-wide v2

    .line 200
    const/16 p0, 0x20

    .line 201
    .line 202
    shr-long v4, v2, p0

    .line 203
    .line 204
    long-to-int v4, v4

    .line 205
    int-to-float v4, v4

    .line 206
    const-wide v5, 0xffffffffL

    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    and-long/2addr v2, v5

    .line 212
    long-to-int v2, v2

    .line 213
    int-to-float v2, v2

    .line 214
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 215
    .line 216
    .line 217
    move-result v3

    .line 218
    int-to-long v3, v3

    .line 219
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 220
    .line 221
    .line 222
    move-result v2

    .line 223
    int-to-long v7, v2

    .line 224
    shl-long v2, v3, p0

    .line 225
    .line 226
    and-long v4, v7, v5

    .line 227
    .line 228
    or-long/2addr v2, v4

    .line 229
    invoke-virtual {v0}, LCk/K;->f()LO/D0;

    .line 230
    .line 231
    .line 232
    move-result-object p0

    .line 233
    invoke-static {v2, v3, p0}, LCk/A0;->b(JLO/D0;)F

    .line 234
    .line 235
    .line 236
    move-result p0

    .line 237
    sub-float/2addr v1, p0

    .line 238
    const/high16 p0, 0x3f800000    # 1.0f

    .line 239
    .line 240
    sub-float/2addr v1, p0

    .line 241
    goto :goto_1

    .line 242
    :cond_1
    const/4 v1, 0x0

    .line 243
    :goto_1
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    return-object p0

    .line 248
    nop

    .line 249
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
