.class public final Lcom/apple/android/music/replay/ReplayFragment$f;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/replay/ReplayFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.replay.ReplayFragment$onViewCreated$1$1"
    f = "ReplayFragment.kt"
    l = {
        0xd7
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lkotlin/jvm/internal/F;

.field public b:I

.field public final synthetic c:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lcom/apple/android/music/common/actionsheet/v;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lcom/apple/android/music/replay/ReplayFragment;

.field public final synthetic e:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/F;Lcom/apple/android/music/replay/ReplayFragment;Lkotlin/jvm/internal/F;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/F<",
            "Lcom/apple/android/music/common/actionsheet/v;",
            ">;",
            "Lcom/apple/android/music/replay/ReplayFragment;",
            "Lkotlin/jvm/internal/F<",
            "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/replay/ReplayFragment$f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/replay/ReplayFragment$f;->c:Lkotlin/jvm/internal/F;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/replay/ReplayFragment$f;->d:Lcom/apple/android/music/replay/ReplayFragment;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/replay/ReplayFragment$f;->e:Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/replay/ReplayFragment$f;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/replay/ReplayFragment$f;->d:Lcom/apple/android/music/replay/ReplayFragment;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/replay/ReplayFragment$f;->e:Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/replay/ReplayFragment$f;->c:Lkotlin/jvm/internal/F;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/replay/ReplayFragment$f;-><init>(Lkotlin/jvm/internal/F;Lcom/apple/android/music/replay/ReplayFragment;Lkotlin/jvm/internal/F;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/replay/ReplayFragment$f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/replay/ReplayFragment$f;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/replay/ReplayFragment$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/replay/ReplayFragment$f;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/replay/ReplayFragment$f;->d:Lcom/apple/android/music/replay/ReplayFragment;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/replay/ReplayFragment$f;->c:Lkotlin/jvm/internal/F;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v4, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/music/replay/ReplayFragment$f;->a:Lkotlin/jvm/internal/F;

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, v2, Lcom/apple/android/music/replay/ReplayFragment;->g:Landroidx/lifecycle/MutableLiveData;

    .line 32
    .line 33
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iput-object v3, p0, Lcom/apple/android/music/replay/ReplayFragment$f;->a:Lkotlin/jvm/internal/F;

    .line 38
    .line 39
    iput v4, p0, Lcom/apple/android/music/replay/ReplayFragment$f;->b:I

    .line 40
    .line 41
    invoke-static {p1, v1, p0}, Lcom/apple/android/music/common/views/G;->g(Landroidx/lifecycle/H;Landroidx/lifecycle/C;Lgi/c;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-ne p1, v0, :cond_2

    .line 46
    .line 47
    return-object v0

    .line 48
    :cond_2
    move-object v0, v3

    .line 49
    :goto_0
    iput-object p1, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 50
    .line 51
    new-instance p1, Lcom/apple/android/music/replay/ReplayFragment$f$a;

    .line 52
    .line 53
    iget-object p0, p0, Lcom/apple/android/music/replay/ReplayFragment$f;->e:Lkotlin/jvm/internal/F;

    .line 54
    .line 55
    invoke-direct {p1, v2, v3, p0}, Lcom/apple/android/music/replay/ReplayFragment$f$a;-><init>(Lcom/apple/android/music/replay/ReplayFragment;Lkotlin/jvm/internal/F;Lkotlin/jvm/internal/F;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, v3, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, Lcom/apple/android/music/common/actionsheet/v;

    .line 61
    .line 62
    if-eqz v0, :cond_3

    .line 63
    .line 64
    iget-object v0, v0, Lcom/apple/android/music/common/actionsheet/v;->U:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 65
    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    invoke-virtual {v0, p1}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->x(Lcom/google/android/material/bottomsheet/BottomSheetBehavior$c;)V

    .line 69
    .line 70
    .line 71
    :cond_3
    iput-object p1, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 72
    .line 73
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0
.end method
