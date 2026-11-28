.class public final Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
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
    c = "com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$1"
    f = "BaseCollectionViewModel.kt"
    l = {
        0x169
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$a;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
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
    new-instance p1, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$a;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$a;-><init>(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 3
    .line 4
    iget v2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$a;->a:I

    .line 5
    .line 6
    if-eqz v2, :cond_1

    .line 7
    .line 8
    if-ne v2, v0, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$a;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getContainerState()LQj/x0;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    new-instance v3, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$a$b;

    .line 32
    .line 33
    invoke-direct {v3, v2}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$a$b;-><init>(LQj/x0;)V

    .line 34
    .line 35
    .line 36
    invoke-static {p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->access$getContainerLibraryAttributes(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)LQj/n0;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    const/4 v4, 0x2

    .line 41
    new-array v4, v4, [LQj/g;

    .line 42
    .line 43
    const/4 v5, 0x0

    .line 44
    aput-object v3, v4, v5

    .line 45
    .line 46
    aput-object v2, v4, v0

    .line 47
    .line 48
    sget v2, LQj/O;->a:I

    .line 49
    .line 50
    invoke-static {v4}, Lbi/n;->K([Ljava/lang/Object;)Ljava/lang/Iterable;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    new-instance v3, LRj/l;

    .line 55
    .line 56
    sget-object v4, Lei/f;->a:Lei/f;

    .line 57
    .line 58
    sget-object v5, LPj/a;->SUSPEND:LPj/a;

    .line 59
    .line 60
    const/4 v6, -0x2

    .line 61
    invoke-direct {v3, v2, v4, v6, v5}, LRj/l;-><init>(Ljava/lang/Iterable;Lei/e;ILPj/a;)V

    .line 62
    .line 63
    .line 64
    new-instance v2, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$a$a;

    .line 65
    .line 66
    invoke-direct {v2, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$a$a;-><init>(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)V

    .line 67
    .line 68
    .line 69
    iput v0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$a;->a:I

    .line 70
    .line 71
    invoke-virtual {v3, v2, p0}, LRj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    if-ne p0, v1, :cond_2

    .line 76
    .line 77
    return-object v1

    .line 78
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    return-object p0
.end method
