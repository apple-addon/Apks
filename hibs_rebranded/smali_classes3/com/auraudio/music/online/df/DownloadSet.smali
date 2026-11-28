.class public Lcom/auraudio/music/online/df/DownloadSet;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private dbthirdpartyId:Ljava/lang/String;

.field private downloadTimes:I

.field private imgUrl:Ljava/lang/String;

.field private name:Ljava/lang/String;

.field private price:F

.field private productid:I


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
.method public getDbthirdpartyId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/df/DownloadSet;->dbthirdpartyId:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDownloadTimes()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/online/df/DownloadSet;->downloadTimes:I

    .line 2
    .line 3
    return v0
.end method

.method public getImgUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/df/DownloadSet;->imgUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/df/DownloadSet;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPrice()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/online/df/DownloadSet;->price:F

    .line 2
    .line 3
    return v0
.end method

.method public getProductid()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/online/df/DownloadSet;->productid:I

    .line 2
    .line 3
    return v0
.end method

.method public setDbthirdpartyId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/DownloadSet;->dbthirdpartyId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDownloadTimes(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/online/df/DownloadSet;->downloadTimes:I

    .line 2
    .line 3
    return-void
.end method

.method public setImgUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/DownloadSet;->imgUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/df/DownloadSet;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPrice(F)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/online/df/DownloadSet;->price:F

    .line 2
    .line 3
    return-void
.end method

.method public setProductid(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/online/df/DownloadSet;->productid:I

    .line 2
    .line 3
    return-void
.end method
