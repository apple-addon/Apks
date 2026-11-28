.class public Lcom/auraudio/music/smartplayer/medialist/MediaListTool;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;,
        Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;
    }
.end annotation


# static fields
.field public static currentMedialistStyleName:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static checkValidMediaFileList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Z)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;Z)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Ljava/lang/Integer;

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 31
    .line 32
    if-nez p2, :cond_0

    .line 33
    .line 34
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    return-object v0
.end method

.method private static getAudioListFromSlidingWindow(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$3;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$3;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p0, p1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0, p1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    new-instance p1, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$1;

    .line 31
    .line 32
    invoke-direct {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$1;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    .line 33
    .line 34
    .line 35
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$2;

    .line 36
    .line 37
    invoke-direct {v0, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$2;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p1, v0}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method private static getAudioListInAudioCollectionsAsyc(Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;",
            ">;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lja/l;->p3(Ljava/lang/Object;)Lja/l;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$14;

    .line 11
    .line 12
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$14;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v1}, Lja/l;->l2(Lra/o;)Lja/l;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$13;

    .line 20
    .line 21
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$13;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v1}, Lja/l;->E3(Lra/o;)Lja/l;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$12;

    .line 29
    .line 30
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$12;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v1}, Lja/l;->E3(Lra/o;)Lja/l;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {p0, v1}, Lja/l;->f6(Lja/J;)Lja/l;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {p0, v1}, Lja/l;->f4(Lja/J;)Lja/l;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$11;

    .line 54
    .line 55
    invoke-direct {v1, v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$11;-><init>(Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v1}, Lja/l;->subscribe(Lorg/reactivestreams/Subscriber;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method private static getAudioListInAudioCollectionsFakeAsyc(Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/event/ComeFrom;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;",
            ">;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object p2

    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$8;

    invoke-direct {v0, p1, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$8;-><init>(Lcom/auraudio/music/smartplayer/event/ComeFrom;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p2, v0}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object p0

    .line 3
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object p1

    invoke-virtual {p0, p1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p0

    .line 4
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object p1

    invoke-virtual {p0, p1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p0

    new-instance p1, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$7;

    invoke-direct {p1, p3}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$7;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    .line 5
    invoke-virtual {p0, p1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    return-void
.end method

.method private static getAudioListInAudioCollectionsFakeAsyc(Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;",
            ">;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;",
            ")V"
        }
    .end annotation

    .line 6
    invoke-static {p0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object p0

    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$10;

    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$10;-><init>()V

    .line 7
    invoke-virtual {p0, v0}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object p0

    .line 8
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p0, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p0

    .line 9
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p0, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p0

    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$9;

    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$9;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    .line 10
    invoke-virtual {p0, v0}, Lja/B;->subscribe(Lra/g;)Loa/c;

    return-void
.end method

.method private static getAudioListInAudioCollectionsSync(Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;",
            ">;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;

    .line 21
    .line 22
    invoke-interface {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    :try_start_0
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->waitForLoaded()V

    .line 27
    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    :goto_1
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-ge v2, v3, :cond_0

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 41
    .line 42
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    add-int/lit8 v2, v2, 0x1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :catch_0
    move-exception v1

    .line 49
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;->callback(Ljava/util/List;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public static getAudioListInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 3
    invoke-static {p0, v0, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    return-void
.end method

.method public static getAudioListInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;",
            ")V"
        }
    .end annotation

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    if-eqz p0, :cond_11

    if-eqz p1, :cond_11

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    move-result v1

    if-eqz v1, :cond_11

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_5

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object v1

    instance-of v1, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    if-eqz v1, :cond_1

    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    .line 8
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->isVirtual()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 9
    invoke-static {v1, p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListFromSlidingWindow(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    return-void

    :cond_1
    const/4 v1, 0x0

    .line 10
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    .line 11
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object v2

    if-nez v2, :cond_2

    .line 12
    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;->callback(Ljava/util/List;)V

    return-void

    .line 13
    :cond_2
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    if-eqz v3, :cond_3

    .line 14
    invoke-interface {v3}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v3

    sget-object v4, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    :cond_3
    const/4 v1, 0x1

    .line 15
    :cond_4
    instance-of v3, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    if-eqz v3, :cond_6

    .line 16
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    .line 17
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 18
    :cond_5
    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;->callback(Ljava/util/List;)V

    goto/16 :goto_4

    .line 19
    :cond_6
    instance-of v3, v2, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    if-eqz v3, :cond_9

    .line 20
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_7
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    .line 21
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    if-eqz v1, :cond_7

    .line 22
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 23
    :cond_8
    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;->callback(Ljava/util/List;)V

    goto :goto_4

    .line 24
    :cond_9
    instance-of v3, v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    if-eqz v3, :cond_d

    .line 25
    invoke-static {p0, p1, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->checkValidMediaFileList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Z)Ljava/util/List;

    move-result-object p0

    if-eqz p0, :cond_c

    .line 26
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p1

    if-nez p1, :cond_a

    goto :goto_2

    :cond_a
    if-eqz v1, :cond_b

    .line 27
    invoke-static {p0, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInAudioCollectionsFakeAsyc(Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    goto :goto_4

    .line 28
    :cond_b
    invoke-static {p0, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInAudioCollectionsAsyc(Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    goto :goto_4

    .line 29
    :cond_c
    :goto_2
    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;->callback(Ljava/util/List;)V

    goto :goto_4

    .line 30
    :cond_d
    instance-of v0, v2, Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;

    if-eqz v0, :cond_10

    .line 31
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 32
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_e

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    .line 33
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;

    .line 34
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_e
    if-eqz v1, :cond_f

    .line 35
    invoke-static {v0, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInAudioCollectionsFakeAsyc(Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    goto :goto_4

    .line 36
    :cond_f
    invoke-static {v0, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInAudioCollectionsAsyc(Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    :cond_10
    :goto_4
    return-void

    .line 37
    :cond_11
    :goto_5
    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;->callback(Ljava/util/List;)V

    return-void
.end method

.method public static getAudioListInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/event/ComeFrom;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;",
            ")V"
        }
    .end annotation

    .line 38
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    if-eqz p0, :cond_11

    if-eqz p1, :cond_11

    .line 39
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    move-result v1

    if-eqz v1, :cond_11

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_5

    .line 40
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object v1

    instance-of v1, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    if-eqz v1, :cond_1

    .line 41
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    .line 42
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->isVirtual()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 43
    invoke-static {v1, p1, p4}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListFromSlidingWindow(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    return-void

    :cond_1
    const/4 v1, 0x0

    .line 44
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    .line 45
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object v2

    if-nez v2, :cond_2

    .line 46
    invoke-interface {p4, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;->callback(Ljava/util/List;)V

    return-void

    .line 47
    :cond_2
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    if-eqz v3, :cond_3

    .line 48
    invoke-interface {v3}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    move-result-object v3

    sget-object v4, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v3, v4}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    :cond_3
    const/4 v1, 0x1

    .line 49
    :cond_4
    instance-of v3, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    if-eqz v3, :cond_6

    .line 50
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    .line 51
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 52
    :cond_5
    invoke-interface {p4, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;->callback(Ljava/util/List;)V

    goto/16 :goto_4

    .line 53
    :cond_6
    instance-of v3, v2, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    if-eqz v3, :cond_9

    .line 54
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_7
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    .line 55
    invoke-virtual {p0, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p2

    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    if-eqz p2, :cond_7

    .line 56
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    move-result-object p2

    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 57
    :cond_8
    invoke-interface {p4, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;->callback(Ljava/util/List;)V

    goto :goto_4

    .line 58
    :cond_9
    instance-of v3, v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    if-eqz v3, :cond_d

    .line 59
    invoke-static {p0, p1, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->checkValidMediaFileList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Z)Ljava/util/List;

    move-result-object p0

    if-eqz p0, :cond_c

    .line 60
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p1

    if-nez p1, :cond_a

    goto :goto_2

    :cond_a
    if-eqz v1, :cond_b

    .line 61
    invoke-static {p0, p4}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInAudioCollectionsFakeAsyc(Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    goto :goto_4

    .line 62
    :cond_b
    invoke-static {p0, p4}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInAudioCollectionsAsyc(Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    goto :goto_4

    .line 63
    :cond_c
    :goto_2
    invoke-interface {p4, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;->callback(Ljava/util/List;)V

    goto :goto_4

    .line 64
    :cond_d
    instance-of v0, v2, Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;

    if-eqz v0, :cond_10

    .line 65
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 66
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 67
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_e

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    .line 68
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object v2

    .line 69
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/IAudioCollection;

    .line 70
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_e
    if-eqz v1, :cond_f

    .line 71
    invoke-static {p2, p3, v0, p4}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInAudioCollectionsFakeAsyc(Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    goto :goto_4

    .line 72
    :cond_f
    invoke-static {v0, p4}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInAudioCollectionsAsyc(Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    :cond_10
    :goto_4
    return-void

    .line 73
    :cond_11
    :goto_5
    invoke-interface {p4, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;->callback(Ljava/util/List;)V

    return-void
.end method

.method private static getAudioMapFromSlidingWindow(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->checkCacheForAudioItems(Ljava/util/List;Ljava/util/List;)Landroid/util/SparseArray;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;->callback(Landroid/util/SparseArray;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$6;

    .line 25
    .line 26
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$6;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p0, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$4;

    .line 50
    .line 51
    invoke-direct {v0, p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$4;-><init>(Landroid/util/SparseArray;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;)V

    .line 52
    .line 53
    .line 54
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$5;

    .line 55
    .line 56
    invoke-direct {v1, p2, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$5;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;Landroid/util/SparseArray;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public static getAudioMapInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p0, :cond_6

    .line 7
    .line 8
    if-eqz p1, :cond_6

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_6

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    goto :goto_2

    .line 23
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    instance-of v1, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->isVirtual()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    invoke-static {v1, p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioMapFromSlidingWindow(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    :cond_2
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_5

    .line 56
    .line 57
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Ljava/lang/Integer;

    .line 62
    .line 63
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    invoke-virtual {p0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    instance-of v3, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 72
    .line 73
    if-eqz v3, :cond_3

    .line 74
    .line 75
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    instance-of v3, v2, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 79
    .line 80
    if-eqz v3, :cond_4

    .line 81
    .line 82
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 83
    .line 84
    if-eqz v2, :cond_4

    .line 85
    .line 86
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 87
    .line 88
    .line 89
    move-result-object v2

    .line 90
    goto :goto_1

    .line 91
    :cond_4
    const/4 v2, 0x0

    .line 92
    :goto_1
    if-eqz v2, :cond_2

    .line 93
    .line 94
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_5
    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;->callback(Landroid/util/SparseArray;)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_6
    :goto_2
    invoke-interface {p2, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioMapCallBack;->callback(Landroid/util/SparseArray;)V

    .line 103
    .line 104
    .line 105
    return-void
.end method
