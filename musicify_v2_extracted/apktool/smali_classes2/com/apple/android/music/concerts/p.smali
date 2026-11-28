.class public final synthetic Lcom/apple/android/music/concerts/p;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/l<",
        "Ljava/util/Set<",
        "+",
        "Lj8/A;",
        ">;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ljava/util/Set;

    .line 2
    .line 3
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/concerts/ConcertHubFragment;

    .line 6
    .line 7
    sget v0, Lcom/apple/android/music/concerts/ConcertHubFragment;->d:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubFragment;->t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    sget-object p1, Lbi/z;->a:Lbi/z;

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->updateGenres(Ljava/util/Set;)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method
