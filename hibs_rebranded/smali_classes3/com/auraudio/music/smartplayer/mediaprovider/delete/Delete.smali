.class public Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private mBelongto:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

.field protected mInfoClz:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;"
        }
    .end annotation
.end field

.field protected mWhere:Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;->mBelongto:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;->mInfoClz:Ljava/lang/Class;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public and()Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;->mWhere:Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->and()Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;->mBelongto:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 2
    .line 3
    return-object v0
.end method

.method public done()Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteResult;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getDataClass()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;->mInfoClz:Ljava/lang/Class;

    .line 2
    .line 3
    return-object v0
.end method

.method public or()Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;->mWhere:Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;->or()Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public where()Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/delete/Delete;->mWhere:Lcom/auraudio/music/smartplayer/mediaprovider/delete/DeleteWhere;

    .line 2
    .line 3
    return-object v0
.end method
