.class public final Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;",
        "LYb/f;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;",
        "state",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic c:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;

.field public final b:LBa/K;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$j;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$j;-><init>(Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$k;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$k;-><init>(Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$j;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v2, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$l;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$l;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$m;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$m;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$n;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$n;-><init>(Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    new-instance v0, LBa/K;

    .line 50
    .line 51
    const/4 v1, 0x5

    .line 52
    invoke-direct {v0, p0, v1}, LBa/K;-><init>(Ljava/lang/Object;I)V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;->b:LBa/K;

    .line 56
    .line 57
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    const v1, 0x5e2581f4

    .line 6
    .line 7
    .line 8
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;->getState()LQj/x0;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v1, v6}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 20
    .line 21
    .line 22
    move-result-object v13

    .line 23
    invoke-static {v6}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 24
    .line 25
    .line 26
    move-result-object v14

    .line 27
    const v1, 0x7f0700e6

    .line 28
    .line 29
    .line 30
    invoke-static {v6, v1}, LE1/M;->f(Lz0/n;I)F

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 35
    .line 36
    const/4 v3, 0x6

    .line 37
    const/4 v4, 0x0

    .line 38
    invoke-static {v2, v14, v4, v3}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    const/4 v3, 0x3

    .line 43
    const/4 v5, 0x0

    .line 44
    invoke-static {v5, v6, v3}, LU/O;->a(ILz0/n;I)LU/L;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    sget-object v7, LSb/v;->a:LSb/v;

    .line 49
    .line 50
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    const/16 v7, 0x186

    .line 54
    .line 55
    const/4 v8, 0x2

    .line 56
    invoke-static {v5, v4, v6, v7, v8}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    sget-object v5, LRb/n;->c:Lz0/E1;

    .line 61
    .line 62
    invoke-interface {v6, v5}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    check-cast v5, Lbc/l;

    .line 67
    .line 68
    iget v5, v5, Lbc/l;->b:F

    .line 69
    .line 70
    invoke-static {v5, v8}, LS/O0;->a(FI)LS/T0;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-static {v4, v5, v6}, LO2/j;->j(LS/T0;LS/R0;Lz0/n;)LS/T0;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    const v5, 0x68e55d42

    .line 79
    .line 80
    .line 81
    invoke-interface {v6, v5}, Lz0/n;->P(I)V

    .line 82
    .line 83
    .line 84
    invoke-interface {v6, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    invoke-interface {v6, v13}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v7

    .line 92
    or-int/2addr v5, v7

    .line 93
    invoke-interface {v6, v1}, Lz0/n;->d(F)Z

    .line 94
    .line 95
    .line 96
    move-result v7

    .line 97
    or-int/2addr v5, v7

    .line 98
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v7

    .line 102
    sget-object v15, Lz0/n$a;->a:Lz0/n$a$a;

    .line 103
    .line 104
    if-nez v5, :cond_0

    .line 105
    .line 106
    if-ne v7, v15, :cond_1

    .line 107
    .line 108
    :cond_0
    new-instance v7, Lcom/apple/android/music/settings2/fragment/k;

    .line 109
    .line 110
    invoke-direct {v7, v0, v13, v1}, Lcom/apple/android/music/settings2/fragment/k;-><init>(Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;Lz0/t0;F)V

    .line 111
    .line 112
    .line 113
    invoke-interface {v6, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    :cond_1
    move-object v9, v7

    .line 117
    check-cast v9, Loi/l;

    .line 118
    .line 119
    invoke-interface {v6}, Lz0/n;->J()V

    .line 120
    .line 121
    .line 122
    const/4 v7, 0x0

    .line 123
    const/4 v8, 0x0

    .line 124
    move-object v1, v2

    .line 125
    move-object v2, v3

    .line 126
    move-object v3, v4

    .line 127
    const/4 v4, 0x0

    .line 128
    const/4 v5, 0x0

    .line 129
    const/4 v6, 0x0

    .line 130
    const/4 v11, 0x0

    .line 131
    const/16 v12, 0x1f8

    .line 132
    .line 133
    move-object/from16 v10, p1

    .line 134
    .line 135
    invoke-static/range {v1 .. v12}, LU/c;->a(LO0/i;LU/L;LS/T0;LS/e$m;LO0/e$a;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 136
    .line 137
    .line 138
    move-object v6, v10

    .line 139
    sget-object v1, LRb/n;->b:Lz0/E1;

    .line 140
    .line 141
    invoke-virtual {v1, v14}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    sget-object v2, Lcom/apple/android/music/settings2/fragment/p;->a:LH0/h;

    .line 146
    .line 147
    const/16 v3, 0x38

    .line 148
    .line 149
    invoke-static {v1, v2, v6, v3}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 150
    .line 151
    .line 152
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v1

    .line 156
    check-cast v1, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;

    .line 157
    .line 158
    iget-object v1, v1, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;->f:Ljava/util/List;

    .line 159
    .line 160
    invoke-static {v1}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    check-cast v1, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;

    .line 165
    .line 166
    if-nez v1, :cond_2

    .line 167
    .line 168
    goto :goto_0

    .line 169
    :cond_2
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;

    .line 170
    .line 171
    .line 172
    move-result-object v9

    .line 173
    const v2, 0x6c368a4f

    .line 174
    .line 175
    .line 176
    invoke-interface {v6, v2}, Lz0/n;->P(I)V

    .line 177
    .line 178
    .line 179
    invoke-interface {v6, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v3

    .line 187
    if-nez v2, :cond_3

    .line 188
    .line 189
    if-ne v3, v15, :cond_4

    .line 190
    .line 191
    :cond_3
    new-instance v7, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$e;

    .line 192
    .line 193
    const-string v12, "onConfirmationDismissed()V"

    .line 194
    .line 195
    const/4 v13, 0x0

    .line 196
    const/4 v8, 0x0

    .line 197
    const-class v10, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;

    .line 198
    .line 199
    const-string v11, "onConfirmationDismissed"

    .line 200
    .line 201
    invoke-direct/range {v7 .. v13}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 202
    .line 203
    .line 204
    invoke-interface {v6, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    move-object v3, v7

    .line 208
    :cond_4
    check-cast v3, Lvi/g;

    .line 209
    .line 210
    invoke-interface {v6}, Lz0/n;->J()V

    .line 211
    .line 212
    .line 213
    check-cast v3, Loi/a;

    .line 214
    .line 215
    new-instance v2, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$f;

    .line 216
    .line 217
    invoke-direct {v2, v1, v0}, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$f;-><init>(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;)V

    .line 218
    .line 219
    .line 220
    const v4, 0x345c94a6

    .line 221
    .line 222
    .line 223
    const/4 v5, 0x1

    .line 224
    invoke-static {v4, v5, v2, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    new-instance v4, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$g;

    .line 229
    .line 230
    invoke-direct {v4, v0}, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$g;-><init>(Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;)V

    .line 231
    .line 232
    .line 233
    const v0, -0x7e5d1658

    .line 234
    .line 235
    .line 236
    invoke-static {v0, v5, v4, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    new-instance v4, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$h;

    .line 241
    .line 242
    invoke-direct {v4, v1}, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$h;-><init>(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;)V

    .line 243
    .line 244
    .line 245
    const v7, -0x57b9ebd7

    .line 246
    .line 247
    .line 248
    invoke-static {v7, v5, v4, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 249
    .line 250
    .line 251
    move-result-object v4

    .line 252
    new-instance v7, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$i;

    .line 253
    .line 254
    invoke-direct {v7, v1}, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment$i;-><init>(Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;)V

    .line 255
    .line 256
    .line 257
    const v1, -0x3116c156

    .line 258
    .line 259
    .line 260
    invoke-static {v1, v5, v7, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 261
    .line 262
    .line 263
    move-result-object v5

    .line 264
    const/4 v8, 0x4

    .line 265
    move-object v1, v2

    .line 266
    const/4 v2, 0x0

    .line 267
    const v7, 0x36c30

    .line 268
    .line 269
    .line 270
    move-object/from16 v16, v3

    .line 271
    .line 272
    move-object v3, v0

    .line 273
    move-object/from16 v0, v16

    .line 274
    .line 275
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/ui/modal/p;->a(Loi/a;LH0/h;LO0/i;LH0/h;LH0/h;LH0/h;Lz0/n;II)V

    .line 276
    .line 277
    .line 278
    :goto_0
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 279
    .line 280
    .line 281
    return-void
.end method

.method public final s1()Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;

    .line 8
    .line 9
    return-object p0
.end method
