.class public Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "Playlist"
.end annotation


# instance fields
.field public bigimg:Ljava/lang/String;

.field public id:J

.field public name:Ljava/lang/String;

.field public smallimg:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo;

.field public trackstotal:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;->this$0:Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getBigimg()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;->bigimg:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;->id:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSmallimg()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;->smallimg:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTrackstotal()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;->trackstotal:I

    .line 2
    .line 3
    return v0
.end method

.method public setBigimg(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;->bigimg:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;->id:J

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSmallimg(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;->smallimg:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTrackstotal(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/ClassifyPlaylistInfo$Playlist;->trackstotal:I

    .line 2
    .line 3
    return-void
.end method
