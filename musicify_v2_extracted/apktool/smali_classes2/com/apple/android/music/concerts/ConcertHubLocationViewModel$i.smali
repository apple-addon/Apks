.class public final Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->updateSelection(Lj8/C;Loi/a;)V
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
    c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$updateSelection$1"
    f = "ConcertHubLocationViewModel.kt"
    l = {
        0x4f,
        0x54
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lj8/B;

.field public final synthetic c:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

.field public final synthetic d:Lj8/C;

.field public final synthetic e:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lj8/B;Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Lj8/C;Loi/a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj8/B;",
            "Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;",
            "Lj8/C;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;->b:Lj8/B;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;->c:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;->d:Lj8/C;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;->e:Loi/a;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;->d:Lj8/C;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;->e:Loi/a;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;->b:Lj8/B;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;->c:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;-><init>(Lj8/B;Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Lj8/C;Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;->d:Lj8/C;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v4, :cond_1

    .line 12
    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    sget-object p1, Lj8/J;->a:Lj8/J;

    .line 35
    .line 36
    iput v4, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;->a:I

    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;->b:Lj8/B;

    .line 39
    .line 40
    invoke-virtual {p1, v1, p0}, Lj8/J;->c(Lj8/B;Lgi/c;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-ne p1, v0, :cond_3

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_3
    :goto_0
    check-cast p1, Lj8/C;

    .line 48
    .line 49
    if-eqz p1, :cond_4

    .line 50
    .line 51
    iget-object v1, p1, Lj8/C;->a:Lj8/B;

    .line 52
    .line 53
    iget-object p1, p1, Lj8/C;->c:Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {v1, p1}, Lja/r;->j(Lj8/B;Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-static {}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    new-instance v4, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    const-string v5, "updateLocation(): geocodedLocation displayName = "

    .line 65
    .line 66
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-static {v1, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    invoke-static {p1}, LNj/K;->c(I)V

    .line 81
    .line 82
    .line 83
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;->c:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 84
    .line 85
    invoke-static {p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->access$get_selectedLocationStateFlow$p(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;)LQj/j0;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iput v3, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;->a:I

    .line 90
    .line 91
    invoke-interface {p1, v2, p0}, LQj/i0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    if-ne p1, v0, :cond_5

    .line 96
    .line 97
    :goto_1
    return-object v0

    .line 98
    :cond_5
    :goto_2
    if-eqz v2, :cond_6

    .line 99
    .line 100
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;->e:Loi/a;

    .line 101
    .line 102
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 106
    .line 107
    return-object p0
.end method
