.class public final Lcom/apple/android/music/concerts/ConcertHubViewModel$h;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/concerts/ConcertHubViewModel;-><init>(Lj8/u;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/s<",
        "Lkotlin/Unit;",
        "Lj8/C;",
        "Lj8/x;",
        "Ljava/util/Set<",
        "+",
        "Lj8/A;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lai/u<",
        "+",
        "Lj8/C;",
        "+",
        "Lj8/x;",
        "+",
        "Ljava/util/Set<",
        "+",
        "Lj8/A;",
        ">;>;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.concerts.ConcertHubViewModel$shelvesUiStateFlow$1"
    f = "ConcertHubViewModel.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Lj8/C;

.field public synthetic b:Lj8/x;

.field public synthetic c:Ljava/util/Set;


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$h;->a:Lj8/C;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$h;->b:Lj8/x;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$h;->c:Ljava/util/Set;

    .line 11
    .line 12
    check-cast p0, Ljava/util/Set;

    .line 13
    .line 14
    new-instance v1, Lai/u;

    .line 15
    .line 16
    invoke-direct {v1, p1, v0, p0}, Lai/u;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-object v1
.end method

.method public final k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lkotlin/Unit;

    .line 2
    .line 3
    check-cast p2, Lj8/C;

    .line 4
    .line 5
    check-cast p3, Lj8/x;

    .line 6
    .line 7
    check-cast p4, Ljava/util/Set;

    .line 8
    .line 9
    check-cast p5, Lkotlin/coroutines/Continuation;

    .line 10
    .line 11
    new-instance p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$h;

    .line 12
    .line 13
    const/4 p1, 0x5

    .line 14
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    iput-object p2, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$h;->a:Lj8/C;

    .line 18
    .line 19
    iput-object p3, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$h;->b:Lj8/x;

    .line 20
    .line 21
    check-cast p4, Ljava/util/Set;

    .line 22
    .line 23
    iput-object p4, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel$h;->c:Ljava/util/Set;

    .line 24
    .line 25
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method
