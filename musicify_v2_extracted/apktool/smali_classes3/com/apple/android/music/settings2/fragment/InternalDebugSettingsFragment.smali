.class public final Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\n\u00b2\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u0007\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\t\u001a\u0004\u0018\u00010\u00088\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;",
        "LYb/f;",
        "<init>",
        "()V",
        "LO2/e;",
        "preferencesData",
        "LSa/x;",
        "selectionDialog",
        "LSa/I;",
        "textInputDialog",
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
.field public static final synthetic l0:I


# instance fields
.field public final H:LN5/S;

.field public final L:LVb/N;

.field public final M:LI/x0;

.field public final Q:LSb/p5;

.field public final T:LVb/O;

.field public final U:LSa/E;

.field public final V:LF7/e;

.field public final W:LN0/l;

.field public final X:LCk/F;

.field public final Y:LCk/G;

.field public final Z:LSa/o;

.field public final a:Landroidx/lifecycle/d0;

.field public final a0:LSa/p;

.field public final b:Lz0/C0;

.field public final b0:LSb/A2;

.field public final c:Lz0/C0;

.field public final c0:LQ7/f;

.field public final d:LO/l;

.field public final d0:LSa/s;

.field public final e:LQ7/b;

.field public final e0:LN5/B;

.field public final f:Lb7/a;

.field public final f0:LSa/t;

.field public final g:LCk/i0;

.field public final g0:LCk/d0;

.field public final h:LPb/c;

.field public final h0:LCk/e0;

.field public final i0:LBc/c;

.field public final j:LSa/z;

.field public final j0:LCk/h0;

.field public final k:Lcom/apple/android/music/common/views/N0;

.field public k0:I

.field public final l:LS/k;

.field public final x:LN5/T;

.field public final y:LFj/m;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$i;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$i;-><init>(Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$j;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$j;-><init>(Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$i;)V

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
    const-class v2, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$k;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$k;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$l;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$l;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$m;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$m;-><init>(Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getFlavorModeSelected()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->b:Lz0/C0;

    .line 62
    .line 63
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 64
    .line 65
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->c:Lz0/C0;

    .line 70
    .line 71
    new-instance v0, LO/l;

    .line 72
    .line 73
    const/4 v1, 0x5

    .line 74
    invoke-direct {v0, p0, v1}, LO/l;-><init>(Ljava/lang/Object;I)V

    .line 75
    .line 76
    .line 77
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->d:LO/l;

    .line 78
    .line 79
    new-instance v0, LQ7/b;

    .line 80
    .line 81
    const/4 v1, 0x5

    .line 82
    invoke-direct {v0, v1}, LQ7/b;-><init>(I)V

    .line 83
    .line 84
    .line 85
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->e:LQ7/b;

    .line 86
    .line 87
    new-instance v0, Lb7/a;

    .line 88
    .line 89
    const/4 v1, 0x5

    .line 90
    invoke-direct {v0, p0, v1}, Lb7/a;-><init>(Ljava/lang/Object;I)V

    .line 91
    .line 92
    .line 93
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->f:Lb7/a;

    .line 94
    .line 95
    new-instance v0, LCk/i0;

    .line 96
    .line 97
    const/4 v1, 0x4

    .line 98
    invoke-direct {v0, p0, v1}, LCk/i0;-><init>(Ljava/lang/Object;I)V

    .line 99
    .line 100
    .line 101
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->g:LCk/i0;

    .line 102
    .line 103
    new-instance v0, LPb/c;

    .line 104
    .line 105
    invoke-direct {v0, p0}, LPb/c;-><init>(Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;)V

    .line 106
    .line 107
    .line 108
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->h:LPb/c;

    .line 109
    .line 110
    new-instance v0, LSa/z;

    .line 111
    .line 112
    invoke-direct {v0, p0}, LSa/z;-><init>(Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;)V

    .line 113
    .line 114
    .line 115
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->j:LSa/z;

    .line 116
    .line 117
    new-instance v0, Lcom/apple/android/music/common/views/N0;

    .line 118
    .line 119
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/views/N0;-><init>(Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;)V

    .line 120
    .line 121
    .line 122
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->k:Lcom/apple/android/music/common/views/N0;

    .line 123
    .line 124
    new-instance v0, LS/k;

    .line 125
    .line 126
    invoke-direct {v0, p0}, LS/k;-><init>(Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;)V

    .line 127
    .line 128
    .line 129
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l:LS/k;

    .line 130
    .line 131
    new-instance v0, LN5/T;

    .line 132
    .line 133
    const/16 v1, 0x8

    .line 134
    .line 135
    invoke-direct {v0, p0, v1}, LN5/T;-><init>(Ljava/lang/Object;I)V

    .line 136
    .line 137
    .line 138
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->x:LN5/T;

    .line 139
    .line 140
    new-instance v0, LFj/m;

    .line 141
    .line 142
    const/16 v1, 0x9

    .line 143
    .line 144
    invoke-direct {v0, p0, v1}, LFj/m;-><init>(Ljava/lang/Object;I)V

    .line 145
    .line 146
    .line 147
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->y:LFj/m;

    .line 148
    .line 149
    new-instance v0, LN5/S;

    .line 150
    .line 151
    const/4 v1, 0x7

    .line 152
    invoke-direct {v0, p0, v1}, LN5/S;-><init>(Ljava/lang/Object;I)V

    .line 153
    .line 154
    .line 155
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->H:LN5/S;

    .line 156
    .line 157
    new-instance v0, LVb/N;

    .line 158
    .line 159
    invoke-direct {v0, p0}, LVb/N;-><init>(Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;)V

    .line 160
    .line 161
    .line 162
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->L:LVb/N;

    .line 163
    .line 164
    new-instance v0, LI/x0;

    .line 165
    .line 166
    const/4 v1, 0x6

    .line 167
    invoke-direct {v0, p0, v1}, LI/x0;-><init>(Ljava/lang/Object;I)V

    .line 168
    .line 169
    .line 170
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->M:LI/x0;

    .line 171
    .line 172
    new-instance v0, LSb/p5;

    .line 173
    .line 174
    const/4 v1, 0x5

    .line 175
    invoke-direct {v0, p0, v1}, LSb/p5;-><init>(Ljava/lang/Object;I)V

    .line 176
    .line 177
    .line 178
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->Q:LSb/p5;

    .line 179
    .line 180
    new-instance v0, LVb/O;

    .line 181
    .line 182
    const/4 v1, 0x3

    .line 183
    invoke-direct {v0, v1}, LVb/O;-><init>(I)V

    .line 184
    .line 185
    .line 186
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->T:LVb/O;

    .line 187
    .line 188
    new-instance v0, LSa/E;

    .line 189
    .line 190
    const/4 v1, 0x4

    .line 191
    invoke-direct {v0, v1}, LSa/E;-><init>(I)V

    .line 192
    .line 193
    .line 194
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->U:LSa/E;

    .line 195
    .line 196
    new-instance v0, LF7/e;

    .line 197
    .line 198
    const/4 v1, 0x5

    .line 199
    invoke-direct {v0, p0, v1}, LF7/e;-><init>(Ljava/lang/Object;I)V

    .line 200
    .line 201
    .line 202
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->V:LF7/e;

    .line 203
    .line 204
    new-instance v0, LN0/l;

    .line 205
    .line 206
    const/4 v1, 0x3

    .line 207
    invoke-direct {v0, v1}, LN0/l;-><init>(I)V

    .line 208
    .line 209
    .line 210
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->W:LN0/l;

    .line 211
    .line 212
    new-instance v0, LCk/F;

    .line 213
    .line 214
    const/4 v1, 0x3

    .line 215
    invoke-direct {v0, p0, v1}, LCk/F;-><init>(Ljava/lang/Object;I)V

    .line 216
    .line 217
    .line 218
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->X:LCk/F;

    .line 219
    .line 220
    new-instance v0, LCk/G;

    .line 221
    .line 222
    const/4 v1, 0x5

    .line 223
    invoke-direct {v0, p0, v1}, LCk/G;-><init>(Ljava/lang/Object;I)V

    .line 224
    .line 225
    .line 226
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->Y:LCk/G;

    .line 227
    .line 228
    new-instance v0, LSa/o;

    .line 229
    .line 230
    const/16 v1, 0x8

    .line 231
    .line 232
    invoke-direct {v0, p0, v1}, LSa/o;-><init>(Ljava/lang/Object;I)V

    .line 233
    .line 234
    .line 235
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->Z:LSa/o;

    .line 236
    .line 237
    new-instance v0, LSa/p;

    .line 238
    .line 239
    const/4 v1, 0x4

    .line 240
    invoke-direct {v0, p0, v1}, LSa/p;-><init>(Ljava/lang/Object;I)V

    .line 241
    .line 242
    .line 243
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->a0:LSa/p;

    .line 244
    .line 245
    new-instance v0, LSb/A2;

    .line 246
    .line 247
    const/4 v1, 0x5

    .line 248
    invoke-direct {v0, v1}, LSb/A2;-><init>(I)V

    .line 249
    .line 250
    .line 251
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->b0:LSb/A2;

    .line 252
    .line 253
    new-instance v0, LQ7/f;

    .line 254
    .line 255
    const/4 v1, 0x4

    .line 256
    invoke-direct {v0, v1}, LQ7/f;-><init>(I)V

    .line 257
    .line 258
    .line 259
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->c0:LQ7/f;

    .line 260
    .line 261
    new-instance v0, LSa/s;

    .line 262
    .line 263
    const/4 v1, 0x3

    .line 264
    invoke-direct {v0, p0, v1}, LSa/s;-><init>(Ljava/lang/Object;I)V

    .line 265
    .line 266
    .line 267
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->d0:LSa/s;

    .line 268
    .line 269
    new-instance v0, LN5/B;

    .line 270
    .line 271
    const/4 v1, 0x6

    .line 272
    invoke-direct {v0, p0, v1}, LN5/B;-><init>(Ljava/lang/Object;I)V

    .line 273
    .line 274
    .line 275
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->e0:LN5/B;

    .line 276
    .line 277
    new-instance v0, LSa/t;

    .line 278
    .line 279
    const/4 v1, 0x4

    .line 280
    invoke-direct {v0, p0, v1}, LSa/t;-><init>(Ljava/lang/Object;I)V

    .line 281
    .line 282
    .line 283
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->f0:LSa/t;

    .line 284
    .line 285
    new-instance v0, LCk/d0;

    .line 286
    .line 287
    const/4 v1, 0x6

    .line 288
    invoke-direct {v0, p0, v1}, LCk/d0;-><init>(Ljava/lang/Object;I)V

    .line 289
    .line 290
    .line 291
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->g0:LCk/d0;

    .line 292
    .line 293
    new-instance v0, LCk/e0;

    .line 294
    .line 295
    invoke-direct {v0, p0, v1}, LCk/e0;-><init>(Ljava/lang/Object;I)V

    .line 296
    .line 297
    .line 298
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->h0:LCk/e0;

    .line 299
    .line 300
    new-instance v0, LBc/c;

    .line 301
    .line 302
    const/4 v1, 0x1

    .line 303
    invoke-direct {v0, v1}, LBc/c;-><init>(I)V

    .line 304
    .line 305
    .line 306
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->i0:LBc/c;

    .line 307
    .line 308
    new-instance v0, LCk/h0;

    .line 309
    .line 310
    const/16 v1, 0x9

    .line 311
    .line 312
    invoke-direct {v0, p0, v1}, LCk/h0;-><init>(Ljava/lang/Object;I)V

    .line 313
    .line 314
    .line 315
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->j0:LCk/h0;

    .line 316
    .line 317
    return-void
.end method

.method public static u1()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "getInstance(...)"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 57

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v10, p1

    .line 4
    .line 5
    const v1, -0x516cec0e

    .line 6
    .line 7
    .line 8
    invoke-interface {v10, v1}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->v1()Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferencesStateFlow()LQj/x0;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v1, v10}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->v1()Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getSelectionDialog()LQj/x0;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-static {v2, v10}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 32
    .line 33
    .line 34
    move-result-object v13

    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->v1()Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getTextInputDialog()LQj/x0;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-static {v2, v10}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 44
    .line 45
    .line 46
    move-result-object v14

    .line 47
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->v1()Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 48
    .line 49
    .line 50
    move-result-object v15

    .line 51
    iget-object v2, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->b:Lz0/C0;

    .line 52
    .line 53
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    move-object/from16 v47, v2

    .line 58
    .line 59
    check-cast v47, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;

    .line 60
    .line 61
    iget-object v2, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->c:Lz0/C0;

    .line 62
    .line 63
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    check-cast v2, Ljava/lang/Boolean;

    .line 68
    .line 69
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 70
    .line 71
    .line 72
    move-result v48

    .line 73
    invoke-static {}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->u1()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v2}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isBitStreamSwitchingEnabled()Z

    .line 78
    .line 79
    .line 80
    move-result v49

    .line 81
    invoke-static {}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->u1()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v2}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->shouldAlwaysPlayHLS()Z

    .line 86
    .line 87
    .line 88
    move-result v50

    .line 89
    invoke-static {}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->u1()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {v2}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->useDefaultBandwidthMeter()Z

    .line 94
    .line 95
    .line 96
    move-result v51

    .line 97
    invoke-static {}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->u1()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-virtual {v2}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isExperimentalAdaptiveTrackSelectorEnabled()Z

    .line 102
    .line 103
    .line 104
    move-result v52

    .line 105
    invoke-static {}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->u1()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v2}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->isPAFWriteToFileEnabled()Z

    .line 110
    .line 111
    .line 112
    move-result v53

    .line 113
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    invoke-virtual {v2}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-virtual {v2}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v54

    .line 125
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v55

    .line 133
    iget-object v2, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->d:LO/l;

    .line 134
    .line 135
    iget-object v3, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->e:LQ7/b;

    .line 136
    .line 137
    iget-object v4, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->f:Lb7/a;

    .line 138
    .line 139
    iget-object v5, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->g:LCk/i0;

    .line 140
    .line 141
    iget-object v6, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->h:LPb/c;

    .line 142
    .line 143
    iget-object v7, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->j:LSa/z;

    .line 144
    .line 145
    iget-object v8, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->k:Lcom/apple/android/music/common/views/N0;

    .line 146
    .line 147
    iget-object v9, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l:LS/k;

    .line 148
    .line 149
    iget-object v11, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->x:LN5/T;

    .line 150
    .line 151
    iget-object v12, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->y:LFj/m;

    .line 152
    .line 153
    move-object/from16 v56, v1

    .line 154
    .line 155
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->H:LN5/S;

    .line 156
    .line 157
    move-object/from16 v26, v1

    .line 158
    .line 159
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->L:LVb/N;

    .line 160
    .line 161
    move-object/from16 v27, v1

    .line 162
    .line 163
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->M:LI/x0;

    .line 164
    .line 165
    move-object/from16 v28, v1

    .line 166
    .line 167
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->Q:LSb/p5;

    .line 168
    .line 169
    move-object/from16 v29, v1

    .line 170
    .line 171
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->T:LVb/O;

    .line 172
    .line 173
    move-object/from16 v30, v1

    .line 174
    .line 175
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->U:LSa/E;

    .line 176
    .line 177
    move-object/from16 v31, v1

    .line 178
    .line 179
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->V:LF7/e;

    .line 180
    .line 181
    move-object/from16 v32, v1

    .line 182
    .line 183
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->W:LN0/l;

    .line 184
    .line 185
    move-object/from16 v33, v1

    .line 186
    .line 187
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->X:LCk/F;

    .line 188
    .line 189
    move-object/from16 v34, v1

    .line 190
    .line 191
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->Y:LCk/G;

    .line 192
    .line 193
    move-object/from16 v35, v1

    .line 194
    .line 195
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->a0:LSa/p;

    .line 196
    .line 197
    move-object/from16 v36, v1

    .line 198
    .line 199
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->b0:LSb/A2;

    .line 200
    .line 201
    move-object/from16 v37, v1

    .line 202
    .line 203
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->c0:LQ7/f;

    .line 204
    .line 205
    move-object/from16 v38, v1

    .line 206
    .line 207
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->d0:LSa/s;

    .line 208
    .line 209
    move-object/from16 v39, v1

    .line 210
    .line 211
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->e0:LN5/B;

    .line 212
    .line 213
    move-object/from16 v40, v1

    .line 214
    .line 215
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->f0:LSa/t;

    .line 216
    .line 217
    move-object/from16 v41, v1

    .line 218
    .line 219
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->g0:LCk/d0;

    .line 220
    .line 221
    move-object/from16 v42, v1

    .line 222
    .line 223
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->h0:LCk/e0;

    .line 224
    .line 225
    move-object/from16 v43, v1

    .line 226
    .line 227
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->i0:LBc/c;

    .line 228
    .line 229
    move-object/from16 v44, v1

    .line 230
    .line 231
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->j0:LCk/h0;

    .line 232
    .line 233
    move-object/from16 v45, v1

    .line 234
    .line 235
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->Z:LSa/o;

    .line 236
    .line 237
    move-object/from16 v46, v1

    .line 238
    .line 239
    move-object/from16 v16, v2

    .line 240
    .line 241
    move-object/from16 v17, v3

    .line 242
    .line 243
    move-object/from16 v18, v4

    .line 244
    .line 245
    move-object/from16 v19, v5

    .line 246
    .line 247
    move-object/from16 v20, v6

    .line 248
    .line 249
    move-object/from16 v21, v7

    .line 250
    .line 251
    move-object/from16 v22, v8

    .line 252
    .line 253
    move-object/from16 v23, v9

    .line 254
    .line 255
    move-object/from16 v24, v11

    .line 256
    .line 257
    move-object/from16 v25, v12

    .line 258
    .line 259
    invoke-virtual/range {v15 .. v55}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getPreferenceItems(Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/l;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/a;Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;ZZZZZZLjava/lang/String;Ljava/lang/String;)Ljava/util/List;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    invoke-interface/range {v56 .. v56}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v2

    .line 267
    move-object v4, v2

    .line 268
    check-cast v4, LO2/e;

    .line 269
    .line 270
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->v1()Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->getSettingsManager()Lja/E0;

    .line 275
    .line 276
    .line 277
    move-result-object v2

    .line 278
    const v3, 0x7f140403

    .line 279
    .line 280
    .line 281
    invoke-static {v10, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v5

    .line 285
    const/4 v8, 0x0

    .line 286
    const/4 v9, 0x0

    .line 287
    const/4 v3, 0x0

    .line 288
    const/4 v6, 0x0

    .line 289
    const/4 v7, 0x0

    .line 290
    const/4 v11, 0x0

    .line 291
    const/16 v12, 0x1e4

    .line 292
    .line 293
    invoke-static/range {v1 .. v12}, LSb/o2;->a(Ljava/util/List;Lja/E0;LO0/i;LO2/e;Ljava/lang/String;FLjava/util/List;LH0/h;LH0/h;Lz0/n;II)V

    .line 294
    .line 295
    .line 296
    invoke-interface {v14}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    check-cast v1, LSa/I;

    .line 301
    .line 302
    const v2, -0x945d331

    .line 303
    .line 304
    .line 305
    invoke-interface {v10, v2}, Lz0/n;->P(I)V

    .line 306
    .line 307
    .line 308
    if-nez v1, :cond_0

    .line 309
    .line 310
    goto :goto_0

    .line 311
    :cond_0
    shl-int/lit8 v2, p2, 0x3

    .line 312
    .line 313
    and-int/lit8 v2, v2, 0x70

    .line 314
    .line 315
    invoke-virtual {v0, v1, v10, v2}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->t1(LSa/I;Lz0/n;I)V

    .line 316
    .line 317
    .line 318
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 319
    .line 320
    :goto_0
    invoke-interface {v10}, Lz0/n;->J()V

    .line 321
    .line 322
    .line 323
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v1

    .line 327
    check-cast v1, LSa/x;

    .line 328
    .line 329
    if-nez v1, :cond_1

    .line 330
    .line 331
    goto :goto_1

    .line 332
    :cond_1
    shl-int/lit8 v2, p2, 0x3

    .line 333
    .line 334
    and-int/lit8 v2, v2, 0x70

    .line 335
    .line 336
    invoke-virtual {v0, v1, v10, v2}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->s1(LSa/x;Lz0/n;I)V

    .line 337
    .line 338
    .line 339
    :goto_1
    invoke-interface {v10}, Lz0/n;->J()V

    .line 340
    .line 341
    .line 342
    return-void
.end method

.method public final s1(LSa/x;Lz0/n;I)V
    .locals 21

    .line 1
    move-object/from16 v3, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v6, p3

    .line 6
    .line 7
    const v0, 0x556da3e8

    .line 8
    .line 9
    .line 10
    move-object/from16 v1, p2

    .line 11
    .line 12
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v13

    .line 16
    and-int/lit8 v0, v6, 0x6

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v13, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x2

    .line 29
    :goto_0
    or-int/2addr v0, v6

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v0, v6

    .line 32
    :goto_1
    and-int/lit8 v1, v6, 0x30

    .line 33
    .line 34
    if-nez v1, :cond_3

    .line 35
    .line 36
    invoke-virtual {v13, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    const/16 v1, 0x20

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v1, 0x10

    .line 46
    .line 47
    :goto_2
    or-int/2addr v0, v1

    .line 48
    :cond_3
    and-int/lit8 v0, v0, 0x13

    .line 49
    .line 50
    const/16 v1, 0x12

    .line 51
    .line 52
    if-ne v0, v1, :cond_5

    .line 53
    .line 54
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_4

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_4
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_5

    .line 65
    .line 66
    :cond_5
    :goto_3
    iget-object v4, v2, LSa/x;->a:LSa/w;

    .line 67
    .line 68
    invoke-virtual {v4}, LSa/w;->a()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 73
    .line 74
    invoke-virtual {v13, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    check-cast v5, Landroid/content/res/Resources;

    .line 79
    .line 80
    invoke-virtual {v5, v0}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v4}, LSa/w;->g()I

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    invoke-virtual {v13, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    check-cast v1, Landroid/content/res/Resources;

    .line 93
    .line 94
    invoke-virtual {v1, v5}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    const v1, 0xb1fdcdd

    .line 99
    .line 100
    .line 101
    invoke-virtual {v13, v1}, Lz0/q;->P(I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v13, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v7

    .line 112
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 113
    .line 114
    const/4 v9, 0x0

    .line 115
    if-nez v1, :cond_6

    .line 116
    .line 117
    if-ne v7, v8, :cond_8

    .line 118
    .line 119
    :cond_6
    array-length v1, v0

    .line 120
    array-length v7, v5

    .line 121
    invoke-static {v1, v7}, Ljava/lang/Math;->min(II)I

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    new-instance v7, Ljava/util/ArrayList;

    .line 126
    .line 127
    invoke-direct {v7, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 128
    .line 129
    .line 130
    move v10, v9

    .line 131
    :goto_4
    if-ge v10, v1, :cond_7

    .line 132
    .line 133
    aget-object v11, v0, v10

    .line 134
    .line 135
    aget-object v12, v5, v10

    .line 136
    .line 137
    new-instance v14, LSa/Q;

    .line 138
    .line 139
    const/4 v15, 0x0

    .line 140
    invoke-direct {v14, v12, v11, v15}, LSa/Q;-><init>(Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v7, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    add-int/lit8 v10, v10, 0x1

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_7
    invoke-virtual {v13, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    :cond_8
    move-object v1, v7

    .line 153
    check-cast v1, Ljava/util/List;

    .line 154
    .line 155
    invoke-virtual {v13, v9}, Lz0/q;->Y(Z)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v3}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->v1()Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    const v7, 0xb1ff7bd

    .line 163
    .line 164
    .line 165
    invoke-virtual {v13, v7}, Lz0/q;->P(I)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v13, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v7

    .line 172
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v10

    .line 176
    if-nez v7, :cond_9

    .line 177
    .line 178
    if-ne v10, v8, :cond_a

    .line 179
    .line 180
    :cond_9
    new-instance v14, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$a;

    .line 181
    .line 182
    const-string v19, "dismissSelectionDialog()V"

    .line 183
    .line 184
    const/16 v20, 0x0

    .line 185
    .line 186
    const/4 v15, 0x0

    .line 187
    const-class v17, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 188
    .line 189
    const-string v18, "dismissSelectionDialog"

    .line 190
    .line 191
    move-object/from16 v16, v0

    .line 192
    .line 193
    invoke-direct/range {v14 .. v20}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v13, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    move-object v10, v14

    .line 200
    :cond_a
    check-cast v10, Lvi/g;

    .line 201
    .line 202
    invoke-virtual {v13, v9}, Lz0/q;->Y(Z)V

    .line 203
    .line 204
    .line 205
    move-object v7, v10

    .line 206
    check-cast v7, Loi/a;

    .line 207
    .line 208
    sget-object v8, Lcom/apple/android/music/settings2/fragment/t;->a:LH0/h;

    .line 209
    .line 210
    new-instance v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$b;

    .line 211
    .line 212
    invoke-direct {v0, v4}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$b;-><init>(LSa/w;)V

    .line 213
    .line 214
    .line 215
    const v9, 0xee5216d

    .line 216
    .line 217
    .line 218
    const/4 v10, 0x1

    .line 219
    invoke-static {v9, v10, v0, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 220
    .line 221
    .line 222
    move-result-object v11

    .line 223
    new-instance v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$c;

    .line 224
    .line 225
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$c;-><init>(Ljava/util/List;LSa/x;Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;LSa/w;[Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    const v1, 0x74e52a8c

    .line 229
    .line 230
    .line 231
    invoke-static {v1, v10, v0, v13}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 232
    .line 233
    .line 234
    move-result-object v12

    .line 235
    const/4 v9, 0x0

    .line 236
    const/4 v10, 0x0

    .line 237
    const v14, 0x36030

    .line 238
    .line 239
    .line 240
    const/16 v15, 0xc

    .line 241
    .line 242
    invoke-static/range {v7 .. v15}, Lcom/apple/android/music/ui/modal/p;->a(Loi/a;LH0/h;LO0/i;LH0/h;LH0/h;LH0/h;Lz0/n;II)V

    .line 243
    .line 244
    .line 245
    :goto_5
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    if-eqz v0, :cond_b

    .line 250
    .line 251
    new-instance v1, LBa/Y;

    .line 252
    .line 253
    const/4 v4, 0x1

    .line 254
    invoke-direct {v1, v6, v4, v3, v2}, LBa/Y;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 258
    .line 259
    :cond_b
    return-void
.end method

.method public final t1(LSa/I;Lz0/n;I)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    const v3, -0x577745b8

    .line 8
    .line 9
    .line 10
    move-object/from16 v4, p2

    .line 11
    .line 12
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v11

    .line 16
    and-int/lit8 v3, v2, 0x6

    .line 17
    .line 18
    if-nez v3, :cond_1

    .line 19
    .line 20
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    const/4 v3, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v3, 0x2

    .line 29
    :goto_0
    or-int/2addr v3, v2

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v3, v2

    .line 32
    :goto_1
    and-int/lit8 v4, v2, 0x30

    .line 33
    .line 34
    if-nez v4, :cond_3

    .line 35
    .line 36
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_2

    .line 41
    .line 42
    const/16 v4, 0x20

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v4, 0x10

    .line 46
    .line 47
    :goto_2
    or-int/2addr v3, v4

    .line 48
    :cond_3
    and-int/lit8 v3, v3, 0x13

    .line 49
    .line 50
    const/16 v4, 0x12

    .line 51
    .line 52
    if-ne v3, v4, :cond_5

    .line 53
    .line 54
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-nez v3, :cond_4

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_4
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_6

    .line 65
    .line 66
    :cond_5
    :goto_3
    iget-object v3, v1, LSa/I;->a:LSa/H;

    .line 67
    .line 68
    invoke-virtual {v3}, LSa/H;->g()I

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    invoke-static {v11, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-virtual {v3}, LSa/H;->e()Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    const v6, -0x53d37b39

    .line 81
    .line 82
    .line 83
    invoke-virtual {v11, v6}, Lz0/q;->P(I)V

    .line 84
    .line 85
    .line 86
    const/4 v6, 0x0

    .line 87
    if-nez v5, :cond_6

    .line 88
    .line 89
    move-object v5, v6

    .line 90
    goto :goto_4

    .line 91
    :cond_6
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    invoke-static {v11, v5}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    :goto_4
    const/4 v7, 0x0

    .line 100
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3}, LSa/H;->a()Ljava/lang/Integer;

    .line 104
    .line 105
    .line 106
    move-result-object v8

    .line 107
    const v9, -0x53d36b59

    .line 108
    .line 109
    .line 110
    invoke-virtual {v11, v9}, Lz0/q;->P(I)V

    .line 111
    .line 112
    .line 113
    if-nez v8, :cond_7

    .line 114
    .line 115
    goto :goto_5

    .line 116
    :cond_7
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    invoke-static {v11, v6}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    :goto_5
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->v1()Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 128
    .line 129
    .line 130
    move-result-object v14

    .line 131
    const v8, -0x53d363f2

    .line 132
    .line 133
    .line 134
    invoke-virtual {v11, v8}, Lz0/q;->P(I)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v11, v14}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v8

    .line 141
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v9

    .line 145
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 146
    .line 147
    if-nez v8, :cond_8

    .line 148
    .line 149
    if-ne v9, v10, :cond_9

    .line 150
    .line 151
    :cond_8
    new-instance v12, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$d;

    .line 152
    .line 153
    const-string v17, "dismissTextInputDialog()V"

    .line 154
    .line 155
    const/16 v18, 0x0

    .line 156
    .line 157
    const/4 v13, 0x0

    .line 158
    const-class v15, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 159
    .line 160
    const-string v16, "dismissTextInputDialog"

    .line 161
    .line 162
    invoke-direct/range {v12 .. v18}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v11, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    move-object v9, v12

    .line 169
    :cond_9
    check-cast v9, Lvi/g;

    .line 170
    .line 171
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 172
    .line 173
    .line 174
    check-cast v9, Loi/a;

    .line 175
    .line 176
    const v8, -0x53d35c35

    .line 177
    .line 178
    .line 179
    invoke-virtual {v11, v8}, Lz0/q;->P(I)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v8

    .line 186
    invoke-virtual {v11, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v12

    .line 190
    or-int/2addr v8, v12

    .line 191
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v12

    .line 195
    if-nez v8, :cond_a

    .line 196
    .line 197
    if-ne v12, v10, :cond_b

    .line 198
    .line 199
    :cond_a
    new-instance v12, Lcom/apple/android/music/settings2/fragment/z;

    .line 200
    .line 201
    const/4 v8, 0x0

    .line 202
    invoke-direct {v12, v0, v8, v3}, Lcom/apple/android/music/settings2/fragment/z;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v11, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    :cond_b
    move-object v10, v12

    .line 209
    check-cast v10, Loi/l;

    .line 210
    .line 211
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 212
    .line 213
    .line 214
    move-object v7, v6

    .line 215
    iget-object v6, v1, LSa/I;->b:Ljava/lang/String;

    .line 216
    .line 217
    const/4 v8, 0x0

    .line 218
    const/4 v12, 0x0

    .line 219
    invoke-static/range {v4 .. v12}, Lcom/apple/android/music/ui/modal/p1;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILoi/a;Loi/l;Lz0/n;I)V

    .line 220
    .line 221
    .line 222
    :goto_6
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    if-eqz v3, :cond_c

    .line 227
    .line 228
    new-instance v4, Lcom/apple/android/music/settings2/fragment/A;

    .line 229
    .line 230
    invoke-direct {v4, v0, v1, v2}, Lcom/apple/android/music/settings2/fragment/A;-><init>(Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;LSa/I;I)V

    .line 231
    .line 232
    .line 233
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 234
    .line 235
    :cond_c
    return-void
.end method

.method public final v1()Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final w1(IILoi/l;Loi/p;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Loi/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/p<",
            "-",
            "Landroid/content/Context;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v3

    .line 5
    if-nez v3, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "getViewLifecycleOwner(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 18
    .line 19
    .line 20
    move-result-object v8

    .line 21
    new-instance v0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;

    .line 22
    .line 23
    const/4 v7, 0x0

    .line 24
    move-object v4, p0

    .line 25
    move v5, p1

    .line 26
    move v6, p2

    .line 27
    move-object v1, p3

    .line 28
    move-object v2, p4

    .line 29
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$h;-><init>(Loi/l;Loi/p;Landroidx/fragment/app/t;Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;IILkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    const/4 p0, 0x3

    .line 33
    const/4 p1, 0x0

    .line 34
    invoke-static {v8, p1, p1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 35
    .line 36
    .line 37
    return-void
.end method
