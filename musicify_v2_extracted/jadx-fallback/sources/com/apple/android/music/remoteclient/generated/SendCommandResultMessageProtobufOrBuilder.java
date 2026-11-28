package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface SendCommandResultMessageProtobufOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
    /* synthetic */ java.util.List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.util.Map getAllFields();

    java.lang.String getCommandID();

    com.google.protobuf.AbstractC4890h getCommandIDBytes();

    com.apple.android.music.remoteclient.generated.SendCommandResultProtobuf getCommandResult();

    com.apple.android.music.remoteclient.generated.SendCommandResultProtobufOrBuilder getCommandResultOrBuilder();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

    com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus getHandlerReturnStatus(int r1);

    int getHandlerReturnStatusCount();

    com.google.protobuf.AbstractC4890h getHandlerReturnStatusData(int r1);

    int getHandlerReturnStatusDataCount();

    java.util.List<com.google.protobuf.AbstractC4890h> getHandlerReturnStatusDataList();

    java.util.List<com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.CommandHandlerStatus> getHandlerReturnStatusList();

    /* synthetic */ java.lang.String getInitializationErrorString();

    /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

    com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getPlayerPath();

    com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder();

    /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

    /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

    com.apple.android.music.remoteclient.generated.SendCommandResultMessageProtobuf.SendError getSendError();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.M0 getUnknownFields();

    boolean hasCommandID();

    boolean hasCommandResult();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

    /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

    boolean hasPlayerPath();

    boolean hasSendError();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
