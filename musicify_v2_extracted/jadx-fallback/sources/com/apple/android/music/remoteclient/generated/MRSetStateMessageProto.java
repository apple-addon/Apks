package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRSetStateMessageProto {
    private static com.google.protobuf.C4908q.h descriptor;
    static final com.google.protobuf.C4908q.b internal_static_RemoveClientMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_RemoveClientMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_RemovePlayerMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_RemovePlayerMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_SetArtworkMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_SetArtworkMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_SetConnectionStateMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_SetConnectionStateMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_SetHiliteModeMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_SetHiliteModeMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_SetNowPlayingClientMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_SetNowPlayingClientMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_SetNowPlayingPlayerMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_SetNowPlayingPlayerMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_SetReadyStateMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_SetReadyStateMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_SetStateMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_SetStateMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_UpdateClientMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_UpdateClientMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_UpdateContentItemArtworkMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_UpdateContentItemArtworkMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_UpdateContentItemMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_UpdateContentItemMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_UpdatePlayerMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_UpdatePlayerMessageProtobuf_fieldAccessorTable = null;
    static final com.google.protobuf.C4908q.b internal_static_WakeDeviceMessageProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_WakeDeviceMessageProtobuf_fieldAccessorTable = null;

    static {
            java.lang.String r0 = "\n\u0017MRSetStateMessage.proto\u001a\u0016MRNowPlayingInfo.proto\u001a\u0019MRSupportedCommands.proto\u001a\u0015MRPlaybackQueue.proto\u001a\u0013MRContentItem.proto\u001a\u001cMRNowPlayingPlayerPath.proto\"Ñ\u0003\n\u0017SetStateMessageProtobuf\u0012/\n\u000enowPlayingInfo\u0018\u0001 \u0001(\u000b2\u0017.NowPlayingInfoProtobuf\u00125\n\u0011supportedCommands\u0018\u0002 \u0001(\u000b2\u001a.SupportedCommandsProtobuf\u0012-\n\rplaybackQueue\u0018\u0003 \u0001(\u000b2\u0016.PlaybackQueueProtobuf\u0012\u0011\n\tdisplayID\u0018\u0004 \u0001(\t\u0012\u0013\n\u000bdisplayName\u0018\u0005 \u0001(\t\u0012-\n\rplaybackState\u0018\u0006 \u0001(\u000e2\u0016.PlaybackStateProtobuf\u0012E\n\u0019playbackQueueCapabilities\u0018\b \u0001(\u000b2\".PlaybackQueueCapabilitiesProtobuf\u00121\n\nplayerPath\u0018\t \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\u0012.\n\u0007request\u0018\n \u0001(\u000b2\u001d.PlaybackQueueRequestProtobuf\u0012\u001e\n\u0016playbackStateTimestamp\u0018\u000b \u0001(\u0001\"-\n\u0019SetArtworkMessageProtobuf\u0012\u0010\n\bjpegData\u0018\u0001 \u0001(\f\"\u001e\n\u001cSetReadyStateMessageProtobuf\"L\n!SetConnectionStateMessageProtobuf\u0012'\n\u0005state\u0018\u0001 \u0001(\u000e2\u0018.ConnectionStateProtobuf\"2\n\u001cSetHiliteModeMessageProtobuf\u0012\u0012\n\nhiliteMode\u0018\u0001 \u0001(\b\"\u001b\n\u0019WakeDeviceMessageProtobuf\"O\n\"SetNowPlayingClientMessageProtobuf\u0012)\n\u0006client\u0018\u0001 \u0001(\u000b2\u0019.NowPlayingClientProtobuf\"W\n\"SetNowPlayingPlayerMessageProtobuf\u00121\n\nplayerPath\u0018\u0001 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\"H\n\u001bRemoveClientMessageProtobuf\u0012)\n\u0006client\u0018\u0001 \u0001(\u000b2\u0019.NowPlayingClientProtobuf\"P\n\u001bRemovePlayerMessageProtobuf\u00121\n\nplayerPath\u0018\u0001 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\"H\n\u001bUpdateClientMessageProtobuf\u0012)\n\u0006client\u0018\u0001 \u0001(\u000b2\u0019.NowPlayingClientProtobuf\"P\n\u001bUpdatePlayerMessageProtobuf\u00121\n\nplayerPath\u0018\u0001 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\"\u0081\u0001\n UpdateContentItemMessageProtobuf\u0012*\n\fcontentItems\u0018\u0001 \u0003(\u000b2\u0014.ContentItemProtobuf\u00121\n\nplayerPath\u0018\u0002 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf\"\u0088\u0001\n'UpdateContentItemArtworkMessageProtobuf\u0012*\n\fcontentItems\u0018\u0001 \u0003(\u000b2\u0014.ContentItemProtobuf\u00121\n\nplayerPath\u0018\u0002 \u0001(\u000b2\u001d.NowPlayingPlayerPathProtobuf*ì\u0001\n\u0015PlaybackStateProtobuf\u0012!\n\u001dPlaybackStateProtobuf_Unknown\u0010\u0000\u0012!\n\u001dPlaybackStateProtobuf_Playing\u0010\u0001\u0012 \n\u001cPlaybackStateProtobuf_Paused\u0010\u0002\u0012!\n\u001dPlaybackStateProtobuf_Stopped\u0010\u0003\u0012%\n!PlaybackStateProtobuf_Interrupted\u0010\u0004\u0012!\n\u001dPlaybackStateProtobuf_Seeking\u0010\u0005*´\u0001\n\u0017ConnectionStateProtobuf\u0012 \n\u001cConnectionStateProtobuf_None\u0010\u0000\u0012&\n\"ConnectionStateProtobuf_Connecting\u0010\u0001\u0012%\n!ConnectionStateProtobuf_Connected\u0010\u0002\u0012(\n$ConnectionStateProtobuf_Disconnected\u0010\u0003BJ\n.com.apple.android.music.remoteclient.generatedB\u0016MRSetStateMessageProtoP\u0001"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            com.google.protobuf.q$h r1 = com.apple.android.music.remoteclient.generated.MRNowPlayingInfoProto.getDescriptor()
            com.google.protobuf.q$h r2 = com.apple.android.music.remoteclient.generated.MRSupportedCommandsProto.getDescriptor()
            com.google.protobuf.q$h r3 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.getDescriptor()
            com.google.protobuf.q$h r4 = com.apple.android.music.remoteclient.generated.MRContentItemProto.getDescriptor()
            com.google.protobuf.q$h r5 = com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.getDescriptor()
            com.google.protobuf.q$h[] r1 = new com.google.protobuf.C4908q.h[]{r1, r2, r3, r4, r5}
            com.google.protobuf.q$h r0 = com.google.protobuf.C4908q.h.s(r0, r1)
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.descriptor = r0
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_SetStateMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r2 = new com.google.protobuf.I$f
            java.lang.String r11 = "Request"
            java.lang.String r12 = "PlaybackStateTimestamp"
            java.lang.String r3 = "NowPlayingInfo"
            java.lang.String r4 = "SupportedCommands"
            java.lang.String r5 = "PlaybackQueue"
            java.lang.String r6 = "DisplayID"
            java.lang.String r7 = "DisplayName"
            java.lang.String r8 = "PlaybackState"
            java.lang.String r9 = "PlaybackQueueCapabilities"
            java.lang.String r10 = "PlayerPath"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12}
            r2.<init>(r0, r3)
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_SetStateMessageProtobuf_fieldAccessorTable = r2
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r2 = 1
            java.lang.Object r0 = r0.get(r2)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_SetArtworkMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r2 = new com.google.protobuf.I$f
            java.lang.String r3 = "JpegData"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.<init>(r0, r3)
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_SetArtworkMessageProtobuf_fieldAccessorTable = r2
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r2 = 2
            java.lang.Object r0 = r0.get(r2)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_SetReadyStateMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r2 = new com.google.protobuf.I$f
            java.lang.String[] r3 = new java.lang.String[r1]
            r2.<init>(r0, r3)
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_SetReadyStateMessageProtobuf_fieldAccessorTable = r2
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r2 = 3
            java.lang.Object r0 = r0.get(r2)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_SetConnectionStateMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r2 = new com.google.protobuf.I$f
            java.lang.String r3 = "State"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.<init>(r0, r3)
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_SetConnectionStateMessageProtobuf_fieldAccessorTable = r2
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r2 = 4
            java.lang.Object r0 = r0.get(r2)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_SetHiliteModeMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r2 = new com.google.protobuf.I$f
            java.lang.String r3 = "HiliteMode"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.<init>(r0, r3)
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_SetHiliteModeMessageProtobuf_fieldAccessorTable = r2
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r2 = 5
            java.lang.Object r0 = r0.get(r2)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_WakeDeviceMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r2 = new com.google.protobuf.I$f
            java.lang.String[] r1 = new java.lang.String[r1]
            r2.<init>(r0, r1)
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_WakeDeviceMessageProtobuf_fieldAccessorTable = r2
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 6
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_SetNowPlayingClientMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r2 = "Client"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.<init>(r0, r3)
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_SetNowPlayingClientMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 7
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_SetNowPlayingPlayerMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r3 = "PlayerPath"
            java.lang.String[] r4 = new java.lang.String[]{r3}
            r1.<init>(r0, r4)
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_SetNowPlayingPlayerMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 8
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_RemoveClientMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String[] r4 = new java.lang.String[]{r2}
            r1.<init>(r0, r4)
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_RemoveClientMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 9
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_RemovePlayerMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String[] r4 = new java.lang.String[]{r3}
            r1.<init>(r0, r4)
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_RemovePlayerMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 10
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_UpdateClientMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_UpdateClientMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 11
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_UpdatePlayerMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String[] r2 = new java.lang.String[]{r3}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_UpdatePlayerMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 12
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_UpdateContentItemMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r2 = "ContentItems"
            java.lang.String[] r4 = new java.lang.String[]{r2, r3}
            r1.<init>(r0, r4)
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_UpdateContentItemMessageProtobuf_fieldAccessorTable = r1
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 13
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_UpdateContentItemArtworkMessageProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.internal_static_UpdateContentItemArtworkMessageProtobuf_fieldAccessorTable = r1
            com.apple.android.music.remoteclient.generated.MRNowPlayingInfoProto.getDescriptor()
            com.apple.android.music.remoteclient.generated.MRSupportedCommandsProto.getDescriptor()
            com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.getDescriptor()
            com.apple.android.music.remoteclient.generated.MRContentItemProto.getDescriptor()
            com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.getDescriptor()
            return
    }

    private MRSetStateMessageProto() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.protobuf.C4908q.h getDescriptor() {
            com.google.protobuf.q$h r0 = com.apple.android.music.remoteclient.generated.MRSetStateMessageProto.descriptor
            return r0
    }

    public static void registerAllExtensions(com.google.protobuf.C4917v r0) {
            registerAllExtensions(r0)
            return
    }

    public static void registerAllExtensions(com.google.protobuf.C4919x r0) {
            return
    }
}
