package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C18007q;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC17988g0;
import com.google.protobuf.InterfaceC17994j0;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface MediaRemoteMessageProtobufOrBuilder extends InterfaceC17994j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Map getAllFields();

    String getAuthenticationToken();

    AbstractC17989h getAuthenticationTokenBytes();

    ClientUpdatesConfigurationProtobuf getClientUpdatesConfigMessage();

    ClientUpdatesConfigurationProtobufOrBuilder getClientUpdatesConfigMessageOrBuilder();

    SetConnectionStateMessageProtobuf getConnectionState();

    SetConnectionStateMessageProtobufOrBuilder getConnectionStateOrBuilder();

    PlaybackQueueProtobuf getContentItemsChangedNotificationMessage();

    PlaybackQueueProtobufOrBuilder getContentItemsChangedNotificationMessageOrBuilder();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C18007q.b getDescriptorForType();

    DeviceInfoMessageProtobuf getDeviceInfoMessage();

    DeviceInfoMessageProtobufOrBuilder getDeviceInfoMessageOrBuilder();

    ErrorProtobuf getError();

    int getErrorCode();

    ErrorProtobufOrBuilder getErrorOrBuilder();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Object getField(C18007q.g gVar);

    GetStateMessageProtobuf getGetStateMessage();

    GetStateMessageProtobufOrBuilder getGetStateMessageOrBuilder();

    GetVolumeMessageProtobuf getGetVolumeMessage();

    GetVolumeMessageProtobufOrBuilder getGetVolumeMessageOrBuilder();

    GetVolumeResultMessageProtobuf getGetVolumeResultMessage();

    GetVolumeResultMessageProtobufOrBuilder getGetVolumeResultMessageOrBuilder();

    /* synthetic */ String getInitializationErrorString();

    NotificationMessageProtobuf getNotificationMessage();

    NotificationMessageProtobufOrBuilder getNotificationMessageOrBuilder();

    /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

    PlaybackQueueRequestProtobuf getPlaybackQueueRequest();

    PlaybackQueueRequestProtobufOrBuilder getPlaybackQueueRequestOrBuilder();

    PlayerClientParticipantsUpdateMessageProtobuf getPlayerClientParticipantsUpdateMessage();

    PlayerClientParticipantsUpdateMessageProtobufOrBuilder getPlayerClientParticipantsUpdateMessageOrBuilder();

    /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

    String getReplyIdentifier();

    AbstractC17989h getReplyIdentifierBytes();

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

    AbstractC17989h getUniqueIdentifierBytes();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C17954M0 getUnknownFields();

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

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ boolean hasField(C18007q.g gVar);

    boolean hasGetStateMessage();

    boolean hasGetVolumeMessage();

    boolean hasGetVolumeResultMessage();

    boolean hasNotificationMessage();

    /* synthetic */ boolean hasOneof(C18007q.k kVar);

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

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
