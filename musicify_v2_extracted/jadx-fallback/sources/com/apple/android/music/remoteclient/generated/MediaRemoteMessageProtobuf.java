package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MediaRemoteMessageProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder {
    public static final int AUTHENTICATIONTOKEN_FIELD_NUMBER = 3;
    public static final int CLIENTUPDATESCONFIGMESSAGE_FIELD_NUMBER = 21;
    public static final int CONNECTIONSTATE_FIELD_NUMBER = 42;
    public static final int CONTENTITEMSCHANGEDNOTIFICATIONMESSAGE_FIELD_NUMBER = 17;
    private static final com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf DEFAULT_INSTANCE = null;
    public static final int DEVICEINFOMESSAGE_FIELD_NUMBER = 20;
    public static final int ERRORCODE_FIELD_NUMBER = 4;
    public static final int ERROR_FIELD_NUMBER = 93;
    public static final int GETSTATEMESSAGE_FIELD_NUMBER = 8;
    public static final int GETVOLUMEMESSAGE_FIELD_NUMBER = 53;
    public static final int GETVOLUMERESULTMESSAGE_FIELD_NUMBER = 54;
    public static final int NOTIFICATIONMESSAGE_FIELD_NUMBER = 16;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> PARSER = null;
    public static final int PLAYBACKQUEUEREQUEST_FIELD_NUMBER = 37;
    public static final int PLAYERCLIENTPARTICIPANTSUPDATEMESSAGE_FIELD_NUMBER = 103;
    public static final int REPLYIDENTIFIER_FIELD_NUMBER = 2;
    public static final int SENDCOMMANDMESSAGE_FIELD_NUMBER = 6;
    public static final int SENDCOMMANDRESULTMESSAGE_FIELD_NUMBER = 7;
    public static final int SETDEFAULTSUPPORTEDCOMMANDSMESSAGE_FIELD_NUMBER = 75;
    public static final int SETSTATEMESSAGE_FIELD_NUMBER = 9;
    public static final int SETVOLUMEMESSAGE_FIELD_NUMBER = 55;
    public static final int TIMESTAMP_FIELD_NUMBER = 5;
    public static final int TYPE_FIELD_NUMBER = 1;
    public static final int UNIQUEIDENTIFIER_FIELD_NUMBER = 85;
    public static final int UPDATECONTENTITEMMESSAGE_FIELD_NUMBER = 60;
    public static final int VOLUMEDIDCHANGEMESSAGE_FIELD_NUMBER = 56;
    private static final long serialVersionUID = 0;
    private volatile java.lang.Object authenticationToken_;
    private int bitField0_;
    private com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf clientUpdatesConfigMessage_;
    private com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf connectionState_;
    private com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf contentItemsChangedNotificationMessage_;
    private com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf deviceInfoMessage_;
    private int errorCode_;
    private com.apple.android.music.remoteclient.generated.ErrorProtobuf error_;
    private com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf getStateMessage_;
    private com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf getVolumeMessage_;
    private com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf getVolumeResultMessage_;
    private byte memoizedIsInitialized;
    private com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf notificationMessage_;
    private com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf playbackQueueRequest_;
    private com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessage_;
    private volatile java.lang.Object replyIdentifier_;
    private com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf sendCommandMessage_;
    private com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf sendCommandResultMessage_;
    private com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf setDefaultSupportedCommandsMessage_;
    private com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf setStateMessage_;
    private com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf setVolumeMessage_;
    private long timestamp_;
    private int type_;
    private volatile java.lang.Object uniqueIdentifier_;
    private com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf updateContentItemMessage_;
    private com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf volumeDidChangeMessage_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder {
        private java.lang.Object authenticationToken_;
        private int bitField0_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder> clientUpdatesConfigMessageBuilder_;
        private com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf clientUpdatesConfigMessage_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder> connectionStateBuilder_;
        private com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf connectionState_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> contentItemsChangedNotificationMessageBuilder_;
        private com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf contentItemsChangedNotificationMessage_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> deviceInfoMessageBuilder_;
        private com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf deviceInfoMessage_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> errorBuilder_;
        private int errorCode_;
        private com.apple.android.music.remoteclient.generated.ErrorProtobuf error_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.GetStateMessageProtobufOrBuilder> getStateMessageBuilder_;
        private com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf getStateMessage_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufOrBuilder> getVolumeMessageBuilder_;
        private com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf getVolumeMessage_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobufOrBuilder> getVolumeResultMessageBuilder_;
        private com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf getVolumeResultMessage_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf, com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder> notificationMessageBuilder_;
        private com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf notificationMessage_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> playbackQueueRequestBuilder_;
        private com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf playbackQueueRequest_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder> playerClientParticipantsUpdateMessageBuilder_;
        private com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessage_;
        private java.lang.Object replyIdentifier_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> sendCommandMessageBuilder_;
        private com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf sendCommandMessage_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder> sendCommandResultMessageBuilder_;
        private com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf sendCommandResultMessage_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> setDefaultSupportedCommandsMessageBuilder_;
        private com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf setDefaultSupportedCommandsMessage_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> setStateMessageBuilder_;
        private com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf setStateMessage_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder> setVolumeMessageBuilder_;
        private com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf setVolumeMessage_;
        private long timestamp_;
        private int type_;
        private java.lang.Object uniqueIdentifier_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobufOrBuilder> updateContentItemMessageBuilder_;
        private com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf updateContentItemMessage_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder> volumeDidChangeMessageBuilder_;
        private com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf volumeDidChangeMessage_;

        private Builder() {
                r1 = this;
                r1.<init>()
                r0 = 0
                r1.type_ = r0
                java.lang.String r0 = ""
                r1.replyIdentifier_ = r0
                r1.authenticationToken_ = r0
                r1.uniqueIdentifier_ = r0
                r1.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(int r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private Builder(com.google.protobuf.I.c r1) {
                r0 = this;
                r0.<init>(r1)
                r1 = 0
                r0.type_ = r1
                java.lang.String r1 = ""
                r0.replyIdentifier_ = r1
                r0.authenticationToken_ = r1
                r0.uniqueIdentifier_ = r1
                r0.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r5) {
                r4 = this;
                int r0 = r4.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                int r1 = r4.type_
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.z(r5, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                java.lang.Object r2 = r4.replyIdentifier_
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.s(r5, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                java.lang.Object r2 = r4.authenticationToken_
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.e(r5, r2)
                r1 = r1 | 4
            L24:
                r2 = r0 & 8
                if (r2 == 0) goto L2f
                int r2 = r4.errorCode_
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.k(r5, r2)
                r1 = r1 | 8
            L2f:
                r2 = r0 & 16
                if (r2 == 0) goto L3a
                long r2 = r4.timestamp_
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.y(r5, r2)
                r1 = r1 | 16
            L3a:
                r2 = r0 & 32
                if (r2 == 0) goto L45
                java.lang.Object r2 = r4.uniqueIdentifier_
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.A(r5, r2)
                r1 = r1 | 32
            L45:
                r2 = r0 & 64
                if (r2 == 0) goto L5b
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r2 = r4.sendCommandMessageBuilder_
                if (r2 != 0) goto L50
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r2 = r4.sendCommandMessage_
                goto L56
            L50:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r2 = (com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf) r2
            L56:
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.t(r5, r2)
                r1 = r1 | 64
            L5b:
                r2 = r0 & 128(0x80, float:1.8E-43)
                if (r2 == 0) goto L71
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder> r2 = r4.sendCommandResultMessageBuilder_
                if (r2 != 0) goto L66
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r2 = r4.sendCommandResultMessage_
                goto L6c
            L66:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r2 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf) r2
            L6c:
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.u(r5, r2)
                r1 = r1 | 128(0x80, float:1.8E-43)
            L71:
                r2 = r0 & 256(0x100, float:3.59E-43)
                if (r2 == 0) goto L87
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r2 = r4.setStateMessageBuilder_
                if (r2 != 0) goto L7c
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r2 = r4.setStateMessage_
                goto L82
            L7c:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r2 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf) r2
            L82:
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.w(r5, r2)
                r1 = r1 | 256(0x100, float:3.59E-43)
            L87:
                r2 = r0 & 512(0x200, float:7.17E-43)
                if (r2 == 0) goto L9d
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf, com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder> r2 = r4.notificationMessageBuilder_
                if (r2 != 0) goto L92
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r2 = r4.notificationMessage_
                goto L98
            L92:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r2 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf) r2
            L98:
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.p(r5, r2)
                r1 = r1 | 512(0x200, float:7.17E-43)
            L9d:
                r2 = r0 & 1024(0x400, float:1.435E-42)
                if (r2 == 0) goto Lb3
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r2 = r4.contentItemsChangedNotificationMessageBuilder_
                if (r2 != 0) goto La8
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r2 = r4.contentItemsChangedNotificationMessage_
                goto Lae
            La8:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r2 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r2
            Lae:
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.i(r5, r2)
                r1 = r1 | 1024(0x400, float:1.435E-42)
            Lb3:
                r2 = r0 & 2048(0x800, float:2.87E-42)
                if (r2 == 0) goto Lc9
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r2 = r4.deviceInfoMessageBuilder_
                if (r2 != 0) goto Lbe
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2 = r4.deviceInfoMessage_
                goto Lc4
            Lbe:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r2
            Lc4:
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.j(r5, r2)
                r1 = r1 | 2048(0x800, float:2.87E-42)
            Lc9:
                r2 = r0 & 4096(0x1000, float:5.74E-42)
                if (r2 == 0) goto Ldf
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder> r2 = r4.clientUpdatesConfigMessageBuilder_
                if (r2 != 0) goto Ld4
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r2 = r4.clientUpdatesConfigMessage_
                goto Lda
            Ld4:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r2 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf) r2
            Lda:
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.g(r5, r2)
                r1 = r1 | 4096(0x1000, float:5.74E-42)
            Ldf:
                r2 = r0 & 8192(0x2000, float:1.148E-41)
                if (r2 == 0) goto Lf5
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r2 = r4.playbackQueueRequestBuilder_
                if (r2 != 0) goto Lea
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r2 = r4.playbackQueueRequest_
                goto Lf0
            Lea:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r2 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf) r2
            Lf0:
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.q(r5, r2)
                r1 = r1 | 8192(0x2000, float:1.148E-41)
            Lf5:
                r2 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r2 == 0) goto L10b
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder> r2 = r4.connectionStateBuilder_
                if (r2 != 0) goto L100
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r2 = r4.connectionState_
                goto L106
            L100:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r2 = (com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf) r2
            L106:
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.h(r5, r2)
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
            L10b:
                r2 = 32768(0x8000, float:4.5918E-41)
                r3 = r0 & r2
                if (r3 == 0) goto L123
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufOrBuilder> r3 = r4.getVolumeMessageBuilder_
                if (r3 != 0) goto L119
                com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r3 = r4.getVolumeMessage_
                goto L11f
            L119:
                com.google.protobuf.a r3 = r3.b()
                com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r3 = (com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf) r3
            L11f:
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.n(r5, r3)
                r1 = r1 | r2
            L123:
                r2 = 65536(0x10000, float:9.1835E-41)
                r3 = r0 & r2
                if (r3 == 0) goto L13a
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobufOrBuilder> r3 = r4.getVolumeResultMessageBuilder_
                if (r3 != 0) goto L130
                com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r3 = r4.getVolumeResultMessage_
                goto L136
            L130:
                com.google.protobuf.a r3 = r3.b()
                com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r3 = (com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf) r3
            L136:
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.o(r5, r3)
                r1 = r1 | r2
            L13a:
                r2 = 131072(0x20000, float:1.83671E-40)
                r3 = r0 & r2
                if (r3 == 0) goto L151
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder> r3 = r4.setVolumeMessageBuilder_
                if (r3 != 0) goto L147
                com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r3 = r4.setVolumeMessage_
                goto L14d
            L147:
                com.google.protobuf.a r3 = r3.b()
                com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r3 = (com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf) r3
            L14d:
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.x(r5, r3)
                r1 = r1 | r2
            L151:
                r2 = 262144(0x40000, float:3.67342E-40)
                r3 = r0 & r2
                if (r3 == 0) goto L168
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder> r3 = r4.volumeDidChangeMessageBuilder_
                if (r3 != 0) goto L15e
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r3 = r4.volumeDidChangeMessage_
                goto L164
            L15e:
                com.google.protobuf.a r3 = r3.b()
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r3 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf) r3
            L164:
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.C(r5, r3)
                r1 = r1 | r2
            L168:
                r2 = 524288(0x80000, float:7.34684E-40)
                r3 = r0 & r2
                if (r3 == 0) goto L17f
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobufOrBuilder> r3 = r4.updateContentItemMessageBuilder_
                if (r3 != 0) goto L175
                com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r3 = r4.updateContentItemMessage_
                goto L17b
            L175:
                com.google.protobuf.a r3 = r3.b()
                com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r3 = (com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf) r3
            L17b:
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.B(r5, r3)
                r1 = r1 | r2
            L17f:
                r2 = 1048576(0x100000, float:1.469368E-39)
                r3 = r0 & r2
                if (r3 == 0) goto L196
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r3 = r4.setDefaultSupportedCommandsMessageBuilder_
                if (r3 != 0) goto L18c
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r3 = r4.setDefaultSupportedCommandsMessage_
                goto L192
            L18c:
                com.google.protobuf.a r3 = r3.b()
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r3 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf) r3
            L192:
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.v(r5, r3)
                r1 = r1 | r2
            L196:
                r2 = 2097152(0x200000, float:2.938736E-39)
                r3 = r0 & r2
                if (r3 == 0) goto L1ad
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetStateMessageProtobufOrBuilder> r3 = r4.getStateMessageBuilder_
                if (r3 != 0) goto L1a3
                com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r3 = r4.getStateMessage_
                goto L1a9
            L1a3:
                com.google.protobuf.a r3 = r3.b()
                com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r3 = (com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf) r3
            L1a9:
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.m(r5, r3)
                r1 = r1 | r2
            L1ad:
                r2 = 4194304(0x400000, float:5.877472E-39)
                r3 = r0 & r2
                if (r3 == 0) goto L1c4
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r3 = r4.errorBuilder_
                if (r3 != 0) goto L1ba
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r3 = r4.error_
                goto L1c0
            L1ba:
                com.google.protobuf.a r3 = r3.b()
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r3 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r3
            L1c0:
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.l(r5, r3)
                r1 = r1 | r2
            L1c4:
                r2 = 8388608(0x800000, float:1.1754944E-38)
                r0 = r0 & r2
                if (r0 == 0) goto L1da
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder> r0 = r4.playerClientParticipantsUpdateMessageBuilder_
                if (r0 != 0) goto L1d0
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r4 = r4.playerClientParticipantsUpdateMessage_
                goto L1d6
            L1d0:
                com.google.protobuf.a r4 = r0.b()
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r4 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf) r4
            L1d6:
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.r(r5, r4)
                r1 = r1 | r2
            L1da:
                int r4 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.b(r5)
                r4 = r4 | r1
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.f(r5, r4)
                return
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder> getClientUpdatesConfigMessageFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder> r0 = r4.clientUpdatesConfigMessageBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = r4.getClientUpdatesConfigMessage()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.clientUpdatesConfigMessageBuilder_ = r0
                r0 = 0
                r4.clientUpdatesConfigMessage_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder> r4 = r4.clientUpdatesConfigMessageBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder> getConnectionStateFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder> r0 = r4.connectionStateBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r1 = r4.getConnectionState()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.connectionStateBuilder_ = r0
                r0 = 0
                r4.connectionState_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder> r4 = r4.connectionStateBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> getContentItemsChangedNotificationMessageFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r0 = r4.contentItemsChangedNotificationMessageBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = r4.getContentItemsChangedNotificationMessage()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.contentItemsChangedNotificationMessageBuilder_ = r0
                r0 = 0
                r4.contentItemsChangedNotificationMessage_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r4 = r4.contentItemsChangedNotificationMessageBuilder_
                return r4
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRMediaRemoteMessageProto.internal_static_MediaRemoteMessageProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> getDeviceInfoMessageFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r4.deviceInfoMessageBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = r4.getDeviceInfoMessage()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.deviceInfoMessageBuilder_ = r0
                r0 = 0
                r4.deviceInfoMessage_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r4 = r4.deviceInfoMessageBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> getErrorFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r4.errorBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = r4.getError()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.errorBuilder_ = r0
                r0 = 0
                r4.error_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r4 = r4.errorBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.GetStateMessageProtobufOrBuilder> getGetStateMessageFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetStateMessageProtobufOrBuilder> r0 = r4.getStateMessageBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r1 = r4.getGetStateMessage()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.getStateMessageBuilder_ = r0
                r0 = 0
                r4.getStateMessage_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetStateMessageProtobufOrBuilder> r4 = r4.getStateMessageBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufOrBuilder> getGetVolumeMessageFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufOrBuilder> r0 = r4.getVolumeMessageBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r1 = r4.getGetVolumeMessage()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.getVolumeMessageBuilder_ = r0
                r0 = 0
                r4.getVolumeMessage_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufOrBuilder> r4 = r4.getVolumeMessageBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobufOrBuilder> getGetVolumeResultMessageFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobufOrBuilder> r0 = r4.getVolumeResultMessageBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r1 = r4.getGetVolumeResultMessage()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.getVolumeResultMessageBuilder_ = r0
                r0 = 0
                r4.getVolumeResultMessage_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobufOrBuilder> r4 = r4.getVolumeResultMessageBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf, com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder> getNotificationMessageFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf, com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder> r0 = r4.notificationMessageBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = r4.getNotificationMessage()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.notificationMessageBuilder_ = r0
                r0 = 0
                r4.notificationMessage_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf, com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder> r4 = r4.notificationMessageBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> getPlaybackQueueRequestFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r0 = r4.playbackQueueRequestBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = r4.getPlaybackQueueRequest()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.playbackQueueRequestBuilder_ = r0
                r0 = 0
                r4.playbackQueueRequest_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r4 = r4.playbackQueueRequestBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder> getPlayerClientParticipantsUpdateMessageFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder> r0 = r4.playerClientParticipantsUpdateMessageBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = r4.getPlayerClientParticipantsUpdateMessage()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.playerClientParticipantsUpdateMessageBuilder_ = r0
                r0 = 0
                r4.playerClientParticipantsUpdateMessage_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder> r4 = r4.playerClientParticipantsUpdateMessageBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> getSendCommandMessageFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r0 = r4.sendCommandMessageBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = r4.getSendCommandMessage()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.sendCommandMessageBuilder_ = r0
                r0 = 0
                r4.sendCommandMessage_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r4 = r4.sendCommandMessageBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder> getSendCommandResultMessageFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder> r0 = r4.sendCommandResultMessageBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = r4.getSendCommandResultMessage()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.sendCommandResultMessageBuilder_ = r0
                r0 = 0
                r4.sendCommandResultMessage_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder> r4 = r4.sendCommandResultMessageBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> getSetDefaultSupportedCommandsMessageFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r0 = r4.setDefaultSupportedCommandsMessageBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = r4.getSetDefaultSupportedCommandsMessage()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.setDefaultSupportedCommandsMessageBuilder_ = r0
                r0 = 0
                r4.setDefaultSupportedCommandsMessage_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r4 = r4.setDefaultSupportedCommandsMessageBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> getSetStateMessageFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r0 = r4.setStateMessageBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = r4.getSetStateMessage()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.setStateMessageBuilder_ = r0
                r0 = 0
                r4.setStateMessage_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r4 = r4.setStateMessageBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder> getSetVolumeMessageFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder> r0 = r4.setVolumeMessageBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r1 = r4.getSetVolumeMessage()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.setVolumeMessageBuilder_ = r0
                r0 = 0
                r4.setVolumeMessage_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder> r4 = r4.setVolumeMessageBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobufOrBuilder> getUpdateContentItemMessageFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobufOrBuilder> r0 = r4.updateContentItemMessageBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r1 = r4.getUpdateContentItemMessage()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.updateContentItemMessageBuilder_ = r0
                r0 = 0
                r4.updateContentItemMessage_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobufOrBuilder> r4 = r4.updateContentItemMessageBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder> getVolumeDidChangeMessageFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder> r0 = r4.volumeDidChangeMessageBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = r4.getVolumeDidChangeMessage()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.volumeDidChangeMessageBuilder_ = r0
                r0 = 0
                r4.volumeDidChangeMessage_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder> r4 = r4.volumeDidChangeMessageBuilder_
                return r4
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.access$000()
                if (r0 == 0) goto L3c
                r1.getSendCommandMessageFieldBuilder()
                r1.getSendCommandResultMessageFieldBuilder()
                r1.getSetStateMessageFieldBuilder()
                r1.getNotificationMessageFieldBuilder()
                r1.getContentItemsChangedNotificationMessageFieldBuilder()
                r1.getDeviceInfoMessageFieldBuilder()
                r1.getClientUpdatesConfigMessageFieldBuilder()
                r1.getPlaybackQueueRequestFieldBuilder()
                r1.getConnectionStateFieldBuilder()
                r1.getGetVolumeMessageFieldBuilder()
                r1.getGetVolumeResultMessageFieldBuilder()
                r1.getSetVolumeMessageFieldBuilder()
                r1.getVolumeDidChangeMessageFieldBuilder()
                r1.getUpdateContentItemMessageFieldBuilder()
                r1.getSetDefaultSupportedCommandsMessageFieldBuilder()
                r1.getGetStateMessageFieldBuilder()
                r1.getErrorFieldBuilder()
                r1.getPlayerClientParticipantsUpdateMessageFieldBuilder()
            L3c:
                return
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r1 = r1.buildPartial()
                boolean r0 = r1.isInitialized()
                if (r0 == 0) goto Lb
                return r1
            Lb:
                com.google.protobuf.K0 r1 = com.google.protobuf.AbstractC4876a.AbstractC0645a.newUninitializedMessageException(r1)
                throw r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf
                r0.<init>(r2)
                int r1 = r2.bitField0_
                if (r1 == 0) goto Lc
                r2.buildPartial0(r0)
            Lc:
                r2.onBuilt()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clear() {
                r4 = this;
                super.clear()
                r0 = 0
                r4.bitField0_ = r0
                r4.type_ = r0
                java.lang.String r1 = ""
                r4.replyIdentifier_ = r1
                r4.authenticationToken_ = r1
                r4.errorCode_ = r0
                r2 = 0
                r4.timestamp_ = r2
                r4.uniqueIdentifier_ = r1
                r0 = 0
                r4.sendCommandMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r1 = r4.sendCommandMessageBuilder_
                if (r1 == 0) goto L21
                r1.f55632a = r0
                r4.sendCommandMessageBuilder_ = r0
            L21:
                r4.sendCommandResultMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder> r1 = r4.sendCommandResultMessageBuilder_
                if (r1 == 0) goto L2b
                r1.f55632a = r0
                r4.sendCommandResultMessageBuilder_ = r0
            L2b:
                r4.setStateMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r1 = r4.setStateMessageBuilder_
                if (r1 == 0) goto L35
                r1.f55632a = r0
                r4.setStateMessageBuilder_ = r0
            L35:
                r4.notificationMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf, com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder> r1 = r4.notificationMessageBuilder_
                if (r1 == 0) goto L3f
                r1.f55632a = r0
                r4.notificationMessageBuilder_ = r0
            L3f:
                r4.contentItemsChangedNotificationMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r1 = r4.contentItemsChangedNotificationMessageBuilder_
                if (r1 == 0) goto L49
                r1.f55632a = r0
                r4.contentItemsChangedNotificationMessageBuilder_ = r0
            L49:
                r4.deviceInfoMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r1 = r4.deviceInfoMessageBuilder_
                if (r1 == 0) goto L53
                r1.f55632a = r0
                r4.deviceInfoMessageBuilder_ = r0
            L53:
                r4.clientUpdatesConfigMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder> r1 = r4.clientUpdatesConfigMessageBuilder_
                if (r1 == 0) goto L5d
                r1.f55632a = r0
                r4.clientUpdatesConfigMessageBuilder_ = r0
            L5d:
                r4.playbackQueueRequest_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r1 = r4.playbackQueueRequestBuilder_
                if (r1 == 0) goto L67
                r1.f55632a = r0
                r4.playbackQueueRequestBuilder_ = r0
            L67:
                r4.connectionState_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder> r1 = r4.connectionStateBuilder_
                if (r1 == 0) goto L71
                r1.f55632a = r0
                r4.connectionStateBuilder_ = r0
            L71:
                r4.getVolumeMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufOrBuilder> r1 = r4.getVolumeMessageBuilder_
                if (r1 == 0) goto L7b
                r1.f55632a = r0
                r4.getVolumeMessageBuilder_ = r0
            L7b:
                r4.getVolumeResultMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobufOrBuilder> r1 = r4.getVolumeResultMessageBuilder_
                if (r1 == 0) goto L85
                r1.f55632a = r0
                r4.getVolumeResultMessageBuilder_ = r0
            L85:
                r4.setVolumeMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder> r1 = r4.setVolumeMessageBuilder_
                if (r1 == 0) goto L8f
                r1.f55632a = r0
                r4.setVolumeMessageBuilder_ = r0
            L8f:
                r4.volumeDidChangeMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder> r1 = r4.volumeDidChangeMessageBuilder_
                if (r1 == 0) goto L99
                r1.f55632a = r0
                r4.volumeDidChangeMessageBuilder_ = r0
            L99:
                r4.updateContentItemMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobufOrBuilder> r1 = r4.updateContentItemMessageBuilder_
                if (r1 == 0) goto La3
                r1.f55632a = r0
                r4.updateContentItemMessageBuilder_ = r0
            La3:
                r4.setDefaultSupportedCommandsMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r1 = r4.setDefaultSupportedCommandsMessageBuilder_
                if (r1 == 0) goto Lad
                r1.f55632a = r0
                r4.setDefaultSupportedCommandsMessageBuilder_ = r0
            Lad:
                r4.getStateMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetStateMessageProtobufOrBuilder> r1 = r4.getStateMessageBuilder_
                if (r1 == 0) goto Lb7
                r1.f55632a = r0
                r4.getStateMessageBuilder_ = r0
            Lb7:
                r4.error_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r1 = r4.errorBuilder_
                if (r1 == 0) goto Lc1
                r1.f55632a = r0
                r4.errorBuilder_ = r0
            Lc1:
                r4.playerClientParticipantsUpdateMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder> r1 = r4.playerClientParticipantsUpdateMessageBuilder_
                if (r1 == 0) goto Lcb
                r1.f55632a = r0
                r4.playerClientParticipantsUpdateMessageBuilder_ = r0
            Lcb:
                return r4
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearAuthenticationToken() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getAuthenticationToken()
                r1.authenticationToken_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearClientUpdatesConfigMessage() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-4097(0xffffffffffffefff, float:NaN))
                r2.bitField0_ = r0
                r0 = 0
                r2.clientUpdatesConfigMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder> r1 = r2.clientUpdatesConfigMessageBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.clientUpdatesConfigMessageBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearConnectionState() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-16385(0xffffffffffffbfff, float:NaN))
                r2.bitField0_ = r0
                r0 = 0
                r2.connectionState_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder> r1 = r2.connectionStateBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.connectionStateBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearContentItemsChangedNotificationMessage() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-1025(0xfffffffffffffbff, float:NaN))
                r2.bitField0_ = r0
                r0 = 0
                r2.contentItemsChangedNotificationMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r1 = r2.contentItemsChangedNotificationMessageBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.contentItemsChangedNotificationMessageBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearDeviceInfoMessage() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-2049(0xfffffffffffff7ff, float:NaN))
                r2.bitField0_ = r0
                r0 = 0
                r2.deviceInfoMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r1 = r2.deviceInfoMessageBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.deviceInfoMessageBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearError() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -4194305(0xffffffffffbfffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.error_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r1 = r2.errorBuilder_
                if (r1 == 0) goto L13
                r1.f55632a = r0
                r2.errorBuilder_ = r0
            L13:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearErrorCode() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r0 = 0
                r1.errorCode_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearGetStateMessage() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -2097153(0xffffffffffdfffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.getStateMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetStateMessageProtobufOrBuilder> r1 = r2.getStateMessageBuilder_
                if (r1 == 0) goto L13
                r1.f55632a = r0
                r2.getStateMessageBuilder_ = r0
            L13:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearGetVolumeMessage() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -32769(0xffffffffffff7fff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.getVolumeMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufOrBuilder> r1 = r2.getVolumeMessageBuilder_
                if (r1 == 0) goto L13
                r1.f55632a = r0
                r2.getVolumeMessageBuilder_ = r0
            L13:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearGetVolumeResultMessage() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -65537(0xfffffffffffeffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.getVolumeResultMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobufOrBuilder> r1 = r2.getVolumeResultMessageBuilder_
                if (r1 == 0) goto L13
                r1.f55632a = r0
                r2.getVolumeResultMessageBuilder_ = r0
            L13:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearNotificationMessage() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-513(0xfffffffffffffdff, float:NaN))
                r2.bitField0_ = r0
                r0 = 0
                r2.notificationMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf, com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder> r1 = r2.notificationMessageBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.notificationMessageBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearPlaybackQueueRequest() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-8193(0xffffffffffffdfff, float:NaN))
                r2.bitField0_ = r0
                r0 = 0
                r2.playbackQueueRequest_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r1 = r2.playbackQueueRequestBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.playbackQueueRequestBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearPlayerClientParticipantsUpdateMessage() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.playerClientParticipantsUpdateMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder> r1 = r2.playerClientParticipantsUpdateMessageBuilder_
                if (r1 == 0) goto L13
                r1.f55632a = r0
                r2.playerClientParticipantsUpdateMessageBuilder_ = r0
            L13:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearReplyIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getReplyIdentifier()
                r1.replyIdentifier_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearSendCommandMessage() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-65)
                r2.bitField0_ = r0
                r0 = 0
                r2.sendCommandMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r1 = r2.sendCommandMessageBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.sendCommandMessageBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearSendCommandResultMessage() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r2.bitField0_ = r0
                r0 = 0
                r2.sendCommandResultMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder> r1 = r2.sendCommandResultMessageBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.sendCommandResultMessageBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearSetDefaultSupportedCommandsMessage() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -1048577(0xffffffffffefffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.setDefaultSupportedCommandsMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r1 = r2.setDefaultSupportedCommandsMessageBuilder_
                if (r1 == 0) goto L13
                r1.f55632a = r0
                r2.setDefaultSupportedCommandsMessageBuilder_ = r0
            L13:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearSetStateMessage() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r2.bitField0_ = r0
                r0 = 0
                r2.setStateMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r1 = r2.setStateMessageBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.setStateMessageBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearSetVolumeMessage() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -131073(0xfffffffffffdffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.setVolumeMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder> r1 = r2.setVolumeMessageBuilder_
                if (r1 == 0) goto L13
                r1.f55632a = r0
                r2.setVolumeMessageBuilder_ = r0
            L13:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearTimestamp() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-17)
                r2.bitField0_ = r0
                r0 = 0
                r2.timestamp_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearType() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r0 = 0
                r1.type_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearUniqueIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getUniqueIdentifier()
                r1.uniqueIdentifier_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-33)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearUpdateContentItemMessage() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -524289(0xfffffffffff7ffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.updateContentItemMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobufOrBuilder> r1 = r2.updateContentItemMessageBuilder_
                if (r1 == 0) goto L13
                r1.f55632a = r0
                r2.updateContentItemMessageBuilder_ = r0
            L13:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clearVolumeDidChangeMessage() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -262145(0xfffffffffffbffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.volumeDidChangeMessage_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder> r1 = r2.volumeDidChangeMessageBuilder_
                if (r1 == 0) goto L13
                r1.f55632a = r0
                r2.volumeDidChangeMessageBuilder_ = r0
            L13:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public java.lang.String getAuthenticationToken() {
                r2 = this;
                java.lang.Object r0 = r2.authenticationToken_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.authenticationToken_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getAuthenticationTokenBytes() {
                r2 = this;
                java.lang.Object r0 = r2.authenticationToken_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.authenticationToken_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf getClientUpdatesConfigMessage() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder> r0 = r1.clientUpdatesConfigMessageBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = r1.clientUpdatesConfigMessage_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder getClientUpdatesConfigMessageBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 4096(0x1000, float:5.74E-42)
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getClientUpdatesConfigMessageFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder getClientUpdatesConfigMessageOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder> r0 = r1.clientUpdatesConfigMessageBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = r1.clientUpdatesConfigMessage_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf getConnectionState() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder> r0 = r1.connectionStateBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r1 = r1.connectionState_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf.Builder getConnectionStateBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 16384(0x4000, float:2.2959E-41)
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getConnectionStateFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder getConnectionStateOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder> r0 = r1.connectionStateBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r1 = r1.connectionState_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf getContentItemsChangedNotificationMessage() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r0 = r1.contentItemsChangedNotificationMessageBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = r1.contentItemsChangedNotificationMessage_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder getContentItemsChangedNotificationMessageBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 1024(0x400, float:1.435E-42)
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getContentItemsChangedNotificationMessageFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder getContentItemsChangedNotificationMessageOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r0 = r1.contentItemsChangedNotificationMessageBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = r1.contentItemsChangedNotificationMessage_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRMediaRemoteMessageProto.internal_static_MediaRemoteMessageProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf getDeviceInfoMessage() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.deviceInfoMessageBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = r1.deviceInfoMessage_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder getDeviceInfoMessageBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 2048(0x800, float:2.87E-42)
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getDeviceInfoMessageFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder getDeviceInfoMessageOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.deviceInfoMessageBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = r1.deviceInfoMessage_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ErrorProtobuf getError() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.errorBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = r1.error_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder getErrorBuilder() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = 4194304(0x400000, float:5.877472E-39)
                r0 = r0 | r1
                r2.bitField0_ = r0
                r2.onChanged()
                com.google.protobuf.C0 r2 = r2.getErrorFieldBuilder()
                com.google.protobuf.a$a r2 = r2.d()
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r2 = (com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder) r2
                return r2
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public int getErrorCode() {
                r0 = this;
                int r0 = r0.errorCode_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder getErrorOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.errorBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = r1.error_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf getGetStateMessage() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetStateMessageProtobufOrBuilder> r0 = r1.getStateMessageBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r1 = r1.getStateMessage_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf.Builder getGetStateMessageBuilder() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = 2097152(0x200000, float:2.938736E-39)
                r0 = r0 | r1
                r2.bitField0_ = r0
                r2.onChanged()
                com.google.protobuf.C0 r2 = r2.getGetStateMessageFieldBuilder()
                com.google.protobuf.a$a r2 = r2.d()
                com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf$Builder r2 = (com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf.Builder) r2
                return r2
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.GetStateMessageProtobufOrBuilder getGetStateMessageOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetStateMessageProtobufOrBuilder> r0 = r1.getStateMessageBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.GetStateMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.GetStateMessageProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r1 = r1.getStateMessage_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf getGetVolumeMessage() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufOrBuilder> r0 = r1.getVolumeMessageBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r1 = r1.getVolumeMessage_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf.Builder getGetVolumeMessageBuilder() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = 32768(0x8000, float:4.5918E-41)
                r0 = r0 | r1
                r2.bitField0_ = r0
                r2.onChanged()
                com.google.protobuf.C0 r2 = r2.getGetVolumeMessageFieldBuilder()
                com.google.protobuf.a$a r2 = r2.d()
                com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf$Builder r2 = (com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf.Builder) r2
                return r2
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufOrBuilder getGetVolumeMessageOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufOrBuilder> r0 = r1.getVolumeMessageBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r1 = r1.getVolumeMessage_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf getGetVolumeResultMessage() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobufOrBuilder> r0 = r1.getVolumeResultMessageBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r1 = r1.getVolumeResultMessage_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf.Builder getGetVolumeResultMessageBuilder() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = 65536(0x10000, float:9.1835E-41)
                r0 = r0 | r1
                r2.bitField0_ = r0
                r2.onChanged()
                com.google.protobuf.C0 r2 = r2.getGetVolumeResultMessageFieldBuilder()
                com.google.protobuf.a$a r2 = r2.d()
                com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf$Builder r2 = (com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf.Builder) r2
                return r2
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobufOrBuilder getGetVolumeResultMessageOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobufOrBuilder> r0 = r1.getVolumeResultMessageBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r1 = r1.getVolumeResultMessage_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf getNotificationMessage() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf, com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder> r0 = r1.notificationMessageBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = r1.notificationMessage_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder getNotificationMessageBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 512(0x200, float:7.17E-43)
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getNotificationMessageFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder getNotificationMessageOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf, com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder> r0 = r1.notificationMessageBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = r1.notificationMessage_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf getPlaybackQueueRequest() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r0 = r1.playbackQueueRequestBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = r1.playbackQueueRequest_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder getPlaybackQueueRequestBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 8192(0x2000, float:1.148E-41)
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getPlaybackQueueRequestFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder getPlaybackQueueRequestOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r0 = r1.playbackQueueRequestBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = r1.playbackQueueRequest_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf getPlayerClientParticipantsUpdateMessage() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder> r0 = r1.playerClientParticipantsUpdateMessageBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = r1.playerClientParticipantsUpdateMessage_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder getPlayerClientParticipantsUpdateMessageBuilder() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = 8388608(0x800000, float:1.1754944E-38)
                r0 = r0 | r1
                r2.bitField0_ = r0
                r2.onChanged()
                com.google.protobuf.C0 r2 = r2.getPlayerClientParticipantsUpdateMessageFieldBuilder()
                com.google.protobuf.a$a r2 = r2.d()
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r2 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder) r2
                return r2
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder getPlayerClientParticipantsUpdateMessageOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder> r0 = r1.playerClientParticipantsUpdateMessageBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = r1.playerClientParticipantsUpdateMessage_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public java.lang.String getReplyIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.replyIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.replyIdentifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getReplyIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.replyIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.replyIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf getSendCommandMessage() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r0 = r1.sendCommandMessageBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = r1.sendCommandMessage_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.Builder getSendCommandMessageBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 64
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getSendCommandMessageFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder getSendCommandMessageOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r0 = r1.sendCommandMessageBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = r1.sendCommandMessage_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf getSendCommandResultMessage() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder> r0 = r1.sendCommandResultMessageBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = r1.sendCommandResultMessage_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder getSendCommandResultMessageBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 128(0x80, float:1.8E-43)
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getSendCommandResultMessageFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder getSendCommandResultMessageOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder> r0 = r1.sendCommandResultMessageBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = r1.sendCommandResultMessage_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf getSetDefaultSupportedCommandsMessage() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r0 = r1.setDefaultSupportedCommandsMessageBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = r1.setDefaultSupportedCommandsMessage_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder getSetDefaultSupportedCommandsMessageBuilder() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = 1048576(0x100000, float:1.469368E-39)
                r0 = r0 | r1
                r2.bitField0_ = r0
                r2.onChanged()
                com.google.protobuf.C0 r2 = r2.getSetDefaultSupportedCommandsMessageFieldBuilder()
                com.google.protobuf.a$a r2 = r2.d()
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r2 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder) r2
                return r2
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder getSetDefaultSupportedCommandsMessageOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r0 = r1.setDefaultSupportedCommandsMessageBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = r1.setDefaultSupportedCommandsMessage_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf getSetStateMessage() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r0 = r1.setStateMessageBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = r1.setStateMessage_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder getSetStateMessageBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 256(0x100, float:3.59E-43)
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getSetStateMessageFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder getSetStateMessageOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r0 = r1.setStateMessageBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = r1.setStateMessage_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf getSetVolumeMessage() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder> r0 = r1.setVolumeMessageBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r1 = r1.setVolumeMessage_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf.Builder getSetVolumeMessageBuilder() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = 131072(0x20000, float:1.83671E-40)
                r0 = r0 | r1
                r2.bitField0_ = r0
                r2.onChanged()
                com.google.protobuf.C0 r2 = r2.getSetVolumeMessageFieldBuilder()
                com.google.protobuf.a$a r2 = r2.d()
                com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf$Builder r2 = (com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf.Builder) r2
                return r2
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder getSetVolumeMessageOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder> r0 = r1.setVolumeMessageBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r1 = r1.setVolumeMessage_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public long getTimestamp() {
                r2 = this;
                long r0 = r2.timestamp_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageType getType() {
                r0 = this;
                int r0 = r0.type_
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageType.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageType.MediaRemoteMessageType_Unknown
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public java.lang.String getUniqueIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.uniqueIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.uniqueIdentifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getUniqueIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.uniqueIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.uniqueIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf getUpdateContentItemMessage() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobufOrBuilder> r0 = r1.updateContentItemMessageBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r1 = r1.updateContentItemMessage_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf.Builder getUpdateContentItemMessageBuilder() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = 524288(0x80000, float:7.34684E-40)
                r0 = r0 | r1
                r2.bitField0_ = r0
                r2.onChanged()
                com.google.protobuf.C0 r2 = r2.getUpdateContentItemMessageFieldBuilder()
                com.google.protobuf.a$a r2 = r2.d()
                com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf$Builder r2 = (com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf.Builder) r2
                return r2
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobufOrBuilder getUpdateContentItemMessageOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobufOrBuilder> r0 = r1.updateContentItemMessageBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r1 = r1.updateContentItemMessage_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf getVolumeDidChangeMessage() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder> r0 = r1.volumeDidChangeMessageBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = r1.volumeDidChangeMessage_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder getVolumeDidChangeMessageBuilder() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = 262144(0x40000, float:3.67342E-40)
                r0 = r0 | r1
                r2.bitField0_ = r0
                r2.onChanged()
                com.google.protobuf.C0 r2 = r2.getVolumeDidChangeMessageFieldBuilder()
                com.google.protobuf.a$a r2 = r2.d()
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r2 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder) r2
                return r2
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder getVolumeDidChangeMessageOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder> r0 = r1.volumeDidChangeMessageBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = r1.volumeDidChangeMessage_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasAuthenticationToken() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasClientUpdatesConfigMessage() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 4096(0x1000, float:5.74E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasConnectionState() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasContentItemsChangedNotificationMessage() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 1024(0x400, float:1.435E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasDeviceInfoMessage() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 2048(0x800, float:2.87E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasError() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 4194304(0x400000, float:5.877472E-39)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasErrorCode() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 8
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasGetStateMessage() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 2097152(0x200000, float:2.938736E-39)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasGetVolumeMessage() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 32768(0x8000, float:4.5918E-41)
                r1 = r1 & r0
                if (r1 == 0) goto La
                r1 = 1
                return r1
            La:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasGetVolumeResultMessage() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 65536(0x10000, float:9.1835E-41)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasNotificationMessage() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 512(0x200, float:7.17E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasPlaybackQueueRequest() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 8192(0x2000, float:1.148E-41)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasPlayerClientParticipantsUpdateMessage() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 8388608(0x800000, float:1.1754944E-38)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasReplyIdentifier() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 2
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasSendCommandMessage() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 64
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasSendCommandResultMessage() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasSetDefaultSupportedCommandsMessage() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 1048576(0x100000, float:1.469368E-39)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasSetStateMessage() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasSetVolumeMessage() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 131072(0x20000, float:1.83671E-40)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasTimestamp() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 16
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasType() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 1
                r1 = r1 & r0
                if (r1 == 0) goto L7
                return r0
            L7:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasUniqueIdentifier() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 32
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasUpdateContentItemMessage() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 524288(0x80000, float:7.34684E-40)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasVolumeDidChangeMessage() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 262144(0x40000, float:3.67342E-40)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRMediaRemoteMessageProto.internal_static_MediaRemoteMessageProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r2 = this;
                boolean r0 = r2.hasSendCommandMessage()
                r1 = 0
                if (r0 == 0) goto L12
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r0 = r2.getSendCommandMessage()
                boolean r0 = r0.isInitialized()
                if (r0 != 0) goto L12
                return r1
            L12:
                boolean r0 = r2.hasSendCommandResultMessage()
                if (r0 == 0) goto L23
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = r2.getSendCommandResultMessage()
                boolean r0 = r0.isInitialized()
                if (r0 != 0) goto L23
                return r1
            L23:
                boolean r0 = r2.hasSetStateMessage()
                if (r0 == 0) goto L34
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r2.getSetStateMessage()
                boolean r0 = r0.isInitialized()
                if (r0 != 0) goto L34
                return r1
            L34:
                boolean r0 = r2.hasSetDefaultSupportedCommandsMessage()
                if (r0 == 0) goto L45
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r2 = r2.getSetDefaultSupportedCommandsMessage()
                boolean r2 = r2.isInitialized()
                if (r2 != 0) goto L45
                return r1
            L45:
                r2 = 1
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeClientUpdatesConfigMessage(com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder> r0 = r2.clientUpdatesConfigMessageBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 4096(0x1000, float:5.74E-42)
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = r2.clientUpdatesConfigMessage_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder r0 = r2.getClientUpdatesConfigMessageBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.clientUpdatesConfigMessage_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 4096(0x1000, float:5.74E-42)
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeConnectionState(com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder> r0 = r2.connectionStateBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r0 = r2.connectionState_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf$Builder r0 = r2.getConnectionStateBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.connectionState_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 16384(0x4000, float:2.2959E-41)
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeContentItemsChangedNotificationMessage(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r0 = r2.contentItemsChangedNotificationMessageBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 1024(0x400, float:1.435E-42)
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r2.contentItemsChangedNotificationMessage_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r2.getContentItemsChangedNotificationMessageBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.contentItemsChangedNotificationMessage_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 1024(0x400, float:1.435E-42)
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeDeviceInfoMessage(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r2.deviceInfoMessageBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 2048(0x800, float:2.87E-42)
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = r2.deviceInfoMessage_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder r0 = r2.getDeviceInfoMessageBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.deviceInfoMessage_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 2048(0x800, float:2.87E-42)
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeError(com.apple.android.music.remoteclient.generated.ErrorProtobuf r4) {
                r3 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r3.errorBuilder_
                r1 = 4194304(0x400000, float:5.877472E-39)
                if (r0 != 0) goto L20
                int r0 = r3.bitField0_
                r0 = r0 & r1
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = r3.error_
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r2 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.getDefaultInstance()
                if (r0 == r2) goto L1d
                com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder r0 = r3.getErrorBuilder()
                r0.mergeFrom(r4)
                goto L23
            L1d:
                r3.error_ = r4
                goto L23
            L20:
                r0.g(r4)
            L23:
                int r4 = r3.bitField0_
                r4 = r4 | r1
                r3.bitField0_ = r4
                r3.onChanged()
                return r3
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r3) {
                r2 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.getDefaultInstance()
                if (r3 != r0) goto L7
                return r2
            L7:
                boolean r0 = r3.hasType()
                if (r0 == 0) goto L14
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r0 = r3.getType()
                r2.setType(r0)
            L14:
                boolean r0 = r3.hasReplyIdentifier()
                if (r0 == 0) goto L29
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.c(r3)
                r2.replyIdentifier_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 2
                r2.bitField0_ = r0
                r2.onChanged()
            L29:
                boolean r0 = r3.hasAuthenticationToken()
                if (r0 == 0) goto L3e
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.a(r3)
                r2.authenticationToken_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 4
                r2.bitField0_ = r0
                r2.onChanged()
            L3e:
                boolean r0 = r3.hasErrorCode()
                if (r0 == 0) goto L4b
                int r0 = r3.getErrorCode()
                r2.setErrorCode(r0)
            L4b:
                boolean r0 = r3.hasTimestamp()
                if (r0 == 0) goto L58
                long r0 = r3.getTimestamp()
                r2.setTimestamp(r0)
            L58:
                boolean r0 = r3.hasUniqueIdentifier()
                if (r0 == 0) goto L6d
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.d(r3)
                r2.uniqueIdentifier_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 32
                r2.bitField0_ = r0
                r2.onChanged()
            L6d:
                boolean r0 = r3.hasSendCommandMessage()
                if (r0 == 0) goto L7a
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r0 = r3.getSendCommandMessage()
                r2.mergeSendCommandMessage(r0)
            L7a:
                boolean r0 = r3.hasSendCommandResultMessage()
                if (r0 == 0) goto L87
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = r3.getSendCommandResultMessage()
                r2.mergeSendCommandResultMessage(r0)
            L87:
                boolean r0 = r3.hasSetStateMessage()
                if (r0 == 0) goto L94
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r3.getSetStateMessage()
                r2.mergeSetStateMessage(r0)
            L94:
                boolean r0 = r3.hasNotificationMessage()
                if (r0 == 0) goto La1
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = r3.getNotificationMessage()
                r2.mergeNotificationMessage(r0)
            La1:
                boolean r0 = r3.hasContentItemsChangedNotificationMessage()
                if (r0 == 0) goto Lae
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r3.getContentItemsChangedNotificationMessage()
                r2.mergeContentItemsChangedNotificationMessage(r0)
            Lae:
                boolean r0 = r3.hasDeviceInfoMessage()
                if (r0 == 0) goto Lbb
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = r3.getDeviceInfoMessage()
                r2.mergeDeviceInfoMessage(r0)
            Lbb:
                boolean r0 = r3.hasClientUpdatesConfigMessage()
                if (r0 == 0) goto Lc8
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = r3.getClientUpdatesConfigMessage()
                r2.mergeClientUpdatesConfigMessage(r0)
            Lc8:
                boolean r0 = r3.hasPlaybackQueueRequest()
                if (r0 == 0) goto Ld5
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = r3.getPlaybackQueueRequest()
                r2.mergePlaybackQueueRequest(r0)
            Ld5:
                boolean r0 = r3.hasConnectionState()
                if (r0 == 0) goto Le2
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r0 = r3.getConnectionState()
                r2.mergeConnectionState(r0)
            Le2:
                boolean r0 = r3.hasGetVolumeMessage()
                if (r0 == 0) goto Lef
                com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r0 = r3.getGetVolumeMessage()
                r2.mergeGetVolumeMessage(r0)
            Lef:
                boolean r0 = r3.hasGetVolumeResultMessage()
                if (r0 == 0) goto Lfc
                com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r0 = r3.getGetVolumeResultMessage()
                r2.mergeGetVolumeResultMessage(r0)
            Lfc:
                boolean r0 = r3.hasSetVolumeMessage()
                if (r0 == 0) goto L109
                com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r0 = r3.getSetVolumeMessage()
                r2.mergeSetVolumeMessage(r0)
            L109:
                boolean r0 = r3.hasVolumeDidChangeMessage()
                if (r0 == 0) goto L116
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = r3.getVolumeDidChangeMessage()
                r2.mergeVolumeDidChangeMessage(r0)
            L116:
                boolean r0 = r3.hasUpdateContentItemMessage()
                if (r0 == 0) goto L123
                com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r0 = r3.getUpdateContentItemMessage()
                r2.mergeUpdateContentItemMessage(r0)
            L123:
                boolean r0 = r3.hasSetDefaultSupportedCommandsMessage()
                if (r0 == 0) goto L130
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r3.getSetDefaultSupportedCommandsMessage()
                r2.mergeSetDefaultSupportedCommandsMessage(r0)
            L130:
                boolean r0 = r3.hasGetStateMessage()
                if (r0 == 0) goto L13d
                com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r0 = r3.getGetStateMessage()
                r2.mergeGetStateMessage(r0)
            L13d:
                boolean r0 = r3.hasError()
                if (r0 == 0) goto L14a
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = r3.getError()
                r2.mergeError(r0)
            L14a:
                boolean r0 = r3.hasPlayerClientParticipantsUpdateMessage()
                if (r0 == 0) goto L157
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = r3.getPlayerClientParticipantsUpdateMessage()
                r2.mergePlayerClientParticipantsUpdateMessage(r0)
            L157:
                com.google.protobuf.M0 r3 = r3.getUnknownFields()
                r2.mergeUnknownFields(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r2 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r2
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r5, com.google.protobuf.C4919x r6) throws java.io.IOException {
                r4 = this;
                r6.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L1de
                int r1 = r5.F()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 1
                switch(r1) {
                    case 0: goto L14;
                    case 8: goto L1bd;
                    case 18: goto L1af;
                    case 26: goto L1a1;
                    case 32: goto L193;
                    case 40: goto L185;
                    case 50: goto L172;
                    case 58: goto L15f;
                    case 66: goto L14b;
                    case 74: goto L138;
                    case 130: goto L125;
                    case 138: goto L112;
                    case 162: goto Lff;
                    case 170: goto Lec;
                    case 298: goto Ld9;
                    case 338: goto Lc6;
                    case 426: goto Lb1;
                    case 434: goto L9d;
                    case 442: goto L89;
                    case 450: goto L75;
                    case 482: goto L62;
                    case 602: goto L4f;
                    case 682: goto L42;
                    case 746: goto L2f;
                    case 826: goto L1c;
                    default: goto Le;
                }     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
            Le:
                boolean r1 = super.parseUnknownField(r5, r6, r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                if (r1 != 0) goto L4
            L14:
                r0 = r2
                goto L4
            L16:
                r5 = move-exception
                goto L1da
            L19:
                r5 = move-exception
                goto L1d5
            L1c:
                com.google.protobuf.C0 r1 = r4.getPlayerClientParticipantsUpdateMessageFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 8388608(0x800000, float:1.1754944E-38)
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L2f:
                com.google.protobuf.C0 r1 = r4.getErrorFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 4194304(0x400000, float:5.877472E-39)
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L42:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.uniqueIdentifier_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 32
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L4f:
                com.google.protobuf.C0 r1 = r4.getSetDefaultSupportedCommandsMessageFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 1048576(0x100000, float:1.469368E-39)
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L62:
                com.google.protobuf.C0 r1 = r4.getUpdateContentItemMessageFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 524288(0x80000, float:7.34684E-40)
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L75:
                com.google.protobuf.C0 r1 = r4.getVolumeDidChangeMessageFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 262144(0x40000, float:3.67342E-40)
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L89:
                com.google.protobuf.C0 r1 = r4.getSetVolumeMessageFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 131072(0x20000, float:1.83671E-40)
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L9d:
                com.google.protobuf.C0 r1 = r4.getGetVolumeResultMessageFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 65536(0x10000, float:9.1835E-41)
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lb1:
                com.google.protobuf.C0 r1 = r4.getGetVolumeMessageFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 32768(0x8000, float:4.5918E-41)
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lc6:
                com.google.protobuf.C0 r1 = r4.getConnectionStateFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Ld9:
                com.google.protobuf.C0 r1 = r4.getPlaybackQueueRequestFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 8192(0x2000, float:1.148E-41)
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lec:
                com.google.protobuf.C0 r1 = r4.getClientUpdatesConfigMessageFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 4096(0x1000, float:5.74E-42)
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lff:
                com.google.protobuf.C0 r1 = r4.getDeviceInfoMessageFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 2048(0x800, float:2.87E-42)
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L112:
                com.google.protobuf.C0 r1 = r4.getContentItemsChangedNotificationMessageFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L125:
                com.google.protobuf.C0 r1 = r4.getNotificationMessageFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 512(0x200, float:7.17E-43)
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L138:
                com.google.protobuf.C0 r1 = r4.getSetStateMessageFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 256(0x100, float:3.59E-43)
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L14b:
                com.google.protobuf.C0 r1 = r4.getGetStateMessageFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 2097152(0x200000, float:2.938736E-39)
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L15f:
                com.google.protobuf.C0 r1 = r4.getSendCommandResultMessageFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 128(0x80, float:1.8E-43)
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L172:
                com.google.protobuf.C0 r1 = r4.getSendCommandMessageFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r5.w(r1, r6)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 64
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L185:
                long r1 = r5.H()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.timestamp_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 16
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L193:
                int r1 = r5.G()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.errorCode_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 8
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L1a1:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.authenticationToken_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 4
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L1af:
                com.google.protobuf.h$h r1 = r5.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.replyIdentifier_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L1bd:
                int r1 = r5.o()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r3 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageType.forNumber(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                if (r3 != 0) goto L1cc
                r4.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L1cc:
                r4.type_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r4.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | r2
                r4.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L1d5:
                java.io.IOException r5 = r5.i()     // Catch: java.lang.Throwable -> L16
                throw r5     // Catch: java.lang.Throwable -> L16
            L1da:
                r4.onChanged()
                throw r5
            L1de:
                r4.onChanged()
                return r4
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeGetStateMessage(com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r4) {
                r3 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetStateMessageProtobufOrBuilder> r0 = r3.getStateMessageBuilder_
                r1 = 2097152(0x200000, float:2.938736E-39)
                if (r0 != 0) goto L20
                int r0 = r3.bitField0_
                r0 = r0 & r1
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r0 = r3.getStateMessage_
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r2 = com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf.getDefaultInstance()
                if (r0 == r2) goto L1d
                com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf$Builder r0 = r3.getGetStateMessageBuilder()
                r0.mergeFrom(r4)
                goto L23
            L1d:
                r3.getStateMessage_ = r4
                goto L23
            L20:
                r0.g(r4)
            L23:
                int r4 = r3.bitField0_
                r4 = r4 | r1
                r3.bitField0_ = r4
                r3.onChanged()
                return r3
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeGetVolumeMessage(com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r4) {
                r3 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufOrBuilder> r0 = r3.getVolumeMessageBuilder_
                r1 = 32768(0x8000, float:4.5918E-41)
                if (r0 != 0) goto L21
                int r0 = r3.bitField0_
                r0 = r0 & r1
                if (r0 == 0) goto L1e
                com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r0 = r3.getVolumeMessage_
                if (r0 == 0) goto L1e
                com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r2 = com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf.getDefaultInstance()
                if (r0 == r2) goto L1e
                com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf$Builder r0 = r3.getGetVolumeMessageBuilder()
                r0.mergeFrom(r4)
                goto L24
            L1e:
                r3.getVolumeMessage_ = r4
                goto L24
            L21:
                r0.g(r4)
            L24:
                int r4 = r3.bitField0_
                r4 = r4 | r1
                r3.bitField0_ = r4
                r3.onChanged()
                return r3
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeGetVolumeResultMessage(com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r4) {
                r3 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobufOrBuilder> r0 = r3.getVolumeResultMessageBuilder_
                r1 = 65536(0x10000, float:9.1835E-41)
                if (r0 != 0) goto L20
                int r0 = r3.bitField0_
                r0 = r0 & r1
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r0 = r3.getVolumeResultMessage_
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r2 = com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf.getDefaultInstance()
                if (r0 == r2) goto L1d
                com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf$Builder r0 = r3.getGetVolumeResultMessageBuilder()
                r0.mergeFrom(r4)
                goto L23
            L1d:
                r3.getVolumeResultMessage_ = r4
                goto L23
            L20:
                r0.g(r4)
            L23:
                int r4 = r3.bitField0_
                r4 = r4 | r1
                r3.bitField0_ = r4
                r3.onChanged()
                return r3
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeNotificationMessage(com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf, com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder> r0 = r2.notificationMessageBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 512(0x200, float:7.17E-43)
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = r2.notificationMessage_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder r0 = r2.getNotificationMessageBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.notificationMessage_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 512(0x200, float:7.17E-43)
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergePlaybackQueueRequest(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r0 = r2.playbackQueueRequestBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 8192(0x2000, float:1.148E-41)
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = r2.playbackQueueRequest_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder r0 = r2.getPlaybackQueueRequestBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.playbackQueueRequest_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 8192(0x2000, float:1.148E-41)
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergePlayerClientParticipantsUpdateMessage(com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r4) {
                r3 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder> r0 = r3.playerClientParticipantsUpdateMessageBuilder_
                r1 = 8388608(0x800000, float:1.1754944E-38)
                if (r0 != 0) goto L20
                int r0 = r3.bitField0_
                r0 = r0 & r1
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = r3.playerClientParticipantsUpdateMessage_
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r2 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.getDefaultInstance()
                if (r0 == r2) goto L1d
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder r0 = r3.getPlayerClientParticipantsUpdateMessageBuilder()
                r0.mergeFrom(r4)
                goto L23
            L1d:
                r3.playerClientParticipantsUpdateMessage_ = r4
                goto L23
            L20:
                r0.g(r4)
            L23:
                int r4 = r3.bitField0_
                r4 = r4 | r1
                r3.bitField0_ = r4
                r3.onChanged()
                return r3
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeSendCommandMessage(com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r0 = r2.sendCommandMessageBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 64
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r0 = r2.sendCommandMessage_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder r0 = r2.getSendCommandMessageBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.sendCommandMessage_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 64
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeSendCommandResultMessage(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder> r0 = r2.sendCommandResultMessageBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = r2.sendCommandResultMessage_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder r0 = r2.getSendCommandResultMessageBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.sendCommandResultMessage_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 128(0x80, float:1.8E-43)
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeSetDefaultSupportedCommandsMessage(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r4) {
                r3 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r0 = r3.setDefaultSupportedCommandsMessageBuilder_
                r1 = 1048576(0x100000, float:1.469368E-39)
                if (r0 != 0) goto L20
                int r0 = r3.bitField0_
                r0 = r0 & r1
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r3.setDefaultSupportedCommandsMessage_
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r2 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.getDefaultInstance()
                if (r0 == r2) goto L1d
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r3.getSetDefaultSupportedCommandsMessageBuilder()
                r0.mergeFrom(r4)
                goto L23
            L1d:
                r3.setDefaultSupportedCommandsMessage_ = r4
                goto L23
            L20:
                r0.g(r4)
            L23:
                int r4 = r3.bitField0_
                r4 = r4 | r1
                r3.bitField0_ = r4
                r3.onChanged()
                return r3
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeSetStateMessage(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r0 = r2.setStateMessageBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r2.setStateMessage_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder r0 = r2.getSetStateMessageBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.setStateMessage_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 256(0x100, float:3.59E-43)
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeSetVolumeMessage(com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r4) {
                r3 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder> r0 = r3.setVolumeMessageBuilder_
                r1 = 131072(0x20000, float:1.83671E-40)
                if (r0 != 0) goto L20
                int r0 = r3.bitField0_
                r0 = r0 & r1
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r0 = r3.setVolumeMessage_
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r2 = com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf.getDefaultInstance()
                if (r0 == r2) goto L1d
                com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf$Builder r0 = r3.getSetVolumeMessageBuilder()
                r0.mergeFrom(r4)
                goto L23
            L1d:
                r3.setVolumeMessage_ = r4
                goto L23
            L20:
                r0.g(r4)
            L23:
                int r4 = r3.bitField0_
                r4 = r4 | r1
                r3.bitField0_ = r4
                r3.onChanged()
                return r3
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeUpdateContentItemMessage(com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r4) {
                r3 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobufOrBuilder> r0 = r3.updateContentItemMessageBuilder_
                r1 = 524288(0x80000, float:7.34684E-40)
                if (r0 != 0) goto L20
                int r0 = r3.bitField0_
                r0 = r0 & r1
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r0 = r3.updateContentItemMessage_
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r2 = com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf.getDefaultInstance()
                if (r0 == r2) goto L1d
                com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf$Builder r0 = r3.getUpdateContentItemMessageBuilder()
                r0.mergeFrom(r4)
                goto L23
            L1d:
                r3.updateContentItemMessage_ = r4
                goto L23
            L20:
                r0.g(r4)
            L23:
                int r4 = r3.bitField0_
                r4 = r4 | r1
                r3.bitField0_ = r4
                r3.onChanged()
                return r3
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder mergeVolumeDidChangeMessage(com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r4) {
                r3 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder> r0 = r3.volumeDidChangeMessageBuilder_
                r1 = 262144(0x40000, float:3.67342E-40)
                if (r0 != 0) goto L20
                int r0 = r3.bitField0_
                r0 = r0 & r1
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = r3.volumeDidChangeMessage_
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r2 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.getDefaultInstance()
                if (r0 == r2) goto L1d
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder r0 = r3.getVolumeDidChangeMessageBuilder()
                r0.mergeFrom(r4)
                goto L23
            L1d:
                r3.volumeDidChangeMessage_ = r4
                goto L23
            L20:
                r0.g(r4)
            L23:
                int r4 = r3.bitField0_
                r4 = r4 | r1
                r3.bitField0_ = r4
                r3.onChanged()
                return r3
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setAuthenticationToken(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.authenticationToken_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setAuthenticationTokenBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.authenticationToken_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setClientUpdatesConfigMessage(com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder> r0 = r1.clientUpdatesConfigMessageBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r2 = r2.build()
                r1.clientUpdatesConfigMessage_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 4096(0x1000, float:5.74E-42)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setClientUpdatesConfigMessage(com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf$Builder, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder> r0 = r1.clientUpdatesConfigMessageBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.clientUpdatesConfigMessage_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 4096(0x1000, float:5.74E-42)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setConnectionState(com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder> r0 = r1.connectionStateBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r2 = r2.build()
                r1.connectionState_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 16384(0x4000, float:2.2959E-41)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setConnectionState(com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder> r0 = r1.connectionStateBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.connectionState_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 16384(0x4000, float:2.2959E-41)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setContentItemsChangedNotificationMessage(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r0 = r1.contentItemsChangedNotificationMessageBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r2 = r2.build()
                r1.contentItemsChangedNotificationMessage_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 1024(0x400, float:1.435E-42)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setContentItemsChangedNotificationMessage(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder> r0 = r1.contentItemsChangedNotificationMessageBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.contentItemsChangedNotificationMessage_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 1024(0x400, float:1.435E-42)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setDeviceInfoMessage(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.deviceInfoMessageBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2 = r2.build()
                r1.deviceInfoMessage_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 2048(0x800, float:2.87E-42)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setDeviceInfoMessage(com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder> r0 = r1.deviceInfoMessageBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.deviceInfoMessage_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 2048(0x800, float:2.87E-42)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setError(com.apple.android.music.remoteclient.generated.ErrorProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.errorBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r2 = r2.build()
                r1.error_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.ErrorProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r0 = 4194304(0x400000, float:5.877472E-39)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setError(com.apple.android.music.remoteclient.generated.ErrorProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ErrorProtobuf, com.apple.android.music.remoteclient.generated.ErrorProtobuf$Builder, com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder> r0 = r1.errorBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.error_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r0 = 4194304(0x400000, float:5.877472E-39)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setErrorCode(int r1) {
                r0 = this;
                r0.errorCode_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setGetStateMessage(com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetStateMessageProtobufOrBuilder> r0 = r1.getStateMessageBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r2 = r2.build()
                r1.getStateMessage_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r0 = 2097152(0x200000, float:2.938736E-39)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setGetStateMessage(com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetStateMessageProtobufOrBuilder> r0 = r1.getStateMessageBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.getStateMessage_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r0 = 2097152(0x200000, float:2.938736E-39)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setGetVolumeMessage(com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufOrBuilder> r0 = r1.getVolumeMessageBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r2 = r2.build()
                r1.getVolumeMessage_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r0 = 32768(0x8000, float:4.5918E-41)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setGetVolumeMessage(com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufOrBuilder> r0 = r1.getVolumeMessageBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.getVolumeMessage_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r0 = 32768(0x8000, float:4.5918E-41)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setGetVolumeResultMessage(com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobufOrBuilder> r0 = r1.getVolumeResultMessageBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r2 = r2.build()
                r1.getVolumeResultMessage_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r0 = 65536(0x10000, float:9.1835E-41)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setGetVolumeResultMessage(com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobufOrBuilder> r0 = r1.getVolumeResultMessageBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.getVolumeResultMessage_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r0 = 65536(0x10000, float:9.1835E-41)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setNotificationMessage(com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf, com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder> r0 = r1.notificationMessageBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r2 = r2.build()
                r1.notificationMessage_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 512(0x200, float:7.17E-43)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setNotificationMessage(com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf, com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder> r0 = r1.notificationMessageBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.notificationMessage_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 512(0x200, float:7.17E-43)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setPlaybackQueueRequest(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r0 = r1.playbackQueueRequestBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r2 = r2.build()
                r1.playbackQueueRequest_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 8192(0x2000, float:1.148E-41)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setPlaybackQueueRequest(com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder> r0 = r1.playbackQueueRequestBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.playbackQueueRequest_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 8192(0x2000, float:1.148E-41)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setPlayerClientParticipantsUpdateMessage(com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder> r0 = r1.playerClientParticipantsUpdateMessageBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r2 = r2.build()
                r1.playerClientParticipantsUpdateMessage_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r0 = 8388608(0x800000, float:1.1754944E-38)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setPlayerClientParticipantsUpdateMessage(com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder> r0 = r1.playerClientParticipantsUpdateMessageBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.playerClientParticipantsUpdateMessage_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r0 = 8388608(0x800000, float:1.1754944E-38)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setReplyIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.replyIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setReplyIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.replyIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setSendCommandMessage(com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r0 = r1.sendCommandMessageBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r2 = r2.build()
                r1.sendCommandMessage_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 64
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setSendCommandMessage(com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder> r0 = r1.sendCommandMessageBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.sendCommandMessage_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 64
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setSendCommandResultMessage(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder> r0 = r1.sendCommandResultMessageBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r2 = r2.build()
                r1.sendCommandResultMessage_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 128(0x80, float:1.8E-43)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setSendCommandResultMessage(com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder> r0 = r1.sendCommandResultMessageBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.sendCommandResultMessage_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 128(0x80, float:1.8E-43)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setSetDefaultSupportedCommandsMessage(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r0 = r1.setDefaultSupportedCommandsMessageBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r2 = r2.build()
                r1.setDefaultSupportedCommandsMessage_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r0 = 1048576(0x100000, float:1.469368E-39)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setSetDefaultSupportedCommandsMessage(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r0 = r1.setDefaultSupportedCommandsMessageBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.setDefaultSupportedCommandsMessage_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r0 = 1048576(0x100000, float:1.469368E-39)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setSetStateMessage(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r0 = r1.setStateMessageBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r2 = r2.build()
                r1.setStateMessage_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 256(0x100, float:3.59E-43)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setSetStateMessage(com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder> r0 = r1.setStateMessageBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.setStateMessage_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 256(0x100, float:3.59E-43)
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setSetVolumeMessage(com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder> r0 = r1.setVolumeMessageBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r2 = r2.build()
                r1.setVolumeMessage_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r0 = 131072(0x20000, float:1.83671E-40)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setSetVolumeMessage(com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder> r0 = r1.setVolumeMessageBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.setVolumeMessage_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r0 = 131072(0x20000, float:1.83671E-40)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setTimestamp(long r1) {
                r0 = this;
                r0.timestamp_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setType(com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.type_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setUniqueIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.uniqueIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setUniqueIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.uniqueIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setUpdateContentItemMessage(com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobufOrBuilder> r0 = r1.updateContentItemMessageBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r2 = r2.build()
                r1.updateContentItemMessage_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r0 = 524288(0x80000, float:7.34684E-40)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setUpdateContentItemMessage(com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobufOrBuilder> r0 = r1.updateContentItemMessageBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.updateContentItemMessage_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r0 = 524288(0x80000, float:7.34684E-40)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setVolumeDidChangeMessage(com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder> r0 = r1.volumeDidChangeMessageBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r2 = r2.build()
                r1.volumeDidChangeMessage_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r0 = 262144(0x40000, float:3.67342E-40)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder setVolumeDidChangeMessage(com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf$Builder, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder> r0 = r1.volumeDidChangeMessageBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.volumeDidChangeMessage_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r0 = 262144(0x40000, float:3.67342E-40)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.PARSER = r0
            return
    }

    private MediaRemoteMessageProtobuf() {
            r4 = this;
            r4.<init>()
            r0 = 0
            r4.type_ = r0
            java.lang.String r1 = ""
            r4.replyIdentifier_ = r1
            r4.authenticationToken_ = r1
            r4.errorCode_ = r0
            r2 = 0
            r4.timestamp_ = r2
            r4.uniqueIdentifier_ = r1
            r2 = -1
            r4.memoizedIsInitialized = r2
            r4.type_ = r0
            r4.replyIdentifier_ = r1
            r4.authenticationToken_ = r1
            r4.uniqueIdentifier_ = r1
            return
    }

    public /* synthetic */ MediaRemoteMessageProtobuf(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private MediaRemoteMessageProtobuf(com.google.protobuf.I.b<?> r4) {
            r3 = this;
            r3.<init>(r4)
            r4 = 0
            r3.type_ = r4
            java.lang.String r0 = ""
            r3.replyIdentifier_ = r0
            r3.authenticationToken_ = r0
            r3.errorCode_ = r4
            r1 = 0
            r3.timestamp_ = r1
            r3.uniqueIdentifier_ = r0
            r4 = -1
            r3.memoizedIsInitialized = r4
            return
    }

    public static /* bridge */ /* synthetic */ void A(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, java.lang.Object r1) {
            r0.uniqueIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void B(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r1) {
            r0.updateContentItemMessage_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void C(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1) {
            r0.volumeDidChangeMessage_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object a(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0) {
            java.lang.Object r0 = r0.authenticationToken_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ int b(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0) {
            java.lang.Object r0 = r0.replyIdentifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object d(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0) {
            java.lang.Object r0 = r0.uniqueIdentifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ void e(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, java.lang.Object r1) {
            r0.authenticationToken_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1) {
            r0.clientUpdatesConfigMessage_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRMediaRemoteMessageProto.internal_static_MediaRemoteMessageProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r1) {
            r0.connectionState_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1) {
            r0.contentItemsChangedNotificationMessage_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void j(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1) {
            r0.deviceInfoMessage_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void k(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, int r1) {
            r0.errorCode_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void l(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, com.apple.android.music.remoteclient.generated.ErrorProtobuf r1) {
            r0.error_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void m(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r1) {
            r0.getStateMessage_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void n(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r1) {
            r0.getVolumeMessage_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r1) {
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static /* bridge */ /* synthetic */ void o(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r1) {
            r0.getVolumeResultMessage_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void p(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1) {
            r0.notificationMessage_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r1 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.PARSER
            return r0
    }

    public static /* bridge */ /* synthetic */ void q(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1) {
            r0.playbackQueueRequest_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void r(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1) {
            r0.playerClientParticipantsUpdateMessage_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void s(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, java.lang.Object r1) {
            r0.replyIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void t(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1) {
            r0.sendCommandMessage_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void u(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1) {
            r0.sendCommandResultMessage_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void v(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1) {
            r0.setDefaultSupportedCommandsMessage_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void w(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1) {
            r0.setStateMessage_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void x(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r1) {
            r0.setVolumeMessage_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void y(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, long r1) {
            r0.timestamp_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void z(com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0, int r1) {
            r0.type_ = r1
            return
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf
            if (r1 != 0) goto Ld
            boolean r6 = super.equals(r7)
            return r6
        Ld:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r7 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r7
            boolean r1 = r6.hasType()
            boolean r2 = r7.hasType()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r6.hasType()
            if (r1 == 0) goto L28
            int r1 = r6.type_
            int r2 = r7.type_
            if (r1 == r2) goto L28
            return r3
        L28:
            boolean r1 = r6.hasReplyIdentifier()
            boolean r2 = r7.hasReplyIdentifier()
            if (r1 == r2) goto L33
            return r3
        L33:
            boolean r1 = r6.hasReplyIdentifier()
            if (r1 == 0) goto L48
            java.lang.String r1 = r6.getReplyIdentifier()
            java.lang.String r2 = r7.getReplyIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L48
            return r3
        L48:
            boolean r1 = r6.hasAuthenticationToken()
            boolean r2 = r7.hasAuthenticationToken()
            if (r1 == r2) goto L53
            return r3
        L53:
            boolean r1 = r6.hasAuthenticationToken()
            if (r1 == 0) goto L68
            java.lang.String r1 = r6.getAuthenticationToken()
            java.lang.String r2 = r7.getAuthenticationToken()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L68
            return r3
        L68:
            boolean r1 = r6.hasErrorCode()
            boolean r2 = r7.hasErrorCode()
            if (r1 == r2) goto L73
            return r3
        L73:
            boolean r1 = r6.hasErrorCode()
            if (r1 == 0) goto L84
            int r1 = r6.getErrorCode()
            int r2 = r7.getErrorCode()
            if (r1 == r2) goto L84
            return r3
        L84:
            boolean r1 = r6.hasTimestamp()
            boolean r2 = r7.hasTimestamp()
            if (r1 == r2) goto L8f
            return r3
        L8f:
            boolean r1 = r6.hasTimestamp()
            if (r1 == 0) goto La2
            long r1 = r6.getTimestamp()
            long r4 = r7.getTimestamp()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto La2
            return r3
        La2:
            boolean r1 = r6.hasUniqueIdentifier()
            boolean r2 = r7.hasUniqueIdentifier()
            if (r1 == r2) goto Lad
            return r3
        Lad:
            boolean r1 = r6.hasUniqueIdentifier()
            if (r1 == 0) goto Lc2
            java.lang.String r1 = r6.getUniqueIdentifier()
            java.lang.String r2 = r7.getUniqueIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lc2
            return r3
        Lc2:
            boolean r1 = r6.hasSendCommandMessage()
            boolean r2 = r7.hasSendCommandMessage()
            if (r1 == r2) goto Lcd
            return r3
        Lcd:
            boolean r1 = r6.hasSendCommandMessage()
            if (r1 == 0) goto Le2
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = r6.getSendCommandMessage()
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r2 = r7.getSendCommandMessage()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Le2
            return r3
        Le2:
            boolean r1 = r6.hasSendCommandResultMessage()
            boolean r2 = r7.hasSendCommandResultMessage()
            if (r1 == r2) goto Led
            return r3
        Led:
            boolean r1 = r6.hasSendCommandResultMessage()
            if (r1 == 0) goto L102
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = r6.getSendCommandResultMessage()
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r2 = r7.getSendCommandResultMessage()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L102
            return r3
        L102:
            boolean r1 = r6.hasSetStateMessage()
            boolean r2 = r7.hasSetStateMessage()
            if (r1 == r2) goto L10d
            return r3
        L10d:
            boolean r1 = r6.hasSetStateMessage()
            if (r1 == 0) goto L122
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = r6.getSetStateMessage()
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r2 = r7.getSetStateMessage()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L122
            return r3
        L122:
            boolean r1 = r6.hasNotificationMessage()
            boolean r2 = r7.hasNotificationMessage()
            if (r1 == r2) goto L12d
            return r3
        L12d:
            boolean r1 = r6.hasNotificationMessage()
            if (r1 == 0) goto L142
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = r6.getNotificationMessage()
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r2 = r7.getNotificationMessage()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L142
            return r3
        L142:
            boolean r1 = r6.hasContentItemsChangedNotificationMessage()
            boolean r2 = r7.hasContentItemsChangedNotificationMessage()
            if (r1 == r2) goto L14d
            return r3
        L14d:
            boolean r1 = r6.hasContentItemsChangedNotificationMessage()
            if (r1 == 0) goto L162
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = r6.getContentItemsChangedNotificationMessage()
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r2 = r7.getContentItemsChangedNotificationMessage()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L162
            return r3
        L162:
            boolean r1 = r6.hasDeviceInfoMessage()
            boolean r2 = r7.hasDeviceInfoMessage()
            if (r1 == r2) goto L16d
            return r3
        L16d:
            boolean r1 = r6.hasDeviceInfoMessage()
            if (r1 == 0) goto L182
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = r6.getDeviceInfoMessage()
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2 = r7.getDeviceInfoMessage()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L182
            return r3
        L182:
            boolean r1 = r6.hasClientUpdatesConfigMessage()
            boolean r2 = r7.hasClientUpdatesConfigMessage()
            if (r1 == r2) goto L18d
            return r3
        L18d:
            boolean r1 = r6.hasClientUpdatesConfigMessage()
            if (r1 == 0) goto L1a2
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = r6.getClientUpdatesConfigMessage()
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r2 = r7.getClientUpdatesConfigMessage()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1a2
            return r3
        L1a2:
            boolean r1 = r6.hasPlaybackQueueRequest()
            boolean r2 = r7.hasPlaybackQueueRequest()
            if (r1 == r2) goto L1ad
            return r3
        L1ad:
            boolean r1 = r6.hasPlaybackQueueRequest()
            if (r1 == 0) goto L1c2
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = r6.getPlaybackQueueRequest()
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r2 = r7.getPlaybackQueueRequest()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1c2
            return r3
        L1c2:
            boolean r1 = r6.hasConnectionState()
            boolean r2 = r7.hasConnectionState()
            if (r1 == r2) goto L1cd
            return r3
        L1cd:
            boolean r1 = r6.hasConnectionState()
            if (r1 == 0) goto L1e2
            com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r1 = r6.getConnectionState()
            com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r2 = r7.getConnectionState()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1e2
            return r3
        L1e2:
            boolean r1 = r6.hasGetVolumeMessage()
            boolean r2 = r7.hasGetVolumeMessage()
            if (r1 == r2) goto L1ed
            return r3
        L1ed:
            boolean r1 = r6.hasGetVolumeMessage()
            if (r1 == 0) goto L202
            com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r1 = r6.getGetVolumeMessage()
            com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r2 = r7.getGetVolumeMessage()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L202
            return r3
        L202:
            boolean r1 = r6.hasGetVolumeResultMessage()
            boolean r2 = r7.hasGetVolumeResultMessage()
            if (r1 == r2) goto L20d
            return r3
        L20d:
            boolean r1 = r6.hasGetVolumeResultMessage()
            if (r1 == 0) goto L222
            com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r1 = r6.getGetVolumeResultMessage()
            com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r2 = r7.getGetVolumeResultMessage()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L222
            return r3
        L222:
            boolean r1 = r6.hasSetVolumeMessage()
            boolean r2 = r7.hasSetVolumeMessage()
            if (r1 == r2) goto L22d
            return r3
        L22d:
            boolean r1 = r6.hasSetVolumeMessage()
            if (r1 == 0) goto L242
            com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r1 = r6.getSetVolumeMessage()
            com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r2 = r7.getSetVolumeMessage()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L242
            return r3
        L242:
            boolean r1 = r6.hasVolumeDidChangeMessage()
            boolean r2 = r7.hasVolumeDidChangeMessage()
            if (r1 == r2) goto L24d
            return r3
        L24d:
            boolean r1 = r6.hasVolumeDidChangeMessage()
            if (r1 == 0) goto L262
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = r6.getVolumeDidChangeMessage()
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r2 = r7.getVolumeDidChangeMessage()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L262
            return r3
        L262:
            boolean r1 = r6.hasUpdateContentItemMessage()
            boolean r2 = r7.hasUpdateContentItemMessage()
            if (r1 == r2) goto L26d
            return r3
        L26d:
            boolean r1 = r6.hasUpdateContentItemMessage()
            if (r1 == 0) goto L282
            com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r1 = r6.getUpdateContentItemMessage()
            com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r2 = r7.getUpdateContentItemMessage()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L282
            return r3
        L282:
            boolean r1 = r6.hasSetDefaultSupportedCommandsMessage()
            boolean r2 = r7.hasSetDefaultSupportedCommandsMessage()
            if (r1 == r2) goto L28d
            return r3
        L28d:
            boolean r1 = r6.hasSetDefaultSupportedCommandsMessage()
            if (r1 == 0) goto L2a2
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = r6.getSetDefaultSupportedCommandsMessage()
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r2 = r7.getSetDefaultSupportedCommandsMessage()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L2a2
            return r3
        L2a2:
            boolean r1 = r6.hasGetStateMessage()
            boolean r2 = r7.hasGetStateMessage()
            if (r1 == r2) goto L2ad
            return r3
        L2ad:
            boolean r1 = r6.hasGetStateMessage()
            if (r1 == 0) goto L2c2
            com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r1 = r6.getGetStateMessage()
            com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r2 = r7.getGetStateMessage()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L2c2
            return r3
        L2c2:
            boolean r1 = r6.hasError()
            boolean r2 = r7.hasError()
            if (r1 == r2) goto L2cd
            return r3
        L2cd:
            boolean r1 = r6.hasError()
            if (r1 == 0) goto L2e2
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = r6.getError()
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r2 = r7.getError()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L2e2
            return r3
        L2e2:
            boolean r1 = r6.hasPlayerClientParticipantsUpdateMessage()
            boolean r2 = r7.hasPlayerClientParticipantsUpdateMessage()
            if (r1 == r2) goto L2ed
            return r3
        L2ed:
            boolean r1 = r6.hasPlayerClientParticipantsUpdateMessage()
            if (r1 == 0) goto L302
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = r6.getPlayerClientParticipantsUpdateMessage()
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r2 = r7.getPlayerClientParticipantsUpdateMessage()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L302
            return r3
        L302:
            com.google.protobuf.M0 r6 = r6.getUnknownFields()
            com.google.protobuf.M0 r7 = r7.getUnknownFields()
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L311
            return r3
        L311:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public java.lang.String getAuthenticationToken() {
            r2 = this;
            java.lang.Object r0 = r2.authenticationToken_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.authenticationToken_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getAuthenticationTokenBytes() {
            r2 = this;
            java.lang.Object r0 = r2.authenticationToken_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.authenticationToken_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf getClientUpdatesConfigMessage() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = r0.clientUpdatesConfigMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder getClientUpdatesConfigMessageOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = r0.clientUpdatesConfigMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r0 = com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf getConnectionState() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r0 = r0.connectionState_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder getConnectionStateOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r0 = r0.connectionState_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf getContentItemsChangedNotificationMessage() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r0.contentItemsChangedNotificationMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder getContentItemsChangedNotificationMessageOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r0.contentItemsChangedNotificationMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf getDeviceInfoMessage() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = r0.deviceInfoMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder getDeviceInfoMessageOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = r0.deviceInfoMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ErrorProtobuf getError() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = r0.error_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public int getErrorCode() {
            r0 = this;
            int r0 = r0.errorCode_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder getErrorOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = r0.error_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r0 = com.apple.android.music.remoteclient.generated.ErrorProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf getGetStateMessage() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r0 = r0.getStateMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.GetStateMessageProtobufOrBuilder getGetStateMessageOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r0 = r0.getStateMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf getGetVolumeMessage() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r0 = r0.getVolumeMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufOrBuilder getGetVolumeMessageOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r0 = r0.getVolumeMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf getGetVolumeResultMessage() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r0 = r0.getVolumeResultMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobufOrBuilder getGetVolumeResultMessageOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r0 = r0.getVolumeResultMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf getNotificationMessage() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = r0.notificationMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder getNotificationMessageOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = r0.notificationMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf getPlaybackQueueRequest() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = r0.playbackQueueRequest_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder getPlaybackQueueRequestOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = r0.playbackQueueRequest_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf getPlayerClientParticipantsUpdateMessage() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = r0.playerClientParticipantsUpdateMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder getPlayerClientParticipantsUpdateMessageOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = r0.playerClientParticipantsUpdateMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public java.lang.String getReplyIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.replyIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.replyIdentifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getReplyIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.replyIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.replyIdentifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf getSendCommandMessage() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r0 = r0.sendCommandMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder getSendCommandMessageOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r0 = r0.sendCommandMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf getSendCommandResultMessage() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = r0.sendCommandResultMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder getSendCommandResultMessageOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = r0.sendCommandResultMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
            r6 = this;
            int r0 = r6.memoizedSize
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r6.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto L13
            int r0 = r6.type_
            int r0 = com.google.protobuf.AbstractC4896k.f(r1, r0)
            goto L14
        L13:
            r0 = 0
        L14:
            int r1 = r6.bitField0_
            r2 = 2
            r1 = r1 & r2
            if (r1 == 0) goto L21
            java.lang.Object r1 = r6.replyIdentifier_
            int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
            int r0 = r0 + r1
        L21:
            int r1 = r6.bitField0_
            r2 = 4
            r1 = r1 & r2
            if (r1 == 0) goto L2f
            r1 = 3
            java.lang.Object r3 = r6.authenticationToken_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r3)
            int r0 = r0 + r1
        L2f:
            int r1 = r6.bitField0_
            r3 = 8
            r1 = r1 & r3
            if (r1 == 0) goto L3d
            int r1 = r6.errorCode_
            int r1 = com.google.protobuf.AbstractC4896k.r(r2, r1)
            int r0 = r0 + r1
        L3d:
            int r1 = r6.bitField0_
            r2 = 16
            r1 = r1 & r2
            if (r1 == 0) goto L4c
            r1 = 5
            long r4 = r6.timestamp_
            int r1 = com.google.protobuf.AbstractC4896k.t(r1, r4)
            int r0 = r0 + r1
        L4c:
            int r1 = r6.bitField0_
            r1 = r1 & 64
            if (r1 == 0) goto L5c
            r1 = 6
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r4 = r6.getSendCommandMessage()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r4)
            int r0 = r0 + r1
        L5c:
            int r1 = r6.bitField0_
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L6c
            r1 = 7
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r4 = r6.getSendCommandResultMessage()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r4)
            int r0 = r0 + r1
        L6c:
            int r1 = r6.bitField0_
            r4 = 2097152(0x200000, float:2.938736E-39)
            r1 = r1 & r4
            if (r1 == 0) goto L7c
            com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r1 = r6.getGetStateMessage()
            int r1 = com.google.protobuf.AbstractC4896k.o(r3, r1)
            int r0 = r0 + r1
        L7c:
            int r1 = r6.bitField0_
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L8d
            r1 = 9
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r3 = r6.getSetStateMessage()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r3)
            int r0 = r0 + r1
        L8d:
            int r1 = r6.bitField0_
            r1 = r1 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L9c
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = r6.getNotificationMessage()
            int r1 = com.google.protobuf.AbstractC4896k.o(r2, r1)
            int r0 = r0 + r1
        L9c:
            int r1 = r6.bitField0_
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto Lad
            r1 = 17
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r2 = r6.getContentItemsChangedNotificationMessage()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        Lad:
            int r1 = r6.bitField0_
            r1 = r1 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto Lbe
            r1 = 20
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r2 = r6.getDeviceInfoMessage()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        Lbe:
            int r1 = r6.bitField0_
            r1 = r1 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto Lcf
            r1 = 21
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r2 = r6.getClientUpdatesConfigMessage()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        Lcf:
            int r1 = r6.bitField0_
            r1 = r1 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto Le0
            r1 = 37
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r2 = r6.getPlaybackQueueRequest()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        Le0:
            int r1 = r6.bitField0_
            r1 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto Lf1
            r1 = 42
            com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r2 = r6.getConnectionState()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        Lf1:
            int r1 = r6.bitField0_
            r2 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r2
            if (r1 == 0) goto L104
            r1 = 53
            com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r2 = r6.getGetVolumeMessage()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        L104:
            int r1 = r6.bitField0_
            r2 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r2
            if (r1 == 0) goto L116
            r1 = 54
            com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r2 = r6.getGetVolumeResultMessage()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        L116:
            int r1 = r6.bitField0_
            r2 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r2
            if (r1 == 0) goto L128
            r1 = 55
            com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r2 = r6.getSetVolumeMessage()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        L128:
            int r1 = r6.bitField0_
            r2 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r2
            if (r1 == 0) goto L13a
            r1 = 56
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r2 = r6.getVolumeDidChangeMessage()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        L13a:
            int r1 = r6.bitField0_
            r2 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r2
            if (r1 == 0) goto L14c
            r1 = 60
            com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r2 = r6.getUpdateContentItemMessage()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        L14c:
            int r1 = r6.bitField0_
            r2 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r2
            if (r1 == 0) goto L15e
            r1 = 75
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r2 = r6.getSetDefaultSupportedCommandsMessage()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        L15e:
            int r1 = r6.bitField0_
            r1 = r1 & 32
            if (r1 == 0) goto L16d
            r1 = 85
            java.lang.Object r2 = r6.uniqueIdentifier_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r2)
            int r0 = r0 + r1
        L16d:
            int r1 = r6.bitField0_
            r2 = 4194304(0x400000, float:5.877472E-39)
            r1 = r1 & r2
            if (r1 == 0) goto L17f
            r1 = 93
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r2 = r6.getError()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        L17f:
            int r1 = r6.bitField0_
            r2 = 8388608(0x800000, float:1.1754944E-38)
            r1 = r1 & r2
            if (r1 == 0) goto L191
            r1 = 103(0x67, float:1.44E-43)
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r2 = r6.getPlayerClientParticipantsUpdateMessage()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        L191:
            com.google.protobuf.M0 r1 = r6.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r6.memoizedSize = r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf getSetDefaultSupportedCommandsMessage() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r0.setDefaultSupportedCommandsMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder getSetDefaultSupportedCommandsMessageOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r0.setDefaultSupportedCommandsMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf getSetStateMessage() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r0.setStateMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder getSetStateMessageOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r0.setStateMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf getSetVolumeMessage() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r0 = r0.setVolumeMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder getSetVolumeMessageOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r0 = r0.setVolumeMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public long getTimestamp() {
            r2 = this;
            long r0 = r2.timestamp_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.MediaRemoteMessageType getType() {
            r0 = this;
            int r0 = r0.type_
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageType.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageType.MediaRemoteMessageType_Unknown
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public java.lang.String getUniqueIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.uniqueIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.uniqueIdentifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getUniqueIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.uniqueIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.uniqueIdentifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf getUpdateContentItemMessage() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r0 = r0.updateContentItemMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobufOrBuilder getUpdateContentItemMessageOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r0 = r0.updateContentItemMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf getVolumeDidChangeMessage() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = r0.volumeDidChangeMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder getVolumeDidChangeMessageOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = r0.volumeDidChangeMessage_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasAuthenticationToken() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 4
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasClientUpdatesConfigMessage() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasConnectionState() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasContentItemsChangedNotificationMessage() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasDeviceInfoMessage() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasError() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 4194304(0x400000, float:5.877472E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasErrorCode() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasGetStateMessage() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 2097152(0x200000, float:2.938736E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasGetVolumeMessage() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasGetVolumeResultMessage() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasNotificationMessage() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasPlaybackQueueRequest() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasPlayerClientParticipantsUpdateMessage() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 8388608(0x800000, float:1.1754944E-38)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasReplyIdentifier() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 2
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasSendCommandMessage() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 64
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasSendCommandResultMessage() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasSetDefaultSupportedCommandsMessage() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasSetStateMessage() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasSetVolumeMessage() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasTimestamp() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasType() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 1
            r1 = r1 & r0
            if (r1 == 0) goto L7
            return r0
        L7:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasUniqueIdentifier() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasUpdateContentItemMessage() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasVolumeDidChangeMessage() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
            r5 = this;
            int r0 = r5.memoizedHashCode
            if (r0 == 0) goto L5
            return r0
        L5:
            com.google.protobuf.q$b r0 = getDescriptor()
            int r0 = r0.hashCode()
            int r0 = r0 + 779
            boolean r1 = r5.hasType()
            r2 = 53
            if (r1 == 0) goto L21
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r5.type_
            int r0 = r0 + r1
        L21:
            boolean r1 = r5.hasReplyIdentifier()
            if (r1 == 0) goto L37
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getReplyIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L37:
            boolean r1 = r5.hasAuthenticationToken()
            if (r1 == 0) goto L4d
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getAuthenticationToken()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L4d:
            boolean r1 = r5.hasErrorCode()
            if (r1 == 0) goto L5f
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r5.getErrorCode()
            int r0 = r0 + r1
        L5f:
            boolean r1 = r5.hasTimestamp()
            if (r1 == 0) goto L75
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            long r3 = r5.getTimestamp()
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        L75:
            boolean r1 = r5.hasUniqueIdentifier()
            if (r1 == 0) goto L8c
            r1 = 37
            r3 = 85
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r5.getUniqueIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L8c:
            boolean r1 = r5.hasSendCommandMessage()
            if (r1 == 0) goto La2
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r1 = r5.getSendCommandMessage()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        La2:
            boolean r1 = r5.hasSendCommandResultMessage()
            if (r1 == 0) goto Lb8
            r1 = 37
            r3 = 7
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r1 = r5.getSendCommandResultMessage()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Lb8:
            boolean r1 = r5.hasSetStateMessage()
            if (r1 == 0) goto Lcf
            r1 = 37
            r3 = 9
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = r5.getSetStateMessage()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Lcf:
            boolean r1 = r5.hasNotificationMessage()
            if (r1 == 0) goto Le6
            r1 = 37
            r3 = 16
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r1 = r5.getNotificationMessage()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Le6:
            boolean r1 = r5.hasContentItemsChangedNotificationMessage()
            if (r1 == 0) goto Lfd
            r1 = 37
            r3 = 17
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = r5.getContentItemsChangedNotificationMessage()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Lfd:
            boolean r1 = r5.hasDeviceInfoMessage()
            if (r1 == 0) goto L114
            r1 = 37
            r3 = 20
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = r5.getDeviceInfoMessage()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L114:
            boolean r1 = r5.hasClientUpdatesConfigMessage()
            if (r1 == 0) goto L12b
            r1 = 37
            r3 = 21
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = r5.getClientUpdatesConfigMessage()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L12b:
            boolean r1 = r5.hasPlaybackQueueRequest()
            if (r1 == 0) goto L142
            r1 = 37
            r3 = 37
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = r5.getPlaybackQueueRequest()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L142:
            boolean r1 = r5.hasConnectionState()
            if (r1 == 0) goto L159
            r1 = 37
            r3 = 42
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r1 = r5.getConnectionState()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L159:
            boolean r1 = r5.hasGetVolumeMessage()
            if (r1 == 0) goto L16e
            r1 = 37
            int r0 = H4.b.a(r0, r1, r2, r2)
            com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r1 = r5.getGetVolumeMessage()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L16e:
            boolean r1 = r5.hasGetVolumeResultMessage()
            if (r1 == 0) goto L185
            r1 = 37
            r3 = 54
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r1 = r5.getGetVolumeResultMessage()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L185:
            boolean r1 = r5.hasSetVolumeMessage()
            if (r1 == 0) goto L19c
            r1 = 37
            r3 = 55
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r1 = r5.getSetVolumeMessage()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L19c:
            boolean r1 = r5.hasVolumeDidChangeMessage()
            if (r1 == 0) goto L1b3
            r1 = 37
            r3 = 56
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = r5.getVolumeDidChangeMessage()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L1b3:
            boolean r1 = r5.hasUpdateContentItemMessage()
            if (r1 == 0) goto L1ca
            r1 = 37
            r3 = 60
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r1 = r5.getUpdateContentItemMessage()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L1ca:
            boolean r1 = r5.hasSetDefaultSupportedCommandsMessage()
            if (r1 == 0) goto L1e1
            r1 = 37
            r3 = 75
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = r5.getSetDefaultSupportedCommandsMessage()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L1e1:
            boolean r1 = r5.hasGetStateMessage()
            if (r1 == 0) goto L1f8
            r1 = 37
            r3 = 8
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r1 = r5.getGetStateMessage()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L1f8:
            boolean r1 = r5.hasError()
            if (r1 == 0) goto L20f
            r1 = 37
            r3 = 93
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = r5.getError()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L20f:
            boolean r1 = r5.hasPlayerClientParticipantsUpdateMessage()
            if (r1 == 0) goto L226
            r1 = 37
            r3 = 103(0x67, float:1.44E-43)
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = r5.getPlayerClientParticipantsUpdateMessage()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L226:
            int r0 = r0 * 29
            com.google.protobuf.M0 r1 = r5.getUnknownFields()
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            r5.memoizedHashCode = r1
            return r1
    }

    @Override // com.google.protobuf.I
    public com.google.protobuf.I.f internalGetFieldAccessorTable() {
            r2 = this;
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRMediaRemoteMessageProto.internal_static_MediaRemoteMessageProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder.class
            r2.c(r0, r1)
            return r2
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
            r3 = this;
            byte r0 = r3.memoizedIsInitialized
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            r2 = 0
            if (r0 != 0) goto La
            return r2
        La:
            boolean r0 = r3.hasSendCommandMessage()
            if (r0 == 0) goto L1d
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r0 = r3.getSendCommandMessage()
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L1d
            r3.memoizedIsInitialized = r2
            return r2
        L1d:
            boolean r0 = r3.hasSendCommandResultMessage()
            if (r0 == 0) goto L30
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r0 = r3.getSendCommandResultMessage()
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L30
            r3.memoizedIsInitialized = r2
            return r2
        L30:
            boolean r0 = r3.hasSetStateMessage()
            if (r0 == 0) goto L43
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r3.getSetStateMessage()
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L43
            r3.memoizedIsInitialized = r2
            return r2
        L43:
            boolean r0 = r3.hasSetDefaultSupportedCommandsMessage()
            if (r0 == 0) goto L56
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r0 = r3.getSetDefaultSupportedCommandsMessage()
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L56
            r3.memoizedIsInitialized = r2
            return r2
        L56:
            r3.memoizedIsInitialized = r1
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = new com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r6) throws java.io.IOException {
            r5 = this;
            int r0 = r5.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            int r0 = r5.type_
            r6.H(r1, r0)
        Lb:
            int r0 = r5.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            java.lang.Object r0 = r5.replyIdentifier_
            com.google.protobuf.I.writeString(r6, r1, r0)
        L16:
            int r0 = r5.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L22
            r0 = 3
            java.lang.Object r2 = r5.authenticationToken_
            com.google.protobuf.I.writeString(r6, r0, r2)
        L22:
            int r0 = r5.bitField0_
            r2 = 8
            r0 = r0 & r2
            if (r0 == 0) goto L2e
            int r0 = r5.errorCode_
            r6.R(r1, r0)
        L2e:
            int r0 = r5.bitField0_
            r1 = 16
            r0 = r0 & r1
            if (r0 == 0) goto L3b
            r0 = 5
            long r3 = r5.timestamp_
            r6.T(r0, r3)
        L3b:
            int r0 = r5.bitField0_
            r0 = r0 & 64
            if (r0 == 0) goto L49
            r0 = 6
            com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf r3 = r5.getSendCommandMessage()
            r6.J(r0, r3)
        L49:
            int r0 = r5.bitField0_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L57
            r0 = 7
            com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf r3 = r5.getSendCommandResultMessage()
            r6.J(r0, r3)
        L57:
            int r0 = r5.bitField0_
            r3 = 2097152(0x200000, float:2.938736E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L65
            com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf r0 = r5.getGetStateMessage()
            r6.J(r2, r0)
        L65:
            int r0 = r5.bitField0_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L74
            r0 = 9
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r2 = r5.getSetStateMessage()
            r6.J(r0, r2)
        L74:
            int r0 = r5.bitField0_
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L81
            com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf r0 = r5.getNotificationMessage()
            r6.J(r1, r0)
        L81:
            int r0 = r5.bitField0_
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L90
            r0 = 17
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = r5.getContentItemsChangedNotificationMessage()
            r6.J(r0, r1)
        L90:
            int r0 = r5.bitField0_
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L9f
            r0 = 20
            com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf r1 = r5.getDeviceInfoMessage()
            r6.J(r0, r1)
        L9f:
            int r0 = r5.bitField0_
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto Lae
            r0 = 21
            com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf r1 = r5.getClientUpdatesConfigMessage()
            r6.J(r0, r1)
        Lae:
            int r0 = r5.bitField0_
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto Lbd
            r0 = 37
            com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf r1 = r5.getPlaybackQueueRequest()
            r6.J(r0, r1)
        Lbd:
            int r0 = r5.bitField0_
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto Lcc
            r0 = 42
            com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf r1 = r5.getConnectionState()
            r6.J(r0, r1)
        Lcc:
            int r0 = r5.bitField0_
            r1 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r1
            if (r0 == 0) goto Ldd
            r0 = 53
            com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf r1 = r5.getGetVolumeMessage()
            r6.J(r0, r1)
        Ldd:
            int r0 = r5.bitField0_
            r1 = 65536(0x10000, float:9.1835E-41)
            r0 = r0 & r1
            if (r0 == 0) goto Led
            r0 = 54
            com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf r1 = r5.getGetVolumeResultMessage()
            r6.J(r0, r1)
        Led:
            int r0 = r5.bitField0_
            r1 = 131072(0x20000, float:1.83671E-40)
            r0 = r0 & r1
            if (r0 == 0) goto Lfd
            r0 = 55
            com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf r1 = r5.getSetVolumeMessage()
            r6.J(r0, r1)
        Lfd:
            int r0 = r5.bitField0_
            r1 = 262144(0x40000, float:3.67342E-40)
            r0 = r0 & r1
            if (r0 == 0) goto L10d
            r0 = 56
            com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf r1 = r5.getVolumeDidChangeMessage()
            r6.J(r0, r1)
        L10d:
            int r0 = r5.bitField0_
            r1 = 524288(0x80000, float:7.34684E-40)
            r0 = r0 & r1
            if (r0 == 0) goto L11d
            r0 = 60
            com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf r1 = r5.getUpdateContentItemMessage()
            r6.J(r0, r1)
        L11d:
            int r0 = r5.bitField0_
            r1 = 1048576(0x100000, float:1.469368E-39)
            r0 = r0 & r1
            if (r0 == 0) goto L12d
            r0 = 75
            com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf r1 = r5.getSetDefaultSupportedCommandsMessage()
            r6.J(r0, r1)
        L12d:
            int r0 = r5.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L13a
            r0 = 85
            java.lang.Object r1 = r5.uniqueIdentifier_
            com.google.protobuf.I.writeString(r6, r0, r1)
        L13a:
            int r0 = r5.bitField0_
            r1 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r1
            if (r0 == 0) goto L14a
            r0 = 93
            com.apple.android.music.remoteclient.generated.ErrorProtobuf r1 = r5.getError()
            r6.J(r0, r1)
        L14a:
            int r0 = r5.bitField0_
            r1 = 8388608(0x800000, float:1.1754944E-38)
            r0 = r0 & r1
            if (r0 == 0) goto L15a
            r0 = 103(0x67, float:1.44E-43)
            com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf r1 = r5.getPlayerClientParticipantsUpdateMessage()
            r6.J(r0, r1)
        L15a:
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            r5.writeTo(r6)
            return
    }
}
