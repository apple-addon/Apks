.class public final Lcom/apple/android/music/common/actionsheet/d0;
.super Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/actionsheet/d0$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/common/actionsheet/d0;",
        "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;",
        "<init>",
        "()V",
        "a",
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
.field public static final synthetic L:I


# instance fields
.field public final H:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/common/actionsheet/d0$b;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/actionsheet/d0$b;-><init>(Lcom/apple/android/music/common/actionsheet/d0;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/common/actionsheet/d0$c;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/common/actionsheet/d0$c;-><init>(Lcom/apple/android/music/common/actionsheet/d0$b;)V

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
    const-class v2, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/common/actionsheet/d0$d;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/common/actionsheet/d0$d;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/common/actionsheet/d0$e;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/common/actionsheet/d0$e;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/common/actionsheet/d0$f;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/common/actionsheet/d0$f;-><init>(Lcom/apple/android/music/common/actionsheet/d0;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/d0;->H:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 4

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 7
    .line 8
    const v0, 0x7f0d0738

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const-string p2, "inflate(...)"

    .line 17
    .line 18
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 22
    .line 23
    const p2, 0x7f0a0094

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    const-string p3, "findViewById(...)"

    .line 31
    .line 32
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    check-cast p2, Lcom/airbnb/epoxy/EpoxyRecyclerView;

    .line 36
    .line 37
    iget-object p3, p0, Lcom/apple/android/music/common/actionsheet/d0;->H:Landroidx/lifecycle/d0;

    .line 38
    .line 39
    invoke-virtual {p3}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 44
    .line 45
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->parseArguments(Landroid/os/Bundle;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p3}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getEventsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    new-instance v2, Lcom/apple/android/music/common/actionsheet/b0;

    .line 67
    .line 68
    const/4 v3, 0x0

    .line 69
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/common/actionsheet/b0;-><init>(Landroidx/fragment/app/o;I)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 73
    .line 74
    .line 75
    invoke-static {}, Lcom/apple/android/music/common/actionsheet/d0$a;->values()[Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    new-instance v1, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;

    .line 80
    .line 81
    invoke-virtual {p3}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p3

    .line 85
    check-cast p3, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 86
    .line 87
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    const-string v3, "requireActivity(...)"

    .line 92
    .line 93
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-direct {v1, p3, v2}, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;-><init>(Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;Landroid/content/Context;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p2, v1}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->setData([Lcom/apple/android/music/common/actionsheet/d0$a;)V

    .line 103
    .line 104
    .line 105
    sget-object p2, Lcom/apple/android/music/playback/SleepTimer;->Companion:Lcom/apple/android/music/playback/SleepTimer$Companion;

    .line 106
    .line 107
    invoke-virtual {p2}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getOnFinishLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    new-instance p3, Lcom/apple/android/music/common/actionsheet/c0;

    .line 116
    .line 117
    invoke-direct {p3, v1, v0}, Lcom/apple/android/music/common/actionsheet/c0;-><init>(Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;[Lcom/apple/android/music/common/actionsheet/d0$a;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p2, p0, p3}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 121
    .line 122
    .line 123
    return-object p1
.end method
