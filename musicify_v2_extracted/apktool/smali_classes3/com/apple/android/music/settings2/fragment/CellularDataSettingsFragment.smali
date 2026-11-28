.class public final Lcom/apple/android/music/settings2/fragment/CellularDataSettingsFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/fragment/CellularDataSettingsFragment;",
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
    new-instance v0, Lcom/apple/android/music/settings2/fragment/CellularDataSettingsFragment$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/settings2/fragment/CellularDataSettingsFragment$a;-><init>(Lcom/apple/android/music/settings2/fragment/CellularDataSettingsFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/settings2/fragment/CellularDataSettingsFragment$b;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/CellularDataSettingsFragment$b;-><init>(Lcom/apple/android/music/settings2/fragment/CellularDataSettingsFragment$a;)V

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
    const-class v2, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/settings2/fragment/CellularDataSettingsFragment$c;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/CellularDataSettingsFragment$c;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/settings2/fragment/CellularDataSettingsFragment$d;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/settings2/fragment/CellularDataSettingsFragment$d;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/settings2/fragment/CellularDataSettingsFragment$e;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/settings2/fragment/CellularDataSettingsFragment$e;-><init>(Lcom/apple/android/music/settings2/fragment/CellularDataSettingsFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/CellularDataSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 12

    .line 1
    const v0, 0x7f4055d0

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/settings2/fragment/CellularDataSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;->getState()LQj/x0;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v1, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;

    .line 28
    .line 29
    const v2, -0x188b9eda

    .line 30
    .line 31
    .line 32
    invoke-interface {p1, v2}, Lz0/n;->P(I)V

    .line 33
    .line 34
    .line 35
    if-nez v1, :cond_0

    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    const/4 v1, 0x0

    .line 39
    const/4 v2, 0x0

    .line 40
    invoke-static {v1, p1, v2, v0}, LSb/E1;->b(LO0/i;Lz0/n;II)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p1}, Lz0/n;->J()V

    .line 44
    .line 45
    .line 46
    invoke-interface {p1}, Lz0/n;->J()V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    invoke-interface {p1}, Lz0/n;->J()V

    .line 51
    .line 52
    .line 53
    const v2, -0x188b79ae

    .line 54
    .line 55
    .line 56
    invoke-interface {p1, v2}, Lz0/n;->P(I)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p1, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    if-nez v2, :cond_1

    .line 68
    .line 69
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 70
    .line 71
    if-ne v3, v2, :cond_2

    .line 72
    .line 73
    :cond_1
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    check-cast v2, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;

    .line 78
    .line 79
    invoke-virtual {v2, v1}, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;->getPreferenceItems(Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;)Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    invoke-interface {p1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_2
    check-cast v3, Ljava/util/List;

    .line 87
    .line 88
    invoke-interface {p1}, Lz0/n;->J()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;

    .line 96
    .line 97
    invoke-virtual {v0}, Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;->getSettingsManager()Lja/E0;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    const v0, 0x7f14091c

    .line 102
    .line 103
    .line 104
    invoke-static {p1, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    const/4 v7, 0x0

    .line 109
    const/4 v8, 0x0

    .line 110
    const/4 v2, 0x0

    .line 111
    move-object v0, v3

    .line 112
    const/4 v3, 0x0

    .line 113
    const/4 v5, 0x0

    .line 114
    const/4 v6, 0x0

    .line 115
    const/4 v10, 0x0

    .line 116
    const/16 v11, 0x1ec

    .line 117
    .line 118
    move-object v9, p1

    .line 119
    invoke-static/range {v0 .. v11}, LSb/o2;->a(Ljava/util/List;Lja/E0;LO0/i;LO2/e;Ljava/lang/String;FLjava/util/List;LH0/h;LH0/h;Lz0/n;II)V

    .line 120
    .line 121
    .line 122
    invoke-interface {p1}, Lz0/n;->J()V

    .line 123
    .line 124
    .line 125
    return-void
.end method
