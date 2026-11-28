package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface MediaRemoteMessageProtobufOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
    /* synthetic */ java.util.List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.util.Map getAllFields();

    java.lang.String getAuthenticationToken();

    com.google.protobuf.AbstractC4890h getAuthenticationTokenBytes();

    com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf getClientUpdatesConfigMessage();

    com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder getClientUpdatesConfigMessageOrBuilder();

    com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobuf getConnectionState();

    com.apple.android.music.remoteclient.generated.SetConnectionStateMessageProtobufOrBuilder getConnectionStateOrBuilder();

    com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf getContentItemsChangedNotificationMessage();

    com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder getContentItemsChangedNotificationMessageOrBuilder();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

    com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobuf getDeviceInfoMessage();

    com.apple.android.music.remoteclient.generated.DeviceInfoMessageProtobufOrBuilder getDeviceInfoMessageOrBuilder();

    com.apple.android.music.remoteclient.generated.ErrorProtobuf getError();

    int getErrorCode();

    com.apple.android.music.remoteclient.generated.ErrorProtobufOrBuilder getErrorOrBuilder();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

    com.apple.android.music.remoteclient.generated.GetStateMessageProtobuf getGetStateMessage();

    com.apple.android.music.remoteclient.generated.GetStateMessageProtobufOrBuilder getGetStateMessageOrBuilder();

    com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobuf getGetVolumeMessage();

    com.apple.android.music.remoteclient.generated.GetVolumeMessageProtobufOrBuilder getGetVolumeMessageOrBuilder();

    com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobuf getGetVolumeResultMessage();

    com.apple.android.music.remoteclient.generated.GetVolumeResultMessageProtobufOrBuilder getGetVolumeResultMessageOrBuilder();

    /* synthetic */ java.lang.String getInitializationErrorString();

    com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf getNotificationMessage();

    com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder getNotificationMessageOrBuilder();

    /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

    com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobuf getPlaybackQueueRequest();

    com.apple.android.music.remoteclient.generated.PlaybackQueueRequestProtobufOrBuilder getPlaybackQueueRequestOrBuilder();

    com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobuf getPlayerClientParticipantsUpdateMessage();

    com.apple.android.music.remoteclient.generated.PlayerClientParticipantsUpdateMessageProtobufOrBuilder getPlayerClientParticipantsUpdateMessageOrBuilder();

    /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

    /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

    java.lang.String getReplyIdentifier();

    com.google.protobuf.AbstractC4890h getReplyIdentifierBytes();

    com.apple.android.music.remoteclient.generated.SendCommandMessageProtobuf getSendCommandMessage();

    com.apple.android.music.remoteclient.generated.SendCommandMessageProtobufOrBuilder getSendCommandMessageOrBuilder();

    com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf getSendCommandResultMessage();

    com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobufOrBuilder getSendCommandResultMessageOrBuilder();

    com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf getSetDefaultSupportedCommandsMessage();

    com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder getSetDefaultSupportedCommandsMessageOrBuilder();

    com.apple.android.music.remoteclient.generated.SetStateMessageProtobuf getSetStateMessage();

    com.apple.android.music.remoteclient.generated.SetStateMessageProtobufOrBuilder getSetStateMessageOrBuilder();

    com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobuf getSetVolumeMessage();

    com.apple.android.music.remoteclient.generated.SetVolumeMessageProtobufOrBuilder getSetVolumeMessageOrBuilder();

    long getTimestamp();

    com.apple.android.music.remoteclient.generated.MediaRemoteMessageType getType();

    java.lang.String getUniqueIdentifier();

    com.google.protobuf.AbstractC4890h getUniqueIdentifierBytes();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.M0 getUnknownFields();

    com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobuf getUpdateContentItemMessage();

    com.apple.android.music.remoteclient.generated.UpdateContentItemMessageProtobufOrBuilder getUpdateContentItemMessageOrBuilder();

    com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobuf getVolumeDidChangeMessage();

    com.apple.android.music.remoteclient.generated.VolumeDidChangeMessageProtobufOrBuilder getVolumeDidChangeMessageOrBuilder();

    boolean hasAuthenticationToken();

    boolean hasClientUpdatesConfigMessage();

    boolean hasConnectionState();

    boolean hasContentItemsChangedNotificationMessage();

    boolean hasDeviceInfoMessage();

    boolean hasError();

    boolean hasErrorCode();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

    boolean hasGetStateMessage();

    boolean hasGetVolumeMessage();

    boolean hasGetVolumeResultMessage();

    boolean hasNotificationMessage();

    /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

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
