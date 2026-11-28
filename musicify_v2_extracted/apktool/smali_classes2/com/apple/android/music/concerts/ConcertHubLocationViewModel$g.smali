.class public final Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->updateNearbyLocation(Landroid/location/Location;)V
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
    c = "com.apple.android.music.concerts.ConcertHubLocationViewModel$updateNearbyLocation$1"
    f = "ConcertHubLocationViewModel.kt"
    l = {
        0x64,
        0x64,
        0x66
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lj8/B;

.field public b:I

.field public final synthetic c:Landroid/location/Location;

.field public final synthetic d:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;


# direct methods
.method public constructor <init>(Landroid/location/Location;Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/location/Location;",
            "Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;->c:Landroid/location/Location;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;->d:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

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
    new-instance p1, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;->c:Landroid/location/Location;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;->d:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;-><init>(Landroid/location/Location;Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;->b:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x3

    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, 0x1

    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    if-eq v1, v5, :cond_2

    .line 12
    .line 13
    if-eq v1, v4, :cond_1

    .line 14
    .line 15
    if-ne v1, v3, :cond_0

    .line 16
    .line 17
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto :goto_3

    .line 21
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;->a:Lj8/B;

    .line 34
    .line 35
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    new-instance v6, Lj8/B;

    .line 43
    .line 44
    iget-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;->c:Landroid/location/Location;

    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/location/Location;->getLatitude()D

    .line 47
    .line 48
    .line 49
    move-result-wide v7

    .line 50
    invoke-virtual {p1}, Landroid/location/Location;->getLongitude()D

    .line 51
    .line 52
    .line 53
    move-result-wide v9

    .line 54
    const/16 v12, 0x8

    .line 55
    .line 56
    const/4 v11, 0x0

    .line 57
    invoke-direct/range {v6 .. v12}, Lj8/B;-><init>(DDLj8/K;I)V

    .line 58
    .line 59
    .line 60
    sget-object p1, Lj8/J;->a:Lj8/J;

    .line 61
    .line 62
    iput-object v6, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;->a:Lj8/B;

    .line 63
    .line 64
    iput v5, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;->b:I

    .line 65
    .line 66
    invoke-virtual {p1, v6, p0}, Lj8/J;->c(Lj8/B;Lgi/c;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-ne p1, v0, :cond_4

    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_4
    move-object v1, v6

    .line 74
    :goto_0
    check-cast p1, Lj8/C;

    .line 75
    .line 76
    if-nez p1, :cond_6

    .line 77
    .line 78
    sget-object p1, Lj8/J;->a:Lj8/J;

    .line 79
    .line 80
    iput-object v2, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;->a:Lj8/B;

    .line 81
    .line 82
    iput v4, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;->b:I

    .line 83
    .line 84
    invoke-virtual {p1, v1, p0}, Lj8/J;->d(Lj8/B;Lgi/c;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    if-ne p1, v0, :cond_5

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_5
    :goto_1
    check-cast p1, Lj8/C;

    .line 92
    .line 93
    :cond_6
    invoke-static {}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    iget-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;->d:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;

    .line 100
    .line 101
    invoke-static {v1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->access$get_nearbyLocationStateFlow$p(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;)LQj/j0;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    iput-object v2, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;->a:Lj8/B;

    .line 106
    .line 107
    iput v3, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;->b:I

    .line 108
    .line 109
    invoke-interface {v1, p1, p0}, LQj/i0;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    if-ne p0, v0, :cond_7

    .line 114
    .line 115
    :goto_2
    return-object v0

    .line 116
    :cond_7
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 117
    .line 118
    return-object p0
.end method
