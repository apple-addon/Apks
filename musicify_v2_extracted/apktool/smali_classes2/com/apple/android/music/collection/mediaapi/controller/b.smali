.class public final Lcom/apple/android/music/collection/mediaapi/controller/b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/mediaapi/controller/b$a;,
        Lcom/apple/android/music/collection/mediaapi/controller/b$b;,
        Lcom/apple/android/music/collection/mediaapi/controller/b$c;
    }
.end annotation


# static fields
.field public static final synthetic g:I


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Z

.field public final c:Z

.field public final d:Ljava/lang/Boolean;

.field public final e:Ljava/text/DateFormat;

.field public final f:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;ZZLjava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->d:Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {p2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p2}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    new-instance p3, Lr2/f;

    .line 25
    .line 26
    const/4 p3, 0x0

    .line 27
    invoke-virtual {p2, p3}, Landroid/os/LocaleList;->get(I)Ljava/util/Locale;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    const/4 p3, 0x1

    .line 32
    invoke-static {p3, p2}, Ljava/text/DateFormat;->getDateInstance(ILjava/util/Locale;)Ljava/text/DateFormat;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    const-string p3, "getDateInstance(...)"

    .line 37
    .line 38
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->e:Ljava/text/DateFormat;

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const p2, 0x7f050015

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    iput-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->f:Z

    .line 55
    .line 56
    return-void
.end method

.method public static g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;
    .locals 1

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    sget-object p1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_SQUARE:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_0
    sget-object p1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public static i(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;
    .locals 2

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    sget-object p1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_SQUARE:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkBGColor(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkBGColor(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public static k(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    sget-object p1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_SQUARE:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkImageUrl(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public static final p(Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x2

    .line 10
    if-ne v2, v3, :cond_0

    .line 11
    .line 12
    move v2, v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v2, v1

    .line 15
    :goto_0
    if-eqz p0, :cond_1

    .line 16
    .line 17
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const/4 p0, 0x0

    .line 27
    :goto_1
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->a(Ljava/lang/Integer;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    if-eqz p0, :cond_2

    .line 34
    .line 35
    return v0

    .line 36
    :cond_2
    return v1
.end method

.method public static r(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/model/ArtworkVariantType;Landroidx/lifecycle/MutableLiveData;)V
    .locals 8

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "artworkTokenFlavor"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "liveImageUrls"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const/4 v1, 0x0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getAllArtworkTokens()Ljava/util/Map;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Ljava/lang/String;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object v0, v1

    .line 37
    :goto_0
    if-eqz v0, :cond_3

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-virtual {p0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    if-nez v3, :cond_2

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    new-instance v2, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 54
    .line 55
    const/4 v7, 0x0

    .line 56
    const/4 v5, 0x0

    .line 57
    const/4 v6, 0x4

    .line 58
    move-object v4, p2

    .line 59
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;ZILkotlin/jvm/internal/g;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    sget-object p0, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 66
    .line 67
    invoke-virtual {p0, v2, p1}, Lcom/apple/android/music/common/N;->x(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 68
    .line 69
    .line 70
    :cond_3
    :goto_1
    return-void
.end method

.method public static t(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/controller/b$b;
    .locals 8

    .line 1
    invoke-static {}, Lj8/w;->c()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto/16 :goto_6

    .line 9
    .line 10
    :cond_0
    const-string v0, "<this>"

    .line 11
    .line 12
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    sget-object v0, Lla/d0;->a:Lla/d0;

    .line 16
    .line 17
    invoke-static {p0, v0}, Lla/f0;->s(Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-static {v0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    move-object v0, v1

    .line 31
    :goto_0
    instance-of v2, v0, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 32
    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    invoke-static {v0}, LHj/d;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    goto :goto_6

    .line 42
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    if-eqz p0, :cond_3

    .line 47
    .line 48
    const-string v0, "canvas"

    .line 49
    .line 50
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 55
    .line 56
    if-eqz p0, :cond_3

    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    goto :goto_1

    .line 63
    :cond_3
    move-object p0, v1

    .line 64
    :goto_1
    const-string v0, "contents"

    .line 65
    .line 66
    const/4 v2, 0x0

    .line 67
    if-eqz p0, :cond_7

    .line 68
    .line 69
    array-length v3, p0

    .line 70
    move v4, v2

    .line 71
    :goto_2
    if-ge v4, v3, :cond_6

    .line 72
    .line 73
    aget-object v5, p0, v4

    .line 74
    .line 75
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    if-eqz v6, :cond_4

    .line 80
    .line 81
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getKind()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    goto :goto_3

    .line 86
    :cond_4
    move-object v6, v1

    .line 87
    :goto_3
    const-string v7, "ALL_UPCOMING_CONCERTS"

    .line 88
    .line 89
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    if-eqz v6, :cond_5

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_5
    add-int/lit8 v4, v4, 0x1

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_6
    move-object v5, v1

    .line 100
    :goto_4
    if-eqz v5, :cond_7

    .line 101
    .line 102
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    if-eqz v3, :cond_7

    .line 107
    .line 108
    invoke-interface {v3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 113
    .line 114
    if-eqz v3, :cond_7

    .line 115
    .line 116
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    if-eqz v3, :cond_7

    .line 121
    .line 122
    array-length v3, v3

    .line 123
    goto :goto_5

    .line 124
    :cond_7
    move v3, v2

    .line 125
    :goto_5
    if-gtz v3, :cond_8

    .line 126
    .line 127
    :goto_6
    return-object v1

    .line 128
    :cond_8
    if-eqz p0, :cond_c

    .line 129
    .line 130
    array-length v3, p0

    .line 131
    move v4, v2

    .line 132
    :goto_7
    if-ge v4, v3, :cond_b

    .line 133
    .line 134
    aget-object v5, p0, v4

    .line 135
    .line 136
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    if-eqz v6, :cond_9

    .line 141
    .line 142
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getKind()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v6

    .line 146
    goto :goto_8

    .line 147
    :cond_9
    move-object v6, v1

    .line 148
    :goto_8
    const-string v7, "nearby-upcoming-concerts"

    .line 149
    .line 150
    invoke-static {v6, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v6

    .line 154
    if-eqz v6, :cond_a

    .line 155
    .line 156
    goto :goto_9

    .line 157
    :cond_a
    add-int/lit8 v4, v4, 0x1

    .line 158
    .line 159
    goto :goto_7

    .line 160
    :cond_b
    move-object v5, v1

    .line 161
    :goto_9
    if-eqz v5, :cond_c

    .line 162
    .line 163
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    if-eqz p0, :cond_c

    .line 168
    .line 169
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 174
    .line 175
    if-eqz p0, :cond_c

    .line 176
    .line 177
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    goto :goto_a

    .line 182
    :cond_c
    move-object p0, v1

    .line 183
    :goto_a
    invoke-static {}, Lja/r;->c()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    if-eqz p0, :cond_d

    .line 188
    .line 189
    array-length v3, p0

    .line 190
    goto :goto_b

    .line 191
    :cond_d
    move v3, v2

    .line 192
    :goto_b
    if-eqz p0, :cond_e

    .line 193
    .line 194
    invoke-static {p0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 199
    .line 200
    goto :goto_c

    .line 201
    :cond_e
    move-object p0, v1

    .line 202
    :goto_c
    instance-of v4, p0, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 203
    .line 204
    if-eqz v4, :cond_f

    .line 205
    .line 206
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Concert;

    .line 207
    .line 208
    goto :goto_d

    .line 209
    :cond_f
    move-object p0, v1

    .line 210
    :goto_d
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 211
    .line 212
    .line 213
    move-result v4

    .line 214
    if-nez v4, :cond_10

    .line 215
    .line 216
    const/4 v2, 0x1

    .line 217
    :cond_10
    if-eqz v2, :cond_11

    .line 218
    .line 219
    goto :goto_e

    .line 220
    :cond_11
    move-object v1, v0

    .line 221
    :goto_e
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/controller/b$b;

    .line 222
    .line 223
    invoke-direct {v0, v3, p0, v1}, Lcom/apple/android/music/collection/mediaapi/controller/b$b;-><init>(ILcom/apple/android/music/mediaapi/models/Concert;Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    return-object v0
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Lm7/f;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 3
    .line 4
    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    const/4 v3, 0x0

    .line 9
    if-eqz p2, :cond_3

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-static {p1, v4}, Lcom/apple/android/music/collection/mediaapi/controller/b;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/b;->q()Z

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    if-eqz v5, :cond_1

    .line 21
    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameArtworkGradient()Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    if-nez v4, :cond_2

    .line 29
    .line 30
    :cond_0
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p1, v1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkGradient(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {p1, v1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkGradient(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Lcom/apple/android/music/mediaapi/models/internals/Gradient;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    :cond_2
    :goto_0
    if-eqz v4, :cond_3

    .line 48
    .line 49
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Gradient;->getColor()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    goto :goto_1

    .line 54
    :cond_3
    move-object v1, v3

    .line 55
    :goto_1
    xor-int/2addr v0, p2

    .line 56
    if-eqz v1, :cond_4

    .line 57
    .line 58
    goto/16 :goto_9

    .line 59
    .line 60
    :cond_4
    invoke-virtual {p1, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    if-eqz v1, :cond_5

    .line 65
    .line 66
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkVariantsInfo()Lcom/apple/android/music/model/ArtworkVariantsInfo;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    goto :goto_2

    .line 71
    :cond_5
    move-object v4, v3

    .line 72
    :goto_2
    if-eqz v4, :cond_10

    .line 73
    .line 74
    invoke-virtual {v4}, Lcom/apple/android/music/model/ArtworkVariantsInfo;->getArtworkContentMap()Lcom/apple/android/music/model/ArtworkVariants;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    if-eqz v4, :cond_10

    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/b;->q()Z

    .line 81
    .line 82
    .line 83
    move-result v5

    .line 84
    if-eqz v5, :cond_b

    .line 85
    .line 86
    if-nez p2, :cond_8

    .line 87
    .line 88
    invoke-virtual {v4}, Lcom/apple/android/music/model/ArtworkVariants;->getMotionSquare()Lcom/apple/android/music/model/ArtworkVariant;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    if-eqz p2, :cond_6

    .line 93
    .line 94
    invoke-virtual {p2}, Lcom/apple/android/music/model/ArtworkVariant;->getJoeColor()Lcom/apple/android/music/model/JoeColor;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    if-eqz p2, :cond_6

    .line 99
    .line 100
    invoke-virtual {p2}, Lcom/apple/android/music/model/JoeColor;->getBgColor()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    if-nez p2, :cond_f

    .line 105
    .line 106
    :cond_6
    invoke-virtual {v4}, Lcom/apple/android/music/model/ArtworkVariants;->getStaticSquare()Lcom/apple/android/music/model/ArtworkVariant;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    if-eqz p2, :cond_7

    .line 111
    .line 112
    invoke-virtual {p2}, Lcom/apple/android/music/model/ArtworkVariant;->getJoeColor()Lcom/apple/android/music/model/JoeColor;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    if-eqz p2, :cond_7

    .line 117
    .line 118
    invoke-virtual {p2}, Lcom/apple/android/music/model/JoeColor;->getBgColor()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    goto :goto_3

    .line 123
    :cond_7
    move-object p2, v3

    .line 124
    :goto_3
    if-nez p2, :cond_f

    .line 125
    .line 126
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    goto :goto_5

    .line 131
    :cond_8
    invoke-virtual {v4}, Lcom/apple/android/music/model/ArtworkVariants;->getMotion3x4()Lcom/apple/android/music/model/ArtworkVariant;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    if-eqz p2, :cond_9

    .line 136
    .line 137
    invoke-virtual {p2}, Lcom/apple/android/music/model/ArtworkVariant;->getJoeColor()Lcom/apple/android/music/model/JoeColor;

    .line 138
    .line 139
    .line 140
    move-result-object p2

    .line 141
    if-eqz p2, :cond_9

    .line 142
    .line 143
    invoke-virtual {p2}, Lcom/apple/android/music/model/JoeColor;->getBgColor()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    if-nez p2, :cond_f

    .line 148
    .line 149
    :cond_9
    invoke-virtual {v4}, Lcom/apple/android/music/model/ArtworkVariants;->getStatic3x4()Lcom/apple/android/music/model/ArtworkVariant;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    if-eqz p2, :cond_a

    .line 154
    .line 155
    invoke-virtual {p2}, Lcom/apple/android/music/model/ArtworkVariant;->getJoeColor()Lcom/apple/android/music/model/JoeColor;

    .line 156
    .line 157
    .line 158
    move-result-object p2

    .line 159
    if-eqz p2, :cond_a

    .line 160
    .line 161
    invoke-virtual {p2}, Lcom/apple/android/music/model/JoeColor;->getBgColor()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p2

    .line 165
    goto :goto_4

    .line 166
    :cond_a
    move-object p2, v3

    .line 167
    :goto_4
    if-nez p2, :cond_f

    .line 168
    .line 169
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    goto :goto_5

    .line 174
    :cond_b
    if-nez p2, :cond_d

    .line 175
    .line 176
    invoke-virtual {v4}, Lcom/apple/android/music/model/ArtworkVariants;->getStaticSquare()Lcom/apple/android/music/model/ArtworkVariant;

    .line 177
    .line 178
    .line 179
    move-result-object p2

    .line 180
    if-eqz p2, :cond_c

    .line 181
    .line 182
    invoke-virtual {p2}, Lcom/apple/android/music/model/ArtworkVariant;->getJoeColor()Lcom/apple/android/music/model/JoeColor;

    .line 183
    .line 184
    .line 185
    move-result-object p2

    .line 186
    if-eqz p2, :cond_c

    .line 187
    .line 188
    invoke-virtual {p2}, Lcom/apple/android/music/model/JoeColor;->getBgColor()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p2

    .line 192
    if-nez p2, :cond_f

    .line 193
    .line 194
    :cond_c
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object p2

    .line 198
    goto :goto_5

    .line 199
    :cond_d
    invoke-virtual {v4}, Lcom/apple/android/music/model/ArtworkVariants;->getStatic3x4()Lcom/apple/android/music/model/ArtworkVariant;

    .line 200
    .line 201
    .line 202
    move-result-object p2

    .line 203
    if-eqz p2, :cond_e

    .line 204
    .line 205
    invoke-virtual {p2}, Lcom/apple/android/music/model/ArtworkVariant;->getJoeColor()Lcom/apple/android/music/model/JoeColor;

    .line 206
    .line 207
    .line 208
    move-result-object p2

    .line 209
    if-eqz p2, :cond_e

    .line 210
    .line 211
    invoke-virtual {p2}, Lcom/apple/android/music/model/JoeColor;->getBgColor()Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object p2

    .line 215
    if-nez p2, :cond_f

    .line 216
    .line 217
    :cond_e
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object p2

    .line 221
    :cond_f
    :goto_5
    if-eqz p2, :cond_10

    .line 222
    .line 223
    goto :goto_6

    .line 224
    :cond_10
    move-object p2, v3

    .line 225
    :goto_6
    if-nez p2, :cond_14

    .line 226
    .line 227
    if-eqz v1, :cond_11

    .line 228
    .line 229
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getCoverArtworkRecipe()Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 230
    .line 231
    .line 232
    move-result-object p2

    .line 233
    if-eqz p2, :cond_11

    .line 234
    .line 235
    invoke-virtual {p2}, Lcom/apple/android/music/model/CoverArtworkRecipe;->getColorInfo()Lcom/apple/android/music/model/ColorInfo;

    .line 236
    .line 237
    .line 238
    move-result-object p2

    .line 239
    if-eqz p2, :cond_11

    .line 240
    .line 241
    invoke-virtual {p2}, Lcom/apple/android/music/model/ColorInfo;->getColor4()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p2

    .line 245
    if-eqz p2, :cond_11

    .line 246
    .line 247
    move-object v1, p2

    .line 248
    goto :goto_7

    .line 249
    :cond_11
    move-object v1, v3

    .line 250
    :goto_7
    if-nez v1, :cond_15

    .line 251
    .line 252
    invoke-static {p1, v0}, Lcom/apple/android/music/collection/mediaapi/controller/b;->g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 253
    .line 254
    .line 255
    move-result-object p2

    .line 256
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/b;->q()Z

    .line 257
    .line 258
    .line 259
    move-result v1

    .line 260
    if-eqz v1, :cond_13

    .line 261
    .line 262
    if-eqz p2, :cond_12

    .line 263
    .line 264
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameArtworkBGColor()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object p2

    .line 268
    if-nez p2, :cond_14

    .line 269
    .line 270
    :cond_12
    invoke-static {p1, v0}, Lcom/apple/android/music/collection/mediaapi/controller/b;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object p2

    .line 274
    if-nez p2, :cond_14

    .line 275
    .line 276
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    :goto_8
    move-object v1, p1

    .line 281
    goto :goto_9

    .line 282
    :cond_13
    invoke-static {p1, v0}, Lcom/apple/android/music/collection/mediaapi/controller/b;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object p2

    .line 286
    if-nez p2, :cond_14

    .line 287
    .line 288
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object p1

    .line 292
    goto :goto_8

    .line 293
    :cond_14
    move-object v1, p2

    .line 294
    :cond_15
    :goto_9
    sget p1, Lm7/f;->k:I

    .line 295
    .line 296
    if-eqz v2, :cond_16

    .line 297
    .line 298
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrame()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 299
    .line 300
    .line 301
    move-result-object v3

    .line 302
    :cond_16
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->a:Landroid/content/Context;

    .line 303
    .line 304
    invoke-static {p0, v1, v3}, Lm7/f$a;->c(Landroid/content/Context;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Artwork;)Lm7/f;

    .line 305
    .line 306
    .line 307
    move-result-object p0

    .line 308
    return-object p0
.end method

.method public final b(Lcom/apple/android/music/mediaapi/models/Album;)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getGenreNames()[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-static {v2, v0}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/lang/String;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object v0, v1

    .line 23
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReleaseDate()Ljava/util/Date;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move-object p1, v1

    .line 35
    :goto_1
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->a:Landroid/content/Context;

    .line 44
    .line 45
    const/4 v3, 0x1

    .line 46
    if-eqz p1, :cond_2

    .line 47
    .line 48
    invoke-virtual {p1, v2}, Ljava/util/Date;->after(Ljava/util/Date;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-ne v2, v3, :cond_2

    .line 53
    .line 54
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    const p1, 0x7f140b85

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    return-object p0

    .line 66
    :cond_2
    if-eqz v0, :cond_5

    .line 67
    .line 68
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-eqz v2, :cond_3

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_3
    if-eqz p1, :cond_4

    .line 76
    .line 77
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v1, p1}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1, v3}, Ljava/util/Calendar;->get(I)I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    filled-new-array {v0, p1}, [Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    const v0, 0x7f140351

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, v0, p1}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    return-object p0

    .line 108
    :cond_4
    return-object v0

    .line 109
    :cond_5
    :goto_2
    if-eqz p1, :cond_6

    .line 110
    .line 111
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-virtual {p0, p1}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, v3}, Ljava/util/Calendar;->get(I)I

    .line 119
    .line 120
    .line 121
    move-result p0

    .line 122
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    return-object p0

    .line 127
    :cond_6
    return-object v1
.end method

.method public final c(IJ)Ljava/lang/String;
    .locals 8

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p2, v0

    .line 4
    .line 5
    if-gtz v2, :cond_0

    .line 6
    .line 7
    const-string p0, ""

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->a:Landroid/content/Context;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 17
    .line 18
    invoke-virtual {v2, p2, p3}, Ljava/util/concurrent/TimeUnit;->toHours(J)J

    .line 19
    .line 20
    .line 21
    move-result-wide v3

    .line 22
    invoke-virtual {v2, p2, p3}, Ljava/util/concurrent/TimeUnit;->toMinutes(J)J

    .line 23
    .line 24
    .line 25
    move-result-wide p2

    .line 26
    sget-object v2, Ljava/util/concurrent/TimeUnit;->HOURS:Ljava/util/concurrent/TimeUnit;

    .line 27
    .line 28
    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/TimeUnit;->toMinutes(J)J

    .line 29
    .line 30
    .line 31
    move-result-wide v5

    .line 32
    sub-long/2addr p2, v5

    .line 33
    cmp-long v2, v3, v0

    .line 34
    .line 35
    const v5, 0x7f14034e

    .line 36
    .line 37
    .line 38
    const v6, 0x7f120013

    .line 39
    .line 40
    .line 41
    const v7, 0x7f120030

    .line 42
    .line 43
    .line 44
    if-lez v2, :cond_2

    .line 45
    .line 46
    cmp-long v0, p2, v0

    .line 47
    .line 48
    const v1, 0x7f120012

    .line 49
    .line 50
    .line 51
    if-lez v0, :cond_1

    .line 52
    .line 53
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p0, v7, p1, v0}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    long-to-int v0, v3

    .line 66
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {p0, v1, v0, v2}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    long-to-int p2, p2

    .line 79
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 80
    .line 81
    .line 82
    move-result-object p3

    .line 83
    filled-new-array {p3}, [Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p3

    .line 87
    invoke-virtual {p0, v6, p2, p3}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    filled-new-array {p1, v0, p2}, [Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    const p2, 0x7f14034f

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, p2, p1}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    return-object p0

    .line 106
    :cond_1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    .line 108
    .line 109
    move-result-object p2

    .line 110
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    invoke-virtual {p0, v7, p1, p2}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    long-to-int p2, v3

    .line 119
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    .line 121
    .line 122
    move-result-object p3

    .line 123
    filled-new-array {p3}, [Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p3

    .line 127
    invoke-virtual {p0, v1, p2, p3}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    filled-new-array {p1, p2}, [Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-virtual {p0, v5, p1}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    return-object p0

    .line 143
    :cond_2
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-virtual {p0, v7, p1, v0}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    long-to-int p2, p2

    .line 156
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 157
    .line 158
    .line 159
    move-result-object p3

    .line 160
    filled-new-array {p3}, [Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object p3

    .line 164
    invoke-virtual {p0, v6, p2, p3}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    filled-new-array {p1, p2}, [Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-virtual {p0, v5, p1}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    return-object p0
.end method

.method public final d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/model/ArtworkVariantType;
    .locals 1

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getAllArtworkTokens()Ljava/util/Map;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    if-eqz p1, :cond_8

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    goto :goto_3

    .line 27
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/b;->q()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_6

    .line 32
    .line 33
    sget-object p0, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT_MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 34
    .line 35
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Ljava/lang/CharSequence;

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    return-object p0

    .line 51
    :cond_3
    :goto_1
    sget-object p0, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 52
    .line 53
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Ljava/lang/CharSequence;

    .line 58
    .line 59
    if-eqz p1, :cond_5

    .line 60
    .line 61
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-nez p1, :cond_4

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_4
    return-object p0

    .line 69
    :cond_5
    :goto_2
    sget-object p0, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 70
    .line 71
    return-object p0

    .line 72
    :cond_6
    sget-object p0, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 73
    .line 74
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-eqz p1, :cond_7

    .line 79
    .line 80
    return-object p0

    .line 81
    :cond_7
    sget-object p0, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 82
    .line 83
    return-object p0

    .line 84
    :cond_8
    :goto_3
    sget-object p0, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 85
    .line 86
    return-object p0
.end method

.method public final e(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/model/ArtworkVariantType;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Z)Ljava/lang/String;
    .locals 6

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "artworkTokenFlavor"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 17
    .line 18
    if-eqz v0, :cond_7

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 27
    .line 28
    .line 29
    move-result-wide v2

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const-wide/16 v2, 0x0

    .line 32
    .line 33
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_b

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getAllArtworkTokens()Ljava/util/Map;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    goto :goto_4

    .line 46
    :cond_2
    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    check-cast v4, Ljava/lang/String;

    .line 51
    .line 52
    if-eqz v4, :cond_5

    .line 53
    .line 54
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 55
    .line 56
    .line 57
    move-result v5

    .line 58
    if-nez v5, :cond_3

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_3
    invoke-static {v2, v3, v4, p2}, Lcom/apple/android/music/common/N;->q(JLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    if-eqz v4, :cond_4

    .line 66
    .line 67
    sget-object v5, Li7/j;->INSTANCE:Li7/j;

    .line 68
    .line 69
    invoke-virtual {v5, v4}, Li7/j;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    goto :goto_1

    .line 74
    :cond_4
    move-object v4, v1

    .line 75
    :goto_1
    if-eqz v4, :cond_5

    .line 76
    .line 77
    return-object v4

    .line 78
    :cond_5
    :goto_2
    sget-object v4, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 79
    .line 80
    if-eq p2, v4, :cond_7

    .line 81
    .line 82
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    check-cast p2, Ljava/lang/String;

    .line 87
    .line 88
    if-eqz p2, :cond_7

    .line 89
    .line 90
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-nez v0, :cond_6

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_6
    invoke-static {v2, v3, p2, v4}, Lcom/apple/android/music/common/N;->q(JLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    if-eqz p0, :cond_b

    .line 102
    .line 103
    sget-object p1, Li7/j;->INSTANCE:Li7/j;

    .line 104
    .line 105
    invoke-virtual {p1, p0}, Li7/j;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    return-object p0

    .line 110
    :cond_7
    :goto_3
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/b;->q()Z

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    if-eqz p0, :cond_a

    .line 115
    .line 116
    if-eqz p3, :cond_8

    .line 117
    .line 118
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameImageUrl()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    :cond_8
    invoke-static {p1, p4}, Lcom/apple/android/music/collection/mediaapi/controller/b;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    if-nez v1, :cond_9

    .line 127
    .line 128
    return-object p0

    .line 129
    :cond_9
    return-object v1

    .line 130
    :cond_a
    invoke-static {p1, p4}, Lcom/apple/android/music/collection/mediaapi/controller/b;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    return-object p0

    .line 135
    :cond_b
    :goto_4
    return-object v1
.end method

.method public final f(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_7

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getAllArtworkTokens()Ljava/util/Map;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/b;->o(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/b;->q()Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-eqz p1, :cond_3

    .line 37
    .line 38
    if-eqz p0, :cond_3

    .line 39
    .line 40
    sget-object p0, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT_MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 41
    .line 42
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    check-cast p0, Ljava/lang/String;

    .line 47
    .line 48
    if-nez p0, :cond_2

    .line 49
    .line 50
    sget-object p0, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 51
    .line 52
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    check-cast p0, Ljava/lang/String;

    .line 57
    .line 58
    :cond_2
    return-object p0

    .line 59
    :cond_3
    if-eqz p1, :cond_4

    .line 60
    .line 61
    if-nez p0, :cond_4

    .line 62
    .line 63
    sget-object p0, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 64
    .line 65
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    check-cast p0, Ljava/lang/String;

    .line 70
    .line 71
    return-object p0

    .line 72
    :cond_4
    if-nez p1, :cond_6

    .line 73
    .line 74
    if-eqz p0, :cond_6

    .line 75
    .line 76
    sget-object p0, Lcom/apple/android/music/model/ArtworkVariantType;->MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 77
    .line 78
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    check-cast p0, Ljava/lang/String;

    .line 83
    .line 84
    if-nez p0, :cond_5

    .line 85
    .line 86
    sget-object p0, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 87
    .line 88
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    check-cast p0, Ljava/lang/String;

    .line 93
    .line 94
    :cond_5
    return-object p0

    .line 95
    :cond_6
    sget-object p0, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 96
    .line 97
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    check-cast p0, Ljava/lang/String;

    .line 102
    .line 103
    return-object p0

    .line 104
    :cond_7
    :goto_0
    const/4 p0, 0x0

    .line 105
    return-object p0
.end method

.method public final h(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/model/ArtworkVariantType;
    .locals 1

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getAllArtworkTokens()Ljava/util/Map;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/b;->q()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    sget-object p0, Lcom/apple/android/music/model/ArtworkVariantType;->MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 27
    .line 28
    invoke-interface {p1, p0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    const/4 v0, 0x1

    .line 33
    if-ne p1, v0, :cond_1

    .line 34
    .line 35
    return-object p0

    .line 36
    :cond_1
    sget-object p0, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 37
    .line 38
    return-object p0
.end method

.method public final l(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/lang/String;Z)I
    .locals 1

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ldc/d;->a()Lmb/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->a:Landroid/content/Context;

    .line 11
    .line 12
    invoke-interface {v0, p0}, Lmb/a;->g(Landroid/content/Context;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-nez p0, :cond_0

    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_0
    if-nez p2, :cond_3

    .line 20
    .line 21
    if-eqz p3, :cond_2

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtwork()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 p0, 0x0

    .line 35
    :goto_0
    invoke-virtual {p3, p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-nez p0, :cond_2

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    new-instance p0, Lq8/W2;

    .line 43
    .line 44
    invoke-direct {p0}, Lq8/W2;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, p1}, Lq8/W2;->b(Lcom/apple/android/music/model/ContentTypeAware;)I

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    return p0

    .line 52
    :cond_3
    :goto_1
    if-eqz p4, :cond_4

    .line 53
    .line 54
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    if-nez p0, :cond_5

    .line 59
    .line 60
    :cond_4
    if-eqz p5, :cond_6

    .line 61
    .line 62
    invoke-virtual {p5}, Ljava/lang/String;->length()I

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    if-nez p0, :cond_5

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_5
    :goto_2
    const/4 p0, 0x0

    .line 70
    return p0

    .line 71
    :cond_6
    :goto_3
    new-instance p0, Lq8/W2;

    .line 72
    .line 73
    invoke-direct {p0}, Lq8/W2;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-static {p1, p6}, Lq8/W2;->O(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)I

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    return p0
.end method

.method public final m(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 11

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/b;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const v4, 0x7f050015

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->a:Landroid/content/Context;

    .line 12
    .line 13
    const/4 v5, 0x1

    .line 14
    const/4 v6, 0x0

    .line 15
    if-eqz v0, :cond_8

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    :cond_0
    :goto_0
    move v0, v6

    .line 28
    goto :goto_6

    .line 29
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getAllArtworkTokens()Ljava/util/Map;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move-object v0, v3

    .line 41
    :goto_1
    if-eqz v0, :cond_0

    .line 42
    .line 43
    sget-object v7, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT_MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 44
    .line 45
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v8

    .line 49
    check-cast v8, Ljava/lang/String;

    .line 50
    .line 51
    if-eqz v8, :cond_0

    .line 52
    .line 53
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 54
    .line 55
    .line 56
    move-result v8

    .line 57
    if-lez v8, :cond_0

    .line 58
    .line 59
    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    if-eqz v8, :cond_3

    .line 70
    .line 71
    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    .line 72
    .line 73
    .line 74
    move-result-wide v8

    .line 75
    goto :goto_2

    .line 76
    :cond_3
    move-wide v8, v1

    .line 77
    :goto_2
    cmp-long v10, v8, v1

    .line 78
    .line 79
    if-nez v10, :cond_4

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_4
    invoke-static {v8, v9, v0, v7}, Lcom/apple/android/music/common/N;->q(JLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    if-eqz v0, :cond_5

    .line 87
    .line 88
    sget-object v7, Li7/j;->INSTANCE:Li7/j;

    .line 89
    .line 90
    invoke-virtual {v7, v0}, Li7/j;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    goto :goto_3

    .line 95
    :cond_5
    move-object v0, v3

    .line 96
    :goto_3
    if-eqz v0, :cond_7

    .line 97
    .line 98
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-nez v0, :cond_6

    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_6
    move v0, v6

    .line 106
    goto :goto_5

    .line 107
    :cond_7
    :goto_4
    move v0, v5

    .line 108
    :goto_5
    xor-int/2addr v0, v5

    .line 109
    :goto_6
    if-eqz v0, :cond_8

    .line 110
    .line 111
    move v0, v5

    .line 112
    goto :goto_7

    .line 113
    :cond_8
    move v0, v6

    .line 114
    :goto_7
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 119
    .line 120
    .line 121
    move-result p0

    .line 122
    if-eqz p0, :cond_a

    .line 123
    .line 124
    :cond_9
    :goto_8
    move p0, v6

    .line 125
    goto :goto_d

    .line 126
    :cond_a
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    if-eqz p0, :cond_b

    .line 131
    .line 132
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getAllArtworkTokens()Ljava/util/Map;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    goto :goto_9

    .line 137
    :cond_b
    move-object p0, v3

    .line 138
    :goto_9
    if-eqz p0, :cond_9

    .line 139
    .line 140
    sget-object v4, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 141
    .line 142
    invoke-interface {p0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v7

    .line 146
    check-cast v7, Ljava/lang/String;

    .line 147
    .line 148
    if-eqz v7, :cond_9

    .line 149
    .line 150
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 151
    .line 152
    .line 153
    move-result v7

    .line 154
    if-lez v7, :cond_9

    .line 155
    .line 156
    invoke-interface {p0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    check-cast p0, Ljava/lang/String;

    .line 161
    .line 162
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    if-eqz p1, :cond_c

    .line 167
    .line 168
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 169
    .line 170
    .line 171
    move-result-wide v7

    .line 172
    goto :goto_a

    .line 173
    :cond_c
    move-wide v7, v1

    .line 174
    :goto_a
    cmp-long p1, v7, v1

    .line 175
    .line 176
    if-nez p1, :cond_d

    .line 177
    .line 178
    goto :goto_8

    .line 179
    :cond_d
    invoke-static {v7, v8, p0, v4}, Lcom/apple/android/music/common/N;->q(JLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    if-eqz p0, :cond_e

    .line 184
    .line 185
    sget-object p1, Li7/j;->INSTANCE:Li7/j;

    .line 186
    .line 187
    invoke-virtual {p1, p0}, Li7/j;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    :cond_e
    if-eqz v3, :cond_10

    .line 192
    .line 193
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 194
    .line 195
    .line 196
    move-result p0

    .line 197
    if-nez p0, :cond_f

    .line 198
    .line 199
    goto :goto_b

    .line 200
    :cond_f
    move p0, v6

    .line 201
    goto :goto_c

    .line 202
    :cond_10
    :goto_b
    move p0, v5

    .line 203
    :goto_c
    xor-int/2addr p0, v5

    .line 204
    :goto_d
    if-nez v0, :cond_12

    .line 205
    .line 206
    if-eqz p0, :cond_11

    .line 207
    .line 208
    goto :goto_e

    .line 209
    :cond_11
    return v6

    .line 210
    :cond_12
    :goto_e
    return v5
.end method

.method public final n(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/b;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    const v2, 0x7f050015

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->a:Landroid/content/Context;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    move v0, v3

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->hasEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    :goto_0
    if-eqz v0, :cond_1

    .line 33
    .line 34
    move v0, v1

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move v0, v3

    .line 37
    :goto_1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0, v2}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    if-eqz p0, :cond_2

    .line 46
    .line 47
    move p0, v3

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->hasEditorialArtwork(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Z

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    :goto_2
    if-nez v0, :cond_4

    .line 60
    .line 61
    if-eqz p0, :cond_3

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_3
    return v3

    .line 65
    :cond_4
    :goto_3
    return v1
.end method

.method public final o(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 4

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getAllArtworkTokens()Ljava/util/Map;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->b:Z

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    if-nez v0, :cond_9

    .line 25
    .line 26
    iget-boolean v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->c:Z

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    goto :goto_3

    .line 31
    :cond_1
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    move-object v2, p1

    .line 36
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 37
    .line 38
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Playlist;->isFavoritePlaylist()Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    return v1

    .line 45
    :cond_2
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->a:Landroid/content/Context;

    .line 46
    .line 47
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    const v3, 0x7f050015

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_3

    .line 59
    .line 60
    return v1

    .line 61
    :cond_3
    if-eqz v0, :cond_6

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isUserCreatedPlaylist()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_6

    .line 68
    .line 69
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/b;->m(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-nez v0, :cond_5

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/b;->n(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    if-eqz p0, :cond_4

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    return v1

    .line 83
    :cond_5
    :goto_1
    const/4 p0, 0x1

    .line 84
    return p0

    .line 85
    :cond_6
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 86
    .line 87
    if-nez v0, :cond_8

    .line 88
    .line 89
    instance-of v0, p1, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 90
    .line 91
    if-eqz v0, :cond_7

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/b;->n(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    return p0

    .line 99
    :cond_8
    :goto_2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/b;->m(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    return p0

    .line 104
    :cond_9
    :goto_3
    return v1
.end method

.method public final q()Z
    .locals 1

    .line 1
    invoke-static {}, Lja/u0;->c()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Ldc/d;->a()Lmb/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->a:Landroid/content/Context;

    .line 12
    .line 13
    invoke-interface {v0, p0}, Lmb/a;->g(Landroid/content/Context;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method public final s(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/collection/mediaapi/controller/b$a;
    .locals 7

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/b;->q()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    iget-boolean p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/b;->f:Z

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->MOTION_ARTIST_WIDE_16X9:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->MOTION_ARTIST_SQUARE_1X1:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 21
    .line 22
    :goto_0
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialVideo(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrame()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move-object v0, v1

    .line 34
    :goto_1
    const/4 v2, 0x1

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/controller/b$a;

    .line 38
    .line 39
    invoke-direct {p0, v0, v2, v1}, Lcom/apple/android/music/collection/mediaapi/controller/b$a;-><init>(Lcom/apple/android/music/mediaapi/models/internals/Artwork;ZLjava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_2
    if-eqz p0, :cond_3

    .line 44
    .line 45
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->CENTERED_FULLSCREEN:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_3
    sget-object p0, Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;->VIP_SQUARE:Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 49
    .line 50
    :goto_2
    const/4 v0, 0x0

    .line 51
    const/4 v3, 0x2

    .line 52
    invoke-static {p1, p0, v0, v3, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtwork$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;ZILjava/lang/Object;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    if-eqz p0, :cond_4

    .line 57
    .line 58
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/controller/b$a;

    .line 59
    .line 60
    invoke-direct {p1, p0, v2, v1}, Lcom/apple/android/music/collection/mediaapi/controller/b$a;-><init>(Lcom/apple/android/music/mediaapi/models/internals/Artwork;ZLjava/lang/String;)V

    .line 61
    .line 62
    .line 63
    return-object p1

    .line 64
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    if-eqz p0, :cond_9

    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getHero()Lcom/apple/android/music/mediaapi/models/internals/Artwork;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-nez p0, :cond_5

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->getRecommendedCropCodes()[Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-eqz p1, :cond_7

    .line 82
    .line 83
    array-length v3, p1

    .line 84
    move v4, v0

    .line 85
    :goto_3
    if-ge v4, v3, :cond_7

    .line 86
    .line 87
    aget-object v5, p1, v4

    .line 88
    .line 89
    sget-object v6, Lj7/a;->vc:Lj7/a;

    .line 90
    .line 91
    invoke-virtual {v6}, Lj7/a;->a()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    invoke-static {v5, v6, v2}, LGj/w;->y(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 96
    .line 97
    .line 98
    move-result v5

    .line 99
    if-eqz v5, :cond_6

    .line 100
    .line 101
    goto :goto_4

    .line 102
    :cond_6
    add-int/lit8 v4, v4, 0x1

    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_7
    move v2, v0

    .line 106
    :goto_4
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/controller/b$a;

    .line 107
    .line 108
    if-eqz v2, :cond_8

    .line 109
    .line 110
    sget-object v0, Lj7/a;->vc:Lj7/a;

    .line 111
    .line 112
    invoke-virtual {v0}, Lj7/a;->a()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    :cond_8
    invoke-direct {p1, p0, v2, v1}, Lcom/apple/android/music/collection/mediaapi/controller/b$a;-><init>(Lcom/apple/android/music/mediaapi/models/internals/Artwork;ZLjava/lang/String;)V

    .line 117
    .line 118
    .line 119
    return-object p1

    .line 120
    :cond_9
    :goto_5
    return-object v1
.end method
