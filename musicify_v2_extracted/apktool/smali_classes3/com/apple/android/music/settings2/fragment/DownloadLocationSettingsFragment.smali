.class public final Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment;",
        "LYb/f;",
        "<init>",
        "()V",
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
.field public static final synthetic b:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment$c;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment$c;-><init>(Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment$d;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment$d;-><init>(Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment$c;)V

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
    const-class v2, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment$e;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment$e;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment$f;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment$f;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment$g;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment$g;-><init>(Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    const v1, -0x387eb350    # -66201.375f

    .line 6
    .line 7
    .line 8
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    iget-object v13, v0, Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 12
    .line 13
    invoke-virtual {v13}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;

    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->getState()LQj/x0;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v1, v6}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    move-object v14, v1

    .line 32
    check-cast v14, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;

    .line 33
    .line 34
    const v1, -0x7ae17411

    .line 35
    .line 36
    .line 37
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 38
    .line 39
    .line 40
    const/4 v15, 0x1

    .line 41
    if-nez v14, :cond_0

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    const/4 v1, 0x0

    .line 45
    invoke-static {v0, v6, v1, v15}, LSb/E1;->b(LO0/i;Lz0/n;II)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v6}, Lz0/n;->J()V

    .line 49
    .line 50
    .line 51
    invoke-interface {v6}, Lz0/n;->J()V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    invoke-interface {v6}, Lz0/n;->J()V

    .line 56
    .line 57
    .line 58
    const v1, -0x7ae14ee5

    .line 59
    .line 60
    .line 61
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 62
    .line 63
    .line 64
    invoke-interface {v6, v14}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 73
    .line 74
    if-nez v1, :cond_1

    .line 75
    .line 76
    if-ne v2, v3, :cond_2

    .line 77
    .line 78
    :cond_1
    invoke-virtual {v13}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    check-cast v1, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;

    .line 83
    .line 84
    invoke-virtual {v1, v14}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->getPreferenceItems(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;)Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-interface {v6, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    :cond_2
    move-object v1, v2

    .line 92
    check-cast v1, Ljava/util/List;

    .line 93
    .line 94
    invoke-interface {v6}, Lz0/n;->J()V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v13}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    check-cast v2, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;

    .line 102
    .line 103
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->getSettingsManager()Lja/E0;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    const v4, 0x7f14048a

    .line 108
    .line 109
    .line 110
    invoke-static {v6, v4}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    const/4 v8, 0x0

    .line 115
    const/4 v9, 0x0

    .line 116
    move-object v4, v3

    .line 117
    const/4 v3, 0x0

    .line 118
    move-object v7, v4

    .line 119
    const/4 v4, 0x0

    .line 120
    const/4 v6, 0x0

    .line 121
    move-object v10, v7

    .line 122
    const/4 v7, 0x0

    .line 123
    const/4 v11, 0x0

    .line 124
    const/16 v12, 0x1ec

    .line 125
    .line 126
    move-object v15, v10

    .line 127
    move-object/from16 v10, p1

    .line 128
    .line 129
    invoke-static/range {v1 .. v12}, LSb/o2;->a(Ljava/util/List;Lja/E0;LO0/i;LO2/e;Ljava/lang/String;FLjava/util/List;LH0/h;LH0/h;Lz0/n;II)V

    .line 130
    .line 131
    .line 132
    move-object v6, v10

    .line 133
    iget-boolean v1, v14, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;->d:Z

    .line 134
    .line 135
    if-eqz v1, :cond_5

    .line 136
    .line 137
    invoke-virtual {v13}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    move-object v9, v1

    .line 142
    check-cast v9, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;

    .line 143
    .line 144
    const v1, -0x7ae115b0

    .line 145
    .line 146
    .line 147
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 148
    .line 149
    .line 150
    invoke-interface {v6, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    if-nez v1, :cond_3

    .line 159
    .line 160
    if-ne v2, v15, :cond_4

    .line 161
    .line 162
    :cond_3
    new-instance v7, Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment$a;

    .line 163
    .line 164
    const-string v12, "onDownloadInProgressDialogDismissed()V"

    .line 165
    .line 166
    const/4 v13, 0x0

    .line 167
    const/4 v8, 0x0

    .line 168
    const-class v10, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;

    .line 169
    .line 170
    const-string v11, "onDownloadInProgressDialogDismissed"

    .line 171
    .line 172
    invoke-direct/range {v7 .. v13}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 173
    .line 174
    .line 175
    invoke-interface {v6, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    move-object v2, v7

    .line 179
    :cond_4
    check-cast v2, Lvi/g;

    .line 180
    .line 181
    invoke-interface {v6}, Lz0/n;->J()V

    .line 182
    .line 183
    .line 184
    check-cast v2, Loi/a;

    .line 185
    .line 186
    new-instance v1, Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment$b;

    .line 187
    .line 188
    invoke-direct {v1, v0}, Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment$b;-><init>(Lcom/apple/android/music/settings2/fragment/DownloadLocationSettingsFragment;)V

    .line 189
    .line 190
    .line 191
    const v0, 0x116250c6

    .line 192
    .line 193
    .line 194
    const/4 v3, 0x1

    .line 195
    invoke-static {v0, v3, v1, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    sget-object v4, Lcom/apple/android/music/settings2/fragment/r;->a:LH0/h;

    .line 200
    .line 201
    sget-object v5, Lcom/apple/android/music/settings2/fragment/r;->b:LH0/h;

    .line 202
    .line 203
    move-object v0, v2

    .line 204
    const/4 v2, 0x0

    .line 205
    const/4 v3, 0x0

    .line 206
    const v7, 0x36030

    .line 207
    .line 208
    .line 209
    const/16 v8, 0xc

    .line 210
    .line 211
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/ui/modal/p;->a(Loi/a;LH0/h;LO0/i;LH0/h;LH0/h;LH0/h;Lz0/n;II)V

    .line 212
    .line 213
    .line 214
    :cond_5
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 215
    .line 216
    .line 217
    return-void
.end method
