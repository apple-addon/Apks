.class public LM6/Q1$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/Q1;->X1(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/Q1;


# direct methods
.method public constructor <init>(LM6/Q1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/Q1$d;->a:LM6/Q1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onSearchFailed(ILjava/lang/Object;I)V
    .locals 1

    .line 1
    iget-object p1, p0, LM6/Q1$d;->a:LM6/Q1;

    .line 2
    .line 3
    new-instance p2, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    new-instance p3, LM6/Q1$d$a;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-direct {p3, p0, v0}, LM6/Q1$d$a;-><init>(LM6/Q1$d;Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p2, p3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p1, LM6/Q1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 15
    .line 16
    iget-object p1, p0, LM6/Q1$d;->a:LM6/Q1;

    .line 17
    .line 18
    iget-object p2, p1, LM6/Q1;->c:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;

    .line 19
    .line 20
    iget-object p3, p1, LM6/Q1;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 21
    .line 22
    iget-object p1, p1, LM6/Q1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    invoke-virtual {p2, v0, p3, p1}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onSearchResult(ILjava/lang/Object;I)V
    .locals 1

    .line 1
    iget-object p1, p0, LM6/Q1$d;->a:LM6/Q1;

    .line 2
    .line 3
    move-object p3, p2

    .line 4
    check-cast p3, Lorg/json/JSONObject;

    .line 5
    .line 6
    invoke-static {p1, p3}, LM6/Q1;->F1(LM6/Q1;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 7
    .line 8
    .line 9
    :try_start_0
    iget-object p1, p0, LM6/Q1$d;->a:LM6/Q1;

    .line 10
    .line 11
    check-cast p2, Lorg/json/JSONObject;

    .line 12
    .line 13
    const-string v0, "total"

    .line 14
    .line 15
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    invoke-static {p1, p2}, LM6/Q1;->H1(LM6/Q1;I)I
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    :catch_0
    iget-object p1, p0, LM6/Q1$d;->a:LM6/Q1;

    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    iget-object v0, p0, LM6/Q1$d;->a:LM6/Q1;

    .line 29
    .line 30
    iget-object v0, v0, LM6/Q1;->d:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p2, v0, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getMediaListForSearchAudio(Ljava/lang/String;Lorg/json/JSONObject;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    iput-object p2, p1, LM6/Q1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 37
    .line 38
    iget-object p1, p0, LM6/Q1$d;->a:LM6/Q1;

    .line 39
    .line 40
    iget-object p2, p1, LM6/Q1;->c:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;

    .line 41
    .line 42
    invoke-static {p1}, LM6/Q1;->G1(LM6/Q1;)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->setOnlineResultTotalCount(I)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, LM6/Q1$d;->a:LM6/Q1;

    .line 50
    .line 51
    iget-object p2, p1, LM6/Q1;->c:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;

    .line 52
    .line 53
    iget-object p3, p1, LM6/Q1;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 54
    .line 55
    iget-object p1, p1, LM6/Q1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 56
    .line 57
    const/4 v0, 0x1

    .line 58
    invoke-virtual {p2, v0, p3, p1}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method
