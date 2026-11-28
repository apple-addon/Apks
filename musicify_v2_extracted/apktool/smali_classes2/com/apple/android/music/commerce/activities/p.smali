.class public Lcom/apple/android/music/commerce/activities/p;
.super Lk/d;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/activities/p;",
        "Lk/d;",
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
.field public static final synthetic i0:I


# instance fields
.field public final d0:Landroidx/lifecycle/d0;

.field public final e0:Landroidx/lifecycle/d0;

.field public f0:LNj/J0;

.field public g0:Landroidx/compose/ui/platform/ComposeView;

.field public final h0:Lh/g;


# direct methods
.method public constructor <init>()V
    .locals 6

    .line 1
    invoke-direct {p0}, Lk/d;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/commerce/activities/p$a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/commerce/activities/p$a;-><init>(Lcom/apple/android/music/commerce/activities/p;)V

    .line 7
    .line 8
    .line 9
    new-instance v1, Landroidx/lifecycle/d0;

    .line 10
    .line 11
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 12
    .line 13
    const-class v3, Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    new-instance v4, Lcom/apple/android/music/commerce/activities/p$b;

    .line 20
    .line 21
    invoke-direct {v4, p0}, Lcom/apple/android/music/commerce/activities/p$b;-><init>(Lcom/apple/android/music/commerce/activities/p;)V

    .line 22
    .line 23
    .line 24
    new-instance v5, Lcom/apple/android/music/commerce/activities/p$c;

    .line 25
    .line 26
    invoke-direct {v5, p0}, Lcom/apple/android/music/commerce/activities/p$c;-><init>(Lcom/apple/android/music/commerce/activities/p;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {v1, v3, v4, v0, v5}, Landroidx/lifecycle/d0;-><init>(Lvi/d;Loi/a;Loi/a;Loi/a;)V

    .line 30
    .line 31
    .line 32
    iput-object v1, p0, Lcom/apple/android/music/commerce/activities/p;->d0:Landroidx/lifecycle/d0;

    .line 33
    .line 34
    new-instance v0, Lcom/apple/android/music/commerce/activities/p$d;

    .line 35
    .line 36
    invoke-direct {v0, p0}, Lcom/apple/android/music/commerce/activities/p$d;-><init>(Lcom/apple/android/music/commerce/activities/p;)V

    .line 37
    .line 38
    .line 39
    new-instance v1, Landroidx/lifecycle/d0;

    .line 40
    .line 41
    const-class v3, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;

    .line 42
    .line 43
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    new-instance v3, Lcom/apple/android/music/commerce/activities/p$e;

    .line 48
    .line 49
    invoke-direct {v3, p0}, Lcom/apple/android/music/commerce/activities/p$e;-><init>(Lcom/apple/android/music/commerce/activities/p;)V

    .line 50
    .line 51
    .line 52
    new-instance v4, Lcom/apple/android/music/commerce/activities/p$f;

    .line 53
    .line 54
    invoke-direct {v4, p0}, Lcom/apple/android/music/commerce/activities/p$f;-><init>(Lcom/apple/android/music/commerce/activities/p;)V

    .line 55
    .line 56
    .line 57
    invoke-direct {v1, v2, v3, v0, v4}, Landroidx/lifecycle/d0;-><init>(Lvi/d;Loi/a;Loi/a;Loi/a;)V

    .line 58
    .line 59
    .line 60
    iput-object v1, p0, Lcom/apple/android/music/commerce/activities/p;->e0:Landroidx/lifecycle/d0;

    .line 61
    .line 62
    new-instance v0, Li/f;

    .line 63
    .line 64
    invoke-direct {v0}, Li/a;-><init>()V

    .line 65
    .line 66
    .line 67
    new-instance v1, LI3/G;

    .line 68
    .line 69
    const/4 v2, 0x4

    .line 70
    invoke-direct {v1, p0, v2}, LI3/G;-><init>(Ljava/lang/Object;I)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v0, v1}, Le/i;->L(Li/a;Lh/b;)Lh/c;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Lh/g;

    .line 78
    .line 79
    iput-object v0, p0, Lcom/apple/android/music/commerce/activities/p;->h0:Lh/g;

    .line 80
    .line 81
    return-void
.end method

.method public static T(Landroidx/compose/ui/platform/ComposeView;)V
    .locals 1

    .line 1
    const-string v0, "composeView"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lp1/i1$c;->a:Lp1/i1$c;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Lp1/a;->setViewCompositionStrategy(Lp1/i1;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/apple/android/music/commerce/activities/b;->b:LH0/h;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroidx/compose/ui/platform/ComposeView;->setContent(Loi/p;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final S()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/p;->g0:Landroidx/compose/ui/platform/ComposeView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/compose/ui/platform/ComposeView;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x6

    .line 10
    invoke-direct {v0, p0, v1, v3, v2}, Landroidx/compose/ui/platform/ComposeView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 11
    .line 12
    .line 13
    new-instance v1, Landroid/view/ViewGroup$LayoutParams;

    .line 14
    .line 15
    const/4 v2, -0x1

    .line 16
    invoke-direct {v1, v2, v2}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0, v1}, Lk/d;->addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 20
    .line 21
    .line 22
    invoke-static {v0}, Lcom/apple/android/music/commerce/activities/p;->T(Landroidx/compose/ui/platform/ComposeView;)V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/apple/android/music/commerce/activities/p;->g0:Landroidx/compose/ui/platform/ComposeView;

    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final U()Lcom/apple/android/music/account/DialogConnectorViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/activities/p;->d0:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final V()Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/activities/p;->e0:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final W(Lcom/apple/android/music/utils/K0;)V
    .locals 4

    .line 1
    const-string v0, "storepageBuildParams"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p1, Lcom/apple/android/music/utils/K0;->a:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/apple/android/music/utils/J0;->b(Ljava/lang/String;)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 13
    .line 14
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    const v2, 0x7f0a02f3

    .line 26
    .line 27
    .line 28
    if-eq v1, v2, :cond_1

    .line 29
    .line 30
    const-string v2, "pageType"

    .line 31
    .line 32
    invoke-static {v2, v0}, LF9/g;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object v2, p1, Lcom/apple/android/music/utils/K0;->d:Ljava/util/HashMap;

    .line 37
    .line 38
    const-string v3, "pageParams"

    .line 39
    .line 40
    invoke-virtual {v0, v3, v2}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 41
    .line 42
    .line 43
    iget-boolean v2, p1, Lcom/apple/android/music/utils/K0;->f:Z

    .line 44
    .line 45
    const-string v3, "key_preselectfamilyplan"

    .line 46
    .line 47
    invoke-virtual {v0, v3, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p1, Lcom/apple/android/music/utils/K0;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 51
    .line 52
    if-eqz p1, :cond_0

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    const-string v2, "artwork_url"

    .line 58
    .line 59
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    invoke-virtual {v0, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string v2, "adamId"

    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-virtual {v0, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 76
    .line 77
    .line 78
    const-string v2, "intent_key_content_type"

    .line 79
    .line 80
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    invoke-virtual {v0, v2, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 85
    .line 86
    .line 87
    :cond_0
    const/4 p1, 0x4

    .line 88
    invoke-static {p0, v1, v0, p1}, LM9/p;->d(Landroid/content/Context;ILandroid/os/Bundle;I)V

    .line 89
    .line 90
    .line 91
    :cond_1
    return-void
.end method

.method public final X()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/p;->f0:LNj/J0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LNj/x0;->isActive()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lcom/apple/android/music/commerce/activities/p$g;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/commerce/activities/p$g;-><init>(Lcom/apple/android/music/commerce/activities/p;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    const/4 v3, 0x3

    .line 27
    invoke-static {v0, v2, v2, v1, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/apple/android/music/commerce/activities/p;->f0:LNj/J0;

    .line 32
    .line 33
    return-void
.end method

.method public final Y()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/p;->f0:LNj/J0;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iput-object v1, p0, Lcom/apple/android/music/commerce/activities/p;->f0:LNj/J0;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/commerce/activities/p;->g0:Landroidx/compose/ui/platform/ComposeView;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    instance-of v3, v2, Landroid/view/ViewGroup;

    .line 23
    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    check-cast v2, Landroid/view/ViewGroup;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move-object v2, v1

    .line 30
    :goto_0
    if-eqz v2, :cond_2

    .line 31
    .line 32
    invoke-virtual {v2, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 33
    .line 34
    .line 35
    :cond_2
    iput-object v1, p0, Lcom/apple/android/music/commerce/activities/p;->g0:Landroidx/compose/ui/platform/ComposeView;

    .line 36
    .line 37
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/t;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/p;->X()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
