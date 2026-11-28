.class public Lcom/hiby/music/smartlink/hl/HLBasicValue;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field type:I

.field value:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->type:I

    .line 4
    iput-object p2, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public getActionInfo()[Lcom/hiby/music/smartlink/hl/HlAction;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v1, v0, [Lcom/hiby/music/smartlink/hl/HlAction;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, [Lcom/hiby/music/smartlink/hl/HlAction;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public getByteArray()[B
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v1, v0, [B

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, [B

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public getInt()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v1, v0, Ljava/lang/Integer;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0

    .line 16
    :cond_0
    const/4 v0, -0x1

    .line 17
    return v0
.end method

.method public getListInfo()[Lcom/hiby/music/smartlink/source/BriefListInfo;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v1, v0, [Lcom/hiby/music/smartlink/source/BriefListInfo;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, [Lcom/hiby/music/smartlink/source/BriefListInfo;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public getLong()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v1, v0, Ljava/lang/Long;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Ljava/lang/Long;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0

    .line 16
    :cond_0
    const-wide/16 v0, -0x1

    .line 17
    .line 18
    return-wide v0
.end method

.method public getMetaInfo()[Lcom/hiby/music/smartlink/source/BriefMetaInfo;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v1, v0, [Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, [Lcom/hiby/music/smartlink/source/BriefMetaInfo;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public getServiceInfo()[Lcom/hiby/music/smartlink/hl/HlService;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v1, v0, [Lcom/hiby/music/smartlink/hl/HlService;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, [Lcom/hiby/music/smartlink/hl/HlService;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public getSongInfo()[Lcom/hiby/music/smartlink/source/BriefSongInfo;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v1, v0, [Lcom/hiby/music/smartlink/source/BriefSongInfo;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, [Lcom/hiby/music/smartlink/source/BriefSongInfo;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public getString()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v1, v0, Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Ljava/lang/String;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const-string v0, ""

    .line 13
    .line 14
    return-object v0
.end method

.method public getStringArray()[Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v1, v0, [Ljava/lang/String;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, [Ljava/lang/String;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public getTrackInfo()[Lcom/hiby/music/smartlink/source/BriefTrackInfo;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v1, v0, [Lcom/hiby/music/smartlink/source/BriefTrackInfo;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, [Lcom/hiby/music/smartlink/source/BriefTrackInfo;

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public getType()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->type:I

    .line 2
    .line 3
    return v0
.end method

.method public getValue()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public setActionInfo([Lcom/hiby/music/smartlink/hl/HlAction;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setByteArray([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setInt(I)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public setListInfo([Lcom/hiby/music/smartlink/source/BriefListInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setLong(J)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Long;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Ljava/lang/Long;-><init>(J)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public setMetaInfo([Lcom/hiby/music/smartlink/source/BriefMetaInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setServiceInfo([Lcom/hiby/music/smartlink/hl/HlService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setSongInfo([Lcom/hiby/music/smartlink/source/BriefSongInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setString(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setStringArray([Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setStringBytes([B)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/String;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/lang/String;-><init>([B)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public setTrackInfo([Lcom/hiby/music/smartlink/source/BriefTrackInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public setType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->type:I

    .line 2
    .line 3
    return-void
.end method

.method public setValue(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/smartlink/hl/HLBasicValue;->value:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method
