.class public final Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/fragment/MusicContentFragment;->i(LJ4/x;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Landroidx/lifecycle/C;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "com/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1",
        "Landroidx/lifecycle/K;",
        "Landroidx/lifecycle/C;",
        "value",
        "",
        "onChanged",
        "(Landroidx/lifecycle/C;)V",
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
.field final synthetic $browser:LJ4/x;

.field final synthetic this$0:Lcom/apple/android/music/common/fragment/MusicContentFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;LJ4/x;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;->this$0:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;->$browser:LJ4/x;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/common/fragment/MusicContentFragment;Ljava/lang/Integer;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;->onChanged$lambda$1(Lcom/apple/android/music/common/fragment/MusicContentFragment;Ljava/lang/Integer;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/android/music/common/fragment/MusicContentFragment;Ljava/lang/Integer;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;->onChanged$lambda$2(Lcom/apple/android/music/common/fragment/MusicContentFragment;Ljava/lang/Integer;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lcom/apple/android/music/common/fragment/MusicContentFragment;Ljava/lang/Integer;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;->onChanged$lambda$0(Lcom/apple/android/music/common/fragment/MusicContentFragment;Ljava/lang/Integer;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final onChanged$lambda$0(Lcom/apple/android/music/common/fragment/MusicContentFragment;Ljava/lang/Integer;)Lkotlin/Unit;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavTabsHeight()Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Integer;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v0, v1

    .line 24
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Ljava/lang/Integer;

    .line 37
    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move v2, v1

    .line 46
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 47
    .line 48
    if-eqz p0, :cond_2

    .line 49
    .line 50
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    add-int/2addr p1, v0

    .line 55
    add-int/2addr p1, v2

    .line 56
    invoke-virtual {p0, p1, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->L(IZ)V

    .line 57
    .line 58
    .line 59
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
    .line 61
    return-object p0
.end method

.method private static final onChanged$lambda$1(Lcom/apple/android/music/common/fragment/MusicContentFragment;Ljava/lang/Integer;)Lkotlin/Unit;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveMiniPlayerHeight()Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Integer;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v0, v1

    .line 24
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Ljava/lang/Integer;

    .line 37
    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move v2, v1

    .line 46
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 47
    .line 48
    if-eqz p0, :cond_2

    .line 49
    .line 50
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    add-int/2addr p1, v0

    .line 58
    add-int/2addr p1, v2

    .line 59
    invoke-virtual {p0, p1, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->L(IZ)V

    .line 60
    .line 61
    .line 62
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0
.end method

.method private static final onChanged$lambda$2(Lcom/apple/android/music/common/fragment/MusicContentFragment;Ljava/lang/Integer;)Lkotlin/Unit;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveMiniPlayerHeight()Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Integer;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v0, v1

    .line 24
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavTabsHeight()Landroidx/lifecycle/MutableLiveData;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Ljava/lang/Integer;

    .line 37
    .line 38
    if-eqz v2, :cond_1

    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move v2, v1

    .line 46
    :goto_1
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 47
    .line 48
    if-eqz p0, :cond_2

    .line 49
    .line 50
    add-int/2addr v0, v2

    .line 51
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    add-int/2addr p1, v0

    .line 59
    invoke-virtual {p0, p1, v1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->L(IZ)V

    .line 60
    .line 61
    .line 62
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0
.end method


# virtual methods
.method public onChanged(Landroidx/lifecycle/C;)V
    .locals 5

    const/4 v0, 0x4

    const-string v1, "value"

    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    move-result-object v1

    new-instance v2, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a;

    iget-object v3, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;->this$0:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    const/4 v4, 0x0

    invoke-direct {v2, p1, v3, v4}, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1$a;-><init>(Landroidx/lifecycle/C;Lcom/apple/android/music/common/fragment/MusicContentFragment;Lkotlin/coroutines/Continuation;)V

    const/4 v3, 0x3

    invoke-static {v1, v4, v4, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;->this$0:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 4
    invoke-virtual {v1}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    move-result-object v1

    .line 5
    invoke-virtual {v1}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveMiniPlayerHeight()Landroidx/lifecycle/MutableLiveData;

    move-result-object v1

    iget-object v2, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;->this$0:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    new-instance v3, LR4/i;

    const/4 v4, 0x6

    invoke-direct {v3, v2, v4}, LR4/i;-><init>(Ljava/lang/Object;I)V

    new-instance v2, Lcom/apple/android/music/common/fragment/MusicContentFragment$sam$androidx_lifecycle_Observer$0;

    invoke-direct {v2, v3}, Lcom/apple/android/music/common/fragment/MusicContentFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    invoke-virtual {v1, p1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 6
    iget-object v1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;->this$0:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 7
    invoke-virtual {v1}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    move-result-object v1

    .line 8
    invoke-virtual {v1}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavTabsHeight()Landroidx/lifecycle/MutableLiveData;

    move-result-object v1

    iget-object v2, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;->this$0:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    new-instance v3, LL0/g;

    invoke-direct {v3, v2, v0}, LL0/g;-><init>(Ljava/lang/Object;I)V

    new-instance v2, Lcom/apple/android/music/common/fragment/MusicContentFragment$sam$androidx_lifecycle_Observer$0;

    invoke-direct {v2, v3}, Lcom/apple/android/music/common/fragment/MusicContentFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    invoke-virtual {v1, p1, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 9
    iget-object v1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;->this$0:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 10
    invoke-virtual {v1}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->r1()Lcom/apple/android/music/common/MainActivityViewModel;

    move-result-object v1

    .line 11
    invoke-virtual {v1}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavBarHeight()Landroidx/lifecycle/MutableLiveData;

    move-result-object v1

    iget-object v2, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;->this$0:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    new-instance v3, LR4/j;

    invoke-direct {v3, v2, v0}, LR4/j;-><init>(Ljava/lang/Object;I)V

    new-instance v0, Lcom/apple/android/music/common/fragment/MusicContentFragment$sam$androidx_lifecycle_Observer$0;

    invoke-direct {v0, v3}, Lcom/apple/android/music/common/fragment/MusicContentFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    invoke-virtual {v1, p1, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 12
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;->this$0:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 13
    invoke-static {}, LA/b;->g()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 14
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;->$browser:LJ4/x;

    invoke-virtual {p0}, LJ4/B;->c()Lz3/w;

    move-result-object p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    invoke-static {p1, p0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->j1(Lcom/apple/android/music/common/fragment/MusicContentFragment;Z)V

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroidx/lifecycle/C;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1;->onChanged(Landroidx/lifecycle/C;)V

    return-void
.end method
