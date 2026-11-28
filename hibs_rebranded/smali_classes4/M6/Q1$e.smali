.class public LM6/Q1$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/SearchOnlineHelper$OnLoadMoreListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/Q1;->T1()V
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
    iput-object p1, p0, LM6/Q1$e;->a:LM6/Q1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onLoadMore(ILjava/lang/Object;I)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, LM6/Q1$e;->a:LM6/Q1;

    .line 4
    .line 5
    move-object p3, p2

    .line 6
    check-cast p3, Lorg/json/JSONObject;

    .line 7
    .line 8
    invoke-static {p1, p3}, LM6/Q1;->F1(LM6/Q1;Lorg/json/JSONObject;)Lorg/json/JSONObject;

    .line 9
    .line 10
    .line 11
    :try_start_0
    iget-object p1, p0, LM6/Q1$e;->a:LM6/Q1;

    .line 12
    .line 13
    check-cast p2, Lorg/json/JSONObject;

    .line 14
    .line 15
    const-string v0, "total"

    .line 16
    .line 17
    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    invoke-static {p1, p2}, LM6/Q1;->H1(LM6/Q1;I)I
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    .line 24
    :catch_0
    iget-object p1, p0, LM6/Q1$e;->a:LM6/Q1;

    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getInstance()Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    iget-object v0, p0, LM6/Q1$e;->a:LM6/Q1;

    .line 31
    .line 32
    iget-object v0, v0, LM6/Q1;->d:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {p2, v0, p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getMediaListForSearchAudio(Ljava/lang/String;Lorg/json/JSONObject;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    iput-object p2, p1, LM6/Q1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 39
    .line 40
    iget-object p1, p0, LM6/Q1$e;->a:LM6/Q1;

    .line 41
    .line 42
    iget-object p2, p1, LM6/Q1;->c:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;

    .line 43
    .line 44
    invoke-static {p1}, LM6/Q1;->G1(LM6/Q1;)I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->setOnlineResultTotalCount(I)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, LM6/Q1$e;->a:LM6/Q1;

    .line 52
    .line 53
    iget-object p2, p1, LM6/Q1;->c:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;

    .line 54
    .line 55
    iget-object p3, p1, LM6/Q1;->g:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 56
    .line 57
    iget-object p1, p1, LM6/Q1;->h:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 58
    .line 59
    const/4 v0, 0x1

    .line 60
    invoke-virtual {p2, v0, p3, p1}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->setDatas(ILcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 61
    .line 62
    .line 63
    :cond_0
    return-void
.end method
