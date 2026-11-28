.class public Lcom/hiby/music/smartlink/source/BriefListInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private data:J

.field private index:I

.field private name:Ljava/lang/String;

.field private uuid:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/hiby/music/smartlink/source/BriefListInfo;->index:I

    const-wide/16 v0, 0x0

    .line 3
    iput-wide v0, p0, Lcom/hiby/music/smartlink/source/BriefListInfo;->data:J

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;I)V
    .locals 0

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/BriefListInfo;->uuid:Ljava/lang/String;

    .line 11
    iput p2, p0, Lcom/hiby/music/smartlink/source/BriefListInfo;->index:I

    .line 12
    iput-object p3, p0, Lcom/hiby/music/smartlink/source/BriefListInfo;->name:Ljava/lang/String;

    int-to-long p1, p4

    .line 13
    iput-wide p1, p0, Lcom/hiby/music/smartlink/source/BriefListInfo;->data:J

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/hiby/music/smartlink/source/BriefListInfo;->index:I

    const-wide/16 v0, 0x0

    .line 6
    iput-wide v0, p0, Lcom/hiby/music/smartlink/source/BriefListInfo;->data:J

    .line 7
    iput-object p2, p0, Lcom/hiby/music/smartlink/source/BriefListInfo;->uuid:Ljava/lang/String;

    .line 8
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/BriefListInfo;->name:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getData()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/hiby/music/smartlink/source/BriefListInfo;->data:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/source/BriefListInfo;->index:I

    .line 2
    .line 3
    return v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/BriefListInfo;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getUuid()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/source/BriefListInfo;->uuid:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setData(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/hiby/music/smartlink/source/BriefListInfo;->data:J

    .line 2
    .line 3
    return-void
.end method

.method public setIndex(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/source/BriefListInfo;->index:I

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/BriefListInfo;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setUuid(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/source/BriefListInfo;->uuid:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
