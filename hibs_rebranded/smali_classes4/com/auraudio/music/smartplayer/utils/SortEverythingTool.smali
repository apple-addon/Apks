.class public Lcom/auraudio/music/smartplayer/utils/SortEverythingTool;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModel;,
        Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModelPinyinComparator;
    }
.end annotation


# static fields
.field static mInstance:Lcom/auraudio/music/smartplayer/utils/SortEverythingTool;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/utils/SortEverythingTool;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool;->mInstance:Lcom/auraudio/music/smartplayer/utils/SortEverythingTool;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool;->mInstance:Lcom/auraudio/music/smartplayer/utils/SortEverythingTool;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool;->mInstance:Lcom/auraudio/music/smartplayer/utils/SortEverythingTool;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public sortList(Ljava/util/List;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 6
    .line 7
    .line 8
    move-result-wide v1

    .line 9
    new-instance v3, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-eqz v4, :cond_0

    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 29
    .line 30
    new-instance v5, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModel;

    .line 31
    .line 32
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    invoke-interface {v0, v6}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getPlaylistDisplayName(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    invoke-direct {v5, p0, v6, v4}, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModel;-><init>(Lcom/auraudio/music/smartplayer/utils/SortEverythingTool;Ljava/lang/String;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    new-instance p1, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModelPinyinComparator;

    .line 48
    .line 49
    invoke-direct {p1, p0}, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModelPinyinComparator;-><init>(Lcom/auraudio/music/smartplayer/utils/SortEverythingTool;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v3, p1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 53
    .line 54
    .line 55
    new-instance p1, Ljava/util/ArrayList;

    .line 56
    .line 57
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_1

    .line 69
    .line 70
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    check-cast v3, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModel;

    .line 75
    .line 76
    iget-object v3, v3, Lcom/auraudio/music/smartplayer/utils/SortEverythingTool$SortObjectModel;->object:Ljava/lang/Object;

    .line 77
    .line 78
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 79
    .line 80
    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 85
    .line 86
    new-instance v3, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    const-string v4, "Tag-N sortList time: "

    .line 92
    .line 93
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 97
    .line 98
    .line 99
    move-result-wide v4

    .line 100
    sub-long/2addr v4, v1

    .line 101
    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    return-object p1
.end method
