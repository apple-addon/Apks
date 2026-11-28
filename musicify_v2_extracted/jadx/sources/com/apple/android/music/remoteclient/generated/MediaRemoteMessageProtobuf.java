package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4880c;
import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.AbstractC4892i;
import com.google.protobuf.AbstractC4896k;
import com.google.protobuf.C0;
import com.google.protobuf.C4908q;
import com.google.protobuf.C4919x;
import com.google.protobuf.I;
import com.google.protobuf.InterfaceC4883d0;
import com.google.protobuf.InterfaceC4912s0;
import com.google.protobuf.K;
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MediaRemoteMessageProtobuf extends I implements MediaRemoteMessageProtobufOrBuilder {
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
    public static final InterfaceC4912s0<MediaRemoteMessageProtobuf> PARSER = new AbstractC4880c<MediaRemoteMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public MediaRemoteMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = MediaRemoteMessageProtobuf.newBuilder();
            try {
                builderNewBuilder.mergeFrom(abstractC4892i, c4919x);
                return builderNewBuilder.buildPartial();
            } catch (K0 e10) {
                L lA = e10.a();
                lA.f55777a = builderNewBuilder.buildPartial();
                throw lA;
            } catch (L e11) {
                e11.f55777a = builderNewBuilder.buildPartial();
                throw e11;
            } catch (IOException e12) {
                L l = new L(e12);
                l.f55777a = builderNewBuilder.buildPartial();
                throw l;
            }
        }
    };

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements MediaRemoteMessageProtobufOrBuilder {
        private Object authenticationToken_;
        private int bitField0_;
        private C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> clientUpdatesConfigMessageBuilder_;
        private ClientUpdatesConfigurationProtobuf clientUpdatesConfigMessage_;
        private C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> connectionStateBuilder_;
        private SetConnectionStateMessageProtobuf connectionState_;
        private C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> contentItemsChangedNotificationMessageBuilder_;
        private PlaybackQueueProtobuf contentItemsChangedNotificationMessage_;
        private C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> deviceInfoMessageBuilder_;
        private DeviceInfoMessageProtobuf deviceInfoMessage_;
        private C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> errorBuilder_;
        private int errorCode_;
        private ErrorProtobuf error_;
        private C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> getStateMessageBuilder_;
        private GetStateMessageProtobuf getStateMessage_;
        private C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> getVolumeMessageBuilder_;
        private GetVolumeMessageProtobuf getVolumeMessage_;
        private C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> getVolumeResultMessageBuilder_;
        private GetVolumeResultMessageProtobuf getVolumeResultMessage_;
        private C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> notificationMessageBuilder_;
        private NotificationMessageProtobuf notificationMessage_;
        private C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> playbackQueueRequestBuilder_;
        private PlaybackQueueRequestProtobuf playbackQueueRequest_;
        private C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> playerClientParticipantsUpdateMessageBuilder_;
        private PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessage_;
        private Object replyIdentifier_;
        private C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> sendCommandMessageBuilder_;
        private SendCommandMessageProtobuf sendCommandMessage_;
        private C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> sendCommandResultMessageBuilder_;
        private SendCommandResultMessageProtobuf sendCommandResultMessage_;
        private C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> setDefaultSupportedCommandsMessageBuilder_;
        private SetStateMessageProtobuf setDefaultSupportedCommandsMessage_;
        private C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> setStateMessageBuilder_;
        private SetStateMessageProtobuf setStateMessage_;
        private C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> setVolumeMessageBuilder_;
        private SetVolumeMessageProtobuf setVolumeMessage_;
        private long timestamp_;
        private int type_;
        private Object uniqueIdentifier_;
        private C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> updateContentItemMessageBuilder_;
        private UpdateContentItemMessageProtobuf updateContentItemMessage_;
        private C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> volumeDidChangeMessageBuilder_;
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
                C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c10 = this.sendCommandMessageBuilder_;
                mediaRemoteMessageProtobuf.sendCommandMessage_ = c10 == null ? this.sendCommandMessage_ : (SendCommandMessageProtobuf) c10.b();
                i10 |= 64;
            }
            if ((i11 & 128) != 0) {
                C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> c11 = this.sendCommandResultMessageBuilder_;
                mediaRemoteMessageProtobuf.sendCommandResultMessage_ = c11 == null ? this.sendCommandResultMessage_ : (SendCommandResultMessageProtobuf) c11.b();
                i10 |= 128;
            }
            if ((i11 & 256) != 0) {
                C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c12 = this.setStateMessageBuilder_;
                mediaRemoteMessageProtobuf.setStateMessage_ = c12 == null ? this.setStateMessage_ : (SetStateMessageProtobuf) c12.b();
                i10 |= 256;
            }
            if ((i11 & 512) != 0) {
                C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> c13 = this.notificationMessageBuilder_;
                mediaRemoteMessageProtobuf.notificationMessage_ = c13 == null ? this.notificationMessage_ : (NotificationMessageProtobuf) c13.b();
                i10 |= 512;
            }
            if ((i11 & 1024) != 0) {
                C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c14 = this.contentItemsChangedNotificationMessageBuilder_;
                mediaRemoteMessageProtobuf.contentItemsChangedNotificationMessage_ = c14 == null ? this.contentItemsChangedNotificationMessage_ : (PlaybackQueueProtobuf) c14.b();
                i10 |= 1024;
            }
            if ((i11 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
                C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c15 = this.deviceInfoMessageBuilder_;
                mediaRemoteMessageProtobuf.deviceInfoMessage_ = c15 == null ? this.deviceInfoMessage_ : (DeviceInfoMessageProtobuf) c15.b();
                i10 |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            if ((i11 & 4096) != 0) {
                C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> c16 = this.clientUpdatesConfigMessageBuilder_;
                mediaRemoteMessageProtobuf.clientUpdatesConfigMessage_ = c16 == null ? this.clientUpdatesConfigMessage_ : (ClientUpdatesConfigurationProtobuf) c16.b();
                i10 |= 4096;
            }
            if ((i11 & C.ROLE_FLAG_EASY_TO_READ) != 0) {
                C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c17 = this.playbackQueueRequestBuilder_;
                mediaRemoteMessageProtobuf.playbackQueueRequest_ = c17 == null ? this.playbackQueueRequest_ : (PlaybackQueueRequestProtobuf) c17.b();
                i10 |= C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((i11 & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> c18 = this.connectionStateBuilder_;
                mediaRemoteMessageProtobuf.connectionState_ = c18 == null ? this.connectionState_ : (SetConnectionStateMessageProtobuf) c18.b();
                i10 |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            if ((i11 & 32768) != 0) {
                C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> c19 = this.getVolumeMessageBuilder_;
                mediaRemoteMessageProtobuf.getVolumeMessage_ = c19 == null ? this.getVolumeMessage_ : (GetVolumeMessageProtobuf) c19.b();
                i10 |= 32768;
            }
            if ((i11 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
                C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> c20 = this.getVolumeResultMessageBuilder_;
                mediaRemoteMessageProtobuf.getVolumeResultMessage_ = c20 == null ? this.getVolumeResultMessage_ : (GetVolumeResultMessageProtobuf) c20.b();
                i10 |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            if ((i11 & 131072) != 0) {
                C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> c21 = this.setVolumeMessageBuilder_;
                mediaRemoteMessageProtobuf.setVolumeMessage_ = c21 == null ? this.setVolumeMessage_ : (SetVolumeMessageProtobuf) c21.b();
                i10 |= 131072;
            }
            if ((i11 & 262144) != 0) {
                C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> c22 = this.volumeDidChangeMessageBuilder_;
                mediaRemoteMessageProtobuf.volumeDidChangeMessage_ = c22 == null ? this.volumeDidChangeMessage_ : (VolumeDidChangeMessageProtobuf) c22.b();
                i10 |= 262144;
            }
            if ((i11 & 524288) != 0) {
                C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> c23 = this.updateContentItemMessageBuilder_;
                mediaRemoteMessageProtobuf.updateContentItemMessage_ = c23 == null ? this.updateContentItemMessage_ : (UpdateContentItemMessageProtobuf) c23.b();
                i10 |= 524288;
            }
            if ((i11 & 1048576) != 0) {
                C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c24 = this.setDefaultSupportedCommandsMessageBuilder_;
                mediaRemoteMessageProtobuf.setDefaultSupportedCommandsMessage_ = c24 == null ? this.setDefaultSupportedCommandsMessage_ : (SetStateMessageProtobuf) c24.b();
                i10 |= 1048576;
            }
            if ((i11 & 2097152) != 0) {
                C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> c25 = this.getStateMessageBuilder_;
                mediaRemoteMessageProtobuf.getStateMessage_ = c25 == null ? this.getStateMessage_ : (GetStateMessageProtobuf) c25.b();
                i10 |= 2097152;
            }
            if ((i11 & 4194304) != 0) {
                C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c26 = this.errorBuilder_;
                mediaRemoteMessageProtobuf.error_ = c26 == null ? this.error_ : (ErrorProtobuf) c26.b();
                i10 |= 4194304;
            }
            if ((i11 & 8388608) != 0) {
                C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> c27 = this.playerClientParticipantsUpdateMessageBuilder_;
                mediaRemoteMessageProtobuf.playerClientParticipantsUpdateMessage_ = c27 == null ? this.playerClientParticipantsUpdateMessage_ : (PlayerClientParticipantsUpdateMessageProtobuf) c27.b();
                i10 |= 8388608;
            }
            mediaRemoteMessageProtobuf.bitField0_ |= i10;
        }

        private C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> getClientUpdatesConfigMessageFieldBuilder() {
            if (this.clientUpdatesConfigMessageBuilder_ == null) {
                this.clientUpdatesConfigMessageBuilder_ = new C0<>(getClientUpdatesConfigMessage(), getParentForChildren(), isClean());
                this.clientUpdatesConfigMessage_ = null;
            }
            return this.clientUpdatesConfigMessageBuilder_;
        }

        private C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> getConnectionStateFieldBuilder() {
            if (this.connectionStateBuilder_ == null) {
                this.connectionStateBuilder_ = new C0<>(getConnectionState(), getParentForChildren(), isClean());
                this.connectionState_ = null;
            }
            return this.connectionStateBuilder_;
        }

        private C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> getContentItemsChangedNotificationMessageFieldBuilder() {
            if (this.contentItemsChangedNotificationMessageBuilder_ == null) {
                this.contentItemsChangedNotificationMessageBuilder_ = new C0<>(getContentItemsChangedNotificationMessage(), getParentForChildren(), isClean());
                this.contentItemsChangedNotificationMessage_ = null;
            }
            return this.contentItemsChangedNotificationMessageBuilder_;
        }

        public static final C4908q.b getDescriptor() {
            return MRMediaRemoteMessageProto.internal_static_MediaRemoteMessageProtobuf_descriptor;
        }

        private C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> getDeviceInfoMessageFieldBuilder() {
            if (this.deviceInfoMessageBuilder_ == null) {
                this.deviceInfoMessageBuilder_ = new C0<>(getDeviceInfoMessage(), getParentForChildren(), isClean());
                this.deviceInfoMessage_ = null;
            }
            return this.deviceInfoMessageBuilder_;
        }

        private C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> getErrorFieldBuilder() {
            if (this.errorBuilder_ == null) {
                this.errorBuilder_ = new C0<>(getError(), getParentForChildren(), isClean());
                this.error_ = null;
            }
            return this.errorBuilder_;
        }

        private C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> getGetStateMessageFieldBuilder() {
            if (this.getStateMessageBuilder_ == null) {
                this.getStateMessageBuilder_ = new C0<>(getGetStateMessage(), getParentForChildren(), isClean());
                this.getStateMessage_ = null;
            }
            return this.getStateMessageBuilder_;
        }

        private C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> getGetVolumeMessageFieldBuilder() {
            if (this.getVolumeMessageBuilder_ == null) {
                this.getVolumeMessageBuilder_ = new C0<>(getGetVolumeMessage(), getParentForChildren(), isClean());
                this.getVolumeMessage_ = null;
            }
            return this.getVolumeMessageBuilder_;
        }

        private C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> getGetVolumeResultMessageFieldBuilder() {
            if (this.getVolumeResultMessageBuilder_ == null) {
                this.getVolumeResultMessageBuilder_ = new C0<>(getGetVolumeResultMessage(), getParentForChildren(), isClean());
                this.getVolumeResultMessage_ = null;
            }
            return this.getVolumeResultMessageBuilder_;
        }

        private C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> getNotificationMessageFieldBuilder() {
            if (this.notificationMessageBuilder_ == null) {
                this.notificationMessageBuilder_ = new C0<>(getNotificationMessage(), getParentForChildren(), isClean());
                this.notificationMessage_ = null;
            }
            return this.notificationMessageBuilder_;
        }

        private C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> getPlaybackQueueRequestFieldBuilder() {
            if (this.playbackQueueRequestBuilder_ == null) {
                this.playbackQueueRequestBuilder_ = new C0<>(getPlaybackQueueRequest(), getParentForChildren(), isClean());
                this.playbackQueueRequest_ = null;
            }
            return this.playbackQueueRequestBuilder_;
        }

        private C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> getPlayerClientParticipantsUpdateMessageFieldBuilder() {
            if (this.playerClientParticipantsUpdateMessageBuilder_ == null) {
                this.playerClientParticipantsUpdateMessageBuilder_ = new C0<>(getPlayerClientParticipantsUpdateMessage(), getParentForChildren(), isClean());
                this.playerClientParticipantsUpdateMessage_ = null;
            }
            return this.playerClientParticipantsUpdateMessageBuilder_;
        }

        private C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> getSendCommandMessageFieldBuilder() {
            if (this.sendCommandMessageBuilder_ == null) {
                this.sendCommandMessageBuilder_ = new C0<>(getSendCommandMessage(), getParentForChildren(), isClean());
                this.sendCommandMessage_ = null;
            }
            return this.sendCommandMessageBuilder_;
        }

        private C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> getSendCommandResultMessageFieldBuilder() {
            if (this.sendCommandResultMessageBuilder_ == null) {
                this.sendCommandResultMessageBuilder_ = new C0<>(getSendCommandResultMessage(), getParentForChildren(), isClean());
                this.sendCommandResultMessage_ = null;
            }
            return this.sendCommandResultMessageBuilder_;
        }

        private C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> getSetDefaultSupportedCommandsMessageFieldBuilder() {
            if (this.setDefaultSupportedCommandsMessageBuilder_ == null) {
                this.setDefaultSupportedCommandsMessageBuilder_ = new C0<>(getSetDefaultSupportedCommandsMessage(), getParentForChildren(), isClean());
                this.setDefaultSupportedCommandsMessage_ = null;
            }
            return this.setDefaultSupportedCommandsMessageBuilder_;
        }

        private C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> getSetStateMessageFieldBuilder() {
            if (this.setStateMessageBuilder_ == null) {
                this.setStateMessageBuilder_ = new C0<>(getSetStateMessage(), getParentForChildren(), isClean());
                this.setStateMessage_ = null;
            }
            return this.setStateMessageBuilder_;
        }

        private C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> getSetVolumeMessageFieldBuilder() {
            if (this.setVolumeMessageBuilder_ == null) {
                this.setVolumeMessageBuilder_ = new C0<>(getSetVolumeMessage(), getParentForChildren(), isClean());
                this.setVolumeMessage_ = null;
            }
            return this.setVolumeMessageBuilder_;
        }

        private C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> getUpdateContentItemMessageFieldBuilder() {
            if (this.updateContentItemMessageBuilder_ == null) {
                this.updateContentItemMessageBuilder_ = new C0<>(getUpdateContentItemMessage(), getParentForChildren(), isClean());
                this.updateContentItemMessage_ = null;
            }
            return this.updateContentItemMessageBuilder_;
        }

        private C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> getVolumeDidChangeMessageFieldBuilder() {
            if (this.volumeDidChangeMessageBuilder_ == null) {
                this.volumeDidChangeMessageBuilder_ = new C0<>(getVolumeDidChangeMessage(), getParentForChildren(), isClean());
                this.volumeDidChangeMessage_ = null;
            }
            return this.volumeDidChangeMessageBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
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
            C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> c10 = this.clientUpdatesConfigMessageBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.clientUpdatesConfigMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearConnectionState() {
            this.bitField0_ &= -16385;
            this.connectionState_ = null;
            C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> c10 = this.connectionStateBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.connectionStateBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearContentItemsChangedNotificationMessage() {
            this.bitField0_ &= -1025;
            this.contentItemsChangedNotificationMessage_ = null;
            C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c10 = this.contentItemsChangedNotificationMessageBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.contentItemsChangedNotificationMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearDeviceInfoMessage() {
            this.bitField0_ &= -2049;
            this.deviceInfoMessage_ = null;
            C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.deviceInfoMessageBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.deviceInfoMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearError() {
            this.bitField0_ &= -4194305;
            this.error_ = null;
            C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c10 = this.errorBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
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
            C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> c10 = this.getStateMessageBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.getStateMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearGetVolumeMessage() {
            this.bitField0_ &= -32769;
            this.getVolumeMessage_ = null;
            C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> c10 = this.getVolumeMessageBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.getVolumeMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearGetVolumeResultMessage() {
            this.bitField0_ &= -65537;
            this.getVolumeResultMessage_ = null;
            C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> c10 = this.getVolumeResultMessageBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.getVolumeResultMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearNotificationMessage() {
            this.bitField0_ &= -513;
            this.notificationMessage_ = null;
            C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> c10 = this.notificationMessageBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.notificationMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearPlaybackQueueRequest() {
            this.bitField0_ &= -8193;
            this.playbackQueueRequest_ = null;
            C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c10 = this.playbackQueueRequestBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.playbackQueueRequestBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearPlayerClientParticipantsUpdateMessage() {
            this.bitField0_ &= -8388609;
            this.playerClientParticipantsUpdateMessage_ = null;
            C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> c10 = this.playerClientParticipantsUpdateMessageBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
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
            C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c10 = this.sendCommandMessageBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.sendCommandMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearSendCommandResultMessage() {
            this.bitField0_ &= -129;
            this.sendCommandResultMessage_ = null;
            C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> c10 = this.sendCommandResultMessageBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.sendCommandResultMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearSetDefaultSupportedCommandsMessage() {
            this.bitField0_ &= -1048577;
            this.setDefaultSupportedCommandsMessage_ = null;
            C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c10 = this.setDefaultSupportedCommandsMessageBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.setDefaultSupportedCommandsMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearSetStateMessage() {
            this.bitField0_ &= -257;
            this.setStateMessage_ = null;
            C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c10 = this.setStateMessageBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.setStateMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearSetVolumeMessage() {
            this.bitField0_ &= -131073;
            this.setVolumeMessage_ = null;
            C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> c10 = this.setVolumeMessageBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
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
            C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> c10 = this.updateContentItemMessageBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.updateContentItemMessageBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearVolumeDidChangeMessage() {
            this.bitField0_ &= -262145;
            this.volumeDidChangeMessage_ = null;
            C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> c10 = this.volumeDidChangeMessageBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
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
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.authenticationToken_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public AbstractC4890h getAuthenticationTokenBytes() {
            Object obj = this.authenticationToken_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.authenticationToken_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public ClientUpdatesConfigurationProtobuf getClientUpdatesConfigMessage() {
            C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> c10 = this.clientUpdatesConfigMessageBuilder_;
            if (c10 != null) {
                return (ClientUpdatesConfigurationProtobuf) c10.e();
            }
            ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobuf = this.clientUpdatesConfigMessage_;
            return clientUpdatesConfigurationProtobuf == null ? ClientUpdatesConfigurationProtobuf.getDefaultInstance() : clientUpdatesConfigurationProtobuf;
        }

        public ClientUpdatesConfigurationProtobuf.Builder getClientUpdatesConfigMessageBuilder() {
            this.bitField0_ |= 4096;
            onChanged();
            return (ClientUpdatesConfigurationProtobuf.Builder) getClientUpdatesConfigMessageFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public ClientUpdatesConfigurationProtobufOrBuilder getClientUpdatesConfigMessageOrBuilder() {
            C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> c10 = this.clientUpdatesConfigMessageBuilder_;
            if (c10 != null) {
                return (ClientUpdatesConfigurationProtobufOrBuilder) c10.f();
            }
            ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobuf = this.clientUpdatesConfigMessage_;
            return clientUpdatesConfigurationProtobuf == null ? ClientUpdatesConfigurationProtobuf.getDefaultInstance() : clientUpdatesConfigurationProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SetConnectionStateMessageProtobuf getConnectionState() {
            C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> c10 = this.connectionStateBuilder_;
            if (c10 != null) {
                return (SetConnectionStateMessageProtobuf) c10.e();
            }
            SetConnectionStateMessageProtobuf setConnectionStateMessageProtobuf = this.connectionState_;
            return setConnectionStateMessageProtobuf == null ? SetConnectionStateMessageProtobuf.getDefaultInstance() : setConnectionStateMessageProtobuf;
        }

        public SetConnectionStateMessageProtobuf.Builder getConnectionStateBuilder() {
            this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return (SetConnectionStateMessageProtobuf.Builder) getConnectionStateFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SetConnectionStateMessageProtobufOrBuilder getConnectionStateOrBuilder() {
            C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> c10 = this.connectionStateBuilder_;
            if (c10 != null) {
                return (SetConnectionStateMessageProtobufOrBuilder) c10.f();
            }
            SetConnectionStateMessageProtobuf setConnectionStateMessageProtobuf = this.connectionState_;
            return setConnectionStateMessageProtobuf == null ? SetConnectionStateMessageProtobuf.getDefaultInstance() : setConnectionStateMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public PlaybackQueueProtobuf getContentItemsChangedNotificationMessage() {
            C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c10 = this.contentItemsChangedNotificationMessageBuilder_;
            if (c10 != null) {
                return (PlaybackQueueProtobuf) c10.e();
            }
            PlaybackQueueProtobuf playbackQueueProtobuf = this.contentItemsChangedNotificationMessage_;
            return playbackQueueProtobuf == null ? PlaybackQueueProtobuf.getDefaultInstance() : playbackQueueProtobuf;
        }

        public PlaybackQueueProtobuf.Builder getContentItemsChangedNotificationMessageBuilder() {
            this.bitField0_ |= 1024;
            onChanged();
            return (PlaybackQueueProtobuf.Builder) getContentItemsChangedNotificationMessageFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public PlaybackQueueProtobufOrBuilder getContentItemsChangedNotificationMessageOrBuilder() {
            C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c10 = this.contentItemsChangedNotificationMessageBuilder_;
            if (c10 != null) {
                return (PlaybackQueueProtobufOrBuilder) c10.f();
            }
            PlaybackQueueProtobuf playbackQueueProtobuf = this.contentItemsChangedNotificationMessage_;
            return playbackQueueProtobuf == null ? PlaybackQueueProtobuf.getDefaultInstance() : playbackQueueProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRMediaRemoteMessageProto.internal_static_MediaRemoteMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public DeviceInfoMessageProtobuf getDeviceInfoMessage() {
            C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.deviceInfoMessageBuilder_;
            if (c10 != null) {
                return (DeviceInfoMessageProtobuf) c10.e();
            }
            DeviceInfoMessageProtobuf deviceInfoMessageProtobuf = this.deviceInfoMessage_;
            return deviceInfoMessageProtobuf == null ? DeviceInfoMessageProtobuf.getDefaultInstance() : deviceInfoMessageProtobuf;
        }

        public DeviceInfoMessageProtobuf.Builder getDeviceInfoMessageBuilder() {
            this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return (DeviceInfoMessageProtobuf.Builder) getDeviceInfoMessageFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public DeviceInfoMessageProtobufOrBuilder getDeviceInfoMessageOrBuilder() {
            C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.deviceInfoMessageBuilder_;
            if (c10 != null) {
                return (DeviceInfoMessageProtobufOrBuilder) c10.f();
            }
            DeviceInfoMessageProtobuf deviceInfoMessageProtobuf = this.deviceInfoMessage_;
            return deviceInfoMessageProtobuf == null ? DeviceInfoMessageProtobuf.getDefaultInstance() : deviceInfoMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public ErrorProtobuf getError() {
            C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c10 = this.errorBuilder_;
            if (c10 != null) {
                return (ErrorProtobuf) c10.e();
            }
            ErrorProtobuf errorProtobuf = this.error_;
            return errorProtobuf == null ? ErrorProtobuf.getDefaultInstance() : errorProtobuf;
        }

        public ErrorProtobuf.Builder getErrorBuilder() {
            this.bitField0_ |= 4194304;
            onChanged();
            return (ErrorProtobuf.Builder) getErrorFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public int getErrorCode() {
            return this.errorCode_;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public ErrorProtobufOrBuilder getErrorOrBuilder() {
            C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c10 = this.errorBuilder_;
            if (c10 != null) {
                return (ErrorProtobufOrBuilder) c10.f();
            }
            ErrorProtobuf errorProtobuf = this.error_;
            return errorProtobuf == null ? ErrorProtobuf.getDefaultInstance() : errorProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public GetStateMessageProtobuf getGetStateMessage() {
            C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> c10 = this.getStateMessageBuilder_;
            if (c10 != null) {
                return (GetStateMessageProtobuf) c10.e();
            }
            GetStateMessageProtobuf getStateMessageProtobuf = this.getStateMessage_;
            return getStateMessageProtobuf == null ? GetStateMessageProtobuf.getDefaultInstance() : getStateMessageProtobuf;
        }

        public GetStateMessageProtobuf.Builder getGetStateMessageBuilder() {
            this.bitField0_ |= 2097152;
            onChanged();
            return (GetStateMessageProtobuf.Builder) getGetStateMessageFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public GetStateMessageProtobufOrBuilder getGetStateMessageOrBuilder() {
            C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> c10 = this.getStateMessageBuilder_;
            if (c10 != null) {
                return (GetStateMessageProtobufOrBuilder) c10.f();
            }
            GetStateMessageProtobuf getStateMessageProtobuf = this.getStateMessage_;
            return getStateMessageProtobuf == null ? GetStateMessageProtobuf.getDefaultInstance() : getStateMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public GetVolumeMessageProtobuf getGetVolumeMessage() {
            C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> c10 = this.getVolumeMessageBuilder_;
            if (c10 != null) {
                return (GetVolumeMessageProtobuf) c10.e();
            }
            GetVolumeMessageProtobuf getVolumeMessageProtobuf = this.getVolumeMessage_;
            return getVolumeMessageProtobuf == null ? GetVolumeMessageProtobuf.getDefaultInstance() : getVolumeMessageProtobuf;
        }

        public GetVolumeMessageProtobuf.Builder getGetVolumeMessageBuilder() {
            this.bitField0_ |= 32768;
            onChanged();
            return (GetVolumeMessageProtobuf.Builder) getGetVolumeMessageFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public GetVolumeMessageProtobufOrBuilder getGetVolumeMessageOrBuilder() {
            C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> c10 = this.getVolumeMessageBuilder_;
            if (c10 != null) {
                return (GetVolumeMessageProtobufOrBuilder) c10.f();
            }
            GetVolumeMessageProtobuf getVolumeMessageProtobuf = this.getVolumeMessage_;
            return getVolumeMessageProtobuf == null ? GetVolumeMessageProtobuf.getDefaultInstance() : getVolumeMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public GetVolumeResultMessageProtobuf getGetVolumeResultMessage() {
            C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> c10 = this.getVolumeResultMessageBuilder_;
            if (c10 != null) {
                return (GetVolumeResultMessageProtobuf) c10.e();
            }
            GetVolumeResultMessageProtobuf getVolumeResultMessageProtobuf = this.getVolumeResultMessage_;
            return getVolumeResultMessageProtobuf == null ? GetVolumeResultMessageProtobuf.getDefaultInstance() : getVolumeResultMessageProtobuf;
        }

        public GetVolumeResultMessageProtobuf.Builder getGetVolumeResultMessageBuilder() {
            this.bitField0_ |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
            onChanged();
            return (GetVolumeResultMessageProtobuf.Builder) getGetVolumeResultMessageFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public GetVolumeResultMessageProtobufOrBuilder getGetVolumeResultMessageOrBuilder() {
            C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> c10 = this.getVolumeResultMessageBuilder_;
            if (c10 != null) {
                return (GetVolumeResultMessageProtobufOrBuilder) c10.f();
            }
            GetVolumeResultMessageProtobuf getVolumeResultMessageProtobuf = this.getVolumeResultMessage_;
            return getVolumeResultMessageProtobuf == null ? GetVolumeResultMessageProtobuf.getDefaultInstance() : getVolumeResultMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public NotificationMessageProtobuf getNotificationMessage() {
            C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> c10 = this.notificationMessageBuilder_;
            if (c10 != null) {
                return (NotificationMessageProtobuf) c10.e();
            }
            NotificationMessageProtobuf notificationMessageProtobuf = this.notificationMessage_;
            return notificationMessageProtobuf == null ? NotificationMessageProtobuf.getDefaultInstance() : notificationMessageProtobuf;
        }

        public NotificationMessageProtobuf.Builder getNotificationMessageBuilder() {
            this.bitField0_ |= 512;
            onChanged();
            return (NotificationMessageProtobuf.Builder) getNotificationMessageFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public NotificationMessageProtobufOrBuilder getNotificationMessageOrBuilder() {
            C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> c10 = this.notificationMessageBuilder_;
            if (c10 != null) {
                return (NotificationMessageProtobufOrBuilder) c10.f();
            }
            NotificationMessageProtobuf notificationMessageProtobuf = this.notificationMessage_;
            return notificationMessageProtobuf == null ? NotificationMessageProtobuf.getDefaultInstance() : notificationMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public PlaybackQueueRequestProtobuf getPlaybackQueueRequest() {
            C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c10 = this.playbackQueueRequestBuilder_;
            if (c10 != null) {
                return (PlaybackQueueRequestProtobuf) c10.e();
            }
            PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf = this.playbackQueueRequest_;
            return playbackQueueRequestProtobuf == null ? PlaybackQueueRequestProtobuf.getDefaultInstance() : playbackQueueRequestProtobuf;
        }

        public PlaybackQueueRequestProtobuf.Builder getPlaybackQueueRequestBuilder() {
            this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return (PlaybackQueueRequestProtobuf.Builder) getPlaybackQueueRequestFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public PlaybackQueueRequestProtobufOrBuilder getPlaybackQueueRequestOrBuilder() {
            C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c10 = this.playbackQueueRequestBuilder_;
            if (c10 != null) {
                return (PlaybackQueueRequestProtobufOrBuilder) c10.f();
            }
            PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf = this.playbackQueueRequest_;
            return playbackQueueRequestProtobuf == null ? PlaybackQueueRequestProtobuf.getDefaultInstance() : playbackQueueRequestProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public PlayerClientParticipantsUpdateMessageProtobuf getPlayerClientParticipantsUpdateMessage() {
            C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> c10 = this.playerClientParticipantsUpdateMessageBuilder_;
            if (c10 != null) {
                return (PlayerClientParticipantsUpdateMessageProtobuf) c10.e();
            }
            PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf = this.playerClientParticipantsUpdateMessage_;
            return playerClientParticipantsUpdateMessageProtobuf == null ? PlayerClientParticipantsUpdateMessageProtobuf.getDefaultInstance() : playerClientParticipantsUpdateMessageProtobuf;
        }

        public PlayerClientParticipantsUpdateMessageProtobuf.Builder getPlayerClientParticipantsUpdateMessageBuilder() {
            this.bitField0_ |= 8388608;
            onChanged();
            return (PlayerClientParticipantsUpdateMessageProtobuf.Builder) getPlayerClientParticipantsUpdateMessageFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public PlayerClientParticipantsUpdateMessageProtobufOrBuilder getPlayerClientParticipantsUpdateMessageOrBuilder() {
            C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> c10 = this.playerClientParticipantsUpdateMessageBuilder_;
            if (c10 != null) {
                return (PlayerClientParticipantsUpdateMessageProtobufOrBuilder) c10.f();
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
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.replyIdentifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public AbstractC4890h getReplyIdentifierBytes() {
            Object obj = this.replyIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.replyIdentifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SendCommandMessageProtobuf getSendCommandMessage() {
            C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c10 = this.sendCommandMessageBuilder_;
            if (c10 != null) {
                return (SendCommandMessageProtobuf) c10.e();
            }
            SendCommandMessageProtobuf sendCommandMessageProtobuf = this.sendCommandMessage_;
            return sendCommandMessageProtobuf == null ? SendCommandMessageProtobuf.getDefaultInstance() : sendCommandMessageProtobuf;
        }

        public SendCommandMessageProtobuf.Builder getSendCommandMessageBuilder() {
            this.bitField0_ |= 64;
            onChanged();
            return (SendCommandMessageProtobuf.Builder) getSendCommandMessageFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SendCommandMessageProtobufOrBuilder getSendCommandMessageOrBuilder() {
            C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c10 = this.sendCommandMessageBuilder_;
            if (c10 != null) {
                return (SendCommandMessageProtobufOrBuilder) c10.f();
            }
            SendCommandMessageProtobuf sendCommandMessageProtobuf = this.sendCommandMessage_;
            return sendCommandMessageProtobuf == null ? SendCommandMessageProtobuf.getDefaultInstance() : sendCommandMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SendCommandResultMessageProtobuf getSendCommandResultMessage() {
            C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> c10 = this.sendCommandResultMessageBuilder_;
            if (c10 != null) {
                return (SendCommandResultMessageProtobuf) c10.e();
            }
            SendCommandResultMessageProtobuf sendCommandResultMessageProtobuf = this.sendCommandResultMessage_;
            return sendCommandResultMessageProtobuf == null ? SendCommandResultMessageProtobuf.getDefaultInstance() : sendCommandResultMessageProtobuf;
        }

        public SendCommandResultMessageProtobuf.Builder getSendCommandResultMessageBuilder() {
            this.bitField0_ |= 128;
            onChanged();
            return (SendCommandResultMessageProtobuf.Builder) getSendCommandResultMessageFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SendCommandResultMessageProtobufOrBuilder getSendCommandResultMessageOrBuilder() {
            C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> c10 = this.sendCommandResultMessageBuilder_;
            if (c10 != null) {
                return (SendCommandResultMessageProtobufOrBuilder) c10.f();
            }
            SendCommandResultMessageProtobuf sendCommandResultMessageProtobuf = this.sendCommandResultMessage_;
            return sendCommandResultMessageProtobuf == null ? SendCommandResultMessageProtobuf.getDefaultInstance() : sendCommandResultMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SetStateMessageProtobuf getSetDefaultSupportedCommandsMessage() {
            C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c10 = this.setDefaultSupportedCommandsMessageBuilder_;
            if (c10 != null) {
                return (SetStateMessageProtobuf) c10.e();
            }
            SetStateMessageProtobuf setStateMessageProtobuf = this.setDefaultSupportedCommandsMessage_;
            return setStateMessageProtobuf == null ? SetStateMessageProtobuf.getDefaultInstance() : setStateMessageProtobuf;
        }

        public SetStateMessageProtobuf.Builder getSetDefaultSupportedCommandsMessageBuilder() {
            this.bitField0_ |= 1048576;
            onChanged();
            return (SetStateMessageProtobuf.Builder) getSetDefaultSupportedCommandsMessageFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SetStateMessageProtobufOrBuilder getSetDefaultSupportedCommandsMessageOrBuilder() {
            C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c10 = this.setDefaultSupportedCommandsMessageBuilder_;
            if (c10 != null) {
                return (SetStateMessageProtobufOrBuilder) c10.f();
            }
            SetStateMessageProtobuf setStateMessageProtobuf = this.setDefaultSupportedCommandsMessage_;
            return setStateMessageProtobuf == null ? SetStateMessageProtobuf.getDefaultInstance() : setStateMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SetStateMessageProtobuf getSetStateMessage() {
            C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c10 = this.setStateMessageBuilder_;
            if (c10 != null) {
                return (SetStateMessageProtobuf) c10.e();
            }
            SetStateMessageProtobuf setStateMessageProtobuf = this.setStateMessage_;
            return setStateMessageProtobuf == null ? SetStateMessageProtobuf.getDefaultInstance() : setStateMessageProtobuf;
        }

        public SetStateMessageProtobuf.Builder getSetStateMessageBuilder() {
            this.bitField0_ |= 256;
            onChanged();
            return (SetStateMessageProtobuf.Builder) getSetStateMessageFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SetStateMessageProtobufOrBuilder getSetStateMessageOrBuilder() {
            C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c10 = this.setStateMessageBuilder_;
            if (c10 != null) {
                return (SetStateMessageProtobufOrBuilder) c10.f();
            }
            SetStateMessageProtobuf setStateMessageProtobuf = this.setStateMessage_;
            return setStateMessageProtobuf == null ? SetStateMessageProtobuf.getDefaultInstance() : setStateMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SetVolumeMessageProtobuf getSetVolumeMessage() {
            C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> c10 = this.setVolumeMessageBuilder_;
            if (c10 != null) {
                return (SetVolumeMessageProtobuf) c10.e();
            }
            SetVolumeMessageProtobuf setVolumeMessageProtobuf = this.setVolumeMessage_;
            return setVolumeMessageProtobuf == null ? SetVolumeMessageProtobuf.getDefaultInstance() : setVolumeMessageProtobuf;
        }

        public SetVolumeMessageProtobuf.Builder getSetVolumeMessageBuilder() {
            this.bitField0_ |= 131072;
            onChanged();
            return (SetVolumeMessageProtobuf.Builder) getSetVolumeMessageFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public SetVolumeMessageProtobufOrBuilder getSetVolumeMessageOrBuilder() {
            C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> c10 = this.setVolumeMessageBuilder_;
            if (c10 != null) {
                return (SetVolumeMessageProtobufOrBuilder) c10.f();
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
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.uniqueIdentifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public AbstractC4890h getUniqueIdentifierBytes() {
            Object obj = this.uniqueIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.uniqueIdentifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public UpdateContentItemMessageProtobuf getUpdateContentItemMessage() {
            C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> c10 = this.updateContentItemMessageBuilder_;
            if (c10 != null) {
                return (UpdateContentItemMessageProtobuf) c10.e();
            }
            UpdateContentItemMessageProtobuf updateContentItemMessageProtobuf = this.updateContentItemMessage_;
            return updateContentItemMessageProtobuf == null ? UpdateContentItemMessageProtobuf.getDefaultInstance() : updateContentItemMessageProtobuf;
        }

        public UpdateContentItemMessageProtobuf.Builder getUpdateContentItemMessageBuilder() {
            this.bitField0_ |= 524288;
            onChanged();
            return (UpdateContentItemMessageProtobuf.Builder) getUpdateContentItemMessageFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public UpdateContentItemMessageProtobufOrBuilder getUpdateContentItemMessageOrBuilder() {
            C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> c10 = this.updateContentItemMessageBuilder_;
            if (c10 != null) {
                return (UpdateContentItemMessageProtobufOrBuilder) c10.f();
            }
            UpdateContentItemMessageProtobuf updateContentItemMessageProtobuf = this.updateContentItemMessage_;
            return updateContentItemMessageProtobuf == null ? UpdateContentItemMessageProtobuf.getDefaultInstance() : updateContentItemMessageProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public VolumeDidChangeMessageProtobuf getVolumeDidChangeMessage() {
            C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> c10 = this.volumeDidChangeMessageBuilder_;
            if (c10 != null) {
                return (VolumeDidChangeMessageProtobuf) c10.e();
            }
            VolumeDidChangeMessageProtobuf volumeDidChangeMessageProtobuf = this.volumeDidChangeMessage_;
            return volumeDidChangeMessageProtobuf == null ? VolumeDidChangeMessageProtobuf.getDefaultInstance() : volumeDidChangeMessageProtobuf;
        }

        public VolumeDidChangeMessageProtobuf.Builder getVolumeDidChangeMessageBuilder() {
            this.bitField0_ |= 262144;
            onChanged();
            return (VolumeDidChangeMessageProtobuf.Builder) getVolumeDidChangeMessageFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public VolumeDidChangeMessageProtobufOrBuilder getVolumeDidChangeMessageOrBuilder() {
            C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> c10 = this.volumeDidChangeMessageBuilder_;
            if (c10 != null) {
                return (VolumeDidChangeMessageProtobufOrBuilder) c10.f();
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
            return (this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasContentItemsChangedNotificationMessage() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasDeviceInfoMessage() {
            return (this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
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
            return (this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasNotificationMessage() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
        public boolean hasPlaybackQueueRequest() {
            return (this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0;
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

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRMediaRemoteMessageProto.internal_static_MediaRemoteMessageProtobuf_fieldAccessorTable;
            fVar.c(MediaRemoteMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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
            C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> c10 = this.clientUpdatesConfigMessageBuilder_;
            if (c10 != null) {
                c10.g(clientUpdatesConfigurationProtobuf);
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
            C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> c10 = this.connectionStateBuilder_;
            if (c10 != null) {
                c10.g(setConnectionStateMessageProtobuf);
            } else if ((this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0 || (setConnectionStateMessageProtobuf2 = this.connectionState_) == null || setConnectionStateMessageProtobuf2 == SetConnectionStateMessageProtobuf.getDefaultInstance()) {
                this.connectionState_ = setConnectionStateMessageProtobuf;
            } else {
                getConnectionStateBuilder().mergeFrom(setConnectionStateMessageProtobuf);
            }
            this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder mergeContentItemsChangedNotificationMessage(PlaybackQueueProtobuf playbackQueueProtobuf) {
            PlaybackQueueProtobuf playbackQueueProtobuf2;
            C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c10 = this.contentItemsChangedNotificationMessageBuilder_;
            if (c10 != null) {
                c10.g(playbackQueueProtobuf);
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
            C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.deviceInfoMessageBuilder_;
            if (c10 != null) {
                c10.g(deviceInfoMessageProtobuf);
            } else if ((this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0 || (deviceInfoMessageProtobuf2 = this.deviceInfoMessage_) == null || deviceInfoMessageProtobuf2 == DeviceInfoMessageProtobuf.getDefaultInstance()) {
                this.deviceInfoMessage_ = deviceInfoMessageProtobuf;
            } else {
                getDeviceInfoMessageBuilder().mergeFrom(deviceInfoMessageProtobuf);
            }
            this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return this;
        }

        public Builder mergeError(ErrorProtobuf errorProtobuf) {
            ErrorProtobuf errorProtobuf2;
            C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c10 = this.errorBuilder_;
            if (c10 != null) {
                c10.g(errorProtobuf);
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
            C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> c10 = this.getStateMessageBuilder_;
            if (c10 != null) {
                c10.g(getStateMessageProtobuf);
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
            C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> c10 = this.getVolumeMessageBuilder_;
            if (c10 != null) {
                c10.g(getVolumeMessageProtobuf);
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
            C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> c10 = this.getVolumeResultMessageBuilder_;
            if (c10 != null) {
                c10.g(getVolumeResultMessageProtobuf);
            } else if ((this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0 || (getVolumeResultMessageProtobuf2 = this.getVolumeResultMessage_) == null || getVolumeResultMessageProtobuf2 == GetVolumeResultMessageProtobuf.getDefaultInstance()) {
                this.getVolumeResultMessage_ = getVolumeResultMessageProtobuf;
            } else {
                getGetVolumeResultMessageBuilder().mergeFrom(getVolumeResultMessageProtobuf);
            }
            this.bitField0_ |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
            onChanged();
            return this;
        }

        public Builder mergeNotificationMessage(NotificationMessageProtobuf notificationMessageProtobuf) {
            NotificationMessageProtobuf notificationMessageProtobuf2;
            C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> c10 = this.notificationMessageBuilder_;
            if (c10 != null) {
                c10.g(notificationMessageProtobuf);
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
            C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c10 = this.playbackQueueRequestBuilder_;
            if (c10 != null) {
                c10.g(playbackQueueRequestProtobuf);
            } else if ((this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) == 0 || (playbackQueueRequestProtobuf2 = this.playbackQueueRequest_) == null || playbackQueueRequestProtobuf2 == PlaybackQueueRequestProtobuf.getDefaultInstance()) {
                this.playbackQueueRequest_ = playbackQueueRequestProtobuf;
            } else {
                getPlaybackQueueRequestBuilder().mergeFrom(playbackQueueRequestProtobuf);
            }
            this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        public Builder mergePlayerClientParticipantsUpdateMessage(PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf) {
            PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf2;
            C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> c10 = this.playerClientParticipantsUpdateMessageBuilder_;
            if (c10 != null) {
                c10.g(playerClientParticipantsUpdateMessageProtobuf);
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
            C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c10 = this.sendCommandMessageBuilder_;
            if (c10 != null) {
                c10.g(sendCommandMessageProtobuf);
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
            C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> c10 = this.sendCommandResultMessageBuilder_;
            if (c10 != null) {
                c10.g(sendCommandResultMessageProtobuf);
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
            C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c10 = this.setDefaultSupportedCommandsMessageBuilder_;
            if (c10 != null) {
                c10.g(setStateMessageProtobuf);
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
            C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c10 = this.setStateMessageBuilder_;
            if (c10 != null) {
                c10.g(setStateMessageProtobuf);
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
            C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> c10 = this.setVolumeMessageBuilder_;
            if (c10 != null) {
                c10.g(setVolumeMessageProtobuf);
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
            C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> c10 = this.updateContentItemMessageBuilder_;
            if (c10 != null) {
                c10.g(updateContentItemMessageProtobuf);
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
            C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> c10 = this.volumeDidChangeMessageBuilder_;
            if (c10 != null) {
                c10.g(volumeDidChangeMessageProtobuf);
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

        public Builder setAuthenticationTokenBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.authenticationToken_ = abstractC4890h;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setClientUpdatesConfigMessage(ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobuf) {
            C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> c10 = this.clientUpdatesConfigMessageBuilder_;
            if (c10 == null) {
                clientUpdatesConfigurationProtobuf.getClass();
                this.clientUpdatesConfigMessage_ = clientUpdatesConfigurationProtobuf;
            } else {
                c10.i(clientUpdatesConfigurationProtobuf);
            }
            this.bitField0_ |= 4096;
            onChanged();
            return this;
        }

        public Builder setConnectionState(SetConnectionStateMessageProtobuf setConnectionStateMessageProtobuf) {
            C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> c10 = this.connectionStateBuilder_;
            if (c10 == null) {
                setConnectionStateMessageProtobuf.getClass();
                this.connectionState_ = setConnectionStateMessageProtobuf;
            } else {
                c10.i(setConnectionStateMessageProtobuf);
            }
            this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder setContentItemsChangedNotificationMessage(PlaybackQueueProtobuf playbackQueueProtobuf) {
            C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c10 = this.contentItemsChangedNotificationMessageBuilder_;
            if (c10 == null) {
                playbackQueueProtobuf.getClass();
                this.contentItemsChangedNotificationMessage_ = playbackQueueProtobuf;
            } else {
                c10.i(playbackQueueProtobuf);
            }
            this.bitField0_ |= 1024;
            onChanged();
            return this;
        }

        public Builder setDeviceInfoMessage(DeviceInfoMessageProtobuf deviceInfoMessageProtobuf) {
            C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.deviceInfoMessageBuilder_;
            if (c10 == null) {
                deviceInfoMessageProtobuf.getClass();
                this.deviceInfoMessage_ = deviceInfoMessageProtobuf;
            } else {
                c10.i(deviceInfoMessageProtobuf);
            }
            this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return this;
        }

        public Builder setError(ErrorProtobuf errorProtobuf) {
            C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c10 = this.errorBuilder_;
            if (c10 == null) {
                errorProtobuf.getClass();
                this.error_ = errorProtobuf;
            } else {
                c10.i(errorProtobuf);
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
            C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> c10 = this.getStateMessageBuilder_;
            if (c10 == null) {
                getStateMessageProtobuf.getClass();
                this.getStateMessage_ = getStateMessageProtobuf;
            } else {
                c10.i(getStateMessageProtobuf);
            }
            this.bitField0_ |= 2097152;
            onChanged();
            return this;
        }

        public Builder setGetVolumeMessage(GetVolumeMessageProtobuf getVolumeMessageProtobuf) {
            C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> c10 = this.getVolumeMessageBuilder_;
            if (c10 == null) {
                getVolumeMessageProtobuf.getClass();
                this.getVolumeMessage_ = getVolumeMessageProtobuf;
            } else {
                c10.i(getVolumeMessageProtobuf);
            }
            this.bitField0_ |= 32768;
            onChanged();
            return this;
        }

        public Builder setGetVolumeResultMessage(GetVolumeResultMessageProtobuf getVolumeResultMessageProtobuf) {
            C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> c10 = this.getVolumeResultMessageBuilder_;
            if (c10 == null) {
                getVolumeResultMessageProtobuf.getClass();
                this.getVolumeResultMessage_ = getVolumeResultMessageProtobuf;
            } else {
                c10.i(getVolumeResultMessageProtobuf);
            }
            this.bitField0_ |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
            onChanged();
            return this;
        }

        public Builder setNotificationMessage(NotificationMessageProtobuf notificationMessageProtobuf) {
            C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> c10 = this.notificationMessageBuilder_;
            if (c10 == null) {
                notificationMessageProtobuf.getClass();
                this.notificationMessage_ = notificationMessageProtobuf;
            } else {
                c10.i(notificationMessageProtobuf);
            }
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder setPlaybackQueueRequest(PlaybackQueueRequestProtobuf playbackQueueRequestProtobuf) {
            C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c10 = this.playbackQueueRequestBuilder_;
            if (c10 == null) {
                playbackQueueRequestProtobuf.getClass();
                this.playbackQueueRequest_ = playbackQueueRequestProtobuf;
            } else {
                c10.i(playbackQueueRequestProtobuf);
            }
            this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        public Builder setPlayerClientParticipantsUpdateMessage(PlayerClientParticipantsUpdateMessageProtobuf playerClientParticipantsUpdateMessageProtobuf) {
            C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> c10 = this.playerClientParticipantsUpdateMessageBuilder_;
            if (c10 == null) {
                playerClientParticipantsUpdateMessageProtobuf.getClass();
                this.playerClientParticipantsUpdateMessage_ = playerClientParticipantsUpdateMessageProtobuf;
            } else {
                c10.i(playerClientParticipantsUpdateMessageProtobuf);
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

        public Builder setReplyIdentifierBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.replyIdentifier_ = abstractC4890h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setSendCommandMessage(SendCommandMessageProtobuf sendCommandMessageProtobuf) {
            C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c10 = this.sendCommandMessageBuilder_;
            if (c10 == null) {
                sendCommandMessageProtobuf.getClass();
                this.sendCommandMessage_ = sendCommandMessageProtobuf;
            } else {
                c10.i(sendCommandMessageProtobuf);
            }
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setSendCommandResultMessage(SendCommandResultMessageProtobuf sendCommandResultMessageProtobuf) {
            C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> c10 = this.sendCommandResultMessageBuilder_;
            if (c10 == null) {
                sendCommandResultMessageProtobuf.getClass();
                this.sendCommandResultMessage_ = sendCommandResultMessageProtobuf;
            } else {
                c10.i(sendCommandResultMessageProtobuf);
            }
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setSetDefaultSupportedCommandsMessage(SetStateMessageProtobuf setStateMessageProtobuf) {
            C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c10 = this.setDefaultSupportedCommandsMessageBuilder_;
            if (c10 == null) {
                setStateMessageProtobuf.getClass();
                this.setDefaultSupportedCommandsMessage_ = setStateMessageProtobuf;
            } else {
                c10.i(setStateMessageProtobuf);
            }
            this.bitField0_ |= 1048576;
            onChanged();
            return this;
        }

        public Builder setSetStateMessage(SetStateMessageProtobuf setStateMessageProtobuf) {
            C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c10 = this.setStateMessageBuilder_;
            if (c10 == null) {
                setStateMessageProtobuf.getClass();
                this.setStateMessage_ = setStateMessageProtobuf;
            } else {
                c10.i(setStateMessageProtobuf);
            }
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setSetVolumeMessage(SetVolumeMessageProtobuf setVolumeMessageProtobuf) {
            C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> c10 = this.setVolumeMessageBuilder_;
            if (c10 == null) {
                setVolumeMessageProtobuf.getClass();
                this.setVolumeMessage_ = setVolumeMessageProtobuf;
            } else {
                c10.i(setVolumeMessageProtobuf);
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

        public Builder setUniqueIdentifierBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.uniqueIdentifier_ = abstractC4890h;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setUpdateContentItemMessage(UpdateContentItemMessageProtobuf updateContentItemMessageProtobuf) {
            C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> c10 = this.updateContentItemMessageBuilder_;
            if (c10 == null) {
                updateContentItemMessageProtobuf.getClass();
                this.updateContentItemMessage_ = updateContentItemMessageProtobuf;
            } else {
                c10.i(updateContentItemMessageProtobuf);
            }
            this.bitField0_ |= 524288;
            onChanged();
            return this;
        }

        public Builder setVolumeDidChangeMessage(VolumeDidChangeMessageProtobuf volumeDidChangeMessageProtobuf) {
            C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> c10 = this.volumeDidChangeMessageBuilder_;
            if (c10 == null) {
                volumeDidChangeMessageProtobuf.getClass();
                this.volumeDidChangeMessage_ = volumeDidChangeMessageProtobuf;
            } else {
                c10.i(volumeDidChangeMessageProtobuf);
            }
            this.bitField0_ |= 262144;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.type_ = 0;
            this.replyIdentifier_ = "";
            this.authenticationToken_ = "";
            this.uniqueIdentifier_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public MediaRemoteMessageProtobuf build() {
            MediaRemoteMessageProtobuf mediaRemoteMessageProtobufBuildPartial = buildPartial();
            if (mediaRemoteMessageProtobufBuildPartial.isInitialized()) {
                return mediaRemoteMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) mediaRemoteMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public MediaRemoteMessageProtobuf buildPartial() {
            MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf = new MediaRemoteMessageProtobuf(this);
            if (this.bitField0_ != 0) {
                buildPartial0(mediaRemoteMessageProtobuf);
            }
            onBuilt();
            return mediaRemoteMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public MediaRemoteMessageProtobuf getDefaultInstanceForType() {
            return MediaRemoteMessageProtobuf.getDefaultInstance();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder setField(C4908q.g gVar, Object obj) {
            return (Builder) super.setField(gVar, obj);
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public Builder mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
            return (Builder) super.mo31setRepeatedField(gVar, i10, obj);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final Builder setUnknownFields(M0 m10) {
            return (Builder) super.setUnknownFields(m10);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public Builder mo28clearOneof(C4908q.k kVar) {
            return (Builder) super.mo28clearOneof(kVar);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final Builder mo30mergeUnknownFields(M0 m10) {
            return (Builder) super.mo30mergeUnknownFields(m10);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public Builder mo27clear() {
            super.mo27clear();
            this.bitField0_ = 0;
            this.type_ = 0;
            this.replyIdentifier_ = "";
            this.authenticationToken_ = "";
            this.errorCode_ = 0;
            this.timestamp_ = 0L;
            this.uniqueIdentifier_ = "";
            this.sendCommandMessage_ = null;
            C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c10 = this.sendCommandMessageBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.sendCommandMessageBuilder_ = null;
            }
            this.sendCommandResultMessage_ = null;
            C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> c11 = this.sendCommandResultMessageBuilder_;
            if (c11 != null) {
                c11.f55632a = null;
                this.sendCommandResultMessageBuilder_ = null;
            }
            this.setStateMessage_ = null;
            C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c12 = this.setStateMessageBuilder_;
            if (c12 != null) {
                c12.f55632a = null;
                this.setStateMessageBuilder_ = null;
            }
            this.notificationMessage_ = null;
            C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> c13 = this.notificationMessageBuilder_;
            if (c13 != null) {
                c13.f55632a = null;
                this.notificationMessageBuilder_ = null;
            }
            this.contentItemsChangedNotificationMessage_ = null;
            C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c14 = this.contentItemsChangedNotificationMessageBuilder_;
            if (c14 != null) {
                c14.f55632a = null;
                this.contentItemsChangedNotificationMessageBuilder_ = null;
            }
            this.deviceInfoMessage_ = null;
            C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c15 = this.deviceInfoMessageBuilder_;
            if (c15 != null) {
                c15.f55632a = null;
                this.deviceInfoMessageBuilder_ = null;
            }
            this.clientUpdatesConfigMessage_ = null;
            C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> c16 = this.clientUpdatesConfigMessageBuilder_;
            if (c16 != null) {
                c16.f55632a = null;
                this.clientUpdatesConfigMessageBuilder_ = null;
            }
            this.playbackQueueRequest_ = null;
            C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c17 = this.playbackQueueRequestBuilder_;
            if (c17 != null) {
                c17.f55632a = null;
                this.playbackQueueRequestBuilder_ = null;
            }
            this.connectionState_ = null;
            C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> c18 = this.connectionStateBuilder_;
            if (c18 != null) {
                c18.f55632a = null;
                this.connectionStateBuilder_ = null;
            }
            this.getVolumeMessage_ = null;
            C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> c19 = this.getVolumeMessageBuilder_;
            if (c19 != null) {
                c19.f55632a = null;
                this.getVolumeMessageBuilder_ = null;
            }
            this.getVolumeResultMessage_ = null;
            C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> c20 = this.getVolumeResultMessageBuilder_;
            if (c20 != null) {
                c20.f55632a = null;
                this.getVolumeResultMessageBuilder_ = null;
            }
            this.setVolumeMessage_ = null;
            C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> c21 = this.setVolumeMessageBuilder_;
            if (c21 != null) {
                c21.f55632a = null;
                this.setVolumeMessageBuilder_ = null;
            }
            this.volumeDidChangeMessage_ = null;
            C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> c22 = this.volumeDidChangeMessageBuilder_;
            if (c22 != null) {
                c22.f55632a = null;
                this.volumeDidChangeMessageBuilder_ = null;
            }
            this.updateContentItemMessage_ = null;
            C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> c23 = this.updateContentItemMessageBuilder_;
            if (c23 != null) {
                c23.f55632a = null;
                this.updateContentItemMessageBuilder_ = null;
            }
            this.setDefaultSupportedCommandsMessage_ = null;
            C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c24 = this.setDefaultSupportedCommandsMessageBuilder_;
            if (c24 != null) {
                c24.f55632a = null;
                this.setDefaultSupportedCommandsMessageBuilder_ = null;
            }
            this.getStateMessage_ = null;
            C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> c25 = this.getStateMessageBuilder_;
            if (c25 != null) {
                c25.f55632a = null;
                this.getStateMessageBuilder_ = null;
            }
            this.error_ = null;
            C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c26 = this.errorBuilder_;
            if (c26 != null) {
                c26.f55632a = null;
                this.errorBuilder_ = null;
            }
            this.playerClientParticipantsUpdateMessage_ = null;
            C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> c27 = this.playerClientParticipantsUpdateMessageBuilder_;
            if (c27 != null) {
                c27.f55632a = null;
                this.playerClientParticipantsUpdateMessageBuilder_ = null;
            }
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof MediaRemoteMessageProtobuf) {
                return mergeFrom((MediaRemoteMessageProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setClientUpdatesConfigMessage(ClientUpdatesConfigurationProtobuf.Builder builder) {
            C0<ClientUpdatesConfigurationProtobuf, ClientUpdatesConfigurationProtobuf.Builder, ClientUpdatesConfigurationProtobufOrBuilder> c10 = this.clientUpdatesConfigMessageBuilder_;
            if (c10 == null) {
                this.clientUpdatesConfigMessage_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 4096;
            onChanged();
            return this;
        }

        public Builder setConnectionState(SetConnectionStateMessageProtobuf.Builder builder) {
            C0<SetConnectionStateMessageProtobuf, SetConnectionStateMessageProtobuf.Builder, SetConnectionStateMessageProtobufOrBuilder> c10 = this.connectionStateBuilder_;
            if (c10 == null) {
                this.connectionState_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            onChanged();
            return this;
        }

        public Builder setContentItemsChangedNotificationMessage(PlaybackQueueProtobuf.Builder builder) {
            C0<PlaybackQueueProtobuf, PlaybackQueueProtobuf.Builder, PlaybackQueueProtobufOrBuilder> c10 = this.contentItemsChangedNotificationMessageBuilder_;
            if (c10 == null) {
                this.contentItemsChangedNotificationMessage_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 1024;
            onChanged();
            return this;
        }

        public Builder setDeviceInfoMessage(DeviceInfoMessageProtobuf.Builder builder) {
            C0<DeviceInfoMessageProtobuf, DeviceInfoMessageProtobuf.Builder, DeviceInfoMessageProtobufOrBuilder> c10 = this.deviceInfoMessageBuilder_;
            if (c10 == null) {
                this.deviceInfoMessage_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            onChanged();
            return this;
        }

        public Builder setError(ErrorProtobuf.Builder builder) {
            C0<ErrorProtobuf, ErrorProtobuf.Builder, ErrorProtobufOrBuilder> c10 = this.errorBuilder_;
            if (c10 == null) {
                this.error_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 4194304;
            onChanged();
            return this;
        }

        public Builder setGetStateMessage(GetStateMessageProtobuf.Builder builder) {
            C0<GetStateMessageProtobuf, GetStateMessageProtobuf.Builder, GetStateMessageProtobufOrBuilder> c10 = this.getStateMessageBuilder_;
            if (c10 == null) {
                this.getStateMessage_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 2097152;
            onChanged();
            return this;
        }

        public Builder setGetVolumeMessage(GetVolumeMessageProtobuf.Builder builder) {
            C0<GetVolumeMessageProtobuf, GetVolumeMessageProtobuf.Builder, GetVolumeMessageProtobufOrBuilder> c10 = this.getVolumeMessageBuilder_;
            if (c10 == null) {
                this.getVolumeMessage_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 32768;
            onChanged();
            return this;
        }

        public Builder setGetVolumeResultMessage(GetVolumeResultMessageProtobuf.Builder builder) {
            C0<GetVolumeResultMessageProtobuf, GetVolumeResultMessageProtobuf.Builder, GetVolumeResultMessageProtobufOrBuilder> c10 = this.getVolumeResultMessageBuilder_;
            if (c10 == null) {
                this.getVolumeResultMessage_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
            onChanged();
            return this;
        }

        public Builder setNotificationMessage(NotificationMessageProtobuf.Builder builder) {
            C0<NotificationMessageProtobuf, NotificationMessageProtobuf.Builder, NotificationMessageProtobufOrBuilder> c10 = this.notificationMessageBuilder_;
            if (c10 == null) {
                this.notificationMessage_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder setPlaybackQueueRequest(PlaybackQueueRequestProtobuf.Builder builder) {
            C0<PlaybackQueueRequestProtobuf, PlaybackQueueRequestProtobuf.Builder, PlaybackQueueRequestProtobufOrBuilder> c10 = this.playbackQueueRequestBuilder_;
            if (c10 == null) {
                this.playbackQueueRequest_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
            onChanged();
            return this;
        }

        public Builder setPlayerClientParticipantsUpdateMessage(PlayerClientParticipantsUpdateMessageProtobuf.Builder builder) {
            C0<PlayerClientParticipantsUpdateMessageProtobuf, PlayerClientParticipantsUpdateMessageProtobuf.Builder, PlayerClientParticipantsUpdateMessageProtobufOrBuilder> c10 = this.playerClientParticipantsUpdateMessageBuilder_;
            if (c10 == null) {
                this.playerClientParticipantsUpdateMessage_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 8388608;
            onChanged();
            return this;
        }

        public Builder setSendCommandMessage(SendCommandMessageProtobuf.Builder builder) {
            C0<SendCommandMessageProtobuf, SendCommandMessageProtobuf.Builder, SendCommandMessageProtobufOrBuilder> c10 = this.sendCommandMessageBuilder_;
            if (c10 == null) {
                this.sendCommandMessage_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setSendCommandResultMessage(SendCommandResultMessageProtobuf.Builder builder) {
            C0<SendCommandResultMessageProtobuf, SendCommandResultMessageProtobuf.Builder, SendCommandResultMessageProtobufOrBuilder> c10 = this.sendCommandResultMessageBuilder_;
            if (c10 == null) {
                this.sendCommandResultMessage_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setSetDefaultSupportedCommandsMessage(SetStateMessageProtobuf.Builder builder) {
            C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c10 = this.setDefaultSupportedCommandsMessageBuilder_;
            if (c10 == null) {
                this.setDefaultSupportedCommandsMessage_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 1048576;
            onChanged();
            return this;
        }

        public Builder setSetStateMessage(SetStateMessageProtobuf.Builder builder) {
            C0<SetStateMessageProtobuf, SetStateMessageProtobuf.Builder, SetStateMessageProtobufOrBuilder> c10 = this.setStateMessageBuilder_;
            if (c10 == null) {
                this.setStateMessage_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setSetVolumeMessage(SetVolumeMessageProtobuf.Builder builder) {
            C0<SetVolumeMessageProtobuf, SetVolumeMessageProtobuf.Builder, SetVolumeMessageProtobufOrBuilder> c10 = this.setVolumeMessageBuilder_;
            if (c10 == null) {
                this.setVolumeMessage_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 131072;
            onChanged();
            return this;
        }

        public Builder setUpdateContentItemMessage(UpdateContentItemMessageProtobuf.Builder builder) {
            C0<UpdateContentItemMessageProtobuf, UpdateContentItemMessageProtobuf.Builder, UpdateContentItemMessageProtobufOrBuilder> c10 = this.updateContentItemMessageBuilder_;
            if (c10 == null) {
                this.updateContentItemMessage_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 524288;
            onChanged();
            return this;
        }

        public Builder setVolumeDidChangeMessage(VolumeDidChangeMessageProtobuf.Builder builder) {
            C0<VolumeDidChangeMessageProtobuf, VolumeDidChangeMessageProtobuf.Builder, VolumeDidChangeMessageProtobufOrBuilder> c10 = this.volumeDidChangeMessageBuilder_;
            if (c10 == null) {
                this.volumeDidChangeMessage_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 262144;
            onChanged();
            return this;
        }

        private Builder(I.c cVar) {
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
            mo30mergeUnknownFields(mediaRemoteMessageProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public Builder mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            c4919x.getClass();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iF = abstractC4892i.F();
                        switch (iF) {
                            case 0:
                                break;
                            case 8:
                                int iO = abstractC4892i.o();
                                if (MediaRemoteMessageType.forNumber(iO) == null) {
                                    mergeUnknownVarintField(1, iO);
                                } else {
                                    this.type_ = iO;
                                    this.bitField0_ |= 1;
                                    continue;
                                }
                                break;
                            case 18:
                                this.replyIdentifier_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                                continue;
                            case 26:
                                this.authenticationToken_ = abstractC4892i.m();
                                this.bitField0_ |= 4;
                                continue;
                            case 32:
                                this.errorCode_ = abstractC4892i.G();
                                this.bitField0_ |= 8;
                                continue;
                            case 40:
                                this.timestamp_ = abstractC4892i.H();
                                this.bitField0_ |= 16;
                                continue;
                            case 50:
                                abstractC4892i.w(getSendCommandMessageFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 64;
                                continue;
                            case 58:
                                abstractC4892i.w(getSendCommandResultMessageFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 128;
                                continue;
                            case 66:
                                abstractC4892i.w(getGetStateMessageFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 2097152;
                                continue;
                            case 74:
                                abstractC4892i.w(getSetStateMessageFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 256;
                                continue;
                            case 130:
                                abstractC4892i.w(getNotificationMessageFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 512;
                                continue;
                            case 138:
                                abstractC4892i.w(getContentItemsChangedNotificationMessageFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 1024;
                                continue;
                            case BR.heroArtwork /* 162 */:
                                abstractC4892i.w(getDeviceInfoMessageFieldBuilder().d(), c4919x);
                                this.bitField0_ |= C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                                continue;
                            case BR.hideEllipse /* 170 */:
                                abstractC4892i.w(getClientUpdatesConfigMessageFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 4096;
                                continue;
                            case BR.navTabsHeight /* 298 */:
                                abstractC4892i.w(getPlaybackQueueRequestFieldBuilder().d(), c4919x);
                                this.bitField0_ |= C.ROLE_FLAG_EASY_TO_READ;
                                continue;
                            case 338:
                                abstractC4892i.w(getConnectionStateFieldBuilder().d(), c4919x);
                                this.bitField0_ |= C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                                continue;
                            case BR.subtitleResId /* 426 */:
                                abstractC4892i.w(getGetVolumeMessageFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 32768;
                                continue;
                            case BR.thumbnailImageUrl /* 434 */:
                                abstractC4892i.w(getGetVolumeResultMessageFieldBuilder().d(), c4919x);
                                this.bitField0_ |= C.DEFAULT_BUFFER_SEGMENT_SIZE;
                                continue;
                            case BR.titleExistsInImage /* 442 */:
                                abstractC4892i.w(getSetVolumeMessageFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 131072;
                                continue;
                            case BR.trackProfileOwner /* 450 */:
                                abstractC4892i.w(getVolumeDidChangeMessageFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 262144;
                                continue;
                            case 482:
                                abstractC4892i.w(getUpdateContentItemMessageFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 524288;
                                continue;
                            case 602:
                                abstractC4892i.w(getSetDefaultSupportedCommandsMessageFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 1048576;
                                continue;
                            case 682:
                                this.uniqueIdentifier_ = abstractC4892i.m();
                                this.bitField0_ |= 32;
                                continue;
                            case 746:
                                abstractC4892i.w(getErrorFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 4194304;
                                continue;
                            case 826:
                                abstractC4892i.w(getPlayerClientParticipantsUpdateMessageFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 8388608;
                                continue;
                            default:
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                    break;
                                }
                                break;
                        }
                        z10 = true;
                    } catch (L e10) {
                        throw e10.i();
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
        this((I.b<?>) builder);
    }

    public static MediaRemoteMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRMediaRemoteMessageProto.internal_static_MediaRemoteMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static MediaRemoteMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (MediaRemoteMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static MediaRemoteMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<MediaRemoteMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.authenticationToken_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public AbstractC4890h getAuthenticationTokenBytes() {
        Object obj = this.authenticationToken_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.authenticationToken_ = c0647hG;
        return c0647hG;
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

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<MediaRemoteMessageProtobuf> getParserForType() {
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.replyIdentifier_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public AbstractC4890h getReplyIdentifierBytes() {
        Object obj = this.replyIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.replyIdentifier_ = c0647hG;
        return c0647hG;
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

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iF = (this.bitField0_ & 1) != 0 ? AbstractC4896k.f(1, this.type_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iF += I.computeStringSize(2, this.replyIdentifier_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iF += I.computeStringSize(3, this.authenticationToken_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iF += AbstractC4896k.r(4, this.errorCode_);
        }
        if ((this.bitField0_ & 16) != 0) {
            iF += AbstractC4896k.t(5, this.timestamp_);
        }
        if ((this.bitField0_ & 64) != 0) {
            iF += AbstractC4896k.o(6, getSendCommandMessage());
        }
        if ((this.bitField0_ & 128) != 0) {
            iF += AbstractC4896k.o(7, getSendCommandResultMessage());
        }
        if ((this.bitField0_ & 2097152) != 0) {
            iF += AbstractC4896k.o(8, getGetStateMessage());
        }
        if ((this.bitField0_ & 256) != 0) {
            iF += AbstractC4896k.o(9, getSetStateMessage());
        }
        if ((this.bitField0_ & 512) != 0) {
            iF += AbstractC4896k.o(16, getNotificationMessage());
        }
        if ((this.bitField0_ & 1024) != 0) {
            iF += AbstractC4896k.o(17, getContentItemsChangedNotificationMessage());
        }
        if ((this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            iF += AbstractC4896k.o(20, getDeviceInfoMessage());
        }
        if ((this.bitField0_ & 4096) != 0) {
            iF += AbstractC4896k.o(21, getClientUpdatesConfigMessage());
        }
        if ((this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0) {
            iF += AbstractC4896k.o(37, getPlaybackQueueRequest());
        }
        if ((this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            iF += AbstractC4896k.o(42, getConnectionState());
        }
        if ((this.bitField0_ & 32768) != 0) {
            iF += AbstractC4896k.o(53, getGetVolumeMessage());
        }
        if ((this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            iF += AbstractC4896k.o(54, getGetVolumeResultMessage());
        }
        if ((this.bitField0_ & 131072) != 0) {
            iF += AbstractC4896k.o(55, getSetVolumeMessage());
        }
        if ((this.bitField0_ & 262144) != 0) {
            iF += AbstractC4896k.o(56, getVolumeDidChangeMessage());
        }
        if ((this.bitField0_ & 524288) != 0) {
            iF += AbstractC4896k.o(60, getUpdateContentItemMessage());
        }
        if ((this.bitField0_ & 1048576) != 0) {
            iF += AbstractC4896k.o(75, getSetDefaultSupportedCommandsMessage());
        }
        if ((this.bitField0_ & 32) != 0) {
            iF += I.computeStringSize(85, this.uniqueIdentifier_);
        }
        if ((this.bitField0_ & 4194304) != 0) {
            iF += AbstractC4896k.o(93, getError());
        }
        if ((this.bitField0_ & 8388608) != 0) {
            iF += AbstractC4896k.o(103, getPlayerClientParticipantsUpdateMessage());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iF;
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.uniqueIdentifier_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public AbstractC4890h getUniqueIdentifierBytes() {
        Object obj = this.uniqueIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.uniqueIdentifier_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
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
        return (this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasContentItemsChangedNotificationMessage() {
        return (this.bitField0_ & 1024) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasDeviceInfoMessage() {
        return (this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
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
        return (this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasNotificationMessage() {
        return (this.bitField0_ & 512) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobufOrBuilder
    public boolean hasPlaybackQueueRequest() {
        return (this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0;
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

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasType()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + this.type_;
        }
        if (hasReplyIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getReplyIdentifier().hashCode();
        }
        if (hasAuthenticationToken()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getAuthenticationToken().hashCode();
        }
        if (hasErrorCode()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getErrorCode();
        }
        if (hasTimestamp()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + K.c(getTimestamp());
        }
        if (hasUniqueIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 85, 53) + getUniqueIdentifier().hashCode();
        }
        if (hasSendCommandMessage()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + getSendCommandMessage().hashCode();
        }
        if (hasSendCommandResultMessage()) {
            iHashCode = b.a(iHashCode, 37, 7, 53) + getSendCommandResultMessage().hashCode();
        }
        if (hasSetStateMessage()) {
            iHashCode = b.a(iHashCode, 37, 9, 53) + getSetStateMessage().hashCode();
        }
        if (hasNotificationMessage()) {
            iHashCode = b.a(iHashCode, 37, 16, 53) + getNotificationMessage().hashCode();
        }
        if (hasContentItemsChangedNotificationMessage()) {
            iHashCode = b.a(iHashCode, 37, 17, 53) + getContentItemsChangedNotificationMessage().hashCode();
        }
        if (hasDeviceInfoMessage()) {
            iHashCode = b.a(iHashCode, 37, 20, 53) + getDeviceInfoMessage().hashCode();
        }
        if (hasClientUpdatesConfigMessage()) {
            iHashCode = b.a(iHashCode, 37, 21, 53) + getClientUpdatesConfigMessage().hashCode();
        }
        if (hasPlaybackQueueRequest()) {
            iHashCode = b.a(iHashCode, 37, 37, 53) + getPlaybackQueueRequest().hashCode();
        }
        if (hasConnectionState()) {
            iHashCode = b.a(iHashCode, 37, 42, 53) + getConnectionState().hashCode();
        }
        if (hasGetVolumeMessage()) {
            iHashCode = b.a(iHashCode, 37, 53, 53) + getGetVolumeMessage().hashCode();
        }
        if (hasGetVolumeResultMessage()) {
            iHashCode = b.a(iHashCode, 37, 54, 53) + getGetVolumeResultMessage().hashCode();
        }
        if (hasSetVolumeMessage()) {
            iHashCode = b.a(iHashCode, 37, 55, 53) + getSetVolumeMessage().hashCode();
        }
        if (hasVolumeDidChangeMessage()) {
            iHashCode = b.a(iHashCode, 37, 56, 53) + getVolumeDidChangeMessage().hashCode();
        }
        if (hasUpdateContentItemMessage()) {
            iHashCode = b.a(iHashCode, 37, 60, 53) + getUpdateContentItemMessage().hashCode();
        }
        if (hasSetDefaultSupportedCommandsMessage()) {
            iHashCode = b.a(iHashCode, 37, 75, 53) + getSetDefaultSupportedCommandsMessage().hashCode();
        }
        if (hasGetStateMessage()) {
            iHashCode = b.a(iHashCode, 37, 8, 53) + getGetStateMessage().hashCode();
        }
        if (hasError()) {
            iHashCode = b.a(iHashCode, 37, 93, 53) + getError().hashCode();
        }
        if (hasPlayerClientParticipantsUpdateMessage()) {
            iHashCode = b.a(iHashCode, 37, 103, 53) + getPlayerClientParticipantsUpdateMessage().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRMediaRemoteMessageProto.internal_static_MediaRemoteMessageProtobuf_fieldAccessorTable;
        fVar.c(MediaRemoteMessageProtobuf.class, Builder.class);
        return fVar;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

    @Override // com.google.protobuf.I
    public Object newInstance(I.g gVar) {
        return new MediaRemoteMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.H(1, this.type_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.replyIdentifier_);
        }
        if ((this.bitField0_ & 4) != 0) {
            I.writeString(abstractC4896k, 3, this.authenticationToken_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC4896k.R(4, this.errorCode_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC4896k.T(5, this.timestamp_);
        }
        if ((this.bitField0_ & 64) != 0) {
            abstractC4896k.J(6, getSendCommandMessage());
        }
        if ((this.bitField0_ & 128) != 0) {
            abstractC4896k.J(7, getSendCommandResultMessage());
        }
        if ((this.bitField0_ & 2097152) != 0) {
            abstractC4896k.J(8, getGetStateMessage());
        }
        if ((this.bitField0_ & 256) != 0) {
            abstractC4896k.J(9, getSetStateMessage());
        }
        if ((this.bitField0_ & 512) != 0) {
            abstractC4896k.J(16, getNotificationMessage());
        }
        if ((this.bitField0_ & 1024) != 0) {
            abstractC4896k.J(17, getContentItemsChangedNotificationMessage());
        }
        if ((this.bitField0_ & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            abstractC4896k.J(20, getDeviceInfoMessage());
        }
        if ((this.bitField0_ & 4096) != 0) {
            abstractC4896k.J(21, getClientUpdatesConfigMessage());
        }
        if ((this.bitField0_ & C.ROLE_FLAG_EASY_TO_READ) != 0) {
            abstractC4896k.J(37, getPlaybackQueueRequest());
        }
        if ((this.bitField0_ & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            abstractC4896k.J(42, getConnectionState());
        }
        if ((this.bitField0_ & 32768) != 0) {
            abstractC4896k.J(53, getGetVolumeMessage());
        }
        if ((this.bitField0_ & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            abstractC4896k.J(54, getGetVolumeResultMessage());
        }
        if ((this.bitField0_ & 131072) != 0) {
            abstractC4896k.J(55, getSetVolumeMessage());
        }
        if ((this.bitField0_ & 262144) != 0) {
            abstractC4896k.J(56, getVolumeDidChangeMessage());
        }
        if ((this.bitField0_ & 524288) != 0) {
            abstractC4896k.J(60, getUpdateContentItemMessage());
        }
        if ((this.bitField0_ & 1048576) != 0) {
            abstractC4896k.J(75, getSetDefaultSupportedCommandsMessage());
        }
        if ((this.bitField0_ & 32) != 0) {
            I.writeString(abstractC4896k, 85, this.uniqueIdentifier_);
        }
        if ((this.bitField0_ & 4194304) != 0) {
            abstractC4896k.J(93, getError());
        }
        if ((this.bitField0_ & 8388608) != 0) {
            abstractC4896k.J(103, getPlayerClientParticipantsUpdateMessage());
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private MediaRemoteMessageProtobuf(I.b<?> bVar) {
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

    public static MediaRemoteMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static MediaRemoteMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (MediaRemoteMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static MediaRemoteMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public MediaRemoteMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static MediaRemoteMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static MediaRemoteMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static MediaRemoteMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static MediaRemoteMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (MediaRemoteMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static MediaRemoteMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (MediaRemoteMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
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

    public static MediaRemoteMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (MediaRemoteMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static MediaRemoteMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (MediaRemoteMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
