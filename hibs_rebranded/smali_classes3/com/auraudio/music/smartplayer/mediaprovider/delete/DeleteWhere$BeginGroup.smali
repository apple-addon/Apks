.class public Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$BeginGroup;
.super Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$NoValueSqlStatement;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "BeginGroup"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$BeginGroup;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$NoValueSqlStatement;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;)V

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
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$DeleteElement;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic key()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere$NoValueSqlStatement;->key()Ljava/lang/String;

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
    const-string v0, "( "

    return-object v0
.end method

.method public queryString(Ljava/lang/StringBuilder;)V
    .locals 1

    .line 2
    const-string v0, "( "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    return-void
.end method
