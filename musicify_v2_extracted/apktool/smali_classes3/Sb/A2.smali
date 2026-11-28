.class public final synthetic LSb/A2;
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
    iput p1, p0, LSb/A2;->a:I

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
    .locals 11

    .line 1
    iget p0, p0, LSb/A2;->a:I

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
    new-instance p1, LK1/j;

    .line 18
    .line 19
    invoke-direct {p1, p0}, LK1/j;-><init>(I)V

    .line 20
    .line 21
    .line 22
    return-object p1

    .line 23
    :pswitch_0
    check-cast p1, LV0/M;

    .line 24
    .line 25
    const-string p0, "$this$graphicsLayer"

    .line 26
    .line 27
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const/16 p0, 0x14

    .line 31
    .line 32
    invoke-interface {p1, p0}, LV0/M;->e(I)V

    .line 33
    .line 34
    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0

    .line 38
    :pswitch_1
    check-cast p1, Lgk/g;

    .line 39
    .line 40
    const-string p0, "$this$Json"

    .line 41
    .line 42
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    const/4 p0, 0x1

    .line 46
    iput-boolean p0, p1, Lgk/g;->c:Z

    .line 47
    .line 48
    iput-boolean p0, p1, Lgk/g;->d:Z

    .line 49
    .line 50
    iput-boolean p0, p1, Lgk/g;->a:Z

    .line 51
    .line 52
    new-instance p0, Lik/e;

    .line 53
    .line 54
    invoke-direct {p0}, Lik/e;-><init>()V

    .line 55
    .line 56
    .line 57
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 58
    .line 59
    const-class v1, Ljava/lang/Object;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    sget-object v2, Lcom/apple/android/music/utils/B0$a;->a:Lcom/apple/android/music/utils/B0$a;

    .line 66
    .line 67
    invoke-virtual {p0, v1, v2}, Lik/e;->b(Lvi/d;Lbk/c;)V

    .line 68
    .line 69
    .line 70
    const-class v1, Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/ArtworkSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/ArtworkSerializer;

    .line 77
    .line 78
    invoke-virtual {p0, v1, v2}, Lik/e;->b(Lvi/d;Lbk/c;)V

    .line 79
    .line 80
    .line 81
    const-class v1, Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;

    .line 88
    .line 89
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Gradient$Companion;->serializer()Lbk/c;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {p0, v0, v1}, Lik/e;->b(Lvi/d;Lbk/c;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p0}, Lik/e;->a()Lik/c;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    iput-object p0, p1, Lgk/g;->k:Lik/c;

    .line 101
    .line 102
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 103
    .line 104
    return-object p0

    .line 105
    :pswitch_2
    check-cast p1, Ljava/lang/Boolean;

    .line 106
    .line 107
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 111
    .line 112
    sget-object p0, Lja/B;->a:Lja/B;

    .line 113
    .line 114
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    sget-object v0, Lja/B;->e:LO2/e$a;

    .line 119
    .line 120
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    .line 125
    return-object p0

    .line 126
    :pswitch_3
    check-cast p1, LX0/e;

    .line 127
    .line 128
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 129
    .line 130
    const-string p0, "$this$LinearProgressIndicator"

    .line 131
    .line 132
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    .line 137
    return-object p0

    .line 138
    :pswitch_4
    check-cast p1, Ljava/lang/String;

    .line 139
    .line 140
    invoke-static {p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;->b(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    return-object p0

    .line 145
    :pswitch_5
    move-object v0, p1

    .line 146
    check-cast v0, LX0/c;

    .line 147
    .line 148
    const-string p0, "$this$drawWithContent"

    .line 149
    .line 150
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-interface {v0}, LX0/c;->Z1()V

    .line 154
    .line 155
    .line 156
    const/4 p0, 0x0

    .line 157
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    sget-wide v1, LV0/y;->b:J

    .line 162
    .line 163
    new-instance v3, LV0/y;

    .line 164
    .line 165
    invoke-direct {v3, v1, v2}, LV0/y;-><init>(J)V

    .line 166
    .line 167
    .line 168
    new-instance v4, Lkotlin/Pair;

    .line 169
    .line 170
    invoke-direct {v4, p1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    const p1, 0x3f59999a    # 0.85f

    .line 174
    .line 175
    .line 176
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    new-instance v3, LV0/y;

    .line 181
    .line 182
    invoke-direct {v3, v1, v2}, LV0/y;-><init>(J)V

    .line 183
    .line 184
    .line 185
    new-instance v1, Lkotlin/Pair;

    .line 186
    .line 187
    invoke-direct {v1, p1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    const/high16 p1, 0x3f800000    # 1.0f

    .line 191
    .line 192
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    sget-wide v2, LV0/y;->h:J

    .line 197
    .line 198
    new-instance v5, LV0/y;

    .line 199
    .line 200
    invoke-direct {v5, v2, v3}, LV0/y;-><init>(J)V

    .line 201
    .line 202
    .line 203
    new-instance v2, Lkotlin/Pair;

    .line 204
    .line 205
    invoke-direct {v2, p1, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    filled-new-array {v4, v1, v2}, [Lkotlin/Pair;

    .line 209
    .line 210
    .line 211
    move-result-object p1

    .line 212
    const/16 v1, 0xe

    .line 213
    .line 214
    invoke-static {p1, p0, p0, v1}, LV0/v$a;->h([Lkotlin/Pair;FFI)LV0/S;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    const/4 v8, 0x0

    .line 219
    const/4 v9, 0x6

    .line 220
    const-wide/16 v2, 0x0

    .line 221
    .line 222
    const-wide/16 v4, 0x0

    .line 223
    .line 224
    const/4 v6, 0x0

    .line 225
    const/4 v7, 0x0

    .line 226
    const/16 v10, 0x3e

    .line 227
    .line 228
    invoke-static/range {v0 .. v10}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 229
    .line 230
    .line 231
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 232
    .line 233
    return-object p0

    .line 234
    :pswitch_6
    check-cast p1, Ljava/lang/Integer;

    .line 235
    .line 236
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 237
    .line 238
    .line 239
    sget-object p0, LV/c0;->a:LV/H;

    .line 240
    .line 241
    const/4 p0, -0x1

    .line 242
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 243
    .line 244
    .line 245
    move-result-object p0

    .line 246
    return-object p0

    .line 247
    :pswitch_7
    check-cast p1, Lw1/L;

    .line 248
    .line 249
    const-string p0, "$this$semantics"

    .line 250
    .line 251
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    invoke-static {p1}, Lw1/H;->c(Lw1/L;)V

    .line 255
    .line 256
    .line 257
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 258
    .line 259
    return-object p0

    .line 260
    nop

    .line 261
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
