.class public final Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0008\u00b2\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment;",
        "LYb/f;",
        "<init>",
        "()V",
        "LO2/e;",
        "preferencesData",
        "Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;",
        "notificationsState",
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

.field public final b:LF7/j;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment$a;-><init>(Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment$b;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment$b;-><init>(Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment$a;)V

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
    const-class v2, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment$c;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment$c;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment$d;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment$d;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment$e;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment$e;-><init>(Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    new-instance v0, LF7/j;

    .line 50
    .line 51
    const/4 v1, 0x7

    .line 52
    invoke-direct {v0, p0, v1}, LF7/j;-><init>(Ljava/lang/Object;I)V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment;->b:LF7/j;

    .line 56
    .line 57
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 12

    .line 1
    const v1, -0xf8394b2

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;

    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->getPreferencesStateFlow()LQj/x0;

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
    check-cast v3, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;

    .line 28
    .line 29
    invoke-virtual {v3}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->getState()LQj/x0;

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
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;

    .line 42
    .line 43
    const v4, -0x7286216a

    .line 44
    .line 45
    .line 46
    invoke-interface {p1, v4}, Lz0/n;->P(I)V

    .line 47
    .line 48
    .line 49
    invoke-interface {p1, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    if-nez v3, :cond_0

    .line 58
    .line 59
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 60
    .line 61
    if-ne v4, v3, :cond_1

    .line 62
    .line 63
    :cond_0
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    check-cast v3, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;

    .line 68
    .line 69
    iget-object v0, p0, Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment;->b:LF7/j;

    .line 70
    .line 71
    invoke-virtual {v3, v0}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->getPreferenceItems(Loi/a;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-interface {p1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    :cond_1
    move-object v0, v4

    .line 79
    check-cast v0, Ljava/util/List;

    .line 80
    .line 81
    invoke-interface {p1}, Lz0/n;->J()V

    .line 82
    .line 83
    .line 84
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    move-object v3, v2

    .line 89
    check-cast v3, LO2/e;

    .line 90
    .line 91
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    check-cast v1, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;

    .line 96
    .line 97
    invoke-virtual {v1}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->getSettingsManager()Lja/E0;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    const v2, 0x7f140138

    .line 102
    .line 103
    .line 104
    invoke-static {p1, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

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
    const/4 v5, 0x0

    .line 112
    const/4 v6, 0x0

    .line 113
    const/4 v10, 0x0

    .line 114
    const/16 v11, 0x1e4

    .line 115
    .line 116
    move-object v9, p1

    .line 117
    invoke-static/range {v0 .. v11}, LSb/o2;->a(Ljava/util/List;Lja/E0;LO0/i;LO2/e;Ljava/lang/String;FLjava/util/List;LH0/h;LH0/h;Lz0/n;II)V

    .line 118
    .line 119
    .line 120
    invoke-interface {p1}, Lz0/n;->J()V

    .line 121
    .line 122
    .line 123
    return-void
.end method

.method public final onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/NotificationsSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;->loadOnStart()V

    .line 13
    .line 14
    .line 15
    return-void
.end method
