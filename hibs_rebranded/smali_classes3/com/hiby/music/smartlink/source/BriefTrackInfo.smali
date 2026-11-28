.class public Lcom/hiby/music/smartlink/source/BriefTrackInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private number:I

.field private trackName:Ljava/lang/String;

.field private uuid:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/hiby/music/smartlink/source/BriefTrackInfo;->number:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/BriefTrackInfo;->uuid:Ljava/lang/String;

    .line 5
    iput p2, p0, Lcom/hiby/music/smartlink/source/BriefTrackInfo;->number:I

    .line 6
    iput-object p3, p0, Lcom/hiby/music/smartlink/source/BriefTrackInfo;->trackName:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getNumber()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/BriefTrackInfo;->number:I

    .line 2
    .line 3
    return v0
.end method

.method public getTrackName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/BriefTrackInfo;->trackName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUuid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/BriefTrackInfo;->uuid:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setNumber(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/BriefTrackInfo;->number:I

    .line 2
    .line 3
    return-void
.end method

.method public setTrackName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/BriefTrackInfo;->trackName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUuid(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/BriefTrackInfo;->uuid:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
