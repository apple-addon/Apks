.class public final Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;",
        "LYb/f;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;",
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
.field public static final synthetic e:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;

.field public final b:Landroidx/lifecycle/d0;

.field public final c:LBa/i;

.field public final d:LS/g0;


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, LYb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment$d;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment$d;-><init>(Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment$e;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment$e;-><init>(Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment$d;)V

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
    const-class v2, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    new-instance v3, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment$f;

    .line 29
    .line 30
    invoke-direct {v3, v0}, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment$f;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v4, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment$g;

    .line 34
    .line 35
    invoke-direct {v4, v0}, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment$g;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v5, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment$h;

    .line 39
    .line 40
    invoke-direct {v5, p0, v0}, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment$h;-><init>(Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v2, v3, v4, v5}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    const-class v0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 50
    .line 51
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    new-instance v1, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment$a;

    .line 56
    .line 57
    invoke-direct {v1, p0}, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment$a;-><init>(Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;)V

    .line 58
    .line 59
    .line 60
    new-instance v2, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment$b;

    .line 61
    .line 62
    invoke-direct {v2, p0}, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment$b;-><init>(Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;)V

    .line 63
    .line 64
    .line 65
    new-instance v3, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment$c;

    .line 66
    .line 67
    invoke-direct {v3, p0}, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment$c;-><init>(Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;->b:Landroidx/lifecycle/d0;

    .line 75
    .line 76
    new-instance v0, LBa/i;

    .line 77
    .line 78
    const/4 v1, 0x5

    .line 79
    invoke-direct {v0, p0, v1}, LBa/i;-><init>(Ljava/lang/Object;I)V

    .line 80
    .line 81
    .line 82
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;->c:LBa/i;

    .line 83
    .line 84
    new-instance v0, LS/g0;

    .line 85
    .line 86
    const/4 v1, 0x4

    .line 87
    invoke-direct {v0, p0, v1}, LS/g0;-><init>(Ljava/lang/Object;I)V

    .line 88
    .line 89
    .line 90
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;->d:LS/g0;

    .line 91
    .line 92
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 12

    .line 1
    const v1, 0x6e33dd70

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;

    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->getState()LQj/x0;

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
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$e;

    .line 28
    .line 29
    const v3, 0x561cf3ab

    .line 30
    .line 31
    .line 32
    invoke-interface {p1, v3}, Lz0/n;->P(I)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p1, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    if-nez v2, :cond_0

    .line 44
    .line 45
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 46
    .line 47
    if-ne v3, v2, :cond_1

    .line 48
    .line 49
    :cond_0
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;

    .line 54
    .line 55
    iget-object v3, p0, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;->c:LBa/i;

    .line 56
    .line 57
    iget-object v0, p0, Lcom/apple/android/music/settings2/fragment/RestrictionsSettingsFragment;->d:LS/g0;

    .line 58
    .line 59
    invoke-virtual {v2, v3, v0}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->getPreferenceItems(Loi/a;Loi/l;)Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-interface {p1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    move-object v0, v3

    .line 67
    check-cast v0, Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {p1}, Lz0/n;->J()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;

    .line 77
    .line 78
    invoke-virtual {v1}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;->getSettingsManager()Lja/E0;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    const v2, 0x7f14094b

    .line 83
    .line 84
    .line 85
    invoke-static {p1, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    const/4 v7, 0x0

    .line 90
    const/4 v8, 0x0

    .line 91
    const/4 v2, 0x0

    .line 92
    const/4 v3, 0x0

    .line 93
    const/4 v5, 0x0

    .line 94
    const/4 v6, 0x0

    .line 95
    const/4 v10, 0x0

    .line 96
    const/16 v11, 0x1ec

    .line 97
    .line 98
    move-object v9, p1

    .line 99
    invoke-static/range {v0 .. v11}, LSb/o2;->a(Ljava/util/List;Lja/E0;LO0/i;LO2/e;Ljava/lang/String;FLjava/util/List;LH0/h;LH0/h;Lz0/n;II)V

    .line 100
    .line 101
    .line 102
    invoke-interface {p1}, Lz0/n;->J()V

    .line 103
    .line 104
    .line 105
    return-void
.end method
