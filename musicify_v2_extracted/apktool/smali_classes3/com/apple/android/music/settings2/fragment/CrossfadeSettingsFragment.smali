.class public final Lcom/apple/android/music/settings2/fragment/CrossfadeSettingsFragment;
.super LYb/f;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/settings2/fragment/CrossfadeSettingsFragment;",
        "LYb/f;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;",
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
    new-instance v0, Lcom/apple/android/music/settings2/fragment/CrossfadeSettingsFragment$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/settings2/fragment/CrossfadeSettingsFragment$a;-><init>(Lcom/apple/android/music/settings2/fragment/CrossfadeSettingsFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/settings2/fragment/CrossfadeSettingsFragment$b;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/CrossfadeSettingsFragment$b;-><init>(Lcom/apple/android/music/settings2/fragment/CrossfadeSettingsFragment$a;)V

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
    const-class v2, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/settings2/fragment/CrossfadeSettingsFragment$c;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/settings2/fragment/CrossfadeSettingsFragment$c;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/settings2/fragment/CrossfadeSettingsFragment$d;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/settings2/fragment/CrossfadeSettingsFragment$d;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/settings2/fragment/CrossfadeSettingsFragment$e;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/settings2/fragment/CrossfadeSettingsFragment$e;-><init>(Lcom/apple/android/music/settings2/fragment/CrossfadeSettingsFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/settings2/fragment/CrossfadeSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 13

    .line 1
    const p2, -0x5812f3da

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/settings2/fragment/CrossfadeSettingsFragment;->a:Landroidx/lifecycle/d0;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    check-cast p2, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;

    .line 14
    .line 15
    invoke-virtual {p2}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->getState()LQj/x0;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-static {p2, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    check-cast p2, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;

    .line 28
    .line 29
    const v0, 0x120420c7

    .line 30
    .line 31
    .line 32
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p1, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-nez p2, :cond_0

    .line 44
    .line 45
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 46
    .line 47
    if-ne v0, p2, :cond_1

    .line 48
    .line 49
    :cond_0
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    check-cast p2, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;

    .line 54
    .line 55
    invoke-virtual {p2}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->getPreferenceItems()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-interface {p1, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    move-object v1, v0

    .line 63
    check-cast v1, Ljava/util/List;

    .line 64
    .line 65
    invoke-interface {p1}, Lz0/n;->J()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    check-cast p0, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;->getSettingsManager()Lja/E0;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    const p0, 0x7f140929

    .line 79
    .line 80
    .line 81
    invoke-static {p1, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    const/4 v8, 0x0

    .line 86
    const/4 v9, 0x0

    .line 87
    const/4 v3, 0x0

    .line 88
    const/4 v4, 0x0

    .line 89
    const/4 v6, 0x0

    .line 90
    const/4 v7, 0x0

    .line 91
    const/4 v11, 0x0

    .line 92
    const/16 v12, 0x1ec

    .line 93
    .line 94
    move-object v10, p1

    .line 95
    invoke-static/range {v1 .. v12}, LSb/o2;->a(Ljava/util/List;Lja/E0;LO0/i;LO2/e;Ljava/lang/String;FLjava/util/List;LH0/h;LH0/h;Lz0/n;II)V

    .line 96
    .line 97
    .line 98
    invoke-interface {v10}, Lz0/n;->J()V

    .line 99
    .line 100
    .line 101
    return-void
.end method
