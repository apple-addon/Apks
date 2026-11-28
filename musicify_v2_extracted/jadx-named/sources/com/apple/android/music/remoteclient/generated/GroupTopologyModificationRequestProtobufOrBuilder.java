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
public interface GroupTopologyModificationRequestProtobufOrBuilder extends InterfaceC17994j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Map getAllFields();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C18007q.b getDescriptorForType();

    RequestDetailsProtobuf getDetails();

    RequestDetailsProtobufOrBuilder getDetailsOrBuilder();

    boolean getFadeAudio();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Object getField(C18007q.g gVar);

    /* synthetic */ String getInitializationErrorString();

    boolean getMuteUntilFinished();

    /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

    String getOutputDeviceUIDs(int i10);

    AbstractC17989h getOutputDeviceUIDsBytes(int i10);

    int getOutputDeviceUIDsCount();

    List<String> getOutputDeviceUIDsList();

    String getPassword();

    AbstractC17989h getPasswordBytes();

    /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

    boolean getShouldNotPauseIfLastDeviceRemoved();

    boolean getSuppressErrorDialog();

    GroupTopologyModificationRequestProtobuf.GroupTopologyModificationRequestType getType();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C17954M0 getUnknownFields();

    boolean hasDetails();

    boolean hasFadeAudio();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ boolean hasField(C18007q.g gVar);

    boolean hasMuteUntilFinished();

    /* synthetic */ boolean hasOneof(C18007q.k kVar);

    boolean hasPassword();

    boolean hasShouldNotPauseIfLastDeviceRemoved();

    boolean hasSuppressErrorDialog();

    boolean hasType();

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
