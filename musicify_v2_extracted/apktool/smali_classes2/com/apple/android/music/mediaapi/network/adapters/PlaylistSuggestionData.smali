.class public final Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$Companion;,
        Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$SuggestedSongsSourceName;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\n\u0018\u0000 \u00192\u00020\u0001:\u0002\u0019\u001aB\u0019\u0012\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J&\u0010\u000c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0003J\u001e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0003J\u0016\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0003J\u0006\u0010\u0016\u001a\u00020\rJ\u0006\u0010\u0017\u001a\u00020\u0011J\u0006\u0010\u0018\u001a\u00020\u0003R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R&\u0010\u0008\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;",
        "Ljava/io/Serializable;",
        "name",
        "",
        "targetContent",
        "Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;",
        "<init>",
        "(Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;)V",
        "offered",
        "",
        "Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;",
        "selected",
        "addOfferedSuggestion",
        "",
        "item",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "impressed",
        "",
        "previewed",
        "source",
        "addSuggestionPreviewed",
        "addSelectedSuggestion",
        "clearSuggestionsData",
        "isSuggestionsDataEmpty",
        "getRequestBodyWithImpressions",
        "Companion",
        "SuggestedSongsSourceName",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$Companion;

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private final name:Ljava/lang/String;

.field private final offered:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;",
            ">;>;"
        }
    .end annotation
.end field

.field private final selected:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;",
            ">;"
        }
    .end annotation
.end field

.field private final targetContent:Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->Companion:Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData$Companion;

    .line 8
    .line 9
    const-string v0, "PlaylistSuggestionData"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;)V
    .locals 1

    .line 1
    const-string v0, "targetContent"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->name:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->targetContent:Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;

    .line 12
    .line 13
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->offered:Ljava/util/Map;

    .line 19
    .line 20
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 21
    .line 22
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->selected:Ljava/util/Map;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final addOfferedSuggestion(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZZLjava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "source"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v1, 0x1

    .line 28
    const-string v2, ""

    .line 29
    .line 30
    if-eq v0, v1, :cond_3

    .line 31
    .line 32
    const/4 v1, 0x2

    .line 33
    if-eq v0, v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    move-object v2, v0

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    move-object v0, p1

    .line 45
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MusicVideo;

    .line 46
    .line 47
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-nez v0, :cond_1

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-nez v0, :cond_1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    move-object v0, p1

    .line 61
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Song;

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-nez v0, :cond_1

    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    if-nez v0, :cond_1

    .line 74
    .line 75
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->offered:Ljava/util/Map;

    .line 76
    .line 77
    invoke-interface {v0, p4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Ljava/util/Map;

    .line 82
    .line 83
    if-nez v0, :cond_4

    .line 84
    .line 85
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 86
    .line 87
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 88
    .line 89
    .line 90
    :cond_4
    invoke-interface {v0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-nez v1, :cond_5

    .line 95
    .line 96
    new-instance v1, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;

    .line 97
    .line 98
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    new-instance v3, Lcom/apple/android/music/mediaapi/network/adapters/Meta;

    .line 103
    .line 104
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 109
    .line 110
    .line 111
    move-result-object p3

    .line 112
    invoke-direct {v3, p2, p3, p4}, Lcom/apple/android/music/mediaapi/network/adapters/Meta;-><init>(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    invoke-direct {v1, v2, p1, v3}, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/Meta;)V

    .line 116
    .line 117
    .line 118
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    :cond_5
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->offered:Ljava/util/Map;

    .line 122
    .line 123
    invoke-interface {p0, p4, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    return-void
.end method

.method public final addSelectedSuggestion(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "source"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, ""

    .line 17
    .line 18
    if-eq v0, v1, :cond_2

    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    if-eq v0, v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move-object v2, v0

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    move-object v0, p1

    .line 33
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MusicVideo;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-nez v0, :cond_0

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-nez v0, :cond_0

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    move-object v0, p1

    .line 49
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Song;

    .line 50
    .line 51
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-nez v0, :cond_0

    .line 56
    .line 57
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    if-nez v0, :cond_0

    .line 62
    .line 63
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->selected:Ljava/util/Map;

    .line 64
    .line 65
    invoke-interface {v0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_3

    .line 70
    .line 71
    new-instance v0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;

    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    new-instance v1, Lcom/apple/android/music/mediaapi/network/adapters/Meta;

    .line 78
    .line 79
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 80
    .line 81
    invoke-direct {v1, v3, v3, p2}, Lcom/apple/android/music/mediaapi/network/adapters/Meta;-><init>(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-direct {v0, v2, p1, v1}, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/network/adapters/Meta;)V

    .line 85
    .line 86
    .line 87
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->selected:Ljava/util/Map;

    .line 88
    .line 89
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->selected:Ljava/util/Map;

    .line 94
    .line 95
    invoke-interface {p0, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method public final addSuggestionPreviewed(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLjava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "source"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v1, 0x1

    .line 28
    const-string v2, ""

    .line 29
    .line 30
    if-eq v0, v1, :cond_4

    .line 31
    .line 32
    const/4 v1, 0x2

    .line 33
    if-eq v0, v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    if-nez p1, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    move-object v2, p1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    move-object v0, p1

    .line 45
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MusicVideo;

    .line 46
    .line 47
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-nez v0, :cond_3

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-nez p1, :cond_1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    move-object v2, v0

    .line 61
    goto :goto_0

    .line 62
    :cond_4
    move-object v0, p1

    .line 63
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Song;

    .line 64
    .line 65
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUniversalCloudLibraryId()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-nez v0, :cond_3

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-nez p1, :cond_1

    .line 76
    .line 77
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->offered:Ljava/util/Map;

    .line 78
    .line 79
    invoke-interface {p1, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    check-cast p1, Ljava/util/Map;

    .line 84
    .line 85
    if-nez p1, :cond_5

    .line 86
    .line 87
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 88
    .line 89
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 90
    .line 91
    .line 92
    :cond_5
    invoke-interface {p1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_6

    .line 97
    .line 98
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    check-cast v0, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;

    .line 103
    .line 104
    if-eqz v0, :cond_6

    .line 105
    .line 106
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->getMeta()Lcom/apple/android/music/mediaapi/network/adapters/Meta;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    if-eqz v0, :cond_6

    .line 111
    .line 112
    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-virtual {v0, p2}, Lcom/apple/android/music/mediaapi/network/adapters/Meta;->setPreviewed(Ljava/lang/Boolean;)V

    .line 117
    .line 118
    .line 119
    :cond_6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->offered:Ljava/util/Map;

    .line 120
    .line 121
    invoke-interface {p0, p3, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    return-void
.end method

.method public final clearSuggestionsData()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->offered:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->selected:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {p0}, Ljava/util/Map;->clear()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final getRequestBodyWithImpressions()Ljava/lang/String;
    .locals 14

    .line 1
    new-instance v0, Lgk/z;

    .line 2
    .line 3
    invoke-direct {v0}, Lgk/z;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->targetContent:Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "type"

    .line 13
    .line 14
    const-string v3, "id"

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-instance v1, Lgk/z;

    .line 26
    .line 27
    invoke-direct {v1}, Lgk/z;-><init>()V

    .line 28
    .line 29
    .line 30
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->targetContent:Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;

    .line 31
    .line 32
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;->getId()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-static {v4}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v1, v4, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 41
    .line 42
    .line 43
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->targetContent:Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;

    .line 44
    .line 45
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/network/adapters/TargetContent;->getType()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-static {v4}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-virtual {v1, v4, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 54
    .line 55
    .line 56
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    invoke-virtual {v1}, Lgk/z;->a()Lgk/y;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const-string v4, "targetContent"

    .line 63
    .line 64
    invoke-virtual {v0, v1, v4}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->name:Ljava/lang/String;

    .line 69
    .line 70
    if-nez v1, :cond_2

    .line 71
    .line 72
    const-string v1, " "

    .line 73
    .line 74
    :cond_2
    const-string v4, "playlistName"

    .line 75
    .line 76
    invoke-static {v1}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v0, v1, v4}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 81
    .line 82
    .line 83
    :goto_1
    new-instance v1, Lgk/z;

    .line 84
    .line 85
    invoke-direct {v1}, Lgk/z;-><init>()V

    .line 86
    .line 87
    .line 88
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->offered:Ljava/util/Map;

    .line 89
    .line 90
    invoke-interface {v4}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 99
    .line 100
    .line 101
    move-result v5

    .line 102
    const-string v6, "meta"

    .line 103
    .line 104
    if-eqz v5, :cond_4

    .line 105
    .line 106
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    check-cast v5, Ljava/lang/String;

    .line 111
    .line 112
    new-instance v7, Lgk/e;

    .line 113
    .line 114
    invoke-direct {v7}, Lgk/e;-><init>()V

    .line 115
    .line 116
    .line 117
    iget-object v8, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->offered:Ljava/util/Map;

    .line 118
    .line 119
    invoke-interface {v8, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v8

    .line 123
    check-cast v8, Ljava/util/Map;

    .line 124
    .line 125
    if-eqz v8, :cond_3

    .line 126
    .line 127
    invoke-interface {v8}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    if-eqz v8, :cond_3

    .line 132
    .line 133
    check-cast v8, Ljava/lang/Iterable;

    .line 134
    .line 135
    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 136
    .line 137
    .line 138
    move-result-object v8

    .line 139
    :goto_3
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 140
    .line 141
    .line 142
    move-result v9

    .line 143
    if-eqz v9, :cond_3

    .line 144
    .line 145
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v9

    .line 149
    check-cast v9, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;

    .line 150
    .line 151
    new-instance v10, Lgk/z;

    .line 152
    .line 153
    invoke-direct {v10}, Lgk/z;-><init>()V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->getId()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v11

    .line 160
    invoke-static {v11}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 161
    .line 162
    .line 163
    move-result-object v11

    .line 164
    invoke-virtual {v10, v11, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->getType()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v11

    .line 171
    invoke-static {v11}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 172
    .line 173
    .line 174
    move-result-object v11

    .line 175
    invoke-virtual {v10, v11, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 176
    .line 177
    .line 178
    new-instance v11, Lgk/z;

    .line 179
    .line 180
    invoke-direct {v11}, Lgk/z;-><init>()V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->getMeta()Lcom/apple/android/music/mediaapi/network/adapters/Meta;

    .line 184
    .line 185
    .line 186
    move-result-object v12

    .line 187
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/network/adapters/Meta;->getImpressed()Ljava/lang/Boolean;

    .line 188
    .line 189
    .line 190
    move-result-object v12

    .line 191
    invoke-static {v12}, Lgk/m;->a(Ljava/lang/Boolean;)Lgk/B;

    .line 192
    .line 193
    .line 194
    move-result-object v12

    .line 195
    const-string v13, "impressed"

    .line 196
    .line 197
    invoke-virtual {v11, v12, v13}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->getMeta()Lcom/apple/android/music/mediaapi/network/adapters/Meta;

    .line 201
    .line 202
    .line 203
    move-result-object v9

    .line 204
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/network/adapters/Meta;->getPreviewed()Ljava/lang/Boolean;

    .line 205
    .line 206
    .line 207
    move-result-object v9

    .line 208
    invoke-static {v9}, Lgk/m;->a(Ljava/lang/Boolean;)Lgk/B;

    .line 209
    .line 210
    .line 211
    move-result-object v9

    .line 212
    const-string v12, "previewed"

    .line 213
    .line 214
    invoke-virtual {v11, v9, v12}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 215
    .line 216
    .line 217
    sget-object v9, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 218
    .line 219
    invoke-virtual {v11}, Lgk/z;->a()Lgk/y;

    .line 220
    .line 221
    .line 222
    move-result-object v9

    .line 223
    invoke-virtual {v10, v9, v6}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 224
    .line 225
    .line 226
    invoke-virtual {v10}, Lgk/z;->a()Lgk/y;

    .line 227
    .line 228
    .line 229
    move-result-object v9

    .line 230
    invoke-virtual {v7, v9}, Lgk/e;->a(Lgk/l;)V

    .line 231
    .line 232
    .line 233
    goto :goto_3

    .line 234
    :cond_3
    sget-object v6, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 235
    .line 236
    invoke-virtual {v7}, Lgk/e;->b()Lgk/d;

    .line 237
    .line 238
    .line 239
    move-result-object v6

    .line 240
    invoke-virtual {v1, v6, v5}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 241
    .line 242
    .line 243
    goto/16 :goto_2

    .line 244
    .line 245
    :cond_4
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 246
    .line 247
    invoke-virtual {v1}, Lgk/z;->a()Lgk/y;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    const-string v4, "offered"

    .line 252
    .line 253
    invoke-virtual {v0, v1, v4}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 254
    .line 255
    .line 256
    new-instance v1, Lgk/e;

    .line 257
    .line 258
    invoke-direct {v1}, Lgk/e;-><init>()V

    .line 259
    .line 260
    .line 261
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->selected:Ljava/util/Map;

    .line 262
    .line 263
    invoke-interface {p0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 264
    .line 265
    .line 266
    move-result-object p0

    .line 267
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 268
    .line 269
    .line 270
    move-result-object p0

    .line 271
    :goto_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 272
    .line 273
    .line 274
    move-result v4

    .line 275
    if-eqz v4, :cond_5

    .line 276
    .line 277
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v4

    .line 281
    check-cast v4, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;

    .line 282
    .line 283
    new-instance v5, Lgk/z;

    .line 284
    .line 285
    invoke-direct {v5}, Lgk/z;-><init>()V

    .line 286
    .line 287
    .line 288
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->getId()Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v7

    .line 292
    invoke-static {v7}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 293
    .line 294
    .line 295
    move-result-object v7

    .line 296
    invoke-virtual {v5, v7, v3}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 297
    .line 298
    .line 299
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->getType()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v7

    .line 303
    invoke-static {v7}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 304
    .line 305
    .line 306
    move-result-object v7

    .line 307
    invoke-virtual {v5, v7, v2}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 308
    .line 309
    .line 310
    new-instance v7, Lgk/z;

    .line 311
    .line 312
    invoke-direct {v7}, Lgk/z;-><init>()V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/network/adapters/SuggestionImpressions;->getMeta()Lcom/apple/android/music/mediaapi/network/adapters/Meta;

    .line 316
    .line 317
    .line 318
    move-result-object v4

    .line 319
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/network/adapters/Meta;->getSource()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v4

    .line 323
    invoke-static {v4}, Lgk/m;->c(Ljava/lang/String;)Lgk/B;

    .line 324
    .line 325
    .line 326
    move-result-object v4

    .line 327
    const-string v8, "source"

    .line 328
    .line 329
    invoke-virtual {v7, v4, v8}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 330
    .line 331
    .line 332
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 333
    .line 334
    invoke-virtual {v7}, Lgk/z;->a()Lgk/y;

    .line 335
    .line 336
    .line 337
    move-result-object v4

    .line 338
    invoke-virtual {v5, v4, v6}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 339
    .line 340
    .line 341
    invoke-virtual {v5}, Lgk/z;->a()Lgk/y;

    .line 342
    .line 343
    .line 344
    move-result-object v4

    .line 345
    invoke-virtual {v1, v4}, Lgk/e;->a(Lgk/l;)V

    .line 346
    .line 347
    .line 348
    goto :goto_4

    .line 349
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 350
    .line 351
    invoke-virtual {v1}, Lgk/e;->b()Lgk/d;

    .line 352
    .line 353
    .line 354
    move-result-object p0

    .line 355
    const-string v1, "selected"

    .line 356
    .line 357
    invoke-virtual {v0, p0, v1}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 358
    .line 359
    .line 360
    invoke-virtual {v0}, Lgk/z;->a()Lgk/y;

    .line 361
    .line 362
    .line 363
    move-result-object p0

    .line 364
    invoke-virtual {p0}, Lgk/y;->toString()Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object p0

    .line 368
    return-object p0
.end method

.method public final isSuggestionsDataEmpty()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->offered:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/network/adapters/PlaylistSuggestionData;->selected:Ljava/util/Map;

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method
