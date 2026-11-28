.class public Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteWhere;
.super Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public queryString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->mDeleteElement:Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    return-object v0

    .line 15
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;

    .line 31
    .line 32
    invoke-virtual {v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;->queryString(Ljava/lang/StringBuilder;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method
