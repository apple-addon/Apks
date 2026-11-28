.class public final synthetic LF7/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/Album;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/mediaapi/models/Album;

    .line 4
    .line 5
    invoke-static {p1, p2}, Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;->s(Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/mediaapi/models/Album;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
