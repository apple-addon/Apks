.class public final synthetic Lcom/apple/android/music/concerts/b;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/q<",
        "Ljava/lang/Integer;",
        "Ljava/util/List<",
        "+",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;",
        "Landroid/os/Bundle;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    check-cast p2, Ljava/util/List;

    .line 8
    .line 9
    check-cast p3, Landroid/os/Bundle;

    .line 10
    .line 11
    const-string v0, "p1"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p0, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;

    .line 19
    .line 20
    sget v0, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;->d:I

    .line 21
    .line 22
    invoke-virtual {p0, p1, p2, p3}, LYb/i;->onLockupLongClicked(ILjava/util/List;Landroid/os/Bundle;)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method
