.class public final Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0010\u00b2\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\t\u001a\u0004\u0018\u00010\u00088\nX\u008a\u0084\u0002\u00b2\u0006\u0014\u0010\u000c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u000e\u001a\u00020\r8\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u000f\u001a\u00020\u00068\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;",
        "LYb/f;",
        "<init>",
        "()V",
        "LO2/e;",
        "preferencesData",
        "",
        "isLoggedIn",
        "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;",
        "socialProfile",
        "",
        "LS9/e;",
        "linkedApps",
        "LSa/f0;",
        "subscriptionOfferState",
        "isSignOutDialogOpen",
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
.field public static final synthetic U:I


# instance fields
.field public final H:LFj/m;

.field public final L:LFj/n;

.field public final M:LD0/b;

.field public final Q:LSb/w1;

.field public final T:LI/s0;

.field public final a:Landroidx/lifecycle/d0;

.field public final b:LO4/L;

.field public final c:LN5/S;

.field public final d:LN5/Y;

.field public final e:LI/x0;

.field public final f:Lb7/a;

.field public final g:LCk/h0;

.field public final h:LQ9/f;

.field public final j:LX8/t;

.field public final k:LYb/a;

.field public final l:LN5/P;

.field public final x:LN5/Q;

.field public final y:LN5/T;


# direct methods
.method public constructor <init>()V
    .locals 11

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$d;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$d;-><init>(Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$e;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$e;-><init>(Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$d;)V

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
    const-class v2, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$f;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$f;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$g;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$g;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$h;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$h;-><init>(Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    new-instance v1, LO4/L;

    .line 50
    .line 51
    const/4 v5, 0x0

    .line 52
    const/4 v6, 0x0

    .line 53
    const/4 v2, 0x1

    .line 54
    const/4 v3, 0x0

    .line 55
    const/4 v4, -0x1

    .line 56
    move v7, v4

    .line 57
    move v8, v4

    .line 58
    move v9, v4

    .line 59
    move v10, v4

    .line 60
    invoke-direct/range {v1 .. v10}, LO4/L;-><init>(ZZIZZIIII)V

    .line 61
    .line 62
    .line 63
    iput-object v1, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->b:LO4/L;

    .line 64
    .line 65
    new-instance v0, LN5/S;

    .line 66
    .line 67
    const/4 v1, 0x6

    .line 68
    invoke-direct {v0, p0, v1}, LN5/S;-><init>(Ljava/lang/Object;I)V

    .line 69
    .line 70
    .line 71
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->c:LN5/S;

    .line 72
    .line 73
    new-instance v0, LN5/Y;

    .line 74
    .line 75
    const/4 v1, 0x3

    .line 76
    invoke-direct {v0, p0, v1}, LN5/Y;-><init>(Ljava/lang/Object;I)V

    .line 77
    .line 78
    .line 79
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->d:LN5/Y;

    .line 80
    .line 81
    new-instance v0, LI/x0;

    .line 82
    .line 83
    const/4 v1, 0x5

    .line 84
    invoke-direct {v0, p0, v1}, LI/x0;-><init>(Ljava/lang/Object;I)V

    .line 85
    .line 86
    .line 87
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->e:LI/x0;

    .line 88
    .line 89
    new-instance v0, Lb7/a;

    .line 90
    .line 91
    const/4 v1, 0x4

    .line 92
    invoke-direct {v0, p0, v1}, Lb7/a;-><init>(Ljava/lang/Object;I)V

    .line 93
    .line 94
    .line 95
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->f:Lb7/a;

    .line 96
    .line 97
    new-instance v0, LCk/h0;

    .line 98
    .line 99
    const/16 v1, 0x8

    .line 100
    .line 101
    invoke-direct {v0, p0, v1}, LCk/h0;-><init>(Ljava/lang/Object;I)V

    .line 102
    .line 103
    .line 104
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->g:LCk/h0;

    .line 105
    .line 106
    new-instance v0, LQ9/f;

    .line 107
    .line 108
    const/4 v1, 0x7

    .line 109
    invoke-direct {v0, p0, v1}, LQ9/f;-><init>(Ljava/lang/Object;I)V

    .line 110
    .line 111
    .line 112
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->h:LQ9/f;

    .line 113
    .line 114
    new-instance v0, LX8/t;

    .line 115
    .line 116
    const/4 v1, 0x4

    .line 117
    invoke-direct {v0, p0, v1}, LX8/t;-><init>(Ljava/lang/Object;I)V

    .line 118
    .line 119
    .line 120
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->j:LX8/t;

    .line 121
    .line 122
    new-instance v0, LYb/a;

    .line 123
    .line 124
    const/4 v1, 0x2

    .line 125
    invoke-direct {v0, p0, v1}, LYb/a;-><init>(Ljava/lang/Object;I)V

    .line 126
    .line 127
    .line 128
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->k:LYb/a;

    .line 129
    .line 130
    new-instance v0, LN5/P;

    .line 131
    .line 132
    const/4 v1, 0x7

    .line 133
    invoke-direct {v0, p0, v1}, LN5/P;-><init>(Ljava/lang/Object;I)V

    .line 134
    .line 135
    .line 136
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->l:LN5/P;

    .line 137
    .line 138
    new-instance v0, LN5/Q;

    .line 139
    .line 140
    const/4 v1, 0x6

    .line 141
    invoke-direct {v0, p0, v1}, LN5/Q;-><init>(Ljava/lang/Object;I)V

    .line 142
    .line 143
    .line 144
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->x:LN5/Q;

    .line 145
    .line 146
    new-instance v0, LN5/T;

    .line 147
    .line 148
    const/4 v1, 0x7

    .line 149
    invoke-direct {v0, p0, v1}, LN5/T;-><init>(Ljava/lang/Object;I)V

    .line 150
    .line 151
    .line 152
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->y:LN5/T;

    .line 153
    .line 154
    new-instance v0, LFj/m;

    .line 155
    .line 156
    const/16 v1, 0x8

    .line 157
    .line 158
    invoke-direct {v0, p0, v1}, LFj/m;-><init>(Ljava/lang/Object;I)V

    .line 159
    .line 160
    .line 161
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->H:LFj/m;

    .line 162
    .line 163
    new-instance v0, LFj/n;

    .line 164
    .line 165
    const/4 v1, 0x7

    .line 166
    invoke-direct {v0, p0, v1}, LFj/n;-><init>(Ljava/lang/Object;I)V

    .line 167
    .line 168
    .line 169
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->L:LFj/n;

    .line 170
    .line 171
    new-instance v0, LD0/b;

    .line 172
    .line 173
    const/4 v1, 0x6

    .line 174
    invoke-direct {v0, p0, v1}, LD0/b;-><init>(Ljava/lang/Object;I)V

    .line 175
    .line 176
    .line 177
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->M:LD0/b;

    .line 178
    .line 179
    new-instance v0, LSb/w1;

    .line 180
    .line 181
    invoke-direct {v0, p0, v1}, LSb/w1;-><init>(Ljava/lang/Object;I)V

    .line 182
    .line 183
    .line 184
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->Q:LSb/w1;

    .line 185
    .line 186
    new-instance v0, LI/s0;

    .line 187
    .line 188
    invoke-direct {v0, p0, v1}, LI/s0;-><init>(Ljava/lang/Object;I)V

    .line 189
    .line 190
    .line 191
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->T:LI/s0;

    .line 192
    .line 193
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    const v1, -0x2eb88c3c

    .line 6
    .line 7
    .line 8
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getPreferencesStateFlow()LQj/x0;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v1, v6}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->isLoggedIn()LQj/x0;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-static {v2, v6}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v3}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getSocialProfile()LQj/x0;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-static {v3, v6}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v4}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getMusicSDKAccessList()LQj/x0;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-static {v4, v6}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-virtual {v5}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getSubscriptionOfferState()LQj/x0;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    invoke-static {v5, v6}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 72
    .line 73
    .line 74
    move-result-object v7

    .line 75
    invoke-virtual {v7}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->isSignOutDialogOpen()LQj/x0;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    invoke-static {v7, v6}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 80
    .line 81
    .line 82
    move-result-object v13

    .line 83
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    check-cast v2, Ljava/lang/Boolean;

    .line 88
    .line 89
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    check-cast v7, LO2/e;

    .line 98
    .line 99
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v4

    .line 103
    check-cast v4, Ljava/util/List;

    .line 104
    .line 105
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    check-cast v3, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 110
    .line 111
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    check-cast v5, LSa/f0;

    .line 116
    .line 117
    const v8, 0x57f9e996

    .line 118
    .line 119
    .line 120
    invoke-interface {v6, v8}, Lz0/n;->P(I)V

    .line 121
    .line 122
    .line 123
    invoke-interface {v6, v2}, Lz0/n;->c(Z)Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    invoke-interface {v6, v7}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v7

    .line 131
    or-int/2addr v2, v7

    .line 132
    invoke-interface {v6, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v4

    .line 136
    or-int/2addr v2, v4

    .line 137
    invoke-interface {v6, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    or-int/2addr v2, v3

    .line 142
    invoke-interface {v6, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v3

    .line 146
    or-int/2addr v2, v3

    .line 147
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 152
    .line 153
    if-nez v2, :cond_1

    .line 154
    .line 155
    if-ne v3, v14, :cond_0

    .line 156
    .line 157
    goto :goto_0

    .line 158
    :cond_0
    move-object/from16 p2, v1

    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_1
    :goto_0
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 162
    .line 163
    .line 164
    move-result-object v15

    .line 165
    iget-object v2, v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->Q:LSb/w1;

    .line 166
    .line 167
    iget-object v3, v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->T:LI/s0;

    .line 168
    .line 169
    iget-object v4, v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->c:LN5/S;

    .line 170
    .line 171
    iget-object v5, v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->d:LN5/Y;

    .line 172
    .line 173
    iget-object v7, v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->e:LI/x0;

    .line 174
    .line 175
    iget-object v8, v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->f:Lb7/a;

    .line 176
    .line 177
    iget-object v9, v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->g:LCk/h0;

    .line 178
    .line 179
    iget-object v10, v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->h:LQ9/f;

    .line 180
    .line 181
    iget-object v11, v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->j:LX8/t;

    .line 182
    .line 183
    iget-object v12, v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->k:LYb/a;

    .line 184
    .line 185
    move-object/from16 p2, v1

    .line 186
    .line 187
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->l:LN5/P;

    .line 188
    .line 189
    move-object/from16 v24, v1

    .line 190
    .line 191
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->x:LN5/Q;

    .line 192
    .line 193
    move-object/from16 v25, v1

    .line 194
    .line 195
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->y:LN5/T;

    .line 196
    .line 197
    move-object/from16 v26, v1

    .line 198
    .line 199
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->H:LFj/m;

    .line 200
    .line 201
    move-object/from16 v27, v1

    .line 202
    .line 203
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->L:LFj/n;

    .line 204
    .line 205
    move-object/from16 v28, v1

    .line 206
    .line 207
    iget-object v1, v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->M:LD0/b;

    .line 208
    .line 209
    move-object/from16 v29, v1

    .line 210
    .line 211
    move-object/from16 v30, v2

    .line 212
    .line 213
    move-object/from16 v31, v3

    .line 214
    .line 215
    move-object/from16 v16, v4

    .line 216
    .line 217
    move-object/from16 v17, v5

    .line 218
    .line 219
    move-object/from16 v18, v7

    .line 220
    .line 221
    move-object/from16 v19, v8

    .line 222
    .line 223
    move-object/from16 v20, v9

    .line 224
    .line 225
    move-object/from16 v21, v10

    .line 226
    .line 227
    move-object/from16 v22, v11

    .line 228
    .line 229
    move-object/from16 v23, v12

    .line 230
    .line 231
    invoke-virtual/range {v15 .. v31}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getPreferenceItems(Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;)Ljava/util/List;

    .line 232
    .line 233
    .line 234
    move-result-object v3

    .line 235
    invoke-interface {v6, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 236
    .line 237
    .line 238
    :goto_1
    move-object v1, v3

    .line 239
    check-cast v1, Ljava/util/List;

    .line 240
    .line 241
    invoke-interface {v6}, Lz0/n;->J()V

    .line 242
    .line 243
    .line 244
    invoke-interface/range {p2 .. p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object v2

    .line 248
    move-object v4, v2

    .line 249
    check-cast v4, LO2/e;

    .line 250
    .line 251
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->getSettingsManager()Lja/E0;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    const v3, 0x7f140135

    .line 260
    .line 261
    .line 262
    invoke-static {v6, v3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v5

    .line 266
    const/4 v8, 0x0

    .line 267
    const/4 v9, 0x0

    .line 268
    const/4 v3, 0x0

    .line 269
    const/4 v6, 0x0

    .line 270
    const/4 v7, 0x0

    .line 271
    const/4 v11, 0x0

    .line 272
    const/16 v12, 0x1e4

    .line 273
    .line 274
    move-object/from16 v10, p1

    .line 275
    .line 276
    invoke-static/range {v1 .. v12}, LSb/o2;->a(Ljava/util/List;Lja/E0;LO0/i;LO2/e;Ljava/lang/String;FLjava/util/List;LH0/h;LH0/h;Lz0/n;II)V

    .line 277
    .line 278
    .line 279
    move-object v6, v10

    .line 280
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    check-cast v1, Ljava/lang/Boolean;

    .line 285
    .line 286
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 287
    .line 288
    .line 289
    move-result v1

    .line 290
    if-eqz v1, :cond_4

    .line 291
    .line 292
    const v1, 0x57faacef

    .line 293
    .line 294
    .line 295
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 296
    .line 297
    .line 298
    invoke-interface {v6, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    if-nez v1, :cond_2

    .line 307
    .line 308
    if-ne v2, v14, :cond_3

    .line 309
    .line 310
    :cond_2
    new-instance v2, LI/Q;

    .line 311
    .line 312
    const/4 v1, 0x6

    .line 313
    invoke-direct {v2, v0, v1}, LI/Q;-><init>(Ljava/lang/Object;I)V

    .line 314
    .line 315
    .line 316
    invoke-interface {v6, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 317
    .line 318
    .line 319
    :cond_3
    check-cast v2, Loi/a;

    .line 320
    .line 321
    invoke-interface {v6}, Lz0/n;->J()V

    .line 322
    .line 323
    .line 324
    new-instance v1, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$a;

    .line 325
    .line 326
    invoke-direct {v1, v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$a;-><init>(Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;)V

    .line 327
    .line 328
    .line 329
    const v3, -0x5a79c08f

    .line 330
    .line 331
    .line 332
    const/4 v4, 0x1

    .line 333
    invoke-static {v3, v4, v1, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 334
    .line 335
    .line 336
    move-result-object v1

    .line 337
    new-instance v3, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$b;

    .line 338
    .line 339
    invoke-direct {v3, v0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment$b;-><init>(Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;)V

    .line 340
    .line 341
    .line 342
    const v0, 0x3ebad02f

    .line 343
    .line 344
    .line 345
    invoke-static {v0, v4, v3, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 346
    .line 347
    .line 348
    move-result-object v3

    .line 349
    sget-object v4, Lcom/apple/android/music/settings2/fragment/n;->a:LH0/h;

    .line 350
    .line 351
    sget-object v5, Lcom/apple/android/music/settings2/fragment/n;->b:LH0/h;

    .line 352
    .line 353
    const/4 v8, 0x4

    .line 354
    move-object v0, v2

    .line 355
    const/4 v2, 0x0

    .line 356
    const v7, 0x36c30

    .line 357
    .line 358
    .line 359
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/ui/modal/p;->a(Loi/a;LH0/h;LO0/i;LH0/h;LH0/h;LH0/h;Lz0/n;II)V

    .line 360
    .line 361
    .line 362
    :cond_4
    invoke-interface/range {p1 .. p1}, Lz0/n;->J()V

    .line 363
    .line 364
    .line 365
    return-void
.end method

.method public final onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->s1()Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;->loadInitialDataIfNeeded()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final s1()Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/settings2/model/AccountSettingsViewModel;

    .line 8
    .line 9
    return-object p0
.end method
