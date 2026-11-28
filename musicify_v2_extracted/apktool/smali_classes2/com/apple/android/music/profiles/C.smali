.class public final Lcom/apple/android/music/profiles/C;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
    c = "com.apple.android.music.profiles.CuratorLabelFragment$PageContent$1$1$1$1"
    f = "CuratorLabelFragment.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles/CuratorLabelFragment;

.field public final synthetic b:Lcom/apple/android/music/profiles/W$d;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/profiles/CuratorLabelFragment;Lcom/apple/android/music/profiles/W$d;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/profiles/CuratorLabelFragment;",
            "Lcom/apple/android/music/profiles/W$d;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/profiles/C;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/profiles/C;->a:Lcom/apple/android/music/profiles/CuratorLabelFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/profiles/C;->b:Lcom/apple/android/music/profiles/W$d;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance p1, Lcom/apple/android/music/profiles/C;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/profiles/C;->a:Lcom/apple/android/music/profiles/CuratorLabelFragment;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/profiles/C;->b:Lcom/apple/android/music/profiles/W$d;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/profiles/C;-><init>(Lcom/apple/android/music/profiles/CuratorLabelFragment;Lcom/apple/android/music/profiles/W$d;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/profiles/C;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/profiles/C;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles/C;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    sget p1, Lcom/apple/android/music/profiles/CuratorLabelFragment;->c:I

    .line 7
    .line 8
    iget-object p1, p0, Lcom/apple/android/music/profiles/C;->a:Lcom/apple/android/music/profiles/CuratorLabelFragment;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/common/BaseActivityFragment;->getFloatingElementsViewModel()Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object p0, p0, Lcom/apple/android/music/profiles/C;->b:Lcom/apple/android/music/profiles/W$d;

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/profiles/W$d;->c:Lcom/apple/android/music/profiles/d0;

    .line 17
    .line 18
    iget-boolean v0, p0, Lcom/apple/android/music/profiles/d0;->f:Z

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-boolean p0, p0, Lcom/apple/android/music/profiles/d0;->h:Z

    .line 23
    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    sget-object p0, Lcom/apple/android/music/viewmodel/h;->DARK:Lcom/apple/android/music/viewmodel/h;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    sget-object p0, Lcom/apple/android/music/viewmodel/h;->LIGHT:Lcom/apple/android/music/viewmodel/h;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    sget-object p0, Lcom/apple/android/music/viewmodel/h;->AUTO:Lcom/apple/android/music/viewmodel/h;

    .line 33
    .line 34
    :goto_0
    invoke-virtual {p1, p0}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setSystemBarAppearance(Lcom/apple/android/music/viewmodel/h;)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0
.end method
