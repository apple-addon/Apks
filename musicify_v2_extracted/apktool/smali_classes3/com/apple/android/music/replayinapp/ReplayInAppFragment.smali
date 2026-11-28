.class public final Lcom/apple/android/music/replayinapp/ReplayInAppFragment;
.super LYb/i;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u000e\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\t\u001a\u00020\u00088\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\n8\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\r\u001a\u0004\u0018\u00010\u000c8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/replayinapp/ReplayInAppFragment;",
        "LYb/i;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/replayinapp/s;",
        "yearSelectorUiState",
        "Lcom/apple/android/music/replayinapp/r;",
        "tabBarUiState",
        "Lcom/apple/android/music/replayinapp/b;",
        "mainContentUiState",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "selectedYear",
        "Lwa/B0;",
        "selectedTab",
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
.field public static final synthetic e:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;

.field public final b:Landroidx/lifecycle/d0;

.field public final c:Lwa/s0;

.field public final d:Lai/t;


# direct methods
.method public constructor <init>()V
    .locals 7

    .line 1
    invoke-direct {p0}, LYb/i;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LI/q0;

    .line 5
    .line 6
    const/16 v1, 0xe

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, LI/q0;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$f;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$f;-><init>(Lcom/apple/android/music/replayinapp/ReplayInAppFragment;)V

    .line 14
    .line 15
    .line 16
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 17
    .line 18
    new-instance v3, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$g;

    .line 19
    .line 20
    invoke-direct {v3, v1}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$g;-><init>(Lcom/apple/android/music/replayinapp/ReplayInAppFragment$f;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 28
    .line 29
    const-class v4, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 30
    .line 31
    invoke-virtual {v3, v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    new-instance v5, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$h;

    .line 36
    .line 37
    invoke-direct {v5, v1}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$h;-><init>(Lai/k;)V

    .line 38
    .line 39
    .line 40
    new-instance v6, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$i;

    .line 41
    .line 42
    invoke-direct {v6, v1}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$i;-><init>(Lai/k;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p0, v4, v5, v6, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->a:Landroidx/lifecycle/d0;

    .line 50
    .line 51
    new-instance v0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$j;

    .line 52
    .line 53
    invoke-direct {v0, p0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$j;-><init>(Lcom/apple/android/music/replayinapp/ReplayInAppFragment;)V

    .line 54
    .line 55
    .line 56
    new-instance v1, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$k;

    .line 57
    .line 58
    invoke-direct {v1, v0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$k;-><init>(Lcom/apple/android/music/replayinapp/ReplayInAppFragment$j;)V

    .line 59
    .line 60
    .line 61
    invoke-static {v2, v1}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const-class v1, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;

    .line 66
    .line 67
    invoke-virtual {v3, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    new-instance v2, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$l;

    .line 72
    .line 73
    invoke-direct {v2, v0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$l;-><init>(Lai/k;)V

    .line 74
    .line 75
    .line 76
    new-instance v3, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$m;

    .line 77
    .line 78
    invoke-direct {v3, v0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$m;-><init>(Lai/k;)V

    .line 79
    .line 80
    .line 81
    new-instance v4, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$e;

    .line 82
    .line 83
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$e;-><init>(Lcom/apple/android/music/replayinapp/ReplayInAppFragment;Lai/k;)V

    .line 84
    .line 85
    .line 86
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    iput-object v0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->b:Landroidx/lifecycle/d0;

    .line 91
    .line 92
    new-instance v0, Lwa/s0;

    .line 93
    .line 94
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 95
    .line 96
    .line 97
    iput-object v0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->c:Lwa/s0;

    .line 98
    .line 99
    new-instance v0, LF5/j;

    .line 100
    .line 101
    const/16 v1, 0xb

    .line 102
    .line 103
    invoke-direct {v0, p0, v1}, LF5/j;-><init>(Ljava/lang/Object;I)V

    .line 104
    .line 105
    .line 106
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    iput-object v0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->d:Lai/t;

    .line 111
    .line 112
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 8

    .line 1
    const p2, 0x6fc5a5d2

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->t1()Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->getYearSelectorUiStateFlow()LQj/x0;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-static {p2, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->t1()Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->getTabBarUiStateFlow()LQj/x0;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-static {p2, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->t1()Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    invoke-virtual {p2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->getMainContentUiState()LQj/x0;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    invoke-static {p2, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->t1()Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {p2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->getSelectedYearStateFlow()LQj/x0;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-static {p2, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->t1()Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p2}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->getSelectedTabStateFlow()LQj/x0;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-static {p2, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    check-cast p2, Lwa/B0;

    .line 72
    .line 73
    const v0, 0x330f4459

    .line 74
    .line 75
    .line 76
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 77
    .line 78
    .line 79
    invoke-interface {p1, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    or-int/2addr v0, v1

    .line 88
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 93
    .line 94
    if-nez v0, :cond_0

    .line 95
    .line 96
    if-ne v1, v7, :cond_1

    .line 97
    .line 98
    :cond_0
    new-instance v1, LSb/Y2;

    .line 99
    .line 100
    const/4 v0, 0x2

    .line 101
    invoke-direct {v1, p0, v0, v6}, LSb/Y2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    invoke-interface {p1, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    :cond_1
    check-cast v1, Loi/l;

    .line 108
    .line 109
    invoke-interface {p1}, Lz0/n;->J()V

    .line 110
    .line 111
    .line 112
    invoke-static {p2, v1, p1}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 113
    .line 114
    .line 115
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p2

    .line 119
    check-cast p2, Lcom/apple/android/music/replayinapp/b;

    .line 120
    .line 121
    const v0, 0x330f64a9

    .line 122
    .line 123
    .line 124
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 125
    .line 126
    .line 127
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    if-nez v0, :cond_2

    .line 136
    .line 137
    if-ne v1, v7, :cond_3

    .line 138
    .line 139
    :cond_2
    new-instance v1, Lb9/a;

    .line 140
    .line 141
    const/16 v0, 0x8

    .line 142
    .line 143
    invoke-direct {v1, p0, v0}, Lb9/a;-><init>(Ljava/lang/Object;I)V

    .line 144
    .line 145
    .line 146
    invoke-interface {p1, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    :cond_3
    check-cast v1, Loi/l;

    .line 150
    .line 151
    invoke-interface {p1}, Lz0/n;->J()V

    .line 152
    .line 153
    .line 154
    invoke-static {p2, v1, p1}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 155
    .line 156
    .line 157
    const p2, 0x330f6fa2

    .line 158
    .line 159
    .line 160
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 161
    .line 162
    .line 163
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    check-cast p2, Lcom/apple/android/music/replayinapp/s;

    .line 168
    .line 169
    sget-object v0, Lcom/apple/android/music/replayinapp/s$c;->a:Lcom/apple/android/music/replayinapp/s$c;

    .line 170
    .line 171
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result p2

    .line 175
    if-eqz p2, :cond_6

    .line 176
    .line 177
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object p2

    .line 181
    check-cast p2, Lcom/apple/android/music/replayinapp/s;

    .line 182
    .line 183
    const v0, 0x330f7d09

    .line 184
    .line 185
    .line 186
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 187
    .line 188
    .line 189
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    if-nez v0, :cond_4

    .line 198
    .line 199
    if-ne v1, v7, :cond_5

    .line 200
    .line 201
    :cond_4
    new-instance v1, LU5/e;

    .line 202
    .line 203
    const/16 v0, 0xa

    .line 204
    .line 205
    invoke-direct {v1, p0, v0}, LU5/e;-><init>(Ljava/lang/Object;I)V

    .line 206
    .line 207
    .line 208
    invoke-interface {p1, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 209
    .line 210
    .line 211
    :cond_5
    check-cast v1, Loi/l;

    .line 212
    .line 213
    invoke-interface {p1}, Lz0/n;->J()V

    .line 214
    .line 215
    .line 216
    invoke-static {p2, v1, p1}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 217
    .line 218
    .line 219
    :cond_6
    invoke-interface {p1}, Lz0/n;->J()V

    .line 220
    .line 221
    .line 222
    sget-object p2, LRb/n;->h:Lz0/E1;

    .line 223
    .line 224
    iget-object v0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->c:Lwa/s0;

    .line 225
    .line 226
    invoke-virtual {p2, v0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 227
    .line 228
    .line 229
    move-result-object p2

    .line 230
    new-instance v0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$a;

    .line 231
    .line 232
    move-object v1, p0

    .line 233
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$a;-><init>(Lcom/apple/android/music/replayinapp/ReplayInAppFragment;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;)V

    .line 234
    .line 235
    .line 236
    const p0, -0x5102d56e

    .line 237
    .line 238
    .line 239
    const/4 v1, 0x1

    .line 240
    invoke-static {p0, v1, v0, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 241
    .line 242
    .line 243
    move-result-object p0

    .line 244
    const/16 v0, 0x38

    .line 245
    .line 246
    invoke-static {p2, p0, p1, v0}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 247
    .line 248
    .line 249
    invoke-interface {p1}, Lz0/n;->J()V

    .line 250
    .line 251
    .line 252
    return-void
.end method

.method public final getLockupFactory()LZb/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->c:Lwa/s0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->t1()Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->getSelectedTabStateFlow()LQj/x0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lwa/B0;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    instance-of v1, v0, Lwa/m;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v0, Lwa/m;

    .line 27
    .line 28
    iget v2, v0, Lwa/m;->f:I

    .line 29
    .line 30
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    const/4 v3, 0x1

    .line 39
    invoke-static {v2, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const-string v3, "%02d"

    .line 44
    .line 45
    invoke-static {v1, v3, v2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    new-instance v2, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    iget v0, v0, Lwa/m;->b:I

    .line 55
    .line 56
    invoke-static {v0, v1, v2}, LG8/m;->b(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    instance-of v1, v0, Lwa/Q0;

    .line 62
    .line 63
    if-eqz v1, :cond_2

    .line 64
    .line 65
    check-cast v0, Lwa/Q0;

    .line 66
    .line 67
    iget v0, v0, Lwa/Q0;->b:I

    .line 68
    .line 69
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    goto :goto_0

    .line 74
    :cond_2
    instance-of v0, v0, Lwa/a;

    .line 75
    .line 76
    if-eqz v0, :cond_4

    .line 77
    .line 78
    const-string v0, "all-time"

    .line 79
    .line 80
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    if-eqz p0, :cond_3

    .line 85
    .line 86
    const v1, 0x7f1408a6

    .line 87
    .line 88
    .line 89
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {p0, v1, v0}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    return-object p0

    .line 98
    :cond_3
    :goto_1
    const/4 p0, 0x0

    .line 99
    return-object p0

    .line 100
    :cond_4
    new-instance p0, Lai/n;

    .line 101
    .line 102
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 103
    .line 104
    .line 105
    throw p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Replay"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOptionsMenuLayout()I
    .locals 0

    .line 1
    const p0, 0x7f0f0016

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "Replay"

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->pushPlayActivityFeatureName(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-super {p0, p1, p2, p3}, LYb/f;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Landroid/os/Bundle;",
            ")V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    const-string v2, "entities"

    .line 6
    .line 7
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    move/from16 v5, p1

    .line 11
    .line 12
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 17
    .line 18
    instance-of v3, v2, Lcom/apple/android/music/mediaapi/models/MusicSummariesMilestones;

    .line 19
    .line 20
    if-eqz v3, :cond_a

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    const-string v3, "intent_key_tab_id"

    .line 26
    .line 27
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    move-object v9, v3

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move-object v9, v0

    .line 34
    :goto_0
    if-eqz v1, :cond_1

    .line 35
    .line 36
    const-string v3, "intent_key_selected_year"

    .line 37
    .line 38
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    move-object v10, v3

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move-object v10, v0

    .line 49
    :goto_1
    if-eqz v1, :cond_2

    .line 50
    .line 51
    const-string v3, "intent_key_selected_month"

    .line 52
    .line 53
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    goto :goto_2

    .line 62
    :cond_2
    move-object v3, v0

    .line 63
    :goto_2
    if-nez v3, :cond_3

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_3
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    if-eqz v4, :cond_4

    .line 71
    .line 72
    :goto_3
    move-object v11, v3

    .line 73
    goto :goto_4

    .line 74
    :cond_4
    move-object v11, v0

    .line 75
    :goto_4
    if-eqz v1, :cond_5

    .line 76
    .line 77
    const-string v3, "KEY_RELATIONSHIP_TITLE"

    .line 78
    .line 79
    invoke-virtual {v1, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    goto :goto_5

    .line 84
    :cond_5
    move-object v3, v0

    .line 85
    :goto_5
    if-eqz v1, :cond_6

    .line 86
    .line 87
    const-string v4, "KEY_SHELF_INDEX"

    .line 88
    .line 89
    invoke-virtual {v1, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    goto :goto_6

    .line 94
    :cond_6
    const/4 v1, 0x0

    .line 95
    :goto_6
    invoke-static {v1, v3}, Lcom/apple/android/music/metrics/c;->e(ILjava/lang/String;)Ljava/util/HashMap;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual/range {p0 .. p0}, LYb/i;->getViewController()Lcom/apple/android/music/common/t0;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    iput-object v1, v3, Lcom/apple/android/music/common/r;->e:Ljava/util/Map;

    .line 104
    .line 105
    invoke-virtual/range {p0 .. p0}, LYb/i;->getViewController()Lcom/apple/android/music/common/t0;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v8

    .line 121
    const-string v6, "ShelfItem"

    .line 122
    .line 123
    invoke-virtual/range {v3 .. v8}, Lcom/apple/android/music/common/t0;->y0(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    .line 124
    .line 125
    .line 126
    move-result-object v17

    .line 127
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 128
    .line 129
    .line 130
    move-result-object v12

    .line 131
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v15

    .line 135
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v16

    .line 143
    invoke-virtual/range {p0 .. p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    if-eqz v3, :cond_7

    .line 148
    .line 149
    const v0, 0x7f1406e1

    .line 150
    .line 151
    .line 152
    invoke-virtual {v3, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    :cond_7
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->posterItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 157
    .line 158
    const-string v4, "navigateTo"

    .line 159
    .line 160
    invoke-static {v4, v1}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    if-eqz v0, :cond_8

    .line 165
    .line 166
    const-string v4, "kind"

    .line 167
    .line 168
    invoke-virtual {v1, v4, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    :cond_8
    if-eqz v3, :cond_9

    .line 172
    .line 173
    :goto_7
    move-object v13, v3

    .line 174
    goto :goto_8

    .line 175
    :cond_9
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->shelfItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 176
    .line 177
    goto :goto_7

    .line 178
    :goto_8
    sget-object v14, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 179
    .line 180
    move-object/from16 v18, v1

    .line 181
    .line 182
    invoke-static/range {v12 .. v18}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 183
    .line 184
    .line 185
    invoke-static/range {p0 .. p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MusicSummariesMilestones;

    .line 190
    .line 191
    invoke-static {v0, v2, v9, v10, v11}, Lcom/apple/android/music/replayinapp/q;->d(LO4/w;Lcom/apple/android/music/mediaapi/models/MusicSummariesMilestones;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 192
    .line 193
    .line 194
    return-void

    .line 195
    :cond_a
    invoke-super/range {p0 .. p3}, LYb/i;->onLockupClicked(ILjava/util/List;Landroid/os/Bundle;)V

    .line 196
    .line 197
    .line 198
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 4

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const v1, 0x7f0a09c7

    .line 11
    .line 12
    .line 13
    if-ne v0, v1, :cond_2

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->t1()Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->getSelectedTabStateFlow()LQj/x0;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-interface {p1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lwa/B0;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    if-nez p1, :cond_1

    .line 31
    .line 32
    new-instance p1, Lcom/apple/android/music/ui/modal/a;

    .line 33
    .line 34
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    const v2, 0x7f140891

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move-object v1, v0

    .line 49
    :goto_0
    new-instance v2, LFj/m;

    .line 50
    .line 51
    const/16 v3, 0xf

    .line 52
    .line 53
    invoke-direct {v2, p0, v3}, LFj/m;-><init>(Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    invoke-direct {p1, v1, v0, v2}, Lcom/apple/android/music/ui/modal/a;-><init>(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, p1}, LYb/f;->showAlertDialog(Lcom/apple/android/music/ui/modal/a;)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->u1(Lwa/B0;Lcom/apple/android/music/replayinapp/a;)V

    .line 64
    .line 65
    .line 66
    :goto_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->getMetricPageId()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-static {p1, p0}, Lcom/apple/android/music/metrics/b;->L(Landroid/content/Context;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    const/4 p0, 0x1

    .line 78
    return p0

    .line 79
    :cond_2
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    return p0
.end method

.method public final onPrepareOptionsMenu(Landroid/view/Menu;)V
    .locals 2

    .line 1
    const-string v0, "menu"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x7f0a09c7

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->t1()Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->getTabBarUiStateFlow()LQj/x0;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    instance-of v1, v1, Lcom/apple/android/music/replayinapp/r$c;

    .line 26
    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->t1()Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->getMainContentUiState()LQj/x0;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-interface {v1}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    instance-of v1, v1, Lcom/apple/android/music/replayinapp/b$a;

    .line 42
    .line 43
    if-nez v1, :cond_0

    .line 44
    .line 45
    const/4 v1, 0x1

    .line 46
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const/4 v1, 0x0

    .line 51
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 52
    .line 53
    .line 54
    :goto_0
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onPrepareOptionsMenu(Landroid/view/Menu;)V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->t1()Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->reloadMainContent()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onSubscriptionStatusUpdateEvent(LI7/b;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSubscriptionStatusUpdateEvent(LI7/b;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->t1()Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->reload()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final reloadFromFavoriteUpdateEvent(Lcom/apple/android/music/common/v0;)V
    .locals 1

    .line 1
    const-string v0, "newFavoriteStateItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->t1()Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;->reloadMainContent()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final t1()Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/replayinapp/ReplayInAppViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final u1(Lwa/B0;Lcom/apple/android/music/replayinapp/a;)V
    .locals 10

    .line 1
    new-instance v0, Lcom/apple/android/music/ui/modal/B0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const v2, 0x7f14089f

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v2, "getString(...)"

    .line 15
    .line 16
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    new-instance v2, LSb/w1;

    .line 20
    .line 21
    const/16 v3, 0xe

    .line 22
    .line 23
    invoke-direct {v2, p0, v3}, LSb/w1;-><init>(Ljava/lang/Object;I)V

    .line 24
    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-direct {v0, v1, v3, v2}, Lcom/apple/android/music/ui/modal/a;-><init>(Ljava/lang/String;Ljava/lang/String;Loi/a;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v0}, LYb/f;->showAlertDialog(Lcom/apple/android/music/ui/modal/a;)V

    .line 31
    .line 32
    .line 33
    if-nez p2, :cond_0

    .line 34
    .line 35
    instance-of p2, p1, Lwa/a;

    .line 36
    .line 37
    if-eqz p2, :cond_1

    .line 38
    .line 39
    sget-object p2, Lcom/apple/android/music/replayinapp/a;->Companion:Lcom/apple/android/music/replayinapp/a$a;

    .line 40
    .line 41
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    invoke-static {v3}, Lcom/apple/android/music/replayinapp/a$a;->a(Ljava/lang/String;)Lcom/apple/android/music/replayinapp/a;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    :cond_0
    :goto_0
    move-object v2, p2

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    instance-of p2, p1, Lwa/m;

    .line 51
    .line 52
    if-eqz p2, :cond_2

    .line 53
    .line 54
    sget-object p2, Lcom/apple/android/music/replayinapp/a;->Companion:Lcom/apple/android/music/replayinapp/a$a;

    .line 55
    .line 56
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    invoke-static {v3}, Lcom/apple/android/music/replayinapp/a$a;->b(Ljava/lang/String;)Lcom/apple/android/music/replayinapp/a;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    goto :goto_0

    .line 64
    :cond_2
    sget-object p2, Lcom/apple/android/music/replayinapp/a;->Companion:Lcom/apple/android/music/replayinapp/a$a;

    .line 65
    .line 66
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    const/4 p2, 0x0

    .line 70
    invoke-static {v3, p2}, Lcom/apple/android/music/replayinapp/a$a;->c(Ljava/lang/String;Z)Lcom/apple/android/music/replayinapp/a;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    goto :goto_0

    .line 75
    :goto_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    const-string v0, "requireContext(...)"

    .line 80
    .line 81
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-static {p2}, Lcom/apple/android/music/utils/i;->x(Landroid/content/Context;)Z

    .line 85
    .line 86
    .line 87
    move-result p2

    .line 88
    if-eqz p2, :cond_3

    .line 89
    .line 90
    sget-object p2, Lwa/b;->DARK:Lwa/b;

    .line 91
    .line 92
    :goto_2
    move-object v4, p2

    .line 93
    goto :goto_3

    .line 94
    :cond_3
    sget-object p2, Lwa/b;->LIGHT:Lwa/b;

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :goto_3
    iget-object p2, p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->b:Landroidx/lifecycle/d0;

    .line 98
    .line 99
    invoke-virtual {p2}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    move-object v0, p2

    .line 104
    check-cast v0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;

    .line 105
    .line 106
    invoke-interface {p1}, Lwa/B0;->getId()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    if-nez v2, :cond_4

    .line 111
    .line 112
    return-void

    .line 113
    :cond_4
    invoke-interface {p1}, Lwa/B0;->getYear()I

    .line 114
    .line 115
    .line 116
    move-result v3

    .line 117
    new-instance v6, LI/s0;

    .line 118
    .line 119
    const/16 p1, 0x8

    .line 120
    .line 121
    invoke-direct {v6, p0, p1}, LI/s0;-><init>(Ljava/lang/Object;I)V

    .line 122
    .line 123
    .line 124
    new-instance v7, LI/t0;

    .line 125
    .line 126
    const/16 p1, 0xa

    .line 127
    .line 128
    invoke-direct {v7, p0, p1}, LI/t0;-><init>(Ljava/lang/Object;I)V

    .line 129
    .line 130
    .line 131
    const/4 v9, 0x0

    .line 132
    const/4 v5, 0x0

    .line 133
    const/16 v8, 0x10

    .line 134
    .line 135
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;->downloadShareAsset$default(Lcom/apple/android/music/replayinapp/ReplayShareViewModel;Ljava/lang/String;Lcom/apple/android/music/replayinapp/a;ILwa/b;Ljava/lang/String;Loi/a;Loi/l;ILjava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    return-void
.end method
