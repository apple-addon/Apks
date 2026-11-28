.class public abstract Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OneValueSqlStatement;
.super Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "OneValueSqlStatement"
.end annotation


# instance fields
.field key:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;

.field value:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OneValueSqlStatement;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OneValueSqlStatement;->key:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OneValueSqlStatement;->value:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public clone()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OneValueSqlStatement;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OneValueSqlStatement;->key:Ljava/lang/String;

    .line 8
    .line 9
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OneValueSqlStatement;->key:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OneValueSqlStatement;->value:Ljava/lang/Object;

    .line 12
    .line 13
    iput-object v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OneValueSqlStatement;->value:Ljava/lang/Object;

    .line 14
    .line 15
    return-object v0
.end method

.method public key()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OneValueSqlStatement;->key:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public value()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$OneValueSqlStatement;->value:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method
