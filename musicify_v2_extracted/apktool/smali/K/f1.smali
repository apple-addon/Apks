.class public final synthetic LK/f1;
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
    iput p1, p0, LK/f1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILU/z;)V
    .locals 0

    .line 2
    const/4 p1, 0x2

    iput p1, p0, LK/f1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget p0, p0, LK/f1;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string p0, "null cannot be cast to non-null type kotlin.Int"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p1, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    new-instance p1, Lz1/m;

    .line 18
    .line 19
    invoke-direct {p1, p0}, Lz1/m;-><init>(I)V

    .line 20
    .line 21
    .line 22
    return-object p1

    .line 23
    :pswitch_0
    const-string p0, "<set-?>"

    .line 24
    .line 25
    check-cast p1, Lo5/a;

    .line 26
    .line 27
    const-string v0, "_connection"

    .line 28
    .line 29
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    const-string v0, "SELECT * FROM cached_entity ORDER BY expiration ASC"

    .line 33
    .line 34
    invoke-interface {p1, v0}, Lo5/a;->J0(Ljava/lang/String;)Lo5/c;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    :try_start_0
    const-string v0, "id"

    .line 39
    .line 40
    invoke-static {p1, v0}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const-string v1, "type"

    .line 45
    .line 46
    invoke-static {p1, v1}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    const-string v2, "urlParamsHash"

    .line 51
    .line 52
    invoke-static {p1, v2}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    const-string v3, "expiration"

    .line 57
    .line 58
    invoke-static {p1, v3}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    const-string v4, "data"

    .line 63
    .line 64
    invoke-static {p1, v4}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    const-string v5, "dataSize"

    .line 69
    .line 70
    invoke-static {p1, v5}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    const-string v6, "customPath"

    .line 75
    .line 76
    invoke-static {p1, v6}, LBi/e;->f(Lo5/c;Ljava/lang/String;)I

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    new-instance v7, Ljava/util/ArrayList;

    .line 81
    .line 82
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 83
    .line 84
    .line 85
    :goto_0
    invoke-interface {p1}, Lo5/c;->H0()Z

    .line 86
    .line 87
    .line 88
    move-result v8

    .line 89
    if-eqz v8, :cond_4

    .line 90
    .line 91
    new-instance v8, Lp9/a;

    .line 92
    .line 93
    invoke-direct {v8}, Lp9/a;-><init>()V

    .line 94
    .line 95
    .line 96
    invoke-interface {p1, v0}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v9

    .line 100
    invoke-static {v9, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    iput-object v9, v8, Lp9/a;->a:Ljava/lang/String;

    .line 104
    .line 105
    invoke-interface {p1, v1}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v9

    .line 109
    invoke-static {v9, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    iput-object v9, v8, Lp9/a;->b:Ljava/lang/String;

    .line 113
    .line 114
    invoke-interface {p1, v2}, Lo5/c;->n0(I)J

    .line 115
    .line 116
    .line 117
    move-result-wide v9

    .line 118
    long-to-int v9, v9

    .line 119
    iput v9, v8, Lp9/a;->c:I

    .line 120
    .line 121
    invoke-interface {p1, v3}, Lo5/c;->N(I)Z

    .line 122
    .line 123
    .line 124
    move-result v9

    .line 125
    const/4 v10, 0x0

    .line 126
    if-eqz v9, :cond_0

    .line 127
    .line 128
    iput-object v10, v8, Lp9/a;->d:Ljava/lang/Long;

    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_0
    invoke-interface {p1, v3}, Lo5/c;->n0(I)J

    .line 132
    .line 133
    .line 134
    move-result-wide v11

    .line 135
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 136
    .line 137
    .line 138
    move-result-object v9

    .line 139
    iput-object v9, v8, Lp9/a;->d:Ljava/lang/Long;

    .line 140
    .line 141
    :goto_1
    invoke-interface {p1, v4}, Lo5/c;->N(I)Z

    .line 142
    .line 143
    .line 144
    move-result v9

    .line 145
    if-eqz v9, :cond_1

    .line 146
    .line 147
    iput-object v10, v8, Lp9/a;->e:Ljava/lang/String;

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_1
    invoke-interface {p1, v4}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v9

    .line 154
    iput-object v9, v8, Lp9/a;->e:Ljava/lang/String;

    .line 155
    .line 156
    :goto_2
    invoke-interface {p1, v5}, Lo5/c;->N(I)Z

    .line 157
    .line 158
    .line 159
    move-result v9

    .line 160
    if-eqz v9, :cond_2

    .line 161
    .line 162
    iput-object v10, v8, Lp9/a;->f:Ljava/lang/Integer;

    .line 163
    .line 164
    goto :goto_3

    .line 165
    :cond_2
    invoke-interface {p1, v5}, Lo5/c;->n0(I)J

    .line 166
    .line 167
    .line 168
    move-result-wide v11

    .line 169
    long-to-int v9, v11

    .line 170
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 171
    .line 172
    .line 173
    move-result-object v9

    .line 174
    iput-object v9, v8, Lp9/a;->f:Ljava/lang/Integer;

    .line 175
    .line 176
    :goto_3
    invoke-interface {p1, v6}, Lo5/c;->N(I)Z

    .line 177
    .line 178
    .line 179
    move-result v9

    .line 180
    if-eqz v9, :cond_3

    .line 181
    .line 182
    iput-object v10, v8, Lp9/a;->g:Ljava/lang/String;

    .line 183
    .line 184
    goto :goto_4

    .line 185
    :cond_3
    invoke-interface {p1, v6}, Lo5/c;->y0(I)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v9

    .line 189
    iput-object v9, v8, Lp9/a;->g:Ljava/lang/String;

    .line 190
    .line 191
    :goto_4
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 192
    .line 193
    .line 194
    goto :goto_0

    .line 195
    :catchall_0
    move-exception p0

    .line 196
    goto :goto_5

    .line 197
    :cond_4
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V

    .line 198
    .line 199
    .line 200
    return-object v7

    .line 201
    :goto_5
    invoke-interface {p1}, Ljava/lang/AutoCloseable;->close()V

    .line 202
    .line 203
    .line 204
    throw p0

    .line 205
    :pswitch_1
    check-cast p1, LJ4/x;

    .line 206
    .line 207
    const-string p0, "it"

    .line 208
    .line 209
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {p1}, LJ4/B;->getCurrentPosition()J

    .line 213
    .line 214
    .line 215
    move-result-wide v0

    .line 216
    const-wide/16 v2, 0x7530

    .line 217
    .line 218
    add-long/2addr v0, v2

    .line 219
    invoke-virtual {p1, v0, v1}, LJ4/B;->seekTo(J)V

    .line 220
    .line 221
    .line 222
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 223
    .line 224
    return-object p0

    .line 225
    :pswitch_2
    check-cast p1, Lgk/g;

    .line 226
    .line 227
    invoke-static {p1}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->a(Lgk/g;)Lkotlin/Unit;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    return-object p0

    .line 232
    :pswitch_3
    check-cast p1, Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;

    .line 233
    .line 234
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/fairplay/NativeAnisetteProviderAdaptor;->L(Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;)Lcom/apple/mediaservices/amskit/bindings/INativeAnisetteProvider$OTPResponse;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    return-object p0

    .line 239
    :pswitch_4
    check-cast p1, LW/f0$c;

    .line 240
    .line 241
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 242
    .line 243
    return-object p0

    .line 244
    :pswitch_5
    check-cast p1, Lgk/g;

    .line 245
    .line 246
    invoke-static {p1}, Lcom/apple/android/music/playback/player/cache/hls/MediaHlsAssetData;->a(Lgk/g;)Lkotlin/Unit;

    .line 247
    .line 248
    .line 249
    move-result-object p0

    .line 250
    return-object p0

    .line 251
    :pswitch_6
    check-cast p1, Lw1/L;

    .line 252
    .line 253
    sget-object p0, Lw1/k;->d:Lw1/k;

    .line 254
    .line 255
    invoke-static {p1, p0}, Lw1/H;->m(Lw1/L;Lw1/k;)V

    .line 256
    .line 257
    .line 258
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 259
    .line 260
    return-object p0

    .line 261
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
