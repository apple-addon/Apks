.class public final Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J7\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0016j\u0008\u0012\u0004\u0012\u00020\u0014`\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\'\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001aH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010\'\u001a\u00020\n2\u0006\u0010&\u001a\u00020%H\u0002\u00a2\u0006\u0004\u0008\'\u0010(J\u001f\u0010*\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0006\u0010)\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008*\u0010+J\u0017\u0010,\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008,\u0010\u0012J\u0017\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0-H\u0016\u00a2\u0006\u0004\u0008.\u0010/J\u000f\u00100\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u00080\u0010\u000cJ-\u00101\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001a2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013\u00a2\u0006\u0004\u00081\u00102R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u00103\u001a\u0004\u00084\u00105R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u00106\u001a\u0004\u00087\u00108R\u001c\u0010:\u001a\n 9*\u0004\u0018\u00010\u000f0\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008<\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R\u0018\u0010A\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008A\u0010BR\u001a\u0010D\u001a\u0008\u0012\u0004\u0012\u00020%0C8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010ER\u0018\u0010F\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008F\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008G\u0010BR\u0018\u0010I\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008I\u0010JR\u0018\u0010K\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008K\u0010;\u00a8\u0006L"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSession;",
        "LNj/G;",
        "scope",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "mediaApiResponse",
        "",
        "onlyDownloads",
        "<init>",
        "(LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/lang/Boolean;)V",
        "",
        "initPlaylistInCatalogueSearch",
        "()V",
        "loadAllSearchInPlaylistCatalogue",
        "(LNj/G;)V",
        "",
        "searchTerm",
        "searchPlaylistItemsCatalogue",
        "(Ljava/lang/String;)V",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "searchEntities",
        "Ljava/util/LinkedHashSet;",
        "Lkotlin/collections/LinkedHashSet;",
        "searchICUSearch",
        "(Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/LinkedHashSet;",
        "",
        "searchResultsList",
        "prepareAndSendSearchPlaylistItemsCatalogueResults",
        "(Ljava/lang/String;Ljava/util/List;)V",
        "searchPlaylistItemsInLibrary",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lcom/apple/android/medialibrary/results/n;",
        "searchQueryResults",
        "Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;",
        "transformPlaylistItemsInLibrarySearchResultsToMediaApi",
        "(Lcom/apple/android/medialibrary/results/n;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
        "mediaApiSearchResultsResponse",
        "sendResults",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V",
        "description",
        "reportError",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Ljava/lang/String;)V",
        "searchPlaylistItems",
        "Landroidx/lifecycle/H;",
        "searchResultsResponseObservable",
        "()Landroidx/lifecycle/H;",
        "cancel",
        "searchPlaylistItemsCatalogueBruteForce",
        "(Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;",
        "LNj/G;",
        "getScope",
        "()LNj/G;",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "getMediaApiResponse",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "kotlin.jvm.PlatformType",
        "TAG",
        "Ljava/lang/String;",
        "lastSearchedTerm",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;",
        "sessionType",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;",
        "LNj/r0;",
        "searchPlaylistItemsJob",
        "LNj/r0;",
        "Landroidx/lifecycle/MutableLiveData;",
        "searchResultsResponseLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "loadAllPaginationJob",
        "mediaApiResponseCallbacksFlowJob",
        "LN6/f;",
        "itemsQueryParams",
        "LN6/f;",
        "localLanguage",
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


# instance fields
.field private final TAG:Ljava/lang/String;

.field private itemsQueryParams:LN6/f;

.field private lastSearchedTerm:Ljava/lang/String;

.field private loadAllPaginationJob:LNj/r0;

.field private localLanguage:Ljava/lang/String;

.field private final mediaApiResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

.field private mediaApiResponseCallbacksFlowJob:LNj/r0;

.field private final scope:LNj/G;

.field private searchPlaylistItemsJob:LNj/r0;

.field private final searchResultsResponseLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            ">;"
        }
    .end annotation
.end field

.field private sessionType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;


# direct methods
.method public constructor <init>(LNj/G;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;Ljava/lang/Boolean;)V
    .locals 6

    .line 1
    const-string v0, "scope"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "mediaApiResponse"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->scope:LNj/G;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->mediaApiResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 17
    .line 18
    const-string p1, "MediaApiPlaylistSearchSessionImpl"

    .line 19
    .line 20
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->TAG:Ljava/lang/String;

    .line 21
    .line 22
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 23
    .line 24
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->searchResultsResponseLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 28
    .line 29
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const-wide/16 v0, 0x0

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    aget-object p1, p1, v2

    .line 39
    .line 40
    if-eqz p1, :cond_0

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 49
    .line 50
    .line 51
    move-result-wide v3

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    move-wide v3, v0

    .line 54
    :goto_0
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    const/4 p2, 0x0

    .line 59
    if-eqz p1, :cond_1

    .line 60
    .line 61
    aget-object p1, p1, v2

    .line 62
    .line 63
    if-eqz p1, :cond_1

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    move-object p1, p2

    .line 71
    :goto_1
    instance-of v5, p1, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 72
    .line 73
    if-eqz v5, :cond_2

    .line 74
    .line 75
    move-object p2, p1

    .line 76
    check-cast p2, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;

    .line 77
    .line 78
    :cond_2
    if-eqz p2, :cond_3

    .line 79
    .line 80
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isSmart()Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    goto :goto_2

    .line 85
    :cond_3
    move p1, v2

    .line 86
    :goto_2
    if-eqz p2, :cond_4

    .line 87
    .line 88
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/PlaylistLibraryAttributes;->isFavoritePlaylist()Z

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    goto :goto_3

    .line 93
    :cond_4
    move p2, v2

    .line 94
    :goto_3
    cmp-long v0, v3, v0

    .line 95
    .line 96
    if-lez v0, :cond_9

    .line 97
    .line 98
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->LIBRARY:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 99
    .line 100
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->sessionType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 101
    .line 102
    new-instance v0, LN6/f$a;

    .line 103
    .line 104
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 105
    .line 106
    .line 107
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 108
    .line 109
    invoke-virtual {v0, v1}, LN6/f$a;->b(LN6/g$c;)V

    .line 110
    .line 111
    .line 112
    sget-object v1, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 113
    .line 114
    invoke-virtual {v0, v1}, LN6/f$a;->b(LN6/g$c;)V

    .line 115
    .line 116
    .line 117
    iput-boolean v2, v0, LN6/h$a;->f:Z

    .line 118
    .line 119
    if-eqz p2, :cond_5

    .line 120
    .line 121
    const/4 v1, 0x1

    .line 122
    iput-boolean v1, v0, LN6/h$a;->j:Z

    .line 123
    .line 124
    :cond_5
    if-eqz p1, :cond_6

    .line 125
    .line 126
    if-nez p2, :cond_6

    .line 127
    .line 128
    sget-object p1, LN6/f$b;->CollectionTypeSmartPlaylist:LN6/f$b;

    .line 129
    .line 130
    const-string p2, "collectionType"

    .line 131
    .line 132
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    iput-object p1, v0, LN6/f$a;->o:LN6/f$b;

    .line 136
    .line 137
    :cond_6
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 138
    .line 139
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    if-eqz p1, :cond_7

    .line 144
    .line 145
    sget-object p1, LN6/g$a;->Downloaded:LN6/g$a;

    .line 146
    .line 147
    iput-object p1, v0, LN6/h$a;->c:LN6/g$a;

    .line 148
    .line 149
    :cond_7
    new-instance p1, LN6/f;

    .line 150
    .line 151
    invoke-direct {p1, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 152
    .line 153
    .line 154
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->itemsQueryParams:LN6/f;

    .line 155
    .line 156
    sget-object p1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 157
    .line 158
    sget-object p2, LM6/d$b;->ID_TYPE_PID:LM6/d$b;

    .line 159
    .line 160
    new-instance p3, LM6/d;

    .line 161
    .line 162
    invoke-direct {p3, p1, p2, v3, v4}, LM6/d;-><init>(Lcom/apple/android/medialibrary/library/MediaLibrary$e;LM6/d$b;J)V

    .line 163
    .line 164
    .line 165
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->itemsQueryParams:LN6/f;

    .line 166
    .line 167
    if-eqz p1, :cond_8

    .line 168
    .line 169
    iput-object p3, p1, LN6/h;->k:LM6/d;

    .line 170
    .line 171
    :cond_8
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    invoke-virtual {p1}, Llb/a;->a()LCk/b0;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    iget-object p1, p1, LCk/b0;->a:Ljava/lang/Object;

    .line 180
    .line 181
    check-cast p1, Landroid/content/Context;

    .line 182
    .line 183
    invoke-static {p1}, LQ6/a;->b(Landroid/content/Context;)[Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    check-cast p1, Ljava/lang/String;

    .line 192
    .line 193
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->localLanguage:Ljava/lang/String;

    .line 194
    .line 195
    return-void

    .line 196
    :cond_9
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->CATALOGUE:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 197
    .line 198
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->sessionType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 199
    .line 200
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->initPlaylistInCatalogueSearch()V

    .line 201
    .line 202
    .line 203
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/n;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->searchPlaylistItemsInLibrary$lambda$2(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/n;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getLastSearchedTerm$p(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->lastSearchedTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getLoadAllPaginationJob$p(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;)LNj/r0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->loadAllPaginationJob:LNj/r0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getSessionType$p(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;)Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->sessionType:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$p(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$loadAllSearchInPlaylistCatalogue(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;LNj/G;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->loadAllSearchInPlaylistCatalogue(LNj/G;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$prepareAndSendSearchPlaylistItemsCatalogueResults(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Ljava/lang/String;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->prepareAndSendSearchPlaylistItemsCatalogueResults(Ljava/lang/String;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$reportError(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->reportError(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$searchICUSearch(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/LinkedHashSet;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->searchICUSearch(Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$searchPlaylistItemsCatalogue(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->searchPlaylistItemsCatalogue(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$searchPlaylistItemsInLibrary(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->searchPlaylistItemsInLibrary(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$setLoadAllPaginationJob$p(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;LNj/r0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->loadAllPaginationJob:LNj/r0;

    .line 2
    .line 3
    return-void
.end method

.method private final initPlaylistInCatalogueSearch()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->mediaApiResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getMediaApiResponseEventLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, LA9/a;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v0, v1

    .line 18
    :goto_0
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v0, v0, LA9/a;->a:LA9/b;

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move-object v0, v1

    .line 24
    :goto_1
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->scope:LNj/G;

    .line 28
    .line 29
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 30
    .line 31
    sget-object v2, LXj/b;->b:LXj/b;

    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1;

    .line 34
    .line 35
    invoke-direct {v3, p0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$initPlaylistInCatalogueSearch$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 36
    .line 37
    .line 38
    const/4 v4, 0x2

    .line 39
    invoke-static {v0, v2, v1, v3, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->mediaApiResponseCallbacksFlowJob:LNj/r0;

    .line 44
    .line 45
    return-void
.end method

.method private final loadAllSearchInPlaylistCatalogue(LNj/G;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->loadAllPaginationJob:LNj/r0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->loadAllPaginationJob:LNj/r0;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-interface {v0}, LNj/r0;->e0()Z

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->loadAllPaginationJob:LNj/r0;

    .line 16
    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->loadAllPaginationJob:LNj/r0;

    .line 26
    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    invoke-interface {v0}, LNj/r0;->e0()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/4 v1, 0x1

    .line 34
    if-ne v0, v1, :cond_3

    .line 35
    .line 36
    :cond_2
    return-void

    .line 37
    :cond_3
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$loadAllSearchInPlaylistCatalogue$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 41
    .line 42
    .line 43
    const/4 p0, 0x3

    .line 44
    invoke-static {p1, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method private final prepareAndSendSearchPlaylistItemsCatalogueResults(Ljava/lang/String;Ljava/util/List;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->setSearchTerm(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->CATALOGUE:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->setSearchSessionType(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 15
    .line 16
    invoke-direct {p1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;-><init>()V

    .line 17
    .line 18
    .line 19
    new-instance v1, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v7, 0x0

    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    const/16 v8, 0x3f

    .line 28
    .line 29
    const/4 v9, 0x0

    .line 30
    invoke-direct/range {v1 .. v9}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;ILkotlin/jvm/internal/g;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, p2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->setData(Ljava/util/List;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setSong(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->setResults(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)V

    .line 40
    .line 41
    .line 42
    invoke-static {v1}, LC9/G;->m(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 43
    .line 44
    .line 45
    invoke-direct {p0, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->sendResults(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method private final reportError(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Ljava/lang/String;)V
    .locals 9

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/Error;

    .line 2
    .line 3
    const/16 v7, 0x3f

    .line 4
    .line 5
    const/4 v8, 0x0

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/mediaapi/models/Error;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/ErrorMeta;ILkotlin/jvm/internal/g;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p2}, Lcom/apple/android/music/mediaapi/models/Error;->setTitle(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->setError(Lcom/apple/android/music/mediaapi/models/Error;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->searchResultsResponseLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method private final searchICUSearch(Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/LinkedHashSet;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ")",
            "Ljava/util/LinkedHashSet<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v1, Lcom/apple/android/mediaservices/javanative/utils/SVSearchMatcher$SearchMatcherNative;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->localLanguage:Ljava/lang/String;

    .line 12
    .line 13
    const/4 v3, 0x3

    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-direct {v1, p1, v2, v3, v4}, Lcom/apple/android/mediaservices/javanative/utils/SVSearchMatcher$SearchMatcherNative;-><init>(Ljava/lang/String;Ljava/lang/String;IZ)V

    .line 16
    .line 17
    .line 18
    if-eqz p2, :cond_7

    .line 19
    .line 20
    array-length p1, p2

    .line 21
    :goto_0
    if-ge v4, p1, :cond_7

    .line 22
    .line 23
    aget-object v2, p2, v4

    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const/4 v5, 0x2

    .line 30
    invoke-virtual {v1, v3, v5}, Lcom/apple/android/mediaservices/javanative/utils/SVSearchMatcher$SearchMatcherNative;->matches(Ljava/lang/String;I)Z

    .line 31
    .line 32
    .line 33
    move-result v6

    .line 34
    if-eqz v6, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_0
    const/4 v6, 0x5

    .line 41
    invoke-virtual {v1, v3, v6}, Lcom/apple/android/mediaservices/javanative/utils/SVSearchMatcher$SearchMatcherNative;->matches(Ljava/lang/String;I)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    invoke-virtual {v0, v2}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_1
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->searchPlaylistItemsJob:LNj/r0;

    .line 52
    .line 53
    if-eqz v3, :cond_2

    .line 54
    .line 55
    invoke-interface {v3}, LNj/r0;->e0()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    const/4 v7, 0x1

    .line 60
    if-ne v3, v7, :cond_2

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_2
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    if-eqz v3, :cond_3

    .line 68
    .line 69
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    goto :goto_1

    .line 74
    :cond_3
    const/4 v3, 0x0

    .line 75
    :goto_1
    if-eqz v3, :cond_6

    .line 76
    .line 77
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 78
    .line 79
    .line 80
    move-result v7

    .line 81
    if-eqz v7, :cond_4

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_4
    invoke-virtual {v1, v3, v5}, Lcom/apple/android/mediaservices/javanative/utils/SVSearchMatcher$SearchMatcherNative;->matches(Ljava/lang/String;I)Z

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    if-eqz v5, :cond_5

    .line 89
    .line 90
    invoke-virtual {v0, v2}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_5
    invoke-virtual {v1, v3, v6}, Lcom/apple/android/mediaservices/javanative/utils/SVSearchMatcher$SearchMatcherNative;->matches(Ljava/lang/String;I)Z

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    if-eqz v3, :cond_6

    .line 99
    .line 100
    invoke-virtual {v0, v2}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    :cond_6
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_7
    :goto_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 110
    .line 111
    .line 112
    return-object v0
.end method

.method private final searchPlaylistItemsCatalogue(Ljava/lang/String;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->mediaApiResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    aget-object v0, v0, v2

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const-string v2, "tracks"

    .line 22
    .line 23
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object v0, v1

    .line 37
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->scope:LNj/G;

    .line 38
    .line 39
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 40
    .line 41
    sget-object v3, LXj/b;->b:LXj/b;

    .line 42
    .line 43
    new-instance v4, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;

    .line 44
    .line 45
    invoke-direct {v4, p0, p1, v0, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsCatalogue$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V

    .line 46
    .line 47
    .line 48
    const/4 p1, 0x2

    .line 49
    invoke-static {v2, v3, v1, v4, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->searchPlaylistItemsJob:LNj/r0;

    .line 54
    .line 55
    return-void
.end method

.method private final searchPlaylistItemsInLibrary(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1;->label:I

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
    iput v1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1;->L$2:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 39
    .line 40
    iget-object p1, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1;->L$1:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Ljava/lang/String;

    .line 43
    .line 44
    iget-object v0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1;->L$0:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;

    .line 47
    .line 48
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    move-object v12, p2

    .line 52
    move-object p2, p0

    .line 53
    move-object p0, v0

    .line 54
    move-object v0, v12

    .line 55
    goto/16 :goto_2

    .line 56
    .line 57
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 58
    .line 59
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 60
    .line 61
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    throw p0

    .line 65
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    new-instance p2, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 69
    .line 70
    invoke-direct {p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 74
    .line 75
    .line 76
    move-result-wide v4

    .line 77
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->itemsQueryParams:LN6/f;

    .line 78
    .line 79
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    if-eqz v2, :cond_8

    .line 87
    .line 88
    iget-object v9, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->itemsQueryParams:LN6/f;

    .line 89
    .line 90
    move-object v10, v2

    .line 91
    check-cast v10, Lcom/apple/android/medialibrary/library/a;

    .line 92
    .line 93
    invoke-virtual {v10}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    if-eqz v2, :cond_3

    .line 98
    .line 99
    iget-object v7, v10, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 100
    .line 101
    sget v2, LF6/p;->i:I

    .line 102
    .line 103
    const-string v2, "library"

    .line 104
    .line 105
    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    const-string v2, "searchPattern"

    .line 109
    .line 110
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    const-string v2, "params"

    .line 114
    .line 115
    invoke-static {v9, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    const-string v2, "idGenerator"

    .line 119
    .line 120
    iget-object v6, v10, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 121
    .line 122
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    move-object v2, v6

    .line 126
    new-instance v6, LF6/p;

    .line 127
    .line 128
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 131
    .line 132
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 133
    .line 134
    .line 135
    move-result v11

    .line 136
    move-object v8, p1

    .line 137
    invoke-direct/range {v6 .. v11}, LF6/p;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Ljava/lang/String;LN6/g;Lcom/apple/android/medialibrary/library/a;I)V

    .line 138
    .line 139
    .line 140
    sget-object p1, LF6/n;->e:Ljava/util/concurrent/ExecutorService;

    .line 141
    .line 142
    sget-object v2, LWh/a;->a:LOh/o;

    .line 143
    .line 144
    new-instance v2, LOh/d;

    .line 145
    .line 146
    invoke-direct {v2, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v6, v2}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    new-instance v2, LG6/i;

    .line 154
    .line 155
    iget-object v7, v10, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 156
    .line 157
    invoke-direct {v2, v6, v7}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 158
    .line 159
    .line 160
    new-instance v9, LMh/f;

    .line 161
    .line 162
    invoke-direct {v9, p1, v2}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 163
    .line 164
    .line 165
    new-instance p1, LG6/h;

    .line 166
    .line 167
    invoke-direct {p1, v6, v7}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 168
    .line 169
    .line 170
    new-instance v2, LMh/d;

    .line 171
    .line 172
    invoke-direct {v2, v9, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 173
    .line 174
    .line 175
    new-instance p1, LG6/j;

    .line 176
    .line 177
    invoke-direct {p1, v6, v7}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 178
    .line 179
    .line 180
    new-instance v6, LMh/g;

    .line 181
    .line 182
    invoke-direct {v6, v2, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 183
    .line 184
    .line 185
    goto :goto_1

    .line 186
    :cond_3
    move-object v8, p1

    .line 187
    new-instance p1, LA6/b;

    .line 188
    .line 189
    new-instance v2, Ljava/lang/StringBuilder;

    .line 190
    .line 191
    const-string v6, "searchForPlaylistItemsWithPattern error, state = "

    .line 192
    .line 193
    invoke-direct {v2, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    iget-object v6, v10, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 197
    .line 198
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    invoke-direct {p1, v2}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 209
    .line 210
    .line 211
    move-result-object v6

    .line 212
    :goto_1
    new-instance p1, LL0/g;

    .line 213
    .line 214
    const/4 v2, 0x5

    .line 215
    invoke-direct {p1, p0, v2}, LL0/g;-><init>(Ljava/lang/Object;I)V

    .line 216
    .line 217
    .line 218
    iput-object p0, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1;->L$0:Ljava/lang/Object;

    .line 219
    .line 220
    iput-object v8, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1;->L$1:Ljava/lang/Object;

    .line 221
    .line 222
    iput-object p2, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1;->L$2:Ljava/lang/Object;

    .line 223
    .line 224
    iput-wide v4, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1;->J$0:J

    .line 225
    .line 226
    iput v3, v0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItemsInLibrary$1;->label:I

    .line 227
    .line 228
    invoke-static {v6, p1, v0}, Lz9/j;->c(Lzh/m;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    if-ne p1, v1, :cond_4

    .line 233
    .line 234
    return-object v1

    .line 235
    :cond_4
    move-object v0, p1

    .line 236
    move-object p1, v8

    .line 237
    :goto_2
    check-cast v0, Lcom/apple/android/medialibrary/results/n;

    .line 238
    .line 239
    if-nez v0, :cond_5

    .line 240
    .line 241
    const-string p1, " Library Search failed, Query Results Error "

    .line 242
    .line 243
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->reportError(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 247
    .line 248
    return-object p0

    .line 249
    :cond_5
    iget-object v1, v0, Lcom/apple/android/medialibrary/results/n;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;

    .line 250
    .line 251
    if-eqz v1, :cond_6

    .line 252
    .line 253
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;->size()J

    .line 254
    .line 255
    .line 256
    :cond_6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 257
    .line 258
    .line 259
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->TAG:Ljava/lang/String;

    .line 260
    .line 261
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->lastSearchedTerm:Ljava/lang/String;

    .line 262
    .line 263
    iget-object v2, v0, Lcom/apple/android/medialibrary/results/n;->a:Ljava/lang/String;

    .line 264
    .line 265
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v1

    .line 269
    if-eqz v1, :cond_7

    .line 270
    .line 271
    invoke-direct {p0, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->transformPlaylistItemsInLibrarySearchResultsToMediaApi(Lcom/apple/android/medialibrary/results/n;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    invoke-virtual {p2, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->setSearchTerm(Ljava/lang/String;)V

    .line 276
    .line 277
    .line 278
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->LIBRARY:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 279
    .line 280
    invoke-virtual {p2, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->setSearchSessionType(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {p2, v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;->setResults(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;)V

    .line 284
    .line 285
    .line 286
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 287
    .line 288
    .line 289
    invoke-direct {p0, p2}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->sendResults(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V

    .line 290
    .line 291
    .line 292
    goto :goto_3

    .line 293
    :cond_7
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->TAG:Ljava/lang/String;

    .line 294
    .line 295
    new-instance p1, Ljava/lang/StringBuilder;

    .line 296
    .line 297
    const-string p2, "Not processing old search results "

    .line 298
    .line 299
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object p1

    .line 309
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 310
    .line 311
    .line 312
    move-result p0

    .line 313
    invoke-static {p0}, LNj/K;->c(I)V

    .line 314
    .line 315
    .line 316
    goto :goto_3

    .line 317
    :cond_8
    const-string p1, " Library Search failed, ML is not ready "

    .line 318
    .line 319
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->reportError(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;Ljava/lang/String;)V

    .line 320
    .line 321
    .line 322
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 323
    .line 324
    return-object p0
.end method

.method private static final searchPlaylistItemsInLibrary$lambda$2(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Ljava/lang/Throwable;)Lcom/apple/android/medialibrary/results/n;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method private final sendResults(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->searchPlaylistItemsJob:LNj/r0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->searchPlaylistItemsJob:LNj/r0;

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    :goto_0
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->searchResultsResponseLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 34
    .line 35
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method private final transformPlaylistItemsInLibrarySearchResultsToMediaApi(Lcom/apple/android/medialibrary/results/n;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;
    .locals 24

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 4
    .line 5
    invoke-direct {v1}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v2, v0, Lcom/apple/android/medialibrary/results/n;->b:Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/svqueryresults/SVQueryResultsNativeVector;->size()J

    .line 14
    .line 15
    .line 16
    move-result-wide v4

    .line 17
    long-to-int v2, v4

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v2, v3

    .line 20
    :goto_0
    move v4, v3

    .line 21
    :goto_1
    if-ge v4, v2, :cond_b

    .line 22
    .line 23
    invoke-virtual {v0, v4}, Lcom/apple/android/medialibrary/results/n;->a(I)Lcom/apple/android/medialibrary/results/l;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    if-eqz v5, :cond_a

    .line 28
    .line 29
    const/4 v6, 0x0

    .line 30
    const/4 v7, 0x6

    .line 31
    invoke-static {v5, v3, v6, v7}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 32
    .line 33
    .line 34
    move-result-object v7

    .line 35
    new-instance v8, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 36
    .line 37
    const/4 v13, 0x0

    .line 38
    const/4 v14, 0x0

    .line 39
    const/4 v9, 0x0

    .line 40
    const/4 v10, 0x0

    .line 41
    const/4 v11, 0x0

    .line 42
    const/4 v12, 0x0

    .line 43
    const/16 v15, 0x3f

    .line 44
    .line 45
    const/16 v16, 0x0

    .line 46
    .line 47
    invoke-direct/range {v8 .. v16}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;ILkotlin/jvm/internal/g;)V

    .line 48
    .line 49
    .line 50
    if-eqz v7, :cond_1

    .line 51
    .line 52
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 53
    .line 54
    .line 55
    move-result-object v9

    .line 56
    if-eqz v9, :cond_1

    .line 57
    .line 58
    invoke-static {v9}, Lla/f0;->d([Ljava/lang/Object;)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v9

    .line 62
    goto :goto_2

    .line 63
    :cond_1
    move-object v9, v6

    .line 64
    :goto_2
    invoke-virtual {v8, v9}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->setData(Ljava/util/List;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 68
    .line 69
    .line 70
    if-eqz v7, :cond_2

    .line 71
    .line 72
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    :cond_2
    iget-object v8, v5, Lcom/apple/android/medialibrary/results/l;->a:Lcom/apple/android/medialibrary/results/l$a;

    .line 77
    .line 78
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    if-nez v8, :cond_3

    .line 85
    .line 86
    const/4 v9, -0x1

    .line 87
    goto :goto_3

    .line 88
    :cond_3
    sget-object v9, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$WhenMappings;->$EnumSwitchMapping$0:[I

    .line 89
    .line 90
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 91
    .line 92
    .line 93
    move-result v10

    .line 94
    aget v9, v9, v10

    .line 95
    .line 96
    :goto_3
    const/4 v10, 0x1

    .line 97
    if-ne v9, v10, :cond_8

    .line 98
    .line 99
    if-eqz v7, :cond_7

    .line 100
    .line 101
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 102
    .line 103
    .line 104
    move-result-object v7

    .line 105
    if-eqz v7, :cond_7

    .line 106
    .line 107
    array-length v8, v7

    .line 108
    move v11, v3

    .line 109
    move-object v9, v6

    .line 110
    :goto_4
    if-ge v11, v8, :cond_7

    .line 111
    .line 112
    aget-object v12, v7, v11

    .line 113
    .line 114
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 115
    .line 116
    .line 117
    move-result v13

    .line 118
    if-eq v13, v10, :cond_4

    .line 119
    .line 120
    const/4 v14, 0x2

    .line 121
    if-eq v13, v14, :cond_4

    .line 122
    .line 123
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 124
    .line 125
    .line 126
    goto :goto_5

    .line 127
    :cond_4
    if-nez v6, :cond_5

    .line 128
    .line 129
    new-instance v15, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 130
    .line 131
    const/16 v20, 0x0

    .line 132
    .line 133
    const/16 v21, 0x0

    .line 134
    .line 135
    const/16 v16, 0x0

    .line 136
    .line 137
    const/16 v17, 0x0

    .line 138
    .line 139
    const/16 v18, 0x0

    .line 140
    .line 141
    const/16 v19, 0x0

    .line 142
    .line 143
    const/16 v22, 0x3f

    .line 144
    .line 145
    const/16 v23, 0x0

    .line 146
    .line 147
    invoke-direct/range {v15 .. v23}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;ILkotlin/jvm/internal/g;)V

    .line 148
    .line 149
    .line 150
    move-object v6, v15

    .line 151
    :cond_5
    if-nez v9, :cond_6

    .line 152
    .line 153
    new-instance v9, Ljava/util/ArrayList;

    .line 154
    .line 155
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 156
    .line 157
    .line 158
    :cond_6
    invoke-virtual {v6, v9}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->setData(Ljava/util/List;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    :goto_5
    add-int/lit8 v11, v11, 0x1

    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_7
    if-eqz v6, :cond_9

    .line 168
    .line 169
    invoke-virtual {v6}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 170
    .line 171
    .line 172
    move-result-object v7

    .line 173
    if-eqz v7, :cond_9

    .line 174
    .line 175
    check-cast v7, Ljava/util/Collection;

    .line 176
    .line 177
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    .line 178
    .line 179
    .line 180
    move-result v7

    .line 181
    xor-int/2addr v7, v10

    .line 182
    if-ne v7, v10, :cond_9

    .line 183
    .line 184
    invoke-virtual {v1, v6}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->setSong(Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;)V

    .line 185
    .line 186
    .line 187
    goto :goto_6

    .line 188
    :cond_8
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    :cond_9
    :goto_6
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 192
    .line 193
    .line 194
    :cond_a
    add-int/lit8 v4, v4, 0x1

    .line 195
    .line 196
    goto/16 :goto_1

    .line 197
    .line 198
    :cond_b
    return-object v1
.end method


# virtual methods
.method public cancel()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->loadAllPaginationJob:LNj/r0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->searchPlaylistItemsJob:LNj/r0;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->loadAllPaginationJob:LNj/r0;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    const-string v1, "Cancelling pagination "

    .line 20
    .line 21
    invoke-static {v0, v1}, LNj/u0;->f(LNj/r0;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->searchPlaylistItemsJob:LNj/r0;

    .line 25
    .line 26
    if-eqz v0, :cond_3

    .line 27
    .line 28
    const-string v1, "Cancelling Search"

    .line 29
    .line 30
    invoke-static {v0, v1}, LNj/u0;->f(LNj/r0;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->mediaApiResponseCallbacksFlowJob:LNj/r0;

    .line 34
    .line 35
    if-eqz p0, :cond_4

    .line 36
    .line 37
    const-string v0, "Cancelling MAR callbacks"

    .line 38
    .line 39
    invoke-static {p0, v0}, LNj/u0;->f(LNj/r0;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :cond_4
    return-void
.end method

.method public final getMediaApiResponse()Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->mediaApiResponse:Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getScope()LNj/G;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->scope:LNj/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public searchPlaylistItems(Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "searchTerm"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->searchPlaylistItemsJob:LNj/r0;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->lastSearchedTerm:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->scope:LNj/G;

    .line 17
    .line 18
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 19
    .line 20
    sget-object v2, LXj/b;->b:LXj/b;

    .line 21
    .line 22
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItems$1;

    .line 23
    .line 24
    invoke-direct {v3, p0, p1, v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl$searchPlaylistItems$1;-><init>(Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    const/4 p1, 0x2

    .line 28
    invoke-static {v0, v2, v1, v3, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->searchPlaylistItemsJob:LNj/r0;

    .line 33
    .line 34
    return-void
.end method

.method public final searchPlaylistItemsCatalogueBruteForce(Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "searchTerm"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_6

    .line 7
    .line 8
    new-instance p0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    array-length v0, p2

    .line 14
    const/4 v1, 0x0

    .line 15
    move v2, v1

    .line 16
    :goto_0
    if-ge v2, v0, :cond_5

    .line 17
    .line 18
    aget-object v3, p2, v2

    .line 19
    .line 20
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    const/4 v5, 0x1

    .line 25
    if-eqz v4, :cond_0

    .line 26
    .line 27
    invoke-static {v4, p1, v5}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    move v4, v1

    .line 33
    :goto_1
    if-nez v4, :cond_3

    .line 34
    .line 35
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    if-eqz v4, :cond_1

    .line 40
    .line 41
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getArtistName()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    if-eqz v4, :cond_1

    .line 46
    .line 47
    invoke-static {v4, p1, v5}, LGj/A;->F(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    goto :goto_2

    .line 52
    :cond_1
    move v4, v1

    .line 53
    :goto_2
    if-eqz v4, :cond_2

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_2
    move v5, v1

    .line 57
    :cond_3
    :goto_3
    if-eqz v5, :cond_4

    .line 58
    .line 59
    invoke-interface {p0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_5
    return-object p0

    .line 66
    :cond_6
    const/4 p0, 0x0

    .line 67
    return-object p0
.end method

.method public searchResultsResponseObservable()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/repository/MediaApiPlaylistSearchSessionImpl;->searchResultsResponseLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method
