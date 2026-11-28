.class public final synthetic Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Landroidx/lifecycle/MediatorLiveData;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/lifecycle/d0;


# direct methods
.method public synthetic constructor <init>(Landroidx/lifecycle/MediatorLiveData;ZZLandroidx/lifecycle/d0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/c;->a:Landroidx/lifecycle/MediatorLiveData;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/c;->b:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/c;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/c;->d:Landroidx/lifecycle/d0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/c;->d:Landroidx/lifecycle/d0;

    .line 8
    .line 9
    iget-boolean v1, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/c;->b:Z

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavTabsHeight()Landroidx/lifecycle/MutableLiveData;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/lang/Integer;

    .line 29
    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move v1, v2

    .line 38
    :goto_0
    add-int/2addr p1, v1

    .line 39
    iget-boolean v1, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/c;->c:Z

    .line 40
    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveMiniPlayerHeight()Landroidx/lifecycle/MutableLiveData;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Ljava/lang/Integer;

    .line 58
    .line 59
    if-eqz v0, :cond_1

    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    :cond_1
    add-int/2addr p1, v2

    .line 66
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iget-object p0, p0, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/c;->a:Landroidx/lifecycle/MediatorLiveData;

    .line 71
    .line 72
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0
.end method
