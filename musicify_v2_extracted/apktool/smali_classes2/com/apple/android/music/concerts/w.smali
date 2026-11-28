.class public final synthetic Lcom/apple/android/music/concerts/w;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/concerts/ConcertHubFragment;

    .line 4
    .line 5
    sget v0, Lcom/apple/android/music/concerts/ConcertHubFragment;->d:I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubFragment;->t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->removeFilters()V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method
