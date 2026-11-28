.class public final Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;
.super Landroidx/fragment/app/DialogFragment;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;",
        "Landroidx/fragment/app/DialogFragment;",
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
.field public a:Z

.field public final b:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/DialogFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v1, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment$c;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment$c;-><init>(Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment$d;

    .line 18
    .line 19
    invoke-direct {v2, p0}, Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment$d;-><init>(Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment$e;

    .line 23
    .line 24
    invoke-direct {v3, p0}, Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment$e;-><init>(Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;->b:Landroidx/lifecycle/d0;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final getTheme()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const v1, 0x7f050015

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-ne v0, v1, :cond_0

    .line 22
    .line 23
    invoke-super {p0}, Landroidx/fragment/app/DialogFragment;->getTheme()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    return p0

    .line 28
    :cond_0
    const p0, 0x7f15001e

    .line 29
    .line 30
    .line 31
    return p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getLifecycle()Landroidx/lifecycle/u;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    new-instance v0, Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment$a;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment$a;-><init>(Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    const-string p2, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Landroidx/compose/ui/platform/ComposeView;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    const-string p3, "requireContext(...)"

    .line 13
    .line 14
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/4 p3, 0x0

    .line 18
    const/4 v0, 0x6

    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-direct {p1, p2, p3, v0, v1}, Landroidx/compose/ui/platform/ComposeView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 21
    .line 22
    .line 23
    sget-object p2, Lp1/i1$c;->a:Lp1/i1$c;

    .line 24
    .line 25
    invoke-virtual {p1, p2}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v1}, Landroidx/fragment/app/DialogFragment;->setCancelable(Z)V

    .line 29
    .line 30
    .line 31
    new-instance p2, Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment$b;

    .line 32
    .line 33
    invoke-direct {p2, p0}, Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment$b;-><init>(Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;)V

    .line 34
    .line 35
    .line 36
    new-instance p0, LH0/h;

    .line 37
    .line 38
    const p3, 0x295709

    .line 39
    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    invoke-direct {p0, p3, p2, v0}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, p0}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 46
    .line 47
    .line 48
    return-object p1
.end method
