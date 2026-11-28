.class public final synthetic Lcom/apple/android/music/concerts/m;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/l<",
        "Lj8/x;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lj8/x;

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
    invoke-virtual {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->updateDates(Lj8/x;)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method
