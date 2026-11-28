.class public Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$Contains;
.super Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OneValueSqlStatement;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "Contains"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$Contains;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OneValueSqlStatement;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OneValueSqlStatement;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public queryString()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    return-object v0
.end method

.method public queryString(Ljava/lang/StringBuilder;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OneValueSqlStatement;->value:Ljava/lang/Object;

    instance-of v0, v0, Ljava/lang/String;

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OneValueSqlStatement;->key:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    const-string v0, " like \'%"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OneValueSqlStatement;->value:Ljava/lang/Object;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 6
    const-string v0, "%\' "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void
.end method
