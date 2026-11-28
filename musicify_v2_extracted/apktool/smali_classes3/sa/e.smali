.class public final Lsa/e;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "newBuilder(...)"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobufKt$Dsl;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "(System Media Application)"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobufKt$Dsl;->setBundleIdentifier(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method public static final b()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 6

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "newBuilder(...)"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;->MediaRemoteMessageType_ClientUpdatesConfiguration:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setType(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl$Companion;

    .line 22
    .line 23
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v3}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const/4 v3, 0x1

    .line 35
    invoke-virtual {v1, v3}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->setNowPlayingUpdates(Z)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->getSubscribedPlayerPaths()Ldh/a;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    sget-object v4, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl$Companion;

    .line 43
    .line 44
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-static {v5, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v4, v5}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-static {}, Lsa/e;->a()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-virtual {v2, v4}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->setClient(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)V

    .line 60
    .line 61
    .line 62
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    invoke-virtual {v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v1, v3, v2}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->addSubscribedPlayerPaths(Ldh/a;Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setClientUpdatesConfigMessage(Lcom/apple/android/music/remoteclient/generated/ClientUpdatesConfigurationProtobuf;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    return-object v0
.end method

.method public static final c(Lcom/apple/android/music/remoteclient/generated/ConnectionStateProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 4

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "newBuilder(...)"

    .line 16
    .line 17
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;->MediaRemoteMessageType_SetConnectionState:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setType(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;)V

    .line 27
    .line 28
    .line 29
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobufKt$Dsl$Companion;

    .line 30
    .line 31
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf$Builder;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v3}, Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobufKt$Dsl;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1, p0}, Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobufKt$Dsl;->setState(Lcom/apple/android/music/remoteclient/generated/ConnectionStateProtobuf;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setConnectionState(Lcom/apple/android/music/remoteclient/generated/SetConnectionStateMessageProtobuf;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method

.method public static final d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 4

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "moduleId"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;

    .line 12
    .line 13
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const-string v2, "newBuilder(...)"

    .line 18
    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;->MediaRemoteMessageType_DeviceInfo:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setType(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;)V

    .line 29
    .line 30
    .line 31
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$Companion;

    .line 32
    .line 33
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, v3}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1, p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->setDeviceUID(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->setName(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, p2}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->setModelID(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-wide/16 p0, 0x1

    .line 54
    .line 55
    invoke-virtual {v1, p0, p1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->setProtocolVersion(J)V

    .line 56
    .line 57
    .line 58
    const/4 p0, 0x1

    .line 59
    invoke-virtual {v1, p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->setSupportsSharedQueue(Z)V

    .line 60
    .line 61
    .line 62
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;->JSON:Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;

    .line 63
    .line 64
    invoke-virtual {v1, p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->setPreferredEncoding(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf$PreferredEncoding;)V

    .line 65
    .line 66
    .line 67
    const/16 p0, 0x84

    .line 68
    .line 69
    invoke-virtual {v1, p0}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->setLastSupportedMessageType(I)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setDeviceInfoMessage(Lcom/apple/android/music/remoteclient/generated/DeviceInfoMessageProtobuf;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    return-object p0
.end method

.method public static final e(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 5

    .line 1
    const-string v0, "repeatMode"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "newBuilder(...)"

    .line 16
    .line 17
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;->MediaRemoteMessageType_SendCommand:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setType(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;)V

    .line 27
    .line 28
    .line 29
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl$Companion;

    .line 30
    .line 31
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v3}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_ChangeRepeatMode:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 43
    .line 44
    invoke-virtual {v1, v3}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->setCommand(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)V

    .line 45
    .line 46
    .line 47
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;

    .line 48
    .line 49
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v3, v4}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {v3, p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->setRepeatMode(Lcom/apple/android/music/remoteclient/generated/RepeatModeProtobuf;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {v1, p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->setOptions(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)V

    .line 68
    .line 69
    .line 70
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl$Companion;

    .line 71
    .line 72
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, v3}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-static {}, Lsa/e;->a()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-virtual {p0, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->setClient(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-virtual {v1, p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->setPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setSendCommandMessage(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    return-object p0
.end method

.method public static final f(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 5

    .line 1
    const-string v0, "shuffleMode"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "newBuilder(...)"

    .line 16
    .line 17
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;->MediaRemoteMessageType_SendCommand:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setType(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;)V

    .line 27
    .line 28
    .line 29
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl$Companion;

    .line 30
    .line 31
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v3}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_ChangeShuffleMode:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 43
    .line 44
    invoke-virtual {v1, v3}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->setCommand(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)V

    .line 45
    .line 46
    .line 47
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;

    .line 48
    .line 49
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v3, v4}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {v3, p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->setShuffleMode(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {v1, p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->setOptions(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)V

    .line 68
    .line 69
    .line 70
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl$Companion;

    .line 71
    .line 72
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0, v3}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-static {}, Lsa/e;->a()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-virtual {p0, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->setClient(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-virtual {v1, p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->setPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setSendCommandMessage(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    return-object p0
.end method

.method public static final g(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 5

    .line 1
    const-string v0, "contentItemId"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;

    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "newBuilder(...)"

    .line 13
    .line 14
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;->MediaRemoteMessageType_SendCommand:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setType(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;)V

    .line 24
    .line 25
    .line 26
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl$Companion;

    .line 27
    .line 28
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, v3}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_PlayItemInPlaybackQueue:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 40
    .line 41
    invoke-virtual {v1, v3}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->setCommand(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)V

    .line 42
    .line 43
    .line 44
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;

    .line 45
    .line 46
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v3, v4}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v3, p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->setContentItemID(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    invoke-virtual {v1, p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->setOptions(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)V

    .line 65
    .line 66
    .line 67
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl$Companion;

    .line 68
    .line 69
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, v3}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-static {}, Lsa/e;->a()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    invoke-virtual {p0, v2}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->setClient(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    invoke-virtual {v1, p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->setPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setSendCommandMessage(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    return-object p0
.end method

.method public static final h(D)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 6

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "newBuilder(...)"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;->MediaRemoteMessageType_SendCommand:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setType(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl$Companion;

    .line 22
    .line 23
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v3}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_SeekToPlaybackPosition:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 35
    .line 36
    invoke-virtual {v1, v3}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->setCommand(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)V

    .line 37
    .line 38
    .line 39
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;

    .line 40
    .line 41
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3, v4}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    const/16 v4, 0x3e8

    .line 53
    .line 54
    int-to-double v4, v4

    .line 55
    div-double/2addr p0, v4

    .line 56
    invoke-virtual {v3, p0, p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->setPlaybackPosition(D)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {v1, p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->setOptions(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)V

    .line 64
    .line 65
    .line 66
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl$Companion;

    .line 67
    .line 68
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-static {}, Lsa/e;->a()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->setClient(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-virtual {v1, p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->setPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setSendCommandMessage(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    return-object p0
.end method

.method public static final i(Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;Ljava/util/ArrayList;Lsa/b;Ljava/lang/String;Ljava/lang/String;Z)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 9

    .line 1
    const-string v0, "containerType"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "items"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "insertPosition"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "featureName"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl$Companion;

    .line 22
    .line 23
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/Tracklist;->newBuilder()Lcom/apple/android/music/remoteclient/generated/Tracklist$Builder;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const-string v2, "newBuilder(...)"

    .line 28
    .line 29
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/Tracklist$Builder;)Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;->getContainer()Ldh/a;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl$Companion;

    .line 41
    .line 42
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/Container;->newBuilder()Lcom/apple/android/music/remoteclient/generated/Container$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v3, v4}, Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/Container$Builder;)Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    invoke-virtual {v3, p0}, Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl;->setContainerType(Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;)V

    .line 54
    .line 55
    .line 56
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSetKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSetKt$Dsl$Companion;

    .line 57
    .line 58
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSet;->newBuilder()Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSet$Builder;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v4}, Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSetKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSet$Builder;)Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSetKt$Dsl;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    const-wide/16 v4, 0x0

    .line 70
    .line 71
    invoke-virtual {p0, v4, v5}, Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSetKt$Dsl;->setStoreAdamID(J)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSetKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSet;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-virtual {v3, p0}, Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl;->setIdentifierSet(Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSet;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    if-eqz p1, :cond_0

    .line 90
    .line 91
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    check-cast p1, Lsa/a;

    .line 96
    .line 97
    invoke-virtual {v3}, Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl;->getItem()Ldh/a;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    sget-object v5, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl$Companion;

    .line 102
    .line 103
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/Item;->newBuilder()Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v5, v6}, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/Item$Builder;)Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    iget-object v6, p1, Lsa/a;->b:Lcom/apple/android/music/remoteclient/generated/Item$MediaType;

    .line 115
    .line 116
    invoke-virtual {v5, v6}, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->setMediaType(Lcom/apple/android/music/remoteclient/generated/Item$MediaType;)V

    .line 117
    .line 118
    .line 119
    sget-object v6, Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSetKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSetKt$Dsl$Companion;

    .line 120
    .line 121
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;->newBuilder()Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet$Builder;

    .line 122
    .line 123
    .line 124
    move-result-object v7

    .line 125
    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v6, v7}, Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSetKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet$Builder;)Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSetKt$Dsl;

    .line 129
    .line 130
    .line 131
    move-result-object v6

    .line 132
    iget-wide v7, p1, Lsa/a;->a:J

    .line 133
    .line 134
    invoke-virtual {v6, v7, v8}, Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSetKt$Dsl;->setStoreAdamID(J)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v6}, Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSetKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {v5, p1}, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->setIdentifierSet(Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;)V

    .line 142
    .line 143
    .line 144
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 145
    .line 146
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/Item;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-virtual {v3, v4, p1}, Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl;->addItem(Ldh/a;Lcom/apple/android/music/remoteclient/generated/Item;)V

    .line 151
    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_0
    invoke-virtual {v3, p3}, Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl;->setPlayActivityFeatureName(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 158
    .line 159
    invoke-virtual {v3}, Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/Container;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    invoke-virtual {v0, v1, p0}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;->addContainer(Ldh/a;Lcom/apple/android/music/remoteclient/generated/Container;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;->getAccountInfo()Ldh/a;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    sget-object p1, Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl$Companion;

    .line 171
    .line 172
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->newBuilder()Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;

    .line 173
    .line 174
    .line 175
    move-result-object p3

    .line 176
    invoke-static {p3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {p1, p3}, Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;)Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl;->getAccountCapabilities()Ldh/a;

    .line 184
    .line 185
    .line 186
    move-result-object p3

    .line 187
    if-eqz p5, :cond_1

    .line 188
    .line 189
    sget-object p5, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;->CATALOG_PLAYBACK:Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;

    .line 190
    .line 191
    goto :goto_1

    .line 192
    :cond_1
    sget-object p5, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;->NONE:Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;

    .line 193
    .line 194
    :goto_1
    invoke-virtual {p1, p3, p5}, Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl;->addAccountCapabilities(Ldh/a;Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    .line 198
    .line 199
    .line 200
    move-result-object p1

    .line 201
    invoke-virtual {v0, p0, p1}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;->addAccountInfo(Ldh/a;Lcom/apple/android/music/remoteclient/generated/DelegateInfo;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/Tracklist;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    sget-object p1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;

    .line 209
    .line 210
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 211
    .line 212
    .line 213
    move-result-object p3

    .line 214
    invoke-static {p3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {p1, p3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    invoke-virtual {p2}, Lsa/b;->g()I

    .line 222
    .line 223
    .line 224
    move-result p3

    .line 225
    invoke-virtual {p1, p3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->setPlaybackQueueInsertionPosition(I)V

    .line 226
    .line 227
    .line 228
    sget-object p3, Lsa/b;->Specified:Lsa/b;

    .line 229
    .line 230
    if-ne p2, p3, :cond_3

    .line 231
    .line 232
    invoke-virtual {p2}, Lsa/b;->a()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object p3

    .line 236
    if-eqz p3, :cond_2

    .line 237
    .line 238
    invoke-virtual {p2}, Lsa/b;->a()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object p2

    .line 242
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->setInsertAfterContentItemID(Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    goto :goto_2

    .line 249
    :cond_2
    invoke-virtual {p2}, Lsa/b;->e()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object p2

    .line 253
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {p1, p2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->setInsertBeforeContentItemID(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    :cond_3
    :goto_2
    sget-object p2, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl$Companion;

    .line 260
    .line 261
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 262
    .line 263
    .line 264
    move-result-object p3

    .line 265
    invoke-static {p3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {p2, p3}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;

    .line 269
    .line 270
    .line 271
    move-result-object p2

    .line 272
    sget-object p3, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;->SystemPlaybackQueueReplaceIntentNonDestructive:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;

    .line 273
    .line 274
    invoke-virtual {p2, p3}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->setReplaceIntent(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;)V

    .line 275
    .line 276
    .line 277
    sget-object p3, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;->SystemPlaybackQueueTypeCustom:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;

    .line 278
    .line 279
    invoke-virtual {p2, p3}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->setType(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;)V

    .line 280
    .line 281
    .line 282
    const/4 p3, 0x0

    .line 283
    invoke-virtual {p2, p3}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->setIsRequestingImmediatePlayback(Z)V

    .line 284
    .line 285
    .line 286
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;

    .line 287
    .line 288
    .line 289
    move-result-object p3

    .line 290
    const-string p5, "com.apple.music.playbackqueue.tracklist"

    .line 291
    .line 292
    invoke-virtual {p3, p5}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;->setIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;

    .line 293
    .line 294
    .line 295
    move-result-object p3

    .line 296
    invoke-virtual {p0}, Lcom/google/protobuf/b;->toByteString()Lcom/google/protobuf/h;

    .line 297
    .line 298
    .line 299
    move-result-object p0

    .line 300
    invoke-virtual {p3, p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;->setData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;

    .line 301
    .line 302
    .line 303
    move-result-object p0

    .line 304
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;

    .line 305
    .line 306
    .line 307
    move-result-object p0

    .line 308
    invoke-virtual {p2, p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->setCustomData(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {p2}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 312
    .line 313
    .line 314
    move-result-object p0

    .line 315
    invoke-virtual {p1, p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->setSystemAppPlaybackQueue(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;)V

    .line 316
    .line 317
    .line 318
    if-eqz p4, :cond_4

    .line 319
    .line 320
    invoke-virtual {p1, p4}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->setAssociatedParticipantIdentifier(Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 324
    .line 325
    .line 326
    move-result-object p0

    .line 327
    sget-object p1, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_InsertIntoPlaybackQueue:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 328
    .line 329
    invoke-static {p1, p0}, Lsa/e;->m(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 330
    .line 331
    .line 332
    move-result-object p0

    .line 333
    return-object p0
.end method

.method public static final j(Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;Ljava/util/ArrayList;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 9

    .line 1
    const-string v0, "containerType"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "items"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "featureName"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl$Companion;

    .line 17
    .line 18
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/Tracklist;->newBuilder()Lcom/apple/android/music/remoteclient/generated/Tracklist$Builder;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v2, "newBuilder(...)"

    .line 23
    .line 24
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/Tracklist$Builder;)Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;->getContainer()Ldh/a;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    sget-object v3, Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl$Companion;

    .line 36
    .line 37
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/Container;->newBuilder()Lcom/apple/android/music/remoteclient/generated/Container$Builder;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3, v4}, Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/Container$Builder;)Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v3, p0}, Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl;->setContainerType(Lcom/apple/android/music/remoteclient/generated/Container$ContainerType;)V

    .line 49
    .line 50
    .line 51
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSetKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSetKt$Dsl$Companion;

    .line 52
    .line 53
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSet;->newBuilder()Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSet$Builder;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v4}, Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSetKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSet$Builder;)Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSetKt$Dsl;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    const-wide/16 v4, 0x0

    .line 65
    .line 66
    invoke-virtual {p0, v4, v5}, Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSetKt$Dsl;->setStoreAdamID(J)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSetKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSet;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-virtual {v3, p0}, Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl;->setIdentifierSet(Lcom/apple/android/music/remoteclient/generated/ContainerIdentifierSet;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_0

    .line 85
    .line 86
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Lsa/a;

    .line 91
    .line 92
    invoke-virtual {v3}, Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl;->getItem()Ldh/a;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    sget-object v5, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl$Companion;

    .line 97
    .line 98
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/Item;->newBuilder()Lcom/apple/android/music/remoteclient/generated/Item$Builder;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v5, v6}, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/Item$Builder;)Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;

    .line 106
    .line 107
    .line 108
    move-result-object v5

    .line 109
    iget-object v6, p1, Lsa/a;->b:Lcom/apple/android/music/remoteclient/generated/Item$MediaType;

    .line 110
    .line 111
    invoke-virtual {v5, v6}, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->setMediaType(Lcom/apple/android/music/remoteclient/generated/Item$MediaType;)V

    .line 112
    .line 113
    .line 114
    sget-object v6, Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSetKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSetKt$Dsl$Companion;

    .line 115
    .line 116
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;->newBuilder()Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet$Builder;

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    invoke-static {v7, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v6, v7}, Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSetKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet$Builder;)Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSetKt$Dsl;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    iget-wide v7, p1, Lsa/a;->a:J

    .line 128
    .line 129
    invoke-virtual {v6, v7, v8}, Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSetKt$Dsl;->setStoreAdamID(J)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v6}, Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSetKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {v5, p1}, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->setIdentifierSet(Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;)V

    .line 137
    .line 138
    .line 139
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 140
    .line 141
    invoke-virtual {v5}, Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/Item;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {v3, v4, p1}, Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl;->addItem(Ldh/a;Lcom/apple/android/music/remoteclient/generated/Item;)V

    .line 146
    .line 147
    .line 148
    goto :goto_0

    .line 149
    :cond_0
    invoke-virtual {v3, p3}, Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl;->setPlayActivityFeatureName(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 153
    .line 154
    invoke-virtual {v3}, Lcom/apple/android/music/remoteclient/generated/ContainerKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/Container;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    invoke-virtual {v0, v1, p0}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;->addContainer(Ldh/a;Lcom/apple/android/music/remoteclient/generated/Container;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;->getAccountInfo()Ldh/a;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    sget-object p1, Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl$Companion;

    .line 166
    .line 167
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->newBuilder()Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;

    .line 168
    .line 169
    .line 170
    move-result-object p3

    .line 171
    invoke-static {p3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {p1, p3}, Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;)Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl;->getAccountCapabilities()Ldh/a;

    .line 179
    .line 180
    .line 181
    move-result-object p3

    .line 182
    if-eqz p5, :cond_1

    .line 183
    .line 184
    sget-object p5, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;->CATALOG_PLAYBACK:Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;

    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_1
    sget-object p5, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;->NONE:Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;

    .line 188
    .line 189
    :goto_1
    invoke-virtual {p1, p3, p5}, Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl;->addAccountCapabilities(Ldh/a;Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    invoke-virtual {v0, p0, p1}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;->addAccountInfo(Ldh/a;Lcom/apple/android/music/remoteclient/generated/DelegateInfo;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/Tracklist;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    sget-object p1, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;

    .line 207
    .line 208
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 209
    .line 210
    .line 211
    move-result-object p3

    .line 212
    invoke-static {p3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p1, p3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    sget-object p3, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl$Companion;

    .line 220
    .line 221
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 222
    .line 223
    .line 224
    move-result-object p5

    .line 225
    invoke-static {p5, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {p3, p5}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;

    .line 229
    .line 230
    .line 231
    move-result-object p3

    .line 232
    sget-object p5, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;->SystemPlaybackQueueReplaceIntentClearUpNext:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;

    .line 233
    .line 234
    invoke-virtual {p3, p5}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->setReplaceIntent(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;)V

    .line 235
    .line 236
    .line 237
    sget-object p5, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;->SystemPlaybackQueueTypeCustom:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;

    .line 238
    .line 239
    invoke-virtual {p3, p5}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->setType(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p3, p2}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->setIsRequestingImmediatePlayback(Z)V

    .line 243
    .line 244
    .line 245
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;

    .line 246
    .line 247
    .line 248
    move-result-object p2

    .line 249
    const-string p5, "com.apple.music.playbackqueue.tracklist"

    .line 250
    .line 251
    invoke-virtual {p2, p5}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;->setIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;

    .line 252
    .line 253
    .line 254
    move-result-object p2

    .line 255
    invoke-virtual {p0}, Lcom/google/protobuf/b;->toByteString()Lcom/google/protobuf/h;

    .line 256
    .line 257
    .line 258
    move-result-object p0

    .line 259
    invoke-virtual {p2, p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;->setData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;

    .line 260
    .line 261
    .line 262
    move-result-object p0

    .line 263
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;

    .line 264
    .line 265
    .line 266
    move-result-object p0

    .line 267
    invoke-virtual {p3, p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->setCustomData(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {p3}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 271
    .line 272
    .line 273
    move-result-object p0

    .line 274
    invoke-virtual {p1, p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->setSystemAppPlaybackQueue(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {p6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 278
    .line 279
    .line 280
    move-result p0

    .line 281
    if-eqz p0, :cond_2

    .line 282
    .line 283
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 284
    .line 285
    goto :goto_2

    .line 286
    :cond_2
    const/4 p0, 0x0

    .line 287
    :goto_2
    if-eqz p0, :cond_3

    .line 288
    .line 289
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;->ShuffleModeProtobuf_Songs:Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;

    .line 290
    .line 291
    invoke-virtual {p1, p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->setShuffleMode(Lcom/apple/android/music/remoteclient/generated/ShuffleModeProtobuf;)V

    .line 292
    .line 293
    .line 294
    :cond_3
    if-eqz p4, :cond_4

    .line 295
    .line 296
    invoke-virtual {p1, p4}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->setAssociatedParticipantIdentifier(Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 300
    .line 301
    .line 302
    move-result-object p0

    .line 303
    sget-object p1, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_SetPlaybackQueue:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 304
    .line 305
    invoke-static {p1, p0}, Lsa/e;->m(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 306
    .line 307
    .line 308
    move-result-object p0

    .line 309
    return-object p0
.end method

.method public static final k(Ljava/lang/String;ZLjava/lang/String;Z)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 3

    .line 1
    const-string v0, "stationId"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl$Companion;

    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;->newBuilder()Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties$Builder;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const-string v2, "newBuilder(...)"

    .line 13
    .line 14
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties$Builder;)Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl;->setRadioStationID(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl$Companion;

    .line 25
    .line 26
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/DelegateInfo;->newBuilder()Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v1}, Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/DelegateInfo$Builder;)Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl;->getAccountCapabilities()Ldh/a;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    if-eqz p3, :cond_0

    .line 42
    .line 43
    sget-object p3, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;->CATALOG_PLAYBACK:Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    sget-object p3, Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;->NONE:Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;

    .line 47
    .line 48
    :goto_0
    invoke-virtual {p0, v1, p3}, Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl;->addAccountCapabilities(Ldh/a;Lcom/apple/android/music/remoteclient/generated/DelegateInfo$AccountCapabilities;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/DelegateInfoKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/DelegateInfo;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl;->setAccountInfo(Lcom/apple/android/music/remoteclient/generated/DelegateInfo;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    sget-object p3, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;

    .line 63
    .line 64
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p3, v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;

    .line 72
    .line 73
    .line 74
    move-result-object p3

    .line 75
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl$Companion;

    .line 76
    .line 77
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;->SystemPlaybackQueueReplaceIntentClearUpNext:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->setReplaceIntent(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent;)V

    .line 91
    .line 92
    .line 93
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;->SystemPlaybackQueueTypeCustom:Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->setType(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackQueueType;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, p1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->setIsRequestingImmediatePlayback(Z)V

    .line 99
    .line 100
    .line 101
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    const-string v1, "com.apple.music.playbackqueue.radio"

    .line 106
    .line 107
    invoke-virtual {p1, v1}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;->setIdentifier(Ljava/lang/String;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p0}, Lcom/google/protobuf/b;->toByteString()Lcom/google/protobuf/h;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-virtual {p1, p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;->setData(Lcom/google/protobuf/h;)Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->setCustomData(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    invoke-virtual {p3, p0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->setSystemAppPlaybackQueue(Lcom/apple/android/music/remoteclient/generated/SystemPlaybackQueueProtobuf;)V

    .line 131
    .line 132
    .line 133
    if-eqz p2, :cond_1

    .line 134
    .line 135
    invoke-virtual {p3, p2}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->setAssociatedParticipantIdentifier(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    :cond_1
    invoke-virtual {p3}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    sget-object p1, Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;->CommandProtobuf_SetPlaybackQueue:Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;

    .line 143
    .line 144
    invoke-static {p1, p0}, Lsa/e;->m(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    return-object p0
.end method

.method public static final l(F)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v2, "newBuilder(...)"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;->MediaRemoteMessageType_SetVolume:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setType(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;)V

    .line 19
    .line 20
    .line 21
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobufKt$Dsl$Companion;

    .line 22
    .line 23
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf$Builder;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v3}, Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobufKt$Dsl;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1, p0}, Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobufKt$Dsl;->setVolume(F)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setSetVolumeMessage(Lcom/apple/android/music/remoteclient/generated/SetVolumeMessageProtobuf;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static final m(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 4

    .line 1
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;

    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-string v2, "newBuilder(...)"

    .line 11
    .line 12
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;->MediaRemoteMessageType_SendCommand:Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setType(Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageType;)V

    .line 22
    .line 23
    .line 24
    sget-object v1, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl$Companion;

    .line 25
    .line 26
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, v3}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1, p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->setCommand(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1, p1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->setOptions(Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->Companion:Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl$Companion;

    .line 44
    .line 45
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl$Companion;->_create(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf$Builder;)Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-static {}, Lsa/e;->a()Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p0, p1}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->setClient(Lcom/apple/android/music/remoteclient/generated/NowPlayingClientProtobuf;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {v1, p0}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->setPlayerPath(Lcom/apple/android/music/remoteclient/generated/NowPlayingPlayerPathProtobuf;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1}, Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-virtual {v0, p0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->setSendCommandMessage(Lcom/apple/android/music/remoteclient/generated/SendCommandMessageProtobuf;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobufKt$Dsl;->_build()Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0
.end method

.method public static synthetic n(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;->newBuilder()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf$Builder;->build()Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {p0, v0}, Lsa/e;->m(Lcom/apple/android/music/remoteclient/generated/CommandProtobuf;Lcom/apple/android/music/remoteclient/generated/CommandOptionsProtobuf;)Lcom/apple/android/music/remoteclient/generated/MediaRemoteMessageProtobuf;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
