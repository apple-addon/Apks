.class public final Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;
.super Lcom/apple/android/music/common/BaseActivityFragment;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;",
        "Lcom/apple/android/music/common/BaseActivityFragment;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/social/viewmodel/b;",
        "uiState",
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
.field public static final synthetic b:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseActivityFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LI/q0;

    .line 5
    .line 6
    const/4 v1, 0x5

    .line 7
    invoke-direct {v0, p0, v1}, LI/q0;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment$b;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment$b;-><init>(Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;)V

    .line 13
    .line 14
    .line 15
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 16
    .line 17
    new-instance v3, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment$c;

    .line 18
    .line 19
    invoke-direct {v3, v1}, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment$c;-><init>(Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment$b;)V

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
    const-class v3, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 29
    .line 30
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    new-instance v3, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment$d;

    .line 35
    .line 36
    invoke-direct {v3, v1}, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment$d;-><init>(Lai/k;)V

    .line 37
    .line 38
    .line 39
    new-instance v4, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment$e;

    .line 40
    .line 41
    invoke-direct {v4, v1}, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment$e;-><init>(Lai/k;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;->a:Landroidx/lifecycle/d0;

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "SocialOnBoarding"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "AppleMusicFriends-FindFriends"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Picker"

    .line 2
    .line 3
    return-object p0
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
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const/4 p2, 0x0

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    invoke-static {p1, p2}, Lx2/T;->a(Landroid/view/Window;Z)V

    .line 23
    .line 24
    .line 25
    :cond_0
    new-instance p1, Landroidx/compose/ui/platform/ComposeView;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object p3

    .line 31
    const-string v0, "requireContext(...)"

    .line 32
    .line 33
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const/4 v0, 0x6

    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-direct {p1, p3, v1, v0, p2}, Landroidx/compose/ui/platform/ComposeView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 39
    .line 40
    .line 41
    sget-object p2, Lp1/i1$c;->a:Lp1/i1$c;

    .line 42
    .line 43
    invoke-virtual {p1, p2}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 44
    .line 45
    .line 46
    new-instance p2, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment$a;

    .line 47
    .line 48
    invoke-direct {p2, p0}, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment$a;-><init>(Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;)V

    .line 49
    .line 50
    .line 51
    new-instance p0, LH0/h;

    .line 52
    .line 53
    const p3, 0x2c0a9083

    .line 54
    .line 55
    .line 56
    const/4 v0, 0x1

    .line 57
    invoke-direct {p0, p3, p2, v0}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, p0}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 61
    .line 62
    .line 63
    return-object p1
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;->r1()Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->getActionFailed()Landroidx/lifecycle/H;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, LO/b0;

    .line 22
    .line 23
    const/4 v2, 0x4

    .line 24
    invoke-direct {v1, p1, v2, p0}, LO/b0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    new-instance p1, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment$sam$androidx_lifecycle_Observer$0;

    .line 28
    .line 29
    invoke-direct {p1, v1}, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, v0, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;->r1()Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;->loadFollowRequests()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final r1()Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/SocialProfileFollowRequestsFragment;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileFollowViewModel;

    .line 8
    .line 9
    return-object p0
.end method
