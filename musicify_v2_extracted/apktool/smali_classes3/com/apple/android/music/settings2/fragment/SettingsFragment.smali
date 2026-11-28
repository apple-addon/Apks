.class public final Lcom/apple/android/music/settings2/fragment/SettingsFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0017\u00b2\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\t\u001a\u00020\u00088\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\n\u001a\u00020\u00088\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u000b\u001a\u00020\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u000c\u001a\u00020\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\r\u001a\u00020\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u000e\u001a\u00020\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u000f\u001a\u00020\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0010\u001a\u00020\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0011\u001a\u00020\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0012\u001a\u00020\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0013\u001a\u00020\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0014\u001a\u00020\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/fragment/SettingsFragment;",
        "LYb/f;",
        "<init>",
        "()V",
        "LO2/e;",
        "preferencesData",
        "",
        "isNetworkAvailable",
        "",
        "crossFadeSummary",
        "downloadLocationSummary",
        "isSpatialAudioAvailable",
        "isSpatialAudioEnabled",
        "isSpatialAudioDownloadEnabled",
        "isListeningHistoryEnabled",
        "isPinsDownloadEnabled",
        "isPinsDownloadRowEnabled",
        "isAddFavoritesToLibraryEnabled",
        "isAddPlaylistSongsToLibraryEnabled",
        "isMediaLibraryReady",
        "isSpatialAudioConfirmShown",
        "Lcom/apple/android/music/settings2/model/PinViewModel$a;",
        "pinState",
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
.field public static final synthetic Y:I


# instance fields
.field public final H:LAa/f;

.field public final L:LG5/e;

.field public final M:LL0/g;

.field public final Q:LBa/J;

.field public final T:Lcom/apple/android/music/settings2/fragment/E;

.field public final U:LBa/M;

.field public final V:LAa/n;

.field public final W:LR4/n;

.field public final X:LBa/P;

.field public final a:Landroidx/lifecycle/d0;

.field public final b:Landroidx/lifecycle/d0;

.field public final c:Landroidx/lifecycle/d0;

.field public final d:LO4/L;

.field public final e:LVb/A0;

.field public final f:LF7/r;

.field public final g:LO4/A;

.field public final h:LO4/B;

.field public final j:LAa/a;

.field public final k:LS/M0;

.field public final l:LK/k1;

.field public final x:LK/l1;

.field public final y:LAa/e;


# direct methods
.method public constructor <init>()V
    .locals 11

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v1, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, Lcom/apple/android/music/settings2/fragment/SettingsFragment$g;

    .line 13
    .line 14
    invoke-direct {v2, p0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment$g;-><init>(Lcom/apple/android/music/settings2/fragment/SettingsFragment;)V

    .line 15
    .line 16
    .line 17
    new-instance v3, Lcom/apple/android/music/settings2/fragment/SettingsFragment$h;

    .line 18
    .line 19
    invoke-direct {v3, p0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment$h;-><init>(Lcom/apple/android/music/settings2/fragment/SettingsFragment;)V

    .line 20
    .line 21
    .line 22
    new-instance v4, Lcom/apple/android/music/settings2/fragment/SettingsFragment$i;

    .line 23
    .line 24
    invoke-direct {v4, p0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment$i;-><init>(Lcom/apple/android/music/settings2/fragment/SettingsFragment;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iput-object v1, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 32
    .line 33
    new-instance v1, Lcom/apple/android/music/settings2/fragment/SettingsFragment$k;

    .line 34
    .line 35
    invoke-direct {v1, p0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment$k;-><init>(Lcom/apple/android/music/settings2/fragment/SettingsFragment;)V

    .line 36
    .line 37
    .line 38
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 39
    .line 40
    new-instance v3, Lcom/apple/android/music/settings2/fragment/SettingsFragment$l;

    .line 41
    .line 42
    invoke-direct {v3, v1}, Lcom/apple/android/music/settings2/fragment/SettingsFragment$l;-><init>(Lcom/apple/android/music/settings2/fragment/SettingsFragment$k;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-class v3, Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 50
    .line 51
    invoke-virtual {v0, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    new-instance v4, Lcom/apple/android/music/settings2/fragment/SettingsFragment$m;

    .line 56
    .line 57
    invoke-direct {v4, v1}, Lcom/apple/android/music/settings2/fragment/SettingsFragment$m;-><init>(Lai/k;)V

    .line 58
    .line 59
    .line 60
    new-instance v5, Lcom/apple/android/music/settings2/fragment/SettingsFragment$n;

    .line 61
    .line 62
    invoke-direct {v5, v1}, Lcom/apple/android/music/settings2/fragment/SettingsFragment$n;-><init>(Lai/k;)V

    .line 63
    .line 64
    .line 65
    new-instance v6, Lcom/apple/android/music/settings2/fragment/SettingsFragment$o;

    .line 66
    .line 67
    invoke-direct {v6, p0, v1}, Lcom/apple/android/music/settings2/fragment/SettingsFragment$o;-><init>(Lcom/apple/android/music/settings2/fragment/SettingsFragment;Lai/k;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p0, v3, v4, v5, v6}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    iput-object v1, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->b:Landroidx/lifecycle/d0;

    .line 75
    .line 76
    new-instance v1, Lcom/apple/android/music/settings2/fragment/SettingsFragment$p;

    .line 77
    .line 78
    invoke-direct {v1, p0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment$p;-><init>(Lcom/apple/android/music/settings2/fragment/SettingsFragment;)V

    .line 79
    .line 80
    .line 81
    new-instance v3, Lcom/apple/android/music/settings2/fragment/SettingsFragment$q;

    .line 82
    .line 83
    invoke-direct {v3, v1}, Lcom/apple/android/music/settings2/fragment/SettingsFragment$q;-><init>(Lcom/apple/android/music/settings2/fragment/SettingsFragment$p;)V

    .line 84
    .line 85
    .line 86
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    const-class v2, Lcom/apple/android/music/settings2/model/PinViewModel;

    .line 91
    .line 92
    invoke-virtual {v0, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    new-instance v2, Lcom/apple/android/music/settings2/fragment/SettingsFragment$r;

    .line 97
    .line 98
    invoke-direct {v2, v1}, Lcom/apple/android/music/settings2/fragment/SettingsFragment$r;-><init>(Lai/k;)V

    .line 99
    .line 100
    .line 101
    new-instance v3, Lcom/apple/android/music/settings2/fragment/SettingsFragment$s;

    .line 102
    .line 103
    invoke-direct {v3, v1}, Lcom/apple/android/music/settings2/fragment/SettingsFragment$s;-><init>(Lai/k;)V

    .line 104
    .line 105
    .line 106
    new-instance v4, Lcom/apple/android/music/settings2/fragment/SettingsFragment$j;

    .line 107
    .line 108
    invoke-direct {v4, p0, v1}, Lcom/apple/android/music/settings2/fragment/SettingsFragment$j;-><init>(Lcom/apple/android/music/settings2/fragment/SettingsFragment;Lai/k;)V

    .line 109
    .line 110
    .line 111
    invoke-static {p0, v0, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->c:Landroidx/lifecycle/d0;

    .line 116
    .line 117
    new-instance v1, LO4/L;

    .line 118
    .line 119
    const/4 v5, 0x0

    .line 120
    const/4 v6, 0x0

    .line 121
    const/4 v2, 0x1

    .line 122
    const/4 v3, 0x0

    .line 123
    const/4 v4, -0x1

    .line 124
    move v7, v4

    .line 125
    move v8, v4

    .line 126
    move v9, v4

    .line 127
    move v10, v4

    .line 128
    invoke-direct/range {v1 .. v10}, LO4/L;-><init>(ZZIZZIIII)V

    .line 129
    .line 130
    .line 131
    iput-object v1, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->d:LO4/L;

    .line 132
    .line 133
    new-instance v0, LVb/A0;

    .line 134
    .line 135
    const/4 v1, 0x5

    .line 136
    invoke-direct {v0, p0, v1}, LVb/A0;-><init>(Ljava/lang/Object;I)V

    .line 137
    .line 138
    .line 139
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->e:LVb/A0;

    .line 140
    .line 141
    new-instance v0, LF7/r;

    .line 142
    .line 143
    const/16 v1, 0xb

    .line 144
    .line 145
    invoke-direct {v0, p0, v1}, LF7/r;-><init>(Ljava/lang/Object;I)V

    .line 146
    .line 147
    .line 148
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->f:LF7/r;

    .line 149
    .line 150
    new-instance v0, LO4/A;

    .line 151
    .line 152
    const/4 v1, 0x5

    .line 153
    invoke-direct {v0, p0, v1}, LO4/A;-><init>(Ljava/lang/Object;I)V

    .line 154
    .line 155
    .line 156
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->g:LO4/A;

    .line 157
    .line 158
    new-instance v0, LO4/B;

    .line 159
    .line 160
    const/16 v1, 0x9

    .line 161
    .line 162
    invoke-direct {v0, p0, v1}, LO4/B;-><init>(Ljava/lang/Object;I)V

    .line 163
    .line 164
    .line 165
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->h:LO4/B;

    .line 166
    .line 167
    new-instance v0, LAa/a;

    .line 168
    .line 169
    const/16 v1, 0xa

    .line 170
    .line 171
    invoke-direct {v0, p0, v1}, LAa/a;-><init>(Ljava/lang/Object;I)V

    .line 172
    .line 173
    .line 174
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->j:LAa/a;

    .line 175
    .line 176
    new-instance v0, LS/M0;

    .line 177
    .line 178
    const/16 v1, 0xd

    .line 179
    .line 180
    invoke-direct {v0, p0, v1}, LS/M0;-><init>(Ljava/lang/Object;I)V

    .line 181
    .line 182
    .line 183
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->k:LS/M0;

    .line 184
    .line 185
    new-instance v0, LK/k1;

    .line 186
    .line 187
    const/4 v1, 0x4

    .line 188
    invoke-direct {v0, p0, v1}, LK/k1;-><init>(Ljava/lang/Object;I)V

    .line 189
    .line 190
    .line 191
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->l:LK/k1;

    .line 192
    .line 193
    new-instance v0, LK/l1;

    .line 194
    .line 195
    const/4 v1, 0x3

    .line 196
    invoke-direct {v0, p0, v1}, LK/l1;-><init>(Ljava/lang/Object;I)V

    .line 197
    .line 198
    .line 199
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->x:LK/l1;

    .line 200
    .line 201
    new-instance v0, LAa/e;

    .line 202
    .line 203
    const/16 v1, 0x8

    .line 204
    .line 205
    invoke-direct {v0, p0, v1}, LAa/e;-><init>(Ljava/lang/Object;I)V

    .line 206
    .line 207
    .line 208
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->y:LAa/e;

    .line 209
    .line 210
    new-instance v0, LAa/f;

    .line 211
    .line 212
    invoke-direct {v0, p0, v1}, LAa/f;-><init>(Ljava/lang/Object;I)V

    .line 213
    .line 214
    .line 215
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->H:LAa/f;

    .line 216
    .line 217
    new-instance v0, LG5/e;

    .line 218
    .line 219
    const/4 v1, 0x6

    .line 220
    invoke-direct {v0, p0, v1}, LG5/e;-><init>(Ljava/lang/Object;I)V

    .line 221
    .line 222
    .line 223
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->L:LG5/e;

    .line 224
    .line 225
    new-instance v0, LL0/g;

    .line 226
    .line 227
    const/4 v1, 0x7

    .line 228
    invoke-direct {v0, p0, v1}, LL0/g;-><init>(Ljava/lang/Object;I)V

    .line 229
    .line 230
    .line 231
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->M:LL0/g;

    .line 232
    .line 233
    new-instance v0, LBa/J;

    .line 234
    .line 235
    invoke-direct {v0, p0, v1}, LBa/J;-><init>(Ljava/lang/Object;I)V

    .line 236
    .line 237
    .line 238
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Q:LBa/J;

    .line 239
    .line 240
    new-instance v0, Lcom/apple/android/music/settings2/fragment/E;

    .line 241
    .line 242
    const/4 v1, 0x0

    .line 243
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/settings2/fragment/E;-><init>(Ljava/lang/Object;I)V

    .line 244
    .line 245
    .line 246
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->T:Lcom/apple/android/music/settings2/fragment/E;

    .line 247
    .line 248
    new-instance v0, LBa/M;

    .line 249
    .line 250
    const/4 v1, 0x6

    .line 251
    invoke-direct {v0, p0, v1}, LBa/M;-><init>(Ljava/lang/Object;I)V

    .line 252
    .line 253
    .line 254
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->U:LBa/M;

    .line 255
    .line 256
    new-instance v0, LAa/n;

    .line 257
    .line 258
    const/4 v1, 0x1

    .line 259
    invoke-direct {v0, p0, v1}, LAa/n;-><init>(Ljava/lang/Object;I)V

    .line 260
    .line 261
    .line 262
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->V:LAa/n;

    .line 263
    .line 264
    new-instance v0, LR4/n;

    .line 265
    .line 266
    const/16 v1, 0x8

    .line 267
    .line 268
    invoke-direct {v0, p0, v1}, LR4/n;-><init>(Ljava/lang/Object;I)V

    .line 269
    .line 270
    .line 271
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->W:LR4/n;

    .line 272
    .line 273
    new-instance v0, LBa/P;

    .line 274
    .line 275
    const/4 v1, 0x7

    .line 276
    invoke-direct {v0, p0, v1}, LBa/P;-><init>(Ljava/lang/Object;I)V

    .line 277
    .line 278
    .line 279
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->X:LBa/P;

    .line 280
    .line 281
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 44

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    const v1, 0x50846d0

    .line 6
    .line 7
    .line 8
    invoke-interface {v7, v1}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getPreferencesStateFlow()LQj/x0;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v1, v7}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    sget-object v2, LOa/e;->a:LOa/e;

    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    sget-object v2, LOa/e;->d:LQj/l0;

    .line 29
    .line 30
    invoke-static {v2, v7}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-virtual {v3}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getCrossFadeSummary()LQj/x0;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-static {v3, v7}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-virtual {v4}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getDownloadLocationSummary()LQj/x0;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-static {v4, v7}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    invoke-virtual {v5}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isSpatialAudioAvailable()LQj/x0;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    invoke-static {v5, v7}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    invoke-virtual {v6}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isSpatialAudioEnabled()LQj/x0;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    invoke-static {v6, v7}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 79
    .line 80
    .line 81
    move-result-object v6

    .line 82
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    invoke-virtual {v8}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isSpatialAudioDownloadEnabled()LQj/x0;

    .line 87
    .line 88
    .line 89
    move-result-object v8

    .line 90
    invoke-static {v8, v7}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 91
    .line 92
    .line 93
    move-result-object v8

    .line 94
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 95
    .line 96
    .line 97
    move-result-object v9

    .line 98
    invoke-virtual {v9}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isListeningHistoryEnabled()LQj/x0;

    .line 99
    .line 100
    .line 101
    move-result-object v9

    .line 102
    invoke-static {v9, v7}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 103
    .line 104
    .line 105
    move-result-object v9

    .line 106
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 107
    .line 108
    .line 109
    move-result-object v10

    .line 110
    invoke-virtual {v10}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isPinsDownloadEnabled()LQj/x0;

    .line 111
    .line 112
    .line 113
    move-result-object v10

    .line 114
    invoke-static {v10, v7}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 115
    .line 116
    .line 117
    move-result-object v10

    .line 118
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 119
    .line 120
    .line 121
    move-result-object v11

    .line 122
    invoke-virtual {v11}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isPinsDownloadRowEnabled()LQj/x0;

    .line 123
    .line 124
    .line 125
    move-result-object v11

    .line 126
    invoke-static {v11, v7}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 127
    .line 128
    .line 129
    move-result-object v11

    .line 130
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 131
    .line 132
    .line 133
    move-result-object v12

    .line 134
    invoke-virtual {v12}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isAddFavoritesToLibraryEnabled()LQj/x0;

    .line 135
    .line 136
    .line 137
    move-result-object v12

    .line 138
    invoke-static {v12, v7}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 139
    .line 140
    .line 141
    move-result-object v12

    .line 142
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 143
    .line 144
    .line 145
    move-result-object v13

    .line 146
    invoke-virtual {v13}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isAddPlaylistSongsToLibraryEnabled()LQj/x0;

    .line 147
    .line 148
    .line 149
    move-result-object v13

    .line 150
    invoke-static {v13, v7}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 151
    .line 152
    .line 153
    move-result-object v13

    .line 154
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 155
    .line 156
    .line 157
    move-result-object v14

    .line 158
    invoke-virtual {v14}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isMediaLibraryReady()LQj/x0;

    .line 159
    .line 160
    .line 161
    move-result-object v14

    .line 162
    invoke-static {v14, v7}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 163
    .line 164
    .line 165
    move-result-object v14

    .line 166
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 167
    .line 168
    .line 169
    move-result-object v15

    .line 170
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    check-cast v2, Ljava/lang/Boolean;

    .line 175
    .line 176
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 177
    .line 178
    .line 179
    move-result v16

    .line 180
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    move-object/from16 v33, v2

    .line 185
    .line 186
    check-cast v33, Ljava/lang/String;

    .line 187
    .line 188
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    move-object/from16 v37, v2

    .line 193
    .line 194
    check-cast v37, Ljava/lang/String;

    .line 195
    .line 196
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    check-cast v2, Ljava/lang/Boolean;

    .line 201
    .line 202
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 203
    .line 204
    .line 205
    move-result v34

    .line 206
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    check-cast v2, Ljava/lang/Boolean;

    .line 211
    .line 212
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 213
    .line 214
    .line 215
    move-result v35

    .line 216
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    check-cast v2, Ljava/lang/Boolean;

    .line 221
    .line 222
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 223
    .line 224
    .line 225
    move-result v36

    .line 226
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    check-cast v2, Ljava/lang/Boolean;

    .line 231
    .line 232
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 233
    .line 234
    .line 235
    move-result v38

    .line 236
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    check-cast v2, Ljava/lang/Boolean;

    .line 241
    .line 242
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 243
    .line 244
    .line 245
    move-result v39

    .line 246
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    check-cast v2, Ljava/lang/Boolean;

    .line 251
    .line 252
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 253
    .line 254
    .line 255
    move-result v40

    .line 256
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v2

    .line 260
    check-cast v2, Ljava/lang/Boolean;

    .line 261
    .line 262
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 263
    .line 264
    .line 265
    move-result v41

    .line 266
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    check-cast v2, Ljava/lang/Boolean;

    .line 271
    .line 272
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 273
    .line 274
    .line 275
    move-result v42

    .line 276
    invoke-interface {v14}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 277
    .line 278
    .line 279
    move-result-object v2

    .line 280
    check-cast v2, Ljava/lang/Boolean;

    .line 281
    .line 282
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 283
    .line 284
    .line 285
    move-result v43

    .line 286
    iget-object v2, v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->h:LO4/B;

    .line 287
    .line 288
    iget-object v3, v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->Q:LBa/J;

    .line 289
    .line 290
    iget-object v4, v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->U:LBa/M;

    .line 291
    .line 292
    iget-object v5, v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->l:LK/k1;

    .line 293
    .line 294
    iget-object v6, v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->x:LK/l1;

    .line 295
    .line 296
    iget-object v8, v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->y:LAa/e;

    .line 297
    .line 298
    iget-object v9, v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->H:LAa/f;

    .line 299
    .line 300
    iget-object v10, v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->k:LS/M0;

    .line 301
    .line 302
    iget-object v11, v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->V:LAa/n;

    .line 303
    .line 304
    iget-object v12, v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->W:LR4/n;

    .line 305
    .line 306
    iget-object v13, v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->X:LBa/P;

    .line 307
    .line 308
    iget-object v14, v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->f:LF7/r;

    .line 309
    .line 310
    move-object/from16 p2, v1

    .line 311
    .line 312
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->g:LO4/A;

    .line 313
    .line 314
    move-object/from16 v29, v1

    .line 315
    .line 316
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->L:LG5/e;

    .line 317
    .line 318
    move-object/from16 v30, v1

    .line 319
    .line 320
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->M:LL0/g;

    .line 321
    .line 322
    move-object/from16 v31, v1

    .line 323
    .line 324
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->j:LAa/a;

    .line 325
    .line 326
    move-object/from16 v32, v1

    .line 327
    .line 328
    move-object/from16 v17, v2

    .line 329
    .line 330
    move-object/from16 v18, v3

    .line 331
    .line 332
    move-object/from16 v19, v4

    .line 333
    .line 334
    move-object/from16 v20, v5

    .line 335
    .line 336
    move-object/from16 v21, v6

    .line 337
    .line 338
    move-object/from16 v22, v8

    .line 339
    .line 340
    move-object/from16 v23, v9

    .line 341
    .line 342
    move-object/from16 v24, v10

    .line 343
    .line 344
    move-object/from16 v25, v11

    .line 345
    .line 346
    move-object/from16 v26, v12

    .line 347
    .line 348
    move-object/from16 v27, v13

    .line 349
    .line 350
    move-object/from16 v28, v14

    .line 351
    .line 352
    invoke-virtual/range {v15 .. v43}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getPreferenceItems(ZLoi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/q;Loi/l;Loi/a;Loi/l;Loi/a;Loi/a;Loi/l;Loi/l;Ljava/lang/String;ZZZLjava/lang/String;ZZZZZZ)Ljava/util/List;

    .line 353
    .line 354
    .line 355
    move-result-object v1

    .line 356
    invoke-interface/range {p2 .. p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v2

    .line 360
    move-object v4, v2

    .line 361
    check-cast v4, LO2/e;

    .line 362
    .line 363
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->getSettingsManager()Lja/E0;

    .line 368
    .line 369
    .line 370
    move-result-object v2

    .line 371
    const v3, 0x7f140938

    .line 372
    .line 373
    .line 374
    invoke-static {v7, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v5

    .line 378
    const/4 v8, 0x0

    .line 379
    const/4 v9, 0x0

    .line 380
    const/4 v3, 0x0

    .line 381
    const/4 v6, 0x0

    .line 382
    const/4 v7, 0x0

    .line 383
    const/4 v11, 0x0

    .line 384
    const/16 v12, 0x1e4

    .line 385
    .line 386
    move-object/from16 v10, p1

    .line 387
    .line 388
    invoke-static/range {v1 .. v12}, LSb/o2;->a(Ljava/util/List;Lja/E0;LO0/i;LO2/e;Ljava/lang/String;FLjava/util/List;LH0/h;LH0/h;Lz0/n;II)V

    .line 389
    .line 390
    .line 391
    move-object v7, v10

    .line 392
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 393
    .line 394
    .line 395
    move-result-object v1

    .line 396
    invoke-virtual {v1}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->isSpatialAudioConfirmShown()LQj/x0;

    .line 397
    .line 398
    .line 399
    move-result-object v1

    .line 400
    invoke-static {v1, v7}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 401
    .line 402
    .line 403
    move-result-object v1

    .line 404
    const v2, -0x286ba17f

    .line 405
    .line 406
    .line 407
    invoke-interface {v7, v2}, Lz0/n;->P(I)V

    .line 408
    .line 409
    .line 410
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-result-object v1

    .line 414
    check-cast v1, Ljava/lang/Boolean;

    .line 415
    .line 416
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 417
    .line 418
    .line 419
    move-result v1

    .line 420
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 421
    .line 422
    const/4 v11, 0x1

    .line 423
    if-eqz v1, :cond_2

    .line 424
    .line 425
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 426
    .line 427
    .line 428
    move-result-object v14

    .line 429
    const v1, -0x286b8116

    .line 430
    .line 431
    .line 432
    invoke-interface {v7, v1}, Lz0/n;->P(I)V

    .line 433
    .line 434
    .line 435
    invoke-interface {v7, v14}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 436
    .line 437
    .line 438
    move-result v1

    .line 439
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 440
    .line 441
    .line 442
    move-result-object v2

    .line 443
    if-nez v1, :cond_0

    .line 444
    .line 445
    if-ne v2, v10, :cond_1

    .line 446
    .line 447
    :cond_0
    new-instance v12, Lcom/apple/android/music/settings2/fragment/SettingsFragment$a;

    .line 448
    .line 449
    const-string v17, "dismissSpatialAudioConfirm()V"

    .line 450
    .line 451
    const/16 v18, 0x0

    .line 452
    .line 453
    const/4 v13, 0x0

    .line 454
    const-class v15, Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 455
    .line 456
    const-string v16, "dismissSpatialAudioConfirm"

    .line 457
    .line 458
    invoke-direct/range {v12 .. v18}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 459
    .line 460
    .line 461
    invoke-interface {v7, v12}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 462
    .line 463
    .line 464
    move-object v2, v12

    .line 465
    :cond_1
    check-cast v2, Lvi/g;

    .line 466
    .line 467
    invoke-interface {v7}, Lz0/n;->J()V

    .line 468
    .line 469
    .line 470
    move-object v1, v2

    .line 471
    check-cast v1, Loi/a;

    .line 472
    .line 473
    new-instance v2, Lcom/apple/android/music/settings2/fragment/SettingsFragment$b;

    .line 474
    .line 475
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment$b;-><init>(Lcom/apple/android/music/settings2/fragment/SettingsFragment;)V

    .line 476
    .line 477
    .line 478
    const v3, 0x84b553d

    .line 479
    .line 480
    .line 481
    invoke-static {v3, v11, v2, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 482
    .line 483
    .line 484
    move-result-object v2

    .line 485
    new-instance v3, Lcom/apple/android/music/settings2/fragment/SettingsFragment$c;

    .line 486
    .line 487
    invoke-direct {v3, v0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment$c;-><init>(Lcom/apple/android/music/settings2/fragment/SettingsFragment;)V

    .line 488
    .line 489
    .line 490
    const v4, -0x2ebb1585

    .line 491
    .line 492
    .line 493
    invoke-static {v4, v11, v3, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 494
    .line 495
    .line 496
    move-result-object v4

    .line 497
    sget-object v5, Lcom/apple/android/music/settings2/fragment/v;->a:LH0/h;

    .line 498
    .line 499
    sget-object v6, Lcom/apple/android/music/settings2/fragment/v;->b:LH0/h;

    .line 500
    .line 501
    const/4 v9, 0x4

    .line 502
    const/4 v3, 0x0

    .line 503
    const v8, 0x36c30

    .line 504
    .line 505
    .line 506
    invoke-static/range {v1 .. v9}, Lcom/apple/android/music/ui/modal/p;->a(Loi/a;LH0/h;LO0/i;LH0/h;LH0/h;LH0/h;Lz0/n;II)V

    .line 507
    .line 508
    .line 509
    :cond_2
    invoke-interface {v7}, Lz0/n;->J()V

    .line 510
    .line 511
    .line 512
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->c:Landroidx/lifecycle/d0;

    .line 513
    .line 514
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 515
    .line 516
    .line 517
    move-result-object v2

    .line 518
    check-cast v2, Lcom/apple/android/music/settings2/model/PinViewModel;

    .line 519
    .line 520
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/model/PinViewModel;->getUiState()LQj/x0;

    .line 521
    .line 522
    .line 523
    move-result-object v2

    .line 524
    invoke-static {v2, v7}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 525
    .line 526
    .line 527
    move-result-object v2

    .line 528
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 529
    .line 530
    .line 531
    move-result-object v3

    .line 532
    check-cast v3, Lcom/apple/android/music/settings2/model/PinViewModel$a;

    .line 533
    .line 534
    iget-boolean v3, v3, Lcom/apple/android/music/settings2/model/PinViewModel$a;->a:Z

    .line 535
    .line 536
    if-eqz v3, :cond_d

    .line 537
    .line 538
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 539
    .line 540
    .line 541
    move-result-object v3

    .line 542
    check-cast v3, Lcom/apple/android/music/settings2/model/PinViewModel$a;

    .line 543
    .line 544
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 545
    .line 546
    .line 547
    sget-object v4, Lcom/apple/android/music/settings2/model/PinViewModel$a$a;->a:[I

    .line 548
    .line 549
    iget-object v3, v3, Lcom/apple/android/music/settings2/model/PinViewModel$a;->b:Lcom/apple/android/music/settings2/model/PinViewModel$b;

    .line 550
    .line 551
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 552
    .line 553
    .line 554
    move-result v3

    .line 555
    aget v3, v4, v3

    .line 556
    .line 557
    if-eq v3, v11, :cond_5

    .line 558
    .line 559
    const/4 v4, 0x2

    .line 560
    if-eq v3, v4, :cond_4

    .line 561
    .line 562
    const/4 v4, 0x3

    .line 563
    if-ne v3, v4, :cond_3

    .line 564
    .line 565
    goto :goto_0

    .line 566
    :cond_3
    new-instance v0, Lai/n;

    .line 567
    .line 568
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 569
    .line 570
    .line 571
    throw v0

    .line 572
    :cond_4
    :goto_0
    const v3, 0x7f1404a9

    .line 573
    .line 574
    .line 575
    goto :goto_1

    .line 576
    :cond_5
    const v3, 0x7f1403a9

    .line 577
    .line 578
    .line 579
    :goto_1
    invoke-static {v7, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 580
    .line 581
    .line 582
    move-result-object v3

    .line 583
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 584
    .line 585
    .line 586
    move-result-object v4

    .line 587
    check-cast v4, Lcom/apple/android/music/settings2/model/PinViewModel$a;

    .line 588
    .line 589
    iget-boolean v5, v4, Lcom/apple/android/music/settings2/model/PinViewModel$a;->c:Z

    .line 590
    .line 591
    const/4 v6, 0x0

    .line 592
    if-eqz v5, :cond_6

    .line 593
    .line 594
    const v4, 0x7f1403a7

    .line 595
    .line 596
    .line 597
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 598
    .line 599
    .line 600
    move-result-object v4

    .line 601
    goto :goto_2

    .line 602
    :cond_6
    iget-object v4, v4, Lcom/apple/android/music/settings2/model/PinViewModel$a;->b:Lcom/apple/android/music/settings2/model/PinViewModel$b;

    .line 603
    .line 604
    sget-object v5, Lcom/apple/android/music/settings2/model/PinViewModel$b;->CREATE:Lcom/apple/android/music/settings2/model/PinViewModel$b;

    .line 605
    .line 606
    if-ne v4, v5, :cond_7

    .line 607
    .line 608
    const v4, 0x7f1403a8

    .line 609
    .line 610
    .line 611
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 612
    .line 613
    .line 614
    move-result-object v4

    .line 615
    goto :goto_2

    .line 616
    :cond_7
    move-object v4, v6

    .line 617
    :goto_2
    const v5, -0x286afba1

    .line 618
    .line 619
    .line 620
    invoke-interface {v7, v5}, Lz0/n;->P(I)V

    .line 621
    .line 622
    .line 623
    if-nez v4, :cond_8

    .line 624
    .line 625
    :goto_3
    move-object v4, v6

    .line 626
    goto :goto_4

    .line 627
    :cond_8
    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    .line 628
    .line 629
    .line 630
    move-result v4

    .line 631
    invoke-static {v7, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 632
    .line 633
    .line 634
    move-result-object v6

    .line 635
    goto :goto_3

    .line 636
    :goto_4
    invoke-interface {v7}, Lz0/n;->J()V

    .line 637
    .line 638
    .line 639
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 640
    .line 641
    .line 642
    move-result-object v5

    .line 643
    check-cast v5, Lcom/apple/android/music/settings2/model/PinViewModel$a;

    .line 644
    .line 645
    iget-boolean v5, v5, Lcom/apple/android/music/settings2/model/PinViewModel$a;->c:Z

    .line 646
    .line 647
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 648
    .line 649
    .line 650
    move-result-object v2

    .line 651
    check-cast v2, Lcom/apple/android/music/settings2/model/PinViewModel$a;

    .line 652
    .line 653
    iget v6, v2, Lcom/apple/android/music/settings2/model/PinViewModel$a;->d:I

    .line 654
    .line 655
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 656
    .line 657
    .line 658
    move-result-object v1

    .line 659
    move-object v13, v1

    .line 660
    check-cast v13, Lcom/apple/android/music/settings2/model/PinViewModel;

    .line 661
    .line 662
    const v1, -0x286abb06

    .line 663
    .line 664
    .line 665
    invoke-interface {v7, v1}, Lz0/n;->P(I)V

    .line 666
    .line 667
    .line 668
    invoke-interface {v7, v13}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 669
    .line 670
    .line 671
    move-result v1

    .line 672
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 673
    .line 674
    .line 675
    move-result-object v2

    .line 676
    if-nez v1, :cond_9

    .line 677
    .line 678
    if-ne v2, v10, :cond_a

    .line 679
    .line 680
    :cond_9
    new-instance v11, Lcom/apple/android/music/settings2/fragment/SettingsFragment$d;

    .line 681
    .line 682
    const-string v16, "dismiss()V"

    .line 683
    .line 684
    const/16 v17, 0x0

    .line 685
    .line 686
    const/4 v12, 0x0

    .line 687
    const-class v14, Lcom/apple/android/music/settings2/model/PinViewModel;

    .line 688
    .line 689
    const-string v15, "dismiss"

    .line 690
    .line 691
    invoke-direct/range {v11 .. v17}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 692
    .line 693
    .line 694
    invoke-interface {v7, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 695
    .line 696
    .line 697
    move-object v2, v11

    .line 698
    :cond_a
    check-cast v2, Lvi/g;

    .line 699
    .line 700
    invoke-interface {v7}, Lz0/n;->J()V

    .line 701
    .line 702
    .line 703
    const v1, -0x286ae6d8

    .line 704
    .line 705
    .line 706
    invoke-interface {v7, v1}, Lz0/n;->P(I)V

    .line 707
    .line 708
    .line 709
    invoke-interface {v7, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 710
    .line 711
    .line 712
    move-result v1

    .line 713
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 714
    .line 715
    .line 716
    move-result-object v8

    .line 717
    if-nez v1, :cond_b

    .line 718
    .line 719
    if-ne v8, v10, :cond_c

    .line 720
    .line 721
    :cond_b
    new-instance v8, LSa/J;

    .line 722
    .line 723
    const/4 v1, 0x3

    .line 724
    invoke-direct {v8, v0, v1}, LSa/J;-><init>(Ljava/lang/Object;I)V

    .line 725
    .line 726
    .line 727
    invoke-interface {v7, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 728
    .line 729
    .line 730
    :cond_c
    move-object v1, v8

    .line 731
    check-cast v1, Loi/l;

    .line 732
    .line 733
    invoke-interface {v7}, Lz0/n;->J()V

    .line 734
    .line 735
    .line 736
    check-cast v2, Loi/a;

    .line 737
    .line 738
    const/4 v8, 0x0

    .line 739
    move-object v0, v3

    .line 740
    const/4 v3, 0x0

    .line 741
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/ui/modal/X0;->a(Ljava/lang/String;Loi/l;Loi/a;LO0/i$a;Ljava/lang/String;ZILz0/n;I)V

    .line 742
    .line 743
    .line 744
    :cond_d
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 745
    .line 746
    .line 747
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    new-instance v0, Lcom/apple/android/music/settings2/fragment/SettingsFragment$e;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/settings2/fragment/SettingsFragment$e;-><init>(Lcom/apple/android/music/settings2/fragment/SettingsFragment;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x3

    .line 15
    invoke-static {p1, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-virtual {p0, v0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->notifyLifecycleStarted(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p0, v0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->notifyLifecycleStarted(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final s1()V
    .locals 4

    .line 1
    sget-object v0, Lua/c;->d:Lua/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lua/c;->a()Lua/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {v0}, Lua/a;->a()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    new-instance v1, Landroid/content/Intent;

    .line 15
    .line 16
    const-string v2, "android.media.action.DISPLAY_AUDIO_EFFECT_CONTROL_PANEL"

    .line 17
    .line 18
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 22
    .line 23
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    const-string v3, "android.media.extra.PACKAGE_NAME"

    .line 32
    .line 33
    invoke-virtual {v1, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 34
    .line 35
    .line 36
    const-string v2, "android.media.extra.AUDIO_SESSION"

    .line 37
    .line 38
    invoke-virtual {v1, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 39
    .line 40
    .line 41
    const-string v0, "android.media.extra.CONTENT_TYPE"

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-virtual {v1, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 45
    .line 46
    .line 47
    const/16 v0, 0x70

    .line 48
    .line 49
    :try_start_0
    invoke-virtual {p0, v1, v0}, Landroidx/fragment/app/o;->startActivityForResult(Landroid/content/Intent;I)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    :catch_0
    :goto_0
    return-void
.end method

.method public final t1()Lcom/apple/android/music/settings2/model/SettingsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/SettingsFragment;->b:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 8
    .line 9
    return-object p0
.end method
