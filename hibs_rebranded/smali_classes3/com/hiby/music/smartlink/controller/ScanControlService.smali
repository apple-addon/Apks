.class public Lcom/hiby/music/smartlink/controller/ScanControlService;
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

.method public static getScanStateFromRemote()Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0xc506

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x1504

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    array-length v1, v1

    .line 27
    const/4 v2, 0x1

    .line 28
    if-lt v1, v2, :cond_0

    .line 29
    .line 30
    invoke-static {v0}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 31
    .line 32
    .line 33
    return v2

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    return v0
.end method

.method public static setScanMusicFromRemote(Z)Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0xc506

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x1501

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
    xor-int/2addr p0, v3

    .line 38
    invoke-virtual {v1, p0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setInt(I)V

    .line 39
    .line 40
    .line 41
    invoke-static {v0}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 42
    .line 43
    .line 44
    return v3

    .line 45
    :cond_0
    return v1
.end method

.method public static startScanMusicFromRemote(Ljava/lang/String;)Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0xc506

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x1502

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

.method public static stopScanMusicFromRemote(Ljava/lang/String;)Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0xc506

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x1503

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
