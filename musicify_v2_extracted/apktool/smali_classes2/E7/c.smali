.class public final LE7/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LE7/c$a;,
        LE7/c$b;,
        LE7/c$c;
    }
.end annotation


# static fields
.field public static final synthetic c:I


# instance fields
.field public final a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lq8/W2;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 1

    .line 1
    new-instance p1, LE7/b;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p1, v0}, LE7/b;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, LE7/c;->a:Loi/l;

    .line 11
    .line 12
    new-instance p1, Lq8/W2;

    .line 13
    .line 14
    invoke-direct {p1}, Lq8/W2;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, LE7/c;->b:Lq8/W2;

    .line 18
    .line 19
    return-void
.end method

.method public static a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_6

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getAllArtworkTokens()Ljava/util/Map;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    goto :goto_4

    .line 15
    :cond_0
    sget-object v1, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT_MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 16
    .line 17
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Ljava/lang/CharSequence;

    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    if-eqz v1, :cond_2

    .line 25
    .line 26
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    move v1, v0

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    :goto_0
    move v1, v2

    .line 36
    :goto_1
    sget-object v3, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 37
    .line 38
    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Ljava/lang/CharSequence;

    .line 43
    .line 44
    if-eqz p0, :cond_4

    .line 45
    .line 46
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    if-nez p0, :cond_3

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_3
    move p0, v0

    .line 54
    goto :goto_3

    .line 55
    :cond_4
    :goto_2
    move p0, v2

    .line 56
    :goto_3
    if-eqz v1, :cond_5

    .line 57
    .line 58
    if-nez p0, :cond_6

    .line 59
    .line 60
    :cond_5
    return v2

    .line 61
    :cond_6
    :goto_4
    return v0
.end method

.method public static c(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLcom/apple/android/music/mediaapi/models/internals/EditorialVideo;)LE7/c$a;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkVariantsInfo()Lcom/apple/android/music/model/ArtworkVariantsInfo;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v2}, Lcom/apple/android/music/model/ArtworkVariantsInfo;->getArtworkContentMap()Lcom/apple/android/music/model/ArtworkVariants;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v2, v0

    .line 20
    :goto_0
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getCoverArtworkRecipe()Lcom/apple/android/music/model/CoverArtworkRecipe;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    invoke-virtual {v3}, Lcom/apple/android/music/model/CoverArtworkRecipe;->getColorInfo()Lcom/apple/android/music/model/ColorInfo;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    if-eqz v3, :cond_1

    .line 33
    .line 34
    invoke-virtual {v3}, Lcom/apple/android/music/model/ColorInfo;->getColor4()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move-object v3, v0

    .line 40
    :goto_1
    if-eqz v2, :cond_3

    .line 41
    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    invoke-virtual {v2}, Lcom/apple/android/music/model/ArtworkVariants;->getStaticSquare()Lcom/apple/android/music/model/ArtworkVariant;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    if-eqz v4, :cond_3

    .line 49
    .line 50
    invoke-virtual {v4}, Lcom/apple/android/music/model/ArtworkVariant;->getJoeColor()Lcom/apple/android/music/model/JoeColor;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    if-eqz v4, :cond_3

    .line 55
    .line 56
    :goto_2
    invoke-virtual {v4}, Lcom/apple/android/music/model/JoeColor;->getBgColor()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    goto :goto_3

    .line 61
    :cond_2
    invoke-virtual {v2}, Lcom/apple/android/music/model/ArtworkVariants;->getStatic3x4()Lcom/apple/android/music/model/ArtworkVariant;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    if-eqz v4, :cond_3

    .line 66
    .line 67
    invoke-virtual {v4}, Lcom/apple/android/music/model/ArtworkVariant;->getJoeColor()Lcom/apple/android/music/model/JoeColor;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    if-eqz v4, :cond_3

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_3
    move-object v4, v0

    .line 75
    :goto_3
    if-eqz v2, :cond_5

    .line 76
    .line 77
    if-eqz p1, :cond_4

    .line 78
    .line 79
    invoke-virtual {v2}, Lcom/apple/android/music/model/ArtworkVariants;->getMotionSquare()Lcom/apple/android/music/model/ArtworkVariant;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    if-eqz v5, :cond_5

    .line 84
    .line 85
    invoke-virtual {v5}, Lcom/apple/android/music/model/ArtworkVariant;->getJoeColor()Lcom/apple/android/music/model/JoeColor;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    if-eqz v5, :cond_5

    .line 90
    .line 91
    :goto_4
    invoke-virtual {v5}, Lcom/apple/android/music/model/JoeColor;->getBgColor()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    goto :goto_5

    .line 96
    :cond_4
    invoke-virtual {v2}, Lcom/apple/android/music/model/ArtworkVariants;->getMotion3x4()Lcom/apple/android/music/model/ArtworkVariant;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    if-eqz v5, :cond_5

    .line 101
    .line 102
    invoke-virtual {v5}, Lcom/apple/android/music/model/ArtworkVariant;->getJoeColor()Lcom/apple/android/music/model/JoeColor;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    if-eqz v5, :cond_5

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_5
    move-object v5, v0

    .line 110
    :goto_5
    if-eqz v2, :cond_6

    .line 111
    .line 112
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    goto :goto_6

    .line 117
    :cond_6
    move-object v1, v0

    .line 118
    :goto_6
    const/4 v2, 0x1

    .line 119
    if-nez v4, :cond_a

    .line 120
    .line 121
    if-nez v1, :cond_9

    .line 122
    .line 123
    if-nez v3, :cond_8

    .line 124
    .line 125
    if-eqz p1, :cond_7

    .line 126
    .line 127
    sget-object v6, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_SQUARE:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 128
    .line 129
    goto :goto_7

    .line 130
    :cond_7
    sget-object v6, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 131
    .line 132
    :goto_7
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 133
    .line 134
    .line 135
    move-result-object v6

    .line 136
    invoke-virtual {p0, v6, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkBGColor(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    if-nez v6, :cond_b

    .line 141
    .line 142
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v6

    .line 146
    goto :goto_8

    .line 147
    :cond_8
    move-object v6, v3

    .line 148
    goto :goto_8

    .line 149
    :cond_9
    move-object v6, v1

    .line 150
    goto :goto_8

    .line 151
    :cond_a
    move-object v6, v4

    .line 152
    :cond_b
    :goto_8
    if-nez v5, :cond_11

    .line 153
    .line 154
    if-nez v4, :cond_10

    .line 155
    .line 156
    if-nez v1, :cond_f

    .line 157
    .line 158
    if-nez v3, :cond_12

    .line 159
    .line 160
    if-eqz p2, :cond_c

    .line 161
    .line 162
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getPreviewFrameArtworkBGColor()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    :cond_c
    if-nez v0, :cond_e

    .line 167
    .line 168
    if-eqz p1, :cond_d

    .line 169
    .line 170
    sget-object p1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_SQUARE:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 171
    .line 172
    goto :goto_9

    .line 173
    :cond_d
    sget-object p1, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->DETAIL_TALL:Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;

    .line 174
    .line 175
    :goto_9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;->getFallbackArt()Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-virtual {p0, p1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getEditorialArtworkBGColor(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    if-nez v3, :cond_12

    .line 184
    .line 185
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    goto :goto_a

    .line 190
    :cond_e
    move-object v3, v0

    .line 191
    goto :goto_a

    .line 192
    :cond_f
    move-object v3, v1

    .line 193
    goto :goto_a

    .line 194
    :cond_10
    move-object v3, v4

    .line 195
    goto :goto_a

    .line 196
    :cond_11
    move-object v3, v5

    .line 197
    :cond_12
    :goto_a
    new-instance p0, LE7/c$a;

    .line 198
    .line 199
    invoke-direct {p0, v3, v6}, LE7/c$a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    return-object p0
.end method

.method public static e(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/LibraryAlbum;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/LibraryPlaylist;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isUserCreatedPlaylist()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0

    .line 22
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 23
    return p0
.end method


# virtual methods
.method public final b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/model/ArtworkVariantType;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p3, LE7/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LE7/d;

    .line 7
    .line 8
    iget v1, v0, LE7/d;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LE7/d;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LE7/d;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LE7/d;-><init>(LE7/c;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LE7/d;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LE7/d;->d:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-object p2, v0, LE7/d;->a:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    const/4 p0, 0x0

    .line 54
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-nez p1, :cond_3

    .line 59
    .line 60
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    .line 62
    return-object p0

    .line 63
    :cond_3
    new-instance v1, Landroidx/lifecycle/MutableLiveData;

    .line 64
    .line 65
    invoke-direct {v1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 66
    .line 67
    .line 68
    new-instance v3, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;

    .line 69
    .line 70
    invoke-direct {v3, p1, v1, v2}, Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroidx/lifecycle/MutableLiveData;Z)V

    .line 71
    .line 72
    .line 73
    sget-object p1, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 74
    .line 75
    invoke-virtual {p1, v3, p2}, Lcom/apple/android/music/common/N;->x(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 76
    .line 77
    .line 78
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 79
    .line 80
    sget-object p1, LUj/q;->a:LOj/e;

    .line 81
    .line 82
    invoke-virtual {p1}, LOj/e;->z0()LOj/e;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    new-instance v3, LE7/e;

    .line 87
    .line 88
    invoke-direct {v3, v1, p0}, LE7/e;-><init>(Landroidx/lifecycle/MutableLiveData;Lkotlin/coroutines/Continuation;)V

    .line 89
    .line 90
    .line 91
    iput-object p2, v0, LE7/d;->a:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 92
    .line 93
    iput v2, v0, LE7/d;->d:I

    .line 94
    .line 95
    invoke-static {p1, v3, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    if-ne p0, p3, :cond_4

    .line 100
    .line 101
    return-object p3

    .line 102
    :cond_4
    :goto_1
    check-cast p0, [Ljava/lang/String;

    .line 103
    .line 104
    if-nez p0, :cond_5

    .line 105
    .line 106
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 110
    .line 111
    return-object p0
.end method

.method public final d(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Z)LE7/c$c;
    .locals 3

    .line 1
    invoke-static {p1}, LE7/c;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    sget-object p2, Lcom/apple/android/music/model/ArtworkVariantType;->PORTRAIT_MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object p2, Lcom/apple/android/music/model/ArtworkVariantType;->MOTION:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 14
    .line 15
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;->getAllArtworkTokens()Ljava/util/Map;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Ljava/lang/String;

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    move-object v0, v1

    .line 35
    :goto_1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_2

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    if-eqz p1, :cond_3

    .line 49
    .line 50
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 51
    .line 52
    .line 53
    move-result-wide p3

    .line 54
    invoke-static {p3, p4, v0, p2}, Lcom/apple/android/music/common/N;->q(JLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iget-object p0, p0, LE7/c;->a:Loi/l;

    .line 59
    .line 60
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    check-cast p0, Ljava/lang/String;

    .line 65
    .line 66
    new-instance p1, LE7/c$c;

    .line 67
    .line 68
    sget-object p2, LE7/c$b;->LIBRARY:LE7/c$b;

    .line 69
    .line 70
    invoke-direct {p1, p0, p2}, LE7/c$c;-><init>(Ljava/lang/String;LE7/c$b;)V

    .line 71
    .line 72
    .line 73
    return-object p1

    .line 74
    :cond_3
    :goto_2
    if-nez p4, :cond_4

    .line 75
    .line 76
    new-instance p0, LE7/c$c;

    .line 77
    .line 78
    sget-object p1, LE7/c$b;->CATALOG:LE7/c$b;

    .line 79
    .line 80
    invoke-direct {p0, v1, p1}, LE7/c$c;-><init>(Ljava/lang/String;LE7/c$b;)V

    .line 81
    .line 82
    .line 83
    return-object p0

    .line 84
    :cond_4
    if-eqz p3, :cond_5

    .line 85
    .line 86
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;->getHlsVideoUrl()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    :cond_5
    new-instance p0, LE7/c$c;

    .line 91
    .line 92
    sget-object p1, LE7/c$b;->CATALOG:LE7/c$b;

    .line 93
    .line 94
    invoke-direct {p0, v1, p1}, LE7/c$c;-><init>(Ljava/lang/String;LE7/c$b;)V

    .line 95
    .line 96
    .line 97
    return-object p0
.end method
