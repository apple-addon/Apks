.class public final Lcom/apple/android/music/common/MainActivity;
.super Lcom/apple/android/music/common/activity/TopNavigationActivity;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/mli/MLIViewModel$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/MainActivity$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\t\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/android/music/common/MainActivity;",
        "Lcom/apple/android/music/common/activity/TopNavigationActivity;",
        "Lcom/apple/android/music/mli/MLIViewModel$a;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;",
        "event",
        "",
        "onEventMainThread",
        "(Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;)V",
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
.field public static final synthetic n1:I


# instance fields
.field public b1:Z

.field public c1:Lq8/S;

.field public d1:Lcom/apple/android/music/common/T;

.field public final e1:Landroidx/lifecycle/d0;

.field public final f1:Landroidx/lifecycle/d0;

.field public final g1:Landroidx/lifecycle/d0;

.field public final h1:Landroidx/lifecycle/d0;

.field public final i1:Landroidx/lifecycle/d0;

.field public j1:Landroid/net/ConnectivityManager;

.field public k1:LNj/J0;

.field public l1:LNj/J0;

.field public final m1:Lai/t;


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/common/MainActivity$l;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/MainActivity$l;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 7
    .line 8
    .line 9
    new-instance v1, Landroidx/lifecycle/d0;

    .line 10
    .line 11
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 12
    .line 13
    const-class v3, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    new-instance v4, Lcom/apple/android/music/common/MainActivity$m;

    .line 20
    .line 21
    invoke-direct {v4, p0}, Lcom/apple/android/music/common/MainActivity$m;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 22
    .line 23
    .line 24
    new-instance v5, Lcom/apple/android/music/common/MainActivity$n;

    .line 25
    .line 26
    invoke-direct {v5, p0}, Lcom/apple/android/music/common/MainActivity$n;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {v1, v3, v4, v0, v5}, Landroidx/lifecycle/d0;-><init>(Lvi/d;Loi/a;Loi/a;Loi/a;)V

    .line 30
    .line 31
    .line 32
    iput-object v1, p0, Lcom/apple/android/music/common/MainActivity;->e1:Landroidx/lifecycle/d0;

    .line 33
    .line 34
    new-instance v0, Lcom/apple/android/music/common/MainActivity$o;

    .line 35
    .line 36
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/MainActivity$o;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 37
    .line 38
    .line 39
    new-instance v1, Landroidx/lifecycle/d0;

    .line 40
    .line 41
    const-class v3, Lcom/apple/android/music/common/NavTabsViewModel;

    .line 42
    .line 43
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    new-instance v4, Lcom/apple/android/music/common/MainActivity$p;

    .line 48
    .line 49
    invoke-direct {v4, p0}, Lcom/apple/android/music/common/MainActivity$p;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 50
    .line 51
    .line 52
    new-instance v5, Lcom/apple/android/music/common/MainActivity$q;

    .line 53
    .line 54
    invoke-direct {v5, p0}, Lcom/apple/android/music/common/MainActivity$q;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 55
    .line 56
    .line 57
    invoke-direct {v1, v3, v4, v0, v5}, Landroidx/lifecycle/d0;-><init>(Lvi/d;Loi/a;Loi/a;Loi/a;)V

    .line 58
    .line 59
    .line 60
    iput-object v1, p0, Lcom/apple/android/music/common/MainActivity;->f1:Landroidx/lifecycle/d0;

    .line 61
    .line 62
    new-instance v0, Lcom/apple/android/music/common/MainActivity$r;

    .line 63
    .line 64
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/MainActivity$r;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 65
    .line 66
    .line 67
    new-instance v1, Landroidx/lifecycle/d0;

    .line 68
    .line 69
    const-class v3, Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 70
    .line 71
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    new-instance v4, Lcom/apple/android/music/common/MainActivity$s;

    .line 76
    .line 77
    invoke-direct {v4, p0}, Lcom/apple/android/music/common/MainActivity$s;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 78
    .line 79
    .line 80
    new-instance v5, Lcom/apple/android/music/common/MainActivity$t;

    .line 81
    .line 82
    invoke-direct {v5, p0}, Lcom/apple/android/music/common/MainActivity$t;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 83
    .line 84
    .line 85
    invoke-direct {v1, v3, v4, v0, v5}, Landroidx/lifecycle/d0;-><init>(Lvi/d;Loi/a;Loi/a;Loi/a;)V

    .line 86
    .line 87
    .line 88
    iput-object v1, p0, Lcom/apple/android/music/common/MainActivity;->g1:Landroidx/lifecycle/d0;

    .line 89
    .line 90
    new-instance v0, Lcom/apple/android/music/common/MainActivity$f;

    .line 91
    .line 92
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/MainActivity$f;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 93
    .line 94
    .line 95
    new-instance v1, Landroidx/lifecycle/d0;

    .line 96
    .line 97
    const-class v3, Lcom/apple/android/music/mli/MLIViewModel;

    .line 98
    .line 99
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    new-instance v4, Lcom/apple/android/music/common/MainActivity$g;

    .line 104
    .line 105
    invoke-direct {v4, p0}, Lcom/apple/android/music/common/MainActivity$g;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 106
    .line 107
    .line 108
    new-instance v5, Lcom/apple/android/music/common/MainActivity$h;

    .line 109
    .line 110
    invoke-direct {v5, p0}, Lcom/apple/android/music/common/MainActivity$h;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 111
    .line 112
    .line 113
    invoke-direct {v1, v3, v4, v0, v5}, Landroidx/lifecycle/d0;-><init>(Lvi/d;Loi/a;Loi/a;Loi/a;)V

    .line 114
    .line 115
    .line 116
    iput-object v1, p0, Lcom/apple/android/music/common/MainActivity;->h1:Landroidx/lifecycle/d0;

    .line 117
    .line 118
    new-instance v0, Lcom/apple/android/music/common/MainActivity$i;

    .line 119
    .line 120
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/MainActivity$i;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 121
    .line 122
    .line 123
    new-instance v1, Landroidx/lifecycle/d0;

    .line 124
    .line 125
    const-class v3, Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;

    .line 126
    .line 127
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    new-instance v3, Lcom/apple/android/music/common/MainActivity$j;

    .line 132
    .line 133
    invoke-direct {v3, p0}, Lcom/apple/android/music/common/MainActivity$j;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 134
    .line 135
    .line 136
    new-instance v4, Lcom/apple/android/music/common/MainActivity$k;

    .line 137
    .line 138
    invoke-direct {v4, p0}, Lcom/apple/android/music/common/MainActivity$k;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 139
    .line 140
    .line 141
    invoke-direct {v1, v2, v3, v0, v4}, Landroidx/lifecycle/d0;-><init>(Lvi/d;Loi/a;Loi/a;Loi/a;)V

    .line 142
    .line 143
    .line 144
    iput-object v1, p0, Lcom/apple/android/music/common/MainActivity;->i1:Landroidx/lifecycle/d0;

    .line 145
    .line 146
    new-instance v0, LF7/n;

    .line 147
    .line 148
    const/4 v1, 0x4

    .line 149
    invoke-direct {v0, p0, v1}, LF7/n;-><init>(Ljava/lang/Object;I)V

    .line 150
    .line 151
    .line 152
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    iput-object v0, p0, Lcom/apple/android/music/common/MainActivity;->m1:Lai/t;

    .line 157
    .line 158
    return-void
.end method

.method public static final e1(Lcom/apple/android/music/common/MainActivity;Lcom/apple/android/music/common/c0;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-static {}, LA/b;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/p;->V()Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->isAnyOffersPageVisible()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/p;->V()Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->isAnyStorePageVisible()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/p;->U()Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v3}, Lcom/apple/android/music/account/DialogConnectorViewModel;->isAnyDialogVisible()Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v4}, Landroidx/fragment/app/G;->Q()Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_0
    if-nez v1, :cond_4

    .line 43
    .line 44
    if-nez v2, :cond_4

    .line 45
    .line 46
    if-eqz v3, :cond_1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    if-eqz v4, :cond_2

    .line 50
    .line 51
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    return-object p0

    .line 54
    :cond_2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/MainActivity;->m1(Lgi/c;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 59
    .line 60
    if-ne p0, p1, :cond_3

    .line 61
    .line 62
    return-object p0

    .line 63
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    .line 65
    return-object p0

    .line 66
    :cond_4
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    .line 68
    return-object p0
.end method

.method public static j1(Landroid/content/Intent;)V
    .locals 9

    .line 1
    const-string v0, "intent_key_show_downloads"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0, v0}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    new-instance v4, Landroid/os/Bundle;

    .line 15
    .line 16
    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-static {v4}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->b(Landroid/os/Bundle;)V

    .line 20
    .line 21
    .line 22
    new-instance v2, Lcom/apple/android/music/navigation/deeplink/b;

    .line 23
    .line 24
    const/4 v6, 0x0

    .line 25
    const/4 v7, 0x1

    .line 26
    const v3, 0x7f0a0319

    .line 27
    .line 28
    .line 29
    const/4 v5, 0x0

    .line 30
    const/16 v8, 0xc

    .line 31
    .line 32
    invoke-direct/range {v2 .. v8}, Lcom/apple/android/music/navigation/deeplink/b;-><init>(ILandroid/os/Bundle;Lcom/apple/android/music/common/z;LO4/L;ZI)V

    .line 33
    .line 34
    .line 35
    sget-object p0, LM9/p;->f:LPj/c;

    .line 36
    .line 37
    invoke-interface {p0, v2}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final C(Ljava/lang/String;)V
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "android.intent.action.VIEW"

    .line 4
    .line 5
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    :catch_0
    return-void
.end method

.method public final R()Z
    .locals 9

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/q;->i(Landroid/app/Activity;)LO4/w;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 6
    .line 7
    if-eqz v1, :cond_5

    .line 8
    .line 9
    iget-object v2, v0, LO4/w;->b:LR4/m;

    .line 10
    .line 11
    invoke-virtual {v2}, LR4/m;->g()LO4/H;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    new-instance v4, Ljava/util/HashSet;

    .line 16
    .line 17
    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    .line 18
    .line 19
    .line 20
    sget v5, LO4/H;->h:I

    .line 21
    .line 22
    invoke-static {v3}, LO4/H$a;->a(LO4/H;)LO4/G;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    iget-object v3, v3, LO4/G;->b:LR4/o;

    .line 27
    .line 28
    iget v3, v3, LR4/o;->e:I

    .line 29
    .line 30
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v4, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2}, LR4/m;->f()LO4/G;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const/4 v3, 0x1

    .line 42
    iget-object v1, v1, Lq8/S;->b0:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 43
    .line 44
    if-eqz v1, :cond_2

    .line 45
    .line 46
    if-eqz v2, :cond_2

    .line 47
    .line 48
    sget v5, LO4/G;->f:I

    .line 49
    .line 50
    invoke-static {v2}, LO4/G$a;->b(LO4/G;)LFj/i;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    invoke-interface {v5}, LFj/i;->iterator()Ljava/util/Iterator;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    :cond_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    if-eqz v6, :cond_2

    .line 63
    .line 64
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    check-cast v6, LO4/G;

    .line 69
    .line 70
    iget-object v7, v6, LO4/G;->b:LR4/o;

    .line 71
    .line 72
    iget v7, v7, LR4/o;->e:I

    .line 73
    .line 74
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 75
    .line 76
    .line 77
    move-result-object v7

    .line 78
    invoke-virtual {v4, v7}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    if-ne v7, v3, :cond_0

    .line 83
    .line 84
    instance-of v7, v6, LO4/H;

    .line 85
    .line 86
    if-eqz v7, :cond_1

    .line 87
    .line 88
    iget-object v7, v2, LO4/G;->b:LR4/o;

    .line 89
    .line 90
    iget v7, v7, LR4/o;->e:I

    .line 91
    .line 92
    sget v8, LO4/H;->h:I

    .line 93
    .line 94
    check-cast v6, LO4/H;

    .line 95
    .line 96
    invoke-static {v6}, LO4/H$a;->a(LO4/H;)LO4/G;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    iget-object v6, v6, LO4/G;->b:LR4/o;

    .line 101
    .line 102
    iget v6, v6, LR4/o;->e:I

    .line 103
    .line 104
    if-ne v7, v6, :cond_0

    .line 105
    .line 106
    :cond_1
    invoke-virtual {v1}, Landroidx/drawerlayout/widget/DrawerLayout;->n()V

    .line 107
    .line 108
    .line 109
    return v3

    .line 110
    :cond_2
    invoke-virtual {v0}, LO4/w;->f()Z

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    if-eqz v0, :cond_3

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_3
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->R()Z

    .line 118
    .line 119
    .line 120
    move-result p0

    .line 121
    if-eqz p0, :cond_4

    .line 122
    .line 123
    :goto_0
    return v3

    .line 124
    :cond_4
    const/4 p0, 0x0

    .line 125
    return p0

    .line 126
    :cond_5
    const-string p0, "binding"

    .line 127
    .line 128
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    const/4 p0, 0x0

    .line 132
    throw p0
.end method

.method public final Y0()Lcom/apple/android/music/common/BaseActivityFragment;
    .locals 4

    .line 1
    invoke-static {p0}, LM9/p;->g(Landroid/content/Context;)Landroidx/navigation/fragment/NavHostFragment;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_5

    .line 7
    .line 8
    invoke-virtual {v0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    goto :goto_3

    .line 15
    :cond_0
    :try_start_0
    invoke-virtual {v0}, Landroidx/navigation/fragment/NavHostFragment;->d1()LO4/J;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-object v2, v2, LO4/w;->b:LR4/m;

    .line 20
    .line 21
    iget-object v2, v2, LR4/m;->s:LO4/T;

    .line 22
    .line 23
    const-class v3, Landroidx/navigation/fragment/b;

    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    invoke-static {v3}, LO4/T$a;->a(Ljava/lang/Class;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v2, v3}, LO4/T;->b(Ljava/lang/String;)LO4/S;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Landroidx/navigation/fragment/b;

    .line 37
    .line 38
    sget-object v3, Lcom/apple/android/music/utils/ExtensionsKt;->a:Lm1/o;

    .line 39
    .line 40
    invoke-virtual {v2}, LO4/S;->b()LO4/U;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    iget-object v2, v2, LO4/U;->e:LQj/l0;

    .line 45
    .line 46
    iget-object v2, v2, LQj/l0;->a:LQj/j0;

    .line 47
    .line 48
    invoke-interface {v2}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    check-cast v2, Ljava/util/List;

    .line 53
    .line 54
    invoke-static {v2}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    check-cast v2, LO4/s;

    .line 59
    .line 60
    if-eqz v2, :cond_1

    .line 61
    .line 62
    iget-object v2, v2, LO4/s;->f:Ljava/lang/String;

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    move-object v2, v1

    .line 66
    :goto_0
    if-eqz v2, :cond_2

    .line 67
    .line 68
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0, v2}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    goto :goto_1

    .line 77
    :cond_2
    move-object v0, v1

    .line 78
    :goto_1
    instance-of v2, v0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 79
    .line 80
    if-eqz v2, :cond_3

    .line 81
    .line 82
    check-cast v0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 83
    .line 84
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    iget-object v0, v0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->a:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {p0, v0}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    goto :goto_2

    .line 95
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->Z0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    :goto_2
    instance-of v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 100
    .line 101
    if-eqz v0, :cond_4

    .line 102
    .line 103
    check-cast p0, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 104
    .line 105
    return-object p0

    .line 106
    :cond_4
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 107
    .line 108
    .line 109
    :catch_0
    :cond_5
    :goto_3
    return-object v1
.end method

.method public final Z0()Lcom/apple/android/music/common/BaseActivityFragment;
    .locals 2

    .line 1
    invoke-static {p0}, LM9/p;->g(Landroid/content/Context;)Landroidx/navigation/fragment/NavHostFragment;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_2

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    iget-object p0, p0, Landroidx/fragment/app/G;->y:Landroidx/fragment/app/o;

    .line 20
    .line 21
    instance-of v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    check-cast p0, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 26
    .line 27
    move-object v0, p0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    :catch_0
    :cond_2
    :goto_0
    return-object v0
.end method

.method public final f1()Landroidx/drawerlayout/widget/DrawerLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq8/S;->b0:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const-string p0, "binding"

    .line 9
    .line 10
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    throw p0
.end method

.method public final g1()Lcom/google/android/material/navigation/NavigationView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq8/S;->c0:Lcom/google/android/material/navigation/NavigationView;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const-string p0, "binding"

    .line 9
    .line 10
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    throw p0
.end method

.method public final h1()Lcom/apple/android/music/mli/MLIViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivity;->h1:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/mli/MLIViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final i1()Lcom/apple/android/music/common/MainActivityViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivity;->e1:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final j()V
    .locals 3

    .line 1
    invoke-static {}, Lja/Y;->k()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Landroid/os/Bundle;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v1, "mliPageType"

    .line 17
    .line 18
    const-string v2, "mliPageTypeReview"

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x4

    .line 24
    const v2, 0x7f0a079c

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v2, v0, v1}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public final k1(Landroid/content/Intent;)V
    .locals 2

    .line 1
    sget-object v0, LEa/a;->a:LEa/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v1, "android.media.action.MEDIA_PLAY_FROM_SEARCH"

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "android.intent.action.MEDIA_SEARCH"

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void

    .line 32
    :cond_1
    :goto_0
    new-instance v0, LS/V;

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    invoke-direct {v0, p1, v1, p0}, LS/V;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p0, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->a0(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;Loi/l;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final l()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivity;->g1:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->notifySortBubbleTipVisible(Z)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final l1()V
    .locals 8
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "RestrictedApi"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 2
    .line 3
    const-string v1, "binding"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_11

    .line 7
    .line 8
    iget-object v0, v0, Lq8/S;->c0:Lcom/google/android/material/navigation/NavigationView;

    .line 9
    .line 10
    if-eqz v0, :cond_10

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_10

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    instance-of v5, v4, Lcom/google/android/material/internal/NavigationMenuView;

    .line 24
    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    check-cast v4, Lcom/google/android/material/internal/NavigationMenuView;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move-object v4, v2

    .line 31
    :goto_0
    if-eqz v4, :cond_f

    .line 32
    .line 33
    iget-object v0, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 34
    .line 35
    if-eqz v0, :cond_e

    .line 36
    .line 37
    iget-object v0, v0, Lq8/S;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 38
    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/view/View;->isLaidOut()Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_2

    .line 46
    .line 47
    invoke-virtual {v0}, Landroid/view/View;->isLayoutRequested()Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-nez v3, :cond_2

    .line 52
    .line 53
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    if-eqz v3, :cond_1

    .line 58
    .line 59
    check-cast v3, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    iput v0, v3, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 66
    .line 67
    invoke-virtual {v4, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    .line 72
    .line 73
    const-string v0, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"

    .line 74
    .line 75
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw p0

    .line 79
    :cond_2
    new-instance v3, Lcom/apple/android/music/common/MainActivity$c;

    .line 80
    .line 81
    invoke-direct {v3, v4}, Lcom/apple/android/music/common/MainActivity$c;-><init>(Lcom/google/android/material/internal/NavigationMenuView;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v3}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 85
    .line 86
    .line 87
    :cond_3
    :goto_1
    iget-object v0, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 88
    .line 89
    if-eqz v0, :cond_d

    .line 90
    .line 91
    iget-object v0, v0, Lq8/S;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 92
    .line 93
    if-eqz v0, :cond_4

    .line 94
    .line 95
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 96
    .line 97
    .line 98
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 99
    .line 100
    if-eqz v0, :cond_c

    .line 101
    .line 102
    invoke-virtual {v0, v2}, Lq8/S;->s0(Loi/l;)V

    .line 103
    .line 104
    .line 105
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    .line 111
    .line 112
    invoke-static {p0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_10

    .line 117
    .line 118
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->activeAccount()Lcom/apple/android/music/storeapi/model/Account;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    const/4 v3, 0x1

    .line 131
    if-eqz v0, :cond_9

    .line 132
    .line 133
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    iget-object v5, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 138
    .line 139
    if-eqz v5, :cond_8

    .line 140
    .line 141
    sget-object v6, Landroidx/databinding/g;->b:Lq8/W2;

    .line 142
    .line 143
    const v7, 0x7f0d0204

    .line 144
    .line 145
    .line 146
    iget-object v5, v5, Lq8/S;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 147
    .line 148
    invoke-static {v4, v7, v5, v3, v6}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    check-cast v3, Lq8/e3;

    .line 153
    .line 154
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getFirstName()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v4

    .line 158
    invoke-static {v4}, LGj/B;->o0(Ljava/lang/String;)Ljava/lang/Character;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    const-string v5, ""

    .line 163
    .line 164
    if-nez v4, :cond_5

    .line 165
    .line 166
    move-object v4, v5

    .line 167
    :cond_5
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getLastName()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    invoke-static {v6}, LGj/B;->o0(Ljava/lang/String;)Ljava/lang/Character;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    if-nez v6, :cond_6

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_6
    move-object v5, v6

    .line 179
    :goto_2
    new-instance v6, Ljava/lang/StringBuilder;

    .line 180
    .line 181
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v4

    .line 194
    sget-object v5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 195
    .line 196
    invoke-virtual {v4, v5}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    const-string v5, "toUpperCase(...)"

    .line 201
    .line 202
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v3, v4}, Lq8/e3;->p0(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getFirstName()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v4

    .line 212
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/Account;->getLastName()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v5

    .line 216
    new-instance v6, Ljava/lang/StringBuilder;

    .line 217
    .line 218
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 219
    .line 220
    .line 221
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    const-string v4, "\u00a0"

    .line 225
    .line 226
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    invoke-static {v4}, LGj/A;->k0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 237
    .line 238
    .line 239
    move-result-object v4

    .line 240
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v4

    .line 244
    invoke-virtual {v3, v4}, Lq8/e3;->o0(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    const v4, 0x7f070124

    .line 252
    .line 253
    .line 254
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 255
    .line 256
    .line 257
    move-result v3

    .line 258
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 259
    .line 260
    .line 261
    move-result-object v4

    .line 262
    new-instance v5, Lcom/apple/android/music/common/MainActivity$e;

    .line 263
    .line 264
    invoke-direct {v5, v0, p0, v3, v2}, Lcom/apple/android/music/common/MainActivity$e;-><init>(Lcom/apple/android/music/storeapi/model/Account;Lcom/apple/android/music/common/MainActivity;ILkotlin/coroutines/Continuation;)V

    .line 265
    .line 266
    .line 267
    const/4 v3, 0x3

    .line 268
    invoke-static {v4, v2, v2, v5, v3}, LNj/g;->a(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/O;

    .line 269
    .line 270
    .line 271
    move-result-object v4

    .line 272
    iget-object v5, p0, Lcom/apple/android/music/common/MainActivity;->l1:LNj/J0;

    .line 273
    .line 274
    if-eqz v5, :cond_7

    .line 275
    .line 276
    invoke-virtual {v5, v2}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 277
    .line 278
    .line 279
    :cond_7
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 280
    .line 281
    .line 282
    move-result-object v5

    .line 283
    new-instance v6, Lcom/apple/android/music/common/MainActivity$d;

    .line 284
    .line 285
    invoke-direct {v6, v4, p0, v0, v2}, Lcom/apple/android/music/common/MainActivity$d;-><init>(LNj/O;Lcom/apple/android/music/common/MainActivity;Lcom/apple/android/music/storeapi/model/Account;Lkotlin/coroutines/Continuation;)V

    .line 286
    .line 287
    .line 288
    invoke-static {v5, v2, v2, v6, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    iput-object v0, p0, Lcom/apple/android/music/common/MainActivity;->l1:LNj/J0;

    .line 293
    .line 294
    goto :goto_3

    .line 295
    :cond_8
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    throw v2

    .line 299
    :cond_9
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    iget-object v4, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 304
    .line 305
    if-eqz v4, :cond_b

    .line 306
    .line 307
    sget-object v5, Landroidx/databinding/g;->b:Lq8/W2;

    .line 308
    .line 309
    const v6, 0x7f0d0206

    .line 310
    .line 311
    .line 312
    iget-object v4, v4, Lq8/S;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 313
    .line 314
    invoke-static {v0, v6, v4, v3, v5}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 315
    .line 316
    .line 317
    :goto_3
    iget-object v0, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 318
    .line 319
    if-eqz v0, :cond_a

    .line 320
    .line 321
    new-instance v1, LSb/K1;

    .line 322
    .line 323
    const/4 v2, 0x5

    .line 324
    invoke-direct {v1, p0, v2}, LSb/K1;-><init>(Ljava/lang/Object;I)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v0, v1}, Lq8/S;->s0(Loi/l;)V

    .line 328
    .line 329
    .line 330
    return-void

    .line 331
    :cond_a
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    throw v2

    .line 335
    :cond_b
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    throw v2

    .line 339
    :cond_c
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 340
    .line 341
    .line 342
    throw v2

    .line 343
    :cond_d
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    throw v2

    .line 347
    :cond_e
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 348
    .line 349
    .line 350
    throw v2

    .line 351
    :cond_f
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 352
    .line 353
    .line 354
    move-result-object p0

    .line 355
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    :cond_10
    return-void

    .line 359
    :cond_11
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 360
    .line 361
    .line 362
    throw v2
.end method

.method public final m()V
    .locals 3

    .line 1
    new-instance v0, Landroidx/appcompat/app/d$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, v0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    .line 7
    .line 8
    iget-object v1, p0, Landroidx/appcompat/app/AlertController$b;->a:Landroid/view/ContextThemeWrapper;

    .line 9
    .line 10
    const v2, 0x7f1406ed

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, v2}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iput-object v1, p0, Landroidx/appcompat/app/AlertController$b;->d:Ljava/lang/CharSequence;

    .line 18
    .line 19
    const p0, 0x7f1406ec

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p0}, Landroidx/appcompat/app/d$a;->a(I)V

    .line 23
    .line 24
    .line 25
    new-instance p0, Lcom/apple/android/music/common/P;

    .line 26
    .line 27
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 28
    .line 29
    .line 30
    const v1, 0x7f1406f2

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1, p0}, Landroidx/appcompat/app/d$a;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p0}, Landroidx/appcompat/app/d$a;->d()Landroidx/appcompat/app/d;

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final m1(Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/common/Z;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/common/Z;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/common/Z;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/common/Z;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/common/Z;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/common/Z;-><init>(Lcom/apple/android/music/common/MainActivity;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/common/Z;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/common/Z;->e:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    iget p0, v0, Lcom/apple/android/music/common/Z;->b:I

    .line 41
    .line 42
    iget-object v0, v0, Lcom/apple/android/music/common/Z;->a:Lcom/apple/android/music/common/MainActivity;

    .line 43
    .line 44
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/common/Z;->a:Lcom/apple/android/music/common/MainActivity;

    .line 57
    .line 58
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    :try_start_1
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 66
    .line 67
    sget-object p1, LXj/b;->b:LXj/b;

    .line 68
    .line 69
    new-instance v2, Lcom/apple/android/music/common/a0;

    .line 70
    .line 71
    invoke-direct {v2, v4, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 72
    .line 73
    .line 74
    iput-object p0, v0, Lcom/apple/android/music/common/Z;->a:Lcom/apple/android/music/common/MainActivity;

    .line 75
    .line 76
    iput v5, v0, Lcom/apple/android/music/common/Z;->e:I

    .line 77
    .line 78
    invoke-static {p1, v2, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-ne p1, v1, :cond_4

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_4
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 86
    .line 87
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 88
    .line 89
    .line 90
    move-result p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 91
    move v7, p1

    .line 92
    move-object p1, p0

    .line 93
    move p0, v7

    .line 94
    goto :goto_2

    .line 95
    :catch_0
    move-exception p0

    .line 96
    goto :goto_6

    .line 97
    :catch_1
    move-object p1, p0

    .line 98
    move p0, v5

    .line 99
    :goto_2
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 100
    .line 101
    sget-object v2, LXj/b;->b:LXj/b;

    .line 102
    .line 103
    new-instance v6, Lcom/apple/android/music/common/b0;

    .line 104
    .line 105
    invoke-direct {v6, v4, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 106
    .line 107
    .line 108
    iput-object p1, v0, Lcom/apple/android/music/common/Z;->a:Lcom/apple/android/music/common/MainActivity;

    .line 109
    .line 110
    iput p0, v0, Lcom/apple/android/music/common/Z;->b:I

    .line 111
    .line 112
    iput v4, v0, Lcom/apple/android/music/common/Z;->e:I

    .line 113
    .line 114
    invoke-static {v2, v6, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    if-ne v0, v1, :cond_5

    .line 119
    .line 120
    :goto_3
    return-object v1

    .line 121
    :cond_5
    move-object v7, v0

    .line 122
    move-object v0, p1

    .line 123
    move-object p1, v7

    .line 124
    :goto_4
    check-cast p1, Ljava/lang/Boolean;

    .line 125
    .line 126
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    if-nez p0, :cond_6

    .line 131
    .line 132
    if-eqz p1, :cond_6

    .line 133
    .line 134
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
    .line 136
    return-object p0

    .line 137
    :cond_6
    if-eqz p0, :cond_7

    .line 138
    .line 139
    move p0, v5

    .line 140
    goto :goto_5

    .line 141
    :cond_7
    const/4 p0, 0x0

    .line 142
    :goto_5
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    new-instance v1, Lkotlin/Pair;

    .line 147
    .line 148
    const-string v2, "needs_privacy_acceptance"

    .line 149
    .line 150
    invoke-direct {v1, v2, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    xor-int/lit8 p0, p1, 0x1

    .line 154
    .line 155
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 156
    .line 157
    .line 158
    move-result-object p0

    .line 159
    new-instance p1, Lkotlin/Pair;

    .line 160
    .line 161
    const-string v2, "show_whats_new"

    .line 162
    .line 163
    invoke-direct {p1, v2, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    filled-new-array {v1, p1}, [Lkotlin/Pair;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    invoke-static {p0}, Lr2/c;->a([Lkotlin/Pair;)Landroid/os/Bundle;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    const/4 p1, 0x4

    .line 175
    const v1, 0x7f0a0b72

    .line 176
    .line 177
    .line 178
    invoke-static {v0, v1, p0, p1}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 179
    .line 180
    .line 181
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 182
    .line 183
    return-object p0

    .line 184
    :goto_6
    throw p0
.end method

.method public final n1()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->h1()Lcom/apple/android/music/mli/MLIViewModel;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0, p0}, Lcom/apple/android/music/mli/MLIViewModel;->startFlow(Lcom/apple/android/music/mli/MLIViewModel$a;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 31
    .line 32
    iget-object v0, v0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v0, 0x0

    .line 36
    :goto_0
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 37
    .line 38
    if-eq v0, v1, :cond_3

    .line 39
    .line 40
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->RESET_SYNC_IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 41
    .line 42
    if-ne v0, v1, :cond_2

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    const v0, 0x7f1405f5

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_3
    :goto_1
    const v0, 0x7f14061f

    .line 50
    .line 51
    .line 52
    :goto_2
    new-instance v1, Landroidx/appcompat/app/d$a;

    .line 53
    .line 54
    invoke-direct {v1, p0}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 55
    .line 56
    .line 57
    iget-object p0, v1, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    .line 58
    .line 59
    iget-object v2, p0, Landroidx/appcompat/app/AlertController$b;->a:Landroid/view/ContextThemeWrapper;

    .line 60
    .line 61
    const v3, 0x7f1406e5

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2, v3}, Landroid/content/Context;->getText(I)Ljava/lang/CharSequence;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    iput-object v2, p0, Landroidx/appcompat/app/AlertController$b;->d:Ljava/lang/CharSequence;

    .line 69
    .line 70
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/d$a;->a(I)V

    .line 71
    .line 72
    .line 73
    new-instance p0, Lcom/apple/android/music/common/Q;

    .line 74
    .line 75
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 76
    .line 77
    .line 78
    const v0, 0x7f1406f2

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, v0, p0}, Landroidx/appcompat/app/d$a;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-virtual {p0}, Landroidx/appcompat/app/d$a;->d()Landroidx/appcompat/app/d;

    .line 86
    .line 87
    .line 88
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 13

    .line 1
    const/4 v0, 0x2

    .line 2
    new-instance v1, LZ/k;

    .line 3
    .line 4
    const/4 v2, 0x6

    .line 5
    invoke-direct {v1, p0, v2}, LZ/k;-><init>(Ljava/lang/Object;I)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p0, v1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->a0(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;Loi/l;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->i1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, p0, Lcom/apple/android/music/common/MainActivity;->f1:Landroidx/lifecycle/d0;

    .line 16
    .line 17
    invoke-virtual {v2}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lcom/apple/android/music/common/NavTabsViewModel;

    .line 22
    .line 23
    invoke-virtual {v2}, Lcom/apple/android/music/common/NavTabsViewModel;->getLiveIsLastSeenBottomTabRetrieved()Landroidx/lifecycle/H;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1, v2}, Lcom/apple/android/music/common/MainActivityViewModel;->addInitializationCondition(Landroidx/lifecycle/H;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->i1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->i1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Lcom/apple/android/music/common/MainActivityViewModel;->getLiveIsConsumptionOnlyResolved()Landroidx/lifecycle/H;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v1, v2}, Lcom/apple/android/music/common/MainActivityViewModel;->addInitializationCondition(Landroidx/lifecycle/H;)V

    .line 43
    .line 44
    .line 45
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 46
    .line 47
    const/16 v2, 0x1f

    .line 48
    .line 49
    if-lt v1, v2, :cond_0

    .line 50
    .line 51
    new-instance v1, Lu2/d;

    .line 52
    .line 53
    invoke-direct {v1, p0}, Lu2/d;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    new-instance v1, Lu2/e;

    .line 58
    .line 59
    invoke-direct {v1, p0}, Lu2/e;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 60
    .line 61
    .line 62
    :goto_0
    invoke-virtual {v1}, Lu2/e;->a()V

    .line 63
    .line 64
    .line 65
    const/4 v2, 0x3

    .line 66
    const/4 v3, 0x0

    .line 67
    const/4 v4, 0x0

    .line 68
    if-nez p1, :cond_1

    .line 69
    .line 70
    iput-boolean v3, p0, Lcom/apple/android/music/common/MainActivity;->b1:Z

    .line 71
    .line 72
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    new-instance v6, Lcom/apple/android/music/common/MainActivity$b;

    .line 77
    .line 78
    invoke-direct {v6, p0, v4}, Lcom/apple/android/music/common/MainActivity$b;-><init>(Lcom/apple/android/music/common/MainActivity;Lkotlin/coroutines/Continuation;)V

    .line 79
    .line 80
    .line 81
    invoke-static {v5, v4, v4, v6, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 82
    .line 83
    .line 84
    :cond_1
    const-string v5, "connectivity"

    .line 85
    .line 86
    invoke-virtual {p0, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    instance-of v6, v5, Landroid/net/ConnectivityManager;

    .line 91
    .line 92
    if-eqz v6, :cond_2

    .line 93
    .line 94
    check-cast v5, Landroid/net/ConnectivityManager;

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_2
    move-object v5, v4

    .line 98
    :goto_1
    iput-object v5, p0, Lcom/apple/android/music/common/MainActivity;->j1:Landroid/net/ConnectivityManager;

    .line 99
    .line 100
    sget-object v6, LOa/e;->a:LOa/e;

    .line 101
    .line 102
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    sput-object v5, LOa/e;->e:Landroid/net/ConnectivityManager;

    .line 106
    .line 107
    sget-object v5, LOa/e;->e:Landroid/net/ConnectivityManager;

    .line 108
    .line 109
    if-eqz v5, :cond_3

    .line 110
    .line 111
    invoke-virtual {v5}, Landroid/net/ConnectivityManager;->getActiveNetwork()Landroid/net/Network;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    goto :goto_2

    .line 116
    :cond_3
    move-object v6, v4

    .line 117
    :goto_2
    if-eqz v5, :cond_4

    .line 118
    .line 119
    invoke-virtual {v5, v6}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    goto :goto_3

    .line 124
    :cond_4
    move-object v5, v4

    .line 125
    :goto_3
    if-eqz v5, :cond_6

    .line 126
    .line 127
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 128
    .line 129
    .line 130
    move-result-object v7

    .line 131
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    const/16 v7, 0x10

    .line 135
    .line 136
    invoke-virtual {v5, v7}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    .line 137
    .line 138
    .line 139
    const/16 v8, 0xc

    .line 140
    .line 141
    invoke-virtual {v5, v8}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    .line 142
    .line 143
    .line 144
    const/16 v9, 0x13

    .line 145
    .line 146
    invoke-virtual {v5, v9}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    .line 147
    .line 148
    .line 149
    invoke-virtual {v5, v7}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    .line 150
    .line 151
    .line 152
    move-result v7

    .line 153
    if-eqz v7, :cond_6

    .line 154
    .line 155
    invoke-virtual {v5, v8}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    .line 156
    .line 157
    .line 158
    move-result v7

    .line 159
    if-eqz v7, :cond_6

    .line 160
    .line 161
    invoke-virtual {v5, v9}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    .line 162
    .line 163
    .line 164
    move-result v5

    .line 165
    if-eqz v5, :cond_6

    .line 166
    .line 167
    sget-object v5, LOa/e;->b:Ljava/util/Set;

    .line 168
    .line 169
    const-string v7, "availableNetworks"

    .line 170
    .line 171
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    monitor-enter v5

    .line 175
    if-eqz v6, :cond_5

    .line 176
    .line 177
    :try_start_0
    invoke-interface {v5, v6}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    goto :goto_4

    .line 181
    :catchall_0
    move-exception p0

    .line 182
    goto :goto_5

    .line 183
    :cond_5
    :goto_4
    invoke-static {}, LOa/e;->a()LOa/g;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    sget-object v7, LOa/e;->c:LQj/y0;

    .line 188
    .line 189
    new-instance v8, LOa/f$a;

    .line 190
    .line 191
    invoke-direct {v8, v6}, LOa/f$a;-><init>(LOa/g;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 195
    .line 196
    .line 197
    invoke-virtual {v7, v4, v8}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 198
    .line 199
    .line 200
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 201
    .line 202
    monitor-exit v5

    .line 203
    goto :goto_6

    .line 204
    :goto_5
    monitor-exit v5

    .line 205
    throw p0

    .line 206
    :cond_6
    sget-object v5, LOa/e;->c:LQj/y0;

    .line 207
    .line 208
    sget-object v6, LOa/f$b;->a:LOa/f$b;

    .line 209
    .line 210
    invoke-virtual {v5, v6}, LQj/y0;->setValue(Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    new-instance v5, LP9/a;

    .line 214
    .line 215
    sget-object v6, Lcom/apple/android/music/viewmodel/e;->NETWORK_AVAILABILITY_CHANGE:Lcom/apple/android/music/viewmodel/e;

    .line 216
    .line 217
    invoke-direct {v5, v6, v4}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    invoke-static {v5}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 221
    .line 222
    .line 223
    :goto_6
    sget-object v5, Lcom/apple/android/music/utils/i1;->b:Lcom/apple/android/music/utils/i1;

    .line 224
    .line 225
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 226
    .line 227
    .line 228
    invoke-static {}, Lcom/apple/android/music/utils/i1;->x()Lcom/apple/android/music/utils/K;

    .line 229
    .line 230
    .line 231
    move-result-object v5

    .line 232
    sget-object v6, Lcom/apple/android/music/utils/K;->FOLDABLE:Lcom/apple/android/music/utils/K;

    .line 233
    .line 234
    if-ne v5, v6, :cond_9

    .line 235
    .line 236
    invoke-static {}, Lcom/apple/android/music/utils/i1;->y()Ljava/lang/Integer;

    .line 237
    .line 238
    .line 239
    move-result-object v5

    .line 240
    if-eqz v5, :cond_8

    .line 241
    .line 242
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 243
    .line 244
    .line 245
    move-result v5

    .line 246
    const/16 v6, 0x258

    .line 247
    .line 248
    if-lt v5, v6, :cond_7

    .line 249
    .line 250
    sget-object v5, Lcom/apple/android/music/utils/K;->TABLET:Lcom/apple/android/music/utils/K;

    .line 251
    .line 252
    goto :goto_7

    .line 253
    :cond_7
    sget-object v5, Lcom/apple/android/music/utils/K;->PHONE:Lcom/apple/android/music/utils/K;

    .line 254
    .line 255
    goto :goto_7

    .line 256
    :cond_8
    sget-object v5, Lcom/apple/android/music/utils/K;->TABLET:Lcom/apple/android/music/utils/K;

    .line 257
    .line 258
    :cond_9
    :goto_7
    sget-object v6, Lcom/apple/android/music/utils/K;->TABLET:Lcom/apple/android/music/utils/K;

    .line 259
    .line 260
    const/4 v7, 0x1

    .line 261
    if-ne v5, v6, :cond_a

    .line 262
    .line 263
    move v6, v7

    .line 264
    goto :goto_8

    .line 265
    :cond_a
    move v6, v3

    .line 266
    :goto_8
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    const/4 v5, -0x1

    .line 270
    if-eqz v6, :cond_b

    .line 271
    .line 272
    move v6, v5

    .line 273
    goto :goto_9

    .line 274
    :cond_b
    const/4 v6, 0x7

    .line 275
    :goto_9
    invoke-virtual {p0, v6}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 279
    .line 280
    .line 281
    move-result-object v6

    .line 282
    const-string v8, "getResources(...)"

    .line 283
    .line 284
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    invoke-static {v6}, Lcom/apple/android/music/utils/ExtensionsKt;->p(Landroid/content/res/Resources;)Z

    .line 288
    .line 289
    .line 290
    move-result v6

    .line 291
    if-eqz v6, :cond_c

    .line 292
    .line 293
    new-instance v6, Le/G;

    .line 294
    .line 295
    sget-object v8, Le/E;->a:Le/E;

    .line 296
    .line 297
    invoke-direct {v6, v3, v3, v0, v8}, Le/G;-><init>(IIILoi/l;)V

    .line 298
    .line 299
    .line 300
    invoke-static {p0, v6}, Le/n;->b(Lcom/apple/android/music/common/MainActivity;Le/G;)V

    .line 301
    .line 302
    .line 303
    goto :goto_a

    .line 304
    :cond_c
    new-instance v6, Le/G;

    .line 305
    .line 306
    sget-object v8, Le/F;->a:Le/F;

    .line 307
    .line 308
    invoke-direct {v6, v3, v3, v7, v8}, Le/G;-><init>(IIILoi/l;)V

    .line 309
    .line 310
    .line 311
    invoke-static {p0, v6}, Le/n;->b(Lcom/apple/android/music/common/MainActivity;Le/G;)V

    .line 312
    .line 313
    .line 314
    :goto_a
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 315
    .line 316
    .line 317
    move-result-object v6

    .line 318
    invoke-static {v6, v3}, Lx2/T;->a(Landroid/view/Window;Z)V

    .line 319
    .line 320
    .line 321
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->onCreate(Landroid/os/Bundle;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 325
    .line 326
    .line 327
    move-result v6

    .line 328
    if-eqz v6, :cond_d

    .line 329
    .line 330
    goto/16 :goto_15

    .line 331
    .line 332
    :cond_d
    new-instance v6, LJ4/k0;

    .line 333
    .line 334
    invoke-direct {v6, p0, v0}, LJ4/k0;-><init>(Ljava/lang/Object;I)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v1, v6}, Lu2/e;->b(LJ4/k0;)V

    .line 338
    .line 339
    .line 340
    const v1, 0x7f0d003f

    .line 341
    .line 342
    .line 343
    invoke-static {p0, v1}, Landroidx/databinding/g;->e(Lk/d;I)Landroidx/databinding/ViewDataBinding;

    .line 344
    .line 345
    .line 346
    move-result-object v1

    .line 347
    check-cast v1, Lq8/S;

    .line 348
    .line 349
    iget-object v6, v1, Lq8/S;->b0:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 350
    .line 351
    if-eqz v6, :cond_e

    .line 352
    .line 353
    invoke-virtual {v6, v4}, Landroidx/drawerlayout/widget/DrawerLayout;->setStatusBarBackground(Landroid/graphics/drawable/Drawable;)V

    .line 354
    .line 355
    .line 356
    :cond_e
    sget-object v6, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 357
    .line 358
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 359
    .line 360
    .line 361
    sget-object v6, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 362
    .line 363
    const-string v8, "google"

    .line 364
    .line 365
    invoke-static {v6, v8, v7}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 366
    .line 367
    .line 368
    move-result v6

    .line 369
    const/4 v9, 0x0

    .line 370
    if-nez v6, :cond_f

    .line 371
    .line 372
    sget-object v6, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 373
    .line 374
    invoke-static {v6, v8, v7}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 375
    .line 376
    .line 377
    move-result v6

    .line 378
    if-eqz v6, :cond_10

    .line 379
    .line 380
    :cond_f
    iget-object v6, v1, Lq8/S;->b0:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 381
    .line 382
    if-eqz v6, :cond_10

    .line 383
    .line 384
    invoke-virtual {v6, v9}, Landroidx/drawerlayout/widget/DrawerLayout;->setDrawerElevation(F)V

    .line 385
    .line 386
    .line 387
    :cond_10
    iget-object v6, v1, Lq8/S;->Z:Leightbitlab/com/blurview/BlurView;

    .line 388
    .line 389
    if-eqz v6, :cond_11

    .line 390
    .line 391
    iget-object v6, v1, Lq8/S;->X:Leightbitlab/com/blurview/BlurTarget;

    .line 392
    .line 393
    if-eqz v6, :cond_11

    .line 394
    .line 395
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 396
    .line 397
    .line 398
    move-result-object v8

    .line 399
    invoke-virtual {v8}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 400
    .line 401
    .line 402
    move-result-object v8

    .line 403
    const-string v10, "getDecorView(...)"

    .line 404
    .line 405
    invoke-static {v8, v10}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 406
    .line 407
    .line 408
    iget-object v10, v1, Lq8/S;->Z:Leightbitlab/com/blurview/BlurView;

    .line 409
    .line 410
    invoke-virtual {v10, v6}, Leightbitlab/com/blurview/BlurView;->b(Leightbitlab/com/blurview/BlurTarget;)Lnh/a;

    .line 411
    .line 412
    .line 413
    move-result-object v6

    .line 414
    invoke-interface {v6}, Lnh/a;->c()Lnh/a;

    .line 415
    .line 416
    .line 417
    move-result-object v6

    .line 418
    invoke-virtual {v8}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 419
    .line 420
    .line 421
    move-result-object v8

    .line 422
    invoke-interface {v6, v8}, Lnh/a;->d(Landroid/graphics/drawable/Drawable;)Lnh/a;

    .line 423
    .line 424
    .line 425
    :cond_11
    iget-object v6, v1, Lq8/S;->Y:Landroidx/compose/ui/platform/ComposeView;

    .line 426
    .line 427
    const-string v8, "dialogsHost"

    .line 428
    .line 429
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 430
    .line 431
    .line 432
    invoke-static {v6}, Lcom/apple/android/music/commerce/activities/p;->T(Landroidx/compose/ui/platform/ComposeView;)V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v1, p0}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 436
    .line 437
    .line 438
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->i1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 439
    .line 440
    .line 441
    move-result-object v6

    .line 442
    invoke-virtual {v6}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 443
    .line 444
    .line 445
    move-result-object v6

    .line 446
    invoke-virtual {v1, v6}, Lq8/S;->u0(Landroidx/lifecycle/H;)V

    .line 447
    .line 448
    .line 449
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->i1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 450
    .line 451
    .line 452
    move-result-object v6

    .line 453
    invoke-virtual {v6}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 454
    .line 455
    .line 456
    move-result-object v6

    .line 457
    invoke-virtual {v1, v6}, Lq8/S;->t0(Landroidx/lifecycle/H;)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->i1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 461
    .line 462
    .line 463
    move-result-object v6

    .line 464
    invoke-virtual {v6}, Lcom/apple/android/music/common/MainActivityViewModel;->getActionBarTitleTranslationY()Landroidx/lifecycle/MutableLiveData;

    .line 465
    .line 466
    .line 467
    move-result-object v6

    .line 468
    invoke-virtual {v1, v6}, Lq8/S;->r0(Landroidx/lifecycle/H;)V

    .line 469
    .line 470
    .line 471
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->i1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 472
    .line 473
    .line 474
    move-result-object v6

    .line 475
    invoke-virtual {v6}, Lcom/apple/android/music/common/MainActivityViewModel;->getActionBarTitleColor()Landroidx/lifecycle/MutableLiveData;

    .line 476
    .line 477
    .line 478
    move-result-object v6

    .line 479
    invoke-virtual {v1, v6}, Lq8/S;->q0(Landroidx/lifecycle/H;)V

    .line 480
    .line 481
    .line 482
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->i1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 483
    .line 484
    .line 485
    move-result-object v6

    .line 486
    invoke-virtual {v6}, Lcom/apple/android/music/common/MainActivityViewModel;->getActionBarTitle()Landroidx/lifecycle/MutableLiveData;

    .line 487
    .line 488
    .line 489
    move-result-object v6

    .line 490
    invoke-virtual {v1, v6}, Lq8/S;->p0(Landroidx/lifecycle/H;)V

    .line 491
    .line 492
    .line 493
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->i1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 494
    .line 495
    .line 496
    move-result-object v6

    .line 497
    invoke-virtual {v6}, Lcom/apple/android/music/common/MainActivityViewModel;->getActionBarMainTitleTextSize()Landroidx/lifecycle/MutableLiveData;

    .line 498
    .line 499
    .line 500
    move-result-object v6

    .line 501
    invoke-virtual {v1, v6}, Lq8/S;->o0(Landroidx/lifecycle/H;)V

    .line 502
    .line 503
    .line 504
    iput-object v1, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 505
    .line 506
    iget-object v6, p0, Lcom/apple/android/music/common/MainActivity;->d1:Lcom/apple/android/music/common/T;

    .line 507
    .line 508
    if-nez v6, :cond_12

    .line 509
    .line 510
    new-instance v6, Lcom/apple/android/music/common/T;

    .line 511
    .line 512
    invoke-direct {v6, p0}, Lcom/apple/android/music/common/T;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 513
    .line 514
    .line 515
    iput-object v6, p0, Lcom/apple/android/music/common/MainActivity;->d1:Lcom/apple/android/music/common/T;

    .line 516
    .line 517
    :cond_12
    const-string v6, "binding"

    .line 518
    .line 519
    iget-object v1, v1, Lq8/S;->g0:Landroidx/fragment/app/FragmentContainerView;

    .line 520
    .line 521
    invoke-virtual {v1}, Landroidx/fragment/app/FragmentContainerView;->getFragment()Landroidx/fragment/app/o;

    .line 522
    .line 523
    .line 524
    move-result-object v1

    .line 525
    check-cast v1, Landroidx/navigation/fragment/NavHostFragment;

    .line 526
    .line 527
    invoke-virtual {v1}, Landroidx/navigation/fragment/NavHostFragment;->d1()LO4/J;

    .line 528
    .line 529
    .line 530
    move-result-object v1

    .line 531
    iget-object v8, p0, Lcom/apple/android/music/common/MainActivity;->d1:Lcom/apple/android/music/common/T;

    .line 532
    .line 533
    if-eqz v8, :cond_13

    .line 534
    .line 535
    invoke-virtual {v1, v8}, LO4/w;->h(LO4/w$b;)V

    .line 536
    .line 537
    .line 538
    invoke-virtual {v1, v8}, LO4/w;->a(LO4/w$b;)V

    .line 539
    .line 540
    .line 541
    :cond_13
    iget-object v1, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 542
    .line 543
    if-eqz v1, :cond_36

    .line 544
    .line 545
    sget-object v6, Lp1/i1$a;->a:Lp1/i1$a;

    .line 546
    .line 547
    iget-object v1, v1, Lq8/S;->h0:Landroidx/compose/ui/platform/ComposeView;

    .line 548
    .line 549
    invoke-virtual {v1, v6}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 550
    .line 551
    .line 552
    sget-object v6, Lcom/apple/android/music/common/D;->b:LH0/h;

    .line 553
    .line 554
    invoke-virtual {v1, v6}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 555
    .line 556
    .line 557
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->l1()V

    .line 558
    .line 559
    .line 560
    iget-object v1, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 561
    .line 562
    if-eqz v1, :cond_35

    .line 563
    .line 564
    iget-object v1, v1, Lq8/S;->f0:Landroidx/appcompat/widget/Toolbar;

    .line 565
    .line 566
    invoke-virtual {p0}, Lk/d;->O()Lk/f;

    .line 567
    .line 568
    .line 569
    move-result-object v6

    .line 570
    check-cast v6, Lk/h;

    .line 571
    .line 572
    iget-object v8, v6, Lk/h;->k:Ljava/lang/Object;

    .line 573
    .line 574
    instance-of v10, v8, Landroid/app/Activity;

    .line 575
    .line 576
    if-nez v10, :cond_14

    .line 577
    .line 578
    goto :goto_d

    .line 579
    :cond_14
    invoke-virtual {v6}, Lk/h;->G()V

    .line 580
    .line 581
    .line 582
    iget-object v10, v6, Lk/h;->L:Lk/a;

    .line 583
    .line 584
    instance-of v11, v10, Lk/y;

    .line 585
    .line 586
    if-nez v11, :cond_34

    .line 587
    .line 588
    iput-object v4, v6, Lk/h;->M:Lo/g;

    .line 589
    .line 590
    if-eqz v10, :cond_15

    .line 591
    .line 592
    invoke-virtual {v10}, Lk/a;->h()V

    .line 593
    .line 594
    .line 595
    :cond_15
    iput-object v4, v6, Lk/h;->L:Lk/a;

    .line 596
    .line 597
    if-eqz v1, :cond_17

    .line 598
    .line 599
    new-instance v10, Lk/v;

    .line 600
    .line 601
    if-eqz v8, :cond_16

    .line 602
    .line 603
    check-cast v8, Landroid/app/Activity;

    .line 604
    .line 605
    invoke-virtual {v8}, Landroid/app/Activity;->getTitle()Ljava/lang/CharSequence;

    .line 606
    .line 607
    .line 608
    move-result-object v8

    .line 609
    goto :goto_b

    .line 610
    :cond_16
    iget-object v8, v6, Lk/h;->Q:Ljava/lang/CharSequence;

    .line 611
    .line 612
    :goto_b
    iget-object v11, v6, Lk/h;->y:Lk/h$h;

    .line 613
    .line 614
    invoke-direct {v10, v1, v8, v11}, Lk/v;-><init>(Landroidx/appcompat/widget/Toolbar;Ljava/lang/CharSequence;Landroid/view/Window$Callback;)V

    .line 615
    .line 616
    .line 617
    iput-object v10, v6, Lk/h;->L:Lk/a;

    .line 618
    .line 619
    iget-object v8, v6, Lk/h;->y:Lk/h$h;

    .line 620
    .line 621
    iget-object v10, v10, Lk/v;->c:Lk/v$e;

    .line 622
    .line 623
    iput-object v10, v8, Lk/h$h;->b:Lk/v$e;

    .line 624
    .line 625
    invoke-virtual {v1, v7}, Landroidx/appcompat/widget/Toolbar;->setBackInvokedCallbackEnabled(Z)V

    .line 626
    .line 627
    .line 628
    goto :goto_c

    .line 629
    :cond_17
    iget-object v1, v6, Lk/h;->y:Lk/h$h;

    .line 630
    .line 631
    iput-object v4, v1, Lk/h$h;->b:Lk/v$e;

    .line 632
    .line 633
    :goto_c
    invoke-virtual {v6}, Lk/h;->h()V

    .line 634
    .line 635
    .line 636
    :goto_d
    invoke-virtual {p0}, Lk/d;->P()Lk/a;

    .line 637
    .line 638
    .line 639
    move-result-object v1

    .line 640
    if-eqz v1, :cond_18

    .line 641
    .line 642
    invoke-virtual {v1, v3}, Lk/a;->o(Z)V

    .line 643
    .line 644
    .line 645
    :cond_18
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 646
    .line 647
    .line 648
    move-result-object v1

    .line 649
    const v6, 0x7f0a0826

    .line 650
    .line 651
    .line 652
    invoke-virtual {v1, v6}, Landroidx/fragment/app/G;->D(I)Landroidx/fragment/app/o;

    .line 653
    .line 654
    .line 655
    move-result-object v1

    .line 656
    if-eqz v1, :cond_19

    .line 657
    .line 658
    invoke-static {v1}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 659
    .line 660
    .line 661
    move-result-object v1

    .line 662
    goto :goto_e

    .line 663
    :cond_19
    move-object v1, v4

    .line 664
    :goto_e
    if-eqz v1, :cond_33

    .line 665
    .line 666
    iget-object v6, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 667
    .line 668
    const-string v8, "binding"

    .line 669
    .line 670
    if-eqz v6, :cond_32

    .line 671
    .line 672
    iget-object v10, v1, LO4/w;->b:LR4/m;

    .line 673
    .line 674
    invoke-virtual {v10}, LR4/m;->g()LO4/H;

    .line 675
    .line 676
    .line 677
    move-result-object v10

    .line 678
    new-instance v11, Ljava/util/HashSet;

    .line 679
    .line 680
    invoke-direct {v11}, Ljava/util/HashSet;-><init>()V

    .line 681
    .line 682
    .line 683
    sget v12, LO4/H;->h:I

    .line 684
    .line 685
    invoke-static {v10}, LO4/H$a;->a(LO4/H;)LO4/G;

    .line 686
    .line 687
    .line 688
    move-result-object v10

    .line 689
    iget-object v10, v10, LO4/G;->b:LR4/o;

    .line 690
    .line 691
    iget v10, v10, LR4/o;->e:I

    .line 692
    .line 693
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 694
    .line 695
    .line 696
    move-result-object v10

    .line 697
    invoke-virtual {v11, v10}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 698
    .line 699
    .line 700
    new-instance v10, Lcom/apple/android/music/common/U;

    .line 701
    .line 702
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 703
    .line 704
    .line 705
    new-instance v12, LS4/a;

    .line 706
    .line 707
    iget-object v6, v6, Lq8/S;->b0:Landroidx/drawerlayout/widget/DrawerLayout;

    .line 708
    .line 709
    invoke-direct {v12, v11, v6, v10}, LS4/a;-><init>(Ljava/util/HashSet;LH2/c;LS4/a$a;)V

    .line 710
    .line 711
    .line 712
    new-instance v6, LM9/d;

    .line 713
    .line 714
    invoke-direct {v6, p0, v12}, LM9/d;-><init>(Landroidx/fragment/app/t;LS4/a;)V

    .line 715
    .line 716
    .line 717
    invoke-virtual {v1, v6}, LO4/w;->a(LO4/w$b;)V

    .line 718
    .line 719
    .line 720
    iget-object v1, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 721
    .line 722
    if-eqz v1, :cond_31

    .line 723
    .line 724
    const v6, 0x7f0805eb

    .line 725
    .line 726
    .line 727
    invoke-virtual {p0, v6}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 728
    .line 729
    .line 730
    move-result-object v6

    .line 731
    iget-object v1, v1, Lq8/S;->f0:Landroidx/appcompat/widget/Toolbar;

    .line 732
    .line 733
    invoke-virtual {v1, v6}, Landroidx/appcompat/widget/Toolbar;->setOverflowIcon(Landroid/graphics/drawable/Drawable;)V

    .line 734
    .line 735
    .line 736
    iget-object v1, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 737
    .line 738
    const-string v6, "binding"

    .line 739
    .line 740
    if-eqz v1, :cond_30

    .line 741
    .line 742
    new-instance v8, LA6/j;

    .line 743
    .line 744
    invoke-direct {v8, p0}, LA6/j;-><init>(Ljava/lang/Object;)V

    .line 745
    .line 746
    .line 747
    sget-object v10, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 748
    .line 749
    iget-object v1, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 750
    .line 751
    invoke-static {v1, v8}, Lx2/E$d;->m(Landroid/view/View;Lx2/q;)V

    .line 752
    .line 753
    .line 754
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->i1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 755
    .line 756
    .line 757
    move-result-object v1

    .line 758
    invoke-virtual {v1}, Lcom/apple/android/music/common/MainActivityViewModel;->getSystemBarAppearance()Landroidx/lifecycle/MutableLiveData;

    .line 759
    .line 760
    .line 761
    move-result-object v1

    .line 762
    new-instance v8, LC9/k;

    .line 763
    .line 764
    const/16 v10, 0x8

    .line 765
    .line 766
    invoke-direct {v8, p0, v10}, LC9/k;-><init>(Ljava/lang/Object;I)V

    .line 767
    .line 768
    .line 769
    new-instance v10, Lcom/apple/android/music/common/MainActivity$sam$androidx_lifecycle_Observer$0;

    .line 770
    .line 771
    invoke-direct {v10, v8}, Lcom/apple/android/music/common/MainActivity$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 772
    .line 773
    .line 774
    invoke-virtual {v1, p0, v10}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 775
    .line 776
    .line 777
    iget-object v1, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 778
    .line 779
    if-eqz v1, :cond_2f

    .line 780
    .line 781
    iget-object v1, v1, Lq8/S;->g0:Landroidx/fragment/app/FragmentContainerView;

    .line 782
    .line 783
    invoke-virtual {v1}, Landroidx/fragment/app/FragmentContainerView;->getFragment()Landroidx/fragment/app/o;

    .line 784
    .line 785
    .line 786
    move-result-object v1

    .line 787
    check-cast v1, Landroidx/navigation/fragment/NavHostFragment;

    .line 788
    .line 789
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 790
    .line 791
    .line 792
    move-result-object v1

    .line 793
    iget-object v8, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0:Lcom/apple/android/music/common/activity/TopNavigationActivity$a;

    .line 794
    .line 795
    invoke-virtual {v1, v8, v7}, Landroidx/fragment/app/G;->Y(Landroidx/fragment/app/G$m;Z)V

    .line 796
    .line 797
    .line 798
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 799
    .line 800
    .line 801
    move-result-object v1

    .line 802
    new-instance v8, Lcom/apple/android/music/common/X;

    .line 803
    .line 804
    invoke-direct {v8, p0, v4}, Lcom/apple/android/music/common/X;-><init>(Lcom/apple/android/music/common/MainActivity;Lkotlin/coroutines/Continuation;)V

    .line 805
    .line 806
    .line 807
    invoke-static {v1, v4, v4, v8, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 808
    .line 809
    .line 810
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->g1()Lcom/google/android/material/navigation/NavigationView;

    .line 811
    .line 812
    .line 813
    move-result-object v1

    .line 814
    if-eqz v1, :cond_22

    .line 815
    .line 816
    invoke-virtual {v1}, Landroid/view/View;->isLaidOut()Z

    .line 817
    .line 818
    .line 819
    move-result v2

    .line 820
    if-eqz v2, :cond_21

    .line 821
    .line 822
    invoke-virtual {v1}, Landroid/view/View;->isLayoutRequested()Z

    .line 823
    .line 824
    .line 825
    move-result v2

    .line 826
    if-nez v2, :cond_21

    .line 827
    .line 828
    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 829
    .line 830
    .line 831
    move-result-object v2

    .line 832
    const v8, 0x7f050016

    .line 833
    .line 834
    .line 835
    invoke-virtual {v2, v8}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 836
    .line 837
    .line 838
    move-result v2

    .line 839
    iget-object v8, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 840
    .line 841
    if-eqz v8, :cond_20

    .line 842
    .line 843
    iget-object v8, v8, Lq8/S;->Z:Leightbitlab/com/blurview/BlurView;

    .line 844
    .line 845
    if-eqz v8, :cond_1d

    .line 846
    .line 847
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->f1()Landroidx/drawerlayout/widget/DrawerLayout;

    .line 848
    .line 849
    .line 850
    move-result-object v10

    .line 851
    if-eqz v10, :cond_1b

    .line 852
    .line 853
    const v11, 0x800003

    .line 854
    .line 855
    .line 856
    invoke-virtual {v10, v11}, Landroidx/drawerlayout/widget/DrawerLayout;->e(I)Landroid/view/View;

    .line 857
    .line 858
    .line 859
    move-result-object v10

    .line 860
    if-eqz v10, :cond_1a

    .line 861
    .line 862
    invoke-static {v10}, Landroidx/drawerlayout/widget/DrawerLayout;->l(Landroid/view/View;)Z

    .line 863
    .line 864
    .line 865
    move-result v10

    .line 866
    goto :goto_f

    .line 867
    :cond_1a
    move v10, v3

    .line 868
    :goto_f
    if-ne v10, v7, :cond_1b

    .line 869
    .line 870
    goto :goto_11

    .line 871
    :cond_1b
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 872
    .line 873
    .line 874
    move-result v9

    .line 875
    int-to-float v9, v9

    .line 876
    if-eqz v2, :cond_1c

    .line 877
    .line 878
    goto :goto_10

    .line 879
    :cond_1c
    move v7, v5

    .line 880
    :goto_10
    int-to-float v2, v7

    .line 881
    mul-float/2addr v9, v2

    .line 882
    :goto_11
    invoke-virtual {v8, v9}, Landroid/view/View;->setTranslationX(F)V

    .line 883
    .line 884
    .line 885
    :cond_1d
    iget-object v2, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 886
    .line 887
    if-eqz v2, :cond_1f

    .line 888
    .line 889
    iget-object v2, v2, Lq8/S;->Z:Leightbitlab/com/blurview/BlurView;

    .line 890
    .line 891
    if-eqz v2, :cond_22

    .line 892
    .line 893
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 894
    .line 895
    .line 896
    move-result-object v5

    .line 897
    if-eqz v5, :cond_1e

    .line 898
    .line 899
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 900
    .line 901
    .line 902
    move-result v6

    .line 903
    iput v6, v5, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 904
    .line 905
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 906
    .line 907
    .line 908
    move-result v1

    .line 909
    iput v1, v5, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 910
    .line 911
    invoke-virtual {v2, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 912
    .line 913
    .line 914
    goto :goto_12

    .line 915
    :cond_1e
    new-instance p0, Ljava/lang/NullPointerException;

    .line 916
    .line 917
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    .line 918
    .line 919
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 920
    .line 921
    .line 922
    throw p0

    .line 923
    :cond_1f
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 924
    .line 925
    .line 926
    throw v4

    .line 927
    :cond_20
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 928
    .line 929
    .line 930
    throw v4

    .line 931
    :cond_21
    new-instance v2, Lcom/apple/android/music/common/W;

    .line 932
    .line 933
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/W;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 934
    .line 935
    .line 936
    invoke-virtual {v1, v2}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 937
    .line 938
    .line 939
    :cond_22
    :goto_12
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->f1()Landroidx/drawerlayout/widget/DrawerLayout;

    .line 940
    .line 941
    .line 942
    move-result-object v1

    .line 943
    if-eqz v1, :cond_23

    .line 944
    .line 945
    new-instance v2, Lcom/apple/android/music/common/Y;

    .line 946
    .line 947
    invoke-direct {v2, p0}, Lcom/apple/android/music/common/Y;-><init>(Lcom/apple/android/music/common/MainActivity;)V

    .line 948
    .line 949
    .line 950
    invoke-virtual {v1, v2}, Landroidx/drawerlayout/widget/DrawerLayout;->a(Landroidx/drawerlayout/widget/DrawerLayout$e;)V

    .line 951
    .line 952
    .line 953
    :cond_23
    iget-object v1, p0, Lcom/apple/android/music/common/MainActivity;->f1:Landroidx/lifecycle/d0;

    .line 954
    .line 955
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 956
    .line 957
    .line 958
    move-result-object v1

    .line 959
    check-cast v1, Lcom/apple/android/music/common/NavTabsViewModel;

    .line 960
    .line 961
    invoke-virtual {v1}, Lcom/apple/android/music/common/NavTabsViewModel;->getTabs()V

    .line 962
    .line 963
    .line 964
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->h1()Lcom/apple/android/music/mli/MLIViewModel;

    .line 965
    .line 966
    .line 967
    move-result-object v1

    .line 968
    new-instance v2, LS/g0;

    .line 969
    .line 970
    invoke-direct {v2, p0, v0}, LS/g0;-><init>(Ljava/lang/Object;I)V

    .line 971
    .line 972
    .line 973
    invoke-virtual {v1, v2}, Lcom/apple/android/music/mli/MLIViewModel;->setBannerHandler(Loi/l;)V

    .line 974
    .line 975
    .line 976
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->h1()Lcom/apple/android/music/mli/MLIViewModel;

    .line 977
    .line 978
    .line 979
    move-result-object v1

    .line 980
    invoke-virtual {v1}, Lcom/apple/android/music/mli/MLIViewModel;->evaluateStartupAction()Lcom/apple/android/music/mli/o;

    .line 981
    .line 982
    .line 983
    move-result-object v1

    .line 984
    sget-object v2, Lcom/apple/android/music/mli/o$a;->a:Lcom/apple/android/music/mli/o$a;

    .line 985
    .line 986
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 987
    .line 988
    .line 989
    move-result v2

    .line 990
    if-nez v2, :cond_26

    .line 991
    .line 992
    sget-object v2, Lcom/apple/android/music/mli/o$b;->a:Lcom/apple/android/music/mli/o$b;

    .line 993
    .line 994
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 995
    .line 996
    .line 997
    move-result v2

    .line 998
    if-eqz v2, :cond_24

    .line 999
    .line 1000
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->h1()Lcom/apple/android/music/mli/MLIViewModel;

    .line 1001
    .line 1002
    .line 1003
    move-result-object v1

    .line 1004
    invoke-virtual {v1, p0}, Lcom/apple/android/music/mli/MLIViewModel;->postInitialTransferBanner(Lcom/apple/android/music/mli/MLIViewModel$a;)V

    .line 1005
    .line 1006
    .line 1007
    goto :goto_13

    .line 1008
    :cond_24
    instance-of v2, v1, Lcom/apple/android/music/mli/o$c;

    .line 1009
    .line 1010
    if-eqz v2, :cond_25

    .line 1011
    .line 1012
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->h1()Lcom/apple/android/music/mli/MLIViewModel;

    .line 1013
    .line 1014
    .line 1015
    move-result-object v2

    .line 1016
    check-cast v1, Lcom/apple/android/music/mli/o$c;

    .line 1017
    .line 1018
    iget-object v1, v1, Lcom/apple/android/music/mli/o$c;->a:Ljava/lang/String;

    .line 1019
    .line 1020
    invoke-virtual {v2, v1, p0}, Lcom/apple/android/music/mli/MLIViewModel;->startProgressBanner(Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel$a;)V

    .line 1021
    .line 1022
    .line 1023
    goto :goto_13

    .line 1024
    :cond_25
    new-instance p0, Lai/n;

    .line 1025
    .line 1026
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 1027
    .line 1028
    .line 1029
    throw p0

    .line 1030
    :cond_26
    :goto_13
    if-nez p1, :cond_2e

    .line 1031
    .line 1032
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 1033
    .line 1034
    .line 1035
    move-result-object p1

    .line 1036
    if-eqz p1, :cond_27

    .line 1037
    .line 1038
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/MainActivity;->k1(Landroid/content/Intent;)V

    .line 1039
    .line 1040
    .line 1041
    :cond_27
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 1042
    .line 1043
    .line 1044
    move-result-object p1

    .line 1045
    if-eqz p1, :cond_28

    .line 1046
    .line 1047
    invoke-static {p1}, Lcom/apple/android/music/common/MainActivity;->j1(Landroid/content/Intent;)V

    .line 1048
    .line 1049
    .line 1050
    :cond_28
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 1051
    .line 1052
    .line 1053
    move-result-object p1

    .line 1054
    if-eqz p1, :cond_2a

    .line 1055
    .line 1056
    const-string v1, "com.apple.android.music.intent.showfullplayer"

    .line 1057
    .line 1058
    invoke-virtual {p1, v1, v3}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 1059
    .line 1060
    .line 1061
    move-result v2

    .line 1062
    if-nez v2, :cond_29

    .line 1063
    .line 1064
    goto :goto_14

    .line 1065
    :cond_29
    invoke-virtual {p1, v1}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 1066
    .line 1067
    .line 1068
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->i1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 1069
    .line 1070
    .line 1071
    move-result-object p1

    .line 1072
    invoke-virtual {p1}, Lcom/apple/android/music/common/MainActivityViewModel;->requestPlayerSheetExpand()V

    .line 1073
    .line 1074
    .line 1075
    :cond_2a
    :goto_14
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 1076
    .line 1077
    .line 1078
    move-result-object p1

    .line 1079
    if-eqz p1, :cond_2b

    .line 1080
    .line 1081
    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 1082
    .line 1083
    .line 1084
    move-result-object p1

    .line 1085
    if-eqz p1, :cond_2b

    .line 1086
    .line 1087
    sget-object v1, LM9/p;->g:LPj/c;

    .line 1088
    .line 1089
    invoke-interface {v1, p1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1090
    .line 1091
    .line 1092
    :cond_2b
    iget-object p1, p0, Lcom/apple/android/music/common/MainActivity;->m1:Lai/t;

    .line 1093
    .line 1094
    invoke-virtual {p1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 1095
    .line 1096
    .line 1097
    move-result-object p1

    .line 1098
    check-cast p1, Lcom/apple/android/music/navigation/deeplink/z;

    .line 1099
    .line 1100
    new-instance v1, LU5/G;

    .line 1101
    .line 1102
    invoke-direct {v1, p0, v0}, LU5/G;-><init>(Ljava/lang/Object;I)V

    .line 1103
    .line 1104
    .line 1105
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1106
    .line 1107
    .line 1108
    sget-object p0, Lja/c;->a:Lja/c;

    .line 1109
    .line 1110
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1111
    .line 1112
    .line 1113
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 1114
    .line 1115
    .line 1116
    move-result-object p0

    .line 1117
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1118
    .line 1119
    sget-object v2, Lja/c;->d:LO2/e$a;

    .line 1120
    .line 1121
    invoke-virtual {p0, v2, v0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1122
    .line 1123
    .line 1124
    move-result-object p0

    .line 1125
    check-cast p0, Ljava/lang/Boolean;

    .line 1126
    .line 1127
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1128
    .line 1129
    .line 1130
    move-result p0

    .line 1131
    if-eqz p0, :cond_2c

    .line 1132
    .line 1133
    goto :goto_15

    .line 1134
    :cond_2c
    iget-object p0, p1, Lcom/apple/android/music/navigation/deeplink/z;->a:Ljava/lang/ref/WeakReference;

    .line 1135
    .line 1136
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 1137
    .line 1138
    .line 1139
    move-result-object p0

    .line 1140
    check-cast p0, Landroid/content/Context;

    .line 1141
    .line 1142
    if-nez p0, :cond_2d

    .line 1143
    .line 1144
    goto :goto_15

    .line 1145
    :cond_2d
    new-instance v0, Lt6/a;

    .line 1146
    .line 1147
    invoke-direct {v0, p0}, Lt6/a;-><init>(Landroid/content/Context;)V

    .line 1148
    .line 1149
    .line 1150
    :try_start_1
    new-instance p0, LEi/S;

    .line 1151
    .line 1152
    const/4 v2, 0x4

    .line 1153
    invoke-direct {p0, v0, v1, p1, v2}, LEi/S;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 1154
    .line 1155
    .line 1156
    invoke-virtual {v0, p0}, Lt6/a;->i1(Lt6/b;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 1157
    .line 1158
    .line 1159
    return-void

    .line 1160
    :catch_0
    sget-object p0, Lja/c;->a:Lja/c;

    .line 1161
    .line 1162
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1163
    .line 1164
    .line 1165
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 1166
    .line 1167
    .line 1168
    move-result-object p0

    .line 1169
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1170
    .line 1171
    sget-object v0, Lja/c;->d:LO2/e$a;

    .line 1172
    .line 1173
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 1174
    .line 1175
    .line 1176
    invoke-virtual {v1, v4}, LU5/G;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1177
    .line 1178
    .line 1179
    :cond_2e
    :goto_15
    return-void

    .line 1180
    :cond_2f
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1181
    .line 1182
    .line 1183
    throw v4

    .line 1184
    :cond_30
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1185
    .line 1186
    .line 1187
    throw v4

    .line 1188
    :cond_31
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1189
    .line 1190
    .line 1191
    throw v4

    .line 1192
    :cond_32
    invoke-static {v8}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1193
    .line 1194
    .line 1195
    throw v4

    .line 1196
    :cond_33
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 1197
    .line 1198
    const-string p1, "Could not obtain a NavController from the NavHostFragment at R.id.nav_host_fragment_activity_main. Something is very wrong."

    .line 1199
    .line 1200
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1201
    .line 1202
    .line 1203
    throw p0

    .line 1204
    :cond_34
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 1205
    .line 1206
    const-string p1, "This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead."

    .line 1207
    .line 1208
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1209
    .line 1210
    .line 1211
    throw p0

    .line 1212
    :cond_35
    const-string p0, "binding"

    .line 1213
    .line 1214
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1215
    .line 1216
    .line 1217
    throw v4

    .line 1218
    :cond_36
    invoke-static {v6}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 1219
    .line 1220
    .line 1221
    throw v4
.end method

.method public final onDestroy()V
    .locals 4

    .line 1
    sget-object v0, LOa/e;->a:LOa/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object v1, LOa/e;->e:Landroid/net/ConnectivityManager;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/apple/android/music/common/MainActivity;->j1:Landroid/net/ConnectivityManager;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    sput-object v3, LOa/e;->e:Landroid/net/ConnectivityManager;

    .line 17
    .line 18
    :cond_0
    iput-object v3, p0, Lcom/apple/android/music/common/MainActivity;->j1:Landroid/net/ConnectivityManager;

    .line 19
    .line 20
    invoke-super {p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->onDestroy()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final onDownloadStateChanged(Lt8/b;Lt8/d;)V
    .locals 4

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/activity/BaseActivity;->onDownloadStateChanged(Lt8/b;Lt8/d;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lcom/apple/android/music/common/MainActivity$a;->a:[I

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    aget p1, p1, v0

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    const/4 v1, 0x1

    .line 14
    packed-switch p1, :pswitch_data_0

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->o0:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->setServiceDownloading(Z)V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->o0:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 24
    .line 25
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->setRemainingDownloadsCount(I)V

    .line 26
    .line 27
    .line 28
    goto :goto_1

    .line 29
    :pswitch_1
    sget-object p1, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    sget-object p1, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 35
    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    iget-object p1, p1, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Lcom/apple/android/music/download/controller/DownloadService;

    .line 45
    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    iget-object p1, p1, Lcom/apple/android/music/download/controller/DownloadService;->a:Ls8/g;

    .line 49
    .line 50
    invoke-virtual {p1}, Ls8/g;->b()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    move p1, v0

    .line 56
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/common/activity/BaseActivity;->o0:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 57
    .line 58
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->l()Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-eqz v3, :cond_1

    .line 63
    .line 64
    if-lez p1, :cond_1

    .line 65
    .line 66
    move v0, v1

    .line 67
    :cond_1
    invoke-virtual {v2, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->setServiceDownloading(Z)V

    .line 68
    .line 69
    .line 70
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->o0:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 71
    .line 72
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library2/LibraryViewModel;->setRemainingDownloadsCount(I)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :pswitch_2
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->o0:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 77
    .line 78
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library2/LibraryViewModel;->setServiceDownloading(Z)V

    .line 79
    .line 80
    .line 81
    :goto_1
    sget-object p0, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 82
    .line 83
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    sget-object p0, Lcom/apple/android/music/download/controller/a;->c:Lcom/apple/android/music/download/controller/DownloadService$d;

    .line 87
    .line 88
    if-eqz p0, :cond_2

    .line 89
    .line 90
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService$d;->f:Ljava/lang/ref/WeakReference;

    .line 91
    .line 92
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    check-cast p0, Lcom/apple/android/music/download/controller/DownloadService;

    .line 97
    .line 98
    if-eqz p0, :cond_2

    .line 99
    .line 100
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService;->a:Ls8/g;

    .line 101
    .line 102
    invoke-virtual {p0}, Ls8/g;->b()I

    .line 103
    .line 104
    .line 105
    :cond_2
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->l()Z

    .line 106
    .line 107
    .line 108
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->m()Z

    .line 109
    .line 110
    .line 111
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public onEventMainThread(Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->onEventMainThread(Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivity;->f1:Landroidx/lifecycle/d0;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lcom/apple/android/music/common/NavTabsViewModel;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/common/NavTabsViewModel;->getTabs()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final onNewIntent(Landroid/content/Intent;)V
    .locals 3

    .line 1
    const-string v0, "intent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->onNewIntent(Landroid/content/Intent;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/MainActivity;->k1(Landroid/content/Intent;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const-string v2, "medialibrary_pid"

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-nez v2, :cond_2

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 v2, 0x0

    .line 36
    invoke-virtual {p1, v2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 37
    .line 38
    .line 39
    const/4 v2, 0x4

    .line 40
    invoke-static {v0, p0, v1, v2}, Lcom/apple/android/music/navigation/deeplink/e;->c(Landroid/net/Uri;Landroidx/fragment/app/t;Landroid/os/Bundle;I)V

    .line 41
    .line 42
    .line 43
    :goto_0
    invoke-static {p1}, Lcom/apple/android/music/common/MainActivity;->j1(Landroid/content/Intent;)V

    .line 44
    .line 45
    .line 46
    const-string v0, "com.apple.android.music.intent.showfullplayer"

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-nez v2, :cond_3

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    invoke-virtual {p1, v0}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->i1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Lcom/apple/android/music/common/MainActivityViewModel;->requestPlayerSheetExpand()V

    .line 64
    .line 65
    .line 66
    :goto_1
    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-eqz v0, :cond_4

    .line 71
    .line 72
    sget-object v2, LM9/p;->g:LPj/c;

    .line 73
    .line 74
    invoke-interface {v2, v0}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    :cond_4
    const-string v0, "intent_key_start_mli"

    .line 78
    .line 79
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_5

    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->n1()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v0}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    :cond_5
    return-void
.end method

.method public final onPostResume()V
    .locals 3

    .line 1
    invoke-super {p0}, Lk/d;->onPostResume()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LM9/p;->a:LM9/p;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    sget-object v0, LM9/p;->g:LPj/c;

    .line 10
    .line 11
    invoke-virtual {v0}, LPj/c;->B()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, LPj/l;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/net/Uri;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/16 v1, 0xc

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    :try_start_0
    invoke-static {v0, p0, v2, v1}, Lcom/apple/android/music/navigation/deeplink/e;->c(Landroid/net/Uri;Landroidx/fragment/app/t;Landroid/os/Bundle;I)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    return-void

    .line 32
    :catch_0
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public final onResume()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    const-string v2, "intent_key_start_mli"

    .line 10
    .line 11
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->n1()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0, v2}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->h1()Lcom/apple/android/music/mli/MLIViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/mli/MLIViewModel;->evaluateResumeAction()Lcom/apple/android/music/mli/o;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    instance-of v1, v0, Lcom/apple/android/music/mli/o$c;

    .line 36
    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/common/MainActivity;->h1()Lcom/apple/android/music/mli/MLIViewModel;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    check-cast v0, Lcom/apple/android/music/mli/o$c;

    .line 44
    .line 45
    iget-object v0, v0, Lcom/apple/android/music/mli/o$c;->a:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v1, v0, p0}, Lcom/apple/android/music/mli/MLIViewModel;->startProgressBanner(Ljava/lang/String;Lcom/apple/android/music/mli/MLIViewModel$a;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void
.end method

.method public final onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/net/NetworkRequest$Builder;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/net/NetworkRequest$Builder;-><init>()V

    .line 7
    .line 8
    .line 9
    const/16 v1, 0x10

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/net/NetworkRequest$Builder;->addCapability(I)Landroid/net/NetworkRequest$Builder;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/net/NetworkRequest$Builder;->build()Landroid/net/NetworkRequest;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    :try_start_0
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivity;->j1:Landroid/net/ConnectivityManager;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    sget-object v1, LOa/e;->a:LOa/e;

    .line 24
    .line 25
    invoke-virtual {p0, v0, v1}, Landroid/net/ConnectivityManager;->registerNetworkCallback(Landroid/net/NetworkRequest;Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    :catch_0
    :cond_0
    return-void
.end method

.method public final onStop()V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/apple/android/music/common/MainActivity;->j1:Landroid/net/ConnectivityManager;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, LOa/e;->a:LOa/e;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    :catch_0
    :cond_0
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->onStop()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final t()V
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "mliPageType"

    .line 7
    .line 8
    const-string v2, "mliPageTypeStart"

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x4

    .line 14
    const v2, 0x7f0a079c

    .line 15
    .line 16
    .line 17
    invoke-static {p0, v2, v0, v1}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final x(Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    .line 1
    const v0, 0x7f1406f2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    const-string v0, "getString(...)"

    .line 9
    .line 10
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const v1, 0x7f1406f1

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Lcom/apple/android/music/common/S;

    .line 24
    .line 25
    move-object v4, p0

    .line 26
    move-object v5, p1

    .line 27
    move-object v6, p2

    .line 28
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/common/S;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/common/MainActivity;Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-instance p0, Landroidx/appcompat/app/d$a;

    .line 32
    .line 33
    invoke-direct {p0, v4}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v5}, Landroidx/appcompat/app/d$a;->setTitle(Ljava/lang/CharSequence;)Landroidx/appcompat/app/d$a;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    iget-object p1, p0, Landroidx/appcompat/app/d$a;->a:Landroidx/appcompat/app/AlertController$b;

    .line 41
    .line 42
    iput-object v6, p1, Landroidx/appcompat/app/AlertController$b;->f:Ljava/lang/CharSequence;

    .line 43
    .line 44
    invoke-virtual {p0, v2, v1}, Landroidx/appcompat/app/d$a;->c(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v3, v1}, Landroidx/appcompat/app/d$a;->b(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Landroidx/appcompat/app/d$a;->d()Landroidx/appcompat/app/d;

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final y0()Landroid/view/View;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivity;->c1:Lq8/S;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-string v0, "mainContainer"

    .line 6
    .line 7
    iget-object p0, p0, Lq8/S;->d0:Landroid/view/View;

    .line 8
    .line 9
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    const-string p0, "binding"

    .line 14
    .line 15
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    throw p0
.end method
