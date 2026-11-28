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
public interface SendCommandResultHandlerDialogProtobufOrBuilder extends InterfaceC4895j0 {
    /* synthetic */ List findInitializationErrors();

    SendCommandResultHandlerDialogActionProtobuf getActions(int i10);

    int getActionsCount();

    List<SendCommandResultHandlerDialogActionProtobuf> getActionsList();

    SendCommandResultHandlerDialogActionProtobufOrBuilder getActionsOrBuilder(int i10);

    List<? extends SendCommandResultHandlerDialogActionProtobufOrBuilder> getActionsOrBuilderList();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Map getAllFields();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C4908q.b getDescriptorForType();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Object getField(C4908q.g gVar);

    /* synthetic */ String getInitializationErrorString();

    String getLocalizedMessage();

    AbstractC4890h getLocalizedMessageBytes();

    String getLocalizedTitle();

    AbstractC4890h getLocalizedTitleBytes();

    /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

    /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ M0 getUnknownFields();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(C4908q.g gVar);

    boolean hasLocalizedMessage();

    boolean hasLocalizedTitle();

    /* synthetic */ boolean hasOneof(C4908q.k kVar);

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
