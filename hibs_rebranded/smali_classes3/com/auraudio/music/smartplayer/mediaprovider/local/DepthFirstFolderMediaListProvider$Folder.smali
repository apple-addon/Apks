.class Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Folder"
.end annotation


# instance fields
.field childs:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;",
            ">;"
        }
    .end annotation
.end field

.field inited:Z

.field myList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            ">;"
        }
    .end annotation
.end field

.field parent:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

.field position:I

.field selfPath:Ljava/lang/String;

.field selfPlayDone:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->childs:Ljava/util/List;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPath:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->parent:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 14
    .line 15
    return-void
.end method

.method private filter(Ljava/lang/String;)Z
    .locals 2

    .line 1
    const-string v0, "MicroMsg"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    const-string v0, "BaiduMap"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    return v1

    .line 20
    :cond_1
    const/4 p1, 0x0

    .line 21
    return p1
.end method

.method private initMedialist()V
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->access$200()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v2, "initMedialist for path : "

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPath:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->access$200()Lorg/apache/log4j/Logger;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    const-string v1, "wtf?! localprovider is null ????"

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    const-string v1, "media_explorer"

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->hasFeature(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-nez v3, :cond_1

    .line 56
    .line 57
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->access$200()Lorg/apache/log4j/Logger;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const-string v1, "wtf?! localprovider doesn\'t have Feature.MEDIA_EXPLORER ????"

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_1
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->feature(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/Feature;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/Feature;->func()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 76
    .line 77
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 78
    .line 79
    const/4 v3, 0x1

    .line 80
    const/4 v4, 0x0

    .line 81
    if-eqz v1, :cond_2

    .line 82
    .line 83
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 84
    .line 85
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPath:Ljava/lang/String;

    .line 86
    .line 87
    invoke-direct {v1, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->audioList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->myList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 95
    .line 96
    :try_start_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->waitForLoaded()V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->myList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 100
    .line 101
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-gtz v0, :cond_3

    .line 106
    .line 107
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->myList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 108
    .line 109
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->release()V

    .line 110
    .line 111
    .line 112
    iput-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->myList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 113
    .line 114
    iput-boolean v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPlayDone:Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :catch_0
    move-exception v0

    .line 118
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 119
    .line 120
    .line 121
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->myList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 122
    .line 123
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->release()V

    .line 124
    .line 125
    .line 126
    iput-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->myList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 127
    .line 128
    iput-boolean v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPlayDone:Z

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_2
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 132
    .line 133
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPath:Ljava/lang/String;

    .line 134
    .line 135
    invoke-direct {v1, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->audioList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->myList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 143
    .line 144
    :try_start_1
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->waitForLoaded()V

    .line 145
    .line 146
    .line 147
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->myList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 148
    .line 149
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 150
    .line 151
    .line 152
    move-result v0

    .line 153
    if-gtz v0, :cond_3

    .line 154
    .line 155
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->myList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 156
    .line 157
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->release()V

    .line 158
    .line 159
    .line 160
    iput-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->myList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 161
    .line 162
    iput-boolean v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPlayDone:Z
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1

    .line 163
    .line 164
    goto :goto_0

    .line 165
    :catch_1
    move-exception v0

    .line 166
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 167
    .line 168
    .line 169
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->myList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 170
    .line 171
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->release()V

    .line 172
    .line 173
    .line 174
    iput-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->myList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 175
    .line 176
    iput-boolean v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPlayDone:Z

    .line 177
    .line 178
    :cond_3
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->access$200()Lorg/apache/log4j/Logger;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    new-instance v1, Ljava/lang/StringBuilder;

    .line 183
    .line 184
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPath:Ljava/lang/String;

    .line 191
    .line 192
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    const-string v2, " done. size="

    .line 196
    .line 197
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->myList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 201
    .line 202
    if-nez v2, :cond_4

    .line 203
    .line 204
    const/4 v2, 0x0

    .line 205
    goto :goto_1

    .line 206
    :cond_4
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    :goto_1
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 218
    .line 219
    .line 220
    return-void
.end method

.method private resetMyList()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->myList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->release()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->myList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 10
    .line 11
    :cond_0
    return-void
.end method


# virtual methods
.method public audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            ">;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->inited:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->init()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->myList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->initMedialist()V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->myList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 16
    .line 17
    return-object v0
.end method

.method public findChildFolderBackward(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->childs:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-lez p1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->childs:Ljava/util/List;

    .line 10
    .line 11
    add-int/lit8 p1, p1, -0x1

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    return-object p1
.end method

.method public getNextChild()Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->position:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->childs:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-lt v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    return-object v0

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->childs:Ljava/util/List;

    .line 14
    .line 15
    iget v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->position:I

    .line 16
    .line 17
    add-int/lit8 v2, v1, 0x1

    .line 18
    .line 19
    iput v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->position:I

    .line 20
    .line 21
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 26
    .line 27
    return-object v0
.end method

.method public getParent()Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->parent:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 2
    .line 3
    return-object v0
.end method

.method public init()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->init(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;)V

    return-void
.end method

.method public init(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;)V
    .locals 5

    .line 2
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->inited:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->inited:Z

    .line 4
    new-instance v0, Ljava/io/File;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPath:Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->access$100()Ljava/io/FileFilter;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/File;->listFiles(Ljava/io/FileFilter;)[Ljava/io/File;

    move-result-object v0

    if-eqz v0, :cond_6

    .line 6
    array-length v1, v0

    if-lez v1, :cond_6

    .line 7
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v1

    const/4 v2, 0x2

    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getDeviceType(I)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    .line 9
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;->getInstance(Lcom/auraudio/music/smartplayer/meta/playlist/SortFile$FileSort;)Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;->getFileToSort(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    if-nez v1, :cond_2

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFilesort(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    goto :goto_0

    .line 11
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFilesort(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    .line 12
    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/io/File;

    .line 13
    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-direct {p0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->filter(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_3

    goto :goto_1

    :cond_3
    if-eqz p1, :cond_4

    .line 14
    new-instance v3, Ljava/io/File;

    iget-object v4, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPath:Ljava/lang/String;

    invoke-direct {v3, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/io/File;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    move-object v3, p1

    goto :goto_2

    :cond_4
    move-object v3, v2

    :goto_2
    if-nez v3, :cond_5

    .line 15
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v3, v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;)V

    .line 16
    :cond_5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->childs:Ljava/util/List;

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 17
    :cond_6
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->initMedialist()V

    return-void
.end method

.method public isDone()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPlayDone:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->childs:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v2, 0x1

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return v2

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->childs:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    sub-int/2addr v0, v2

    .line 23
    iget v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->position:I

    .line 24
    .line 25
    if-ne v0, v3, :cond_1

    .line 26
    .line 27
    return v2

    .line 28
    :cond_1
    return v1
.end method

.method public isInit()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->inited:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPlayedDone()Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPlayDone:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->position:I

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->childs:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x1

    .line 14
    sub-int/2addr v1, v2

    .line 15
    if-lt v0, v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v2, 0x0

    .line 19
    :goto_0
    return v2
.end method

.method public reset()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPlayDone:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->childs:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    iput-object v3, v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->parent:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->childs:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->resetMyList()V

    .line 32
    .line 33
    .line 34
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->inited:Z

    .line 35
    .line 36
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->position:I

    .line 37
    .line 38
    return-void
.end method

.method public resetAndInit()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->reset()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->init()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
