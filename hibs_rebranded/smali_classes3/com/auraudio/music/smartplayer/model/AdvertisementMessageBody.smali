.class public Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private carouselType:Ljava/lang/String;

.field private endTime:Ljava/lang/String;

.field private id:Ljava/lang/String;

.field private imageList:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/auraudio/music/smartplayer/model/AdvertisementImageListBody;",
            ">;"
        }
    .end annotation
.end field

.field private startTime:Ljava/lang/String;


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
.method public getCarouselType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->carouselType:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getEndTime()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->endTime:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getImageList()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/auraudio/music/smartplayer/model/AdvertisementImageListBody;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->imageList:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStartTime()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->startTime:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setCarouselType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->carouselType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setEndTime(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->endTime:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setImageList(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/auraudio/music/smartplayer/model/AdvertisementImageListBody;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->imageList:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method

.method public setStartTime(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/model/AdvertisementMessageBody;->startTime:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
