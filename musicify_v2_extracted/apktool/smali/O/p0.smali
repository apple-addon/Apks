.class public final synthetic LO/p0;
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
    iput p1, p0, LO/p0;->a:I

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
    .locals 22

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const-string v2, "it"

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    move-object/from16 v4, p0

    .line 7
    .line 8
    iget v4, v4, LO/p0;->a:I

    .line 9
    .line 10
    packed-switch v4, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    move-object/from16 v0, p1

    .line 14
    .line 15
    check-cast v0, LD7/p;

    .line 16
    .line 17
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {v0}, LD7/p;->a()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0

    .line 25
    :pswitch_0
    move-object/from16 v0, p1

    .line 26
    .line 27
    check-cast v0, Lw1/L;

    .line 28
    .line 29
    invoke-static {v0, v3}, Lw1/H;->n(Lw1/L;I)V

    .line 30
    .line 31
    .line 32
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object v0

    .line 35
    :pswitch_1
    move-object/from16 v0, p1

    .line 36
    .line 37
    check-cast v0, Lm7/d;

    .line 38
    .line 39
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iget v0, v0, Lm7/d;->h:I

    .line 43
    .line 44
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    return-object v0

    .line 49
    :pswitch_2
    move-object/from16 v0, p1

    .line 50
    .line 51
    check-cast v0, Landroid/content/Context;

    .line 52
    .line 53
    const-string v2, "ctx"

    .line 54
    .line 55
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    sget-object v2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 63
    .line 64
    const v4, 0x7f0d0150

    .line 65
    .line 66
    .line 67
    invoke-static {v0, v4, v1, v3, v2}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Lq8/O0;

    .line 72
    .line 73
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 74
    .line 75
    return-object v0

    .line 76
    :pswitch_3
    move-object/from16 v0, p1

    .line 77
    .line 78
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;

    .line 79
    .line 80
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;->a(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)Lcom/apple/mediaservices/amskit/accounts/MediaAccount;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    return-object v0

    .line 85
    :pswitch_4
    move-object/from16 v0, p1

    .line 86
    .line 87
    check-cast v0, Ljava/lang/Integer;

    .line 88
    .line 89
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    sget v0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->c:I

    .line 93
    .line 94
    const-string v0, "CONCERN"

    .line 95
    .line 96
    return-object v0

    .line 97
    :pswitch_5
    move-object/from16 v2, p1

    .line 98
    .line 99
    check-cast v2, LH/q;

    .line 100
    .line 101
    const-string v4, "$this$AnimatedContent"

    .line 102
    .line 103
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    sget-object v2, LI/D;->d:LI/C;

    .line 107
    .line 108
    const/16 v4, 0x280

    .line 109
    .line 110
    invoke-static {v4, v3, v2, v0}, LI/m;->f(IILI/B;I)LI/R0;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    invoke-static {v5, v0}, LH/p0;->e(LI/E;I)LH/N0;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    const v6, 0x3e4ccccd    # 0.2f

    .line 119
    .line 120
    .line 121
    const/4 v7, 0x0

    .line 122
    const/4 v8, 0x6

    .line 123
    invoke-static {v6, v7, v1, v8}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 124
    .line 125
    .line 126
    move-result-object v9

    .line 127
    const v10, 0x3f666666    # 0.9f

    .line 128
    .line 129
    .line 130
    invoke-static {v9, v10}, LH/p0;->g(LI/E;F)LH/N0;

    .line 131
    .line 132
    .line 133
    move-result-object v9

    .line 134
    invoke-virtual {v5, v9}, LH/M0;->b(LH/M0;)LH/N0;

    .line 135
    .line 136
    .line 137
    move-result-object v5

    .line 138
    const/high16 v9, 0x3f000000    # 0.5f

    .line 139
    .line 140
    const/high16 v10, 0x42480000    # 50.0f

    .line 141
    .line 142
    const/4 v11, 0x4

    .line 143
    invoke-static {v9, v10, v1, v11}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 144
    .line 145
    .line 146
    move-result-object v12

    .line 147
    new-instance v13, LI/h1;

    .line 148
    .line 149
    invoke-direct {v13, v0}, LI/h1;-><init>(I)V

    .line 150
    .line 151
    .line 152
    new-instance v14, LH/H0;

    .line 153
    .line 154
    invoke-direct {v14, v13}, LH/H0;-><init>(Loi/l;)V

    .line 155
    .line 156
    .line 157
    new-instance v13, LH/N0;

    .line 158
    .line 159
    new-instance v15, LH/f1;

    .line 160
    .line 161
    new-instance v9, LH/c1;

    .line 162
    .line 163
    invoke-direct {v9, v14, v12}, LH/c1;-><init>(Loi/l;LI/E;)V

    .line 164
    .line 165
    .line 166
    const/16 v19, 0x0

    .line 167
    .line 168
    const/16 v20, 0x0

    .line 169
    .line 170
    const/16 v16, 0x0

    .line 171
    .line 172
    const/16 v18, 0x0

    .line 173
    .line 174
    const/16 v21, 0x7d

    .line 175
    .line 176
    move-object/from16 v17, v9

    .line 177
    .line 178
    invoke-direct/range {v15 .. v21}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 179
    .line 180
    .line 181
    invoke-direct {v13, v15}, LH/N0;-><init>(LH/f1;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v5, v13}, LH/M0;->b(LH/M0;)LH/N0;

    .line 185
    .line 186
    .line 187
    move-result-object v5

    .line 188
    invoke-static {v4, v3, v2, v0}, LI/m;->f(IILI/B;I)LI/R0;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    invoke-static {v2, v0}, LH/p0;->f(LI/E;I)LH/P0;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-static {v6, v7, v1, v8}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    invoke-static {v2}, LH/p0;->h(LI/E;)LH/P0;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    invoke-virtual {v0, v2}, LH/O0;->b(LH/O0;)LH/P0;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    const/high16 v2, 0x3f000000    # 0.5f

    .line 209
    .line 210
    invoke-static {v2, v10, v1, v11}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    new-instance v2, LVb/N;

    .line 215
    .line 216
    invoke-direct {v2, v3}, LVb/N;-><init>(I)V

    .line 217
    .line 218
    .line 219
    new-instance v3, LH/K0;

    .line 220
    .line 221
    invoke-direct {v3, v2}, LH/K0;-><init>(Loi/l;)V

    .line 222
    .line 223
    .line 224
    new-instance v2, LH/P0;

    .line 225
    .line 226
    new-instance v6, LH/f1;

    .line 227
    .line 228
    new-instance v8, LH/c1;

    .line 229
    .line 230
    invoke-direct {v8, v3, v1}, LH/c1;-><init>(Loi/l;LI/E;)V

    .line 231
    .line 232
    .line 233
    const/4 v10, 0x0

    .line 234
    const/4 v11, 0x0

    .line 235
    const/4 v7, 0x0

    .line 236
    const/4 v9, 0x0

    .line 237
    const/16 v12, 0x7d

    .line 238
    .line 239
    invoke-direct/range {v6 .. v12}, LH/f1;-><init>(LH/Q0;LH/c1;LH/X;LH/V0;Ljava/util/LinkedHashMap;I)V

    .line 240
    .line 241
    .line 242
    invoke-direct {v2, v6}, LH/P0;-><init>(LH/f1;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v0, v2}, LH/O0;->b(LH/O0;)LH/P0;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    sget v1, LH/c;->b:I

    .line 250
    .line 251
    new-instance v1, LH/b0;

    .line 252
    .line 253
    invoke-direct {v1, v5, v0}, LH/b0;-><init>(LH/M0;LH/O0;)V

    .line 254
    .line 255
    .line 256
    return-object v1

    .line 257
    :pswitch_6
    move-object/from16 v0, p1

    .line 258
    .line 259
    check-cast v0, Ljava/lang/Boolean;

    .line 260
    .line 261
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 262
    .line 263
    .line 264
    move-result v0

    .line 265
    invoke-static {v0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->C(Z)Lkotlin/Unit;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    return-object v0

    .line 270
    :pswitch_7
    move-object/from16 v0, p1

    .line 271
    .line 272
    check-cast v0, Ljava/lang/Long;

    .line 273
    .line 274
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 275
    .line 276
    .line 277
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 278
    .line 279
    return-object v0

    .line 280
    nop

    .line 281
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
