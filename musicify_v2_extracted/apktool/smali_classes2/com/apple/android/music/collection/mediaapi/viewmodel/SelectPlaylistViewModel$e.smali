.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getRecentAndUserPlaylistFromLibrary(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/g;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

.field public final synthetic b:Lcom/apple/android/music/library/model/LibraryQueryHelper;

.field public final synthetic c:J

.field public final synthetic d:Lcom/apple/android/medialibrary/library/MediaLibrary;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lcom/apple/android/music/library/model/LibraryQueryHelper;JLcom/apple/android/medialibrary/library/MediaLibrary;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$e;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$e;->b:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$e;->c:J

    .line 9
    .line 10
    iput-object p5, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$e;->d:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 2
    .line 3
    const-string v0, "recentQueryResults"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 12
    .line 13
    .line 14
    new-instance v0, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v2, 0x0

    .line 24
    :goto_0
    const/4 v3, 0x3

    .line 25
    if-ge v2, v1, :cond_2

    .line 26
    .line 27
    invoke-virtual {p1, v2}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    instance-of v5, v4, Lcom/apple/android/music/model/Playlist;

    .line 32
    .line 33
    if-eqz v5, :cond_0

    .line 34
    .line 35
    check-cast v4, Lcom/apple/android/music/model/Playlist;

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_0
    const/4 v4, 0x0

    .line 39
    :goto_1
    if-eqz v4, :cond_1

    .line 40
    .line 41
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->isEditable()Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    const/4 v6, 0x1

    .line 46
    if-ne v5, v6, :cond_1

    .line 47
    .line 48
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-ne v4, v3, :cond_1

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    :goto_2
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$e;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 62
    .line 63
    invoke-static {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->access$isFolderPlaylist$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-nez v1, :cond_4

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-ge v1, v3, :cond_3

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :cond_3
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getSuggestedPlaylistResultLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_4
    :goto_3
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getSuggestedPlaylistResultLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    new-instance v0, Ljava/util/ArrayList;

    .line 89
    .line 90
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    :goto_4
    sget-object p1, LN6/i$b;->USER_CREATED_PLAYLISTS:LN6/i$b;

    .line 97
    .line 98
    sget-object v0, LN6/i$b;->COLLABORATIVE_PLAYLISTS:LN6/i$b;

    .line 99
    .line 100
    filled-new-array {p1, v0}, [LN6/i$b;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$e;->b:Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 109
    .line 110
    iget-wide v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$e;->c:J

    .line 111
    .line 112
    invoke-virtual {v0, v1, v2, p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryPlaylistsParams(JLjava/util/List;)LN6/g;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    sget-object v0, LN6/l$a;->BY_FOLDERS_FIRST:LN6/l$a;

    .line 117
    .line 118
    invoke-static {v0}, LN6/l;->a(LN6/l$a;)LN6/l;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-interface {p1, v0}, LN6/g;->d(LN6/l;)V

    .line 123
    .line 124
    .line 125
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$e;->d:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 126
    .line 127
    invoke-interface {p0, p1}, Lcom/apple/android/medialibrary/library/MediaLibrary;->R(LN6/g;)Lzh/m;

    .line 128
    .line 129
    .line 130
    move-result-object p0

    .line 131
    return-object p0
.end method
