.class public Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAlbumArtistDetailReq$ReqParams;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAlbumArtistDetailReq;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ReqParams"
.end annotation


# instance fields
.field private name:Ljava/lang/String;

.field private page:I

.field private pageSize:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAlbumArtistDetailReq$ReqParams;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAlbumArtistDetailReq$ReqParams;->page:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAlbumArtistDetailReq$ReqParams;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAlbumArtistDetailReq$ReqParams;->pageSize:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAlbumArtistDetailReq$ReqParams;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/media/api/protocol/core/command/recv/RecvAlbumArtistDetailReq$ReqParams;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
