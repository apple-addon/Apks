.class public final Lcom/apple/android/music/common/activity/TopNavigationActivity$a;
.super Landroidx/fragment/app/G$m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/activity/TopNavigationActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/activity/TopNavigationActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/TopNavigationActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity$a;->a:Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/fragment/app/G$m;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroidx/fragment/app/o;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/TopNavigationActivity$a;->i(Landroidx/fragment/app/o;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    check-cast p1, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->onFragmentChange(Z)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity$a;->a:Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricImpressionLogger()LN8/d;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->z0:LN8/d;

    .line 21
    .line 22
    return-void
.end method

.method public final b(Landroidx/fragment/app/o;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/TopNavigationActivity$a;->i(Landroidx/fragment/app/o;)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final c(Landroidx/fragment/app/o;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/TopNavigationActivity$a;->i(Landroidx/fragment/app/o;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity$a;->a:Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->V0(Landroidx/fragment/app/o;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final d(Landroidx/fragment/app/o;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final e(Landroidx/fragment/app/o;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/TopNavigationActivity$a;->i(Landroidx/fragment/app/o;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    move-object v0, p1

    .line 9
    check-cast v0, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/BaseActivityFragment;->onFragmentChange(Z)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity$a;->a:Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricImpressionLogger()LN8/d;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->z0:LN8/d;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->T0(Landroidx/fragment/app/o;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final f(Landroidx/fragment/app/o;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final g(Landroidx/fragment/app/G;Landroidx/fragment/app/o;Landroid/view/View;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/activity/TopNavigationActivity$a;->i(Landroidx/fragment/app/o;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    move-object p1, p2

    .line 9
    check-cast p1, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 10
    .line 11
    const/4 p3, 0x0

    .line 12
    invoke-virtual {p1, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onFragmentChange(Z)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity$a;->a:Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricImpressionLogger()LN8/d;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->z0:LN8/d;

    .line 22
    .line 23
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/activity/BaseActivity;->T0(Landroidx/fragment/app/o;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final h(Landroidx/fragment/app/o;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/TopNavigationActivity$a;->i(Landroidx/fragment/app/o;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity$a;->a:Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->V0(Landroidx/fragment/app/o;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final i(Landroidx/fragment/app/o;)Z
    .locals 3

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getLifecycle()Landroidx/lifecycle/u;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v2, Landroidx/lifecycle/u$b;->DESTROYED:Landroidx/lifecycle/u$b;

    .line 16
    .line 17
    if-ne v0, v2, :cond_1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity$a;->a:Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Y0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eq p1, v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/TopNavigationActivity;->Z0()Lcom/apple/android/music/common/BaseActivityFragment;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-eq p1, p0, :cond_2

    .line 33
    .line 34
    return v1

    .line 35
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 36
    return p0
.end method
