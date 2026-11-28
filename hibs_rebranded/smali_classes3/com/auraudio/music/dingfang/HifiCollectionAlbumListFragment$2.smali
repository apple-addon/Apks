.class Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestJSONArrayDataListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->updateData(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$2;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "onFail: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-string v0, "updateData"

    .line 23
    .line 24
    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$2;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$900(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public onSuccess(Lorg/json/JSONArray;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$2;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 2
    .line 3
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-static {v0, v1}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$102(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;I)I

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$2;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$600(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Ljava/util/Map;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$2;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 17
    .line 18
    invoke-static {v1}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$500(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$2;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$700(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$2;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 39
    .line 40
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$600(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Ljava/util/Map;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_1

    .line 57
    .line 58
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Lorg/json/JSONArray;

    .line 63
    .line 64
    const/4 v1, 0x0

    .line 65
    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-ge v1, v2, :cond_0

    .line 70
    .line 71
    :try_start_0
    iget-object v2, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$2;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 72
    .line 73
    invoke-static {v2}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$700(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v0, v1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 82
    .line 83
    .line 84
    goto :goto_1

    .line 85
    :catch_0
    move-exception v2

    .line 86
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment$2;->this$0:Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;

    .line 93
    .line 94
    invoke-static {p1}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$700(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;)Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;->access$800(Lcom/auraudio/music/dingfang/HifiCollectionAlbumListFragment;Ljava/util/List;)V

    .line 99
    .line 100
    .line 101
    return-void
.end method
