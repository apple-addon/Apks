.class public final Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0008\u00b2\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;",
        "LYb/f;",
        "<init>",
        "()V",
        "LO2/e;",
        "preferencesData",
        "",
        "refreshSignal",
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
.field public static final synthetic f:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;

.field public final b:LO4/L;

.field public final c:LBa/N;

.field public final d:LBa/O;

.field public final e:LBa/P;


# direct methods
.method public constructor <init>()V
    .locals 11

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment$a;-><init>(Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment$b;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment$b;-><init>(Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment$a;)V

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
    const-class v2, Lcom/apple/android/music/settings2/model/AudioQualitySettingsViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment$c;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment$c;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment$d;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment$d;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment$e;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment$e;-><init>(Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;->a:Landroidx/lifecycle/d0;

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
    iput-object v1, p0, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;->b:LO4/L;

    .line 64
    .line 65
    new-instance v0, LBa/N;

    .line 66
    .line 67
    const/4 v1, 0x5

    .line 68
    invoke-direct {v0, p0, v1}, LBa/N;-><init>(Ljava/lang/Object;I)V

    .line 69
    .line 70
    .line 71
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;->c:LBa/N;

    .line 72
    .line 73
    new-instance v0, LBa/O;

    .line 74
    .line 75
    const/4 v1, 0x4

    .line 76
    invoke-direct {v0, p0, v1}, LBa/O;-><init>(Ljava/lang/Object;I)V

    .line 77
    .line 78
    .line 79
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;->d:LBa/O;

    .line 80
    .line 81
    new-instance v0, LBa/P;

    .line 82
    .line 83
    const/4 v1, 0x6

    .line 84
    invoke-direct {v0, p0, v1}, LBa/P;-><init>(Ljava/lang/Object;I)V

    .line 85
    .line 86
    .line 87
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;->e:LBa/P;

    .line 88
    .line 89
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 12

    .line 1
    const v1, -0x2728e2d0

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Lcom/apple/android/music/settings2/model/AudioQualitySettingsViewModel;

    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/model/AudioQualitySettingsViewModel;->getPreferencesStateFlow()LQj/x0;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-static {v2, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    check-cast v3, Lcom/apple/android/music/settings2/model/AudioQualitySettingsViewModel;

    .line 28
    .line 29
    invoke-virtual {v3}, Lcom/apple/android/music/settings2/model/AudioQualitySettingsViewModel;->getRefreshSignal()LQj/x0;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    invoke-static {v3, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, LO2/e;

    .line 42
    .line 43
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    check-cast v3, Ljava/lang/Number;

    .line 48
    .line 49
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    const v5, -0x19d5933d

    .line 54
    .line 55
    .line 56
    invoke-interface {p1, v5}, Lz0/n;->P(I)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p1, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    invoke-interface {p1, v3}, Lz0/n;->e(I)Z

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    or-int/2addr v3, v4

    .line 68
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    if-nez v3, :cond_0

    .line 73
    .line 74
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 75
    .line 76
    if-ne v4, v3, :cond_1

    .line 77
    .line 78
    :cond_0
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    check-cast v3, Lcom/apple/android/music/settings2/model/AudioQualitySettingsViewModel;

    .line 83
    .line 84
    iget-object v4, p0, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;->d:LBa/O;

    .line 85
    .line 86
    iget-object v5, p0, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;->e:LBa/P;

    .line 87
    .line 88
    iget-object v0, p0, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;->c:LBa/N;

    .line 89
    .line 90
    invoke-virtual {v3, v0, v4, v5}, Lcom/apple/android/music/settings2/model/AudioQualitySettingsViewModel;->getPreferenceItems(Loi/a;Loi/a;Loi/a;)Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    invoke-interface {p1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    :cond_1
    move-object v0, v4

    .line 98
    check-cast v0, Ljava/util/List;

    .line 99
    .line 100
    invoke-interface {p1}, Lz0/n;->J()V

    .line 101
    .line 102
    .line 103
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    move-object v3, v2

    .line 108
    check-cast v3, LO2/e;

    .line 109
    .line 110
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    check-cast v1, Lcom/apple/android/music/settings2/model/AudioQualitySettingsViewModel;

    .line 115
    .line 116
    invoke-virtual {v1}, Lcom/apple/android/music/settings2/model/AudioQualitySettingsViewModel;->getSettingsManager()Lja/E0;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    const v2, 0x7f140949

    .line 121
    .line 122
    .line 123
    invoke-static {p1, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    const/4 v7, 0x0

    .line 128
    const/4 v8, 0x0

    .line 129
    const/4 v2, 0x0

    .line 130
    const/4 v5, 0x0

    .line 131
    const/4 v6, 0x0

    .line 132
    const/4 v10, 0x0

    .line 133
    const/16 v11, 0x1e4

    .line 134
    .line 135
    move-object v9, p1

    .line 136
    invoke-static/range {v0 .. v11}, LSb/o2;->a(Ljava/util/List;Lja/E0;LO0/i;LO2/e;Ljava/lang/String;FLjava/util/List;LH0/h;LH0/h;Lz0/n;II)V

    .line 137
    .line 138
    .line 139
    invoke-interface {p1}, Lz0/n;->J()V

    .line 140
    .line 141
    .line 142
    return-void
.end method

.method public final onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/apple/android/music/settings2/model/AudioQualitySettingsViewModel;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/model/AudioQualitySettingsViewModel;->onScreenStarted()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final s1(Lcom/apple/android/music/settings2/model/a;)V
    .locals 6

    .line 1
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v1, Lkotlin/Pair;

    .line 10
    .line 11
    const-string v2, "audio_type"

    .line 12
    .line 13
    invoke-direct {v1, v2, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    filled-new-array {v1}, [Lkotlin/Pair;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-static {p1}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    iget-object v3, p0, Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;->b:LO4/L;

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    const v1, 0x7f0a09b6

    .line 28
    .line 29
    .line 30
    const/16 v5, 0x8

    .line 31
    .line 32
    invoke-static/range {v0 .. v5}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
