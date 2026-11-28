.class public abstract Lcom/apple/android/music/common/activity/TopNavigationActivity;
.super Lcom/apple/android/music/common/activity/BaseActivity;
.source "MusicApp"


# static fields
.field public static a1:Z


# instance fields
.field public S0:Lcom/apple/android/music/utils/f;

.field public T0:LQ7/i;

.field public U0:Z

.field public V0:Z

.field public W0:Ljava/lang/String;

.field public X0:Lcom/apple/android/music/collection/DialogFlowViewModel;

.field public final Y0:Lcom/apple/android/music/common/activity/TopNavigationActivity$a;

.field public Z0:Lcom/apple/android/music/common/activity/O;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->V0:Z

    .line 6
    .line 7
    const-string v0, ""

    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->W0:Ljava/lang/String;

    .line 10
    .line 11
    new-instance v0, Ljc/a;

    .line 12
    .line 13
    invoke-direct {v0}, Ljc/a;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v0, LQ7/g;

    .line 17
    .line 18
    invoke-direct {v0}, Landroidx/fragment/app/G$m;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/common/activity/TopNavigationActivity$a;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity$a;-><init>(Lcom/apple/android/music/common/activity/TopNavigationActivity;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0:Lcom/apple/android/music/common/activity/TopNavigationActivity$a;

    .line 27
    .line 28
    return-void
.end method

.method public static c1(Lcom/apple/android/music/storeapi/model/UserProfile;)V
    .locals 3

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/UserProfile;->isOnBoarded()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lja/T0;->a:Lja/T0;

    .line 10
    .line 11
    invoke-static {}, Lja/T0;->e()Lja/E0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 16
    .line 17
    sget-object v1, Lja/T0;->m:LO2/e$a;

    .line 18
    .line 19
    invoke-virtual {p0, v1, v0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast p0, Ljava/lang/Boolean;

    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    new-instance v0, Lkb/v;

    .line 30
    .line 31
    invoke-direct {v0, p0}, Lkb/v;-><init>(Z)V

    .line 32
    .line 33
    .line 34
    new-instance p0, LMh/a;

    .line 35
    .line 36
    invoke-direct {p0, v0}, LMh/a;-><init>(Lzh/p;)V

    .line 37
    .line 38
    .line 39
    new-instance v0, LJ3/v;

    .line 40
    .line 41
    const/4 v1, 0x4

    .line 42
    invoke-direct {v0, v1}, LJ3/v;-><init>(I)V

    .line 43
    .line 44
    .line 45
    new-instance v1, LJ3/w;

    .line 46
    .line 47
    const/4 v2, 0x3

    .line 48
    invoke-direct {v1, v2}, LJ3/w;-><init>(I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v0, v1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 52
    .line 53
    .line 54
    :cond_0
    return-void
.end method


# virtual methods
.method public final L0()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->L0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 5
    .line 6
    new-instance v1, Lcom/apple/android/music/common/activity/TopNavigationActivity$2;

    .line 7
    .line 8
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity$2;-><init>(Lcom/apple/android/music/common/activity/TopNavigationActivity;Landroidx/lifecycle/C;)V

    .line 9
    .line 10
    .line 11
    const/16 v2, 0xd

    .line 12
    .line 13
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 17
    .line 18
    new-instance v1, Lcom/apple/android/music/common/activity/TopNavigationActivity$3;

    .line 19
    .line 20
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity$3;-><init>(Lcom/apple/android/music/common/activity/TopNavigationActivity;Landroidx/lifecycle/C;)V

    .line 21
    .line 22
    .line 23
    const/16 v2, 0xe

    .line 24
    .line 25
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 29
    .line 30
    new-instance v1, Lcom/apple/android/music/common/activity/TopNavigationActivity$4;

    .line 31
    .line 32
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity$4;-><init>(Lcom/apple/android/music/common/activity/TopNavigationActivity;Landroidx/lifecycle/C;)V

    .line 33
    .line 34
    .line 35
    const/16 v2, 0x2e

    .line 36
    .line 37
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeAttribute(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 41
    .line 42
    new-instance v1, Lcom/apple/android/music/common/activity/TopNavigationActivity$5;

    .line 43
    .line 44
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity$5;-><init>(Lcom/apple/android/music/common/activity/TopNavigationActivity;Landroidx/lifecycle/C;)V

    .line 45
    .line 46
    .line 47
    const/16 v2, 0x45

    .line 48
    .line 49
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 53
    .line 54
    new-instance v1, Lcom/apple/android/music/common/activity/TopNavigationActivity$6;

    .line 55
    .line 56
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity$6;-><init>(Lcom/apple/android/music/common/activity/TopNavigationActivity;Landroidx/lifecycle/C;)V

    .line 57
    .line 58
    .line 59
    const/16 v2, 0x50

    .line 60
    .line 61
    invoke-interface {v0, v2, v1}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 65
    .line 66
    new-instance v1, Lcom/apple/android/music/common/activity/TopNavigationActivity$7;

    .line 67
    .line 68
    invoke-direct {v1, p0, p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity$7;-><init>(Lcom/apple/android/music/common/activity/TopNavigationActivity;Landroidx/lifecycle/C;)V

    .line 69
    .line 70
    .line 71
    const/16 p0, 0x2f

    .line 72
    .line 73
    invoke-interface {v0, p0, v1}, Lcom/apple/android/music/viewmodel/d;->observeAttribute(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method

.method public abstract Y0()Lcom/apple/android/music/common/BaseActivityFragment;
.end method

.method public abstract Z0()Lcom/apple/android/music/common/BaseActivityFragment;
.end method

.method public final a1()LN8/q;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Landroidx/fragment/app/G;->y:Landroidx/fragment/app/o;

    .line 6
    .line 7
    instance-of v0, p0, LN8/q;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    check-cast p0, LN8/q;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance p0, LN8/a;

    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public final b1()V
    .locals 4

    .line 1
    sget-object v0, Lja/c;->a:Lja/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 11
    .line 12
    sget-object v3, Lja/c;->S:LO2/e$a;

    .line 13
    .line 14
    invoke-virtual {v1, v3, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, v3, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-static {}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler;->forceInappNotificationsSyncJob()V

    .line 37
    .line 38
    .line 39
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->T0:LQ7/i;

    .line 40
    .line 41
    if-nez v0, :cond_1

    .line 42
    .line 43
    new-instance v0, LQ7/i;

    .line 44
    .line 45
    invoke-direct {v0, p0}, LQ7/i;-><init>(Lcom/apple/android/music/common/activity/TopNavigationActivity;)V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->T0:LQ7/i;

    .line 49
    .line 50
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 51
    .line 52
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-static {v0}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->getInstance(Landroid/content/Context;)Lcom/apple/android/music/model/notifications/NotificationsDB;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iget-object p0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->T0:LQ7/i;

    .line 61
    .line 62
    invoke-interface {v0, p0}, Lcom/apple/android/music/model/notifications/NotificationsDB;->addDBChangeListener(Lcom/apple/android/music/model/notifications/DBChangeListener;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    return-void
.end method

.method public final d1(ZZ)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/apple/android/music/utils/i;->i()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Llb/b;->d()Lcom/apple/android/music/storeapi/stores/ConfigurationStore;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/stores/ConfigurationStore;->lastBagConfig()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lja/L0;->d()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_4

    .line 25
    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    sget-object p1, Lja/L0;->a:Lja/L0;

    .line 29
    .line 30
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 35
    .line 36
    sget-object v2, Lja/L0;->m:LO2/e$a;

    .line 37
    .line 38
    invoke-virtual {p1, v2, v1}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Ljava/lang/Boolean;

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_4

    .line 49
    .line 50
    :cond_0
    const/4 p1, 0x2

    .line 51
    if-ne v0, p1, :cond_1

    .line 52
    .line 53
    if-ne v0, p1, :cond_4

    .line 54
    .line 55
    invoke-static {}, Lcom/apple/android/music/utils/i;->z()Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-nez p1, :cond_4

    .line 60
    .line 61
    :cond_1
    invoke-static {}, Lcom/apple/android/music/utils/i;->z()Z

    .line 62
    .line 63
    .line 64
    new-instance p1, Lcom/apple/android/music/common/activity/N;

    .line 65
    .line 66
    invoke-direct {p1, v0}, Lcom/apple/android/music/common/activity/N;-><init>(I)V

    .line 67
    .line 68
    .line 69
    new-instance v0, Lcom/apple/android/music/settings/fragment/p;

    .line 70
    .line 71
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/settings/fragment/p;-><init>(Landroid/content/Context;Lcom/apple/android/music/settings/fragment/p$a;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-eqz p2, :cond_2

    .line 79
    .line 80
    const v1, 0x7f1407d5

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_2
    const v1, 0x7f140527

    .line 85
    .line 86
    .line 87
    :goto_0
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    if-eqz p2, :cond_3

    .line 96
    .line 97
    const p2, 0x7f1407d4

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_3
    const p2, 0x7f140526

    .line 102
    .line 103
    .line 104
    :goto_1
    invoke-virtual {v1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    iput-object p1, v0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 109
    .line 110
    iput-object p2, v0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 111
    .line 112
    invoke-virtual {v0}, Lcom/apple/android/music/settings/fragment/p;->a()Lcom/apple/android/music/commerce/fragments/b;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    const/4 p2, 0x0

    .line 117
    invoke-virtual {p1, p2}, Landroidx/fragment/app/DialogFragment;->setCancelable(Z)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    const-string p2, "b"

    .line 125
    .line 126
    invoke-virtual {p1, p0, p2}, Lcom/apple/android/music/commerce/fragments/b;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    invoke-static {}, Lja/L0;->a()Lja/E0;

    .line 130
    .line 131
    .line 132
    move-result-object p0

    .line 133
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 134
    .line 135
    sget-object p2, Lja/L0;->m:LO2/e$a;

    .line 136
    .line 137
    invoke-virtual {p0, p2, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :cond_4
    return-void
.end method

.method public final f0()V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/BaseActivity;->A0(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final g0(Lcom/apple/android/music/storeapi/model/Error;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->g0(Lcom/apple/android/music/storeapi/model/Error;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x2

    .line 5
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->A0(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->a1()LN8/q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LN8/q;->getMetricPageContext()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final getMetricPageDetails()Ljava/util/HashMap;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->a1()LN8/q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LN8/q;->getMetricPageId()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->a1()LN8/q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LN8/q;->getMetricPageType()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->a1()LN8/q;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, LN8/q;->isMetricImpressionEnabled()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 4

    .line 1
    invoke-static {}, Lja/a1;->m()V

    .line 2
    .line 3
    .line 4
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    const/16 v0, 0x3f0

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    if-eq p1, v0, :cond_b

    .line 11
    .line 12
    const/16 v0, 0xd81

    .line 13
    .line 14
    if-ne p1, v0, :cond_0

    .line 15
    .line 16
    goto/16 :goto_0

    .line 17
    .line 18
    :cond_0
    const/16 v0, 0x3ef

    .line 19
    .line 20
    const-string v2, "key_needs_family_setup"

    .line 21
    .line 22
    if-ne p1, v0, :cond_2

    .line 23
    .line 24
    if-ne p2, v1, :cond_2

    .line 25
    .line 26
    if-eqz p3, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p3, v2}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_2
    const-string v0, "key_close_goto_url"

    .line 46
    .line 47
    const/16 v3, 0x3e9

    .line 48
    .line 49
    if-ne p1, v3, :cond_8

    .line 50
    .line 51
    if-ne p2, v1, :cond_8

    .line 52
    .line 53
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    if-eqz p3, :cond_4

    .line 60
    .line 61
    invoke-virtual {p3, v2}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_3

    .line 66
    .line 67
    invoke-virtual {p3, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_4

    .line 72
    .line 73
    :cond_3
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_4
    if-eqz p3, :cond_5

    .line 78
    .line 79
    const-string v0, "key_needs_subscription_management"

    .line 80
    .line 81
    invoke-virtual {p3, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_5

    .line 86
    .line 87
    new-instance p1, Landroid/content/Intent;

    .line 88
    .line 89
    const-class p2, Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;

    .line 90
    .line 91
    invoke-direct {p1, p0, p2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_5
    if-eqz p3, :cond_6

    .line 99
    .line 100
    const-string v0, "key_cancel_url"

    .line 101
    .line 102
    invoke-virtual {p3, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    if-eqz v1, :cond_6

    .line 107
    .line 108
    new-instance p1, LG7/a;

    .line 109
    .line 110
    invoke-virtual {p3, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    const/4 p3, 0x1

    .line 115
    invoke-direct {p1, p2, p3}, LG7/a;-><init>(Ljava/lang/String;Z)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->i0(LG7/a;)V

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    :cond_6
    iget-boolean v0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->V0:Z

    .line 123
    .line 124
    if-eqz v0, :cond_7

    .line 125
    .line 126
    const/4 p1, 0x0

    .line 127
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->V0:Z

    .line 128
    .line 129
    invoke-virtual {p0, p1, p1}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->d1(ZZ)V

    .line 130
    .line 131
    .line 132
    return-void

    .line 133
    :cond_7
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :cond_8
    const/16 v1, 0x22

    .line 138
    .line 139
    if-ne p1, v1, :cond_9

    .line 140
    .line 141
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->b1()V

    .line 142
    .line 143
    .line 144
    if-eqz p3, :cond_c

    .line 145
    .line 146
    invoke-virtual {p3, v0}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    if-eqz p1, :cond_c

    .line 151
    .line 152
    invoke-super {p0, v3, p2, p3}, Lcom/apple/android/music/common/activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 153
    .line 154
    .line 155
    return-void

    .line 156
    :cond_9
    const/16 v0, 0x15

    .line 157
    .line 158
    if-ne p1, v0, :cond_a

    .line 159
    .line 160
    sget-object p1, LQb/a;->a:LQb/a;

    .line 161
    .line 162
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    .line 164
    .line 165
    invoke-static {}, LQb/a;->j()Z

    .line 166
    .line 167
    .line 168
    move-result p1

    .line 169
    if-eqz p1, :cond_c

    .line 170
    .line 171
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->P0()V

    .line 172
    .line 173
    .line 174
    return-void

    .line 175
    :cond_a
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/activity/BaseActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 176
    .line 177
    .line 178
    return-void

    .line 179
    :cond_b
    :goto_0
    sget-object p1, LQb/a;->a:LQb/a;

    .line 180
    .line 181
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 182
    .line 183
    .line 184
    invoke-static {}, LQb/a;->h()Z

    .line 185
    .line 186
    .line 187
    if-ne p2, v1, :cond_e

    .line 188
    .line 189
    invoke-static {}, LQb/a;->h()Z

    .line 190
    .line 191
    .line 192
    move-result p1

    .line 193
    if-eqz p1, :cond_e

    .line 194
    .line 195
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    sget-object p1, Lcom/apple/android/music/navigation/deeplink/A;->b:Lcom/apple/android/music/navigation/deeplink/A$a;

    .line 199
    .line 200
    if-nez p1, :cond_d

    .line 201
    .line 202
    :cond_c
    return-void

    .line 203
    :cond_d
    sget-object p2, Lcom/apple/android/music/navigation/deeplink/A;->a:Lcom/apple/android/music/navigation/deeplink/A;

    .line 204
    .line 205
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    iget-object p2, p1, Lcom/apple/android/music/navigation/deeplink/A$a;->d:Ljava/lang/String;

    .line 209
    .line 210
    iget-object p3, p1, Lcom/apple/android/music/navigation/deeplink/A$a;->e:Ljava/lang/String;

    .line 211
    .line 212
    iget-object p1, p1, Lcom/apple/android/music/navigation/deeplink/A$a;->b:Ljava/lang/String;

    .line 213
    .line 214
    invoke-static {p2, p3, p1, p0}, Lcom/apple/android/music/navigation/deeplink/A;->f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/fragment/app/t;)V

    .line 215
    .line 216
    .line 217
    return-void

    .line 218
    :cond_e
    sget-object p1, Lcom/apple/android/music/navigation/deeplink/e;->a:Lcom/apple/android/music/navigation/deeplink/e;

    .line 219
    .line 220
    sget-object p1, Lcom/apple/android/music/navigation/deeplink/A;->a:Lcom/apple/android/music/navigation/deeplink/A;

    .line 221
    .line 222
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 223
    .line 224
    .line 225
    invoke-static {p2, p3, p0}, Lcom/apple/android/music/navigation/deeplink/A;->c(ILandroid/content/Intent;Landroidx/fragment/app/t;)V

    .line 226
    .line 227
    .line 228
    return-void
.end method

.method public final onContentChanged()V
    .locals 5

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->onContentChanged()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, LXa/c;->c()Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-static {}, LXa/c;->e()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->p0:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    sget-object v1, LQb/a;->a:LQb/a;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    invoke-static {}, LQb/a;->h()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    sget-object v1, Lja/T0;->a:Lja/T0;

    .line 32
    .line 33
    invoke-static {}, Lja/T0;->e()Lja/E0;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 38
    .line 39
    sget-object v3, Lja/T0;->l:LO2/e$a;

    .line 40
    .line 41
    invoke-virtual {v1, v3, v2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Ljava/lang/Boolean;

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    invoke-static {}, LXa/c;->e()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_0

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/UserProfile;->isOnBoarded()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_0

    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/UserProfile;->isOnboardingBlocked()Z

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-nez v1, :cond_0

    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/UserProfile;->getDiscoverabilityConsentVersion()J

    .line 69
    .line 70
    .line 71
    move-result-wide v1

    .line 72
    const-wide/16 v3, 0x1

    .line 73
    .line 74
    cmp-long v1, v1, v3

    .line 75
    .line 76
    if-gez v1, :cond_0

    .line 77
    .line 78
    const v1, 0x7f0a0a10

    .line 79
    .line 80
    .line 81
    invoke-static {p0, v1}, LM9/p;->a(Landroid/content/Context;I)V

    .line 82
    .line 83
    .line 84
    :cond_0
    invoke-static {v0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->c1(Lcom/apple/android/music/storeapi/model/UserProfile;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_1
    invoke-static {v0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->c1(Lcom/apple/android/music/storeapi/model/UserProfile;)V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0a00a4

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const v1, 0x7f0a00a0

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    filled-new-array {v0, v1}, [Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const v1, 0x7f0a0749

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Z0:Lcom/apple/android/music/common/activity/O;

    .line 30
    .line 31
    if-nez v2, :cond_0

    .line 32
    .line 33
    new-instance v2, Lcom/apple/android/music/common/activity/O;

    .line 34
    .line 35
    invoke-direct {v2, p0, v1, v0}, Lcom/apple/android/music/common/activity/O;-><init>(Lcom/apple/android/music/common/activity/TopNavigationActivity;Landroid/view/View;[Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    iput-object v2, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Z0:Lcom/apple/android/music/common/activity/O;

    .line 39
    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    invoke-virtual {v1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget-object v1, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Z0:Lcom/apple/android/music/common/activity/O;

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    invoke-virtual {p0}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p0}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {p0}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    const-string v3, "factory"

    .line 64
    .line 65
    invoke-static {v1, v3, v0, v1, v2}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const-class v1, Lcom/apple/android/music/collection/DialogFlowViewModel;

    .line 70
    .line 71
    invoke-static {v1}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-interface {v1}, Lvi/d;->h()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    if-eqz v2, :cond_7

    .line 80
    .line 81
    const-string v3, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 82
    .line 83
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-virtual {v0, v2, v1}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    check-cast v0, Lcom/apple/android/music/collection/DialogFlowViewModel;

    .line 92
    .line 93
    iput-object v0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->X0:Lcom/apple/android/music/collection/DialogFlowViewModel;

    .line 94
    .line 95
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    const/4 v1, 0x1

    .line 100
    if-nez p1, :cond_3

    .line 101
    .line 102
    if-eqz v0, :cond_3

    .line 103
    .line 104
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    sget-object v2, Lja/a1;->a:Lja/a1;

    .line 109
    .line 110
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 118
    .line 119
    sget-object v4, Lja/a1;->F:LO2/e$a;

    .line 120
    .line 121
    invoke-virtual {v2, v4, v3}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    check-cast v2, Ljava/lang/Boolean;

    .line 126
    .line 127
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 128
    .line 129
    .line 130
    move-result v2

    .line 131
    if-nez v2, :cond_1

    .line 132
    .line 133
    iput-boolean v1, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->U0:Z

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_1
    const-string v2, "key_close_goto_url"

    .line 137
    .line 138
    invoke-virtual {v0, v2}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    if-eqz v3, :cond_2

    .line 143
    .line 144
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    new-instance v2, Landroid/content/Intent;

    .line 153
    .line 154
    const-string v3, "android.intent.action.VIEW"

    .line 155
    .line 156
    invoke-direct {v2, v3, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {v2, v0}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    if-eqz v0, :cond_3

    .line 168
    .line 169
    invoke-virtual {p0, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 170
    .line 171
    .line 172
    goto :goto_0

    .line 173
    :cond_2
    const-string v2, "intent_key_bundle_extra"

    .line 174
    .line 175
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    if-eqz v3, :cond_3

    .line 180
    .line 181
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    const-string v4, "intent_key_is_nativepage_url"

    .line 186
    .line 187
    const/4 v5, 0x0

    .line 188
    invoke-virtual {v3, v4, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    if-eqz v3, :cond_3

    .line 193
    .line 194
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    const-string v3, "pageType"

    .line 199
    .line 200
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    new-instance v4, Lcom/apple/android/music/utils/K0;

    .line 205
    .line 206
    invoke-direct {v4, v3}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    check-cast v0, Ljava/util/HashMap;

    .line 214
    .line 215
    iput-object v0, v4, Lcom/apple/android/music/utils/K0;->d:Ljava/util/HashMap;

    .line 216
    .line 217
    invoke-virtual {p0, v4}, Lcom/apple/android/music/commerce/activities/p;->W(Lcom/apple/android/music/utils/K0;)V

    .line 218
    .line 219
    .line 220
    :cond_3
    :goto_0
    new-instance v0, Lcom/apple/android/music/utils/f;

    .line 221
    .line 222
    invoke-virtual {p0}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 223
    .line 224
    .line 225
    move-result-object v2

    .line 226
    invoke-direct {v0, p0, v2}, Lcom/apple/android/music/utils/f;-><init>(Lcom/apple/android/music/common/activity/TopNavigationActivity;Landroidx/fragment/app/H;)V

    .line 227
    .line 228
    .line 229
    iput-object v0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->S0:Lcom/apple/android/music/utils/f;

    .line 230
    .line 231
    if-eqz p1, :cond_4

    .line 232
    .line 233
    const-string v0, "store_front_id"

    .line 234
    .line 235
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    iput-object p1, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->k0:Ljava/lang/String;

    .line 240
    .line 241
    :cond_4
    sget-boolean p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->a1:Z

    .line 242
    .line 243
    if-nez p0, :cond_6

    .line 244
    .line 245
    invoke-static {}, LA/b;->g()Z

    .line 246
    .line 247
    .line 248
    move-result p0

    .line 249
    if-eqz p0, :cond_6

    .line 250
    .line 251
    sput-boolean v1, Lcom/apple/android/music/common/activity/TopNavigationActivity;->a1:Z

    .line 252
    .line 253
    invoke-static {}, LN5/Z;->e()LN5/Z;

    .line 254
    .line 255
    .line 256
    move-result-object p0

    .line 257
    if-eqz p0, :cond_5

    .line 258
    .line 259
    new-instance p1, LM5/B$a;

    .line 260
    .line 261
    sget-object v0, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 262
    .line 263
    const-class v1, Lcom/apple/android/music/pushnotifications/jobschedule/InappNotificationSyncWorker;

    .line 264
    .line 265
    const-wide/16 v2, 0x7

    .line 266
    .line 267
    invoke-direct {p1, v1, v2, v3, v0}, LM5/B$a;-><init>(Ljava/lang/Class;JLjava/util/concurrent/TimeUnit;)V

    .line 268
    .line 269
    .line 270
    iget-object v0, p1, LM5/E$a;->c:Ljava/util/Set;

    .line 271
    .line 272
    const-string v1, "inapp_notification_periodic_sync"

    .line 273
    .line 274
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    invoke-virtual {p1}, LM5/E$a;->a()LM5/E;

    .line 278
    .line 279
    .line 280
    move-result-object p1

    .line 281
    check-cast p1, LM5/B;

    .line 282
    .line 283
    sget-object v0, LM5/i;->KEEP:LM5/i;

    .line 284
    .line 285
    invoke-virtual {p0, v1, v0, p1}, LN5/Z;->d(Ljava/lang/String;LM5/i;LM5/B;)LM5/v;

    .line 286
    .line 287
    .line 288
    return-void

    .line 289
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 290
    .line 291
    const-string p1, "WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider."

    .line 292
    .line 293
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    throw p0

    .line 297
    :cond_6
    return-void

    .line 298
    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 299
    .line 300
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 301
    .line 302
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    throw p0
.end method

.method public onDestroy()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->S0:Lcom/apple/android/music/utils/f;

    .line 3
    .line 4
    iget-object v1, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->T0:LQ7/i;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 9
    .line 10
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v1}, Lcom/apple/android/music/model/notifications/InappNotificationsDB;->getInstance(Landroid/content/Context;)Lcom/apple/android/music/model/notifications/NotificationsDB;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object v2, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->T0:LQ7/i;

    .line 19
    .line 20
    invoke-interface {v1, v2}, Lcom/apple/android/music/model/notifications/NotificationsDB;->removeDBChangeListener(Lcom/apple/android/music/model/notifications/DBChangeListener;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->T0:LQ7/i;

    .line 24
    .line 25
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->I0:Lcom/apple/android/music/common/ActivityViewModel;

    .line 26
    .line 27
    invoke-interface {v1, p0}, Lcom/apple/android/music/viewmodel/d;->clearAllObservers(Landroidx/lifecycle/C;)V

    .line 28
    .line 29
    .line 30
    const v1, 0x7f0a0749

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iget-object v2, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Z0:Lcom/apple/android/music/common/activity/O;

    .line 38
    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    invoke-virtual {v1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iget-object v2, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Z0:Lcom/apple/android/music/common/activity/O;

    .line 48
    .line 49
    invoke-virtual {v1, v2}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Z0:Lcom/apple/android/music/common/activity/O;

    .line 53
    .line 54
    :cond_1
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->onDestroy()V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 2

    .line 38
    new-instance v0, Ljava/util/ArrayList;

    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->K0:Ljava/util/HashSet;

    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 39
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/ref/WeakReference;

    .line 40
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/viewmodel/c;

    if-eqz v0, :cond_0

    const/16 v1, 0x3c

    .line 41
    invoke-interface {v0, v1, p1}, Lcom/apple/android/music/viewmodel/c;->notifyStickyEvent(ILjava/lang/Object;)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)V
    .locals 1

    const/16 v0, 0x37

    .line 62
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/commerce/events/ExplicitTimeStampUpdatedEvent;)V
    .locals 1

    const/16 v0, 0x24

    .line 49
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/commerce/events/StoreFrontUpdateEvent;)V
    .locals 2

    const/16 v0, 0x8

    .line 32
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/BaseActivity;->A0(I)V

    .line 33
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->k0:Ljava/lang/String;

    .line 34
    invoke-static {}, Lja/L0;->a()Lja/E0;

    move-result-object p1

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v1, Lja/L0;->m:LO2/e$a;

    invoke-virtual {p1, v1, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->d0()Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    .line 36
    iput-boolean p1, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->V0:Z

    return-void

    :cond_0
    const/4 p1, 0x0

    .line 37
    invoke-virtual {p0, p1, p1}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->d1(ZZ)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/common/event/UpsellEvent;)V
    .locals 8

    .line 8
    sget-object v0, LQb/a;->a:LQb/a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LQb/a;->k()Z

    move-result v0

    const/16 v1, 0x3e9

    if-eqz v0, :cond_0

    .line 9
    iget-object p1, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->j0:Lcom/apple/android/music/utils/J0;

    .line 10
    iget-object v6, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->W0:Ljava/lang/String;

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    const-string v3, "carrierAccountLinking"

    const-string v4, "upsell"

    const/4 v5, 0x0

    const/4 v7, 0x0

    move-object v2, p0

    invoke-static/range {v2 .. v7}, Lcom/apple/android/music/utils/J0;->e(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)Landroid/content/Intent;

    move-result-object p0

    .line 13
    invoke-virtual {v2, p0, v1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->s0(Landroid/content/Intent;I)V

    return-void

    :cond_0
    move-object v2, p0

    .line 14
    invoke-static {}, Lcom/apple/android/music/utils/i;->s()Lcom/apple/android/music/utils/x;

    move-result-object p0

    sget-object v0, Lcom/apple/android/music/utils/x;->NOT_CIP_ELIGIBLE:Lcom/apple/android/music/utils/x;

    if-eq p0, v0, :cond_1

    return-void

    .line 15
    :cond_1
    const-string p0, "contextualUpsell"

    invoke-static {v2, p0}, Lcom/apple/android/music/utils/J0;->h(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 16
    iget-object p1, p1, Lcom/apple/android/music/common/event/UpsellEvent;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    new-instance v0, Lcom/apple/android/music/utils/K0;

    invoke-direct {v0, p0}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 18
    iget-object p0, v2, Lcom/apple/android/music/common/activity/TopNavigationActivity;->W0:Ljava/lang/String;

    .line 19
    iput-object p0, v0, Lcom/apple/android/music/utils/K0;->c:Ljava/lang/String;

    if-eqz p1, :cond_2

    .line 20
    invoke-static {p1}, LC9/e;->i(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object p0

    .line 21
    iput-object p0, v0, Lcom/apple/android/music/utils/K0;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 22
    :cond_2
    invoke-virtual {v2, v0}, Lcom/apple/android/music/commerce/activities/p;->W(Lcom/apple/android/music/utils/K0;)V

    return-void

    .line 23
    :cond_3
    iget-object p0, p1, Lcom/apple/android/music/common/event/UpsellEvent;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 24
    iget-object v6, v2, Lcom/apple/android/music/common/activity/TopNavigationActivity;->W0:Ljava/lang/String;

    .line 25
    new-instance v7, Ljava/util/HashMap;

    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    if-nez p0, :cond_4

    const/4 v5, 0x0

    const/4 v6, 0x0

    .line 26
    const-string v3, "subscribe"

    const-string v4, "upsell"

    invoke-static/range {v2 .. v7}, Lcom/apple/android/music/utils/J0;->e(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)Landroid/content/Intent;

    move-result-object p0

    goto :goto_0

    .line 27
    :cond_4
    invoke-static {p0}, Lcom/apple/android/music/utils/B0;->a(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    move-result-object v5

    .line 28
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object p0

    .line 29
    const-string p1, "adamId"

    invoke-virtual {v7, p1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    const-string v3, "contextualUpsell"

    const-string v4, "upsell"

    invoke-static/range {v2 .. v7}, Lcom/apple/android/music/utils/J0;->e(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)Landroid/content/Intent;

    move-result-object p0

    .line 31
    :goto_0
    invoke-virtual {v2, p0, v1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->s0(Landroid/content/Intent;I)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;)V
    .locals 1

    .line 53
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onEventMainThread(Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;)V

    const/16 v0, 0x3f

    .line 54
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/events/ConnectedToCellularEvent;)V
    .locals 1

    .line 63
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onEventMainThread(Lcom/apple/android/music/events/ConnectedToCellularEvent;)V

    const/16 v0, 0x41

    .line 64
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/events/ConnectedToNetworkEvent;)V
    .locals 1

    const/16 v0, 0x2d

    .line 60
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/events/ConnectedToWifiEvent;)V
    .locals 1

    .line 65
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onEventMainThread(Lcom/apple/android/music/events/ConnectedToWifiEvent;)V

    const/16 v0, 0x42

    .line 66
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/events/NoNetworkEvent;)V
    .locals 1

    const/16 v0, 0x2e

    .line 61
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/events/RecentlyPlayedUpdateEvent;)V
    .locals 1

    .line 67
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onEventMainThread(Lcom/apple/android/music/events/RecentlyPlayedUpdateEvent;)V

    const/16 v0, 0x4a

    .line 68
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/medialibrary/actions/AddToLibraryMLAction$AddToLibraryStartMLEvent;)V
    .locals 1

    const/16 v0, 0x28

    .line 55
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction$RemoveFromLibraryStartMLEvent;)V
    .locals 1

    const/16 v0, 0x2a

    .line 57
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/medialibrary/actions/RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent;)V
    .locals 1

    const/16 v0, 0x25

    .line 50
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/medialibrary/events/AddToLibraryFailedMLEvent;)V
    .locals 1

    const/16 v0, 0x29

    .line 56
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
    .locals 1

    .line 44
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onEventMainThread(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V

    const/16 v0, 0x1b

    .line 45
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/medialibrary/events/ItemLoveSuccessMLEvent;)V
    .locals 1

    const/16 v0, 0x21

    .line 48
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/medialibrary/events/RemoveFromLibraryFailedMLEvent;)V
    .locals 1

    const/16 v0, 0x27

    .line 52
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 1

    .line 46
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onEventMainThread(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V

    const/16 v0, 0x1d

    .line 47
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/medialibrary/events/RemoveFromPlaylistSuccessMLEvent;)V
    .locals 1

    const/16 v0, 0x49

    .line 43
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 1

    .line 58
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onEventMainThread(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V

    const/16 v0, 0x2c

    .line 59
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V
    .locals 1

    const/16 v0, 0x26

    .line 51
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/medialibrary/events/UndoRemoveFromLibraryEvent;)V
    .locals 1

    const/16 v0, 0x4c

    .line 42
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    return-void
.end method

.method public onEventMainThread(Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/utils/K0;

    .line 2
    iget-object v1, p1, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;->a:Ljava/lang/String;

    .line 3
    invoke-direct {v0, v1}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 4
    iget-object v1, p1, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;->b:Ljava/lang/String;

    iput-object v1, v0, Lcom/apple/android/music/utils/K0;->c:Ljava/lang/String;

    .line 5
    iget-object v1, p1, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;->c:Ljava/lang/String;

    iput-object v1, v0, Lcom/apple/android/music/utils/K0;->b:Ljava/lang/String;

    .line 6
    iget-object p1, p1, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;->d:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    iput-object p1, v0, Lcom/apple/android/music/utils/K0;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/BaseActivity;->q0(Lcom/apple/android/music/utils/K0;)V

    return-void
.end method

.method public onNewIntent(Landroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onNewIntent(Landroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x4

    .line 5
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->B0(ILjava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onResume()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LQb/a;->a:LQb/a;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lja/a1;->h()Lcom/apple/android/music/model/subscription/MusicReason;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Lcom/apple/android/music/model/subscription/MusicReason;->INVALID_TOKEN:Lcom/apple/android/music/model/subscription/MusicReason;

    .line 14
    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->p0(Landroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-boolean v0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->U0:Z

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput-boolean v0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->U0:Z

    .line 27
    .line 28
    invoke-static {}, Lja/a1;->m()V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Lcom/apple/android/music/utils/i;->s()Lcom/apple/android/music/utils/x;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sget-object v1, Lcom/apple/android/music/utils/x;->HAS_CIP_LINKED_INDICATOR:Lcom/apple/android/music/utils/x;

    .line 36
    .line 37
    if-ne v0, v1, :cond_1

    .line 38
    .line 39
    sget-object p0, Lcom/apple/android/music/utils/StoreListener;->a:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 40
    .line 41
    new-instance p0, Lcom/apple/android/music/utils/StoreListener$c;

    .line 42
    .line 43
    invoke-direct {p0}, Lcom/apple/android/music/utils/StoreListener$c;-><init>()V

    .line 44
    .line 45
    .line 46
    invoke-static {p0}, Lcom/apple/android/music/utils/StoreListener;->c(Lcom/apple/android/music/utils/StoreListener$c;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    new-instance v0, Lcom/apple/android/music/utils/K0;

    .line 51
    .line 52
    const-string v1, "subscribe"

    .line 53
    .line 54
    invoke-direct {v0, v1}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const-string v1, "welcomeAppLaunch"

    .line 58
    .line 59
    iput-object v1, v0, Lcom/apple/android/music/utils/K0;->b:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/BaseActivity;->q0(Lcom/apple/android/music/utils/K0;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Le/i;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const-string v0, "store_front_id"

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->k0:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p1, v0, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->S0:Lcom/apple/android/music/utils/f;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/utils/f;->a()V

    .line 7
    .line 8
    .line 9
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Llb/b;->k()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->k0:Ljava/lang/String;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    iput-object v0, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->k0:Ljava/lang/String;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-virtual {p0, v0, v0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->d1(ZZ)V

    .line 31
    .line 32
    .line 33
    const/16 v0, 0x8

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/activity/BaseActivity;->A0(I)V

    .line 36
    .line 37
    .line 38
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->b1()V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final useWidescreenLayout()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->useWidescreenLayout()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public final w0()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final x0()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->W0:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public y0()Landroid/view/View;
    .locals 1

    .line 1
    const v0, 0x7f0a02b1

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method
