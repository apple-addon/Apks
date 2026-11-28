package com.apple.android.music.remoteclient.generated;

import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17934C0;
import com.google.protobuf.C17949K;
import com.google.protobuf.C17950K0;
import com.google.protobuf.C17951L;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18021x;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MediaRemoteMessageProtobuf extends AbstractC17945I implements MediaRemoteMessageProtobufOrBuilder {
    public static final int AUTHENTICATIONTOKEN_FIELD_NUMBER = 3;
    public static final int CLIENTUPDATESCONFIGMESSAGE_FIELD_NUMBER = 21;
    public static final int CONNECTIONSTATE_FIELD_NUMBER = 42;
    public static final int CONTENTITEMSCHANGEDNOTIFICATIONMESSAGE_FIELD_NUMBER = 17;
    public static final int DEVICEINFOMESSAGE_FIELD_NUMBER = 20;
    public static final int ERRORCODE_FIELD_NUMBER = 4;
    public static final int ERROR_FIELD_NUMBER = 93;
    public static final int GETSTATEMESSAGE_FIELD_NUMBER = 8;
    public static final int GETVOLUMEMESSAGE_FIELD_NUMBER = 53;
    public static final int GETVOLUMERESULTMESSAGE_FIELD_NUMBER = 54;
    public static final int NOTIFICATIONMESSAGE_FIELD_NUMBER = 16;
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
    private volatile Object authenticationToken_;
    private int bitField0_;
    private ClientUpdatesConfigurationProtobuf clientUpdatesConfigMessage_;
    private SetConnectionStateMessageProtobuf connectionState_;
    private PlaybackQueueProtobuf contentItemsChangedNotificationMessage_;
    private DeviceInfoMessageProtobuf deviceInfoMessage_;
    private int errorCode_;
    private ErrorProtobuf error_;
    private GetStateMessageProtobuf getStateMessage_;
    private GetVolumeMessageProtobuf getVolumeMessage_;
    private GetVolumeResultMessageProtobuf getVolumeResultMessage_;
    private byte memoizedIsInitialized;
    private NotificationMessageProtobuf notificationMessage_;
    private PlaybackQueueRequestProtobuf playbackQueueRequest_;
    private PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessage_;
    private volatile Object replyIdentifier_;
    private SendCommandMessageProtobuf sendCommandMessage_;
    private SendCommandResultMessageProtobuf sendCommandResultMessage_;
    private SetStateMessageProtobuf setDefaultSupportedCommandsMessage_;
    private SetStateMessageProtobuf setStateMessage_;
    private SetVolumeMessageProtobuf setVolumeMessage_;
    private long timestamp_;
    private int type_;
    private volatile Object uniqueIdentifier_;
    private UpdateContentItemMessageProtobuf updateContentItemMessage_;
    private VolumeDidChangeMessageProtobuf volumeDidChangeMessage_;
    private static final MediaRemoteMessageProtobuf DEFAULT_INSTANCE = new MediaRemoteMessageProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<MediaRemoteMessageProtobuf> PARSER = new AbstractC17979c<MediaRemoteMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public MediaRemoteMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = MediaRemoteMessageProtobuf.newBuilder();
            try {
                builderNewBuilder.mergeFrom(abstractC17991i, c18021x);
                return builderNewBuilder.buildPartial();
            } catch (C17950K0 e10) {
                C17951L c17951lM23282a = e10.m23282a();
                c17951lM23282a.f57255a = builderNewBuilder.buildPartial();
                throw c17951lM23282a;
            } catch (C17951L e11) {
                e11.f57255a = builderNewBuilder.buildPartial();
                throw e11;
            } catch (IOException e12) {
                C17951L c17951l = new C17951L(e12);
                c17951l.f57255a = builderNewBuilder.buildPartial();
                throw c17951l;
            }
        }
    };

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements MediaRemoteMessageProtobufOrBuilder {
        private Object authenticationToken_;
        private int bitField0_;
        private C17934C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> clientUpdatesConfigMessageBuilder_;
        private ClientUpdatesConfigurationProtobuf clientUpdatesConfigMessage_;
        private C17934C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> connectionStateBuilder_;
        private SetConnectionStateMessageProtobuf connectionState_;
        private C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> contentItemsChangedNotificationMessageBuilder_;
        private PlaybackQueueProtobuf contentItemsChangedNotificationMessage_;
        private C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> deviceInfoMessageBuilder_;
        private DeviceInfoMessageProtobuf deviceInfoMessage_;
        private C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> errorBuilder_;
        private int errorCode_;
        private ErrorProtobuf error_;
        private C17934C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> getStateMessageBuilder_;
        private GetStateMessageProtobuf getStateMessage_;
        private C17934C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> getVolumeMessageBuilder_;
        private GetVolumeMessageProtobuf getVolumeMessage_;
        private C17934C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> getVolumeResultMessageBuilder_;
        private GetVolumeResultMessageProtobuf getVolumeResultMessage_;
        private C17934C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> notificationMessageBuilder_;
        private NotificationMessageProtobuf notificationMessage_;
        private C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> playbackQueueRequestBuilder_;
        private PlaybackQueueRequestProtobuf playbackQueueRequest_;
        private C17934C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> playerClientParticipantsUpdateMessageBuilder_;
        private PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessage_;
        private Object replyIdentifier_;
        private C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> sendCommandMessageBuilder_;
        private SendCommandMessageProtobuf sendCommandMessage_;
        private C17934C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> sendCommandResultMessageBuilder_;
        private SendCommandResultMessageProtobuf sendCommandResultMessage_;
        private C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> setDefaultSupportedCommandsMessageBuilder_;
        private SetStateMessageProtobuf setDefaultSupportedCommandsMessage_;
        private C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> setStateMessageBuilder_;
        private SetStateMessageProtobuf setStateMessage_;
        private C17934C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> setVolumeMessageBuilder_;
        private SetVolumeMessageProtobuf setVolumeMessage_;
        private long timestamp_;
        private int type_;
        private Object uniqueIdentifier_;
        private C17934C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> updateContentItemMessageBuilder_;
        private UpdateContentItemMessageProtobuf updateContentItemMessage_;
        private C17934C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> volumeDidChangeMessageBuilder_;
        private VolumeDidChangeMessageProtobuf volumeDidChangeMessage_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                mediaRemoteMessageProtobuf.type_ = this.type_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                mediaRemoteMessageProtobuf.replyIdentifier_ = this.replyIdentifier_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                mediaRemoteMessageProtobuf.authenticationToken_ = this.authenticationToken_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                mediaRemoteMessageProtobuf.errorCode_ = this.errorCode_;
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                mediaRemoteMessageProtobuf.timestamp_ = this.timestamp_;
                i10 |= 16;
            }
            if ((i11 & 32) != 0) {
                mediaRemoteMessageProtobuf.uniqueIdentifier_ = this.uniqueIdentifier_;
                i10 |= 32;
            }
            if ((i11 & 64) != 0) {
                C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c17934c0 = this.sendCommandMessageBuilder_;
                mediaRemoteMessageProtobuf.sendCommandMessage_ = c17934c0 == null ? this.sendCommandMessage_ : (SendCommandMessageProtobuf) c17934c0.m23146b();
                i10 |= 64;
            }
            if ((i11 & 128) != 0) {
                C17934C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> c17934c1 = this.sendCommandResultMessageBuilder_;
                mediaRemoteMessageProtobuf.sendCommandResultMessage_ = c17934c1 == null ? this.sendCommandResultMessage_ : (SendCommandResultMessageProtobuf) c17934c1.m23146b();
                i10 |= 128;
            }
            if ((i11 & 256) != 0) {
                C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c17934c2 = this.setStateMessageBuilder_;
                mediaRemoteMessageProtobuf.setStateMessage_ = c17934c2 == null ? this.setStateMessage_ : (SetStateMessageProtobuf) c17934c2.m23146b();
                i10 |= 256;
            }
            if ((i11 & 512) != 0) {
                C17934C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> c17934c3 = this.notificationMessageBuilder_;
                mediaRemoteMessageProtobuf.notificationMessage_ = c17934c3 == null ? this.notificationMessage_ : (NotificationMessageProtobuf) c17934c3.m23146b();
                i10 |= 512;
            }
            if ((i11 & 1024) != 0) {
                C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c17934c4 = this.contentItemsChangedNotificationMessageBuilder_;
                mediaRemoteMessageProtobuf.contentItemsChangedNotificationMessage_ = c17934c4 == null ? this.contentItemsChangedNotificationMessage_ : (PlaybackQueueProtobuf) c17934c4.m23146b();
                i10 |= 1024;
            }
            if ((i11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c17934c5 = this.deviceInfoMessageBuilder_;
                mediaRemoteMessageProtobuf.deviceInfoMessage_ = c17934c5 == null ? this.deviceInfoMessage_ : (DeviceInfoMessageProtobuf) c17934c5.m23146b();
                i10 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            if ((i11 & 4096) != 0) {
                C17934C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> c17934c6 = this.clientUpdatesConfigMessageBuilder_;
                mediaRemoteMessageProtobuf.clientUpdatesConfigMessage_ = c17934c6 == null ? this.clientUpdatesConfigMessage_ : (ClientUpdatesConfigurationProtobuf) c17934c6.m23146b();
                i10 |= 4096;
            }
            if ((i11 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
                C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c17934c7 = this.playbackQueueRequestBuilder_;
                mediaRemoteMessageProtobuf.playbackQueueRequest_ = c17934c7 == null ? this.playbackQueueRequest_ : (PlaybackQueueRequestProtobuf) c17934c7.m23146b();
                i10 |= C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((i11 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                C17934C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> c17934c8 = this.connectionStateBuilder_;
                mediaRemoteMessageProtobuf.connectionState_ = c17934c8 == null ? this.connectionState_ : (SetConnectionStateMessageProtobuf) c17934c8.m23146b();
                i10 |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            if ((i11 & 32768) != 0) {
                C17934C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> c17934c9 = this.getVolumeMessageBuilder_;
                mediaRemoteMessageProtobuf.getVolumeMessage_ = c17934c9 == null ? this.getVolumeMessage_ : (GetVolumeMessageProtobuf) c17934c9.m23146b();
                i10 |= 32768;
            }
            if ((i11 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                C17934C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> c17934c10 = this.getVolumeResultMessageBuilder_;
                mediaRemoteMessageProtobuf.getVolumeResultMessage_ = c17934c10 == null ? this.getVolumeResultMessage_ : (GetVolumeResultMessageProtobuf) c17934c10.m23146b();
                i10 |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((i11 & 131072) != 0) {
                C17934C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> c17934c11 = this.setVolumeMessageBuilder_;
                mediaRemoteMessageProtobuf.setVolumeMessage_ = c17934c11 == null ? this.setVolumeMessage_ : (SetVolumeMessageProtobuf) c17934c11.m23146b();
                i10 |= 131072;
            }
            if ((i11 & 262144) != 0) {
                C17934C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> c17934c12 = this.volumeDidChangeMessageBuilder_;
                mediaRemoteMessageProtobuf.volumeDidChangeMessage_ = c17934c12 == null ? this.volumeDidChangeMessage_ : (VolumeDidChangeMessageProtobuf) c17934c12.m23146b();
                i10 |= 262144;
            }
            if ((i11 & 524288) != 0) {
                C17934C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> c17934c13 = this.updateContentItemMessageBuilder_;
                mediaRemoteMessageProtobuf.updateContentItemMessage_ = c17934c13 == null ? this.updateContentItemMessage_ : (UpdateContentItemMessageProtobuf) c17934c13.m23146b();
                i10 |= 524288;
            }
            if ((i11 & 1048576) != 0) {
                C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c17934c14 = this.setDefaultSupportedCommandsMessageBuilder_;
                mediaRemoteMessageProtobuf.setDefaultSupportedCommandsMessage_ = c17934c14 == null ? this.setDefaultSupportedCommandsMessage_ : (SetStateMessageProtobuf) c17934c14.m23146b();
                i10 |= 1048576;
            }
            if ((i11 & 2097152) != 0) {
                C17934C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> c17934c15 = this.getStateMessageBuilder_;
                mediaRemoteMessageProtobuf.getStateMessage_ = c17934c15 == null ? this.getStateMessage_ : (GetStateMessageProtobuf) c17934c15.m23146b();
                i10 |= 2097152;
            }
            if ((i11 & 4194304) != 0) {
                C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c17934c16 = this.errorBuilder_;
                mediaRemoteMessageProtobuf.error_ = c17934c16 == null ? this.error_ : (ErrorProtobuf) c17934c16.m23146b();
                i10 |= 4194304;
            }
            if ((i11 & 8388608) != 0) {
                C17934C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> c17934c17 = this.playerClientParticipantsUpdateMessageBuilder_;
                mediaRemoteMessageProtobuf.playerClientParticipantsUpdateMessage_ = c17934c17 == null ? this.playerClientParticipantsUpdateMessage_ : (PlayerClientParticipantsUpdateMessageProtobuf) c17934c17.m23146b();
                i10 |= 8388608;
            }
            mediaRemoteMessageProtobuf.bitField0_ |= i10;
        }

        private C17934C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> getClientUpdatesConfigMessageFieldBuilder() {
            if (this.clientUpdatesConfigMessageBuilder_ == null) {
                this.clientUpdatesConfigMessageBuilder_ = new C17934C0<>(getClientUpdatesConfigMessage(), getParentForChildren(), isClean());
                this.clientUpdatesConfigMessage_ = null;
            }
            return this.clientUpdatesConfigMessageBuilder_;
        }

        private C17934C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> getConnectionStateFieldBuilder() {
            if (this.connectionStateBuilder_ == null) {
                this.connectionStateBuilder_ = new C17934C0<>(getConnectionState(), getParentForChildren(), isClean());
                this.connectionState_ = null;
            }
            return this.connectionStateBuilder_;
        }

        private C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> getContentItemsChangedNotificationMessageFieldBuilder() {
            if (this.contentItemsChangedNotificationMessageBuilder_ == null) {
                this.contentItemsChangedNotificationMessageBuilder_ = new C17934C0<>(getContentItemsChangedNotificationMessage(), getParentForChildren(), isClean());
                this.contentItemsChangedNotificationMessage_ = null;
            }
            return this.contentItemsChangedNotificationMessageBuilder_;
        }

        public static final C18007q.b getDescriptor() {
            return MRMediaRemoteMessageProto.internal_static_MediaRemoteMessageProtobuf_descriptor;
        }

        private C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> getDeviceInfoMessageFieldBuilder() {
            if (this.deviceInfoMessageBuilder_ == null) {
                this.deviceInfoMessageBuilder_ = new C17934C0<>(getDeviceInfoMessage(), getParentForChildren(), isClean());
                this.deviceInfoMessage_ = null;
            }
            return this.deviceInfoMessageBuilder_;
        }

        private C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> getErrorFieldBuilder() {
            if (this.errorBuilder_ == null) {
                this.errorBuilder_ = new C17934C0<>(getError(), getParentForChildren(), isClean());
                this.error_ = null;
            }
            return this.errorBuilder_;
        }

        private C17934C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> getGetStateMessageFieldBuilder() {
            if (this.getStateMessageBuilder_ == null) {
                this.getStateMessageBuilder_ = new C17934C0<>(getGetStateMessage(), getParentForChildren(), isClean());
                this.getStateMessage_ = null;
            }
            return this.getStateMessageBuilder_;
        }

        private C17934C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> getGetVolumeMessageFieldBuilder() {
            if (this.getVolumeMessageBuilder_ == null) {
                this.getVolumeMessageBuilder_ = new C17934C0<>(getGetVolumeMessage(), getParentForChildren(), isClean());
                this.getVolumeMessage_ = null;
            }
            return this.getVolumeMessageBuilder_;
        }

        private C17934C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> getGetVolumeResultMessageFieldBuilder() {
            if (this.getVolumeResultMessageBuilder_ == null) {
                this.getVolumeResultMessageBuilder_ = new C17934C0<>(getGetVolumeResultMessage(), getParentForChildren(), isClean());
                this.getVolumeResultMessage_ = null;
            }
            return this.getVolumeResultMessageBuilder_;
        }

        private C17934C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> getNotificationMessageFieldBuilder() {
            if (this.notificationMessageBuilder_ == null) {
                this.notificationMessageBuilder_ = new C17934C0<>(getNotificationMessage(), getParentForChildren(), isClean());
                this.notificationMessage_ = null;
            }
            return this.notificationMessageBuilder_;
        }

        private C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> getPlaybackQueueRequestFieldBuilder() {
            if (this.playbackQueueRequestBuilder_ == null) {
                this.playbackQueueRequestBuilder_ = new C17934C0<>(getPlaybackQueueRequest(), getParentForChildren(), isClean());
                this.playbackQueueRequest_ = null;
            }
            return this.playbackQueueRequestBuilder_;
        }

        private C17934C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> getPlayerClientParticipantsUpdateMessageFieldBuilder() {
            if (this.playerClientParticipantsUpdateMessageBuilder_ == null) {
                this.playerClientParticipantsUpdateMessageBuilder_ = new C17934C0<>(getPlayerClientParticipantsUpdateMessage(), getParentForChildren(), isClean());
                this.playerClientParticipantsUpdateMessage_ = null;
            }
            return this.playerClientParticipantsUpdateMessageBuilder_;
        }

        private C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> getSendCommandMessageFieldBuilder() {
            if (this.sendCommandMessageBuilder_ == null) {
                this.sendCommandMessageBuilder_ = new C17934C0<>(getSendCommandMessage(), getParentForChildren(), isClean());
                this.sendCommandMessage_ = null;
            }
            return this.sendCommandMessageBuilder_;
        }

        private C17934C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> getSendCommandResultMessageFieldBuilder() {
            if (this.sendCommandResultMessageBuilder_ == null) {
                this.sendCommandResultMessageBuilder_ = new C17934C0<>(getSendCommandResultMessage(), getParentForChildren(), isClean());
                this.sendCommandResultMessage_ = null;
            }
            return this.sendCommandResultMessageBuilder_;
        }

        private C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> getSetDefaultSupportedCommandsMessageFieldBuilder() {
            if (this.setDefaultSupportedCommandsMessageBuilder_ == null) {
                this.setDefaultSupportedCommandsMessageBuilder_ = new C17934C0<>(getSetDefaultSupportedCommandsMessage(), getParentForChildren(), isClean());
                this.setDefaultSupportedCommandsMessage_ = null;
            }
            return this.setDefaultSupportedCommandsMessageBuilder_;
        }

        private C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> getSetStateMessageFieldBuilder() {
            if (this.setStateMessageBuilder_ == null) {
                this.setStateMessageBuilder_ = new C17934C0<>(getSetStateMessage(), getParentForChildren(), isClean());
                this.setStateMessage_ = null;
            }
            return this.setStateMessageBuilder_;
        }

        private C17934C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> getSetVolumeMessageFieldBuilder() {
            if (this.setVolumeMessageBuilder_ == null) {
                this.setVolumeMessageBuilder_ = new C17934C0<>(getSetVolumeMessage(), getParentForChildren(), isClean());
                this.setVolumeMessage_ = null;
            }
            return this.setVolumeMessageBuilder_;
        }

        private C17934C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> getUpdateContentItemMessageFieldBuilder() {
            if (this.updateContentItemMessageBuilder_ == null) {
                this.updateContentItemMessageBuilder_ = new C17934C0<>(getUpdateContentItemMessage(), getParentForChildren(), isClean());
                this.updateContentItemMessage_ = null;
            }
            return this.updateContentItemMessageBuilder_;
        }

        private C17934C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> getVolumeDidChangeMessageFieldBuilder() {
            if (this.volumeDidChangeMessageBuilder_ == null) {
                this.volumeDidChangeMessageBuilder_ = new C17934C0<>(getVolumeDidChangeMessage(), getParentForChildren(), isClean());
                this.volumeDidChangeMessage_ = null;
            }
            return this.volumeDidChangeMessageBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getSendCommandMessageFieldBuilder();
                getSendCommandResultMessageFieldBuilder();
                getSetStateMessageFieldBuilder();
                getNotificationMessageFieldBuilder();
                getContentItemsChangedNotificationMessageFieldBuilder();
                getDeviceInfoMessageFieldBuilder();
                getClientUpdatesConfigMessageFieldBuilder();
                getPlaybackQueueRequestFieldBuilder();
                getConnectionStateFieldBuilder();
                getGetVolumeMessageFieldBuilder();
                getGetVolumeResultMessageFieldBuilder();
                getSetVolumeMessageFieldBuilder();
                getVolumeDidChangeMessageFieldBuilder();
                getUpdateContentItemMessageFieldBuilder();
                getSetDefaultSupportedCommandsMessageFieldBuilder();
                getGetStateMessageFieldBuilder();
                getErrorFieldBuilder();
                getPlayerClientParticipantsUpdateMessageFieldBuilder();
            }
        }

        public Builder clearAuthenticationToken() {
            this.authenticationToken_ = MediaRemoteMessageProtobuf.getDefaultInstance().getAuthenticationToken();
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearClientUpdatesConfigMessage() {
            this.bitField0_ &= -4097;
            this.clientUpdatesConfigMessage_ = null;
            C17934C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> c17934c0 = this.clientUpdatesConfigMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.clientUpdatesConfigMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearConnectionState() {
            this.bitField0_ &= -16385;
            this.connectionState_ = null;
            C17934C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> c17934c0 = this.connectionStateBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.connectionStateBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearContentItemsChangedNotificationMessage() {
            this.bitField0_ &= -1025;
            this.contentItemsChangedNotificationMessage_ = null;
            C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c17934c0 = this.contentItemsChangedNotificationMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.contentItemsChangedNotificationMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearDeviceInfoMessage() {
            this.bitField0_ &= -2049;
            this.deviceInfoMessage_ = null;
            C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c17934c0 = this.deviceInfoMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.deviceInfoMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearError() {
            this.bitField0_ &= -4194305;
            this.error_ = null;
            C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c17934c0 = this.errorBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.errorBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearErrorCode() {
            this.bitField0_ &= -9;
            this.errorCode_ = 0;
            onChanged();
            return this;
        }

        public Builder clearGetStateMessage() {
            this.bitField0_ &= -2097153;
            this.getStateMessage_ = null;
            C17934C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> c17934c0 = this.getStateMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.getStateMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearGetVolumeMessage() {
            this.bitField0_ &= -32769;
            this.getVolumeMessage_ = null;
            C17934C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> c17934c0 = this.getVolumeMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.getVolumeMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearGetVolumeResultMessage() {
            this.bitField0_ &= -65537;
            this.getVolumeResultMessage_ = null;
            C17934C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> c17934c0 = this.getVolumeResultMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.getVolumeResultMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearNotificationMessage() {
            this.bitField0_ &= -513;
            this.notificationMessage_ = null;
            C17934C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> c17934c0 = this.notificationMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.notificationMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearPlaybackQueueRequest() {
            this.bitField0_ &= -8193;
            this.playbackQueueRequest_ = null;
            C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c17934c0 = this.playbackQueueRequestBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.playbackQueueRequestBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearPlayerClientParticipantsUpdateMessage() {
            this.bitField0_ &= -8388609;
            this.playerClientParticipantsUpdateMessage_ = null;
            C17934C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> c17934c0 = this.playerClientParticipantsUpdateMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.playerClientParticipantsUpdateMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearReplyIdentifier() {
            this.replyIdentifier_ = MediaRemoteMessageProtobuf.getDefaultInstance().getReplyIdentifier();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearSendCommandMessage() {
            this.bitField0_ &= -65;
            this.sendCommandMessage_ = null;
            C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c17934c0 = this.sendCommandMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.sendCommandMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearSendCommandResultMessage() {
            this.bitField0_ &= -129;
            this.sendCommandResultMessage_ = null;
            C17934C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> c17934c0 = this.sendCommandResultMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.sendCommandResultMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearSetDefaultSupportedCommandsMessage() {
            this.bitField0_ &= -1048577;
            this.setDefaultSupportedCommandsMessage_ = null;
            C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c17934c0 = this.setDefaultSupportedCommandsMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.setDefaultSupportedCommandsMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearSetStateMessage() {
            this.bitField0_ &= -257;
            this.setStateMessage_ = null;
            C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c17934c0 = this.setStateMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.setStateMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearSetVolumeMessage() {
            this.bitField0_ &= -131073;
            this.setVolumeMessage_ = null;
            C17934C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> c17934c0 = this.setVolumeMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.setVolumeMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearTimestamp() {
            this.bitField0_ &= -17;
            this.timestamp_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearType() {
            this.bitField0_ &= -2;
            this.type_ = 0;
            onChanged();
            return this;
        }

        public Builder clearUniqueIdentifier() {
            this.uniqueIdentifier_ = MediaRemoteMessageProtobuf.getDefaultInstance().getUniqueIdentifier();
            this.bitField0_ &= -33;
            onChanged();
            return this;
        }

        public Builder clearUpdateContentItemMessage() {
            this.bitField0_ &= -524289;
            this.updateContentItemMessage_ = null;
            C17934C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> c17934c0 = this.updateContentItemMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.updateContentItemMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearVolumeDidChangeMessage() {
            this.bitField0_ &= -262145;
            this.volumeDidChangeMessage_ = null;
            C17934C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> c17934c0 = this.volumeDidChangeMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.volumeDidChangeMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public String getAuthenticationToken() {
            Object obj = this.authenticationToken_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.authenticationToken_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public AbstractC17989h getAuthenticationTokenBytes() {
            Object obj = this.authenticationToken_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.authenticationToken_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public ClientUpdatesConfigurationProtobuf getClientUpdatesConfigMessage() {
            C17934C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> c17934c0 = this.clientUpdatesConfigMessageBuilder_;
            if (c17934c0 != null) {
                return (ClientUpdatesConfigurationProtobuf) c17934c0.m23149e();
            }
            ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobuf = this.clientUpdatesConfigMessage_;
            return clientUpdatesConfigurationProtobuf == null ? ClientUpdatesConfigurationProtobuf.getDefaultInstance() : clientUpdatesConfigurationProtobuf;
        }

        public ClientUpdatesConfigurationProtobuf.Builder getClientUpdatesConfigMessageBuilder() {
            this.bitField0_ |= 4096;
            onChanged();
            return (ClientUpdatesConfigurationProtobuf.Builder) getClientUpdatesConfigMessageFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public ClientUpdatesConfigurationProtobufOrBuilder getClientUpdatesConfigMessageOrBuilder() {
            C17934C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> c17934c0 = this.clientUpdatesConfigMessageBuilder_;
            if (c17934c0 != null) {
                return (ClientUpdatesConfigurationProtobufOrBuilder) c17934c0.m23150f();
            }
            ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobuf = this.clientUpdatesConfigMessage_;
            return clientUpdatesConfigurationProtobuf == null ? ClientUpdatesConfigurationProtobuf.getDefaultInstance() : clientUpdatesConfigurationProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SetConnectionStateMessageProtobuf getConnectionState() {
            C17934C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> c17934c0 = this.connectionStateBuilder_;
            if (c17934c0 != null) {
                return (SetConnectionStateMessageProtobuf) c17934c0.m23149e();
            }
            SetConnectionStateMessageProtobuf setConnectionStateMessageProtobuf = this.connectionState_;
            return setConnectionStateMessageProtobuf == null ? SetConnectionStateMessageProtobuf.getDefaultInstance() : setConnectionStateMessageProtobuf;
        }

        public SetConnectionStateMessageProtobuf.Builder getConnectionStateBuilder() {
            this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return (SetConnectionStateMessageProtobuf.Builder) getConnectionStateFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SetConnectionStateMessageProtobufOrBuilder getConnectionStateOrBuilder() {
            C17934C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> c17934c0 = this.connectionStateBuilder_;
            if (c17934c0 != null) {
                return (SetConnectionStateMessageProtobufOrBuilder) c17934c0.m23150f();
            }
            SetConnectionStateMessageProtobuf setConnectionStateMessageProtobuf = this.connectionState_;
            return setConnectionStateMessageProtobuf == null ? SetConnectionStateMessageProtobuf.getDefaultInstance() : setConnectionStateMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public PlaybackQueueProtobuf getContentItemsChangedNotificationMessage() {
            C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c17934c0 = this.contentItemsChangedNotificationMessageBuilder_;
            if (c17934c0 != null) {
                return (PlaybackQueueProtobuf) c17934c0.m23149e();
            }
            PlaybackQueueProtobuf playbackQueueProtobuf = this.contentItemsChangedNotificationMessage_;
            return playbackQueueProtobuf == null ? PlaybackQueueProtobuf.getDefaultInstance() : playbackQueueProtobuf;
        }

        public PlaybackQueueProtobuf.Builder getContentItemsChangedNotificationMessageBuilder() {
            this.bitField0_ |= 1024;
            onChanged();
            return (PlaybackQueueProtobuf.Builder) getContentItemsChangedNotificationMessageFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public PlaybackQueueProtobufOrBuilder getContentItemsChangedNotificationMessageOrBuilder() {
            C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c17934c0 = this.contentItemsChangedNotificationMessageBuilder_;
            if (c17934c0 != null) {
                return (PlaybackQueueProtobufOrBuilder) c17934c0.m23150f();
            }
            PlaybackQueueProtobuf playbackQueueProtobuf = this.contentItemsChangedNotificationMessage_;
            return playbackQueueProtobuf == null ? PlaybackQueueProtobuf.getDefaultInstance() : playbackQueueProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRMediaRemoteMessageProto.internal_static_MediaRemoteMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public DeviceInfoMessageProtobuf getDeviceInfoMessage() {
            C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c17934c0 = this.deviceInfoMessageBuilder_;
            if (c17934c0 != null) {
                return (DeviceInfoMessageProtobuf) c17934c0.m23149e();
            }
            DeviceInfoMessageProtobuf deviceInfoMessageProtobuf = this.deviceInfoMessage_;
            return deviceInfoMessageProtobuf == null ? DeviceInfoMessageProtobuf.getDefaultInstance() : deviceInfoMessageProtobuf;
        }

        public DeviceInfoMessageProtobuf.Builder getDeviceInfoMessageBuilder() {
            this.bitField0_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return (DeviceInfoMessageProtobuf.Builder) getDeviceInfoMessageFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public DeviceInfoMessageProtobufOrBuilder getDeviceInfoMessageOrBuilder() {
            C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c17934c0 = this.deviceInfoMessageBuilder_;
            if (c17934c0 != null) {
                return (DeviceInfoMessageProtobufOrBuilder) c17934c0.m23150f();
            }
            DeviceInfoMessageProtobuf deviceInfoMessageProtobuf = this.deviceInfoMessage_;
            return deviceInfoMessageProtobuf == null ? DeviceInfoMessageProtobuf.getDefaultInstance() : deviceInfoMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public ErrorProtobuf getError() {
            C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c17934c0 = this.errorBuilder_;
            if (c17934c0 != null) {
                return (ErrorProtobuf) c17934c0.m23149e();
            }
            ErrorProtobuf errorProtobuf = this.error_;
            return errorProtobuf == null ? ErrorProtobuf.getDefaultInstance() : errorProtobuf;
        }

        public ErrorProtobuf.Builder getErrorBuilder() {
            this.bitField0_ |= 4194304;
            onChanged();
            return (ErrorProtobuf.Builder) getErrorFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public int getErrorCode() {
            return this.errorCode_;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public ErrorProtobufOrBuilder getErrorOrBuilder() {
            C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c17934c0 = this.errorBuilder_;
            if (c17934c0 != null) {
                return (ErrorProtobufOrBuilder) c17934c0.m23150f();
            }
            ErrorProtobuf errorProtobuf = this.error_;
            return errorProtobuf == null ? ErrorProtobuf.getDefaultInstance() : errorProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public GetStateMessageProtobuf getGetStateMessage() {
            C17934C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> c17934c0 = this.getStateMessageBuilder_;
            if (c17934c0 != null) {
                return (GetStateMessageProtobuf) c17934c0.m23149e();
            }
            GetStateMessageProtobuf getStateMessageProtobuf = this.getStateMessage_;
            return getStateMessageProtobuf == null ? GetStateMessageProtobuf.getDefaultInstance() : getStateMessageProtobuf;
        }

        public GetStateMessageProtobuf.Builder getGetStateMessageBuilder() {
            this.bitField0_ |= 2097152;
            onChanged();
            return (GetStateMessageProtobuf.Builder) getGetStateMessageFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public GetStateMessageProtobufOrBuilder getGetStateMessageOrBuilder() {
            C17934C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> c17934c0 = this.getStateMessageBuilder_;
            if (c17934c0 != null) {
                return (GetStateMessageProtobufOrBuilder) c17934c0.m23150f();
            }
            GetStateMessageProtobuf getStateMessageProtobuf = this.getStateMessage_;
            return getStateMessageProtobuf == null ? GetStateMessageProtobuf.getDefaultInstance() : getStateMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public GetVolumeMessageProtobuf getGetVolumeMessage() {
            C17934C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> c17934c0 = this.getVolumeMessageBuilder_;
            if (c17934c0 != null) {
                return (GetVolumeMessageProtobuf) c17934c0.m23149e();
            }
            GetVolumeMessageProtobuf getVolumeMessageProtobuf = this.getVolumeMessage_;
            return getVolumeMessageProtobuf == null ? GetVolumeMessageProtobuf.getDefaultInstance() : getVolumeMessageProtobuf;
        }

        public GetVolumeMessageProtobuf.Builder getGetVolumeMessageBuilder() {
            this.bitField0_ |= 32768;
            onChanged();
            return (GetVolumeMessageProtobuf.Builder) getGetVolumeMessageFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public GetVolumeMessageProtobufOrBuilder getGetVolumeMessageOrBuilder() {
            C17934C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> c17934c0 = this.getVolumeMessageBuilder_;
            if (c17934c0 != null) {
                return (GetVolumeMessageProtobufOrBuilder) c17934c0.m23150f();
            }
            GetVolumeMessageProtobuf getVolumeMessageProtobuf = this.getVolumeMessage_;
            return getVolumeMessageProtobuf == null ? GetVolumeMessageProtobuf.getDefaultInstance() : getVolumeMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public GetVolumeResultMessageProtobuf getGetVolumeResultMessage() {
            C17934C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> c17934c0 = this.getVolumeResultMessageBuilder_;
            if (c17934c0 != null) {
                return (GetVolumeResultMessageProtobuf) c17934c0.m23149e();
            }
            GetVolumeResultMessageProtobuf getVolumeResultMessageProtobuf = this.getVolumeResultMessage_;
            return getVolumeResultMessageProtobuf == null ? GetVolumeResultMessageProtobuf.getDefaultInstance() : getVolumeResultMessageProtobuf;
        }

        public GetVolumeResultMessageProtobuf.Builder getGetVolumeResultMessageBuilder() {
            this.bitField0_ |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            onChanged();
            return (GetVolumeResultMessageProtobuf.Builder) getGetVolumeResultMessageFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public GetVolumeResultMessageProtobufOrBuilder getGetVolumeResultMessageOrBuilder() {
            C17934C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> c17934c0 = this.getVolumeResultMessageBuilder_;
            if (c17934c0 != null) {
                return (GetVolumeResultMessageProtobufOrBuilder) c17934c0.m23150f();
            }
            GetVolumeResultMessageProtobuf getVolumeResultMessageProtobuf = this.getVolumeResultMessage_;
            return getVolumeResultMessageProtobuf == null ? GetVolumeResultMessageProtobuf.getDefaultInstance() : getVolumeResultMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public NotificationMessageProtobuf getNotificationMessage() {
            C17934C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> c17934c0 = this.notificationMessageBuilder_;
            if (c17934c0 != null) {
                return (NotificationMessageProtobuf) c17934c0.m23149e();
            }
            NotificationMessageProtobuf notificationMessageProtobuf = this.notificationMessage_;
            return notificationMessageProtobuf == null ? NotificationMessageProtobuf.getDefaultInstance() : notificationMessageProtobuf;
        }

        public NotificationMessageProtobuf.Builder getNotificationMessageBuilder() {
            this.bitField0_ |= 512;
            onChanged();
            return (NotificationMessageProtobuf.Builder) getNotificationMessageFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public NotificationMessageProtobufOrBuilder getNotificationMessageOrBuilder() {
            C17934C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> c17934c0 = this.notificationMessageBuilder_;
            if (c17934c0 != null) {
                return (NotificationMessageProtobufOrBuilder) c17934c0.m23150f();
            }
            NotificationMessageProtobuf notificationMessageProtobuf = this.notificationMessage_;
            return notificationMessageProtobuf == null ? NotificationMessageProtobuf.getDefaultInstance() : notificationMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public PlaybackQueueRequestProtobuf getPlaybackQueueRequest() {
            C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c17934c0 = this.playbackQueueRequestBuilder_;
            if (c17934c0 != null) {
                return (PlaybackQueueRequestProtobuf) c17934c0.m23149e();
            }
            PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf = this.playbackQueueRequest_;
            return playbackQueueRequestProtobuf == null ? PlaybackQueueRequestProtobuf.getDefaultInstance() : playbackQueueRequestProtobuf;
        }

        public PlaybackQueueRequestProtobuf.Builder getPlaybackQueueRequestBuilder() {
            this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return (PlaybackQueueRequestProtobuf.Builder) getPlaybackQueueRequestFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public PlaybackQueueRequestProtobufOrBuilder getPlaybackQueueRequestOrBuilder() {
            C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c17934c0 = this.playbackQueueRequestBuilder_;
            if (c17934c0 != null) {
                return (PlaybackQueueRequestProtobufOrBuilder) c17934c0.m23150f();
            }
            PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf = this.playbackQueueRequest_;
            return playbackQueueRequestProtobuf == null ? PlaybackQueueRequestProtobuf.getDefaultInstance() : playbackQueueRequestProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public PlayerClientParticipantsUpdateMessageProtobuf getPlayerClientParticipantsUpdateMessage() {
            C17934C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> c17934c0 = this.playerClientParticipantsUpdateMessageBuilder_;
            if (c17934c0 != null) {
                return (PlayerClientParticipantsUpdateMessageProtobuf) c17934c0.m23149e();
            }
            PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf = this.playerClientParticipantsUpdateMessage_;
            return playerClientParticipantsUpdateMessageProtobuf == null ? PlayerClientParticipantsUpdateMessageProtobuf.getDefaultInstance() : playerClientParticipantsUpdateMessageProtobuf;
        }

        public PlayerClientParticipantsUpdateMessageProtobuf.Builder getPlayerClientParticipantsUpdateMessageBuilder() {
            this.bitField0_ |= 8388608;
            onChanged();
            return (PlayerClientParticipantsUpdateMessageProtobuf.Builder) getPlayerClientParticipantsUpdateMessageFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public PlayerClientParticipantsUpdateMessageProtobufOrBuilder getPlayerClientParticipantsUpdateMessageOrBuilder() {
            C17934C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> c17934c0 = this.playerClientParticipantsUpdateMessageBuilder_;
            if (c17934c0 != null) {
                return (PlayerClientParticipantsUpdateMessageProtobufOrBuilder) c17934c0.m23150f();
            }
            PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf = this.playerClientParticipantsUpdateMessage_;
            return playerClientParticipantsUpdateMessageProtobuf == null ? PlayerClientParticipantsUpdateMessageProtobuf.getDefaultInstance() : playerClientParticipantsUpdateMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public String getReplyIdentifier() {
            Object obj = this.replyIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.replyIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public AbstractC17989h getReplyIdentifierBytes() {
            Object obj = this.replyIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.replyIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SendCommandMessageProtobuf getSendCommandMessage() {
            C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c17934c0 = this.sendCommandMessageBuilder_;
            if (c17934c0 != null) {
                return (SendCommandMessageProtobuf) c17934c0.m23149e();
            }
            SendCommandMessageProtobuf sendCommandMessageProtobuf = this.sendCommandMessage_;
            return sendCommandMessageProtobuf == null ? SendCommandMessageProtobuf.getDefaultInstance() : sendCommandMessageProtobuf;
        }

        public SendCommandMessageProtobuf.Builder getSendCommandMessageBuilder() {
            this.bitField0_ |= 64;
            onChanged();
            return (SendCommandMessageProtobuf.Builder) getSendCommandMessageFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SendCommandMessageProtobufOrBuilder getSendCommandMessageOrBuilder() {
            C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c17934c0 = this.sendCommandMessageBuilder_;
            if (c17934c0 != null) {
                return (SendCommandMessageProtobufOrBuilder) c17934c0.m23150f();
            }
            SendCommandMessageProtobuf sendCommandMessageProtobuf = this.sendCommandMessage_;
            return sendCommandMessageProtobuf == null ? SendCommandMessageProtobuf.getDefaultInstance() : sendCommandMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SendCommandResultMessageProtobuf getSendCommandResultMessage() {
            C17934C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> c17934c0 = this.sendCommandResultMessageBuilder_;
            if (c17934c0 != null) {
                return (SendCommandResultMessageProtobuf) c17934c0.m23149e();
            }
            SendCommandResultMessageProtobuf sendCommandResultMessageProtobuf = this.sendCommandResultMessage_;
            return sendCommandResultMessageProtobuf == null ? SendCommandResultMessageProtobuf.getDefaultInstance() : sendCommandResultMessageProtobuf;
        }

        public SendCommandResultMessageProtobuf.Builder getSendCommandResultMessageBuilder() {
            this.bitField0_ |= 128;
            onChanged();
            return (SendCommandResultMessageProtobuf.Builder) getSendCommandResultMessageFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SendCommandResultMessageProtobufOrBuilder getSendCommandResultMessageOrBuilder() {
            C17934C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> c17934c0 = this.sendCommandResultMessageBuilder_;
            if (c17934c0 != null) {
                return (SendCommandResultMessageProtobufOrBuilder) c17934c0.m23150f();
            }
            SendCommandResultMessageProtobuf sendCommandResultMessageProtobuf = this.sendCommandResultMessage_;
            return sendCommandResultMessageProtobuf == null ? SendCommandResultMessageProtobuf.getDefaultInstance() : sendCommandResultMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SetStateMessageProtobuf getSetDefaultSupportedCommandsMessage() {
            C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c17934c0 = this.setDefaultSupportedCommandsMessageBuilder_;
            if (c17934c0 != null) {
                return (SetStateMessageProtobuf) c17934c0.m23149e();
            }
            SetStateMessageProtobuf setStateMessageProtobuf = this.setDefaultSupportedCommandsMessage_;
            return setStateMessageProtobuf == null ? SetStateMessageProtobuf.getDefaultInstance() : setStateMessageProtobuf;
        }

        public SetStateMessageProtobuf.Builder getSetDefaultSupportedCommandsMessageBuilder() {
            this.bitField0_ |= 1048576;
            onChanged();
            return (SetStateMessageProtobuf.Builder) getSetDefaultSupportedCommandsMessageFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SetStateMessageProtobufOrBuilder getSetDefaultSupportedCommandsMessageOrBuilder() {
            C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c17934c0 = this.setDefaultSupportedCommandsMessageBuilder_;
            if (c17934c0 != null) {
                return (SetStateMessageProtobufOrBuilder) c17934c0.m23150f();
            }
            SetStateMessageProtobuf setStateMessageProtobuf = this.setDefaultSupportedCommandsMessage_;
            return setStateMessageProtobuf == null ? SetStateMessageProtobuf.getDefaultInstance() : setStateMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SetStateMessageProtobuf getSetStateMessage() {
            C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c17934c0 = this.setStateMessageBuilder_;
            if (c17934c0 != null) {
                return (SetStateMessageProtobuf) c17934c0.m23149e();
            }
            SetStateMessageProtobuf setStateMessageProtobuf = this.setStateMessage_;
            return setStateMessageProtobuf == null ? SetStateMessageProtobuf.getDefaultInstance() : setStateMessageProtobuf;
        }

        public SetStateMessageProtobuf.Builder getSetStateMessageBuilder() {
            this.bitField0_ |= 256;
            onChanged();
            return (SetStateMessageProtobuf.Builder) getSetStateMessageFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SetStateMessageProtobufOrBuilder getSetStateMessageOrBuilder() {
            C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c17934c0 = this.setStateMessageBuilder_;
            if (c17934c0 != null) {
                return (SetStateMessageProtobufOrBuilder) c17934c0.m23150f();
            }
            SetStateMessageProtobuf setStateMessageProtobuf = this.setStateMessage_;
            return setStateMessageProtobuf == null ? SetStateMessageProtobuf.getDefaultInstance() : setStateMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SetVolumeMessageProtobuf getSetVolumeMessage() {
            C17934C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> c17934c0 = this.setVolumeMessageBuilder_;
            if (c17934c0 != null) {
                return (SetVolumeMessageProtobuf) c17934c0.m23149e();
            }
            SetVolumeMessageProtobuf setVolumeMessageProtobuf = this.setVolumeMessage_;
            return setVolumeMessageProtobuf == null ? SetVolumeMessageProtobuf.getDefaultInstance() : setVolumeMessageProtobuf;
        }

        public SetVolumeMessageProtobuf.Builder getSetVolumeMessageBuilder() {
            this.bitField0_ |= 131072;
            onChanged();
            return (SetVolumeMessageProtobuf.Builder) getSetVolumeMessageFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SetVolumeMessageProtobufOrBuilder getSetVolumeMessageOrBuilder() {
            C17934C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> c17934c0 = this.setVolumeMessageBuilder_;
            if (c17934c0 != null) {
                return (SetVolumeMessageProtobufOrBuilder) c17934c0.m23150f();
            }
            SetVolumeMessageProtobuf setVolumeMessageProtobuf = this.setVolumeMessage_;
            return setVolumeMessageProtobuf == null ? SetVolumeMessageProtobuf.getDefaultInstance() : setVolumeMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public long getTimestamp() {
            return this.timestamp_;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public MediaRemoteMessageType getType() {
            MediaRemoteMessageType mediaRemoteMessageTypeForNumber = MediaRemoteMessageType.forNumber(this.type_);
            return mediaRemoteMessageTypeForNumber == null ? MediaRemoteMessageType.MediaRemoteMessageType_Unknown : mediaRemoteMessageTypeForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public String getUniqueIdentifier() {
            Object obj = this.uniqueIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.uniqueIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public AbstractC17989h getUniqueIdentifierBytes() {
            Object obj = this.uniqueIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.uniqueIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public UpdateContentItemMessageProtobuf getUpdateContentItemMessage() {
            C17934C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> c17934c0 = this.updateContentItemMessageBuilder_;
            if (c17934c0 != null) {
                return (UpdateContentItemMessageProtobuf) c17934c0.m23149e();
            }
            UpdateContentItemMessageProtobuf updateContentItemMessageProtobuf = this.updateContentItemMessage_;
            return updateContentItemMessageProtobuf == null ? UpdateContentItemMessageProtobuf.getDefaultInstance() : updateContentItemMessageProtobuf;
        }

        public UpdateContentItemMessageProtobuf.Builder getUpdateContentItemMessageBuilder() {
            this.bitField0_ |= 524288;
            onChanged();
            return (UpdateContentItemMessageProtobuf.Builder) getUpdateContentItemMessageFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public UpdateContentItemMessageProtobufOrBuilder getUpdateContentItemMessageOrBuilder() {
            C17934C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> c17934c0 = this.updateContentItemMessageBuilder_;
            if (c17934c0 != null) {
                return (UpdateContentItemMessageProtobufOrBuilder) c17934c0.m23150f();
            }
            UpdateContentItemMessageProtobuf updateContentItemMessageProtobuf = this.updateContentItemMessage_;
            return updateContentItemMessageProtobuf == null ? UpdateContentItemMessageProtobuf.getDefaultInstance() : updateContentItemMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public VolumeDidChangeMessageProtobuf getVolumeDidChangeMessage() {
            C17934C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> c17934c0 = this.volumeDidChangeMessageBuilder_;
            if (c17934c0 != null) {
                return (VolumeDidChangeMessageProtobuf) c17934c0.m23149e();
            }
            VolumeDidChangeMessageProtobuf volumeDidChangeMessageProtobuf = this.volumeDidChangeMessage_;
            return volumeDidChangeMessageProtobuf == null ? VolumeDidChangeMessageProtobuf.getDefaultInstance() : volumeDidChangeMessageProtobuf;
        }

        public VolumeDidChangeMessageProtobuf.Builder getVolumeDidChangeMessageBuilder() {
            this.bitField0_ |= 262144;
            onChanged();
            return (VolumeDidChangeMessageProtobuf.Builder) getVolumeDidChangeMessageFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public VolumeDidChangeMessageProtobufOrBuilder getVolumeDidChangeMessageOrBuilder() {
            C17934C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> c17934c0 = this.volumeDidChangeMessageBuilder_;
            if (c17934c0 != null) {
                return (VolumeDidChangeMessageProtobufOrBuilder) c17934c0.m23150f();
            }
            VolumeDidChangeMessageProtobuf volumeDidChangeMessageProtobuf = this.volumeDidChangeMessage_;
            return volumeDidChangeMessageProtobuf == null ? VolumeDidChangeMessageProtobuf.getDefaultInstance() : volumeDidChangeMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasAuthenticationToken() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasClientUpdatesConfigMessage() {
            return (this.bitField0_ & 4096) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasConnectionState() {
            return (this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasContentItemsChangedNotificationMessage() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasDeviceInfoMessage() {
            return (this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasError() {
            return (this.bitField0_ & 4194304) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasErrorCode() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasGetStateMessage() {
            return (this.bitField0_ & 2097152) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasGetVolumeMessage() {
            return (this.bitField0_ & 32768) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasGetVolumeResultMessage() {
            return (this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasNotificationMessage() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasPlaybackQueueRequest() {
            return (this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasPlayerClientParticipantsUpdateMessage() {
            return (this.bitField0_ & 8388608) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasReplyIdentifier() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasSendCommandMessage() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasSendCommandResultMessage() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasSetDefaultSupportedCommandsMessage() {
            return (this.bitField0_ & 1048576) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasSetStateMessage() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasSetVolumeMessage() {
            return (this.bitField0_ & 131072) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasTimestamp() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasType() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasUniqueIdentifier() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasUpdateContentItemMessage() {
            return (this.bitField0_ & 524288) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasVolumeDidChangeMessage() {
            return (this.bitField0_ & 262144) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRMediaRemoteMessageProto.internal_static_MediaRemoteMessageProtobuf_fieldAccessorTable;
            fVar.m23256c(MediaRemoteMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            if (hasSendCommandMessage() && !getSendCommandMessage().isInitialized()) {
                return false;
            }
            if (hasSendCommandResultMessage() && !getSendCommandResultMessage().isInitialized()) {
                return false;
            }
            if (!hasSetStateMessage() || getSetStateMessage().isInitialized()) {
                return !hasSetDefaultSupportedCommandsMessage() || getSetDefaultSupportedCommandsMessage().isInitialized();
            }
            return false;
        }

        public Builder mergeClientUpdatesConfigMessage(ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobuf) {
            ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobuf2;
            C17934C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> c17934c0 = this.clientUpdatesConfigMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(clientUpdatesConfigurationProtobuf);
            } else if ((this.bitField0_ & 4096) == 0 || (clientUpdatesConfigurationProtobuf2 = this.clientUpdatesConfigMessage_) == null || clientUpdatesConfigurationProtobuf2 == ClientUpdatesConfigurationProtobuf.getDefaultInstance()) {
                this.clientUpdatesConfigMessage_ = clientUpdatesConfigurationProtobuf;
            } else {
                getClientUpdatesConfigMessageBuilder().mergeFrom(clientUpdatesConfigurationProtobuf);
            }
            this.bitField0_ |= 4096;
            onChanged();
            return this;
        }

        public Builder mergeConnectionState(SetConnectionStateMessageProtobuf setConnectionStateMessageProtobuf) {
            SetConnectionStateMessageProtobuf setConnectionStateMessageProtobuf2;
            C17934C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> c17934c0 = this.connectionStateBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(setConnectionStateMessageProtobuf);
            } else if ((this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0 || (setConnectionStateMessageProtobuf2 = this.connectionState_) == null || setConnectionStateMessageProtobuf2 == SetConnectionStateMessageProtobuf.getDefaultInstance()) {
                this.connectionState_ = setConnectionStateMessageProtobuf;
            } else {
                getConnectionStateBuilder().mergeFrom(setConnectionStateMessageProtobuf);
            }
            this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder mergeContentItemsChangedNotificationMessage(PlaybackQueueProtobuf playbackQueueProtobuf) {
            PlaybackQueueProtobuf playbackQueueProtobuf2;
            C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c17934c0 = this.contentItemsChangedNotificationMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(playbackQueueProtobuf);
            } else if ((this.bitField0_ & 1024) == 0 || (playbackQueueProtobuf2 = this.contentItemsChangedNotificationMessage_) == null || playbackQueueProtobuf2 == PlaybackQueueProtobuf.getDefaultInstance()) {
                this.contentItemsChangedNotificationMessage_ = playbackQueueProtobuf;
            } else {
                getContentItemsChangedNotificationMessageBuilder().mergeFrom(playbackQueueProtobuf);
            }
            this.bitField0_ |= 1024;
            onChanged();
            return this;
        }

        public Builder mergeDeviceInfoMessage(DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            DeviceInfoMessageProtobuf deviceInfoMessageProtobuf2;
            C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c17934c0 = this.deviceInfoMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(deviceInfoMessageProtobuf);
            } else if ((this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0 || (deviceInfoMessageProtobuf2 = this.deviceInfoMessage_) == null || deviceInfoMessageProtobuf2 == DeviceInfoMessageProtobuf.getDefaultInstance()) {
                this.deviceInfoMessage_ = deviceInfoMessageProtobuf;
            } else {
                getDeviceInfoMessageBuilder().mergeFrom(deviceInfoMessageProtobuf);
            }
            this.bitField0_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return this;
        }

        public Builder mergeError(ErrorProtobuf errorProtobuf) {
            ErrorProtobuf errorProtobuf2;
            C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c17934c0 = this.errorBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(errorProtobuf);
            } else if ((this.bitField0_ & 4194304) == 0 || (errorProtobuf2 = this.error_) == null || errorProtobuf2 == ErrorProtobuf.getDefaultInstance()) {
                this.error_ = errorProtobuf;
            } else {
                getErrorBuilder().mergeFrom(errorProtobuf);
            }
            this.bitField0_ |= 4194304;
            onChanged();
            return this;
        }

        public Builder mergeGetStateMessage(GetStateMessageProtobuf getStateMessageProtobuf) {
            GetStateMessageProtobuf getStateMessageProtobuf2;
            C17934C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> c17934c0 = this.getStateMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(getStateMessageProtobuf);
            } else if ((this.bitField0_ & 2097152) == 0 || (getStateMessageProtobuf2 = this.getStateMessage_) == null || getStateMessageProtobuf2 == GetStateMessageProtobuf.getDefaultInstance()) {
                this.getStateMessage_ = getStateMessageProtobuf;
            } else {
                getGetStateMessageBuilder().mergeFrom(getStateMessageProtobuf);
            }
            this.bitField0_ |= 2097152;
            onChanged();
            return this;
        }

        public Builder mergeGetVolumeMessage(GetVolumeMessageProtobuf getVolumeMessageProtobuf) {
            GetVolumeMessageProtobuf getVolumeMessageProtobuf2;
            C17934C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> c17934c0 = this.getVolumeMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(getVolumeMessageProtobuf);
            } else if ((this.bitField0_ & 32768) == 0 || (getVolumeMessageProtobuf2 = this.getVolumeMessage_) == null || getVolumeMessageProtobuf2 == GetVolumeMessageProtobuf.getDefaultInstance()) {
                this.getVolumeMessage_ = getVolumeMessageProtobuf;
            } else {
                getGetVolumeMessageBuilder().mergeFrom(getVolumeMessageProtobuf);
            }
            this.bitField0_ |= 32768;
            onChanged();
            return this;
        }

        public Builder mergeGetVolumeResultMessage(GetVolumeResultMessageProtobuf getVolumeResultMessageProtobuf) {
            GetVolumeResultMessageProtobuf getVolumeResultMessageProtobuf2;
            C17934C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> c17934c0 = this.getVolumeResultMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(getVolumeResultMessageProtobuf);
            } else if ((this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 || (getVolumeResultMessageProtobuf2 = this.getVolumeResultMessage_) == null || getVolumeResultMessageProtobuf2 == GetVolumeResultMessageProtobuf.getDefaultInstance()) {
                this.getVolumeResultMessage_ = getVolumeResultMessageProtobuf;
            } else {
                getGetVolumeResultMessageBuilder().mergeFrom(getVolumeResultMessageProtobuf);
            }
            this.bitField0_ |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            onChanged();
            return this;
        }

        public Builder mergeNotificationMessage(NotificationMessageProtobuf notificationMessageProtobuf) {
            NotificationMessageProtobuf notificationMessageProtobuf2;
            C17934C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> c17934c0 = this.notificationMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(notificationMessageProtobuf);
            } else if ((this.bitField0_ & 512) == 0 || (notificationMessageProtobuf2 = this.notificationMessage_) == null || notificationMessageProtobuf2 == NotificationMessageProtobuf.getDefaultInstance()) {
                this.notificationMessage_ = notificationMessageProtobuf;
            } else {
                getNotificationMessageBuilder().mergeFrom(notificationMessageProtobuf);
            }
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder mergePlaybackQueueRequest(PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf) {
            PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf2;
            C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c17934c0 = this.playbackQueueRequestBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(playbackQueueRequestProtobuf);
            } else if ((this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) == 0 || (playbackQueueRequestProtobuf2 = this.playbackQueueRequest_) == null || playbackQueueRequestProtobuf2 == PlaybackQueueRequestProtobuf.getDefaultInstance()) {
                this.playbackQueueRequest_ = playbackQueueRequestProtobuf;
            } else {
                getPlaybackQueueRequestBuilder().mergeFrom(playbackQueueRequestProtobuf);
            }
            this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        public Builder mergePlayerClientParticipantsUpdateMessage(PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf) {
            PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf2;
            C17934C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> c17934c0 = this.playerClientParticipantsUpdateMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(playerClientParticipantsUpdateMessageProtobuf);
            } else if ((this.bitField0_ & 8388608) == 0 || (playerClientParticipantsUpdateMessageProtobuf2 = this.playerClientParticipantsUpdateMessage_) == null || playerClientParticipantsUpdateMessageProtobuf2 == PlayerClientParticipantsUpdateMessageProtobuf.getDefaultInstance()) {
                this.playerClientParticipantsUpdateMessage_ = playerClientParticipantsUpdateMessageProtobuf;
            } else {
                getPlayerClientParticipantsUpdateMessageBuilder().mergeFrom(playerClientParticipantsUpdateMessageProtobuf);
            }
            this.bitField0_ |= 8388608;
            onChanged();
            return this;
        }

        public Builder mergeSendCommandMessage(SendCommandMessageProtobuf sendCommandMessageProtobuf) {
            SendCommandMessageProtobuf sendCommandMessageProtobuf2;
            C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c17934c0 = this.sendCommandMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(sendCommandMessageProtobuf);
            } else if ((this.bitField0_ & 64) == 0 || (sendCommandMessageProtobuf2 = this.sendCommandMessage_) == null || sendCommandMessageProtobuf2 == SendCommandMessageProtobuf.getDefaultInstance()) {
                this.sendCommandMessage_ = sendCommandMessageProtobuf;
            } else {
                getSendCommandMessageBuilder().mergeFrom(sendCommandMessageProtobuf);
            }
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder mergeSendCommandResultMessage(SendCommandResultMessageProtobuf sendCommandResultMessageProtobuf) {
            SendCommandResultMessageProtobuf sendCommandResultMessageProtobuf2;
            C17934C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> c17934c0 = this.sendCommandResultMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(sendCommandResultMessageProtobuf);
            } else if ((this.bitField0_ & 128) == 0 || (sendCommandResultMessageProtobuf2 = this.sendCommandResultMessage_) == null || sendCommandResultMessageProtobuf2 == SendCommandResultMessageProtobuf.getDefaultInstance()) {
                this.sendCommandResultMessage_ = sendCommandResultMessageProtobuf;
            } else {
                getSendCommandResultMessageBuilder().mergeFrom(sendCommandResultMessageProtobuf);
            }
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder mergeSetDefaultSupportedCommandsMessage(SetStateMessageProtobuf setStateMessageProtobuf) {
            SetStateMessageProtobuf setStateMessageProtobuf2;
            C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c17934c0 = this.setDefaultSupportedCommandsMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(setStateMessageProtobuf);
            } else if ((this.bitField0_ & 1048576) == 0 || (setStateMessageProtobuf2 = this.setDefaultSupportedCommandsMessage_) == null || setStateMessageProtobuf2 == SetStateMessageProtobuf.getDefaultInstance()) {
                this.setDefaultSupportedCommandsMessage_ = setStateMessageProtobuf;
            } else {
                getSetDefaultSupportedCommandsMessageBuilder().mergeFrom(setStateMessageProtobuf);
            }
            this.bitField0_ |= 1048576;
            onChanged();
            return this;
        }

        public Builder mergeSetStateMessage(SetStateMessageProtobuf setStateMessageProtobuf) {
            SetStateMessageProtobuf setStateMessageProtobuf2;
            C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c17934c0 = this.setStateMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(setStateMessageProtobuf);
            } else if ((this.bitField0_ & 256) == 0 || (setStateMessageProtobuf2 = this.setStateMessage_) == null || setStateMessageProtobuf2 == SetStateMessageProtobuf.getDefaultInstance()) {
                this.setStateMessage_ = setStateMessageProtobuf;
            } else {
                getSetStateMessageBuilder().mergeFrom(setStateMessageProtobuf);
            }
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder mergeSetVolumeMessage(SetVolumeMessageProtobuf setVolumeMessageProtobuf) {
            SetVolumeMessageProtobuf setVolumeMessageProtobuf2;
            C17934C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> c17934c0 = this.setVolumeMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(setVolumeMessageProtobuf);
            } else if ((this.bitField0_ & 131072) == 0 || (setVolumeMessageProtobuf2 = this.setVolumeMessage_) == null || setVolumeMessageProtobuf2 == SetVolumeMessageProtobuf.getDefaultInstance()) {
                this.setVolumeMessage_ = setVolumeMessageProtobuf;
            } else {
                getSetVolumeMessageBuilder().mergeFrom(setVolumeMessageProtobuf);
            }
            this.bitField0_ |= 131072;
            onChanged();
            return this;
        }

        public Builder mergeUpdateContentItemMessage(UpdateContentItemMessageProtobuf updateContentItemMessageProtobuf) {
            UpdateContentItemMessageProtobuf updateContentItemMessageProtobuf2;
            C17934C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> c17934c0 = this.updateContentItemMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(updateContentItemMessageProtobuf);
            } else if ((this.bitField0_ & 524288) == 0 || (updateContentItemMessageProtobuf2 = this.updateContentItemMessage_) == null || updateContentItemMessageProtobuf2 == UpdateContentItemMessageProtobuf.getDefaultInstance()) {
                this.updateContentItemMessage_ = updateContentItemMessageProtobuf;
            } else {
                getUpdateContentItemMessageBuilder().mergeFrom(updateContentItemMessageProtobuf);
            }
            this.bitField0_ |= 524288;
            onChanged();
            return this;
        }

        public Builder mergeVolumeDidChangeMessage(VolumeDidChangeMessageProtobuf volumeDidChangeMessageProtobuf) {
            VolumeDidChangeMessageProtobuf volumeDidChangeMessageProtobuf2;
            C17934C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> c17934c0 = this.volumeDidChangeMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(volumeDidChangeMessageProtobuf);
            } else if ((this.bitField0_ & 262144) == 0 || (volumeDidChangeMessageProtobuf2 = this.volumeDidChangeMessage_) == null || volumeDidChangeMessageProtobuf2 == VolumeDidChangeMessageProtobuf.getDefaultInstance()) {
                this.volumeDidChangeMessage_ = volumeDidChangeMessageProtobuf;
            } else {
                getVolumeDidChangeMessageBuilder().mergeFrom(volumeDidChangeMessageProtobuf);
            }
            this.bitField0_ |= 262144;
            onChanged();
            return this;
        }

        public Builder setAuthenticationToken(String str) {
            str.getClass();
            this.authenticationToken_ = str;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setAuthenticationTokenBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.authenticationToken_ = abstractC17989h;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setClientUpdatesConfigMessage(ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobuf) {
            C17934C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> c17934c0 = this.clientUpdatesConfigMessageBuilder_;
            if (c17934c0 == null) {
                clientUpdatesConfigurationProtobuf.getClass();
                this.clientUpdatesConfigMessage_ = clientUpdatesConfigurationProtobuf;
            } else {
                c17934c0.m23153i(clientUpdatesConfigurationProtobuf);
            }
            this.bitField0_ |= 4096;
            onChanged();
            return this;
        }

        public Builder setConnectionState(SetConnectionStateMessageProtobuf setConnectionStateMessageProtobuf) {
            C17934C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> c17934c0 = this.connectionStateBuilder_;
            if (c17934c0 == null) {
                setConnectionStateMessageProtobuf.getClass();
                this.connectionState_ = setConnectionStateMessageProtobuf;
            } else {
                c17934c0.m23153i(setConnectionStateMessageProtobuf);
            }
            this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder setContentItemsChangedNotificationMessage(PlaybackQueueProtobuf playbackQueueProtobuf) {
            C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c17934c0 = this.contentItemsChangedNotificationMessageBuilder_;
            if (c17934c0 == null) {
                playbackQueueProtobuf.getClass();
                this.contentItemsChangedNotificationMessage_ = playbackQueueProtobuf;
            } else {
                c17934c0.m23153i(playbackQueueProtobuf);
            }
            this.bitField0_ |= 1024;
            onChanged();
            return this;
        }

        public Builder setDeviceInfoMessage(DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c17934c0 = this.deviceInfoMessageBuilder_;
            if (c17934c0 == null) {
                deviceInfoMessageProtobuf.getClass();
                this.deviceInfoMessage_ = deviceInfoMessageProtobuf;
            } else {
                c17934c0.m23153i(deviceInfoMessageProtobuf);
            }
            this.bitField0_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return this;
        }

        public Builder setError(ErrorProtobuf errorProtobuf) {
            C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c17934c0 = this.errorBuilder_;
            if (c17934c0 == null) {
                errorProtobuf.getClass();
                this.error_ = errorProtobuf;
            } else {
                c17934c0.m23153i(errorProtobuf);
            }
            this.bitField0_ |= 4194304;
            onChanged();
            return this;
        }

        public Builder setErrorCode(int i10) {
            this.errorCode_ = i10;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setGetStateMessage(GetStateMessageProtobuf getStateMessageProtobuf) {
            C17934C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> c17934c0 = this.getStateMessageBuilder_;
            if (c17934c0 == null) {
                getStateMessageProtobuf.getClass();
                this.getStateMessage_ = getStateMessageProtobuf;
            } else {
                c17934c0.m23153i(getStateMessageProtobuf);
            }
            this.bitField0_ |= 2097152;
            onChanged();
            return this;
        }

        public Builder setGetVolumeMessage(GetVolumeMessageProtobuf getVolumeMessageProtobuf) {
            C17934C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> c17934c0 = this.getVolumeMessageBuilder_;
            if (c17934c0 == null) {
                getVolumeMessageProtobuf.getClass();
                this.getVolumeMessage_ = getVolumeMessageProtobuf;
            } else {
                c17934c0.m23153i(getVolumeMessageProtobuf);
            }
            this.bitField0_ |= 32768;
            onChanged();
            return this;
        }

        public Builder setGetVolumeResultMessage(GetVolumeResultMessageProtobuf getVolumeResultMessageProtobuf) {
            C17934C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> c17934c0 = this.getVolumeResultMessageBuilder_;
            if (c17934c0 == null) {
                getVolumeResultMessageProtobuf.getClass();
                this.getVolumeResultMessage_ = getVolumeResultMessageProtobuf;
            } else {
                c17934c0.m23153i(getVolumeResultMessageProtobuf);
            }
            this.bitField0_ |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            onChanged();
            return this;
        }

        public Builder setNotificationMessage(NotificationMessageProtobuf notificationMessageProtobuf) {
            C17934C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> c17934c0 = this.notificationMessageBuilder_;
            if (c17934c0 == null) {
                notificationMessageProtobuf.getClass();
                this.notificationMessage_ = notificationMessageProtobuf;
            } else {
                c17934c0.m23153i(notificationMessageProtobuf);
            }
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder setPlaybackQueueRequest(PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf) {
            C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c17934c0 = this.playbackQueueRequestBuilder_;
            if (c17934c0 == null) {
                playbackQueueRequestProtobuf.getClass();
                this.playbackQueueRequest_ = playbackQueueRequestProtobuf;
            } else {
                c17934c0.m23153i(playbackQueueRequestProtobuf);
            }
            this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        public Builder setPlayerClientParticipantsUpdateMessage(PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf) {
            C17934C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> c17934c0 = this.playerClientParticipantsUpdateMessageBuilder_;
            if (c17934c0 == null) {
                playerClientParticipantsUpdateMessageProtobuf.getClass();
                this.playerClientParticipantsUpdateMessage_ = playerClientParticipantsUpdateMessageProtobuf;
            } else {
                c17934c0.m23153i(playerClientParticipantsUpdateMessageProtobuf);
            }
            this.bitField0_ |= 8388608;
            onChanged();
            return this;
        }

        public Builder setReplyIdentifier(String str) {
            str.getClass();
            this.replyIdentifier_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setReplyIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.replyIdentifier_ = abstractC17989h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setSendCommandMessage(SendCommandMessageProtobuf sendCommandMessageProtobuf) {
            C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c17934c0 = this.sendCommandMessageBuilder_;
            if (c17934c0 == null) {
                sendCommandMessageProtobuf.getClass();
                this.sendCommandMessage_ = sendCommandMessageProtobuf;
            } else {
                c17934c0.m23153i(sendCommandMessageProtobuf);
            }
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setSendCommandResultMessage(SendCommandResultMessageProtobuf sendCommandResultMessageProtobuf) {
            C17934C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> c17934c0 = this.sendCommandResultMessageBuilder_;
            if (c17934c0 == null) {
                sendCommandResultMessageProtobuf.getClass();
                this.sendCommandResultMessage_ = sendCommandResultMessageProtobuf;
            } else {
                c17934c0.m23153i(sendCommandResultMessageProtobuf);
            }
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setSetDefaultSupportedCommandsMessage(SetStateMessageProtobuf setStateMessageProtobuf) {
            C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c17934c0 = this.setDefaultSupportedCommandsMessageBuilder_;
            if (c17934c0 == null) {
                setStateMessageProtobuf.getClass();
                this.setDefaultSupportedCommandsMessage_ = setStateMessageProtobuf;
            } else {
                c17934c0.m23153i(setStateMessageProtobuf);
            }
            this.bitField0_ |= 1048576;
            onChanged();
            return this;
        }

        public Builder setSetStateMessage(SetStateMessageProtobuf setStateMessageProtobuf) {
            C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c17934c0 = this.setStateMessageBuilder_;
            if (c17934c0 == null) {
                setStateMessageProtobuf.getClass();
                this.setStateMessage_ = setStateMessageProtobuf;
            } else {
                c17934c0.m23153i(setStateMessageProtobuf);
            }
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setSetVolumeMessage(SetVolumeMessageProtobuf setVolumeMessageProtobuf) {
            C17934C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> c17934c0 = this.setVolumeMessageBuilder_;
            if (c17934c0 == null) {
                setVolumeMessageProtobuf.getClass();
                this.setVolumeMessage_ = setVolumeMessageProtobuf;
            } else {
                c17934c0.m23153i(setVolumeMessageProtobuf);
            }
            this.bitField0_ |= 131072;
            onChanged();
            return this;
        }

        public Builder setTimestamp(long j10) {
            this.timestamp_ = j10;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setType(MediaRemoteMessageType mediaRemoteMessageType) {
            mediaRemoteMessageType.getClass();
            this.bitField0_ |= 1;
            this.type_ = mediaRemoteMessageType.getNumber();
            onChanged();
            return this;
        }

        public Builder setUniqueIdentifier(String str) {
            str.getClass();
            this.uniqueIdentifier_ = str;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setUniqueIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.uniqueIdentifier_ = abstractC17989h;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setUpdateContentItemMessage(UpdateContentItemMessageProtobuf updateContentItemMessageProtobuf) {
            C17934C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> c17934c0 = this.updateContentItemMessageBuilder_;
            if (c17934c0 == null) {
                updateContentItemMessageProtobuf.getClass();
                this.updateContentItemMessage_ = updateContentItemMessageProtobuf;
            } else {
                c17934c0.m23153i(updateContentItemMessageProtobuf);
            }
            this.bitField0_ |= 524288;
            onChanged();
            return this;
        }

        public Builder setVolumeDidChangeMessage(VolumeDidChangeMessageProtobuf volumeDidChangeMessageProtobuf) {
            C17934C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> c17934c0 = this.volumeDidChangeMessageBuilder_;
            if (c17934c0 == null) {
                volumeDidChangeMessageProtobuf.getClass();
                this.volumeDidChangeMessage_ = volumeDidChangeMessageProtobuf;
            } else {
                c17934c0.m23153i(volumeDidChangeMessageProtobuf);
            }
            this.bitField0_ |= 262144;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.type_ = 0;
            this.replyIdentifier_ = "";
            this.authenticationToken_ = "";
            this.uniqueIdentifier_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public MediaRemoteMessageProtobuf build() {
            MediaRemoteMessageProtobuf mediaRemoteMessageProtobufBuildPartial = buildPartial();
            if (mediaRemoteMessageProtobufBuildPartial.isInitialized()) {
                return mediaRemoteMessageProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) mediaRemoteMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public MediaRemoteMessageProtobuf buildPartial() {
            MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf = new MediaRemoteMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(mediaRemoteMessageProtobuf);
            }
            onBuilt();
            return mediaRemoteMessageProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public MediaRemoteMessageProtobuf getDefaultInstanceForType() {
            return MediaRemoteMessageProtobuf.getDefaultInstance();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder setField(C18007q.g gVar, Object obj) {
            return (Builder) super.setField(gVar, obj);
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public Builder mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
            return (Builder) super.mo32336setRepeatedField(gVar, i10, obj);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public final Builder setUnknownFields(C17954M0 c17954m0) {
            return (Builder) super.setUnknownFields(c17954m0);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clearOneof */
        public Builder mo32333clearOneof(C18007q.k kVar) {
            return (Builder) super.mo32333clearOneof(kVar);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final Builder mo32335mergeUnknownFields(C17954M0 c17954m0) {
            return (Builder) super.mo32335mergeUnknownFields(c17954m0);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clear */
        public Builder mo32332clear() {
            super.mo32332clear();
            this.bitField0_ = 0;
            this.type_ = 0;
            this.replyIdentifier_ = "";
            this.authenticationToken_ = "";
            this.errorCode_ = 0;
            this.timestamp_ = 0L;
            this.uniqueIdentifier_ = "";
            this.sendCommandMessage_ = null;
            C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c17934c0 = this.sendCommandMessageBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.sendCommandMessageBuilder_ = null;
            }
            this.sendCommandResultMessage_ = null;
            C17934C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> c17934c1 = this.sendCommandResultMessageBuilder_;
            if (c17934c1 != null) {
                c17934c1.f57109a = null;
                this.sendCommandResultMessageBuilder_ = null;
            }
            this.setStateMessage_ = null;
            C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c17934c2 = this.setStateMessageBuilder_;
            if (c17934c2 != null) {
                c17934c2.f57109a = null;
                this.setStateMessageBuilder_ = null;
            }
            this.notificationMessage_ = null;
            C17934C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> c17934c3 = this.notificationMessageBuilder_;
            if (c17934c3 != null) {
                c17934c3.f57109a = null;
                this.notificationMessageBuilder_ = null;
            }
            this.contentItemsChangedNotificationMessage_ = null;
            C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c17934c4 = this.contentItemsChangedNotificationMessageBuilder_;
            if (c17934c4 != null) {
                c17934c4.f57109a = null;
                this.contentItemsChangedNotificationMessageBuilder_ = null;
            }
            this.deviceInfoMessage_ = null;
            C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c17934c5 = this.deviceInfoMessageBuilder_;
            if (c17934c5 != null) {
                c17934c5.f57109a = null;
                this.deviceInfoMessageBuilder_ = null;
            }
            this.clientUpdatesConfigMessage_ = null;
            C17934C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> c17934c6 = this.clientUpdatesConfigMessageBuilder_;
            if (c17934c6 != null) {
                c17934c6.f57109a = null;
                this.clientUpdatesConfigMessageBuilder_ = null;
            }
            this.playbackQueueRequest_ = null;
            C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c17934c7 = this.playbackQueueRequestBuilder_;
            if (c17934c7 != null) {
                c17934c7.f57109a = null;
                this.playbackQueueRequestBuilder_ = null;
            }
            this.connectionState_ = null;
            C17934C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> c17934c8 = this.connectionStateBuilder_;
            if (c17934c8 != null) {
                c17934c8.f57109a = null;
                this.connectionStateBuilder_ = null;
            }
            this.getVolumeMessage_ = null;
            C17934C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> c17934c9 = this.getVolumeMessageBuilder_;
            if (c17934c9 != null) {
                c17934c9.f57109a = null;
                this.getVolumeMessageBuilder_ = null;
            }
            this.getVolumeResultMessage_ = null;
            C17934C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> c17934c10 = this.getVolumeResultMessageBuilder_;
            if (c17934c10 != null) {
                c17934c10.f57109a = null;
                this.getVolumeResultMessageBuilder_ = null;
            }
            this.setVolumeMessage_ = null;
            C17934C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> c17934c11 = this.setVolumeMessageBuilder_;
            if (c17934c11 != null) {
                c17934c11.f57109a = null;
                this.setVolumeMessageBuilder_ = null;
            }
            this.volumeDidChangeMessage_ = null;
            C17934C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> c17934c12 = this.volumeDidChangeMessageBuilder_;
            if (c17934c12 != null) {
                c17934c12.f57109a = null;
                this.volumeDidChangeMessageBuilder_ = null;
            }
            this.updateContentItemMessage_ = null;
            C17934C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> c17934c13 = this.updateContentItemMessageBuilder_;
            if (c17934c13 != null) {
                c17934c13.f57109a = null;
                this.updateContentItemMessageBuilder_ = null;
            }
            this.setDefaultSupportedCommandsMessage_ = null;
            C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c17934c14 = this.setDefaultSupportedCommandsMessageBuilder_;
            if (c17934c14 != null) {
                c17934c14.f57109a = null;
                this.setDefaultSupportedCommandsMessageBuilder_ = null;
            }
            this.getStateMessage_ = null;
            C17934C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> c17934c15 = this.getStateMessageBuilder_;
            if (c17934c15 != null) {
                c17934c15.f57109a = null;
                this.getStateMessageBuilder_ = null;
            }
            this.error_ = null;
            C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c17934c16 = this.errorBuilder_;
            if (c17934c16 != null) {
                c17934c16.f57109a = null;
                this.errorBuilder_ = null;
            }
            this.playerClientParticipantsUpdateMessage_ = null;
            C17934C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> c17934c17 = this.playerClientParticipantsUpdateMessageBuilder_;
            if (c17934c17 != null) {
                c17934c17.f57109a = null;
                this.playerClientParticipantsUpdateMessageBuilder_ = null;
            }
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof MediaRemoteMessageProtobuf) {
                return mergeFrom((MediaRemoteMessageProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setClientUpdatesConfigMessage(ClientUpdatesConfigurationProtobuf.Builder builder) {
            C17934C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> c17934c0 = this.clientUpdatesConfigMessageBuilder_;
            if (c17934c0 == null) {
                this.clientUpdatesConfigMessage_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 4096;
            onChanged();
            return this;
        }

        public Builder setConnectionState(SetConnectionStateMessageProtobuf.Builder builder) {
            C17934C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> c17934c0 = this.connectionStateBuilder_;
            if (c17934c0 == null) {
                this.connectionState_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder setContentItemsChangedNotificationMessage(PlaybackQueueProtobuf.Builder builder) {
            C17934C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c17934c0 = this.contentItemsChangedNotificationMessageBuilder_;
            if (c17934c0 == null) {
                this.contentItemsChangedNotificationMessage_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 1024;
            onChanged();
            return this;
        }

        public Builder setDeviceInfoMessage(DeviceInfoMessageProtobuf.Builder builder) {
            C17934C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c17934c0 = this.deviceInfoMessageBuilder_;
            if (c17934c0 == null) {
                this.deviceInfoMessage_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return this;
        }

        public Builder setError(ErrorProtobuf.Builder builder) {
            C17934C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c17934c0 = this.errorBuilder_;
            if (c17934c0 == null) {
                this.error_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 4194304;
            onChanged();
            return this;
        }

        public Builder setGetStateMessage(GetStateMessageProtobuf.Builder builder) {
            C17934C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> c17934c0 = this.getStateMessageBuilder_;
            if (c17934c0 == null) {
                this.getStateMessage_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 2097152;
            onChanged();
            return this;
        }

        public Builder setGetVolumeMessage(GetVolumeMessageProtobuf.Builder builder) {
            C17934C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> c17934c0 = this.getVolumeMessageBuilder_;
            if (c17934c0 == null) {
                this.getVolumeMessage_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 32768;
            onChanged();
            return this;
        }

        public Builder setGetVolumeResultMessage(GetVolumeResultMessageProtobuf.Builder builder) {
            C17934C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> c17934c0 = this.getVolumeResultMessageBuilder_;
            if (c17934c0 == null) {
                this.getVolumeResultMessage_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            onChanged();
            return this;
        }

        public Builder setNotificationMessage(NotificationMessageProtobuf.Builder builder) {
            C17934C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> c17934c0 = this.notificationMessageBuilder_;
            if (c17934c0 == null) {
                this.notificationMessage_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder setPlaybackQueueRequest(PlaybackQueueRequestProtobuf.Builder builder) {
            C17934C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c17934c0 = this.playbackQueueRequestBuilder_;
            if (c17934c0 == null) {
                this.playbackQueueRequest_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        public Builder setPlayerClientParticipantsUpdateMessage(PlayerClientParticipantsUpdateMessageProtobuf.Builder builder) {
            C17934C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> c17934c0 = this.playerClientParticipantsUpdateMessageBuilder_;
            if (c17934c0 == null) {
                this.playerClientParticipantsUpdateMessage_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 8388608;
            onChanged();
            return this;
        }

        public Builder setSendCommandMessage(SendCommandMessageProtobuf.Builder builder) {
            C17934C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c17934c0 = this.sendCommandMessageBuilder_;
            if (c17934c0 == null) {
                this.sendCommandMessage_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setSendCommandResultMessage(SendCommandResultMessageProtobuf.Builder builder) {
            C17934C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> c17934c0 = this.sendCommandResultMessageBuilder_;
            if (c17934c0 == null) {
                this.sendCommandResultMessage_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setSetDefaultSupportedCommandsMessage(SetStateMessageProtobuf.Builder builder) {
            C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c17934c0 = this.setDefaultSupportedCommandsMessageBuilder_;
            if (c17934c0 == null) {
                this.setDefaultSupportedCommandsMessage_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 1048576;
            onChanged();
            return this;
        }

        public Builder setSetStateMessage(SetStateMessageProtobuf.Builder builder) {
            C17934C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c17934c0 = this.setStateMessageBuilder_;
            if (c17934c0 == null) {
                this.setStateMessage_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setSetVolumeMessage(SetVolumeMessageProtobuf.Builder builder) {
            C17934C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> c17934c0 = this.setVolumeMessageBuilder_;
            if (c17934c0 == null) {
                this.setVolumeMessage_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 131072;
            onChanged();
            return this;
        }

        public Builder setUpdateContentItemMessage(UpdateContentItemMessageProtobuf.Builder builder) {
            C17934C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> c17934c0 = this.updateContentItemMessageBuilder_;
            if (c17934c0 == null) {
                this.updateContentItemMessage_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 524288;
            onChanged();
            return this;
        }

        public Builder setVolumeDidChangeMessage(VolumeDidChangeMessageProtobuf.Builder builder) {
            C17934C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> c17934c0 = this.volumeDidChangeMessageBuilder_;
            if (c17934c0 == null) {
                this.volumeDidChangeMessage_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 262144;
            onChanged();
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.type_ = 0;
            this.replyIdentifier_ = "";
            this.authenticationToken_ = "";
            this.uniqueIdentifier_ = "";
            maybeForceBuilderInitialization();
        }

        public Builder mergeFrom(MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf) {
            if (mediaRemoteMessageProtobuf == MediaRemoteMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (mediaRemoteMessageProtobuf.hasType()) {
                setType(mediaRemoteMessageProtobuf.getType());
            }
            if (mediaRemoteMessageProtobuf.hasReplyIdentifier()) {
                this.replyIdentifier_ = mediaRemoteMessageProtobuf.replyIdentifier_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (mediaRemoteMessageProtobuf.hasAuthenticationToken()) {
                this.authenticationToken_ = mediaRemoteMessageProtobuf.authenticationToken_;
                this.bitField0_ |= 4;
                onChanged();
            }
            if (mediaRemoteMessageProtobuf.hasErrorCode()) {
                setErrorCode(mediaRemoteMessageProtobuf.getErrorCode());
            }
            if (mediaRemoteMessageProtobuf.hasTimestamp()) {
                setTimestamp(mediaRemoteMessageProtobuf.getTimestamp());
            }
            if (mediaRemoteMessageProtobuf.hasUniqueIdentifier()) {
                this.uniqueIdentifier_ = mediaRemoteMessageProtobuf.uniqueIdentifier_;
                this.bitField0_ |= 32;
                onChanged();
            }
            if (mediaRemoteMessageProtobuf.hasSendCommandMessage()) {
                mergeSendCommandMessage(mediaRemoteMessageProtobuf.getSendCommandMessage());
            }
            if (mediaRemoteMessageProtobuf.hasSendCommandResultMessage()) {
                mergeSendCommandResultMessage(mediaRemoteMessageProtobuf.getSendCommandResultMessage());
            }
            if (mediaRemoteMessageProtobuf.hasSetStateMessage()) {
                mergeSetStateMessage(mediaRemoteMessageProtobuf.getSetStateMessage());
            }
            if (mediaRemoteMessageProtobuf.hasNotificationMessage()) {
                mergeNotificationMessage(mediaRemoteMessageProtobuf.getNotificationMessage());
            }
            if (mediaRemoteMessageProtobuf.hasContentItemsChangedNotificationMessage()) {
                mergeContentItemsChangedNotificationMessage(mediaRemoteMessageProtobuf.getContentItemsChangedNotificationMessage());
            }
            if (mediaRemoteMessageProtobuf.hasDeviceInfoMessage()) {
                mergeDeviceInfoMessage(mediaRemoteMessageProtobuf.getDeviceInfoMessage());
            }
            if (mediaRemoteMessageProtobuf.hasClientUpdatesConfigMessage()) {
                mergeClientUpdatesConfigMessage(mediaRemoteMessageProtobuf.getClientUpdatesConfigMessage());
            }
            if (mediaRemoteMessageProtobuf.hasPlaybackQueueRequest()) {
                mergePlaybackQueueRequest(mediaRemoteMessageProtobuf.getPlaybackQueueRequest());
            }
            if (mediaRemoteMessageProtobuf.hasConnectionState()) {
                mergeConnectionState(mediaRemoteMessageProtobuf.getConnectionState());
            }
            if (mediaRemoteMessageProtobuf.hasGetVolumeMessage()) {
                mergeGetVolumeMessage(mediaRemoteMessageProtobuf.getGetVolumeMessage());
            }
            if (mediaRemoteMessageProtobuf.hasGetVolumeResultMessage()) {
                mergeGetVolumeResultMessage(mediaRemoteMessageProtobuf.getGetVolumeResultMessage());
            }
            if (mediaRemoteMessageProtobuf.hasSetVolumeMessage()) {
                mergeSetVolumeMessage(mediaRemoteMessageProtobuf.getSetVolumeMessage());
            }
            if (mediaRemoteMessageProtobuf.hasVolumeDidChangeMessage()) {
                mergeVolumeDidChangeMessage(mediaRemoteMessageProtobuf.getVolumeDidChangeMessage());
            }
            if (mediaRemoteMessageProtobuf.hasUpdateContentItemMessage()) {
                mergeUpdateContentItemMessage(mediaRemoteMessageProtobuf.getUpdateContentItemMessage());
            }
            if (mediaRemoteMessageProtobuf.hasSetDefaultSupportedCommandsMessage()) {
                mergeSetDefaultSupportedCommandsMessage(mediaRemoteMessageProtobuf.getSetDefaultSupportedCommandsMessage());
            }
            if (mediaRemoteMessageProtobuf.hasGetStateMessage()) {
                mergeGetStateMessage(mediaRemoteMessageProtobuf.getGetStateMessage());
            }
            if (mediaRemoteMessageProtobuf.hasError()) {
                mergeError(mediaRemoteMessageProtobuf.getError());
            }
            if (mediaRemoteMessageProtobuf.hasPlayerClientParticipantsUpdateMessage()) {
                mergePlayerClientParticipantsUpdateMessage(mediaRemoteMessageProtobuf.getPlayerClientParticipantsUpdateMessage());
            }
            mo32335mergeUnknownFields(mediaRemoteMessageProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
        public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            c18021x.getClass();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iMo23461F = abstractC17991i.mo23461F();
                        switch (iMo23461F) {
                            case 0:
                                break;
                            case 8:
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (MediaRemoteMessageType.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(1, iMo23475o);
                                } else {
                                    this.type_ = iMo23475o;
                                    this.bitField0_ |= 1;
                                    continue;
                                }
                                break;
                            case 18:
                                this.replyIdentifier_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                                continue;
                            case 26:
                                this.authenticationToken_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 4;
                                continue;
                            case 32:
                                this.errorCode_ = abstractC17991i.mo23462G();
                                this.bitField0_ |= 8;
                                continue;
                            case 40:
                                this.timestamp_ = abstractC17991i.mo23463H();
                                this.bitField0_ |= 16;
                                continue;
                            case 50:
                                abstractC17991i.mo23483w(getSendCommandMessageFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 64;
                                continue;
                            case 58:
                                abstractC17991i.mo23483w(getSendCommandResultMessageFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 128;
                                continue;
                            case 66:
                                abstractC17991i.mo23483w(getGetStateMessageFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 2097152;
                                continue;
                            case 74:
                                abstractC17991i.mo23483w(getSetStateMessageFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 256;
                                continue;
                            case 130:
                                abstractC17991i.mo23483w(getNotificationMessageFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 512;
                                continue;
                            case 138:
                                abstractC17991i.mo23483w(getContentItemsChangedNotificationMessageFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 1024;
                                continue;
                            case C13449BR.heroArtwork /* 162 */:
                                abstractC17991i.mo23483w(getDeviceInfoMessageFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                                continue;
                            case C13449BR.hideEllipse /* 170 */:
                                abstractC17991i.mo23483w(getClientUpdatesConfigMessageFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 4096;
                                continue;
                            case C13449BR.navTabsHeight /* 298 */:
                                abstractC17991i.mo23483w(getPlaybackQueueRequestFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= C16311C.ROLE_FLAG_EASY_TO_READ;
                                continue;
                            case 338:
                                abstractC17991i.mo23483w(getConnectionStateFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                                continue;
                            case C13449BR.subtitleResId /* 426 */:
                                abstractC17991i.mo23483w(getGetVolumeMessageFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 32768;
                                continue;
                            case C13449BR.thumbnailImageUrl /* 434 */:
                                abstractC17991i.mo23483w(getGetVolumeResultMessageFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                                continue;
                            case C13449BR.titleExistsInImage /* 442 */:
                                abstractC17991i.mo23483w(getSetVolumeMessageFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 131072;
                                continue;
                            case C13449BR.trackProfileOwner /* 450 */:
                                abstractC17991i.mo23483w(getVolumeDidChangeMessageFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 262144;
                                continue;
                            case 482:
                                abstractC17991i.mo23483w(getUpdateContentItemMessageFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 524288;
                                continue;
                            case 602:
                                abstractC17991i.mo23483w(getSetDefaultSupportedCommandsMessageFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 1048576;
                                continue;
                            case 682:
                                this.uniqueIdentifier_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 32;
                                continue;
                            case 746:
                                abstractC17991i.mo23483w(getErrorFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 4194304;
                                continue;
                            case 826:
                                abstractC17991i.mo23483w(getPlayerClientParticipantsUpdateMessageFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 8388608;
                                continue;
                            default:
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                    break;
                                }
                                break;
                        }
                        z10 = true;
                    } catch (C17951L e10) {
                        throw e10.m23291i();
                    }
                } catch (Throwable th2) {
                    onChanged();
                    throw th2;
                }
            }
            onChanged();
            return this;
        }
    }

    public /* synthetic */ MediaRemoteMessageProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static MediaRemoteMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRMediaRemoteMessageProto.internal_static_MediaRemoteMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static MediaRemoteMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (MediaRemoteMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static MediaRemoteMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<MediaRemoteMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MediaRemoteMessageProtobuf)) {
            return super.equals(obj);
        }
        MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf = (MediaRemoteMessageProtobuf) obj;
        if (hasType() != mediaRemoteMessageProtobuf.hasType()) {
            return false;
        }
        if ((hasType() && this.type_ != mediaRemoteMessageProtobuf.type_) || hasReplyIdentifier() != mediaRemoteMessageProtobuf.hasReplyIdentifier()) {
            return false;
        }
        if ((hasReplyIdentifier() && !getReplyIdentifier().equals(mediaRemoteMessageProtobuf.getReplyIdentifier())) || hasAuthenticationToken() != mediaRemoteMessageProtobuf.hasAuthenticationToken()) {
            return false;
        }
        if ((hasAuthenticationToken() && !getAuthenticationToken().equals(mediaRemoteMessageProtobuf.getAuthenticationToken())) || hasErrorCode() != mediaRemoteMessageProtobuf.hasErrorCode()) {
            return false;
        }
        if ((hasErrorCode() && getErrorCode() != mediaRemoteMessageProtobuf.getErrorCode()) || hasTimestamp() != mediaRemoteMessageProtobuf.hasTimestamp()) {
            return false;
        }
        if ((hasTimestamp() && getTimestamp() != mediaRemoteMessageProtobuf.getTimestamp()) || hasUniqueIdentifier() != mediaRemoteMessageProtobuf.hasUniqueIdentifier()) {
            return false;
        }
        if ((hasUniqueIdentifier() && !getUniqueIdentifier().equals(mediaRemoteMessageProtobuf.getUniqueIdentifier())) || hasSendCommandMessage() != mediaRemoteMessageProtobuf.hasSendCommandMessage()) {
            return false;
        }
        if ((hasSendCommandMessage() && !getSendCommandMessage().equals(mediaRemoteMessageProtobuf.getSendCommandMessage())) || hasSendCommandResultMessage() != mediaRemoteMessageProtobuf.hasSendCommandResultMessage()) {
            return false;
        }
        if ((hasSendCommandResultMessage() && !getSendCommandResultMessage().equals(mediaRemoteMessageProtobuf.getSendCommandResultMessage())) || hasSetStateMessage() != mediaRemoteMessageProtobuf.hasSetStateMessage()) {
            return false;
        }
        if ((hasSetStateMessage() && !getSetStateMessage().equals(mediaRemoteMessageProtobuf.getSetStateMessage())) || hasNotificationMessage() != mediaRemoteMessageProtobuf.hasNotificationMessage()) {
            return false;
        }
        if ((hasNotificationMessage() && !getNotificationMessage().equals(mediaRemoteMessageProtobuf.getNotificationMessage())) || hasContentItemsChangedNotificationMessage() != mediaRemoteMessageProtobuf.hasContentItemsChangedNotificationMessage()) {
            return false;
        }
        if ((hasContentItemsChangedNotificationMessage() && !getContentItemsChangedNotificationMessage().equals(mediaRemoteMessageProtobuf.getContentItemsChangedNotificationMessage())) || hasDeviceInfoMessage() != mediaRemoteMessageProtobuf.hasDeviceInfoMessage()) {
            return false;
        }
        if ((hasDeviceInfoMessage() && !getDeviceInfoMessage().equals(mediaRemoteMessageProtobuf.getDeviceInfoMessage())) || hasClientUpdatesConfigMessage() != mediaRemoteMessageProtobuf.hasClientUpdatesConfigMessage()) {
            return false;
        }
        if ((hasClientUpdatesConfigMessage() && !getClientUpdatesConfigMessage().equals(mediaRemoteMessageProtobuf.getClientUpdatesConfigMessage())) || hasPlaybackQueueRequest() != mediaRemoteMessageProtobuf.hasPlaybackQueueRequest()) {
            return false;
        }
        if ((hasPlaybackQueueRequest() && !getPlaybackQueueRequest().equals(mediaRemoteMessageProtobuf.getPlaybackQueueRequest())) || hasConnectionState() != mediaRemoteMessageProtobuf.hasConnectionState()) {
            return false;
        }
        if ((hasConnectionState() && !getConnectionState().equals(mediaRemoteMessageProtobuf.getConnectionState())) || hasGetVolumeMessage() != mediaRemoteMessageProtobuf.hasGetVolumeMessage()) {
            return false;
        }
        if ((hasGetVolumeMessage() && !getGetVolumeMessage().equals(mediaRemoteMessageProtobuf.getGetVolumeMessage())) || hasGetVolumeResultMessage() != mediaRemoteMessageProtobuf.hasGetVolumeResultMessage()) {
            return false;
        }
        if ((hasGetVolumeResultMessage() && !getGetVolumeResultMessage().equals(mediaRemoteMessageProtobuf.getGetVolumeResultMessage())) || hasSetVolumeMessage() != mediaRemoteMessageProtobuf.hasSetVolumeMessage()) {
            return false;
        }
        if ((hasSetVolumeMessage() && !getSetVolumeMessage().equals(mediaRemoteMessageProtobuf.getSetVolumeMessage())) || hasVolumeDidChangeMessage() != mediaRemoteMessageProtobuf.hasVolumeDidChangeMessage()) {
            return false;
        }
        if ((hasVolumeDidChangeMessage() && !getVolumeDidChangeMessage().equals(mediaRemoteMessageProtobuf.getVolumeDidChangeMessage())) || hasUpdateContentItemMessage() != mediaRemoteMessageProtobuf.hasUpdateContentItemMessage()) {
            return false;
        }
        if ((hasUpdateContentItemMessage() && !getUpdateContentItemMessage().equals(mediaRemoteMessageProtobuf.getUpdateContentItemMessage())) || hasSetDefaultSupportedCommandsMessage() != mediaRemoteMessageProtobuf.hasSetDefaultSupportedCommandsMessage()) {
            return false;
        }
        if ((hasSetDefaultSupportedCommandsMessage() && !getSetDefaultSupportedCommandsMessage().equals(mediaRemoteMessageProtobuf.getSetDefaultSupportedCommandsMessage())) || hasGetStateMessage() != mediaRemoteMessageProtobuf.hasGetStateMessage()) {
            return false;
        }
        if ((hasGetStateMessage() && !getGetStateMessage().equals(mediaRemoteMessageProtobuf.getGetStateMessage())) || hasError() != mediaRemoteMessageProtobuf.hasError()) {
            return false;
        }
        if ((!hasError() || getError().equals(mediaRemoteMessageProtobuf.getError())) && hasPlayerClientParticipantsUpdateMessage() == mediaRemoteMessageProtobuf.hasPlayerClientParticipantsUpdateMessage()) {
            return (!hasPlayerClientParticipantsUpdateMessage() || getPlayerClientParticipantsUpdateMessage().equals(mediaRemoteMessageProtobuf.getPlayerClientParticipantsUpdateMessage())) && getUnknownFields().equals(mediaRemoteMessageProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public String getAuthenticationToken() {
        Object obj = this.authenticationToken_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.authenticationToken_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public AbstractC17989h getAuthenticationTokenBytes() {
        Object obj = this.authenticationToken_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.authenticationToken_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public ClientUpdatesConfigurationProtobuf getClientUpdatesConfigMessage() {
        ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobuf = this.clientUpdatesConfigMessage_;
        return clientUpdatesConfigurationProtobuf == null ? ClientUpdatesConfigurationProtobuf.getDefaultInstance() : clientUpdatesConfigurationProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public ClientUpdatesConfigurationProtobufOrBuilder getClientUpdatesConfigMessageOrBuilder() {
        ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobuf = this.clientUpdatesConfigMessage_;
        return clientUpdatesConfigurationProtobuf == null ? ClientUpdatesConfigurationProtobuf.getDefaultInstance() : clientUpdatesConfigurationProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public SetConnectionStateMessageProtobuf getConnectionState() {
        SetConnectionStateMessageProtobuf setConnectionStateMessageProtobuf = this.connectionState_;
        return setConnectionStateMessageProtobuf == null ? SetConnectionStateMessageProtobuf.getDefaultInstance() : setConnectionStateMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public SetConnectionStateMessageProtobufOrBuilder getConnectionStateOrBuilder() {
        SetConnectionStateMessageProtobuf setConnectionStateMessageProtobuf = this.connectionState_;
        return setConnectionStateMessageProtobuf == null ? SetConnectionStateMessageProtobuf.getDefaultInstance() : setConnectionStateMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public PlaybackQueueProtobuf getContentItemsChangedNotificationMessage() {
        PlaybackQueueProtobuf playbackQueueProtobuf = this.contentItemsChangedNotificationMessage_;
        return playbackQueueProtobuf == null ? PlaybackQueueProtobuf.getDefaultInstance() : playbackQueueProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public PlaybackQueueProtobufOrBuilder getContentItemsChangedNotificationMessageOrBuilder() {
        PlaybackQueueProtobuf playbackQueueProtobuf = this.contentItemsChangedNotificationMessage_;
        return playbackQueueProtobuf == null ? PlaybackQueueProtobuf.getDefaultInstance() : playbackQueueProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public DeviceInfoMessageProtobuf getDeviceInfoMessage() {
        DeviceInfoMessageProtobuf deviceInfoMessageProtobuf = this.deviceInfoMessage_;
        return deviceInfoMessageProtobuf == null ? DeviceInfoMessageProtobuf.getDefaultInstance() : deviceInfoMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public DeviceInfoMessageProtobufOrBuilder getDeviceInfoMessageOrBuilder() {
        DeviceInfoMessageProtobuf deviceInfoMessageProtobuf = this.deviceInfoMessage_;
        return deviceInfoMessageProtobuf == null ? DeviceInfoMessageProtobuf.getDefaultInstance() : deviceInfoMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public ErrorProtobuf getError() {
        ErrorProtobuf errorProtobuf = this.error_;
        return errorProtobuf == null ? ErrorProtobuf.getDefaultInstance() : errorProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public int getErrorCode() {
        return this.errorCode_;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public ErrorProtobufOrBuilder getErrorOrBuilder() {
        ErrorProtobuf errorProtobuf = this.error_;
        return errorProtobuf == null ? ErrorProtobuf.getDefaultInstance() : errorProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public GetStateMessageProtobuf getGetStateMessage() {
        GetStateMessageProtobuf getStateMessageProtobuf = this.getStateMessage_;
        return getStateMessageProtobuf == null ? GetStateMessageProtobuf.getDefaultInstance() : getStateMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public GetStateMessageProtobufOrBuilder getGetStateMessageOrBuilder() {
        GetStateMessageProtobuf getStateMessageProtobuf = this.getStateMessage_;
        return getStateMessageProtobuf == null ? GetStateMessageProtobuf.getDefaultInstance() : getStateMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public GetVolumeMessageProtobuf getGetVolumeMessage() {
        GetVolumeMessageProtobuf getVolumeMessageProtobuf = this.getVolumeMessage_;
        return getVolumeMessageProtobuf == null ? GetVolumeMessageProtobuf.getDefaultInstance() : getVolumeMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public GetVolumeMessageProtobufOrBuilder getGetVolumeMessageOrBuilder() {
        GetVolumeMessageProtobuf getVolumeMessageProtobuf = this.getVolumeMessage_;
        return getVolumeMessageProtobuf == null ? GetVolumeMessageProtobuf.getDefaultInstance() : getVolumeMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public GetVolumeResultMessageProtobuf getGetVolumeResultMessage() {
        GetVolumeResultMessageProtobuf getVolumeResultMessageProtobuf = this.getVolumeResultMessage_;
        return getVolumeResultMessageProtobuf == null ? GetVolumeResultMessageProtobuf.getDefaultInstance() : getVolumeResultMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public GetVolumeResultMessageProtobufOrBuilder getGetVolumeResultMessageOrBuilder() {
        GetVolumeResultMessageProtobuf getVolumeResultMessageProtobuf = this.getVolumeResultMessage_;
        return getVolumeResultMessageProtobuf == null ? GetVolumeResultMessageProtobuf.getDefaultInstance() : getVolumeResultMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public NotificationMessageProtobuf getNotificationMessage() {
        NotificationMessageProtobuf notificationMessageProtobuf = this.notificationMessage_;
        return notificationMessageProtobuf == null ? NotificationMessageProtobuf.getDefaultInstance() : notificationMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public NotificationMessageProtobufOrBuilder getNotificationMessageOrBuilder() {
        NotificationMessageProtobuf notificationMessageProtobuf = this.notificationMessage_;
        return notificationMessageProtobuf == null ? NotificationMessageProtobuf.getDefaultInstance() : notificationMessageProtobuf;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<MediaRemoteMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public PlaybackQueueRequestProtobuf getPlaybackQueueRequest() {
        PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf = this.playbackQueueRequest_;
        return playbackQueueRequestProtobuf == null ? PlaybackQueueRequestProtobuf.getDefaultInstance() : playbackQueueRequestProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public PlaybackQueueRequestProtobufOrBuilder getPlaybackQueueRequestOrBuilder() {
        PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf = this.playbackQueueRequest_;
        return playbackQueueRequestProtobuf == null ? PlaybackQueueRequestProtobuf.getDefaultInstance() : playbackQueueRequestProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public PlayerClientParticipantsUpdateMessageProtobuf getPlayerClientParticipantsUpdateMessage() {
        PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf = this.playerClientParticipantsUpdateMessage_;
        return playerClientParticipantsUpdateMessageProtobuf == null ? PlayerClientParticipantsUpdateMessageProtobuf.getDefaultInstance() : playerClientParticipantsUpdateMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public PlayerClientParticipantsUpdateMessageProtobufOrBuilder getPlayerClientParticipantsUpdateMessageOrBuilder() {
        PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf = this.playerClientParticipantsUpdateMessage_;
        return playerClientParticipantsUpdateMessageProtobuf == null ? PlayerClientParticipantsUpdateMessageProtobuf.getDefaultInstance() : playerClientParticipantsUpdateMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public String getReplyIdentifier() {
        Object obj = this.replyIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.replyIdentifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public AbstractC17989h getReplyIdentifierBytes() {
        Object obj = this.replyIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.replyIdentifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public SendCommandMessageProtobuf getSendCommandMessage() {
        SendCommandMessageProtobuf sendCommandMessageProtobuf = this.sendCommandMessage_;
        return sendCommandMessageProtobuf == null ? SendCommandMessageProtobuf.getDefaultInstance() : sendCommandMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public SendCommandMessageProtobufOrBuilder getSendCommandMessageOrBuilder() {
        SendCommandMessageProtobuf sendCommandMessageProtobuf = this.sendCommandMessage_;
        return sendCommandMessageProtobuf == null ? SendCommandMessageProtobuf.getDefaultInstance() : sendCommandMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public SendCommandResultMessageProtobuf getSendCommandResultMessage() {
        SendCommandResultMessageProtobuf sendCommandResultMessageProtobuf = this.sendCommandResultMessage_;
        return sendCommandResultMessageProtobuf == null ? SendCommandResultMessageProtobuf.getDefaultInstance() : sendCommandResultMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public SendCommandResultMessageProtobufOrBuilder getSendCommandResultMessageOrBuilder() {
        SendCommandResultMessageProtobuf sendCommandResultMessageProtobuf = this.sendCommandResultMessage_;
        return sendCommandResultMessageProtobuf == null ? SendCommandResultMessageProtobuf.getDefaultInstance() : sendCommandResultMessageProtobuf;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23563f = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23563f(1, this.type_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23563f += AbstractC17945I.computeStringSize(2, this.replyIdentifier_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23563f += AbstractC17945I.computeStringSize(3, this.authenticationToken_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iM23563f += AbstractC17995k.m23575r(4, this.errorCode_);
        }
        if ((this.bitField0_ & 16) != 0) {
            iM23563f += AbstractC17995k.m23577t(5, this.timestamp_);
        }
        if ((this.bitField0_ & 64) != 0) {
            iM23563f += AbstractC17995k.m23572o(6, getSendCommandMessage());
        }
        if ((this.bitField0_ & 128) != 0) {
            iM23563f += AbstractC17995k.m23572o(7, getSendCommandResultMessage());
        }
        if ((this.bitField0_ & 2097152) != 0) {
            iM23563f += AbstractC17995k.m23572o(8, getGetStateMessage());
        }
        if ((this.bitField0_ & 256) != 0) {
            iM23563f += AbstractC17995k.m23572o(9, getSetStateMessage());
        }
        if ((this.bitField0_ & 512) != 0) {
            iM23563f += AbstractC17995k.m23572o(16, getNotificationMessage());
        }
        if ((this.bitField0_ & 1024) != 0) {
            iM23563f += AbstractC17995k.m23572o(17, getContentItemsChangedNotificationMessage());
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            iM23563f += AbstractC17995k.m23572o(20, getDeviceInfoMessage());
        }
        if ((this.bitField0_ & 4096) != 0) {
            iM23563f += AbstractC17995k.m23572o(21, getClientUpdatesConfigMessage());
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
            iM23563f += AbstractC17995k.m23572o(37, getPlaybackQueueRequest());
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            iM23563f += AbstractC17995k.m23572o(42, getConnectionState());
        }
        if ((this.bitField0_ & 32768) != 0) {
            iM23563f += AbstractC17995k.m23572o(53, getGetVolumeMessage());
        }
        if ((this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            iM23563f += AbstractC17995k.m23572o(54, getGetVolumeResultMessage());
        }
        if ((this.bitField0_ & 131072) != 0) {
            iM23563f += AbstractC17995k.m23572o(55, getSetVolumeMessage());
        }
        if ((this.bitField0_ & 262144) != 0) {
            iM23563f += AbstractC17995k.m23572o(56, getVolumeDidChangeMessage());
        }
        if ((this.bitField0_ & 524288) != 0) {
            iM23563f += AbstractC17995k.m23572o(60, getUpdateContentItemMessage());
        }
        if ((this.bitField0_ & 1048576) != 0) {
            iM23563f += AbstractC17995k.m23572o(75, getSetDefaultSupportedCommandsMessage());
        }
        if ((this.bitField0_ & 32) != 0) {
            iM23563f += AbstractC17945I.computeStringSize(85, this.uniqueIdentifier_);
        }
        if ((this.bitField0_ & 4194304) != 0) {
            iM23563f += AbstractC17995k.m23572o(93, getError());
        }
        if ((this.bitField0_ & 8388608) != 0) {
            iM23563f += AbstractC17995k.m23572o(103, getPlayerClientParticipantsUpdateMessage());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23563f;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public SetStateMessageProtobuf getSetDefaultSupportedCommandsMessage() {
        SetStateMessageProtobuf setStateMessageProtobuf = this.setDefaultSupportedCommandsMessage_;
        return setStateMessageProtobuf == null ? SetStateMessageProtobuf.getDefaultInstance() : setStateMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public SetStateMessageProtobufOrBuilder getSetDefaultSupportedCommandsMessageOrBuilder() {
        SetStateMessageProtobuf setStateMessageProtobuf = this.setDefaultSupportedCommandsMessage_;
        return setStateMessageProtobuf == null ? SetStateMessageProtobuf.getDefaultInstance() : setStateMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public SetStateMessageProtobuf getSetStateMessage() {
        SetStateMessageProtobuf setStateMessageProtobuf = this.setStateMessage_;
        return setStateMessageProtobuf == null ? SetStateMessageProtobuf.getDefaultInstance() : setStateMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public SetStateMessageProtobufOrBuilder getSetStateMessageOrBuilder() {
        SetStateMessageProtobuf setStateMessageProtobuf = this.setStateMessage_;
        return setStateMessageProtobuf == null ? SetStateMessageProtobuf.getDefaultInstance() : setStateMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public SetVolumeMessageProtobuf getSetVolumeMessage() {
        SetVolumeMessageProtobuf setVolumeMessageProtobuf = this.setVolumeMessage_;
        return setVolumeMessageProtobuf == null ? SetVolumeMessageProtobuf.getDefaultInstance() : setVolumeMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public SetVolumeMessageProtobufOrBuilder getSetVolumeMessageOrBuilder() {
        SetVolumeMessageProtobuf setVolumeMessageProtobuf = this.setVolumeMessage_;
        return setVolumeMessageProtobuf == null ? SetVolumeMessageProtobuf.getDefaultInstance() : setVolumeMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public long getTimestamp() {
        return this.timestamp_;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public MediaRemoteMessageType getType() {
        MediaRemoteMessageType mediaRemoteMessageTypeForNumber = MediaRemoteMessageType.forNumber(this.type_);
        return mediaRemoteMessageTypeForNumber == null ? MediaRemoteMessageType.MediaRemoteMessageType_Unknown : mediaRemoteMessageTypeForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public String getUniqueIdentifier() {
        Object obj = this.uniqueIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.uniqueIdentifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public AbstractC17989h getUniqueIdentifierBytes() {
        Object obj = this.uniqueIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.uniqueIdentifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public UpdateContentItemMessageProtobuf getUpdateContentItemMessage() {
        UpdateContentItemMessageProtobuf updateContentItemMessageProtobuf = this.updateContentItemMessage_;
        return updateContentItemMessageProtobuf == null ? UpdateContentItemMessageProtobuf.getDefaultInstance() : updateContentItemMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public UpdateContentItemMessageProtobufOrBuilder getUpdateContentItemMessageOrBuilder() {
        UpdateContentItemMessageProtobuf updateContentItemMessageProtobuf = this.updateContentItemMessage_;
        return updateContentItemMessageProtobuf == null ? UpdateContentItemMessageProtobuf.getDefaultInstance() : updateContentItemMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public VolumeDidChangeMessageProtobuf getVolumeDidChangeMessage() {
        VolumeDidChangeMessageProtobuf volumeDidChangeMessageProtobuf = this.volumeDidChangeMessage_;
        return volumeDidChangeMessageProtobuf == null ? VolumeDidChangeMessageProtobuf.getDefaultInstance() : volumeDidChangeMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public VolumeDidChangeMessageProtobufOrBuilder getVolumeDidChangeMessageOrBuilder() {
        VolumeDidChangeMessageProtobuf volumeDidChangeMessageProtobuf = this.volumeDidChangeMessage_;
        return volumeDidChangeMessageProtobuf == null ? VolumeDidChangeMessageProtobuf.getDefaultInstance() : volumeDidChangeMessageProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasAuthenticationToken() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasClientUpdatesConfigMessage() {
        return (this.bitField0_ & 4096) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasConnectionState() {
        return (this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasContentItemsChangedNotificationMessage() {
        return (this.bitField0_ & 1024) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasDeviceInfoMessage() {
        return (this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasError() {
        return (this.bitField0_ & 4194304) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasErrorCode() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasGetStateMessage() {
        return (this.bitField0_ & 2097152) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasGetVolumeMessage() {
        return (this.bitField0_ & 32768) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasGetVolumeResultMessage() {
        return (this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasNotificationMessage() {
        return (this.bitField0_ & 512) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasPlaybackQueueRequest() {
        return (this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasPlayerClientParticipantsUpdateMessage() {
        return (this.bitField0_ & 8388608) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasReplyIdentifier() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasSendCommandMessage() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasSendCommandResultMessage() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasSetDefaultSupportedCommandsMessage() {
        return (this.bitField0_ & 1048576) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasSetStateMessage() {
        return (this.bitField0_ & 256) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasSetVolumeMessage() {
        return (this.bitField0_ & 131072) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasTimestamp() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasType() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasUniqueIdentifier() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasUpdateContentItemMessage() {
        return (this.bitField0_ & 524288) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasVolumeDidChangeMessage() {
        return (this.bitField0_ & 262144) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + this.type_;
        }
        if (hasReplyIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getReplyIdentifier().hashCode();
        }
        if (hasAuthenticationToken()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getAuthenticationToken().hashCode();
        }
        if (hasErrorCode()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getErrorCode();
        }
        if (hasTimestamp()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + C17949K.m23278c(getTimestamp());
        }
        if (hasUniqueIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 85, 53) + getUniqueIdentifier().hashCode();
        }
        if (hasSendCommandMessage()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + getSendCommandMessage().hashCode();
        }
        if (hasSendCommandResultMessage()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 7, 53) + getSendCommandResultMessage().hashCode();
        }
        if (hasSetStateMessage()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 9, 53) + getSetStateMessage().hashCode();
        }
        if (hasNotificationMessage()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 16, 53) + getNotificationMessage().hashCode();
        }
        if (hasContentItemsChangedNotificationMessage()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 17, 53) + getContentItemsChangedNotificationMessage().hashCode();
        }
        if (hasDeviceInfoMessage()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 20, 53) + getDeviceInfoMessage().hashCode();
        }
        if (hasClientUpdatesConfigMessage()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 21, 53) + getClientUpdatesConfigMessage().hashCode();
        }
        if (hasPlaybackQueueRequest()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 37, 53) + getPlaybackQueueRequest().hashCode();
        }
        if (hasConnectionState()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 42, 53) + getConnectionState().hashCode();
        }
        if (hasGetVolumeMessage()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 53, 53) + getGetVolumeMessage().hashCode();
        }
        if (hasGetVolumeResultMessage()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 54, 53) + getGetVolumeResultMessage().hashCode();
        }
        if (hasSetVolumeMessage()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 55, 53) + getSetVolumeMessage().hashCode();
        }
        if (hasVolumeDidChangeMessage()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 56, 53) + getVolumeDidChangeMessage().hashCode();
        }
        if (hasUpdateContentItemMessage()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 60, 53) + getUpdateContentItemMessage().hashCode();
        }
        if (hasSetDefaultSupportedCommandsMessage()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 75, 53) + getSetDefaultSupportedCommandsMessage().hashCode();
        }
        if (hasGetStateMessage()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 8, 53) + getGetStateMessage().hashCode();
        }
        if (hasError()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 93, 53) + getError().hashCode();
        }
        if (hasPlayerClientParticipantsUpdateMessage()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 103, 53) + getPlayerClientParticipantsUpdateMessage().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRMediaRemoteMessageProto.internal_static_MediaRemoteMessageProtobuf_fieldAccessorTable;
        fVar.m23256c(MediaRemoteMessageProtobuf.class, Builder.class);
        return fVar;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
        byte b10 = this.memoizedIsInitialized;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (hasSendCommandMessage() && !getSendCommandMessage().isInitialized()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        if (hasSendCommandResultMessage() && !getSendCommandResultMessage().isInitialized()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        if (hasSetStateMessage() && !getSetStateMessage().isInitialized()) {
            this.memoizedIsInitialized = (byte) 0;
            return false;
        }
        if (!hasSetDefaultSupportedCommandsMessage() || getSetDefaultSupportedCommandsMessage().isInitialized()) {
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }
        this.memoizedIsInitialized = (byte) 0;
        return false;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Object newInstance(AbstractC17945I.g gVar) {
        return new MediaRemoteMessageProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23586H(1, this.type_);
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 2, this.replyIdentifier_);
        }
        if ((this.bitField0_ & 4) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 3, this.authenticationToken_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC17995k.mo23596R(4, this.errorCode_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC17995k.mo23598T(5, this.timestamp_);
        }
        if ((this.bitField0_ & 64) != 0) {
            abstractC17995k.mo23588J(6, getSendCommandMessage());
        }
        if ((this.bitField0_ & 128) != 0) {
            abstractC17995k.mo23588J(7, getSendCommandResultMessage());
        }
        if ((this.bitField0_ & 2097152) != 0) {
            abstractC17995k.mo23588J(8, getGetStateMessage());
        }
        if ((this.bitField0_ & 256) != 0) {
            abstractC17995k.mo23588J(9, getSetStateMessage());
        }
        if ((this.bitField0_ & 512) != 0) {
            abstractC17995k.mo23588J(16, getNotificationMessage());
        }
        if ((this.bitField0_ & 1024) != 0) {
            abstractC17995k.mo23588J(17, getContentItemsChangedNotificationMessage());
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            abstractC17995k.mo23588J(20, getDeviceInfoMessage());
        }
        if ((this.bitField0_ & 4096) != 0) {
            abstractC17995k.mo23588J(21, getClientUpdatesConfigMessage());
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_EASY_TO_READ) != 0) {
            abstractC17995k.mo23588J(37, getPlaybackQueueRequest());
        }
        if ((this.bitField0_ & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            abstractC17995k.mo23588J(42, getConnectionState());
        }
        if ((this.bitField0_ & 32768) != 0) {
            abstractC17995k.mo23588J(53, getGetVolumeMessage());
        }
        if ((this.bitField0_ & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            abstractC17995k.mo23588J(54, getGetVolumeResultMessage());
        }
        if ((this.bitField0_ & 131072) != 0) {
            abstractC17995k.mo23588J(55, getSetVolumeMessage());
        }
        if ((this.bitField0_ & 262144) != 0) {
            abstractC17995k.mo23588J(56, getVolumeDidChangeMessage());
        }
        if ((this.bitField0_ & 524288) != 0) {
            abstractC17995k.mo23588J(60, getUpdateContentItemMessage());
        }
        if ((this.bitField0_ & 1048576) != 0) {
            abstractC17995k.mo23588J(75, getSetDefaultSupportedCommandsMessage());
        }
        if ((this.bitField0_ & 32) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 85, this.uniqueIdentifier_);
        }
        if ((this.bitField0_ & 4194304) != 0) {
            abstractC17995k.mo23588J(93, getError());
        }
        if ((this.bitField0_ & 8388608) != 0) {
            abstractC17995k.mo23588J(103, getPlayerClientParticipantsUpdateMessage());
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private MediaRemoteMessageProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.type_ = 0;
        this.replyIdentifier_ = "";
        this.authenticationToken_ = "";
        this.errorCode_ = 0;
        this.timestamp_ = 0L;
        this.uniqueIdentifier_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(mediaRemoteMessageProtobuf);
    }

    public static MediaRemoteMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static MediaRemoteMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (MediaRemoteMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static MediaRemoteMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public MediaRemoteMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static MediaRemoteMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static MediaRemoteMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static MediaRemoteMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static MediaRemoteMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (MediaRemoteMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static MediaRemoteMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (MediaRemoteMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    private MediaRemoteMessageProtobuf() {
        this.type_ = 0;
        this.replyIdentifier_ = "";
        this.authenticationToken_ = "";
        this.errorCode_ = 0;
        this.timestamp_ = 0L;
        this.uniqueIdentifier_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.type_ = 0;
        this.replyIdentifier_ = "";
        this.authenticationToken_ = "";
        this.uniqueIdentifier_ = "";
    }

    public static MediaRemoteMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (MediaRemoteMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static MediaRemoteMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (MediaRemoteMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
