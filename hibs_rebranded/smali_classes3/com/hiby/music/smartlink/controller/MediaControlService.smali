.class public Lcom/hiby/music/smartlink/controller/MediaControlService;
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

.method public static addToPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    const v0, 0xc503

    .line 6
    .line 7
    .line 8
    const/16 v1, 0x120b

    .line 9
    .line 10
    invoke-virtual {p2, v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const/4 v0, 0x0

    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    array-length v1, v1

    .line 28
    const/4 v2, 0x4

    .line 29
    if-lt v1, v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {p2}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    aget-object v2, v1, v0

    .line 36
    .line 37
    invoke-virtual {v2, p0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setString(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x1

    .line 41
    aget-object v2, v1, p0

    .line 42
    .line 43
    invoke-virtual {v2, p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setString(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    new-array v2, p1, [Ljava/lang/String;

    .line 51
    .line 52
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_0

    .line 61
    .line 62
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    check-cast v3, Ljava/lang/String;

    .line 67
    .line 68
    add-int/lit8 v4, v0, 0x1

    .line 69
    .line 70
    aput-object v3, v2, v0

    .line 71
    .line 72
    move v0, v4

    .line 73
    goto :goto_0

    .line 74
    :cond_0
    const/4 p3, 0x2

    .line 75
    aget-object p3, v1, p3

    .line 76
    .line 77
    invoke-virtual {p3, v2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setStringArray([Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    const/4 p3, 0x3

    .line 81
    aget-object p3, v1, p3

    .line 82
    .line 83
    invoke-virtual {p3, p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setInt(I)V

    .line 84
    .line 85
    .line 86
    invoke-static {p2}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 87
    .line 88
    .line 89
    return p0

    .line 90
    :cond_1
    return v0
.end method

.method public static createPlaylist(Ljava/lang/String;)Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0xc503

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x120e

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

.method public static deleteFromPlaylist(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0xc503

    .line 6
    .line 7
    .line 8
    const/16 v1, 0x120d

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
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_1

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
    const/4 v2, 0x3

    .line 29
    if-lt v1, v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    aget-object v2, v1, v0

    .line 36
    .line 37
    invoke-virtual {v2, p0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setString(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    new-array v2, p0, [Ljava/lang/String;

    .line 45
    .line 46
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_0

    .line 55
    .line 56
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    check-cast v3, Ljava/lang/String;

    .line 61
    .line 62
    add-int/lit8 v4, v0, 0x1

    .line 63
    .line 64
    aput-object v3, v2, v0

    .line 65
    .line 66
    move v0, v4

    .line 67
    goto :goto_0

    .line 68
    :cond_0
    const/4 p2, 0x1

    .line 69
    aget-object v0, v1, p2

    .line 70
    .line 71
    invoke-virtual {v0, v2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setStringArray([Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const/4 v0, 0x2

    .line 75
    aget-object v0, v1, v0

    .line 76
    .line 77
    invoke-virtual {v0, p0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setInt(I)V

    .line 78
    .line 79
    .line 80
    invoke-static {p1}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 81
    .line 82
    .line 83
    return p2

    .line 84
    :cond_1
    return v0
.end method

.method public static deletePlaylist(Ljava/util/List;)Z
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0xc503

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x120f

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
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    if-eqz v2, :cond_1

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
    const/4 v3, 0x2

    .line 29
    if-lt v2, v3, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    new-array v4, v3, [Ljava/lang/String;

    .line 40
    .line 41
    const/4 v5, 0x0

    .line 42
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    if-ge v5, v6, :cond_0

    .line 47
    .line 48
    invoke-interface {p0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    check-cast v6, Ljava/lang/String;

    .line 53
    .line 54
    aput-object v6, v4, v5

    .line 55
    .line 56
    add-int/lit8 v5, v5, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    aget-object p0, v2, v1

    .line 60
    .line 61
    invoke-virtual {p0, v4}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setStringArray([Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const/4 p0, 0x1

    .line 65
    aget-object v1, v2, p0

    .line 66
    .line 67
    invoke-virtual {v1, v3}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setInt(I)V

    .line 68
    .line 69
    .line 70
    invoke-static {v0}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 71
    .line 72
    .line 73
    return p0

    .line 74
    :cond_1
    return v1
.end method

.method public static getCurMetaInfo()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0xc502

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x1108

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
    const/4 v2, 0x0

    .line 38
    invoke-virtual {v1, v2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setMetaInfo([Lcom/hiby/music/smartlink/source/BriefMetaInfo;)V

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

.method public static removeFromPlaylist(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0xc503

    .line 6
    .line 7
    .line 8
    const/16 v1, 0x120c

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
    if-eqz p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_1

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
    const/4 v2, 0x3

    .line 29
    if-lt v1, v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    aget-object v2, v1, v0

    .line 36
    .line 37
    invoke-virtual {v2, p0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setString(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    new-array v2, p0, [Ljava/lang/String;

    .line 45
    .line 46
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_0

    .line 55
    .line 56
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    check-cast v3, Ljava/lang/String;

    .line 61
    .line 62
    add-int/lit8 v4, v0, 0x1

    .line 63
    .line 64
    aput-object v3, v2, v0

    .line 65
    .line 66
    move v0, v4

    .line 67
    goto :goto_0

    .line 68
    :cond_0
    const/4 p2, 0x1

    .line 69
    aget-object v0, v1, p2

    .line 70
    .line 71
    invoke-virtual {v0, v2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setStringArray([Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const/4 v0, 0x2

    .line 75
    aget-object v0, v1, v0

    .line 76
    .line 77
    invoke-virtual {v0, p0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setInt(I)V

    .line 78
    .line 79
    .line 80
    invoke-static {p1}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 81
    .line 82
    .line 83
    return p2

    .line 84
    :cond_1
    return v0
.end method

.method public static renamePlaylist(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0xc503

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x1210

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
    const/4 v3, 0x2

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
    invoke-virtual {v1, p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setString(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-static {v0}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 47
    .line 48
    .line 49
    return p0

    .line 50
    :cond_0
    return v1
.end method

.method public static sendFileDatas([BI)Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0xc503

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x1209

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
    invoke-virtual {v1, p0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setByteArray([B)V

    .line 38
    .line 39
    .line 40
    aget-object p0, v2, v3

    .line 41
    .line 42
    int-to-long v1, p1

    .line 43
    invoke-virtual {p0, v1, v2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setLong(J)V

    .line 44
    .line 45
    .line 46
    invoke-static {v0}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 47
    .line 48
    .line 49
    return v3

    .line 50
    :cond_0
    return v1
.end method

.method public static sendFileInit(Ljava/lang/String;I)Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0xc503

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x1208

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
    aget-object p0, v2, v3

    .line 41
    .line 42
    int-to-long v1, p1

    .line 43
    invoke-virtual {p0, v1, v2}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setLong(J)V

    .line 44
    .line 45
    .line 46
    invoke-static {v0}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 47
    .line 48
    .line 49
    return v3

    .line 50
    :cond_0
    return v1
.end method

.method public static setCoverSize(II)Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0xc503

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x1211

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
    const/4 v3, 0x2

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
    invoke-virtual {v1, p0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setInt(I)V

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x1

    .line 41
    aget-object v1, v2, p0

    .line 42
    .line 43
    invoke-virtual {v1, p1}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setInt(I)V

    .line 44
    .line 45
    .line 46
    invoke-static {v0}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 47
    .line 48
    .line 49
    return p0

    .line 50
    :cond_0
    return v1
.end method

.method public static setPlayIndexFromRemote(Ljava/lang/String;ILjava/lang/String;)Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0xc503

    .line 6
    .line 7
    .line 8
    const/16 v1, 0x1204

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

.method public static setPlayModeFromRemote(I)Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0xc503

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x1202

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
    invoke-virtual {v1, p0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setInt(I)V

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

.method public static setPlayNext()Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0xc503

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x1206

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

.method public static setPlayPrevious()Z
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0xc503

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x1205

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
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 31
    .line 32
    .line 33
    invoke-static {v0}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 34
    .line 35
    .line 36
    return v2

    .line 37
    :cond_0
    const/4 v0, 0x0

    .line 38
    return v0
.end method

.method public static setPlayStateFromRemote(I)Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0xc503

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x1201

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
    invoke-virtual {v1, p0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setInt(I)V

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

.method public static setPlayTrackIndex(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)Z
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const p2, 0xc503

    .line 6
    .line 7
    .line 8
    const/16 v0, 0x120a

    .line 9
    .line 10
    invoke-virtual {p1, p2, v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 p2, 0x0

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    array-length v0, v0

    .line 28
    const/4 v1, 0x3

    .line 29
    if-lt v0, v1, :cond_0

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    aget-object p2, v0, p2

    .line 36
    .line 37
    invoke-virtual {p2, p0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setString(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x1

    .line 41
    aget-object p2, v0, p0

    .line 42
    .line 43
    invoke-virtual {p2, p3}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setString(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    const/4 p2, 0x2

    .line 47
    aget-object p2, v0, p2

    .line 48
    .line 49
    invoke-virtual {p2, p4}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setString(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-static {p1}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 53
    .line 54
    .line 55
    return p0

    .line 56
    :cond_0
    return p2
.end method

.method public static setProgressFromRemote(Ljava/lang/String;I)Z
    .locals 5

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const v0, 0xc503

    .line 6
    .line 7
    .line 8
    const/16 v1, 0x1207

    .line 9
    .line 10
    invoke-virtual {p0, v0, v1}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getAction(II)Lcom/hiby/music/smartlink/hl/HlAction;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const/4 v0, 0x0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    array-length v1, v1

    .line 28
    const/4 v2, 0x1

    .line 29
    if-lt v1, v2, :cond_0

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/hiby/music/smartlink/hl/HlAction;->getInValues()[Lcom/hiby/music/smartlink/hl/HLBasicValue;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    aget-object v0, v1, v0

    .line 36
    .line 37
    int-to-long v3, p1

    .line 38
    invoke-virtual {v0, v3, v4}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setLong(J)V

    .line 39
    .line 40
    .line 41
    invoke-static {p0}, Lcom/hiby/music/smartlink/controller/BaseService;->write(Lcom/hiby/music/smartlink/hl/HlAction;)V

    .line 42
    .line 43
    .line 44
    return v2

    .line 45
    :cond_0
    return v0
.end method

.method public static setVolumeFromRemote(I)Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0xc503

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x1203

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
    invoke-virtual {v1, p0}, Lcom/hiby/music/smartlink/hl/HLBasicValue;->setInt(I)V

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
