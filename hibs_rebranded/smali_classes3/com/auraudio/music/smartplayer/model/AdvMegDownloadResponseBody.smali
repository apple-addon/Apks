.class public Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private code:Ljava/lang/String;

.field private result:Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;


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


# virtual methods
.method public getCode()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;->code:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getResult()Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;->result:Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;

    .line 2
    .line 3
    return-object v0
.end method

.method public setCode(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;->code:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setResult(Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/AdvMegDownloadResponseBody;->result:Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;

    .line 2
    .line 3
    return-void
.end method
