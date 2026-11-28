package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.C4908q;
import com.google.protobuf.InterfaceC4883d0;
import com.google.protobuf.InterfaceC4889g0;
import com.google.protobuf.InterfaceC4895j0;
import com.google.protobuf.M0;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface MediaRemoteMessageProtobufOrBuilder extends InterfaceC4895j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Map getAllFields();

    String getAuthenticationToken();

    AbstractC4890h getAuthenticationTokenBytes();

    ClientUpdatesConfigurationProtobuf getClientUpdatesConfigMessage();

    ClientUpdatesConfigurationProtobufOrBuilder getClientUpdatesConfigMessageOrBuilder();

    SetConnectionStateMessageProtobuf getConnectionState();

    SetConnectionStateMessageProtobufOrBuilder getConnectionStateOrBuilder();

    PlaybackQueueProtobuf getContentItemsChangedNotificationMessage();

    PlaybackQueueProtobufOrBuilder getContentItemsChangedNotificationMessageOrBuilder();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C4908q.b getDescriptorForType();

    DeviceInfoMessageProtobuf getDeviceInfoMessage();

    DeviceInfoMessageProtobufOrBuilder getDeviceInfoMessageOrBuilder();

    ErrorProtobuf getError();

    int getErrorCode();

    ErrorProtobufOrBuilder getErrorOrBuilder();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Object getField(C4908q.g gVar);

    GetStateMessageProtobuf getGetStateMessage();

    GetStateMessageProtobufOrBuilder getGetStateMessageOrBuilder();

    GetVolumeMessageProtobuf getGetVolumeMessage();

    GetVolumeMessageProtobufOrBuilder getGetVolumeMessageOrBuilder();

    GetVolumeResultMessageProtobuf getGetVolumeResultMessage();

    GetVolumeResultMessageProtobufOrBuilder getGetVolumeResultMessageOrBuilder();

    /* synthetic */ String getInitializationErrorString();

    NotificationMessageProtobuf getNotificationMessage();

    NotificationMessageProtobufOrBuilder getNotificationMessageOrBuilder();

    /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

    PlaybackQueueRequestProtobuf getPlaybackQueueRequest();

    PlaybackQueueRequestProtobufOrBuilder getPlaybackQueueRequestOrBuilder();

    PlayerClientParticipantsUpdateMessageProtobuf getPlayerClientParticipantsUpdateMessage();

    PlayerClientParticipantsUpdateMessageProtobufOrBuilder getPlayerClientParticipantsUpdateMessageOrBuilder();

    /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

    String getReplyIdentifier();

    AbstractC4890h getReplyIdentifierBytes();

    SendCommandMessageProtobuf getSendCommandMessage();

    SendCommandMessageProtobufOrBuilder getSendCommandMessageOrBuilder();

    SendCommandResultMessageProtobuf getSendCommandResultMessage();

    SendCommandResultMessageProtobufOrBuilder getSendCommandResultMessageOrBuilder();

    SetStateMessageProtobuf getSetDefaultSupportedCommandsMessage();

    SetStateMessageProtobufOrBuilder getSetDefaultSupportedCommandsMessageOrBuilder();

    SetStateMessageProtobuf getSetStateMessage();

    SetStateMessageProtobufOrBuilder getSetStateMessageOrBuilder();

    SetVolumeMessageProtobuf getSetVolumeMessage();

    SetVolumeMessageProtobufOrBuilder getSetVolumeMessageOrBuilder();

    long getTimestamp();

    MediaRemoteMessageType getType();

    String getUniqueIdentifier();

    AbstractC4890h getUniqueIdentifierBytes();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ M0 getUnknownFields();

    UpdateContentItemMessageProtobuf getUpdateContentItemMessage();

    UpdateContentItemMessageProtobufOrBuilder getUpdateContentItemMessageOrBuilder();

    VolumeDidChangeMessageProtobuf getVolumeDidChangeMessage();

    VolumeDidChangeMessageProtobufOrBuilder getVolumeDidChangeMessageOrBuilder();

    boolean hasAuthenticationToken();

    boolean hasClientUpdatesConfigMessage();

    boolean hasConnectionState();

    boolean hasContentItemsChangedNotificationMessage();

    boolean hasDeviceInfoMessage();

    boolean hasError();

    boolean hasErrorCode();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(C4908q.g gVar);

    boolean hasGetStateMessage();

    boolean hasGetVolumeMessage();

    boolean hasGetVolumeResultMessage();

    boolean hasNotificationMessage();

    /* synthetic */ boolean hasOneof(C4908q.k kVar);

    boolean hasPlaybackQueueRequest();

    boolean hasPlayerClientParticipantsUpdateMessage();

    boolean hasReplyIdentifier();

    boolean hasSendCommandMessage();

    boolean hasSendCommandResultMessage();

    boolean hasSetDefaultSupportedCommandsMessage();

    boolean hasSetStateMessage();

    boolean hasSetVolumeMessage();

    boolean hasTimestamp();

    boolean hasType();

    boolean hasUniqueIdentifier();

    boolean hasUpdateContentItemMessage();

    boolean hasVolumeDidChangeMessage();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
