.class public final synthetic LSa/z;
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
    iput p1, p0, LSa/z;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;)V
    .locals 0

    .line 2
    const/4 p1, 0x2

    iput p1, p0, LSa/z;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    const/4 v0, 0x3

    .line 2
    const/16 v1, 0x8

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    const/16 v3, 0x9

    .line 6
    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x7

    .line 9
    iget p0, p0, LSa/z;->a:I

    .line 10
    .line 11
    packed-switch p0, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    check-cast p1, Lgk/g;

    .line 15
    .line 16
    const-string p0, "$this$Json"

    .line 17
    .line 18
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "type"

    .line 22
    .line 23
    iput-object p0, p1, Lgk/g;->h:Ljava/lang/String;

    .line 24
    .line 25
    iput-boolean v4, p1, Lgk/g;->c:Z

    .line 26
    .line 27
    new-instance p0, Lik/e;

    .line 28
    .line 29
    invoke-direct {p0}, Lik/e;-><init>()V

    .line 30
    .line 31
    .line 32
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 33
    .line 34
    const-class v1, Ljava/util/Map;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    new-instance v6, Lcom/apple/android/music/common/views/N0;

    .line 41
    .line 42
    invoke-direct {v6, v5}, Lcom/apple/android/music/common/views/N0;-><init>(I)V

    .line 43
    .line 44
    .line 45
    const-string v7, "kClass"

    .line 46
    .line 47
    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const-string v7, "provider"

    .line 51
    .line 52
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    new-instance v7, Lik/a$b;

    .line 56
    .line 57
    invoke-direct {v7, v6}, Lik/a$b;-><init>(Loi/l;)V

    .line 58
    .line 59
    .line 60
    invoke-static {p0, v1, v7}, Lik/e;->c(Lik/e;Lvi/d;Lik/a;)V

    .line 61
    .line 62
    .line 63
    const-class v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    new-instance v6, Lik/b;

    .line 70
    .line 71
    invoke-direct {v6, v1}, Lik/b;-><init>(Lvi/d;)V

    .line 72
    .line 73
    .line 74
    new-instance v1, LS/k;

    .line 75
    .line 76
    invoke-direct {v1, v5}, LS/k;-><init>(I)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v6, v1}, Lik/b;->b(Loi/l;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v6, p0}, Lik/b;->a(Lik/e;)V

    .line 83
    .line 84
    .line 85
    const-class v1, Lcom/apple/android/music/mediaapi/models/anthem/Operation;

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    new-instance v1, Lik/b;

    .line 92
    .line 93
    invoke-direct {v1, v0}, Lik/b;-><init>(Lvi/d;)V

    .line 94
    .line 95
    .line 96
    new-instance v0, LQ9/k;

    .line 97
    .line 98
    invoke-direct {v0, v3}, LQ9/k;-><init>(I)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1, v0}, Lik/b;->b(Loi/l;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1, p0}, Lik/b;->a(Lik/e;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Lik/e;->a()Lik/c;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    iput-object p0, p1, Lgk/g;->k:Lik/c;

    .line 112
    .line 113
    iput-boolean v4, p1, Lgk/g;->g:Z

    .line 114
    .line 115
    iput-boolean v4, p1, Lgk/g;->d:Z

    .line 116
    .line 117
    iput-boolean v2, p1, Lgk/g;->j:Z

    .line 118
    .line 119
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 120
    .line 121
    return-object p0

    .line 122
    :pswitch_0
    check-cast p1, Landroid/content/Context;

    .line 123
    .line 124
    const-string p0, "context"

    .line 125
    .line 126
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    new-instance v7, LN5/Q;

    .line 130
    .line 131
    invoke-direct {v7, p1, v1}, LN5/Q;-><init>(Ljava/lang/Object;I)V

    .line 132
    .line 133
    .line 134
    sget-object p0, LN2/j;->a:Ljava/util/LinkedHashSet;

    .line 135
    .line 136
    const-string v6, "keysToMigrate"

    .line 137
    .line 138
    invoke-static {p0, v6}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    move-object v8, v6

    .line 142
    new-instance v6, LM2/b;

    .line 143
    .line 144
    new-instance v9, LN2/i;

    .line 145
    .line 146
    const/4 v10, 0x0

    .line 147
    invoke-direct {v9, p0, v10}, LN2/i;-><init>(Ljava/util/Set;Lkotlin/coroutines/Continuation;)V

    .line 148
    .line 149
    .line 150
    move-object p0, v10

    .line 151
    new-instance v10, LN2/h;

    .line 152
    .line 153
    invoke-direct {v10, v0, p0}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 154
    .line 155
    .line 156
    move-object p0, v8

    .line 157
    sget-object v8, LM2/c;->a:Ljava/util/LinkedHashSet;

    .line 158
    .line 159
    invoke-static {v8, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    const/4 v11, 0x0

    .line 163
    const/4 v12, 0x0

    .line 164
    invoke-direct/range {v6 .. v12}, LM2/b;-><init>(Loi/a;Ljava/util/Set;LN2/i;LN2/h;Landroid/content/Context;Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    const-string p0, "preferences"

    .line 168
    .line 169
    invoke-static {p1, p0}, LN2/j;->a(Landroid/content/Context;Ljava/lang/String;)LM2/b;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    const-string v7, "foothill"

    .line 174
    .line 175
    invoke-static {p1, v7}, LN2/j;->a(Landroid/content/Context;Ljava/lang/String;)LM2/b;

    .line 176
    .line 177
    .line 178
    move-result-object v7

    .line 179
    const-string v8, "storeservices"

    .line 180
    .line 181
    invoke-static {p1, v8}, LN2/j;->a(Landroid/content/Context;Ljava/lang/String;)LM2/b;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    sget-object v8, Lja/c;->a:Lja/c;

    .line 186
    .line 187
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 188
    .line 189
    .line 190
    sget-object v8, Lja/u0;->a:Lja/u0;

    .line 191
    .line 192
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    .line 194
    .line 195
    sget-object v8, Lja/r;->a:Lja/r;

    .line 196
    .line 197
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 198
    .line 199
    .line 200
    new-array v3, v3, [LK2/e;

    .line 201
    .line 202
    aput-object v6, v3, v2

    .line 203
    .line 204
    aput-object p0, v3, v4

    .line 205
    .line 206
    const/4 p0, 0x2

    .line 207
    aput-object v7, v3, p0

    .line 208
    .line 209
    aput-object p1, v3, v0

    .line 210
    .line 211
    sget-object p0, Lja/c;->e0:Lja/c$c;

    .line 212
    .line 213
    const/4 p1, 0x4

    .line 214
    aput-object p0, v3, p1

    .line 215
    .line 216
    sget-object p0, Lja/i0;->v:Lja/i0$g;

    .line 217
    .line 218
    const/4 p1, 0x5

    .line 219
    aput-object p0, v3, p1

    .line 220
    .line 221
    sget-object p0, Lja/c;->h0:Lja/c$d;

    .line 222
    .line 223
    const/4 p1, 0x6

    .line 224
    aput-object p0, v3, p1

    .line 225
    .line 226
    sget-object p0, Lja/u0;->E:Lja/u0$h;

    .line 227
    .line 228
    aput-object p0, v3, v5

    .line 229
    .line 230
    sget-object p0, Lja/r;->s:Lja/r$c;

    .line 231
    .line 232
    aput-object p0, v3, v1

    .line 233
    .line 234
    invoke-static {v3}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    return-object p0

    .line 239
    :pswitch_1
    check-cast p1, Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;

    .line 240
    .line 241
    invoke-static {p1}, Lcom/apple/mediaservices/amsuikit/pageview/PageView;->a(Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;)Lcom/apple/mediaservices/amskit/urlhandling/URLPatternMatcher$Type;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    return-object p0

    .line 246
    :pswitch_2
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Session;

    .line 247
    .line 248
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/AMSKit;->a(Lcom/apple/mediaservices/amskit/bindings/Session;)Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;

    .line 249
    .line 250
    .line 251
    move-result-object p0

    .line 252
    return-object p0

    .line 253
    :pswitch_3
    check-cast p1, Ljava/lang/Boolean;

    .line 254
    .line 255
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 256
    .line 257
    .line 258
    move-result p0

    .line 259
    sget p1, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 260
    .line 261
    invoke-static {}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->u1()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->setAlwaysPlayHLS(Z)V

    .line 266
    .line 267
    .line 268
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 269
    .line 270
    return-object p0

    .line 271
    :pswitch_4
    check-cast p1, Ljava/lang/Throwable;

    .line 272
    .line 273
    sget p0, Lcom/apple/android/music/common/views/VocalAttenuationControl;->T:I

    .line 274
    .line 275
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 279
    .line 280
    return-object p0

    .line 281
    :pswitch_5
    check-cast p1, Ljava/lang/Boolean;

    .line 282
    .line 283
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 284
    .line 285
    .line 286
    move-result p0

    .line 287
    invoke-static {p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->h(Z)Lkotlin/Unit;

    .line 288
    .line 289
    .line 290
    move-result-object p0

    .line 291
    return-object p0

    .line 292
    nop

    .line 293
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
