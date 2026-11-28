.class public final Lcom/apple/android/music/concerts/ConcertHubViewModel$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/concerts/ConcertHubViewModel;->determineShowTooltip(Lj8/C;Lj8/B;)V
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
    c = "com.apple.android.music.concerts.ConcertHubViewModel$determineShowTooltip$1"
    f = "ConcertHubViewModel.kt"
    l = {
        0x10b,
        0x10d
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/android/music/concerts/ConcertHubViewModel;

.field public final synthetic d:Lj8/C;


# direct methods
.method public constructor <init>(ZLcom/apple/android/music/concerts/ConcertHubViewModel;Lj8/C;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lcom/apple/android/music/concerts/ConcertHubViewModel;",
            "Lj8/C;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/concerts/ConcertHubViewModel$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$b;->b:Z

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$b;->c:Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$b;->d:Lj8/C;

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
    new-instance p1, Lcom/apple/android/music/concerts/ConcertHubViewModel$b;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$b;->c:Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$b;->d:Lj8/C;

    .line 6
    .line 7
    iget-boolean p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$b;->b:Z

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/concerts/ConcertHubViewModel$b;-><init>(ZLcom/apple/android/music/concerts/ConcertHubViewModel;Lj8/C;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/concerts/ConcertHubViewModel$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$b;->a:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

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
    :goto_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$b;->c:Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 30
    .line 31
    iget-boolean v1, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$b;->b:Z

    .line 32
    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    invoke-static {p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->access$get_showToolTipStateFlow$p(Lcom/apple/android/music/concerts/ConcertHubViewModel;)LQj/j0;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput v3, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$b;->a:I

    .line 40
    .line 41
    iget-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$b;->d:Lj8/C;

    .line 42
    .line 43
    invoke-interface {p1, v1, p0}, LQj/i0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    if-ne p0, v0, :cond_4

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    invoke-static {p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->access$get_showToolTipStateFlow$p(Lcom/apple/android/music/concerts/ConcertHubViewModel;)LQj/j0;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput v2, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$b;->a:I

    .line 55
    .line 56
    const/4 v1, 0x0

    .line 57
    invoke-interface {p1, v1, p0}, LQj/i0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    if-ne p0, v0, :cond_4

    .line 62
    .line 63
    :goto_1
    return-object v0

    .line 64
    :cond_4
    :goto_2
    invoke-static {}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 68
    .line 69
    return-object p0
.end method
