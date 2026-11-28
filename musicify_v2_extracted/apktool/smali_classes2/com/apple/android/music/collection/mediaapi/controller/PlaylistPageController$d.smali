.class public final Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$d;
.super Landroidx/recyclerview/widget/m$e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/m$e<",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;"
    }
.end annotation


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    const-string p0, "oldItem"

    .line 6
    .line 7
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string p0, "newItem"

    .line 11
    .line 12
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public final b(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 4

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    const-string p0, "oldItem"

    .line 6
    .line 7
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string p0, "newItem"

    .line 11
    .line 12
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    const/4 v0, 0x0

    .line 28
    if-eqz p0, :cond_4

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    instance-of v1, p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 35
    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move-object p0, v0

    .line 42
    :goto_0
    const/4 v1, -0x1

    .line 43
    if-eqz p0, :cond_1

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPositionInPlaylist()I

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    move p0, v1

    .line 51
    :goto_1
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    instance-of v3, v2, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 56
    .line 57
    if-eqz v3, :cond_2

    .line 58
    .line 59
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    move-object v2, v0

    .line 63
    :goto_2
    if-eqz v2, :cond_3

    .line 64
    .line 65
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPositionInPlaylist()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    goto :goto_3

    .line 70
    :cond_3
    move v2, v1

    .line 71
    :goto_3
    if-eq p0, v1, :cond_4

    .line 72
    .line 73
    if-eq v2, v1, :cond_4

    .line 74
    .line 75
    if-ne p0, v2, :cond_4

    .line 76
    .line 77
    const/4 p0, 0x1

    .line 78
    goto :goto_4

    .line 79
    :cond_4
    const/4 p0, 0x0

    .line 80
    :goto_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 85
    .line 86
    if-eqz v1, :cond_5

    .line 87
    .line 88
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 89
    .line 90
    goto :goto_5

    .line 91
    :cond_5
    move-object p1, v0

    .line 92
    :goto_5
    if-eqz p1, :cond_6

    .line 93
    .line 94
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPositionInPlaylist()I

    .line 95
    .line 96
    .line 97
    :cond_6
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    instance-of p2, p1, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 102
    .line 103
    if-eqz p2, :cond_7

    .line 104
    .line 105
    move-object v0, p1

    .line 106
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;

    .line 107
    .line 108
    :cond_7
    if-eqz v0, :cond_8

    .line 109
    .line 110
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/ItemLibraryAttributes;->getPositionInPlaylist()I

    .line 111
    .line 112
    .line 113
    :cond_8
    return p0
.end method

.method public final c(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    const-string p0, "oldItem"

    .line 6
    .line 7
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string p0, "newItem"

    .line 11
    .line 12
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->access$getTAG$cp()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    return-object p2
.end method
