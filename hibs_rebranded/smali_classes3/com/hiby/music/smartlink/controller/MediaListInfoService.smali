.class public Lcom/hiby/music/smartlink/controller/MediaListInfoService;
.super Ljava/lang/Object;
.source "SourceFile"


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

.method public static getMetaInfoFromRemote(Ljava/lang/String;ILjava/lang/String;)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0xc504

    .line 6
    .line 7
    .line 8
    const/16 v1, 0x1304

    .line 9
    .line 10
    invoke-virtual {p1, v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x0

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    array-length v1, v1

    .line 28
    const/4 v2, 0x2

    .line 29
    if-lt v1, v2, :cond_0

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    aget-object v0, v1, v0

    .line 36
    .line 37
    invoke-virtual {v0, p0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setString(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x1

    .line 41
    aget-object v0, v1, p0

    .line 42
    .line 43
    invoke-virtual {v0, p2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setString(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-static {p1}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 47
    .line 48
    .line 49
    return p0

    .line 50
    :cond_0
    return v0
.end method

.method public static getPlaylistItemsFromRemote(Ljava/lang/String;II)Z
    .locals 5

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0xc504

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x1302

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    array-length v2, v2

    .line 28
    const/4 v3, 0x3

    .line 29
    if-lt v2, v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    aget-object v1, v2, v1

    .line 36
    .line 37
    invoke-virtual {v1, p0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setString(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x1

    .line 41
    aget-object v1, v2, p0

    .line 42
    .line 43
    int-to-long v3, p1

    .line 44
    invoke-virtual {v1, v3, v4}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setLong(J)V

    .line 45
    .line 46
    .line 47
    const/4 p1, 0x2

    .line 48
    aget-object p1, v2, p1

    .line 49
    .line 50
    int-to-long v1, p2

    .line 51
    invoke-virtual {p1, v1, v2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setLong(J)V

    .line 52
    .line 53
    .line 54
    invoke-static {v0}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 55
    .line 56
    .line 57
    return p0

    .line 58
    :cond_0
    return v1
.end method

.method public static getPlaylistListsFromRemote(Ljava/lang/String;II)Z
    .locals 5

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0xc504

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x1303

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    array-length v2, v2

    .line 28
    const/4 v3, 0x3

    .line 29
    if-lt v2, v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    aget-object v1, v2, v1

    .line 36
    .line 37
    invoke-virtual {v1, p0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setString(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x1

    .line 41
    aget-object v1, v2, p0

    .line 42
    .line 43
    int-to-long v3, p1

    .line 44
    invoke-virtual {v1, v3, v4}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setLong(J)V

    .line 45
    .line 46
    .line 47
    const/4 p1, 0x2

    .line 48
    aget-object p1, v2, p1

    .line 49
    .line 50
    int-to-long v1, p2

    .line 51
    invoke-virtual {p1, v1, v2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setLong(J)V

    .line 52
    .line 53
    .line 54
    invoke-static {v0}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 55
    .line 56
    .line 57
    return p0

    .line 58
    :cond_0
    return v1
.end method

.method public static getPlaylistSizeFromRemote(Ljava/lang/String;)Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0xc504

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x1301

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    array-length v2, v2

    .line 28
    const/4 v3, 0x1

    .line 29
    if-lt v2, v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    aget-object v1, v2, v1

    .line 36
    .line 37
    invoke-virtual {v1, p0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setString(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v0}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 41
    .line 42
    .line 43
    return v3

    .line 44
    :cond_0
    return v1
.end method

.method public static getTrackInfoFromRemote(Ljava/lang/String;ILjava/lang/String;)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0xc504

    .line 6
    .line 7
    .line 8
    const/16 v1, 0x1305

    .line 9
    .line 10
    invoke-virtual {p1, v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x0

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    array-length v1, v1

    .line 28
    const/4 v2, 0x2

    .line 29
    if-lt v1, v2, :cond_0

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    aget-object v0, v1, v0

    .line 36
    .line 37
    invoke-virtual {v0, p0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setString(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x1

    .line 41
    aget-object v0, v1, p0

    .line 42
    .line 43
    invoke-virtual {v0, p2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setString(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-static {p1}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 47
    .line 48
    .line 49
    return p0

    .line 50
    :cond_0
    return v0
.end method
