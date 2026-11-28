.class public final Lcom/apple/android/music/profiles2/ArtistViewModel$n;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/profiles2/ArtistViewModel;->schedulePageRefresh(Lcom/apple/android/music/profiles2/ArtistViewModel$d;)V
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
    c = "com.apple.android.music.profiles2.ArtistViewModel$schedulePageRefresh$1"
    f = "ArtistViewModel.kt"
    l = {
        0x222,
        0x223,
        0x224
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:J

.field public final synthetic c:Lcom/apple/android/music/profiles2/ArtistViewModel;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(JLcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/apple/android/music/profiles2/ArtistViewModel;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/profiles2/ArtistViewModel$n;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$n;->b:J

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$n;->c:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$n;->d:Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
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
    new-instance v0, Lcom/apple/android/music/profiles2/ArtistViewModel$n;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$n;->c:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$n;->d:Ljava/lang/String;

    .line 6
    .line 7
    iget-wide v1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$n;->b:J

    .line 8
    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles2/ArtistViewModel$n;-><init>(JLcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/profiles2/ArtistViewModel$n;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/profiles2/ArtistViewModel$n;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel$n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$n;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$n;->c:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    if-eqz v1, :cond_3

    .line 11
    .line 12
    if-eq v1, v5, :cond_2

    .line 13
    .line 14
    if-eq v1, v4, :cond_1

    .line 15
    .line 16
    if-ne v1, v3, :cond_0

    .line 17
    .line 18
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto :goto_3

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iput v5, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$n;->a:I

    .line 42
    .line 43
    iget-wide v5, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$n;->b:J

    .line 44
    .line 45
    invoke-static {v5, v6, p0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-ne p1, v0, :cond_4

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_4
    :goto_0
    sget-object p1, Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;->GENERIC_PROFILE:Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;

    .line 53
    .line 54
    iput v4, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$n;->a:I

    .line 55
    .line 56
    iget-object v1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$n;->d:Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {v2, p1, v1, p0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$getQueryCmd(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    if-ne p1, v0, :cond_5

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_5
    :goto_1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 66
    .line 67
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 68
    .line 69
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-interface {v1, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntityWithFlow(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    new-instance v1, Lcom/apple/android/music/profiles2/ArtistViewModel$n$a;

    .line 82
    .line 83
    invoke-direct {v1, v2}, Lcom/apple/android/music/profiles2/ArtistViewModel$n$a;-><init>(Lcom/apple/android/music/profiles2/ArtistViewModel;)V

    .line 84
    .line 85
    .line 86
    iput v3, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$n;->a:I

    .line 87
    .line 88
    invoke-interface {p1, v1, p0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    if-ne p0, v0, :cond_6

    .line 93
    .line 94
    :goto_2
    return-object v0

    .line 95
    :cond_6
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    .line 97
    return-object p0
.end method
