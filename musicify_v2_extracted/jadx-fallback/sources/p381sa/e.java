package p381sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public static final com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf a() {
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufKt$Dsl$Companion r0 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf$Builder r1 = com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf.newBuilder()
            java.lang.String r2 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobufKt$Dsl r0 = r0._create(r1)
            java.lang.String r1 = "(System Media Application)"
            r0.setBundleIdentifier(r1)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r0 = r0._build()
            return r0
    }

    public static final com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf b() {
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl$Companion r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.newBuilder()
            java.lang.String r2 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl r0 = r0._create(r1)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageType.MediaRemoteMessageType_ClientUpdatesConfiguration
            r0.setType(r1)
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufKt$Dsl$Companion r1 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r3 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r3, r2)
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufKt$Dsl r1 = r1._create(r3)
            r3 = 1
            r1.setNowPlayingUpdates(r3)
            dh.a r3 = r1.getSubscribedPlayerPaths()
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt$Dsl$Companion r4 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r5 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r5, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt$Dsl r2 = r4._create(r5)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r4 = a()
            r2.setClient(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r2._build()
            r1.addSubscribedPlayerPaths(r3, r2)
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = r1._build()
            r0.setClientUpdatesConfigMessage(r1)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = r0._build()
            return r0
    }

    public static final com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf c(com.apple.android.music.remoteclient.generated.ConnectionStateProtobuf r4) {
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r4, r0)
            r4.toString()
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl$Companion r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.newBuilder()
            java.lang.String r2 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl r0 = r0._create(r1)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageType.MediaRemoteMessageType_SetConnectionState
            r0.setType(r1)
            com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufKt$Dsl$Companion r1 = com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf$Builder r3 = com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r3, r2)
            com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufKt$Dsl r1 = r1._create(r3)
            r1.setState(r4)
            com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r4 = r1._build()
            r0.setConnectionState(r4)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r4 = r0._build()
            return r4
    }

    public static final com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf d(java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "moduleId"
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl$Companion r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.newBuilder()
            java.lang.String r2 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl r0 = r0._create(r1)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageType.MediaRemoteMessageType_DeviceInfo
            r0.setType(r1)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufKt$Dsl$Companion r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r3 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r3, r2)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufKt$Dsl r1 = r1._create(r3)
            r1.setDeviceUID(r4)
            r1.setName(r5)
            r1.setModelID(r6)
            r4 = 1
            r1.setProtocolVersion(r4)
            r4 = 1
            r1.setSupportsSharedQueue(r4)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$PreferredEncoding r4 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.PreferredEncoding.JSON
            r1.setPreferredEncoding(r4)
            r4 = 132(0x84, float:1.85E-43)
            r1.setLastSupportedMessageType(r4)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r4 = r1._build()
            r0.setDeviceInfoMessage(r4)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r4 = r0._build()
            return r4
    }

    public static final com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf e(com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r5) {
            java.lang.String r0 = "repeatMode"
            kotlin.jvm.internal.l.g(r5, r0)
            r5.toString()
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl$Companion r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.newBuilder()
            java.lang.String r2 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl r0 = r0._create(r1)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageType.MediaRemoteMessageType_SendCommand
            r0.setType(r1)
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufKt$Dsl$Companion r1 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder r3 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r3, r2)
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufKt$Dsl r1 = r1._create(r3)
            com.apple.android.music.remoteclient.generated.CommandProtobuf r3 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_ChangeRepeatMode
            r1.setCommand(r3)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl$Companion r3 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r4 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r4, r2)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl r3 = r3._create(r4)
            r3.setRepeatMode(r5)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r5 = r3._build()
            r1.setOptions(r5)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt$Dsl$Companion r5 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r3 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r3, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt$Dsl r5 = r5._create(r3)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r2 = a()
            r5.setClient(r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r5 = r5._build()
            r1.setPlayerPath(r5)
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r5 = r1._build()
            r0.setSendCommandMessage(r5)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r5 = r0._build()
            return r5
    }

    public static final com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf f(com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r5) {
            java.lang.String r0 = "shuffleMode"
            kotlin.jvm.internal.l.g(r5, r0)
            r5.toString()
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl$Companion r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.newBuilder()
            java.lang.String r2 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl r0 = r0._create(r1)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageType.MediaRemoteMessageType_SendCommand
            r0.setType(r1)
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufKt$Dsl$Companion r1 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder r3 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r3, r2)
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufKt$Dsl r1 = r1._create(r3)
            com.apple.android.music.remoteclient.generated.CommandProtobuf r3 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_ChangeShuffleMode
            r1.setCommand(r3)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl$Companion r3 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r4 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r4, r2)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl r3 = r3._create(r4)
            r3.setShuffleMode(r5)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r5 = r3._build()
            r1.setOptions(r5)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt$Dsl$Companion r5 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r3 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r3, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt$Dsl r5 = r5._create(r3)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r2 = a()
            r5.setClient(r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r5 = r5._build()
            r1.setPlayerPath(r5)
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r5 = r1._build()
            r0.setSendCommandMessage(r5)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r5 = r0._build()
            return r5
    }

    public static final com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf g(java.lang.String r5) {
            java.lang.String r0 = "contentItemId"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl$Companion r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.newBuilder()
            java.lang.String r2 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl r0 = r0._create(r1)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageType.MediaRemoteMessageType_SendCommand
            r0.setType(r1)
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufKt$Dsl$Companion r1 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder r3 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r3, r2)
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufKt$Dsl r1 = r1._create(r3)
            com.apple.android.music.remoteclient.generated.CommandProtobuf r3 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_PlayItemInPlaybackQueue
            r1.setCommand(r3)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl$Companion r3 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r4 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r4, r2)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl r3 = r3._create(r4)
            r3.setContentItemID(r5)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r5 = r3._build()
            r1.setOptions(r5)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt$Dsl$Companion r5 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r3 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r3, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt$Dsl r5 = r5._create(r3)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r2 = a()
            r5.setClient(r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r5 = r5._build()
            r1.setPlayerPath(r5)
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r5 = r1._build()
            r0.setSendCommandMessage(r5)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r5 = r0._build()
            return r5
    }

    public static final com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf h(double r6) {
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl$Companion r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.newBuilder()
            java.lang.String r2 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl r0 = r0._create(r1)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageType.MediaRemoteMessageType_SendCommand
            r0.setType(r1)
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufKt$Dsl$Companion r1 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder r3 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r3, r2)
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufKt$Dsl r1 = r1._create(r3)
            com.apple.android.music.remoteclient.generated.CommandProtobuf r3 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_SeekToPlaybackPosition
            r1.setCommand(r3)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl$Companion r3 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r4 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r4, r2)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl r3 = r3._create(r4)
            r4 = 1000(0x3e8, float:1.401E-42)
            double r4 = (double) r4
            double r6 = r6 / r4
            r3.setPlaybackPosition(r6)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r6 = r3._build()
            r1.setOptions(r6)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt$Dsl$Companion r6 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r7 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r7, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt$Dsl r6 = r6._create(r7)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r7 = a()
            r6.setClient(r7)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r6 = r6._build()
            r1.setPlayerPath(r6)
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r6 = r1._build()
            r0.setSendCommandMessage(r6)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r6 = r0._build()
            return r6
    }

    public static final com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf i(com.apple.android.music.remoteclient.generated.Container.ContainerType r9, java.util.ArrayList r10, p381sa.b r11, java.lang.String r12, java.lang.String r13, boolean r14) {
            java.lang.String r0 = "containerType"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "items"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "insertPosition"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "featureName"
            kotlin.jvm.internal.l.g(r12, r0)
            com.apple.android.music.remoteclient.generated.TracklistKt$Dsl$Companion r0 = com.apple.android.music.remoteclient.generated.TracklistKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.Tracklist$Builder r1 = com.apple.android.music.remoteclient.generated.Tracklist.newBuilder()
            java.lang.String r2 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.remoteclient.generated.TracklistKt$Dsl r0 = r0._create(r1)
            dh.a r1 = r0.getContainer()
            com.apple.android.music.remoteclient.generated.ContainerKt$Dsl$Companion r3 = com.apple.android.music.remoteclient.generated.ContainerKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.Container$Builder r4 = com.apple.android.music.remoteclient.generated.Container.newBuilder()
            kotlin.jvm.internal.l.f(r4, r2)
            com.apple.android.music.remoteclient.generated.ContainerKt$Dsl r3 = r3._create(r4)
            r3.setContainerType(r9)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSetKt$Dsl$Companion r9 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSetKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r4 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.newBuilder()
            kotlin.jvm.internal.l.f(r4, r2)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSetKt$Dsl r9 = r9._create(r4)
            r4 = 0
            r9.setStoreAdamID(r4)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r9 = r9._build()
            r3.setIdentifierSet(r9)
            java.util.Iterator r9 = r10.iterator()
        L54:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L99
            java.lang.Object r10 = r9.next()
            sa.a r10 = (p381sa.a) r10
            dh.a r4 = r3.getItem()
            com.apple.android.music.remoteclient.generated.ItemKt$Dsl$Companion r5 = com.apple.android.music.remoteclient.generated.ItemKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.Item$Builder r6 = com.apple.android.music.remoteclient.generated.Item.newBuilder()
            kotlin.jvm.internal.l.f(r6, r2)
            com.apple.android.music.remoteclient.generated.ItemKt$Dsl r5 = r5._create(r6)
            com.apple.android.music.remoteclient.generated.Item$MediaType r6 = r10.f75501b
            r5.setMediaType(r6)
            com.apple.android.music.remoteclient.generated.ItemIdentifierSetKt$Dsl$Companion r6 = com.apple.android.music.remoteclient.generated.ItemIdentifierSetKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.ItemIdentifierSet$Builder r7 = com.apple.android.music.remoteclient.generated.ItemIdentifierSet.newBuilder()
            kotlin.jvm.internal.l.f(r7, r2)
            com.apple.android.music.remoteclient.generated.ItemIdentifierSetKt$Dsl r6 = r6._create(r7)
            long r7 = r10.f75500a
            r6.setStoreAdamID(r7)
            com.apple.android.music.remoteclient.generated.ItemIdentifierSet r10 = r6._build()
            r5.setIdentifierSet(r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            com.apple.android.music.remoteclient.generated.Item r10 = r5._build()
            r3.addItem(r4, r10)
            goto L54
        L99:
            r3.setPlayActivityFeatureName(r12)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            com.apple.android.music.remoteclient.generated.Container r9 = r3._build()
            r0.addContainer(r1, r9)
            dh.a r9 = r0.getAccountInfo()
            com.apple.android.music.remoteclient.generated.DelegateInfoKt$Dsl$Companion r10 = com.apple.android.music.remoteclient.generated.DelegateInfoKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r12 = com.apple.android.music.remoteclient.generated.DelegateInfo.newBuilder()
            kotlin.jvm.internal.l.f(r12, r2)
            com.apple.android.music.remoteclient.generated.DelegateInfoKt$Dsl r10 = r10._create(r12)
            dh.a r12 = r10.getAccountCapabilities()
            if (r14 == 0) goto Lbf
            com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r14 = com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.CATALOG_PLAYBACK
            goto Lc1
        Lbf:
            com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r14 = com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.NONE
        Lc1:
            r10.addAccountCapabilities(r12, r14)
            com.apple.android.music.remoteclient.generated.DelegateInfo r10 = r10._build()
            r0.addAccountInfo(r9, r10)
            com.apple.android.music.remoteclient.generated.Tracklist r9 = r0._build()
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl$Companion r10 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r12 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r12, r2)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl r10 = r10._create(r12)
            int r12 = r11.g()
            r10.setPlaybackQueueInsertionPosition(r12)
            sa.b r12 = p381sa.b.Specified
            if (r11 != r12) goto L102
            java.lang.String r12 = r11.a()
            if (r12 == 0) goto Lf8
            java.lang.String r11 = r11.a()
            kotlin.jvm.internal.l.d(r11)
            r10.setInsertAfterContentItemID(r11)
            goto L102
        Lf8:
            java.lang.String r11 = r11.e()
            kotlin.jvm.internal.l.d(r11)
            r10.setInsertBeforeContentItemID(r11)
        L102:
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$Dsl$Companion r11 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r12 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r12, r2)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$Dsl r11 = r11._create(r12)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r12 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentNonDestructive
            r11.setReplaceIntent(r12)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r12 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeCustom
            r11.setType(r12)
            r12 = 0
            r11.setIsRequestingImmediatePlayback(r12)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r12 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.newBuilder()
            java.lang.String r14 = "com.apple.music.playbackqueue.tracklist"
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r12 = r12.setIdentifier(r14)
            com.google.protobuf.h r9 = r9.toByteString()
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r9 = r12.setData(r9)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r9 = r9.build()
            r11.setCustomData(r9)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r9 = r11._build()
            r10.setSystemAppPlaybackQueue(r9)
            if (r13 == 0) goto L142
            r10.setAssociatedParticipantIdentifier(r13)
        L142:
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r9 = r10._build()
            com.apple.android.music.remoteclient.generated.CommandProtobuf r10 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_InsertIntoPlaybackQueue
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r9 = m(r10, r9)
            return r9
    }

    public static final com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf j(com.apple.android.music.remoteclient.generated.Container.ContainerType r9, java.util.ArrayList r10, boolean r11, java.lang.String r12, java.lang.String r13, boolean r14, java.lang.Boolean r15) {
            java.lang.String r0 = "containerType"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "items"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "featureName"
            kotlin.jvm.internal.l.g(r12, r0)
            com.apple.android.music.remoteclient.generated.TracklistKt$Dsl$Companion r0 = com.apple.android.music.remoteclient.generated.TracklistKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.Tracklist$Builder r1 = com.apple.android.music.remoteclient.generated.Tracklist.newBuilder()
            java.lang.String r2 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.remoteclient.generated.TracklistKt$Dsl r0 = r0._create(r1)
            dh.a r1 = r0.getContainer()
            com.apple.android.music.remoteclient.generated.ContainerKt$Dsl$Companion r3 = com.apple.android.music.remoteclient.generated.ContainerKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.Container$Builder r4 = com.apple.android.music.remoteclient.generated.Container.newBuilder()
            kotlin.jvm.internal.l.f(r4, r2)
            com.apple.android.music.remoteclient.generated.ContainerKt$Dsl r3 = r3._create(r4)
            r3.setContainerType(r9)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSetKt$Dsl$Companion r9 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSetKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet$Builder r4 = com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.newBuilder()
            kotlin.jvm.internal.l.f(r4, r2)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSetKt$Dsl r9 = r9._create(r4)
            r4 = 0
            r9.setStoreAdamID(r4)
            com.apple.android.music.remoteclient.generated.ContainerIdentifierSet r9 = r9._build()
            r3.setIdentifierSet(r9)
            java.util.Iterator r9 = r10.iterator()
        L4f:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L94
            java.lang.Object r10 = r9.next()
            sa.a r10 = (p381sa.a) r10
            dh.a r4 = r3.getItem()
            com.apple.android.music.remoteclient.generated.ItemKt$Dsl$Companion r5 = com.apple.android.music.remoteclient.generated.ItemKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.Item$Builder r6 = com.apple.android.music.remoteclient.generated.Item.newBuilder()
            kotlin.jvm.internal.l.f(r6, r2)
            com.apple.android.music.remoteclient.generated.ItemKt$Dsl r5 = r5._create(r6)
            com.apple.android.music.remoteclient.generated.Item$MediaType r6 = r10.f75501b
            r5.setMediaType(r6)
            com.apple.android.music.remoteclient.generated.ItemIdentifierSetKt$Dsl$Companion r6 = com.apple.android.music.remoteclient.generated.ItemIdentifierSetKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.ItemIdentifierSet$Builder r7 = com.apple.android.music.remoteclient.generated.ItemIdentifierSet.newBuilder()
            kotlin.jvm.internal.l.f(r7, r2)
            com.apple.android.music.remoteclient.generated.ItemIdentifierSetKt$Dsl r6 = r6._create(r7)
            long r7 = r10.f75500a
            r6.setStoreAdamID(r7)
            com.apple.android.music.remoteclient.generated.ItemIdentifierSet r10 = r6._build()
            r5.setIdentifierSet(r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            com.apple.android.music.remoteclient.generated.Item r10 = r5._build()
            r3.addItem(r4, r10)
            goto L4f
        L94:
            r3.setPlayActivityFeatureName(r12)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            com.apple.android.music.remoteclient.generated.Container r9 = r3._build()
            r0.addContainer(r1, r9)
            dh.a r9 = r0.getAccountInfo()
            com.apple.android.music.remoteclient.generated.DelegateInfoKt$Dsl$Companion r10 = com.apple.android.music.remoteclient.generated.DelegateInfoKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r12 = com.apple.android.music.remoteclient.generated.DelegateInfo.newBuilder()
            kotlin.jvm.internal.l.f(r12, r2)
            com.apple.android.music.remoteclient.generated.DelegateInfoKt$Dsl r10 = r10._create(r12)
            dh.a r12 = r10.getAccountCapabilities()
            if (r14 == 0) goto Lba
            com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r14 = com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.CATALOG_PLAYBACK
            goto Lbc
        Lba:
            com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r14 = com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.NONE
        Lbc:
            r10.addAccountCapabilities(r12, r14)
            com.apple.android.music.remoteclient.generated.DelegateInfo r10 = r10._build()
            r0.addAccountInfo(r9, r10)
            com.apple.android.music.remoteclient.generated.Tracklist r9 = r0._build()
            java.util.Objects.toString(r9)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl$Companion r10 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r12 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r12, r2)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl r10 = r10._create(r12)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$Dsl$Companion r12 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r14 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r14, r2)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$Dsl r12 = r12._create(r14)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r14 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentClearUpNext
            r12.setReplaceIntent(r14)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r14 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeCustom
            r12.setType(r14)
            r12.setIsRequestingImmediatePlayback(r11)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r11 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.newBuilder()
            java.lang.String r14 = "com.apple.music.playbackqueue.tracklist"
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r11 = r11.setIdentifier(r14)
            com.google.protobuf.h r9 = r9.toByteString()
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r9 = r11.setData(r9)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r9 = r9.build()
            r12.setCustomData(r9)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r9 = r12._build()
            r10.setSystemAppPlaybackQueue(r9)
            boolean r9 = r15.booleanValue()
            if (r9 == 0) goto L11d
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            goto L11e
        L11d:
            r9 = 0
        L11e:
            if (r9 == 0) goto L125
            com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r9 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.ShuffleModeProtobuf_Songs
            r10.setShuffleMode(r9)
        L125:
            if (r13 == 0) goto L12a
            r10.setAssociatedParticipantIdentifier(r13)
        L12a:
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r9 = r10._build()
            com.apple.android.music.remoteclient.generated.CommandProtobuf r10 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_SetPlaybackQueue
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r9 = m(r10, r9)
            return r9
    }

    public static final com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf k(java.lang.String r3, boolean r4, java.lang.String r5, boolean r6) {
            java.lang.String r0 = "stationId"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.remoteclient.generated.RadioCreationPropertiesKt$Dsl$Companion r0 = com.apple.android.music.remoteclient.generated.RadioCreationPropertiesKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.RadioCreationProperties$Builder r1 = com.apple.android.music.remoteclient.generated.RadioCreationProperties.newBuilder()
            java.lang.String r2 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.remoteclient.generated.RadioCreationPropertiesKt$Dsl r0 = r0._create(r1)
            r0.setRadioStationID(r3)
            com.apple.android.music.remoteclient.generated.DelegateInfoKt$Dsl$Companion r3 = com.apple.android.music.remoteclient.generated.DelegateInfoKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.DelegateInfo$Builder r1 = com.apple.android.music.remoteclient.generated.DelegateInfo.newBuilder()
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.remoteclient.generated.DelegateInfoKt$Dsl r3 = r3._create(r1)
            dh.a r1 = r3.getAccountCapabilities()
            if (r6 == 0) goto L2d
            com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r6 = com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.CATALOG_PLAYBACK
            goto L2f
        L2d:
            com.apple.android.music.remoteclient.generated.DelegateInfo$AccountCapabilities r6 = com.apple.android.music.remoteclient.generated.DelegateInfo.AccountCapabilities.NONE
        L2f:
            r3.addAccountCapabilities(r1, r6)
            com.apple.android.music.remoteclient.generated.DelegateInfo r3 = r3._build()
            r0.setAccountInfo(r3)
            com.apple.android.music.remoteclient.generated.RadioCreationProperties r3 = r0._build()
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl$Companion r6 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r0, r2)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobufKt$Dsl r6 = r6._create(r0)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$Dsl$Companion r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufKt$Dsl r0 = r0._create(r1)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueReplaceIntent r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueReplaceIntent.SystemPlaybackQueueReplaceIntentClearUpNext
            r0.setReplaceIntent(r1)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackQueueType r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackQueueType.SystemPlaybackQueueTypeCustom
            r0.setType(r1)
            r0.setIsRequestingImmediatePlayback(r4)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r4 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.SystemPlaybackCustomDataQueueProtobuf.newBuilder()
            java.lang.String r1 = "com.apple.music.playbackqueue.radio"
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r4 = r4.setIdentifier(r1)
            com.google.protobuf.h r3 = r3.toByteString()
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf$Builder r3 = r4.setData(r3)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$SystemPlaybackCustomDataQueueProtobuf r3 = r3.build()
            r0.setCustomData(r3)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r3 = r0._build()
            r6.setSystemAppPlaybackQueue(r3)
            if (r5 == 0) goto L89
            r6.setAssociatedParticipantIdentifier(r5)
        L89:
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r3 = r6._build()
            com.apple.android.music.remoteclient.generated.CommandProtobuf r4 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_SetPlaybackQueue
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r3 = m(r4, r3)
            return r3
    }

    public static final com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf l(float r4) {
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl$Companion r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.newBuilder()
            java.lang.String r2 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl r0 = r0._create(r1)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageType.MediaRemoteMessageType_SetVolume
            r0.setType(r1)
            com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufKt$Dsl$Companion r1 = com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf$Builder r3 = com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r3, r2)
            com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufKt$Dsl r1 = r1._create(r3)
            r1.setVolume(r4)
            com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r4 = r1._build()
            r0.setSetVolumeMessage(r4)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r4 = r0._build()
            return r4
    }

    public static final com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf m(com.apple.android.music.remoteclient.generated.CommandProtobuf r4, com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r5) {
            java.util.Objects.toString(r4)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl$Companion r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.newBuilder()
            java.lang.String r2 = "newBuilder(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufKt$Dsl r0 = r0._create(r1)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageType.MediaRemoteMessageType_SendCommand
            r0.setType(r1)
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufKt$Dsl$Companion r1 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder r3 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r3, r2)
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufKt$Dsl r1 = r1._create(r3)
            r1.setCommand(r4)
            r1.setOptions(r5)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt$Dsl$Companion r4 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt.Dsl.Companion
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r5 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.newBuilder()
            kotlin.jvm.internal.l.f(r5, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufKt$Dsl r4 = r4._create(r5)
            com.apple.android.music.remoteclient.generated.NowPlayingClientProtobuf r5 = a()
            r4.setClient(r5)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r4 = r4._build()
            r1.setPlayerPath(r4)
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r4 = r1._build()
            r0.setSendCommandMessage(r4)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r4 = r0._build()
            return r4
    }

    public static /* synthetic */ com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf n(com.apple.android.music.remoteclient.generated.CommandProtobuf r1) {
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.newBuilder()
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = r0.build()
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r1 = m(r1, r0)
            return r1
    }
}
