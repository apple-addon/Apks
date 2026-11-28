.class public final Lcom/apple/android/music/profiles/GenericProfileFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/profiles/GenericProfileFragment$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/profiles/GenericProfileFragment;",
        "Lcom/apple/android/music/common/BaseActivityFragment;",
        "Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;",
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
.field public static final synthetic y:I


# instance fields
.field public a:Lq8/I0;

.field public b:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

.field public c:Landroid/view/View;

.field public d:Landroid/view/View;

.field public e:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

.field public f:LN8/q;

.field public g:Lcom/apple/android/music/profiles/U;

.field public h:Lcom/apple/android/music/collection/mediaapi/fragment/k;

.field public j:Lcom/apple/android/music/commerce/activities/j;

.field public k:Lk7/e;

.field public final l:Landroidx/lifecycle/d0;

.field public final x:Lai/t;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LK/L0;

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    invoke-direct {v0, p0, v1}, LK/L0;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/apple/android/music/profiles/GenericProfileFragment$f;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/apple/android/music/profiles/GenericProfileFragment$f;-><init>(Lcom/apple/android/music/profiles/GenericProfileFragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 16
    .line 17
    new-instance v3, Lcom/apple/android/music/profiles/GenericProfileFragment$g;

    .line 18
    .line 19
    invoke-direct {v3, v1}, Lcom/apple/android/music/profiles/GenericProfileFragment$g;-><init>(Lcom/apple/android/music/profiles/GenericProfileFragment$f;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 27
    .line 28
    const-class v3, Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    new-instance v3, Lcom/apple/android/music/profiles/GenericProfileFragment$h;

    .line 35
    .line 36
    invoke-direct {v3, v1}, Lcom/apple/android/music/profiles/GenericProfileFragment$h;-><init>(Lai/k;)V

    .line 37
    .line 38
    .line 39
    new-instance v4, Lcom/apple/android/music/profiles/GenericProfileFragment$i;

    .line 40
    .line 41
    invoke-direct {v4, v1}, Lcom/apple/android/music/profiles/GenericProfileFragment$i;-><init>(Lai/k;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->l:Landroidx/lifecycle/d0;

    .line 49
    .line 50
    new-instance v0, LI/I0;

    .line 51
    .line 52
    const/4 v1, 0x3

    .line 53
    invoke-direct {v0, v1}, LI/I0;-><init>(I)V

    .line 54
    .line 55
    .line 56
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->x:Lai/t;

    .line 61
    .line 62
    return-void
.end method

.method public static final r1(Lcom/apple/android/music/profiles/GenericProfileFragment;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->x1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->c:Landroid/view/View;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const-string v2, "favoriteToolbarTooltipViewLayout"

    .line 12
    .line 13
    if-eqz v0, :cond_4

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_3

    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->c:Landroid/view/View;

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 30
    .line 31
    const-string v1, "FavoriteArtists"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, LN8/d;->e(Ljava/lang/String;)LN8/c;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    new-instance v0, LN8/c$b;

    .line 40
    .line 41
    invoke-direct {v0}, LN8/c$b;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v1, v0, LN8/c$b;->a:Ljava/lang/String;

    .line 45
    .line 46
    iput-object v1, v0, LN8/c$b;->h:Ljava/lang/String;

    .line 47
    .line 48
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->bubbleTip:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 49
    .line 50
    invoke-virtual {v2}, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->getTargetName()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    iput-object v2, v0, LN8/c$b;->b:Ljava/lang/String;

    .line 55
    .line 56
    const/4 v2, -0x1

    .line 57
    iput v2, v0, LN8/c$b;->d:I

    .line 58
    .line 59
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 60
    .line 61
    .line 62
    move-result-wide v2

    .line 63
    invoke-virtual {v0, v2, v3}, LN8/c$b;->b(J)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0}, LN8/c$b;->a()LN8/c;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iget-object v2, p0, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 71
    .line 72
    const-string v3, "0"

    .line 73
    .line 74
    invoke-virtual {v2, v0, v3}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 78
    .line 79
    invoke-virtual {p0, v1}, LN8/d;->b(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw v1

    .line 87
    :cond_3
    :goto_0
    return-void

    .line 88
    :cond_4
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw v1
.end method


# virtual methods
.method public final A(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->b:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->u0(I)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const-string p0, "recyclerView"

    .line 10
    .line 11
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    throw p0
.end method

.method public final A1(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 6

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles/GenericProfileFragment;->t1(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sget-object v1, Lka/d;->a:Lai/t;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v1, p1}, Lka/d$a;->d(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-static {p1}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-static {p1}, Ln2/a;->e(I)D

    .line 23
    .line 24
    .line 25
    move-result-wide v2

    .line 26
    const-wide/high16 v4, 0x3fe0000000000000L    # 0.5

    .line 27
    .line 28
    cmpg-double p1, v2, v4

    .line 29
    .line 30
    if-gez p1, :cond_0

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    :cond_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const v1, 0x7f060081

    .line 38
    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 43
    .line 44
    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1, v1}, Landroid/content/Context;->getColor(I)I

    .line 53
    .line 54
    .line 55
    :goto_0
    if-eqz v0, :cond_2

    .line 56
    .line 57
    return-void

    .line 58
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {p0, v1}, Landroid/content/Context;->getColor(I)I

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final adapterAllowsExternalRefresh()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getCallback()Lcom/apple/android/music/common/I0$b;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getType()Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/16 v2, 0x2d

    .line 17
    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    const-string p0, "RecordLabel"

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    :goto_0
    if-nez v0, :cond_2

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/4 v2, 0x6

    .line 31
    if-ne v1, v2, :cond_3

    .line 32
    .line 33
    const-string p0, "Artist"

    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_3
    :goto_1
    if-nez v0, :cond_4

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_4
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    const/16 v1, 0xb

    .line 44
    .line 45
    if-ne v0, v1, :cond_5

    .line 46
    .line 47
    const-string p0, "Brand"

    .line 48
    .line 49
    return-object p0

    .line 50
    :cond_5
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getType()Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    const/4 p0, 0x0

    .line 58
    return-object p0
.end method

.method public final getMetricPageUrl()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getUrl()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getUrl()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_0
    const-string p0, ""

    .line 24
    .line 25
    return-object p0
.end method

.method public final getOptionsMenuLayout()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getType()Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    if-nez p0, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    const/4 v0, 0x6

    .line 32
    if-ne p0, v0, :cond_2

    .line 33
    .line 34
    const/high16 p0, 0x7f0f0000

    .line 35
    .line 36
    return p0

    .line 37
    :cond_2
    :goto_0
    const p0, 0x7f0f0018

    .line 38
    .line 39
    .line 40
    return p0
.end method

.method public final getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->b:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "recyclerView"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final getTitleScrollListenerViewBundles()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lh8/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->x:Lai/t;

    .line 2
    .line 3
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->l:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final isMetricImpressionEnabled()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final onActivityCreated(Landroid/os/Bundle;)V
    .locals 5
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onActivityCreated(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "getViewLifecycleOwner(...)"

    .line 13
    .line 14
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const-string v3, "requireContext(...)"

    .line 22
    .line 23
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1, v2, p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getEpoxyController(Landroidx/lifecycle/C;Landroid/content/Context;Lcom/apple/android/music/profiles/BaseProfileEpoxyController$b;)Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->e:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    const-string v2, "controller"

    .line 34
    .line 35
    if-eqz v0, :cond_4

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v3}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getRecommendationId()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v0, v3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->setRecommendationId(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const/4 v3, 0x0

    .line 53
    if-eqz v0, :cond_0

    .line 54
    .line 55
    const-string v4, "intent_key_fragments_to_pop"

    .line 56
    .line 57
    invoke-virtual {v0, v4, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    :cond_0
    iput v3, p0, Lcom/apple/android/music/common/BaseActivityFragment;->numOfFragmentsToPop:I

    .line 62
    .line 63
    if-eqz p1, :cond_2

    .line 64
    .line 65
    const-string v0, "saved_state_view_holders"

    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_2

    .line 72
    .line 73
    iget-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->e:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 74
    .line 75
    if-eqz v0, :cond_1

    .line 76
    .line 77
    invoke-virtual {v0, p1}, Lcom/airbnb/epoxy/r;->onRestoreInstanceState(Landroid/os/Bundle;)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw v1

    .line 85
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iget-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->e:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 90
    .line 91
    if-eqz v0, :cond_3

    .line 92
    .line 93
    invoke-virtual {p1, v0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->onRestoreInstanceState(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;)V

    .line 94
    .line 95
    .line 96
    :goto_0
    new-instance p1, Lcom/apple/android/music/profiles/U;

    .line 97
    .line 98
    invoke-direct {p1, p0}, Lcom/apple/android/music/profiles/U;-><init>(Lcom/apple/android/music/profiles/GenericProfileFragment;)V

    .line 99
    .line 100
    .line 101
    iput-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->g:Lcom/apple/android/music/profiles/U;

    .line 102
    .line 103
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/k;

    .line 104
    .line 105
    const/4 v0, 0x2

    .line 106
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/k;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 107
    .line 108
    .line 109
    iput-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->h:Lcom/apple/android/music/collection/mediaapi/fragment/k;

    .line 110
    .line 111
    new-instance p1, Lcom/apple/android/music/commerce/activities/j;

    .line 112
    .line 113
    const/4 v0, 0x1

    .line 114
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/commerce/activities/j;-><init>(Ljava/lang/Object;I)V

    .line 115
    .line 116
    .line 117
    iput-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->j:Lcom/apple/android/music/commerce/activities/j;

    .line 118
    .line 119
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->w1()V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_3
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    throw v1

    .line 127
    :cond_4
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw v1
.end method

.method public final onBottomSheetCollapsed()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBottomSheetCollapsed()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getType()Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x6

    .line 20
    if-ne v0, v1, :cond_3

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->e:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    instance-of v1, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    move-object v0, p0

    .line 32
    check-cast v0, Lcom/apple/android/music/profiles/ArtistEpoxyController;

    .line 33
    .line 34
    :cond_1
    if-eqz v0, :cond_3

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->restartMotion()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    const-string p0, "controller"

    .line 41
    .line 42
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v0

    .line 46
    :cond_3
    :goto_0
    return-void
.end method

.method public final onBottomSheetExpanded()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBottomSheetExpanded()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getType()Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x6

    .line 20
    if-ne v0, v1, :cond_3

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->e:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    instance-of v1, p0, Lcom/apple/android/music/profiles/ArtistEpoxyController;

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    move-object v0, p0

    .line 32
    check-cast v0, Lcom/apple/android/music/profiles/ArtistEpoxyController;

    .line 33
    .line 34
    :cond_1
    if-eqz v0, :cond_3

    .line 35
    .line 36
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/ArtistEpoxyController;->pauseMotion()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    const-string p0, "controller"

    .line 41
    .line 42
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v0

    .line 46
    :cond_3
    :goto_0
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p1, p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->setArguments(Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V
    .locals 12
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    const-string v1, "menu"

    .line 2
    .line 3
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "inflater"

    .line 7
    .line 8
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-super/range {p0 .. p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateOptionsMenu(Landroid/view/Menu;Landroid/view/MenuInflater;)V

    .line 12
    .line 13
    .line 14
    const v1, 0x7f0a0871

    .line 15
    .line 16
    .line 17
    invoke-interface {p1, v1}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 18
    .line 19
    .line 20
    move-result-object v8

    .line 21
    const/4 v9, 0x0

    .line 22
    const-string v10, "mBinding"

    .line 23
    .line 24
    const/16 v11, 0x8

    .line 25
    .line 26
    const-string v1, "classicalPrestoTooltipViewLayout"

    .line 27
    .line 28
    if-eqz v8, :cond_8

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->y1()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_5

    .line 35
    .line 36
    invoke-interface {v8}, Landroid/view/MenuItem;->getActionView()Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    if-eqz v3, :cond_6

    .line 41
    .line 42
    invoke-virtual {v3}, Landroid/view/View;->isLaidOut()Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_4

    .line 47
    .line 48
    invoke-virtual {v3}, Landroid/view/View;->isLayoutRequested()Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-nez v2, :cond_4

    .line 53
    .line 54
    iget-object v2, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->d:Landroid/view/View;

    .line 55
    .line 56
    if-eqz v2, :cond_3

    .line 57
    .line 58
    invoke-virtual {v2}, Landroid/view/View;->isLaidOut()Z

    .line 59
    .line 60
    .line 61
    move-result v4

    .line 62
    if-eqz v4, :cond_2

    .line 63
    .line 64
    invoke-virtual {v2}, Landroid/view/View;->isLayoutRequested()Z

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    if-nez v4, :cond_2

    .line 69
    .line 70
    iget-object v2, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->a:Lq8/I0;

    .line 71
    .line 72
    if-eqz v2, :cond_1

    .line 73
    .line 74
    iget-object v2, v2, Lq8/I0;->Z:Lq8/T0;

    .line 75
    .line 76
    iget-object v2, v2, Lq8/T0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 77
    .line 78
    move-object v4, v1

    .line 79
    move-object v1, v2

    .line 80
    iget-object v2, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->d:Landroid/view/View;

    .line 81
    .line 82
    if-eqz v2, :cond_0

    .line 83
    .line 84
    const/4 v6, 0x0

    .line 85
    const/4 v4, 0x0

    .line 86
    const/16 v5, 0x8

    .line 87
    .line 88
    move-object v0, p0

    .line 89
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/common/BaseActivityFragment;->configureTooltipPointer$default(Lcom/apple/android/music/common/BaseActivityFragment;LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;ILjava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_0
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw v9

    .line 97
    :cond_1
    invoke-static {v10}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw v9

    .line 101
    :cond_2
    new-instance v1, Lcom/apple/android/music/profiles/GenericProfileFragment$c;

    .line 102
    .line 103
    invoke-direct {v1, p0, v3}, Lcom/apple/android/music/profiles/GenericProfileFragment$c;-><init>(Lcom/apple/android/music/profiles/GenericProfileFragment;Landroid/view/View;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2, v1}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_3
    move-object v4, v1

    .line 111
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    throw v9

    .line 115
    :cond_4
    new-instance v1, Lcom/apple/android/music/profiles/GenericProfileFragment$b;

    .line 116
    .line 117
    invoke-direct {v1, p0}, Lcom/apple/android/music/profiles/GenericProfileFragment$b;-><init>(Lcom/apple/android/music/profiles/GenericProfileFragment;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v3, v1}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_5
    move-object v4, v1

    .line 125
    iget-object v1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->d:Landroid/view/View;

    .line 126
    .line 127
    if-eqz v1, :cond_7

    .line 128
    .line 129
    invoke-virtual {v1, v11}, Landroid/view/View;->setVisibility(I)V

    .line 130
    .line 131
    .line 132
    :cond_6
    :goto_0
    invoke-interface {v8}, Landroid/view/MenuItem;->getActionView()Landroid/view/View;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    if-eqz v1, :cond_9

    .line 137
    .line 138
    new-instance v2, Lcom/apple/android/music/profiles/V;

    .line 139
    .line 140
    const/4 v3, 0x0

    .line 141
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/profiles/V;-><init>(Ljava/lang/Object;I)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 145
    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_7
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    throw v9

    .line 152
    :cond_8
    move-object v4, v1

    .line 153
    iget-object v1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->d:Landroid/view/View;

    .line 154
    .line 155
    if-eqz v1, :cond_15

    .line 156
    .line 157
    invoke-virtual {v1, v11}, Landroid/view/View;->setVisibility(I)V

    .line 158
    .line 159
    .line 160
    :cond_9
    :goto_1
    const v1, 0x7f0a03d9

    .line 161
    .line 162
    .line 163
    invoke-interface {p1, v1}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 164
    .line 165
    .line 166
    move-result-object v7

    .line 167
    const-string v1, "favoriteToolbarTooltipViewLayout"

    .line 168
    .line 169
    if-eqz v7, :cond_13

    .line 170
    .line 171
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->x1()Z

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    if-eqz v2, :cond_f

    .line 176
    .line 177
    invoke-interface {v7}, Landroid/view/MenuItem;->getActionView()Landroid/view/View;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    if-eqz v3, :cond_10

    .line 182
    .line 183
    invoke-virtual {v3}, Landroid/view/View;->isLaidOut()Z

    .line 184
    .line 185
    .line 186
    move-result v2

    .line 187
    if-eqz v2, :cond_e

    .line 188
    .line 189
    invoke-virtual {v3}, Landroid/view/View;->isLayoutRequested()Z

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    if-nez v2, :cond_e

    .line 194
    .line 195
    iget-object v2, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->c:Landroid/view/View;

    .line 196
    .line 197
    if-eqz v2, :cond_d

    .line 198
    .line 199
    invoke-virtual {v2}, Landroid/view/View;->isLaidOut()Z

    .line 200
    .line 201
    .line 202
    move-result v4

    .line 203
    if-eqz v4, :cond_c

    .line 204
    .line 205
    invoke-virtual {v2}, Landroid/view/View;->isLayoutRequested()Z

    .line 206
    .line 207
    .line 208
    move-result v4

    .line 209
    if-nez v4, :cond_c

    .line 210
    .line 211
    iget-object v2, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->a:Lq8/I0;

    .line 212
    .line 213
    if-eqz v2, :cond_b

    .line 214
    .line 215
    iget-object v2, v2, Lq8/I0;->Y:Lq8/T0;

    .line 216
    .line 217
    iget-object v2, v2, Lq8/T0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 218
    .line 219
    move-object v4, v1

    .line 220
    move-object v1, v2

    .line 221
    iget-object v2, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->c:Landroid/view/View;

    .line 222
    .line 223
    if-eqz v2, :cond_a

    .line 224
    .line 225
    const/4 v6, 0x0

    .line 226
    const/4 v4, 0x0

    .line 227
    const/16 v5, 0x8

    .line 228
    .line 229
    move-object v0, p0

    .line 230
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/common/BaseActivityFragment;->configureTooltipPointer$default(Lcom/apple/android/music/common/BaseActivityFragment;LBf/n;Landroid/view/View;Landroid/view/View;Lm1/A;ILjava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    invoke-static {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->r1(Lcom/apple/android/music/profiles/GenericProfileFragment;)V

    .line 234
    .line 235
    .line 236
    goto :goto_2

    .line 237
    :cond_a
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    throw v9

    .line 241
    :cond_b
    invoke-static {v10}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    throw v9

    .line 245
    :cond_c
    new-instance v1, Lcom/apple/android/music/profiles/GenericProfileFragment$e;

    .line 246
    .line 247
    invoke-direct {v1, p0, v3}, Lcom/apple/android/music/profiles/GenericProfileFragment$e;-><init>(Lcom/apple/android/music/profiles/GenericProfileFragment;Landroid/view/View;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v2, v1}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 251
    .line 252
    .line 253
    goto :goto_2

    .line 254
    :cond_d
    move-object v4, v1

    .line 255
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 256
    .line 257
    .line 258
    throw v9

    .line 259
    :cond_e
    new-instance v1, Lcom/apple/android/music/profiles/GenericProfileFragment$d;

    .line 260
    .line 261
    invoke-direct {v1, p0}, Lcom/apple/android/music/profiles/GenericProfileFragment$d;-><init>(Lcom/apple/android/music/profiles/GenericProfileFragment;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {v3, v1}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 265
    .line 266
    .line 267
    goto :goto_2

    .line 268
    :cond_f
    move-object v4, v1

    .line 269
    iget-object v1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->c:Landroid/view/View;

    .line 270
    .line 271
    if-eqz v1, :cond_12

    .line 272
    .line 273
    invoke-virtual {v1, v11}, Landroid/view/View;->setVisibility(I)V

    .line 274
    .line 275
    .line 276
    :cond_10
    :goto_2
    invoke-interface {v7}, Landroid/view/MenuItem;->getActionView()Landroid/view/View;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    if-eqz v1, :cond_11

    .line 281
    .line 282
    new-instance v2, Lcom/apple/android/music/common/actionsheet/Q;

    .line 283
    .line 284
    const/4 v3, 0x1

    .line 285
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/common/actionsheet/Q;-><init>(Landroidx/fragment/app/o;I)V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 289
    .line 290
    .line 291
    :cond_11
    return-void

    .line 292
    :cond_12
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    throw v9

    .line 296
    :cond_13
    move-object v4, v1

    .line 297
    iget-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->c:Landroid/view/View;

    .line 298
    .line 299
    if-eqz v0, :cond_14

    .line 300
    .line 301
    invoke-virtual {v0, v11}, Landroid/view/View;->setVisibility(I)V

    .line 302
    .line 303
    .line 304
    return-void

    .line 305
    :cond_14
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    throw v9

    .line 309
    :cond_15
    invoke-static {v4}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    throw v9
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 10
    .line 11
    const v0, 0x7f0d0083

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lq8/I0;

    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->a:Lq8/I0;

    .line 22
    .line 23
    const/4 p2, 0x0

    .line 24
    const-string p3, "mBinding"

    .line 25
    .line 26
    if-eqz p1, :cond_4

    .line 27
    .line 28
    iget-object v0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 29
    .line 30
    instance-of v1, v0, Landroid/view/ViewGroup;

    .line 31
    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    check-cast v0, Landroid/view/ViewGroup;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move-object v0, p2

    .line 38
    :goto_0
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 39
    .line 40
    iget-object v0, p1, Lq8/I0;->a0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 41
    .line 42
    iput-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->b:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 43
    .line 44
    iget-object v0, p1, Lq8/I0;->Y:Lq8/T0;

    .line 45
    .line 46
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 47
    .line 48
    iput-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->c:Landroid/view/View;

    .line 49
    .line 50
    iget-object p1, p1, Lq8/I0;->Z:Lq8/T0;

    .line 51
    .line 52
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 53
    .line 54
    iput-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->d:Landroid/view/View;

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->y1()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_2

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->x1()Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-nez p1, :cond_2

    .line 67
    .line 68
    iget-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->a:Lq8/I0;

    .line 69
    .line 70
    if-eqz p1, :cond_1

    .line 71
    .line 72
    iget-object p1, p1, Lq8/I0;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 73
    .line 74
    const/16 p3, 0x8

    .line 75
    .line 76
    invoke-virtual {p1, p3}, Landroid/view/View;->setVisibility(I)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_1
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw p2

    .line 84
    :cond_2
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->b:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 85
    .line 86
    if-eqz p1, :cond_3

    .line 87
    .line 88
    new-instance p2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 89
    .line 90
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 91
    .line 92
    .line 93
    const/4 p3, 0x1

    .line 94
    invoke-direct {p2, p3}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, p2}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getPlayActivityFeatureName()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->pushPlayActivityFeatureName(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    new-instance p1, Lk7/e;

    .line 112
    .line 113
    invoke-direct {p1}, Lk7/e;-><init>()V

    .line 114
    .line 115
    .line 116
    iput-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->k:Lk7/e;

    .line 117
    .line 118
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-static {p1}, Lcom/apple/android/music/metrics/b;->p(Ljava/lang/Object;)LN8/q;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    iput-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->f:LN8/q;

    .line 127
    .line 128
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 129
    .line 130
    return-object p0

    .line 131
    :cond_3
    const-string p0, "recyclerView"

    .line 132
    .line 133
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    throw p2

    .line 137
    :cond_4
    invoke-static {p3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    throw p2
.end method

.method public final onDestroyView()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 3
    .line 4
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 3
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    const v0, 0x7f0a0772

    .line 21
    .line 22
    .line 23
    if-ne p1, v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->popUntilAddMusicFragment()V

    .line 26
    .line 27
    .line 28
    return v1

    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    return p0

    .line 31
    :cond_1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const v2, 0x102002c

    .line 36
    .line 37
    .line 38
    if-eq v0, v2, :cond_4

    .line 39
    .line 40
    const v2, 0x7f0a0081

    .line 41
    .line 42
    .line 43
    if-eq v0, v2, :cond_2

    .line 44
    .line 45
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    return p0

    .line 50
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->e:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 51
    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {v0, p1, p0}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->onOptionSelectedToolbar(ILcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 67
    .line 68
    .line 69
    return v1

    .line 70
    :cond_3
    const-string p0, "controller"

    .line 71
    .line 72
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    const/4 p0, 0x0

    .line 76
    throw p0

    .line 77
    :cond_4
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    return p0
.end method

.method public final onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->e:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object p0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->e:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 13
    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->onSaveInstanceState(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const-string p0, "controller"

    .line 21
    .line 22
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    throw p0

    .line 27
    :cond_1
    return-void
.end method

.method public final onPrepareOptionsMenu(Landroid/view/Menu;)V
    .locals 5
    .annotation runtime Lai/d;
    .end annotation

    .line 1
    const-string v0, "menu"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_f

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getType()Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    goto/16 :goto_6

    .line 27
    .line 28
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    const/4 v1, 0x6

    .line 33
    if-ne v0, v1, :cond_f

    .line 34
    .line 35
    const v0, 0x7f0a03d9

    .line 36
    .line 37
    .line 38
    invoke-interface {p1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->u1()Z

    .line 43
    .line 44
    .line 45
    const/4 v1, 0x0

    .line 46
    if-eqz v0, :cond_4

    .line 47
    .line 48
    invoke-interface {v0}, Landroid/view/MenuItem;->getActionView()Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    if-eqz v2, :cond_4

    .line 53
    .line 54
    const v3, 0x7f0a03d8

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    check-cast v2, Landroid/widget/ImageView;

    .line 62
    .line 63
    if-eqz v2, :cond_4

    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->u1()Z

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-eqz v3, :cond_2

    .line 70
    .line 71
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    if-eqz v3, :cond_1

    .line 76
    .line 77
    const v4, 0x7f140255

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    goto :goto_0

    .line 85
    :cond_1
    move-object v3, v1

    .line 86
    goto :goto_0

    .line 87
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    if-eqz v3, :cond_1

    .line 92
    .line 93
    const v4, 0x7f140253

    .line 94
    .line 95
    .line 96
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    :goto_0
    invoke-virtual {v2, v3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->u1()Z

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    if-eqz v3, :cond_3

    .line 108
    .line 109
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    const v4, 0x7f0805e6

    .line 114
    .line 115
    .line 116
    invoke-virtual {v3, v4}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    goto :goto_1

    .line 121
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    const v4, 0x7f0805e5

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3, v4}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    :goto_1
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 133
    .line 134
    .line 135
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {v2}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-virtual {p0, v2}, Lcom/apple/android/music/profiles/GenericProfileFragment;->A1(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 144
    .line 145
    .line 146
    const/4 v2, 0x0

    .line 147
    const/4 v3, 0x1

    .line 148
    if-eqz v0, :cond_6

    .line 149
    .line 150
    invoke-static {}, LA/b;->g()Z

    .line 151
    .line 152
    .line 153
    move-result v4

    .line 154
    if-eqz v4, :cond_5

    .line 155
    .line 156
    sget-object v4, LQb/a;->a:LQb/a;

    .line 157
    .line 158
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    .line 160
    .line 161
    invoke-static {}, LQb/a;->j()Z

    .line 162
    .line 163
    .line 164
    move-result v4

    .line 165
    if-eqz v4, :cond_5

    .line 166
    .line 167
    move v4, v3

    .line 168
    goto :goto_2

    .line 169
    :cond_5
    move v4, v2

    .line 170
    :goto_2
    invoke-interface {v0, v4}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 171
    .line 172
    .line 173
    :cond_6
    const v0, 0x7f0a0871

    .line 174
    .line 175
    .line 176
    invoke-interface {p1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    if-eqz p1, :cond_a

    .line 181
    .line 182
    iget-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->k:Lk7/e;

    .line 183
    .line 184
    if-eqz v0, :cond_9

    .line 185
    .line 186
    invoke-virtual {v0}, Lk7/e;->a()Z

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    if-eqz v0, :cond_8

    .line 191
    .line 192
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    if-eqz v0, :cond_7

    .line 201
    .line 202
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    if-eqz v0, :cond_7

    .line 207
    .line 208
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getClassicalUrl()Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    goto :goto_3

    .line 213
    :cond_7
    move-object v0, v1

    .line 214
    :goto_3
    if-eqz v0, :cond_8

    .line 215
    .line 216
    move v0, v3

    .line 217
    goto :goto_4

    .line 218
    :cond_8
    move v0, v2

    .line 219
    :goto_4
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 220
    .line 221
    .line 222
    goto :goto_5

    .line 223
    :cond_9
    const-string p0, "classicalHelper"

    .line 224
    .line 225
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    throw v1

    .line 229
    :cond_a
    :goto_5
    if-eqz p1, :cond_f

    .line 230
    .line 231
    invoke-interface {p1}, Landroid/view/MenuItem;->isVisible()Z

    .line 232
    .line 233
    .line 234
    move-result p1

    .line 235
    if-ne p1, v3, :cond_f

    .line 236
    .line 237
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->y1()Z

    .line 238
    .line 239
    .line 240
    move-result p1

    .line 241
    if-eqz p1, :cond_f

    .line 242
    .line 243
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->y1()Z

    .line 244
    .line 245
    .line 246
    move-result p1

    .line 247
    if-nez p1, :cond_b

    .line 248
    .line 249
    goto :goto_6

    .line 250
    :cond_b
    iget-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->d:Landroid/view/View;

    .line 251
    .line 252
    const-string v0, "classicalPrestoTooltipViewLayout"

    .line 253
    .line 254
    if-eqz p1, :cond_e

    .line 255
    .line 256
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 257
    .line 258
    .line 259
    move-result p1

    .line 260
    if-eqz p1, :cond_f

    .line 261
    .line 262
    iget-object p1, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->d:Landroid/view/View;

    .line 263
    .line 264
    if-eqz p1, :cond_d

    .line 265
    .line 266
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 267
    .line 268
    .line 269
    iget-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 270
    .line 271
    sget-object v0, Lk7/f;->a:Ljava/lang/String;

    .line 272
    .line 273
    invoke-virtual {p1, v0}, LN8/d;->e(Ljava/lang/String;)LN8/c;

    .line 274
    .line 275
    .line 276
    move-result-object p1

    .line 277
    if-nez p1, :cond_c

    .line 278
    .line 279
    new-instance p1, LN8/c$b;

    .line 280
    .line 281
    invoke-direct {p1}, LN8/c$b;-><init>()V

    .line 282
    .line 283
    .line 284
    iput-object v0, p1, LN8/c$b;->a:Ljava/lang/String;

    .line 285
    .line 286
    iput-object v0, p1, LN8/c$b;->h:Ljava/lang/String;

    .line 287
    .line 288
    const-string v1, "bubbleTip"

    .line 289
    .line 290
    iput-object v1, p1, LN8/c$b;->b:Ljava/lang/String;

    .line 291
    .line 292
    const/4 v1, -0x1

    .line 293
    iput v1, p1, LN8/c$b;->d:I

    .line 294
    .line 295
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 296
    .line 297
    .line 298
    move-result-wide v1

    .line 299
    invoke-virtual {p1, v1, v2}, LN8/c$b;->b(J)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {p1}, LN8/c$b;->a()LN8/c;

    .line 303
    .line 304
    .line 305
    move-result-object p1

    .line 306
    iget-object v1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 307
    .line 308
    const-string v2, "0"

    .line 309
    .line 310
    invoke-virtual {v1, p1, v2}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    :cond_c
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 314
    .line 315
    invoke-virtual {p0, v0}, LN8/d;->b(Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    return-void

    .line 319
    :cond_d
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    throw v1

    .line 323
    :cond_e
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    throw v1

    .line 327
    :cond_f
    :goto_6
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "outState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isCurrentNavigationDestination()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->e:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 16
    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/r;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    const-string p0, "controller"

    .line 26
    .line 27
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    throw p0

    .line 32
    :cond_1
    return-void
.end method

.method public final onStart()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->e:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const-string v2, "controller"

    .line 8
    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMetricImpressionLogger()LN8/d;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v0, v3}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->setImpressionLogger(LN8/d;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->b:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->e:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 23
    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->getAdapter()Lcom/airbnb/epoxy/s;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/recyclerview/ExclusiveViewPoolEpoxyRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw v1

    .line 38
    :cond_1
    const-string p0, "recyclerView"

    .line 39
    .line 40
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw v1

    .line 44
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw v1
.end method

.method public final onTitleViewScrolled(IF)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    const v0, 0x7f0a0637

    .line 8
    .line 9
    .line 10
    if-ne p1, v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->e:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0, p1, p2}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->onTitleScrolled(IF)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const-string p0, "controller"

    .line 21
    .line 22
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    throw p0

    .line 27
    :cond_1
    :goto_0
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onTitleViewScrolled(IF)V

    .line 28
    .line 29
    .line 30
    :cond_2
    return-void
.end method

.method public final refreshViews()V
    .locals 0

    .line 1
    return-void
.end method

.method public final reload()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->setAddMusicMode(Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->w1()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final reloadFromFavoriteUpdateEvent(Lcom/apple/android/music/common/v0;)V
    .locals 1

    .line 1
    const-string v0, "newFavoriteStateItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object p1, Lcom/apple/android/music/profiles/GenericProfileViewModel$a;->GENERIC_PROFILE:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getPageResponse(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final s1()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->c:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/16 v1, 0x8

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 11
    .line 12
    sput-object v0, Lja/c;->Z:Ljava/lang/Boolean;

    .line 13
    .line 14
    sget-object v1, Lja/c;->a:Lja/c;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lja/c;->f()Lja/E0;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    sget-object v2, Lja/c;->A:LO2/e$a;

    .line 24
    .line 25
    invoke-virtual {v1, v2, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 29
    .line 30
    const-string v1, "FavoriteArtists"

    .line 31
    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0, v1}, LN8/d;->j(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->impressionLogger:LN8/d;

    .line 38
    .line 39
    invoke-virtual {p0, v1}, LN8/d;->l(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_1
    const-string p0, "favoriteToolbarTooltipViewLayout"

    .line 44
    .line 45
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    const/4 p0, 0x0

    .line 49
    throw p0
.end method

.method public final t1(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/16 v2, 0x2d

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    if-eqz p1, :cond_3

    .line 15
    .line 16
    sget-object v2, Lka/d;->a:Lai/t;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {p0, p1}, Lka/d$a;->g(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-lez p0, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    move v0, v1

    .line 36
    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    const/4 p0, 0x0

    .line 42
    :goto_1
    if-eqz p0, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    return p0

    .line 49
    :cond_3
    return v1
.end method

.method public final u1()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getLikeState()I

    .line 31
    .line 32
    .line 33
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    const/4 v0, 0x0

    .line 42
    if-eqz p0, :cond_2

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    const/4 v1, 0x1

    .line 49
    if-ne p0, v1, :cond_2

    .line 50
    .line 51
    return v1

    .line 52
    :cond_2
    return v0
.end method

.method public final uncheckCheckboxItemAtPosition(Ljava/lang/String;I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isVisible()Z

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isResumed()Z

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getLifecycle()Landroidx/lifecycle/u;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p2}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p2}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    check-cast p2, Ljava/util/Collection;

    .line 27
    .line 28
    invoke-static {p2}, Lkotlin/jvm/internal/J;->a(Ljava/lang/Object;)Ljava/util/Collection;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-interface {p2, p1}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getMGenericProfileResult()Landroidx/lifecycle/MediatorLiveData;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 48
    .line 49
    if-eqz p1, :cond_1

    .line 50
    .line 51
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 54
    .line 55
    if-eqz p1, :cond_1

    .line 56
    .line 57
    iget-object p2, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->e:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 58
    .line 59
    if-eqz p2, :cond_0

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getSelectedItemIds()Ljava/util/Set;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-virtual {p2, p1, v0, p0}, Lcom/airbnb/epoxy/Typed3EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_0
    const-string p0, "controller"

    .line 82
    .line 83
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    const/4 p0, 0x0

    .line 87
    throw p0

    .line 88
    :cond_1
    return-void
.end method

.method public final v1()Z
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->b:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_2

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    instance-of v1, p0, Lcom/airbnb/epoxy/s;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    move-object v0, p0

    .line 15
    check-cast v0, Lcom/airbnb/epoxy/s;

    .line 16
    .line 17
    :cond_0
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget p0, v0, Lcom/airbnb/epoxy/s;->l:I

    .line 20
    .line 21
    if-lez p0, :cond_1

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return p0

    .line 27
    :cond_2
    const-string p0, "recyclerView"

    .line 28
    .line 29
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v0
.end method

.method public final w1()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->g:Lcom/apple/android/music/profiles/U;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getMGenericProfileResult()Landroidx/lifecycle/MediatorLiveData;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sget-object v1, Lcom/apple/android/music/profiles/GenericProfileViewModel$a;->SIMPLIFIED_RESPONSE:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getPageResponse(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sget-object v1, Lcom/apple/android/music/profiles/GenericProfileViewModel$a;->GENERIC_PROFILE:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getPageResponse(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->h:Lcom/apple/android/music/collection/mediaapi/fragment/k;

    .line 54
    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getInvalidateMenuOptions()Landroidx/lifecycle/MutableLiveData;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 70
    .line 71
    .line 72
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->j:Lcom/apple/android/music/commerce/activities/j;

    .line 73
    .line 74
    if-eqz v0, :cond_3

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->getVm()Lcom/apple/android/music/profiles/GenericProfileViewModel;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v1}, Lcom/apple/android/music/profiles/GenericProfileViewModel;->getPushNotificationEnablerError()Landroidx/lifecycle/MutableLiveData;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-virtual {v1, p0, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 89
    .line 90
    .line 91
    :cond_3
    return-void
.end method

.method public final x1()Z
    .locals 1

    .line 1
    invoke-static {}, Lja/c;->d()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, LA/b;->g()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object v0, LQb/a;->a:LQb/a;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    invoke-static {}, LQb/a;->j()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    if-nez p0, :cond_0

    .line 29
    .line 30
    const/4 p0, 0x1

    .line 31
    return p0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return p0
.end method

.method public final y1()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles/GenericProfileFragment;->x1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lja/c;->c()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->isAddMusicMode()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method public final z1(Lcom/apple/android/music/pushnotifications/fragment/NotificationUpsellType;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;->DIALOG_NOTIFICATIONS_UPSELL:Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;

    .line 7
    .line 8
    const-string v2, "dialog_overlay"

    .line 9
    .line 10
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 11
    .line 12
    .line 13
    const-string v1, "notificationUpsellDialogType"

    .line 14
    .line 15
    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 16
    .line 17
    .line 18
    const-string p1, "intent_key_content_type"

    .line 19
    .line 20
    const/4 v1, 0x6

    .line 21
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 22
    .line 23
    .line 24
    sget p1, Lcom/apple/android/music/utils/f1;->a:I

    .line 25
    .line 26
    const-string p1, "startEnterTransition"

    .line 27
    .line 28
    const v1, 0x7f010014

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 32
    .line 33
    .line 34
    const-string p1, "startExitTransition"

    .line 35
    .line 36
    const v1, 0x7f01000e

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 40
    .line 41
    .line 42
    const-string p1, "finishEnterTransition"

    .line 43
    .line 44
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    const-string p1, "finishExitTransition"

    .line 48
    .line 49
    const v1, 0x7f01000f

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, p1, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-nez p0, :cond_0

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    invoke-static {}, LM9/i;->a()LM9/i;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    instance-of p1, p0, LM9/m;

    .line 70
    .line 71
    if-eqz p1, :cond_1

    .line 72
    .line 73
    const-class p1, Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;

    .line 74
    .line 75
    invoke-static {v0, v2, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->l(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Class;)Ljava/io/Serializable;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    check-cast p1, Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;

    .line 80
    .line 81
    invoke-static {p1}, Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;->getFragmentForRequestCode(Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;)Landroidx/fragment/app/o;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    new-instance v1, LM9/q;

    .line 86
    .line 87
    const/4 v2, 0x0

    .line 88
    invoke-direct {v1, v2}, LM9/q;-><init>(Z)V

    .line 89
    .line 90
    .line 91
    invoke-static {p0, p1, v0, v1}, LM9/i;->b(Landroid/content/Context;Landroidx/fragment/app/o;Landroid/os/Bundle;LM9/q;)V

    .line 92
    .line 93
    .line 94
    :cond_1
    :goto_0
    return-void
.end method
